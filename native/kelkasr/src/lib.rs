//! Klid Board <-> tinyasr JNI bridge (on-device speech recognition).
//! Java side: com.milad.klidboard.modern.AsrNative (all static natives, called from one worker thread per object).
//! Handles are raw pointers passed as jlong; 0 means "none". Strings coming back are the library's JSON.
#![allow(clippy::missing_safety_doc)]

extern crate tinyasr;

use jni::objects::{JClass, JShortArray, JString};
use jni::sys::{jfloat, jint, jlong, jobjectArray, jstring, jboolean};
use jni::JNIEnv;
use std::ffi::{CStr, CString};
use std::os::raw::c_char;
use std::sync::Mutex;

type P = *mut u8;

extern "C" {
    fn tinyasr_version() -> u32;
    fn tinyasr_load(a: *const u8, an: usize, v: *const u8, vn: usize, err: *mut c_char, en: usize) -> P;
    fn tinyasr_set_para(m: P, p: *const u8, n: usize, err: *mut c_char, en: usize) -> i32;
    fn tinyasr_set_threads(m: P, t: u32);
    fn tinyasr_free(m: P);
    fn tinyasr_lang_count(m: P) -> u32;
    fn tinyasr_lang(m: P, i: u32) -> *const c_char;
    fn tinyasr_chunk_ms(m: P) -> u32;
    fn tinyasr_session_new(m: P, langs: *const c_char, start: *const c_char, clock: Option<extern "C" fn() -> f64>, beam: u32, low: i32) -> P;
    fn tinyasr_session_push(s: P, pcm: *const f32, n: usize) -> *const c_char;
    fn tinyasr_session_finish(s: P) -> *const c_char;
    fn tinyasr_session_lang(s: P) -> *const c_char;
    fn tinyasr_session_free(s: P);
    fn tinyasr_file_new(m: P, pcm: *const f32, n: usize, langs: *const c_char, beam: u32) -> P;
    fn tinyasr_file_next(f: P) -> *const c_char;
    fn tinyasr_file_lang(f: P) -> *const c_char;
    fn tinyasr_file_progress(f: P) -> f32;
    fn tinyasr_file_free(f: P);
    fn tinylid_load(m: *const u8, n: usize) -> P;
    fn tinylid_free(m: P);
    fn tinylid_num_languages(m: P) -> u32;
    fn tinylid_language(m: P, i: u32) -> *const c_char;
    fn tinylid_set_vad(m: P, v: *const u8, n: usize) -> i32;
    fn tinylid_speech(m: P, a: *const f32, n: usize, out: *mut f32) -> i64;
    fn tinylid_predict(m: P, a: *const f32, n: usize, sr: u32, exact: i32, out: *mut f32) -> i32;
    fn tinylid_restrict(m: P, probs: *const f32, langs: *const c_char, out: *mut f32) -> i32;
}

static LAST_ERR: Mutex<String> = Mutex::new(String::new());

fn set_err(s: &str) {
    if let Ok(mut e) = LAST_ERR.lock() {
        *e = s.to_string();
    }
}

fn cs(p: *const c_char) -> String {
    if p.is_null() {
        String::new()
    } else {
        unsafe { CStr::from_ptr(p) }.to_string_lossy().into_owned()
    }
}

fn jstr(env: &mut JNIEnv, s: &JString) -> Option<String> {
    if s.is_null() {
        return None;
    }
    env.get_string(s).ok().map(|v| v.into())
}

fn out(env: &mut JNIEnv, s: &str) -> jstring {
    match env.new_string(s) {
        Ok(v) => v.into_raw(),
        Err(_) => std::ptr::null_mut(),
    }
}

fn read(path: &str) -> Option<Vec<u8>> {
    match std::fs::read(path) {
        Ok(v) => Some(v),
        Err(e) => {
            set_err(&format!("{}: {}", path, e));
            None
        }
    }
}

/// PCM16 Java array -> float [-1, 1]
fn pcm(env: &mut JNIEnv, a: &JShortArray, n: jint) -> Vec<f32> {
    let len = env.get_array_length(a).unwrap_or(0).max(0) as usize;
    let n = (n.max(0) as usize).min(len);
    let mut buf = vec![0i16; n];
    if n > 0 && env.get_short_array_region(a, 0, &mut buf).is_err() {
        return Vec::new();
    }
    buf.iter().map(|&x| x as f32 / 32768.0).collect()
}

struct Session {
    s: P,
}

extern "C" fn clock() -> f64 {
    let mut ts = libc::timespec { tv_sec: 0, tv_nsec: 0 };
    unsafe { libc::clock_gettime(libc::CLOCK_MONOTONIC, &mut ts) };
    ts.tv_sec as f64 + ts.tv_nsec as f64 / 1e9
}

// ------------------------------------------------------------------ library

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_version(_e: JNIEnv, _c: JClass) -> jint {
    unsafe { tinyasr_version() as jint }
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_lastError(mut env: JNIEnv, _c: JClass) -> jstring {
    let e = LAST_ERR.lock().map(|e| e.clone()).unwrap_or_default();
    out(&mut env, &e)
}

/// Pins the calling thread to the phone's fastest cores; returns how many there are (0: unknown, nothing pinned).
#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_pinBigCores(_e: JNIEnv, _c: JClass) -> jint {
    let mut caps: Vec<i32> = Vec::new();
    for n in 0..64 {
        let p = format!("/sys/devices/system/cpu/cpu{}/cpu_capacity", n);
        match std::fs::read_to_string(&p) {
            Ok(s) => caps.push(s.trim().parse().unwrap_or(0)),
            Err(_) => break,
        }
    }
    let max = caps.iter().copied().max().unwrap_or(0);
    if max <= 0 {
        return 0;
    }
    unsafe {
        let mut set: libc::cpu_set_t = std::mem::zeroed();
        let mut big = 0;
        for (i, c) in caps.iter().enumerate() {
            if *c * 10 >= max * 9 {
                libc::CPU_SET(i, &mut set);
                big += 1;
            }
        }
        if big > 0 && libc::sched_setaffinity(0, std::mem::size_of::<libc::cpu_set_t>(), &set) != 0 {
            return 0;
        }
        big
    }
}

// ------------------------------------------------------------------ models

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_load(
    mut env: JNIEnv, _c: JClass, asr: JString, vad: JString, para: JString, threads: jint,
) -> jlong {
    let (Some(ap), Some(vp)) = (jstr(&mut env, &asr), jstr(&mut env, &vad)) else {
        set_err("no model path");
        return 0;
    };
    let Some(a) = read(&ap) else { return 0 };
    let Some(v) = read(&vp) else { return 0 };
    let mut err = [0 as c_char; 512];
    let m = unsafe { tinyasr_load(a.as_ptr(), a.len(), v.as_ptr(), v.len(), err.as_mut_ptr(), err.len()) };
    if m.is_null() {
        set_err(&cs(err.as_ptr()));
        return 0;
    }
    if let Some(pp) = jstr(&mut env, &para) {
        if !pp.is_empty() {
            if let Some(p) = read(&pp) {
                let ok = unsafe { tinyasr_set_para(m, p.as_ptr(), p.len(), err.as_mut_ptr(), err.len()) };
                if ok != 1 {
                    set_err(&format!("para: {}", cs(err.as_ptr())));
                }
            }
        }
    }
    if threads > 1 {
        unsafe { tinyasr_set_threads(m, threads as u32) };
    }
    m as jlong
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_free(_e: JNIEnv, _c: JClass, m: jlong) {
    if m != 0 {
        unsafe { tinyasr_free(m as P) };
    }
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_chunkMs(_e: JNIEnv, _c: JClass, m: jlong) -> jint {
    if m == 0 { 0 } else { unsafe { tinyasr_chunk_ms(m as P) as jint } }
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_langs(mut env: JNIEnv, _c: JClass, m: jlong) -> jstring {
    if m == 0 {
        return out(&mut env, "");
    }
    let n = unsafe { tinyasr_lang_count(m as P) };
    let v: Vec<String> = (0..n).map(|i| cs(unsafe { tinyasr_lang(m as P, i) })).collect();
    out(&mut env, &v.join(","))
}

// ------------------------------------------------------------------ live sessions

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_sessionNew(
    mut env: JNIEnv, _c: JClass, m: jlong, langs: JString, start: JString, beam: jint, low_cpu: jboolean,
) -> jlong {
    if m == 0 {
        return 0;
    }
    let l = jstr(&mut env, &langs).and_then(|s| CString::new(s).ok());
    let st = jstr(&mut env, &start).and_then(|s| CString::new(s).ok());
    let s = unsafe {
        tinyasr_session_new(
            m as P,
            l.as_ref().map_or(std::ptr::null(), |c| c.as_ptr()),
            st.as_ref().map_or(std::ptr::null(), |c| c.as_ptr()),
            Some(clock),
            beam.max(0) as u32,
            if low_cpu != 0 { 1 } else { 0 },
        )
    };
    if s.is_null() {
        return 0;
    }
    Box::into_raw(Box::new(Session { s })) as jlong
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_sessionPush(
    mut env: JNIEnv, _c: JClass, h: jlong, a: JShortArray, n: jint,
) -> jstring {
    if h == 0 {
        return out(&mut env, "[]");
    }
    let s = unsafe { &mut *(h as *mut Session) };
    let f = pcm(&mut env, &a, n);
    let j = cs(unsafe { tinyasr_session_push(s.s, f.as_ptr(), f.len()) });
    out(&mut env, if j.is_empty() { "[]" } else { &j })
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_sessionFinish(mut env: JNIEnv, _c: JClass, h: jlong) -> jstring {
    if h == 0 {
        return out(&mut env, "[]");
    }
    let s = unsafe { &mut *(h as *mut Session) };
    let j = cs(unsafe { tinyasr_session_finish(s.s) });
    out(&mut env, if j.is_empty() { "[]" } else { &j })
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_sessionLang(mut env: JNIEnv, _c: JClass, h: jlong) -> jstring {
    if h == 0 {
        return out(&mut env, "");
    }
    let s = unsafe { &*(h as *mut Session) };
    let j = cs(unsafe { tinyasr_session_lang(s.s) });
    out(&mut env, &j)
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_sessionFree(_e: JNIEnv, _c: JClass, h: jlong) {
    if h != 0 {
        let s = unsafe { Box::from_raw(h as *mut Session) };
        unsafe { tinyasr_session_free(s.s) };
    }
}

// ------------------------------------------------------------------ whole recordings

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_fileNew(
    mut env: JNIEnv, _c: JClass, m: jlong, a: JShortArray, n: jint, langs: JString, beam: jint,
) -> jlong {
    if m == 0 {
        return 0;
    }
    let f = pcm(&mut env, &a, n);
    let l = jstr(&mut env, &langs).and_then(|s| CString::new(s).ok());
    let h = unsafe { tinyasr_file_new(m as P, f.as_ptr(), f.len(), l.as_ref().map_or(std::ptr::null(), |c| c.as_ptr()), beam.max(0) as u32) };
    h as jlong
}

/// The next piece's words as JSON, or null at the end.
#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_fileNext(mut env: JNIEnv, _c: JClass, h: jlong) -> jstring {
    if h == 0 {
        return std::ptr::null_mut();
    }
    let p = unsafe { tinyasr_file_next(h as P) };
    if p.is_null() {
        return std::ptr::null_mut();
    }
    let j = cs(p);
    out(&mut env, &j)
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_fileProgress(_e: JNIEnv, _c: JClass, h: jlong) -> jfloat {
    if h == 0 { -1.0 } else { unsafe { tinyasr_file_progress(h as P) } }
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_fileLang(mut env: JNIEnv, _c: JClass, h: jlong) -> jstring {
    let j = if h == 0 { String::new() } else { cs(unsafe { tinyasr_file_lang(h as P) }) };
    out(&mut env, &j)
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_fileFree(_e: JNIEnv, _c: JClass, h: jlong) {
    if h != 0 {
        unsafe { tinyasr_file_free(h as P) };
    }
}

// ------------------------------------------------------------------ language identification

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_lidLoad(mut env: JNIEnv, _c: JClass, lid: JString, vad: JString) -> jlong {
    let Some(lp) = jstr(&mut env, &lid) else { return 0 };
    let Some(b) = read(&lp) else { return 0 };
    let m = unsafe { tinylid_load(b.as_ptr(), b.len()) };
    if m.is_null() {
        set_err("tinylid: not a valid model");
        return 0;
    }
    if let Some(vp) = jstr(&mut env, &vad) {
        if let Some(v) = read(&vp) {
            unsafe { tinylid_set_vad(m, v.as_ptr(), v.len()) };
        }
    }
    m as jlong
}

#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_lidFree(_e: JNIEnv, _c: JClass, m: jlong) {
    if m != 0 {
        unsafe { tinylid_free(m as P) };
    }
}

/// Spoken language of 16 kHz PCM16 audio. Returns "code:prob,code:prob,..." for the languages above 1%, best first,
/// restricted to `allowed` (comma-separated, null: all); prefixed with "speech=<seconds>;". Empty: too little speech.
#[no_mangle]
pub extern "system" fn Java_com_milad_klidboard_modern_AsrNative_lidPredict(
    mut env: JNIEnv, _c: JClass, m: jlong, a: JShortArray, n: jint, allowed: JString,
) -> jstring {
    if m == 0 {
        return out(&mut env, "");
    }
    let f = pcm(&mut env, &a, n);
    let mut sp = vec![0f32; f.len()];
    let k = unsafe { tinylid_speech(m as P, f.as_ptr(), f.len(), sp.as_mut_ptr()) };
    let audio: &[f32] = if k >= 0 { &sp[..k as usize] } else { &f[..] };
    if audio.len() < 8000 {
        return out(&mut env, "");
    }
    let take = audio.len().min(16000 * 30);
    let nl = unsafe { tinylid_num_languages(m as P) } as usize;
    let mut pr = vec![0f32; nl];
    if unsafe { tinylid_predict(m as P, audio.as_ptr(), take, 16000, 0, pr.as_mut_ptr()) } != 0 {
        return out(&mut env, "");
    }
    if let Some(al) = jstr(&mut env, &allowed).and_then(|s| CString::new(s).ok()) {
        let src = pr.clone();
        unsafe { tinylid_restrict(m as P, src.as_ptr(), al.as_ptr(), pr.as_mut_ptr()) };
    }
    let mut idx: Vec<usize> = (0..nl).filter(|&i| pr[i] >= 0.01).collect();
    idx.sort_by(|x, y| pr[*y].partial_cmp(&pr[*x]).unwrap_or(std::cmp::Ordering::Equal));
    let body: Vec<String> = idx.iter().map(|&i| format!("{}:{:.3}", cs(unsafe { tinylid_language(m as P, i as u32) }), pr[i])).collect();
    out(&mut env, &format!("speech={:.2};{}", audio.len() as f32 / 16000.0, body.join(",")))
}

#[allow(dead_code)]
fn _unused(_: jobjectArray) {}

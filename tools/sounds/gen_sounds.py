"""Synthesize Klid Board key-sound packs into app/res/raw (16-bit mono WAV)."""
import math, random, struct, wave, os
SR = 22050
OUT = os.path.join(os.path.dirname(__file__), '..', '..', 'app', 'res', 'raw')
random.seed(7)

def write(name, samples):
    peak = max(1e-9, max(abs(x) for x in samples))
    k = 0.85 / peak
    with wave.open(os.path.join(OUT, name + '.wav'), 'wb') as w:
        w.setnchannels(1); w.setsampwidth(2); w.setframerate(SR)
        w.writeframes(b''.join(struct.pack('<h', int(max(-1, min(1, x * k)) * 32767)) for x in samples))

def env(t, a, d):
    return (t / a if t < a else math.exp(-(t - a) / d))

def noise_hp(n, prev=[0.0]):
    out = []
    p = 0.0
    for _ in range(n):
        x = random.uniform(-1, 1)
        out.append(x - p * 0.9)
        p = x
    return out

def soft(f, dur):
    n = int(SR * dur)
    nz = noise_hp(n)
    return [env(i / SR, 0.001, dur / 5) * (0.8 * math.sin(2 * math.pi * f * i / SR) + 0.15 * nz[i]) for i in range(n)]

def click(f, dur):
    n = int(SR * dur)
    nz = noise_hp(n)
    return [env(i / SR, 0.0004, dur / 8) * (nz[i] + 0.3 * math.sin(2 * math.pi * f * 2 * i / SR)) for i in range(n)]

def typewriter(f, dur):
    n = int(SR * dur)
    nz = noise_hp(n)
    return [env(i / SR, 0.0005, 0.006) * nz[i] * 0.9 + env(i / SR, 0.001, dur / 4) * 0.7 * math.sin(2 * math.pi * f / 10 * i / SR) for i in range(n)]

def bubble(f, dur):
    n = int(SR * dur)
    out, ph = [], 0.0
    for i in range(n):
        t = i / SR
        fr = f * 0.35 * (1 + 1.6 * t / dur)
        ph += 2 * math.pi * fr / SR
        out.append(env(t, 0.003, dur / 3) * math.sin(ph))
    return out

def wood(f, dur):
    n = int(SR * dur)
    return [env(i / SR, 0.0008, dur / 6) * (math.sin(2 * math.pi * f * 0.5 * i / SR) + 0.45 * math.sin(2 * math.pi * f * 1.37 * i / SR) * math.exp(-i / SR / 0.01)) for i in range(n)]

def mech(f, dur):
    n = int(SR * dur)
    nz = noise_hp(n)
    out = []
    for i in range(n):
        t = i / SR
        a = env(t, 0.0003, 0.004) + 0.55 * (env(t - 0.028, 0.0003, 0.004) if t > 0.028 else 0)
        out.append(a * (0.7 * nz[i] + 0.6 * math.sin(2 * math.pi * f * 1.6 * t)))
    return out

# 3.12: calm, pleasant packs (gentle attacks, soft decays, musical notes)
def partials(f, dur, parts, decay, attack=0.003, vol=1.0):
    n = int(SR * dur)
    out = []
    for i in range(n):
        t = i / SR
        a = (t / attack if t < attack else 1.0)
        v = sum(amp * math.sin(2 * math.pi * f * mul * t) * math.exp(-t / (decay * dk)) for mul, amp, dk in parts)
        out.append(a * v * vol)
    # tiny fade-out so it never clicks at the end
    fade = int(SR * 0.008)
    for i in range(fade):
        out[-1 - i] *= i / fade
    return out

def marimba(f, dur): return partials(f, dur, [(1, 1.0, 1.0), (4.0, 0.25, 0.25), (10.0, 0.05, 0.08)], dur / 3.2, 0.002)
def kalimba(f, dur): return partials(f, dur, [(1, 1.0, 1.0), (5.4, 0.18, 0.3), (2.0, 0.12, 0.6)], dur / 3.0, 0.0015)
def bell(f, dur): return partials(f, dur, [(1, 0.8, 1.0), (2.76, 0.35, 0.6), (5.4, 0.18, 0.35), (8.9, 0.06, 0.2)], dur / 3.5, 0.002)
def piano(f, dur): return partials(f, dur, [(1, 1.0, 1.0), (2, 0.45, 0.7), (3, 0.2, 0.5), (4, 0.08, 0.35)], dur / 3.4, 0.004)

def drop(f, dur):
    n = int(SR * dur)
    out, ph = [], 0.0
    for i in range(n):
        t = i / SR
        fr = f * (0.55 + 1.1 * (t / dur) ** 0.6)
        ph += 2 * math.pi * fr / SR
        out.append(env(t, 0.002, dur / 3.5) * math.sin(ph))
    return out

def velvet(f, dur):
    # a muffled, low thump: low-passed noise + a soft low sine
    n = int(SR * dur)
    nz, lp, out = noise_hp(n), 0.0, []
    for i in range(n):
        t = i / SR
        lp += 0.08 * (nz[i] - lp)
        out.append(env(t, 0.0015, dur / 6) * (1.6 * lp + 0.5 * math.sin(2 * math.pi * f * 0.12 * t)))
    return out

def popsoft(f, dur):
    n = int(SR * dur)
    out, ph = [], 0.0
    for i in range(n):
        t = i / SR
        fr = f * 0.45 * math.exp(-t / 0.02) + f * 0.18
        ph += 2 * math.pi * fr / SR
        out.append(env(t, 0.0015, dur / 4) * math.sin(ph))
    return out

CALM = {
    # name: (fn, key, del, ret, space) frequencies – pentatonic so any mix sounds nice
    'marimba': (marimba, 1046.5, 784.0, 523.25, 659.25, 0.16),
    'kalimba': (kalimba, 1174.7, 880.0, 587.3, 740.0, 0.18),
    'bell': (bell, 1568.0, 1174.7, 784.0, 987.8, 0.2),
    'piano': (piano, 880.0, 659.25, 440.0, 554.4, 0.16),
    'drop': (drop, 1400, 1100, 800, 950, 0.08),
    'velvet': (velvet, 900, 800, 650, 700, 0.06),
    'popsoft': (popsoft, 1300, 1050, 800, 900, 0.07),
}
for name, (fn, fk, fd, fr, fs, dur) in CALM.items():
    write(f'km_snd_{name}_key', [x * 0.85 for x in fn(fk, dur)])
    write(f'km_snd_{name}_del', fn(fd, dur))
    write(f'km_snd_{name}_ret', fn(fr, dur * 1.25))
    write(f'km_snd_{name}_space', fn(fs, dur * 1.05))

PACKS = {'soft': (soft, 1900), 'click': (click, 2600), 'typewriter': (typewriter, 1500), 'bubble': (bubble, 1700), 'wood': (wood, 1500), 'mech': (mech, 2100)}
for name, (fn, f) in PACKS.items():
    write(f'km_snd_{name}_key', fn(f, 0.06))
    write(f'km_snd_{name}_del', fn(f * 0.8, 0.065))
    write(f'km_snd_{name}_ret', fn(f * 0.62, 0.09))
    write(f'km_snd_{name}_space', fn(f * 0.7, 0.07))
print('ok')

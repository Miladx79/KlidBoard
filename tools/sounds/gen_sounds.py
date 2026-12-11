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

PACKS = {'soft': (soft, 1900), 'click': (click, 2600), 'typewriter': (typewriter, 1500), 'bubble': (bubble, 1700), 'wood': (wood, 1500), 'mech': (mech, 2100)}
for name, (fn, f) in PACKS.items():
    write(f'km_snd_{name}_key', fn(f, 0.06))
    write(f'km_snd_{name}_del', fn(f * 0.8, 0.065))
    write(f'km_snd_{name}_ret', fn(f * 0.62, 0.09))
    write(f'km_snd_{name}_space', fn(f * 0.7, 0.07))
print('ok')

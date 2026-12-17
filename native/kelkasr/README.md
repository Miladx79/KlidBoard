# kelkasr – Klid Board's offline speech engine bridge

A small JNI bridge (`com.milad.klidboard.modern.AsrNative`) around
[tinyasr](https://github.com/dkaraush/tinyasr) (pinned to `fe093cb`), the on-device speech recognition library
Telegram uses: int4 Zipformer2 models (~30–40 MB per language group), Silero VAD, tinylid language ID and tinypar
paragraphs. Built for arm64-v8a, armeabi-v7a and x86_64 by CI (`cargo build --target …` with the NDK's clang as linker)
and copied into `app/lib/<abi>/libkelkasr.so`.

License: tinyasr and its models are GPL-3.0-or-later, so this bridge is GPL-3.0-or-later too, and an APK that ships
it must be distributed with its source (this repository).

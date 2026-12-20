package com.milad.klidboard;

/**
 * 3.22 – Klid Board is one keyboard again. The keyboard written from scratch (modern/Nx*) now answers to the
 * keyboard id the app always had (com.milad.klidboard/.KlidBoardMain), so updating the app switches every user
 * to it in place, with no second keyboard to turn on. The old smali keyboard lives on only as KlidBoardOld
 * (not registered as a keyboard any more) until it is deleted.
 */
public class KlidBoardMain extends com.milad.klidboard.modern.NxIme {
}

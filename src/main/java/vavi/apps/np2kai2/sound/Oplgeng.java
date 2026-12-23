// ported from np2kai: sound/oplgeng.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.struct.OPLCFG;
import vavi.apps.np2kai2.struct.OPLCH;
import vavi.apps.np2kai2.struct.OPLSLOT;
import vavi.apps.np2kai2.struct._OPLGEN;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * oplgeng.c
 */
@SuppressWarnings("unused")
public final class Oplgeng {

    private Oplgeng() {}

    public static final int fp_oplgen_getpcm = fn((Fn.V_III) Oplgeng::oplgen_getpcm);

    public static void calcratechannel(int oplgen, int ch) {
        int envout = 0;
        int opout = 0;
        st32(ch + OPLCH.slot + OPLSLOT.freq_cnt, ld32(ch + OPLCH.slot + OPLSLOT.freq_cnt) + ld32(ch + OPLCH.slot + OPLSLOT.freq_inc));
        st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt, ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt) + ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_inc));
        st32(oplgen + _OPLGEN.feedback2, 0);
        // SLOT 1
        st32(ch + OPLCH.slot + OPLSLOT.env_cnt, ld32(ch + OPLCH.slot + OPLSLOT.env_cnt) + ld32(ch + OPLCH.slot + OPLSLOT.env_inc));
        if (ld32(ch + OPLCH.slot + OPLSLOT.env_cnt) >= ld32(ch + OPLCH.slot + OPLSLOT.env_end)) {
            switch (ldu8(ch + OPLCH.slot + OPLSLOT.env_mode)) {
            case Oplgencfg_h.EM_ATTACK:
                st8(ch + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY1);
                st32(ch + OPLCH.slot + OPLSLOT.env_cnt, 1 << 10 << 16);
                st32(ch + OPLCH.slot + OPLSLOT.env_end, ld32(ch + OPLCH.slot + OPLSLOT.decaylevel));
                st32(ch + OPLCH.slot + OPLSLOT.env_inc, ld32(ch + OPLCH.slot + OPLSLOT.env_inc_decay1));
                break;
            case Oplgencfg_h.EM_DECAY1:
                st8(ch + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY2);
                st32(ch + OPLCH.slot + OPLSLOT.env_cnt, ld32(ch + OPLCH.slot + OPLSLOT.decaylevel));
                st32(ch + OPLCH.slot + OPLSLOT.env_end, 2 * (1 << 10) << 16);
                if ((ldu8(ch + OPLCH.slot + OPLSLOT.mode) & 0x20) == 0) {
                    st32(ch + OPLCH.slot + OPLSLOT.env_inc, ld32(ch + OPLCH.slot + OPLSLOT.env_inc_release));
                    break;
                }
            case Oplgencfg_h.EM_DECAY2:
                st32(ch + OPLCH.slot + OPLSLOT.env_inc, 0);
                break;
            case Oplgencfg_h.EM_RELEASE:
                st8(ch + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_OFF);
                st32(ch + OPLCH.slot + OPLSLOT.env_cnt, 2 * (1 << 10) << 16);
                st32(ch + OPLCH.slot + OPLSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                st32(ch + OPLCH.slot + OPLSLOT.env_inc, 0);
                st8(ch + OPLCH.playing, ldu8(ch + OPLCH.playing) & ~(1 << 0));
                break;
            }
        }
        envout = ld32(ch + OPLCH.slot + OPLSLOT.totallevel2) - ld32(Oplgenc.oplcfg + OPLCFG.envcurve + (ld32(ch + OPLCH.slot + OPLSLOT.env_cnt) >> 16) * 4);
        if (envout >= 0) {
            if (ldu8(ch + OPLCH.feedback) != 0) {
                // with self feed back
                opout = ld32(ch + OPLCH.op1fb);
                st32(ch + OPLCH.op1fb, ld32(ld32(ch + OPLCH.slot + OPLSLOT.sintable) + (ld32(ch + OPLCH.slot + OPLSLOT.freq_cnt) + (ld32(ch + OPLCH.op1fb) >> ldu8(ch + OPLCH.feedback) << 21 - (21 + 2 - 2)) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Oplgenc.oplcfg + OPLCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2));
                opout = opout + ld32(ch + OPLCH.op1fb) >> 1;
            } else {
                // without self feed back
                opout = ld32(ld32(ch + OPLCH.slot + OPLSLOT.sintable) + (ld32(ch + OPLCH.slot + OPLSLOT.freq_cnt) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Oplgenc.oplcfg + OPLCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2);
            }
            // output slot1
            st32(ld32(ch + OPLCH.connect1), ld32(ld32(ch + OPLCH.connect1)) + opout);
        }
        // SLOT 2
        st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) + ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc));
        if (ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) >= ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end)) {
            switch (ldu8(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode)) {
            case Oplgencfg_h.EM_ATTACK:
                st8(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY1);
                st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, 1 << 10 << 16);
                st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.decaylevel));
                st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc_decay1));
                break;
            case Oplgencfg_h.EM_DECAY1:
                st8(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY2);
                st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.decaylevel));
                st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, 2 * (1 << 10) << 16);
                if ((ldu8(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.mode) & 0x20) == 0) {
                    st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc_release));
                    break;
                }
            case Oplgencfg_h.EM_DECAY2:
                st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, 0);
                break;
            case Oplgencfg_h.EM_RELEASE:
                st8(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_OFF);
                st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, 2 * (1 << 10) << 16);
                st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                st32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, 0);
                st8(ch + OPLCH.playing, ldu8(ch + OPLCH.playing) & ~(1 << 1));
                break;
            }
        }
        envout = ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.totallevel2) - ld32(Oplgenc.oplcfg + OPLCFG.envcurve + (ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) >> 16) * 4);
        if (envout >= 0) {
            st32(ld32(ch + OPLCH.connect2), ld32(ld32(ch + OPLCH.connect2)) + (ld32(ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.sintable) + (ld32(ch + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt) + (ld32(oplgen + _OPLGEN.feedback2) << 21 - (21 + 2 - 2)) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Oplgenc.oplcfg + OPLCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2)));
        }
    }

    public static int calcraterhythm(int oplgen) {
        int playing = 0;
        int ch7 = 0;
        int envout = 0;
        int opout = 0;
        int ch8 = 0;
        int ch9 = 0;
        int on = 0;
        int freq = 0;
        if ((ld32(oplgen + _OPLGEN.noise) & 1) != 0) {
            st32(oplgen + _OPLGEN.noise, ld32(oplgen + _OPLGEN.noise) ^ 0x800302);
        }
        st32(oplgen + _OPLGEN.noise, ld32(oplgen + _OPLGEN.noise) >>> 1);
        playing = 0;
        // Channel 7
        ch7 = oplgen + _OPLGEN.oplch + 6 * OPLCH.SIZEOF;
        if ((ldu8(ch7 + OPLCH.playing) & 2) != 0) {
            st32(oplgen + _OPLGEN.feedback2, 0);
            // SLOT 1
            opout = 0;
            if (ldu8(ch7 + OPLCH.algorithm) == 0) {
                st32(ch7 + OPLCH.slot + OPLSLOT.freq_cnt, ld32(ch7 + OPLCH.slot + OPLSLOT.freq_cnt) + ld32(ch7 + OPLCH.slot + OPLSLOT.freq_inc));
                st32(ch7 + OPLCH.slot + OPLSLOT.env_cnt, ld32(ch7 + OPLCH.slot + OPLSLOT.env_cnt) + ld32(ch7 + OPLCH.slot + OPLSLOT.env_inc));
                if (ld32(ch7 + OPLCH.slot + OPLSLOT.env_cnt) >= ld32(ch7 + OPLCH.slot + OPLSLOT.env_end)) {
                    switch (ldu8(ch7 + OPLCH.slot + OPLSLOT.env_mode)) {
                    case Oplgencfg_h.EM_ATTACK:
                        st8(ch7 + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY1);
                        st32(ch7 + OPLCH.slot + OPLSLOT.env_cnt, 1 << 10 << 16);
                        st32(ch7 + OPLCH.slot + OPLSLOT.env_end, ld32(ch7 + OPLCH.slot + OPLSLOT.decaylevel));
                        st32(ch7 + OPLCH.slot + OPLSLOT.env_inc, ld32(ch7 + OPLCH.slot + OPLSLOT.env_inc_decay1));
                        break;
                    case Oplgencfg_h.EM_DECAY1:
                        st8(ch7 + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY2);
                        st32(ch7 + OPLCH.slot + OPLSLOT.env_cnt, ld32(ch7 + OPLCH.slot + OPLSLOT.decaylevel));
                        st32(ch7 + OPLCH.slot + OPLSLOT.env_end, 2 * (1 << 10) << 16);
                        if ((ldu8(ch7 + OPLCH.slot + OPLSLOT.mode) & 0x20) == 0) {
                            st32(ch7 + OPLCH.slot + OPLSLOT.env_inc, ld32(ch7 + OPLCH.slot + OPLSLOT.env_inc_release));
                            break;
                        }
                    case Oplgencfg_h.EM_DECAY2:
                        st32(ch7 + OPLCH.slot + OPLSLOT.env_inc, 0);
                        break;
                    case Oplgencfg_h.EM_RELEASE:
                        st8(ch7 + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_OFF);
                        st32(ch7 + OPLCH.slot + OPLSLOT.env_cnt, 2 * (1 << 10) << 16);
                        st32(ch7 + OPLCH.slot + OPLSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                        st32(ch7 + OPLCH.slot + OPLSLOT.env_inc, 0);
                        st8(ch7 + OPLCH.playing, ldu8(ch7 + OPLCH.playing) & ~(1 << 0));
                        break;
                    }
                }
                envout = ld32(ch7 + OPLCH.slot + OPLSLOT.totallevel2) - ld32(Oplgenc.oplcfg + OPLCFG.envcurve + (ld32(ch7 + OPLCH.slot + OPLSLOT.env_cnt) >> 16) * 4);
                if (envout >= 0) {
                    if (ldu8(ch7 + OPLCH.feedback) != 0) {
                        // with self feed back
                        opout = ld32(ch7 + OPLCH.op1fb);
                        st32(ch7 + OPLCH.op1fb, ld32(ld32(ch7 + OPLCH.slot + OPLSLOT.sintable) + (ld32(ch7 + OPLCH.slot + OPLSLOT.freq_cnt) + (ld32(ch7 + OPLCH.op1fb) >> ldu8(ch7 + OPLCH.feedback) << 21 - (21 + 2 - 2)) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Oplgenc.oplcfg + OPLCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2));
                        opout = opout + ld32(ch7 + OPLCH.op1fb) >> 1;
                    } else {
                        // without self feed back
                        opout = ld32(ld32(ch7 + OPLCH.slot + OPLSLOT.sintable) + (ld32(ch7 + OPLCH.slot + OPLSLOT.freq_cnt) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Oplgenc.oplcfg + OPLCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2);
                    }
                }
            }
            // SLOT 2
            st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt, ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt) + ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_inc));
            st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) + ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc));
            if (ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) >= ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end)) {
                switch (ldu8(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode)) {
                case Oplgencfg_h.EM_ATTACK:
                    st8(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY1);
                    st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, 1 << 10 << 16);
                    st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.decaylevel));
                    st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc_decay1));
                    break;
                case Oplgencfg_h.EM_DECAY1:
                    st8(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY2);
                    st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.decaylevel));
                    st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, 2 * (1 << 10) << 16);
                    if ((ldu8(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.mode) & 0x20) == 0) {
                        st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc_release));
                        break;
                    }
                case Oplgencfg_h.EM_DECAY2:
                    st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, 0);
                    break;
                case Oplgencfg_h.EM_RELEASE:
                    st8(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_OFF);
                    st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, 2 * (1 << 10) << 16);
                    st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                    st32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, 0);
                    st8(ch7 + OPLCH.playing, ldu8(ch7 + OPLCH.playing) & ~(1 << 1));
                    break;
                }
            }
            envout = ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.totallevel2) - ld32(Oplgenc.oplcfg + OPLCFG.envcurve + (ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) >> 16) * 4);
            if (envout >= 0) {
                st32(ld32(ch7 + OPLCH.connect2), ld32(ld32(ch7 + OPLCH.connect2)) + (ld32(ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.sintable) + (ld32(ch7 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt) + (opout << 21 - (21 + 2 - 2)) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Oplgenc.oplcfg + OPLCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2)));
            }
            playing++;
        }
        // Channel 8 & 9
        ch8 = oplgen + _OPLGEN.oplch + 7 * OPLCH.SIZEOF;
        ch9 = oplgen + _OPLGEN.oplch + 8 * OPLCH.SIZEOF;
        st32(ch8 + OPLCH.slot + OPLSLOT.freq_cnt, ld32(ch8 + OPLCH.slot + OPLSLOT.freq_cnt) + ld32(ch8 + OPLCH.slot + OPLSLOT.freq_inc));
        st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt, ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt) + ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_inc));
        on = ld32(ch8 + OPLCH.slot + OPLSLOT.freq_cnt) & 3 << 21 - 8;
        on ^= ld32(ch8 + OPLCH.slot + OPLSLOT.freq_cnt) >> 5 & 1 << 21 - 8;
        on |= (ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt) ^ ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt) << 2) & 1 << 21 - 5;
        // High Hat
        if ((ldu8(ch8 + OPLCH.playing) & 1) != 0) {
            st32(ch8 + OPLCH.slot + OPLSLOT.env_cnt, ld32(ch8 + OPLCH.slot + OPLSLOT.env_cnt) + ld32(ch8 + OPLCH.slot + OPLSLOT.env_inc));
            if (ld32(ch8 + OPLCH.slot + OPLSLOT.env_cnt) >= ld32(ch8 + OPLCH.slot + OPLSLOT.env_end)) {
                switch (ldu8(ch8 + OPLCH.slot + OPLSLOT.env_mode)) {
                case Oplgencfg_h.EM_ATTACK:
                    st8(ch8 + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY1);
                    st32(ch8 + OPLCH.slot + OPLSLOT.env_cnt, 1 << 10 << 16);
                    st32(ch8 + OPLCH.slot + OPLSLOT.env_end, ld32(ch8 + OPLCH.slot + OPLSLOT.decaylevel));
                    st32(ch8 + OPLCH.slot + OPLSLOT.env_inc, ld32(ch8 + OPLCH.slot + OPLSLOT.env_inc_decay1));
                    break;
                case Oplgencfg_h.EM_DECAY1:
                    st8(ch8 + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY2);
                    st32(ch8 + OPLCH.slot + OPLSLOT.env_cnt, ld32(ch8 + OPLCH.slot + OPLSLOT.decaylevel));
                    st32(ch8 + OPLCH.slot + OPLSLOT.env_end, 2 * (1 << 10) << 16);
                    if ((ldu8(ch8 + OPLCH.slot + OPLSLOT.mode) & 0x20) == 0) {
                        st32(ch8 + OPLCH.slot + OPLSLOT.env_inc, ld32(ch8 + OPLCH.slot + OPLSLOT.env_inc_release));
                        break;
                    }
                case Oplgencfg_h.EM_DECAY2:
                    st32(ch8 + OPLCH.slot + OPLSLOT.env_inc, 0);
                    break;
                case Oplgencfg_h.EM_RELEASE:
                    st8(ch8 + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_OFF);
                    st32(ch8 + OPLCH.slot + OPLSLOT.env_cnt, 2 * (1 << 10) << 16);
                    st32(ch8 + OPLCH.slot + OPLSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                    st32(ch8 + OPLCH.slot + OPLSLOT.env_inc, 0);
                    st8(ch8 + OPLCH.playing, ldu8(ch8 + OPLCH.playing) & ~(1 << 0));
                    break;
                }
            }
            envout = ld32(ch8 + OPLCH.slot + OPLSLOT.totallevel2) - ld32(Oplgenc.oplcfg + OPLCFG.envcurve + (ld32(ch8 + OPLCH.slot + OPLSLOT.env_cnt) >> 16) * 4);
            if (envout >= 0) {
                freq = on != 0 ? (int) (long) ((double) ((270 - 18) * (1 << 21)) / 360.0) : (int) (long) ((double) (18 * (1 << 21)) / 360.0);
                if ((ld32(oplgen + _OPLGEN.noise) & 1) != 0) {
                    freq += (int) (long) ((double) (90 * (1 << 21)) / 360.0);
                }
                st32(ld32(ch8 + OPLCH.connect2), ld32(ld32(ch8 + OPLCH.connect2)) + (ld32(ld32(ch8 + OPLCH.slot + OPLSLOT.sintable) + (freq >>> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Oplgenc.oplcfg + OPLCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2)));
            }
            playing++;
        }
        // Snare Drum
        if ((ldu8(ch8 + OPLCH.playing) & 2) != 0) {
            st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt, ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_cnt) + ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.freq_inc));
            st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) + ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc));
            if (ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) >= ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end)) {
                switch (ldu8(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode)) {
                case Oplgencfg_h.EM_ATTACK:
                    st8(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY1);
                    st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, 1 << 10 << 16);
                    st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.decaylevel));
                    st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc_decay1));
                    break;
                case Oplgencfg_h.EM_DECAY1:
                    st8(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY2);
                    st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.decaylevel));
                    st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, 2 * (1 << 10) << 16);
                    if ((ldu8(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.mode) & 0x20) == 0) {
                        st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc_release));
                        break;
                    }
                case Oplgencfg_h.EM_DECAY2:
                    st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, 0);
                    break;
                case Oplgencfg_h.EM_RELEASE:
                    st8(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_OFF);
                    st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, 2 * (1 << 10) << 16);
                    st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                    st32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, 0);
                    st8(ch8 + OPLCH.playing, ldu8(ch8 + OPLCH.playing) & ~(1 << 1));
                    break;
                }
            }
            envout = ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.totallevel2) - ld32(Oplgenc.oplcfg + OPLCFG.envcurve + (ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) >> 16) * 4);
            if (envout >= 0) {
                freq = (ld32(ch8 + OPLCH.slot + OPLSLOT.freq_cnt) & 1 << 21 - 2) != 0 ? (int) (long) ((double) (180 * (1 << 21)) / 360.0) : (int) (long) ((double) (90 * (1 << 21)) / 360.0);
                if ((ld32(oplgen + _OPLGEN.noise) & 1) != 0) {
                    freq += (int) (long) ((double) (90 * (1 << 21)) / 360.0);
                }
                st32(ld32(ch8 + OPLCH.connect2), ld32(ld32(ch8 + OPLCH.connect2)) + (ld32(ld32(ch8 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.sintable) + (freq >>> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Oplgenc.oplcfg + OPLCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2)));
            }
            playing++;
        }
        // Tom Tom
        if ((ldu8(ch9 + OPLCH.playing) & 1) != 0) {
            st32(ch9 + OPLCH.slot + OPLSLOT.freq_cnt, ld32(ch9 + OPLCH.slot + OPLSLOT.freq_cnt) + ld32(ch9 + OPLCH.slot + OPLSLOT.freq_inc));
            st32(ch9 + OPLCH.slot + OPLSLOT.env_cnt, ld32(ch9 + OPLCH.slot + OPLSLOT.env_cnt) + ld32(ch9 + OPLCH.slot + OPLSLOT.env_inc));
            if (ld32(ch9 + OPLCH.slot + OPLSLOT.env_cnt) >= ld32(ch9 + OPLCH.slot + OPLSLOT.env_end)) {
                switch (ldu8(ch9 + OPLCH.slot + OPLSLOT.env_mode)) {
                case Oplgencfg_h.EM_ATTACK:
                    st8(ch9 + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY1);
                    st32(ch9 + OPLCH.slot + OPLSLOT.env_cnt, 1 << 10 << 16);
                    st32(ch9 + OPLCH.slot + OPLSLOT.env_end, ld32(ch9 + OPLCH.slot + OPLSLOT.decaylevel));
                    st32(ch9 + OPLCH.slot + OPLSLOT.env_inc, ld32(ch9 + OPLCH.slot + OPLSLOT.env_inc_decay1));
                    break;
                case Oplgencfg_h.EM_DECAY1:
                    st8(ch9 + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY2);
                    st32(ch9 + OPLCH.slot + OPLSLOT.env_cnt, ld32(ch9 + OPLCH.slot + OPLSLOT.decaylevel));
                    st32(ch9 + OPLCH.slot + OPLSLOT.env_end, 2 * (1 << 10) << 16);
                    if ((ldu8(ch9 + OPLCH.slot + OPLSLOT.mode) & 0x20) == 0) {
                        st32(ch9 + OPLCH.slot + OPLSLOT.env_inc, ld32(ch9 + OPLCH.slot + OPLSLOT.env_inc_release));
                        break;
                    }
                case Oplgencfg_h.EM_DECAY2:
                    st32(ch9 + OPLCH.slot + OPLSLOT.env_inc, 0);
                    break;
                case Oplgencfg_h.EM_RELEASE:
                    st8(ch9 + OPLCH.slot + OPLSLOT.env_mode, Oplgencfg_h.EM_OFF);
                    st32(ch9 + OPLCH.slot + OPLSLOT.env_cnt, 2 * (1 << 10) << 16);
                    st32(ch9 + OPLCH.slot + OPLSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                    st32(ch9 + OPLCH.slot + OPLSLOT.env_inc, 0);
                    st8(ch9 + OPLCH.playing, ldu8(ch9 + OPLCH.playing) & ~(1 << 0));
                    break;
                }
            }
            envout = ld32(ch9 + OPLCH.slot + OPLSLOT.totallevel2) - ld32(Oplgenc.oplcfg + OPLCFG.envcurve + (ld32(ch9 + OPLCH.slot + OPLSLOT.env_cnt) >> 16) * 4);
            if (envout >= 0) {
                st32(ld32(ch9 + OPLCH.connect2), ld32(ld32(ch9 + OPLCH.connect2)) + (ld32(ld32(ch9 + OPLCH.slot + OPLSLOT.sintable) + (ld32(ch9 + OPLCH.slot + OPLSLOT.freq_cnt) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Oplgenc.oplcfg + OPLCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2)));
            }
            playing++;
        }
        // Top Cymbal
        if ((ldu8(ch9 + OPLCH.playing) & 2) != 0) {
            st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) + ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc));
            if (ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) >= ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end)) {
                switch (ldu8(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode)) {
                case Oplgencfg_h.EM_ATTACK:
                    st8(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY1);
                    st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, 1 << 10 << 16);
                    st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.decaylevel));
                    st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc_decay1));
                    break;
                case Oplgencfg_h.EM_DECAY1:
                    st8(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_DECAY2);
                    st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.decaylevel));
                    st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, 2 * (1 << 10) << 16);
                    if ((ldu8(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.mode) & 0x20) == 0) {
                        st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc_release));
                        break;
                    }
                case Oplgencfg_h.EM_DECAY2:
                    st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, 0);
                    break;
                case Oplgencfg_h.EM_RELEASE:
                    st8(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_mode, Oplgencfg_h.EM_OFF);
                    st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt, 2 * (1 << 10) << 16);
                    st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                    st32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_inc, 0);
                    st8(ch9 + OPLCH.playing, ldu8(ch9 + OPLCH.playing) & ~(1 << 1));
                    break;
                }
            }
            envout = ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.totallevel2) - ld32(Oplgenc.oplcfg + OPLCFG.envcurve + (ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.env_cnt) >> 16) * 4);
            if (envout >= 0) {
                freq = on != 0 ? (int) (long) ((double) (270 * (1 << 21)) / 360.0) : (int) (long) ((double) (90 * (1 << 21)) / 360.0);
                st32(ld32(ch9 + OPLCH.connect2), ld32(ld32(ch9 + OPLCH.connect2)) + (ld32(ld32(ch9 + OPLCH.slot + 1 * OPLSLOT.SIZEOF + OPLSLOT.sintable) + (freq >>> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Oplgenc.oplcfg + OPLCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2)));
            }
            playing++;
        }
        return playing;
    }

    public static void oplgen_getpcm(int oplgen, int pcm, int count) {
        int samp_c = 0;
        int playing = 0;
        int i = 0;
        int ch = 0;
        if (ld32(oplgen + _OPLGEN.playing) == 0 || count == 0) {
            return;
        }
        do {
            samp_c = ld32(oplgen + _OPLGEN.outdc);
            if (ld32(oplgen + _OPLGEN.calcremain) < Oplgencfg_h.FMDIV_ENT) {
                samp_c *= ld32(oplgen + _OPLGEN.calcremain);
                st32(oplgen + _OPLGEN.calcremain, Oplgencfg_h.FMDIV_ENT - ld32(oplgen + _OPLGEN.calcremain));
                while (true) {
                    st32(oplgen + _OPLGEN.outdc, 0);
                    playing = 0;
                    for (i = 0; Integer.compareUnsigned(i, 6) < 0; i++) {
                        ch = oplgen + _OPLGEN.oplch + i * OPLCH.SIZEOF;
                        if ((ldu8(ch + OPLCH.playing) & 3) != 0) {
                            calcratechannel(oplgen, ch);
                            playing++;
                        }
                    }
                    if ((ldu8(oplgen + _OPLGEN.rhythm) & 0x20) == 0) {
                        for (i = 6; Integer.compareUnsigned(i, 9) < 0; i++) {
                            ch = oplgen + _OPLGEN.oplch + i * OPLCH.SIZEOF;
                            if ((ldu8(ch + OPLCH.playing) & 3) != 0) {
                                calcratechannel(oplgen, ch);
                                playing++;
                            }
                        }
                    } else {
                        playing += calcraterhythm(oplgen);
                    }
                    st32(oplgen + _OPLGEN.playing, playing);
                    st32(oplgen + _OPLGEN.outdc, ld32(oplgen + _OPLGEN.outdc) >> Oplgencfg_h.FMVOL_SFTBIT + 1);
                    if (ld32(oplgen + _OPLGEN.calcremain) > ld32(oplgen + _OPLGEN.calc1024)) {
                        st32(oplgen + _OPLGEN.calcremain, ld32(oplgen + _OPLGEN.calcremain) - ld32(oplgen + _OPLGEN.calc1024));
                        samp_c += ld32(oplgen + _OPLGEN.outdc) * ld32(oplgen + _OPLGEN.calc1024);
                    } else {
                        break;
                    }
                }
                samp_c += ld32(oplgen + _OPLGEN.outdc) * ld32(oplgen + _OPLGEN.calcremain);
            } else {
                samp_c *= Oplgencfg_h.FMDIV_ENT;
                st32(oplgen + _OPLGEN.calcremain, ld32(oplgen + _OPLGEN.calcremain) - Oplgencfg_h.FMDIV_ENT);
            }
            // defined(OPLGENX86)
            samp_c >>= 8;
            samp_c *= ld32(Oplgenc.oplcfg + OPLCFG.fmvol);
            samp_c >>= 21 + 2 + 2 - 16 + Oplgencfg_h.FMDIV_BITS + 1 - Oplgencfg_h.FMVOL_SFTBIT - 8 + 6;
            st32(pcm, ld32(pcm) + samp_c);
            st32(pcm + 4, ld32(pcm + 4) + samp_c);
            // defined(OPLGENX86)
            st32(oplgen + _OPLGEN.calcremain, ld32(oplgen + _OPLGEN.calc1024) - ld32(oplgen + _OPLGEN.calcremain));
            pcm += 8;
        } while (--count != 0);
    }
}

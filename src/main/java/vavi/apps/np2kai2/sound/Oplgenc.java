// ported from np2kai: sound/oplgenc.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.OPLCFG;
import vavi.apps.np2kai2.struct.OPLCH;
import vavi.apps.np2kai2.struct.OPLSLOT;
import vavi.apps.np2kai2.struct._OPLGEN;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * oplgenc.c
 */
@SuppressWarnings("unused")
public final class Oplgenc {

    private Oplgenc() {}

    public static final int oplcfg = alloc(OPLCFG.SIZEOF, 4);
    public static final int attacktable = alloc(376, 4);
    public static final int decaytable = alloc(376, 4);
    public static final int decayleveltable = alloc(64, 4);
    public static final int multipletable = alloc(16, 4);
    public static final int nulltable = alloc(128, 4);
    public static final int ksl_tab = alloc(512, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(decayleveltable, (int) ((double) 0 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 1 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 2 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 3 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 4 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 5 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 6 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 7 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 8 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 9 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 10 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 11 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 12 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 13 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 14 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 31 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16));
        init8(multipletable, 1, 2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 20, 24, 24, 30, 30);
        init32(ksl_tab,
                (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)),
                (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.750 / (0.1875 / 2.0)), (int) (long) (1.125 / (0.1875 / 2.0)), (int) (long) (1.500 / (0.1875 / 2.0)), (int) (long) (1.875 / (0.1875 / 2.0)), (int) (long) (2.250 / (0.1875 / 2.0)), (int) (long) (2.625 / (0.1875 / 2.0)), (int) (long) (3.000 / (0.1875 / 2.0)),
                (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (1.125 / (0.1875 / 2.0)), (int) (long) (1.875 / (0.1875 / 2.0)), (int) (long) (2.625 / (0.1875 / 2.0)), (int) (long) (3.000 / (0.1875 / 2.0)), (int) (long) (3.750 / (0.1875 / 2.0)), (int) (long) (4.125 / (0.1875 / 2.0)), (int) (long) (4.500 / (0.1875 / 2.0)), (int) (long) (4.875 / (0.1875 / 2.0)), (int) (long) (5.250 / (0.1875 / 2.0)), (int) (long) (5.625 / (0.1875 / 2.0)), (int) (long) (6.000 / (0.1875 / 2.0)),
                (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (1.875 / (0.1875 / 2.0)), (int) (long) (3.000 / (0.1875 / 2.0)), (int) (long) (4.125 / (0.1875 / 2.0)), (int) (long) (4.875 / (0.1875 / 2.0)), (int) (long) (5.625 / (0.1875 / 2.0)), (int) (long) (6.000 / (0.1875 / 2.0)), (int) (long) (6.750 / (0.1875 / 2.0)), (int) (long) (7.125 / (0.1875 / 2.0)), (int) (long) (7.500 / (0.1875 / 2.0)), (int) (long) (7.875 / (0.1875 / 2.0)), (int) (long) (8.250 / (0.1875 / 2.0)), (int) (long) (8.625 / (0.1875 / 2.0)), (int) (long) (9.000 / (0.1875 / 2.0)),
                (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (3.000 / (0.1875 / 2.0)), (int) (long) (4.875 / (0.1875 / 2.0)), (int) (long) (6.000 / (0.1875 / 2.0)), (int) (long) (7.125 / (0.1875 / 2.0)), (int) (long) (7.875 / (0.1875 / 2.0)), (int) (long) (8.625 / (0.1875 / 2.0)), (int) (long) (9.000 / (0.1875 / 2.0)), (int) (long) (9.750 / (0.1875 / 2.0)), (int) (long) (10.125 / (0.1875 / 2.0)), (int) (long) (10.500 / (0.1875 / 2.0)), (int) (long) (10.875 / (0.1875 / 2.0)), (int) (long) (11.250 / (0.1875 / 2.0)), (int) (long) (11.625 / (0.1875 / 2.0)), (int) (long) (12.000 / (0.1875 / 2.0)),
                (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (3.000 / (0.1875 / 2.0)), (int) (long) (6.000 / (0.1875 / 2.0)), (int) (long) (7.875 / (0.1875 / 2.0)), (int) (long) (9.000 / (0.1875 / 2.0)), (int) (long) (10.125 / (0.1875 / 2.0)), (int) (long) (10.875 / (0.1875 / 2.0)), (int) (long) (11.625 / (0.1875 / 2.0)), (int) (long) (12.000 / (0.1875 / 2.0)), (int) (long) (12.750 / (0.1875 / 2.0)), (int) (long) (13.125 / (0.1875 / 2.0)), (int) (long) (13.500 / (0.1875 / 2.0)), (int) (long) (13.875 / (0.1875 / 2.0)), (int) (long) (14.250 / (0.1875 / 2.0)), (int) (long) (14.625 / (0.1875 / 2.0)), (int) (long) (15.000 / (0.1875 / 2.0)),
                (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (6.000 / (0.1875 / 2.0)), (int) (long) (9.000 / (0.1875 / 2.0)), (int) (long) (10.875 / (0.1875 / 2.0)), (int) (long) (12.000 / (0.1875 / 2.0)), (int) (long) (13.125 / (0.1875 / 2.0)), (int) (long) (13.875 / (0.1875 / 2.0)), (int) (long) (14.625 / (0.1875 / 2.0)), (int) (long) (15.000 / (0.1875 / 2.0)), (int) (long) (15.750 / (0.1875 / 2.0)), (int) (long) (16.125 / (0.1875 / 2.0)), (int) (long) (16.500 / (0.1875 / 2.0)), (int) (long) (16.875 / (0.1875 / 2.0)), (int) (long) (17.250 / (0.1875 / 2.0)), (int) (long) (17.625 / (0.1875 / 2.0)), (int) (long) (18.000 / (0.1875 / 2.0)),
                (int) (long) (0.000 / (0.1875 / 2.0)), (int) (long) (9.000 / (0.1875 / 2.0)), (int) (long) (12.000 / (0.1875 / 2.0)), (int) (long) (13.875 / (0.1875 / 2.0)), (int) (long) (15.000 / (0.1875 / 2.0)), (int) (long) (16.125 / (0.1875 / 2.0)), (int) (long) (16.875 / (0.1875 / 2.0)), (int) (long) (17.625 / (0.1875 / 2.0)), (int) (long) (18.000 / (0.1875 / 2.0)), (int) (long) (18.750 / (0.1875 / 2.0)), (int) (long) (19.125 / (0.1875 / 2.0)), (int) (long) (19.500 / (0.1875 / 2.0)), (int) (long) (19.875 / (0.1875 / 2.0)), (int) (long) (20.250 / (0.1875 / 2.0)), (int) (long) (20.625 / (0.1875 / 2.0)), (int) (long) (21.000 / (0.1875 / 2.0)));
    }

    public static void oplgen_initialize(int rate) {
        int ratebit = 0;
        int i = 0;
        // defined(OPLGEN_ENVSHIFT)
        double pom = 0;
        double freq = 0;
        if ((double) (rate & 0xffffffffL) > (double) Oplgen_h.OPL_CLOCK / 144.0) {
            ratebit = 0;
        } else if ((double) (rate & 0xffffffffL) > (double) Oplgen_h.OPL_CLOCK / 288.0) {
            ratebit = 1;
        } else {
            ratebit = 2;
        }
        for (i = 0; i < 1 << 10; i++) {
            // defined(OPLGEN_ENVSHIFT)
            pom = (double) (1 << 14) / Libc.pow(10.0, 96.0 / (double) (1 << 10) * (double) ((1 << 10) - i) / 20.0);
            st32(oplcfg + OPLCFG.envtable + i * 4, (int) pom);
        }
        for (i = 0; i < 1 << 10; i++) {
            pom = (double) ((1 << 15) - 1) * Libc.sin((double) 2 * 3.14159265358979323846 * (double) i / (double) (1 << 10));
            st32(oplcfg + OPLCFG.sintable + i * 4, (int) pom);
        }
        for (i = 0; i < 1 << 10; i++) {
            if (3 / (8 * (1 << 10)) < i && i < 4 / (8 * (1 << 10))) {
                st32(oplcfg + OPLCFG.sintable + 4096 + i * 4, 0);
                st32(oplcfg + OPLCFG.sintable + 8192 + i * 4, -ld32(oplcfg + OPLCFG.sintable + i * 4));
            } else if (i > 7 / (8 * (1 << 10))) {
                st32(oplcfg + OPLCFG.sintable + 4096 + i * 4, 0);
                st32(oplcfg + OPLCFG.sintable + 8192 + i * 4, -ld32(oplcfg + OPLCFG.sintable + i * 4));
            } else {
                st32(oplcfg + OPLCFG.sintable + 4096 + i * 4, ld32(oplcfg + OPLCFG.sintable + i * 4));
            }
            st32(oplcfg + OPLCFG.sintable + 8192 + i * 4, ld32(oplcfg + OPLCFG.sintable + i * 4));
        }
        for (i = 0; i < 1 << 10; i++) {
            pom = (double) ((1 << 15) - 1) * Libc.sin((double) 4 * 3.14159265358979323846 * (double) i / (double) (1 << 10));
            if (3 / (8 * (1 << 10)) < i && i < 4 / (8 * (1 << 10))) {
                st32(oplcfg + OPLCFG.sintable + 16384 + i * 4, 0);
            } else if (i > 7 / (8 * (1 << 10))) {
                st32(oplcfg + OPLCFG.sintable + 16384 + i * 4, 0);
            } else {
                st32(oplcfg + OPLCFG.sintable + 16384 + i * 4, (int) pom);
            }
        }
        for (i = 0; i < 1 << 10; i++) {
            if (3 / (8 * (1 << 10)) < i && i < 4 / (8 * (1 << 10))) {
                st32(oplcfg + OPLCFG.sintable + 20480 + i * 4, 0);
                st32(oplcfg + OPLCFG.sintable + 28672 + i * 4, 0);
            } else if (i > 7 / (8 * (1 << 10))) {
                st32(oplcfg + OPLCFG.sintable + 20480 + i * 4, 0);
                st32(oplcfg + OPLCFG.sintable + 28672 + i * 4, 0);
            }
        }
        for (i = 0; i < 1 << 10; i++) {
            pom = Libc.pow((double) ((1 << 10) - 1 - i) / (double) (1 << 10), (double) 8) * (double) (1 << 10);
            st32(oplcfg + OPLCFG.envcurve + i * 4, (int) pom);
            st32(oplcfg + OPLCFG.envcurve + ((1 << 10) + i) * 4, i);
        }
        st32(oplcfg + OPLCFG.envcurve + 8192, 1 << 10);
        st32(oplcfg + OPLCFG.rate, rate);
        st32(oplcfg + OPLCFG.ratebit, ratebit);
        for (i = 0; i < 4; i++) {
            st32(attacktable + i * 4, st32(decaytable + i * 4, 0));
        }
        for (i = 4; i < 64; i++) {
            freq = (double) (1 << 10 << 16 + ratebit) * 72.0 / 64.0;
            if (i < 60) {
                freq *= 1.0 + (double) (i & 3) * 0.25;
            }
            freq *= (double) (1 << (i >> 2) - 1);
            st32(attacktable + i * 4, (int) (freq * 3.0 / (double) 399128));
            st32(decaytable + i * 4, (int) (freq * 2.0 / (double) 5514396));
        }
        st32(attacktable + 248, (1 << 10 << 16) - 1);
        st32(attacktable + 252, (1 << 10 << 16) - 1);
        for (i = 64; i < 94; i++) {
            st32(attacktable + i * 4, ld32(attacktable + 252));
            st32(decaytable + i * 4, ld32(decaytable + 252));
        }
    }

    public static void oplgen_setvol(int vol) {
        st32(oplcfg + OPLCFG.fmvol, Integer.divideUnsigned(vol * 5, 4));
    }

    public static void set_am_vib_egt_ksr_mult(int slot, int value) {
        st8(slot + OPLSLOT.mode, value);
        st8(slot + OPLSLOT.keyscalerate, (value & 0x10) != 0 ? 0 : 2);
        st8(slot + OPLSLOT.multiple, ldu8(multipletable + (value & 0x0f)));
    }

    public static void set_ksl_tl(int slot, int value) {
        int ksl = 0;
        ksl = value >> 6;
        st8(slot + OPLSLOT.keyscalelevel, (ksl != 0 ? 3 - ksl : 31) & 0xff);
        st32(slot + OPLSLOT.totallevel, 0x7f - (value & 0x3f) << 10 - 7);
    }

    public static void set_ar_dr(int slot, int value) {
        int attack = 0;
        int decay1 = 0;
        attack = value >> 4;
        st32(slot + OPLSLOT.attack, value != 0 ? attacktable + (attack << 2) * 4 : nulltable);
        st32(slot + OPLSLOT.env_inc_attack, ld32(ld32(slot + OPLSLOT.attack) + ldu8(slot + OPLSLOT.envratio) * 4));
        if (ldu8(slot + OPLSLOT.env_mode) == Oplgencfg_h.EM_ATTACK) {
            st32(slot + OPLSLOT.env_inc, ld32(slot + OPLSLOT.env_inc_attack));
        }
        decay1 = value & 15;
        st32(slot + OPLSLOT.decay1, decay1 != 0 ? decaytable + (decay1 << 2) * 4 : nulltable);
        st32(slot + OPLSLOT.env_inc_decay1, ld32(ld32(slot + OPLSLOT.decay1) + ldu8(slot + OPLSLOT.envratio) * 4));
        if (ldu8(slot + OPLSLOT.env_mode) == Oplgencfg_h.EM_DECAY1) {
            st32(slot + OPLSLOT.env_inc, ld32(slot + OPLSLOT.env_inc_decay1));
        }
    }

    public static void set_sl_rr(int slot, int value) {
        st32(slot + OPLSLOT.decaylevel, ld32(decayleveltable + (value >> 4) * 4));
        st32(slot + OPLSLOT.release, decaytable + ((value & 15) << 2) * 4 + 8);
        st32(slot + OPLSLOT.env_inc_release, ld32(ld32(slot + OPLSLOT.release) + ldu8(slot + OPLSLOT.envratio) * 4));
        if (ldu8(slot + OPLSLOT.env_mode) == Oplgencfg_h.EM_RELEASE) {
            st32(slot + OPLSLOT.env_inc, ld32(slot + OPLSLOT.env_inc_release));
            if (value == 0xff) {
                st8(slot + OPLSLOT.env_mode, Oplgencfg_h.EM_OFF);
                st32(slot + OPLSLOT.env_cnt, 2 * (1 << 10) << 16);
                st32(slot + OPLSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                st32(slot + OPLSLOT.env_inc, 0);
            }
        }
    }

    public static void set_wavesel(int slot, int value) {
        st32(slot + OPLSLOT.sintable, oplcfg + OPLCFG.sintable + (value & 7) * 4096);
    }

    public static void set_fnumberl(int ch, int value) {
        int blk = 0;
        int fn = 0;
        st32(ch + OPLCH.blkfnum, ld32(ch + OPLCH.blkfnum) & 0x1f00 | value);
        blk = ld32(ch + OPLCH.blkfnum) >>> 10;
        fn = ld32(ch + OPLCH.blkfnum) & 0x3ff;
        st8(ch + OPLCH.kcode, ld32(ch + OPLCH.blkfnum) >>> 9 & 0xff);
        st32(ch + OPLCH.keynote, fn << blk << 21 - 20);
        st32(ch + OPLCH.kslbase, ld32(ksl_tab + (ld32(ch + OPLCH.blkfnum) >>> 6) * 4) << 1);
    }

    public static void set_kon_block_fnumh(int ch, int value) {
        int blk = 0;
        int fn = 0;
        st32(ch + OPLCH.blkfnum, ld32(ch + OPLCH.blkfnum) & 0xff | (value & 0x1f) << 8);
        blk = ld32(ch + OPLCH.blkfnum) >>> 10;
        fn = ld32(ch + OPLCH.blkfnum) & 0x3ff;
        st8(ch + OPLCH.kcode, ld32(ch + OPLCH.blkfnum) >>> 9 & 0xff);
        st32(ch + OPLCH.keynote, fn << blk << 21 - 20);
        st32(ch + OPLCH.kslbase, ld32(ksl_tab + (ld32(ch + OPLCH.blkfnum) >>> 6) * 4) << 1);
    }

    public static void set_fb_cnt(int ch, int value) {
        int feedback = 0;
        feedback = value >> 1 & 7;
        if (feedback != 0) {
            st8(ch + OPLCH.feedback, 8 - feedback & 0xff);
        } else {
            st8(ch + OPLCH.feedback, 0);
        }
        st8(ch + OPLCH.algorithm, value & 1);
    }

    public static void set_algorithm(int oplgen, int ch) {
        int outd = 0;
        outd = oplgen + _OPLGEN.outdc;
        if (ldu8(ch + OPLCH.algorithm) == 0) {
            st32(ch + OPLCH.connect1, oplgen + _OPLGEN.feedback2);
        } else {
            st32(ch + OPLCH.connect1, outd);
        }
        st32(ch + OPLCH.connect2, outd);
    }

    public static void channleupdate(int ch) {
        int slot = 0;
        int i = 0;
        int evr = 0;
        slot = ch + OPLCH.slot;
        for (i = 0; Integer.compareUnsigned(i, 2) < 0; i++, slot += OPLSLOT.SIZEOF) {
            st32(slot + OPLSLOT.totallevel2, ld32(slot + OPLSLOT.totallevel) - (ld32(ch + OPLCH.kslbase) >>> ldu8(slot + OPLSLOT.keyscalelevel)));
            st32(slot + OPLSLOT.freq_inc, ld32(ch + OPLCH.keynote) * ldu8(slot + OPLSLOT.multiple) >>> 1);
            evr = ldu8(ch + OPLCH.kcode) >> ldu8(slot + OPLSLOT.keyscalerate);
            if (ldu8(slot + OPLSLOT.envratio) != evr) {
                st8(slot + OPLSLOT.envratio, evr & 0xff);
                st32(slot + OPLSLOT.env_inc_attack, ld32(ld32(slot + OPLSLOT.attack) + evr * 4));
                st32(slot + OPLSLOT.env_inc_decay1, ld32(ld32(slot + OPLSLOT.decay1) + evr * 4));
                st32(slot + OPLSLOT.env_inc_release, ld32(ld32(slot + OPLSLOT.release) + evr * 4));
            }
        }
    }

    public static void keyon(int oplgen, int ch, int keyon) {
        int i = 0;
        int slot = 0;
        st32(oplgen + _OPLGEN.playing, 1);
        st8(ch + OPLCH.playing, (ldu8(ch + OPLCH.playing) | keyon) & 0xff);
        slot = ch + OPLCH.slot;
        for (i = 0; Integer.compareUnsigned(i, 2) < 0; i++) {
            if ((keyon & 1 << i) != 0) {
                if (ldu8(slot + OPLSLOT.env_mode) <= Oplgencfg_h.EM_RELEASE) {
                    st32(slot + OPLSLOT.freq_cnt, 0);
                    if (i == Oplgencfg_h.OPLSLOT1) {
                        st32(ch + OPLCH.op1fb, 0);
                    }
                    st8(slot + OPLSLOT.env_mode, Oplgencfg_h.EM_ATTACK);
                    st32(slot + OPLSLOT.env_inc, ld32(slot + OPLSLOT.env_inc_attack));
                    st32(slot + OPLSLOT.env_cnt, 0);
                    st32(slot + OPLSLOT.env_end, 1 << 10 << 16);
                }
            } else {
                if (ldu8(slot + OPLSLOT.env_mode) > Oplgencfg_h.EM_RELEASE) {
                    st8(slot + OPLSLOT.env_mode, Oplgencfg_h.EM_RELEASE);
                    if ((ld32(slot + OPLSLOT.env_cnt) & 1 << 10 << 16) == 0) {
                        st32(slot + OPLSLOT.env_cnt, (ld32(oplcfg + OPLCFG.envcurve + (ld32(slot + OPLSLOT.env_cnt) >> 16) * 4) << 16) + (1 << 10 << 16));
                    }
                    st32(slot + OPLSLOT.env_end, 2 * (1 << 10) << 16);
                    st32(slot + OPLSLOT.env_inc, ld32(slot + OPLSLOT.env_inc_release));
                }
            }
            slot += OPLSLOT.SIZEOF;
        }
    }

    public static void rhythmon(int oplgen, int value) {
        st8(oplgen + _OPLGEN.rhythm, value);
        if ((value & 0x20) == 0) {
            value = 0;
        }
        keyon(oplgen, oplgen + _OPLGEN.oplch + 6 * OPLCH.SIZEOF, (value & 0x10) != 0 ? 3 : 0);
        keyon(oplgen, oplgen + _OPLGEN.oplch + 7 * OPLCH.SIZEOF, ((value & 0x01) != 0 ? 1 : 0) | ((value & 0x08) != 0 ? 2 : 0));
        keyon(oplgen, oplgen + _OPLGEN.oplch + 8 * OPLCH.SIZEOF, ((value & 0x04) != 0 ? 1 : 0) | ((value & 0x02) != 0 ? 2 : 0));
    }

    public static void oplgen_reset(int oplgen, int nBaseClock) {
        int ch = 0;
        int i = 0;
        int slot = 0;
        int j = 0;
        Libc.memset(oplgen, 0, _OPLGEN.SIZEOF);
        st32(oplgen + _OPLGEN.noise, 1);
        st32(oplgen + _OPLGEN.calc1024, (int) ((double) (Oplgencfg_h.FMDIV_ENT * (ld32(oplcfg + OPLCFG.rate) << ld32(oplcfg + OPLCFG.ratebit)) & 0xffffffffL) / ((double) (nBaseClock & 0xffffffffL) / 72.0) + 0.5));
        ch = oplgen + _OPLGEN.oplch;
        for (i = 0; Integer.compareUnsigned(i, Oplgen_h.OPLCH_MAX) < 0; i++) {
            st32(ch + OPLCH.keynote, 0);
            slot = ch + OPLCH.slot;
            for (j = 0; Integer.compareUnsigned(j, 2) < 0; j++) {
                st8(slot + OPLSLOT.env_mode, Oplgencfg_h.EM_OFF);
                st32(slot + OPLSLOT.env_cnt, 2 * (1 << 10) << 16);
                st32(slot + OPLSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                st32(slot + OPLSLOT.env_inc, 0);
                st32(slot + OPLSLOT.attack, nulltable);
                st32(slot + OPLSLOT.decay1, nulltable);
                st32(slot + OPLSLOT.release, decaytable);
                slot += OPLSLOT.SIZEOF;
            }
            ch += OPLCH.SIZEOF;
        }
        for (i = 0x20; Integer.compareUnsigned(i, 0xa0) < 0; i++) {
            oplgen_setreg(oplgen, i, 0xff);
        }
        for (i = 0xa0; Integer.compareUnsigned(i, 0x100) < 0; i++) {
            oplgen_setreg(oplgen, i, 0x00);
        }
    }

    public static void setslot(int oplgen, int reg, int value) {
        int nBase = 0;
        int nSlot = 0;
        int ch = 0;
        int slot = 0;
        nBase = reg >>> 3 & 3;
        if (Integer.compareUnsigned(nBase, 3) >= 0) {
            return;
        }
        nSlot = reg & 7;
        if (Integer.compareUnsigned(nSlot, 6) >= 0) {
            return;
        }
        ch = oplgen + _OPLGEN.oplch + nBase * 3 * OPLCH.SIZEOF + Integer.remainderUnsigned(nSlot, 3) * OPLCH.SIZEOF;
        slot = ch + OPLCH.slot + Integer.divideUnsigned(nSlot, 3) * OPLSLOT.SIZEOF;
        switch (reg & 0xe0) {
        case 0x20:
            set_am_vib_egt_ksr_mult(slot, value);
            channleupdate(ch);
            break;
        case 0x40:
            set_ksl_tl(slot, value);
            channleupdate(ch);
            break;
        case 0x60:
            set_ar_dr(slot, value);
            break;
        case 0x80:
            set_sl_rr(slot, value);
            break;
        case 0xe0:
            set_wavesel(slot, value);
            break;
        }
    }

    public static void setch(int oplgen, int reg, int value) {
        int nChannel = 0;
        int ch = 0;
        if (reg == 0xbd) {
            rhythmon(oplgen, value);
            return;
        }
        nChannel = reg & 15;
        if (Integer.compareUnsigned(nChannel, 9) >= 0) {
            return;
        }
        ch = oplgen + _OPLGEN.oplch + nChannel * OPLCH.SIZEOF;
        switch (reg & 0xf0) {
        case 0xa0:
            set_fnumberl(ch, value);
            channleupdate(ch);
            break;
        case 0xb0:
            set_kon_block_fnumh(ch, value);
            channleupdate(ch);
            keyon(oplgen, ch, (value & 0x20) != 0 ? 3 : 0);
            break;
        case 0xc0:
            set_fb_cnt(ch, value);
            set_algorithm(oplgen, ch);
            break;
        }
    }

    public static void oplgen_setreg(int oplgen, int reg, int value) {
        switch (reg & 0xe0) {
        case 0x00:
            break;
        case 0x20:
        case 0x40:
        case 0x60:
        case 0x80:
        case 0xe0:
            setslot(oplgen, reg, value);
            break;
        case 0xa0:
        case 0xc0:
            setch(oplgen, reg, value);
            break;
        }
    }
}

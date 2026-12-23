// ported from np2kai: sound/opngenc.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.OPNCFG;
import vavi.apps.np2kai2.struct.OPNCH;
import vavi.apps.np2kai2.struct.OPNSLOT;
import vavi.apps.np2kai2.struct._OPNGEN;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * opngenc.c
 */
@SuppressWarnings("unused")
public final class Opngenc {

    private Opngenc() {}

    public static final int opncfg = alloc(OPNCFG.SIZEOF, 4);
    public static final int detunetable = alloc(1024, 4);
    public static final int attacktable = alloc(376, 4);
    public static final int decaytable = alloc(376, 4);
    public static final int decayleveltable = alloc(64, 4);
    public static final int multipletable = alloc(16, 4);
    public static final int nulltable = alloc(128, 4);
    public static final int kftable = alloc(16, 4);
    public static final int dttable = alloc(128, 4);
    public static final int extendslot = alloc(16, 4);
    public static final int fmslot = alloc(16, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(decayleveltable, (int) ((double) 0 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 1 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 2 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 3 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 4 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 5 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 6 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 7 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 8 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 9 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 10 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 11 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 12 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 13 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 14 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16), (int) ((double) 31 * (3.0 / (96.0 / (double) (1 << 10)) * (double) (1 << 16))) + (1 << 10 << 16));
        init8(multipletable, 1, 2, 4, 6, 8, 10, 12, 14, 16, 18, 20, 22, 24, 26, 28, 30);
        init8(kftable, 0, 0, 0, 0, 0, 0, 0, 1, 2, 3, 3, 3, 3, 3, 3, 3);
        init8(dttable,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2,
                2, 3, 3, 3, 4, 4, 4, 5, 5, 6, 6, 7, 8, 8, 8, 8,
                1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5,
                5, 6, 6, 7, 8, 8, 9, 10, 11, 12, 13, 14, 16, 16, 16, 16,
                2, 2, 2, 2, 2, 3, 3, 3, 4, 4, 4, 5, 5, 6, 6, 7,
                8, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 20, 22, 22, 22, 22);
        init32(extendslot, 2, 3, 1);
        init32(fmslot, 0, 2, 1, 3);
    }

    public static void opngen_initialize(int rate) {
        int ratebit = 0;
        int i = 0;
        int sft = 0;
        int j = 0;
        double pom = 0;
        int detune = 0;
        double freq = 0;
        if ((double) (rate & 0xffffffffL) > (double) Opngen_h.OPNA_CLOCK / 144.0) {
            ratebit = 0;
        } else if ((double) (rate & 0xffffffffL) > (double) Opngen_h.OPNA_CLOCK / 288.0) {
            ratebit = 1;
        } else {
            ratebit = 2;
        }
        st32(opncfg + OPNCFG.calc1024, (int) ((double) (Opngencfg_h.FMDIV_ENT * (rate << ratebit) & 0xffffffffL) / ((double) Opngen_h.OPNA_CLOCK / 72.0) + 0.5));
        for (i = 0; i < 1 << 10; i++) {
            pom = (double) (1 << 14) / Libc.pow(10.0, 96.0 / (double) (1 << 10) * (double) ((1 << 10) - i) / 20.0);
            st32(opncfg + OPNCFG.envtable + i * 4, (int) pom);
        }
        for (i = 0; i < 1 << 10; i++) {
            pom = (double) ((1 << 15) - 1) * Libc.sin((double) 2 * 3.14159265358979323846 * (double) i / (double) (1 << 10));
            st32(opncfg + OPNCFG.sintable + i * 4, (int) pom);
        }
        for (i = 0; i < 1 << 10; i++) {
            pom = Libc.pow((double) ((1 << 10) - 1 - i) / (double) (1 << 10), (double) 8) * (double) (1 << 10);
            st32(opncfg + OPNCFG.envcurve + i * 4, (int) pom);
            st32(opncfg + OPNCFG.envcurve + ((1 << 10) + i) * 4, i);
        }
        st32(opncfg + OPNCFG.envcurve + 8192, 1 << 10);
        st32(opncfg + OPNCFG.ratebit, ratebit);
        for (i = 0; i < 4; i++) {
            for (j = 0; j < 32; j++) {
                detune = ldu8(dttable + (i * 32 + j));
                sft = (byte) (ratebit + (21 - 20));
                if (sft >= 0) {
                    detune <<= sft;
                } else {
                    detune >>= 0 - sft;
                }
                st32(detunetable + (i + 0) * 128 + j * 4, detune);
                st32(detunetable + (i + 4) * 128 + j * 4, -detune);
            }
        }
        for (i = 0; i < 4; i++) {
            st32(attacktable + i * 4, st32(decaytable + i * 4, 0));
        }
        for (i = 4; i < 64; i++) {
            freq = (double) (1 << 10 << 16 + ratebit) * 72.0 / 64.0;
            if (i < 60) {
                freq *= 1.0 + (double) (i & 3) * 0.25;
            }
            freq *= (double) (1 << (i >> 2) - 1);
            st32(attacktable + i * 4, (int) (freq / (double) 399128));
            st32(decaytable + i * 4, (int) (freq / (double) 5514396));
            if (ld32(attacktable + i * 4) >= 1 << 10 << 16) {
            }
            if (ld32(decaytable + i * 4) >= 1 << 10 << 16) {
            }
        }
        st32(attacktable + 248, (1 << 10 << 16) - 1);
        st32(attacktable + 252, (1 << 10 << 16) - 1);
        for (i = 64; i < 94; i++) {
            st32(attacktable + i * 4, ld32(attacktable + 252));
            st32(decaytable + i * 4, ld32(decaytable + 252));
        }
    }

    public static void opngen_setvol(int vol) {
        st32(opncfg + OPNCFG.fmvol, Integer.divideUnsigned(vol * 5, 4));
    }

    public static void opngen_setVR(int channel, int value) {
        if ((channel & 3) != 0 && value != 0) {
            st32(opncfg + OPNCFG.vr_en, 1 == 1 ? 1 : 0);
            st32(opncfg + OPNCFG.vr_l, (channel & 1) != 0 ? value : 0);
            st32(opncfg + OPNCFG.vr_r, (channel & 2) != 0 ? value : 0);
        } else {
            st32(opncfg + OPNCFG.vr_en, 1 == 0 ? 1 : 0);
        }
    }

    public static void set_algorithm(int opngen, int ch) {
        int outd = 0;
        int outslot = 0;
        outd = opngen + _OPNGEN.outdc;
        if (ldu8(ch + OPNCH.stereo) != 0) {
            switch (ldu8(ch + OPNCH.pan) & 0xc0) {
            case 0x80:
                outd = opngen + _OPNGEN.outdl;
                break;
            case 0x40:
                outd = opngen + _OPNGEN.outdr;
                break;
            }
        }
        switch (ldu8(ch + OPNCH.algorithm)) {
        case 0:
            st32(ch + OPNCH.connect1, opngen + _OPNGEN.feedback2);
            st32(ch + OPNCH.connect2, opngen + _OPNGEN.feedback3);
            st32(ch + OPNCH.connect3, opngen + _OPNGEN.feedback4);
            outslot = 0x08;
            break;
        case 1:
            st32(ch + OPNCH.connect1, opngen + _OPNGEN.feedback3);
            st32(ch + OPNCH.connect2, opngen + _OPNGEN.feedback3);
            st32(ch + OPNCH.connect3, opngen + _OPNGEN.feedback4);
            outslot = 0x08;
            break;
        case 2:
            st32(ch + OPNCH.connect1, opngen + _OPNGEN.feedback4);
            st32(ch + OPNCH.connect2, opngen + _OPNGEN.feedback3);
            st32(ch + OPNCH.connect3, opngen + _OPNGEN.feedback4);
            outslot = 0x08;
            break;
        case 3:
            st32(ch + OPNCH.connect1, opngen + _OPNGEN.feedback2);
            st32(ch + OPNCH.connect2, opngen + _OPNGEN.feedback4);
            st32(ch + OPNCH.connect3, opngen + _OPNGEN.feedback4);
            outslot = 0x08;
            break;
        case 4:
            st32(ch + OPNCH.connect1, opngen + _OPNGEN.feedback2);
            st32(ch + OPNCH.connect2, outd);
            st32(ch + OPNCH.connect3, opngen + _OPNGEN.feedback4);
            outslot = 0x0a;
            break;
        case 5:
            st32(ch + OPNCH.connect1, 0);
            st32(ch + OPNCH.connect2, outd);
            st32(ch + OPNCH.connect3, outd);
            outslot = 0x0e;
            break;
        case 6:
            st32(ch + OPNCH.connect1, opngen + _OPNGEN.feedback2);
            st32(ch + OPNCH.connect2, outd);
            st32(ch + OPNCH.connect3, outd);
            outslot = 0x0e;
            break;
        case 7:
        default:
            st32(ch + OPNCH.connect1, outd);
            st32(ch + OPNCH.connect2, outd);
            st32(ch + OPNCH.connect3, outd);
            outslot = 0x0f;
        }
        st32(ch + OPNCH.connect4, outd);
        st8(ch + OPNCH.outslot, outslot);
    }

    public static void set_dt1_mul(int slot, int value) {
        st32(slot + OPNSLOT.multiple, ldu8(multipletable + (value & 0x0f)));
        st32(slot + OPNSLOT.detune1, detunetable + (value >> 4 & 7) * 128);
    }

    public static void set_tl(int slot, int value) {
        st32(slot + OPNSLOT.totallevel, (~value & 0x007f) << 10 - 7);
    }

    public static void set_ks_ar(int slot, int value) {
        st8(slot + OPNSLOT.keyscalerate, ~value >> 6 & 3);
        value = value & 0x1f;
        st32(slot + OPNSLOT.attack, value != 0 ? attacktable + (value << 1) * 4 : nulltable);
        st32(slot + OPNSLOT.env_inc_attack, ld32(ld32(slot + OPNSLOT.attack) + ldu8(slot + OPNSLOT.envratio) * 4));
        if (ldu8(slot + OPNSLOT.env_mode) == Opngencfg_h.EM_ATTACK) {
            st32(slot + OPNSLOT.env_inc, ld32(slot + OPNSLOT.env_inc_attack));
        }
    }

    public static void set_d1r(int slot, int value) {
        value = value & 0x1f;
        st32(slot + OPNSLOT.decay1, value != 0 ? decaytable + (value << 1) * 4 : nulltable);
        st32(slot + OPNSLOT.env_inc_decay1, ld32(ld32(slot + OPNSLOT.decay1) + ldu8(slot + OPNSLOT.envratio) * 4));
        if (ldu8(slot + OPNSLOT.env_mode) == Opngencfg_h.EM_DECAY1) {
            st32(slot + OPNSLOT.env_inc, ld32(slot + OPNSLOT.env_inc_decay1));
        }
    }

    public static void set_dt2_d2r(int slot, int value) {
        value = value & 0x1f;
        st32(slot + OPNSLOT.decay2, value != 0 ? decaytable + (value << 1) * 4 : nulltable);
        if (ldu8(slot + OPNSLOT.ssgeg1) != 0) {
            st32(slot + OPNSLOT.env_inc_decay2, 0);
        } else {
            st32(slot + OPNSLOT.env_inc_decay2, ld32(ld32(slot + OPNSLOT.decay2) + ldu8(slot + OPNSLOT.envratio) * 4));
        }
        if (ldu8(slot + OPNSLOT.env_mode) == Opngencfg_h.EM_DECAY2) {
            st32(slot + OPNSLOT.env_inc, ld32(slot + OPNSLOT.env_inc_decay2));
        }
    }

    public static void set_d1l_rr(int slot, int value) {
        st32(slot + OPNSLOT.decaylevel, ld32(decayleveltable + (value >> 4) * 4));
        st32(slot + OPNSLOT.release, decaytable + ((value & 0x0f) << 2) * 4 + 8);
        st32(slot + OPNSLOT.env_inc_release, ld32(ld32(slot + OPNSLOT.release) + ldu8(slot + OPNSLOT.envratio) * 4));
        if (ldu8(slot + OPNSLOT.env_mode) == Opngencfg_h.EM_RELEASE) {
            st32(slot + OPNSLOT.env_inc, ld32(slot + OPNSLOT.env_inc_release));
            if (value == 0xff) {
                st8(slot + OPNSLOT.env_mode, Opngencfg_h.EM_OFF);
                st32(slot + OPNSLOT.env_cnt, 2 * (1 << 10) << 16);
                st32(slot + OPNSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                st32(slot + OPNSLOT.env_inc, 0);
            }
        }
    }

    public static void set_ssgeg(int slot, int value) {
        value = value & 0xf;
        if (value == 0xb || value == 0xd) {
            st8(slot + OPNSLOT.ssgeg1, 1);
            st32(slot + OPNSLOT.env_inc_decay2, 0);
        } else {
            st8(slot + OPNSLOT.ssgeg1, 0);
            st32(slot + OPNSLOT.env_inc_decay2, ld32(ld32(slot + OPNSLOT.decay2) + ldu8(slot + OPNSLOT.envratio) * 4));
        }
        if (ldu8(slot + OPNSLOT.env_mode) == Opngencfg_h.EM_DECAY2) {
            st32(slot + OPNSLOT.env_inc, ld32(slot + OPNSLOT.env_inc_decay2));
        }
    }

    public static void channleupdate(int ch) {
        int i = 0;
        int fc = ld32(ch + OPNCH.keynote);
        int kc = ldu8(ch + OPNCH.kcode);
        int evr = 0;
        int slot = 0;
        int s = 0;
        slot = ch + OPNCH.slot;
        if (ldu8(ch + OPNCH.extop) == 0) {
            for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++, slot += OPNSLOT.SIZEOF) {
                st32(slot + OPNSLOT.freq_inc, (fc + ld32(ld32(slot + OPNSLOT.detune1) + kc * 4)) * ld32(slot + OPNSLOT.multiple) >>> 1);
                evr = kc >> ldu8(slot + OPNSLOT.keyscalerate);
                if (ldu8(slot + OPNSLOT.envratio) != evr) {
                    st8(slot + OPNSLOT.envratio, evr & 0xff);
                    st32(slot + OPNSLOT.env_inc_attack, ld32(ld32(slot + OPNSLOT.attack) + evr * 4));
                    st32(slot + OPNSLOT.env_inc_decay1, ld32(ld32(slot + OPNSLOT.decay1) + evr * 4));
                    st32(slot + OPNSLOT.env_inc_decay2, ld32(ld32(slot + OPNSLOT.decay2) + evr * 4));
                    st32(slot + OPNSLOT.env_inc_release, ld32(ld32(slot + OPNSLOT.release) + evr * 4));
                }
            }
        } else {
            for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++, slot += OPNSLOT.SIZEOF) {
                s = ld32(extendslot + i * 4);
                st32(slot + OPNSLOT.freq_inc, (ld32(ch + OPNCH.keynote + s * 4) + ld32(ld32(slot + OPNSLOT.detune1) + ldu8(ch + OPNCH.kcode + s) * 4)) * ld32(slot + OPNSLOT.multiple) >>> 1);
                evr = ldu8(ch + OPNCH.kcode + s) >> ldu8(slot + OPNSLOT.keyscalerate);
                if (ldu8(slot + OPNSLOT.envratio) != evr) {
                    st8(slot + OPNSLOT.envratio, evr & 0xff);
                    st32(slot + OPNSLOT.env_inc_attack, ld32(ld32(slot + OPNSLOT.attack) + evr * 4));
                    st32(slot + OPNSLOT.env_inc_decay1, ld32(ld32(slot + OPNSLOT.decay1) + evr * 4));
                    st32(slot + OPNSLOT.env_inc_decay2, ld32(ld32(slot + OPNSLOT.decay2) + evr * 4));
                    st32(slot + OPNSLOT.env_inc_release, ld32(ld32(slot + OPNSLOT.release) + evr * 4));
                }
            }
        }
    }

    public static void opngen_reset(int opngen) {
        int ch = 0;
        int i = 0;
        int slot = 0;
        int j = 0;
        Libc.memset(opngen, 0, _OPNGEN.SIZEOF);
        st32(opngen + _OPNGEN.playchannels, 3);
        ch = opngen + _OPNGEN.opnch;
        for (i = 0; Integer.compareUnsigned(i, Opngen_h.OPNCH_MAX) < 0; i++) {
            st32(ch + OPNCH.keynote, 0);
            slot = ch + OPNCH.slot;
            for (j = 0; Integer.compareUnsigned(j, 4) < 0; j++) {
                st8(slot + OPNSLOT.env_mode, Opngencfg_h.EM_OFF);
                st32(slot + OPNSLOT.env_cnt, 2 * (1 << 10) << 16);
                st32(slot + OPNSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                st32(slot + OPNSLOT.env_inc, 0);
                st32(slot + OPNSLOT.detune1, detunetable);
                st32(slot + OPNSLOT.attack, nulltable);
                st32(slot + OPNSLOT.decay1, nulltable);
                st32(slot + OPNSLOT.decay2, nulltable);
                st32(slot + OPNSLOT.release, decaytable);
                slot += OPNSLOT.SIZEOF;
            }
            ch += OPNCH.SIZEOF;
        }
        for (i = 0x30; Integer.compareUnsigned(i, 0xc0) < 0; i++) {
            opngen_setreg(opngen, 0, i, 0xff);
            opngen_setreg(opngen, 3, i, 0xff);
        }
    }

    public static void opngen_setcfg(int opngen, int maxch, int flag) {
        int ch = 0;
        int i = 0;
        st32(opngen + _OPNGEN.playchannels, maxch);
        ch = opngen + _OPNGEN.opnch;
        if ((flag & Opngen_h.OPN_CHMASK) == Opngen_h.OPN_STEREO) {
            for (i = 0; Integer.compareUnsigned(i, Opngen_h.OPNCH_MAX) < 0; i++) {
                if ((flag & 1 << i) != 0) {
                    st8(ch + OPNCH.stereo, 1 == 1 ? 1 : 0);
                    set_algorithm(opngen, ch);
                }
                ch += OPNCH.SIZEOF;
            }
        } else {
            for (i = 0; Integer.compareUnsigned(i, Opngen_h.OPNCH_MAX) < 0; i++) {
                if ((flag & 1 << i) != 0) {
                    st8(ch + OPNCH.stereo, 1 == 0 ? 1 : 0);
                    set_algorithm(opngen, ch);
                }
                ch += OPNCH.SIZEOF;
            }
        }
    }

    public static void opngen_setextch(int opngen, int chnum, int data) {
        int ch = 0;
        ch = opngen + _OPNGEN.opnch;
        st8(ch + chnum * OPNCH.SIZEOF + OPNCH.extop, data);
    }

    public static void opngen_setreg(int opngen, int chbase, int reg, int value) {
        int chpos = 0;
        int ch = 0;
        int slot = 0;
        int fn = 0;
        int blk = 0;
        chpos = reg & 3;
        if (chpos == 3) {
            return;
        }
        Sound.sound_sync();
        ch = opngen + _OPNGEN.opnch + chbase * OPNCH.SIZEOF + chpos * OPNCH.SIZEOF;
        if (Integer.compareUnsigned(reg, 0xa0) < 0) {
            slot = ch + OPNCH.slot + ld32(fmslot + (reg >>> 2 & 3) * 4) * OPNSLOT.SIZEOF;
            switch (reg & 0xf0) {
            case 0x30:
                set_dt1_mul(slot, value);
                channleupdate(ch);
                break;
            case 0x40:
                set_tl(slot, value);
                break;
            case 0x50:
                set_ks_ar(slot, value);
                channleupdate(ch);
                break;
            case 0x60:
                set_d1r(slot, value);
                break;
            case 0x70:
                set_dt2_d2r(slot, value);
                channleupdate(ch);
                break;
            case 0x80:
                set_d1l_rr(slot, value);
                break;
            case 0x90:
                set_ssgeg(slot, value);
                channleupdate(ch);
                break;
            }
        } else {
            switch (reg & 0xfc) {
            case 0xa0:
                blk = ldu8(ch + OPNCH.keyfunc) >> 3;
                fn = ((ldu8(ch + OPNCH.keyfunc) & 7) << 8) + value;
                st8(ch + OPNCH.kcode, (blk << 2 | ldu8(kftable + (fn >>> 7))) & 0xff);
                st32(ch + OPNCH.keynote, fn << ld32(opncfg + OPNCFG.ratebit) + blk + 21 - 21);
                channleupdate(ch);
                break;
            case 0xa4:
                st8(ch + OPNCH.keyfunc, value & 0x3f);
                break;
            case 0xa8:
                ch = opngen + _OPNGEN.opnch + chbase * OPNCH.SIZEOF + 2 * OPNCH.SIZEOF;
                blk = ldu8(ch + OPNCH.keyfunc + (chpos + 1)) >> 3;
                fn = ((ldu8(ch + OPNCH.keyfunc + (chpos + 1)) & 7) << 8) + value;
                st8(ch + OPNCH.kcode + (chpos + 1), (blk << 2 | ldu8(kftable + (fn >>> 7))) & 0xff);
                st32(ch + OPNCH.keynote + (chpos + 1) * 4, fn << ld32(opncfg + OPNCFG.ratebit) + blk + 21 - 21);
                channleupdate(ch);
                break;
            case 0xac:
                ch = opngen + _OPNGEN.opnch + chbase * OPNCH.SIZEOF + 2 * OPNCH.SIZEOF;
                st8(ch + OPNCH.keyfunc + (chpos + 1), value & 0x3f);
                break;
            case 0xb0:
                st8(ch + OPNCH.algorithm, value & 7);
                value = value >> 3 & 7;
                if (value != 0) {
                    st8(ch + OPNCH.feedback, 8 - value & 0xff);
                } else {
                    st8(ch + OPNCH.feedback, 0);
                }
                set_algorithm(opngen, ch);
                break;
            case 0xb4:
                st8(ch + OPNCH.pan, value & 0xc0);
                set_algorithm(opngen, ch);
                break;
            }
        }
    }

    public static void opngen_keyon(int opngen, int chnum, int value) {
        int ch = 0;
        int slot = 0;
        int bit = 0;
        int i = 0;
        Sound.sound_sync();
        st32(opngen + _OPNGEN.playing, ld32(opngen + _OPNGEN.playing) + 1);
        ch = opngen + _OPNGEN.opnch + chnum * OPNCH.SIZEOF;
        st8(ch + OPNCH.playing, ldu8(ch + OPNCH.playing) | value >> 4);
        slot = ch + OPNCH.slot;
        bit = 0x10;
        for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
            if ((value & bit) != 0) {
                if (ldu8(slot + OPNSLOT.env_mode) <= Opngencfg_h.EM_RELEASE) {
                    st32(slot + OPNSLOT.freq_cnt, 0);
                    if (i == Opngencfg_h.OPNSLOT1) {
                        st32(ch + OPNCH.op1fb, 0);
                    }
                    st8(slot + OPNSLOT.env_mode, Opngencfg_h.EM_ATTACK);
                    st32(slot + OPNSLOT.env_inc, ld32(slot + OPNSLOT.env_inc_attack));
                    st32(slot + OPNSLOT.env_cnt, 0);
                    st32(slot + OPNSLOT.env_end, 1 << 10 << 16);
                }
            } else {
                if (ldu8(slot + OPNSLOT.env_mode) > Opngencfg_h.EM_RELEASE) {
                    st8(slot + OPNSLOT.env_mode, Opngencfg_h.EM_RELEASE);
                    if ((ld32(slot + OPNSLOT.env_cnt) & 1 << 10 << 16) == 0) {
                        st32(slot + OPNSLOT.env_cnt, (ld32(opncfg + OPNCFG.envcurve + (ld32(slot + OPNSLOT.env_cnt) >> 16) * 4) << 16) + (1 << 10 << 16));
                    }
                    st32(slot + OPNSLOT.env_end, 2 * (1 << 10) << 16);
                    st32(slot + OPNSLOT.env_inc, ld32(slot + OPNSLOT.env_inc_release));
                }
            }
            slot += OPNSLOT.SIZEOF;
            bit = bit << 1 & 0xff;
        }
    }

    public static void opngen_csm(int opngen) {
        opngen_keyon(opngen, 2, 0x02);
        opngen_keyon(opngen, 2, 0xf2);
    }
}

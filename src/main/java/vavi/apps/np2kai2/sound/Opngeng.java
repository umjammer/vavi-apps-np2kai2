// ported from np2kai: sound/opngeng.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.struct.OPNCFG;
import vavi.apps.np2kai2.struct.OPNCH;
import vavi.apps.np2kai2.struct.OPNSLOT;
import vavi.apps.np2kai2.struct._OPNGEN;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * opngeng.c
 */
@SuppressWarnings("unused")
public final class Opngeng {

    private Opngeng() {}

    public static final int fp_opngen_getpcm = fn((Fn.V_III) Opngeng::opngen_getpcm);
    public static final int fp_opngen_getpcmvr = fn((Fn.V_III) Opngeng::opngen_getpcmvr);

    public static void calcratechannel(int opngen, int ch) {
        int envout = 0;
        int opout = 0;
        st32(opngen + _OPNGEN.feedback2, 0);
        st32(opngen + _OPNGEN.feedback3, 0);
        st32(opngen + _OPNGEN.feedback4, 0);
        // SLOT 1
        st32(ch + OPNCH.slot + OPNSLOT.freq_cnt, ld32(ch + OPNCH.slot + OPNSLOT.freq_cnt) + ld32(ch + OPNCH.slot + OPNSLOT.freq_inc));
        st32(ch + OPNCH.slot + OPNSLOT.env_cnt, ld32(ch + OPNCH.slot + OPNSLOT.env_cnt) + ld32(ch + OPNCH.slot + OPNSLOT.env_inc));
        if (ld32(ch + OPNCH.slot + OPNSLOT.env_cnt) >= ld32(ch + OPNCH.slot + OPNSLOT.env_end)) {
            switch (ldu8(ch + OPNCH.slot + OPNSLOT.env_mode)) {
            case Opngencfg_h.EM_ATTACK:
                st8(ch + OPNCH.slot + OPNSLOT.env_mode, Opngencfg_h.EM_DECAY1);
                st32(ch + OPNCH.slot + OPNSLOT.env_cnt, 1 << 10 << 16);
                st32(ch + OPNCH.slot + OPNSLOT.env_end, ld32(ch + OPNCH.slot + OPNSLOT.decaylevel));
                st32(ch + OPNCH.slot + OPNSLOT.env_inc, ld32(ch + OPNCH.slot + OPNSLOT.env_inc_decay1));
                break;
            case Opngencfg_h.EM_DECAY1:
                st8(ch + OPNCH.slot + OPNSLOT.env_mode, Opngencfg_h.EM_DECAY2);
                st32(ch + OPNCH.slot + OPNSLOT.env_cnt, ld32(ch + OPNCH.slot + OPNSLOT.decaylevel));
                st32(ch + OPNCH.slot + OPNSLOT.env_end, 2 * (1 << 10) << 16);
                st32(ch + OPNCH.slot + OPNSLOT.env_inc, ld32(ch + OPNCH.slot + OPNSLOT.env_inc_decay2));
                break;
            case Opngencfg_h.EM_RELEASE:
                st8(ch + OPNCH.slot + OPNSLOT.env_mode, Opngencfg_h.EM_OFF);
            case Opngencfg_h.EM_DECAY2:
                st32(ch + OPNCH.slot + OPNSLOT.env_cnt, 2 * (1 << 10) << 16);
                st32(ch + OPNCH.slot + OPNSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                st32(ch + OPNCH.slot + OPNSLOT.env_inc, 0);
                st8(ch + OPNCH.playing, ldu8(ch + OPNCH.playing) & ~(1 << 0));
                break;
            }
        }
        envout = ld32(ch + OPNCH.slot + OPNSLOT.totallevel) - ld32(Opngenc.opncfg + OPNCFG.envcurve + (ld32(ch + OPNCH.slot + OPNSLOT.env_cnt) >> 16) * 4);
        if (envout >= 0) {
            if (ldu8(ch + OPNCH.feedback) != 0) {
                // with self feed back
                opout = ld32(ch + OPNCH.op1fb);
                st32(ch + OPNCH.op1fb, ld32(Opngenc.opncfg + OPNCFG.sintable + (ld32(ch + OPNCH.slot + OPNSLOT.freq_cnt) + (ld32(ch + OPNCH.op1fb) >> ldu8(ch + OPNCH.feedback) << 21 - (21 + 2 - 2)) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Opngenc.opncfg + OPNCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2));
                opout = opout + ld32(ch + OPNCH.op1fb) >> 1;
            } else {
                // without self feed back
                opout = ld32(Opngenc.opncfg + OPNCFG.sintable + (ld32(ch + OPNCH.slot + OPNSLOT.freq_cnt) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Opngenc.opncfg + OPNCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2);
            }
            // output slot1
            if (ld32(ch + OPNCH.connect1) == 0) {
                st32(opngen + _OPNGEN.feedback2, st32(opngen + _OPNGEN.feedback3, st32(opngen + _OPNGEN.feedback4, opout)));
            } else {
                st32(ld32(ch + OPNCH.connect1), ld32(ld32(ch + OPNCH.connect1)) + opout);
            }
        }
        // SLOT 2
        st32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.freq_cnt, ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.freq_cnt) + ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.freq_inc));
        st32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt) + ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_inc));
        if (ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt) >= ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_end)) {
            switch (ldu8(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_mode)) {
            case Opngencfg_h.EM_ATTACK:
                st8(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_mode, Opngencfg_h.EM_DECAY1);
                st32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, 1 << 10 << 16);
                st32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_end, ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.decaylevel));
                st32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_inc, ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_inc_decay1));
                break;
            case Opngencfg_h.EM_DECAY1:
                st8(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_mode, Opngencfg_h.EM_DECAY2);
                st32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.decaylevel));
                st32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_end, 2 * (1 << 10) << 16);
                st32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_inc, ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_inc_decay2));
                break;
            case Opngencfg_h.EM_RELEASE:
                st8(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_mode, Opngencfg_h.EM_OFF);
            case Opngencfg_h.EM_DECAY2:
                st32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, 2 * (1 << 10) << 16);
                st32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                st32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_inc, 0);
                st8(ch + OPNCH.playing, ldu8(ch + OPNCH.playing) & ~(1 << 1));
                break;
            }
        }
        envout = ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.totallevel) - ld32(Opngenc.opncfg + OPNCFG.envcurve + (ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt) >> 16) * 4);
        if (envout >= 0) {
            st32(ld32(ch + OPNCH.connect2), ld32(ld32(ch + OPNCH.connect2)) + (ld32(Opngenc.opncfg + OPNCFG.sintable + (ld32(ch + OPNCH.slot + 1 * OPNSLOT.SIZEOF + OPNSLOT.freq_cnt) + (ld32(opngen + _OPNGEN.feedback2) << 21 - (21 + 2 - 2)) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Opngenc.opncfg + OPNCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2)));
        }
        // SLOT 3
        st32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.freq_cnt, ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.freq_cnt) + ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.freq_inc));
        st32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt) + ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_inc));
        if (ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt) >= ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_end)) {
            switch (ldu8(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_mode)) {
            case Opngencfg_h.EM_ATTACK:
                st8(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_mode, Opngencfg_h.EM_DECAY1);
                st32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, 1 << 10 << 16);
                st32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_end, ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.decaylevel));
                st32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_inc, ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_inc_decay1));
                break;
            case Opngencfg_h.EM_DECAY1:
                st8(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_mode, Opngencfg_h.EM_DECAY2);
                st32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.decaylevel));
                st32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_end, 2 * (1 << 10) << 16);
                st32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_inc, ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_inc_decay2));
                break;
            case Opngencfg_h.EM_RELEASE:
                st8(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_mode, Opngencfg_h.EM_OFF);
            case Opngencfg_h.EM_DECAY2:
                st32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, 2 * (1 << 10) << 16);
                st32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                st32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_inc, 0);
                st8(ch + OPNCH.playing, ldu8(ch + OPNCH.playing) & ~(1 << 2));
                break;
            }
        }
        envout = ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.totallevel) - ld32(Opngenc.opncfg + OPNCFG.envcurve + (ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt) >> 16) * 4);
        if (envout >= 0) {
            st32(ld32(ch + OPNCH.connect3), ld32(ld32(ch + OPNCH.connect3)) + (ld32(Opngenc.opncfg + OPNCFG.sintable + (ld32(ch + OPNCH.slot + 2 * OPNSLOT.SIZEOF + OPNSLOT.freq_cnt) + (ld32(opngen + _OPNGEN.feedback3) << 21 - (21 + 2 - 2)) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Opngenc.opncfg + OPNCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2)));
        }
        // SLOT 4
        st32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.freq_cnt, ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.freq_cnt) + ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.freq_inc));
        st32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt) + ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_inc));
        if (ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt) >= ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_end)) {
            switch (ldu8(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_mode)) {
            case Opngencfg_h.EM_ATTACK:
                st8(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_mode, Opngencfg_h.EM_DECAY1);
                st32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, 1 << 10 << 16);
                st32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_end, ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.decaylevel));
                st32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_inc, ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_inc_decay1));
                break;
            case Opngencfg_h.EM_DECAY1:
                st8(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_mode, Opngencfg_h.EM_DECAY2);
                st32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.decaylevel));
                st32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_end, 2 * (1 << 10) << 16);
                st32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_inc, ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_inc_decay2));
                break;
            case Opngencfg_h.EM_RELEASE:
                st8(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_mode, Opngencfg_h.EM_OFF);
            case Opngencfg_h.EM_DECAY2:
                st32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt, 2 * (1 << 10) << 16);
                st32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_end, (2 * (1 << 10) << 16) + 1);
                st32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_inc, 0);
                st8(ch + OPNCH.playing, ldu8(ch + OPNCH.playing) & ~(1 << 3));
                break;
            }
        }
        envout = ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.totallevel) - ld32(Opngenc.opncfg + OPNCFG.envcurve + (ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.env_cnt) >> 16) * 4);
        if (envout >= 0) {
            st32(ld32(ch + OPNCH.connect4), ld32(ld32(ch + OPNCH.connect4)) + (ld32(Opngenc.opncfg + OPNCFG.sintable + (ld32(ch + OPNCH.slot + 3 * OPNSLOT.SIZEOF + OPNSLOT.freq_cnt) + (ld32(opngen + _OPNGEN.feedback4) << 21 - (21 + 2 - 2)) >> 21 - 10 & (1 << 10) - 1) * 4) * ld32(Opngenc.opncfg + OPNCFG.envtable + envout * 4) >> 14 + 15 - (21 + 2)));
        }
    }

    public static void opngen_getpcm(int opngen, int pcm, int count) {
        int samp_l = 0;
        int samp_r = 0;
        int playing = 0;
        int i = 0;
        int ch = 0;
        if (ld32(opngen + _OPNGEN.playing) == 0 || count == 0) {
            return;
        }
        do {
            samp_l = ld32(opngen + _OPNGEN.outdl);
            samp_r = ld32(opngen + _OPNGEN.outdr);
            if (ld32(opngen + _OPNGEN.calcremain) < Opngencfg_h.FMDIV_ENT) {
                samp_l *= ld32(opngen + _OPNGEN.calcremain);
                samp_r *= ld32(opngen + _OPNGEN.calcremain);
                st32(opngen + _OPNGEN.calcremain, Opngencfg_h.FMDIV_ENT - ld32(opngen + _OPNGEN.calcremain));
                while (true) {
                    st32(opngen + _OPNGEN.outdc, 0);
                    st32(opngen + _OPNGEN.outdl, 0);
                    st32(opngen + _OPNGEN.outdr, 0);
                    playing = 0;
                    for (i = 0; Integer.compareUnsigned(i, ld32(opngen + _OPNGEN.playchannels)) < 0; i++) {
                        ch = opngen + _OPNGEN.opnch + i * OPNCH.SIZEOF;
                        if ((ldu8(ch + OPNCH.playing) & ldu8(ch + OPNCH.outslot)) != 0) {
                            calcratechannel(opngen, ch);
                            playing++;
                        }
                    }
                    st32(opngen + _OPNGEN.playing, playing);
                    st32(opngen + _OPNGEN.outdl, ld32(opngen + _OPNGEN.outdl) + ld32(opngen + _OPNGEN.outdc));
                    st32(opngen + _OPNGEN.outdr, ld32(opngen + _OPNGEN.outdr) + ld32(opngen + _OPNGEN.outdc));
                    st32(opngen + _OPNGEN.outdl, ld32(opngen + _OPNGEN.outdl) >> Opngencfg_h.FMVOL_SFTBIT);
                    st32(opngen + _OPNGEN.outdr, ld32(opngen + _OPNGEN.outdr) >> Opngencfg_h.FMVOL_SFTBIT);
                    if (ld32(opngen + _OPNGEN.calcremain) > ld32(Opngenc.opncfg + OPNCFG.calc1024)) {
                        st32(opngen + _OPNGEN.calcremain, ld32(opngen + _OPNGEN.calcremain) - ld32(Opngenc.opncfg + OPNCFG.calc1024));
                        samp_l += ld32(opngen + _OPNGEN.outdl) * ld32(Opngenc.opncfg + OPNCFG.calc1024);
                        samp_r += ld32(opngen + _OPNGEN.outdr) * ld32(Opngenc.opncfg + OPNCFG.calc1024);
                    } else {
                        break;
                    }
                }
                samp_l += ld32(opngen + _OPNGEN.outdl) * ld32(opngen + _OPNGEN.calcremain);
                samp_r += ld32(opngen + _OPNGEN.outdr) * ld32(opngen + _OPNGEN.calcremain);
                st32(opngen + _OPNGEN.calcremain, ld32(Opngenc.opncfg + OPNCFG.calc1024) - ld32(opngen + _OPNGEN.calcremain));
            } else {
                samp_l *= Opngencfg_h.FMDIV_ENT;
                samp_r *= Opngencfg_h.FMDIV_ENT;
                st32(opngen + _OPNGEN.calcremain, ld32(opngen + _OPNGEN.calcremain) - Opngencfg_h.FMDIV_ENT);
            }
            // defined(OPNGENX86)
            samp_l >>= 8;
            samp_l *= ld32(Opngenc.opncfg + OPNCFG.fmvol);
            samp_l >>= 21 + 2 + 2 - 16 + Opngencfg_h.FMDIV_BITS + 1 - Opngencfg_h.FMVOL_SFTBIT - 8 + 6;
            st32(pcm, ld32(pcm) + samp_l);
            samp_r >>= 8;
            samp_r *= ld32(Opngenc.opncfg + OPNCFG.fmvol);
            samp_r >>= 21 + 2 + 2 - 16 + Opngencfg_h.FMDIV_BITS + 1 - Opngencfg_h.FMVOL_SFTBIT - 8 + 6;
            st32(pcm + 4, ld32(pcm + 4) + samp_r);
            // defined(OPNGENX86)
            pcm += 8;
        } while (--count != 0);
    }

    public static void opngen_getpcmvr(int opngen, int pcm, int count) {
        int samp_l = 0;
        int samp_r = 0;
        int playing = 0;
        int i = 0;
        int ch = 0;
        if (ld32(opngen + _OPNGEN.playing) == 0 || count == 0) {
            return;
        }
        do {
            samp_l = ld32(opngen + _OPNGEN.outdl);
            samp_r = ld32(opngen + _OPNGEN.outdr);
            if (ld32(opngen + _OPNGEN.calcremain) < Opngencfg_h.FMDIV_ENT) {
                samp_l *= ld32(opngen + _OPNGEN.calcremain);
                samp_r *= ld32(opngen + _OPNGEN.calcremain);
                st32(opngen + _OPNGEN.calcremain, Opngencfg_h.FMDIV_ENT - ld32(opngen + _OPNGEN.calcremain));
                while (true) {
                    st32(opngen + _OPNGEN.outdc, 0);
                    st32(opngen + _OPNGEN.outdl, 0);
                    st32(opngen + _OPNGEN.outdr, 0);
                    playing = 0;
                    for (i = 0; Integer.compareUnsigned(i, ld32(opngen + _OPNGEN.playchannels)) < 0; i++) {
                        ch = opngen + _OPNGEN.opnch + i * OPNCH.SIZEOF;
                        if ((ldu8(ch + OPNCH.playing) & ldu8(ch + OPNCH.outslot)) != 0) {
                            calcratechannel(opngen, ch);
                            playing++;
                        }
                    }
                    st32(opngen + _OPNGEN.playing, playing);
                    if (ld32(Opngenc.opncfg + OPNCFG.vr_en) != 0) {
                        int tmpl = 0;
                        int tmpr = 0;
                        tmpl = ld32(opngen + _OPNGEN.outdl) * ld32(Opngenc.opncfg + OPNCFG.vr_l);
                        tmpr = ld32(opngen + _OPNGEN.outdr) * ld32(Opngenc.opncfg + OPNCFG.vr_r);
                        st32(opngen + _OPNGEN.outdl, ld32(opngen + _OPNGEN.outdl) + ((tmpr >> 5) + (tmpl >> 7)));
                        st32(opngen + _OPNGEN.outdr, ld32(opngen + _OPNGEN.outdr) + ((tmpl >> 5) + (tmpr >> 7)));
                    }
                    st32(opngen + _OPNGEN.outdl, ld32(opngen + _OPNGEN.outdl) + ld32(opngen + _OPNGEN.outdc));
                    st32(opngen + _OPNGEN.outdr, ld32(opngen + _OPNGEN.outdr) + ld32(opngen + _OPNGEN.outdc));
                    st32(opngen + _OPNGEN.outdl, ld32(opngen + _OPNGEN.outdl) >> Opngencfg_h.FMVOL_SFTBIT);
                    st32(opngen + _OPNGEN.outdr, ld32(opngen + _OPNGEN.outdr) >> Opngencfg_h.FMVOL_SFTBIT);
                    if (ld32(opngen + _OPNGEN.calcremain) > ld32(Opngenc.opncfg + OPNCFG.calc1024)) {
                        samp_l += ld32(opngen + _OPNGEN.outdl) * ld32(Opngenc.opncfg + OPNCFG.calc1024);
                        samp_r += ld32(opngen + _OPNGEN.outdr) * ld32(Opngenc.opncfg + OPNCFG.calc1024);
                        st32(opngen + _OPNGEN.calcremain, ld32(opngen + _OPNGEN.calcremain) - ld32(Opngenc.opncfg + OPNCFG.calc1024));
                    } else {
                        break;
                    }
                }
                samp_l += ld32(opngen + _OPNGEN.outdl) * ld32(opngen + _OPNGEN.calcremain);
                samp_r += ld32(opngen + _OPNGEN.outdr) * ld32(opngen + _OPNGEN.calcremain);
            } else {
                samp_l *= Opngencfg_h.FMDIV_ENT;
                samp_r *= Opngencfg_h.FMDIV_ENT;
                st32(opngen + _OPNGEN.calcremain, ld32(opngen + _OPNGEN.calcremain) - Opngencfg_h.FMDIV_ENT);
            }
            // defined(OPNGENX86)
            samp_l >>= 8;
            samp_l *= ld32(Opngenc.opncfg + OPNCFG.fmvol);
            samp_l >>= 21 + 2 + 2 - 16 + Opngencfg_h.FMDIV_BITS + 1 - Opngencfg_h.FMVOL_SFTBIT - 8 + 6;
            st32(pcm, ld32(pcm) + samp_l);
            samp_r >>= 8;
            samp_r *= ld32(Opngenc.opncfg + OPNCFG.fmvol);
            samp_r >>= 21 + 2 + 2 - 16 + Opngencfg_h.FMDIV_BITS + 1 - Opngencfg_h.FMVOL_SFTBIT - 8 + 6;
            st32(pcm + 4, ld32(pcm + 4) + samp_r);
            // defined(OPNGENX86)
            st32(opngen + _OPNGEN.calcremain, ld32(Opngenc.opncfg + OPNCFG.calc1024) - ld32(opngen + _OPNGEN.calcremain));
            pcm += 8;
        } while (--count != 0);
    }
}

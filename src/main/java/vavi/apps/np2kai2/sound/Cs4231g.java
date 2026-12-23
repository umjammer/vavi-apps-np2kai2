// ported from np2kai: sound/cs4231g.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CS4231REG;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._CS4231;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cs4231g.c
 */
@SuppressWarnings("unused")
public final class Cs4231g {

    private Cs4231g() {}

    public static int cs4231_DACvolume_L = 1024;
    public static int cs4231_DACvolume_R = 1024;
    public static int cs4231_DACvolumereg_L = 0xff;
    public static int cs4231_DACvolumereg_R = 0xff;
    public static final int cs4231fn = alloc(64, 4);
    public static int cs4231_getpcm_lastPlaybackEnable = 0;

    public static final int fp_cs4231_getpcm = fn((Fn.V_III) Cs4231g::cs4231_getpcm);
    public static final int fp_nomake = fn((Fn.V_III) Cs4231g::nomake);
    public static final int fp_pcm16m = fn((Fn.V_III) Cs4231g::pcm16m);
    public static final int fp_pcm16m_ex = fn((Fn.V_III) Cs4231g::pcm16m_ex);
    public static final int fp_pcm16s = fn((Fn.V_III) Cs4231g::pcm16s);
    public static final int fp_pcm16s_ex = fn((Fn.V_III) Cs4231g::pcm16s_ex);
    public static final int fp_pcm8m = fn((Fn.V_III) Cs4231g::pcm8m);
    public static final int fp_pcm8s = fn((Fn.V_III) Cs4231g::pcm8s);

    /** initial values of the static data */
    public static void init_() {
        init32(cs4231fn, fp_pcm8m, fp_pcm8s, fp_nomake, fp_nomake, fp_pcm16m_ex, fp_pcm16s_ex, fp_nomake, fp_nomake, fp_nomake, fp_nomake, fp_nomake, fp_nomake, fp_pcm16m, fp_pcm16s, fp_nomake, fp_nomake);
    }

    /**
     * 8bit モノラル
     */
    public static void pcm8m(int cs, int pcm, int count) {
        int leng = 0;
        int pos12 = 0;
        int fract = 0;
        int samppos = 0;
        int ptr1 = 0;
        int ptr2 = 0;
        int samp1 = 0;
        int samp2 = 0;
        leng = ld32(cs + _CS4231.bufdatas) >>> 0;
        if (leng == 0) {
            return;
        }
        pos12 = ld32(cs + _CS4231.pos12);
        do {
            samppos = pos12 >>> 12;
            if (Integer.compareUnsigned(leng, samppos) <= 0) {
                break;
            }
            fract = pos12 & (1 << 12) - 1;
            ptr1 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 0) + 0 & Cs4231_h.CS4231_BUFMASK);
            ptr2 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 0) + 1 & Cs4231_h.CS4231_BUFMASK);
            samp1 = ldu8(ptr1) - 0x80 << 8;
            samp2 = ldu8(ptr2) - 0x80 << 8;
            samp1 += (samp2 - samp1) * fract >> 12;
            st32(pcm, ld32(pcm) + (samp1 * cs4231_DACvolume_L * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            st32(pcm + 4, ld32(pcm + 4) + (samp1 * cs4231_DACvolume_R * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            pcm += 8;
            pos12 += ld32(cs + _CS4231.step12);
        } while (--count != 0);
        leng = Integer.compareUnsigned(leng, pos12 >>> 12) < 0 ? leng : pos12 >>> 12;
        st32(cs + _CS4231.bufdatas, ld32(cs + _CS4231.bufdatas) - (leng << 0));
        st32(cs + _CS4231.bufpos, ld32(cs + _CS4231.bufpos) + (leng << 0) & Cs4231_h.CS4231_BUFMASK);
        st32(cs + _CS4231.pos12, pos12 & (1 << 12) - 1);
    }

    /**
     * 8bit ステレオ
     */
    public static void pcm8s(int cs, int pcm, int count) {
        int leng = 0;
        int pos12 = 0;
        int fract = 0;
        int samppos = 0;
        int ptr1 = 0;
        int ptr2 = 0;
        int samp1 = 0;
        int samp2 = 0;
        leng = ld32(cs + _CS4231.bufdatas) >>> 1;
        if (leng == 0) {
            return;
        }
        pos12 = ld32(cs + _CS4231.pos12);
        do {
            samppos = pos12 >>> 12;
            if (Integer.compareUnsigned(leng, samppos) <= 0) {
                break;
            }
            fract = pos12 & (1 << 12) - 1;
            ptr1 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 1) + 0 & Cs4231_h.CS4231_BUFMASK);
            ptr2 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 1) + 2 & Cs4231_h.CS4231_BUFMASK);
            samp1 = ldu8(ptr1) - 0x80 << 8;
            samp2 = ldu8(ptr2) - 0x80 << 8;
            samp1 += (samp2 - samp1) * fract >> 12;
            st32(pcm, ld32(pcm) + (samp1 * cs4231_DACvolume_L * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            samp1 = ldu8(ptr1 + 1) - 0x80 << 8;
            samp2 = ldu8(ptr2 + 1) - 0x80 << 8;
            samp1 += (samp2 - samp1) * fract >> 12;
            st32(pcm + 4, ld32(pcm + 4) + (samp1 * cs4231_DACvolume_R * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            pcm += 8;
            pos12 += ld32(cs + _CS4231.step12);
        } while (--count != 0);
        leng = Integer.compareUnsigned(leng, pos12 >>> 12) < 0 ? leng : pos12 >>> 12;
        st32(cs + _CS4231.bufdatas, ld32(cs + _CS4231.bufdatas) - (leng << 1));
        st32(cs + _CS4231.bufpos, ld32(cs + _CS4231.bufpos) + (leng << 1) & Cs4231_h.CS4231_BUFMASK);
        st32(cs + _CS4231.pos12, pos12 & (1 << 12) - 1);
    }

    /**
     * 16bit モノラル
     */
    public static void pcm16m(int cs, int pcm, int count) {
        int leng = 0;
        int pos12 = 0;
        int fract = 0;
        int samppos = 0;
        int ptr1 = 0;
        int ptr2 = 0;
        int samp1 = 0;
        int samp2 = 0;
        leng = ld32(cs + _CS4231.bufdatas) >>> 1;
        if (leng == 0) {
            return;
        }
        pos12 = ld32(cs + _CS4231.pos12);
        do {
            samppos = pos12 >>> 12;
            if (Integer.compareUnsigned(leng, samppos) <= 0) {
                break;
            }
            fract = pos12 & (1 << 12) - 1;
            ptr1 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 1) + 0 & Cs4231_h.CS4231_BUFMASK);
            ptr2 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 1) + 2 & Cs4231_h.CS4231_BUFMASK);
            samp1 = ((byte) ldu8(ptr1) << 8) + ldu8(ptr1 + 1);
            samp2 = ((byte) ldu8(ptr2) << 8) + ldu8(ptr2 + 1);
            samp1 += (samp2 - samp1) * fract >> 12;
            st32(pcm, ld32(pcm) + (samp1 * cs4231_DACvolume_L * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            st32(pcm + 4, ld32(pcm + 4) + (samp1 * cs4231_DACvolume_R * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            pcm += 8;
            pos12 += ld32(cs + _CS4231.step12);
        } while (--count != 0);
        leng = Integer.compareUnsigned(leng, pos12 >>> 12) < 0 ? leng : pos12 >>> 12;
        st32(cs + _CS4231.bufdatas, ld32(cs + _CS4231.bufdatas) - (leng << 1));
        st32(cs + _CS4231.bufpos, ld32(cs + _CS4231.bufpos) + (leng << 1) & Cs4231_h.CS4231_BUFMASK);
        st32(cs + _CS4231.pos12, pos12 & (1 << 12) - 1);
    }

    /**
     * 16bit ステレオ
     */
    public static void pcm16s(int cs, int pcm, int count) {
        int leng = 0;
        int pos12 = 0;
        int fract = 0;
        int samppos = 0;
        int ptr1 = 0;
        int ptr2 = 0;
        int samp1 = 0;
        int samp2 = 0;
        leng = ld32(cs + _CS4231.bufdatas) >>> 2;
        if (leng == 0) {
            return;
        }
        pos12 = ld32(cs + _CS4231.pos12);
        do {
            samppos = pos12 >>> 12;
            if (Integer.compareUnsigned(leng, samppos) <= 0) {
                break;
            }
            fract = pos12 & (1 << 12) - 1;
            ptr1 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 2) + 0 & Cs4231_h.CS4231_BUFMASK);
            ptr2 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 2) + 4 & Cs4231_h.CS4231_BUFMASK);
            samp1 = ((byte) ldu8(ptr1) << 8) + ldu8(ptr1 + 1);
            samp2 = ((byte) ldu8(ptr2) << 8) + ldu8(ptr2 + 1);
            samp1 += (samp2 - samp1) * fract >> 12;
            st32(pcm, ld32(pcm) + (samp1 * cs4231_DACvolume_L * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            samp1 = ((byte) ldu8(ptr1 + 2) << 8) + ldu8(ptr1 + 3);
            samp2 = ((byte) ldu8(ptr2 + 2) << 8) + ldu8(ptr2 + 3);
            samp1 += (samp2 - samp1) * fract >> 12;
            st32(pcm + 4, ld32(pcm + 4) + (samp1 * cs4231_DACvolume_R * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            pcm += 8;
            pos12 += ld32(cs + _CS4231.step12);
        } while (--count != 0);
        leng = Integer.compareUnsigned(leng, pos12 >>> 12) < 0 ? leng : pos12 >>> 12;
        st32(cs + _CS4231.bufdatas, ld32(cs + _CS4231.bufdatas) - (leng << 2));
        st32(cs + _CS4231.bufpos, ld32(cs + _CS4231.bufpos) + (leng << 2) & Cs4231_h.CS4231_BUFMASK);
        st32(cs + _CS4231.pos12, pos12 & (1 << 12) - 1);
    }

    /**
     * 16bit モノラル(little endian)
     */
    public static void pcm16m_ex(int cs, int pcm, int count) {
        int leng = 0;
        int pos12 = 0;
        int fract = 0;
        int samppos = 0;
        int ptr1 = 0;
        int ptr2 = 0;
        int samp1 = 0;
        int samp2 = 0;
        leng = ld32(cs + _CS4231.bufdatas) >>> 1;
        if (leng == 0) {
            return;
        }
        pos12 = ld32(cs + _CS4231.pos12);
        do {
            samppos = pos12 >>> 12;
            if (Integer.compareUnsigned(leng, samppos) <= 0) {
                break;
            }
            fract = pos12 & (1 << 12) - 1;
            ptr1 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 1) + 0 & Cs4231_h.CS4231_BUFMASK);
            ptr2 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 1) + 2 & Cs4231_h.CS4231_BUFMASK);
            samp1 = ((byte) ldu8(ptr1 + 1) << 8) + ldu8(ptr1);
            samp2 = ((byte) ldu8(ptr2 + 1) << 8) + ldu8(ptr2);
            samp1 += (samp2 - samp1) * fract >> 12;
            st32(pcm, ld32(pcm) + (samp1 * cs4231_DACvolume_L * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            st32(pcm + 4, ld32(pcm + 4) + (samp1 * cs4231_DACvolume_R * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            pcm += 8;
            pos12 += ld32(cs + _CS4231.step12);
        } while (--count != 0);
        leng = Integer.compareUnsigned(leng, pos12 >>> 12) < 0 ? leng : pos12 >>> 12;
        st32(cs + _CS4231.bufdatas, ld32(cs + _CS4231.bufdatas) - (leng << 1));
        st32(cs + _CS4231.bufpos, ld32(cs + _CS4231.bufpos) + (leng << 1) & Cs4231_h.CS4231_BUFMASK);
        st32(cs + _CS4231.pos12, pos12 & (1 << 12) - 1);
    }

    /**
     * 16bit ステレオ(little endian)
     */
    public static void pcm16s_ex(int cs, int pcm, int count) {
        int leng = 0;
        int pos12 = 0;
        int fract = 0;
        int samppos = 0;
        int ptr1 = 0;
        int ptr2 = 0;
        int samp1 = 0;
        int samp2 = 0;
        leng = ld32(cs + _CS4231.bufdatas) >>> 2;
        if (leng == 0) {
            return;
        }
        pos12 = ld32(cs + _CS4231.pos12);
        do {
            samppos = pos12 >>> 12;
            if (Integer.compareUnsigned(leng, samppos) <= 0) {
                break;
            }
            fract = pos12 & (1 << 12) - 1;
            ptr1 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 2) + 0 & Cs4231_h.CS4231_BUFMASK);
            ptr2 = cs + _CS4231.buffer + (ld32(cs + _CS4231.bufpos) + (samppos << 2) + 4 & Cs4231_h.CS4231_BUFMASK);
            samp1 = ((byte) ldu8(ptr1 + 1) << 8) + ldu8(ptr1);
            samp2 = ((byte) ldu8(ptr2 + 1) << 8) + ldu8(ptr2);
            samp1 += (samp2 - samp1) * fract >> 12;
            st32(pcm, ld32(pcm) + (samp1 * cs4231_DACvolume_L * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            samp1 = ((byte) ldu8(ptr1 + 3) << 8) + ldu8(ptr1 + 2);
            samp2 = ((byte) ldu8(ptr2 + 3) << 8) + ldu8(ptr2 + 2);
            samp1 += (samp2 - samp1) * fract >> 12;
            st32(pcm + 4, ld32(pcm + 4) + (samp1 * cs4231_DACvolume_R * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) >> 15));
            pcm += 8;
            pos12 += ld32(cs + _CS4231.step12);
        } while (--count != 0);
        leng = Integer.compareUnsigned(leng, pos12 >>> 12) < 0 ? leng : pos12 >>> 12;
        st32(cs + _CS4231.bufdatas, ld32(cs + _CS4231.bufdatas) - (leng << 2));
        st32(cs + _CS4231.bufpos, ld32(cs + _CS4231.bufpos) + (leng << 2) & Cs4231_h.CS4231_BUFMASK);
        st32(cs + _CS4231.pos12, pos12 & (1 << 12) - 1);
    }

    public static void nomake(int cs, int pcm, int count) {
    }

    public static void cs4231_getpcm(int cs, int pcm, int count) {
        if (((ldu8(cs + _CS4231.reg + CS4231REG.iface) & 1) != 0 || Cs4231c.cs4231_bufdelaycounter > 0) && count != 0) {
            // CS4231内蔵ボリューム
            if (cs4231_DACvolumereg_L != ldu8(cs + _CS4231.reg + CS4231REG.dac_l)) {
                cs4231_DACvolumereg_L = ldu8(cs + _CS4231.reg + CS4231REG.dac_l);
                if ((ldu8(cs + _CS4231.reg + CS4231REG.dac_l) & 0x80) != 0) {
                    // DAC L Mute
                    cs4231_DACvolume_L = 0;
                } else {
                    cs4231_DACvolume_L = (int) (Libc.pow((double) 10, -1.5 * (double) (cs4231_DACvolumereg_L & 0x3f) / 20.0) * (double) 1024);
                }
            }
            if (cs4231_DACvolumereg_R != ldu8(cs + _CS4231.reg + CS4231REG.dac_r)) {
                cs4231_DACvolumereg_R = ldu8(cs + _CS4231.reg + CS4231REG.dac_r);
                if ((ldu8(cs + _CS4231.reg + CS4231REG.dac_r) & 0x80) != 0) {
                    // DAC R Mute
                    cs4231_DACvolume_R = 0;
                } else {
                    cs4231_DACvolume_R = (int) (Libc.pow((double) 10, -1.5 * (double) (cs4231_DACvolumereg_R & 0x3f) / 20.0) * (double) 1024);
                }
            }
            // 再生用バッファに送る
            Fn.V_III(ld32(cs4231fn + (ldu8(cs + _CS4231.reg + CS4231REG.datafmt) >> 4) * 4)).call(cs, pcm, count);
            // PIO play enable
            if ((ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.iface) & 1 << 6) != 0) {
                if (Integer.compareUnsigned(Integer.divideUnsigned(ld32(Fmboard.cs4231 + _CS4231.bufsize), 2), ld32(Fmboard.cs4231 + _CS4231.bufdatas)) < 0) {
                    st8(Fmboard.cs4231 + _CS4231.intflag, ldu8(Fmboard.cs4231 + _CS4231.intflag) & ~(1 << 1));
                } else {
                    st8(Fmboard.cs4231 + _CS4231.intflag, ldu8(Fmboard.cs4231 + _CS4231.intflag) | 1 << 1);
                }
            }
            // Playback Enableがローになってもバッファのディレイ分は再生する
            if ((ldu8(cs + _CS4231.reg + CS4231REG.iface) & 1) != 0) {
                Cs4231c.cs4231_bufdelaycounter = 0;
                cs4231_getpcm_lastPlaybackEnable = 1;
            } else {
                if (cs4231_getpcm_lastPlaybackEnable != 0) {
                    Cs4231c.cs4231_bufdelaycounter = ld32(cs + _CS4231.bufdatas);
                } else if (ld32(cs + _CS4231.bufdatas) == 0) {
                    Cs4231c.cs4231_bufdelaycounter = 0;
                } else {
                    Cs4231c.cs4231_bufdelaycounter--;
                }
                cs4231_getpcm_lastPlaybackEnable = 0;
            }
        }
    }
}

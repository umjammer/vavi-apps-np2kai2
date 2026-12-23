// ported from np2kai: sound/ct1741g.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.cbus.Ct1745io_h;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.CT1741_PLAYINFO;
import vavi.apps.np2kai2.struct.CT1741_PLAYINFO_PIO;
import vavi.apps.np2kai2.struct.DMA_INFO;
import vavi.apps.np2kai2.struct.DSP_INFO;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.SB16;
import vavi.apps.np2kai2.struct.SOUNDCFG;
import vavi.apps.np2kai2.struct._DMACH;
import vavi.apps.np2kai2.struct._DMACH_anon;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ct1741g.c
 */
@SuppressWarnings("unused")
public final class Ct1741g {

    private Ct1741g() {}

    /**
     * 各再生モードのアライメント
     */
    public static final int CT1741_BUF_ALIGN = alloc(64, 4);
    /**
     * 再生用情報
     */
    public static final int ct1741_playinfo = alloc(CT1741_PLAYINFO.SIZEOF, 4);
    /**
     * エミュレータ側の再生サンプリングレート
     */
    public static int ct1741_rate = 44100;
    /**
     * サンプリングレート変換用
     */
    public static double sample_rem;
    public static final int ct1741fn = alloc(64, 4);
    public static int ct1741_getpcm_lastplayfn;

    public static final int fp_Spcm16m = fn((Fn.V_III) Ct1741g::Spcm16m);
    public static final int fp_Spcm16s = fn((Fn.V_III) Ct1741g::Spcm16s);
    public static final int fp_ct1741_getpcm = fn((Fn.V_III) Ct1741g::ct1741_getpcm);
    public static final int fp_nomake = fn((Fn.V_III) Ct1741g::nomake);
    public static final int fp_pcm8m = fn((Fn.V_III) Ct1741g::pcm8m);
    public static final int fp_pcm8mPIO = fn((Fn.V_III) Ct1741g::pcm8mPIO);
    public static final int fp_pcm8s = fn((Fn.V_III) Ct1741g::pcm8s);

    /** initial values of the static data */
    public static void init_() {
        init32(CT1741_BUF_ALIGN, 1, 1, 1, 1, 1, 2, 1, 1, 1, 1, 1, 2, 2, 4, 1, 1);
        sample_rem = (double) 0;
        init32(ct1741fn, fp_nomake, fp_nomake, fp_nomake, fp_pcm8m, fp_pcm8m, fp_Spcm16m, fp_nomake, fp_nomake, fp_nomake, fp_nomake, fp_nomake, fp_pcm8s, fp_pcm8s, fp_Spcm16s, fp_nomake, fp_nomake);
        ct1741_getpcm_lastplayfn = fp_nomake;
    }

    /**
     * PIO 8bit モノラル
     */
    public static void pcm8mPIO(int ct, int pcm, int count) {
        int leng = 0;
        int samppos = 0;
        int ptr1 = 0;
        int ptr2 = 0;
        int samp1 = 0;
        int samp2 = 0;
        int i = 0;
        int samplen_dst = ld32(Sound.soundcfg + SOUNDCFG.rate);
        int samplen_src = ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq);
        double sample_srclenf = sample_rem + (double) (count & 0xffffffffL) * (double) samplen_src / (double) samplen_dst;
        int sample_srclen = (int) sample_srclenf;
        sample_rem = sample_srclenf - (double) sample_srclen;
        leng = ld32(ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufdatas);
        if (leng == 0) {
            return;
        }
        for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
            samppos = i * samplen_src / samplen_dst;
            if (Integer.compareUnsigned(samppos, leng) >= 0) {
                break;
            }
            ptr1 = ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.buffer + (ld32(ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufpos) + samppos + 0 & 16384 - 1);
            ptr2 = ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.buffer + (ld32(ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufpos) + samppos + 0 & 16384 - 1);
            samp1 = ldu8(ptr1) - 0x80 << 8;
            samp2 = ldu8(ptr2) - 0x80 << 8;
            // samp1 += ((samp2 - samp1) * fract) >> 12;
            st32(pcm, ld32(pcm) + (samp1 * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * ld32(Fmboard.g_sb16 + SB16.mixregexp + 200) / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 192) >> 13));
            st32(pcm + 4, ld32(pcm + 4) + (samp1 * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * ld32(Fmboard.g_sb16 + SB16.mixregexp + 204) / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 196) >> 13));
            pcm += 8;
        }
        leng = Integer.compareUnsigned(leng, sample_srclen) < 0 ? leng : sample_srclen;
        st32(ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufdatas, ld32(ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufdatas) - leng);
        st32(ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufpos, ld32(ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufpos) + leng & 16384 - 1);
        if (ld32(ct1741_playinfo + CT1741_PLAYINFO.pio + CT1741_PLAYINFO_PIO.bufdatas) < 16384 / 2) {
            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
        }
        if (Integer.compareUnsigned(ld32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem), leng) < 0) {
            st32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
        } else {
            st32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, ld32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem) - leng);
        }
    }

    /**
     * 8bit モノラル
     */
    public static void pcm8m(int ct, int pcm, int count) {
        int leng = 0;
        int samppos = 0;
        int ptr1 = 0;
        int ptr2 = 0;
        int samp1 = 0;
        int samp2 = 0;
        int i = 0;
        int samplen_dst = ld32(Sound.soundcfg + SOUNDCFG.rate);
        int samplen_src = ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq);
        double sample_srclenf = sample_rem + (double) (count & 0xffffffffL) * (double) samplen_src / (double) samplen_dst;
        int sample_srclen = (int) sample_srclenf;
        sample_rem = sample_srclenf - (double) sample_srclen;
        leng = ld32(ct + DMA_INFO.bufdatas);
        if (leng == 0) {
            return;
        }
        for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
            samppos = i * samplen_src / samplen_dst;
            if (Integer.compareUnsigned(samppos, leng) >= 0) {
                break;
            }
            ptr1 = ct + DMA_INFO.buffer + (ld32(ct + DMA_INFO.bufpos) + samppos + 0 & 1024 - 1);
            ptr2 = ct + DMA_INFO.buffer + (ld32(ct + DMA_INFO.bufpos) + samppos + 0 & 1024 - 1);
            samp1 = ldu8(ptr1) - 0x80 << 8;
            samp2 = ldu8(ptr2) - 0x80 << 8;
            // samp1 += ((samp2 - samp1) * fract) >> 12;
            st32(pcm, ld32(pcm) + (samp1 * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * ld32(Fmboard.g_sb16 + SB16.mixregexp + 200) / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 192) >> 13));
            st32(pcm + 4, ld32(pcm + 4) + (samp1 * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * ld32(Fmboard.g_sb16 + SB16.mixregexp + 204) / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 196) >> 13));
            pcm += 8;
        }
        leng = Integer.compareUnsigned(leng, sample_srclen) < 0 ? leng : sample_srclen;
        st32(ct + DMA_INFO.bufdatas, ld32(ct + DMA_INFO.bufdatas) - leng);
        st32(ct + DMA_INFO.bufpos, ld32(ct + DMA_INFO.bufpos) + leng & 1024 - 1);
        if (Integer.compareUnsigned(ld32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem), leng) < 0) {
            st32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
        } else {
            st32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, ld32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem) - leng);
        }
    }

    /**
     * 8bit ステレオ
     */
    public static void pcm8s(int ct, int pcm, int count) {
        int leng = 0;
        int samppos = 0;
        int ptr1 = 0;
        int ptr2 = 0;
        int samp1 = 0;
        int samp2 = 0;
        int i = 0;
        int samplen_dst = ld32(Sound.soundcfg + SOUNDCFG.rate);
        int samplen_src = ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq);
        double sample_srclenf = sample_rem + (double) 2 * (double) (count & 0xffffffffL) * (double) samplen_src / (double) samplen_dst;
        int sample_srclen = (int) sample_srclenf & ~0x1;
        sample_rem = sample_srclenf - (double) sample_srclen;
        leng = ld32(ct + DMA_INFO.bufdatas);
        if (leng == 0) {
            return;
        }
        for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
            samppos = 2 * (i * samplen_src / samplen_dst);
            if (Integer.compareUnsigned(samppos, leng) >= 0) {
                break;
            }
            ptr1 = ct + DMA_INFO.buffer + (ld32(ct + DMA_INFO.bufpos) + samppos + 0 & 1024 - 1);
            ptr2 = ct + DMA_INFO.buffer + (ld32(ct + DMA_INFO.bufpos) + samppos + 1 & 1024 - 1);
            samp1 = ldu8(ptr1) - 0x80 << 8;
            samp2 = ldu8(ptr2) - 0x80 << 8;
            // samp1 += ((samp2 - samp1) * fract) >> 12;
            st32(pcm, ld32(pcm) + (samp1 * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * ld32(Fmboard.g_sb16 + SB16.mixregexp + 200) / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 192) >> 13));
            st32(pcm + 4, ld32(pcm + 4) + (samp2 * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * ld32(Fmboard.g_sb16 + SB16.mixregexp + 204) / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 196) >> 13));
            pcm += 8;
        }
        leng = Integer.compareUnsigned(leng, sample_srclen) < 0 ? leng : sample_srclen;
        st32(ct + DMA_INFO.bufdatas, ld32(ct + DMA_INFO.bufdatas) - leng);
        st32(ct + DMA_INFO.bufpos, ld32(ct + DMA_INFO.bufpos) + leng & 1024 - 1);
        if (Integer.compareUnsigned(ld32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem), leng) < 0) {
            st32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
        } else {
            st32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, ld32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem) - leng);
        }
    }

    /**
     * 16bit モノラル
     */
    public static void Spcm16m(int ct, int pcm, int count) {
        int leng = 0;
        int samppos = 0;
        int ptr1 = 0;
        int ptr2 = 0;
        int samp1 = 0;
        int samp2 = 0;
        int i = 0;
        int samplen_dst = ld32(Sound.soundcfg + SOUNDCFG.rate);
        int samplen_src = ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq);
        double sample_srclenf = sample_rem + (double) 2 * (double) (count & 0xffffffffL) * (double) samplen_src / (double) samplen_dst;
        int sample_srclen = (int) sample_srclenf & ~0x1;
        sample_rem = sample_srclenf - (double) sample_srclen;
        leng = ld32(ct + DMA_INFO.bufdatas) & ~0x1;
        if (leng == 0) {
            return;
        }
        for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
            samppos = 2 * (i * samplen_src / samplen_dst);
            if (Integer.compareUnsigned(samppos, leng) >= 0) {
                break;
            }
            ptr1 = ct + DMA_INFO.buffer + (ld32(ct + DMA_INFO.bufpos) + samppos + 0 & 1024 - 1);
            ptr2 = ct + DMA_INFO.buffer + (ld32(ct + DMA_INFO.bufpos) + samppos + 0 & 1024 - 1);
            samp1 = ((byte) ldu8(ptr1 + 1) << 8) + ldu8(ptr1);
            samp2 = ((byte) ldu8(ptr2 + 1) << 8) + ldu8(ptr2);
            // samp1 += ((samp2 - samp1) * fract) >> 12;
            st32(pcm, ld32(pcm) + (samp1 * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * ld32(Fmboard.g_sb16 + SB16.mixregexp + 200) / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 192) >> 13));
            st32(pcm + 4, ld32(pcm + 4) + (samp1 * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * ld32(Fmboard.g_sb16 + SB16.mixregexp + 204) / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 196) >> 13));
            pcm += 8;
        }
        leng = Integer.compareUnsigned(leng, sample_srclen) < 0 ? leng : sample_srclen;
        st32(ct + DMA_INFO.bufdatas, ld32(ct + DMA_INFO.bufdatas) - leng);
        st32(ct + DMA_INFO.bufpos, ld32(ct + DMA_INFO.bufpos) + leng & 1024 - 1);
        if (Integer.compareUnsigned(ld32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem), leng) < 0) {
            st32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
        } else {
            st32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, ld32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem) - leng);
        }
    }

    /**
     * 16bit ステレオ(little endian)
     */
    public static void Spcm16s(int ct, int pcm, int count) {
        int leng = 0;
        int samppos = 0;
        int ptr1 = 0;
        int ptr2 = 0;
        int samp1 = 0;
        int samp2 = 0;
        int i = 0;
        int samplen_dst = ld32(Sound.soundcfg + SOUNDCFG.rate);
        int samplen_src = ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq);
        double sample_srclenf = sample_rem + (double) 4 * (double) (count & 0xffffffffL) * (double) samplen_src / (double) samplen_dst;
        int sample_srclen = (int) sample_srclenf & ~0x3;
        sample_rem = sample_srclenf - (double) sample_srclen;
        leng = ld32(ct + DMA_INFO.bufdatas) & ~0x3;
        if (leng == 0) {
            return;
        }
        for (i = 0; Integer.compareUnsigned(i, count) < 0; i++) {
            samppos = 4 * (i * samplen_src / samplen_dst);
            if (Integer.compareUnsigned(samppos, leng) >= 0) {
                break;
            }
            ptr1 = ct + DMA_INFO.buffer + (ld32(ct + DMA_INFO.bufpos) + samppos + 0 & 1024 - 1);
            ptr2 = ct + DMA_INFO.buffer + (ld32(ct + DMA_INFO.bufpos) + samppos + 2 & 1024 - 1);
            samp1 = ((byte) ldu8(ptr1 + 1) << 8) + ldu8(ptr1);
            samp2 = ((byte) ldu8(ptr2 + 1) << 8) + ldu8(ptr2);
            // samp1 += ((samp2 - samp1) * fract) >> 12;
            st32(pcm, ld32(pcm) + (samp1 * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * ld32(Fmboard.g_sb16 + SB16.mixregexp + 200) / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 192) >> 13));
            st32(pcm + 4, ld32(pcm + 4) + (samp2 * (ldu8(Pccore.np2cfg + NP2CFG.vol_pcm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100) * ld32(Fmboard.g_sb16 + SB16.mixregexp + 204) / 255 * ld32(Fmboard.g_sb16 + SB16.mixregexp + 196) >> 13));
            pcm += 8;
        }
        leng = Integer.compareUnsigned(leng, sample_srclen) < 0 ? leng : sample_srclen;
        st32(ct + DMA_INFO.bufdatas, ld32(ct + DMA_INFO.bufdatas) - leng);
        st32(ct + DMA_INFO.bufpos, ld32(ct + DMA_INFO.bufpos) + leng & 1024 - 1);
        if (Integer.compareUnsigned(ld32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem), leng) < 0) {
            st32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
        } else {
            st32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, ld32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem) - leng);
        }
    }

    public static void nomake(int ct, int pcm, int count) {
        st32(ct + DMA_INFO.bufdatas, 0);
        st32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
        sample_rem = (double) 0;
        if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) != 0) {
            st16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.leng + _DMACH_anon.w, 0);
        }
    }

    public static void ct1741_getpcm(int ct, int pcm, int count) {
        // 最後に使用した再生用関数
        // 再生用バッファに送る
        if (ld32(ct1741_playinfo + CT1741_PLAYINFO.playwaitcounter) <= 0) {
            int idx = ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode) | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.stereo) << 3;
            if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode) == Ct1741_h.CT1741_DSPMODE_DAC) {
                Fn.V_III(fp_pcm8mPIO).call(ct, pcm, count);
                ct1741_getpcm_lastplayfn = fp_pcm8mPIO;
            } else {
                if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode) == Ct1741_h.CT1741_DMAMODE_NONE && ld32(ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem) < ld32(CT1741_BUF_ALIGN + idx * 4)) {
                    st32(ct + DMA_INFO.bufdatas, 0);
                    // 全部捨てる
                    sample_rem = (double) 0;
                }
                if (idx != 0) {
                    Fn.V_III(ld32(ct1741fn + idx * 4)).call(ct, pcm, count);
                    ct1741_getpcm_lastplayfn = ld32(ct1741fn + idx * 4);
                } else if (Integer.compareUnsigned(ld32(ct + DMA_INFO.bufdatas), ld32(CT1741_BUF_ALIGN + idx * 4)) >= 0) {
                    Fn.V_III(ct1741_getpcm_lastplayfn).call(ct, pcm, count);
                } else {
                    Fn.V_III(ld32(ct1741fn + idx * 4)).call(ct, pcm, count);
                }
            }
        }
    }
}

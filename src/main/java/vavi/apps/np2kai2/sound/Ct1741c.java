// ported from np2kai: sound/ct1741c.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.io.Dmac;
import vavi.apps.np2kai2.io.Dmac_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.struct.CT1741_PLAYINFO;
import vavi.apps.np2kai2.struct.DMA_INFO;
import vavi.apps.np2kai2.struct.DSP_INFO;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.SB16;
import vavi.apps.np2kai2.struct._DMAC;
import vavi.apps.np2kai2.struct._DMACH;
import vavi.apps.np2kai2.struct._DMACH_anon;
import vavi.apps.np2kai2.struct._DMACH_anon_2;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ct1741c.c
 */
@SuppressWarnings("unused")
public final class Ct1741c {

    private Ct1741c() {}

    public static final int fp_ct1741_dma = fn((Fn.V_I) Ct1741c::ct1741_dma);
    public static final int fp_ct1741dmafunc = fn((Fn.I_I) Ct1741c::ct1741dmafunc);

    public static void ct1741_initialize(int rate) {
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.rate2, st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.playrate, rate));
    }

    public static void ct1741_setpicirq() {
        Pic.pic_setirq(ldu8(Fmboard.g_sb16 + SB16.dmairq));
    }

    public static void ct1741_resetpicirq() {
        Pic.pic_resetirq(ldu8(Fmboard.g_sb16 + SB16.dmairq));
    }

    public static void ct1741_set_dma_irq(int irq) {
        switch (irq) {
        case 1:
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmairq, irq);
            st8(Fmboard.g_sb16 + SB16.dmairq, 3);
            break;
        case 8:
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmairq, irq);
            st8(Fmboard.g_sb16 + SB16.dmairq, 5);
            break;
        case 2:
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmairq, irq);
            st8(Fmboard.g_sb16 + SB16.dmairq, 10);
            break;
        case 4:
            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmairq, irq);
            st8(Fmboard.g_sb16 + SB16.dmairq, 12);
            break;
        }
    }

    public static int ct1741_get_dma_irq() {
        switch (ldu8(Fmboard.g_sb16 + SB16.dmairq)) {
        case 3:
            return 1;
        case 5:
            return 8;
        case 10:
            return 2;
        case 12:
            return 4;
        }
        return 0x00;
    }

    public static void ct1741_set_dma_ch(int dmach) {
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmachnum, dmach);
        if ((dmach & 0x21) != 0) {
            if (ldu8(Fmboard.g_sb16 + SB16.dmachnum) != 0) {
                st8(Fmboard.g_sb16 + SB16.dmachnum, 0);
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach, Iocore.dmac + _DMAC.dmach + ldu8(Fmboard.g_sb16 + SB16.dmachnum) * _DMACH.SIZEOF);
                // DMA割り当て
                Dmac.dmac_attach(Dmac_h.DMADEV_CT1741, ldu8(Fmboard.g_sb16 + SB16.dmachnum));
            }
        }
        if ((dmach & 0x42) != 0) {
            if (ldu8(Fmboard.g_sb16 + SB16.dmachnum) != 3) {
                st8(Fmboard.g_sb16 + SB16.dmachnum, 3);
                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach, Iocore.dmac + _DMAC.dmach + ldu8(Fmboard.g_sb16 + SB16.dmachnum) * _DMACH.SIZEOF);
                // DMA割り当て
                Dmac.dmac_attach(Dmac_h.DMADEV_CT1741, ldu8(Fmboard.g_sb16 + SB16.dmachnum));
            }
        }
    }

    public static int ct1741_get_dma_ch() {
        switch (ldu8(Fmboard.g_sb16 + SB16.dmachnum)) {
        case 0:
            return (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmachnum) & 0xe0) != 0 ? 0x21 : 0x01;
        case 3:
            return (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmachnum) & 0xe0) != 0 ? 0x42 : 0x02;
        }
        return 0x00;
    }

    public static void ct1741_dma(int item) {
        final int fp = enter(1024);
        int r = 0;
        int cnt = 0;
        int rem = 0;
        int pos = 0;
        int irqsamples = 0;
        int irqsamplesleft = 0;
        final int dmabuf = fp + 0;
        int i = 0;
        int bytesPerSample = 0;
        // 1サンプルあたりのバイト数
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            if (ldu8(Fmboard.g_sb16 + SB16.dmachnum) != 0xff) {
                Sound.sound_sync();
                if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode) == Ct1741_h.CT1741_DSPMODE_DMA || ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode) == Ct1741_h.CT1741_DSPMODE_DMA2) {
                    int isautoinit = ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.autoinit);
                    // 1サンプルあたりのバイト数を計算
                    bytesPerSample = ld32(Ct1741g.CT1741_BUF_ALIGN + (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode) | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.stereo) << 3) * 4);
                    // 転送可能サイズを計算
                    if (Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufsize), ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas)) < 0) {
                        rem = 0;
                    } else {
                        rem = ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufsize) - ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas);
                        if (Integer.compareUnsigned(rem, 1024 / 8) > 0) {
                            rem = 1024 / 8;
                        }
                    }
                    // 割り込むまでのサンプル数を計算
                    irqsamples = ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total) * (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode) != 0 ? 2 : 1);
                    if (Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter) + rem, irqsamples) > 0) {
                        rem = irqsamples - ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter);
                    }
                    // rem = rem & ~(bytesPerSample - 1);
                    // WORKAROUND: Win9xでは再生中はbusyにならないといけないらしい。しかしWin2kではBUSYにしておくと音の最後の部分がダブる。Win2Kの再生条件で分岐して回避
                    if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter) < ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) || ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total) != 65536) {
                        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.lastautoinit) != 0 && ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.autoinit) == 0 ? 0 : 1);
                    }
                    // DMA転送
                    if (ldu8(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.ready) != 0) {
                        r = Dmac.dmac_getdatas(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach), dmabuf, rem);
                    } else {
                        r = 0;
                    }
                    // 再生用バッファへコピー　なぜかバッファをはみ出して送られてくることがあるようなのでg_sb16.dsp_info.dma.dmach->startcountの範囲内しか転送しない（範囲外は捨てる）
                    pos = ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufpos) + ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas) & 1024 - 1;
                    for (i = 0; Integer.compareUnsigned(i, r) < 0; i++) {
                        int dstpos = pos + i & 1024 - 1;
                        if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter2) < (ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) & ~(bytesPerSample - 1))) {
                            st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.buffer + dstpos, ldu8(dmabuf + i));
                            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter2, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter2) + 1);
                            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas) + 1);
                        }
                    }
                    // 再生開始をディレイさせる（バッファが空になるのを防止）
                    if (ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.playwaitcounter) > 0) {
                        st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.playwaitcounter, ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.playwaitcounter) - r);
                        if (ld32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.playwaitcounter) < 0) {
                            st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.playwaitcounter, 0);
                        }
                    }
                    // autoinitの時一定のデータ量を転送したら割り込みを発生させる
                    st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter) + r);
                    if (Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter), irqsamples) >= 0) {
                        if (isautoinit != 0) {
                            // autoinitならカウンタを戻して割り込み、そうでないならDMA転送完了処理で割り込み
                            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter) - irqsamples);
                            st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) | (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode) != 0 ? 2 : 1));
                            ct1741_setpicirq();
                            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
                        }
                    }
                    if (Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter), irqsamples) < 0) {
                        irqsamplesleft = bytesPerSample + irqsamples - ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter);
                    } else {
                        irqsamplesleft = bytesPerSample;
                    }
                    if (ldu8(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.ready) != 0 && ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.leng + _DMACH_anon.w) != 0 && ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq) != 0 && Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter), irqsamples) < 0) {
                        // まだデータがあるので再度イベント設定
                        cnt = Integer.divideUnsigned(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq)), bytesPerSample) * (Integer.compareUnsigned(ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 < 1024 / 8 / 2 ? ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 : 1024 / 8 / 2, irqsamplesleft) < 0 ? (ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 < 1024 / 8 / 2 ? ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 : 1024 / 8 / 2) : irqsamplesleft);
                        // バッファの1/4を消費するクロック数 or 次の割り込みタイミング
                        if (cnt != 0) {
                            Nevent.nevent_set(Nevent_h.NEVENT_CT1741, cnt, fp_ct1741_dma, Nevent_h.NEVENT_RELATIVE);
                        } else {
                            Nevent.nevent_setbyms(Nevent_h.NEVENT_CT1741, 1, fp_ct1741_dma, Nevent_h.NEVENT_RELATIVE);
                        }
                    } else {
                        // DMA転送終わった
                        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
                        if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq) != 0) {
                            // フラグを立てたり割り込みしたりする。
                            if (ldu8(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.ready) != 0 && (isautoinit != 0 || Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter) + 1, irqsamples) < 0)) {
                                // autoinitまたはsingleで規定数転送してないならDMA転送を繰り返す
                                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.laststartaddr, ld32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startaddr));
                                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.laststartcount, ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount));
                                if ((ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmachnum) & 0xe0) != 0 && ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode) == Ct1741_h.CT1741_DMAMODE_16) {
                                    // なぞの1ビットずらし
                                    st32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.adrs + _DMACH_anon_2.d, ld32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startaddr) & 0xffff0000 | ld32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startaddr) << 1 & 0xffff);
                                    st32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.lastaddr, ld32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.adrs + _DMACH_anon_2.d) + ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount));
                                    st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode, 1);
                                } else {
                                    st32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.adrs + _DMACH_anon_2.d, ld32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startaddr));
                                }
                                st16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.leng + _DMACH_anon.w, ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount));
                                // 戻す
                                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter2, 0);
                                if (isautoinit != 0 && Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter), irqsamples - 16) >= 0) {
                                    // 若干誤差があるが割り込みをDMA周期に合わせるのを優先する
                                    st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter, 0);
                                    st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) | (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode) != 0 ? 2 : 1));
                                    ct1741_setpicirq();
                                    st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
                                }
                                // 再度イベント設定
                                cnt = Integer.divideUnsigned(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq)), bytesPerSample) * (Integer.compareUnsigned((ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 < 1024 / 8 ? ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 : 1024 / 8) / 4, irqsamplesleft) < 0 ? (ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 < 1024 / 8 ? ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 : 1024 / 8) / 4 : irqsamplesleft);
                                // バッファの1/16を消費するクロック数
                                if (cnt != 0) {
                                    Nevent.nevent_set(Nevent_h.NEVENT_CT1741, cnt, fp_ct1741_dma, Nevent_h.NEVENT_RELATIVE);
                                } else {
                                    Nevent.nevent_setbyms(Nevent_h.NEVENT_CT1741, 1, fp_ct1741_dma, Nevent_h.NEVENT_RELATIVE);
                                }
                            } else {
                                // singleなら割り込みを送出してDMA転送終了
                                if (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.lastautoinit) != 0) {
                                    // WORKAROUND: 送りすぎ調整 Win3.1向け
                                    if (Integer.compareUnsigned(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas), 512) > 0) {
                                        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas) - 512);
                                    } else {
                                        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas, 0);
                                    }
                                }
                                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
                                st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) | (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode) != 0 ? 2 : 1));
                                ct1741_setpicirq();
                                if (ldu8(Fmboard.g_sb16 + SB16.dmachnum) != 0xff) {
                                    st8(Iocore.dmac + _DMAC.stat, (ldu8(Iocore.dmac + _DMAC.stat) | 1 << ldu8(Fmboard.g_sb16 + SB16.dmachnum)) & 0xff);
                                }
                                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter2, 0);
                                st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter, 0);
                                st8(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.ready, 0);
                                if (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.lastautoinit) != 0) {
                                    // WORKAROUND: autoinit終了でsingleになっている場合、ダミーイベントで割り込み等間隔を維持
                                    cnt = Integer.divideUnsigned(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq)), bytesPerSample) * (Integer.compareUnsigned((ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 < 1024 / 8 ? ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 : 1024 / 8) / 4, irqsamples) < 0 ? (ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 < 1024 / 8 ? ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 : 1024 / 8) / 4 : irqsamples);
                                    if (cnt != 0) {
                                        Nevent.nevent_set(Nevent_h.NEVENT_CT1741, cnt, fp_ct1741_dma, Nevent_h.NEVENT_RELATIVE);
                                    } else {
                                        Nevent.nevent_setbyms(Nevent_h.NEVENT_CT1741, 1, fp_ct1741_dma, Nevent_h.NEVENT_RELATIVE);
                                    }
                                }
                            }
                        } else {
                            // とりあえず回しておく
                            Nevent.nevent_setbyms(Nevent_h.NEVENT_CT1741, 1, fp_ct1741_dma, Nevent_h.NEVENT_RELATIVE);
                        }
                    }
                } else if (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.mode) == Ct1741_h.CT1741_DSPMODE_DMA_IN) {
                    // DMA録音モード 未対応のため一定間隔で割り込みを出すだけにする
                    int isautoinit = ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.lastautoinit) != 0 || ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.autoinit) != 0 ? 1 : 0;
                    // busy解除
                    st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
                    // 1サンプルあたりのバイト数を計算
                    bytesPerSample = ld32(Ct1741g.CT1741_BUF_ALIGN + (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode) | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.stereo) << 3) * 4);
                    // 割り込みを発生させるバイト数を計算
                    irqsamples = ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total) * (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode) != 0 ? 2 : 1);
                    // 割り込み
                    st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) | (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode) != 0 ? 2 : 1));
                    ct1741_setpicirq();
                    if (ldu8(Fmboard.g_sb16 + SB16.dmachnum) != 0xff) {
                        st8(Iocore.dmac + _DMAC.stat, (ldu8(Iocore.dmac + _DMAC.stat) | 1 << ldu8(Fmboard.g_sb16 + SB16.dmachnum)) & 0xff);
                    }
                    if (isautoinit != 0) {
                        // autoinitなら次イベント登録
                        cnt = Integer.divideUnsigned(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq)), bytesPerSample) * irqsamples;
                        // 次の割り込みタイミング
                        if (cnt != 0) {
                            Nevent.nevent_set(Nevent_h.NEVENT_CT1741, cnt, fp_ct1741_dma, Nevent_h.NEVENT_RELATIVE);
                        } else {
                            Nevent.nevent_setbyms(Nevent_h.NEVENT_CT1741, 1, fp_ct1741_dma, Nevent_h.NEVENT_RELATIVE);
                        }
                    } else {
                        // singleならDMA転送終了
                        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter2, 0);
                        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter, 0);
                        st8(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.ready, 0);
                    }
                } else {
                    // DMA転送終了
                    st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
                    st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) | (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode) != 0 ? 2 : 1));
                    ct1741_setpicirq();
                    st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter2, 0);
                    st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter, 0);
                    st8(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.ready, 0);
                    if (ldu8(Fmboard.g_sb16 + SB16.dmachnum) != 0xff) {
                        st8(Iocore.dmac + _DMAC.stat, (ldu8(Iocore.dmac + _DMAC.stat) | 1 << ldu8(Fmboard.g_sb16 + SB16.dmachnum)) & 0xff);
                    }
                }
            }
        }
        leave(fp + 1024);
    }

    public static void ct1741_startdma() {
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.laststartaddr, ld32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startaddr));
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.laststartcount, ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount));
        if ((ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dmachnum) & 0xe0) != 0 && ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode) == Ct1741_h.CT1741_DMAMODE_16) {
            // 16bit DMA なぞの1ビットずらし
            st16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount, ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) * 2 & 0xffff);
            // データ数も2倍
            st32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.adrs + _DMACH_anon_2.d, ld32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startaddr) & 0xffff0000 | ld32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startaddr) << 1 & 0xffff);
            st32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.lastaddr, ld32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.adrs + _DMACH_anon_2.d) + ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount));
            st16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.leng + _DMACH_anon.w, ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount));
        } else {
            // 8bit DMA
            st32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.adrs + _DMACH_anon_2.d, ld32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startaddr));
            st32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.lastaddr, ld32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.adrs + _DMACH_anon_2.d) + ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount));
            st16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.leng + _DMACH_anon.w, ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount));
        }
        st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode) == Ct1741_h.CT1741_DMAMODE_16 ? 1 : 0);
        // 16bit転送モードフラグ
        st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) & ~3);
        ct1741_resetpicirq();
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
        // WORKAROUND: 転送開始の瞬間はbusy解除しないとWin3.1でノイズ化
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter, 0);
        // g_sb16.dsp_info.dma.total / 2;
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.smpcounter2, 0);
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufdatas, 0);
        st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.bufpos, 0);
        st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.bufdatasrem, 0);
    }

    public static int ct1741dmafunc(int func) {
        int cnt = 0;
        int bytesPerSample = 0;
        // 1サンプルあたりのバイト数
        switch (func) {
        case Dmac_h.DMAEXT_START:
            ct1741_startdma();
            bytesPerSample = ld32(Ct1741g.CT1741_BUF_ALIGN + (ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.mode) | ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.stereo) << 3) * 4);
            st32(Ct1741g.ct1741_playinfo + CT1741_PLAYINFO.playwaitcounter, 1024 / 8);
            cnt = Integer.divideUnsigned(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.freq)), bytesPerSample) * ((ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 < 1024 / 8 ? ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 : 1024 / 8) / 4 < ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total) * (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode) != 0 ? 2 : 1) / 4 ? (ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 < 1024 / 8 ? ldu16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount) / 4 : 1024 / 8) / 4 : ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.total) * (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode) != 0 ? 2 : 1) / 4);
            // バッファを消費するクロック数だけ待つ　短すぎるとノイズが入る
            if (cnt != 0) {
                Nevent.nevent_set(Nevent_h.NEVENT_CT1741, cnt, fp_ct1741_dma, Nevent_h.NEVENT_RELATIVE);
            } else {
                Nevent.nevent_setbyms(Nevent_h.NEVENT_CT1741, 1, fp_ct1741_dma, Nevent_h.NEVENT_RELATIVE);
            }
            break;
        case Dmac_h.DMAEXT_END:
            break;
        case Dmac_h.DMAEXT_BREAK:
            Nevent.nevent_reset(Nevent_h.NEVENT_CT1741);
            st8(Fmboard.g_sb16 + SB16.mixreg + 0x82, ldu8(Fmboard.g_sb16 + SB16.mixreg + 0x82) & ~3);
            ct1741_resetpicirq();
            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.wbusy, 0);
            if (ldu8(Fmboard.g_sb16 + SB16.dmachnum) != 0xff) {
                st8(Iocore.dmac + _DMAC.stat, (ldu8(Iocore.dmac + _DMAC.stat) | 1 << ldu8(Fmboard.g_sb16 + SB16.dmachnum)) & 0xff);
            }
            if (ldu8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode) != 0) {
                st8(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.last16mode, 0);
                st32(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startaddr, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.laststartaddr));
                st16(ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach) + _DMACH.startcount, ld32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.laststartcount) & 0xffff);
            }
            break;
        }
        return 0;
    }
}

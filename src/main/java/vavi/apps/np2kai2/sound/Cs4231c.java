// ported from np2kai: sound/cs4231c.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.io.Dmac;
import vavi.apps.np2kai2.io.Dmac_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CS4231CFG;
import vavi.apps.np2kai2.struct.CS4231REG;
import vavi.apps.np2kai2.struct.DMAPROC;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._CS4231;
import vavi.apps.np2kai2.struct._DMAC;
import vavi.apps.np2kai2.struct._DMACH;
import vavi.apps.np2kai2.struct._DMACH_anon;
import vavi.apps.np2kai2.struct._DMACH_anon_2;
import vavi.apps.np2kai2.struct._NEVENTITEM;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cs4231c.c
 */
@SuppressWarnings("unused")
public final class Cs4231c {

    private Cs4231c() {}

    public static final int CS4231REG_LINPUT = 0;
    public static final int CS4231REG_RINPUT = 1;
    public static final int CS4231REG_AUX1L = 2;
    public static final int CS4231REG_AUX1R = 3;
    public static final int CS4231REG_AUX2L = 4;
    public static final int CS4231REG_AUX2R = 5;
    public static final int CS4231REG_LOUTPUT = 6;
    public static final int CS4231REG_ROUTPUT = 7;
    public static final int CS4231REG_PLAYFMT = 8;
    public static final int CS4231REG_INTERFACE = 9;
    public static final int CS4231REG_PINCTRL = 10;
    public static final int CS4231REG_TESTINIT = 11;
    public static final int CS4231REG_MISCINFO = 12;
    public static final int CS4231REG_LOOPBACK = 13;
    public static final int CS4231REG_PLAYCNTM = 14;
    public static final int CS4231REG_PLAYCNTL = 15;
    public static final int CS4231REG_FEATURE1 = 16;
    public static final int CS4231REG_FEATURE2 = 17;
    public static final int CS4231REG_LLINEIN = 18;
    public static final int CS4231REG_RLINEIN = 19;
    public static final int CS4231REG_TIMERL = 20;
    public static final int CS4231REG_TIMERH = 21;
    public static final int CS4231REG_RESERVED1 = 22;
    public static final int CS4231REG_RESERVED2 = 23;
    public static final int CS4231REG_IRQSTAT = 24;
    public static final int CS4231REG_VERSION = 25;
    public static final int CS4231REG_MONOCTRL = 26;
    public static final int CS4231REG_RESERVED3 = 27;
    public static final int CS4231REG_RECFMT = 28;
    public static final int CS4231REG_PLAYFREQ = 29;
    public static final int CS4231REG_RECCNTM = 30;
    public static final int CS4231REG_RECCNTL = 31;

    public static final int cs4231cfg = alloc(CS4231CFG.SIZEOF, 4);
    public static int cs4231_bufdelaycounter = 0;
    public static int playcountsmp_Ictl = 128;
    /**
     * 1サンプルあたりのバイト数（モノラル, ステレオの順）
     */
    public static final int cs4231_playcountshift = alloc(64, 4);
    public static final int cs4231xtal64 = alloc(8, 4);
    public static final int cs4231cnt64 = alloc(8, 4);

    public static final int fp_cs4231_dma = fn((Fn.V_I) Cs4231c::cs4231_dma);
    public static final int fp_cs4231dmafunc = fn((Fn.I_I) Cs4231c::cs4231dmafunc);

    /** initial values of the static data */
    public static void init_() {
        init32(cs4231_playcountshift, 1, 1 * 2, 1, 1, 1 * 2, 1 * 4, 1, 1, 1, 1, 1, 1, 1 * 2, 1 * 4, 1, 1);
        init32(cs4231xtal64, 24576000 / 64, 16934400 / 64);
        init8(cs4231cnt64, 3072 / 64, 1536 / 64, 896 / 64, 768 / 64, 448 / 64, 384 / 64, 512 / 64, 2560 / 64);
    }

    public static void cs4231_initialize(int rate) {
        st32(cs4231cfg + CS4231CFG.rate, rate);
    }

    public static void cs4231_reset() {
        Libc.memset(Fmboard.cs4231, 0, _CS4231.SIZEOF);
        st32(Fmboard.cs4231 + _CS4231.bufsize, Cs4231_h.CS4231_BUFFERS);
        // cs4231.proc = cs4231_nodecode;
        st8(Fmboard.cs4231 + _CS4231.dmach, 0xff);
        st8(Fmboard.cs4231 + _CS4231.dmairq, 0xff);
        st32(Fmboard.cs4231 + _CS4231.totalsample, 0);
        Libc.memset(Fmboard.cs4231 + _CS4231.port, 0xff, 32);
    }

    public static void cs4231_update() {
    }

    /**
     * 廃止：cs4231g.cで調整
     */
    public static void cs4231_setvol(int vol) {
    }

    /**
     * CS4231 DMA処理
     */
    public static void cs4231_dma(int item) {
        int dmach = 0;
        int rem = 0;
        int pos = 0;
        int size = 0;
        int r = 0;
        int playback_dma = 0;
        int capture_dma = 0;
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            if (ldu8(Fmboard.cs4231 + _CS4231.dmach) != 0xff) {
                dmach = Iocore.dmac + _DMAC.dmach + ldu8(Fmboard.cs4231 + _CS4231.dmach) * _DMACH.SIZEOF;
                playback_dma = (ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.iface) & (1 << 0 | 1 << 6)) == 1 << 0 ? 1 : 0;
                capture_dma = (ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.iface) & (1 << 1 | 1 << 7)) == 1 << 1 ? 1 : 0;
                if (playback_dma != 0) {
                    // サウンド再生用バッファに送る(cs4231g.c)
                    Sound.sound_sync();
                    if (Integer.compareUnsigned(Integer.divideUnsigned(ld32(Fmboard.cs4231 + _CS4231.bufsize) * ld32(cs4231_playcountshift + (ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.datafmt) >> 4) * 4), 4) - 4, ld32(Fmboard.cs4231 + _CS4231.bufdatas)) > 0) {
                        rem = Integer.compareUnsigned(ld32(Fmboard.cs4231 + _CS4231.bufsize) - 4 - ld32(Fmboard.cs4231 + _CS4231.bufdatas), Cs4231_h.CS4231_MAXDMAREADBYTES) < 0 ? ld32(Fmboard.cs4231 + _CS4231.bufsize) - 4 - ld32(Fmboard.cs4231 + _CS4231.bufdatas) : Cs4231_h.CS4231_MAXDMAREADBYTES;
                        pos = ld32(Fmboard.cs4231 + _CS4231.bufwpos) & Cs4231_h.CS4231_BUFMASK;
                        size = Integer.compareUnsigned(rem, ldu16(dmach + _DMACH.startcount) + 1) < 0 ? rem : ldu16(dmach + _DMACH.startcount) + 1;
                        r = dmac_getdata_(dmach, Fmboard.cs4231 + _CS4231.buffer, pos, size);
                        st32(Fmboard.cs4231 + _CS4231.bufwpos, ld32(Fmboard.cs4231 + _CS4231.bufwpos) + r & Cs4231_h.CS4231_BUFMASK);
                        st32(Fmboard.cs4231 + _CS4231.bufdatas, ld32(Fmboard.cs4231 + _CS4231.bufdatas) + r);
                    }
                } else if (capture_dma != 0) {
                    size = ldu16(dmach + _DMACH.startcount) + 1 < Cs4231_h.CS4231_MAXDMAREADBYTES ? ldu16(dmach + _DMACH.startcount) + 1 : Cs4231_h.CS4231_MAXDMAREADBYTES;
                    r = dmac_putcapture_(dmach, size);
                }
                // NEVENTをセット。TC/停止後はdmac.maskまたはreadyで再登録されない。
                if (ld32(cs4231cfg + CS4231CFG.rate) != 0 && (ldu8(Iocore.dmac + _DMAC.mask) & 1 << ldu8(Fmboard.cs4231 + _CS4231.dmach)) == 0 && ldu8(dmach + _DMACH.ready) != 0 && (playback_dma != 0 || capture_dma != 0)) {
                    playcountsmp_Ictl += (128 - r) / ld32(cs4231_playcountshift + (ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.datafmt) >> 4) * 4) / 2;
                    if (playcountsmp_Ictl < 1) {
                        playcountsmp_Ictl = 1;
                    }
                    if (playcountsmp_Ictl > Cs4231_h.CS4231_MAXDMAREADBYTES) {
                        playcountsmp_Ictl = Cs4231_h.CS4231_MAXDMAREADBYTES;
                    }
                    Nevent.nevent_set(Nevent_h.NEVENT_CS4231, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), ld32(cs4231cfg + CS4231CFG.rate)) * playcountsmp_Ictl, fp_cs4231_dma, Nevent_h.NEVENT_RELATIVE);
                }
            }
        }
    }

    /**
     * PIO再生用
     */
    public static void cs4231_datasend(int dat) {
        int pos = 0;
        if ((ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.iface) & 1 << 6) != 0) {
            // PIO play enable
            if (ld32(Fmboard.cs4231 + _CS4231.bufdatas) != 0) {
                Sound.sound_sync();
            }
            if (Integer.compareUnsigned(ld32(Fmboard.cs4231 + _CS4231.bufsize), ld32(Fmboard.cs4231 + _CS4231.bufdatas)) > 0) {
                pos = ld32(Fmboard.cs4231 + _CS4231.bufwpos) & Cs4231_h.CS4231_BUFMASK;
                st8(Fmboard.cs4231 + _CS4231.buffer + pos, dat);
                st32(Fmboard.cs4231 + _CS4231.bufdatas, ld32(Fmboard.cs4231 + _CS4231.bufdatas) + 1);
                st32(Fmboard.cs4231 + _CS4231.bufwpos, ld32(Fmboard.cs4231 + _CS4231.bufwpos) + 1 & Cs4231_h.CS4231_BUFMASK);
            }
            if (Integer.compareUnsigned(ld32(Fmboard.cs4231 + _CS4231.bufdatas), Cs4231_h.CS4231_PIOBUFFERS) > 0) {
                st8(Fmboard.cs4231 + _CS4231.intflag, ldu8(Fmboard.cs4231 + _CS4231.intflag) & ~(1 << 1));
            } else {
                st8(Fmboard.cs4231 + _CS4231.intflag, ldu8(Fmboard.cs4231 + _CS4231.intflag) | 1 << 1);
            }
            if ((ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.iface) & 1 << 0) != 0) {
                int bytespercount = 0;
                int playbytes = 0;
                int basecount = 0;
                int format = 0;
                format = ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.datafmt);
                if ((format & 0xe0) == 0xa0) {
                    bytespercount = 4;
                } else {
                    bytespercount = 1;
                    if ((format & 0xe0) == 0x40 || (format & 0xe0) == 0xc0) {
                        bytespercount <<= 1;
                    }
                    if ((format & 0x10) != 0) {
                        bytespercount <<= 1;
                    }
                }
                basecount = ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.playcount) << 8 | ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.playcount + 1);
                playbytes = (basecount + 1) * bytespercount;
                st32(Fmboard.cs4231 + _CS4231.totalsample, ld32(Fmboard.cs4231 + _CS4231.totalsample) + 1);
                if (Integer.compareUnsigned(ld32(Fmboard.cs4231 + _CS4231.totalsample), playbytes) >= 0) {
                    st32(Fmboard.cs4231 + _CS4231.totalsample, 0);
                    // reload current count
                    st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.featurestatus, ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.featurestatus) | 1 << 4);
                    st8(Fmboard.cs4231 + _CS4231.intflag, ldu8(Fmboard.cs4231 + _CS4231.intflag) | 1 << 0);
                    if ((ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.pinctrl) & 1 << 1) != 0 && ldu8(Fmboard.cs4231 + _CS4231.dmairq) != 0xff) {
                        Pic.pic_setirq(ldu8(Fmboard.cs4231 + _CS4231.dmairq));
                    }
                }
            }
        }
    }

    /**
     * DMA再生開始・終了・中断時に呼ばれる（つもり）
     */
    public static int cs4231dmafunc(int func) {
        int dmach = 0;
        int cnt = 0;
        switch (func) {
        case Dmac_h.DMAEXT_START:
            if (ld32(cs4231cfg + CS4231CFG.rate) != 0) {
                // DMA読み取り数カウンタを初期化
                st32(Fmboard.cs4231 + _CS4231.totalsample, 0);
                // ディレイ再生カウンタもリセット
                cs4231_bufdelaycounter = 0;
                // 再生位置も戻す
                st32(Fmboard.cs4231 + _CS4231.bufpos, ld32(Fmboard.cs4231 + _CS4231.bufwpos));
                st32(Fmboard.cs4231 + _CS4231.bufdatas, 0);
                st32(Fmboard.cs4231 + _CS4231.pos12, 0);
                // DMA読み取り処理開始(NEVENTセット)
                playcountsmp_Ictl = 128;
                cnt = Integer.divideUnsigned(Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), ld32(cs4231cfg + CS4231CFG.rate)) * playcountsmp_Ictl, 2);
                if (cnt < 1) {
                    cnt = 1;
                }
                Nevent.nevent_set(Nevent_h.NEVENT_CS4231, cnt, fp_cs4231_dma, Nevent_h.NEVENT_ABSOLUTE);
            }
            break;
        case Dmac_h.DMAEXT_END:
            break;
        case Dmac_h.DMAEXT_BREAK:
            Nevent.nevent_reset(Nevent_h.NEVENT_CS4231);
            break;
        }
        return 0;
    }

    /**
     * バッファ位置のズレ修正用（雑音化防止）
     */
    public static void setdataalign() {
        int step = 0;
        // バッファ位置がズレていたら修正（4byte単位に）
        step = 0 - ld32(Fmboard.cs4231 + _CS4231.bufpos) & 3;
        if (step != 0) {
            st32(Fmboard.cs4231 + _CS4231.bufpos, ld32(Fmboard.cs4231 + _CS4231.bufpos) + step);
            st32(Fmboard.cs4231 + _CS4231.bufdatas, ld32(Fmboard.cs4231 + _CS4231.bufdatas) - (Integer.compareUnsigned(step, ld32(Fmboard.cs4231 + _CS4231.bufdatas)) < 0 ? step : ld32(Fmboard.cs4231 + _CS4231.bufdatas)));
        }
        st32(Fmboard.cs4231 + _CS4231.bufdatas, ld32(Fmboard.cs4231 + _CS4231.bufdatas) & ~3);
        step = 0 - ld32(Fmboard.cs4231 + _CS4231.bufwpos) & 3;
        if (step != 0) {
            st32(Fmboard.cs4231 + _CS4231.bufwpos, ld32(Fmboard.cs4231 + _CS4231.bufwpos) + step);
        }
    }

    /**
     * CS4231 Indexed Data registerのWRITE処理
     */
    public static void cs4231_control(int idx, int dat) {
        int modify = 0;
        int dmach = 0;
        switch (idx) {
        case 0x2:
        case 0x3:
            break;
        case 0xd:
            break;
        case 0xc:
            dat = dat & 0x40;
            dat = dat | 0x8a;
            break;
        case 0xb:
        case 0x19:
            return;
        case CS4231REG_IRQSTAT:
            modify = ldu8(Fmboard.cs4231 + _CS4231.reg + idx) & ~(dat | 0x0f);
            st8(Fmboard.cs4231 + _CS4231.reg + idx, ldu8(Fmboard.cs4231 + _CS4231.reg + idx) & (dat | 0x0f));
            if ((modify & (1 << 4 | 1 << 6 | 1 << 5)) != 0) {
                // PI,TI,CIビットが全て消去されていたら割り込み解除
                if ((ldu8(Fmboard.cs4231 + _CS4231.reg + idx) & (1 << 4 | 1 << 6 | 1 << 5)) == 0) {
                    Pic.pic_resetirq(ldu8(Fmboard.cs4231 + _CS4231.dmairq));
                    st8(Fmboard.cs4231 + _CS4231.intflag, ldu8(Fmboard.cs4231 + _CS4231.intflag) & ~(1 << 0));
                }
            }
            return;
            // 他とは処理が違うので抜ける
        default:
            break;
        }
        dmach = Iocore.dmac + _DMAC.dmach + ldu8(Fmboard.cs4231 + _CS4231.dmach) * _DMACH.SIZEOF;
        modify = ldu8(Fmboard.cs4231 + _CS4231.reg + idx) ^ dat;
        // 変更されたビットを取得
        st8(Fmboard.cs4231 + _CS4231.reg + idx, dat);
        // レジスタ値を新しい値に変更
        switch (idx) {
        case CS4231REG_PLAYFMT:
            if ((modify & 0xf0) != 0) {
                // dmach->adrs.d = dmach->startaddr;
                st32(Fmboard.cs4231 + _CS4231.bufpos, ld32(Fmboard.cs4231 + _CS4231.bufwpos));
                st32(Fmboard.cs4231 + _CS4231.bufdatas, 0);
                setdataalign();
            }
            if (ld32(cs4231cfg + CS4231CFG.rate) != 0) {
                int r = 0;
                r = Integer.divideUnsigned(ld32(cs4231xtal64 + (dat & 1) * 4), ldu8(cs4231cnt64 + (dat >> 1 & 7)));
                r <<= 12;
                r = Integer.divideUnsigned(r, ld32(cs4231cfg + CS4231CFG.rate));
                st32(Fmboard.cs4231 + _CS4231.step12, r);
            } else {
                st32(Fmboard.cs4231 + _CS4231.step12, 0);
            }
            // DMA読み取り位置を戻す
            st32(dmach + _DMACH.adrs + _DMACH_anon_2.d, ld32(dmach + _DMACH.startaddr));
            break;
        case CS4231REG_INTERFACE:
            if ((modify & (1 << 0 | 1 << 1)) != 0 && (dat & (1 << 0 | 1 << 1)) != 0) {
                // Starting playback/capture reloads the codec-side sample counter.
                st32(Fmboard.cs4231 + _CS4231.totalsample, 0);
            }
            if ((modify & (1 << 0 | 1 << 1 | 1 << 6 | 1 << 7)) != 0) {
                if (ldu8(Fmboard.cs4231 + _CS4231.dmach) != 0xff) {
                    int playback_dma = 0;
                    int capture_dma = 0;
                    dmach = Iocore.dmac + _DMAC.dmach + ldu8(Fmboard.cs4231 + _CS4231.dmach) * _DMACH.SIZEOF;
                    playback_dma = (dat & (1 << 0 | 1 << 6)) == 1 << 0 ? 1 : 0;
                    capture_dma = (dat & (1 << 1 | 1 << 7)) == 1 << 1 ? 1 : 0;
                    st8(dmach + _DMACH.ready, playback_dma != 0 || capture_dma != 0 ? 1 : 0);
                    Dmac.dmac_check();
                }
                if ((dat & 1 << 0) == 0) {
                    // playback stop
                    st32(Fmboard.cs4231 + _CS4231.pos12, 0);
                }
            }
            break;
        }
    }

    /**
     * CS4231 DMAデータ読み取り
     */
    public static int dmac_getdata_(int dmach, int buf, int offset, int size) {
        int leng = 0;
        // 読み取り数
        int lengsum = 0;
        // 合計読み取り数
        int remain = 0;
        // DMA Terminal Countまでの残り転送数
        int channel = 0;
        int channelbit = 0;
        int addr = 0;
        int i = 0;
        int sampleirq = 0;
        // 割り込みまでに必要なデータ転送数(byte)
        int autoinit = 0;
        lengsum = 0;
        channel = (dmach - (Iocore.dmac + _DMAC.dmach)) / _DMACH.SIZEOF;
        channelbit = Integer.compareUnsigned(channel, 4) < 0 ? 1 << channel & 0xff : 0;
        autoinit = (ldu8(dmach + _DMACH.mode) & 0x10) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
        while (size != 0) {
            // Current Countは残り転送数-1
            if (autoinit == 0 && channelbit != 0 && (ldu8(Iocore.dmac + _DMAC.stat) & channelbit) != 0 && ldu16(dmach + _DMACH.leng + _DMACH_anon.w) == 0xffff) {
                break;
            }
            remain = ldu16(dmach + _DMACH.leng + _DMACH_anon.w) + 1;
            leng = Integer.compareUnsigned(remain, size) < 0 ? remain : size;
            if (leng != 0) {
                int playcount = (ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.playcount + 1) | ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.playcount) << 8) * ld32(cs4231_playcountshift + (ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.datafmt) >> 4) * 4) + 4;
                // PI割り込みを発生させるサンプル数(Playback Base register) * サンプルあたりのバイト数
                if (ld32(Fmboard.cs4231 + _CS4231.totalsample) + leng > playcount) {
                    // DMA再生サンプル数カウンタ(Playback DMA count register)がPI割り込みを発生させるサンプル数(Playback Base register)を超えないように調整
                    leng = playcount - ld32(Fmboard.cs4231 + _CS4231.totalsample);
                }
                if (leng == 0) {
                    break;
                }
                addr = ld32(dmach + _DMACH.adrs + _DMACH_anon_2.d);
                // 現在のメモリ読み取り位置
                if ((ldu8(dmach + _DMACH.mode) & 0x20) == 0) {
                    // dir +
                    // +方向にDMA転送
                    for (i = 0; Integer.compareUnsigned(i, leng) < 0; i++) {
                        st8(buf + offset, Cpumem.memp_read8(addr));
                        // DMA MEM -> CS4231 BUFFER
                        addr++;
                        offset = offset + 1 & Cs4231_h.CS4231_BUFMASK;
                    }
                } else {
                    // dir -
                    // -方向にDMA転送
                    for (i = 0; Integer.compareUnsigned(i, leng) < 0; i++) {
                        st8(buf + offset, Cpumem.memp_read8(addr));
                        // DMA MEM -> CS4231 BUFFER
                        addr--;
                        offset = offset + 1 & Cs4231_h.CS4231_BUFMASK;
                    }
                }
                st32(dmach + _DMACH.adrs + _DMACH_anon_2.d, addr);
                if (Integer.compareUnsigned(leng, remain) >= 0) {
                    st16(dmach + _DMACH.leng + _DMACH_anon.w, 0xffff);
                    if (channelbit != 0) {
                        st8(Iocore.dmac + _DMAC.stat, ldu8(Iocore.dmac + _DMAC.stat) | channelbit);
                    }
                    Fn.I_I(ld32(dmach + _DMACH.proc + DMAPROC.extproc)).call(Dmac_h.DMAEXT_END);
                    if (autoinit != 0) {
                        // Auto-initialize: Base Address/Countを再ロードして継続
                        st32(dmach + _DMACH.adrs + _DMACH_anon_2.d, ld32(dmach + _DMACH.startaddr));
                        st16(dmach + _DMACH.leng + _DMACH_anon.w, ldu16(dmach + _DMACH.startcount));
                    } else if (channelbit != 0) {
                        // Auto-initialize無効ならTCでチャネルmask＆DMA停止
                        st8(Iocore.dmac + _DMAC.mask, ldu8(Iocore.dmac + _DMAC.mask) | channelbit);
                        Dmac.dmac_check();
                    }
                } else {
                    st16(dmach + _DMACH.leng + _DMACH_anon.w, ldu16(dmach + _DMACH.leng + _DMACH_anon.w) - (leng & 0xffff) & 0xffff);
                }
                // 読み取り数と残り数更新
                lengsum += leng;
                size -= leng;
                // 読み取り数カウント
                st32(Fmboard.cs4231 + _CS4231.totalsample, ld32(Fmboard.cs4231 + _CS4231.totalsample) + leng);
                // DMA再生バイト数カウンタ(Playback DMA count register)がPI割り込みを発生させるバイト数になったらPI割り込みを発生させる
                if (ld32(Fmboard.cs4231 + _CS4231.totalsample) >= playcount) {
                    st32(Fmboard.cs4231 + _CS4231.totalsample, ld32(Fmboard.cs4231 + _CS4231.totalsample) - playcount);
                    // 割り込みが有効な場合割り込みを発生させる
                    if ((ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.pinctrl) & 1 << 1) != 0 && ldu8(Fmboard.cs4231 + _CS4231.dmairq) != 0xff) {
                        st8(Fmboard.cs4231 + _CS4231.intflag, ldu8(Fmboard.cs4231 + _CS4231.intflag) | 1 << 0);
                        // 割り込み中(Interrupt Status)ビットをセット
                        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.featurestatus, ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.featurestatus) | 1 << 4);
                        // PI(Playback Interrupt)ビットをセット
                        Pic.pic_setirq(ldu8(Fmboard.cs4231 + _CS4231.dmairq));
                    }
                    break;
                }
                // Auto-initialize無効でTCなら終了
                if (autoinit == 0 && ldu16(dmach + _DMACH.leng + _DMACH_anon.w) == 0xffff && channelbit != 0 && (ldu8(Iocore.dmac + _DMAC.stat) & channelbit) != 0) {
                    // 割り込みが有効な場合割り込みを発生させる
                    if ((ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.pinctrl) & 1 << 1) != 0 && ldu8(Fmboard.cs4231 + _CS4231.dmairq) != 0xff) {
                        st8(Fmboard.cs4231 + _CS4231.intflag, ldu8(Fmboard.cs4231 + _CS4231.intflag) | 1 << 0);
                        // 割り込み中(Interrupt Status)ビットをセット
                        st8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.featurestatus, ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.featurestatus) | 1 << 4);
                        // PI(Playback Interrupt)ビットをセット
                        Pic.pic_setirq(ldu8(Fmboard.cs4231 + _CS4231.dmairq));
                    }
                    break;
                }
            } else {
                break;
            }
        }
        return lengsum;
    }

    /**
     * 録音仮　とりあえず無音
     */
    public static int dmac_putcapture_(int dmach, int size) {
        int leng = 0;
        int remain = 0;
        int channel = 0;
        int channelbit = 0;
        int addr = 0;
        int i = 0;
        int silence = 0;
        int autoinit = 0;
        channel = (dmach - (Iocore.dmac + _DMAC.dmach)) / _DMACH.SIZEOF;
        channelbit = Integer.compareUnsigned(channel, 4) < 0 ? 1 << channel & 0xff : 0;
        autoinit = (ldu8(dmach + _DMACH.mode) & 0x10) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
        if (autoinit == 0 && channelbit != 0 && (ldu8(Iocore.dmac + _DMAC.stat) & channelbit) != 0 && ldu16(dmach + _DMACH.leng + _DMACH_anon.w) == 0xffff) {
            return 0;
        }
        remain = ldu16(dmach + _DMACH.leng + _DMACH_anon.w) + 1;
        leng = Integer.compareUnsigned(remain, size) < 0 ? remain : size;
        if (leng == 0) {
            return 0;
        }
        // 8-bit linear PCM is unsigned.  Other formats are harmlessly zeroed.
        silence = (ldu8(Fmboard.cs4231 + _CS4231.reg + CS4231REG.cap_datafmt) & 0xe0) == 0x00 ? 0x80 : 0x00;
        addr = ld32(dmach + _DMACH.adrs + _DMACH_anon_2.d);
        if ((ldu8(dmach + _DMACH.mode) & 0x20) == 0) {
            for (i = 0; Integer.compareUnsigned(i, leng) < 0; i++) {
                Cpumem.memp_write8(addr, silence);
                addr++;
            }
        } else {
            for (i = 0; Integer.compareUnsigned(i, leng) < 0; i++) {
                Cpumem.memp_write8(addr, silence);
                addr--;
            }
        }
        st32(dmach + _DMACH.adrs + _DMACH_anon_2.d, addr);
        if (Integer.compareUnsigned(leng, remain) >= 0) {
            st16(dmach + _DMACH.leng + _DMACH_anon.w, 0xffff);
            if (channelbit != 0) {
                st8(Iocore.dmac + _DMAC.stat, ldu8(Iocore.dmac + _DMAC.stat) | channelbit);
            }
            Fn.I_I(ld32(dmach + _DMACH.proc + DMAPROC.extproc)).call(Dmac_h.DMAEXT_END);
            if (autoinit != 0) {
                st32(dmach + _DMACH.adrs + _DMACH_anon_2.d, ld32(dmach + _DMACH.startaddr));
                st16(dmach + _DMACH.leng + _DMACH_anon.w, ldu16(dmach + _DMACH.startcount));
            } else if (channelbit != 0) {
                st8(Iocore.dmac + _DMAC.mask, ldu8(Iocore.dmac + _DMAC.mask) | channelbit);
                Dmac.dmac_check();
            }
        } else {
            st16(dmach + _DMACH.leng + _DMACH_anon.w, ldu16(dmach + _DMACH.leng + _DMACH_anon.w) - (leng & 0xffff) & 0xffff);
        }
        return leng;
    }
}

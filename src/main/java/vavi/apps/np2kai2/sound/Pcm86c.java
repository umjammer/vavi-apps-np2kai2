// ported from np2kai: sound/pcm86c.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.PCM86CFG;
import vavi.apps.np2kai2.struct._PCM86;
import vavi.apps.np2kai2.struct._PCM86_anon;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pcm86c.c
 */
@SuppressWarnings("unused")
public final class Pcm86c {

    private Pcm86c() {}

    /**
     * サンプリングレートに8掛けた物
     */
    public static final int pcm86rate8 = alloc(32, 4);
    /**
     * 32,24,16,12, 8, 6, 4, 3 - 最少公倍数: 96
     * 3, 4, 6, 8,12,16,24,32
     */
    public static final int clk25_128 = alloc(32, 4);
    public static final int clk20_128 = alloc(32, 4);
    public static final int pcm86cfg = alloc(PCM86CFG.SIZEOF, 4);
    public static long datawriteirqwait = 0L;
    public static int bufunferflag = 0;
    public static int vbufunferflag = 0;
    public static int pcm86gen_checkbuf_lastClock = 0;

    public static final int fp_pcm86_cb = fn((Fn.V_I) Pcm86c::pcm86_cb);

    /** initial values of the static data */
    public static void init_() {
        init32(pcm86rate8, 352800, 264600, 176400, 132300, 88200, 66150, 44010, 33075);
        init32(clk25_128, 0x00001bde, 0x00002527, 0x000037bb, 0x00004a4e, 0x00006f75, 0x0000949c, 0x0000df5f, 0x00012938);
        init32(clk20_128, 0x000016a4, 0x00001e30, 0x00002d48, 0x00003c60, 0x00005a8f, 0x000078bf, 0x0000b57d, 0x0000f17d);
    }

    public static void pcm86gen_initialize(int rate) {
        st32(pcm86cfg + PCM86CFG.rate, rate);
    }

    public static void pcm86gen_setvol(int vol) {
        st32(pcm86cfg + PCM86CFG.vol, vol);
        pcm86gen_update();
    }

    public static void pcm86_reset() {
        int pcm86 = Fmboard.g_pcm86;
        Libc.memset(pcm86, 0, _PCM86.SIZEOF);
        st32(pcm86 + _PCM86.fifosize, 0x80);
        st8(pcm86 + _PCM86.dactrl, 0x32);
        st32(pcm86 + _PCM86.stepmask, (1 << 2) - 1);
        st8(pcm86 + _PCM86.stepbit, 2);
        st64(pcm86 + _PCM86.stepclock, (ld32(Pccore.pccore + PCCORE.baseclock) & 0xffffffffL) << 6);
        st64(pcm86 + _PCM86.stepclock, Long.divideUnsigned(ld64(pcm86 + _PCM86.stepclock), 44100L));
        st64(pcm86 + _PCM86.stepclock, ld64(pcm86 + _PCM86.stepclock) * (ld32(Pccore.pccore + PCCORE.multiple) & 0xffffffffL));
        st32(pcm86 + _PCM86.rescue, Pcm86_h.PCM86_RESCUE * 32 << 2);
        st8(pcm86 + _PCM86.irq, 0xff);
        pcm86_setpcmrate(ldu8(pcm86 + _PCM86.fifo));
    }

    public static void pcm86gen_update() {
        int pcm86 = Fmboard.g_pcm86;
        st32(pcm86 + _PCM86.volume, ld32(pcm86cfg + PCM86CFG.vol) * ld32(pcm86 + _PCM86.vol5));
        pcm86_setpcmrate(ldu8(pcm86 + _PCM86.fifo));
    }

    public static void pcm86_setwaittime() {
        // WORKAROUND: データ書き込みから割り込み発生までの時間が短すぎると不具合が起こる場合があるのでわざと遅延 値に根拠はなし
        datawriteirqwait = 20000 * ld32(Pccore.pccore + PCCORE.multiple) & 0xffffffffL;
    }

    public static void pcm86_setpcmrate(int val) {
        int pcm86 = Fmboard.g_pcm86;
        int rate = 0;
        st32(pcm86 + _PCM86.rateval, rate = ld32(pcm86rate8 + (val & 7) * 4));
        st64(pcm86 + _PCM86.stepclock, (ld32(Pccore.pccore + PCCORE.baseclock) & 0xffffffffL) << 6);
        st64(pcm86 + _PCM86.stepclock, Long.divideUnsigned(ld64(pcm86 + _PCM86.stepclock), (long) rate));
        st64(pcm86 + _PCM86.stepclock, ld64(pcm86 + _PCM86.stepclock) * (ld32(Pccore.pccore + PCCORE.multiple) << 3 & 0xffffffffL));
        if (ld32(pcm86cfg + PCM86CFG.rate) != 0) {
            st32(pcm86 + _PCM86.div, Integer.divideUnsigned(rate << Pcm86_h.PCM86_DIVBIT - 3, ld32(pcm86cfg + PCM86CFG.rate)));
            st32(pcm86 + _PCM86.div2, Integer.divideUnsigned(ld32(pcm86cfg + PCM86CFG.rate) << Pcm86_h.PCM86_DIVBIT + 3, rate));
        }
        pcm86_setwaittime();
    }

    public static void pcm86_cb(int item) {
        int pcm86 = Fmboard.g_pcm86;
        int adjustbuf = 0;
        if (ldu8(pcm86 + _PCM86.reqirq) != 0) {
            Sound.sound_sync();
            // RECALC_NOWCLKP;
            adjustbuf = (int) (((long) ld32(pcm86 + _PCM86.virbuf) * 4L + (long) ld32(pcm86 + _PCM86.realbuf)) / 5L);
            if (ld32(pcm86 + _PCM86.virbuf) <= ld32(pcm86 + _PCM86.fifosize) || Integer.compareUnsigned(ld32(pcm86 + _PCM86.realbuf), ld32(pcm86 + _PCM86.stepmask)) > 0 && adjustbuf <= ld32(pcm86 + _PCM86.fifosize)) {
                st8(pcm86 + _PCM86.reqirq, 0);
                st8(pcm86 + _PCM86.irqflag, 1);
                if (ldu8(pcm86 + _PCM86.irq) != 0xff) {
                    Pic.pic_setirq(ldu8(pcm86 + _PCM86.irq));
                }
            } else {
                pcm86_setnextintr();
            }
        } else {
            pcm86_setnextintr();
        }
    }

    public static void pcm86_setnextintr() {
        int pcm86 = Fmboard.g_pcm86;
        int cntv = 0;
        int cntr = 0;
        int cnt = 0;
        int clk = 0;
        if ((ldu8(pcm86 + _PCM86.fifo) & 0x80) != 0) {
            cntv = ld32(pcm86 + _PCM86.virbuf) - ld32(pcm86 + _PCM86.fifosize);
            cntr = ld32(pcm86 + _PCM86.realbuf) - ld32(pcm86 + _PCM86.fifosize);
            if (Integer.compareUnsigned(ld32(pcm86 + _PCM86.realbuf), ld32(pcm86 + _PCM86.stepmask)) > 0) {
                if (cntr < cntv) {
                    // cnt = cntr;
                    if (bufunferflag > 32000) {
                        cnt = (int) (((long) cntv * 9L + (long) cntr) / 10L);
                    } else if (bufunferflag > 4000) {
                        cnt = (int) (((long) cntv * 99L + (long) cntr) / 100L);
                    } else {
                        cnt = cntv;
                    }
                } else {
                    if (vbufunferflag > 64000) {
                        cnt = (int) (((long) cntv * 9L + (long) cntr) / 10L);
                    } else if (vbufunferflag > 16000) {
                        cnt = (int) (((long) cntv * 49L + (long) cntr) / 50L);
                    } else if (vbufunferflag > 4000) {
                        cnt = (int) (((long) cntv * 99L + (long) cntr) / 100L);
                    } else {
                        cnt = cntv;
                    }
                }
            } else {
                cnt = cntv;
            }
            // cnt = (SINT32)(((SINT64)cntv + cntr) / 2);
            if (cnt > 0) {
                cnt = cnt + ld32(pcm86 + _PCM86.stepmask);
                cnt >>= ldu8(pcm86 + _PCM86.stepbit);
                // cnt += 4;
                // ここで clk = pccore.realclock * cnt / 86pcm_rate
                // clk = ((pccore.baseclock / 86pcm_rate) * cnt) * pccore.multiple
                if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0) {
                    clk = ld32(clk20_128 + (ldu8(pcm86 + _PCM86.fifo) & 7) * 4);
                } else {
                    clk = ld32(clk25_128 + (ldu8(pcm86 + _PCM86.fifo) & 7) * 4);
                }
                // cntは最大 8000h で 32bitで収まるように…
                clk *= cnt;
                clk >>= 7;
                // clk++;						/* roundup * /
                // clk--;						/* roundup * /
                // if (clk > 1) clk--;
                clk = clk * ld32(Pccore.pccore + PCCORE.multiple);
                Nevent.nevent_set(Nevent_h.NEVENT_86PCM, clk, fp_pcm86_cb, Nevent_h.NEVENT_ABSOLUTE);
            } else {
                if (ldu8(pcm86 + _PCM86.reqirq) != 0) {
                    // 即時
                    Nevent.nevent_set(Nevent_h.NEVENT_86PCM, 1, fp_pcm86_cb, Nevent_h.NEVENT_ABSOLUTE);
                } else {
                    // WORKAROUND: 前回の割り込みがうまくいっていない。適当な時間間隔で再度割り込みを送る。早すぎるとNT4等が割り込み無限ループするので注意
                    st8(pcm86 + _PCM86.reqirq, 1);
                    Nevent.nevent_set(Nevent_h.NEVENT_86PCM, 100 * ld32(Pccore.pccore + PCCORE.multiple), fp_pcm86_cb, Nevent_h.NEVENT_ABSOLUTE);
                }
            }
        }
    }

    public static void RECALC_NOWCLKWAIT(long cnt) {
        long decvalue = cnt << ldu8(Fmboard.g_pcm86 + _PCM86.stepbit);
        if ((long) ld32(Fmboard.g_pcm86 + _PCM86.virbuf) - decvalue < (long) ld32(Fmboard.g_pcm86 + _PCM86.virbuf)) {
            st32(Fmboard.g_pcm86 + _PCM86.virbuf, (int) ((long) ld32(Fmboard.g_pcm86 + _PCM86.virbuf) - decvalue));
        }
        if (ld32(Fmboard.g_pcm86 + _PCM86.virbuf) < 0) {
            st32(Fmboard.g_pcm86 + _PCM86.virbuf, ld32(Fmboard.g_pcm86 + _PCM86.virbuf) & ld32(Fmboard.g_pcm86 + _PCM86.stepmask));
        }
    }

    public static void pcm86_changeclock(int oldmultiple) {
        int pcm86 = Fmboard.g_pcm86;
        if (pcm86 != 0) {
            if (ld32(pcm86 + _PCM86.rateval) != 0) {
                long cur = 0;
                long past = 0;
                long pastCycle = 0;
                long newstepclock = 0;
                newstepclock = (ld32(Pccore.pccore + PCCORE.baseclock) & 0xffffffffL) << 6;
                newstepclock = Long.divideUnsigned(newstepclock, ld32(pcm86 + _PCM86.rateval) & 0xffffffffL);
                newstepclock *= (ld32(Pccore.pccore + PCCORE.multiple) & 0xffffffffL) << 3;
                pastCycle = (0xffffffff & 0xffffffffL) << 6;
                cur = ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) & 0xffffffffL;
                cur <<= 6;
                past = Long.remainderUnsigned(cur + pastCycle - ld64(pcm86 + _PCM86.lastclock), pastCycle);
                if (Long.compareUnsigned(past, Long.divideUnsigned(pastCycle, 2L)) > 0) {
                    // 負の値になってしまっているとき
                    if (Long.compareUnsigned(past, pastCycle - ld64(pcm86 + _PCM86.stepclock) * 4L) < 0) {
                        // かなり小さいならリセットをかける
                        past = 1L;
                        st64(pcm86 + _PCM86.lastclock, cur - 1L);
                    } else {
                        // 小さいなら様子見で0扱いとする
                        past = 0L;
                    }
                }
                if (Long.compareUnsigned(past, ld64(pcm86 + _PCM86.stepclock)) >= 0) {
                    // SINT32 latvirbuf = pcm86->virbuf;
                    past = Long.divideUnsigned(past, ld64(pcm86 + _PCM86.stepclock));
                    st64(pcm86 + _PCM86.lastclock, Long.remainderUnsigned(ld64(pcm86 + _PCM86.lastclock) + past * ld64(pcm86 + _PCM86.stepclock), pastCycle));
                    RECALC_NOWCLKWAIT(past);
                }
                past = Long.remainderUnsigned(cur + pastCycle - ld64(pcm86 + _PCM86.lastclock), pastCycle);
                st64(pcm86 + _PCM86.lastclock, Long.remainderUnsigned(cur + pastCycle - Long.divideUnsigned(past * newstepclock + Long.divideUnsigned(ld64(pcm86 + _PCM86.stepclock), 2L), ld64(pcm86 + _PCM86.stepclock)), pastCycle));
                // 補正
                st64(pcm86 + _PCM86.stepclock, newstepclock);
                pcm86_setwaittime();
            }
        }
    }

    public static void pcm86gen_checkbuf(int pcm86, int nCount) {
        int bufs = 0;
        long cur = 0;
        long past = 0;
        long pastCycle = 0;
        long curClock = 0;
        int flagStep = 0;
        curClock = ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) & 0xffffffffL;
        if (pcm86gen_checkbuf_lastClock == 0) {
            flagStep = 0;
        } else {
            flagStep = (int) ((curClock - (pcm86gen_checkbuf_lastClock & 0xffffffffL)) * 1000L / (ld32(Pccore.pccore + PCCORE.realclock) & 0xffffffffL));
        }
        // TRACEOUT(("FS %d", flagStep));
        pastCycle = (0xffffffff & 0xffffffffL) << 6;
        cur = ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) & 0xffffffffL;
        cur <<= 6;
        past = Long.remainderUnsigned(cur + pastCycle - ld64(pcm86 + _PCM86.lastclock), pastCycle);
        if (Long.compareUnsigned(past, Long.divideUnsigned(pastCycle, 2L)) > 0) {
            // 負の値になってしまっているとき
            if (Long.compareUnsigned(past, pastCycle - ld64(pcm86 + _PCM86.stepclock) * 4L) < 0) {
                // かなり小さいならリセットをかける
                past = 1L;
                st64(pcm86 + _PCM86.lastclock, cur - 1L);
            } else {
                // 小さいなら様子見で0扱いとする
                past = 0L;
            }
        }
        if (Long.compareUnsigned(past, ld64(pcm86 + _PCM86.stepclock)) >= 0) {
            past = Long.divideUnsigned(past, ld64(pcm86 + _PCM86.stepclock));
            st64(pcm86 + _PCM86.lastclock, Long.remainderUnsigned(ld64(pcm86 + _PCM86.lastclock) + past * ld64(pcm86 + _PCM86.stepclock), pastCycle));
            RECALC_NOWCLKWAIT(past);
        }
        // pcm86->virbuf = pcm86->realbuf;
        bufs = ld32(pcm86 + _PCM86.realbuf) - ld32(pcm86 + _PCM86.virbuf);
        if (bufs < 0) {
            // 処理落ちてるかもしれない
            if (bufs <= -ld32(pcm86 + _PCM86.fifosize) && ld32(pcm86 + _PCM86.virbuf) < ld32(pcm86 + _PCM86.fifosize)) {
                // 駄目そうな場合
                // TRACEOUT(("CRITCAL buf: real %d, vir %d, (FIFOSIZE: %d) FORCE IRQ", pcm86->realbuf, pcm86->virbuf, pcm86->fifosize));
                bufs &= ~3;
                st32(pcm86 + _PCM86.virbuf, ld32(pcm86 + _PCM86.virbuf) + bufs);
            }
            // TRACEOUT(("buf: real %d, vir %d, (FIFOSIZE: %d) FORCE IRQ", pcm86->realbuf, pcm86->virbuf, pcm86->fifosize));
            // pcm86->lastclock += pcm86->stepclock / 50;
            if (bufunferflag < 2147483647 - flagStep) {
                if (pcm86gen_checkbuf_lastClock != 0) {
                    bufunferflag += flagStep;
                }
            }
        } else {
            // 余裕あり
            // bufs -= PCM86_EXTBUF;
            // if (bufs > 0)
            // {
            // bufs &= ~3;
            // pcm86->realbuf -= bufs;
            // pcm86->readpos += bufs;
            // }
            // TRACEOUT(("%d,%d", pcm86->virbuf, pcm86->realbuf));
            if (ld32(pcm86 + _PCM86.virbuf) > ld32(pcm86 + _PCM86.fifosize) && Integer.compareUnsigned(ld32(pcm86 + _PCM86.realbuf), ld32(pcm86 + _PCM86.stepmask)) > 0 && ld32(pcm86 + _PCM86.realbuf) > ld32(pcm86 + _PCM86.virbuf) + ld32(pcm86 + _PCM86.fifosize) * 3) {
                // if (vbufunferflag < INT_MAX - flagStep)
                // {
                // if (lastClock != 0)
                // {
                // vbufunferflag += flagStep;
                // }
                // TRACEOUT(("v %d", vbufunferflag));
                // }
                st32(pcm86 + _PCM86.virbuf, ld32(pcm86 + _PCM86.virbuf) + (ld32(pcm86 + _PCM86.realbuf) - (ld32(pcm86 + _PCM86.virbuf) - ld32(pcm86 + _PCM86.fifosize) * 3)) / 8);
            }
            // else
            // {
            // vbufunferflag = 0;
            // if (lastClock != 0)
            // {
            // vbufunferflag -= flagStep;
            // }
            // if (vbufunferflag < 0) vbufunferflag = 0;
            // }
            bufunferflag = 0;
        }
        pcm86gen_checkbuf_lastClock = (int) curClock;
    }

    public static int pcm86gen_intrq(int fromFMTimer) {
        int pcm86 = Fmboard.g_pcm86;
        long curclk = ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) & 0xffffffffL;
        // WORKAROUND: データ書き込みから割り込み発生までの時間が短すぎると不具合が起こる場合があるのでわざと遅延
        // XXX: 本当は循環しているのでg_pcm86.lastclockforwaitセットから時間が経ちすぎると不味い
        // しかし仮に500MHzとしたときUINT64が1周するのは40万日くらいなので事実上問題ない
        if ((ldu8(pcm86 + _PCM86.fifo) & 0x20) == 0 || !(Long.compareUnsigned(curclk - ld64(Fmboard.g_pcm86 + 72 + _PCM86_anon.lastclockforwait), datawriteirqwait) >= 0)) {
            return 1 == 0 ? 1 : 0;
        }
        if (ldu8(pcm86 + _PCM86.irqflag) != 0) {
            return 1 == 1 ? 1 : 0;
        }
        if (Nevent.nevent_iswork(Nevent_h.NEVENT_86PCM) == 0) {
            Sound.sound_sync();
            if (ldu8(pcm86 + _PCM86.irqflag) == 0 && (ld32(pcm86 + _PCM86.virbuf) <= ld32(pcm86 + _PCM86.fifosize) || Integer.compareUnsigned(ld32(pcm86 + _PCM86.realbuf), ld32(pcm86 + _PCM86.stepmask)) > 0 && ld32(pcm86 + _PCM86.realbuf) <= ld32(pcm86 + _PCM86.fifosize))) {
                // pcm86->reqirq = 0;
                st8(pcm86 + _PCM86.irqflag, 1);
                return 1 == 1 ? 1 : 0;
            }
        }
        return 1 == 0 ? 1 : 0;
    }
}

// ported from np2kai: cbus/pcm86io.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Pcm86_h;
import vavi.apps.np2kai2.sound.Pcm86c;
import vavi.apps.np2kai2.sound.Pcm86g;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.PCM86CFG;
import vavi.apps.np2kai2.struct._CS4231;
import vavi.apps.np2kai2.struct._PCM86;
import vavi.apps.np2kai2.struct._PCM86_anon;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pcm86io.c
 */
@SuppressWarnings("unused")
public final class Pcm86io {

    private Pcm86io() {}

    public static final int pcm86bits = alloc(8, 4);
    public static final int pcm86rescue = alloc(32, 4);
    public static final int s_irqtable = alloc(8, 4);

    public static final int fp_pcm86_ia460 = fn((Fn.I_I) Pcm86io::pcm86_ia460);
    public static final int fp_pcm86_ia466 = fn((Fn.I_I) Pcm86io::pcm86_ia466);
    public static final int fp_pcm86_ia468 = fn((Fn.I_I) Pcm86io::pcm86_ia468);
    public static final int fp_pcm86_ia46a = fn((Fn.I_I) Pcm86io::pcm86_ia46a);
    public static final int fp_pcm86_inpdummy = fn((Fn.I_I) Pcm86io::pcm86_inpdummy);
    public static final int fp_pcm86_oa460 = fn((Fn.V_II) Pcm86io::pcm86_oa460);
    public static final int fp_pcm86_oa466 = fn((Fn.V_II) Pcm86io::pcm86_oa466);
    public static final int fp_pcm86_oa468 = fn((Fn.V_II) Pcm86io::pcm86_oa468);
    public static final int fp_pcm86_oa46a = fn((Fn.V_II) Pcm86io::pcm86_oa46a);
    public static final int fp_pcm86_oa46c = fn((Fn.V_II) Pcm86io::pcm86_oa46c);

    /** initial values of the static data */
    public static void init_() {
        init8(pcm86bits, 1, 1, 1, 2, 0, 0, 0, 1);
        init32(pcm86rescue, Pcm86_h.PCM86_RESCUE * 32, Pcm86_h.PCM86_RESCUE * 24, Pcm86_h.PCM86_RESCUE * 16, Pcm86_h.PCM86_RESCUE * 12, Pcm86_h.PCM86_RESCUE * 8, Pcm86_h.PCM86_RESCUE * 6, Pcm86_h.PCM86_RESCUE * 4, Pcm86_h.PCM86_RESCUE * 3);
        init8(s_irqtable, 0xff, 0xff, 0xff, 0xff, 0x03, 0x0a, 0x0d, 0x0c);
    }

    public static void pcm86_oa460(int port, int val) {
        // TRACEOUT(("86pcm out %.4x %.2x", port, val));
        st8(Fmboard.g_pcm86 + _PCM86.soundflags, ldu8(Fmboard.g_pcm86 + _PCM86.soundflags) & 0xfe | val & 1);
        Fmboard.fmboard_extenable(val & 1);
    }

    public static void pcm86_oa466(int port, int val) {
        // TRACEOUT(("86pcm out %.4x %.2x", port, val));
        if ((val & 0xe0) == 0xa0) {
            Sound.sound_sync();
            st32(Fmboard.g_pcm86 + _PCM86.vol5, ~val & 15);
            st32(Fmboard.g_pcm86 + _PCM86.volume, ld32(Pcm86c.pcm86cfg + PCM86CFG.vol) * ld32(Fmboard.g_pcm86 + _PCM86.vol5));
        }
    }

    public static void pcm86_oa468(int port, int val) {
        int xchgbit = 0;
        long curclk = ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) & 0xffffffffL;
        // TRACEOUT(("86pcm out %.4x %.2x", port, val));
        Sound.sound_sync();
        xchgbit = ldu8(Fmboard.g_pcm86 + _PCM86.fifo) ^ val;
        // バッファリセット判定
        if ((xchgbit & 8) != 0) {
            if ((val & 8) != 0) {
                // バッファリセット
                st32(Fmboard.g_pcm86 + _PCM86.wrtpos, 0);
                st32(Fmboard.g_pcm86 + _PCM86.readpos, 0);
                st32(Fmboard.g_pcm86 + _PCM86.realbuf, 0);
                st32(Fmboard.g_pcm86 + _PCM86.virbuf, 0);
                st64(Fmboard.g_pcm86 + _PCM86.lastclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) & 0xffffffffL);
                st64(Fmboard.g_pcm86 + _PCM86.lastclock, ld64(Fmboard.g_pcm86 + _PCM86.lastclock) << 6);
                st64(Fmboard.g_pcm86 + 72 + _PCM86_anon.lastclockforwait, curclk);
            }
        }
        // 割り込み消去
        if ((val & 0x10) == 0) {
            st8(Fmboard.g_pcm86 + _PCM86.irqflag, 0);
            if (ld32(Fmboard.g_pcm86 + _PCM86.virbuf) == 0) {
                // WORKAROUND: 割り込みクリア時にバッファが空の状態だったら、長めの割り込み待ちを入れる
                st64(Fmboard.g_pcm86 + 72 + _PCM86_anon.lastclockforwait, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) & 0xffffffffL);
            }
        }
        // 割り込み条件を満たしていれば強制的に割り込む　ポリスノーツ用
        if (ld32(Fmboard.g_pcm86 + _PCM86.virbuf) <= ld32(Fmboard.g_pcm86 + _PCM86.fifosize)) {
            st8(Fmboard.g_pcm86 + _PCM86.irqflag, 1);
        }
        // サンプリングレート変更
        if ((xchgbit & 7) != 0) {
            st32(Fmboard.g_pcm86 + _PCM86.rescue, ld32(pcm86rescue + (val & 7) * 4) << ldu8(Fmboard.g_pcm86 + _PCM86.stepbit));
            Pcm86c.pcm86_setpcmrate(val);
        }
        st8(Fmboard.g_pcm86 + _PCM86.fifo, val);
        if ((xchgbit & 0x80) != 0 && (val & 0x80) != 0) {
            st64(Fmboard.g_pcm86 + _PCM86.lastclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) & 0xffffffffL);
            st64(Fmboard.g_pcm86 + _PCM86.lastclock, ld64(Fmboard.g_pcm86 + _PCM86.lastclock) << 6);
        }
        if (ldu8(Fmboard.g_pcm86 + _PCM86.reqirq) != 0) {
            Pcm86c.pcm86_setnextintr();
        }
    }

    public static void pcm86_oa46a(int port, int val) {
        // TRACEOUT(("86pcm out %.4x %.2x", port, val));
        Sound.sound_sync();
        if ((ldu8(Fmboard.g_pcm86 + _PCM86.fifo) & 0x20) != 0) {
            if (val != 0xff) {
                st32(Fmboard.g_pcm86 + _PCM86.fifosize, val + 1 << 7);
            } else {
                st32(Fmboard.g_pcm86 + _PCM86.fifosize, 0x7ffc);
            }
        } else {
            if ((val & 0xf) == 0xf) {
                return;
            }
            st8(Fmboard.g_pcm86 + _PCM86.dactrl, val);
            st8(Fmboard.g_pcm86 + _PCM86.stepbit, ldu8(pcm86bits + (val >> 4 & 7)));
            st32(Fmboard.g_pcm86 + _PCM86.stepmask, (1 << ldu8(Fmboard.g_pcm86 + _PCM86.stepbit)) - 1);
            st32(Fmboard.g_pcm86 + _PCM86.rescue, ld32(pcm86rescue + (ldu8(Fmboard.g_pcm86 + _PCM86.fifo) & 7) * 4) << ldu8(Fmboard.g_pcm86 + _PCM86.stepbit));
        }
        if (ldu8(Fmboard.g_pcm86 + _PCM86.reqirq) != 0) {
            Pcm86c.pcm86_setnextintr();
        }
    }

    public static void pcm86_oa46c(int port, int val) {
        long addClock = 0L;
        // TRACEOUT(("86pcm out %.4x %.2x", port, val));
        if (ld32(Fmboard.g_pcm86 + _PCM86.virbuf) < Pcm86_h.PCM86_LOGICALBUF) {
            st32(Fmboard.g_pcm86 + _PCM86.virbuf, ld32(Fmboard.g_pcm86 + _PCM86.virbuf) + 1);
        }
        st8(Fmboard.g_pcm86 + _PCM86.buffer + ld32(Fmboard.g_pcm86 + _PCM86.wrtpos), val);
        st32(Fmboard.g_pcm86 + _PCM86.wrtpos, ld32(Fmboard.g_pcm86 + _PCM86.wrtpos) + 1 & Pcm86_h.PCM86_BUFMSK);
        st32(Fmboard.g_pcm86 + _PCM86.realbuf, ld32(Fmboard.g_pcm86 + _PCM86.realbuf) + 1);
        // バッファオーバーフローの監視
        if (ld32(Fmboard.g_pcm86 + _PCM86.realbuf) >= Pcm86_h.PCM86_LOGICALBUF + ld32(Fmboard.g_pcm86 + _PCM86.rescue)) {
            st32(Fmboard.g_pcm86 + _PCM86.realbuf, ld32(Fmboard.g_pcm86 + _PCM86.realbuf) - 4);
            st32(Fmboard.g_pcm86 + _PCM86.readpos, ld32(Fmboard.g_pcm86 + _PCM86.readpos) + 4 & Pcm86_h.PCM86_BUFMSK);
        }
        // g_pcm86.write = 1;
        st8(Fmboard.g_pcm86 + _PCM86.reqirq, 1);
        // WORKAROUND: ウェイト時間はfifosizeに比例するものとする 根拠なし　元のdatawriteirqwaitは8192の場合の実験値
        if (ld32(Fmboard.g_pcm86 + _PCM86.fifosize) < 8192) {
            addClock = Pcm86c.datawriteirqwait - Long.divideUnsigned(Pcm86c.datawriteirqwait * (long) ld32(Fmboard.g_pcm86 + _PCM86.fifosize), 8192L);
        }
        // WORKAROUND: バッファがFIFO割り込みサイズの2倍以上満たされているか、フル状態か、FIFO割り込みサイズが小さいなら割り込みウェイトはかけないことにする 根拠なし
        // 上の「ウェイト時間はfifosizeに比例する」だけあればOK？？
        if (ld32(Fmboard.g_pcm86 + _PCM86.virbuf) > ld32(Fmboard.g_pcm86 + _PCM86.fifosize) * 2 || ld32(Fmboard.g_pcm86 + _PCM86.virbuf) >= Pcm86_h.PCM86_LOGICALBUF) {
            addClock = Pcm86c.datawriteirqwait;
        }
        st64(Fmboard.g_pcm86 + 72 + _PCM86_anon.lastclockforwait, (ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) & 0xffffffffL) + addClock);
        // バッファオーバーフローの監視
        // align4決めウチ
        // g_pcm86.write = 1;
    }

    public static int pcm86_ia460(int port) {
        return ldu8(Fmboard.g_pcm86 + _PCM86.soundflags);
    }

    public static int pcm86_ia466(int port) {
        final int fp = enter(32);
        long cur = 0;
        long past = 0;
        long pastCycle = 0;
        long cnt = 0;
        long stepclock = 0;
        int ret = 0;
        final int smpsize = fp + 0;
        init32(smpsize, 0, 2, 2, 4, 0, 1, 1, 2);
        stepclock = ld64(Fmboard.g_pcm86 + _PCM86.stepclock);
        pastCycle = (0xffffffff & 0xffffffffL) << 6;
        cur = ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) & 0xffffffffL;
        cur <<= 6;
        past = Long.remainderUnsigned(cur + pastCycle - ld64(Fmboard.g_pcm86 + _PCM86.lastclock), pastCycle);
        if (Long.compareUnsigned(past, Long.divideUnsigned(pastCycle, 2L)) > 0) {
            // 負の値になってしまっているとき
            if (Long.compareUnsigned(past, pastCycle - stepclock * 4L) < 0) {
                // かなり小さいならリセットをかける
                past = 1L;
                st64(Fmboard.g_pcm86 + _PCM86.lastclock, cur - 1L);
            } else {
                // 小さいなら様子見で0扱いとする
                past = 0L;
            }
        }
        if (Long.compareUnsigned(past, ld64(Fmboard.g_pcm86 + _PCM86.stepclock)) >= 0) {
            cnt = Long.divideUnsigned(past, stepclock);
            st64(Fmboard.g_pcm86 + _PCM86.lastclock, Long.remainderUnsigned(ld64(Fmboard.g_pcm86 + _PCM86.lastclock) + cnt * stepclock, pastCycle));
            past -= cnt * stepclock;
            if ((ldu8(Fmboard.g_pcm86 + _PCM86.fifo) & 0x80) != 0) {
                Pcm86c.RECALC_NOWCLKWAIT(cnt);
            }
        }
        ret = Long.compareUnsigned(past << 1, stepclock) >= 0 ? 1 : 0;
        if (ld32(Fmboard.g_pcm86 + _PCM86.virbuf) >= Pcm86_h.PCM86_LOGICALBUF) {
            // バッファフル
            ret = ret | 0x80;
        } else if (Integer.compareUnsigned(ld32(Fmboard.g_pcm86 + _PCM86.virbuf), ld32(Fmboard.g_pcm86 + _PCM86.stepmask)) <= 0) {
            // バッファ０ stepmask以下のときも実質空
            ret = ret | 0x40;
        }
        // TRACEOUT(("86pcm in %.4x %.2x", port, ret));
        leave(fp + 32);
        return ret;
    }

    public static int pcm86_ia468(int port) {
        int ret = 0;
        ret = ldu8(Fmboard.g_pcm86 + _PCM86.fifo) & ~0x10;
        if (Pcm86c.pcm86gen_intrq(0) != 0) {
            ret = ret | 0x10;
        }
        // むしろこう？
        // g_pcm86.write = 0;
        // TRACEOUT(("86pcm in %.4x %.2x", port, ret));
        return ret;
    }

    public static int pcm86_ia46a(int port) {
        // TRACEOUT(("86pcm in %.4x %.2x", port, g_pcm86.dactrl));
        return ldu8(Fmboard.g_pcm86 + _PCM86.dactrl);
    }

    public static int pcm86_inpdummy(int port) {
        return 0;
    }

    /**
     * Reset
     * @param[in] cDipSw Dip switch
     */
    public static void pcm86io_setopt(int cDipSw) {
        st8(Fmboard.g_pcm86 + _PCM86.soundflags, ~cDipSw >> 1 & 0x70);
        st8(Fmboard.g_pcm86 + _PCM86.irq, ldu8(s_irqtable + (cDipSw >> 2 & 7)));
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR) {
            st8(Fmboard.g_pcm86 + _PCM86.soundflags, 0x41);
            Fmboard.fmboard_extenable(1);
            st8(Fmboard.cs4231 + _CS4231.devvolume + 0xfd, ldu8(Fmboard.g_pcm86 + _PCM86.irq));
            st8(Fmboard.cs4231 + _CS4231.devvolume + 0xfc, ldu8(Fmboard.g_opna + OPNA.s + tagOpnaState.irq));
        }
    }

    public static void pcm86io_bind() {
        Sound.sound_streamregist(Fmboard.g_pcm86, Pcm86g.fp_pcm86gen_getpcm);
        Iocore.iocore_attachout(0xa460, fp_pcm86_oa460);
        Iocore.iocore_attachout(0xa466, fp_pcm86_oa466);
        Iocore.iocore_attachout(0xa468, fp_pcm86_oa468);
        Iocore.iocore_attachout(0xa46a, fp_pcm86_oa46a);
        Iocore.iocore_attachout(0xa46c, fp_pcm86_oa46c);
        Iocore.iocore_attachinp(0xa460, fp_pcm86_ia460);
        Iocore.iocore_attachinp(0xa462, fp_pcm86_inpdummy);
        Iocore.iocore_attachinp(0xa464, fp_pcm86_inpdummy);
        Iocore.iocore_attachinp(0xa466, fp_pcm86_ia466);
        Iocore.iocore_attachinp(0xa468, fp_pcm86_ia468);
        Iocore.iocore_attachinp(0xa46a, fp_pcm86_ia46a);
        Iocore.iocore_attachinp(0xa46c, fp_pcm86_inpdummy);
        Iocore.iocore_attachinp(0xa46e, fp_pcm86_inpdummy);
    }

    public static void pcm86io_unbind() {
        Iocore.iocore_detachout(0xa460);
        Iocore.iocore_detachout(0xa466);
        Iocore.iocore_detachout(0xa468);
        Iocore.iocore_detachout(0xa46a);
        Iocore.iocore_detachout(0xa46c);
        Iocore.iocore_detachinp(0xa460);
        Iocore.iocore_detachinp(0xa462);
        Iocore.iocore_detachinp(0xa464);
        Iocore.iocore_detachinp(0xa466);
        Iocore.iocore_detachinp(0xa468);
        Iocore.iocore_detachinp(0xa46a);
        Iocore.iocore_detachinp(0xa46c);
        Iocore.iocore_detachinp(0xa46e);
    }
}

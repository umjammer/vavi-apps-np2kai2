// ported from np2kai: sound/opntimer.c

package vavi.apps.np2kai2.sound;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._NEVENT;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._PCM86;
import vavi.apps.np2kai2.struct.tagOpnaState;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * opntimer.c
 */
@SuppressWarnings("unused")
public final class Opntimer {

    private Opntimer() {}

    /**
     * IRQ
     */
    public static final int s_irqtable = alloc(4, 4);

    public static final int fp_fmport_a = fn((Fn.V_I) Opntimer::fmport_a);
    public static final int fp_fmport_b = fn((Fn.V_I) Opntimer::fmport_b);

    /** initial values of the static data */
    public static void init_() {
        init8(s_irqtable, 0x03, 0x0d, 0x0a, 0x0c);
    }

    /**
     * Rise Timer-A
     * @param[in] opna The instance
     * @param[in] absolute If ture is absolute
     */
    public static void set_fmtimeraevent(int opna, int absolute) {
        int l = 0;
        int OPNAidx = 0;
        int v_NEVENT_FMTIMERA = 0;
        int v_NEVENT_FMTIMERB = 0;
        OPNAidx = opna == Fmboard.g_opna + 1 * OPNA.SIZEOF ? 1 : 0;
        v_NEVENT_FMTIMERA = OPNAidx == 0 ? Nevent_h.NEVENT_FMTIMERA : Nevent_h.NEVENT_FMTIMER2A;
        v_NEVENT_FMTIMERB = OPNAidx == 0 ? Nevent_h.NEVENT_FMTIMERB : Nevent_h.NEVENT_FMTIMER2B;
        l = 18 * (1024 - (ldu8(opna + OPNA.s + tagOpnaState.reg + 0x24) << 2 | ldu8(opna + OPNA.s + tagOpnaState.reg + 0x25) & 3));
        if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0) {
            l = l * 1248 / 625;
        } else {
            l = l * 1536 / 625;
        }
        l = l * ld32(Pccore.pccore + PCCORE.multiple);
        // TRACEOUT(("FMTIMER-A: %08x-%d", l, absolute));
        Nevent.nevent_set(v_NEVENT_FMTIMERA, l, fp_fmport_a, absolute);
    }

    /**
     * Rise Timer-B
     * @param[in] opna The instance
     * @param[in] absolute If ture is absolute
     */
    public static void set_fmtimerbevent(int opna, int absolute) {
        int l = 0;
        int OPNAidx = 0;
        int v_NEVENT_FMTIMERA = 0;
        int v_NEVENT_FMTIMERB = 0;
        OPNAidx = opna == Fmboard.g_opna + 1 * OPNA.SIZEOF ? 1 : 0;
        v_NEVENT_FMTIMERA = OPNAidx == 0 ? Nevent_h.NEVENT_FMTIMERA : Nevent_h.NEVENT_FMTIMER2A;
        v_NEVENT_FMTIMERB = OPNAidx == 0 ? Nevent_h.NEVENT_FMTIMERB : Nevent_h.NEVENT_FMTIMER2B;
        l = 288 * (256 - ldu8(opna + OPNA.s + tagOpnaState.reg + 0x26));
        if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0) {
            l = l * 1248 / 625;
        } else {
            // 5MHz
            l = l * 1536 / 625;
        }
        l = l * ld32(Pccore.pccore + PCCORE.multiple);
        // TRACEOUT(("FMTIMER-B: %08x-%d", l, absolute));
        Nevent.nevent_set(v_NEVENT_FMTIMERB, l, fp_fmport_b, absolute);
    }

    /**
     * Timer-A event
     * @param[in] item The item of event
     */
    public static void fmport_a(int item) {
        int opna = ld32(item + _NEVENTITEM.userData);
        int intreq = 1 == 0 ? 1 : 0;
        if (opna == 0) {
            return;
        }
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            if (ldu8(Fmboard.g_pcm86 + _PCM86.irq) == ldu8(opna + OPNA.s + tagOpnaState.irq)) {
                intreq = Pcm86c.pcm86gen_intrq(1);
                if ((ldu8(opna + OPNA.s + tagOpnaState.status) & 0x01) == 0 && ldu8(Fmboard.g_pcm86 + _PCM86.irqflag) != 0) {
                    intreq = 1 == 1 ? 1 : 0;
                }
            }
            if ((ldu8(opna + OPNA.s + tagOpnaState.reg + 0x27) & 0x04) != 0 && (ldu8(opna + OPNA.s + tagOpnaState.status) & 0x01) == 0) {
                st8(opna + OPNA.s + tagOpnaState.status, ldu8(opna + OPNA.s + tagOpnaState.status) | 0x01);
                intreq = 1 == 1 ? 1 : 0;
            }
            if (intreq != 0 && ldu8(opna + OPNA.s + tagOpnaState.irq) != 0xff) {
                Pic.pic_setirq(ldu8(opna + OPNA.s + tagOpnaState.irq));
            }
            set_fmtimeraevent(opna, Nevent_h.NEVENT_RELATIVE);
            if ((ldu8(opna + OPNA.s + tagOpnaState.reg + 0x27) & 0xc0) == 0x80) {
                Opngenc.opngen_csm(opna + OPNA.opngen);
            }
        }
    }

    /**
     * Timer-B event
     * @param[in] item The item of event
     */
    public static void fmport_b(int item) {
        int opna = ld32(item + _NEVENTITEM.userData);
        int intreq = 1 == 0 ? 1 : 0;
        if (opna == 0) {
            return;
        }
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            if (ldu8(Fmboard.g_pcm86 + _PCM86.irq) == ldu8(opna + OPNA.s + tagOpnaState.irq)) {
                intreq = Pcm86c.pcm86gen_intrq(1);
                if ((ldu8(opna + OPNA.s + tagOpnaState.status) & 0x02) == 0 && ldu8(Fmboard.g_pcm86 + _PCM86.irqflag) != 0) {
                    intreq = 1 == 1 ? 1 : 0;
                }
            }
            if ((ldu8(opna + OPNA.s + tagOpnaState.reg + 0x27) & 0x08) != 0 && (ldu8(opna + OPNA.s + tagOpnaState.status) & 0x02) == 0) {
                st8(opna + OPNA.s + tagOpnaState.status, ldu8(opna + OPNA.s + tagOpnaState.status) | 0x02);
                intreq = 1 == 1 ? 1 : 0;
            }
            if (intreq != 0 && ldu8(opna + OPNA.s + tagOpnaState.irq) != 0xff) {
                Pic.pic_setirq(ldu8(opna + OPNA.s + tagOpnaState.irq));
            }
            set_fmtimerbevent(opna, Nevent_h.NEVENT_RELATIVE);
        }
    }

    /**
     * Reset
     * @param[in] opna The instance
     * @param[in] nIrq DIPSW
     * @param[in] nTimerA The ID of Timer-A
     * @param[in] nTimerB The ID of Timer-B
     */
    public static void opna_timer(int opna, int nIrq, int nTimerA, int nTimerB) {
        st8(opna + OPNA.s + tagOpnaState.intr, nIrq & 0xc0);
        if ((nIrq & 0x10) != 0) {
            st8(opna + OPNA.s + tagOpnaState.irq, ldu8(s_irqtable + (nIrq >>> 6)));
        }
        st32(Nevent.g_nevent + _NEVENT.item + nTimerA * _NEVENTITEM.SIZEOF + _NEVENTITEM.userData, opna);
        st32(Nevent.g_nevent + _NEVENT.item + nTimerB * _NEVENTITEM.SIZEOF + _NEVENTITEM.userData, opna);
    }

    /**
     * Write the register
     * @param[in] opna The instance
     * @param[in] cData The data
     */
    public static void opna_settimer(int opna, int cData) {
        // TRACEOUT(("fm 27 %x [%.4x:%.4x]", cData, CPU_CS, CPU_IP));
        int OPNAidx = 0;
        int v_NEVENT_FMTIMERA = 0;
        int v_NEVENT_FMTIMERB = 0;
        OPNAidx = opna == Fmboard.g_opna + 1 * OPNA.SIZEOF ? 1 : 0;
        v_NEVENT_FMTIMERA = OPNAidx == 0 ? Nevent_h.NEVENT_FMTIMERA : Nevent_h.NEVENT_FMTIMER2A;
        v_NEVENT_FMTIMERB = OPNAidx == 0 ? Nevent_h.NEVENT_FMTIMERB : Nevent_h.NEVENT_FMTIMER2B;
        if ((cData & 0x10) != 0) {
            // nevent_reset((NEVENTID)v_NEVENT_FMTIMERA);
            st8(opna + OPNA.s + tagOpnaState.reg + 0x27, ldu8(opna + OPNA.s + tagOpnaState.reg + 0x27) & ~0x10);
            st8(opna + OPNA.s + tagOpnaState.status, ldu8(opna + OPNA.s + tagOpnaState.status) & ~0x01);
        }
        if ((cData & 0x20) != 0) {
            // nevent_reset((NEVENTID)v_NEVENT_FMTIMERB);
            st8(opna + OPNA.s + tagOpnaState.reg + 0x27, ldu8(opna + OPNA.s + tagOpnaState.reg + 0x27) & ~0x20);
            st8(opna + OPNA.s + tagOpnaState.status, ldu8(opna + OPNA.s + tagOpnaState.status) & ~0x02);
        }
        st8(opna + OPNA.s + tagOpnaState.status, ldu8(opna + OPNA.s + tagOpnaState.status) & ~((cData & 0x30) >> 4));
        if ((cData & 0x01) != 0) {
            if (Nevent.nevent_iswork(v_NEVENT_FMTIMERA) == 0) {
                set_fmtimeraevent(opna, Nevent_h.NEVENT_ABSOLUTE);
            }
        } else {
            Nevent.nevent_reset(v_NEVENT_FMTIMERA);
        }
        if ((cData & 0x02) != 0) {
            if (Nevent.nevent_iswork(v_NEVENT_FMTIMERB) == 0) {
                set_fmtimerbevent(opna, Nevent_h.NEVENT_ABSOLUTE);
            }
        } else {
            Nevent.nevent_reset(v_NEVENT_FMTIMERB);
        }
        if (((cData & 0x03) == 0 || (cData & 0x30) != 0) && ldu8(opna + OPNA.s + tagOpnaState.irq) != 0xff) {
            int pcm86 = Fmboard.g_pcm86;
            if (ldu8(pcm86 + _PCM86.irq) != ldu8(opna + OPNA.s + tagOpnaState.irq) || ldu8(pcm86 + _PCM86.irqflag) == 0) {
                Pic.pic_resetirq(ldu8(opna + OPNA.s + tagOpnaState.irq));
            }
        }
    }
}

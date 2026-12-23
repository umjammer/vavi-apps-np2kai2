// ported from np2kai: io/pic.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Interface;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._PIC;
import vavi.apps.np2kai2.struct._PICITEM;
import vavi.apps.np2kai2.struct._PIT;
import vavi.apps.np2kai2.struct._PITCH;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pic.c
 */
@SuppressWarnings("unused")
public final class Pic {

    private Pic() {}

    public static final int PIC_OCW2_L = 7;
    public static final int PIC_OCW2_EOI = 32;
    public static final int PIC_OCW2_SL = 64;
    public static final int PIC_OCW2_R = 128;
    public static final int PIC_OCW3_RIS = 1;
    public static final int PIC_OCW3_RR = 2;
    public static final int PIC_OCW3_P = 4;
    public static final int PIC_OCW3_SMM = 32;
    public static final int PIC_OCW3_ESMM = 64;

    public static final int def_master = alloc(_PICITEM.SIZEOF, 4);
    public static final int def_slave = alloc(_PICITEM.SIZEOF, 4);
    public static final int pico00 = alloc(16, 4);
    public static final int pici00 = alloc(16, 4);

    public static final int fp_pic_bind = fn((Fn.V_) Pic::pic_bind);
    public static final int fp_pic_i00 = fn((Fn.I_I) Pic::pic_i00);
    public static final int fp_pic_i02 = fn((Fn.I_I) Pic::pic_i02);
    public static final int fp_pic_o00 = fn((Fn.V_II) Pic::pic_o00);
    public static final int fp_pic_o02 = fn((Fn.V_II) Pic::pic_o02);
    public static final int fp_pic_reset = fn((Fn.V_I) Pic::pic_reset);
    public static final int fp_picmask = fn((Fn.V_I) Pic::picmask);

    /** initial values of the static data */
    public static void init_() {
        init8(def_master + _PICITEM.icw, 0x11, 0x08, 0x80, 0x1d);
        st8(def_master + _PICITEM.imr, 0x7d);
        init8(def_slave + _PICITEM.icw, 0x11, 0x10, 0x07, 0x09);
        st8(def_slave + _PICITEM.imr, 0x71);
        init32(pico00, fp_pic_o00, fp_pic_o02);
        init32(pici00, fp_pic_i00, fp_pic_i02);
    }

    public static void pic_enter_criticalsection() {
    }

    public static void pic_leave_criticalsection() {
    }

    public static void pic_irq() {
        // ver0.78
        int p = 0;
        int mir = 0;
        int sir = 0;
        int num = 0;
        int bit = 0;
        int slave = 0;
        int intrtmp = 0;
        // 割込み許可？
        // workaround
        // if (!(np2haxstat.state._eflags & I_FLAG)) {
        // return;
        // }
        if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 1 << 9) == 0) {
            return;
        }
        p = Iocore.pic;
        pic_enter_criticalsection();
        sir = ldu8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.irr) & ~ldu8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.imr);
        slave = 1 << (ldu8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.icw + 2) & 7);
        mir = ldu8(p + _PIC.pi + _PICITEM.irr);
        if (sir != 0) {
            mir = mir | slave;
        }
        mir = mir & ~ldu8(p + _PIC.pi + _PICITEM.imr);
        if (mir == 0) {
            pic_leave_criticalsection();
            return;
        }
        if ((ldu8(p + _PIC.pi + _PICITEM.ocw3) & PIC_OCW3_SMM) == 0) {
            mir = mir | ldu8(p + _PIC.pi + _PICITEM.isr);
        }
        num = ldu8(p + _PIC.pi + _PICITEM.pry);
        bit = 1 << num & 0xff;
        while ((mir & bit) == 0) {
            num = num + 1 & 7;
            bit = 1 << num & 0xff;
        }
        if ((ldu8(p + _PIC.pi + _PICITEM.icw + 2) & bit) != 0) {
            // スレーヴ
            if (sir == 0) {
                pic_leave_criticalsection();
                return;
            }
            if ((ldu8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.ocw3) & PIC_OCW3_SMM) == 0) {
                sir = sir | ldu8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.isr);
            }
            num = ldu8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.pry);
            bit = 1 << num & 0xff;
            while ((sir & bit) == 0) {
                num = num + 1 & 7;
                bit = 1 << num & 0xff;
            }
            if ((ldu8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.isr) & bit) == 0) {
                st8(p + _PIC.pi + _PICITEM.isr, ldu8(p + _PIC.pi + _PICITEM.isr) | slave);
                st8(p + _PIC.pi + _PICITEM.irr, ldu8(p + _PIC.pi + _PICITEM.irr) & ~slave);
                st8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.isr, ldu8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.isr) | bit);
                st8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.irr, ldu8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.irr) & ~bit);
                // TRACEOUT(("hardware-int %.2x", (p->pi[1].icw[1] & 0xf8) | num));
                intrtmp = ldu8(p + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.icw + 1) & 0xf8 | num;
                pic_leave_criticalsection();
                Interface.ia32_interrupt(intrtmp, 0);
            } else {
                pic_leave_criticalsection();
            }
        } else if ((ldu8(p + _PIC.pi + _PICITEM.isr) & bit) == 0) {
            // マスター
            st8(p + _PIC.pi + _PICITEM.isr, ldu8(p + _PIC.pi + _PICITEM.isr) | bit);
            st8(p + _PIC.pi + _PICITEM.irr, ldu8(p + _PIC.pi + _PICITEM.irr) & ~bit);
            if (num == 0) {
                Nevent.nevent_reset(Nevent_h.NEVENT_PICMASK);
            }
            // TRACEOUT(("hardware-int %.2x [%.4x:%.4x]", (p->pi[0].icw[1] & 0xf8) | num, CPU_CS, CPU_IP));
            intrtmp = ldu8(p + _PIC.pi + _PICITEM.icw + 1) & 0xf8 | num;
            pic_leave_criticalsection();
            Interface.ia32_interrupt(intrtmp, 0);
        } else {
            pic_leave_criticalsection();
        }
    }

    /**
     * 簡易モード(SYSTEM TIMERだけ)
     */
    public static void picmask(int item) {
        int pi = 0;
        pic_enter_criticalsection();
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            pi = Iocore.pic + _PIC.pi;
            st8(pi + _PICITEM.irr, ldu8(pi + _PICITEM.irr) & ~(ldu8(pi + _PICITEM.imr) & Pic_h.PIC_SYSTEMTIMER));
        }
        pic_leave_criticalsection();
    }

    public static void pic_setirq(int irq) {
        int pi = 0;
        int bit = 0;
        pic_enter_criticalsection();
        pi = Iocore.pic + _PIC.pi;
        bit = 1 << (irq & 7);
        if ((irq & 8) == 0) {
            st8(pi + _PICITEM.irr, ldu8(pi + _PICITEM.irr) | bit);
            if ((ldu8(pi + _PICITEM.imr) & bit) != 0) {
                if ((bit & Pic_h.PIC_SYSTEMTIMER) != 0) {
                    if ((ldu8(Iocore.pit + _PIT.ch + _PITCH.ctrl) & 0x0c) == 0x04) {
                        int cnt = 0;
                        // ver0.29
                        if (ldu16(Iocore.pit + _PIT.ch + _PITCH.value) > 8) {
                            cnt = ld32(Pccore.pccore + PCCORE.multiple) * ldu16(Iocore.pit + _PIT.ch + _PITCH.value);
                            cnt >>= 2;
                        } else {
                            cnt = ld32(Pccore.pccore + PCCORE.multiple) << 16 - 2;
                        }
                        Nevent.nevent_set(Nevent_h.NEVENT_PICMASK, cnt, fp_picmask, Nevent_h.NEVENT_ABSOLUTE);
                    }
                }
            }
            if ((ldu8(pi + _PICITEM.isr) & bit) != 0) {
                if ((bit & Pic_h.PIC_CRTV) != 0) {
                    st8(pi + _PICITEM.irr, ldu8(pi + _PICITEM.irr) & ~Pic_h.PIC_CRTV);
                    st8(Iocore.gdc + _GDC.vsyncint, 1);
                }
            }
        } else {
            st8(pi + 1 * _PICITEM.SIZEOF + _PICITEM.irr, ldu8(pi + 1 * _PICITEM.SIZEOF + _PICITEM.irr) | bit);
        }
        pic_leave_criticalsection();
    }

    public static void pic_resetirq(int irq) {
        int pi = 0;
        pic_enter_criticalsection();
        pi = Iocore.pic + _PIC.pi + (irq >> 3 & 1) * _PICITEM.SIZEOF;
        st8(pi + _PICITEM.irr, ldu8(pi + _PICITEM.irr) & ~(1 << (irq & 7)));
        pic_leave_criticalsection();
    }

    /**
     * ---- I/O
     */
    public static void pic_o00(int port, int dat) {
        int picp = 0;
        int level = 0;
        int ocw3 = 0;
        pic_enter_criticalsection();
        // TRACEOUT(("pic %x %x", port, dat));
        picp = Iocore.pic + _PIC.pi + (port >>> 3 & 1) * _PICITEM.SIZEOF;
        st8(picp + _PICITEM.writeicw, 0);
        switch (dat & 0x18) {
        case 0x00:
            if ((dat & PIC_OCW2_SL) != 0) {
                level = dat & PIC_OCW2_L;
            } else {
                if (ldu8(picp + _PICITEM.isr) == 0) {
                    break;
                }
                level = ldu8(picp + _PICITEM.pry);
                while ((ldu8(picp + _PICITEM.isr) & 1 << level) == 0) {
                    level = level + 1 & 7;
                }
            }
            if ((dat & PIC_OCW2_R) != 0) {
                st8(picp + _PICITEM.pry, level + 1 & 7);
            }
            if ((dat & PIC_OCW2_EOI) != 0) {
                st8(picp + _PICITEM.isr, ldu8(picp + _PICITEM.isr) & ~(1 << level));
            }
            Nevent.nevent_forceexit();
            // mainloop exit
            break;
        case 0x08:
            ocw3 = ldu8(picp + _PICITEM.ocw3);
            if ((dat & PIC_OCW3_RR) == 0) {
                dat = dat & PIC_OCW3_RIS;
                dat = dat | ocw3 & PIC_OCW3_RIS;
            }
            if ((dat & PIC_OCW3_ESMM) == 0) {
                dat = dat & ~PIC_OCW3_SMM;
                dat = dat | ocw3 & PIC_OCW3_SMM;
            }
            st8(picp + _PICITEM.ocw3, dat);
            break;
        default:
            st8(picp + _PICITEM.icw, dat);
            st8(picp + _PICITEM.imr, 0);
            st8(picp + _PICITEM.irr, 0);
            st8(picp + _PICITEM.ocw3, 0);
            st8(picp + _PICITEM.pry, 0);
            st8(picp + _PICITEM.writeicw, 1);
            break;
        }
        pic_leave_criticalsection();
    }

    public static void pic_o02(int port, int dat) {
        int picp = 0;
        pic_enter_criticalsection();
        // TRACEOUT(("pic %x %x", port, dat));
        picp = Iocore.pic + _PIC.pi + (port >>> 3 & 1) * _PICITEM.SIZEOF;
        if (ldu8(picp + _PICITEM.writeicw) == 0) {
            int set = 0;
            set = ldu8(picp + _PICITEM.imr) & ~dat;
            // リセットされたビットは割り込みある？
            if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 1 << 9) == 0 || (ldu8(picp + _PICITEM.irr) & set) == 0) {
                st8(picp + _PICITEM.imr, dat);
                pic_leave_criticalsection();
                return;
            }
            st8(picp + _PICITEM.imr, dat);
        } else {
            st8(picp + _PICITEM.icw + ldu8(picp + _PICITEM.writeicw), dat);
            st8(picp + _PICITEM.writeicw, ldu8(picp + _PICITEM.writeicw) + 1 & 0xff);
            if (ldu8(picp + _PICITEM.writeicw) >= 3 + (ldu8(picp + _PICITEM.icw) & 1)) {
                st8(picp + _PICITEM.writeicw, 0);
            }
        }
        pic_leave_criticalsection();
        Nevent.nevent_forceexit();
    }

    public static int pic_i00(int port) {
        int picp = 0;
        picp = Iocore.pic + _PIC.pi + (port >>> 3 & 1) * _PICITEM.SIZEOF;
        if ((ldu8(picp + _PICITEM.ocw3) & PIC_OCW3_RIS) == 0) {
            return ldu8(picp + _PICITEM.irr);
        } else {
            return ldu8(picp + _PICITEM.isr);
        }
    }

    public static int pic_i02(int port) {
        int picp = 0;
        picp = Iocore.pic + _PIC.pi + (port >>> 3 & 1) * _PICITEM.SIZEOF;
        return ldu8(picp + _PICITEM.imr);
    }

    public static void pic_initialize() {
    }

    public static void pic_deinitialize() {
    }

    public static void pic_reset(int pConfig) {
        copy(Iocore.pic + _PIC.pi, def_master, _PICITEM.SIZEOF);
        copy(Iocore.pic + _PIC.pi + 1 * _PICITEM.SIZEOF, def_slave, _PICITEM.SIZEOF);
    }

    public static void pic_bind() {
        Iocore.iocore_attachsysoutex(0x0000, 0x0cf1, pico00, 4);
        Iocore.iocore_attachsysinpex(0x0000, 0x0cf1, pici00, 4);
    }
}

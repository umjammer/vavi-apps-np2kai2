// ported from np2kai: cbus/pc9861k.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.io.Pic_h;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.sdl.Commng;
import vavi.apps.np2kai2.sdl.Commng_h;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._COMMNG;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._PC9861CH;
import vavi.apps.np2kai2.struct._PC9861K;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pc9861k.c
 */
@SuppressWarnings("unused")
public final class Pc9861k {

    private Pc9861k() {}

    public static final int pc9861k = alloc(_PC9861K.SIZEOF, 4);
    public static int cm_pc9861ch1;
    public static int cm_pc9861ch2;
    public static final int pc9861k_speed = alloc(44, 4);
    public static final int ch1_irq = alloc(4, 4);
    public static final int ch2_irq = alloc(4, 4);
    public static final int pc9861def = alloc(_PC9861CH.SIZEOF, 4);

    public static final int fp_pc9861ch1cb = fn((Fn.V_I) Pc9861k::pc9861ch1cb);
    public static final int fp_pc9861ch2cb = fn((Fn.V_I) Pc9861k::pc9861ch2cb);
    public static final int fp_pc9861k_bind = fn((Fn.V_) Pc9861k::pc9861k_bind);
    public static final int fp_pc9861k_ib0 = fn((Fn.I_I) Pc9861k::pc9861k_ib0);
    public static final int fp_pc9861k_ib1 = fn((Fn.I_I) Pc9861k::pc9861k_ib1);
    public static final int fp_pc9861k_ib2 = fn((Fn.I_I) Pc9861k::pc9861k_ib2);
    public static final int fp_pc9861k_ib9 = fn((Fn.I_I) Pc9861k::pc9861k_ib9);
    public static final int fp_pc9861k_ob0 = fn((Fn.V_II) Pc9861k::pc9861k_ob0);
    public static final int fp_pc9861k_ob1 = fn((Fn.V_II) Pc9861k::pc9861k_ob1);
    public static final int fp_pc9861k_ob2 = fn((Fn.V_II) Pc9861k::pc9861k_ob2);
    public static final int fp_pc9861k_ob9 = fn((Fn.V_II) Pc9861k::pc9861k_ob9);
    public static final int fp_pc9861k_reset = fn((Fn.V_I) Pc9861k::pc9861k_reset);

    /** initial values of the static data */
    public static void init_() {
        init32(pc9861k_speed, 75, 150, 300, 600, 1200, 2400, 4800, 9600, 19200, 38400, 76800);
        init8(ch1_irq, Pic_h.IRQ_INT0, Pic_h.IRQ_INT1, Pic_h.IRQ_INT2, Pic_h.IRQ_INT3);
        init8(ch2_irq, Pic_h.IRQ_INT0, Pic_h.IRQ_INT41, Pic_h.IRQ_INT5, Pic_h.IRQ_INT6);
        st8(pc9861def + _PC9861CH.result, 0x05);
        st8(pc9861def + _PC9861CH.data, 0xff);
        st8(pc9861def + _PC9861CH.signal, 7);
        st8(pc9861def + _PC9861CH.send, 1);
        st32(pc9861def + _PC9861CH.speed, 2400);
        st32(pc9861def + _PC9861CH.clk, Nevent_h.NEVENT_MAXCLOCK);
    }

    public static void pc9861k_callback(int cm, int m) {
        int interrupt = 0;
        interrupt = 1 == 0 ? 1 : 0;
        if (cm != 0 && Fn.I_II(ld32(cm + _COMMNG.read)).call(cm, m + _PC9861CH.data) != 0) {
            st8(m + _PC9861CH.result, ldu8(m + _PC9861CH.result) | 2);
            if ((ldu8(m + _PC9861CH.signal) & 1) != 0) {
                interrupt = 1 == 1 ? 1 : 0;
            }
        } else {
            st8(m + _PC9861CH.result, ldu8(m + _PC9861CH.result) & ~2);
        }
        if ((ldu8(m + _PC9861CH.signal) & 4) != 0) {
            if (ldu8(m + _PC9861CH.send) != 0) {
                st8(m + _PC9861CH.send, 0);
                interrupt = 1 == 1 ? 1 : 0;
            }
        }
        if (interrupt != 0) {
            Pic.pic_setirq(ldu8(m + _PC9861CH.irq));
        }
    }

    public static void pc9861ch1cb(int item) {
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            Nevent.nevent_set(Nevent_h.NEVENT_PC9861CH1, ld32(pc9861k + _PC9861K.ch1 + _PC9861CH.clk), fp_pc9861ch1cb, Nevent_h.NEVENT_RELATIVE);
        }
        pc9861k_callback(cm_pc9861ch1, pc9861k + _PC9861K.ch1);
    }

    public static void pc9861ch2cb(int item) {
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            Nevent.nevent_set(Nevent_h.NEVENT_PC9861CH2, ld32(pc9861k + _PC9861K.ch2 + _PC9861CH.clk), fp_pc9861ch2cb, Nevent_h.NEVENT_RELATIVE);
        }
        pc9861k_callback(cm_pc9861ch2, pc9861k + _PC9861K.ch2);
    }

    public static int pc9861k_getspeed(int dip) {
        int speed = 0;
        speed = (~dip >> 2 & 0x0f) + 1;
        if ((dip & 0x02) != 0) {
            if (Integer.compareUnsigned(speed, 4) > 0) {
                speed -= 4;
            } else {
                speed = 0;
            }
        }
        if (Integer.compareUnsigned(speed, 44 / 4 - 1) > 0) {
            speed = 44 / 4 - 1;
        }
        return ld32(pc9861k_speed + speed * 4);
    }

    public static void pc9861_makeclk(int m, int mul2) {
        st32(m + _PC9861CH.clk, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock) * mul2, ld32(m + _PC9861CH.speed) * 2));
    }

    public static void pc9861ch1_open() {
        cm_pc9861ch1 = Commng.commng_create(Commng_h.COMCREATE_PC9861K1, 1 == 0 ? 1 : 0);
        st8(pc9861k + _PC9861K.ch1 + _PC9861CH.dip, ldu8(Pccore.np2cfg + NP2CFG.pc9861sw));
        st32(pc9861k + _PC9861K.ch1 + _PC9861CH.speed, pc9861k_getspeed(ldu8(pc9861k + _PC9861K.ch1 + _PC9861CH.dip)));
        st8(pc9861k + _PC9861K.ch1 + _PC9861CH.vect, ldu8(Pccore.np2cfg + NP2CFG.pc9861sw + 1) >> 1 & 1 | ldu8(Pccore.np2cfg + NP2CFG.pc9861sw + 1) << 1 & 2);
        st8(pc9861k + _PC9861K.ch1 + _PC9861CH.irq, ldu8(ch1_irq + ldu8(pc9861k + _PC9861K.ch1 + _PC9861CH.vect)));
        pc9861_makeclk(pc9861k + _PC9861K.ch1, 10 * 2);
        Nevent.nevent_set(Nevent_h.NEVENT_PC9861CH1, ld32(pc9861k + _PC9861K.ch1 + _PC9861CH.clk), fp_pc9861ch1cb, Nevent_h.NEVENT_ABSOLUTE);
    }

    public static void pc9861ch2_open() {
        cm_pc9861ch2 = Commng.commng_create(Commng_h.COMCREATE_PC9861K2, 1 == 0 ? 1 : 0);
        st8(pc9861k + _PC9861K.ch2 + _PC9861CH.dip, ldu8(Pccore.np2cfg + NP2CFG.pc9861sw + 2));
        st32(pc9861k + _PC9861K.ch2 + _PC9861CH.speed, pc9861k_getspeed(ldu8(pc9861k + _PC9861K.ch2 + _PC9861CH.dip)));
        st8(pc9861k + _PC9861K.ch2 + _PC9861CH.vect, ldu8(Pccore.np2cfg + NP2CFG.pc9861sw + 1) >> 3 & 1 | ldu8(Pccore.np2cfg + NP2CFG.pc9861sw + 1) >> 1 & 2);
        st8(pc9861k + _PC9861K.ch2 + _PC9861CH.irq, ldu8(ch1_irq + ldu8(pc9861k + _PC9861K.ch2 + _PC9861CH.vect)));
        pc9861_makeclk(pc9861k + _PC9861K.ch2, 10 * 2);
        Nevent.nevent_set(Nevent_h.NEVENT_PC9861CH2, ld32(pc9861k + _PC9861K.ch2 + _PC9861CH.clk), fp_pc9861ch2cb, Nevent_h.NEVENT_ABSOLUTE);
    }

    public static void pc9861data_w8(int cm, int m, int port, int value) {
        int mul2 = 0;
        switch (port & 0x3) {
        case 0x01:
            Fn.I_II(ld32(cm + _COMMNG.write)).call(cm, value);
            if ((ldu8(m + _PC9861CH.signal) & 4) != 0) {
                st8(m + _PC9861CH.send, 0);
                Pic.pic_setirq(ldu8(m + _PC9861CH.irq));
            } else {
                st8(m + _PC9861CH.send, 1);
            }
            break;
        case 0x03:
            if ((value & 0xfd) == 0) {
                st32(m + _PC9861CH.dummyinst, ld32(m + _PC9861CH.dummyinst) + 1);
            } else {
                if (Integer.compareUnsigned(ld32(m + _PC9861CH.dummyinst), 3) >= 0 && value == 0x40) {
                    st32(m + _PC9861CH.pos, 0);
                }
                st32(m + _PC9861CH.dummyinst, 0);
            }
            switch (ld32(m + _PC9861CH.pos)) {
            case 0x00:
                st32(m + _PC9861CH.pos, ld32(m + _PC9861CH.pos) + 1);
                break;
            case 0x01:
                if ((value & 0x03) == 0) {
                    mul2 = 10 * 2;
                } else {
                    mul2 = (value >> 1 & 6) + 10;
                    if ((value & 0x10) != 0) {
                        mul2 += 2;
                    }
                    switch (value & 0xc0) {
                    case 0x80:
                        mul2 += 3;
                        break;
                    case 0xc0:
                        mul2 += 4;
                        break;
                    default:
                        mul2 += 2;
                        break;
                    }
                }
                pc9861_makeclk(m, mul2);
                st32(m + _PC9861CH.pos, ld32(m + _PC9861CH.pos) + 1);
                break;
            case 0x02:
                st32(m + _PC9861CH.pos, ld32(m + _PC9861CH.pos) + 1);
                break;
            }
            break;
        }
    }

    public static int pc9861data_r8(int cm, int m, int port) {
        switch (port & 0x3) {
        case 0x01:
            return ldu8(m + _PC9861CH.data);
        case 0x03:
            if ((Fn.I_I(ld32(cm + _COMMNG.getstat)).call(cm) & 0x20) == 0) {
                return ldu8(m + _PC9861CH.result) | 0x80;
            }
            return ldu8(m + _PC9861CH.result);
        }
        return 0xff;
    }

    public static void pc9861k_ob0(int port, int dat) {
        if (cm_pc9861ch1 == 0) {
            pc9861ch1_open();
        }
        st8(pc9861k + _PC9861K.ch1 + _PC9861CH.signal, dat);
    }

    public static void pc9861k_ob2(int port, int dat) {
        if (cm_pc9861ch2 == 0) {
            pc9861ch2_open();
        }
        st8(pc9861k + _PC9861K.ch2 + _PC9861CH.signal, dat);
    }

    public static int pc9861k_ib0(int port) {
        if (cm_pc9861ch1 == 0) {
            pc9861ch1_open();
        }
        if (cm_pc9861ch1 == 0) {
            return 0;
        }
        return Fn.I_I(ld32(cm_pc9861ch1 + _COMMNG.getstat)).call(cm_pc9861ch1) | ldu8(pc9861k + _PC9861K.ch1 + _PC9861CH.vect);
    }

    public static int pc9861k_ib2(int port) {
        if (cm_pc9861ch2 == 0) {
            pc9861ch2_open();
        }
        if (cm_pc9861ch1 == 0) {
            return 0;
        }
        return Fn.I_I(ld32(cm_pc9861ch2 + _COMMNG.getstat)).call(cm_pc9861ch2) | ldu8(pc9861k + _PC9861K.ch2 + _PC9861CH.vect);
    }

    public static void pc9861k_ob1(int port, int dat) {
        if (cm_pc9861ch1 == 0) {
            pc9861ch1_open();
        }
        pc9861data_w8(cm_pc9861ch1, pc9861k + _PC9861K.ch1, port, dat);
    }

    public static int pc9861k_ib1(int port) {
        if (cm_pc9861ch2 == 0) {
            pc9861ch1_open();
        }
        return pc9861data_r8(cm_pc9861ch1, pc9861k + _PC9861K.ch1, port);
    }

    public static void pc9861k_ob9(int port, int dat) {
        if (cm_pc9861ch2 == 0) {
            pc9861ch2_open();
        }
        pc9861data_w8(cm_pc9861ch2, pc9861k + _PC9861K.ch2, port, dat);
    }

    public static int pc9861k_ib9(int port) {
        if (cm_pc9861ch2 == 0) {
            pc9861ch2_open();
        }
        return pc9861data_r8(cm_pc9861ch2, pc9861k + _PC9861K.ch2, port);
    }

    /**
     * ---- I/F
     */
    public static void pc9861k_initialize() {
        cm_pc9861ch1 = 0;
        cm_pc9861ch2 = 0;
    }

    public static void pc9861k_deinitialize() {
        Commng.commng_destroy(cm_pc9861ch1);
        cm_pc9861ch1 = 0;
        Commng.commng_destroy(cm_pc9861ch2);
        cm_pc9861ch2 = 0;
    }

    public static void pc9861k_reset(int pConfig) {
        Commng.commng_destroy(cm_pc9861ch1);
        cm_pc9861ch1 = 0;
        Commng.commng_destroy(cm_pc9861ch2);
        cm_pc9861ch2 = 0;
        copy(pc9861k + _PC9861K.ch1, pc9861def, _PC9861CH.SIZEOF);
        copy(pc9861k + _PC9861K.ch2, pc9861def, _PC9861CH.SIZEOF);
        st8(pc9861k + _PC9861K.en, ldu8(pConfig + NP2CFG.pc9861enable) & 1);
        if (cm_pc9861ch1 == 0) {
            cm_pc9861ch1 = Commng.commng_create(Commng_h.COMCREATE_PC9861K1, 1 == 1 ? 1 : 0);
        }
        if (cm_pc9861ch2 == 0) {
            cm_pc9861ch2 = Commng.commng_create(Commng_h.COMCREATE_PC9861K2, 1 == 1 ? 1 : 0);
        }
    }

    public static void pc9861k_bind() {
        pc9861k_deinitialize();
        if (ldu8(pc9861k + _PC9861K.en) != 0) {
            Iocore.iocore_attachout(0xb0, fp_pc9861k_ob0);
            Iocore.iocore_attachout(0xb2, fp_pc9861k_ob2);
            Iocore.iocore_attachinp(0xb0, fp_pc9861k_ib0);
            Iocore.iocore_attachinp(0xb2, fp_pc9861k_ib2);
            Iocore.iocore_attachout(0xb1, fp_pc9861k_ob1);
            Iocore.iocore_attachout(0xb3, fp_pc9861k_ob1);
            Iocore.iocore_attachinp(0xb1, fp_pc9861k_ib1);
            Iocore.iocore_attachinp(0xb3, fp_pc9861k_ib1);
            Iocore.iocore_attachout(0xb9, fp_pc9861k_ob9);
            Iocore.iocore_attachout(0xbb, fp_pc9861k_ob9);
            Iocore.iocore_attachinp(0xb9, fp_pc9861k_ib9);
            Iocore.iocore_attachinp(0xbb, fp_pc9861k_ib9);
        }
    }

    public static void pc9861k_midipanic() {
        if (cm_pc9861ch1 != 0) {
            Fn.I_III(ld32(cm_pc9861ch1 + _COMMNG.msg)).call(cm_pc9861ch1, Commng_h.COMMSG_MIDIRESET, 0);
        }
        if (cm_pc9861ch2 != 0) {
            Fn.I_III(ld32(cm_pc9861ch2 + _COMMNG.msg)).call(cm_pc9861ch1, Commng_h.COMMSG_MIDIRESET, 0);
        }
    }
}

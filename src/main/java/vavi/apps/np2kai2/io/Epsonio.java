// ported from np2kai: io/epsonio.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._EPSONIO;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * epsonio.c
 */
@SuppressWarnings("unused")
public final class Epsonio {

    private Epsonio() {}

    public static final int fp_epsonio_bind = fn((Fn.V_) Epsonio::epsonio_bind);
    public static final int fp_epsonio_ic03 = fn((Fn.I_I) Epsonio::epsonio_ic03);
    public static final int fp_epsonio_ic13 = fn((Fn.I_I) Epsonio::epsonio_ic13);
    public static final int fp_epsonio_o043d = fn((Fn.V_II) Epsonio::epsonio_o043d);
    public static final int fp_epsonio_o043f = fn((Fn.V_II) Epsonio::epsonio_o043f);
    public static final int fp_epsonio_oc07 = fn((Fn.V_II) Epsonio::epsonio_oc07);
    public static final int fp_epsonio_reset = fn((Fn.V_I) Epsonio::epsonio_reset);

    /**
     * EPSON専用ポート 0c00〜
     */
    public static void bankselect() {
        if ((ldu8(Iocore.epsonio + _EPSONIO.bankioen) & 0x02) != 0) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.itfbank, 1);
        } else {
            st8(Ia32.i386core + I386CORE.s + I386STAT.itfbank, 0);
        }
    }

    /**
     * ---- I/O
     */
    public static void epsonio_o043d(int port, int dat) {
        switch (dat) {
        case 0x00:
            if ((ldu8(Iocore.epsonio + _EPSONIO.bankioen) & 0x01) != 0) {
                st8(Iocore.epsonio + _EPSONIO.bankioen, ldu8(Iocore.epsonio + _EPSONIO.bankioen) & ~0x02);
                bankselect();
            }
            break;
        case 0x02:
            if ((ldu8(Iocore.epsonio + _EPSONIO.bankioen) & 0x01) != 0) {
                st8(Iocore.epsonio + _EPSONIO.bankioen, ldu8(Iocore.epsonio + _EPSONIO.bankioen) | 0x02);
                bankselect();
            }
            break;
        case 0x10:
            st8(Ia32.i386core + I386CORE.s + I386STAT.itfbank, 1);
            break;
        case 0x12:
            st8(Ia32.i386core + I386CORE.s + I386STAT.itfbank, 0);
            break;
        }
    }

    public static void epsonio_o043f(int port, int dat) {
        switch (dat) {
        case 0x40:
            st8(Iocore.epsonio + _EPSONIO.bankioen, ldu8(Iocore.epsonio + _EPSONIO.bankioen) & ~0x01);
            break;
        case 0x42:
            st8(Iocore.epsonio + _EPSONIO.bankioen, ldu8(Iocore.epsonio + _EPSONIO.bankioen) | 0x01);
            break;
        }
    }

    public static void epsonio_oc07(int port, int dat) {
        switch (dat) {
        case 0x2a:
        case 0x2b:
            Libc.memcpy(Cpumem.mem + 0x1e8000, Cpumem.mem + 0x1c8000, 0x18000);
            break;
        case 0x2c:
        case 0x2d:
            Libc.memcpy(Cpumem.mem + 0x1e8000, Cpumem.mem + 0x0e8000, 0x10000);
            Libc.memcpy(Cpumem.mem + 0x1f8000, Cpumem.mem + 0x1c0000, 0x08000);
            break;
        case 0xa6:
            Libc.memcpy(Cpumem.mem + 0x1c8000, Cpumem.mem + 0x0e8000, 0x10000);
            Libc.memcpy(Cpumem.mem + 0x1d8000, Cpumem.mem + 0x1c0000, 0x08000);
            Libc.memcpy(Cpumem.mem + 0x1e8000, Cpumem.mem + 0x0e8000, 0x10000);
            Libc.memcpy(Cpumem.mem + 0x1f8000, Cpumem.mem + 0x1c0000, 0x08000);
            break;
        case 0xe6:
            Libc.memcpy(Cpumem.mem + 0x1d8000, Cpumem.mem + 0x1c0000, 0x08000);
            Libc.memcpy(Cpumem.mem + 0x1f8000, Cpumem.mem + 0x1c0000, 0x08000);
            break;
        }
    }

    public static int epsonio_ic03(int port) {
        return ldu8(Iocore.epsonio + _EPSONIO.cpumode);
    }

    public static int epsonio_ic13(int port) {
        return 0x00;
    }

    /**
     * ---- I/F
     */
    public static void epsonio_reset(int pConfig) {
        st8(Iocore.epsonio + _EPSONIO.cpumode, 'R');
    }

    public static void epsonio_bind() {
        if ((ldu8(Pccore.pccore + PCCORE.model) & Pccore_h.PCMODEL_EPSON) != 0) {
            Iocore.iocore_attachout(0x043d, fp_epsonio_o043d);
            Iocore.iocore_attachout(0x043f, fp_epsonio_o043f);
            Iocore.iocore_attachout(0x0c07, fp_epsonio_oc07);
            Iocore.iocore_attachinp(0x0c03, fp_epsonio_ic03);
            Iocore.iocore_attachinp(0x0c13, fp_epsonio_ic13);
            Iocore.iocore_attachinp(0x0c14, fp_epsonio_ic13);
        }
    }
}

// ported from np2kai: io/necio.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._NECIO;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * necio.c
 */
@SuppressWarnings("unused")
public final class Necio {

    private Necio() {}

    public static final int fp_necio_bind = fn((Fn.V_) Necio::necio_bind);
    public static final int fp_necio_i043b = fn((Fn.I_I) Necio::necio_i043b);
    public static final int fp_necio_o0439 = fn((Fn.V_II) Necio::necio_o0439);
    public static final int fp_necio_o043b = fn((Fn.V_II) Necio::necio_o043b);
    public static final int fp_necio_o043d = fn((Fn.V_II) Necio::necio_o043d);
    public static final int fp_necio_reset = fn((Fn.V_I) Necio::necio_reset);

    /**
     * ---- I/O
     */
    public static void necio_o0439(int port, int dat) {
        st8(Iocore.necio + _NECIO.port0439, dat);
    }

    public static void necio_o043b(int port, int dat) {
        st8(Iocore.necio + _NECIO.port043b, dat & 0x04);
    }

    public static int necio_i043b(int port) {
        return ldu8(Iocore.necio + _NECIO.port043b);
    }

    public static void necio_o043d(int port, int dat) {
        switch (dat) {
        case 0x10:
            st8(Ia32.i386core + I386CORE.s + I386STAT.itfbank, 1);
            break;
        case 0x12:
            st8(Ia32.i386core + I386CORE.s + I386STAT.itfbank, 0);
            break;
        }
    }

    /**
     * ---- I/F
     */
    public static void necio_reset(int pConfig) {
        st8(Iocore.necio + _NECIO.port0439, 0xff);
    }

    public static void necio_bind() {
        Iocore.iocore_attachout(0x0439, fp_necio_o0439);
        if ((ldu8(Pccore.pccore + PCCORE.model) & Pccore_h.PCMODEL_EPSON) == 0) {
            Iocore.iocore_attachout(0x043b, fp_necio_o043b);
            Iocore.iocore_attachinp(0x043b, fp_necio_i043b);
            Iocore.iocore_attachout(0x043d, fp_necio_o043d);
        }
    }
}

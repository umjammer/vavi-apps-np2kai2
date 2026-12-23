// ported from np2kai: io/nmiio.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct._NMIIO;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * nmiio.c
 */
@SuppressWarnings("unused")
public final class Nmiio {

    private Nmiio() {}

    /**
     * ---- I/F
     */
    public static final int nmiioo50 = alloc(8, 4);

    public static final int fp_nmiio_bind = fn((Fn.V_) Nmiio::nmiio_bind);
    public static final int fp_nmiio_o50 = fn((Fn.V_II) Nmiio::nmiio_o50);
    public static final int fp_nmiio_o52 = fn((Fn.V_II) Nmiio::nmiio_o52);
    public static final int fp_nmiio_reset = fn((Fn.V_I) Nmiio::nmiio_reset);

    /** initial values of the static data */
    public static void init_() {
        init32(nmiioo50, fp_nmiio_o50, fp_nmiio_o52);
    }

    /**
     * ---- I/O
     */
    public static void nmiio_o50(int port, int dat) {
        st32(Iocore.nmiio + _NMIIO.enable, 0);
    }

    public static void nmiio_o52(int port, int dat) {
        st32(Iocore.nmiio + _NMIIO.enable, 1);
    }

    public static void nmiio_reset(int pConfig) {
        Libc.memset(Iocore.nmiio, 0, _NMIIO.SIZEOF);
    }

    public static void nmiio_bind() {
        Iocore.iocore_attachsysoutex(0x0050, 0x0cf1, nmiioo50, 2);
    }
}

// ported from np2kai: io/emsio.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._EMSIO;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * emsio.c
 */
@SuppressWarnings("unused")
public final class Emsio {

    private Emsio() {}

    public static final int fp_emsio_bind = fn((Fn.V_) Emsio::emsio_bind);
    public static final int fp_emsio_i08e9 = fn((Fn.I_I) Emsio::emsio_i08e9);
    public static final int fp_emsio_o08e1 = fn((Fn.V_II) Emsio::emsio_o08e1);
    public static final int fp_emsio_o08e9 = fn((Fn.V_II) Emsio::emsio_o08e9);
    public static final int fp_emsio_reset = fn((Fn.V_I) Emsio::emsio_reset);

    /**
     * ---- I/O
     */
    public static void emsio_o08e1(int port, int dat) {
        int pos = 0;
        int addr = 0;
        pos = port >>> 1 & 3;
        if (ldu8(Iocore.emsio + _EMSIO.target) == 0) {
            addr = 0xc0000 + (pos << 14);
            st32(Iocore.emsio + _EMSIO.addr + pos * 4, addr);
            Ia32.ia32_setemm(pos, addr);
        } else if (ldu8(Iocore.emsio + _EMSIO.target) <= ldu8(Iocore.emsio + _EMSIO.maxmem)) {
            dat = dat & 0xfc;
            addr = (ldu8(Iocore.emsio + _EMSIO.target) << 20) + (dat << 12);
            st32(Iocore.emsio + _EMSIO.addr + pos * 4, addr);
            Ia32.ia32_setemm(pos, addr);
        }
    }

    public static void emsio_o08e9(int port, int dat) {
        st8(Iocore.emsio + _EMSIO.target, dat & 0x0f);
    }

    public static int emsio_i08e9(int port) {
        if (ldu8(Iocore.emsio + _EMSIO.target) != 0 && ldu8(Iocore.emsio + _EMSIO.target) <= ldu8(Iocore.emsio + _EMSIO.maxmem)) {
            return 0;
        } else {
            return 0xff;
        }
    }

    /**
     * ---- I/F
     */
    public static void emsio_reset(int pConfig) {
        Libc.memset(Iocore.emsio, 0, _EMSIO.SIZEOF);
        st8(Iocore.emsio + _EMSIO.maxmem, (ldu16(Pccore.pccore + PCCORE.extmem) > 255 ? 255 : ldu16(Pccore.pccore + PCCORE.extmem)) & 0xff);
        // XXX: 256MB以上のときどうなる？
        st32(Iocore.emsio + _EMSIO.addr, 0xc0000);
        st32(Iocore.emsio + _EMSIO.addr + 4, 0xc4000);
        st32(Iocore.emsio + _EMSIO.addr + 8, 0xc8000);
        st32(Iocore.emsio + _EMSIO.addr + 12, 0xcc000);
    }

    public static void emsio_bind() {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
            Ia32.ia32_setemm(i, ld32(Iocore.emsio + _EMSIO.addr + i * 4));
        }
        if (ldu8(Iocore.emsio + _EMSIO.maxmem) != 0) {
            Iocore.iocore_attachout(0x08e1, fp_emsio_o08e1);
            Iocore.iocore_attachout(0x08e3, fp_emsio_o08e1);
            Iocore.iocore_attachout(0x08e5, fp_emsio_o08e1);
            Iocore.iocore_attachout(0x08e7, fp_emsio_o08e1);
            Iocore.iocore_attachout(0x08e9, fp_emsio_o08e9);
            Iocore.iocore_attachinp(0x08e9, fp_emsio_i08e9);
        }
    }
}

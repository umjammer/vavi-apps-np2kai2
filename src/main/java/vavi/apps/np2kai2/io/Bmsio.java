// ported from np2kai: io/bmsio.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct._BMSIO;
import vavi.apps.np2kai2.struct._BMSIOCFG;
import vavi.apps.np2kai2.struct._BMSIOWORK;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bmsio.c
 */
@SuppressWarnings("unused")
public final class Bmsio {

    private Bmsio() {}

    public static final int bmsiocfg = alloc(_BMSIOCFG.SIZEOF, 4);
    public static final int bmsio = alloc(_BMSIO.SIZEOF, 4);
    public static final int bmsiowork = alloc(_BMSIOWORK.SIZEOF, 4);

    public static final int fp_bmsio_bind = fn((Fn.V_) Bmsio::bmsio_bind);
    public static final int fp_bmsio_i00ec = fn((Fn.I_I) Bmsio::bmsio_i00ec);
    public static final int fp_bmsio_o00ec = fn((Fn.V_II) Bmsio::bmsio_o00ec);
    public static final int fp_bmsio_reset = fn((Fn.V_) Bmsio::bmsio_reset);

    /** initial values of the static data */
    public static void init_() {
        st8(bmsiocfg + _BMSIOCFG.enabled, 1 == 0 ? 1 : 0);
        st16(bmsiocfg + _BMSIOCFG.port, 0x00ec);
        st16(bmsiocfg + _BMSIOCFG.portmask, 0xffff);
        st8(bmsiocfg + _BMSIOCFG.numbanks, 0x10);
    }

    /**
     * ---- internal
     */
    public static void bmsio_setnumbanks(int num) {
        int memsize = 0;
        memsize = num * 0x20000;
        if (ld32(bmsiowork + _BMSIOWORK.bmsmemsize) != memsize) {
            if (ld32(bmsiowork + _BMSIOWORK.bmsmem) != 0) {
                Libc.free(ld32(bmsiowork + _BMSIOWORK.bmsmem));
                st32(bmsiowork + _BMSIOWORK.bmsmem, 0);
                st32(bmsiowork + _BMSIOWORK.bmsmemsize, 0);
            }
        }
        if (ld32(bmsiowork + _BMSIOWORK.bmsmem) == 0) {
            if (memsize != 0) {
                st32(bmsiowork + _BMSIOWORK.bmsmem, Libc.malloc(memsize));
                if (ld32(bmsiowork + _BMSIOWORK.bmsmem) == 0) {
                    num = 0;
                    memsize = 0;
                }
            }
        }
        st8(bmsio + _BMSIO.cfg + _BMSIOCFG.numbanks, num);
        st32(bmsiowork + _BMSIOWORK.bmsmemsize, memsize);
    }

    /**
     * ---- I/O
     */
    public static void bmsio_o00ec(int port, int dat) {
        int bank = 0;
        bank = dat;
        st8(bmsio + _BMSIO.bank, bank);
        if (bank < ldu8(bmsio + _BMSIO.cfg + _BMSIOCFG.numbanks)) {
            st8(bmsio + _BMSIO.nomem, 0);
        } else {
            st8(bmsio + _BMSIO.nomem, 1);
        }
    }

    public static int bmsio_i00ec(int port) {
        return ldu8(bmsio + _BMSIO.bank);
    }

    /**
     * ---- I/F
     * ダイアログで設定した内容を動作環境に反映する
     * NP2リセット時に呼ばれる(STATSAVEのロード時は呼ばれない)
     */
    public static void bmsio_set() {
        copy(bmsio + _BMSIO.cfg, bmsiocfg, _BMSIOCFG.SIZEOF);
    }

    public static void bmsio_reset() {
        if (ldu8(bmsio + _BMSIO.cfg + _BMSIOCFG.enabled) != 0) {
            bmsio_setnumbanks(ldu8(bmsio + _BMSIO.cfg + _BMSIOCFG.numbanks));
            bmsio_o00ec(0, 0);
        } else {
            bmsio_setnumbanks(1);
            bmsio_o00ec(0, 0);
        }
    }

    public static void bmsio_bind() {
        if (ldu8(bmsio + _BMSIO.cfg + _BMSIOCFG.enabled) != 0) {
            Iocore.iocore_attachout(ldu16(bmsio + _BMSIO.cfg + _BMSIOCFG.port), fp_bmsio_o00ec);
            Iocore.iocore_attachinp(ldu16(bmsio + _BMSIO.cfg + _BMSIOCFG.port), fp_bmsio_i00ec);
        }
    }
}

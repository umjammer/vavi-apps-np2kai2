// ported from np2kai: io/fdd320.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdd320.c
 */
@SuppressWarnings("unused")
public final class Fdd320 {

    private Fdd320() {}

    /**
     * こっちで処理するか　シリンダ倍移動で誤魔化すか悩ましいところ
     */
    public static int fdd320_stat;
    public static final int fdd320i51 = alloc(16, 4);

    public static final int fp_fdd320_bind = fn((Fn.V_) Fdd320::fdd320_bind);
    public static final int fp_fdd320_i51 = fn((Fn.I_I) Fdd320::fdd320_i51);
    public static final int fp_fdd320_i55 = fn((Fn.I_I) Fdd320::fdd320_i55);
    public static final int fp_fdd320_reset = fn((Fn.V_I) Fdd320::fdd320_reset);

    /** initial values of the static data */
    public static void init_() {
        init32(fdd320i51, fp_fdd320_i51, 0, fp_fdd320_i55);
    }

    public static int fdd320_i51(int port) {
        return 0x00;
    }

    public static int fdd320_i55(int port) {
        fdd320_stat = fdd320_stat ^ 0xff;
        return fdd320_stat;
    }

    public static void fdd320_reset(int pConfig) {
        fdd320_stat = 0xff;
    }

    public static void fdd320_bind() {
        Iocore.iocore_attachcmninpex(0x0051, 0x00f9, fdd320i51, 4);
    }
}

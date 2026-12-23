// ported from np2kai: fdd/fdd_mtr.res

package vavi.apps.np2kai2.fdd;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdd_mtr.res
 */
@SuppressWarnings("unused")
public final class Fdd_mtr_res {

    private Fdd_mtr_res() {}

    public static final int fddseek = alloc(1590, 4);
    public static final int fddseek1 = alloc(1852, 4);

    /** initial values of the static data */
    public static void init_() {
        load(fddseek, "Fdd_mtr_res.fddseek.bin", 1590);
        load(fddseek1, "Fdd_mtr_res.fddseek1.bin", 1852);
    }
}

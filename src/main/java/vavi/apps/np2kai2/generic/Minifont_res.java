// ported from np2kai: generic/minifont.res

package vavi.apps.np2kai2.generic;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * minifont.res
 */
@SuppressWarnings("unused")
public final class Minifont_res {

    private Minifont_res() {}

    public static final int minifont = alloc(1280, 4);

    /** initial values of the static data */
    public static void init_() {
        load(minifont, "Minifont_res.minifont.bin", 1280);
    }
}

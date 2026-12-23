// ported from np2kai: sdl/ank12.res

package vavi.apps.np2kai2.sdl;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ank12.res
 */
@SuppressWarnings("unused")
public final class Ank12_res {

    private Ank12_res() {}

    public static final int ankfont = alloc(1152, 4);

    /** initial values of the static data */
    public static void init_() {
        load(ankfont, "Ank12_res.ankfont.bin", 1152);
    }
}

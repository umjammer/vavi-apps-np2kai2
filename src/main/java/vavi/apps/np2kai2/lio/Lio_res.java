// ported from np2kai: lio/lio.res

package vavi.apps.np2kai2.lio;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * lio.res
 */
@SuppressWarnings("unused")
public final class Lio_res {

    private Lio_res() {}

    public static final int liorom = alloc(1219, 4);

    /** initial values of the static data */
    public static void init_() {
        load(liorom, "Lio_res.liorom.bin", 1219);
    }
}

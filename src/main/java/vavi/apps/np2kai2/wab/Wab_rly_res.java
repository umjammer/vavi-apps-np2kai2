// ported from np2kai: wab/wab_rly.res

package vavi.apps.np2kai2.wab;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * wab_rly.res
 */
@SuppressWarnings("unused")
public final class Wab_rly_res {

    private Wab_rly_res() {}

    public static final int relay1 = alloc(4954, 4);

    /** initial values of the static data */
    public static void init_() {
        load(relay1, "Wab_rly_res.relay1.bin", 4954);
    }
}

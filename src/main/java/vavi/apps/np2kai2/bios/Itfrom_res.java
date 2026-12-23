// ported from np2kai: bios/itfrom.res

package vavi.apps.np2kai2.bios;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * itfrom.res
 */
@SuppressWarnings("unused")
public final class Itfrom_res {

    private Itfrom_res() {}

    public static final int itfrom = alloc(9264, 4);

    /** initial values of the static data */
    public static void init_() {
        load(itfrom, "Itfrom_res.itfrom.bin", 9264);
    }
}

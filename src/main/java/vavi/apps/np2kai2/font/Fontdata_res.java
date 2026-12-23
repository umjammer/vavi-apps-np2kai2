// ported from np2kai: font/fontdata.res

package vavi.apps.np2kai2.font;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fontdata.res
 */
@SuppressWarnings("unused")
public final class Fontdata_res {

    private Fontdata_res() {}

    public static final int fontdata_8 = alloc(2048, 4);
    public static final int fontdata_16 = alloc(1536, 4);
    public static final int fontdata_29 = alloc(1504, 4);
    public static final int fontdata_2a = alloc(1504, 4);
    public static final int fontdata_2b = alloc(1504, 4);
    public static final int fontdata_2c = alloc(2432, 4);

    /** initial values of the static data */
    public static void init_() {
        load(fontdata_8, "Fontdata_res.fontdata_8.bin", 2048);
        load(fontdata_16, "Fontdata_res.fontdata_16.bin", 1536);
        load(fontdata_29, "Fontdata_res.fontdata_29.bin", 1504);
        load(fontdata_2a, "Fontdata_res.fontdata_2a.bin", 1504);
        load(fontdata_2b, "Fontdata_res.fontdata_2b.bin", 1504);
        load(fontdata_2c, "Fontdata_res.fontdata_2c.bin", 2432);
    }
}

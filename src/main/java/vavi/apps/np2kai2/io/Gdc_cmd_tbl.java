// ported from np2kai: io/gdc_cmd.tbl

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.struct.GDCCMD;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gdc_cmd.tbl
 */
@SuppressWarnings("unused")
public final class Gdc_cmd_tbl {

    private Gdc_cmd_tbl() {}

    public static final int gdc_cmd = alloc(256 * GDCCMD.SIZEOF, 4);
    public static final int gdc_dirtyflag = alloc(112, 4);

    /** initial values of the static data */
    public static void init_() {
        load(gdc_cmd, "Gdc_cmd_tbl.gdc_cmd.bin", 1024);
        init8(gdc_dirtyflag,
                0, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, 0, Gdc_h.GDCSCRN_ALLDRAW2 | Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2,
                Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT);
        init8(gdc_dirtyflag + 56,
                0, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT, Gdc_h.GDCSCRN_EXT | Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_EXT | Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, 0, 0, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2,
                Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2, Gdc_h.GDCSCRN_ALLDRAW2);
    }
}

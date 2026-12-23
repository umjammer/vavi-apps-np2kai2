// ported from np2kai: vram/sdraw.c

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.struct.SCRNSURF;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sdraw.c
 */
@SuppressWarnings("unused")
public final class Sdraw {

    private Sdraw() {}

    public static int bVFEnable;
    public static int bVFImport;
    public static final int tbl = alloc(32, 4);
    public static final int tblex = alloc(32, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(tbl, Sdraw_mcr.sdraw8p, Sdraw_mcr.sdraw16p, Sdraw_mcr.sdraw24p, Sdraw_mcr.sdraw32p, Sdraw_mcr.sdraw8n, Sdraw_mcr.sdraw16n, Sdraw_mcr.sdraw24n, Sdraw_mcr.sdraw32n);
        init32(tblex, 0, Sdrawex_mcr.sdraw16pex, Sdrawex_mcr.sdraw24pex, Sdrawex_mcr.sdraw32pex, 0, Sdrawex_mcr.sdraw16nex, Sdrawex_mcr.sdraw24nex, Sdrawex_mcr.sdraw32nex);
    }

    public static int sdraw_getproctbl(int surf) {
        int proc = 0;
        proc = (ld32(surf + SCRNSURF.bpp) >>> 3) - 1 & 3;
        if (ld32(surf + SCRNSURF.extend) != 0) {
            proc += 4;
        }
        return ld32(tbl + proc * 4);
    }

    public static int sdraw_getproctblex(int surf) {
        int proc = 0;
        proc = (ld32(surf + SCRNSURF.bpp) >>> 3) - 1 & 3;
        if (ld32(surf + SCRNSURF.extend) != 0) {
            proc += 4;
        }
        return ld32(tblex + proc * 4);
    }
}

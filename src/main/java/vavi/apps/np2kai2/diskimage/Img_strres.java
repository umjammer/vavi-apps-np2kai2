// ported from np2kai: diskimage/img_strres.c

package vavi.apps.np2kai2.diskimage;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * img_strres.c
 */
@SuppressWarnings("unused")
public final class Img_strres {

    private Img_strres() {}

    public static final int str_dcp = alloc(4, 4);
    public static final int str_dcu = alloc(4, 4);
    public static final int str_nfd = alloc(4, 4);
    public static final int str_vfdd = alloc(4, 4);
    public static final int str_cue = alloc(4, 4);
    public static final int str_ccd = alloc(4, 4);
    public static final int str_cdm = alloc(4, 4);
    public static final int str_mds = alloc(4, 4);
    public static final int str_nrg = alloc(4, 4);
    public static final int str_iso = alloc(4, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(str_dcp, "dcp");
        stz(str_dcu, "dcu");
        stz(str_nfd, "nfd");
        stz(str_vfdd, "fdd");
        stz(str_cue, "cue");
        stz(str_ccd, "ccd");
        stz(str_cdm, "cdm");
        stz(str_mds, "mds");
        stz(str_nrg, "nrg");
        stz(str_iso, "iso");
    }
}

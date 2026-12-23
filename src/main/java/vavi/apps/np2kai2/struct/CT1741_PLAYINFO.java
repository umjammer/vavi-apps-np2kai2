// ported from np2kai: sound/ct1741.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CT1741_PLAYINFO
 */
public final class CT1741_PLAYINFO {

    private CT1741_PLAYINFO() {}

    public static final int SIZEOF = 16408;

    /** s32 */
    public static final int bufdatasrem = 0;
    /** s32 */
    public static final int playwaitcounter = 4;
    /** struct CT1741_PLAYINFO_PIO */
    public static final int pio = 8;
    /** u32 */
    public static final int playrate = 16404;
}

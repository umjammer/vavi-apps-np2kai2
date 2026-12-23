// ported from np2kai: sound/ct1741.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CT1741_PLAYINFO_PIO
 */
public final class CT1741_PLAYINFO_PIO {

    private CT1741_PLAYINFO_PIO() {}

    public static final int SIZEOF = 16396;

    /** u8[16384] */
    public static final int buffer = 0;
    /** s32 */
    public static final int bufpos = 16384;
    /** s32 */
    public static final int bufwpos = 16388;
    /** s32 */
    public static final int bufdatas = 16392;
}

// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct Rhythm
 */
public final class Rhythm {

    private Rhythm() {}

    public static final int SIZEOF = 28;

    /** u8 */
    public static final int pan = 0;
    /** s8 */
    public static final int level = 1;
    /** s32 */
    public static final int volume = 4;
    /** s16* */
    public static final int sample = 8;
    /** u32 */
    public static final int size = 12;
    /** u32 */
    public static final int pos = 16;
    /** u32 */
    public static final int step = 20;
    /** u32 */
    public static final int rate = 24;
}

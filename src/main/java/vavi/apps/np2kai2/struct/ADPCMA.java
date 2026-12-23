// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct ADPCMA
 */
public final class ADPCMA {

    private ADPCMA() {}

    public static final int SIZEOF = 36;

    /** u8 */
    public static final int pan = 0;
    /** s8 */
    public static final int level = 1;
    /** s32 */
    public static final int volume = 4;
    /** u32 */
    public static final int pos = 8;
    /** u32 */
    public static final int step = 12;
    /** u32 */
    public static final int start = 16;
    /** u32 */
    public static final int stop = 20;
    /** u32 */
    public static final int nibble = 24;
    /** s32 */
    public static final int adpcmx = 28;
    /** s32 */
    public static final int adpcmd = 32;
}

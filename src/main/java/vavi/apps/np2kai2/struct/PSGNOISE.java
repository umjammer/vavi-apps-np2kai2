// ported from np2kai: sound/psggen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PSGNOISE
 */
public final class PSGNOISE {

    private PSGNOISE() {}

    public static final int SIZEOF = 12;

    /** u32 */
    public static final int freq = 0;
    /** u32 */
    public static final int count = 4;
    /** u32 */
    public static final int lfsr = 8;
}

// ported from np2kai: sound/psggen.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PSGTONE
 */
public final class PSGTONE {

    private PSGTONE() {}

    public static final int SIZEOF = 16;

    /** s32 */
    public static final int freq = 0;
    /** s32 */
    public static final int count = 4;
    /** s32* */
    public static final int pvol = 8;
    /** u16 */
    public static final int puchi = 12;
    /** u8 */
    public static final int pan = 14;
    /** u8 */
    public static final int padding = 15;
}

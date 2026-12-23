// ported from np2kai: vram/palettes.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PAL1EVENT
 */
public final class PAL1EVENT {

    private PAL1EVENT() {}

    public static final int SIZEOF = 8;

    /** s32 */
    public static final int clock = 0;
    /** u16 */
    public static final int color = 4;
    /** u8 */
    public static final int value = 6;
    /** u8 */
    public static final int reserve = 7;
}

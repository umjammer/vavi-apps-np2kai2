// ported from np2kai: vram/palettes.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct PALEVENT
 */
public final class PALEVENT {

    private PALEVENT() {}

    public static final int SIZEOF = 8268;

    /** u16 */
    public static final int anabit = 0;
    /** u16 */
    public static final int degbit = 2;
    /** struct RGB32[16] */
    public static final int pal = 4;
    /** u32 */
    public static final int vsyncpal = 68;
    /** u32 */
    public static final int events = 72;
    /** struct PAL1EVENT[1024] */
    public static final int event = 76;
}

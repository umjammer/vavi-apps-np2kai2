// ported from np2kai: io/dmac.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _DMAC
 */
public final class _DMAC {

    private _DMAC() {}

    public static final int SIZEOF = 348;

    /** struct _DMACH[8] */
    public static final int dmach = 0;
    /** s32 */
    public static final int lh = 320;
    /** u8 */
    public static final int work = 324;
    /** u8 */
    public static final int working = 325;
    /** u8 */
    public static final int mask = 326;
    /** u8 */
    public static final int stat = 327;
    /** u32 */
    public static final int devices = 328;
    /** struct DMADEV[8] */
    public static final int device = 332;
}

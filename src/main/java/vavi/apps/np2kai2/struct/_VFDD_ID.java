// ported from np2kai: diskimage/fd/fdd_head_vfdd.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _VFDD_ID
 */
public final class _VFDD_ID {

    private _VFDD_ID() {}

    public static final int SIZEOF = 12;

    /** u8 */
    public static final int C = 0;
    /** u8 */
    public static final int H = 1;
    /** u8 */
    public static final int R = 2;
    /** u8 */
    public static final int N = 3;
    /** u8 */
    public static final int D = 4;
    /** u8 */
    public static final int DDAM = 5;
    /** u8 */
    public static final int flMF = 6;
    /** u8 */
    public static final int flHD = 7;
    /** s32 */
    public static final int dataPoint = 8;
}

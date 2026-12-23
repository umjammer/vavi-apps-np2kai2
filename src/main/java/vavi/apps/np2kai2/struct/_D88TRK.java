// ported from np2kai: diskimage/fd/fdd_d88.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _D88TRK
 */
public final class _D88TRK {

    private _D88TRK() {}

    public static final int SIZEOF = 24600;

    /** struct _FDDFILE* */
    public static final int fdd = 0;
    /** u32 */
    public static final int track = 4;
    /** u32 */
    public static final int type = 8;
    /** s32 */
    public static final int fptr = 12;
    /** u32 */
    public static final int size = 16;
    /** bool */
    public static final int write = 20;
    /** u8[24576] */
    public static final int buf = 21;
}

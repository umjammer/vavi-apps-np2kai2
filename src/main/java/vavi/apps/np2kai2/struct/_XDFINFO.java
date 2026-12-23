// ported from np2kai: diskimage/fddfile.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _XDFINFO
 */
public final class _XDFINFO {

    private _XDFINFO() {}

    public static final int SIZEOF = 12;

    /** u32 */
    public static final int headersize = 0;
    /** u8 */
    public static final int tracks = 4;
    /** u8 */
    public static final int sectors = 5;
    /** u8 */
    public static final int n = 6;
    /** u8 */
    public static final int disktype = 7;
    /** u8 */
    public static final int rpm = 8;
}

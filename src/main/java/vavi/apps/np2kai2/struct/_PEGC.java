// ported from np2kai: io/pegc.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PEGC
 */
public final class _PEGC {

    private _PEGC() {}

    public static final int SIZEOF = 76;

    /** u8 */
    public static final int enable = 0;
    /** u8[3] */
    public static final int reserved1 = 1;
    /** u8[64] */
    public static final int lastdata = 4;
    /** u16 */
    public static final int lastdatalen = 68;
    /** u16 */
    public static final int databit32 = 70;
    /** u16 */
    public static final int remain = 72;
    /** u8 */
    public static final int reserved2 = 74;
    /** u8 */
    public static final int flags = 75;
}

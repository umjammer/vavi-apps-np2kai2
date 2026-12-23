// ported from np2kai: io/upd4990.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _UPD4990
 */
public final class _UPD4990 {

    private _UPD4990() {}

    public static final int SIZEOF = 20;

    /** u8 */
    public static final int last = 0;
    /** u8 */
    public static final int cmd = 1;
    /** u8 */
    public static final int serial = 2;
    /** u8 */
    public static final int parallel = 3;
    /** u8[8] */
    public static final int reg = 4;
    /** u32 */
    public static final int pos = 12;
    /** u8 */
    public static final int cdat = 16;
    /** u8 */
    public static final int regsft = 17;
}

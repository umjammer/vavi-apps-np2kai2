// ported from np2kai: io/upd4990.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _UPD4990HRT
 */
public final class _UPD4990HRT {

    private _UPD4990HRT() {}

    public static final int SIZEOF = 20;

    /** u32 */
    public static final int hrtimerdiv = 0;
    /** u32 */
    public static final int hrtimerclock = 4;
    /** u32 */
    public static final int hrtimerclock32 = 8;
    /** u32 */
    public static final int clockcounter = 12;
    /** u32 */
    public static final int clockcounter32 = 16;
}

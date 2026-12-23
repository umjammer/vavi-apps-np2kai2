// ported from np2kai: generic/cmver.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _CMMIDI
 */
public final class _CMMIDI {

    private _CMMIDI() {}

    public static final int SIZEOF = 1556;

    /** struct * */
    public static final int midihdl = 0;
    /** u32 */
    public static final int midictrl = 4;
    /** u32 */
    public static final int midisyscnt = 8;
    /** u32 */
    public static final int mpos = 12;
    /** u8 */
    public static final int midilast = 16;
    /** struct _MIDICH[16] */
    public static final int mch = 18;
    /** u8[1024] */
    public static final int buffer = 530;
}

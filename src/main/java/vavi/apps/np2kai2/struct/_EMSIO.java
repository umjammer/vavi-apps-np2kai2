// ported from np2kai: io/emsio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _EMSIO
 */
public final class _EMSIO {

    private _EMSIO() {}

    public static final int SIZEOF = 20;

    /** u8 */
    public static final int maxmem = 0;
    /** u8 */
    public static final int target = 1;
    /** u16 */
    public static final int padding = 2;
    /** u32[4] */
    public static final int addr = 4;
}

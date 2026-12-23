// ported from np2kai: io/bmsio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _BMSIOCFG
 */
public final class _BMSIOCFG {

    private _BMSIOCFG() {}

    public static final int SIZEOF = 8;

    /** bool */
    public static final int enabled = 0;
    /** u16 */
    public static final int port = 2;
    /** u16 */
    public static final int portmask = 4;
    /** u8 */
    public static final int numbanks = 6;
}

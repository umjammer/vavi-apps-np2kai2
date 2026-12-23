// ported from np2kai: cbus/cbuspnp.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CBUSPNPCARDSTATE
 */
public final class CBUSPNPCARDSTATE {

    private CBUSPNPCARDSTATE() {}

    public static final int SIZEOF = 12;

    /** u8 */
    public static final int csn = 0;
    /** u8 */
    public static final int ldn = 1;
    /** u8 */
    public static final int awake = 2;
    /** u8 */
    public static final int resource_eof_logged = 3;
    /** u32 */
    public static final int isolation_pos = 4;
    /** u32 */
    public static final int resource_pos = 8;
}

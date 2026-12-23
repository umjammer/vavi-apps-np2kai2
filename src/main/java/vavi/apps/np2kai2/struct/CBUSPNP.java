// ported from np2kai: cbus/cbuspnp.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CBUSPNP
 */
public final class CBUSPNP {

    private CBUSPNP() {}

    public static final int SIZEOF = 100;

    /** u8 */
    public static final int address = 0;
    /** u8 */
    public static final int reserved = 1;
    /** u16 */
    public static final int read_port = 2;
    /** struct CBUSPNPCARDSTATE[8] */
    public static final int card = 4;
}

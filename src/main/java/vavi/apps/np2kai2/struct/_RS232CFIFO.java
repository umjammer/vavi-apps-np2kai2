// ported from np2kai: io/serial.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _RS232CFIFO
 */
public final class _RS232CFIFO {

    private _RS232CFIFO() {}

    public static final int SIZEOF = 4;

    /** u8 */
    public static final int irqflag = 0;
    /** u8 */
    public static final int port136 = 1;
    /** u8 */
    public static final int port138 = 2;
    /** u8 */
    public static final int vfast = 3;
}

// ported from np2kai: io/serial.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _RS232C
 */
public final class _RS232C {

    private _RS232C() {}

    public static final int SIZEOF = 20;

    /** u8 */
    public static final int result = 0;
    /** u8 */
    public static final int data = 1;
    /** u8 */
    public static final int send = 2;
    /** u8 */
    public static final int pad = 3;
    /** u8 */
    public static final int pos = 4;
    /** u8 */
    public static final int cmd = 5;
    /** u8 */
    public static final int cmdvalid = 6;
    /** u8 */
    public static final int reserved = 7;
    /** u32 */
    public static final int dummyinst = 8;
    /** u32 */
    public static final int mul = 12;
    /** u8 */
    public static final int rawmode = 16;
}

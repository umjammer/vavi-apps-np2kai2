// ported from np2kai: keystat.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct KEYCTRL
 */
public final class KEYCTRL {

    private KEYCTRL() {}

    public static final int SIZEOF = 6;

    /** u8 */
    public static final int reqparam = 0;
    /** u8 */
    public static final int mode = 1;
    /** u8 */
    public static final int kbdtype = 2;
    /** u8 */
    public static final int keyrep = 3;
    /** u8 */
    public static final int capsref = 4;
    /** u8 */
    public static final int kanaref = 5;
}

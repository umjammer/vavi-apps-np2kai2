// ported from np2kai: bios/bios.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct BIOSIOEMU
 */
public final class BIOSIOEMU {

    private BIOSIOEMU() {}

    public static final int SIZEOF = 172;

    /** u8 */
    public static final int enable = 0;
    /** u8 */
    public static final int active = 0;
    /** u8 */
    public static final int count = 1;
    /** u32 */
    public static final int oldEAX = 4;
    /** u32 */
    public static final int oldEDX = 8;
    /** struct BIOSIOEMU_IODATA[20] */
    public static final int data = 12;
}

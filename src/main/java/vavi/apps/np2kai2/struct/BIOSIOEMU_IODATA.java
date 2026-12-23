// ported from np2kai: bios/bios.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct BIOSIOEMU_IODATA
 */
public final class BIOSIOEMU_IODATA {

    private BIOSIOEMU_IODATA() {}

    public static final int SIZEOF = 8;

    /** u8 */
    public static final int flag = 0;
    /** u16 */
    public static final int port = 2;
    /** u32 */
    public static final int data = 4;
}

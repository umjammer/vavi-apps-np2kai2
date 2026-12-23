// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct I386EXT
 */
public final class I386EXT {

    private I386EXT() {}

    public static final int SIZEOF = 40;

    /** u8* */
    public static final int ext = 0;
    /** u32 */
    public static final int extsize = 4;
    /** u8* */
    public static final int extbase = 8;
    /** u32 */
    public static final int extlimit16mb = 12;
    /** u32 */
    public static final int extlimit4gb = 16;
    /** u32 */
    public static final int inport = 20;
    /** u8*[4] */
    public static final int ems = 24;
}

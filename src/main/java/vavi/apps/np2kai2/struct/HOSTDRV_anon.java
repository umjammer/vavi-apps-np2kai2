// ported from np2kai: generic/hostdrv.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HOSTDRV_anon
 */
public final class HOSTDRV_anon {

    private HOSTDRV_anon() {}

    public static final int SIZEOF = 124;

    /** u8 */
    public static final int is_mount = 0;
    /** u8 */
    public static final int newprotocol = 0;
    /** u8 */
    public static final int drive_no = 1;
    /** u8 */
    public static final int dosver_major = 2;
    /** u8 */
    public static final int dosver_minor = 3;
    /** u16 */
    public static final int sda_off = 4;
    /** u16 */
    public static final int sda_seg = 6;
    /** u32 */
    public static final int flistpos = 8;
    /** struct HOSTDRV_HANDOFF */
    public static final int handoff = 12;
}

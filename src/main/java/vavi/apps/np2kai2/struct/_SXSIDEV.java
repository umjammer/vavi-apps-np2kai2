// ported from np2kai: fdd/sxsi.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _SXSIDEV
 */
public final class _SXSIDEV {

    private _SXSIDEV() {}

    public static final int SIZEOF = 4168;

    /** u8 */
    public static final int drv = 0;
    /** u8 */
    public static final int devtype = 1;
    /** u8 */
    public static final int flag = 2;
    /** u8 */
    public static final int __caps = 3;
    /** fn* */
    public static final int reopen = 4;
    /** fn* */
    public static final int read = 8;
    /** fn* */
    public static final int write = 12;
    /** fn* */
    public static final int format = 16;
    /** fn* */
    public static final int close = 20;
    /** fn* */
    public static final int destroy = 24;
    /** fn* */
    public static final int state_save = 28;
    /** fn* */
    public static final int state_load = 32;
    /** s32 */
    public static final int hdl = 36;
    /** s64 */
    public static final int totals = 40;
    /** u16 */
    public static final int cylinders = 48;
    /** u16 */
    public static final int size = 50;
    /** u8 */
    public static final int sectors = 52;
    /** u8 */
    public static final int surfaces = 53;
    /** u8 */
    public static final int mediatype = 54;
    /** u8 */
    public static final int padding = 55;
    /** u32 */
    public static final int headersize = 56;
    /** u8 */
    public static final int cdflag_ecc = 60;
    /** s8[4096] */
    public static final int fname = 61;
    /** u32 */
    public static final int ftype = 4160;
}

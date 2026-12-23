// ported from np2kai: cbus/scsiio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _SCSIIO
 */
public final class _SCSIIO {

    private _SCSIIO() {}

    public static final int SIZEOF = 82008;

    /** u32 */
    public static final int port = 0;
    /** u32 */
    public static final int phase = 4;
    /** u8[48] */
    public static final int reg = 8;
    /** u8 */
    public static final int auxstatus = 56;
    /** u8 */
    public static final int scsistatus = 57;
    /** u8 */
    public static final int membank = 58;
    /** u8 */
    public static final int memwnd = 59;
    /** u8 */
    public static final int resent = 60;
    /** u8 */
    public static final int datmap = 61;
    /** u32 */
    public static final int cmdpos = 64;
    /** u32 */
    public static final int wrdatpos = 68;
    /** u32 */
    public static final int rddatpos = 72;
    /** u8[12] */
    public static final int cmd = 76;
    /** u8[65536] */
    public static final int data = 88;
    /** u8[8192][2] */
    public static final int bios = 65624;
}

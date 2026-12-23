// ported from np2kai: io/pcidev.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PCICSH
 */
public final class _PCICSH {

    private _PCICSH() {}

    public static final int SIZEOF = 68;

    /** u16 */
    public static final int vendorID = 0;
    /** u16 */
    public static final int deviceID = 2;
    /** u16 */
    public static final int command = 4;
    /** u16 */
    public static final int status = 6;
    /** u8 */
    public static final int revisionID = 8;
    /** u8[3] */
    public static final int classcode = 9;
    /** u8 */
    public static final int cachelinesize = 12;
    /** u8 */
    public static final int latencytimer = 13;
    /** u8 */
    public static final int headertype = 14;
    /** u8 */
    public static final int BIST = 15;
    /** u32[6] */
    public static final int baseaddrregs = 16;
    /** u32 */
    public static final int cardbusCISptr = 40;
    /** u16 */
    public static final int subsysventorID = 44;
    /** u16 */
    public static final int subsysID = 46;
    /** u32 */
    public static final int expROMbaseaddr = 48;
    /** u16 */
    public static final int capsptr = 52;
    /** u8[3] */
    public static final int reserved1 = 54;
    /** u32 */
    public static final int reserved2 = 60;
    /** u8 */
    public static final int interruptline = 64;
    /** u8 */
    public static final int interruptpin = 65;
    /** u8 */
    public static final int min_gnt = 66;
    /** u8 */
    public static final int max_lat = 67;
}

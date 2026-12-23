// ported from np2kai: sound/s98.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct S98HDR
 */
public final class S98HDR {

    private S98HDR() {}

    public static final int SIZEOF = 128;

    /** u8[3] */
    public static final int magic = 0;
    /** u8 */
    public static final int formatversion = 3;
    /** u8[4] */
    public static final int timerinfo = 4;
    /** u8[4] */
    public static final int timerinfo2 = 8;
    /** u8[4] */
    public static final int compressing = 12;
    /** u8[4] */
    public static final int offset = 16;
    /** u8[4] */
    public static final int dumpdata = 20;
    /** u8[4] */
    public static final int looppoint = 24;
    /** u8[4] */
    public static final int devicecount = 28;
    /** u8[4] */
    public static final int device1type = 32;
    /** u8[4] */
    public static final int device1clock = 36;
    /** u8[4] */
    public static final int device1pan = 40;
    /** u8[4] */
    public static final int device1reserved = 44;
    /** u8[4] */
    public static final int device2type = 48;
    /** u8[4] */
    public static final int device2clock = 52;
    /** u8[4] */
    public static final int device2pan = 56;
    /** u8[4] */
    public static final int device2reserved = 60;
    /** u8[4] */
    public static final int device3type = 64;
    /** u8[4] */
    public static final int device3clock = 68;
    /** u8[4] */
    public static final int device3pan = 72;
    /** u8[4] */
    public static final int device3reserved = 76;
    /** u8[4] */
    public static final int device4type = 80;
    /** u8[4] */
    public static final int device4clock = 84;
    /** u8[4] */
    public static final int device4pan = 88;
    /** u8[4] */
    public static final int device4reserved = 92;
    /** u8[32] */
    public static final int title = 96;
}

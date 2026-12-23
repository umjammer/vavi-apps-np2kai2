// ported from np2kai: cbus/sasiio.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _SASIIO
 */
public final class _SASIIO {

    private _SASIIO() {}

    public static final int SIZEOF = 300;

    /** u8 */
    public static final int phase = 0;
    /** u8 */
    public static final int ocr = 1;
    /** u8 */
    public static final int stat = 2;
    /** u8 */
    public static final int error = 3;
    /** u8 */
    public static final int unit = 4;
    /** u8 */
    public static final int isrint = 5;
    /** u8[6] */
    public static final int cmd = 6;
    /** u32 */
    public static final int cmdpos = 12;
    /** u8[4] */
    public static final int sens = 16;
    /** u32 */
    public static final int senspos = 20;
    /** u32 */
    public static final int c2pos = 24;
    /** u32 */
    public static final int sector = 28;
    /** u32 */
    public static final int blocks = 32;
    /** u32 */
    public static final int datpos = 36;
    /** u32 */
    public static final int datsize = 40;
    /** u8[256] */
    public static final int dat = 44;
}

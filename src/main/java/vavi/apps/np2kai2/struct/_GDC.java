// ported from np2kai: io/gdc.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _GDC
 */
public final class _GDC {

    private _GDC() {}

    public static final int SIZEOF = 1840;

    /** struct _GDCDATA */
    public static final int m = 0;
    /** struct _GDCDATA */
    public static final int s = 328;
    /** u8 */
    public static final int mode1 = 656;
    /** u8 */
    public static final int mode2 = 657;
    /** u8 */
    public static final int clock = 658;
    /** u8 */
    public static final int crt15khz = 659;
    /** u8 */
    public static final int m_drawing = 660;
    /** u8 */
    public static final int s_drawing = 661;
    /** u8 */
    public static final int vsync = 662;
    /** u8 */
    public static final int vsyncint = 663;
    /** u8 */
    public static final int display = 664;
    /** u8 */
    public static final int bitac = 665;
    /** u8 */
    public static final int ff2 = 666;
    /** u8 */
    public static final int reserved = 667;
    /** s32 */
    public static final int analog = 668;
    /** s32 */
    public static final int palnum = 672;
    /** u8[4] */
    public static final int degpal = 676;
    /** struct RGB32[16] */
    public static final int anapal = 680;
    /** u32 */
    public static final int dispclock = 744;
    /** u32 */
    public static final int vsyncclock = 748;
    /** u32 */
    public static final int rasterclock = 752;
    /** u32 */
    public static final int hsyncclock = 756;
    /** u32 */
    public static final int hclock = 760;
    /** u32 */
    public static final int vclock = 764;
    /** u8[1072] */
    public static final int anareg = 768;
}

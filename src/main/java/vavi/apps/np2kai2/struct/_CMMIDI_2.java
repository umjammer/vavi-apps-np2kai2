// ported from np2kai: sdl/cmmidi.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _CMMIDI_2
 */
public final class _CMMIDI_2 {

    private _CMMIDI_2() {}

    public static final int SIZEOF = 5464;

    /** s32 */
    public static final int opened = 0;
    /** fn* */
    public static final int outfn = 4;
    /** s32 */
    public static final int hmidiin = 8;
    /** s32 */
    public static final int hmidiout = 12;
    /** struct timeval */
    public static final int hmidiout_nextstart = 16;
    /** struct * */
    public static final int vermouth = 32;
    /** u32 */
    public static final int midictrl = 36;
    /** u32 */
    public static final int midisyscnt = 40;
    /** u32 */
    public static final int mpos = 44;
    /** u8 */
    public static final int midilast = 48;
    /** u8 */
    public static final int midiexcvwait = 49;
    /** u8 */
    public static final int midimodule = 50;
    /** u8[1024] */
    public static final int buffer = 51;
    /** struct _MIDICH[16] */
    public static final int mch = 1076;
    /** u8[1024] */
    public static final int excvbuf = 1588;
    /** u8 */
    public static final int def_en = 2612;
    /** struct MIMPIDEF */
    public static final int def = 2613;
    /** u32 */
    public static final int recvpos = 3400;
    /** u32 */
    public static final int recvsize = 3404;
    /** u8[1024] */
    public static final int recvbuf = 3408;
    /** u8[1024] */
    public static final int midiinbuf = 4432;
    /** u8 */
    public static final int rsflag = 5456;
}

// ported from np2kai: io/gdc.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _GDCDATA
 */
public final class _GDCDATA {

    private _GDCDATA() {}

    public static final int SIZEOF = 328;

    /** u8[256] */
    public static final int para = 0;
    /** u16[32] */
    public static final int fifo = 256;
    /** u16 */
    public static final int cnt = 320;
    /** u8 */
    public static final int ptr = 322;
    /** u8 */
    public static final int rcv = 323;
    /** u8 */
    public static final int snd = 324;
    /** u8 */
    public static final int cmd = 325;
    /** u8 */
    public static final int paracb = 326;
    /** u8 */
    public static final int reserved = 327;
}

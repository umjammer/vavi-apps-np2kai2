// ported from np2kai: io/dmac.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _DMACH
 */
public final class _DMACH {

    private _DMACH() {}

    public static final int SIZEOF = 40;

    /** u32 */
    public static final int startaddr = 0;
    /** u32 */
    public static final int lastaddr = 4;
    /** u16 */
    public static final int startcount = 8;
    /** struct  */
    public static final int adrs = 12;
    /** struct  */
    public static final int leng = 16;
    /** struct  */
    public static final int adrsorg = 18;
    /** struct  */
    public static final int lengorg = 20;
    /** u8 */
    public static final int bound = 22;
    /** u8 */
    public static final int action = 23;
    /** struct DMAPROC */
    public static final int proc = 24;
    /** u8 */
    public static final int mode = 36;
    /** u8 */
    public static final int sreq = 37;
    /** u8 */
    public static final int ready = 38;
    /** u8 */
    public static final int mask = 39;
}

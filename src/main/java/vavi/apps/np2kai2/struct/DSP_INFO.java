// ported from np2kai: sound/ct1741.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DSP_INFO
 */
public final class DSP_INFO {

    private DSP_INFO() {}

    public static final int SIZEOF = 3392;

    /** struct DMA_INFO */
    public static final int dma = 0;
    /** u8 */
    public static final int resetout = 3148;
    /** u8 */
    public static final int cmd = 3149;
    /** u8 */
    public static final int cmdlen = 3150;
    /** u8 */
    public static final int obsolete1 = 3151;
    /** u8[64] */
    public static final int obsolete2 = 3152;
    /** struct  */
    public static final int dspin = 3216;
    /** struct  */
    public static final int dspout = 3288;
    /** u8 */
    public static final int testreg = 3360;
    /** u32 */
    public static final int wbusy = 3364;
    /** u32 */
    public static final int mode = 3368;
    /** u32 */
    public static final int freq = 3372;
    /** u8 */
    public static final int dmairq = 3376;
    /** u8 */
    public static final int dmachnum = 3377;
    /** u8 */
    public static final int cmd_o = 3378;
    /** s32 */
    public static final int smpcounter2 = 3380;
    /** s32 */
    public static final int smpcounter = 3384;
    /** u8 */
    public static final int speaker = 3388;
    /** u8 */
    public static final int uartmode = 3389;
}

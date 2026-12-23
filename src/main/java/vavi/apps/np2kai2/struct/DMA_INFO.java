// ported from np2kai: sound/ct1741.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct DMA_INFO
 */
public final class DMA_INFO {

    private DMA_INFO() {}

    public static final int SIZEOF = 3148;

    /** bool */
    public static final int stereo = 0;
    /** bool */
    public static final int obsolete1 = 1;
    /** bool */
    public static final int autoinit = 2;
    /** u32 */
    public static final int mode = 4;
    /** u32 */
    public static final int obsolete2 = 8;
    /** u32 */
    public static final int obsolete3 = 12;
    /** u32 */
    public static final int total = 16;
    /** u32 */
    public static final int obsolete4 = 20;
    /** u32 */
    public static final int obsolete5 = 24;
    /** s16[1024] */
    public static final int obsolete6 = 28;
    /** struct _DMACH* */
    public static final int dmach = 2076;
    /** u32 */
    public static final int obsolete7 = 2080;
    /** u32 */
    public static final int bufsize = 2084;
    /** u32 */
    public static final int bufdatas = 2088;
    /** u32 */
    public static final int bufpos = 2092;
    /** u32 */
    public static final int bufwpos = 2096;
    /** u32 */
    public static final int obsolete_pos12 = 2100;
    /** u32 */
    public static final int obsolete_step12 = 2104;
    /** u8[1024] */
    public static final int buffer = 2108;
    /** u32 */
    public static final int rate2 = 3132;
    /** u8 */
    public static final int lastautoinit = 3136;
    /** u8 */
    public static final int last16mode = 3137;
    /** u32 */
    public static final int laststartcount = 3140;
    /** u32 */
    public static final int laststartaddr = 3144;
}

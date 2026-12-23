// ported from np2kai: common/wavefile.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct TagWaveFile
 */
public final class TagWaveFile {

    private TagWaveFile() {}

    public static final int SIZEOF = 4124;

    /** struct FILE* */
    public static final int fh = 0;
    /** u32 */
    public static final int nRate = 4;
    /** u32 */
    public static final int nBits = 8;
    /** u32 */
    public static final int nChannels = 12;
    /** u32 */
    public static final int nDataSize = 16;
    /** u8* */
    public static final int lpCurrent = 20;
    /** u32 */
    public static final int nRemain = 24;
    /** u8[4096] */
    public static final int buffer = 28;
}

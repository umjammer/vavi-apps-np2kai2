// ported from np2kai: common/wavefile.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct TagWaveFormat
 */
public final class TagWaveFormat {

    private TagWaveFormat() {}

    public static final int SIZEOF = 16;

    /** u8[2] */
    public static final int formatTag = 0;
    /** u8[2] */
    public static final int channels = 2;
    /** u8[4] */
    public static final int samplePerSec = 4;
    /** u8[4] */
    public static final int avgBytesPerSec = 8;
    /** u8[2] */
    public static final int blockAlign = 12;
    /** u8[2] */
    public static final int bitsPerSample = 14;
}

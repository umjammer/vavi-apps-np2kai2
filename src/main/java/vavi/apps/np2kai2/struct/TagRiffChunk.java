// ported from np2kai: common/wavefile.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct TagRiffChunk
 */
public final class TagRiffChunk {

    private TagRiffChunk() {}

    public static final int SIZEOF = 12;

    /** u32 */
    public static final int riff = 0;
    /** u8[4] */
    public static final int fileSize = 4;
    /** u32 */
    public static final int fileType = 8;
}

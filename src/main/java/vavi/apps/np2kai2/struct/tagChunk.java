// ported from np2kai: common/wavefile.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct tagChunk
 */
public final class tagChunk {

    private tagChunk() {}

    public static final int SIZEOF = 8;

    /** u32 */
    public static final int id = 0;
    /** u8[4] */
    public static final int size = 4;
}

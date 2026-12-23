// ported from np2kai: sound/fmgen/fmgen_file.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct FileIO
 */
public final class FileIO {

    private FileIO() {}

    public static final int SIZEOF = 4116;

    /** struct FILE* */
    public static final int pfile = 4;
    /** u32 */
    public static final int flags = 8;
    /** u32 */
    public static final int lorigin = 12;
    /** s32 */
    public static final int error = 16;
    /** s8[4096] */
    public static final int path = 20;
}

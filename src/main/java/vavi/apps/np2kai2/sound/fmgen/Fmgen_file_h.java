// ported from np2kai: sound/fmgen/fmgen_file.h

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.struct.FileIO;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_file.h
 */
@SuppressWarnings("unused")
public final class Fmgen_file_h {

    private Fmgen_file_h() {}

    public static final int open = 1;
    public static final int readonly = 2;
    public static final int create = 4;
    public static final int begin = 0;
    public static final int current = 1;
    public static final int end = 2;
    public static final int success = 0;
    public static final int file_not_found = 1;
    public static final int sharing_violation = 2;
    public static final int unknown = -1;

    public static int FileIO_GetError(int this_) {
        return ld32(this_ + FileIO.error);
    }

    public static int FileIO_GetFlags(int this_) {
        return ld32(this_ + FileIO.flags);
    }

    public static void FileIO_SetLogicalOrigin(int this_, int origin) {
        st32(this_ + FileIO.lorigin, origin);
    }
}

// ported from np2kai: sdl/dosio.h

package vavi.apps.np2kai2.sdl;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * dosio.h
 */
@SuppressWarnings("unused")
public final class Dosio_h {

    private Dosio_h() {}

    public static final int FILEATTR_READONLY = 1;
    public static final int FILEATTR_HIDDEN = 2;
    public static final int FILEATTR_SYSTEM = 4;
    public static final int FILEATTR_VOLUME = 8;
    public static final int FILEATTR_DIRECTORY = 16;
    public static final int FILEATTR_ARCHIVE = 32;
    public static final int FLICAPS_SIZE = 1;
    public static final int FLICAPS_ATTR = 2;
    public static final int FLICAPS_DATE = 4;
    public static final int FLICAPS_TIME = 8;
}

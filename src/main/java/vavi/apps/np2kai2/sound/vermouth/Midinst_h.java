// ported from np2kai: sound/vermouth/midinst.h

package vavi.apps.np2kai2.sound.vermouth;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * midinst.h
 */
@SuppressWarnings("unused")
public final class Midinst_h {

    private Midinst_h() {}

    public static final int MODE_16BIT = 1;
    public static final int MODE_UNSIGNED = 2;
    public static final int MODE_LOOPING = 4;
    public static final int MODE_PINGPONG = 8;
    public static final int MODE_REVERSE = 16;
    public static final int MODE_SUSTAIN = 32;
    public static final int MODE_ENVELOPE = 64;
}

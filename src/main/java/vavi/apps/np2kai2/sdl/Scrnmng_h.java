// ported from np2kai: sdl/scrnmng.h

package vavi.apps.np2kai2.sdl;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * scrnmng.h
 */
@SuppressWarnings("unused")
public final class Scrnmng_h {

    private Scrnmng_h() {}

    public static final int RGB24_B = 2;
    public static final int RGB24_G = 1;
    public static final int RGB24_R = 0;
    public static final int SCRNMODE_FULLSCREEN = 1;
    public static final int SCRNMODE_HIGHCOLOR = 2;
    public static final int SCRNMODE_ROTATE = 16;
    public static final int SCRNMODE_ROTATEDIR = 32;
    public static final int SCRNMODE_ROTATELEFT = 16;
    public static final int SCRNMODE_ROTATERIGHT = 48;
    public static final int SCRNMODE_ROTATEMASK = 48;
    public static final int SCRNFLAG_FULLSCREEN = 1;
    public static final int SCRNFLAG_HAVEEXTEND = 2;
    public static final int SCRNFLAG_ENABLE = 128;
}

// ported from np2kai: sdl/sysmng.h

package vavi.apps.np2kai2.sdl;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sysmng.h
 */
@SuppressWarnings("unused")
public final class Sysmng_h {

    private Sysmng_h() {}

    public static final int SYS_UPDATECFG = 1;
    public static final int SYS_UPDATEOSCFG = 2;
    public static final int SYS_UPDATECLOCK = 4;
    public static final int SYS_UPDATERATE = 8;
    public static final int SYS_UPDATESBUF = 16;
    public static final int SYS_UPDATEMIDI = 32;
    public static final int SYS_UPDATESBOARD = 64;
    public static final int SYS_UPDATEFDD = 128;
    public static final int SYS_UPDATEHDD = 256;
    public static final int SYS_UPDATEMEMORY = 512;
    public static final int SYS_UPDATESERIAL1 = 1024;
    public static final int SYS_UPDATECAPTION_FDD = 1;
    public static final int SYS_UPDATECAPTION_CLK = 2;
    public static final int SYS_UPDATECAPTION_MISC = 4;
    public static final int SYS_UPDATECAPTION_ALL = 255;
}

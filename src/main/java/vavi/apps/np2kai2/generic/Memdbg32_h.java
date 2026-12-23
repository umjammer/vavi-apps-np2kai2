// ported from np2kai: generic/memdbg32.h

package vavi.apps.np2kai2.generic;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * memdbg32.h
 */
@SuppressWarnings("unused")
public final class Memdbg32_h {

    private Memdbg32_h() {}

    public static final int MEMDBG32_BLOCKW = 3;
    public static final int MEMDBG32_BLOCKH = 6;
    public static final int MEMDBG32_PALBG = 0;
    public static final int MEMDBG32_PALBDR = 1;
    public static final int MEMDBG32_PALREAL = 2;
    public static final int MEMDBG32_PALPM = 3;
    public static final int MEMDBG32_PALPAGE0 = 4;
    public static final int MEMDBG32_PALPAGE1 = 5;
    public static final int MEMDBG32_PALTXT = 6;
    public static final int MEMDBG32_PALS = 7;
    public static final int MEMDBG32_FLAGDRAW = 1;
    public static final int MEMDBG32_FLAGREDRAW = 2;
}

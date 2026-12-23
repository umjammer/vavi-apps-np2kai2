// ported from np2kai: io/pit.h

package vavi.apps.np2kai2.io;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pit.h
 */
@SuppressWarnings("unused")
public final class Pit_h {

    private Pit_h() {}

    public static final int PIT_CTRL_BCD = 1;
    public static final int PIT_CTRL_MODE = 14;
    public static final int PIT_CTRL_RL = 48;
    public static final int PIT_CTRL_SC = 192;
    public static final int PIT_RL_L = 16;
    public static final int PIT_RL_H = 32;
    public static final int PIT_RL_ALL = 48;
    public static final int PIT_STAT_CMD = 64;
    public static final int PIT_STAT_INT = 128;
    public static final int PIT_FLAG_R = 1;
    public static final int PIT_FLAG_W = 2;
    public static final int PIT_FLAG_L = 4;
    public static final int PIT_FLAG_S = 8;
    public static final int PIT_FLAG_C = 16;
    public static final int PIT_FLAG_I = 32;
    public static final int PIT_LATCH_S = 16;
    public static final int PIT_LATCH_C = 32;
}

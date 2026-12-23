// ported from np2kai: bios/rsbios.h

package vavi.apps.np2kai2.bios;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * rsbios.h
 */
@SuppressWarnings("unused")
public final class Rsbios_h {

    private Rsbios_h() {}

    public static final int R_INT = 0;
    public static final int R_BFLG = 1;
    public static final int R_FLAG = 2;
    public static final int R_CMD = 3;
    public static final int R_STIME = 4;
    public static final int R_RTIME = 5;
    public static final int R_XOFF = 6;
    public static final int R_XON = 8;
    public static final int R_HEADP = 10;
    public static final int R_TAILP = 12;
    public static final int R_CNT = 14;
    public static final int R_PUTP = 16;
    public static final int R_GETP = 18;
    public static final int RINT_INT = 128;
    public static final int RFLAG_INIT = 128;
    public static final int RFLAG_BFULL = 64;
    public static final int RFLAG_BOVF = 32;
    public static final int RFLAG_XON = 16;
    public static final int RFLAG_XOFF = 8;
    public static final int RCMD_IR = 64;
    public static final int RCMD_RTS = 32;
    public static final int RCMD_ER = 16;
    public static final int RCMD_SBRK = 8;
    public static final int RCMD_RXE = 4;
    public static final int RCMD_DTR = 2;
    public static final int RCMD_TXEN = 1;
    public static final int RSCODE_XON = 17;
    public static final int RSCODE_XOFF = 19;
    public static final int RSCODE_SO = 14;
    public static final int RSCODE_SI = 15;
}

// ported from np2kai: i386c/ia32/exception.h

package vavi.apps.np2kai2.i386c.ia32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * exception.h
 */
@SuppressWarnings("unused")
public final class Exception_h {

    private Exception_h() {}

    public static final int DE_EXCEPTION = 0;
    public static final int DB_EXCEPTION = 1;
    public static final int NMI_EXCEPTION = 2;
    public static final int BP_EXCEPTION = 3;
    public static final int OF_EXCEPTION = 4;
    public static final int BR_EXCEPTION = 5;
    public static final int UD_EXCEPTION = 6;
    public static final int NM_EXCEPTION = 7;
    public static final int DF_EXCEPTION = 8;
    public static final int TS_EXCEPTION = 10;
    public static final int NP_EXCEPTION = 11;
    public static final int SS_EXCEPTION = 12;
    public static final int GP_EXCEPTION = 13;
    public static final int PF_EXCEPTION = 14;
    public static final int MF_EXCEPTION = 16;
    public static final int AC_EXCEPTION = 17;
    public static final int MC_EXCEPTION = 18;
    public static final int XF_EXCEPTION = 19;
    public static final int EXCEPTION_NUM = 20;
    public static final int INTR_TYPE_SOFTINTR = -1;
    public static final int INTR_TYPE_EXTINTR = 0;
    public static final int INTR_TYPE_EXCEPTION = 1;
}

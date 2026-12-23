// ported from np2kai: generic/hostdrvs.h

package vavi.apps.np2kai2.generic;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * hostdrvs.h
 */
@SuppressWarnings("unused")
public final class Hostdrvs_h {

    private Hostdrvs_h() {}

    public static final int ERR_NOERROR = 0;
    public static final int ERR_FILENOTFOUND = 2;
    public static final int ERR_PATHNOTFOUND = 3;
    public static final int ERR_NOHANDLESLEFT = 4;
    public static final int ERR_ACCESSDENIED = 5;
    public static final int ERR_INVALDACCESSMODE = 12;
    public static final int ERR_ATTEMPTEDCURRDIR = 16;
    public static final int ERR_NOMOREFILES = 18;
    public static final int ERR_DISKWRITEPROTECTED = 19;
    public static final int ERR_WRITEFAULT = 29;
    public static final int ERR_READFAULT = 30;
    public static final int ERR_FILE_EXISTS = 80;
}

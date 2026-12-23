// ported from np2kai: statsave.h

package vavi.apps.np2kai2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * statsave.h
 */
@SuppressWarnings("unused")
public final class Statsave_h {

    private Statsave_h() {}

    public static final int STATFLAG_SUCCESS = 0;
    public static final int STATFLAG_DISKCHG = 1;
    public static final int STATFLAG_VERCHG = 2;
    public static final int STATFLAG_WARNING = 128;
    public static final int STATFLAG_VERSION = 256;
    public static final int STATFLAG_FAILURE = -1;
}

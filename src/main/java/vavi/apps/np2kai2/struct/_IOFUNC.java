// ported from np2kai: io/iocore.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _IOFUNC
 */
public final class _IOFUNC {

    private _IOFUNC() {}

    public static final int SIZEOF = 2056;

    /** fn*[256] */
    public static final int ioout = 0;
    /** fn*[256] */
    public static final int ioinp = 1024;
    /** u32 */
    public static final int type = 2048;
    /** u32 */
    public static final int port = 2052;
}

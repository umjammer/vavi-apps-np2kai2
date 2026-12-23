// ported from np2kai: io/iocore.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _IOCORE
 */
public final class _IOCORE {

    private _IOCORE() {}

    public static final int SIZEOF = 1032;

    /** struct _IOFUNC*[256] */
    public static final int base = 0;
    /** u32 */
    public static final int busclock = 1024;
    /** struct _LISTARRAY* */
    public static final int iotbl = 1028;
}

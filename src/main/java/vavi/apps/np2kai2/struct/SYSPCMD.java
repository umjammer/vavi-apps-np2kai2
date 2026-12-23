// ported from np2kai: io/np2sysp.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SYSPCMD
 */
public final class SYSPCMD {

    private SYSPCMD() {}

    public static final int SIZEOF = 16;

    /** s8* */
    public static final int key = 0;
    /** fn* */
    public static final int func = 4;
    /** void* */
    public static final int arg1 = 8;
    /** s32 */
    public static final int arg2 = 12;
}

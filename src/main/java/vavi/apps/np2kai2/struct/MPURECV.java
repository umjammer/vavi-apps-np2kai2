// ported from np2kai: cbus/mpu98ii.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MPURECV
 */
public final class MPURECV {

    private MPURECV() {}

    public static final int SIZEOF = 136;

    /** s32 */
    public static final int cnt = 0;
    /** s32 */
    public static final int pos = 4;
    /** u8[128] */
    public static final int buf = 8;
}

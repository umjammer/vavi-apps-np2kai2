// ported from np2kai: generic/hostdrv.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct HOSTDRV_HANDOFF
 */
public final class HOSTDRV_HANDOFF {

    private HOSTDRV_HANDOFF() {}

    public static final int SIZEOF = 112;

    /** bool */
    public static final int valid = 0;
    /** bool */
    public static final int hidden = 1;
    /** u16 */
    public static final int cds_off = 2;
    /** u16 */
    public static final int cds_seg = 4;
    /** u32 */
    public static final int cds_size = 8;
    /** u8[100] */
    public static final int cds_saved = 12;
}

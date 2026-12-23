// ported from np2kai: cbus/boardws.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct WAVESTAR
 */
public final class WAVESTAR {

    private WAVESTAR() {}

    public static final int SIZEOF = 278;

    /** u8 */
    public static final int fm_volume = 0;
    /** u8 */
    public static final int wss_mode = 1;
    /** u8 */
    public static final int unlock_index = 2;
    /** u8 */
    public static final int compat_status = 3;
    /** u8 */
    public static final int trap_4d2 = 4;
    /** u8 */
    public static final int saved_pcm_irq = 5;
    /** u8 */
    public static final int saved_opna_irq = 6;
    /** u8[256] */
    public static final int pnp_config = 7;
    /** u16 */
    public static final int compat_port = 264;
    /** u16 */
    public static final int mpu_port = 266;
    /** u16 */
    public static final int fm_port = 268;
    /** u16 */
    public static final int diag_port = 270;
    /** u8 */
    public static final int irq = 272;
    /** u8 */
    public static final int mpu_irq = 273;
    /** u8 */
    public static final int dma = 274;
    /** u8 */
    public static final int pnp_enabled = 275;
    /** u8 */
    public static final int pcm86_enabled = 276;
}

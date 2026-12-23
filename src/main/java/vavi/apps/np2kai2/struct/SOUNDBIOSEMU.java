// ported from np2kai: sound/soundrom.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SOUNDBIOSEMU
 */
public final class SOUNDBIOSEMU {

    private SOUNDBIOSEMU() {}

    public static final int SIZEOF = 964;

    /** u8 */
    public static final int initialized = 0;
    /** u8 */
    public static final int playing = 1;
    /** u8 */
    public static final int paused = 2;
    /** u8 */
    public static final int irq_hooked = 3;
    /** u8 */
    public static final int irq = 4;
    /** u8 */
    public static final int irq_vector = 5;
    /** u8 */
    public static final int old_imr_master = 6;
    /** u8 */
    public static final int old_imr_slave = 7;
    /** u8 */
    public static final int timer_a_running = 8;
    /** u8 */
    public static final int timer_b_running = 9;
    /** u8 */
    public static final int stop_request = 10;
    /** u8 */
    public static final int resume_request = 11;
    /** u16 */
    public static final int old_irq_off = 12;
    /** u16 */
    public static final int old_irq_seg = 14;
    /** u16 */
    public static final int tempo_accum = 16;
    /** u8[6] */
    public static final int local_reserved = 18;
    /** u16 */
    public static final int workseg = 24;
    /** u8 */
    public static final int tempo = 26;
    /** u8 */
    public static final int saved_keys = 27;
    /** struct SOUNDBIOS_CHANNEL[6] */
    public static final int ch = 28;
}

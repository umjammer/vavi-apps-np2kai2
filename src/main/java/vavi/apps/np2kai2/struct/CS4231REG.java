// ported from np2kai: sound/cs4231.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CS4231REG
 */
public final class CS4231REG {

    private CS4231REG() {}

    public static final int SIZEOF = 32;

    /** u8 */
    public static final int adc_l = 0;
    /** u8 */
    public static final int adc_r = 1;
    /** u8 */
    public static final int aux1_l = 2;
    /** u8 */
    public static final int aux1_r = 3;
    /** u8 */
    public static final int aux2_l = 4;
    /** u8 */
    public static final int aux2_r = 5;
    /** u8 */
    public static final int dac_l = 6;
    /** u8 */
    public static final int dac_r = 7;
    /** u8 */
    public static final int datafmt = 8;
    /** u8 */
    public static final int iface = 9;
    /** u8 */
    public static final int pinctrl = 10;
    /** u8 */
    public static final int errorstatus = 11;
    /** u8 */
    public static final int mode_id = 12;
    /** u8 */
    public static final int loopctrl = 13;
    /** u8[2] */
    public static final int playcount = 14;
    /** u8[2] */
    public static final int featurefunc = 16;
    /** u8 */
    public static final int line_l = 18;
    /** u8 */
    public static final int line_r = 19;
    /** u8[2] */
    public static final int timer = 20;
    /** u8 */
    public static final int reserved1 = 22;
    /** u8 */
    public static final int reserved2 = 23;
    /** u8 */
    public static final int featurestatus = 24;
    /** u8 */
    public static final int chipid = 25;
    /** u8 */
    public static final int monoinput = 26;
    /** u8 */
    public static final int reserved3 = 27;
    /** u8 */
    public static final int cap_datafmt = 28;
    /** u8 */
    public static final int reserved4 = 29;
    /** u8[2] */
    public static final int cap_basecount = 30;
}

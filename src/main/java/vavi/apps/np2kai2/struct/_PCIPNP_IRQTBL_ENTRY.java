// ported from np2kai: io/pcidev.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PCIPNP_IRQTBL_ENTRY
 */
public final class _PCIPNP_IRQTBL_ENTRY {

    private _PCIPNP_IRQTBL_ENTRY() {}

    public static final int SIZEOF = 16;

    /** u8 */
    public static final int busnumber = 0;
    /** u8 */
    public static final int devicenumber = 1;
    /** u8 */
    public static final int link4intA = 2;
    /** u16 */
    public static final int irqmap4intA = 3;
    /** u8 */
    public static final int link4intB = 5;
    /** u16 */
    public static final int irqmap4intB = 6;
    /** u8 */
    public static final int link4intC = 8;
    /** u16 */
    public static final int irqmap4intC = 9;
    /** u8 */
    public static final int link4intD = 11;
    /** u16 */
    public static final int irqmap4intD = 12;
    /** u8 */
    public static final int slot = 14;
    /** u8 */
    public static final int reserved = 15;
}

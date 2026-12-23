// ported from np2kai: io/pcidev.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PCIDEVICE
 */
public final class _PCIDEVICE {

    private _PCIDEVICE() {}

    public static final int SIZEOF = 524;

    /** u8 */
    public static final int enable = 0;
    /** fn* */
    public static final int regwfn = 4;
    /** u8 */
    public static final int slot = 8;
    /** u8 */
    public static final int skipirqtbl = 9;
}

// ported from np2kai: io/pcidev.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct _PCIDEVICE_anon
 */
public final class _PCIDEVICE_anon {

    private _PCIDEVICE_anon() {}

    public static final int SIZEOF = 256;

    /** u8[256] */
    public static final int cfgreg8 = 0;
    /** struct _PCICSH */
    public static final int header = 0;
}

// ported from np2kai: bios/bios.h

package vavi.apps.np2kai2.bios;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bios.h
 */
@SuppressWarnings("unused")
public final class Bios_h {

    private Bios_h() {}

    public static final int BIOS_SEG = 64896;
    public static final int BIOS_BASE = 1038336;
    public static final int BIOS_TABLE = 64;
    public static final int BIOSOFST_ITF = 128;
    public static final int BIOSOFST_INIT = 132;
    public static final int BIOSOFST_09 = 136;
    public static final int BIOSOFST_0c = 140;
    public static final int BIOSOFST_10 = 142;
    public static final int BIOSOFST_12 = 144;
    public static final int BIOSOFST_13 = 148;
    public static final int BIOSOFST_18 = 152;
    public static final int BIOSOFST_19 = 156;
    public static final int BIOSOFST_CMT = 160;
    public static final int BIOSOFST_PRT = 164;
    public static final int BIOSOFST_1b = 168;
    public static final int BIOSOFST_1c = 172;
    public static final int BIOSOFST_1f = 176;
    public static final int BIOSOFST_WAIT = 180;
    public static final int BIOSIOEMU_FLAG_NONE = 0;
    public static final int BIOSIOEMU_FLAG_MB = 1;
    public static final int BIOSIOEMU_FLAG_READ = 2;
}

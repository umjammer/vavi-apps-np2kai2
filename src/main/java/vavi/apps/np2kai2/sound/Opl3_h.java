// ported from np2kai: sound/opl3.h

package vavi.apps.np2kai2.sound;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * opl3.h
 */
@SuppressWarnings("unused")
public final class Opl3_h {

    private Opl3_h() {}

    public static final int OPL3_HAS_TIMER = 1;
    public static final int OPL3_HAS_OPL = 2;
    public static final int OPL3_HAS_OPL2 = 4;
    public static final int OPL3_HAS_OPL3 = 8;
    public static final int OPL3_HAS_OPL3L = 16;
    public static final int OPL3_HAS_8950ADPCM = 32;
    public static final int OPL3_MODE_8950 = 34;
    public static final int OPL3_MODE_3812 = 6;
    public static final int OPL3_MODE_262 = 14;
}

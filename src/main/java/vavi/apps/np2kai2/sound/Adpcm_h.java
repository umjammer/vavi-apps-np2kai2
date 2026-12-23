// ported from np2kai: sound/adpcm.h

package vavi.apps.np2kai2.sound;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * adpcm.h
 */
@SuppressWarnings("unused")
public final class Adpcm_h {

    private Adpcm_h() {}

    public static final int ADTIMING_BIT = 11;
    public static final int ADTIMING = 2048;
    public static final int ADPCM_SHIFT = 3;
    public static final int ADPCM_CPUFIFO_SIZE = 65536;
    public static final int ADPCM_CPUFIFO_MASK = 65535;
}

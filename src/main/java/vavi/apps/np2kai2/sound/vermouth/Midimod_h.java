// ported from np2kai: sound/vermouth/midimod.h

package vavi.apps.np2kai2.sound.vermouth;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * midimod.h
 */
@SuppressWarnings("unused")
public final class Midimod_h {

    private Midimod_h() {}

    public static final int TONECFG_EXIST = 1;
    public static final int TONECFG_NOLOOP = 2;
    public static final int TONECFG_NOENV = 4;
    public static final int TONECFG_KEEPENV = 8;
    public static final int TONECFG_NOTAIL = 16;
    public static final int TONECFG_AUTOAMP = -1;
    public static final int TONECFG_VARIABLE = 255;
}

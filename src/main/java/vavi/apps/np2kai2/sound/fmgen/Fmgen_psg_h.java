// ported from np2kai: sound/fmgen/fmgen_psg.h

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.struct.PSG;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_psg.h
 */
@SuppressWarnings("unused")
public final class Fmgen_psg_h {

    private Fmgen_psg_h() {}

    public static final int noisetablesize = 2048;
    public static final int toneshift = 24;
    public static final int envshift = 22;
    public static final int noiseshift = 14;
    public static final int oversampling = 2;

    public static int PSG_GetReg(int this_, int regnum) {
        return ldu8(this_ + PSG.reg + (regnum & 0x0f));
    }
}

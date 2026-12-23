// ported from np2kai: sound/fmgen/fmgen_opm.h

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.struct.Channel4;
import vavi.apps.np2kai2.struct.OPM;
import vavi.apps.np2kai2.struct.Operator;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_opm.h
 */
@SuppressWarnings("unused")
public final class Fmgen_opm_h {

    private Fmgen_opm_h() {}

    public static final int OPM_LFOENTS = 512;

    public static final int fp_FM_OPM_Intr = fn((Fn.V_II) Fmgen_opm_h::FM_OPM_Intr);

    public static void FM_OPM_dOPM(int this_) {
    }

    public static int FM_OPM_ReadStatus(int this_) {
        return ldu8(this_ + OPM.status) & 0x03;
    }

    public static void FM_OPM_Intr(int this_, int arg0) {
    }

    public static int FM_OPM_dbgGetOpOut(int this_, int c, int s) {
        return ld32(this_ + OPM.ch + c * Channel4.SIZEOF + Channel4.op + s * Operator.SIZEOF + Operator.dbgopout_);
    }

    public static int FM_OPM_dbgGetCh(int this_, int c) {
        return this_ + OPM.ch + c * Channel4.SIZEOF;
    }
}

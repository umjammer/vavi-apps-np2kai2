// ported from np2kai: sound/fmgen/fmgen_fmtimer.h

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.struct.Timer;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_fmtimer.h
 */
@SuppressWarnings("unused")
public final class Fmgen_fmtimer_h {

    private Fmgen_fmtimer_h() {}

    public static final int fp_FM_Timer_TimerA = fn((Fn.V_I) Fmgen_fmtimer_h::FM_Timer_TimerA);

    public static void FM_Timer_TimerA(int this_) {
    }

    /**
     * 初期化
     */
    public static void FM_Timer_Reset(int this_) {
        st32(this_ + Timer.timera_count, 0);
        st32(this_ + Timer.timerb_count, 0);
    }

    public static void FM_Timer_Timer(int this_) {
        st32(this_, Fmgen_opm.vt_Timer);
    }

    public static int FM_Timer_Timer_new(int this_) {
        FM_Timer_Timer(this_);
        return this_;
    }
}

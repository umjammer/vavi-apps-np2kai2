// ported from np2kai: sound/fmgen/fmgen_fmgen.h

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.struct.Channel4;
import vavi.apps.np2kai2.struct.Chip;
import vavi.apps.np2kai2.struct.Operator;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_fmgen.h
 */
@SuppressWarnings("unused")
public final class Fmgen_fmgen_h {

    private Fmgen_fmgen_h() {}

    public static final int typeN = 0;
    public static final int typeM = 1;
    public static final int next = 0;
    public static final int attack = 1;
    public static final int decay = 2;
    public static final int sustain = 3;
    public static final int release = 4;
    public static final int off = 5;

    public static void FM_Operator_SetChip(int this_, int chip) {
        st32(this_ + Operator.chip_, chip);
    }

    /**
     * static void SetAML(uint l);
     * static void SetPML(uint l);
     */
    public static int FM_Operator_Out(int this_) {
        return ld32(this_ + Operator.out_);
    }

    public static int FM_Operator_dbgGetIn2(int this_) {
        return ld32(this_ + Operator.in2_);
    }

    public static void FM_Operator_dbgStopPG(int this_) {
        st32(this_ + Operator.pg_diff_, 0);
        st32(this_ + Operator.pg_diff_lfo_, 0);
    }

    public static int FM_Operator_dbgGetClTable() {
        return Fmgen_fmgen.FM_Operator_cltable;
    }

    public static int FM_Operator_dbgGetSineTable() {
        return Fmgen_fmgen.FM_Operator_sinetable;
    }

    public static void FM_Channel4_dbgStopPG(int this_) {
        for (int i = 0; i < 4; i++) {
            FM_Operator_dbgStopPG(this_ + Channel4.op + i * Operator.SIZEOF);
        }
    }

    public static void FM_Chip_SetPMV(int this_, int pmv) {
        st32(this_ + Chip.pmv_, pmv);
    }

    public static int FM_Chip_GetMulValue(int this_, int dt2, int mul) {
        return ld32(this_ + Chip.multable_ + dt2 * 64 + mul * 4);
    }

    public static int FM_Chip_GetAML(int this_) {
        return ld32(this_ + Chip.aml_);
    }

    public static int FM_Chip_GetPML(int this_) {
        return ld32(this_ + Chip.pml_);
    }

    public static int FM_Chip_GetPMV(int this_) {
        return ld32(this_ + Chip.pmv_);
    }

    public static int FM_Chip_GetRatio(int this_) {
        return ld32(this_ + Chip.ratio_);
    }
}

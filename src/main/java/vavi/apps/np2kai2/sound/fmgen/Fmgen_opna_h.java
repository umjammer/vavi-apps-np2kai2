// ported from np2kai: sound/fmgen/fmgen_opna.h

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.struct.Channel4;
import vavi.apps.np2kai2.struct.OPN;
import vavi.apps.np2kai2.struct.OPNABase;
import vavi.apps.np2kai2.struct.OPNBase;
import vavi.apps.np2kai2.struct.Operator;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_opna.h
 */
@SuppressWarnings("unused")
public final class Fmgen_opna_h {

    private Fmgen_opna_h() {}

    public static final int fp_FM_OPNABase_Intr = fn((Fn.V_II) Fmgen_opna_h::FM_OPNABase_Intr);
    public static final int fp_FM_OPN_Intr = fn((Fn.V_II) Fmgen_opna_h::FM_OPN_Intr);
    public static final int fp_FM_OPN_dOPN = fn((Fn.V_I) Fmgen_opna_h::FM_OPN_dOPN);

    public static void FM_OPNBase_SetLPFCutoff(int this_, int freq) {
    }

    public static void FM_OPNBase_dOPNBase(int this_) {
    }

    public static int FM_OPNABase_ReadStatus(int this_) {
        return ld32(this_ + OPNBase.status) & 0x03;
    }

    public static void FM_OPNABase_Intr(int this_, int arg0) {
    }

    public static void FM_OPN_dOPN(int this_) {
        FM_OPNBase_dOPNBase(this_);
    }

    public static int FM_OPN_ReadStatus(int this_) {
        return ld32(this_ + OPNBase.status) & 0x03;
    }

    public static int FM_OPN_ReadStatusEx(int this_) {
        return 0xff;
    }

    public static int FM_OPN_dbgGetOpOut(int this_, int c, int s) {
        return ld32(this_ + OPN.ch + c * Channel4.SIZEOF + Channel4.op + s * Operator.SIZEOF + Operator.dbgopout_);
    }

    public static int FM_OPN_dbgGetPGOut(int this_, int c, int s) {
        return ld32(this_ + OPN.ch + c * Channel4.SIZEOF + Channel4.op + s * Operator.SIZEOF + Operator.dbgpgout_);
    }

    public static int FM_OPN_dbgGetCh(int this_, int c) {
        return this_ + OPN.ch + c * Channel4.SIZEOF;
    }

    public static void FM_OPN_Intr(int this_, int arg0) {
    }

    public static int FM_OPNA_GetADPCMBuffer(int this_) {
        return ld32(this_ + OPNABase.adpcmbuf);
    }

    public static int FM_OPNA_dbgGetOpOut(int this_, int c, int s) {
        return ld32(this_ + OPNABase.ch + c * Channel4.SIZEOF + Channel4.op + s * Operator.SIZEOF + Operator.dbgopout_);
    }

    public static int FM_OPNA_dbgGetPGOut(int this_, int c, int s) {
        return ld32(this_ + OPNABase.ch + c * Channel4.SIZEOF + Channel4.op + s * Operator.SIZEOF + Operator.dbgpgout_);
    }

    public static int FM_OPNA_dbgGetCh(int this_, int c) {
        return this_ + OPNABase.ch + c * Channel4.SIZEOF;
    }

    public static void FM_OPN2_dOPN2(int this_) {
        FM_OPNBase_dOPNBase(this_);
    }

    public static int FM_OPN2_ReadStatus(int this_) {
        return ld32(this_ + OPNBase.status) & 0x03;
    }

    public static int FM_OPN2_ReadStatusEx(int this_) {
        return 0xff;
    }

    public static void FM_OPN2_Intr(int this_, int arg0) {
    }

    public static void FM_OPNBase_RebuildTimeTable(int this_) {
        int p = ldu8(this_ + OPNBase.prescale);
        st8(this_ + OPNBase.prescale, 255);
        Fmgen_opna.FM_OPNBase_SetPrescaler(this_, p);
    }

    public static void FM_OPNBase_SetVolumePSG(int this_, int db) {
        Fmgen_psg.PSG_SetVolume(this_ + OPNBase.psg, db);
    }

    public static void FM_Rhythm_Rhythm(int this_) {
    }

    public static int FM_Rhythm_Rhythm_new(int this_) {
        FM_Rhythm_Rhythm(this_);
        return this_;
    }

    public static void FM_ADPCMA_ADPCMA(int this_) {
    }

    public static int FM_ADPCMA_ADPCMA_new(int this_) {
        FM_ADPCMA_ADPCMA(this_);
        return this_;
    }
}

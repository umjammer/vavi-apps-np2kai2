// ported from np2kai: sound/fmgen/fmgen_fmgwrap.cpp

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.OPM;
import vavi.apps.np2kai2.struct.OPMData;
import vavi.apps.np2kai2.struct.OPN;
import vavi.apps.np2kai2.struct.OPNAData;
import vavi.apps.np2kai2.struct.OPNA_2;
import vavi.apps.np2kai2.struct.OPNB;
import vavi.apps.np2kai2.struct.OPNBData;
import vavi.apps.np2kai2.struct.OPNData;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_fmgwrap.cpp
 */
@SuppressWarnings("unused")
public final class Fmgen_fmgwrap {

    private Fmgen_fmgwrap() {}

    public static int fmgen_opndata_size = OPNData.SIZEOF;
    public static int fmgen_opnadata_size = OPNAData.SIZEOF;
    public static int fmgen_opnbdata_size = OPNBData.SIZEOF;
    public static int fmgen_opmdata_size = OPMData.SIZEOF;

    public static final int fp_OPNA_Mix = fn((Fn.V_III) Fmgen_fmgwrap::OPNA_Mix);

    /**
     * YM2203(OPN) ----------------------------------------------------
     */
    public static int OPN_Construct() {
        int t1_ = 0;
        return last(t1_ = Libc.calloc(1, OPN.SIZEOF), Fmgen_opna.FM_OPN_OPN_new(t1_));
    }

    public static void OPN_Destruct(int OPN) {
        if (OPN != 0) {
            if (OPN != 0) Fn.V_I(ld32(ld32(OPN) + 16)).call(OPN);
            Libc.free(OPN);
        }
    }

    public static int OPN_Init(int OPN, int c, int r, int ip, int str) {
        return Fmgen_opna.FM_OPN_Init(OPN, c, r, ip, 0);
    }

    public static int OPN_SetRate(int OPN, int c, int r, int b) {
        return Fmgen_opna.FM_OPN_SetRate(OPN, c, r, 0);
    }

    public static void OPN_SetVolumeFM(int OPN, int db) {
        Fmgen_opna.FM_OPNBase_SetVolumeFM(OPN, db);
    }

    public static void OPN_SetVolumePSG(int OPN, int db) {
        Fmgen_opna_h.FM_OPNBase_SetVolumePSG(OPN, db);
    }

    public static void OPN_SetLPFCutoff(int OPN, int freq) {
        Fmgen_opna_h.FM_OPNBase_SetLPFCutoff(OPN, freq);
    }

    public static int OPN_Count(int OPN, int us) {
        return Fmgen_fmtimer.FM_Timer_Count(OPN, us);
    }

    public static int OPN_GetNextEvent(int OPN) {
        return Fmgen_fmtimer.FM_Timer_GetNextEvent(OPN);
    }

    public static void OPN_Reset(int OPN) {
        Fn.V_I(ld32(ld32(OPN) + 12)).call(OPN);
    }

    public static void OPN_Mix(int OPN, int buffer, int nsamples) {
        Fmgen_opna.FM_OPN_Mix(OPN, buffer, nsamples);
    }

    public static void OPN_SetReg(int OPN, int addr, int data) {
        Fmgen_opna.FM_OPN_SetReg(OPN, addr, data);
    }

    public static int OPN_GetReg(int OPN, int addr) {
        return Fmgen_opna.FM_OPN_GetReg(OPN, addr);
    }

    public static int OPN_ReadStatus(int OPN) {
        return Fmgen_opna_h.FM_OPN_ReadStatus(OPN);
    }

    public static int OPN_ReadStatusEx(int OPN) {
        return Fmgen_opna_h.FM_OPN_ReadStatusEx(OPN);
    }

    public static void OPN_SetChannelMask(int OPN, int mask) {
        Fmgen_opna.FM_OPN_SetChannelMask(OPN, mask);
    }

    public static int OPN_dbgGetOpOut(int OPN, int c, int s) {
        return Fmgen_opna_h.FM_OPN_dbgGetOpOut(OPN, c, s);
    }

    public static int OPN_dbgGetPGOut(int OPN, int c, int s) {
        return Fmgen_opna_h.FM_OPN_dbgGetPGOut(OPN, c, s);
    }

    public static int OPN_dbgGetCh(int OPN, int c) {
        return Fmgen_opna_h.FM_OPN_dbgGetCh(OPN, c);
    }

    public static void OPN_DataSave(int OPN, int opndata) {
        Fmgen_opna.FM_OPN_DataSave(OPN, opndata);
    }

    public static void OPN_DataLoad(int OPN, int opndata) {
        Fmgen_opna.FM_OPN_DataLoad(OPN, opndata);
    }

    /**
     * YM2608(OPNA) ---------------------------------------------------
     */
    public static int OPNA_Construct() {
        int t1_ = 0;
        return last(t1_ = Libc.calloc(1, OPNA_2.SIZEOF), Fmgen_opna.FM_OPNA_OPNA_new(t1_));
    }

    public static void OPNA_Destruct(int OPNA) {
        if (OPNA != 0) {
            if (OPNA != 0) Fn.V_I(ld32(ld32(OPNA) + 20)).call(OPNA);
            Libc.free(OPNA);
        }
    }

    public static int OPNA_Init(int OPNA, int c, int r, int b, int str) {
        return Fmgen_opna.FM_OPNA_Init(OPNA, c, r, b, str);
    }

    public static int OPNA_LoadRhythmSample(int OPNA, int str) {
        return Fmgen_opna.FM_OPNA_LoadRhythmSample(OPNA, str);
    }

    public static void OPNA_SetVolumeFM(int OPNA, int db) {
        Fmgen_opna.FM_OPNBase_SetVolumeFM(OPNA, db);
    }

    public static void OPNA_SetVolumePSG(int OPNA, int db) {
        Fmgen_opna_h.FM_OPNBase_SetVolumePSG(OPNA, db);
    }

    public static void OPNA_SetLPFCutoff(int OPNA, int freq) {
        Fmgen_opna_h.FM_OPNBase_SetLPFCutoff(OPNA, freq);
    }

    public static int OPNA_SetRate(int OPNA, int c, int r, int b) {
        return Fmgen_opna.FM_OPNA_SetRate(OPNA, c, r, b);
    }

    public static void OPNA_Mix(int OPNA, int buffer, int nsamples) {
        Fmgen_opna.FM_OPNA_Mix(OPNA, buffer, nsamples);
    }

    public static int OPNA_Count(int OPNA, int us) {
        return Fmgen_fmtimer.FM_Timer_Count(OPNA, us);
    }

    public static int OPNA_GetNextEvent(int OPNA) {
        return Fmgen_fmtimer.FM_Timer_GetNextEvent(OPNA);
    }

    public static void OPNA_Reset(int OPNA) {
        Fn.V_I(ld32(ld32(OPNA) + 12)).call(OPNA);
    }

    public static void OPNA_SetReg(int OPNA, int addr, int data) {
        Fmgen_opna.FM_OPNA_SetReg(OPNA, addr, data);
    }

    public static int OPNA_GetReg(int OPNA, int addr) {
        return Fmgen_opna.FM_OPNA_GetReg(OPNA, addr);
    }

    public static int OPNA_ReadStatus(int OPNA) {
        return Fmgen_opna_h.FM_OPNABase_ReadStatus(OPNA);
    }

    public static int OPNA_ReadStatusEx(int OPNA) {
        return Fmgen_opna.FM_OPNABase_ReadStatusEx(OPNA);
    }

    public static void OPNA_SetVolumeADPCM(int OPNA, int db) {
        Fmgen_opna.FM_OPNA_SetVolumeADPCM(OPNA, db);
    }

    public static void OPNA_SetVolumeRhythmTotal(int OPNA, int db) {
        Fmgen_opna.FM_OPNA_SetVolumeRhythmTotal(OPNA, db);
    }

    public static void OPNA_SetVolumeRhythm(int OPNA, int index, int db) {
        Fmgen_opna.FM_OPNA_SetVolumeRhythm(OPNA, index, db);
    }

    public static int OPNA_GetADPCMBuffer(int OPNA) {
        return Fmgen_opna_h.FM_OPNA_GetADPCMBuffer(OPNA);
    }

    public static int OPNA_dbgGetOpOut(int OPNA, int c, int s) {
        return Fmgen_opna_h.FM_OPNA_dbgGetOpOut(OPNA, c, s);
    }

    public static int OPNA_dbgGetPGOut(int OPNA, int c, int s) {
        return Fmgen_opna_h.FM_OPNA_dbgGetPGOut(OPNA, c, s);
    }

    public static int OPNA_dbgGetCh(int OPNA, int c) {
        return Fmgen_opna_h.FM_OPNA_dbgGetCh(OPNA, c);
    }

    public static void OPNA_DataSave(int OPNA, int opnadata) {
        Fmgen_opna.FM_OPNA_DataSave(OPNA, opnadata);
    }

    public static void OPNA_DataLoad(int OPNA, int opnadata) {
        Fmgen_opna.FM_OPNA_DataLoad(OPNA, opnadata);
    }

    /**
     * YM2610/B(OPNB) -------------------------------------------------
     */
    public static int OPNB_Construct() {
        int t1_ = 0;
        return last(t1_ = Libc.calloc(1, OPNB.SIZEOF), Fmgen_opna.FM_OPNB_OPNB_new(t1_));
    }

    public static void OPNB_Destruct(int OPNB) {
        if (OPNB != 0) {
            if (OPNB != 0) Fn.V_I(ld32(ld32(OPNB) + 20)).call(OPNB);
            Libc.free(OPNB);
        }
    }

    public static int OPNB_Init(int OPNB, int c, int r, int ipflag, int _adpcma, int _adpcma_size, int _adpcmb, int _adpcmb_size) {
        return Fmgen_opna.FM_OPNB_Init(OPNB, c, r, ipflag, _adpcma, _adpcma_size, _adpcmb, _adpcmb_size);
    }

    public static void OPNB_SetVolumeFM(int OPNB, int db) {
        Fmgen_opna.FM_OPNBase_SetVolumeFM(OPNB, db);
    }

    public static void OPNB_SetVolumePSG(int OPNB, int db) {
        Fmgen_opna_h.FM_OPNBase_SetVolumePSG(OPNB, db);
    }

    public static void OPNB_SetLPFCutoff(int OPNB, int freq) {
        Fmgen_opna_h.FM_OPNBase_SetLPFCutoff(OPNB, freq);
    }

    public static int OPNB_SetRate(int OPNB, int c, int r, int b) {
        return Fmgen_opna.FM_OPNB_SetRate(OPNB, c, r, b);
    }

    public static void OPNB_Mix(int OPNB, int buffer, int nsamples) {
        Fmgen_opna.FM_OPNB_Mix(OPNB, buffer, nsamples);
    }

    public static int OPNB_Count(int OPNB, int us) {
        return Fmgen_fmtimer.FM_Timer_Count(OPNB, us);
    }

    public static int OPNB_GetNextEvent(int OPNB) {
        return Fmgen_fmtimer.FM_Timer_GetNextEvent(OPNB);
    }

    public static void OPNB_Reset(int OPNB) {
        Fn.V_I(ld32(ld32(OPNB) + 12)).call(OPNB);
    }

    public static void OPNB_SetReg(int OPNB, int addr, int data) {
        Fmgen_opna.FM_OPNB_SetReg(OPNB, addr, data);
    }

    public static int OPNB_GetReg(int OPNB, int addr) {
        return Fmgen_opna.FM_OPNB_GetReg(OPNB, addr);
    }

    public static int OPNB_ReadStatus(int OPNB) {
        return Fmgen_opna_h.FM_OPNABase_ReadStatus(OPNB);
    }

    public static int OPNB_ReadStatusEx(int OPNB) {
        return Fmgen_opna.FM_OPNB_ReadStatusEx(OPNB);
    }

    public static void OPNB_SetVolumeADPCMA(int OPNB, int index, int db) {
        Fmgen_opna.FM_OPNB_SetVolumeADPCMA(OPNB, index, db);
    }

    public static void OPNB_SetVolumeADPCMATotal(int OPNB, int db) {
        Fmgen_opna.FM_OPNB_SetVolumeADPCMATotal(OPNB, db);
    }

    public static void OPNB_SetVolumeADPCMB(int OPNB, int db) {
        Fmgen_opna.FM_OPNB_SetVolumeADPCMB(OPNB, db);
    }

    public static void OPNB_DataSave(int OPNB, int opnbdata, int adpcmadata) {
        Fmgen_opna.FM_OPNB_DataSave(OPNB, opnbdata, adpcmadata);
    }

    public static void OPNB_DataLoad(int OPNB, int opnbdata, int adpcmadata) {
        Fmgen_opna.FM_OPNB_DataLoad(OPNB, opnbdata, adpcmadata);
    }

    /**
     * YM2151(OPM) ----------------------------------------------------
     */
    public static int OPM_Construct() {
        int t1_ = 0;
        return last(t1_ = Libc.calloc(1, OPM.SIZEOF), Fmgen_opm.FM_OPM_OPM_new(t1_));
    }

    public static void OPM_Destruct(int OPM) {
        if (OPM != 0) {
            if (OPM != 0) Fmgen_opm_h.FM_OPM_dOPM(OPM);
            Libc.free(OPM);
        }
    }

    public static int OPM_Init(int OPM, int c, int r, int ip) {
        return Fmgen_opm.FM_OPM_Init(OPM, c, r, ip);
    }

    public static int OPM_SetRate(int OPM, int c, int r, int b) {
        return Fmgen_opm.FM_OPM_SetRate(OPM, c, r, b);
    }

    public static void OPM_Reset(int OPM) {
        Fmgen_opm.FM_OPM_Reset(OPM);
    }

    public static int OPM_Count(int OPM, int us) {
        return Fmgen_fmtimer.FM_Timer_Count(OPM, us);
    }

    public static int OPM_GetNextEvent(int OPM) {
        return Fmgen_fmtimer.FM_Timer_GetNextEvent(OPM);
    }

    public static void OPM_SetReg(int OPM, int addr, int data) {
        Fmgen_opm.FM_OPM_SetReg(OPM, addr, data);
    }

    public static int OPM_ReadStatus(int OPM) {
        return Fmgen_opm_h.FM_OPM_ReadStatus(OPM);
    }

    public static void OPM_Mix(int OPM, int buffer, int nsamples) {
        Fmgen_opm.FM_OPM_Mix(OPM, buffer, nsamples);
    }

    public static void OPM_SetVolume(int OPM, int db) {
        Fmgen_opm.FM_OPM_SetVolume(OPM, db);
    }

    public static void OPM_SetChannelMask(int OPM, int mask) {
        Fmgen_opm.FM_OPM_SetChannelMask(OPM, mask);
    }

    public static void OPM_DataSave(int OPM, int opmdata) {
        Fmgen_opm.FM_OPM_DataSave(OPM, opmdata);
    }

    public static void OPM_DataLoad(int OPM, int opmdata) {
        Fmgen_opm.FM_OPM_DataLoad(OPM, opmdata);
    }
}

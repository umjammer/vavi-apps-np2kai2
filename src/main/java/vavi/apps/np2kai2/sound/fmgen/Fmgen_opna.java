// ported from np2kai: sound/fmgen/fmgen_opna.cpp

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.ADPCMA;
import vavi.apps.np2kai2.struct.Anon_Fmgen_opna;
import vavi.apps.np2kai2.struct.Channel4;
import vavi.apps.np2kai2.struct.Channel4Data;
import vavi.apps.np2kai2.struct.OPN;
import vavi.apps.np2kai2.struct.OPNABase;
import vavi.apps.np2kai2.struct.OPNABaseData;
import vavi.apps.np2kai2.struct.OPNAData;
import vavi.apps.np2kai2.struct.OPNA_2;
import vavi.apps.np2kai2.struct.OPNB;
import vavi.apps.np2kai2.struct.OPNBData;
import vavi.apps.np2kai2.struct.OPNBase;
import vavi.apps.np2kai2.struct.OPNBaseData;
import vavi.apps.np2kai2.struct.OPNData;
import vavi.apps.np2kai2.struct.Operator;
import vavi.apps.np2kai2.struct.Rhythm;
import vavi.apps.np2kai2.struct.Timer;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_opna.cpp
 */
@SuppressWarnings("unused")
public final class Fmgen_opna {

    private Fmgen_opna() {}

    public static final int FM_OPNBase_lfotable = alloc(32, 4);
    public static final int FM_OPNABase_amtable = alloc(1024, 4);
    public static final int FM_OPNABase_pmtable = alloc(1024, 4);
    public static final int FM_OPNABase_tltable = alloc(640, 4);
    public static int FM_OPNABase_tablehasmade = 0;
    /**
     * YM2610
     */
    public static final int FM_OPNB_jedi_table = alloc(3136, 4);
    public static final int vt_Timer = alloc(12, 4);
    public static final int vt_OPNBase = alloc(16, 4);
    public static final int SetParameter_slottable = alloc(16, 4);
    public static final int SetParameter_sltable = alloc(16, 4);
    public static final int SetPrescaler_table = alloc(6, 4);
    public static final int SetPrescaler_table2 = alloc(8, 4);
    public static final int vt_OPN = alloc(24, 4);
    public static final int vt_OPNABase = alloc(20, 4);
    public static final int DecodeADPCMBSample_table1 = alloc(64, 4);
    public static final int DecodeADPCMBSample_table2 = alloc(64, 4);
    public static final int vt_OPNA_2 = alloc(24, 4);
    public static final int LoadRhythmSample_rhythmname = alloc(24, 4);
    public static final int vt_OPNB = alloc(24, 4);
    public static final int InitADPCMATable_table2 = alloc(16, 4);
    public static final int ADPCMAMix_decode_tableA1 = alloc(64, 4);

    public static final int fp_FM_OPNABase_Reset = fn((Fn.V_I) Fmgen_opna::FM_OPNABase_Reset);
    public static final int fp_FM_OPNABase_ResetStatus = fn((Fn.V_II) Fmgen_opna::FM_OPNABase_ResetStatus);
    public static final int fp_FM_OPNABase_SetStatus = fn((Fn.V_II) Fmgen_opna::FM_OPNABase_SetStatus);
    public static final int fp_FM_OPNA_Reset = fn((Fn.V_I) Fmgen_opna::FM_OPNA_Reset);
    public static final int fp_FM_OPNA_dOPNA = fn((Fn.V_I) Fmgen_opna::FM_OPNA_dOPNA);
    public static final int fp_FM_OPNB_Reset = fn((Fn.V_I) Fmgen_opna::FM_OPNB_Reset);
    public static final int fp_FM_OPNB_dOPNB = fn((Fn.V_I) Fmgen_opna::FM_OPNB_dOPNB);
    public static final int fp_FM_OPNBase_Reset = fn((Fn.V_I) Fmgen_opna::FM_OPNBase_Reset);
    public static final int fp_FM_OPNBase_TimerA = fn((Fn.V_I) Fmgen_opna::FM_OPNBase_TimerA);
    public static final int fp_FM_OPN_Reset = fn((Fn.V_I) Fmgen_opna::FM_OPN_Reset);
    public static final int fp_FM_OPN_ResetStatus = fn((Fn.V_II) Fmgen_opna::FM_OPN_ResetStatus);
    public static final int fp_FM_OPN_SetStatus = fn((Fn.V_II) Fmgen_opna::FM_OPN_SetStatus);

    static final int s_0 = cstr("BD");
    static final int s_1 = cstr("SD");
    static final int s_2 = cstr("TOP");
    static final int s_3 = cstr("HH");
    static final int s_4 = cstr("TOM");
    static final int s_5 = cstr("RIM");
    static final int s_6 = cstr("2608_");
    static final int s_7 = cstr(".WAV");
    static final int s_8 = cstr("2608_RYM.WAV");
    static final int s_9 = cstr("data");

    /** initial values of the static data */
    public static void init_() {
        init32(FM_OPNABase_amtable, -1);
        init32(vt_Timer, 0, 0, Fmgen_fmtimer_h.fp_FM_Timer_TimerA);
        init32(vt_OPNBase, 0, 0, fp_FM_OPNBase_TimerA, fp_FM_OPNBase_Reset);
        init32(SetParameter_slottable, 0, 2, 1, 3);
        init8(SetParameter_sltable, 0, 4, 8, 12, 16, 20, 24, 28, 32, 36, 40, 44, 48, 52, 56, 124);
        init8(SetPrescaler_table, 6, 4);
        init8(SetPrescaler_table + 2, 3, 2);
        init8(SetPrescaler_table + 4, 2, 1);
        init8(SetPrescaler_table2, 108, 77, 71, 67, 62, 44, 8, 5);
        init32(vt_OPN, fp_FM_OPN_SetStatus, fp_FM_OPN_ResetStatus, fp_FM_OPNBase_TimerA, fp_FM_OPN_Reset, Fmgen_opna_h.fp_FM_OPN_dOPN, Fmgen_opna_h.fp_FM_OPN_Intr);
        init32(vt_OPNABase, fp_FM_OPNABase_SetStatus, fp_FM_OPNABase_ResetStatus, fp_FM_OPNBase_TimerA, fp_FM_OPNABase_Reset, Fmgen_opna_h.fp_FM_OPNABase_Intr);
        init32(DecodeADPCMBSample_table1, 1, 3, 5, 7, 9, 11, 13, 15, -1, -3, -5, -7, -9, -11, -13, -15);
        init32(DecodeADPCMBSample_table2, 57, 57, 57, 57, 77, 102, 128, 153, 57, 57, 57, 57, 77, 102, 128, 153);
        init32(vt_OPNA_2, fp_FM_OPNABase_SetStatus, fp_FM_OPNABase_ResetStatus, fp_FM_OPNBase_TimerA, fp_FM_OPNA_Reset, Fmgen_opna_h.fp_FM_OPNABase_Intr, fp_FM_OPNA_dOPNA);
        init32(LoadRhythmSample_rhythmname, s_0, s_1, s_2, s_3, s_4, s_5);
        init32(vt_OPNB, fp_FM_OPNABase_SetStatus, fp_FM_OPNABase_ResetStatus, fp_FM_OPNBase_TimerA, fp_FM_OPNB_Reset, Fmgen_opna_h.fp_FM_OPNABase_Intr, fp_FM_OPNB_dOPNB);
        init8(InitADPCMATable_table2, 1, 3, 5, 7, 9, 11, 13, 15, -1, -3, -5, -7, -9, -11, -13, -15);
        init32(ADPCMAMix_decode_tableA1, -1 * 16, -1 * 16, -1 * 16, -1 * 16, 2 * 16, 5 * 16, 7 * 16, 9 * 16, -1 * 16, -1 * 16, -1 * 16, -1 * 16, 2 * 16, 5 * 16, 7 * 16, 9 * 16);
    }

    public static void FM_OPNBase_OPNBase(int this_) {
        Fmgen_fmtimer_h.FM_Timer_Timer(this_);
        st32(this_, vt_OPNBase);
        Fmgen_fmgen.FM_Chip_Chip(this_ + OPNBase.chip);
        Fmgen_psg.PSG_PSG(this_ + OPNBase.psg);
        st8(this_ + OPNBase.prescale, 0);
    }

    public static int FM_OPNBase_OPNBase_new(int this_) {
        FM_OPNBase_OPNBase(this_);
        return this_;
    }

    /**
     * パラメータセット
     */
    public static void FM_OPNBase_SetParameter(int this_, int ch, int addr, int data) {
        if ((addr & 3) < 3) {
            int slot = ld32(SetParameter_slottable + (addr >>> 2 & 3) * 4);
            int op = ch + Channel4.op + slot * Operator.SIZEOF;
            switch (addr >>> 4 & 15) {
            case 3:
                Fmgen_fmgeninl_h.FM_Operator_SetDT(op, data >>> 4 & 0x07);
                Fmgen_fmgeninl_h.FM_Operator_SetMULTI(op, data & 0x0f);
                break;
            case 4:
                Fmgen_fmgeninl_h.FM_Operator_SetTL(op, data & 0x7f, (ldu8(this_ + Timer.regtc) & 0x80) != 0 && ld32(this_ + OPNBase.csmch) == ch ? 1 : 0);
                break;
            case 5:
                Fmgen_fmgeninl_h.FM_Operator_SetKS(op, data >>> 6 & 3);
                Fmgen_fmgeninl_h.FM_Operator_SetAR(op, (data & 0x1f) * 2);
                break;
            case 6:
                Fmgen_fmgeninl_h.FM_Operator_SetDR(op, (data & 0x1f) * 2);
                Fmgen_fmgeninl_h.FM_Operator_SetAMON(op, (data & 0x80) != 0 ? 1 : 0);
                break;
            case 7:
                Fmgen_fmgeninl_h.FM_Operator_SetSR(op, (data & 0x1f) * 2);
                break;
            case 8:
                Fmgen_fmgeninl_h.FM_Operator_SetSL(op, ldu8(SetParameter_sltable + (data >>> 4 & 15)));
                Fmgen_fmgeninl_h.FM_Operator_SetRR(op, (data & 0x0f) * 4 + 2);
                break;
            case 9:
                Fmgen_fmgeninl_h.FM_Operator_SetSSGEC(op, data & 0x0f);
                break;
            }
        }
    }

    /**
     * リセット
     */
    public static void FM_OPNBase_Reset(int this_) {
        st32(this_ + OPNBase.status, 0);
        FM_OPNBase_SetPrescaler(this_, 0);
        Fmgen_fmtimer_h.FM_Timer_Reset(this_);
        Fmgen_psg.PSG_Reset(this_ + OPNBase.psg);
    }

    /**
     * プリスケーラ設定
     */
    public static void FM_OPNBase_SetPrescaler(int this_, int p) {
        // 512
        if (ldu8(this_ + OPNBase.prescale) != p) {
            st8(this_ + OPNBase.prescale, p & 0xff);
            int fmclock = Integer.divideUnsigned(Integer.divideUnsigned(ld32(this_ + OPNBase.clock), lds8(SetPrescaler_table + p * 2)), 12);
            st32(this_ + OPNBase.rate, ld32(this_ + OPNBase.psgrate));
            // 合成周波数と出力周波数の比
            int ratio = Integer.divideUnsigned((fmclock << 7) + Integer.divideUnsigned(ld32(this_ + OPNBase.rate), 2), ld32(this_ + OPNBase.rate));
            Fmgen_fmtimer.FM_Timer_SetTimerBase(this_, fmclock);
            // MakeTimeTable(ratio);
            Fmgen_fmgen.FM_Chip_SetRatio(this_ + OPNBase.chip, ratio);
            Fmgen_psg.PSG_SetClock(this_ + OPNBase.psg, Integer.divideUnsigned(ld32(this_ + OPNBase.clock), lds8(SetPrescaler_table + p * 2 + 1)), ld32(this_ + OPNBase.psgrate));
            for (int i = 0; i < 8; i++) {
                st32(FM_OPNBase_lfotable + i * 4, Integer.divideUnsigned(ratio << 2 + 14 - 7, ldu8(SetPrescaler_table2 + i)));
            }
        }
    }

    /**
     * 初期化
     */
    public static int FM_OPNBase_Init(int this_, int c, int r) {
        st32(this_ + OPNBase.clock, c);
        st32(this_ + OPNBase.psgrate, r);
        return 1;
    }

    /**
     * 音量設定
     */
    public static void FM_OPNBase_SetVolumeFM(int this_, int db) {
        db = Fmgen_misc_h.Min(db, 20);
        if (db > -192) {
            st32(this_ + OPNBase.fmvolume, (int) (16384.0 * Libc.pow(10.0, (double) db / 40.0)));
        } else {
            st32(this_ + OPNBase.fmvolume, 0);
        }
    }

    /**
     * タイマー時間処理
     */
    public static void FM_OPNBase_TimerA(int this_) {
        if ((ldu8(this_ + Timer.regtc) & 0x80) != 0) {
            Fmgen_fmgen.FM_Channel4_KeyControl(ld32(this_ + OPNBase.csmch), 0x00);
            Fmgen_fmgen.FM_Channel4_KeyControl(ld32(this_ + OPNBase.csmch), 0x0f);
        }
    }

    public static void FM_OPNBase_DataSave(int this_, int data) {
        Fmgen_fmtimer.FM_Timer_DataSave(this_, data + OPNBaseData.timer);
        st32(data + OPNBaseData.fmvolume, ld32(this_ + OPNBase.fmvolume));
        st32(data + OPNBaseData.clock, ld32(this_ + OPNBase.clock));
        st32(data + OPNBaseData.rate, ld32(this_ + OPNBase.rate));
        st32(data + OPNBaseData.psgrate, ld32(this_ + OPNBase.psgrate));
        st32(data + OPNBaseData.status, ld32(this_ + OPNBase.status));
        st8(data + OPNBaseData.prescale, ldu8(this_ + OPNBase.prescale));
        Fmgen_fmgen.FM_Chip_DataSave(this_ + OPNBase.chip, data + OPNBaseData.chip);
        Fmgen_psg.PSG_DataSave(this_ + OPNBase.psg, data + OPNBaseData.psg);
    }

    public static void FM_OPNBase_DataLoad(int this_, int data) {
        Fmgen_fmtimer.FM_Timer_DataLoad(this_, data + OPNBaseData.timer);
        st32(this_ + OPNBase.fmvolume, ld32(data + OPNBaseData.fmvolume));
        st32(this_ + OPNBase.clock, ld32(data + OPNBaseData.clock));
        st32(this_ + OPNBase.rate, ld32(data + OPNBaseData.rate));
        st32(this_ + OPNBase.psgrate, ld32(data + OPNBaseData.psgrate));
        st32(this_ + OPNBase.status, ld32(data + OPNBaseData.status));
        st8(this_ + OPNBase.prescale, ldu8(data + OPNBaseData.prescale));
        Fmgen_fmgen.FM_Chip_DataLoad(this_ + OPNBase.chip, data + OPNBaseData.chip);
        Fmgen_psg.PSG_DataLoad(this_ + OPNBase.psg, data + OPNBaseData.psg);
    }

    public static void FM_OPN_OPN(int this_) {
        FM_OPNBase_OPNBase(this_);
        st32(this_, vt_OPN);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPN.ch);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPN.ch + 1 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPN.ch + 2 * Channel4.SIZEOF);
        FM_OPNBase_SetVolumeFM(this_, 0);
        Fmgen_opna_h.FM_OPNBase_SetVolumePSG(this_, 0);
        st32(this_ + OPNBase.csmch, this_ + OPN.ch + 2 * Channel4.SIZEOF);
        for (int i = 0; i < 3; i++) {
            Fmgen_fmgeninl_h.FM_Channel4_SetChip(this_ + OPN.ch + i * Channel4.SIZEOF, this_ + OPNBase.chip);
            Fmgen_fmgeninl_h.FM_Channel4_SetType(this_ + OPN.ch + i * Channel4.SIZEOF, Fmgen_fmgen_h.typeN);
        }
    }

    public static int FM_OPN_OPN_new(int this_) {
        FM_OPN_OPN(this_);
        return this_;
    }

    /**
     * 初期化
     */
    public static int FM_OPN_Init(int this_, int c, int r, int ip, int arg3) {
        if (FM_OPN_SetRate(this_, c, r, ip) == 0) {
            return 0;
        }
        Fn.V_I(ld32(ld32(this_) + 12)).call(this_);
        FM_OPNBase_SetVolumeFM(this_, 0);
        Fmgen_opna_h.FM_OPNBase_SetVolumePSG(this_, 0);
        FM_OPN_SetChannelMask(this_, 0);
        return 1;
    }

    /**
     * サンプリングレート変更
     */
    public static int FM_OPN_SetRate(int this_, int c, int r, int arg2) {
        FM_OPNBase_Init(this_, c, r);
        Fmgen_opna_h.FM_OPNBase_RebuildTimeTable(this_);
        return 1;
    }

    /**
     * リセット
     */
    public static void FM_OPN_Reset(int this_) {
        int i = 0;
        for (i = 0x20; i < 0x28; i++) {
            FM_OPN_SetReg(this_, i, 0);
        }
        for (i = 0x30; i < 0xc0; i++) {
            FM_OPN_SetReg(this_, i, 0);
        }
        FM_OPNBase_Reset(this_);
        Fmgen_fmgen.FM_Channel4_Reset(this_ + OPN.ch);
        Fmgen_fmgen.FM_Channel4_Reset(this_ + OPN.ch + 1 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Reset(this_ + OPN.ch + 2 * Channel4.SIZEOF);
    }

    /**
     * レジスタ読み込み
     */
    public static int FM_OPN_GetReg(int this_, int addr) {
        if (Integer.compareUnsigned(addr, 0x10) < 0) {
            return Fmgen_psg_h.PSG_GetReg(this_ + OPNBase.psg, addr);
        } else {
            return 0;
        }
    }

    /**
     * レジスタアレイにデータを設定
     */
    public static void FM_OPN_SetReg(int this_, int addr, int data) {
        // LOG2("reg[%.2x] <- %.2x\n", addr, data);
        if (Integer.compareUnsigned(addr, 0x100) >= 0) {
            return;
        }
        int c = addr & 3;
        switch (addr) {
        case 0:
        case 1:
        case 2:
        case 3:
        case 4:
        case 5:
        case 6:
        case 7:
        case 8:
        case 9:
        case 10:
        case 11:
        case 12:
        case 13:
        case 14:
        case 15:
            Fmgen_psg.PSG_SetReg(this_ + OPNBase.psg, addr, data & 0xff);
            break;
        case 0x24:
        case 0x25:
            Fmgen_fmtimer.FM_Timer_SetTimerA(this_, addr, data);
            break;
        case 0x26:
            Fmgen_fmtimer.FM_Timer_SetTimerB(this_, data);
            break;
        case 0x27:
            Fmgen_fmtimer.FM_Timer_SetTimerControl(this_, data);
            break;
        case 0x28:
            if ((data & 3) < 3) {
                Fmgen_fmgen.FM_Channel4_KeyControl(this_ + OPN.ch + (data & 3) * Channel4.SIZEOF, data >>> 4);
            }
            break;
        case 0x2d:
        case 0x2e:
        case 0x2f:
            FM_OPNBase_SetPrescaler(this_, addr - 0x2d);
            break;
            // F-Number
        case 0xa0:
        case 0xa1:
        case 0xa2:
            st32(this_ + OPN.fnum + c * 4, data + ldu8(this_ + OPN.fnum2 + c) * 0x100);
            break;
        case 0xa4:
        case 0xa5:
        case 0xa6:
            st8(this_ + OPN.fnum2 + c, data & 0xff);
            break;
        case 0xa8:
        case 0xa9:
        case 0xaa:
            st32(this_ + OPN.fnum3 + c * 4, data + ldu8(this_ + OPN.fnum2 + (c + 3)) * 0x100);
            break;
        case 0xac:
        case 0xad:
        case 0xae:
            st8(this_ + OPN.fnum2 + (c + 3), data & 0xff);
            break;
        case 0xb0:
        case 0xb1:
        case 0xb2:
            Fmgen_fmgeninl_h.FM_Channel4_SetFB(this_ + OPN.ch + c * Channel4.SIZEOF, data >>> 3 & 7);
            Fmgen_fmgen.FM_Channel4_SetAlgorithm(this_ + OPN.ch + c * Channel4.SIZEOF, data & 7);
            break;
        default:
            if (c < 3) {
                if ((addr & 0xf0) == 0x60) {
                    data &= 0x1f;
                }
                FM_OPNBase_SetParameter(this_, this_ + OPN.ch + c * Channel4.SIZEOF, addr, data);
            }
            break;
        }
    }

    /**
     * ステータスフラグ設定
     */
    public static void FM_OPN_SetStatus(int this_, int bits) {
        if ((ld32(this_ + OPNBase.status) & bits) == 0) {
            st32(this_ + OPNBase.status, ld32(this_ + OPNBase.status) | bits);
            Fn.V_II(ld32(ld32(this_) + 20)).call(this_, 1);
        }
    }

    public static void FM_OPN_ResetStatus(int this_, int bit) {
        st32(this_ + OPNBase.status, ld32(this_ + OPNBase.status) & ~bit);
        if (ld32(this_ + OPNBase.status) == 0) {
            Fn.V_II(ld32(ld32(this_) + 20)).call(this_, 0);
        }
    }

    /**
     * マスク設定
     */
    public static void FM_OPN_SetChannelMask(int this_, int mask) {
        for (int i = 0; i < 3; i++) {
            Fmgen_fmgeninl_h.FM_Channel4_Mute(this_ + OPN.ch + i * Channel4.SIZEOF, (mask & 1 << i) != 0 ? 1 : 0);
        }
        Fmgen_psg.PSG_SetChannelMask(this_ + OPNBase.psg, mask >>> 6);
    }

    public static void FM_OPN_DataSave(int this_, int data) {
        FM_OPNBase_DataSave(this_, data + OPNData.opnbase);
        Libc.memcpy(data + OPNData.fnum, this_ + OPN.fnum, 4 * 3);
        Libc.memcpy(data + OPNData.fnum3, this_ + OPN.fnum3, 4 * 3);
        Libc.memcpy(data + OPNData.fnum2, this_ + OPN.fnum2, 6);
        for (int i = 0; i < 3; i++) {
            Fmgen_fmgen.FM_Channel4_DataSave(this_ + OPN.ch + i * Channel4.SIZEOF, data + OPNData.ch + i * Channel4Data.SIZEOF);
        }
    }

    public static void FM_OPN_DataLoad(int this_, int data) {
        FM_OPNBase_DataLoad(this_, data + OPNData.opnbase);
        Libc.memcpy(this_ + OPN.fnum, data + OPNData.fnum, 4 * 3);
        Libc.memcpy(this_ + OPN.fnum3, data + OPNData.fnum3, 4 * 3);
        Libc.memcpy(this_ + OPN.fnum2, data + OPNData.fnum2, 6);
        for (int i = 0; i < 3; i++) {
            Fmgen_fmgen.FM_Channel4_DataLoad(this_ + OPN.ch + i * Channel4.SIZEOF, data + OPNData.ch + i * Channel4Data.SIZEOF);
        }
        st32(this_ + OPNBase.csmch, this_ + OPN.ch + 2 * Channel4.SIZEOF);
        for (int i = 0; i < 3; i++) {
            Fmgen_fmgeninl_h.FM_Channel4_SetChip(this_ + OPN.ch + i * Channel4.SIZEOF, this_ + OPNBase.chip);
            Fmgen_fmgeninl_h.FM_Channel4_SetType(this_ + OPN.ch + i * Channel4.SIZEOF, Fmgen_fmgen_h.typeN);
        }
    }

    /**
     * 合成(2ch)
     */
    public static void FM_OPN_Mix(int this_, int buffer, int nsamples) {
        Fmgen_psg.PSG_Mix(this_ + OPNBase.psg, buffer, nsamples);
        // Set F-Number
        Fmgen_fmgen.FM_Channel4_SetFNum(this_ + OPN.ch, ld32(this_ + OPN.fnum));
        Fmgen_fmgen.FM_Channel4_SetFNum(this_ + OPN.ch + 1 * Channel4.SIZEOF, ld32(this_ + OPN.fnum + 4));
        if ((ldu8(this_ + Timer.regtc) & 0xc0) == 0) {
            Fmgen_fmgen.FM_Channel4_SetFNum(this_ + OPN.ch + 2 * Channel4.SIZEOF, ld32(this_ + OPN.fnum + 8));
        } else {
            // 効果音
            Fmgen_fmgen.FM_Operator_SetFNum(this_ + OPN.ch + 2 * Channel4.SIZEOF + Channel4.op, ld32(this_ + OPN.fnum3 + 4));
            Fmgen_fmgen.FM_Operator_SetFNum(this_ + OPN.ch + 2 * Channel4.SIZEOF + Channel4.op + 1 * Operator.SIZEOF, ld32(this_ + OPN.fnum3 + 8));
            Fmgen_fmgen.FM_Operator_SetFNum(this_ + OPN.ch + 2 * Channel4.SIZEOF + Channel4.op + 2 * Operator.SIZEOF, ld32(this_ + OPN.fnum3));
            Fmgen_fmgen.FM_Operator_SetFNum(this_ + OPN.ch + 2 * Channel4.SIZEOF + Channel4.op + 3 * Operator.SIZEOF, ld32(this_ + OPN.fnum + 8));
        }
        int actch = (Fmgen_fmgen.FM_Channel4_Prepare(this_ + OPN.ch + 2 * Channel4.SIZEOF) << 2 | Fmgen_fmgen.FM_Channel4_Prepare(this_ + OPN.ch + 1 * Channel4.SIZEOF)) << 2 | Fmgen_fmgen.FM_Channel4_Prepare(this_ + OPN.ch);
        if ((actch & 0x15) != 0) {
            int limit = buffer + nsamples * 2 * 4;
            for (int dest = buffer; dest < limit; dest += 8) {
                int s = 0;
                if ((actch & 0x01) != 0) {
                    s = Fmgen_fmgen.FM_Channel4_Calc(this_ + OPN.ch);
                }
                if ((actch & 0x04) != 0) {
                    s += Fmgen_fmgen.FM_Channel4_Calc(this_ + OPN.ch + 1 * Channel4.SIZEOF);
                }
                if ((actch & 0x10) != 0) {
                    s += Fmgen_fmgen.FM_Channel4_Calc(this_ + OPN.ch + 2 * Channel4.SIZEOF);
                }
                s = Fmgen_misc_h.Limit(s, 0x7fff, -0x8000) * ld32(this_ + OPNBase.fmvolume) >> 14;
                Fmgen_fmgeninl_h.FM_StoreSample(dest, s);
                Fmgen_fmgeninl_h.FM_StoreSample(dest + 4, s);
            }
        }
    }

    public static void FM_OPNABase_OPNABase(int this_) {
        FM_OPNBase_OPNBase(this_);
        st32(this_, vt_OPNABase);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNABase.ch);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNABase.ch + 1 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNABase.ch + 2 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNABase.ch + 3 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNABase.ch + 4 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNABase.ch + 5 * Channel4.SIZEOF);
        st32(this_ + OPNABase.adpcmbuf, 0);
        st32(this_ + OPNABase.memaddr, 0);
        st32(this_ + OPNABase.startaddr, 0);
        st32(this_ + OPNABase.deltan, 256);
        st32(this_ + OPNABase.adpcmvol, 0);
        st8(this_ + OPNABase.control2, 0);
        st8(this_ + OPNABase.cpustream, 0);
        st32(this_ + OPNABase.cpufiford, 0);
        st32(this_ + OPNABase.cpufifowr, 0);
        st32(this_ + OPNABase.cpufifocount, 0);
        st8(this_ + OPNABase.cpufifocur, 0);
        st8(this_ + OPNABase.cpufifolow, 0);
        FM_OPNABase_MakeTable2(this_);
        FM_OPNABase_BuildLFOTable();
        for (int i = 0; i < 6; i++) {
            Fmgen_fmgeninl_h.FM_Channel4_SetChip(this_ + OPNABase.ch + i * Channel4.SIZEOF, this_ + OPNBase.chip);
            Fmgen_fmgeninl_h.FM_Channel4_SetType(this_ + OPNABase.ch + i * Channel4.SIZEOF, Fmgen_fmgen_h.typeN);
        }
    }

    public static int FM_OPNABase_OPNABase_new(int this_) {
        FM_OPNABase_OPNABase(this_);
        return this_;
    }

    public static void FM_OPNABase_dOPNABase(int this_) {
        Fmgen_opna_h.FM_OPNBase_dOPNBase(this_);
    }

    /**
     * 初期化
     */
    public static int FM_OPNABase_Init(int this_, int c, int r, int arg2) {
        Fmgen_opna_h.FM_OPNBase_RebuildTimeTable(this_);
        Fn.V_I(ld32(ld32(this_) + 12)).call(this_);
        FM_OPNBase_SetVolumeFM(this_, 0);
        Fmgen_opna_h.FM_OPNBase_SetVolumePSG(this_, 0);
        FM_OPNABase_SetChannelMask(this_, 0);
        return 1;
    }

    /**
     * テーブル作成
     */
    public static void FM_OPNABase_MakeTable2(int this_) {
        if (FM_OPNABase_tablehasmade == 0) {
            for (int i = -((1 << 7) / 4); i < 1 << 7; i++) {
                st32(FM_OPNABase_tltable + (i + (1 << 7) / 4) * 4, (int) (long) (65536.0 * Libc.pow(2.0, (double) i * -16.0 / (double) (1 << 7))) - 1);
            }
            FM_OPNABase_tablehasmade = 1;
        }
    }

    /**
     * リセット
     */
    public static void FM_OPNABase_Reset(int this_) {
        int i = 0;
        FM_OPNBase_Reset(this_);
        for (i = 0x20; i < 0x28; i++) {
            FM_OPNABase_SetReg(this_, i, 0);
        }
        for (i = 0x30; i < 0xc0; i++) {
            FM_OPNABase_SetReg(this_, i, 0);
        }
        for (i = 0x130; i < 0x1c0; i++) {
            FM_OPNABase_SetReg(this_, i, 0);
        }
        for (i = 0x100; i < 0x110; i++) {
            FM_OPNABase_SetReg(this_, i, 0);
        }
        for (i = 0x10; i < 0x20; i++) {
            FM_OPNABase_SetReg(this_, i, 0);
        }
        for (i = 0; i < 6; i++) {
            st8(this_ + OPNABase.pan + i, 3);
            Fmgen_fmgen.FM_Channel4_Reset(this_ + OPNABase.ch + i * Channel4.SIZEOF);
        }
        st32(this_ + OPNABase.stmask, ~0x1c);
        st32(this_ + OPNABase.statusnext, 0);
        st32(this_ + OPNABase.memaddr, 0);
        st32(this_ + OPNABase.adpcmd, 127);
        st32(this_ + OPNABase.adpcmx, 0);
        st32(this_ + OPNABase.lfocount, 0);
        st8(this_ + OPNABase.adpcmplay, 0);
        st8(this_ + OPNABase.cpustream, 0);
        FM_OPNABase_ResetCPUADPCM(this_);
        st32(this_ + OPNABase.adplc, 0);
        st32(this_ + OPNABase.adpld, 0x100);
        st32(this_ + OPNBase.status, 0);
        FM_OPNABase_UpdateStatus(this_);
    }

    /**
     * サンプリングレート変更
     */
    public static int FM_OPNABase_SetRate(int this_, int c, int r, int arg2) {
        c = Integer.divideUnsigned(c, 2);
        // 従来版との互換性を重視したけりゃコメントアウトしよう
        FM_OPNBase_Init(this_, c, r);
        st32(this_ + OPNABase.adplbase, (int) (8192.0 * ((double) (ld32(this_ + OPNBase.clock) & 0xffffffffL) / 72.0) / (double) (r & 0xffffffffL)));
        st32(this_ + OPNABase.adpld, ld32(this_ + OPNABase.deltan) * ld32(this_ + OPNABase.adplbase) >>> 16);
        Fmgen_opna_h.FM_OPNBase_RebuildTimeTable(this_);
        st32(this_ + OPNABase.lfodcount, (ldu8(this_ + OPNABase.reg22) & 0x08) != 0 ? ld32(FM_OPNBase_lfotable + (ldu8(this_ + OPNABase.reg22) & 7) * 4) : 0);
        return 1;
    }

    /**
     * チャンネルマスクの設定
     */
    public static void FM_OPNABase_SetChannelMask(int this_, int mask) {
        for (int i = 0; i < 6; i++) {
            Fmgen_fmgeninl_h.FM_Channel4_Mute(this_ + OPNABase.ch + i * Channel4.SIZEOF, (mask & 1 << i) != 0 ? 1 : 0);
        }
        Fmgen_psg.PSG_SetChannelMask(this_ + OPNBase.psg, mask >>> 6);
        st8(this_ + OPNABase.adpcmmask_, (mask & 1 << 9) != 0 ? 1 : 0);
        st32(this_ + OPNABase.rhythmmask_, mask >>> 10 & (1 << 6) - 1);
    }

    public static void FM_OPNABase_DataSave(int this_, int data) {
        FM_OPNBase_DataSave(this_, data + OPNABaseData.opnbase);
        Libc.memcpy(data + OPNABaseData.pan, this_ + OPNABase.pan, 6);
        Libc.memcpy(data + OPNABaseData.fnum2, this_ + OPNABase.fnum2, 9);
        st8(data + OPNABaseData.reg22, ldu8(this_ + OPNABase.reg22));
        st32(data + OPNABaseData.reg29, ld32(this_ + OPNABase.reg29));
        st32(data + OPNABaseData.stmask, ld32(this_ + OPNABase.stmask));
        st32(data + OPNABaseData.statusnext, ld32(this_ + OPNABase.statusnext));
        st32(data + OPNABaseData.lfocount, ld32(this_ + OPNABase.lfocount));
        st32(data + OPNABaseData.lfodcount, ld32(this_ + OPNABase.lfodcount));
        Libc.memcpy(data + OPNABaseData.fnum, this_ + OPNABase.fnum, 4 * 6);
        Libc.memcpy(data + OPNABaseData.fnum3, this_ + OPNABase.fnum3, 4 * 3);
        st8(data + OPNABaseData.is_adpcmbuf, 0);
        if (ld32(this_ + OPNABase.adpcmbuf) != 0) {
            st8(data + OPNABaseData.is_adpcmbuf, 1);
            Libc.memcpy(data + OPNABaseData.adpcmbuf, ld32(this_ + OPNABase.adpcmbuf), 0x40000);
        }
        st32(data + OPNABaseData.adpcmmask, ld32(this_ + OPNABase.adpcmmask));
        st32(data + OPNABaseData.adpcmnotice, ld32(this_ + OPNABase.adpcmnotice));
        st32(data + OPNABaseData.startaddr, ld32(this_ + OPNABase.startaddr));
        st32(data + OPNABaseData.stopaddr, ld32(this_ + OPNABase.stopaddr));
        st32(data + OPNABaseData.memaddr, ld32(this_ + OPNABase.memaddr));
        st32(data + OPNABaseData.limitaddr, ld32(this_ + OPNABase.limitaddr));
        st32(data + OPNABaseData.adpcmlevel, ld32(this_ + OPNABase.adpcmlevel));
        st32(data + OPNABaseData.adpcmvolume, ld32(this_ + OPNABase.adpcmvolume));
        st32(data + OPNABaseData.adpcmvol, ld32(this_ + OPNABase.adpcmvol));
        st32(data + OPNABaseData.deltan, ld32(this_ + OPNABase.deltan));
        st32(data + OPNABaseData.adplc, ld32(this_ + OPNABase.adplc));
        st32(data + OPNABaseData.adpld, ld32(this_ + OPNABase.adpld));
        st32(data + OPNABaseData.adplbase, ld32(this_ + OPNABase.adplbase));
        st32(data + OPNABaseData.adpcmx, ld32(this_ + OPNABase.adpcmx));
        st32(data + OPNABaseData.adpcmd, ld32(this_ + OPNABase.adpcmd));
        st32(data + OPNABaseData.adpcmout, ld32(this_ + OPNABase.adpcmout));
        st32(data + OPNABaseData.apout0, ld32(this_ + OPNABase.apout0));
        st32(data + OPNABaseData.apout1, ld32(this_ + OPNABase.apout1));
        st32(data + OPNABaseData.adpcmreadbuf, ld32(this_ + OPNABase.adpcmreadbuf));
        st8(data + OPNABaseData.adpcmplay, ldu8(this_ + OPNABase.adpcmplay));
        st8(data + OPNABaseData.granuality, lds8(this_ + OPNABase.granuality));
        st8(data + OPNABaseData.control1, ldu8(this_ + OPNABase.control1));
        st8(data + OPNABaseData.control2, ldu8(this_ + OPNABase.control2));
        Libc.memcpy(data + OPNABaseData.adpcmreg, this_ + OPNABase.adpcmreg, 8);
        st32(data + OPNABaseData.rhythmmask_, ld32(this_ + OPNABase.rhythmmask_));
        for (int i = 0; i < 6; i++) {
            Fmgen_fmgen.FM_Channel4_DataSave(this_ + OPNABase.ch + i * Channel4.SIZEOF, data + OPNABaseData.ch + i * Channel4Data.SIZEOF);
        }
    }

    public static void FM_OPNABase_DataLoad(int this_, int data) {
        FM_OPNBase_DataLoad(this_, data + OPNABaseData.opnbase);
        Libc.memcpy(this_ + OPNABase.pan, data + OPNABaseData.pan, 6);
        Libc.memcpy(this_ + OPNABase.fnum2, data + OPNABaseData.fnum2, 9);
        st8(this_ + OPNABase.reg22, ldu8(data + OPNABaseData.reg22));
        st32(this_ + OPNABase.reg29, ld32(data + OPNABaseData.reg29));
        st32(this_ + OPNABase.stmask, ld32(data + OPNABaseData.stmask));
        st32(this_ + OPNABase.statusnext, ld32(data + OPNABaseData.statusnext));
        st32(this_ + OPNABase.lfocount, ld32(data + OPNABaseData.lfocount));
        st32(this_ + OPNABase.lfodcount, ld32(data + OPNABaseData.lfodcount));
        Libc.memcpy(this_ + OPNABase.fnum, data + OPNABaseData.fnum, 4 * 6);
        Libc.memcpy(this_ + OPNABase.fnum3, data + OPNABaseData.fnum3, 4 * 3);
        if (ldu8(data + OPNABaseData.is_adpcmbuf) != 0) {
            if (ld32(this_ + OPNABase.adpcmbuf) == 0) {
                st32(this_ + OPNABase.adpcmbuf, Libc.calloc(0x40000, 1));
            }
            Libc.memcpy(ld32(this_ + OPNABase.adpcmbuf), data + OPNABaseData.adpcmbuf, 0x40000);
        }
        st32(this_ + OPNABase.adpcmmask, ld32(data + OPNABaseData.adpcmmask));
        st32(this_ + OPNABase.adpcmnotice, ld32(data + OPNABaseData.adpcmnotice));
        st32(this_ + OPNABase.startaddr, ld32(data + OPNABaseData.startaddr));
        st32(this_ + OPNABase.stopaddr, ld32(data + OPNABaseData.stopaddr));
        st32(this_ + OPNABase.memaddr, ld32(data + OPNABaseData.memaddr));
        st32(this_ + OPNABase.limitaddr, ld32(data + OPNABaseData.limitaddr));
        st32(this_ + OPNABase.adpcmlevel, ld32(data + OPNABaseData.adpcmlevel));
        st32(this_ + OPNABase.adpcmvolume, ld32(data + OPNABaseData.adpcmvolume));
        st32(this_ + OPNABase.adpcmvol, ld32(data + OPNABaseData.adpcmvol));
        st32(this_ + OPNABase.deltan, ld32(data + OPNABaseData.deltan));
        st32(this_ + OPNABase.adplc, ld32(data + OPNABaseData.adplc));
        st32(this_ + OPNABase.adpld, ld32(data + OPNABaseData.adpld));
        st32(this_ + OPNABase.adplbase, ld32(data + OPNABaseData.adplbase));
        st32(this_ + OPNABase.adpcmx, ld32(data + OPNABaseData.adpcmx));
        st32(this_ + OPNABase.adpcmd, ld32(data + OPNABaseData.adpcmd));
        st32(this_ + OPNABase.adpcmout, ld32(data + OPNABaseData.adpcmout));
        st32(this_ + OPNABase.apout0, ld32(data + OPNABaseData.apout0));
        st32(this_ + OPNABase.apout1, ld32(data + OPNABaseData.apout1));
        st32(this_ + OPNABase.adpcmreadbuf, ld32(data + OPNABaseData.adpcmreadbuf));
        st8(this_ + OPNABase.adpcmplay, ldu8(data + OPNABaseData.adpcmplay));
        st8(this_ + OPNABase.granuality, lds8(data + OPNABaseData.granuality));
        st8(this_ + OPNABase.control1, ldu8(data + OPNABaseData.control1));
        st8(this_ + OPNABase.control2, ldu8(data + OPNABaseData.control2));
        Libc.memcpy(this_ + OPNABase.adpcmreg, data + OPNABaseData.adpcmreg, 8);
        st32(this_ + OPNABase.rhythmmask_, ld32(data + OPNABaseData.rhythmmask_));
        for (int i = 0; i < 6; i++) {
            Fmgen_fmgen.FM_Channel4_DataLoad(this_ + OPNABase.ch + i * Channel4.SIZEOF, data + OPNABaseData.ch + i * Channel4Data.SIZEOF);
            Fmgen_fmgeninl_h.FM_Channel4_SetChip(this_ + OPNABase.ch + i * Channel4.SIZEOF, this_ + OPNBase.chip);
        }
    }

    /**
     * レジスタアレイにデータを設定
     */
    public static void FM_OPNABase_SetReg(int this_, int addr, int data) {
        int c = addr & 3;
        int modified = 0;
        switch (addr) {
            // Timer -----------------------------------------------------------------
        case 0x24:
        case 0x25:
            Fmgen_fmtimer.FM_Timer_SetTimerA(this_, addr, data);
            break;
        case 0x26:
            Fmgen_fmtimer.FM_Timer_SetTimerB(this_, data);
            break;
        case 0x27:
            Fmgen_fmtimer.FM_Timer_SetTimerControl(this_, data);
            break;
            // Misc ------------------------------------------------------------------
        case 0x28:
            if ((data & 3) < 3) {
                c = (data & 3) + ((data & 4) != 0 ? 3 : 0);
                Fmgen_fmgen.FM_Channel4_KeyControl(this_ + OPNABase.ch + c * Channel4.SIZEOF, data >>> 4);
            }
            break;
            // Status Mask -----------------------------------------------------------
        case 0x29:
            st32(this_ + OPNABase.reg29, data);
            // UpdateStatus(); //?
            break;
            // Prescaler -------------------------------------------------------------
        case 0x2d:
        case 0x2e:
        case 0x2f:
            FM_OPNBase_SetPrescaler(this_, addr - 0x2d);
            break;
            // F-Number --------------------------------------------------------------
        case 0x1a0:
        case 0x1a1:
        case 0x1a2:
            c += 3;
        case 0xa0:
        case 0xa1:
        case 0xa2:
            st32(this_ + OPNABase.fnum + c * 4, data + ldu8(this_ + OPNABase.fnum2 + c) * 0x100);
            Fmgen_fmgen.FM_Channel4_SetFNum(this_ + OPNABase.ch + c * Channel4.SIZEOF, ld32(this_ + OPNABase.fnum + c * 4));
            break;
        case 0x1a4:
        case 0x1a5:
        case 0x1a6:
            c += 3;
        case 0xa4:
        case 0xa5:
        case 0xa6:
            st8(this_ + OPNABase.fnum2 + c, data & 0xff);
            break;
        case 0xa8:
        case 0xa9:
        case 0xaa:
            st32(this_ + OPNABase.fnum3 + c * 4, data + ldu8(this_ + OPNABase.fnum2 + (c + 6)) * 0x100);
            break;
        case 0xac:
        case 0xad:
        case 0xae:
            st8(this_ + OPNABase.fnum2 + (c + 6), data & 0xff);
            break;
            // Algorithm -------------------------------------------------------------
        case 0x1b0:
        case 0x1b1:
        case 0x1b2:
            c += 3;
        case 0xb0:
        case 0xb1:
        case 0xb2:
            Fmgen_fmgeninl_h.FM_Channel4_SetFB(this_ + OPNABase.ch + c * Channel4.SIZEOF, data >>> 3 & 7);
            Fmgen_fmgen.FM_Channel4_SetAlgorithm(this_ + OPNABase.ch + c * Channel4.SIZEOF, data & 7);
            break;
        case 0x1b4:
        case 0x1b5:
        case 0x1b6:
            c += 3;
        case 0xb4:
        case 0xb5:
        case 0xb6:
            st8(this_ + OPNABase.pan + c, data >>> 6 & 3);
            Fmgen_fmgeninl_h.FM_Channel4_SetMS(this_ + OPNABase.ch + c * Channel4.SIZEOF, data);
            break;
            // LFO -------------------------------------------------------------------
        case 0x22:
            modified = ldu8(this_ + OPNABase.reg22) ^ data;
            st8(this_ + OPNABase.reg22, data & 0xff);
            if ((modified & 0x8) != 0) {
                st32(this_ + OPNABase.lfocount, 0);
            }
            st32(this_ + OPNABase.lfodcount, (ldu8(this_ + OPNABase.reg22) & 8) != 0 ? ld32(FM_OPNBase_lfotable + (ldu8(this_ + OPNABase.reg22) & 7) * 4) : 0);
            break;
            // PSG -------------------------------------------------------------------
        case 0:
        case 1:
        case 2:
        case 3:
        case 4:
        case 5:
        case 6:
        case 7:
        case 8:
        case 9:
        case 10:
        case 11:
        case 12:
        case 13:
        case 14:
        case 15:
            Fmgen_psg.PSG_SetReg(this_ + OPNBase.psg, addr, data & 0xff);
            break;
            // 音色 ------------------------------------------------------------------
        default:
            if (c < 3) {
                if ((addr & 0x100) != 0) {
                    c += 3;
                }
                FM_OPNBase_SetParameter(this_, this_ + OPNABase.ch + c * Channel4.SIZEOF, addr, data);
            }
            break;
        }
    }

    /**
     * ADPCM B
     */
    public static void FM_OPNABase_SetADPCMBReg(int this_, int addr, int data) {
        switch (addr) {
        case 0x00:
            if ((data & 0x80) != 0 && ldu8(this_ + OPNABase.adpcmplay) == 0) {
                st8(this_ + OPNABase.adpcmplay, 1);
                st8(this_ + OPNABase.cpustream, (data & 0xe0) == 0x80 ? 1 : 0);
                if (ldu8(this_ + OPNABase.cpustream) == 0) {
                    st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.startaddr));
                } else {
                    FM_OPNABase_ResetCPUADPCM(this_);
                }
                st32(this_ + OPNABase.adpcmx, 0);
                st32(this_ + OPNABase.adpcmd, 127);
                st32(this_ + OPNABase.adpcmout, 0);
                st32(this_ + OPNABase.apout0, 0);
                st32(this_ + OPNABase.apout1, 0);
                st32(this_ + OPNABase.adplc, 0);
            }
            if ((data & 1) != 0) {
                st8(this_ + OPNABase.adpcmplay, 0);
                st8(this_ + OPNABase.cpustream, 0);
                FM_OPNABase_ResetCPUADPCM(this_);
            }
            st8(this_ + OPNABase.control1, data & 0xff);
            break;
        case 0x01:
            st8(this_ + OPNABase.control2, data & 0xff);
            st8(this_ + OPNABase.granuality, (ldu8(this_ + OPNABase.control2) & 2) != 0 ? 1 : 4);
            break;
        case 0x02:
        case 0x03:
            st8(this_ + OPNABase.adpcmreg + (addr - 0x02 + 0), data & 0xff);
            st32(this_ + OPNABase.startaddr, ldu8(this_ + OPNABase.adpcmreg + 1) * 256 + ldu8(this_ + OPNABase.adpcmreg) << 6);
            st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.startaddr));
            // LOG1("  startaddr %.6x", startaddr);
            break;
        case 0x04:
        case 0x05:
            st8(this_ + OPNABase.adpcmreg + (addr - 0x04 + 2), data & 0xff);
            st32(this_ + OPNABase.stopaddr, ldu8(this_ + OPNABase.adpcmreg + 3) * 256 + ldu8(this_ + OPNABase.adpcmreg + 2) + 1 << 6);
            // LOG1("  stopaddr %.6x", stopaddr);
            break;
        case 0x08:
            if ((ldu8(this_ + OPNABase.control1) & 0x60) == 0x60) {
                // LOG2("  Wr [0x%.5x] = %.2x", memaddr, data);
                FM_OPNABase_WriteRAM(this_, data);
            } else if ((ldu8(this_ + OPNABase.control1) & 0xe0) == 0x80) {
                FM_OPNABase_WriteCPUADPCM(this_, data);
            }
            break;
        case 0x09:
        case 0x0a:
            st8(this_ + OPNABase.adpcmreg + (addr - 0x09 + 4), data & 0xff);
            st32(this_ + OPNABase.deltan, ldu8(this_ + OPNABase.adpcmreg + 5) * 256 + ldu8(this_ + OPNABase.adpcmreg + 4));
            st32(this_ + OPNABase.deltan, Fmgen_misc_h.Max(256, ld32(this_ + OPNABase.deltan)));
            st32(this_ + OPNABase.adpld, ld32(this_ + OPNABase.deltan) * ld32(this_ + OPNABase.adplbase) >>> 16);
            break;
        case 0x0b:
            st32(this_ + OPNABase.adpcmlevel, data);
            st32(this_ + OPNABase.adpcmvolume, ld32(this_ + OPNABase.adpcmvol) * ld32(this_ + OPNABase.adpcmlevel) >> 12);
            break;
        case 0x0c:
        case 0x0d:
            st8(this_ + OPNABase.adpcmreg + (addr - 0x0c + 6), data & 0xff);
            st32(this_ + OPNABase.limitaddr, ldu8(this_ + OPNABase.adpcmreg + 7) * 256 + ldu8(this_ + OPNABase.adpcmreg + 6) + 1 << 6);
            // LOG1("  limitaddr %.6x", limitaddr);
            break;
        case 0x10:
            if ((data & 0x80) != 0) {
                st32(this_ + OPNBase.status, 0);
                FM_OPNABase_UpdateStatus(this_);
            } else {
                st32(this_ + OPNABase.stmask, ~(data & 0x1f));
            }
            break;
        }
    }

    /**
     * レジスタ取得
     */
    public static int FM_OPNA_GetReg(int this_, int addr) {
        if (Integer.compareUnsigned(addr, 0x10) < 0) {
            return Fmgen_psg_h.PSG_GetReg(this_ + OPNBase.psg, addr);
        }
        if (addr == 0x108) {
            // LOG1("%d:reg[108] ->   ", Diag::GetCPUTick());
            int data = ld32(this_ + OPNABase.adpcmreadbuf) & 0xff;
            st32(this_ + OPNABase.adpcmreadbuf, ld32(this_ + OPNABase.adpcmreadbuf) >>> 8);
            if ((ldu8(this_ + OPNABase.control1) & 0x60) == 0x20) {
                st32(this_ + OPNABase.adpcmreadbuf, ld32(this_ + OPNABase.adpcmreadbuf) | FM_OPNABase_ReadRAM(this_) << 8);
            }
            // LOG0("%.2x\n");
            return data;
        }
        if (addr == 0xff) {
            return 1;
        }
        return 0;
    }

    /**
     * ステータスフラグ設定
     */
    public static void FM_OPNABase_SetStatus(int this_, int bits) {
        if ((ld32(this_ + OPNBase.status) & bits) == 0) {
            // LOG2("SetStatus(%.2x %.2x)\n", bits, stmask);
            st32(this_ + OPNBase.status, ld32(this_ + OPNBase.status) | bits & ld32(this_ + OPNABase.stmask));
            FM_OPNABase_UpdateStatus(this_);
        }
    }

    public static void FM_OPNABase_ResetStatus(int this_, int bits) {
        st32(this_ + OPNBase.status, ld32(this_ + OPNBase.status) & ~bits);
        // LOG1("ResetStatus(%.2x)\n", bits);
        FM_OPNABase_UpdateStatus(this_);
    }

    public static void FM_OPNABase_UpdateStatus(int this_) {
        // LOG2("%d:INT = %d\n", Diag::GetCPUTick(), (status & stmask & reg29) != 0);
        Fn.V_II(ld32(ld32(this_) + 16)).call(this_, (ld32(this_ + OPNBase.status) & ld32(this_ + OPNABase.stmask) & ld32(this_ + OPNABase.reg29)) != 0 ? 1 : 0);
    }

    /**
     * ADPCM RAM への書込み操作
     */
    public static void FM_OPNABase_WriteRAM(int this_, int data) {
        if ((ldu8(this_ + OPNABase.control2) & 2) == 0) {
            // 1 bit mode
            st8(ld32(this_ + OPNABase.adpcmbuf) + (ld32(this_ + OPNABase.memaddr) >>> 4 & 0x3ffff), data & 0xff);
            st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.memaddr) + 16);
        } else {
            // 8 bit mode
            int p = ld32(this_ + OPNABase.adpcmbuf) + (ld32(this_ + OPNABase.memaddr) >>> 4 & 0x7fff);
            int bank = ld32(this_ + OPNABase.memaddr) >>> 1 & 7;
            int mask = 1 << bank & 0xff;
            data <<= bank;
            st8(p, ldu8(p) & ~mask | data & 0xff & mask);
            data >>>= 1;
            st8(p + 0x08000, ldu8(p + 0x08000) & ~mask | data & 0xff & mask);
            data >>>= 1;
            st8(p + 0x10000, ldu8(p + 0x10000) & ~mask | data & 0xff & mask);
            data >>>= 1;
            st8(p + 0x18000, ldu8(p + 0x18000) & ~mask | data & 0xff & mask);
            data >>>= 1;
            st8(p + 0x20000, ldu8(p + 0x20000) & ~mask | data & 0xff & mask);
            data >>>= 1;
            st8(p + 0x28000, ldu8(p + 0x28000) & ~mask | data & 0xff & mask);
            data >>>= 1;
            st8(p + 0x30000, ldu8(p + 0x30000) & ~mask | data & 0xff & mask);
            data >>>= 1;
            st8(p + 0x38000, ldu8(p + 0x38000) & ~mask | data & 0xff & mask);
            st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.memaddr) + 2);
        }
        if (ld32(this_ + OPNABase.memaddr) == ld32(this_ + OPNABase.stopaddr)) {
            Fn.V_II(ld32(ld32(this_) + 0)).call(this_, 4);
            st32(this_ + OPNABase.statusnext, 0x04);
            // EOS
            st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.memaddr) & 0x3fffff);
        }
        if (ld32(this_ + OPNABase.memaddr) == ld32(this_ + OPNABase.limitaddr)) {
            // LOG1("Limit ! (%.8x)\n", limitaddr);
            st32(this_ + OPNABase.memaddr, 0);
        }
        Fn.V_II(ld32(ld32(this_) + 0)).call(this_, 8);
    }

    /**
     * ADPCM RAM からの読み込み操作
     */
    public static int FM_OPNABase_ReadRAM(int this_) {
        int data = 0;
        if ((ldu8(this_ + OPNABase.control2) & 2) == 0) {
            // 1 bit mode
            data = ldu8(ld32(this_ + OPNABase.adpcmbuf) + (ld32(this_ + OPNABase.memaddr) >>> 4 & 0x3ffff));
            st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.memaddr) + 16);
        } else {
            // 8 bit mode
            int p = ld32(this_ + OPNABase.adpcmbuf) + (ld32(this_ + OPNABase.memaddr) >>> 4 & 0x7fff);
            int bank = ld32(this_ + OPNABase.memaddr) >>> 1 & 7;
            int mask = 1 << bank & 0xff;
            data = ldu8(p + 0x38000) & mask;
            data = data * 2 + (ldu8(p + 0x30000) & mask);
            data = data * 2 + (ldu8(p + 0x28000) & mask);
            data = data * 2 + (ldu8(p + 0x20000) & mask);
            data = data * 2 + (ldu8(p + 0x18000) & mask);
            data = data * 2 + (ldu8(p + 0x10000) & mask);
            data = data * 2 + (ldu8(p + 0x08000) & mask);
            data = data * 2 + (ldu8(p) & mask);
            data >>>= bank;
            st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.memaddr) + 2);
        }
        if (ld32(this_ + OPNABase.memaddr) == ld32(this_ + OPNABase.stopaddr)) {
            Fn.V_II(ld32(ld32(this_) + 0)).call(this_, 4);
            st32(this_ + OPNABase.statusnext, 0x04);
            // EOS
            st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.memaddr) & 0x3fffff);
        }
        if (ld32(this_ + OPNABase.memaddr) == ld32(this_ + OPNABase.limitaddr)) {
            // LOG1("Limit ! (%.8x)\n", limitaddr);
            st32(this_ + OPNABase.memaddr, 0);
        }
        if (Integer.compareUnsigned(ld32(this_ + OPNABase.memaddr), ld32(this_ + OPNABase.stopaddr)) < 0) {
            Fn.V_II(ld32(ld32(this_) + 0)).call(this_, 8);
        }
        return data;
    }

    public static int FM_OPNABase_DecodeADPCMBSample(int this_, int data) {
        st32(this_ + OPNABase.adpcmx, Fmgen_misc_h.Limit(ld32(this_ + OPNABase.adpcmx) + ld32(DecodeADPCMBSample_table1 + data * 4) * ld32(this_ + OPNABase.adpcmd) / 8, 32767, -32768));
        st32(this_ + OPNABase.adpcmd, Fmgen_misc_h.Limit(ld32(this_ + OPNABase.adpcmd) * ld32(DecodeADPCMBSample_table2 + data * 4) / 64, 24576, 127));
        return ld32(this_ + OPNABase.adpcmx);
    }

    /**
     * ADPCM RAM からの nibble 読み込み及び ADPCM 展開
     */
    public static void FM_OPNABase_ResetCPUADPCM(int this_) {
        st32(this_ + OPNABase.cpufiford, 0);
        st32(this_ + OPNABase.cpufifowr, 0);
        st32(this_ + OPNABase.cpufifocount, 0);
        st8(this_ + OPNABase.cpufifocur, 0);
        st8(this_ + OPNABase.cpufifolow, 0);
    }

    public static void FM_OPNABase_WriteCPUADPCM(int this_, int data) {
        if (Integer.compareUnsigned(ld32(this_ + OPNABase.cpufifocount), 0x10000) < 0) {
            st8(this_ + OPNABase.cpufifo + (ld32(this_ + OPNABase.cpufifowr) & 0xffff), data & 0xff);
            st32(this_ + OPNABase.cpufifowr, ld32(this_ + OPNABase.cpufifowr) + 1);
            st32(this_ + OPNABase.cpufifocount, ld32(this_ + OPNABase.cpufifocount) + 1);
        }
    }

    public static int FM_OPNABase_ReadCPUADPCMN(int this_, int data) {
        if (ldu8(this_ + OPNABase.cpufifolow) == 0) {
            if (ld32(this_ + OPNABase.cpufifocount) == 0) {
                return 0;
            }
            st8(this_ + OPNABase.cpufifocur, ldu8(this_ + OPNABase.cpufifo + (ld32(this_ + OPNABase.cpufiford) & 0xffff)));
            st32(this_ + OPNABase.cpufiford, ld32(this_ + OPNABase.cpufiford) + 1);
            st32(this_ + OPNABase.cpufifocount, ld32(this_ + OPNABase.cpufifocount) - 1);
            st32(data, ldu8(this_ + OPNABase.cpufifocur) >> 4);
            st8(this_ + OPNABase.cpufifolow, 1);
        } else {
            st32(data, ldu8(this_ + OPNABase.cpufifocur) & 0x0f);
            st8(this_ + OPNABase.cpufifolow, 0);
        }
        return 1;
    }

    public static int FM_OPNABase_ReadRAMN(int this_) {
        final int fp = enter(16);
        final int data_p = fp + 0;
        if (ldu8(this_ + OPNABase.cpustream) != 0) {
            if (FM_OPNABase_ReadCPUADPCMN(this_, data_p) == 0) {
                return leave(fp + 16, ld32(this_ + OPNABase.adpcmx));
            }
            return leave(fp + 16, FM_OPNABase_DecodeADPCMBSample(this_, ld32(data_p)));
        }
        if (lds8(this_ + OPNABase.granuality) > 0) {
            if ((ldu8(this_ + OPNABase.control2) & 2) == 0) {
                st32(data_p, ldu8(ld32(this_ + OPNABase.adpcmbuf) + (ld32(this_ + OPNABase.memaddr) >>> 4 & 0x3ffff)));
                st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.memaddr) + 8);
                if ((ld32(this_ + OPNABase.memaddr) & 8) != 0) {
                    return leave(fp + 16, FM_OPNABase_DecodeADPCMBSample(this_, ld32(data_p) >>> 4));
                }
                st32(data_p, ld32(data_p) & 0x0f);
            } else {
                int p = ld32(this_ + OPNABase.adpcmbuf) + (ld32(this_ + OPNABase.memaddr) >>> 4 & 0x7fff) + ((~ld32(this_ + OPNABase.memaddr) & 1) << 17);
                int bank = ld32(this_ + OPNABase.memaddr) >>> 1 & 7;
                int mask = 1 << bank & 0xff;
                st32(data_p, ldu8(p + 0x18000) & mask);
                st32(data_p, ld32(data_p) * 2 + (ldu8(p + 0x10000) & mask));
                st32(data_p, ld32(data_p) * 2 + (ldu8(p + 0x08000) & mask));
                st32(data_p, ld32(data_p) * 2 + (ldu8(p) & mask));
                st32(data_p, ld32(data_p) >>> bank);
                st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.memaddr) + 1);
                if ((ld32(this_ + OPNABase.memaddr) & 1) != 0) {
                    return leave(fp + 16, FM_OPNABase_DecodeADPCMBSample(this_, ld32(data_p)));
                }
            }
        } else {
            st32(data_p, ldu8(ld32(this_ + OPNABase.adpcmbuf) + (ld32(this_ + OPNABase.memaddr) >>> 1 & ld32(this_ + OPNABase.adpcmmask))));
            st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.memaddr) + 1);
            if ((ld32(this_ + OPNABase.memaddr) & 1) != 0) {
                return leave(fp + 16, FM_OPNABase_DecodeADPCMBSample(this_, ld32(data_p) >>> 4));
            }
            st32(data_p, ld32(data_p) & 0x0f);
        }
        FM_OPNABase_DecodeADPCMBSample(this_, ld32(data_p));
        // check
        if (ld32(this_ + OPNABase.memaddr) == ld32(this_ + OPNABase.stopaddr)) {
            if ((ldu8(this_ + OPNABase.control1) & 0x10) != 0) {
                st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.startaddr));
                st32(data_p, ld32(this_ + OPNABase.adpcmx));
                st32(this_ + OPNABase.adpcmx, 0);
                st32(this_ + OPNABase.adpcmd, 127);
                return leave(fp + 16, ld32(data_p));
            } else {
                st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.memaddr) & ld32(this_ + OPNABase.adpcmmask));
                // 0x3fffff;
                Fn.V_II(ld32(ld32(this_) + 0)).call(this_, ld32(this_ + OPNABase.adpcmnotice));
                st8(this_ + OPNABase.adpcmplay, 0);
            }
        }
        if (ld32(this_ + OPNABase.memaddr) == ld32(this_ + OPNABase.limitaddr)) {
            st32(this_ + OPNABase.memaddr, 0);
        }
        return leave(fp + 16, ld32(this_ + OPNABase.adpcmx));
    }

    /**
     * 拡張ステータスを読みこむ
     */
    public static int FM_OPNABase_ReadStatusEx(int this_) {
        int brdy = 8;
        if (ldu8(this_ + OPNABase.cpustream) != 0) {
            brdy = Integer.compareUnsigned(ld32(this_ + OPNABase.cpufifocount), 0x10000 - 16) < 0 ? 8 : 0;
        }
        int r = (ld32(this_ + OPNBase.status) | brdy) & ld32(this_ + OPNABase.stmask) | (ldu8(this_ + OPNABase.adpcmplay) != 0 ? 0x20 : 0);
        st32(this_ + OPNBase.status, ld32(this_ + OPNBase.status) | ld32(this_ + OPNABase.statusnext));
        st32(this_ + OPNABase.statusnext, 0);
        return r;
    }

    /**
     * ADPCM 展開
     */
    public static void FM_OPNABase_DecodeADPCMB(int this_) {
        st32(this_ + OPNABase.apout0, ld32(this_ + OPNABase.apout1));
        int n = FM_OPNABase_ReadRAMN(this_) * ld32(this_ + OPNABase.adpcmvolume) >> 13;
        st32(this_ + OPNABase.apout1, ld32(this_ + OPNABase.adpcmout) + n);
        st32(this_ + OPNABase.adpcmout, n);
    }

    /**
     * ADPCM 合成
     */
    public static void FM_OPNABase_ADPCMBMix(int this_, int dest, int count) {
        int maskl = (ldu8(this_ + OPNABase.control2) & 0x80) != 0 ? -1 : 0;
        int maskr = (ldu8(this_ + OPNABase.control2) & 0x40) != 0 ? -1 : 0;
        if (ldu8(this_ + OPNABase.adpcmmask_) != 0) {
            maskr = 0;
            maskl = maskr;
        }
        if (ldu8(this_ + OPNABase.adpcmplay) != 0) {
            // LOG2("ADPCM Play: %d   DeltaN: %d\n", adpld, deltan);
            if (ld32(this_ + OPNABase.adpld) <= 8192) {
                for (; count != 0; count--) {
                    if (ld32(this_ + OPNABase.adplc) < 0) {
                        st32(this_ + OPNABase.adplc, ld32(this_ + OPNABase.adplc) + 8192);
                        FM_OPNABase_DecodeADPCMB(this_);
                        if (ldu8(this_ + OPNABase.adpcmplay) == 0) {
                            break;
                        }
                    }
                    int s = ld32(this_ + OPNABase.adplc) * ld32(this_ + OPNABase.apout0) + (8192 - ld32(this_ + OPNABase.adplc)) * ld32(this_ + OPNABase.apout1) >> 13;
                    Fmgen_fmgeninl_h.FM_StoreSample(dest, s & maskl);
                    Fmgen_fmgeninl_h.FM_StoreSample(dest + 4, s & maskr);
                    dest += 8;
                    st32(this_ + OPNABase.adplc, ld32(this_ + OPNABase.adplc) - ld32(this_ + OPNABase.adpld));
                }
                for (; count != 0 && ld32(this_ + OPNABase.apout0) != 0; count--) {
                    if (ld32(this_ + OPNABase.adplc) < 0) {
                        st32(this_ + OPNABase.apout0, ld32(this_ + OPNABase.apout1));
                        st32(this_ + OPNABase.apout1, 0);
                        st32(this_ + OPNABase.adplc, ld32(this_ + OPNABase.adplc) + 8192);
                    }
                    int s = ld32(this_ + OPNABase.adplc) * ld32(this_ + OPNABase.apout1) >> 13;
                    Fmgen_fmgeninl_h.FM_StoreSample(dest, s & maskl);
                    Fmgen_fmgeninl_h.FM_StoreSample(dest + 4, s & maskr);
                    dest += 8;
                    st32(this_ + OPNABase.adplc, ld32(this_ + OPNABase.adplc) - ld32(this_ + OPNABase.adpld));
                }
            } else {
                int t = 0;
                L1: {
                    t = -8192 * 8192 / ld32(this_ + OPNABase.adpld);
                    for (; count != 0; count--) {
                        int s = ld32(this_ + OPNABase.apout0) * (8192 + ld32(this_ + OPNABase.adplc));
                        while (ld32(this_ + OPNABase.adplc) < 0) {
                            FM_OPNABase_DecodeADPCMB(this_);
                            if (ldu8(this_ + OPNABase.adpcmplay) == 0) {
                                break L1;
                            }
                            s -= ld32(this_ + OPNABase.apout0) * Fmgen_misc_h.Max(ld32(this_ + OPNABase.adplc), t);
                            st32(this_ + OPNABase.adplc, ld32(this_ + OPNABase.adplc) - t);
                        }
                        st32(this_ + OPNABase.adplc, ld32(this_ + OPNABase.adplc) - 8192);
                        s >>= 13;
                        Fmgen_fmgeninl_h.FM_StoreSample(dest, s & maskl);
                        Fmgen_fmgeninl_h.FM_StoreSample(dest + 4, s & maskr);
                        dest += 8;
                    }
                }
            }
        }
        if (ldu8(this_ + OPNABase.adpcmplay) == 0) {
            st32(this_ + OPNABase.apout0, ld32(st32a(this_ + OPNABase.apout1, ld32(st32a(this_ + OPNABase.adpcmout, 0)))));
            st32(this_ + OPNABase.adplc, 0);
        }
    }

    /**
     * 合成
     * in:		buffer		合成先
     * nsamples	合成サンプル数
     */
    public static void FM_OPNABase_FMMix(int this_, int buffer, int nsamples) {
        if (ld32(this_ + OPNBase.fmvolume) > 0) {
            // 準備
            // Set F-Number
            if ((ldu8(this_ + Timer.regtc) & 0xc0) == 0) {
                Fmgen_fmgen.FM_Channel4_SetFNum(ld32(this_ + OPNBase.csmch), ld32(this_ + OPNABase.fnum + (ld32(this_ + OPNBase.csmch) - (this_ + OPNABase.ch)) / Channel4.SIZEOF * 4));
            } else {
                // 効果音モード
                Fmgen_fmgen.FM_Operator_SetFNum(ld32(this_ + OPNBase.csmch) + Channel4.op, ld32(this_ + OPNABase.fnum3 + 4));
                Fmgen_fmgen.FM_Operator_SetFNum(ld32(this_ + OPNBase.csmch) + Channel4.op + 1 * Operator.SIZEOF, ld32(this_ + OPNABase.fnum3 + 8));
                Fmgen_fmgen.FM_Operator_SetFNum(ld32(this_ + OPNBase.csmch) + Channel4.op + 2 * Operator.SIZEOF, ld32(this_ + OPNABase.fnum3));
                Fmgen_fmgen.FM_Operator_SetFNum(ld32(this_ + OPNBase.csmch) + Channel4.op + 3 * Operator.SIZEOF, ld32(this_ + OPNABase.fnum + 8));
            }
            int act = (Fmgen_fmgen.FM_Channel4_Prepare(this_ + OPNABase.ch + 2 * Channel4.SIZEOF) << 2 | Fmgen_fmgen.FM_Channel4_Prepare(this_ + OPNABase.ch + 1 * Channel4.SIZEOF)) << 2 | Fmgen_fmgen.FM_Channel4_Prepare(this_ + OPNABase.ch);
            if ((ld32(this_ + OPNABase.reg29) & 0x80) != 0) {
                act |= (Fmgen_fmgen.FM_Channel4_Prepare(this_ + OPNABase.ch + 3 * Channel4.SIZEOF) | (Fmgen_fmgen.FM_Channel4_Prepare(this_ + OPNABase.ch + 4 * Channel4.SIZEOF) | Fmgen_fmgen.FM_Channel4_Prepare(this_ + OPNABase.ch + 5 * Channel4.SIZEOF) << 2) << 2) << 6;
            }
            if ((ldu8(this_ + OPNABase.reg22) & 0x08) == 0) {
                act &= 0x555;
            }
            if ((act & 0x555) != 0) {
                FM_OPNABase_Mix6(this_, buffer, nsamples, act);
            }
        }
    }

    public static void FM_OPNABase_MixSubSL(int this_, int activech, int dest) {
        if ((activech & 0x001) != 0) {
            st32(ld32(dest), Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPNABase.ch));
        }
        if ((activech & 0x004) != 0) {
            st32(ld32(dest + 4), ld32(ld32(dest + 4)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPNABase.ch + 1 * Channel4.SIZEOF));
        }
        if ((activech & 0x010) != 0) {
            st32(ld32(dest + 8), ld32(ld32(dest + 8)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPNABase.ch + 2 * Channel4.SIZEOF));
        }
        if ((activech & 0x040) != 0) {
            st32(ld32(dest + 12), ld32(ld32(dest + 12)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPNABase.ch + 3 * Channel4.SIZEOF));
        }
        if ((activech & 0x100) != 0) {
            st32(ld32(dest + 16), ld32(ld32(dest + 16)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPNABase.ch + 4 * Channel4.SIZEOF));
        }
        if ((activech & 0x400) != 0) {
            st32(ld32(dest + 20), ld32(ld32(dest + 20)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPNABase.ch + 5 * Channel4.SIZEOF));
        }
    }

    public static void FM_OPNABase_MixSubS(int this_, int activech, int dest) {
        if ((activech & 0x001) != 0) {
            st32(ld32(dest), Fmgen_fmgen.FM_Channel4_Calc(this_ + OPNABase.ch));
        }
        if ((activech & 0x004) != 0) {
            st32(ld32(dest + 4), ld32(ld32(dest + 4)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPNABase.ch + 1 * Channel4.SIZEOF));
        }
        if ((activech & 0x010) != 0) {
            st32(ld32(dest + 8), ld32(ld32(dest + 8)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPNABase.ch + 2 * Channel4.SIZEOF));
        }
        if ((activech & 0x040) != 0) {
            st32(ld32(dest + 12), ld32(ld32(dest + 12)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPNABase.ch + 3 * Channel4.SIZEOF));
        }
        if ((activech & 0x100) != 0) {
            st32(ld32(dest + 16), ld32(ld32(dest + 16)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPNABase.ch + 4 * Channel4.SIZEOF));
        }
        if ((activech & 0x400) != 0) {
            st32(ld32(dest + 20), ld32(ld32(dest + 20)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPNABase.ch + 5 * Channel4.SIZEOF));
        }
    }

    public static void FM_OPNABase_BuildLFOTable() {
        if (ld32(FM_OPNABase_amtable) == -1) {
            for (int c = 0; c < 256; c++) {
                int v = 0;
                if (c < 0x40) {
                    v = c * 2 + 0x80;
                } else if (c < 0xc0) {
                    v = 0x7f - (c - 0x40) * 2 + 0x80;
                } else {
                    v = (c - 0xc0) * 2;
                }
                st32(FM_OPNABase_pmtable + c * 4, c);
                if (c < 0x80) {
                    v = 0xff - c * 2;
                } else {
                    v = (c - 0x80) * 2;
                }
                st32(FM_OPNABase_amtable + c * 4, v & ~3);
            }
        }
    }

    public static void FM_OPNABase_LFO(int this_) {
        // LOG3("%4d - %8d, %8d\n", c, lfocount, lfodcount);
        // Operator::SetPML(pmtable[(lfocount >> (FM_LFOCBITS+1)) & 0xff]);
        // Operator::SetAML(amtable[(lfocount >> (FM_LFOCBITS+1)) & 0xff]);
        Fmgen_fmgeninl_h.FM_Chip_SetPML(this_ + OPNBase.chip, ld32(FM_OPNABase_pmtable + (ld32(this_ + OPNABase.lfocount) >>> 14 + 1 & 0xff) * 4));
        Fmgen_fmgeninl_h.FM_Chip_SetAML(this_ + OPNBase.chip, ld32(FM_OPNABase_amtable + (ld32(this_ + OPNABase.lfocount) >>> 14 + 1 & 0xff) * 4));
        st32(this_ + OPNABase.lfocount, ld32(this_ + OPNABase.lfocount) + ld32(this_ + OPNABase.lfodcount));
    }

    public static void FM_OPNABase_Mix6(int this_, int buffer, int nsamples, int activech) {
        final int fp = enter(48);
        // Mix
        final int ibuf = fp + 0;
        final int idest = fp + 16;
        st32(idest, ibuf + ldu8(this_ + OPNABase.pan) * 4);
        st32(idest + 4, ibuf + ldu8(this_ + OPNABase.pan + 1) * 4);
        st32(idest + 8, ibuf + ldu8(this_ + OPNABase.pan + 2) * 4);
        st32(idest + 12, ibuf + ldu8(this_ + OPNABase.pan + 3) * 4);
        st32(idest + 16, ibuf + ldu8(this_ + OPNABase.pan + 4) * 4);
        st32(idest + 20, ibuf + ldu8(this_ + OPNABase.pan + 5) * 4);
        int limit = buffer + nsamples * 2 * 4;
        for (int dest = buffer; dest < limit; dest += 8) {
            st32(ibuf + 4, ld32(st32a(ibuf + 8, ld32(st32a(ibuf + 12, 0)))));
            if ((activech & 0xaaa) != 0) {
                FM_OPNABase_LFO(this_);
                FM_OPNABase_MixSubSL(this_, activech, idest);
            } else {
                FM_OPNABase_MixSubS(this_, activech, idest);
            }
            Fmgen_fmgeninl_h.FM_StoreSample(dest, Fmgen_misc_h.Limit(ld32(ibuf + 8) + ld32(ibuf + 12), 0x7fff, -0x8000) * ld32(this_ + OPNBase.fmvolume) >> 14);
            Fmgen_fmgeninl_h.FM_StoreSample(dest + 4, Fmgen_misc_h.Limit(ld32(ibuf + 4) + ld32(ibuf + 12), 0x7fff, -0x8000) * ld32(this_ + OPNBase.fmvolume) >> 14);
        }
        leave(fp + 48);
    }

    /**
     * 構築
     */
    public static void FM_OPNA_OPNA(int this_) {
        FM_OPNABase_OPNABase(this_);
        st32(this_, vt_OPNA_2);
        Fmgen_opna_h.FM_Rhythm_Rhythm(this_ + OPNA_2.rhythm);
        Fmgen_opna_h.FM_Rhythm_Rhythm(this_ + OPNA_2.rhythm + 1 * Rhythm.SIZEOF);
        Fmgen_opna_h.FM_Rhythm_Rhythm(this_ + OPNA_2.rhythm + 2 * Rhythm.SIZEOF);
        Fmgen_opna_h.FM_Rhythm_Rhythm(this_ + OPNA_2.rhythm + 3 * Rhythm.SIZEOF);
        Fmgen_opna_h.FM_Rhythm_Rhythm(this_ + OPNA_2.rhythm + 4 * Rhythm.SIZEOF);
        Fmgen_opna_h.FM_Rhythm_Rhythm(this_ + OPNA_2.rhythm + 5 * Rhythm.SIZEOF);
        for (int i = 0; i < 6; i++) {
            st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.sample, 0);
            st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.pos, 0);
            st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.size, 0);
            st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.volume, 0);
        }
        st32(this_ + OPNA_2.rhythmtvol, 0);
        st32(this_ + OPNABase.adpcmmask, 0x3ffff);
        st32(this_ + OPNABase.adpcmnotice, 4);
        st32(this_ + OPNBase.csmch, this_ + OPNABase.ch + 2 * Channel4.SIZEOF);
    }

    public static int FM_OPNA_OPNA_new(int this_) {
        FM_OPNA_OPNA(this_);
        return this_;
    }

    public static void FM_OPNA_dOPNA(int this_) {
        int t1_ = 0;
        int t2_ = 0;
        if (ld32(this_ + OPNABase.adpcmbuf) != 0) {
            t1_ = ld32(this_ + OPNABase.adpcmbuf);
            Libc.free(t1_);
            st32(this_ + OPNABase.adpcmbuf, 0);
        }
        for (int i = 0; i < 6; i++) {
            if (ld32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.sample) != 0) {
                t2_ = ld32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.sample);
                Libc.free(t2_);
                st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.sample, 0);
            }
        }
        FM_OPNABase_dOPNABase(this_);
    }

    /**
     * 初期化
     */
    public static int FM_OPNA_Init(int this_, int c, int r, int ipflag, int path) {
        st32(this_ + OPNBase.rate, 8000);
        FM_OPNA_LoadRhythmSample(this_, path);
        if (ld32(this_ + OPNABase.adpcmbuf) == 0) {
            st32(this_ + OPNABase.adpcmbuf, Libc.calloc(0x40000, 1));
        }
        if (ld32(this_ + OPNABase.adpcmbuf) == 0) {
            return 0;
        }
        Libc.memset(ld32(this_ + OPNABase.adpcmbuf), 0, 0x40000);
        if (FM_OPNA_SetRate(this_, c, r, ipflag) == 0) {
            return 0;
        }
        if (FM_OPNABase_Init(this_, c, r, ipflag) == 0) {
            return 0;
        }
        Fn.V_I(ld32(ld32(this_) + 12)).call(this_);
        FM_OPNA_SetVolumeADPCM(this_, 0);
        FM_OPNA_SetVolumeRhythmTotal(this_, 0);
        for (int i = 0; i < 6; i++) {
            FM_OPNA_SetVolumeRhythm(this_, 0, 0);
        }
        return 1;
    }

    /**
     * リセット
     */
    public static void FM_OPNA_Reset(int this_) {
        st32(this_ + OPNABase.reg29, 0x1f);
        st8(this_ + OPNA_2.rhythmkey, 0);
        st32(this_ + OPNABase.limitaddr, 0x3ffff);
        FM_OPNABase_Reset(this_);
    }

    /**
     * サンプリングレート変更
     */
    public static int FM_OPNA_SetRate(int this_, int c, int r, int ipflag) {
        if (FM_OPNABase_SetRate(this_, c, r, ipflag) == 0) {
            return 0;
        }
        for (int i = 0; i < 6; i++) {
            st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.step, Integer.divideUnsigned(ld32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.rate) * 1024, r));
        }
        return 1;
    }

    /**
     * リズム音を読みこむ
     */
    public static int FM_OPNA_LoadRhythmSample(int this_, int path) {
        final int fp = enter(8256);
        int t1_ = 0;
        int i = 0;
        for (i = 0; i < 6; i++) {
            st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.pos, ~0);
        }
        for (i = 0; i < 6; i++) {
            final int file = fp + 0;
            Fmgen_file.FileIO_FileIO_2(file);
            final int fsize_p = fp + 4116;
            final int buf = fp + 4120;
            fill(buf, 0, 4096);
            if (path != 0) {
                Libc.strncpy(buf, path, 4096);
            }
            Libc.strncat(buf, s_6, 4096 - Libc.strlen(buf) - 1);
            Libc.strncat(buf, ld32(LoadRhythmSample_rhythmname + i * 4), 4096 - Libc.strlen(buf) - 1);
            Libc.strncat(buf, s_7, 4096 - Libc.strlen(buf) - 1);
            if (Fmgen_file.FileIO_Open(file, buf, Fmgen_file_h.readonly) == 0) {
                if (i != 5) {
                    break;
                }
                if (path != 0) {
                    Libc.strncpy(buf, path, 4096);
                }
                Libc.strncpy(buf, s_8, 4096);
                if (Fmgen_file.FileIO_Open(file, buf, Fmgen_file_h.readonly) == 0) {
                    break;
                }
            }
            final int whdr = fp + 8216;
            FM_OPNA_LoadRhythmSample_2(whdr);
            Fmgen_file.FileIO_Seek(file, 0x10, Fmgen_file_h.begin);
            Fmgen_file.FileIO_Read(file, whdr, Anon_Fmgen_opna.SIZEOF);
            final int subchunkname = fp + 8240;
            st32(fsize_p, 4 + ld32(whdr + Anon_Fmgen_opna.chunksize) - Anon_Fmgen_opna.SIZEOF);
            do {
                Fmgen_file.FileIO_Seek(file, ld32(fsize_p), Fmgen_file_h.current);
                Fmgen_file.FileIO_Read(file, subchunkname, 4);
                Fmgen_file.FileIO_Read(file, fsize_p, 4);
            } while (Libc.memcmp(s_9, subchunkname, 4) != 0);
            st32(fsize_p, Integer.divideUnsigned(ld32(fsize_p), 2));
            if (Integer.compareUnsigned(ld32(fsize_p), 0x100000) >= 0 || ldu16(whdr + Anon_Fmgen_opna.tag) != 1 || ldu16(whdr + Anon_Fmgen_opna.nch) != 1) {
                break;
            }
            st32(fsize_p, Fmgen_misc_h.Max(ld32(fsize_p), (1 << 31) / 1024));
            // if(rhythm[i].sample)
            // delete[] rhythm[i].sample;
            st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.sample, Libc.calloc(ld32(fsize_p), 2));
            if (ld32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.sample) == 0) {
                break;
            }
            Fmgen_file.FileIO_Read(file, ld32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.sample), ld32(fsize_p) * 2);
            st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.rate, ld32(whdr + Anon_Fmgen_opna.rate));
            st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.step, Integer.divideUnsigned(ld32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.rate) * 1024, ld32(this_ + OPNBase.rate)));
            st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.pos, ld32(st32a(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.size, ld32(fsize_p) * 1024)));
        }
        if (i != 6) {
            for (i = 0; i < 6; i++) {
                t1_ = ld32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.sample);
                Libc.free(t1_);
                st32(this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF + Rhythm.sample, 0);
            }
            leave(fp + 8256);
            return 0;
        }
        leave(fp + 8256);
        return 1;
    }

    public static void FM_OPNA_LoadRhythmSample_2(int this_) {
    }

    public static int FM_OPNA_LoadRhythmSample_2_new(int this_) {
        FM_OPNA_LoadRhythmSample_2(this_);
        return this_;
    }

    /**
     * レジスタアレイにデータを設定
     */
    public static void FM_OPNA_SetReg(int this_, int addr, int data) {
        addr &= 0x1ff;
        switch (addr) {
        case 0x29:
            st32(this_ + OPNABase.reg29, data);
            // UpdateStatus(); //?
            break;
            // Rhythm ----------------------------------------------------------------
        case 0x10:
            if ((data & 0x80) == 0) {
                st8(this_ + OPNA_2.rhythmkey, ldu8(this_ + OPNA_2.rhythmkey) | data & 0x3f);
                if ((data & 0x01) != 0) {
                    st32(this_ + OPNA_2.rhythm + Rhythm.pos, 0);
                }
                if ((data & 0x02) != 0) {
                    st32(this_ + OPNA_2.rhythm + 1 * Rhythm.SIZEOF + Rhythm.pos, 0);
                }
                if ((data & 0x04) != 0) {
                    st32(this_ + OPNA_2.rhythm + 2 * Rhythm.SIZEOF + Rhythm.pos, 0);
                }
                if ((data & 0x08) != 0) {
                    st32(this_ + OPNA_2.rhythm + 3 * Rhythm.SIZEOF + Rhythm.pos, 0);
                }
                if ((data & 0x10) != 0) {
                    st32(this_ + OPNA_2.rhythm + 4 * Rhythm.SIZEOF + Rhythm.pos, 0);
                }
                if ((data & 0x20) != 0) {
                    st32(this_ + OPNA_2.rhythm + 5 * Rhythm.SIZEOF + Rhythm.pos, 0);
                }
            } else {
                // DUMP
                st8(this_ + OPNA_2.rhythmkey, ldu8(this_ + OPNA_2.rhythmkey) & ~data);
            }
            break;
        case 0x11:
            st8(this_ + OPNA_2.rhythmtl, ~data & 63);
            break;
        case 0x18:
        case 0x19:
        case 0x1a:
        case 0x1b:
        case 0x1c:
        case 0x1d:
            st8(this_ + OPNA_2.rhythm + (addr & 7) * Rhythm.SIZEOF + Rhythm.pan, data >>> 6 & 3);
            st8(this_ + OPNA_2.rhythm + (addr & 7) * Rhythm.SIZEOF + Rhythm.level, ~data & 31);
            break;
        case 0x100:
        case 0x101:
        case 0x102:
        case 0x103:
        case 0x104:
        case 0x105:
        case 0x108:
        case 0x109:
        case 0x10a:
        case 0x10b:
        case 0x10c:
        case 0x10d:
        case 0x110:
            FM_OPNABase_SetADPCMBReg(this_, addr - 0x100, data);
            break;
        default:
            FM_OPNABase_SetReg(this_, addr, data);
            break;
        }
    }

    public static void FM_OPNA_DataSave(int this_, int data) {
        FM_OPNABase_DataSave(this_, data + OPNAData.opnabase);
        Libc.memcpy(data + OPNAData.rhythm, this_ + OPNA_2.rhythm, Rhythm.SIZEOF * 6);
        st8(data + OPNAData.rhythmtl, lds8(this_ + OPNA_2.rhythmtl));
        st32(data + OPNAData.rhythmtvol, ld32(this_ + OPNA_2.rhythmtvol));
        st8(data + OPNAData.rhythmkey, ldu8(this_ + OPNA_2.rhythmkey));
    }

    public static void FM_OPNA_DataLoad(int this_, int data) {
        FM_OPNABase_DataLoad(this_, data + OPNAData.opnabase);
        Libc.memcpy(this_ + OPNA_2.rhythm, data + OPNAData.rhythm, Rhythm.SIZEOF * 6);
        st8(this_ + OPNA_2.rhythmtl, lds8(data + OPNAData.rhythmtl));
        st32(this_ + OPNA_2.rhythmtvol, ld32(data + OPNAData.rhythmtvol));
        st8(this_ + OPNA_2.rhythmkey, ldu8(data + OPNAData.rhythmkey));
        st32(this_ + OPNBase.csmch, this_ + OPNABase.ch + 2 * Channel4.SIZEOF);
    }

    /**
     * リズム合成
     */
    public static void FM_OPNA_RhythmMix(int this_, int buffer, int count) {
        if (ld32(this_ + OPNA_2.rhythmtvol) < 128 && ld32(this_ + OPNA_2.rhythm + Rhythm.sample) != 0 && (ldu8(this_ + OPNA_2.rhythmkey) & 0x3f) != 0) {
            int limit = buffer + count * 2 * 4;
            for (int i = 0; i < 6; i++) {
                int r = this_ + OPNA_2.rhythm + i * Rhythm.SIZEOF;
                if ((ldu8(this_ + OPNA_2.rhythmkey) & 1 << i) != 0 && lds8(r + Rhythm.level) < 128) {
                    int db = Fmgen_misc_h.Limit(lds8(this_ + OPNA_2.rhythmtl) + ld32(this_ + OPNA_2.rhythmtvol) + lds8(r + Rhythm.level) + ld32(r + Rhythm.volume), 127, -31);
                    int vol = ld32(FM_OPNABase_tltable + ((1 << 7) / 4 + (db << 7 - 7)) * 4) >> 4;
                    int maskl = -(ldu8(r + Rhythm.pan) >> 1 & 1);
                    int maskr = -(ldu8(r + Rhythm.pan) & 1);
                    if ((ld32(this_ + OPNABase.rhythmmask_) & 1 << i) != 0) {
                        maskr = 0;
                        maskl = maskr;
                    }
                    for (int dest = buffer; dest < limit && Integer.compareUnsigned(ld32(r + Rhythm.pos), ld32(r + Rhythm.size)) < 0; dest += 8) {
                        int sample = lds16(ld32(r + Rhythm.sample) + Integer.divideUnsigned(ld32(r + Rhythm.pos), 1024) * 2) * vol >> 12;
                        st32(r + Rhythm.pos, ld32(r + Rhythm.pos) + ld32(r + Rhythm.step));
                        Fmgen_fmgeninl_h.FM_StoreSample(dest, sample & maskl);
                        Fmgen_fmgeninl_h.FM_StoreSample(dest + 4, sample & maskr);
                    }
                }
            }
        }
    }

    /**
     * 音量設定
     */
    public static void FM_OPNA_SetVolumeRhythmTotal(int this_, int db) {
        db = Fmgen_misc_h.Min(db, 20);
        st32(this_ + OPNA_2.rhythmtvol, -(db * 2 / 3));
    }

    public static void FM_OPNA_SetVolumeRhythm(int this_, int index, int db) {
        db = Fmgen_misc_h.Min(db, 20);
        st32(this_ + OPNA_2.rhythm + index * Rhythm.SIZEOF + Rhythm.volume, -(db * 2 / 3));
    }

    public static void FM_OPNA_SetVolumeADPCM(int this_, int db) {
        db = Fmgen_misc_h.Min(db, 20);
        if (db > -192) {
            st32(this_ + OPNABase.adpcmvol, (int) (65536.0 * Libc.pow(10.0, (double) db / 40.0)));
        } else {
            st32(this_ + OPNABase.adpcmvol, 0);
        }
        st32(this_ + OPNABase.adpcmvolume, ld32(this_ + OPNABase.adpcmvol) * ld32(this_ + OPNABase.adpcmlevel) >> 12);
    }

    /**
     * 合成
     * in:		buffer		合成先
     * nsamples	合成サンプル数
     */
    public static void FM_OPNA_Mix(int this_, int buffer, int nsamples) {
        FM_OPNABase_FMMix(this_, buffer, nsamples);
        Fmgen_psg.PSG_Mix(this_ + OPNBase.psg, buffer, nsamples);
        FM_OPNABase_ADPCMBMix(this_, buffer, nsamples);
        FM_OPNA_RhythmMix(this_, buffer, nsamples);
    }

    /**
     * 構築
     */
    public static void FM_OPNB_OPNB(int this_) {
        FM_OPNABase_OPNABase(this_);
        st32(this_, vt_OPNB);
        Fmgen_opna_h.FM_ADPCMA_ADPCMA(this_ + OPNB.adpcma);
        Fmgen_opna_h.FM_ADPCMA_ADPCMA(this_ + OPNB.adpcma + 1 * ADPCMA.SIZEOF);
        Fmgen_opna_h.FM_ADPCMA_ADPCMA(this_ + OPNB.adpcma + 2 * ADPCMA.SIZEOF);
        Fmgen_opna_h.FM_ADPCMA_ADPCMA(this_ + OPNB.adpcma + 3 * ADPCMA.SIZEOF);
        Fmgen_opna_h.FM_ADPCMA_ADPCMA(this_ + OPNB.adpcma + 4 * ADPCMA.SIZEOF);
        Fmgen_opna_h.FM_ADPCMA_ADPCMA(this_ + OPNB.adpcma + 5 * ADPCMA.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNB.ch);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNB.ch + 1 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNB.ch + 2 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNB.ch + 3 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNB.ch + 4 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPNB.ch + 5 * Channel4.SIZEOF);
        st32(this_ + OPNB.adpcmabuf, 0);
        st32(this_ + OPNB.adpcmasize, 0);
        for (int i = 0; i < 6; i++) {
            st8(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.pan, 0);
            st8(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.level, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.volume, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.pos, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.step, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.volume, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.start, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.stop, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.adpcmx, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.adpcmd, 0);
        }
        st8(this_ + OPNB.adpcmatl, 0);
        st8(this_ + OPNB.adpcmakey, 0);
        st32(this_ + OPNB.adpcmatvol, 0);
        st32(this_ + OPNABase.adpcmmask, 0);
        st32(this_ + OPNABase.adpcmnotice, 0x8000);
        st8(this_ + OPNABase.granuality, -1);
        st32(this_ + OPNBase.csmch, this_ + OPNB.ch + 2 * Channel4.SIZEOF);
        FM_OPNB_InitADPCMATable();
    }

    public static int FM_OPNB_OPNB_new(int this_) {
        FM_OPNB_OPNB(this_);
        return this_;
    }

    public static void FM_OPNB_dOPNB(int this_) {
        FM_OPNABase_dOPNABase(this_);
    }

    /**
     * 初期化
     */
    public static int FM_OPNB_Init(int this_, int c, int r, int ipflag, int _adpcma, int _adpcma_size, int _adpcmb, int _adpcmb_size) {
        int i = 0;
        if (FM_OPNB_SetRate(this_, c, r, ipflag) == 0) {
            return 0;
        }
        if (FM_OPNABase_Init(this_, c, r, ipflag) == 0) {
            return 0;
        }
        st32(this_ + OPNB.adpcmabuf, _adpcma);
        st32(this_ + OPNB.adpcmasize, _adpcma_size);
        st32(this_ + OPNABase.adpcmbuf, _adpcmb);
        for (i = 0; i <= 24; i++) {
            if (_adpcmb_size <= 1 << i) {
                st32(this_ + OPNABase.adpcmmask, (1 << i) - 1);
                break;
            }
        }
        // adpcmmask = _adpcmb_size - 1;
        st32(this_ + OPNABase.limitaddr, ld32(this_ + OPNABase.adpcmmask));
        Fn.V_I(ld32(ld32(this_) + 12)).call(this_);
        FM_OPNBase_SetVolumeFM(this_, 0);
        Fmgen_opna_h.FM_OPNBase_SetVolumePSG(this_, 0);
        FM_OPNB_SetVolumeADPCMB(this_, 0);
        FM_OPNB_SetVolumeADPCMATotal(this_, 0);
        for (i = 0; i < 6; i++) {
            FM_OPNB_SetVolumeADPCMA(this_, 0, 0);
        }
        FM_OPNABase_SetChannelMask(this_, 0);
        return 1;
    }

    /**
     * リセット
     */
    public static void FM_OPNB_Reset(int this_) {
        FM_OPNABase_Reset(this_);
        st32(this_ + OPNABase.stmask, ~0);
        st8(this_ + OPNB.adpcmakey, 0);
        st32(this_ + OPNABase.reg29, ~0);
        for (int i = 0; i < 6; i++) {
            st8(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.pan, 0);
            st8(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.level, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.volume, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.pos, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.step, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.volume, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.start, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.stop, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.adpcmx, 0);
            st32(this_ + OPNB.adpcma + i * ADPCMA.SIZEOF + ADPCMA.adpcmd, 0);
        }
    }

    /**
     * サンプリングレート変更
     */
    public static int FM_OPNB_SetRate(int this_, int c, int r, int ipflag) {
        if (FM_OPNABase_SetRate(this_, c, r, ipflag) == 0) {
            return 0;
        }
        st32(this_ + OPNB.adpcmastep, (int) ((double) (c & 0xffffffffL) / (double) 54 * (double) 8192 / (double) (r & 0xffffffffL)));
        return 1;
    }

    /**
     * レジスタアレイにデータを設定
     */
    public static void FM_OPNB_SetReg(int this_, int addr, int data) {
        addr &= 0x1ff;
        switch (addr) {
            // omitted registers
        case 0x29:
        case 0x2d:
        case 0x2e:
        case 0x2f:
            break;
            // ADPCM A ---------------------------------------------------------------
        case 0x100:
            if ((data & 0x80) == 0) {
                st8(this_ + OPNB.adpcmakey, ldu8(this_ + OPNB.adpcmakey) | data & 0x3f);
                for (int c = 0; c < 6; c++) {
                    if ((data & 1 << c) != 0) {
                        Fn.V_II(ld32(ld32(this_) + 4)).call(this_, 0x100 << c);
                        st32(this_ + OPNB.adpcma + c * ADPCMA.SIZEOF + ADPCMA.pos, ld32(this_ + OPNB.adpcma + c * ADPCMA.SIZEOF + ADPCMA.start));
                        // adpcma[c].step = 0x10000 - adpcma[c].step;
                        st32(this_ + OPNB.adpcma + c * ADPCMA.SIZEOF + ADPCMA.step, 0);
                        st32(this_ + OPNB.adpcma + c * ADPCMA.SIZEOF + ADPCMA.adpcmx, 0);
                        st32(this_ + OPNB.adpcma + c * ADPCMA.SIZEOF + ADPCMA.adpcmd, 0);
                        st32(this_ + OPNB.adpcma + c * ADPCMA.SIZEOF + ADPCMA.nibble, 0);
                    }
                }
            } else {
                // DUMP
                st8(this_ + OPNB.adpcmakey, ldu8(this_ + OPNB.adpcmakey) & ~data);
            }
            break;
        case 0x101:
            st8(this_ + OPNB.adpcmatl, ~data & 63);
            break;
        case 0x108:
        case 0x109:
        case 0x10a:
        case 0x10b:
        case 0x10c:
        case 0x10d:
            st8(this_ + OPNB.adpcma + (addr & 7) * ADPCMA.SIZEOF + ADPCMA.pan, data >>> 6 & 3);
            st8(this_ + OPNB.adpcma + (addr & 7) * ADPCMA.SIZEOF + ADPCMA.level, ~data & 31);
            break;
        case 0x110:
        case 0x111:
        case 0x112:
        case 0x113:
        case 0x114:
        case 0x115:
        case 0x118:
        case 0x119:
        case 0x11a:
        case 0x11b:
        case 0x11c:
        case 0x11d:
            st8(this_ + OPNB.adpcmareg + (addr - 0x110), data & 0xff);
            st32(this_ + OPNB.adpcma + (addr & 7) * ADPCMA.SIZEOF + ADPCMA.pos, ld32(st32a(this_ + OPNB.adpcma + (addr & 7) * ADPCMA.SIZEOF + ADPCMA.start, ldu8(this_ + OPNB.adpcmareg + ((addr & 7) + 8)) * 256 + ldu8(this_ + OPNB.adpcmareg + (addr & 7)) << 9)));
            break;
        case 0x120:
        case 0x121:
        case 0x122:
        case 0x123:
        case 0x124:
        case 0x125:
        case 0x128:
        case 0x129:
        case 0x12a:
        case 0x12b:
        case 0x12c:
        case 0x12d:
            st8(this_ + OPNB.adpcmareg + (addr - 0x110), data & 0xff);
            st32(this_ + OPNB.adpcma + (addr & 7) * ADPCMA.SIZEOF + ADPCMA.stop, ldu8(this_ + OPNB.adpcmareg + ((addr & 7) + 24)) * 256 + ldu8(this_ + OPNB.adpcmareg + ((addr & 7) + 16)) + 1 << 9);
            break;
            // ADPCMB -----------------------------------------------------------------
        case 0x10:
            if ((data & 0x80) != 0 && ldu8(this_ + OPNABase.adpcmplay) == 0) {
                st8(this_ + OPNABase.adpcmplay, 1);
                st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.startaddr));
                st32(this_ + OPNABase.adpcmx, 0);
                st32(this_ + OPNABase.adpcmd, 127);
                st32(this_ + OPNABase.adplc, 0);
            }
            if ((data & 1) != 0) {
                st8(this_ + OPNABase.adpcmplay, 0);
            }
            st8(this_ + OPNABase.control1, data & 0x91);
            break;
        case 0x11:
            st8(this_ + OPNABase.control2, data & 0xc0);
            break;
        case 0x12:
        case 0x13:
            st8(this_ + OPNABase.adpcmreg + (addr - 0x12 + 0), data & 0xff);
            st32(this_ + OPNABase.startaddr, ldu8(this_ + OPNABase.adpcmreg + 1) * 256 + ldu8(this_ + OPNABase.adpcmreg) << 9);
            st32(this_ + OPNABase.memaddr, ld32(this_ + OPNABase.startaddr));
            break;
        case 0x14:
        case 0x15:
            st8(this_ + OPNABase.adpcmreg + (addr - 0x14 + 2), data & 0xff);
            st32(this_ + OPNABase.stopaddr, ldu8(this_ + OPNABase.adpcmreg + 3) * 256 + ldu8(this_ + OPNABase.adpcmreg + 2) + 1 << 9);
            // LOG1("  stopaddr %.6x", stopaddr);
            break;
        case 0x19:
        case 0x1a:
            st8(this_ + OPNABase.adpcmreg + (addr - 0x19 + 4), data & 0xff);
            st32(this_ + OPNABase.deltan, ldu8(this_ + OPNABase.adpcmreg + 5) * 256 + ldu8(this_ + OPNABase.adpcmreg + 4));
            st32(this_ + OPNABase.deltan, Fmgen_misc_h.Max(256, ld32(this_ + OPNABase.deltan)));
            st32(this_ + OPNABase.adpld, ld32(this_ + OPNABase.deltan) * ld32(this_ + OPNABase.adplbase) >>> 16);
            break;
        case 0x1b:
            st32(this_ + OPNABase.adpcmlevel, data);
            st32(this_ + OPNABase.adpcmvolume, ld32(this_ + OPNABase.adpcmvol) * ld32(this_ + OPNABase.adpcmlevel) >> 12);
            break;
        case 0x1c:
            st32(this_ + OPNABase.stmask, ~((data & 0xbf) << 8));
            st32(this_ + OPNBase.status, ld32(this_ + OPNBase.status) & ld32(this_ + OPNABase.stmask));
            FM_OPNABase_UpdateStatus(this_);
            break;
        default:
            FM_OPNABase_SetReg(this_, addr, data);
            break;
        }
    }

    /**
     * レジスタ取得
     */
    public static int FM_OPNB_GetReg(int this_, int addr) {
        if (Integer.compareUnsigned(addr, 0x10) < 0) {
            return Fmgen_psg_h.PSG_GetReg(this_ + OPNBase.psg, addr);
        }
        return 0;
    }

    /**
     * 拡張ステータスを読みこむ
     */
    public static int FM_OPNB_ReadStatusEx(int this_) {
        return (ld32(this_ + OPNBase.status) & ld32(this_ + OPNABase.stmask)) >>> 8;
    }

    public static void FM_OPNB_InitADPCMATable() {
        for (int i = 0; i <= 48; i++) {
            int s = (int) (16.0 * Libc.pow(1.1, (double) i) * (double) 3);
            for (int j = 0; j < 16; j++) {
                st32(FM_OPNB_jedi_table + (i * 16 + j) * 4, s * lds8(InitADPCMATable_table2 + j) / 8);
            }
        }
    }

    /**
     * ADPCMA 合成
     */
    public static void FM_OPNB_ADPCMAMix(int this_, int buffer, int count) {
        if (ld32(this_ + OPNB.adpcmatvol) < 128 && (ldu8(this_ + OPNB.adpcmakey) & 0x3f) != 0) {
            int limit = buffer + count * 2 * 4;
            for (int i = 0; i < 6; i++) {
                int r = this_ + OPNB.adpcma + i * ADPCMA.SIZEOF;
                if ((ldu8(this_ + OPNB.adpcmakey) & 1 << i) != 0 && lds8(r + ADPCMA.level) < 128) {
                    int maskl = (ldu8(r + ADPCMA.pan) & 2) != 0 ? -1 : 0;
                    int maskr = (ldu8(r + ADPCMA.pan) & 1) != 0 ? -1 : 0;
                    if ((ld32(this_ + OPNABase.rhythmmask_) & 1 << i) != 0) {
                        maskr = 0;
                        maskl = maskr;
                    }
                    int db = Fmgen_misc_h.Limit(lds8(this_ + OPNB.adpcmatl) + ld32(this_ + OPNB.adpcmatvol) + lds8(r + ADPCMA.level) + ld32(r + ADPCMA.volume), 127, -31);
                    int vol = ld32(FM_OPNABase_tltable + ((1 << 7) / 4 + (db << 7 - 7)) * 4) >> 4;
                    int dest = buffer;
                    for (; dest < limit; dest += 8) {
                        st32(r + ADPCMA.step, ld32(r + ADPCMA.step) + ld32(this_ + OPNB.adpcmastep));
                        if (Integer.compareUnsigned(ld32(r + ADPCMA.pos), ld32(r + ADPCMA.stop)) >= 0) {
                            Fn.V_II(ld32(ld32(this_) + 0)).call(this_, 0x100 << i);
                            st8(this_ + OPNB.adpcmakey, ldu8(this_ + OPNB.adpcmakey) & ~(1 << i));
                            break;
                        }
                        for (; Integer.compareUnsigned(ld32(r + ADPCMA.step), 0x10000) > 0; st32(r + ADPCMA.step, ld32(r + ADPCMA.step) - 0x10000)) {
                            int data = 0;
                            if ((ld32(r + ADPCMA.pos) & 1) == 0) {
                                st32(r + ADPCMA.nibble, ldu8(ld32(this_ + OPNB.adpcmabuf) + (ld32(r + ADPCMA.pos) >>> 1)));
                                data = ld32(r + ADPCMA.nibble) >>> 4;
                            } else {
                                data = ld32(r + ADPCMA.nibble) & 0x0f;
                            }
                            st32(r + ADPCMA.pos, ld32(r + ADPCMA.pos) + 1);
                            st32(r + ADPCMA.adpcmx, ld32(r + ADPCMA.adpcmx) + ld32(FM_OPNB_jedi_table + (ld32(r + ADPCMA.adpcmd) + data) * 4));
                            st32(r + ADPCMA.adpcmx, Fmgen_misc_h.Limit(ld32(r + ADPCMA.adpcmx), 2048 * 3 - 1, -2048 * 3));
                            st32(r + ADPCMA.adpcmd, ld32(r + ADPCMA.adpcmd) + ld32(ADPCMAMix_decode_tableA1 + data * 4));
                            st32(r + ADPCMA.adpcmd, Fmgen_misc_h.Limit(ld32(r + ADPCMA.adpcmd), 48 * 16, 0));
                        }
                        int sample = ld32(r + ADPCMA.adpcmx) * vol >> 10;
                        Fmgen_fmgeninl_h.FM_StoreSample(dest, sample & maskl);
                        Fmgen_fmgeninl_h.FM_StoreSample(dest + 4, sample & maskr);
                    }
                }
            }
        }
    }

    /**
     * 音量設定
     */
    public static void FM_OPNB_SetVolumeADPCMATotal(int this_, int db) {
        db = Fmgen_misc_h.Min(db, 20);
        st32(this_ + OPNB.adpcmatvol, -(db * 2 / 3));
    }

    public static void FM_OPNB_SetVolumeADPCMA(int this_, int index, int db) {
        db = Fmgen_misc_h.Min(db, 20);
        st32(this_ + OPNB.adpcma + index * ADPCMA.SIZEOF + ADPCMA.volume, -(db * 2 / 3));
    }

    public static void FM_OPNB_SetVolumeADPCMB(int this_, int db) {
        db = Fmgen_misc_h.Min(db, 20);
        if (db > -192) {
            st32(this_ + OPNABase.adpcmvol, (int) (65536.0 * Libc.pow((double) 10, (double) db / 40.0)));
        } else {
            st32(this_ + OPNABase.adpcmvol, 0);
        }
    }

    public static void FM_OPNB_DataSave(int this_, int data, int adpcmadata) {
        FM_OPNABase_DataSave(this_, data + OPNBData.opnabase);
        if (ld32(this_ + OPNB.adpcmasize) != 0) {
            adpcmadata = Libc.malloc(ld32(this_ + OPNB.adpcmasize));
            Libc.memcpy(adpcmadata, ld32(this_ + OPNB.adpcmabuf), ld32(this_ + OPNB.adpcmasize));
        }
        st32(data + OPNBData.adpcmasize, ld32(this_ + OPNB.adpcmasize));
        Libc.memcpy(data + OPNBData.adpcma, this_ + OPNB.adpcma, ADPCMA.SIZEOF * 6);
        st8(data + OPNBData.adpcmatl, lds8(this_ + OPNB.adpcmatl));
        st32(data + OPNBData.adpcmatvol, ld32(this_ + OPNB.adpcmatvol));
        st8(data + OPNBData.adpcmakey, ldu8(this_ + OPNB.adpcmakey));
        st32(data + OPNBData.adpcmastep, ld32(this_ + OPNB.adpcmastep));
        Libc.memcpy(data + OPNBData.adpcmareg, this_ + OPNB.adpcmareg, 32);
        for (int i = 0; i < 6; i++) {
            Fmgen_fmgen.FM_Channel4_DataSave(this_ + OPNB.ch + i * Channel4.SIZEOF, data + OPNBData.ch + i * Channel4Data.SIZEOF);
        }
    }

    public static void FM_OPNB_DataLoad(int this_, int data, int adpcmadata) {
        FM_OPNABase_DataLoad(this_, data + OPNBData.opnabase);
        if (ld32(data + OPNBData.adpcmasize) != 0) {
            st32(this_ + OPNB.adpcmabuf, Libc.malloc(ld32(data + OPNBData.adpcmasize)));
            Libc.memcpy(ld32(this_ + OPNB.adpcmabuf), adpcmadata, ld32(data + OPNBData.adpcmasize));
        }
        st32(this_ + OPNB.adpcmasize, ld32(data + OPNBData.adpcmasize));
        Libc.memcpy(this_ + OPNB.adpcma, data + OPNBData.adpcma, ADPCMA.SIZEOF * 6);
        st8(this_ + OPNB.adpcmatl, lds8(data + OPNBData.adpcmatl));
        st32(this_ + OPNB.adpcmatvol, ld32(data + OPNBData.adpcmatvol));
        st8(this_ + OPNB.adpcmakey, ldu8(data + OPNBData.adpcmakey));
        st32(this_ + OPNB.adpcmastep, ld32(data + OPNBData.adpcmastep));
        Libc.memcpy(this_ + OPNB.adpcmareg, data + OPNBData.adpcmareg, 32);
        for (int i = 0; i < 6; i++) {
            Fmgen_fmgen.FM_Channel4_DataLoad(this_ + OPNB.ch + i * Channel4.SIZEOF, data + OPNBData.ch + i * Channel4Data.SIZEOF);
        }
        st32(this_ + OPNBase.csmch, this_ + OPNB.ch + 2 * Channel4.SIZEOF);
    }

    /**
     * 合成
     * in:		buffer		合成先
     * nsamples	合成サンプル数
     */
    public static void FM_OPNB_Mix(int this_, int buffer, int nsamples) {
        FM_OPNABase_FMMix(this_, buffer, nsamples);
        Fmgen_psg.PSG_Mix(this_ + OPNBase.psg, buffer, nsamples);
        FM_OPNABase_ADPCMBMix(this_, buffer, nsamples);
        FM_OPNB_ADPCMAMix(this_, buffer, nsamples);
    }
}

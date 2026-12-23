// ported from np2kai: sound/fmgen/fmgen_opm.cpp

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.Channel4;
import vavi.apps.np2kai2.struct.Channel4Data;
import vavi.apps.np2kai2.struct.OPM;
import vavi.apps.np2kai2.struct.OPMData;
import vavi.apps.np2kai2.struct.Operator;
import vavi.apps.np2kai2.struct.Timer;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_opm.cpp
 */
@SuppressWarnings("unused")
public final class Fmgen_opm {

    private Fmgen_opm() {}

    public static final int FM_OPM_amtable = alloc(8192, 4);
    public static final int FM_OPM_pmtable = alloc(8192, 4);
    public static final int vt_Timer = alloc(12, 4);
    public static final int vt_OPM = alloc(16, 4);
    public static final int SetParameter_sltable = alloc(16, 4);
    public static final int SetParameter_slottable = alloc(4, 4);

    public static final int fp_FM_OPM_ResetStatus = fn((Fn.V_II) Fmgen_opm::FM_OPM_ResetStatus);
    public static final int fp_FM_OPM_SetStatus = fn((Fn.V_II) Fmgen_opm::FM_OPM_SetStatus);
    public static final int fp_FM_OPM_TimerA = fn((Fn.V_I) Fmgen_opm::FM_OPM_TimerA);

    /** initial values of the static data */
    public static void init_() {
        load(FM_OPM_amtable, "Fmgen_opm.FM_OPM_amtable.bin", 8192);
        init32(vt_Timer, 0, 0, Fmgen_fmtimer_h.fp_FM_Timer_TimerA);
        init32(vt_OPM, fp_FM_OPM_SetStatus, fp_FM_OPM_ResetStatus, fp_FM_OPM_TimerA, Fmgen_opm_h.fp_FM_OPM_Intr);
        init8(SetParameter_sltable, 0, 4, 8, 12, 16, 20, 24, 28, 32, 36, 40, 44, 48, 52, 56, 124);
        init8(SetParameter_slottable, 0, 2, 1, 3);
    }

    /**
     * 構築
     */
    public static void FM_OPM_OPM(int this_) {
        Fmgen_fmtimer_h.FM_Timer_Timer(this_);
        st32(this_, vt_OPM);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPM.ch);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPM.ch + 1 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPM.ch + 2 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPM.ch + 3 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPM.ch + 4 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPM.ch + 5 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPM.ch + 6 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Channel4_Channel4(this_ + OPM.ch + 7 * Channel4.SIZEOF);
        Fmgen_fmgen.FM_Chip_Chip(this_ + OPM.chip);
        st32(this_ + OPM.lfo_count_, 0);
        st32(this_ + OPM.lfo_count_prev_, ~0);
        FM_OPM_BuildLFOTable();
        for (int i = 0; i < 8; i++) {
            Fmgen_fmgeninl_h.FM_Channel4_SetChip(this_ + OPM.ch + i * Channel4.SIZEOF, this_ + OPM.chip);
            Fmgen_fmgeninl_h.FM_Channel4_SetType(this_ + OPM.ch + i * Channel4.SIZEOF, Fmgen_fmgen_h.typeM);
        }
    }

    public static int FM_OPM_OPM_new(int this_) {
        FM_OPM_OPM(this_);
        return this_;
    }

    /**
     * 初期化
     */
    public static int FM_OPM_Init(int this_, int c, int rf, int ip) {
        if (FM_OPM_SetRate(this_, c, rf, ip) == 0) {
            return 0;
        }
        FM_OPM_Reset(this_);
        FM_OPM_SetVolume(this_, 0);
        FM_OPM_SetChannelMask(this_, 0);
        return 1;
    }

    /**
     * 再設定
     */
    public static int FM_OPM_SetRate(int this_, int c, int r, int arg2) {
        st32(this_ + OPM.clock, c);
        st32(this_ + OPM.pcmrate, r);
        st32(this_ + OPM.rate, r);
        FM_OPM_RebuildTimeTable(this_);
        return 1;
    }

    /**
     * チャンネルマスクの設定
     */
    public static void FM_OPM_SetChannelMask(int this_, int mask) {
        for (int i = 0; i < 8; i++) {
            Fmgen_fmgeninl_h.FM_Channel4_Mute(this_ + OPM.ch + i * Channel4.SIZEOF, (mask & 1 << i) != 0 ? 1 : 0);
        }
    }

    /**
     * リセット
     */
    public static void FM_OPM_Reset(int this_) {
        int i = 0;
        for (i = 0x0; i < 0x100; i++) {
            FM_OPM_SetReg(this_, i, 0);
        }
        FM_OPM_SetReg(this_, 0x19, 0x80);
        Fmgen_fmtimer_h.FM_Timer_Reset(this_);
        st8(this_ + OPM.status, 0);
        st32(this_ + OPM.noise, 12345);
        st32(this_ + OPM.noisecount, 0);
        for (i = 0; i < 8; i++) {
            Fmgen_fmgen.FM_Channel4_Reset(this_ + OPM.ch + i * Channel4.SIZEOF);
        }
    }

    /**
     * 設定に依存するテーブルの作成
     */
    public static void FM_OPM_RebuildTimeTable(int this_) {
        int fmclock = Integer.divideUnsigned(ld32(this_ + OPM.clock), 64);
        st32(this_ + OPM.rateratio, Integer.divideUnsigned((fmclock << 7) + Integer.divideUnsigned(ld32(this_ + OPM.rate), 2), ld32(this_ + OPM.rate)));
        Fmgen_fmtimer.FM_Timer_SetTimerBase(this_, fmclock);
        // FM::MakeTimeTable(rateratio);
        Fmgen_fmgen.FM_Chip_SetRatio(this_ + OPM.chip, ld32(this_ + OPM.rateratio));
    }

    /**
     * タイマー A 発生時イベント (CSM)
     */
    public static void FM_OPM_TimerA(int this_) {
        if ((ldu8(this_ + Timer.regtc) & 0x80) != 0) {
            for (int i = 0; i < 8; i++) {
                Fmgen_fmgen.FM_Channel4_KeyControl(this_ + OPM.ch + i * Channel4.SIZEOF, 0);
                Fmgen_fmgen.FM_Channel4_KeyControl(this_ + OPM.ch + i * Channel4.SIZEOF, 0xf);
            }
        }
    }

    /**
     * 音量設定
     */
    public static void FM_OPM_SetVolume(int this_, int db) {
        db = Fmgen_misc_h.Min(db, 20);
        if (db > -192) {
            st32(this_ + OPM.fmvolume, (int) (16384.0 * Libc.pow((double) 10, (double) db / 40.0)));
        } else {
            st32(this_ + OPM.fmvolume, 0);
        }
    }

    /**
     * ステータスフラグ設定
     */
    public static void FM_OPM_SetStatus(int this_, int bits) {
        if ((ldu8(this_ + OPM.status) & bits) == 0) {
            st8(this_ + OPM.status, (ldu8(this_ + OPM.status) | bits) & 0xff);
            Fn.V_II(ld32(ld32(this_) + 12)).call(this_, 1);
        }
    }

    /**
     * ステータスフラグ解除
     */
    public static void FM_OPM_ResetStatus(int this_, int bits) {
        if ((ldu8(this_ + OPM.status) & bits) != 0) {
            st8(this_ + OPM.status, ldu8(this_ + OPM.status) & ~bits);
            if (ldu8(this_ + OPM.status) == 0) {
                Fn.V_II(ld32(ld32(this_) + 12)).call(this_, 0);
            }
        }
    }

    /**
     * レジスタアレイにデータを設定
     */
    public static void FM_OPM_SetReg(int this_, int addr, int data) {
        if (Integer.compareUnsigned(addr, 0x100) >= 0) {
            return;
        }
        int c = addr & 7;
        switch (addr & 0xff) {
        case 0x01:
            if ((data & 2) != 0) {
                st32(this_ + OPM.lfo_count_, 0);
                st32(this_ + OPM.lfo_count_prev_, ~0);
            }
            st8(this_ + OPM.reg01, data & 0xff);
            break;
        case 0x08:
            if ((ldu8(this_ + Timer.regtc) & 0x80) == 0) {
                Fmgen_fmgen.FM_Channel4_KeyControl(this_ + OPM.ch + (data & 7) * Channel4.SIZEOF, data >>> 3);
            } else {
                c = data & 7;
                if ((data & 0x08) == 0) {
                    Fmgen_fmgeninl_h.FM_Operator_KeyOff(this_ + OPM.ch + c * Channel4.SIZEOF + Channel4.op);
                }
                if ((data & 0x10) == 0) {
                    Fmgen_fmgeninl_h.FM_Operator_KeyOff(this_ + OPM.ch + c * Channel4.SIZEOF + Channel4.op + 1 * Operator.SIZEOF);
                }
                if ((data & 0x20) == 0) {
                    Fmgen_fmgeninl_h.FM_Operator_KeyOff(this_ + OPM.ch + c * Channel4.SIZEOF + Channel4.op + 2 * Operator.SIZEOF);
                }
                if ((data & 0x40) == 0) {
                    Fmgen_fmgeninl_h.FM_Operator_KeyOff(this_ + OPM.ch + c * Channel4.SIZEOF + Channel4.op + 3 * Operator.SIZEOF);
                }
            }
            break;
        case 0x10:
        case 0x11:
            Fmgen_fmtimer.FM_Timer_SetTimerA(this_, addr, data);
            break;
        case 0x12:
            Fmgen_fmtimer.FM_Timer_SetTimerB(this_, data);
            break;
        case 0x14:
            Fmgen_fmtimer.FM_Timer_SetTimerControl(this_, data);
            break;
        case 0x18:
            st8(this_ + OPM.lfofreq, data & 0xff);
            st32(this_ + OPM.lfo_count_diff_, Integer.divideUnsigned(ld32(this_ + OPM.rateratio) * (16 + (ldu8(this_ + OPM.lfofreq) & 15) << 16 - 4 - 7), 1 << 15 - (ldu8(this_ + OPM.lfofreq) >> 4)));
            break;
        case 0x19:
            st32((data & 0x80) != 0 ? this_ + OPM.pmd : this_ + OPM.amd, data & 0x7f);
            break;
        case 0x1b:
            st32(this_ + OPM.lfowaveform, data & 3);
            break;
            // RL, FB, Connect
        case 0x20:
        case 0x21:
        case 0x22:
        case 0x23:
        case 0x24:
        case 0x25:
        case 0x26:
        case 0x27:
            Fmgen_fmgeninl_h.FM_Channel4_SetFB(this_ + OPM.ch + c * Channel4.SIZEOF, data >>> 3 & 7);
            Fmgen_fmgen.FM_Channel4_SetAlgorithm(this_ + OPM.ch + c * Channel4.SIZEOF, data & 7);
            st8(this_ + OPM.pan + c, data >>> 6 & 3);
            break;
            // KC
        case 0x28:
        case 0x29:
        case 0x2a:
        case 0x2b:
        case 0x2c:
        case 0x2d:
        case 0x2e:
        case 0x2f:
            st8(this_ + OPM.kc + c, data & 0xff);
            Fmgen_fmgen.FM_Channel4_SetKCKF(this_ + OPM.ch + c * Channel4.SIZEOF, ldu8(this_ + OPM.kc + c), ldu8(this_ + OPM.kf + c));
            break;
            // KF
        case 0x30:
        case 0x31:
        case 0x32:
        case 0x33:
        case 0x34:
        case 0x35:
        case 0x36:
        case 0x37:
            st8(this_ + OPM.kf + c, data >>> 2 & 0xff);
            Fmgen_fmgen.FM_Channel4_SetKCKF(this_ + OPM.ch + c * Channel4.SIZEOF, ldu8(this_ + OPM.kc + c), ldu8(this_ + OPM.kf + c));
            break;
            // PMS, AMS
        case 0x38:
        case 0x39:
        case 0x3a:
        case 0x3b:
        case 0x3c:
        case 0x3d:
        case 0x3e:
        case 0x3f:
            Fmgen_fmgeninl_h.FM_Channel4_SetMS(this_ + OPM.ch + c * Channel4.SIZEOF, data << 4 | data >>> 4);
            break;
        case 0x0f:
            st32(this_ + OPM.noisedelta, data);
            st32(this_ + OPM.noisecount, 0);
            break;
        default:
            if (Integer.compareUnsigned(addr, 0x40) >= 0) {
                FM_OPM_SetParameter(this_, addr, data);
            }
            break;
        }
    }

    /**
     * パラメータセット
     */
    public static void FM_OPM_SetParameter(int this_, int addr, int data) {
        int slot = ldu8(SetParameter_slottable + (addr >>> 3 & 3));
        int op = this_ + OPM.ch + (addr & 7) * Channel4.SIZEOF + Channel4.op + slot * Operator.SIZEOF;
        switch (addr >>> 5 & 7) {
        case 2:
            Fmgen_fmgeninl_h.FM_Operator_SetDT(op, data >>> 4 & 0x07);
            Fmgen_fmgeninl_h.FM_Operator_SetMULTI(op, data & 0x0f);
            break;
        case 3:
            Fmgen_fmgeninl_h.FM_Operator_SetTL(op, data & 0x7f, (ldu8(this_ + Timer.regtc) & 0x80) != 0 ? 1 : 0);
            break;
        case 4:
            Fmgen_fmgeninl_h.FM_Operator_SetKS(op, data >>> 6 & 3);
            Fmgen_fmgeninl_h.FM_Operator_SetAR(op, (data & 0x1f) * 2);
            break;
        case 5:
            Fmgen_fmgeninl_h.FM_Operator_SetDR(op, (data & 0x1f) * 2);
            Fmgen_fmgeninl_h.FM_Operator_SetAMON(op, (data & 0x80) != 0 ? 1 : 0);
            break;
        case 6:
            Fmgen_fmgeninl_h.FM_Operator_SetSR(op, (data & 0x1f) * 2);
            Fmgen_fmgeninl_h.FM_Operator_SetDT2(op, data >>> 6 & 3);
            break;
        case 7:
            Fmgen_fmgeninl_h.FM_Operator_SetSL(op, ldu8(SetParameter_sltable + (data >>> 4 & 15)));
            Fmgen_fmgeninl_h.FM_Operator_SetRR(op, (data & 0x0f) * 4 + 2);
            break;
        }
    }

    public static void FM_OPM_BuildLFOTable() {
        if (ld32(FM_OPM_amtable) != -1) {
            return;
        }
        for (int type = 0; type < 4; type++) {
            int r = 0;
            for (int c = 0; c < Fmgen_opm_h.OPM_LFOENTS; c++) {
                int a = 0;
                int p = 0;
                switch (type) {
                case 0:
                    p = (c + 0x100 & 0x1ff) / 2 - 0x80;
                    a = 0xff - c / 2;
                    break;
                case 1:
                    a = c < 0x100 ? 0xff : 0;
                    p = c < 0x100 ? 0x7f : -0x80;
                    break;
                case 2:
                    p = c + 0x80 & 0x1ff;
                    p = p < 0x100 ? p - 0x80 : 0x17f - p;
                    a = c < 0x100 ? 0xff - c : c - 0x100;
                    break;
                case 3:
                    if ((c & 3) == 0) {
                        r = Libc.rand() / 17 & 0xff;
                    }
                    a = r;
                    p = r - 0x80;
                    break;
                }
                st32(FM_OPM_amtable + type * 2048 + c * 4, a);
                st32(FM_OPM_pmtable + type * 2048 + c * 4, -p - 1);
            }
        }
    }

    public static void FM_OPM_LFO(int this_) {
        if (ld32(this_ + OPM.lfowaveform) != 3) {
            // if ((lfo_count_ ^ lfo_count_prev_) & ~((1 << 15) - 1))
            {
                int c = ld32(this_ + OPM.lfo_count_) >>> 15 & 0x1fe;
                // fprintf(stderr, "%.8x %.2x\n", lfo_count_, c);
                Fmgen_fmgeninl_h.FM_Chip_SetPML(this_ + OPM.chip, Integer.divideUnsigned(ld32(FM_OPM_pmtable + ld32(this_ + OPM.lfowaveform) * 2048 + c * 4) * ld32(this_ + OPM.pmd), 128) + 0x80);
                Fmgen_fmgeninl_h.FM_Chip_SetAML(this_ + OPM.chip, Integer.divideUnsigned(ld32(FM_OPM_amtable + ld32(this_ + OPM.lfowaveform) * 2048 + c * 4) * ld32(this_ + OPM.amd), 128));
            }
        } else {
            if (((ld32(this_ + OPM.lfo_count_) ^ ld32(this_ + OPM.lfo_count_prev_)) & ~((1 << 17) - 1)) != 0) {
                int c = Libc.rand() / 17 & 0xff;
                Fmgen_fmgeninl_h.FM_Chip_SetPML(this_ + OPM.chip, Integer.divideUnsigned((c - 0x80) * ld32(this_ + OPM.pmd), 128) + 0x80);
                Fmgen_fmgeninl_h.FM_Chip_SetAML(this_ + OPM.chip, Integer.divideUnsigned(c * ld32(this_ + OPM.amd), 128));
            }
        }
        st32(this_ + OPM.lfo_count_prev_, ld32(this_ + OPM.lfo_count_));
        st32(this_ + OPM.lfo_step_, ld32(this_ + OPM.lfo_step_) + 1);
        if ((ld32(this_ + OPM.lfo_step_) & 7) == 0) {
            st32(this_ + OPM.lfo_count_, ld32(this_ + OPM.lfo_count_) + ld32(this_ + OPM.lfo_count_diff_));
        }
    }

    public static int FM_OPM_Noise(int this_) {
        st32(this_ + OPM.noisecount, ld32(this_ + OPM.noisecount) + 2 * ld32(this_ + OPM.rateratio));
        if (ld32(this_ + OPM.noisecount) >= 32 << 7) {
            int n = 32 - (ld32(this_ + OPM.noisedelta) & 0x1f);
            if (n == 1) {
                n = 2;
            }
            st32(this_ + OPM.noisecount, ld32(this_ + OPM.noisecount) - (n << 7));
            if ((ld32(this_ + OPM.noisedelta) & 0x1f) == 0x1f) {
                st32(this_ + OPM.noisecount, ld32(this_ + OPM.noisecount) - 7);
            }
            st32(this_ + OPM.noise, ld32(this_ + OPM.noise) >>> 1 ^ ((ld32(this_ + OPM.noise) & 1) != 0 ? 0x8408 : 0));
        }
        return ld32(this_ + OPM.noise);
    }

    /**
     * 合成の一部
     */
    public static void FM_OPM_MixSub(int this_, int activech, int idest) {
        if ((activech & 0x4000) != 0) {
            st32(ld32(idest), Fmgen_fmgen.FM_Channel4_Calc(this_ + OPM.ch));
        }
        if ((activech & 0x1000) != 0) {
            st32(ld32(idest + 4), ld32(ld32(idest + 4)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPM.ch + 1 * Channel4.SIZEOF));
        }
        if ((activech & 0x0400) != 0) {
            st32(ld32(idest + 8), ld32(ld32(idest + 8)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPM.ch + 2 * Channel4.SIZEOF));
        }
        if ((activech & 0x0100) != 0) {
            st32(ld32(idest + 12), ld32(ld32(idest + 12)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPM.ch + 3 * Channel4.SIZEOF));
        }
        if ((activech & 0x0040) != 0) {
            st32(ld32(idest + 16), ld32(ld32(idest + 16)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPM.ch + 4 * Channel4.SIZEOF));
        }
        if ((activech & 0x0010) != 0) {
            st32(ld32(idest + 20), ld32(ld32(idest + 20)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPM.ch + 5 * Channel4.SIZEOF));
        }
        if ((activech & 0x0004) != 0) {
            st32(ld32(idest + 24), ld32(ld32(idest + 24)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPM.ch + 6 * Channel4.SIZEOF));
        }
        if ((activech & 0x0001) != 0) {
            if ((ld32(this_ + OPM.noisedelta) & 0x80) != 0) {
                st32(ld32(idest + 28), ld32(ld32(idest + 28)) + Fmgen_fmgen.FM_Channel4_CalcN(this_ + OPM.ch + 7 * Channel4.SIZEOF, FM_OPM_Noise(this_)));
            } else {
                st32(ld32(idest + 28), ld32(ld32(idest + 28)) + Fmgen_fmgen.FM_Channel4_Calc(this_ + OPM.ch + 7 * Channel4.SIZEOF));
            }
        }
    }

    public static void FM_OPM_MixSubL(int this_, int activech, int idest) {
        if ((activech & 0x4000) != 0) {
            st32(ld32(idest), Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPM.ch));
        }
        if ((activech & 0x1000) != 0) {
            st32(ld32(idest + 4), ld32(ld32(idest + 4)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPM.ch + 1 * Channel4.SIZEOF));
        }
        if ((activech & 0x0400) != 0) {
            st32(ld32(idest + 8), ld32(ld32(idest + 8)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPM.ch + 2 * Channel4.SIZEOF));
        }
        if ((activech & 0x0100) != 0) {
            st32(ld32(idest + 12), ld32(ld32(idest + 12)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPM.ch + 3 * Channel4.SIZEOF));
        }
        if ((activech & 0x0040) != 0) {
            st32(ld32(idest + 16), ld32(ld32(idest + 16)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPM.ch + 4 * Channel4.SIZEOF));
        }
        if ((activech & 0x0010) != 0) {
            st32(ld32(idest + 20), ld32(ld32(idest + 20)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPM.ch + 5 * Channel4.SIZEOF));
        }
        if ((activech & 0x0004) != 0) {
            st32(ld32(idest + 24), ld32(ld32(idest + 24)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPM.ch + 6 * Channel4.SIZEOF));
        }
        if ((activech & 0x0001) != 0) {
            if ((ld32(this_ + OPM.noisedelta) & 0x80) != 0) {
                st32(ld32(idest + 28), ld32(ld32(idest + 28)) + Fmgen_fmgen.FM_Channel4_CalcLN(this_ + OPM.ch + 7 * Channel4.SIZEOF, FM_OPM_Noise(this_)));
            } else {
                st32(ld32(idest + 28), ld32(ld32(idest + 28)) + Fmgen_fmgen.FM_Channel4_CalcL(this_ + OPM.ch + 7 * Channel4.SIZEOF));
            }
        }
    }

    /**
     * 合成 (stereo)
     */
    public static void FM_OPM_Mix(int this_, int buffer, int nsamples) {
        final int fp = enter(64);
        // #define IStoSample(s)	((s * fmvolume) >> 14)
        // odd bits - active, even bits - lfo
        int activech = 0;
        for (int i = 0; i < 8; i++) {
            activech = activech << 2 | Fmgen_fmgen.FM_Channel4_Prepare(this_ + OPM.ch + i * Channel4.SIZEOF);
        }
        if ((activech & 0x5555) != 0) {
            // LFO 波形初期化ビット = 1 ならば LFO はかからない?
            if ((ldu8(this_ + OPM.reg01) & 0x02) != 0) {
                activech &= 0x5555;
            }
            // Mix
            final int ibuf = fp + 0;
            final int idest = fp + 32;
            st32(idest, ibuf + ldu8(this_ + OPM.pan) * 4);
            st32(idest + 4, ibuf + ldu8(this_ + OPM.pan + 1) * 4);
            st32(idest + 8, ibuf + ldu8(this_ + OPM.pan + 2) * 4);
            st32(idest + 12, ibuf + ldu8(this_ + OPM.pan + 3) * 4);
            st32(idest + 16, ibuf + ldu8(this_ + OPM.pan + 4) * 4);
            st32(idest + 20, ibuf + ldu8(this_ + OPM.pan + 5) * 4);
            st32(idest + 24, ibuf + ldu8(this_ + OPM.pan + 6) * 4);
            st32(idest + 28, ibuf + ldu8(this_ + OPM.pan + 7) * 4);
            int limit = buffer + nsamples * 2 * 4;
            for (int dest = buffer; dest < limit; dest += 8) {
                st32(ibuf + 4, ld32(st32a(ibuf + 8, ld32(st32a(ibuf + 12, 0)))));
                if ((activech & 0xaaaa) != 0) {
                    FM_OPM_LFO(this_);
                    FM_OPM_MixSubL(this_, activech, idest);
                } else {
                    FM_OPM_LFO(this_);
                    FM_OPM_MixSub(this_, activech, idest);
                }
                Fmgen_fmgeninl_h.FM_StoreSample(dest, Fmgen_misc_h.Limit(ld32(ibuf + 4) + ld32(ibuf + 12), 0xffff, -0x10000) * ld32(this_ + OPM.fmvolume) >> 14);
                Fmgen_fmgeninl_h.FM_StoreSample(dest + 4, Fmgen_misc_h.Limit(ld32(ibuf + 8) + ld32(ibuf + 12), 0xffff, -0x10000) * ld32(this_ + OPM.fmvolume) >> 14);
            }
        }
        leave(fp + 64);
    }

    public static void FM_OPM_DataSave(int this_, int data) {
        Fmgen_fmtimer.FM_Timer_DataSave(this_, data + OPMData.timer);
        st32(data + OPMData.fmvolume, ld32(this_ + OPM.fmvolume));
        st32(data + OPMData.clock, ld32(this_ + OPM.clock));
        st32(data + OPMData.rate, ld32(this_ + OPM.rate));
        st32(data + OPMData.pcmrate, ld32(this_ + OPM.pcmrate));
        st32(data + OPMData.pmd, ld32(this_ + OPM.pmd));
        st32(data + OPMData.amd, ld32(this_ + OPM.amd));
        st32(data + OPMData.lfocount, ld32(this_ + OPM.lfocount));
        st32(data + OPMData.lfodcount, ld32(this_ + OPM.lfodcount));
        st32(data + OPMData.lfo_count_, ld32(this_ + OPM.lfo_count_));
        st32(data + OPMData.lfo_count_diff_, ld32(this_ + OPM.lfo_count_diff_));
        st32(data + OPMData.lfo_step_, ld32(this_ + OPM.lfo_step_));
        st32(data + OPMData.lfo_count_prev_, ld32(this_ + OPM.lfo_count_prev_));
        st32(data + OPMData.lfowaveform, ld32(this_ + OPM.lfowaveform));
        st32(data + OPMData.rateratio, ld32(this_ + OPM.rateratio));
        st32(data + OPMData.noise, ld32(this_ + OPM.noise));
        st32(data + OPMData.noisecount, ld32(this_ + OPM.noisecount));
        st32(data + OPMData.noisedelta, ld32(this_ + OPM.noisedelta));
        st8(data + OPMData.interpolation, ldu8(this_ + OPM.interpolation));
        st8(data + OPMData.lfofreq, ldu8(this_ + OPM.lfofreq));
        st8(data + OPMData.status, ldu8(this_ + OPM.status));
        st8(data + OPMData.reg01, ldu8(this_ + OPM.reg01));
        Libc.memcpy(data + OPMData.kc, this_ + OPM.kc, 8);
        Libc.memcpy(data + OPMData.kf, this_ + OPM.kf, 8);
        Libc.memcpy(data + OPMData.pan, this_ + OPM.pan, 8);
        for (int i = 0; i < 8; i++) {
            Fmgen_fmgen.FM_Channel4_DataSave(this_ + OPM.ch + i * Channel4.SIZEOF, data + OPMData.ch + i * Channel4Data.SIZEOF);
        }
        Fmgen_fmgen.FM_Chip_DataSave(this_ + OPM.chip, data + OPMData.chip);
    }

    public static void FM_OPM_DataLoad(int this_, int data) {
        Fmgen_fmtimer.FM_Timer_DataLoad(this_, data + OPMData.timer);
        st32(this_ + OPM.fmvolume, ld32(data + OPMData.fmvolume));
        st32(this_ + OPM.clock, ld32(data + OPMData.clock));
        st32(this_ + OPM.rate, ld32(data + OPMData.rate));
        st32(this_ + OPM.pcmrate, ld32(data + OPMData.pcmrate));
        st32(this_ + OPM.pmd, ld32(data + OPMData.pmd));
        st32(this_ + OPM.amd, ld32(data + OPMData.amd));
        st32(this_ + OPM.lfocount, ld32(data + OPMData.lfocount));
        st32(this_ + OPM.lfodcount, ld32(data + OPMData.lfodcount));
        st32(this_ + OPM.lfo_count_, ld32(data + OPMData.lfo_count_));
        st32(this_ + OPM.lfo_count_diff_, ld32(data + OPMData.lfo_count_diff_));
        st32(this_ + OPM.lfo_step_, ld32(data + OPMData.lfo_step_));
        st32(this_ + OPM.lfo_count_prev_, ld32(data + OPMData.lfo_count_prev_));
        st32(this_ + OPM.lfowaveform, ld32(data + OPMData.lfowaveform));
        st32(this_ + OPM.rateratio, ld32(data + OPMData.rateratio));
        st32(this_ + OPM.noise, ld32(data + OPMData.noise));
        st32(this_ + OPM.noisecount, ld32(data + OPMData.noisecount));
        st32(this_ + OPM.noisedelta, ld32(data + OPMData.noisedelta));
        st8(this_ + OPM.interpolation, ldu8(data + OPMData.interpolation));
        st8(this_ + OPM.lfofreq, ldu8(data + OPMData.lfofreq));
        st8(this_ + OPM.status, ldu8(data + OPMData.status));
        st8(this_ + OPM.reg01, ldu8(data + OPMData.reg01));
        Libc.memcpy(this_ + OPM.kc, data + OPMData.kc, 8);
        Libc.memcpy(this_ + OPM.kf, data + OPMData.kf, 8);
        Libc.memcpy(this_ + OPM.pan, data + OPMData.pan, 8);
        for (int i = 0; i < 8; i++) {
            Fmgen_fmgen.FM_Channel4_DataLoad(this_ + OPM.ch + i * Channel4.SIZEOF, data + OPMData.ch + i * Channel4Data.SIZEOF);
        }
        Fmgen_fmgen.FM_Chip_DataLoad(this_ + OPM.chip, data + OPMData.chip);
    }
}

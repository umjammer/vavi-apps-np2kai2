// ported from np2kai: sound/fmgen/fmgen_fmgeninl.h

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.struct.Channel4;
import vavi.apps.np2kai2.struct.Chip;
import vavi.apps.np2kai2.struct.Operator;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_fmgeninl.h
 */
@SuppressWarnings("unused")
public final class Fmgen_fmgeninl_h {

    private Fmgen_fmgeninl_h() {}

    /**
     * Operator
     * フィードバックバッファをクリア
     */
    public static void FM_Operator_ResetFB(int this_) {
        st32(this_ + Operator.out_, ld32(st32a(this_ + Operator.out2_, 0)));
    }

    /**
     * キーオン
     */
    public static void FM_Operator_KeyOn(int this_) {
        if (ldu8(this_ + Operator.keyon_) == 0) {
            st8(this_ + Operator.keyon_, 1);
            if (ld32(this_ + Operator.eg_phase_) == Fmgen_fmgen_h.off || ld32(this_ + Operator.eg_phase_) == Fmgen_fmgen_h.release) {
                st32(this_ + Operator.ssg_phase_, -1);
                Fmgen_fmgen.FM_Operator_ShiftPhase(this_, Fmgen_fmgen_h.attack);
                Fmgen_fmgen.FM_Operator_EGUpdate(this_);
                st32(this_ + Operator.in2_, ld32(st32a(this_ + Operator.out_, ld32(st32a(this_ + Operator.out2_, 0)))));
                st32(this_ + Operator.pg_count_, 0);
            }
        }
    }

    /**
     * キーオフ
     */
    public static void FM_Operator_KeyOff(int this_) {
        if (ldu8(this_ + Operator.keyon_) != 0) {
            st8(this_ + Operator.keyon_, 0);
            Fmgen_fmgen.FM_Operator_ShiftPhase(this_, Fmgen_fmgen_h.release);
        }
    }

    /**
     * オペレータは稼働中か？
     */
    public static int FM_Operator_IsOn(int this_) {
        return ld32(this_ + Operator.eg_phase_) - Fmgen_fmgen_h.off;
    }

    /**
     * Detune (0-7)
     */
    public static void FM_Operator_SetDT(int this_, int dt) {
        st32(this_ + Operator.detune_, dt * 0x20);
        st8(this_ + Operator.param_changed_, 1);
    }

    /**
     * DT2 (0-3)
     */
    public static void FM_Operator_SetDT2(int this_, int dt2) {
        st32(this_ + Operator.detune2_, dt2 & 3);
        st8(this_ + Operator.param_changed_, 1);
    }

    /**
     * Multiple (0-15)
     */
    public static void FM_Operator_SetMULTI(int this_, int mul) {
        st32(this_ + Operator.multiple_, mul);
        st8(this_ + Operator.param_changed_, 1);
    }

    /**
     * Total Level (0-127) (0.75dB step)
     */
    public static void FM_Operator_SetTL(int this_, int tl, int csm) {
        if (csm == 0) {
            st32(this_ + Operator.tl_, tl);
            st8(this_ + Operator.param_changed_, 1);
        }
        st32(this_ + Operator.tl_latch_, tl);
    }

    /**
     * Attack Rate (0-63)
     */
    public static void FM_Operator_SetAR(int this_, int ar) {
        st32(this_ + Operator.ar_, ar);
        st8(this_ + Operator.param_changed_, 1);
    }

    /**
     * Decay Rate (0-63)
     */
    public static void FM_Operator_SetDR(int this_, int dr) {
        st32(this_ + Operator.dr_, dr);
        st8(this_ + Operator.param_changed_, 1);
    }

    /**
     * Sustain Rate (0-63)
     */
    public static void FM_Operator_SetSR(int this_, int sr) {
        st32(this_ + Operator.sr_, sr);
        st8(this_ + Operator.param_changed_, 1);
    }

    /**
     * Sustain Level (0-127)
     */
    public static void FM_Operator_SetSL(int this_, int sl) {
        st32(this_ + Operator.sl_, sl);
        st8(this_ + Operator.param_changed_, 1);
    }

    /**
     * Release Rate (0-63)
     */
    public static void FM_Operator_SetRR(int this_, int rr) {
        st32(this_ + Operator.rr_, rr);
        st8(this_ + Operator.param_changed_, 1);
    }

    /**
     * Keyscale (0-3)
     */
    public static void FM_Operator_SetKS(int this_, int ks) {
        st32(this_ + Operator.ks_, ks);
        st8(this_ + Operator.param_changed_, 1);
    }

    /**
     * SSG-type Envelop (0-15)
     */
    public static void FM_Operator_SetSSGEC(int this_, int ssgec) {
        if ((ssgec & 8) != 0) {
            st32(this_ + Operator.ssg_type_, ssgec);
        } else {
            st32(this_ + Operator.ssg_type_, 0);
        }
    }

    public static void FM_Operator_SetAMON(int this_, int amon) {
        st8(this_ + Operator.amon_, amon);
        st8(this_ + Operator.param_changed_, 1);
    }

    public static void FM_Operator_Mute(int this_, int mute) {
        st8(this_ + Operator.mute_, mute);
        st8(this_ + Operator.param_changed_, 1);
    }

    public static void FM_Operator_SetMS(int this_, int ms) {
        st32(this_ + Operator.ms_, ms);
        st8(this_ + Operator.param_changed_, 1);
    }

    /**
     * 4-op Channel
     * オペレータの種類 (LFO) を設定
     */
    public static void FM_Channel4_SetType(int this_, int type) {
        for (int i = 0; i < 4; i++) {
            st32(this_ + Channel4.op + i * Operator.SIZEOF + Operator.type_, type);
        }
    }

    /**
     * セルフ・フィードバックレートの設定 (0-7)
     */
    public static void FM_Channel4_SetFB(int this_, int feedback) {
        st32(this_ + Channel4.fb, ldu8(Fmgen_fmgen.FM_Channel4_fbtable + feedback));
    }

    /**
     * OPNA 系 LFO の設定
     */
    public static void FM_Channel4_SetMS(int this_, int ms) {
        FM_Operator_SetMS(this_ + Channel4.op, ms);
        FM_Operator_SetMS(this_ + Channel4.op + 1 * Operator.SIZEOF, ms);
        FM_Operator_SetMS(this_ + Channel4.op + 2 * Operator.SIZEOF, ms);
        FM_Operator_SetMS(this_ + Channel4.op + 3 * Operator.SIZEOF, ms);
    }

    /**
     * チャンネル・マスク
     */
    public static void FM_Channel4_Mute(int this_, int m) {
        for (int i = 0; i < 4; i++) {
            FM_Operator_Mute(this_ + Channel4.op + i * Operator.SIZEOF, m);
        }
    }

    /**
     * 内部パラメータを再計算
     */
    public static void FM_Channel4_Refresh(int this_) {
        for (int i = 0; i < 4; i++) {
            st8(this_ + Channel4.op + i * Operator.SIZEOF + Operator.param_changed_, 1);
        }
    }

    public static void FM_Channel4_SetChip(int this_, int chip) {
        st32(this_ + Channel4.chip_, chip);
        for (int i = 0; i < 4; i++) {
            Fmgen_fmgen_h.FM_Operator_SetChip(this_ + Channel4.op + i * Operator.SIZEOF, chip);
        }
    }

    public static void FM_StoreSample(int dest, int data) {
        if (4 == 2) {
            st32(dest, Fmgen_misc_h.Limit(ld32(dest) + data, 0x7fff, -0x8000));
        } else {
            st32(dest, ld32(dest) + data);
        }
    }

    /**
     * AM のレベルを設定
     */
    public static void FM_Chip_SetAML(int this_, int l) {
        st32(this_ + Chip.aml_, l & (1 << 8) - 1);
    }

    /**
     * PM のレベルを設定
     */
    public static void FM_Chip_SetPML(int this_, int l) {
        st32(this_ + Chip.pml_, l & (1 << 8) - 1);
    }
}

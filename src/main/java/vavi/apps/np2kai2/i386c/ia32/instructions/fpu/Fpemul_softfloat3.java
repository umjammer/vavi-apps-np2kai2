// ported from np2kai: i386c/ia32/instructions/fpu/fpemul_softfloat3.cpp

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu;

import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Interface;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.i386c.ia32.instructions.Fpu;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_add;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_div;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_eq;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_isSignalingNaN;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_lt;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_mul;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_roundToInt;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_sqrt;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_sub;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_to_f32;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_to_f64;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_to_i16;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_to_i32;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.ExtF80_to_i64;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.F32_to_extF80;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.F64_to_extF80;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.I32_to_extF80;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.I64_to_extF80;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.Softfloat_h;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.Softfloat_state;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.Softfloat_types_h;
import vavi.apps.np2kai2.i386c.ia32.instructions.sse.Sse;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.FPU_PTR;
import vavi.apps.np2kai2.struct.FPU_REGS_S;
import vavi.apps.np2kai2.struct.FPU_STAT_S;
import vavi.apps.np2kai2.struct.FP_REG;
import vavi.apps.np2kai2.struct.FP_REG_anon;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.REG80;
import vavi.apps.np2kai2.struct.XMM_REG;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.sw_float32_t;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fpemul_softfloat3.cpp
 */
@SuppressWarnings("unused")
public final class Fpemul_softfloat3 {

    private Fpemul_softfloat3() {}

    public static final int fp_SF_ESC0 = fn((Fn.V_) Fpemul_softfloat3::SF_ESC0);
    public static final int fp_SF_ESC1 = fn((Fn.V_) Fpemul_softfloat3::SF_ESC1);
    public static final int fp_SF_ESC2 = fn((Fn.V_) Fpemul_softfloat3::SF_ESC2);
    public static final int fp_SF_ESC3 = fn((Fn.V_) Fpemul_softfloat3::SF_ESC3);
    public static final int fp_SF_ESC4 = fn((Fn.V_) Fpemul_softfloat3::SF_ESC4);
    public static final int fp_SF_ESC5 = fn((Fn.V_) Fpemul_softfloat3::SF_ESC5);
    public static final int fp_SF_ESC6 = fn((Fn.V_) Fpemul_softfloat3::SF_ESC6);
    public static final int fp_SF_ESC7 = fn((Fn.V_) Fpemul_softfloat3::SF_ESC7);
    public static final int fp_SF_FPU_FXSAVERSTOR = fn((Fn.V_) Fpemul_softfloat3::SF_FPU_FXSAVERSTOR);

    static final int s_0 = cstr("invalid opcode = %02x\n");
    static final int s_1 = cstr("ESC1: invalid opcode = %02x\n");

    public static void FPU_SetCW(int cword) {
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.control, cword & 0x7FFF);
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.round, cword >> 10 & 3);
        switch (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.round)) {
        case Cpu_h.ROUND_Nearest:
            Softfloat_state.softfloat_roundingMode = Softfloat_h.softfloat_round_near_even;
            break;
        case Cpu_h.ROUND_Down:
            Softfloat_state.softfloat_roundingMode = Softfloat_h.softfloat_round_min;
            break;
        case Cpu_h.ROUND_Up:
            Softfloat_state.softfloat_roundingMode = Softfloat_h.softfloat_round_max;
            break;
        case Cpu_h.ROUND_Chop:
            Softfloat_state.softfloat_roundingMode = Softfloat_h.softfloat_round_minMag;
            break;
        default:
            break;
        }
    }

    /**
     * SoftFloat reports exceptions raised by the current host-side operation.
     * x87 exception flags are sticky, so each operation starts with an empty
     * SoftFloat flag set and merges only newly raised exceptions into the x87
     * status word when it completes.
     */
    public static void FPU_SoftFloatBegin() {
        Softfloat_state.softfloat_exceptionFlags = 0;
    }

    public static void FPU_SoftFloatEnd() {
        int flags = Softfloat_state.softfloat_exceptionFlags & 0xff;
        int result = (flags & Softfloat_h.softfloat_flag_invalid) >> 4 | (flags & Softfloat_h.softfloat_flag_infinite) >> 1 | (flags & Softfloat_h.softfloat_flag_overflow) << 1 | (flags & Softfloat_h.softfloat_flag_underflow) << 3 | (flags & Softfloat_h.softfloat_flag_inexact) << 5;
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | result);
    }

    public static int c_float_to_floatx80(float value, int ret_) {
        final int fp = enter(32);
        final int value_p = fp + 0;
        stf32(value_p, value);
        final int f = fp + 4;
        copy(f, value_p, sw_float32_t.SIZEOF);
        copy(ret_, F32_to_extF80.f32_to_extF80(f, fp + 8), sw_extFloat80_t.SIZEOF);
        leave(fp + 32);
        return ret_;
    }

    public static int c_double_to_floatx80(double value, int ret_) {
        final int fp = enter(32);
        final int value_p = fp + 0;
        stf64(value_p, value);
        final int f = fp + 8;
        copy(f, value_p, sw_float64_t.SIZEOF);
        copy(ret_, F64_to_extF80.f64_to_extF80(f, fp + 16), sw_extFloat80_t.SIZEOF);
        leave(fp + 32);
        return ret_;
    }

    public static int int16_to_floatx80(int value, int ret_) {
        final int fp = enter(16);
        copy(ret_, I32_to_extF80.i32_to_extF80(value, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int int32_to_floatx80(int value, int ret_) {
        final int fp = enter(16);
        copy(ret_, I32_to_extF80.i32_to_extF80(value, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int int64_to_floatx80(long value, int ret_) {
        final int fp = enter(16);
        copy(ret_, I64_to_extF80.i64_to_extF80(value, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static float floatx80_to_c_float(int value) {
        final int fp = enter(16);
        final int f = fp + 0;
        copy(f, ExtF80_to_f32.extF80_to_f32(value, fp + 4), sw_float32_t.SIZEOF);
        return leave(fp + 16, ldf32(f));
    }

    public static double floatx80_to_c_double(int value) {
        final int fp = enter(16);
        final int f = fp + 0;
        copy(f, ExtF80_to_f64.extF80_to_f64(value, fp + 8), sw_float64_t.SIZEOF);
        return leave(fp + 16, ldf64(f));
    }

    public static int floatx80_to_int16_np2(int value) {
        return ExtF80_to_i16.extF80_to_i16(value, Softfloat_state.softfloat_roundingMode, 1);
    }

    public static int floatx80_to_int32_np2(int value) {
        return ExtF80_to_i32.extF80_to_i32(value, Softfloat_state.softfloat_roundingMode, 1);
    }

    public static long floatx80_to_int64_np2(int value) {
        return ExtF80_to_i64.extF80_to_i64(value, Softfloat_state.softfloat_roundingMode, 1);
    }

    public static int floatx80_to_int16(int value) {
        return ExtF80_to_i16.extF80_to_i16(value, Softfloat_state.softfloat_roundingMode, 1);
    }

    public static int floatx80_to_int32(int value) {
        return ExtF80_to_i32.extF80_to_i32(value, Softfloat_state.softfloat_roundingMode, 1);
    }

    public static long floatx80_to_int64(int value) {
        return ExtF80_to_i64.extF80_to_i64(value, Softfloat_state.softfloat_roundingMode, 1);
    }

    public static int floatx80_to_int16_round_to_zero(int value) {
        return ExtF80_to_i16.extF80_to_i16(value, Softfloat_h.softfloat_round_minMag, 1);
    }

    public static int floatx80_to_int32_round_to_zero(int value) {
        return ExtF80_to_i32.extF80_to_i32(value, Softfloat_h.softfloat_round_minMag, 1);
    }

    public static long floatx80_to_int64_round_to_zero(int value) {
        return ExtF80_to_i64.extF80_to_i64(value, Softfloat_h.softfloat_round_minMag, 1);
    }

    public static int floatx80_round_to_int(int value, int ret_) {
        final int fp = enter(16);
        copy(ret_, ExtF80_roundToInt.extF80_roundToInt(value, Softfloat_state.softfloat_roundingMode, 1, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int floatx80_add(int a, int b, int ret_) {
        final int fp = enter(16);
        copy(ret_, ExtF80_add.extF80_add(a, b, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int floatx80_sub(int a, int b, int ret_) {
        final int fp = enter(16);
        copy(ret_, ExtF80_sub.extF80_sub(a, b, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int floatx80_mul(int a, int b, int ret_) {
        final int fp = enter(16);
        copy(ret_, ExtF80_mul.extF80_mul(a, b, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int floatx80_div(int a, int b, int ret_) {
        final int fp = enter(16);
        copy(ret_, ExtF80_div.extF80_div(a, b, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int floatx80_eq(int a, int b) {
        return ExtF80_eq.extF80_eq(a, b);
    }

    public static int floatx80_lt(int a, int b) {
        return ExtF80_lt.extF80_lt(a, b);
    }

    public static int floatx80_is_nan(int a) {
        return ExtF80_isSignalingNaN.extF80_isSignalingNaN(a);
    }

    public static int floatx80_is_inf(int a) {
        int exponent = ldu16(a + sw_extFloat80_t.signExp) & 0x7FFF;
        long significand = ld64(a + sw_extFloat80_t.signif);
        return exponent == 0x7FFF && significand == 0x8000000000000000L ? 1 : 0;
    }

    public static int floatx80_sqrt(int a, int ret_) {
        final int fp = enter(16);
        copy(ret_, ExtF80_sqrt.extF80_sqrt(a, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    /**
     * FPU exception
     */
    public static void fpu_check_NM_EXCEPTION() {
        // タスクスイッチまたはエミュレーション時にNM(デバイス使用不可例外)を発生させる
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 3) != 0 || (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 2) != 0) {
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
    }

    public static void fpu_check_NM_EXCEPTION2() {
        // タスクスイッチまたはエミュレーション時にNM(デバイス使用不可例外)を発生させる
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 3) != 0 || (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 2) != 0) {
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
    }

    public static void fpu_checkexception() {
        if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.control) & 0x3F) != 0) {
            Exception.exception(Exception_h.MF_EXCEPTION, 0);
        }
    }

    /**
     * FPU memory access function
     */
    public static void FPU_FLD80(int addr, int reg) {
        final int fp = enter(16);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg * FP_REG.SIZEOF + FP_REG.b, Fpu.fpu_memoryread_f(addr, fp + 0), REG80.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLD_F32(int addr, int reg) {
        final int fp = enter(16);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg * FP_REG.SIZEOF + FP_REG.d, c_float_to_floatx80(Fpu.fpu_memoryread_f32(addr), fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLD_F64(int addr, int reg) {
        final int fp = enter(16);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(Fpu.fpu_memoryread_f64(addr), fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLD_F80(int addr) {
        FPU_FLD80(addr, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
    }

    public static void FPU_FLD_I16(int addr, int reg) {
        final int fp = enter(16);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg * FP_REG.SIZEOF + FP_REG.d, int32_to_floatx80((short) Fpu.fpu_memoryread_w(addr), fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLD_I32(int addr, int reg) {
        final int fp = enter(16);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg * FP_REG.SIZEOF + FP_REG.d, int32_to_floatx80(Fpu.fpu_memoryread_d(addr), fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLD_I64(int addr, int reg) {
        final int fp = enter(16);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg * FP_REG.SIZEOF + FP_REG.d, int64_to_floatx80(Fpu.fpu_memoryread_q(addr), fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FBLD(int addr, int reg) {
        final int fp = enter(48);
        int i = 0;
        int tmp = 0;
        final int bcdbuf = fp + 0;
        Cpu_h.REG80_REG80(bcdbuf);
        long val = 0L;
        int in = 0;
        // 80bitまとめて読み取り
        copy(bcdbuf, Fpu.fpu_memoryread_f(addr, fp + 12), REG80.SIZEOF);
        // 0〜8byte目の処理 BCD
        for (i = 8; i >= 0; i--) {
            in = ldu8(bcdbuf + REG80.b + i);
            tmp = (in >> 4 & 0xf) * 10 + (in & 0xf);
            val = val * 100L + (long) tmp;
        }
        // 9byte目は符号のみ意味がある
        if ((ldu8(bcdbuf + REG80.b + 9) & 0x80) != 0) {
            val = -val;
        }
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg * FP_REG.SIZEOF + FP_REG.d, int64_to_floatx80(val, fp + 24), sw_extFloat80_t.SIZEOF);
        leave(fp + 48);
    }

    public static void FPU_FLD_F32_EA(int addr) {
        FPU_FLD_F32(addr, 8);
    }

    public static void FPU_FLD_F64_EA(int addr) {
        FPU_FLD_F64(addr, 8);
    }

    public static void FPU_FLD_I32_EA(int addr) {
        FPU_FLD_I32(addr, 8);
    }

    public static void FPU_FLD_I16_EA(int addr) {
        FPU_FLD_I16(addr, 8);
    }

    public static void FPU_ST80(int addr, int reg) {
        Fpu.fpu_memorywrite_f(addr, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg * FP_REG.SIZEOF + FP_REG.b);
    }

    public static void FPU_FST_F32(int addr) {
        Fpu.fpu_memorywrite_f32(addr, floatx80_to_c_float(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d));
    }

    public static void FPU_FST_F64(int addr) {
        Fpu.fpu_memorywrite_f64(addr, floatx80_to_c_double(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d));
    }

    public static void FPU_FST_F80(int addr) {
        FPU_ST80(addr, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
    }

    public static void FPU_FST_I16(int addr) {
        FPU_SoftFloatBegin();
        Fpu.fpu_memorywrite_w(addr, floatx80_to_int16_np2(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d) & 0xffff);
        FPU_SoftFloatEnd();
    }

    public static void FPU_FST_I32(int addr) {
        FPU_SoftFloatBegin();
        Fpu.fpu_memorywrite_d(addr, floatx80_to_int32_np2(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d));
        FPU_SoftFloatEnd();
    }

    public static void FPU_FST_I64(int addr) {
        FPU_SoftFloatBegin();
        Fpu.fpu_memorywrite_q(addr, floatx80_to_int64_np2(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d));
        FPU_SoftFloatEnd();
    }

    public static void FPU_FBST(int addr) {
        final int fp = enter(16);
        long val = 0;
        final int bcdbuf = fp + 0;
        fill(bcdbuf, 0, REG80.SIZEOF);
        int i = 0;
        int oldrnd = Softfloat_state.softfloat_roundingMode;
        Softfloat_state.softfloat_roundingMode = Softfloat_h.softfloat_round_min;
        FPU_SoftFloatBegin();
        val = floatx80_to_int64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d);
        // 9byte目は符号のみ意味がある
        if (val < 0L) {
            st8(bcdbuf + REG80.b + 9, 0x80);
            val = -val;
        }
        // 0〜8byte目の処理 BCD
        for (i = 0; Integer.compareUnsigned(i, 9) < 0; i++) {
            st8(bcdbuf + REG80.b + i, (int) (val % 10L) & 0xff);
            val /= 10L;
            st8(bcdbuf + REG80.b + i, (ldu8(bcdbuf + REG80.b + i) | ((int) (val % 10L) & 0xff) << 4) & 0xff);
            val /= 10L;
        }
        // 80bitまとめて書き込み
        Fpu.fpu_memorywrite_f(addr, bcdbuf);
        Softfloat_state.softfloat_roundingMode = oldrnd;
        FPU_SoftFloatEnd();
        leave(fp + 16);
    }

    /**
     * FPU interface
     */
    public static void FPU_FINIT() {
        int i = 0;
        FPU_SetCW(0x37F);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, 0);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.seg, 0);
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.offset, 0);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.seg, 0);
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.offset, 0);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.op, 0);
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top, (ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & 7 << 11) >> 11);
        for (i = 0; i < 8; i++) {
            // Emptyセットしてもレジスタの内容は消してはいけない
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + i * 4, Cpu_h.TAG_Empty);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + 32, Cpu_h.TAG_Valid);
        // dummy
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.mmxenable, 0);
    }

    public static void SF_FPU_FINIT() {
        int i = 0;
        FPU_FINIT();
        for (i = 0; i < 8; i++) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + i * 4, Cpu_h.TAG_Empty);
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + i * FP_REG.SIZEOF + FP_REG.l + FP_REG_anon.ext, 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + i * FP_REG.SIZEOF + FP_REG.l + FP_REG_anon.lower, 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + i * FP_REG.SIZEOF + FP_REG.l + FP_REG_anon.upper, 0);
        }
    }

    public static void FPU_FLDCW(int addr) {
        int temp = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), addr);
        FPU_SetCW(temp);
    }

    public static int FPU_GetTag() {
        int i = 0;
        int tag = 0;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            tag = (tag | (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + i * 4) & 3) << 2 * i) & 0xffff;
        }
        return tag;
    }

    /**
     * Record the instruction address and opcode fields exposed by x87 environment
     * save instructions.  CPU_PREV_EIP identifies the beginning of the current
     * instruction, including prefixes.  FPU_LASTINSTOP stores the D8..DF escape
     * number in bits 10..8 and the ModR/M byte in bits 7..0.
     */
    public static void FPU_RecordInstruction(int esc, int modrm) {
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.seg, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.offset, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.op, (esc & 7) << 8 | modrm & 0xff);
    }

    public static int FPU_IsControlInstruction(int esc, int modrm) {
        int idx = modrm >>> 3 & 7;
        int sub = modrm & 7;
        // These D9 memory forms load or store x87 control/environment state.
        if (esc == 1 && Integer.compareUnsigned(modrm, 0xc0) < 0 && Integer.compareUnsigned(idx, 4) >= 0) {
            return 1;
        }
        // DB E0..E7 contains x87 control operations such as FCLEX and FINIT.
        if (esc == 3 && Integer.compareUnsigned(modrm, 0xc0) >= 0 && idx == 4) {
            return 1;
        }
        // These DD memory forms restore, save, or inspect x87 state.
        if (esc == 5 && Integer.compareUnsigned(modrm, 0xc0) < 0 && (idx == 4 || idx == 6 || idx == 7)) {
            return 1;
        }
        // DF E0 transfers the status word to AX without a data operand.
        if (esc == 7 && Integer.compareUnsigned(modrm, 0xc0) >= 0 && idx == 4 && sub == 0) {
            return 1;
        }
        return 0;
    }

    public static void FPU_RecordInstructionIfNeeded(int esc, int modrm) {
        if (FPU_IsControlInstruction(esc, modrm) == 0) {
            FPU_RecordInstruction(esc, modrm);
        }
    }

    /**
     * x87 control/state images use the current effective-address segment but do
     * not make that image address the saved x87 data-operand pointer.
     */
    public static int FPU_EnvRead8(int addr) {
        return Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), addr);
    }

    public static int FPU_EnvRead16(int addr) {
        return Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), addr);
    }

    public static int FPU_EnvRead32(int addr) {
        return Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), addr);
    }

    public static long FPU_EnvRead64(int addr) {
        return Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), addr);
    }

    public static void FPU_EnvWrite8(int addr, int value) {
        Cpu_mem.cpu_vmemorywrite_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), addr, value);
    }

    public static void FPU_EnvWrite16(int addr, int value) {
        Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), addr, value);
    }

    public static void FPU_EnvWrite32(int addr, int value) {
        Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), addr, value);
    }

    public static void FPU_EnvWrite64(int addr, long value) {
        Cpu_mem.cpu_vmemorywrite_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), addr, value);
    }

    public static int FPU_RealLinear(int p) {
        return (ldu16(p + FPU_PTR.seg) << 4) + ld32(p + FPU_PTR.offset);
    }

    public static int FPU_GetTag8() {
        int i = 0;
        int tag = 0;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            tag = (tag | (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + i * 4) == Cpu_h.TAG_Empty ? 0 : 1) << i) & 0xff;
        }
        return tag;
    }

    public static void FPU_SetTag(int tag) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + i * 4, tag >> 2 * i & 3);
        }
    }

    public static void FPU_SetTag8(int tag) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + i * 4, (tag >> i & 1) == 0 ? Cpu_h.TAG_Empty : Cpu_h.TAG_Valid);
        }
    }

    public static void FPU_prepush() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) - 1 & 7);
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * 4) == Cpu_h.TAG_Valid) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | (1 << 9 | 1 << 6 | 1 << 0));
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * 4, Cpu_h.TAG_Valid);
    }

    public static void FPU_push(int in) {
        FPU_prepush();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, in, sw_extFloat80_t.SIZEOF);
    }

    public static void FPU_pop() {
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * 4) == Cpu_h.TAG_Empty) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | (1 << 6 | 1 << 0));
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * 4, Cpu_h.TAG_Empty);
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.mmxenable, 0);
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7);
    }

    /**
     * FPU instruction
     * レジスタ操作
     */
    public static void FPU_FST(int st, int other) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4));
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF, FP_REG.SIZEOF);
    }

    public static void FPU_FXCH(int st, int other) {
        final int fp = enter(16);
        int tag = 0;
        final int reg = fp + 0;
        Cpu_h.FP_REG_FP_REG(reg);
        tag = ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4);
        copy(reg, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF, FP_REG.SIZEOF);
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4));
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF, FP_REG.SIZEOF);
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4, tag);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF, reg, FP_REG.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLD1() {
        final int fp = enter(16);
        FPU_prepush();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(1.0, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLDL2T() {
        final int fp = enter(16);
        FPU_prepush();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(3.3219280948873623478703194294894, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLDL2E() {
        final int fp = enter(16);
        FPU_prepush();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(1.4426950408889634073599246810019, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLDPI() {
        final int fp = enter(16);
        FPU_prepush();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(3.1415926535897932384626433832795, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLDLG2() {
        final int fp = enter(16);
        FPU_prepush();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(0.3010299956639811952137388947245, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLDLN2() {
        final int fp = enter(16);
        FPU_prepush();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(0.6931471805599453094172321214582, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FLDZ() {
        final int fp = enter(16);
        FPU_prepush();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(0.0, fp + 0), sw_extFloat80_t.SIZEOF);
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * 4, Cpu_h.TAG_Zero);
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.mmxenable, 0);
        leave(fp + 16);
    }

    /**
     * 四則演算
     */
    public static void FPU_FADD(int op1, int op2) {
        final int fp = enter(16);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + op1 * FP_REG.SIZEOF + FP_REG.d, floatx80_add(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + op1 * FP_REG.SIZEOF + FP_REG.d, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + op2 * FP_REG.SIZEOF + FP_REG.d, fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_SoftFloatEnd();
        leave(fp + 16);
        return;
    }

    public static void FPU_FMUL(int st, int other) {
        final int fp = enter(16);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, floatx80_mul(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF + FP_REG.d, fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_SoftFloatEnd();
        leave(fp + 16);
        return;
    }

    public static void FPU_FSUB(int st, int other) {
        final int fp = enter(16);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, floatx80_sub(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF + FP_REG.d, fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_SoftFloatEnd();
        leave(fp + 16);
        return;
    }

    public static void FPU_FSUBR(int st, int other) {
        final int fp = enter(16);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, floatx80_sub(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF + FP_REG.d, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_SoftFloatEnd();
        leave(fp + 16);
        return;
    }

    public static void FPU_FDIV(int st, int other) {
        final int fp = enter(16);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, floatx80_div(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF + FP_REG.d, fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_SoftFloatEnd();
        leave(fp + 16);
        return;
    }

    public static void FPU_FDIVR(int st, int other) {
        final int fp = enter(16);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, floatx80_div(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF + FP_REG.d, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_SoftFloatEnd();
        leave(fp + 16);
        return;
    }

    public static void FPU_FADD_EA(int op1) {
        FPU_FADD(op1, 8);
    }

    public static void FPU_FMUL_EA(int op1) {
        FPU_FMUL(op1, 8);
    }

    public static void FPU_FSUB_EA(int op1) {
        FPU_FSUB(op1, 8);
    }

    public static void FPU_FSUBR_EA(int op1) {
        FPU_FSUBR(op1, 8);
    }

    public static void FPU_FDIV_EA(int op1) {
        FPU_FDIV(op1, 8);
    }

    public static void FPU_FDIVR_EA(int op1) {
        FPU_FDIVR(op1, 8);
    }

    public static void FPU_FPREM() {
        final int fp = enter(96);
        final int val = fp + 0;
        Softfloat_types_h.extFloat80M_extFloat80M_2(val);
        final int div = fp + 16;
        Softfloat_types_h.extFloat80M_extFloat80M_2(div);
        long qint = 0;
        FPU_SoftFloatBegin();
        copy(val, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, sw_extFloat80_t.SIZEOF);
        copy(div, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7) * FP_REG.SIZEOF + FP_REG.d, sw_extFloat80_t.SIZEOF);
        qint = floatx80_to_int64_round_to_zero(floatx80_div(val, div, fp + 32));
        // int(被除数 / 除数) = 商
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, floatx80_sub(val, floatx80_mul(int64_to_floatx80(qint, fp + 48), div, fp + 64), fp + 80), sw_extFloat80_t.SIZEOF);
        // 被除数 - 商 x 除数 = 剰余
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 8 | 1 << 9 | 1 << 10 | 1 << 14));
        if ((qint & 4L) != 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 8);
        }
        // 商のbit2
        if ((qint & 2L) != 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 14);
        }
        // 商のbit1
        if ((qint & 1L) != 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 9);
        }
        // 商のbit0
        // C2クリアで完了扱い
        FPU_SoftFloatEnd();
        leave(fp + 96);
    }

    public static void FPU_FPREM1() {
        final int fp = enter(144);
        final int val = fp + 0;
        Softfloat_types_h.extFloat80M_extFloat80M_2(val);
        final int div = fp + 16;
        Softfloat_types_h.extFloat80M_extFloat80M_2(div);
        final int q = fp + 32;
        Softfloat_types_h.extFloat80M_extFloat80M_2(q);
        long qint = 0;
        int oldrnd = Softfloat_state.softfloat_roundingMode;
        // IEEE 754 剰余　商を最も近い整数値とする。余りが負値になることが有り得る
        FPU_SoftFloatBegin();
        copy(val, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, sw_extFloat80_t.SIZEOF);
        copy(div, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7) * FP_REG.SIZEOF + FP_REG.d, sw_extFloat80_t.SIZEOF);
        copy(q, floatx80_add(floatx80_div(val, div, fp + 48), c_double_to_floatx80(0.5, fp + 64), fp + 80), sw_extFloat80_t.SIZEOF);
        // floor(値 + 0.5)で四捨五入 厳密には負値の境界で違うが微々たる差として気にしないことにする。
        Softfloat_state.softfloat_roundingMode = Softfloat_h.softfloat_round_min;
        qint = floatx80_to_int64(q);
        // 四捨五入(被除数 / 除数) = 最も整数に近い商
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, floatx80_sub(val, floatx80_mul(int64_to_floatx80(qint, fp + 96), div, fp + 112), fp + 128), sw_extFloat80_t.SIZEOF);
        // 被除数 - 商 x 除数 = 剰余
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 8 | 1 << 9 | 1 << 10 | 1 << 14));
        if ((qint & 4L) != 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 8);
        }
        // 商のbit2
        if ((qint & 2L) != 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 14);
        }
        // 商のbit1
        if ((qint & 1L) != 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 9);
        }
        // 商のbit0
        // C2クリアで完了扱い
        Softfloat_state.softfloat_roundingMode = oldrnd;
        FPU_SoftFloatEnd();
        leave(fp + 144);
    }

    /**
     * 数学関数
     */
    public static void FPU_FSIN() {
        final int fp = enter(16);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(Libc.sin(floatx80_to_c_double(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d)), fp + 0), sw_extFloat80_t.SIZEOF);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 10));
        FPU_SoftFloatEnd();
        leave(fp + 16);
        return;
    }

    public static void FPU_FCOS() {
        final int fp = enter(16);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(Libc.cos(floatx80_to_c_double(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d)), fp + 0), sw_extFloat80_t.SIZEOF);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 10));
        FPU_SoftFloatEnd();
        leave(fp + 16);
        return;
    }

    public static void FPU_FSINCOS() {
        final int fp = enter(32);
        double temp = 0;
        FPU_SoftFloatBegin();
        temp = floatx80_to_c_double(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(Libc.sin(temp), fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_push(c_double_to_floatx80(Libc.cos(temp), fp + 16));
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 10));
        FPU_SoftFloatEnd();
        leave(fp + 32);
        return;
    }

    public static void FPU_FPTAN() {
        final int fp = enter(32);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(Libc.tan(floatx80_to_c_double(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d)), fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_push(c_double_to_floatx80(1.0, fp + 16));
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 10));
        FPU_SoftFloatEnd();
        leave(fp + 32);
        return;
    }

    public static void FPU_FPATAN() {
        final int fp = enter(16);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(Libc.atan2(floatx80_to_c_double(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7) * FP_REG.SIZEOF + FP_REG.d), floatx80_to_c_double(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d)), fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_pop();
        FPU_SoftFloatEnd();
        leave(fp + 16);
        return;
    }

    public static void FPU_FSQRT() {
        final int fp = enter(16);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, floatx80_sqrt(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_SoftFloatEnd();
        leave(fp + 16);
        return;
    }

    public static void FPU_FRNDINT() {
        final int fp = enter(16);
        FPU_SoftFloatBegin();
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, floatx80_round_to_int(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_SoftFloatEnd();
        leave(fp + 16);
    }

    public static void FPU_F2XM1() {
        final int fp = enter(16);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(Libc.pow(2.0, floatx80_to_c_double(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d)) - (double) 1, fp + 0), sw_extFloat80_t.SIZEOF);
        leave(fp + 16);
    }

    public static void FPU_FYL2X() {
        final int fp = enter(32);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7) * FP_REG.SIZEOF + FP_REG.d, floatx80_mul(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(Libc.log(floatx80_to_c_double(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d)) / Libc.log(2.0), fp + 0), fp + 16), sw_extFloat80_t.SIZEOF);
        FPU_pop();
        leave(fp + 32);
    }

    public static void FPU_FYL2XP1() {
        final int fp = enter(32);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7) * FP_REG.SIZEOF + FP_REG.d, floatx80_mul(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(Libc.log(floatx80_to_c_double(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d) + 1.0) / Libc.log(2.0), fp + 0), fp + 16), sw_extFloat80_t.SIZEOF);
        FPU_pop();
        leave(fp + 32);
    }

    public static void FPU_FSCALE() {
        final int fp = enter(32);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, floatx80_mul(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(Libc.pow(2.0, floatx80_to_c_double(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7) * FP_REG.SIZEOF + FP_REG.d)), fp + 0), fp + 16), sw_extFloat80_t.SIZEOF);
        leave(fp + 32);
    }

    public static void FPU_FCHS() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.b + 9, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.b + 9) ^ 0x80);
    }

    public static void FPU_FABS() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.b + 9, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.b + 9) & ~0x80);
    }

    /**
     * 比較
     */
    public static void FPU_FCOM(int st, int other) {
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 8 | 1 << 10 | 1 << 14));
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4) != Cpu_h.TAG_Valid && ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4) != Cpu_h.TAG_Zero || ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4) != Cpu_h.TAG_Valid && ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4) != Cpu_h.TAG_Zero || (floatx80_is_nan(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d) != 0 || floatx80_is_nan(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF + FP_REG.d) != 0)) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | (1 << 14 | 1 << 10 | 1 << 8));
        } else {
            if (floatx80_eq(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF + FP_REG.d) != 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 14);
            } else {
                if (floatx80_lt(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF + FP_REG.d) != 0) {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 8);
                }
            }
        }
    }

    public static void FPU_FCOMI(int st, int other) {
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6 | 1 << 2 | 1 << 0));
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4) != Cpu_h.TAG_Valid && ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4) != Cpu_h.TAG_Zero || ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4) != Cpu_h.TAG_Valid && ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4) != Cpu_h.TAG_Zero || (floatx80_is_nan(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d) != 0 || floatx80_is_nan(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF + FP_REG.d) != 0)) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (1 << 6 | 1 << 2 | 1 << 0));
        } else {
            if (floatx80_eq(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF + FP_REG.d) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            } else {
                if (floatx80_lt(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF + FP_REG.d, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF + FP_REG.d) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
            }
        }
    }

    public static void FPU_FUCOM(int st, int other) {
        // 例外絡みの挙動が違うがほぼ同じとしてスルー
        FPU_FCOM(st, other);
    }

    public static void FPU_FUCOMI(int st, int other) {
        // 例外絡みの挙動が違うがほぼ同じとしてスルー
        FPU_FCOMI(st, other);
    }

    public static void FPU_FCOM_EA(int op1) {
        FPU_FCOM(op1, 8);
    }

    public static void FPU_FTST() {
        final int fp = enter(16);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + 8 * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(0.0, fp + 0), sw_extFloat80_t.SIZEOF);
        FPU_FCOM(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), 8);
        leave(fp + 16);
    }

    /**
     * 条件付きコピー
     */
    public static void FPU_FCMOVB(int st, int other) {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4));
            copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF, FP_REG.SIZEOF);
        }
    }

    public static void FPU_FCMOVE(int st, int other) {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4));
            copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF, FP_REG.SIZEOF);
        }
    }

    public static void FPU_FCMOVBE(int st, int other) {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 0 | 1 << 6)) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4));
            copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF, FP_REG.SIZEOF);
        }
    }

    public static void FPU_FCMOVU(int st, int other) {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4));
            copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF, FP_REG.SIZEOF);
        }
    }

    public static void FPU_FCMOVNB(int st, int other) {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) == 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4));
            copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF, FP_REG.SIZEOF);
        }
    }

    public static void FPU_FCMOVNE(int st, int other) {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4));
            copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF, FP_REG.SIZEOF);
        }
    }

    public static void FPU_FCMOVNBE(int st, int other) {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 0 | 1 << 6)) == 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4));
            copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF, FP_REG.SIZEOF);
        }
    }

    public static void FPU_FCMOVNU(int st, int other) {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) == 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + st * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + other * 4));
            copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + st * FP_REG.SIZEOF, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + other * FP_REG.SIZEOF, FP_REG.SIZEOF);
        }
    }

    /**
     * 浮動小数点数操作
     */
    public static void FPU_FXAM() {
        final int fp = enter(16);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 8 | 1 << 9 | 1 << 10 | 1 << 14));
        if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d + sw_extFloat80_t.signExp) & 0x8000) != 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 9);
        }
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * 4) == Cpu_h.TAG_Empty) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 14);
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 8);
        } else {
            if (floatx80_is_nan(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d) != 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 8);
            } else {
                if (floatx80_is_inf(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d) != 0) {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 10);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 8);
                } else {
                    if (floatx80_eq(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, c_double_to_floatx80(0.0, fp + 0)) != 0) {
                        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 14);
                    } else {
                        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | 1 << 10);
                    }
                }
            }
        }
        leave(fp + 16);
    }

    public static void FPU_FXTRACT() {
        final int fp = enter(32);
        int expval = 0;
        final int fracval = fp + 0;
        Softfloat_types_h.extFloat80M_extFloat80M_2(fracval);
        copy(fracval, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, sw_extFloat80_t.SIZEOF);
        expval = (ldu16(fracval + sw_extFloat80_t.signExp) & 0x7FFF) - 0x3FFF;
        // 指数部分を抽出、バイアス分を引く
        st16(fracval + sw_extFloat80_t.signExp, (short) (ldu16(fracval + sw_extFloat80_t.signExp) & 0x8000 | 0x3FFF) & 0xffff);
        // 符号は残し、指数部分を0x3FFF（バイアス分=0）にして仮数だけにする
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) * FP_REG.SIZEOF + FP_REG.d, int64_to_floatx80((long) expval, fp + 16), sw_extFloat80_t.SIZEOF);
        // 指数の書き込み
        FPU_push(fracval);
        leave(fp + 32);
    }

    /**
     * 環境ロード・ストア
     */
    public static void FPU_FSTENV(int addr) {
        final int fp = enter(16);
        int protected_mode = (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 0) != 0 && (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 17) == 0 ? 1 : 0;
        final int inst = fp + 0;
        copy(inst, Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst, FPU_PTR.SIZEOF);
        final int data = fp + 8;
        copy(data, Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data, FPU_PTR.SIZEOF);
        int lastop = ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.op) & 0x07ff;
        {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(7 << 11) | (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) & 0x7) << 11);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
            FPU_EnvWrite16(addr + 0, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.control));
            FPU_EnvWrite16(addr + 2, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status));
            FPU_EnvWrite16(addr + 4, FPU_GetTag());
            if (protected_mode != 0) {
                // m14byte protected-mode image: FIP:FCS and FDP:FDS are selectors:offsets.
                FPU_EnvWrite16(addr + 6, ld32(inst + FPU_PTR.offset) & 0xffff);
                FPU_EnvWrite16(addr + 8, ldu16(inst + FPU_PTR.seg));
                FPU_EnvWrite16(addr + 10, ld32(data + FPU_PTR.offset) & 0xffff);
                FPU_EnvWrite16(addr + 12, ldu16(data + FPU_PTR.seg));
            } else {
                // m14byte real/v86 image encodes 20-bit physical instruction/data addresses.
                int ip = FPU_RealLinear(inst);
                int dp = FPU_RealLinear(data);
                FPU_EnvWrite16(addr + 6, ip & 0xffff);
                FPU_EnvWrite16(addr + 8, (ip >>> 16 & 0x0f) << 12 | lastop);
                FPU_EnvWrite16(addr + 10, dp & 0xffff);
                FPU_EnvWrite16(addr + 12, (dp >>> 16 & 0x0f) << 12);
            }
        } else {
            FPU_EnvWrite32(addr + 0, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.control));
            FPU_EnvWrite32(addr + 4, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status));
            FPU_EnvWrite32(addr + 8, FPU_GetTag());
            if (protected_mode != 0) {
                // m28byte protected-mode image keeps 32-bit offsets and 16-bit selectors.
                FPU_EnvWrite32(addr + 12, ld32(inst + FPU_PTR.offset));
                FPU_EnvWrite32(addr + 16, lastop << 16 | ldu16(inst + FPU_PTR.seg));
                FPU_EnvWrite32(addr + 20, ld32(data + FPU_PTR.offset));
                FPU_EnvWrite32(addr + 24, ldu16(data + FPU_PTR.seg));
            } else {
                // m28byte real/v86 image encodes physical instruction/data addresses.
                int ip = FPU_RealLinear(inst);
                int dp = FPU_RealLinear(data);
                FPU_EnvWrite32(addr + 12, ip & 0xffff);
                FPU_EnvWrite32(addr + 16, ip >>> 16 << 12 | lastop);
                FPU_EnvWrite32(addr + 20, dp & 0xffff);
                FPU_EnvWrite32(addr + 24, dp >>> 16 << 12);
            }
        }
        // The stored image receives the old control word; the live x87 control
        // word then has all exception-mask bits set.
        FPU_SetCW(ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.control) | 0x003f);
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 60);
        }
        leave(fp + 16);
    }

    public static void FPU_FLDENV(int addr) {
        int protected_mode = (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 0) != 0 && (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 17) == 0 ? 1 : 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
            FPU_SetCW(FPU_EnvRead16(addr + 0));
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, FPU_EnvRead16(addr + 2));
            FPU_SetTag(FPU_EnvRead16(addr + 4));
            if (protected_mode != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.offset, FPU_EnvRead16(addr + 6));
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.seg, FPU_EnvRead16(addr + 8));
                st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.offset, FPU_EnvRead16(addr + 10));
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.seg, FPU_EnvRead16(addr + 12));
            } else {
                int iplo = FPU_EnvRead16(addr + 6);
                int iphi_op = FPU_EnvRead16(addr + 8);
                int dplo = FPU_EnvRead16(addr + 10);
                int dphi = FPU_EnvRead16(addr + 12);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.seg, 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.offset, iplo | (iphi_op >> 12 & 0x0f) << 16);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.seg, 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.offset, dplo | (dphi >> 12 & 0x0f) << 16);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.op, iphi_op & 0x07ff);
            }
        } else {
            FPU_SetCW(FPU_EnvRead32(addr + 0) & 0xffff);
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, FPU_EnvRead32(addr + 4) & 0xffff);
            FPU_SetTag(FPU_EnvRead32(addr + 8) & 0xffff);
            if (protected_mode != 0) {
                int cssel_op = 0;
                st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.offset, FPU_EnvRead32(addr + 12));
                cssel_op = FPU_EnvRead32(addr + 16);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.seg, cssel_op & 0xffff);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.op, cssel_op >>> 16 & 0x07ff);
                st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.offset, FPU_EnvRead32(addr + 20));
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.seg, FPU_EnvRead32(addr + 24) & 0xffff);
            } else {
                int iplo = FPU_EnvRead32(addr + 12);
                int iphi_op = FPU_EnvRead32(addr + 16);
                int dplo = FPU_EnvRead32(addr + 20);
                int dphi = FPU_EnvRead32(addr + 24);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.seg, 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst + FPU_PTR.offset, iplo & 0xffff | iphi_op >>> 12 << 16);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.seg, 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.offset, dplo & 0xffff | dphi >>> 12 << 16);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.op, iphi_op & 0x07ff);
            }
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top, (ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & 7 << 11) >> 11);
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 60);
        }
    }

    public static void FPU_FSAVE(int addr) {
        int start = 0;
        int i = 0;
        FPU_FSTENV(addr);
        start = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0 ? 28 : 14;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            FPU_ST80(addr + start, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + i & 7);
            start += 10;
        }
        FPU_FINIT();
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 60);
        }
    }

    public static void FPU_FRSTOR(int addr) {
        final int fp = enter(16);
        int start = 0;
        int i = 0;
        final int inst = fp + 0;
        Cpu_h.FPU_PTR_FPU_PTR_2(inst);
        final int data = fp + 8;
        Cpu_h.FPU_PTR_FPU_PTR_2(data);
        int lastop = 0;
        FPU_FLDENV(addr);
        copy(inst, Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst, FPU_PTR.SIZEOF);
        copy(data, Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data, FPU_PTR.SIZEOF);
        lastop = ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.op);
        start = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0 ? 28 : 14;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            FPU_FLD80(addr + start, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + i & 7);
            start += 10;
        }
        // The register image is state restored by FRSTOR, so its memory reads do
        // not replace the FDP contained in the restored environment.
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst, inst, FPU_PTR.SIZEOF);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data, data, FPU_PTR.SIZEOF);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.op, lastop);
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 60);
        }
        leave(fp + 16);
    }

    public static void FPU_FXSAVE(int addr) {
        final int fp = enter(16);
        int start = 0;
        int i = 0;
        final int inst = fp + 0;
        copy(inst, Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst, FPU_PTR.SIZEOF);
        final int data = fp + 8;
        copy(data, Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data, FPU_PTR.SIZEOF);
        int lastop = ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.op);
        {
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(7 << 11) | (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) & 0x7) << 11);
        }
        FPU_EnvWrite16(addr + 0, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.control));
        FPU_EnvWrite16(addr + 2, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status));
        FPU_EnvWrite8(addr + 4, FPU_GetTag8());
        FPU_EnvWrite8(addr + 5, 0);
        FPU_EnvWrite16(addr + 6, lastop & 0x07ff);
        FPU_EnvWrite32(addr + 8, ld32(inst + FPU_PTR.offset));
        FPU_EnvWrite16(addr + 12, ldu16(inst + FPU_PTR.seg));
        FPU_EnvWrite16(addr + 14, 0);
        FPU_EnvWrite32(addr + 16, ld32(data + FPU_PTR.offset));
        FPU_EnvWrite16(addr + 20, ldu16(data + FPU_PTR.seg));
        FPU_EnvWrite16(addr + 22, 0);
        FPU_EnvWrite32(addr + 24, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr));
        start = 32;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            FPU_ST80(addr + start, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + i & 7);
            start += 16;
        }
        start = 160;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            FPU_EnvWrite64(addr + start + 0, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + i * XMM_REG.SIZEOF + XMM_REG.ul64));
            FPU_EnvWrite64(addr + start + 8, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + i * XMM_REG.SIZEOF + XMM_REG.ul64 + 8));
            start += 16;
        }
        // FXSAVE serializes the existing x87 pointers; its destination is not an
        // x87 arithmetic/data operand and therefore does not replace FDP.
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst, inst, FPU_PTR.SIZEOF);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data, data, FPU_PTR.SIZEOF);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.op, lastop);
        leave(fp + 16);
    }

    public static void FPU_FXRSTOR(int addr) {
        final int fp = enter(16);
        int start = 0;
        int i = 0;
        final int inst = fp + 0;
        Cpu_h.FPU_PTR_FPU_PTR_2(inst);
        final int data = fp + 8;
        Cpu_h.FPU_PTR_FPU_PTR_2(data);
        int lastop = 0;
        FPU_SetCW(FPU_EnvRead16(addr + 0));
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, FPU_EnvRead16(addr + 2));
        FPU_SetTag8(FPU_EnvRead8(addr + 4));
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top, (ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & 7 << 11) >> 11);
        lastop = FPU_EnvRead16(addr + 6) & 0x07ff;
        st32(inst + FPU_PTR.offset, FPU_EnvRead32(addr + 8));
        st16(inst + FPU_PTR.seg, FPU_EnvRead16(addr + 12));
        st16(inst + FPU_PTR.pad, 0);
        st32(data + FPU_PTR.offset, FPU_EnvRead32(addr + 16));
        st16(data + FPU_PTR.seg, FPU_EnvRead16(addr + 20));
        st16(data + FPU_PTR.pad, 0);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr, FPU_EnvRead32(addr + 24));
        start = 32;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            FPU_FLD80(addr + start, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + i & 7);
            start += 16;
        }
        start = 160;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + i * XMM_REG.SIZEOF + XMM_REG.ul64, FPU_EnvRead64(addr + start + 0));
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + i * XMM_REG.SIZEOF + XMM_REG.ul64 + 8, FPU_EnvRead64(addr + start + 8));
            start += 16;
        }
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.inst, inst, FPU_PTR.SIZEOF);
        copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data, data, FPU_PTR.SIZEOF);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.op, lastop);
        leave(fp + 16);
    }

    public static void SF_FPU_FXSAVERSTOR() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int maddr = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 6);
        }
        {
            op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        idx = op >>> 3 & 7;
        sub = op & 7;
        switch (idx) {
        case 0:
            fpu_check_NM_EXCEPTION2();
            // XXX: 根拠無し
            maddr = Resolve_h.calc_ea_dst(op);
            FPU_FXSAVE(maddr);
            break;
        case 1:
            fpu_check_NM_EXCEPTION2();
            // XXX: 根拠無し
            maddr = Resolve_h.calc_ea_dst(op);
            FPU_FXRSTOR(maddr);
            break;
        case 2:
            maddr = Resolve_h.calc_ea_dst(op);
            Sse.SSE_LDMXCSR(maddr);
            break;
        case 3:
            maddr = Resolve_h.calc_ea_dst(op);
            Sse.SSE_STMXCSR(maddr);
            break;
        case 4:
            Sse.SSE_SFENCE();
            break;
        case 5:
            Sse.SSE_LFENCE();
            break;
        case 6:
            Sse.SSE_MFENCE();
            break;
        case 7:
            Sse.SSE_CLFLUSH(op);
            break;
        default:
            Interface.ia32_panic(s_0, va(op));
            break;
        }
    }

    public static void EA_TREE(int op) {
        int idx = 0;
        idx = op >>> 3 & 7;
        switch (idx) {
        case 0:
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
            FPU_FADD_EA(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
            break;
        case 1:
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
            FPU_FMUL_EA(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
            break;
        case 2:
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
            FPU_FCOM_EA(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
            break;
        case 3:
            FPU_FCOM_EA(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
            FPU_pop();
            break;
        case 4:
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
            FPU_FSUB_EA(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
            break;
        case 5:
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
            FPU_FSUBR_EA(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
            break;
        case 6:
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
            FPU_FDIV_EA(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 30);
            }
            break;
        case 7:
            st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
            FPU_FDIVR_EA(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 30);
            }
            break;
        default:
            break;
        }
    }

    /**
     * d8
     */
    public static void SF_ESC0() {
        int op = 0;
        int madr = 0;
        int idx = 0;
        int sub = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 6);
        }
        {
            op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        idx = op >>> 3 & 7;
        sub = op & 7;
        fpu_check_NM_EXCEPTION();
        fpu_checkexception();
        FPU_RecordInstructionIfNeeded(0, op);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            // Fxxx ST(0), ST(i)
            switch (idx) {
            case 0:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FADD(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 1:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FMUL(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 2:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCOM(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 3:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCOM(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                FPU_pop();
                break;
            case 4:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FSUB(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 5:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FSUBR(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 6:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FDIV(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 30);
                }
                break;
            case 7:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FDIVR(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 30);
                }
                break;
            }
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            FPU_FLD_F32_EA(madr);
            EA_TREE(op);
        }
    }

    /**
     * d9
     */
    public static void SF_ESC1() {
        int op = 0;
        int madr = 0;
        int idx = 0;
        int sub = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 6);
        }
        {
            op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        idx = op >>> 3 & 7;
        sub = op & 7;
        fpu_check_NM_EXCEPTION();
        if (!(Integer.compareUnsigned(op, 0xc0) < 0 && Integer.compareUnsigned(idx, 4) >= 0)) {
            fpu_checkexception();
        }
        FPU_RecordInstructionIfNeeded(1, op);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            switch (idx) {
            case 0:
                {
                    int reg_from = 0;
                    reg_from = ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7;
                    FPU_prepush();
                    FPU_FST(reg_from, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                }
                break;
            case 1:
                FPU_FXCH(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 2:
                break;
            case 3:
                FPU_FST(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                FPU_pop();
                break;
            case 4:
                switch (sub) {
                case 0x0:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FCHS();
                    break;
                case 0x1:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FABS();
                    break;
                case 0x2:
                case 0x3:
                    break;
                case 0x4:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FTST();
                    break;
                case 0x5:
                    FPU_FXAM();
                    break;
                case 0x06:
                case 0x07:
                    break;
                }
                break;
            case 5:
                switch (sub) {
                case 0x0:
                    FPU_FLD1();
                    break;
                case 0x1:
                    FPU_FLDL2T();
                    break;
                case 0x2:
                    FPU_FLDL2E();
                    break;
                case 0x3:
                    FPU_FLDPI();
                    break;
                case 0x4:
                    FPU_FLDLG2();
                    break;
                case 0x5:
                    FPU_FLDLN2();
                    break;
                case 0x6:
                    FPU_FLDZ();
                    break;
                case 0x07:
                    break;
                }
                break;
            case 6:
                switch (sub) {
                case 0x0:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_F2XM1();
                    break;
                case 0x1:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FYL2X();
                    break;
                case 0x2:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FPTAN();
                    break;
                case 0x3:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FPATAN();
                    break;
                case 0x4:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FXTRACT();
                    break;
                case 0x5:
                    FPU_FPREM1();
                    break;
                case 0x6:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) - 1 & 7);
                    break;
                case 0x7:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7);
                    break;
                }
                break;
            case 7:
                switch (sub) {
                case 0x0:
                    FPU_FPREM();
                    break;
                case 0x1:
                    FPU_FYL2XP1();
                    break;
                case 0x2:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FSQRT();
                    break;
                case 0x3:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FSINCOS();
                    break;
                case 0x4:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FRNDINT();
                    break;
                case 0x5:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FSCALE();
                    break;
                case 0x6:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FSIN();
                    break;
                case 0x7:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                    FPU_FCOS();
                    break;
                }
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 50);
                }
                break;
            default:
                Interface.ia32_panic(s_1, va(op));
                break;
            }
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            switch (idx) {
            case 0:
                FPU_prepush();
                FPU_FLD_F32(madr, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 1:
                break;
            case 2:
                FPU_FST_F32(madr);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                break;
            case 3:
                FPU_FST_F32(madr);
                FPU_pop();
                break;
            case 4:
                FPU_FLDENV(madr);
                break;
            case 5:
                FPU_FLDCW(madr);
                break;
            case 6:
                FPU_FSTENV(madr);
                break;
            case 7:
                FPU_EnvWrite16(madr, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.control));
                break;
            default:
                break;
            }
        }
    }

    /**
     * da
     */
    public static void SF_ESC2() {
        int op = 0;
        int madr = 0;
        int idx = 0;
        int sub = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 6);
        }
        {
            op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        idx = op >>> 3 & 7;
        sub = op & 7;
        fpu_check_NM_EXCEPTION();
        fpu_checkexception();
        FPU_RecordInstructionIfNeeded(2, op);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            // Fxxx ST(0), ST(i)
            switch (idx) {
            case 0:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCMOVB(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 1:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCMOVE(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 2:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCMOVBE(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 3:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCMOVU(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 5:
                switch (sub) {
                case 1:
                    FPU_FUCOM(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7);
                    FPU_pop();
                    FPU_pop();
                    break;
                default:
                    break;
                }
                break;
            default:
                break;
            }
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            FPU_FLD_I32_EA(madr);
            EA_TREE(op);
        }
    }

    /**
     * db
     */
    public static void SF_ESC3() {
        int op = 0;
        int madr = 0;
        int idx = 0;
        int sub = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 6);
        }
        {
            op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        idx = op >>> 3 & 7;
        sub = op & 7;
        fpu_check_NM_EXCEPTION();
        if (!(Integer.compareUnsigned(op, 0xc0) >= 0 && idx == 4)) {
            fpu_checkexception();
        }
        FPU_RecordInstructionIfNeeded(3, op);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            // Fxxx ST(0), ST(i)
            switch (idx) {
            case 0:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCMOVNB(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 1:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCMOVNE(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 2:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCMOVNBE(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 3:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCMOVNU(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 4:
                switch (sub) {
                case 0:
                case 1:
                    break;
                case 2:
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & 0x7f00);
                    break;
                case 3:
                    FPU_FINIT();
                    break;
                case 4:
                case 5:
                    break;
                default:
                    break;
                }
                break;
            case 5:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FUCOMI(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 6:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCOMI(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            default:
                break;
            }
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            switch (idx) {
            case 0:
                FPU_prepush();
                FPU_FLD_I32(madr, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 1:
                {
                    int oldrnd = Softfloat_state.softfloat_roundingMode;
                    Softfloat_state.softfloat_roundingMode = Softfloat_h.softfloat_round_min;
                    FPU_FST_I32(madr);
                    Softfloat_state.softfloat_roundingMode = oldrnd;
                }
                FPU_pop();
                break;
            case 2:
                FPU_FST_I32(madr);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                break;
            case 3:
                FPU_FST_I32(madr);
                FPU_pop();
                break;
            case 5:
                FPU_prepush();
                FPU_FLD_F80(madr);
                break;
            case 7:
                FPU_FST_F80(madr);
                FPU_pop();
                break;
            default:
                break;
            }
        }
    }

    /**
     * dc
     */
    public static void SF_ESC4() {
        int op = 0;
        int madr = 0;
        int idx = 0;
        int sub = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 6);
        }
        {
            op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        idx = op >>> 3 & 7;
        sub = op & 7;
        fpu_check_NM_EXCEPTION();
        fpu_checkexception();
        FPU_RecordInstructionIfNeeded(4, op);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            // Fxxx ST(i), ST(0)
            switch (idx) {
            case 0:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FADD(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 1:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FMUL(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 2:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FCOM(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 3:
                FPU_FCOM(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                FPU_pop();
                break;
            case 4:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FSUBR(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 5:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FSUB(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 6:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FDIVR(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 7:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FDIV(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            default:
                break;
            }
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            FPU_FLD_F64_EA(madr);
            EA_TREE(op);
        }
    }

    /**
     * dd
     */
    public static void SF_ESC5() {
        int op = 0;
        int madr = 0;
        int idx = 0;
        int sub = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 6);
        }
        {
            op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        idx = op >>> 3 & 7;
        sub = op & 7;
        fpu_check_NM_EXCEPTION();
        if (Integer.compareUnsigned(op, 0xc0) >= 0 || idx != 4 && idx != 6 && idx != 7) {
            fpu_checkexception();
        }
        FPU_RecordInstructionIfNeeded(5, op);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            // FUCOM ST(i), ST(0)
            // Fxxx ST(i)
            switch (idx) {
            case 0:
                st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7) * 4, Cpu_h.TAG_Empty);
                st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.mmxenable, 0);
                break;
            case 1:
                FPU_FXCH(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 2:
                FPU_FST(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                break;
            case 3:
                FPU_FST(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                FPU_pop();
                break;
            case 4:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FUCOM(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 5:
                FPU_FUCOM(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                FPU_pop();
                break;
            default:
                break;
            }
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            switch (idx) {
            case 0:
                FPU_prepush();
                FPU_FLD_F64(madr, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 1:
                {
                    int oldrnd = Softfloat_state.softfloat_roundingMode;
                    Softfloat_state.softfloat_roundingMode = Softfloat_h.softfloat_round_min;
                    FPU_FST_I64(madr);
                    Softfloat_state.softfloat_roundingMode = oldrnd;
                }
                FPU_pop();
                break;
            case 2:
                FPU_FST_F64(madr);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                break;
            case 3:
                FPU_FST_F64(madr);
                FPU_pop();
                break;
            case 4:
                FPU_FRSTOR(madr);
                break;
            case 6:
                FPU_FSAVE(madr);
                break;
            case 7:
                {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(7 << 11) | (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) & 0x7) << 11);
                }
                Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status));
                break;
            default:
                break;
            }
        }
    }

    /**
     * de
     */
    public static void SF_ESC6() {
        int op = 0;
        int madr = 0;
        int idx = 0;
        int sub = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 6);
        }
        {
            op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        idx = op >>> 3 & 7;
        sub = op & 7;
        fpu_check_NM_EXCEPTION();
        fpu_checkexception();
        FPU_RecordInstructionIfNeeded(6, op);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            // Fxxx ST(i), ST(0)
            switch (idx) {
            case 0:
                FPU_FADD(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 1:
                FPU_FMUL(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 2:
                FPU_FCOM(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 3:
                if (sub != 1) {
                    return;
                }
                FPU_FCOM(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + 1 & 7);
                FPU_pop();
                // 下コードと合わせて2回pop
                break;
            case 4:
                FPU_FSUBR(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 5:
                FPU_FSUB(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 6:
                FPU_FDIVR(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.control) & 1 << 2) != 0) {
                    return;
                }
                break;
            case 7:
                FPU_FDIV(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.control) & 1 << 2) != 0) {
                    return;
                }
                break;
                // FALLTHROUGH
            default:
                break;
            }
            FPU_pop();
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            FPU_FLD_I16_EA(madr);
            EA_TREE(op);
        }
    }

    /**
     * df
     */
    public static void SF_ESC7() {
        int op = 0;
        int madr = 0;
        int idx = 0;
        int sub = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 6);
        }
        {
            op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        idx = op >>> 3 & 7;
        sub = op & 7;
        fpu_check_NM_EXCEPTION();
        if (!(Integer.compareUnsigned(op, 0xc0) >= 0 && idx == 4 && sub == 0)) {
            fpu_checkexception();
        }
        FPU_RecordInstructionIfNeeded(7, op);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            // Fxxx ST(0), ST(i)
            switch (idx) {
            case 0:
                st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7) * 4, Cpu_h.TAG_Empty);
                st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.mmxenable, 0);
                FPU_pop();
                break;
            case 1:
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                FPU_FXCH(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                break;
            case 2:
            case 3:
                FPU_FST(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                FPU_pop();
                break;
            case 4:
                switch (sub) {
                case 0:
                    {
                        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(7 << 11) | (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) & 0x7) << 11);
                    }
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status));
                    break;
                default:
                    break;
                }
                break;
            case 5:
                FPU_FUCOMI(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                FPU_pop();
                break;
            case 6:
                FPU_FCOMI(ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top), ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) + sub & 7);
                FPU_pop();
                break;
            default:
                break;
            }
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            switch (idx) {
            case 0:
                FPU_prepush();
                FPU_FLD_I16(madr, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 1:
                {
                    int oldrnd = Softfloat_state.softfloat_roundingMode;
                    Softfloat_state.softfloat_roundingMode = Softfloat_h.softfloat_round_min;
                    FPU_FST_I16(madr);
                    Softfloat_state.softfloat_roundingMode = oldrnd;
                }
                FPU_pop();
                break;
            case 2:
                FPU_FST_I16(madr);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~(1 << 9));
                break;
            case 3:
                FPU_FST_I16(madr);
                FPU_pop();
                break;
            case 4:
                FPU_prepush();
                FPU_FBLD(madr, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 5:
                FPU_prepush();
                FPU_FLD_I64(madr, ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top));
                break;
            case 6:
                FPU_FBST(madr);
                FPU_pop();
                break;
            case 7:
                FPU_FST_I64(madr);
                FPU_pop();
                break;
            default:
                break;
            }
        }
    }
}

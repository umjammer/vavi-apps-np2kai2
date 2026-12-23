// ported from np2kai: i386c/ia32/instructions/fpu.c

package vavi.apps.np2kai2.i386c.ia32.instructions;

import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Inst_table;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.Fpdummy;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.Fpemul_softfloat3;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.F64_to_extF80;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.Softfloat_h;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3.Softfloat_state;
import vavi.apps.np2kai2.struct.Anon_Fpu;
import vavi.apps.np2kai2.struct.Anon_Fpu_2;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.FPU_PTR;
import vavi.apps.np2kai2.struct.FPU_REGS_S;
import vavi.apps.np2kai2.struct.FPU_STAT_S;
import vavi.apps.np2kai2.struct.FP_REG;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386CPUID;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG80;
import vavi.apps.np2kai2.struct.sw_extFloat80_t;
import vavi.apps.np2kai2.struct.sw_float64_t;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fpu.c
 */
@SuppressWarnings("unused")
public final class Fpu {

    private Fpu() {}

    public static final int fp_FPU_FWAIT = fn((Fn.V_) Fpu::FPU_FWAIT);

    public static void fpu_initialize(int initreg) {
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 0) != 0) {
            switch (ldu8(Ia32.i386cpuid + I386CPUID.fpu_type)) {
            case Pccore_h.FPU_TYPE_SOFTFLOAT:
                st32(Inst_table.insttable_2byte + 696, st32(Inst_table.insttable_2byte + 1024 + 696, Fpemul_softfloat3.fp_SF_FPU_FXSAVERSTOR));
                st32(Inst_table.insttable_1byte + 864, st32(Inst_table.insttable_1byte + 1024 + 864, Fpemul_softfloat3.fp_SF_ESC0));
                st32(Inst_table.insttable_1byte + 868, st32(Inst_table.insttable_1byte + 1024 + 868, Fpemul_softfloat3.fp_SF_ESC1));
                st32(Inst_table.insttable_1byte + 872, st32(Inst_table.insttable_1byte + 1024 + 872, Fpemul_softfloat3.fp_SF_ESC2));
                st32(Inst_table.insttable_1byte + 876, st32(Inst_table.insttable_1byte + 1024 + 876, Fpemul_softfloat3.fp_SF_ESC3));
                st32(Inst_table.insttable_1byte + 880, st32(Inst_table.insttable_1byte + 1024 + 880, Fpemul_softfloat3.fp_SF_ESC4));
                st32(Inst_table.insttable_1byte + 884, st32(Inst_table.insttable_1byte + 1024 + 884, Fpemul_softfloat3.fp_SF_ESC5));
                st32(Inst_table.insttable_1byte + 888, st32(Inst_table.insttable_1byte + 1024 + 888, Fpemul_softfloat3.fp_SF_ESC6));
                st32(Inst_table.insttable_1byte + 892, st32(Inst_table.insttable_1byte + 1024 + 892, Fpemul_softfloat3.fp_SF_ESC7));
                if (initreg != 0) {
                    Fpemul_softfloat3.SF_FPU_FINIT();
                }
                break;
            default:
                st32(Inst_table.insttable_2byte + 696, st32(Inst_table.insttable_2byte + 1024 + 696, Fpemul_softfloat3.fp_SF_FPU_FXSAVERSTOR));
                st32(Inst_table.insttable_1byte + 864, st32(Inst_table.insttable_1byte + 1024 + 864, Fpemul_softfloat3.fp_SF_ESC0));
                st32(Inst_table.insttable_1byte + 868, st32(Inst_table.insttable_1byte + 1024 + 868, Fpemul_softfloat3.fp_SF_ESC1));
                st32(Inst_table.insttable_1byte + 872, st32(Inst_table.insttable_1byte + 1024 + 872, Fpemul_softfloat3.fp_SF_ESC2));
                st32(Inst_table.insttable_1byte + 876, st32(Inst_table.insttable_1byte + 1024 + 876, Fpemul_softfloat3.fp_SF_ESC3));
                st32(Inst_table.insttable_1byte + 880, st32(Inst_table.insttable_1byte + 1024 + 880, Fpemul_softfloat3.fp_SF_ESC4));
                st32(Inst_table.insttable_1byte + 884, st32(Inst_table.insttable_1byte + 1024 + 884, Fpemul_softfloat3.fp_SF_ESC5));
                st32(Inst_table.insttable_1byte + 888, st32(Inst_table.insttable_1byte + 1024 + 888, Fpemul_softfloat3.fp_SF_ESC6));
                st32(Inst_table.insttable_1byte + 892, st32(Inst_table.insttable_1byte + 1024 + 892, Fpemul_softfloat3.fp_SF_ESC7));
                if (initreg != 0) {
                    Fpemul_softfloat3.SF_FPU_FINIT();
                }
                break;
            }
        } else {
            st32(Inst_table.insttable_2byte + 696, st32(Inst_table.insttable_2byte + 1024 + 696, Fpdummy.fp_NOFPU_FPU_FXSAVERSTOR));
            st32(Inst_table.insttable_1byte + 864, st32(Inst_table.insttable_1byte + 1024 + 864, Fpdummy.fp_NOFPU_ESC0));
            st32(Inst_table.insttable_1byte + 868, st32(Inst_table.insttable_1byte + 1024 + 868, Fpdummy.fp_NOFPU_ESC1));
            st32(Inst_table.insttable_1byte + 872, st32(Inst_table.insttable_1byte + 1024 + 872, Fpdummy.fp_NOFPU_ESC2));
            st32(Inst_table.insttable_1byte + 876, st32(Inst_table.insttable_1byte + 1024 + 876, Fpdummy.fp_NOFPU_ESC3));
            st32(Inst_table.insttable_1byte + 880, st32(Inst_table.insttable_1byte + 1024 + 880, Fpdummy.fp_NOFPU_ESC4));
            st32(Inst_table.insttable_1byte + 884, st32(Inst_table.insttable_1byte + 1024 + 884, Fpdummy.fp_NOFPU_ESC5));
            st32(Inst_table.insttable_1byte + 888, st32(Inst_table.insttable_1byte + 1024 + 888, Fpdummy.fp_NOFPU_ESC6));
            st32(Inst_table.insttable_1byte + 892, st32(Inst_table.insttable_1byte + 1024 + 892, Fpdummy.fp_NOFPU_ESC7));
            if (initreg != 0) {
                Fpdummy.NOFPU_FPU_FINIT();
            }
        }
    }

    public static void fpu_statesave_load() {
        final int fp = enter(32);
        int i = 0;
        // FPU互換性維持用
        // XXX: floatx80 -> doubleはsoftfloatなしでは処理できないので無視
        if (ldu8(Ia32.i386cpuid + I386CPUID.fpu_type) == Pccore_h.FPU_TYPE_DOSBOX2 || ldu8(Ia32.i386cpuid + I386CPUID.fpu_type) == Pccore_h.FPU_TYPE_DOSBOX) {
            // double -> floatx80
            // double -> floatx80
            for (i = 0; i < 8; i++) {
                final int f = fp + 0;
                copy(f, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + i * FP_REG.SIZEOF + FP_REG.d64, sw_float64_t.SIZEOF);
                copy(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + i * FP_REG.SIZEOF + FP_REG.d, F64_to_extF80.f64_to_extF80(f, fp + 8), sw_extFloat80_t.SIZEOF);
            }
            st8(Ia32.i386cpuid + I386CPUID.fpu_type, Pccore_h.FPU_TYPE_SOFTFLOAT);
        }
        // フラグの復元
        if (ldu8(Ia32.i386cpuid + I386CPUID.fpu_type) == Pccore_h.FPU_TYPE_SOFTFLOAT) {
            int statusword = ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status);
            int result = 0;
            if ((statusword & 1 << 0) != 0) {
                result = result | Softfloat_h.softfloat_flag_invalid;
            }
            if ((statusword & 1 << 2) != 0) {
                result = result | Softfloat_h.softfloat_flag_infinite;
            }
            if ((statusword & 1 << 3) != 0) {
                result = result | Softfloat_h.softfloat_flag_overflow;
            }
            if ((statusword & 1 << 4) != 0) {
                result = result | Softfloat_h.softfloat_flag_underflow;
            }
            if ((statusword & 1 << 5) != 0) {
                result = result | Softfloat_h.softfloat_flag_inexact;
            }
            Softfloat_state.softfloat_exceptionFlags = result;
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
        leave(fp + 32);
    }

    public static int fpu_reg2str() {
        return 0;
    }

    public static void fpu_set_dataptr(int seg, int address) {
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.seg, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + seg * 2));
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.data + FPU_PTR.offset, address);
    }

    public static int fpu_memoryread_b(int address) {
        int seg = 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        return Cpu_mem.cpu_vmemoryread_b(seg, address);
    }

    public static int fpu_memoryread_w(int address) {
        int seg = 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        return Cpu_mem.cpu_vmemoryread_w(seg, address);
    }

    public static int fpu_memoryread_d(int address) {
        int seg = 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        return Cpu_mem.cpu_vmemoryread_d(seg, address);
    }

    public static long fpu_memoryread_q(int address) {
        int seg = 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        return Cpu_mem.cpu_vmemoryread_q(seg, address);
    }

    public static int fpu_memoryread_f(int address, int ret_) {
        final int fp = enter(16);
        int seg = 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        copy(ret_, Cpu_mem.cpu_vmemoryread_f(seg, address, fp + 0), REG80.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static float fpu_memoryread_f32(int address) {
        final int fp = enter(16);
        int seg = 0;
        final int val = fp + 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        st32(val + Anon_Fpu.l, Cpu_mem.cpu_vmemoryread_d(seg, address));
        return leave(fp + 16, ldf32(val + Anon_Fpu.f));
    }

    public static double fpu_memoryread_f64(int address) {
        final int fp = enter(16);
        int seg = 0;
        final int val = fp + 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        st64(val + Anon_Fpu_2.q, Cpu_mem.cpu_vmemoryread_q(seg, address));
        return leave(fp + 16, ldf64(val + Anon_Fpu_2.f));
    }

    public static void fpu_memorywrite_b(int address, int value) {
        int seg = 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        Cpu_mem.cpu_vmemorywrite_b(seg, address, value);
    }

    public static void fpu_memorywrite_w(int address, int value) {
        int seg = 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        Cpu_mem.cpu_vmemorywrite_w(seg, address, value);
    }

    public static void fpu_memorywrite_d(int address, int value) {
        int seg = 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        Cpu_mem.cpu_vmemorywrite_d(seg, address, value);
    }

    public static void fpu_memorywrite_q(int address, long value) {
        int seg = 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        Cpu_mem.cpu_vmemorywrite_q(seg, address, value);
    }

    public static void fpu_memorywrite_f(int address, int value) {
        int seg = 0;
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        Cpu_mem.cpu_vmemorywrite_f(seg, address, value);
    }

    public static void fpu_memorywrite_f32(int address, float value) {
        final int fp = enter(16);
        int seg = 0;
        final int val = fp + 0;
        stf32(val + Anon_Fpu.f, value);
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        Cpu_mem.cpu_vmemorywrite_d(seg, address, ld32(val + Anon_Fpu.l));
        leave(fp + 16);
    }

    public static void fpu_memorywrite_f64(int address, double value) {
        final int fp = enter(16);
        int seg = 0;
        final int val = fp + 0;
        stf64(val + Anon_Fpu_2.f, value);
        seg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base) & 0xffff;
        fpu_set_dataptr(seg, address);
        Cpu_mem.cpu_vmemorywrite_q(seg, address, ld64(val + Anon_Fpu_2.q));
        leave(fp + 16);
    }

    public static void FPU_FWAIT() {
        // FPUなしなら何もしない
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 0) == 0) {
            return;
        }
        // タスクスイッチまたはMPでNM(デバイス使用不可例外)を発生させる
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & (1 << 1 | 1 << 3)) == (1 << 1 | 1 << 3)) {
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
        // Check exception
        if ((ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.control) & 0x3F) != 0) {
            Exception.exception(Exception_h.MF_EXCEPTION, 0);
        }
    }
}

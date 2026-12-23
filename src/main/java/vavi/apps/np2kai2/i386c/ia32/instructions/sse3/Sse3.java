// ported from np2kai: i386c/ia32/instructions/sse3/sse3.c

package vavi.apps.np2kai2.i386c.ia32.instructions.sse3;

import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.i386c.ia32.instructions.sse2.Sse2;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.FPU_REGS_S;
import vavi.apps.np2kai2.struct.FPU_STAT_S;
import vavi.apps.np2kai2.struct.FP_REG;
import vavi.apps.np2kai2.struct.FP_REG_anon;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386CPUID;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.XMM_REG;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sse3.c
 */
@SuppressWarnings("unused")
public final class Sse3 {

    private Sse3() {}

    public static final int fp_SSE3_ADDSUBPD = fn((Fn.V_) Sse3::SSE3_ADDSUBPD);
    public static final int fp_SSE3_ADDSUBPS = fn((Fn.V_) Sse3::SSE3_ADDSUBPS);
    public static final int fp_SSE3_HADDPD = fn((Fn.V_) Sse3::SSE3_HADDPD);
    public static final int fp_SSE3_HADDPS = fn((Fn.V_) Sse3::SSE3_HADDPS);
    public static final int fp_SSE3_HSUBPD = fn((Fn.V_) Sse3::SSE3_HSUBPD);
    public static final int fp_SSE3_HSUBPS = fn((Fn.V_) Sse3::SSE3_HSUBPS);
    public static final int fp_SSE3_LDDQU = fn((Fn.V_) Sse3::SSE3_LDDQU);
    public static final int fp_SSE3_MOVDDUP = fn((Fn.V_) Sse3::SSE3_MOVDDUP);
    public static final int fp_SSE3_MOVSHDUP = fn((Fn.V_) Sse3::SSE3_MOVSHDUP);
    public static final int fp_SSE3_MOVSLDUP = fn((Fn.V_) Sse3::SSE3_MOVSLDUP);

    public static void SSE3_check_NM_EXCEPTION() {
        // SSE3なしならUD(無効オペコード例外)を発生させる
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 0) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        // エミュレーションならUD(無効オペコード例外)を発生させる
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 2) != 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        // タスクスイッチ時にNM(デバイス使用不可例外)を発生させる
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 3) != 0) {
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
    }

    public static void SSE3_setTag() {
    }

    /**
     * mmx.cのものと同じ
     */
    public static void MMX_setTag() {
        int i = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.mmxenable) == 0) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.mmxenable, 1);
            // FPU_CTRLWORD = 0x27F;
            for (i = 0; i < Cpu_h.FPU_REG_NUM; i++) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + i * 4, Cpu_h.TAG_Valid);
                st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + i * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.ext, -1);
            }
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top, 0);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~0x3800);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) & 7) << 11);
    }

    /**
     * SSE3 interface
     * コードが長くなるのでやや強引に共通化
     * xmm/m128 -> xmm
     */
    public static void SSE_PART_GETDATA1DATA2_PD(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE3_check_NM_EXCEPTION();
        SSE3_setTag();
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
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
        st32(data1, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(data2, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st64(data2buf, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st64(data2buf + 8, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 8));
            st32(data2, data2buf);
        }
    }

    public static void SSE3_ADDSUBPD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), ldf64(ld32(data1_p)) - ldf64(ld32(data2_p)));
        stf64(ld32(data1_p) + 8, ldf64(ld32(data1_p) + 8) + ldf64(ld32(data2_p) + 8));
        leave(fp + 32);
    }

    public static void SSE3_ADDSUBPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), ldf32(ld32(data1_p)) - ldf32(ld32(data2_p)));
        stf32(ld32(data1_p) + 4, ldf32(ld32(data1_p) + 4) + ldf32(ld32(data2_p) + 4));
        stf32(ld32(data1_p) + 8, ldf32(ld32(data1_p) + 8) - ldf32(ld32(data2_p) + 8));
        stf32(ld32(data1_p) + 12, ldf32(ld32(data1_p) + 12) + ldf32(ld32(data2_p) + 12));
        leave(fp + 32);
    }

    public static void SSE3_HADDPD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), ldf64(ld32(data1_p)) + ldf64(ld32(data1_p) + 8));
        stf64(ld32(data1_p) + 8, ldf64(ld32(data2_p)) + ldf64(ld32(data2_p) + 8));
        leave(fp + 32);
    }

    public static void SSE3_HADDPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), ldf32(ld32(data1_p)) + ldf32(ld32(data1_p) + 4));
        stf32(ld32(data1_p) + 4, ldf32(ld32(data1_p) + 8) + ldf32(ld32(data1_p) + 12));
        stf32(ld32(data1_p) + 8, ldf32(ld32(data2_p)) + ldf32(ld32(data2_p) + 4));
        stf32(ld32(data1_p) + 12, ldf32(ld32(data2_p) + 8) + ldf32(ld32(data2_p) + 12));
        leave(fp + 32);
    }

    public static void SSE3_HSUBPD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), ldf64(ld32(data1_p)) - ldf64(ld32(data1_p) + 8));
        stf64(ld32(data1_p) + 8, ldf64(ld32(data2_p)) - ldf64(ld32(data2_p) + 8));
        leave(fp + 32);
    }

    public static void SSE3_HSUBPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), ldf32(ld32(data1_p)) - ldf32(ld32(data1_p) + 4));
        stf32(ld32(data1_p) + 4, ldf32(ld32(data1_p) + 8) - ldf32(ld32(data1_p) + 12));
        stf32(ld32(data1_p) + 8, ldf32(ld32(data2_p)) - ldf32(ld32(data2_p) + 4));
        stf32(ld32(data1_p) + 12, ldf32(ld32(data2_p) + 8) - ldf32(ld32(data2_p) + 12));
        leave(fp + 32);
    }

    public static void SSE3_MONITOR() {
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void SSE3_MWAIT() {
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    /**
     * void SSE3_FISTTP(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE3_LDDQU() {
        Sse2.SSE2_MOVDQAmem2xmm();
    }

    public static void SSE3_MOVDDUP() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE3_check_NM_EXCEPTION();
        SSE3_setTag();
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul64, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF + XMM_REG.ul64));
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul64, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr));
        }
        st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul64 + 8, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul64));
    }

    public static void SSE3_MOVSHDUP() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), ldf32(ld32(data2_p) + 4));
        stf32(ld32(data1_p) + 4, ldf32(ld32(data2_p) + 4));
        stf32(ld32(data1_p) + 8, ldf32(ld32(data2_p) + 12));
        stf32(ld32(data1_p) + 12, ldf32(ld32(data2_p) + 12));
        leave(fp + 32);
    }

    public static void SSE3_MOVSLDUP() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), ldf32(ld32(data2_p)));
        stf32(ld32(data1_p) + 4, ldf32(ld32(data2_p)));
        stf32(ld32(data1_p) + 8, ldf32(ld32(data2_p) + 8));
        stf32(ld32(data1_p) + 12, ldf32(ld32(data2_p) + 8));
        leave(fp + 32);
    }
}

// ported from np2kai: i386c/ia32/instructions/sse4a/sse4a.c

package vavi.apps.np2kai2.i386c.ia32.instructions.sse4a;

import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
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
 * sse4a.c
 */
@SuppressWarnings("unused")
public final class Sse4a {

    private Sse4a() {}

    public static final int fp_SSE4a_EXTRQimm = fn((Fn.V_) Sse4a::SSE4a_EXTRQimm);
    public static final int fp_SSE4a_EXTRQxmm = fn((Fn.V_) Sse4a::SSE4a_EXTRQxmm);
    public static final int fp_SSE4a_INSERTQimm = fn((Fn.V_) Sse4a::SSE4a_INSERTQimm);
    public static final int fp_SSE4a_INSERTQxmm = fn((Fn.V_) Sse4a::SSE4a_INSERTQxmm);
    public static final int fp_SSE4a_MOVNTSD = fn((Fn.V_) Sse4a::SSE4a_MOVNTSD);
    public static final int fp_SSE4a_MOVNTSS = fn((Fn.V_) Sse4a::SSE4a_MOVNTSS);

    public static void SSE4a_check_NM_EXCEPTION() {
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ex_ecx) & 1 << 6) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 2) != 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 3) != 0) {
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
    }

    public static void SSE4a_setTag() {
    }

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
     * SSE4a interface
     * xmm/m128 -> xmm
     */
    public static void SSE_PART_GETDATA1DATA2_PD(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE4a_check_NM_EXCEPTION();
        SSE4a_setTag();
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

    public static void MMX_PART_GETDATA1DATA2_PD(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE4a_check_NM_EXCEPTION();
        SSE4a_setTag();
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
        st32(data1, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(data2, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(data2buf + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(data2, data2buf);
        }
    }

    public static void SSE4a_MOVNTSD() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        // 00001111:00101011 mod xmmreg r/m
        SSE4a_check_NM_EXCEPTION();
        SSE4a_setTag();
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
        data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            // XXX: ここはどう扱う?
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 0, ld32(data1));
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4, ld32(data1 + 4));
        }
    }

    public static void SSE4a_MOVNTSS() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        // 00001111:00101011 mod xmmreg r/m
        SSE4a_check_NM_EXCEPTION();
        SSE4a_setTag();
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
        data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            // XXX: ここはどう扱う?
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 0, ld32(data1));
        }
    }

    public static void SSE4a_INSERTQimm() {
        final int fp = enter(32);
        int op = 0;
        int op2 = 0;
        int op3 = 0;
        int idx = 0;
        int sub = 0;
        int madr = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        long bitrangedx = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        {
            op2 = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            op3 = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        bitrangedx = (op2 & 63) == 0 ? 0xffffffffffffffffL : (1L << (op2 & 63)) - 1L;
        st64(ld32(data1_p), ld64(ld32(data1_p)) & ~(bitrangedx << (op3 & 63)) | (ld64(ld32(data2_p)) & bitrangedx) << (op3 & 63));
        leave(fp + 32);
    }

    public static void SSE4a_INSERTQxmm() {
        final int fp = enter(32);
        int op = 0;
        int op2 = 0;
        int op3 = 0;
        int idx = 0;
        int sub = 0;
        int madr = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        long bitrangedx = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        op2 = (int) (ld64(ld32(data2_p) + 8) >>> 8 * 0 & 63L);
        op3 = (int) (ld64(ld32(data2_p) + 8) >>> 8 * 1 & 63L);
        bitrangedx = (op2 & 63) == 0 ? 0xffffffffffffffffL : (1L << (op2 & 63)) - 1L;
        st64(ld32(data1_p), ld64(ld32(data1_p)) & ~(bitrangedx << (op3 & 63)) | (ld64(ld32(data2_p)) & bitrangedx) << (op3 & 63));
        leave(fp + 32);
    }

    public static void SSE4a_EXTRQimm() {
        final int fp = enter(32);
        int op = 0;
        int op2 = 0;
        int op3 = 0;
        int idx = 0;
        int sub = 0;
        int madr = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        long bitrangedx = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        {
            op2 = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            op3 = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        bitrangedx = (op2 & 63) == 0 ? 0xffffffffffffffffL : (1L << (op2 & 63)) - 1L;
        st64(ld32(data1_p), ld64(ld32(data1_p)) & ~bitrangedx | ld64(ld32(data1_p)) >>> (op3 & 63) & bitrangedx);
        leave(fp + 32);
    }

    public static void SSE4a_EXTRQxmm() {
        final int fp = enter(32);
        int op = 0;
        int op2 = 0;
        int op3 = 0;
        int idx = 0;
        int sub = 0;
        int madr = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        long bitrangedx = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        op2 = (int) (ld64(ld32(data2_p)) >>> 8 * 0 & 63L);
        op3 = (int) (ld64(ld32(data2_p)) >>> 8 * 1 & 63L);
        bitrangedx = (op2 & 63) == 0 ? 0xffffffffffffffffL : (1L << (op2 & 63)) - 1L;
        st64(ld32(data1_p), ld64(ld32(data1_p)) & ~bitrangedx | ld64(ld32(data1_p)) >>> (op3 & 63) & bitrangedx);
        leave(fp + 32);
    }
}

// ported from np2kai: i386c/ia32/instructions/mmx/3dnow.c

package vavi.apps.np2kai2.i386c.ia32.instructions.mmx;

import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.rt.Libc;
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
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * 3dnow.c
 */
@SuppressWarnings("unused")
public final class C3dnow {

    private C3dnow() {}

    public static final int fp_AMD3DNOW_F0 = fn((Fn.V_) C3dnow::AMD3DNOW_F0);
    public static final int fp_AMD3DNOW_FEMMS = fn((Fn.V_) C3dnow::AMD3DNOW_FEMMS);
    public static final int fp_AMD3DNOW_PREFETCH = fn((Fn.V_) C3dnow::AMD3DNOW_PREFETCH);

    public static void AMD3DNOW_check_NM_EXCEPTION() {
        // 3DNow!なしならUD(無効オペコード例外)を発生させる
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 23) == 0 || (ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ex) & 1 << 31) == 0) {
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

    public static void AMD3DNOW_setTag() {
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
     * 3DNow! interface
     */
    public static void AMD3DNOW_FEMMS() {
        int i = 0;
        // MMXなしならUD(無効オペコード例外)を発生させる
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 23) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        // エミュレーションならUD(無効オペコード例外)を発生させる
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 2) != 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        // タスクスイッチ時にNM(デバイス使用不可例外)を発生させる
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 3) != 0 || (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 2) != 0) {
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        for (i = 0; i < Cpu_h.FPU_REG_NUM; i++) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.tag + i * 4, Cpu_h.TAG_Empty);
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top, 0);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) & ~0x3800);
        st16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status, ldu16(Ia32.i386core + I386CORE.s + I386STAT.fpu_regs + FPU_REGS_S.status) | (ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.top) & 7) << 11);
        st8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.mmxenable, 0);
    }

    public static void AMD3DNOW_PREFETCH() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        AMD3DNOW_check_NM_EXCEPTION();
        AMD3DNOW_setTag();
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
            // Invalid Opcode
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            switch (idx) {
            case 1:
                break;
            case 0:
            default:
                break;
            }
        }
    }

    public static void AMD3DNOW_F0() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int suffix = 0;
        int reg1 = 0;
        AMD3DNOW_check_NM_EXCEPTION();
        AMD3DNOW_setTag();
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
            // mmreg1, mmreg2
            int reg2 = 0;
            reg1 = idx & 0xff;
            reg2 = sub & 0xff;
            {
                suffix = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            switch (suffix) {
            case C3dnow_h.AMD3DNOW_SUFFIX_PAVGUSB:
                AMD3DNOW_PAVGUSB_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFADD:
                AMD3DNOW_PFADD_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFSUB:
                AMD3DNOW_PFSUB_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFSUBR:
                AMD3DNOW_PFSUBR_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFACC:
                AMD3DNOW_PFACC_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFCMPGE:
                AMD3DNOW_PFCMPGE_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFCMPGT:
                AMD3DNOW_PFCMPGT_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFCMPEQ:
                AMD3DNOW_PFCMPEQ_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFMIN:
                AMD3DNOW_PFMIN_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFMAX:
                AMD3DNOW_PFMAX_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PI2FD:
                AMD3DNOW_PI2FD_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PF2ID:
                AMD3DNOW_PI2FD_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFRCP:
                AMD3DNOW_PFRCP_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFRSQRT:
                AMD3DNOW_PFRSQRT_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFMUL:
                AMD3DNOW_PFMUL_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFRCPIT1:
                AMD3DNOW_PFRCPIT1_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFRSQIT1:
                AMD3DNOW_PFRSQIT1_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFRCPIT2:
                AMD3DNOW_PFRCPIT2_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PMULHRW:
                AMD3DNOW_PMULHRW_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PF2IW:
                AMD3DNOW_PF2IW_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PI2FW:
                AMD3DNOW_PI2FW_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFNACC:
                AMD3DNOW_PFNACC_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFPNACC:
                AMD3DNOW_PFPNACC_REG(reg1, reg2);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PSWAPD:
                AMD3DNOW_PSWAPD_REG(reg1, reg2);
                break;
            default:
                Exception.exception(Exception_h.UD_EXCEPTION, 0);
                break;
            }
        } else {
            // mmreg1, mem
            int memaddr = 0;
            reg1 = idx & 0xff;
            memaddr = Resolve_h.calc_ea_dst(op);
            {
                suffix = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            switch (suffix) {
            case C3dnow_h.AMD3DNOW_SUFFIX_PAVGUSB:
                AMD3DNOW_PAVGUSB_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFADD:
                AMD3DNOW_PFADD_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFSUB:
                AMD3DNOW_PFSUB_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFSUBR:
                AMD3DNOW_PFSUBR_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFACC:
                AMD3DNOW_PFACC_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFCMPGE:
                AMD3DNOW_PFCMPGE_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFCMPGT:
                AMD3DNOW_PFCMPGT_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFCMPEQ:
                AMD3DNOW_PFCMPEQ_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFMIN:
                AMD3DNOW_PFMIN_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFMAX:
                AMD3DNOW_PFMAX_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PI2FD:
                AMD3DNOW_PI2FD_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PF2ID:
                AMD3DNOW_PI2FD_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFRCP:
                AMD3DNOW_PFRCP_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFRSQRT:
                AMD3DNOW_PFRSQRT_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFMUL:
                AMD3DNOW_PFMUL_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFRCPIT1:
                AMD3DNOW_PFRCPIT1_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFRSQIT1:
                AMD3DNOW_PFRSQIT1_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFRCPIT2:
                AMD3DNOW_PFRCPIT2_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PMULHRW:
                AMD3DNOW_PMULHRW_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PF2IW:
                AMD3DNOW_PF2IW_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PI2FW:
                AMD3DNOW_PI2FW_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFNACC:
                AMD3DNOW_PFNACC_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PFPNACC:
                AMD3DNOW_PFPNACC_MEM(reg1, memaddr);
                break;
            case C3dnow_h.AMD3DNOW_SUFFIX_PSWAPD:
                AMD3DNOW_PSWAPD_MEM(reg1, memaddr);
                break;
            default:
                Exception.exception(Exception_h.UD_EXCEPTION, 0);
                break;
            }
        }
    }

    /**
     * PAVGUSB
     */
    public static void AMD3DNOW_PAVGUSB(int data1, int data2) {
        int i = 0;
        for (i = 0; i < 8; i++) {
            st8(data1 + i, (ldu8(data1 + i) + ldu8(data2 + i) + 1) / 2);
        }
    }

    public static void AMD3DNOW_PAVGUSB_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PAVGUSB(data1, data2);
    }

    public static void AMD3DNOW_PAVGUSB_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PAVGUSB(data1, data2);
        leave(fp + 16);
    }

    /**
     * PF2ID
     */
    public static void AMD3DNOW_PF2ID(int data1, int data2) {
        int i = 0;
        for (i = 0; i < 2; i++) {
            if (ldf32(data2 + i * 4) >= (float) 0x7fffffff) {
                st32(data1 + i * 4, 0x7fffffff);
            } else if (ldf32(data2 + i * 4) <= (float) (-2147483648)) {
                st32(data1 + i * 4, -2147483648);
            } else {
                st32(data1 + i * 4, (int) ldf32(data2 + i * 4));
            }
        }
    }

    public static void AMD3DNOW_PF2ID_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PF2ID(data1, data2);
    }

    public static void AMD3DNOW_PF2ID_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PF2ID(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFACC
     */
    public static void AMD3DNOW_PFACC(int data1, int data2) {
        final int fp = enter(16);
        final int temp = fp + 0;
        stf32(temp, ldf32(data2));
        stf32(temp + 4, ldf32(data2 + 4));
        stf32(data1, ldf32(data1) + ldf32(data1 + 4));
        stf32(data1 + 4, ldf32(temp) + ldf32(temp + 4));
        leave(fp + 16);
    }

    public static void AMD3DNOW_PFACC_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFACC(data1, data2);
    }

    public static void AMD3DNOW_PFACC_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFACC(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFADD
     */
    public static void AMD3DNOW_PFADD(int data1, int data2) {
        stf32(data1, ldf32(data1) + ldf32(data2));
        stf32(data1 + 4, ldf32(data1 + 4) + ldf32(data2 + 4));
    }

    public static void AMD3DNOW_PFADD_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFADD(data1, data2);
    }

    public static void AMD3DNOW_PFADD_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFADD(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFCMPEQ
     */
    public static void AMD3DNOW_PFCMPEQ(int data1, int data2) {
        st32(data1, ldf32(data1) == ldf32(data2) ? 0xffffffff : 0x00000000);
        st32(data1 + 4, ldf32(data1 + 4) == ldf32(data2 + 4) ? 0xffffffff : 0x00000000);
    }

    public static void AMD3DNOW_PFCMPEQ_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFCMPEQ(data1, data2);
    }

    public static void AMD3DNOW_PFCMPEQ_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFCMPEQ(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFCMPGE
     */
    public static void AMD3DNOW_PFCMPGE(int data1, int data2) {
        st32(data1, ldf32(data1) >= ldf32(data2) ? 0xffffffff : 0x00000000);
        st32(data1 + 4, ldf32(data1 + 4) >= ldf32(data2 + 4) ? 0xffffffff : 0x00000000);
    }

    public static void AMD3DNOW_PFCMPGE_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFCMPGE(data1, data2);
    }

    public static void AMD3DNOW_PFCMPGE_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFCMPGE(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFCMPGT
     */
    public static void AMD3DNOW_PFCMPGT(int data1, int data2) {
        st32(data1, ldf32(data1) > ldf32(data2) ? 0xffffffff : 0x00000000);
        st32(data1 + 4, ldf32(data1 + 4) > ldf32(data2 + 4) ? 0xffffffff : 0x00000000);
    }

    public static void AMD3DNOW_PFCMPGT_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFCMPGT(data1, data2);
    }

    public static void AMD3DNOW_PFCMPGT_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFCMPGT(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFMAX
     */
    public static void AMD3DNOW_PFMAX(int data1, int data2) {
        stf32(data1, ldf32(data1) > ldf32(data2) ? ldf32(data1) : ldf32(data2));
        stf32(data1 + 4, ldf32(data1 + 4) > ldf32(data2 + 4) ? ldf32(data1 + 4) : ldf32(data2 + 4));
    }

    public static void AMD3DNOW_PFMAX_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFMAX(data1, data2);
    }

    public static void AMD3DNOW_PFMAX_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFMAX(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFMIN
     */
    public static void AMD3DNOW_PFMIN(int data1, int data2) {
        stf32(data1, ldf32(data1) < ldf32(data2) ? ldf32(data1) : ldf32(data2));
        stf32(data1 + 4, ldf32(data1 + 4) < ldf32(data2 + 4) ? ldf32(data1 + 4) : ldf32(data2 + 4));
    }

    public static void AMD3DNOW_PFMIN_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFMIN(data1, data2);
    }

    public static void AMD3DNOW_PFMIN_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFMIN(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFMUL
     */
    public static void AMD3DNOW_PFMUL(int data1, int data2) {
        stf32(data1, ldf32(data1) * ldf32(data2));
        stf32(data1 + 4, ldf32(data1 + 4) * ldf32(data2 + 4));
    }

    public static void AMD3DNOW_PFMUL_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFMUL(data1, data2);
    }

    public static void AMD3DNOW_PFMUL_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFMUL(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFRCP
     */
    public static void AMD3DNOW_PFRCP(int data1, int data2) {
        // XXX: ただのコピー
        stf32(data1, 1.0f / ldf32(data2));
        stf32(data1 + 4, 1.0f / ldf32(data2 + 4));
    }

    public static void AMD3DNOW_PFRCP_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFRCP(data1, data2);
    }

    public static void AMD3DNOW_PFRCP_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFRCP(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFRCPIT1
     */
    public static void AMD3DNOW_PFRCPIT1(int data1, int data2) {
        // XXX: ただのコピーで代替
        stf32(data1, ldf32(data2));
        stf32(data1 + 4, ldf32(data2 + 4));
    }

    public static void AMD3DNOW_PFRCPIT1_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFRCPIT1(data1, data2);
    }

    public static void AMD3DNOW_PFRCPIT1_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFRCPIT1(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFRCPIT2
     */
    public static void AMD3DNOW_PFRCPIT2(int data1, int data2) {
        // XXX: ただのコピーで代替
        stf32(data1, ldf32(data2));
        stf32(data1 + 4, ldf32(data2 + 4));
    }

    public static void AMD3DNOW_PFRCPIT2_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFRCPIT2(data1, data2);
    }

    public static void AMD3DNOW_PFRCPIT2_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFRCPIT2(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFRSQIT1
     */
    public static void AMD3DNOW_PFRSQIT1(int data1, int data2) {
        // XXX: ただのコピーで代替
        stf32(data1, ldf32(data2));
        stf32(data1 + 4, ldf32(data2 + 4));
    }

    public static void AMD3DNOW_PFRSQIT1_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFRSQIT1(data1, data2);
    }

    public static void AMD3DNOW_PFRSQIT1_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFRSQIT1(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFRSQRT
     */
    public static void AMD3DNOW_PFRSQRT(int data1, int data2) {
        stf32(data1, (float) ((double) 1.0f / Libc.sqrt((double) ldf32(data2))));
        stf32(data1 + 4, (float) ((double) 1.0f / Libc.sqrt((double) ldf32(data2 + 4))));
    }

    public static void AMD3DNOW_PFRSQRT_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFRSQRT(data1, data2);
    }

    public static void AMD3DNOW_PFRSQRT_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFRSQRT(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFSUB
     */
    public static void AMD3DNOW_PFSUB(int data1, int data2) {
        stf32(data1, ldf32(data1) - ldf32(data2));
        stf32(data1 + 4, ldf32(data1 + 4) - ldf32(data2 + 4));
    }

    public static void AMD3DNOW_PFSUB_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFSUB(data1, data2);
    }

    public static void AMD3DNOW_PFSUB_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFSUB(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFSUBR
     */
    public static void AMD3DNOW_PFSUBR(int data1, int data2) {
        stf32(data1, ldf32(data2) - ldf32(data1));
        stf32(data1 + 4, ldf32(data2 + 4) - ldf32(data1 + 4));
    }

    public static void AMD3DNOW_PFSUBR_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFSUBR(data1, data2);
    }

    public static void AMD3DNOW_PFSUBR_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFSUBR(data1, data2);
        leave(fp + 16);
    }

    /**
     * PI2FD
     */
    public static void AMD3DNOW_PI2FD(int data1, int data2) {
        stf32(data1, (float) ld32(data2));
        stf32(data1 + 4, (float) ld32(data2 + 4));
    }

    public static void AMD3DNOW_PI2FD_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PI2FD(data1, data2);
    }

    public static void AMD3DNOW_PI2FD_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PI2FD(data1, data2);
        leave(fp + 16);
    }

    /**
     * PMULHRW
     */
    public static void AMD3DNOW_PMULHRW(int data1, int data2) {
        int i = 0;
        for (i = 0; i < 4; i++) {
            st16(data1 + i * 2, (short) (lds16(data1 + i * 2) * lds16(data2 + i * 2) + 0x8000 >>> 16 & 0xffff));
        }
    }

    public static void AMD3DNOW_PMULHRW_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PMULHRW(data1, data2);
    }

    public static void AMD3DNOW_PMULHRW_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PMULHRW(data1, data2);
        leave(fp + 16);
    }

    /**
     * Enhanced 3DNow! interface
     * PF2IW
     */
    public static void AMD3DNOW_PF2IW(int data1, int data2) {
        int i = 0;
        for (i = 0; i < 2; i++) {
            if (ldf32(data2 + i * 4) >= (float) 0x7fff) {
                st32(data1 + i * 4, 0x7fff);
            } else if (ldf32(data2 + i * 4) <= (float) (-32768)) {
                st32(data1 + i * 4, -32768);
            } else {
                st32(data1 + i * 4, (short) ((int) ldf32(data2 + i * 4)));
            }
        }
    }

    public static void AMD3DNOW_PF2IW_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PF2IW(data1, data2);
    }

    public static void AMD3DNOW_PF2IW_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PF2IW(data1, data2);
        leave(fp + 16);
    }

    /**
     * PI2FW
     */
    public static void AMD3DNOW_PI2FW(int data1, int data2) {
        stf32(data1, (float) lds16(data2));
        stf32(data1 + 4, (float) lds16(data2 + 4));
    }

    public static void AMD3DNOW_PI2FW_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PI2FW(data1, data2);
    }

    public static void AMD3DNOW_PI2FW_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PI2FW(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFNACC
     */
    public static void AMD3DNOW_PFNACC(int data1, int data2) {
        final int fp = enter(16);
        final int temp = fp + 0;
        stf32(temp, ldf32(data2));
        stf32(temp + 4, ldf32(data2 + 4));
        stf32(data1, ldf32(data1) - ldf32(data1 + 4));
        stf32(data1 + 4, ldf32(temp) - ldf32(temp + 4));
        leave(fp + 16);
    }

    public static void AMD3DNOW_PFNACC_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFNACC(data1, data2);
    }

    public static void AMD3DNOW_PFNACC_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFNACC(data1, data2);
        leave(fp + 16);
    }

    /**
     * PFPNACC
     */
    public static void AMD3DNOW_PFPNACC(int data1, int data2) {
        final int fp = enter(16);
        final int temp = fp + 0;
        stf32(temp, ldf32(data2));
        stf32(temp + 4, ldf32(data2 + 4));
        stf32(data1, ldf32(data1) - ldf32(data1 + 4));
        stf32(data1 + 4, ldf32(temp) + ldf32(temp + 4));
        leave(fp + 16);
    }

    public static void AMD3DNOW_PFPNACC_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PFPNACC(data1, data2);
    }

    public static void AMD3DNOW_PFPNACC_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PFPNACC(data1, data2);
        leave(fp + 16);
    }

    /**
     * PSWAPD
     */
    public static void AMD3DNOW_PSWAPD(int data1, int data2) {
        final int fp = enter(16);
        final int temp = fp + 0;
        stf32(temp, ldf32(data2));
        stf32(temp + 4, ldf32(data2 + 4));
        stf32(data1, ldf32(temp + 4));
        stf32(data1 + 4, ldf32(temp));
        leave(fp + 16);
    }

    public static void AMD3DNOW_PSWAPD_REG(int reg1, int reg2) {
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        int data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg2 * FP_REG.SIZEOF;
        AMD3DNOW_PSWAPD(data1, data2);
    }

    public static void AMD3DNOW_PSWAPD_MEM(int reg1, int memaddr) {
        final int fp = enter(16);
        int data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + reg1 * FP_REG.SIZEOF;
        final int data2 = fp + 0;
        st64(data2, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), memaddr));
        AMD3DNOW_PSWAPD(data1, data2);
        leave(fp + 16);
    }
}

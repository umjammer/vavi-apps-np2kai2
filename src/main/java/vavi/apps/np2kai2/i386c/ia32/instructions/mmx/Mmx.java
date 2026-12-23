// ported from np2kai: i386c/ia32/instructions/mmx/mmx.c

package vavi.apps.np2kai2.i386c.ia32.instructions.mmx;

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
import vavi.apps.np2kai2.struct.MMXREG;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * mmx.c
 */
@SuppressWarnings("unused")
public final class Mmx {

    private Mmx() {}

    public static final int fp_MMX_EMMS = fn((Fn.V_) Mmx::MMX_EMMS);
    public static final int fp_MMX_MOVD_mm_rm32 = fn((Fn.V_) Mmx::MMX_MOVD_mm_rm32);
    public static final int fp_MMX_MOVD_rm32_mm = fn((Fn.V_) Mmx::MMX_MOVD_rm32_mm);
    public static final int fp_MMX_MOVQ_mm_mmm64 = fn((Fn.V_) Mmx::MMX_MOVQ_mm_mmm64);
    public static final int fp_MMX_MOVQ_mmm64_mm = fn((Fn.V_) Mmx::MMX_MOVQ_mmm64_mm);
    public static final int fp_MMX_PACKSSDW = fn((Fn.V_) Mmx::MMX_PACKSSDW);
    public static final int fp_MMX_PACKSSWB = fn((Fn.V_) Mmx::MMX_PACKSSWB);
    public static final int fp_MMX_PACKUSWB = fn((Fn.V_) Mmx::MMX_PACKUSWB);
    public static final int fp_MMX_PADDB = fn((Fn.V_) Mmx::MMX_PADDB);
    public static final int fp_MMX_PADDD = fn((Fn.V_) Mmx::MMX_PADDD);
    public static final int fp_MMX_PADDSB = fn((Fn.V_) Mmx::MMX_PADDSB);
    public static final int fp_MMX_PADDSW = fn((Fn.V_) Mmx::MMX_PADDSW);
    public static final int fp_MMX_PADDUSB = fn((Fn.V_) Mmx::MMX_PADDUSB);
    public static final int fp_MMX_PADDUSW = fn((Fn.V_) Mmx::MMX_PADDUSW);
    public static final int fp_MMX_PADDW = fn((Fn.V_) Mmx::MMX_PADDW);
    public static final int fp_MMX_PAND = fn((Fn.V_) Mmx::MMX_PAND);
    public static final int fp_MMX_PANDN = fn((Fn.V_) Mmx::MMX_PANDN);
    public static final int fp_MMX_PCMPEQB = fn((Fn.V_) Mmx::MMX_PCMPEQB);
    public static final int fp_MMX_PCMPEQD = fn((Fn.V_) Mmx::MMX_PCMPEQD);
    public static final int fp_MMX_PCMPEQW = fn((Fn.V_) Mmx::MMX_PCMPEQW);
    public static final int fp_MMX_PCMPGTB = fn((Fn.V_) Mmx::MMX_PCMPGTB);
    public static final int fp_MMX_PCMPGTD = fn((Fn.V_) Mmx::MMX_PCMPGTD);
    public static final int fp_MMX_PCMPGTW = fn((Fn.V_) Mmx::MMX_PCMPGTW);
    public static final int fp_MMX_PMADDWD = fn((Fn.V_) Mmx::MMX_PMADDWD);
    public static final int fp_MMX_PMULHW = fn((Fn.V_) Mmx::MMX_PMULHW);
    public static final int fp_MMX_PMULLW = fn((Fn.V_) Mmx::MMX_PMULLW);
    public static final int fp_MMX_POR = fn((Fn.V_) Mmx::MMX_POR);
    public static final int fp_MMX_PSLLD = fn((Fn.V_) Mmx::MMX_PSLLD);
    public static final int fp_MMX_PSLLQ = fn((Fn.V_) Mmx::MMX_PSLLQ);
    public static final int fp_MMX_PSLLW = fn((Fn.V_) Mmx::MMX_PSLLW);
    public static final int fp_MMX_PSRAD = fn((Fn.V_) Mmx::MMX_PSRAD);
    public static final int fp_MMX_PSRAW = fn((Fn.V_) Mmx::MMX_PSRAW);
    public static final int fp_MMX_PSRLD = fn((Fn.V_) Mmx::MMX_PSRLD);
    public static final int fp_MMX_PSRLQ = fn((Fn.V_) Mmx::MMX_PSRLQ);
    public static final int fp_MMX_PSRLW = fn((Fn.V_) Mmx::MMX_PSRLW);
    public static final int fp_MMX_PSUBB = fn((Fn.V_) Mmx::MMX_PSUBB);
    public static final int fp_MMX_PSUBD = fn((Fn.V_) Mmx::MMX_PSUBD);
    public static final int fp_MMX_PSUBSB = fn((Fn.V_) Mmx::MMX_PSUBSB);
    public static final int fp_MMX_PSUBSW = fn((Fn.V_) Mmx::MMX_PSUBSW);
    public static final int fp_MMX_PSUBUSB = fn((Fn.V_) Mmx::MMX_PSUBUSB);
    public static final int fp_MMX_PSUBUSW = fn((Fn.V_) Mmx::MMX_PSUBUSW);
    public static final int fp_MMX_PSUBW = fn((Fn.V_) Mmx::MMX_PSUBW);
    public static final int fp_MMX_PSxxD_imm8 = fn((Fn.V_) Mmx::MMX_PSxxD_imm8);
    public static final int fp_MMX_PSxxQ_imm8 = fn((Fn.V_) Mmx::MMX_PSxxQ_imm8);
    public static final int fp_MMX_PSxxW_imm8 = fn((Fn.V_) Mmx::MMX_PSxxW_imm8);
    public static final int fp_MMX_PUNPCKHBW = fn((Fn.V_) Mmx::MMX_PUNPCKHBW);
    public static final int fp_MMX_PUNPCKHDQ = fn((Fn.V_) Mmx::MMX_PUNPCKHDQ);
    public static final int fp_MMX_PUNPCKHWD = fn((Fn.V_) Mmx::MMX_PUNPCKHWD);
    public static final int fp_MMX_PUNPCKLBW = fn((Fn.V_) Mmx::MMX_PUNPCKLBW);
    public static final int fp_MMX_PUNPCKLDQ = fn((Fn.V_) Mmx::MMX_PUNPCKLDQ);
    public static final int fp_MMX_PUNPCKLWD = fn((Fn.V_) Mmx::MMX_PUNPCKLWD);
    public static final int fp_MMX_PXOR = fn((Fn.V_) Mmx::MMX_PXOR);

    public static void MMX_check_NM_EXCEPTION() {
        // MMXなしならUD(無効オペコード例外)を発生させる
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 23) == 0) {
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
     * MMX interface
     */
    public static void MMX_EMMS() {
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

    /**
     * *********** MOV
     */
    public static void MMX_MOVD_mm_rm32() {
        int op = 0;
        int src = 0;
        int idx = 0;
        int sub = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            src = ld32(ld32(Ia32.reg32_b20 + op * 4));
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.lower, src);
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.upper, 0);
    }

    public static void MMX_MOVD_rm32_mm() {
        int op = 0;
        int src = 0;
        int madr = 0;
        int idx = 0;
        int sub = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
        src = ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.lower);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(ld32(Ia32.reg32_b20 + op * 4), src);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src);
        }
    }

    public static void MMX_MOVQ_mm_mmm64() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ll));
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr));
        }
    }

    public static void MMX_MOVQ_mmm64_mm() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ll, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll));
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll));
        }
    }

    /**
     * *********** PACK
     */
    public static void MMX_PACKSSWB() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg1 = 0;
        int srcreg2 = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 8;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
            srcreg2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
            srcreg2 = srcregbuf + MMXREG.w;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        }
        for (i = 0; i < 4; i++) {
            if (lds16(srcreg1 + i * 2) > 127) {
                st8(dstregbuf + i, 127);
            } else if (lds16(srcreg1 + i * 2) < -128) {
                st8(dstregbuf + i, -128);
            } else {
                st8(dstregbuf + i, (byte) lds16(srcreg1 + i * 2));
            }
        }
        for (i = 0; i < 4; i++) {
            if (lds16(srcreg2 + i * 2) > 127) {
                st8(dstregbuf + (i + 4), 127);
            } else if (lds16(srcreg2 + i * 2) < -128) {
                st8(dstregbuf + (i + 4), -128);
            } else {
                st8(dstregbuf + (i + 4), (byte) lds16(srcreg2 + i * 2));
            }
        }
        for (i = 0; i < 8; i++) {
            st8(dstreg + i, lds8(dstregbuf + i));
        }
        leave(fp + 16);
    }

    public static void MMX_PACKSSDW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg1 = 0;
        int srcreg2 = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 8;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
            srcreg2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
            srcreg2 = srcregbuf + MMXREG.d;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        }
        for (i = 0; i < 2; i++) {
            if (ld32(srcreg1 + i * 4) > 32767) {
                st16(dstregbuf + i * 2, 32767);
            } else if (ld32(srcreg1 + i * 4) < -32768) {
                st16(dstregbuf + i * 2, -32768);
            } else {
                st16(dstregbuf + i * 2, (short) ld32(srcreg1 + i * 4));
            }
        }
        for (i = 0; i < 2; i++) {
            if (ld32(srcreg2 + i * 4) > 32767) {
                st16(dstregbuf + (i + 2) * 2, 32767);
            } else if (ld32(srcreg2 + i * 4) < -32768) {
                st16(dstregbuf + (i + 2) * 2, -32768);
            } else {
                st16(dstregbuf + (i + 2) * 2, (short) ld32(srcreg2 + i * 4));
            }
        }
        for (i = 0; i < 4; i++) {
            st16(dstreg + i * 2, lds16(dstregbuf + i * 2));
        }
        leave(fp + 16);
    }

    public static void MMX_PACKUSWB() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg1 = 0;
        int srcreg2 = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 8;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
            srcreg2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
            srcreg2 = srcregbuf + MMXREG.w;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        }
        for (i = 0; i < 4; i++) {
            if (lds16(srcreg1 + i * 2) > 255) {
                st8(dstregbuf + i, 255);
            } else if (lds16(srcreg1 + i * 2) < 0) {
                st8(dstregbuf + i, 0);
            } else {
                st8(dstregbuf + i, lds16(srcreg1 + i * 2) & 0xff);
            }
        }
        for (i = 0; i < 4; i++) {
            if (lds16(srcreg2 + i * 2) > 255) {
                st8(dstregbuf + (i + 4), 255);
            } else if (lds16(srcreg2 + i * 2) < 0) {
                st8(dstregbuf + (i + 4), 0);
            } else {
                st8(dstregbuf + (i + 4), lds16(srcreg2 + i * 2) & 0xff);
            }
        }
        for (i = 0; i < 8; i++) {
            st8(dstreg + i, ldu8(dstregbuf + i));
        }
        leave(fp + 16);
    }

    /**
     * *********** PADD
     */
    public static void MMX_PADDB() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.b;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 8; i++) {
            st8(dstreg + i, ldu8(dstreg + i) + ldu8(srcreg + i) & 0xff);
        }
        leave(fp + 16);
    }

    public static void MMX_PADDW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            st16(dstreg + i * 2, ldu16(dstreg + i * 2) + ldu16(srcreg + i * 2) & 0xffff);
        }
        leave(fp + 16);
    }

    public static void MMX_PADDD() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.d;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 2; i++) {
            st32(dstreg + i * 4, ld32(dstreg + i * 4) + ld32(srcreg + i * 4));
        }
        leave(fp + 16);
    }

    public static void MMX_PADDSB() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.b;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 8; i++) {
            int cbuf = lds8(dstreg + i) + lds8(srcreg + i);
            if (cbuf > 127) {
                st8(dstreg + i, 127);
            } else if (cbuf < -128) {
                st8(dstreg + i, -128);
            } else {
                st8(dstreg + i, (byte) cbuf);
            }
        }
        leave(fp + 16);
    }

    public static void MMX_PADDSW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            int cbuf = lds16(dstreg + i * 2) + lds16(srcreg + i * 2);
            if (cbuf > 32767) {
                st16(dstreg + i * 2, 32767);
            } else if (cbuf < -32768) {
                st16(dstreg + i * 2, -32768);
            } else {
                st16(dstreg + i * 2, (short) cbuf);
            }
        }
        leave(fp + 16);
    }

    public static void MMX_PADDUSB() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.b;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 8; i++) {
            int cbuf = ldu8(dstreg + i) + ldu8(srcreg + i);
            if (cbuf > 255) {
                st8(dstreg + i, 255);
            } else {
                st8(dstreg + i, cbuf & 0xff);
            }
        }
        leave(fp + 16);
    }

    public static void MMX_PADDUSW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            int cbuf = ldu16(dstreg + i * 2) + ldu16(srcreg + i * 2);
            if (Integer.compareUnsigned(cbuf, 65535) > 0) {
                st16(dstreg + i * 2, 65535);
            } else {
                st16(dstreg + i * 2, cbuf & 0xffff);
            }
        }
        leave(fp + 16);
    }

    /**
     * *********** PAND/ANDN,OR,XOR
     */
    public static void MMX_PAND() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.d;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        st32(dstreg, ld32(dstreg) & ld32(srcreg));
        st32(dstreg + 4, ld32(dstreg + 4) & ld32(srcreg + 4));
        leave(fp + 16);
    }

    public static void MMX_PANDN() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.d;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        // dstreg[0] = ~(dstreg[0] & srcreg[0]);
        // dstreg[1] = ~(dstreg[1] & srcreg[1]);
        st32(dstreg, ~ld32(dstreg) & ld32(srcreg));
        st32(dstreg + 4, ~ld32(dstreg + 4) & ld32(srcreg + 4));
        leave(fp + 16);
    }

    public static void MMX_POR() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.d;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        st32(dstreg, ld32(dstreg) | ld32(srcreg));
        st32(dstreg + 4, ld32(dstreg + 4) | ld32(srcreg + 4));
        leave(fp + 16);
    }

    public static void MMX_PXOR() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.d;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        st32(dstreg, ld32(dstreg) ^ ld32(srcreg));
        st32(dstreg + 4, ld32(dstreg + 4) ^ ld32(srcreg + 4));
        leave(fp + 16);
    }

    /**
     * *********** PCMPEQ
     */
    public static void MMX_PCMPEQB() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.b;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 8; i++) {
            if (ldu8(dstreg + i) == ldu8(srcreg + i)) {
                st8(dstreg + i, 0xff);
            } else {
                st8(dstreg + i, 0);
            }
        }
        leave(fp + 16);
    }

    public static void MMX_PCMPEQW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            if (ldu16(dstreg + i * 2) == ldu16(srcreg + i * 2)) {
                st16(dstreg + i * 2, 0xffff);
            } else {
                st16(dstreg + i * 2, 0);
            }
        }
        leave(fp + 16);
    }

    public static void MMX_PCMPEQD() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.d;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 2; i++) {
            if (ld32(dstreg + i * 4) == ld32(srcreg + i * 4)) {
                st32(dstreg + i * 4, 0xffffffff);
            } else {
                st32(dstreg + i * 4, 0);
            }
        }
        leave(fp + 16);
    }

    /**
     * *********** PCMPGT
     */
    public static void MMX_PCMPGTB() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.b;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 8; i++) {
            if (lds8(dstreg + i) > lds8(srcreg + i)) {
                st8(dstreg + i, -1);
            } else {
                st8(dstreg + i, 0);
            }
        }
        leave(fp + 16);
    }

    public static void MMX_PCMPGTW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            if (lds16(dstreg + i * 2) > lds16(srcreg + i * 2)) {
                st16(dstreg + i * 2, -1);
            } else {
                st16(dstreg + i * 2, 0);
            }
        }
        leave(fp + 16);
    }

    public static void MMX_PCMPGTD() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.d;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 2; i++) {
            if (ld32(dstreg + i * 4) > ld32(srcreg + i * 4)) {
                st32(dstreg + i * 4, -1);
            } else {
                st32(dstreg + i * 4, 0);
            }
        }
        leave(fp + 16);
    }

    /**
     * *********** PMADDWD
     */
    public static void MMX_PMADDWD() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int dstreg32 = 0;
        final int dstregbuf = fp + 8;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        dstreg32 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        st32(dstregbuf, lds16(srcreg) * lds16(dstreg) + lds16(srcreg + 2) * lds16(dstreg + 2));
        st32(dstregbuf + 4, lds16(srcreg + 4) * lds16(dstreg + 4) + lds16(srcreg + 6) * lds16(dstreg + 6));
        st32(dstreg32, ld32(dstregbuf));
        st32(dstreg32 + 4, ld32(dstregbuf + 4));
        leave(fp + 16);
    }

    /**
     * *********** PMUL
     */
    public static void MMX_PMULHW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            st16(dstreg + i * 2, (short) (lds16(srcreg + i * 2) * lds16(dstreg + i * 2) >> 16 & 0xffff));
        }
        leave(fp + 16);
    }

    public static void MMX_PMULLW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            st16(dstreg + i * 2, (short) (lds16(srcreg + i * 2) * lds16(dstreg + i * 2) & 0xffff));
        }
        leave(fp + 16);
    }

    /**
     * *********** PSLL
     */
    public static void MMX_PSLLW() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            shift = ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.lower);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.upper) != 0) {
                shift = 0xffffffff;
            }
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            shift = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr);
            if (Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4) != 0) {
                shift = 0xffffffff;
            }
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            // dstreg[i] = (dstreg[i] << shift);
            st16(dstreg + i * 2, (Integer.compareUnsigned(shift, 16) >= 0 ? 0 : ldu16(dstreg + i * 2) << (shift & 0xffff)) & 0xffff);
        }
    }

    public static void MMX_PSLLD() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            shift = ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.lower);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.upper) != 0) {
                shift = 0xffffffff;
            }
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            shift = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr);
            if (Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4) != 0) {
                shift = 0xffffffff;
            }
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 2; i++) {
            // dstreg[i] = (dstreg[i] << shift);
            st32(dstreg + i * 4, Integer.compareUnsigned(shift, 32) >= 0 ? 0 : ld32(dstreg + i * 4) << shift);
        }
    }

    public static void MMX_PSLLQ() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            shift = ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.lower);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.upper) != 0) {
                shift = 0xffffffff;
            }
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            shift = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr);
            if (Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4) != 0) {
                shift = 0xffffffff;
            }
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        // dstreg[0] = (dstreg[0] << shift);
        st64(dstreg, Integer.compareUnsigned(shift, 64) >= 0 ? 0L : ld64(dstreg) << (shift & 0xffffffffL));
    }

    /**
     * *********** PSRA
     */
    public static void MMX_PSRAW() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        int signval = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            shift = ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.lower);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.upper) != 0) {
                shift = 0xffffffff;
            }
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            shift = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr);
            if (Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4) != 0) {
                shift = 0xffffffff;
            }
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        // 無理やり算術シフト（怪しい）
        if (Integer.compareUnsigned(16, shift) <= 0) {
            signval = 0xffff;
        } else {
            int rshift = 16 - shift;
            signval = 0xffff >> rshift << rshift & 0xffff;
        }
        for (i = 0; i < 4; i++) {
            if (lds16(dstreg + i * 2) < 0) {
                st16(dstreg + i * 2, (ldu16(dstreg + i * 2) >> shift | signval) & 0xffff);
            } else {
                st16(dstreg + i * 2, (Integer.compareUnsigned(shift, 16) >= 0 ? 0 : ldu16(dstreg + i * 2) >> (shift & 0xffff)) & 0xffff);
            }
        }
    }

    public static void MMX_PSRAD() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        int signval = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            shift = ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.lower);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.upper) != 0) {
                shift = 0xffffffff;
            }
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            shift = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr);
            if (Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4) != 0) {
                shift = 0xffffffff;
            }
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        // 無理やり算術シフト（怪しい）
        if (Integer.compareUnsigned(32, shift) <= 0) {
            signval = 0xffffffff;
        } else {
            int rshift = 32 - shift;
            signval = 0xffffffff >>> rshift << rshift;
        }
        for (i = 0; i < 2; i++) {
            if (ld32(dstreg + i * 4) < 0) {
                st32(dstreg + i * 4, ld32(dstreg + i * 4) >>> shift | signval);
            } else {
                st32(dstreg + i * 4, Integer.compareUnsigned(shift, 32) >= 0 ? 0 : ld32(dstreg + i * 4) >>> shift);
            }
        }
    }

    /**
     * *********** PSRL
     */
    public static void MMX_PSRLW() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            shift = ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.lower);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.upper) != 0) {
                shift = 0xffffffff;
            }
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            shift = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr);
            if (Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4) != 0) {
                shift = 0xffffffff;
            }
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            // dstreg[i] = (dstreg[i] >> shift);
            st16(dstreg + i * 2, (Integer.compareUnsigned(shift, 16) >= 0 ? 0 : ldu16(dstreg + i * 2) >> (shift & 0xffff)) & 0xffff);
        }
    }

    public static void MMX_PSRLD() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            shift = ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.lower);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.upper) != 0) {
                shift = 0xffffffff;
            }
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            shift = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr);
            if (Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4) != 0) {
                shift = 0xffffffff;
            }
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 2; i++) {
            // dstreg[i] = (dstreg[i] >> shift);
            st32(dstreg + i * 4, Integer.compareUnsigned(shift, 32) >= 0 ? 0 : ld32(dstreg + i * 4) >>> shift);
        }
    }

    public static void MMX_PSRLQ() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            shift = ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.lower);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ul + FP_REG_anon.upper) != 0) {
                shift = 0xffffffff;
            }
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            shift = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr);
            if (Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4) != 0) {
                shift = 0xffffffff;
            }
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        // dstreg[0] = (dstreg[0] >> shift);
        st64(dstreg, Integer.compareUnsigned(shift, 64) >= 0 ? 0L : ld64(dstreg) >>> (shift & 0xffffffffL));
    }

    /**
     * *********** PSLL(imm8),PSRL(imm8),PSRA(imm8)
     */
    public static void MMX_PSxxW_imm8() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        int signval = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        {
            shift = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        switch (idx) {
        case 2:
            for (i = 0; i < 4; i++) {
                st16(dstreg + i * 2, (Integer.compareUnsigned(shift, 16) >= 0 ? 0 : ldu16(dstreg + i * 2) >> (shift & 0xffff)) & 0xffff);
            }
            break;
        case 4:
            if (Integer.compareUnsigned(16, shift) <= 0) {
                signval = 0xffff;
            } else {
                int rshift = 16 - shift;
                signval = 0xffff >> rshift << rshift & 0xffff;
            }
            for (i = 0; i < 4; i++) {
                if (lds16(dstreg + i * 2) < 0) {
                    st16(dstreg + i * 2, (ldu16(dstreg + i * 2) >> shift | signval) & 0xffff);
                } else {
                    st16(dstreg + i * 2, (Integer.compareUnsigned(shift, 16) >= 0 ? 0 : ldu16(dstreg + i * 2) >> (shift & 0xffff)) & 0xffff);
                }
            }
            break;
        case 6:
            for (i = 0; i < 4; i++) {
                st16(dstreg + i * 2, (Integer.compareUnsigned(shift, 16) >= 0 ? 0 : ldu16(dstreg + i * 2) << (shift & 0xffff)) & 0xffff);
            }
            break;
        default:
            break;
        }
    }

    public static void MMX_PSxxD_imm8() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        int signval = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        {
            shift = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        switch (idx) {
        case 2:
            for (i = 0; i < 2; i++) {
                st32(dstreg + i * 4, Integer.compareUnsigned(shift, 32) >= 0 ? 0 : ld32(dstreg + i * 4) >>> shift);
            }
            break;
        case 4:
            if (Integer.compareUnsigned(32, shift) <= 0) {
                signval = 0xffffffff;
            } else {
                int rshift = 32 - shift;
                signval = 0xffffffff >>> rshift << rshift;
            }
            for (i = 0; i < 2; i++) {
                if (ld32(dstreg + i * 4) < 0) {
                    st32(dstreg + i * 4, ld32(dstreg + i * 4) >>> shift | signval);
                } else {
                    st32(dstreg + i * 4, Integer.compareUnsigned(shift, 32) >= 0 ? 0 : ld32(dstreg + i * 4) >>> shift);
                }
            }
            break;
        case 6:
            for (i = 0; i < 2; i++) {
                st32(dstreg + i * 4, Integer.compareUnsigned(shift, 32) >= 0 ? 0 : ld32(dstreg + i * 4) << shift);
            }
            break;
        default:
            break;
        }
    }

    public static void MMX_PSxxQ_imm8() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        {
            shift = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        switch (idx) {
        case 2:
            st64(dstreg, Integer.compareUnsigned(shift, 64) >= 0 ? 0L : ld64(dstreg) >>> (shift & 0xffffffffL));
            // XXX: LSBが取り残されるのでごまかし（環境依存？）
            break;
        case 4:
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
            break;
        case 6:
            st64(dstreg, Integer.compareUnsigned(shift, 64) >= 0 ? 0L : ld64(dstreg) << (shift & 0xffffffffL));
            // XXX: MSBが取り残されるのでごまかし（環境依存？）
            break;
        default:
            break;
        }
    }

    /**
     * *********** PSUB
     */
    public static void MMX_PSUBB() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.b;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 8; i++) {
            st8(dstreg + i, ldu8(dstreg + i) - ldu8(srcreg + i) & 0xff);
        }
        leave(fp + 16);
    }

    public static void MMX_PSUBW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            st16(dstreg + i * 2, ldu16(dstreg + i * 2) - ldu16(srcreg + i * 2) & 0xffff);
        }
        leave(fp + 16);
    }

    public static void MMX_PSUBD() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.d;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 2; i++) {
            st32(dstreg + i * 4, ld32(dstreg + i * 4) - ld32(srcreg + i * 4));
        }
        leave(fp + 16);
    }

    public static void MMX_PSUBSB() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.b;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 8; i++) {
            int cbuf = lds8(dstreg + i) - lds8(srcreg + i);
            if (cbuf > 127) {
                st8(dstreg + i, 127);
            } else if (cbuf < -128) {
                st8(dstreg + i, -128);
            } else {
                st8(dstreg + i, (byte) cbuf);
            }
        }
        leave(fp + 16);
    }

    public static void MMX_PSUBSW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            int cbuf = lds16(dstreg + i * 2) - lds16(srcreg + i * 2);
            if (cbuf > 32767) {
                st16(dstreg + i * 2, 32767);
            } else if (cbuf < -32768) {
                st16(dstreg + i * 2, -32768);
            } else {
                st16(dstreg + i * 2, (short) cbuf);
            }
        }
        leave(fp + 16);
    }

    public static void MMX_PSUBUSB() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.b;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 8; i++) {
            int cbuf = ldu8(dstreg + i) - ldu8(srcreg + i);
            if (cbuf > 255) {
                st8(dstreg + i, 255);
            } else if (cbuf < 0) {
                st8(dstreg + i, 0);
            } else {
                st8(dstreg + i, cbuf & 0xff);
            }
        }
        leave(fp + 16);
    }

    public static void MMX_PSUBUSW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            int cbuf = ldu16(dstreg + i * 2) - ldu16(srcreg + i * 2);
            if (cbuf > 65535) {
                st16(dstreg + i * 2, 65535);
            } else if (cbuf < 0) {
                st16(dstreg + i * 2, 0);
            } else {
                st16(dstreg + i * 2, cbuf & 0xffff);
            }
        }
        leave(fp + 16);
    }

    /**
     * *********** PUNPCK
     */
    public static void MMX_PUNPCKHBW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 8;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.b;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            st8(dstregbuf + i * 2, ldu8(dstreg + (i + 4)));
            st8(dstregbuf + (i * 2 + 1), ldu8(srcreg + (i + 4)));
        }
        for (i = 0; i < 8; i++) {
            st8(dstreg + i, ldu8(dstregbuf + i));
        }
        leave(fp + 16);
    }

    public static void MMX_PUNPCKHWD() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 8;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 2; i++) {
            st16(dstregbuf + i * 2 * 2, ldu16(dstreg + (i + 2) * 2));
            st16(dstregbuf + (i * 2 + 1) * 2, ldu16(srcreg + (i + 2) * 2));
        }
        for (i = 0; i < 4; i++) {
            st16(dstreg + i * 2, ldu16(dstregbuf + i * 2));
        }
        leave(fp + 16);
    }

    public static void MMX_PUNPCKHDQ() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 8;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.d;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        st32(dstregbuf, ld32(dstreg + 4));
        st32(dstregbuf + 4, ld32(srcreg + 4));
        st32(dstreg, ld32(dstregbuf));
        st32(dstreg + 4, ld32(dstregbuf + 4));
        leave(fp + 16);
    }

    public static void MMX_PUNPCKLBW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 8;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.b;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 4; i++) {
            st8(dstregbuf + i * 2, ldu8(dstreg + i));
            st8(dstregbuf + (i * 2 + 1), ldu8(srcreg + i));
        }
        for (i = 0; i < 8; i++) {
            st8(dstreg + i, ldu8(dstregbuf + i));
        }
        leave(fp + 16);
    }

    public static void MMX_PUNPCKLWD() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 8;
        int i = 0;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.w;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        for (i = 0; i < 2; i++) {
            st16(dstregbuf + i * 2 * 2, ldu16(dstreg + i * 2));
            st16(dstregbuf + (i * 2 + 1) * 2, ldu16(srcreg + i * 2));
        }
        for (i = 0; i < 4; i++) {
            st16(dstreg + i * 2, ldu16(dstregbuf + i * 2));
        }
        leave(fp + 16);
    }

    public static void MMX_PUNPCKLDQ() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcregbuf = fp + 0;
        int srcreg = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 8;
        MMX_check_NM_EXCEPTION();
        MMX_setTag();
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
            srcreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcregbuf + MMXREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcregbuf + MMXREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            srcreg = srcregbuf + MMXREG.d;
        }
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        st32(dstregbuf, ld32(dstreg));
        st32(dstregbuf + 4, ld32(srcreg));
        st32(dstreg, ld32(dstregbuf));
        st32(dstreg + 4, ld32(dstregbuf + 4));
        leave(fp + 16);
    }
}

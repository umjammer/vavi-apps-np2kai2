// ported from np2kai: i386c/ia32/instructions/ssse3/ssse3.c

package vavi.apps.np2kai2.i386c.ia32.instructions.ssse3;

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
import vavi.apps.np2kai2.struct.XMM_REG;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ssse3.c
 */
@SuppressWarnings("unused")
public final class Ssse3 {

    private Ssse3() {}

    public static final int fp_SSSE3_PABSB = fn((Fn.V_) Ssse3::SSSE3_PABSB);
    public static final int fp_SSSE3_PABSB_MM = fn((Fn.V_) Ssse3::SSSE3_PABSB_MM);
    public static final int fp_SSSE3_PABSD = fn((Fn.V_) Ssse3::SSSE3_PABSD);
    public static final int fp_SSSE3_PABSD_MM = fn((Fn.V_) Ssse3::SSSE3_PABSD_MM);
    public static final int fp_SSSE3_PABSW = fn((Fn.V_) Ssse3::SSSE3_PABSW);
    public static final int fp_SSSE3_PABSW_MM = fn((Fn.V_) Ssse3::SSSE3_PABSW_MM);
    public static final int fp_SSSE3_PALIGNR = fn((Fn.V_) Ssse3::SSSE3_PALIGNR);
    public static final int fp_SSSE3_PALIGNR_MM = fn((Fn.V_) Ssse3::SSSE3_PALIGNR_MM);
    public static final int fp_SSSE3_PHADDD = fn((Fn.V_) Ssse3::SSSE3_PHADDD);
    public static final int fp_SSSE3_PHADDD_MM = fn((Fn.V_) Ssse3::SSSE3_PHADDD_MM);
    public static final int fp_SSSE3_PHADDSW = fn((Fn.V_) Ssse3::SSSE3_PHADDSW);
    public static final int fp_SSSE3_PHADDSW_MM = fn((Fn.V_) Ssse3::SSSE3_PHADDSW_MM);
    public static final int fp_SSSE3_PHADDW = fn((Fn.V_) Ssse3::SSSE3_PHADDW);
    public static final int fp_SSSE3_PHADDW_MM = fn((Fn.V_) Ssse3::SSSE3_PHADDW_MM);
    public static final int fp_SSSE3_PHSUBD = fn((Fn.V_) Ssse3::SSSE3_PHSUBD);
    public static final int fp_SSSE3_PHSUBD_MM = fn((Fn.V_) Ssse3::SSSE3_PHSUBD_MM);
    public static final int fp_SSSE3_PHSUBSW = fn((Fn.V_) Ssse3::SSSE3_PHSUBSW);
    public static final int fp_SSSE3_PHSUBSW_MM = fn((Fn.V_) Ssse3::SSSE3_PHSUBSW_MM);
    public static final int fp_SSSE3_PHSUBW = fn((Fn.V_) Ssse3::SSSE3_PHSUBW);
    public static final int fp_SSSE3_PHSUBW_MM = fn((Fn.V_) Ssse3::SSSE3_PHSUBW_MM);
    public static final int fp_SSSE3_PMADDUBSW = fn((Fn.V_) Ssse3::SSSE3_PMADDUBSW);
    public static final int fp_SSSE3_PMADDUBSW_MM = fn((Fn.V_) Ssse3::SSSE3_PMADDUBSW_MM);
    public static final int fp_SSSE3_PMULHRSW = fn((Fn.V_) Ssse3::SSSE3_PMULHRSW);
    public static final int fp_SSSE3_PMULHRSW_MM = fn((Fn.V_) Ssse3::SSSE3_PMULHRSW_MM);
    public static final int fp_SSSE3_PSHUFB = fn((Fn.V_) Ssse3::SSSE3_PSHUFB);
    public static final int fp_SSSE3_PSHUFB_MM = fn((Fn.V_) Ssse3::SSSE3_PSHUFB_MM);
    public static final int fp_SSSE3_PSIGNB = fn((Fn.V_) Ssse3::SSSE3_PSIGNB);
    public static final int fp_SSSE3_PSIGNB_MM = fn((Fn.V_) Ssse3::SSSE3_PSIGNB_MM);
    public static final int fp_SSSE3_PSIGND = fn((Fn.V_) Ssse3::SSSE3_PSIGND);
    public static final int fp_SSSE3_PSIGND_MM = fn((Fn.V_) Ssse3::SSSE3_PSIGND_MM);
    public static final int fp_SSSE3_PSIGNW = fn((Fn.V_) Ssse3::SSSE3_PSIGNW);
    public static final int fp_SSSE3_PSIGNW_MM = fn((Fn.V_) Ssse3::SSSE3_PSIGNW_MM);

    public static void SSSE3_check_NM_EXCEPTION() {
        // SSSE3 Ȃ  Ȃ UD(     I y R [ h  O) 𔭐
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 9) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        // G ~     [ V     Ȃ UD(     I y R [ h  O) 𔭐
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 2) != 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        // ^ X N X C b `    NM( f o C X g p s  O) 𔭐
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 3) != 0) {
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
    }

    public static void SSSE3_setTag() {
    }

    /**
     * mmx.c ̂ ̂Ɠ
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
     * R [ h       Ȃ ̂ł ⋭   ɋ  ʉ
     * xmm/m128 -> xmm
     */
    public static void SSE_PART_GETDATA1DATA2_PD(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSSE3_check_NM_EXCEPTION();
        SSSE3_setTag();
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
        SSSE3_check_NM_EXCEPTION();
        SSSE3_setTag();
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

    public static void SSSE3_PSHUFB() {
        final int fp = enter(48);
        int i = 0;
        final int dstbuf = fp + 0;
        final int data2buf = fp + 16;
        final int data1_p = fp + 32;
        final int data2_p = fp + 36;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            if ((ldu8(ld32(data2_p) + i) & 0x80) != 0) {
                st8(dstbuf + i, 0);
            } else {
                st8(dstbuf + i, ldu8(ld32(data1_p) + (ldu8(ld32(data2_p) + i) & 0xf)));
            }
        }
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, ldu8(dstbuf + i));
        }
        leave(fp + 48);
    }

    public static void SSSE3_PSHUFB_MM() {
        final int fp = enter(32);
        int i = 0;
        final int dstbuf = fp + 0;
        final int data2buf = fp + 8;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            if ((ldu8(ld32(data2_p) + i) & 128) != 0) {
                st8(dstbuf + i, 0);
            } else {
                st8(dstbuf + i, ldu8(ld32(data1_p) + (ldu8(ld32(data2_p) + i) & 0x7)));
            }
        }
        for (i = 0; i < 8; i++) {
            st8(ld32(data1_p) + i, ldu8(dstbuf + i));
        }
        leave(fp + 32);
    }

    public static void SSSE3_PHADDW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        st16(ld32(data1_p), ldu16(ld32(data1_p) + 2) + ldu16(ld32(data1_p)) & 0xffff);
        st16(ld32(data1_p) + 2, ldu16(ld32(data1_p) + 6) + ldu16(ld32(data1_p) + 4) & 0xffff);
        st16(ld32(data1_p) + 4, ldu16(ld32(data1_p) + 10) + ldu16(ld32(data1_p) + 8) & 0xffff);
        st16(ld32(data1_p) + 6, ldu16(ld32(data1_p) + 14) + ldu16(ld32(data1_p) + 12) & 0xffff);
        st16(ld32(data1_p) + 8, ldu16(ld32(data2_p) + 2) + ldu16(ld32(data2_p)) & 0xffff);
        st16(ld32(data1_p) + 10, ldu16(ld32(data2_p) + 6) + ldu16(ld32(data2_p) + 4) & 0xffff);
        st16(ld32(data1_p) + 12, ldu16(ld32(data2_p) + 10) + ldu16(ld32(data2_p) + 8) & 0xffff);
        st16(ld32(data1_p) + 14, ldu16(ld32(data2_p) + 14) + ldu16(ld32(data2_p) + 12) & 0xffff);
        leave(fp + 32);
    }

    public static void SSSE3_PHADDW_MM() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        st16(ld32(data1_p), ldu16(ld32(data1_p) + 2) + ldu16(ld32(data1_p)) & 0xffff);
        st16(ld32(data1_p) + 2, ldu16(ld32(data1_p) + 6) + ldu16(ld32(data1_p) + 4) & 0xffff);
        st16(ld32(data1_p) + 4, ldu16(ld32(data2_p) + 2) + ldu16(ld32(data2_p)) & 0xffff);
        st16(ld32(data1_p) + 6, ldu16(ld32(data2_p) + 6) + ldu16(ld32(data2_p) + 4) & 0xffff);
        leave(fp + 16);
    }

    public static void SSSE3_PHADDD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), ld32(ld32(data1_p) + 4) + ld32(ld32(data1_p)));
        st32(ld32(data1_p) + 4, ld32(ld32(data1_p) + 12) + ld32(ld32(data1_p) + 8));
        st32(ld32(data1_p) + 8, ld32(ld32(data2_p) + 4) + ld32(ld32(data2_p)));
        st32(ld32(data1_p) + 12, ld32(ld32(data2_p) + 12) + ld32(ld32(data2_p) + 8));
        leave(fp + 32);
    }

    public static void SSSE3_PHADDD_MM() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), ld32(ld32(data1_p) + 4) + ld32(ld32(data1_p)));
        st32(ld32(data1_p) + 4, ld32(ld32(data2_p) + 4) + ld32(ld32(data2_p)));
        leave(fp + 16);
    }

    public static void SSSE3_PHADDSW() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int tmpsinedcalc = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            tmpsinedcalc = lds16(ld32(data1_p) + (i * 2 + 0) * 2) + lds16(ld32(data1_p) + (i * 2 + 1) * 2);
            st16(ld32(data1_p) + (i + 0) * 2, (short) (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc));
            tmpsinedcalc = lds16(ld32(data2_p) + (i * 2 + 0) * 2) + lds16(ld32(data2_p) + (i * 2 + 1) * 2);
            st16(ld32(data1_p) + (i + 4) * 2, (short) (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc));
        }
        leave(fp + 32);
    }

    public static void SSSE3_PHADDSW_MM() {
        final int fp = enter(16);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int tmpsinedcalc = 0;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            tmpsinedcalc = lds16(ld32(data1_p) + (i * 2 + 0) * 2) + lds16(ld32(data1_p) + (i * 2 + 1) * 2);
            st16(ld32(data1_p) + (i + 0) * 2, (short) (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc));
            tmpsinedcalc = lds16(ld32(data2_p) + (i * 2 + 0) * 2) + lds16(ld32(data2_p) + (i * 2 + 1) * 2);
            st16(ld32(data1_p) + (i + 2) * 2, (short) (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc));
        }
        leave(fp + 16);
    }

    public static void SSSE3_PMADDUBSW() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int tmpsinedcalc = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            tmpsinedcalc = lds16(ld32(data1_p) + (i * 2 + 0) * 2) * lds16(ld32(data2_p) + (i * 2 + 0) * 2) + lds16(ld32(data1_p) + (i * 2 + 1) * 2) * lds16(ld32(data2_p) + (i * 2 + 1) * 2);
            st16(ld32(data1_p) + i * 2, (short) (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc));
        }
        leave(fp + 32);
    }

    public static void SSSE3_PMADDUBSW_MM() {
        final int fp = enter(16);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int tmpsinedcalc = 0;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            tmpsinedcalc = lds16(ld32(data1_p) + (i * 2 + 0) * 2) * lds16(ld32(data2_p) + (i * 2 + 0) * 2) + lds16(ld32(data1_p) + (i * 2 + 1) * 2) * lds16(ld32(data2_p) + (i * 2 + 1) * 2);
            st16(ld32(data1_p) + i * 2, (short) (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc));
        }
        leave(fp + 16);
    }

    public static void SSSE3_PHSUBW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        st16(ld32(data1_p), ldu16(ld32(data1_p)) - ldu16(ld32(data1_p) + 2) & 0xffff);
        st16(ld32(data1_p) + 2, ldu16(ld32(data1_p) + 4) - ldu16(ld32(data1_p) + 6) & 0xffff);
        st16(ld32(data1_p) + 4, ldu16(ld32(data1_p) + 8) - ldu16(ld32(data1_p) + 10) & 0xffff);
        st16(ld32(data1_p) + 6, ldu16(ld32(data1_p) + 12) - ldu16(ld32(data1_p) + 14) & 0xffff);
        st16(ld32(data1_p) + 8, ldu16(ld32(data2_p)) - ldu16(ld32(data2_p) + 2) & 0xffff);
        st16(ld32(data1_p) + 10, ldu16(ld32(data2_p) + 4) - ldu16(ld32(data2_p) + 6) & 0xffff);
        st16(ld32(data1_p) + 12, ldu16(ld32(data2_p) + 8) - ldu16(ld32(data2_p) + 10) & 0xffff);
        st16(ld32(data1_p) + 14, ldu16(ld32(data2_p) + 12) - ldu16(ld32(data2_p) + 14) & 0xffff);
        leave(fp + 32);
    }

    public static void SSSE3_PHSUBW_MM() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        st16(ld32(data1_p), ldu16(ld32(data1_p)) - ldu16(ld32(data1_p) + 2) & 0xffff);
        st16(ld32(data1_p) + 2, ldu16(ld32(data1_p) + 4) - ldu16(ld32(data1_p) + 6) & 0xffff);
        st16(ld32(data1_p) + 4, ldu16(ld32(data2_p)) - ldu16(ld32(data2_p) + 2) & 0xffff);
        st16(ld32(data1_p) + 6, ldu16(ld32(data2_p) + 4) - ldu16(ld32(data2_p) + 6) & 0xffff);
        leave(fp + 16);
    }

    public static void SSSE3_PHSUBD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), ld32(ld32(data1_p)) - ld32(ld32(data1_p) + 4));
        st32(ld32(data1_p) + 4, ld32(ld32(data1_p) + 8) - ld32(ld32(data1_p) + 12));
        st32(ld32(data1_p) + 8, ld32(ld32(data2_p)) - ld32(ld32(data2_p) + 4));
        st32(ld32(data1_p) + 12, ld32(ld32(data2_p) + 8) - ld32(ld32(data2_p) + 12));
        leave(fp + 32);
    }

    public static void SSSE3_PHSUBD_MM() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), ld32(ld32(data1_p)) - ld32(ld32(data1_p) + 4));
        st32(ld32(data1_p) + 4, ld32(ld32(data2_p)) - ld32(ld32(data2_p) + 4));
        leave(fp + 16);
    }

    public static void SSSE3_PHSUBSW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int tmpsinedcalc = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        tmpsinedcalc = ldu16(ld32(data1_p)) - ldu16(ld32(data1_p) + 2);
        st16(ld32(data1_p), (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        tmpsinedcalc = ldu16(ld32(data1_p) + 4) - ldu16(ld32(data1_p) + 6);
        st16(ld32(data1_p) + 2, (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        tmpsinedcalc = ldu16(ld32(data1_p) + 8) - ldu16(ld32(data1_p) + 10);
        st16(ld32(data1_p) + 4, (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        tmpsinedcalc = ldu16(ld32(data1_p) + 12) - ldu16(ld32(data1_p) + 14);
        st16(ld32(data1_p) + 6, (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        tmpsinedcalc = ldu16(ld32(data2_p)) - ldu16(ld32(data2_p) + 2);
        st16(ld32(data1_p) + 8, (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        tmpsinedcalc = ldu16(ld32(data2_p) + 4) - ldu16(ld32(data2_p) + 6);
        st16(ld32(data1_p) + 10, (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        tmpsinedcalc = ldu16(ld32(data2_p) + 8) - ldu16(ld32(data2_p) + 10);
        st16(ld32(data1_p) + 12, (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        tmpsinedcalc = ldu16(ld32(data2_p) + 12) - ldu16(ld32(data2_p) + 14);
        st16(ld32(data1_p) + 14, (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        leave(fp + 32);
    }

    public static void SSSE3_PHSUBSW_MM() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int tmpsinedcalc = 0;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        tmpsinedcalc = ldu16(ld32(data1_p)) - ldu16(ld32(data1_p) + 2);
        st16(ld32(data1_p), (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        tmpsinedcalc = ldu16(ld32(data1_p) + 4) - ldu16(ld32(data1_p) + 6);
        st16(ld32(data1_p) + 2, (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        tmpsinedcalc = ldu16(ld32(data2_p)) - ldu16(ld32(data2_p) + 2);
        st16(ld32(data1_p) + 4, (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        tmpsinedcalc = ldu16(ld32(data2_p) + 4) - ldu16(ld32(data2_p) + 6);
        st16(ld32(data1_p) + 6, (tmpsinedcalc > 32767 ? 32767 : tmpsinedcalc < -32768 ? -32768 : tmpsinedcalc) & 0xffff);
        leave(fp + 16);
    }

    public static void SSSE3_PSIGNB() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, lds8(ld32(data2_p) + i) < 0 ? -1 : lds8(ld32(data2_p) + i) > 0 ? 1 : 0);
        }
        leave(fp + 32);
    }

    public static void SSSE3_PSIGNB_MM() {
        final int fp = enter(16);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            if (lds8(ld32(data2_p) + i) < 0) {
                st8(ld32(data1_p) + i, (byte) (-lds8(ld32(data1_p) + i)));
            } else if (lds8(ld32(data2_p) + i) == 0) {
                st8(ld32(data1_p) + i, 0);
            }
        }
        leave(fp + 16);
    }

    public static void SSSE3_PSIGNW() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, lds16(ld32(data2_p) + i * 2) < 0 ? -1 : lds16(ld32(data2_p) + i * 2) > 0 ? 1 : 0);
        }
        leave(fp + 32);
    }

    public static void SSSE3_PSIGNW_MM() {
        final int fp = enter(16);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            if (lds16(ld32(data2_p) + i * 2) < 0) {
                st16(ld32(data1_p) + i * 2, (short) (-lds16(ld32(data1_p) + i * 2)));
            } else if (lds16(ld32(data2_p) + i * 2) == 0) {
                st16(ld32(data1_p) + i * 2, 0);
            }
        }
        leave(fp + 16);
    }

    public static void SSSE3_PSIGND() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(ld32(data2_p) + i * 4) < 0 ? -1 : ld32(ld32(data2_p) + i * 4) > 0 ? 1 : 0);
        }
        leave(fp + 32);
    }

    public static void SSSE3_PSIGND_MM() {
        final int fp = enter(16);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            if (ld32(ld32(data2_p) + i * 4) < 0) {
                st32(ld32(data1_p) + i * 4, -ld32(ld32(data1_p) + i * 4));
            } else if (ld32(ld32(data2_p) + i * 4) == 0) {
                st32(ld32(data1_p) + i * 4, 0);
            }
        }
        leave(fp + 16);
    }

    public static void SSSE3_PMULHRSW() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int tmpsinedcalc = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            tmpsinedcalc = (lds16(ld32(data1_p) + i * 2) * lds16(ld32(data2_p) + i * 2) >> 14) + 1 >> 1;
            st16(ld32(data1_p) + i * 2, (short) (tmpsinedcalc & 0xffff));
        }
        leave(fp + 32);
    }

    public static void SSSE3_PMULHRSW_MM() {
        final int fp = enter(16);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int tmpsinedcalc = 0;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            tmpsinedcalc = (lds16(ld32(data1_p) + i * 2) * lds16(ld32(data2_p) + i * 2) >> 14) + 1 >> 1;
            st16(ld32(data1_p) + i * 2, (short) (tmpsinedcalc & 0xffff));
        }
        leave(fp + 16);
    }

    public static void SSSE3_PABSB() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, (byte) Libc.abs(lds8(ld32(data2_p) + i)));
        }
        leave(fp + 32);
    }

    public static void SSSE3_PABSB_MM() {
        final int fp = enter(16);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st8(ld32(data1_p) + i, (byte) Libc.abs(lds8(ld32(data2_p) + i)));
        }
        leave(fp + 16);
    }

    public static void SSSE3_PABSW() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, (short) Libc.abs(lds16(ld32(data2_p) + i * 2)));
        }
        leave(fp + 32);
    }

    public static void SSSE3_PABSW_MM() {
        final int fp = enter(16);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st16(ld32(data1_p) + i * 2, (short) Libc.abs(lds16(ld32(data2_p) + i * 2)));
        }
        leave(fp + 16);
    }

    public static void SSSE3_PABSD() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, Libc.abs(ld32(ld32(data2_p) + i * 4)));
        }
        leave(fp + 32);
    }

    public static void SSSE3_PABSD_MM() {
        final int fp = enter(16);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st32(ld32(data1_p) + i * 4, Libc.abs(ld32(ld32(data2_p) + i * 4)));
        }
        leave(fp + 16);
    }

    public static void SSSE3_PALIGNR() {
        final int fp = enter(32);
        int op = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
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
        if (Integer.compareUnsigned(op, 15) > 0) {
            op -= 16;
            if (Integer.compareUnsigned(op, 15) > 0) {
                st64(ld32(data1_p), 0L);
                st64(ld32(data1_p) + 8, 0L);
            } else {
                if (Integer.compareUnsigned(op, 7) > 0) {
                    st64(ld32(data1_p), ld64(ld32(data1_p) + 8));
                    op -= 8;
                }
                op <<= 3;
                if (op != 0) {
                    st64(ld32(data1_p) + 8, ld64(ld32(data1_p) + 8) << op | ld64(ld32(data1_p)) >>> 64 - op);
                    st64(ld32(data1_p), ld64(ld32(data1_p)) << op);
                }
            }
        } else {
            op <<= 3;
            if (Integer.compareUnsigned(op, 64) > 0) {
                op -= 64;
                st64(ld32(data1_p), ld64(ld32(data2_p) + 8) >>> op | ld64(ld32(data1_p)) << 64 - op);
                st64(ld32(data1_p) + 8, ld64(ld32(data1_p)) >>> op | ld64(ld32(data1_p) + 8) << 64 - op);
            } else if (op == 64) {
                st64(ld32(data1_p), ld64(ld32(data1_p) + 8));
                st64(ld32(data1_p) + 8, ld64(ld32(data2_p) + 8));
            } else if (op != 0) {
                op -= 64;
                st64(ld32(data1_p), ld64(ld32(data2_p)) >>> op | ld64(ld32(data2_p) + 8) << 64 - op);
                st64(ld32(data1_p) + 8, ld64(ld32(data2_p) + 8) >>> op | ld64(ld32(data1_p)) << 64 - op);
            }
        }
        leave(fp + 32);
    }

    public static void SSSE3_PALIGNR_MM() {
        final int fp = enter(16);
        int op = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        MMX_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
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
        if (Integer.compareUnsigned(op, 7) > 0) {
            op -= 8;
            if (Integer.compareUnsigned(op, 7) > 0) {
                st32(ld32(data1_p), 0);
                st32(ld32(data1_p) + 4, 0);
            } else {
                if (Integer.compareUnsigned(op, 3) > 0) {
                    st32(ld32(data1_p), ld32(ld32(data1_p) + 4));
                    op -= 4;
                }
                op <<= 3;
                if (op != 0) {
                    st32(ld32(data1_p) + 4, ld32(ld32(data1_p) + 4) << op | ld32(ld32(data1_p)) >>> 32 - op);
                    st32(ld32(data1_p), ld32(ld32(data1_p)) << op);
                }
            }
        } else {
            op <<= 3;
            if (Integer.compareUnsigned(op, 32) > 0) {
                op -= 32;
                st32(ld32(data1_p), ld32(ld32(data2_p) + 4) >>> op | ld32(ld32(data1_p)) << 32 - op);
                st32(ld32(data1_p) + 4, ld32(ld32(data1_p)) >>> op | ld32(ld32(data1_p) + 4) << 32 - op);
            } else if (op == 32) {
                st32(ld32(data1_p), ld32(ld32(data1_p) + 4));
                st32(ld32(data1_p) + 4, ld32(ld32(data2_p) + 4));
            } else if (op != 0) {
                op -= 32;
                st32(ld32(data1_p), ld32(ld32(data2_p)) >>> op | ld32(ld32(data2_p) + 4) << 32 - op);
                st32(ld32(data1_p) + 4, ld32(ld32(data2_p) + 4) >>> op | ld32(ld32(data1_p)) << 32 - op);
            }
        }
        leave(fp + 16);
    }
}

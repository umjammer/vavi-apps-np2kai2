// ported from np2kai: i386c/ia32/instructions/sse4/sse4_1.c

package vavi.apps.np2kai2.i386c.ia32.instructions.sse4;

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
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.XMM_REG;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sse4_1.c
 */
@SuppressWarnings("unused")
public final class Sse4_1 {

    private Sse4_1() {}

    public static final int fp_SSE4_1_BLENDVPD = fn((Fn.V_) Sse4_1::SSE4_1_BLENDVPD);
    public static final int fp_SSE4_1_BLENDVPS = fn((Fn.V_) Sse4_1::SSE4_1_BLENDVPS);
    public static final int fp_SSE4_1_DPPD = fn((Fn.V_) Sse4_1::SSE4_1_DPPD);
    public static final int fp_SSE4_1_DPPS = fn((Fn.V_) Sse4_1::SSE4_1_DPPS);
    public static final int fp_SSE4_1_INSERTPS = fn((Fn.V_) Sse4_1::SSE4_1_INSERTPS);
    public static final int fp_SSE4_1_MOVNTDQA = fn((Fn.V_) Sse4_1::SSE4_1_MOVNTDQA);
    public static final int fp_SSE4_1_MPSADBW = fn((Fn.V_) Sse4_1::SSE4_1_MPSADBW);
    public static final int fp_SSE4_1_PACKUSDW = fn((Fn.V_) Sse4_1::SSE4_1_PACKUSDW);
    public static final int fp_SSE4_1_PBLENDPD = fn((Fn.V_) Sse4_1::SSE4_1_PBLENDPD);
    public static final int fp_SSE4_1_PBLENDPS = fn((Fn.V_) Sse4_1::SSE4_1_PBLENDPS);
    public static final int fp_SSE4_1_PBLENDVB = fn((Fn.V_) Sse4_1::SSE4_1_PBLENDVB);
    public static final int fp_SSE4_1_PBLENDW = fn((Fn.V_) Sse4_1::SSE4_1_PBLENDW);
    public static final int fp_SSE4_1_PCMPEQQ = fn((Fn.V_) Sse4_1::SSE4_1_PCMPEQQ);
    public static final int fp_SSE4_1_PEXTRACTPS = fn((Fn.V_) Sse4_1::SSE4_1_PEXTRACTPS);
    public static final int fp_SSE4_1_PEXTRB = fn((Fn.V_) Sse4_1::SSE4_1_PEXTRB);
    public static final int fp_SSE4_1_PEXTRD = fn((Fn.V_) Sse4_1::SSE4_1_PEXTRD);
    public static final int fp_SSE4_1_PEXTRW = fn((Fn.V_) Sse4_1::SSE4_1_PEXTRW);
    public static final int fp_SSE4_1_PHMINPOSUW = fn((Fn.V_) Sse4_1::SSE4_1_PHMINPOSUW);
    public static final int fp_SSE4_1_PINSRB = fn((Fn.V_) Sse4_1::SSE4_1_PINSRB);
    public static final int fp_SSE4_1_PINSRD = fn((Fn.V_) Sse4_1::SSE4_1_PINSRD);
    public static final int fp_SSE4_1_PMAXSB = fn((Fn.V_) Sse4_1::SSE4_1_PMAXSB);
    public static final int fp_SSE4_1_PMAXSD = fn((Fn.V_) Sse4_1::SSE4_1_PMAXSD);
    public static final int fp_SSE4_1_PMAXUD = fn((Fn.V_) Sse4_1::SSE4_1_PMAXUD);
    public static final int fp_SSE4_1_PMAXUW = fn((Fn.V_) Sse4_1::SSE4_1_PMAXUW);
    public static final int fp_SSE4_1_PMINSB = fn((Fn.V_) Sse4_1::SSE4_1_PMINSB);
    public static final int fp_SSE4_1_PMINSD = fn((Fn.V_) Sse4_1::SSE4_1_PMINSD);
    public static final int fp_SSE4_1_PMINUD = fn((Fn.V_) Sse4_1::SSE4_1_PMINUD);
    public static final int fp_SSE4_1_PMINUW = fn((Fn.V_) Sse4_1::SSE4_1_PMINUW);
    public static final int fp_SSE4_1_PMOVSXBD = fn((Fn.V_) Sse4_1::SSE4_1_PMOVSXBD);
    public static final int fp_SSE4_1_PMOVSXBQ = fn((Fn.V_) Sse4_1::SSE4_1_PMOVSXBQ);
    public static final int fp_SSE4_1_PMOVSXBW = fn((Fn.V_) Sse4_1::SSE4_1_PMOVSXBW);
    public static final int fp_SSE4_1_PMOVSXDQ = fn((Fn.V_) Sse4_1::SSE4_1_PMOVSXDQ);
    public static final int fp_SSE4_1_PMOVSXWD = fn((Fn.V_) Sse4_1::SSE4_1_PMOVSXWD);
    public static final int fp_SSE4_1_PMOVSXWQ = fn((Fn.V_) Sse4_1::SSE4_1_PMOVSXWQ);
    public static final int fp_SSE4_1_PMOVZXBD = fn((Fn.V_) Sse4_1::SSE4_1_PMOVZXBD);
    public static final int fp_SSE4_1_PMOVZXBQ = fn((Fn.V_) Sse4_1::SSE4_1_PMOVZXBQ);
    public static final int fp_SSE4_1_PMOVZXBW = fn((Fn.V_) Sse4_1::SSE4_1_PMOVZXBW);
    public static final int fp_SSE4_1_PMOVZXDQ = fn((Fn.V_) Sse4_1::SSE4_1_PMOVZXDQ);
    public static final int fp_SSE4_1_PMOVZXWD = fn((Fn.V_) Sse4_1::SSE4_1_PMOVZXWD);
    public static final int fp_SSE4_1_PMOVZXWQ = fn((Fn.V_) Sse4_1::SSE4_1_PMOVZXWQ);
    public static final int fp_SSE4_1_PMULDQ = fn((Fn.V_) Sse4_1::SSE4_1_PMULDQ);
    public static final int fp_SSE4_1_PMULLD = fn((Fn.V_) Sse4_1::SSE4_1_PMULLD);
    public static final int fp_SSE4_1_ROUNDPD = fn((Fn.V_) Sse4_1::SSE4_1_ROUNDPD);
    public static final int fp_SSE4_1_ROUNDPS = fn((Fn.V_) Sse4_1::SSE4_1_ROUNDPS);
    public static final int fp_SSE4_1_ROUNDSD = fn((Fn.V_) Sse4_1::SSE4_1_ROUNDSD);
    public static final int fp_SSE4_1_ROUNDSS = fn((Fn.V_) Sse4_1::SSE4_1_ROUNDSS);
    public static final int fp_SSE4_1_VPTEST = fn((Fn.V_) Sse4_1::SSE4_1_VPTEST);

    public static void SSE4_1_check_NM_EXCEPTION() {
        // SSE4.1 Ȃ  Ȃ UD(     I y R [ h  O) 𔭐
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 19) == 0) {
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

    public static void SSE4_1_setTag() {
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

    public static float NEARBYINTF(float val) {
        float floorval = 0;
        floorval = Libc.floorf(val);
        if (val - floorval > 0.5f) {
            return floorval + (float) 1;
        } else if (val - floorval < 0.5f) {
            return floorval;
        } else {
            if (Libc.floor((double) (floorval / (float) 2)) == (double) (floorval / (float) 2)) {
                return floorval;
            } else {
                return floorval + (float) 1;
            }
        }
    }

    public static float TRUNCF(float val) {
        if (val < (float) 0) {
            return Libc.ceilf(val);
        } else {
            return Libc.floorf(val);
        }
    }

    public static double NEARBYINT(double val) {
        double floorval = 0;
        floorval = Libc.floor(val);
        if (val - floorval > (double) 0.5f) {
            return floorval + (double) 1;
        } else if (val - floorval < (double) 0.5f) {
            return floorval;
        } else {
            if (Libc.floor(floorval / (double) 2) == floorval / (double) 2) {
                return floorval;
            } else {
                return floorval + (double) 1;
            }
        }
    }

    public static double TRUNC(double val) {
        if (val < (double) 0) {
            return Libc.ceil(val);
        } else {
            return Libc.floor(val);
        }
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
        SSE4_1_check_NM_EXCEPTION();
        SSE4_1_setTag();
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

    public static void SSE_PART_GETDATA1DATA2_P_UINT32(int data1, int data2, int data2buf) {
        SSE_PART_GETDATA1DATA2_PD(data1, data2, data2buf);
    }

    public static void SSE_PART_GETDATA1DATA2_PD_UINT64(int data1, int data2, int data2buf) {
        SSE_PART_GETDATA1DATA2_PD(data1, data2, data2buf);
    }

    public static int SSE_PART_GETDATA1DATA2_PD_MODRM(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE4_1_check_NM_EXCEPTION();
        SSE4_1_setTag();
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
        return op;
    }

    public static void MMX_PART_GETDATA1DATA2_PD(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE4_1_check_NM_EXCEPTION();
        SSE4_1_setTag();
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

    public static void SSE4_1_PBLENDVB() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + XMM_REG.ul8 + i) & 128) != 0) {
                st8(ld32(data1_p) + i, ldu8(ld32(data2_p) + i));
            } else {
                st8(ld32(data1_p) + i, ldu8(ld32(data1_p) + i));
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_1_BLENDVPS() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + XMM_REG.ul32 + i * 4) & 0x80000000) != 0) {
                st32(ld32(data1_p) + i * 4, ld32(ld32(data2_p) + i * 4));
            } else {
                st32(ld32(data1_p) + i * 4, ld32(ld32(data1_p) + i * 4));
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_1_BLENDVPD() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + XMM_REG.ul32 + i * 4) & 0xffffffffL & 0x8000000000000000L) != 0) {
                st64(ld32(data1_p) + i * 8, ld64(ld32(data2_p) + i * 8));
            } else {
                st64(ld32(data1_p) + i * 8, ld64(ld32(data1_p) + i * 8));
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_1_VPTEST() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        if ((ld64(ld32(data1_p)) & ld64(ld32(data2_p))) == 0L && (ld64(ld32(data1_p) + 8) & ld64(ld32(data2_p) + 8)) == 0L) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 6);
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 0));
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 0);
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVSXBW() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, lds8(ld32(data2_p) + i));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVSXBD() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, lds8(ld32(data2_p) + i));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVSXBQ() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8, (long) lds8(ld32(data2_p) + i));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVSXWD() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4 * 2, lds16(ld32(data2_p) + i * 2));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVSXWQ() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8 * 2, (long) lds16(ld32(data2_p) + i * 2));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVSXDQ() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8 * 4, (long) ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVZXBW() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, ldu8(ld32(data2_p) + i));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVZXBD() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ldu8(ld32(data2_p) + i));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVZXBQ() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8, (long) ldu8(ld32(data2_p) + i));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVZXWD() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4 * 2, ldu16(ld32(data2_p) + i * 2));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVZXWQ() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8 * 2, (long) ldu16(ld32(data2_p) + i * 2));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMOVZXDQ() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8 * 4, ld32(ld32(data2_p) + i * 4) & 0xffffffffL);
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMULLD() {
        final int fp = enter(64);
        int i = 0;
        final int tmp = fp + 0;
        final int data2buf = fp + 32;
        final int data1_p = fp + 48;
        final int data2_p = fp + 52;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st64(tmp + i * 8, ld32(ld32(data1_p) + i * 4) * ld32(ld32(data2_p) + i * 4) & 0xffffffffL);
            st32(ld32(data1_p) + i * 4, (int) ld64(tmp + i * 8));
        }
        leave(fp + 64);
    }

    public static void SSE4_1_PHMINPOSUW() {
        final int fp = enter(32);
        int i = 0;
        int min = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        min = ldu16(ld32(data2_p));
        st16(ld32(data1_p) + 2, 7);
        for (i = 0; i < 7; i++) {
            if (ldu16(ld32(data2_p) + (i + 1) * 2) < min) {
                st16(ld32(data1_p) + 2, i + 1 & 7);
                st16(ld32(data1_p), ldu16(ld32(data2_p) + (i + 1) * 2));
                break;
            }
            min = ldu16(ld32(data2_p) + (i + 1) * 2);
        }
        for (i = 2; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, 0);
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMULDQ() {
        final int fp = enter(48);
        int i = 0;
        final int tmp = fp + 0;
        final int data2buf = fp + 16;
        final int data1_p = fp + 32;
        final int data2_p = fp + 36;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st64(tmp + i * 8, (long) ld32(ld32(data1_p) + i * 2 * 4) * (long) ld32(ld32(data2_p) + i * 2 * 4));
            st64(ld32(data1_p) + i * 8 * 4, ld64(tmp + i * 8));
        }
        leave(fp + 48);
    }

    public static void SSE4_1_PCMPEQQ() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            if (ld64(ld32(data1_p) + i * 8) == ld64(ld32(data2_p) + i * 8)) {
                st64(ld32(data1_p) + i * 8, 0xFFFFFFFFFFFFFFFFL);
            } else {
                st64(ld32(data1_p) + i * 8, 0L);
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_1_MOVNTDQA() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8, ld64(ld32(data2_p) + i * 8));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PACKUSDW() {
        final int fp = enter(48);
        int i = 0;
        final int tmp = fp + 0;
        final int data2buf = fp + 16;
        final int data1_p = fp + 32;
        final int data2_p = fp + 36;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st16(tmp + (i + 0) * 2, Integer.compareUnsigned(ld32(ld32(data1_p) + i * 2 * 2), 0) < 0 ? 0 : ldu16(ld32(data1_p) + i * 2 * 2));
            st16(ld32(data1_p) + i * 2, Integer.compareUnsigned(ld32(ld32(data1_p) + i * 2 * 2), 0xFFFF) > 0 ? 0xFFFF : ldu16(tmp + i * 2));
        }
        for (i = 0; i < 4; i++) {
            st16(tmp + (i + 4) * 2, Integer.compareUnsigned(ld32(ld32(data2_p) + i * 2 * 2), 0) < 0 ? 0 : ldu16(ld32(data2_p) + i * 2 * 2));
            st16(ld32(data1_p) + i * 2, Integer.compareUnsigned(ld32(ld32(data2_p) + i * 2 * 2), 0xFFFF) > 0 ? 0xFFFF : ldu16(tmp + (i + 4) * 2));
        }
        leave(fp + 48);
    }

    public static void SSE4_1_PMINSB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, lds8(ld32(data1_p) + i) < lds8(ld32(data2_p) + i) ? lds8(ld32(data1_p) + i) : lds8(ld32(data2_p) + i));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMINSD() {
        final int fp = enter(80);
        final int data2buf = fp + 0;
        final int data1_p = fp + 64;
        final int data2_p = fp + 68;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(ld32(data1_p) + i * 4) < ld32(ld32(data2_p) + i * 4) ? ld32(ld32(data1_p) + i * 4) : ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 80);
    }

    public static void SSE4_1_PMINUW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, ldu16(ld32(data1_p) + i * 2) < ldu16(ld32(data2_p) + i * 2) ? ldu16(ld32(data1_p) + i * 2) : ldu16(ld32(data2_p) + i * 2));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMINUD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, Integer.compareUnsigned(ld32(ld32(data1_p) + i * 4), ld32(ld32(data2_p) + i * 4)) < 0 ? ld32(ld32(data1_p) + i * 4) : ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMAXSB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, lds8(ld32(data1_p) + i) > lds8(ld32(data2_p) + i) ? lds8(ld32(data1_p) + i) : lds8(ld32(data2_p) + i));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMAXSD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(ld32(data1_p) + i * 4) > ld32(ld32(data2_p) + i * 4) ? ld32(ld32(data1_p) + i * 4) : ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMAXUW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, ldu16(ld32(data1_p) + i * 2) > ldu16(ld32(data2_p) + i * 2) ? ldu16(ld32(data1_p) + i * 2) : ldu16(ld32(data2_p) + i * 2));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PMAXUD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, Integer.compareUnsigned(ld32(ld32(data1_p) + i * 4), ld32(ld32(data2_p) + i * 4)) > 0 ? ld32(ld32(data1_p) + i * 4) : ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PEXTRB() {
        final int fp = enter(16);
        int op2 = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        int out = 0;
        int op = 0;
        int idx = 0;
        int sub = 0;
        int maddr = 0;
        SSE4_1_check_NM_EXCEPTION();
        SSE4_1_setTag();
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            out = ld32(Ia32.reg32_b20 + op * 4);
            st32(out, ldu8(data1 + (op2 & 0xF)) & 0xFF);
        } else {
            maddr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0, ldu8(data1 + (op2 & 0xF)));
        }
        leave(fp + 16);
    }

    public static void SSE4_1_PEXTRW() {
        final int fp = enter(16);
        int op2 = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        int out = 0;
        int op = 0;
        int idx = 0;
        int sub = 0;
        int maddr = 0;
        SSE4_1_check_NM_EXCEPTION();
        SSE4_1_setTag();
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            out = ld32(Ia32.reg32_b20 + op * 4);
            st32(out, ldu16(data1 + (op2 & 0x7) * 2) & 0xFFFF);
        } else {
            maddr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0, ldu16(data1 + (op2 & 0x7) * 2));
        }
        leave(fp + 16);
    }

    public static void SSE4_1_PEXTRD() {
        final int fp = enter(16);
        int op2 = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        int out = 0;
        int op = 0;
        int idx = 0;
        int sub = 0;
        int maddr = 0;
        SSE4_1_check_NM_EXCEPTION();
        SSE4_1_setTag();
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            out = ld32(Ia32.reg32_b20 + op * 4);
            st32(out, ld32(data1 + (op2 & 0x3) * 4) & 0xFFFFFFFF);
        } else {
            maddr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0, ld32(data1 + (op2 & 0x3) * 4));
        }
        leave(fp + 16);
    }

    public static void SSE4_1_PINSRB() {
        final int fp = enter(16);
        int op2 = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        int out = 0;
        int op = 0;
        int idx = 0;
        int sub = 0;
        int maddr = 0;
        SSE4_1_check_NM_EXCEPTION();
        SSE4_1_setTag();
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            out = ld32(Ia32.reg32_b20 + op * 4);
            st8(data1 + (op2 & 0xF), ld32(out) & 0xff);
        } else {
            maddr = Resolve_h.calc_ea_dst(op);
            st8(data1 + (op2 & 0xF), Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
        }
        leave(fp + 16);
    }

    public static void SSE4_1_PINSRW() {
        final int fp = enter(16);
        int op2 = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        int out = 0;
        int op = 0;
        int idx = 0;
        int sub = 0;
        int maddr = 0;
        SSE4_1_check_NM_EXCEPTION();
        SSE4_1_setTag();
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            out = ld32(Ia32.reg32_b20 + op * 4);
            st16(data1 + (op2 & 0x7) * 2, ld32(out) & 0xffff);
        } else {
            maddr = Resolve_h.calc_ea_dst(op);
            st16(data1 + (op2 & 0x7) * 2, Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
        }
        leave(fp + 16);
    }

    public static void SSE4_1_PINSRD() {
        final int fp = enter(16);
        int op2 = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        int out = 0;
        int op = 0;
        int idx = 0;
        int sub = 0;
        int maddr = 0;
        SSE4_1_check_NM_EXCEPTION();
        SSE4_1_setTag();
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            out = ld32(Ia32.reg32_b20 + op * 4);
            st32(data1 + (op2 & 0x3) * 4, ld32(out));
        } else {
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data1 + (op2 & 0x3) * 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
        }
        leave(fp + 16);
    }

    public static void SSE4_1_PEXTRACTPS() {
        final int fp = enter(16);
        int op2 = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        int out = 0;
        int maddr = 0;
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE4_1_check_NM_EXCEPTION();
        SSE4_1_setTag();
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
            data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
        } else {
            maddr = Resolve_h.calc_ea_dst(op);
            st64(data2buf, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st64(data2buf + 4, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 8));
            data2 = data2buf;
        }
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            out = ld32(Ia32.reg32_b20 + op * 4);
            st32(out, ld32(data2 + (op2 & 0x3) * 4) & 0xFFFFFFFF);
        } else {
            maddr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0, ld32(data2 + (op2 & 0x3) * 4) & 0xFFFFFFFF);
        }
        leave(fp + 16);
    }

    public static void SSE4_1_INSERTPS() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int op = 0;
        int tmp = SSE_PART_GETDATA1DATA2_PD_MODRM(data1_p, data2_p, data2buf);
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
        st32(ld32(data1_p) + (op >>> 4 & 3) * 4, ld32(ld32(data2_p) + (Integer.compareUnsigned(tmp, 0xc0) >= 0 ? op >>> 6 & 3 : 0) * 4));
        for (i = 0; i < 4; i++) {
            if ((op & 1 << i) != 0) {
                st32(ld32(data1_p) + i * 4, 0);
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_1_DPPS() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        float tmpsinedcalc = 0.0f;
        int op = 0;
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
        for (i = 0; i < 4; i++) {
            if ((op & 1 << i + 4) != 0) {
                tmpsinedcalc += ldf32(ld32(data1_p) + i * 4) * ldf32(ld32(data2_p) + i * 4);
            }
        }
        for (i = 0; i < 4; i++) {
            stf32(ld32(data1_p) + i * 4, (op & 1 << i) != 0 ? tmpsinedcalc : 0.0f);
        }
        leave(fp + 32);
    }

    public static void SSE4_1_DPPD() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        double tmpsinedcalc = 0.0;
        int op = 0;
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
        for (i = 0; i < 2; i++) {
            if ((op & 1 << i + 4) != 0) {
                tmpsinedcalc += ldf64(ld32(data1_p) + i * 8) * ldf64(ld32(data2_p) + i * 8);
            }
        }
        for (i = 0; i < 2; i++) {
            stf64(ld32(data1_p) + i * 8, (op & 1 << i) != 0 ? tmpsinedcalc : 0.0);
        }
        leave(fp + 32);
    }

    public static void SSE4_1_MPSADBW() {
        final int fp = enter(64);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        final int tmpsinedcalcb = fp + 16;
        int tmpsinedcalc = 0;
        int op = 0;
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
        for (i = 0; i < 11; i++) {
            st32(tmpsinedcalcb + i * 4, ldu8(ld32(data1_p) + ((op >>> 2 & 1) * 4 + i)));
        }
        for (i = 0; i < 8; i++) {
            tmpsinedcalc = Libc.abs(ld32(tmpsinedcalcb + (i + 0) * 4) - ldu8(ld32(data2_p) + ((op & 3) * 4 + 0)));
            tmpsinedcalc += Libc.abs(ld32(tmpsinedcalcb + (i + 1) * 4) - ldu8(ld32(data2_p) + ((op & 3) * 4 + 1)));
            tmpsinedcalc += Libc.abs(ld32(tmpsinedcalcb + (i + 2) * 4) - ldu8(ld32(data2_p) + ((op & 3) * 4 + 2)));
            tmpsinedcalc += Libc.abs(ld32(tmpsinedcalcb + (i + 3) * 4) - ldu8(ld32(data2_p) + ((op & 3) * 4 + 3)));
            st16(ldu8(ld32(data1_p) + 2 * i), tmpsinedcalc & 0xffff);
        }
        leave(fp + 64);
    }

    public static void SSE4_1_ROUNDPS() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int op = 0;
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
        for (i = 0; i < 4; i++) {
            switch ((op & 4) != 0 ? ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr) >>> 13 & 3 : op & 3) {
            case 0:
                stf32(ld32(data1_p) + i * 4, NEARBYINTF(ldf32(ld32(data2_p) + i * 4)));
                break;
            case 1:
                stf32(ld32(data1_p) + i * 4, Libc.floorf(ldf32(ld32(data2_p) + i * 4)));
                break;
            case 2:
                stf32(ld32(data1_p) + i * 4, Libc.ceilf(ldf32(ld32(data2_p) + i * 4)));
                break;
            case 3:
                stf32(ld32(data1_p) + i * 4, TRUNCF(ldf32(ld32(data2_p) + i * 4)));
                break;
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_1_ROUNDPD() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int op = 0;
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
        for (i = 0; i < 2; i++) {
            switch ((op & 4) != 0 ? ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr) >>> 13 & 3 : op & 3) {
            case 0:
                stf64(ld32(data1_p) + i * 8, NEARBYINT(ldf64(ld32(data2_p) + i * 8)));
                break;
            case 1:
                stf64(ld32(data1_p) + i * 8, Libc.floor(ldf64(ld32(data2_p) + i * 8)));
                break;
            case 2:
                stf64(ld32(data1_p) + i * 8, Libc.ceil(ldf64(ld32(data2_p) + i * 8)));
                break;
            case 3:
                stf64(ld32(data1_p) + i * 8, TRUNC(ldf64(ld32(data2_p) + i * 8)));
                break;
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_1_ROUNDSS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int op = 0;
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
        switch ((op & 4) != 0 ? ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr) >>> 13 & 3 : op & 3) {
        case 0:
            stf32(ld32(data1_p), NEARBYINTF(ldf32(ld32(data2_p))));
            break;
        case 1:
            stf32(ld32(data1_p), Libc.floorf(ldf32(ld32(data2_p))));
            break;
        case 2:
            stf32(ld32(data1_p), Libc.ceilf(ldf32(ld32(data2_p))));
            break;
        case 3:
            stf32(ld32(data1_p), TRUNCF(ldf32(ld32(data2_p))));
            break;
        }
        leave(fp + 32);
    }

    public static void SSE4_1_ROUNDSD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int op = 0;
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
        switch ((op & 4) != 0 ? ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr) >>> 13 & 3 : op & 3) {
        case 0:
            stf64(ld32(data1_p), NEARBYINT(ldf64(ld32(data2_p))));
            break;
        case 1:
            stf64(ld32(data1_p), Libc.floor(ldf64(ld32(data2_p))));
            break;
        case 2:
            stf64(ld32(data1_p), Libc.ceil(ldf64(ld32(data2_p))));
            break;
        case 3:
            stf64(ld32(data1_p), TRUNC(ldf64(ld32(data2_p))));
            break;
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PBLENDPS() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int op = 0;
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
        for (i = 0; i < 4; i++) {
            if ((op & 1 << i) != 0) {
                st32(ld32(data1_p) + i * 4, ld32(ld32(data2_p) + i * 4));
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PBLENDPD() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int op = 0;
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
        for (i = 0; i < 2; i++) {
            if ((op & 1 << i) != 0) {
                st64(ld32(data1_p) + i * 8, ld64(ld32(data2_p) + i * 8));
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_1_PBLENDW() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int op = 0;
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
        for (i = 0; i < 8; i++) {
            if ((op & 1 << i) != 0) {
                st16(ld32(data1_p) + i * 2, ldu16(ld32(data2_p) + i * 2));
            }
        }
        leave(fp + 32);
    }
}

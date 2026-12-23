// ported from np2kai: i386c/ia32/instructions/sse/sse.c

package vavi.apps.np2kai2.i386c.ia32.instructions.sse;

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
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.SSEREG;
import vavi.apps.np2kai2.struct.XMM_REG;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sse.c
 */
@SuppressWarnings("unused")
public final class Sse {

    private Sse() {}

    public static final int fp_SSE_ADDPS = fn((Fn.V_) Sse::SSE_ADDPS);
    public static final int fp_SSE_ADDSS = fn((Fn.V_) Sse::SSE_ADDSS);
    public static final int fp_SSE_ANDNPS = fn((Fn.V_) Sse::SSE_ANDNPS);
    public static final int fp_SSE_ANDPS = fn((Fn.V_) Sse::SSE_ANDPS);
    public static final int fp_SSE_CMPPS = fn((Fn.V_) Sse::SSE_CMPPS);
    public static final int fp_SSE_CMPSS = fn((Fn.V_) Sse::SSE_CMPSS);
    public static final int fp_SSE_COMISS = fn((Fn.V_) Sse::SSE_COMISS);
    public static final int fp_SSE_CVTPI2PS = fn((Fn.V_) Sse::SSE_CVTPI2PS);
    public static final int fp_SSE_CVTPS2PI = fn((Fn.V_) Sse::SSE_CVTPS2PI);
    public static final int fp_SSE_CVTSI2SS = fn((Fn.V_) Sse::SSE_CVTSI2SS);
    public static final int fp_SSE_CVTSS2SI = fn((Fn.V_) Sse::SSE_CVTSS2SI);
    public static final int fp_SSE_CVTTPS2PI = fn((Fn.V_) Sse::SSE_CVTTPS2PI);
    public static final int fp_SSE_CVTTSS2SI = fn((Fn.V_) Sse::SSE_CVTTSS2SI);
    public static final int fp_SSE_DIVPS = fn((Fn.V_) Sse::SSE_DIVPS);
    public static final int fp_SSE_DIVSS = fn((Fn.V_) Sse::SSE_DIVSS);
    public static final int fp_SSE_MASKMOVQ = fn((Fn.V_) Sse::SSE_MASKMOVQ);
    public static final int fp_SSE_MAXPS = fn((Fn.V_) Sse::SSE_MAXPS);
    public static final int fp_SSE_MAXSS = fn((Fn.V_) Sse::SSE_MAXSS);
    public static final int fp_SSE_MINPS = fn((Fn.V_) Sse::SSE_MINPS);
    public static final int fp_SSE_MINSS = fn((Fn.V_) Sse::SSE_MINSS);
    public static final int fp_SSE_MOVAPSmem2xmm = fn((Fn.V_) Sse::SSE_MOVAPSmem2xmm);
    public static final int fp_SSE_MOVAPSxmm2mem = fn((Fn.V_) Sse::SSE_MOVAPSxmm2mem);
    public static final int fp_SSE_MOVHPSmem2xmm = fn((Fn.V_) Sse::SSE_MOVHPSmem2xmm);
    public static final int fp_SSE_MOVHPSxmm2mem = fn((Fn.V_) Sse::SSE_MOVHPSxmm2mem);
    public static final int fp_SSE_MOVLPSmem2xmm = fn((Fn.V_) Sse::SSE_MOVLPSmem2xmm);
    public static final int fp_SSE_MOVLPSxmm2mem = fn((Fn.V_) Sse::SSE_MOVLPSxmm2mem);
    public static final int fp_SSE_MOVMSKPS = fn((Fn.V_) Sse::SSE_MOVMSKPS);
    public static final int fp_SSE_MOVNTPS = fn((Fn.V_) Sse::SSE_MOVNTPS);
    public static final int fp_SSE_MOVNTQ = fn((Fn.V_) Sse::SSE_MOVNTQ);
    public static final int fp_SSE_MOVSSmem2xmm = fn((Fn.V_) Sse::SSE_MOVSSmem2xmm);
    public static final int fp_SSE_MOVSSxmm2mem = fn((Fn.V_) Sse::SSE_MOVSSxmm2mem);
    public static final int fp_SSE_MOVUPSmem2xmm = fn((Fn.V_) Sse::SSE_MOVUPSmem2xmm);
    public static final int fp_SSE_MOVUPSxmm2mem = fn((Fn.V_) Sse::SSE_MOVUPSxmm2mem);
    public static final int fp_SSE_MULPS = fn((Fn.V_) Sse::SSE_MULPS);
    public static final int fp_SSE_MULSS = fn((Fn.V_) Sse::SSE_MULSS);
    public static final int fp_SSE_NOPPREFETCH = fn((Fn.V_) Sse::SSE_NOPPREFETCH);
    public static final int fp_SSE_ORPS = fn((Fn.V_) Sse::SSE_ORPS);
    public static final int fp_SSE_PAVGB = fn((Fn.V_) Sse::SSE_PAVGB);
    public static final int fp_SSE_PAVGW = fn((Fn.V_) Sse::SSE_PAVGW);
    public static final int fp_SSE_PEXTRW = fn((Fn.V_) Sse::SSE_PEXTRW);
    public static final int fp_SSE_PINSRW = fn((Fn.V_) Sse::SSE_PINSRW);
    public static final int fp_SSE_PMAXSW = fn((Fn.V_) Sse::SSE_PMAXSW);
    public static final int fp_SSE_PMAXUB = fn((Fn.V_) Sse::SSE_PMAXUB);
    public static final int fp_SSE_PMINSW = fn((Fn.V_) Sse::SSE_PMINSW);
    public static final int fp_SSE_PMINUB = fn((Fn.V_) Sse::SSE_PMINUB);
    public static final int fp_SSE_PMOVMSKB = fn((Fn.V_) Sse::SSE_PMOVMSKB);
    public static final int fp_SSE_PMULHUW = fn((Fn.V_) Sse::SSE_PMULHUW);
    public static final int fp_SSE_PREFETCHTx = fn((Fn.V_) Sse::SSE_PREFETCHTx);
    public static final int fp_SSE_PSADBW = fn((Fn.V_) Sse::SSE_PSADBW);
    public static final int fp_SSE_PSHUFW = fn((Fn.V_) Sse::SSE_PSHUFW);
    public static final int fp_SSE_RCPPS = fn((Fn.V_) Sse::SSE_RCPPS);
    public static final int fp_SSE_RCPSS = fn((Fn.V_) Sse::SSE_RCPSS);
    public static final int fp_SSE_RSQRTPS = fn((Fn.V_) Sse::SSE_RSQRTPS);
    public static final int fp_SSE_RSQRTSS = fn((Fn.V_) Sse::SSE_RSQRTSS);
    public static final int fp_SSE_SHUFPS = fn((Fn.V_) Sse::SSE_SHUFPS);
    public static final int fp_SSE_SQRTPS = fn((Fn.V_) Sse::SSE_SQRTPS);
    public static final int fp_SSE_SQRTSS = fn((Fn.V_) Sse::SSE_SQRTSS);
    public static final int fp_SSE_SUBPS = fn((Fn.V_) Sse::SSE_SUBPS);
    public static final int fp_SSE_SUBSS = fn((Fn.V_) Sse::SSE_SUBSS);
    public static final int fp_SSE_UCOMISS = fn((Fn.V_) Sse::SSE_UCOMISS);
    public static final int fp_SSE_UNPCKHPS = fn((Fn.V_) Sse::SSE_UNPCKHPS);
    public static final int fp_SSE_UNPCKLPS = fn((Fn.V_) Sse::SSE_UNPCKLPS);
    public static final int fp_SSE_XORPS = fn((Fn.V_) Sse::SSE_XORPS);

    public static void SSE_check_NM_EXCEPTION() {
        // SSEなしならUD(無効オペコード例外)を発生させる
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 25) == 0 && (ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ex) & 1 << 30) == 0) {
            // XXX: SSE命令にEnhanced 3DNow!命令が一部あるので例外的に認める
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

    public static void SSE_setTag() {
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

    public static float SSE_ROUND(float val) {
        float floorval = 0;
        int rndbit = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr) >>> 13 & 0x3;
        switch (rndbit) {
        case 0:
            floorval = (float) Libc.floor((double) val);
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
        case 1:
            return (float) Libc.floor((double) val);
        case 2:
            return (float) Libc.ceil((double) val);
        case 3:
            if (val < (float) 0) {
                return (float) Libc.ceil((double) val);
            } else {
                return (float) Libc.floor((double) val);
            }
        default:
            return val;
        }
    }

    /**
     * SSE interface
     * コードが長くなるのでやや強引に共通化
     * xmm/m128 -> xmm
     */
    public static void SSE_PART_GETDATA1DATA2_P(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            st32(data2buf, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2buf + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(data2buf + 8, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 8));
            st32(data2buf + 12, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 12));
            st32(data2, data2buf);
        }
    }

    public static void SSE_PART_GETDATA1DATA2_P_UINT32(int data1, int data2, int data2buf) {
        SSE_PART_GETDATA1DATA2_P(data1, data2, data2buf);
    }

    public static void SSE_PART_GETDATA1DATA2_S(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            st32(data2buf, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2, data2buf);
        }
    }

    public static void SSE_PART_GETDATA1DATA2_S_UINT32(int data1, int data2, int data2buf) {
        SSE_PART_GETDATA1DATA2_S(data1, data2, data2buf);
    }

    /**
     * mm/m64 -> xmm
     */
    public static void SSE_PART_GETDATA1DATA2_P_MMX2XMM(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        st32(data1, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(data2, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2buf + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(data2, data2buf);
        }
    }

    public static void SSE_PART_GETDATA1DATA2_S_MMX2XMM(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        st32(data1, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(data2, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2, data2buf);
        }
    }

    /**
     * xmm/m64 -> mm
     */
    public static void SSE_PART_GETDATA1DATA2_P_XMM2MMX(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        st32(data1, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(data2, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2buf + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(data2, data2buf);
        }
    }

    public static void SSE_PART_GETDATA1DATA2_S_XMM2MMX(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        st32(data1, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(data2, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2, data2buf);
        }
    }

    /**
     * reg/m32 -> xmm
     */
    public static void SSE_PART_GETDATA1DATA2_S_REG2XMM(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            st32(data2, ld32(Ia32.reg32_b20 + op * 4));
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2, data2buf);
        }
    }

    public static void SSE_PART_GETDATA1DATA2_S_XMM2REG(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        st32(data1, ld32(Ia32.reg32_b53 + op * 4));
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(data2, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2, data2buf);
        }
    }

    /**
     * mm/m64 -> mm
     */
    public static void SSE_PART_GETDATA1DATA2_P_MMX2MMX_SB(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        st32(data1, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(data2, Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2buf + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(data2, data2buf);
        }
    }

    public static void SSE_PART_GETDATA1DATA2_P_MMX2MMX_UB(int data1, int data2, int data2buf) {
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_SB(data1, data2, data2buf);
    }

    public static void SSE_PART_GETDATA1DATA2_P_MMX2MMX_SW(int data1, int data2, int data2buf) {
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_SB(data1, data2, data2buf);
    }

    public static void SSE_PART_GETDATA1DATA2_P_MMX2MMX_UW(int data1, int data2, int data2buf) {
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_SB(data1, data2, data2buf);
    }

    public static void SSE_PART_GETDATA1DATA2_P_MMX2MMX_SD(int data1, int data2, int data2buf) {
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_SB(data1, data2, data2buf);
    }

    public static void SSE_PART_GETDATA1DATA2_P_MMX2MMX_UD(int data1, int data2, int data2buf) {
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_SB(data1, data2, data2buf);
    }

    /**
     * 実際の命令群
     */
    public static void SSE_ADDPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            stf32(ld32(data1_p) + i * 4, ldf32(ld32(data1_p) + i * 4) + ldf32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE_ADDSS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_S(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), ldf32(ld32(data1_p)) + ldf32(ld32(data2_p)));
        leave(fp + 32);
    }

    public static void SSE_ANDNPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_UINT32(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ~ld32(ld32(data1_p) + i * 4) & ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE_ANDPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_UINT32(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(ld32(data1_p) + i * 4) & ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE_CMPPS() {
        final int fp = enter(32);
        int idx = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int data1ui32 = 0;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        data1ui32 = ld32(data1_p);
        {
            idx = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        switch (idx) {
        case 0:
            for (i = 0; i < 4; i++) {
                st32(data1ui32 + i * 4, ldf32(ld32(data1_p) + i * 4) == ldf32(ld32(data2_p) + i * 4) ? 0xffffffff : 0x00000000);
            }
            break;
        case 1:
            for (i = 0; i < 4; i++) {
                st32(data1ui32 + i * 4, ldf32(ld32(data1_p) + i * 4) < ldf32(ld32(data2_p) + i * 4) ? 0xffffffff : 0x00000000);
            }
            break;
        case 2:
            for (i = 0; i < 4; i++) {
                st32(data1ui32 + i * 4, ldf32(ld32(data1_p) + i * 4) <= ldf32(ld32(data2_p) + i * 4) ? 0xffffffff : 0x00000000);
            }
            break;
        case 3:
            for (i = 0; i < 4; i++) {
                st32(data1ui32 + i * 4, Libc.__j_isnan((double) ldf32(ld32(data1_p) + i * 4)) != 0 || Libc.__j_isnan((double) ldf32(ld32(data2_p) + i * 4)) != 0 ? 0xffffffff : 0x00000000);
            }
            break;
        case 4:
            for (i = 0; i < 4; i++) {
                st32(data1ui32 + i * 4, ldf32(ld32(data1_p) + i * 4) != ldf32(ld32(data2_p) + i * 4) ? 0xffffffff : 0x00000000);
            }
            break;
        case 5:
            for (i = 0; i < 4; i++) {
                st32(data1ui32 + i * 4, ldf32(ld32(data1_p) + i * 4) >= ldf32(ld32(data2_p) + i * 4) ? 0xffffffff : 0x00000000);
            }
            break;
        case 6:
            for (i = 0; i < 4; i++) {
                st32(data1ui32 + i * 4, ldf32(ld32(data1_p) + i * 4) > ldf32(ld32(data2_p) + i * 4) ? 0xffffffff : 0x00000000);
            }
            break;
        case 7:
            for (i = 0; i < 4; i++) {
                st32(data1ui32 + i * 4, Libc.__j_isnan((double) ldf32(ld32(data1_p) + i * 4)) == 0 && Libc.__j_isnan((double) ldf32(ld32(data2_p) + i * 4)) == 0 ? 0xffffffff : 0x00000000);
            }
            break;
        }
        leave(fp + 32);
    }

    public static void SSE_CMPSS() {
        final int fp = enter(32);
        int idx = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int data1ui32 = 0;
        SSE_PART_GETDATA1DATA2_S(data1_p, data2_p, data2buf);
        data1ui32 = ld32(data1_p);
        {
            idx = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        switch (idx) {
        case 0:
            st32(data1ui32, ldf32(ld32(data1_p)) == ldf32(ld32(data2_p)) ? 0xffffffff : 0x00000000);
            break;
        case 1:
            st32(data1ui32, ldf32(ld32(data1_p)) < ldf32(ld32(data2_p)) ? 0xffffffff : 0x00000000);
            break;
        case 2:
            st32(data1ui32, ldf32(ld32(data1_p)) <= ldf32(ld32(data2_p)) ? 0xffffffff : 0x00000000);
            break;
        case 3:
            st32(data1ui32, Libc.__j_isnan((double) ldf32(ld32(data1_p))) != 0 || Libc.__j_isnan((double) ldf32(ld32(data2_p))) != 0 ? 0xffffffff : 0x00000000);
            break;
        case 4:
            st32(data1ui32, ldf32(ld32(data1_p)) != ldf32(ld32(data2_p)) ? 0xffffffff : 0x00000000);
            break;
        case 5:
            st32(data1ui32, ldf32(ld32(data1_p)) >= ldf32(ld32(data2_p)) ? 0xffffffff : 0x00000000);
            break;
        case 6:
            st32(data1ui32, ldf32(ld32(data1_p)) > ldf32(ld32(data2_p)) ? 0xffffffff : 0x00000000);
            break;
        case 7:
            st32(data1ui32, Libc.__j_isnan((double) ldf32(ld32(data1_p))) == 0 && Libc.__j_isnan((double) ldf32(ld32(data2_p))) == 0 ? 0xffffffff : 0x00000000);
            break;
        }
        leave(fp + 32);
    }

    public static void SSE_COMISS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_S(data1_p, data2_p, data2buf);
        if (Libc.__j_isnan((double) ldf32(ld32(data1_p))) != 0 || Libc.__j_isnan((double) ldf32(ld32(data2_p))) != 0) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6) | 1 << 6);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 2) | 1 << 2);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0) | 1 << 0);
        } else if (ldf32(ld32(data1_p)) > ldf32(ld32(data2_p))) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6) | 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 2) | 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0) | 0);
        } else if (ldf32(ld32(data1_p)) < ldf32(ld32(data2_p))) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6) | 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 2) | 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0) | 1 << 0);
        } else {
            // equal
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6) | 1 << 6);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 2) | 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0) | 0);
        }
        leave(fp + 32);
    }

    public static void SSE_CVTPI2PS() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        SSE_PART_GETDATA1DATA2_P_MMX2XMM(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), (float) ld32(ld32(data2_p)));
        stf32(ld32(data1_p) + 4, (float) ld32(ld32(data2_p) + 4));
        leave(fp + 16);
    }

    public static void SSE_CVTPS2PI() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        SSE_PART_GETDATA1DATA2_P_XMM2MMX(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), (int) SSE_ROUND(ldf32(ld32(data2_p))));
        st32(ld32(data1_p) + 4, (int) SSE_ROUND(ldf32(ld32(data2_p) + 4)));
        leave(fp + 16);
    }

    public static void SSE_CVTSI2SS() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        SSE_PART_GETDATA1DATA2_S_REG2XMM(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), (float) ld32(ld32(data2_p)));
        leave(fp + 16);
    }

    public static void SSE_CVTSS2SI() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        SSE_PART_GETDATA1DATA2_S_XMM2REG(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), (int) SSE_ROUND(ldf32(ld32(data2_p))));
        leave(fp + 16);
    }

    public static void SSE_CVTTPS2PI() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        SSE_PART_GETDATA1DATA2_P_XMM2MMX(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), (int) ldf32(ld32(data2_p)));
        st32(ld32(data1_p) + 4, (int) ldf32(ld32(data2_p) + 4));
        leave(fp + 16);
    }

    public static void SSE_CVTTSS2SI() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        SSE_PART_GETDATA1DATA2_S_XMM2REG(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), (int) ldf32(ld32(data2_p)));
        leave(fp + 16);
    }

    public static void SSE_DIVPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            stf32(ld32(data1_p) + i * 4, ldf32(ld32(data1_p) + i * 4) / ldf32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE_DIVSS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_S(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), ldf32(ld32(data1_p)) / ldf32(ld32(data2_p)));
        leave(fp + 32);
    }

    public static void SSE_LDMXCSR(int maddr) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
    }

    public static void SSE_MAXPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            if (Libc.__j_isnan((double) ldf32(ld32(data1_p) + i * 4)) != 0 || Libc.__j_isnan((double) ldf32(ld32(data2_p) + i * 4)) != 0) {
                stf32(ld32(data1_p) + i * 4, ldf32(ld32(data2_p) + i * 4));
            } else {
                stf32(ld32(data1_p) + i * 4, ldf32(ld32(data1_p) + i * 4) > ldf32(ld32(data2_p) + i * 4) ? ldf32(ld32(data1_p) + i * 4) : ldf32(ld32(data2_p) + i * 4));
            }
        }
        leave(fp + 32);
    }

    public static void SSE_MAXSS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_S(data1_p, data2_p, data2buf);
        if (Libc.__j_isnan((double) ldf32(ld32(data1_p))) != 0 || Libc.__j_isnan((double) ldf32(ld32(data2_p))) != 0) {
            stf32(ld32(data1_p), ldf32(ld32(data2_p)));
        } else {
            stf32(ld32(data1_p), ldf32(ld32(data1_p)) > ldf32(ld32(data2_p)) ? ldf32(ld32(data1_p)) : ldf32(ld32(data2_p)));
        }
        leave(fp + 32);
    }

    public static void SSE_MINPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            if (Libc.__j_isnan((double) ldf32(ld32(data1_p) + i * 4)) != 0 || Libc.__j_isnan((double) ldf32(ld32(data2_p) + i * 4)) != 0) {
                stf32(ld32(data1_p) + i * 4, ldf32(ld32(data2_p) + i * 4));
            } else {
                stf32(ld32(data1_p) + i * 4, ldf32(ld32(data1_p) + i * 4) < ldf32(ld32(data2_p) + i * 4) ? ldf32(ld32(data1_p) + i * 4) : ldf32(ld32(data2_p) + i * 4));
            }
        }
        leave(fp + 32);
    }

    public static void SSE_MINSS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_S(data1_p, data2_p, data2buf);
        if (Libc.__j_isnan((double) ldf32(ld32(data1_p))) != 0 || Libc.__j_isnan((double) ldf32(ld32(data2_p))) != 0) {
            stf32(ld32(data1_p), ldf32(ld32(data2_p)));
        } else {
            stf32(ld32(data1_p), ldf32(ld32(data1_p)) < ldf32(ld32(data2_p)) ? ldf32(ld32(data1_p)) : ldf32(ld32(data2_p)));
        }
        leave(fp + 32);
    }

    public static void SSE_MOVAPSmem2xmm() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf + SSEREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2buf + SSEREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(data2buf + SSEREG.d + 8, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 8));
            st32(data2buf + SSEREG.d + 12, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 12));
            data2 = data2buf + SSEREG.f32;
        }
        for (i = 0; i < 4; i++) {
            stf32(data1 + i * 4, ldf32(data2 + i * 4));
        }
        leave(fp + 16);
    }

    public static void SSE_MOVAPSxmm2mem() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
            for (i = 0; i < 4; i++) {
                stf32(data2 + i * 4, ldf32(data1 + i * 4));
            }
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 0, ld32(data1));
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4, ld32(data1 + 4));
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 8, ld32(data1 + 8));
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 12, ld32(data1 + 12));
        }
    }

    public static void SSE_MOVHLPS(int data1, int data2) {
        stf32(data1, ldf32(data2 + 8));
        stf32(data1 + 4, ldf32(data2 + 12));
    }

    public static void SSE_MOVHPSmem2xmm() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
            SSE_MOVLHPS(data1, data2);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf + SSEREG.d + 8, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2buf + SSEREG.d + 12, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            data2 = data2buf + SSEREG.f32;
            for (i = 2; i < 4; i++) {
                stf32(data1 + i * 4, ldf32(data2 + i * 4));
            }
        }
        leave(fp + 16);
    }

    public static void SSE_MOVHPSxmm2mem() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 0, ld32(data1 + 8));
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4, ld32(data1 + 12));
        }
    }

    public static void SSE_MOVLHPS(int data1, int data2) {
        stf32(data1 + 8, ldf32(data2));
        stf32(data1 + 12, ldf32(data2 + 4));
    }

    public static void SSE_MOVLPSmem2xmm() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
            SSE_MOVHLPS(data1, data2);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf + SSEREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2buf + SSEREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            data2 = data2buf + SSEREG.f32;
            for (i = 0; i < 2; i++) {
                stf32(data1 + i * 4, ldf32(data2 + i * 4));
            }
        }
        leave(fp + 16);
    }

    public static void SSE_MOVLPSxmm2mem() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 0, ld32(data1));
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4, ld32(data1 + 4));
        }
    }

    public static void SSE_MOVMSKPS() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        int data2 = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        data1 = ld32(Ia32.reg32_b53 + op * 4);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
        } else {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        st32(data1, ld32(data2) >>> 31 & 0x1 | ld32(data2 + 4) >>> 30 & 0x2 | ld32(data2 + 8) >>> 29 & 0x4 | ld32(data2 + 12) >>> 28 & 0x8);
    }

    public static void SSE_MOVSSmem2xmm() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf + SSEREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            data2 = data2buf + SSEREG.f32;
        }
        stf32(data1, ldf32(data2));
        st32(data1 + 4, st32(data1 + 8, st32(data1 + 12, 0)));
        leave(fp + 16);
    }

    public static void SSE_MOVSSxmm2mem() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        int data2 = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
            stf32(data2, ldf32(data1));
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 0, ld32(data1));
        }
    }

    public static void SSE_MOVUPSmem2xmm() {
        SSE_MOVAPSmem2xmm();
    }

    public static void SSE_MOVUPSxmm2mem() {
        SSE_MOVAPSxmm2mem();
    }

    public static void SSE_MULPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            stf32(ld32(data1_p) + i * 4, ldf32(ld32(data1_p) + i * 4) * ldf32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE_MULSS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_S(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), ldf32(ld32(data1_p)) * ldf32(ld32(data2_p)));
        leave(fp + 32);
    }

    public static void SSE_ORPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_UINT32(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(ld32(data1_p) + i * 4) | ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE_RCPPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            stf32(ld32(data1_p) + i * 4, 1.0f / ldf32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE_RCPSS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_S(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), 1.0f / ldf32(ld32(data2_p)));
        leave(fp + 32);
    }

    public static void SSE_RSQRTPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            stf32(ld32(data1_p) + i * 4, (float) ((double) 1.0f / Libc.sqrt((double) ldf32(ld32(data2_p) + i * 4))));
        }
        leave(fp + 32);
    }

    public static void SSE_RSQRTSS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_S(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), (float) ((double) 1.0f / Libc.sqrt((double) ldf32(ld32(data2_p)))));
        leave(fp + 32);
    }

    public static void SSE_SHUFPS() {
        final int fp = enter(48);
        int imm8 = 0;
        final int data2buf = fp + 0;
        final int data1buf = fp + 16;
        final int data1_p = fp + 32;
        final int data2_p = fp + 36;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        {
            imm8 = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        for (i = 0; i < 2; i++) {
            stf32(data1buf + i * 4, ldf32(ld32(data1_p) + (imm8 & 0x3) * 4));
            imm8 = imm8 >>> 2;
        }
        for (i = 2; i < 4; i++) {
            stf32(data1buf + i * 4, ldf32(ld32(data2_p) + (imm8 & 0x3) * 4));
            imm8 = imm8 >>> 2;
        }
        for (i = 0; i < 4; i++) {
            stf32(ld32(data1_p) + i * 4, ldf32(data1buf + i * 4));
        }
        leave(fp + 48);
    }

    public static void SSE_SQRTPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            stf32(ld32(data1_p) + i * 4, (float) Libc.sqrt((double) ldf32(ld32(data2_p) + i * 4)));
        }
        leave(fp + 32);
    }

    public static void SSE_SQRTSS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_S(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), (float) Libc.sqrt((double) ldf32(ld32(data2_p))));
        leave(fp + 32);
    }

    public static void SSE_STMXCSR(int maddr) {
        Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr));
    }

    public static void SSE_SUBPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            stf32(ld32(data1_p) + i * 4, ldf32(ld32(data1_p) + i * 4) - ldf32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE_SUBSS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_S(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), ldf32(ld32(data1_p)) - ldf32(ld32(data2_p)));
        leave(fp + 32);
    }

    public static void SSE_UCOMISS() {
        SSE_COMISS();
    }

    public static void SSE_UNPCKHPS() {
        final int fp = enter(48);
        final int data1buf = fp + 0;
        final int data2buf = fp + 16;
        final int data1_p = fp + 32;
        final int data2_p = fp + 36;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            stf32(data1buf + i * 4, ldf32(ld32(data1_p) + i * 4));
        }
        stf32(ld32(data1_p), ldf32(data1buf + 8));
        stf32(ld32(data1_p) + 4, ldf32(ld32(data2_p) + 8));
        stf32(ld32(data1_p) + 8, ldf32(data1buf + 12));
        stf32(ld32(data1_p) + 12, ldf32(ld32(data2_p) + 12));
        leave(fp + 48);
    }

    public static void SSE_UNPCKLPS() {
        final int fp = enter(48);
        final int data1buf = fp + 0;
        final int data2buf = fp + 16;
        final int data1_p = fp + 32;
        final int data2_p = fp + 36;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            stf32(data1buf + i * 4, ldf32(ld32(data1_p) + i * 4));
        }
        stf32(ld32(data1_p), ldf32(data1buf));
        stf32(ld32(data1_p) + 4, ldf32(ld32(data2_p)));
        stf32(ld32(data1_p) + 8, ldf32(data1buf + 4));
        stf32(ld32(data1_p) + 12, ldf32(ld32(data2_p) + 4));
        leave(fp + 48);
    }

    public static void SSE_XORPS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_UINT32(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(ld32(data1_p) + i * 4) ^ ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE_PAVGB() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_UB(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st8(ld32(data1_p) + i, (ldu8(ld32(data1_p) + i) + ldu8(ld32(data2_p) + i) + 1) / 2);
        }
        leave(fp + 16);
    }

    public static void SSE_PAVGW() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_UW(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st16(ld32(data1_p) + i * 2, (ldu16(ld32(data1_p) + i * 2) + ldu16(ld32(data2_p) + i * 2) + 1) / 2);
        }
        leave(fp + 16);
    }

    public static void SSE_PEXTRW() {
        int imm8 = 0;
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        int data2 = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        data1 = ld32(Ia32.reg32_b53 + op * 4);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        {
            imm8 = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(data1, ldu16(data2 + (imm8 & 0x3) * 2));
    }

    public static void SSE_PINSRW() {
        int imm8 = 0;
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        int data2 = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            data2 = ld32(ld32(Ia32.reg32_b20 + op * 4)) & 0xffff;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            data2 = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0);
        }
        {
            imm8 = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st16(data1 + (imm8 & 0x3) * 2, data2);
    }

    public static void SSE_PMAXSW() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_SW(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st16(ld32(data1_p) + i * 2, lds16(ld32(data1_p) + i * 2) > lds16(ld32(data2_p) + i * 2) ? lds16(ld32(data1_p) + i * 2) : lds16(ld32(data2_p) + i * 2));
        }
        leave(fp + 16);
    }

    public static void SSE_PMAXUB() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_UB(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st8(ld32(data1_p) + i, ldu8(ld32(data1_p) + i) > ldu8(ld32(data2_p) + i) ? ldu8(ld32(data1_p) + i) : ldu8(ld32(data2_p) + i));
        }
        leave(fp + 16);
    }

    public static void SSE_PMINSW() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_SW(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st16(ld32(data1_p) + i * 2, lds16(ld32(data1_p) + i * 2) < lds16(ld32(data2_p) + i * 2) ? lds16(ld32(data1_p) + i * 2) : lds16(ld32(data2_p) + i * 2));
        }
        leave(fp + 16);
    }

    public static void SSE_PMINUB() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_UB(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st8(ld32(data1_p) + i, ldu8(ld32(data1_p) + i) < ldu8(ld32(data2_p) + i) ? ldu8(ld32(data1_p) + i) : ldu8(ld32(data2_p) + i));
        }
        leave(fp + 16);
    }

    public static void SSE_PMOVMSKB() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        int data2 = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        data1 = ld32(Ia32.reg32_b53 + op * 4);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        st32(data1, ldu8(data2) >> 7 & 0x1 | ldu8(data2 + 1) >> 6 & 0x2 | ldu8(data2 + 2) >> 5 & 0x4 | ldu8(data2 + 3) >> 4 & 0x8 | ldu8(data2 + 4) >> 3 & 0x10 | ldu8(data2 + 5) >> 2 & 0x20 | ldu8(data2 + 6) >> 1 & 0x40 | ldu8(data2 + 7) >> 0 & 0x80);
    }

    public static void SSE_PMULHUW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            data2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(data2buf + SSEREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(data2buf + SSEREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            data2 = data2buf + SSEREG.w;
        }
        for (i = 0; i < 4; i++) {
            st16(data1 + i * 2, ldu16(data2 + i * 2) * ldu16(data1 + i * 2) >>> 16 & 0xffff);
        }
        leave(fp + 16);
    }

    public static void SSE_PSADBW() {
        final int fp = enter(16);
        int temp1 = 0;
        int temp = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_UB(data1_p, data2_p, data2buf);
        temp = 0;
        for (i = 0; i < 8; i++) {
            temp1 = ldu8(ld32(data2_p) + i) - ldu8(ld32(data1_p) + i);
            temp = temp + ((temp1 < 0 ? -temp1 : temp1) & 0xffff) & 0xffff;
        }
        st16(ld32(data2_p), temp);
        st16(ld32(data2_p) + 2, 0);
        st16(ld32(data2_p) + 4, 0);
        st16(ld32(data2_p) + 6, 0);
        leave(fp + 16);
    }

    public static void SSE_PSHUFW() {
        final int fp = enter(16);
        int imm8 = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_UW(data1_p, data2_p, data2buf);
        {
            imm8 = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        for (i = 0; i < 4; i++) {
            st16(ld32(data1_p) + i * 2, ldu16(ld32(data2_p) + (imm8 & 0x3) * 2));
            imm8 = imm8 >>> 2;
        }
        leave(fp + 16);
    }

    public static void SSE_MASKMOVQ() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        int i = 0;
        SSE_PART_GETDATA1DATA2_P_MMX2MMX_UB(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
                if ((ldu8(ld32(data2_p) + i) & 0x80) != 0) {
                    Cpu_mem.cpu_vmemorywrite_b(Cpu_h.CPU_DS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), ldu8(ld32(data1_p) + i));
                }
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 1 & 0xffff);
            } else {
                if ((ldu8(ld32(data2_p) + i) & 0x80) != 0) {
                    Cpu_mem.cpu_vmemorywrite_b(Cpu_h.CPU_DS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d), ldu8(ld32(data1_p) + i));
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d) + 1);
            }
        }
        // 戻す
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 8 & 0xffff);
        } else {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d) - 8);
        }
        leave(fp + 16);
    }

    public static void SSE_MOVNTPS() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        // 00001111:00101011 mod xmmreg r/m
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 8, ld32(data1 + 8));
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 12, ld32(data1 + 12));
        }
    }

    public static void SSE_MOVNTQ() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        // 00001111:00101011 mod xmmreg r/m
        SSE_check_NM_EXCEPTION();
        SSE_setTag();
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
        data1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF;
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

    public static void SSE_PREFETCHTx() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        // SSE_check_NM_EXCEPTION();
        // SSE_setTag();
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
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            switch (idx) {
            case 3:
                break;
            case 2:
                break;
            case 1:
                break;
            case 0:
                break;
            default:
                break;
            }
        }
    }

    public static void SSE_NOPPREFETCH() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        // SSE_check_NM_EXCEPTION();
        // SSE_setTag();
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
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
        }
    }

    public static void SSE_SFENCE() {
    }

    public static void SSE_LFENCE() {
    }

    public static void SSE_MFENCE() {
    }

    public static void SSE_CLFLUSH(int op) {
        int idx = 0;
        int sub = 0;
        idx = op >>> 3 & 7;
        sub = op & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
        }
    }
}

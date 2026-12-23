// ported from np2kai: i386c/ia32/instructions/sse2/sse2.c

package vavi.apps.np2kai2.i386c.ia32.instructions.sse2;

import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.i386c.ia32.instructions.sse.Sse;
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
 * sse2.c
 */
@SuppressWarnings("unused")
public final class Sse2 {

    private Sse2() {}

    public static final int fp_SSE2_ADDPD = fn((Fn.V_) Sse2::SSE2_ADDPD);
    public static final int fp_SSE2_ADDSD = fn((Fn.V_) Sse2::SSE2_ADDSD);
    public static final int fp_SSE2_ANDNPD = fn((Fn.V_) Sse2::SSE2_ANDNPD);
    public static final int fp_SSE2_ANDPD = fn((Fn.V_) Sse2::SSE2_ANDPD);
    public static final int fp_SSE2_CMPPD = fn((Fn.V_) Sse2::SSE2_CMPPD);
    public static final int fp_SSE2_CMPSD = fn((Fn.V_) Sse2::SSE2_CMPSD);
    public static final int fp_SSE2_COMISD = fn((Fn.V_) Sse2::SSE2_COMISD);
    public static final int fp_SSE2_CVTDQ2PD = fn((Fn.V_) Sse2::SSE2_CVTDQ2PD);
    public static final int fp_SSE2_CVTDQ2PS = fn((Fn.V_) Sse2::SSE2_CVTDQ2PS);
    public static final int fp_SSE2_CVTPD2DQ = fn((Fn.V_) Sse2::SSE2_CVTPD2DQ);
    public static final int fp_SSE2_CVTPD2PI = fn((Fn.V_) Sse2::SSE2_CVTPD2PI);
    public static final int fp_SSE2_CVTPD2PS = fn((Fn.V_) Sse2::SSE2_CVTPD2PS);
    public static final int fp_SSE2_CVTPI2PD = fn((Fn.V_) Sse2::SSE2_CVTPI2PD);
    public static final int fp_SSE2_CVTPS2DQ = fn((Fn.V_) Sse2::SSE2_CVTPS2DQ);
    public static final int fp_SSE2_CVTPS2PD = fn((Fn.V_) Sse2::SSE2_CVTPS2PD);
    public static final int fp_SSE2_CVTSD2SI = fn((Fn.V_) Sse2::SSE2_CVTSD2SI);
    public static final int fp_SSE2_CVTSD2SS = fn((Fn.V_) Sse2::SSE2_CVTSD2SS);
    public static final int fp_SSE2_CVTSI2SD = fn((Fn.V_) Sse2::SSE2_CVTSI2SD);
    public static final int fp_SSE2_CVTSS2SD = fn((Fn.V_) Sse2::SSE2_CVTSS2SD);
    public static final int fp_SSE2_CVTTPD2DQ = fn((Fn.V_) Sse2::SSE2_CVTTPD2DQ);
    public static final int fp_SSE2_CVTTPD2PI = fn((Fn.V_) Sse2::SSE2_CVTTPD2PI);
    public static final int fp_SSE2_CVTTPS2DQ = fn((Fn.V_) Sse2::SSE2_CVTTPS2DQ);
    public static final int fp_SSE2_CVTTSD2SI = fn((Fn.V_) Sse2::SSE2_CVTTSD2SI);
    public static final int fp_SSE2_DIVPD = fn((Fn.V_) Sse2::SSE2_DIVPD);
    public static final int fp_SSE2_DIVSD = fn((Fn.V_) Sse2::SSE2_DIVSD);
    public static final int fp_SSE2_MASKMOVDQU = fn((Fn.V_) Sse2::SSE2_MASKMOVDQU);
    public static final int fp_SSE2_MAXPD = fn((Fn.V_) Sse2::SSE2_MAXPD);
    public static final int fp_SSE2_MAXSD = fn((Fn.V_) Sse2::SSE2_MAXSD);
    public static final int fp_SSE2_MINPD = fn((Fn.V_) Sse2::SSE2_MINPD);
    public static final int fp_SSE2_MINSD = fn((Fn.V_) Sse2::SSE2_MINSD);
    public static final int fp_SSE2_MOVAPDmem2xmm = fn((Fn.V_) Sse2::SSE2_MOVAPDmem2xmm);
    public static final int fp_SSE2_MOVAPDxmm2mem = fn((Fn.V_) Sse2::SSE2_MOVAPDxmm2mem);
    public static final int fp_SSE2_MOVDQ2Q = fn((Fn.V_) Sse2::SSE2_MOVDQ2Q);
    public static final int fp_SSE2_MOVDQAmem2xmm = fn((Fn.V_) Sse2::SSE2_MOVDQAmem2xmm);
    public static final int fp_SSE2_MOVDQAxmm2mem = fn((Fn.V_) Sse2::SSE2_MOVDQAxmm2mem);
    public static final int fp_SSE2_MOVDQUmem2xmm = fn((Fn.V_) Sse2::SSE2_MOVDQUmem2xmm);
    public static final int fp_SSE2_MOVDQUxmm2mem = fn((Fn.V_) Sse2::SSE2_MOVDQUxmm2mem);
    public static final int fp_SSE2_MOVDrm2xmm = fn((Fn.V_) Sse2::SSE2_MOVDrm2xmm);
    public static final int fp_SSE2_MOVDxmm2rm = fn((Fn.V_) Sse2::SSE2_MOVDxmm2rm);
    public static final int fp_SSE2_MOVHPDmem2xmm = fn((Fn.V_) Sse2::SSE2_MOVHPDmem2xmm);
    public static final int fp_SSE2_MOVHPDxmm2mem = fn((Fn.V_) Sse2::SSE2_MOVHPDxmm2mem);
    public static final int fp_SSE2_MOVLPDmem2xmm = fn((Fn.V_) Sse2::SSE2_MOVLPDmem2xmm);
    public static final int fp_SSE2_MOVLPDxmm2mem = fn((Fn.V_) Sse2::SSE2_MOVLPDxmm2mem);
    public static final int fp_SSE2_MOVMSKPD = fn((Fn.V_) Sse2::SSE2_MOVMSKPD);
    public static final int fp_SSE2_MOVNTDQ = fn((Fn.V_) Sse2::SSE2_MOVNTDQ);
    public static final int fp_SSE2_MOVNTI = fn((Fn.V_) Sse2::SSE2_MOVNTI);
    public static final int fp_SSE2_MOVNTPD = fn((Fn.V_) Sse2::SSE2_MOVNTPD);
    public static final int fp_SSE2_MOVQ2DQ = fn((Fn.V_) Sse2::SSE2_MOVQ2DQ);
    public static final int fp_SSE2_MOVQmem2xmm = fn((Fn.V_) Sse2::SSE2_MOVQmem2xmm);
    public static final int fp_SSE2_MOVQxmm2mem = fn((Fn.V_) Sse2::SSE2_MOVQxmm2mem);
    public static final int fp_SSE2_MOVSDmem2xmm = fn((Fn.V_) Sse2::SSE2_MOVSDmem2xmm);
    public static final int fp_SSE2_MOVSDxmm2mem = fn((Fn.V_) Sse2::SSE2_MOVSDxmm2mem);
    public static final int fp_SSE2_MOVUPDmem2xmm = fn((Fn.V_) Sse2::SSE2_MOVUPDmem2xmm);
    public static final int fp_SSE2_MOVUPDxmm2mem = fn((Fn.V_) Sse2::SSE2_MOVUPDxmm2mem);
    public static final int fp_SSE2_MULPD = fn((Fn.V_) Sse2::SSE2_MULPD);
    public static final int fp_SSE2_MULSD = fn((Fn.V_) Sse2::SSE2_MULSD);
    public static final int fp_SSE2_ORPD = fn((Fn.V_) Sse2::SSE2_ORPD);
    public static final int fp_SSE2_PACKSSDW = fn((Fn.V_) Sse2::SSE2_PACKSSDW);
    public static final int fp_SSE2_PACKSSWB = fn((Fn.V_) Sse2::SSE2_PACKSSWB);
    public static final int fp_SSE2_PACKUSWB = fn((Fn.V_) Sse2::SSE2_PACKUSWB);
    public static final int fp_SSE2_PADDB = fn((Fn.V_) Sse2::SSE2_PADDB);
    public static final int fp_SSE2_PADDD = fn((Fn.V_) Sse2::SSE2_PADDD);
    public static final int fp_SSE2_PADDQmm = fn((Fn.V_) Sse2::SSE2_PADDQmm);
    public static final int fp_SSE2_PADDQxmm = fn((Fn.V_) Sse2::SSE2_PADDQxmm);
    public static final int fp_SSE2_PADDSB = fn((Fn.V_) Sse2::SSE2_PADDSB);
    public static final int fp_SSE2_PADDSW = fn((Fn.V_) Sse2::SSE2_PADDSW);
    public static final int fp_SSE2_PADDUSB = fn((Fn.V_) Sse2::SSE2_PADDUSB);
    public static final int fp_SSE2_PADDUSW = fn((Fn.V_) Sse2::SSE2_PADDUSW);
    public static final int fp_SSE2_PADDW = fn((Fn.V_) Sse2::SSE2_PADDW);
    public static final int fp_SSE2_PAND = fn((Fn.V_) Sse2::SSE2_PAND);
    public static final int fp_SSE2_PANDN = fn((Fn.V_) Sse2::SSE2_PANDN);
    public static final int fp_SSE2_PAVGB = fn((Fn.V_) Sse2::SSE2_PAVGB);
    public static final int fp_SSE2_PAVGW = fn((Fn.V_) Sse2::SSE2_PAVGW);
    public static final int fp_SSE2_PCMPEQB = fn((Fn.V_) Sse2::SSE2_PCMPEQB);
    public static final int fp_SSE2_PCMPEQD = fn((Fn.V_) Sse2::SSE2_PCMPEQD);
    public static final int fp_SSE2_PCMPEQW = fn((Fn.V_) Sse2::SSE2_PCMPEQW);
    public static final int fp_SSE2_PCMPGTB = fn((Fn.V_) Sse2::SSE2_PCMPGTB);
    public static final int fp_SSE2_PCMPGTD = fn((Fn.V_) Sse2::SSE2_PCMPGTD);
    public static final int fp_SSE2_PCMPGTW = fn((Fn.V_) Sse2::SSE2_PCMPGTW);
    public static final int fp_SSE2_PEXTRW = fn((Fn.V_) Sse2::SSE2_PEXTRW);
    public static final int fp_SSE2_PINSRW = fn((Fn.V_) Sse2::SSE2_PINSRW);
    public static final int fp_SSE2_PMADD = fn((Fn.V_) Sse2::SSE2_PMADD);
    public static final int fp_SSE2_PMAXSW = fn((Fn.V_) Sse2::SSE2_PMAXSW);
    public static final int fp_SSE2_PMAXUB = fn((Fn.V_) Sse2::SSE2_PMAXUB);
    public static final int fp_SSE2_PMINSW = fn((Fn.V_) Sse2::SSE2_PMINSW);
    public static final int fp_SSE2_PMINUB = fn((Fn.V_) Sse2::SSE2_PMINUB);
    public static final int fp_SSE2_PMOVMSKB = fn((Fn.V_) Sse2::SSE2_PMOVMSKB);
    public static final int fp_SSE2_PMULHUW = fn((Fn.V_) Sse2::SSE2_PMULHUW);
    public static final int fp_SSE2_PMULHW = fn((Fn.V_) Sse2::SSE2_PMULHW);
    public static final int fp_SSE2_PMULLW = fn((Fn.V_) Sse2::SSE2_PMULLW);
    public static final int fp_SSE2_PMULUDQmm = fn((Fn.V_) Sse2::SSE2_PMULUDQmm);
    public static final int fp_SSE2_PMULUDQxmm = fn((Fn.V_) Sse2::SSE2_PMULUDQxmm);
    public static final int fp_SSE2_POR = fn((Fn.V_) Sse2::SSE2_POR);
    public static final int fp_SSE2_PSADBW = fn((Fn.V_) Sse2::SSE2_PSADBW);
    public static final int fp_SSE2_PSHUFD = fn((Fn.V_) Sse2::SSE2_PSHUFD);
    public static final int fp_SSE2_PSHUFHW = fn((Fn.V_) Sse2::SSE2_PSHUFHW);
    public static final int fp_SSE2_PSHUFLW = fn((Fn.V_) Sse2::SSE2_PSHUFLW);
    public static final int fp_SSE2_PSLLD = fn((Fn.V_) Sse2::SSE2_PSLLD);
    public static final int fp_SSE2_PSLLQ = fn((Fn.V_) Sse2::SSE2_PSLLQ);
    public static final int fp_SSE2_PSLLW = fn((Fn.V_) Sse2::SSE2_PSLLW);
    public static final int fp_SSE2_PSRAD = fn((Fn.V_) Sse2::SSE2_PSRAD);
    public static final int fp_SSE2_PSRAW = fn((Fn.V_) Sse2::SSE2_PSRAW);
    public static final int fp_SSE2_PSRLD = fn((Fn.V_) Sse2::SSE2_PSRLD);
    public static final int fp_SSE2_PSRLQ = fn((Fn.V_) Sse2::SSE2_PSRLQ);
    public static final int fp_SSE2_PSRLW = fn((Fn.V_) Sse2::SSE2_PSRLW);
    public static final int fp_SSE2_PSUBB = fn((Fn.V_) Sse2::SSE2_PSUBB);
    public static final int fp_SSE2_PSUBD = fn((Fn.V_) Sse2::SSE2_PSUBD);
    public static final int fp_SSE2_PSUBQmm = fn((Fn.V_) Sse2::SSE2_PSUBQmm);
    public static final int fp_SSE2_PSUBQxmm = fn((Fn.V_) Sse2::SSE2_PSUBQxmm);
    public static final int fp_SSE2_PSUBSB = fn((Fn.V_) Sse2::SSE2_PSUBSB);
    public static final int fp_SSE2_PSUBSW = fn((Fn.V_) Sse2::SSE2_PSUBSW);
    public static final int fp_SSE2_PSUBUSB = fn((Fn.V_) Sse2::SSE2_PSUBUSB);
    public static final int fp_SSE2_PSUBUSW = fn((Fn.V_) Sse2::SSE2_PSUBUSW);
    public static final int fp_SSE2_PSUBW = fn((Fn.V_) Sse2::SSE2_PSUBW);
    public static final int fp_SSE2_PSxxDimm = fn((Fn.V_) Sse2::SSE2_PSxxDimm);
    public static final int fp_SSE2_PSxxQimm = fn((Fn.V_) Sse2::SSE2_PSxxQimm);
    public static final int fp_SSE2_PSxxWimm = fn((Fn.V_) Sse2::SSE2_PSxxWimm);
    public static final int fp_SSE2_PUNPCKHBW = fn((Fn.V_) Sse2::SSE2_PUNPCKHBW);
    public static final int fp_SSE2_PUNPCKHDQ = fn((Fn.V_) Sse2::SSE2_PUNPCKHDQ);
    public static final int fp_SSE2_PUNPCKHQDQ = fn((Fn.V_) Sse2::SSE2_PUNPCKHQDQ);
    public static final int fp_SSE2_PUNPCKHWD = fn((Fn.V_) Sse2::SSE2_PUNPCKHWD);
    public static final int fp_SSE2_PUNPCKLBW = fn((Fn.V_) Sse2::SSE2_PUNPCKLBW);
    public static final int fp_SSE2_PUNPCKLDQ = fn((Fn.V_) Sse2::SSE2_PUNPCKLDQ);
    public static final int fp_SSE2_PUNPCKLQDQ = fn((Fn.V_) Sse2::SSE2_PUNPCKLQDQ);
    public static final int fp_SSE2_PUNPCKLWD = fn((Fn.V_) Sse2::SSE2_PUNPCKLWD);
    public static final int fp_SSE2_PXOR = fn((Fn.V_) Sse2::SSE2_PXOR);
    public static final int fp_SSE2_SHUFPD = fn((Fn.V_) Sse2::SSE2_SHUFPD);
    public static final int fp_SSE2_SQRTPD = fn((Fn.V_) Sse2::SSE2_SQRTPD);
    public static final int fp_SSE2_SQRTSD = fn((Fn.V_) Sse2::SSE2_SQRTSD);
    public static final int fp_SSE2_SUBPD = fn((Fn.V_) Sse2::SSE2_SUBPD);
    public static final int fp_SSE2_SUBSD = fn((Fn.V_) Sse2::SSE2_SUBSD);
    public static final int fp_SSE2_UCOMISD = fn((Fn.V_) Sse2::SSE2_UCOMISD);
    public static final int fp_SSE2_UNPCKHPD = fn((Fn.V_) Sse2::SSE2_UNPCKHPD);
    public static final int fp_SSE2_UNPCKLPD = fn((Fn.V_) Sse2::SSE2_UNPCKLPD);
    public static final int fp_SSE2_XORPD = fn((Fn.V_) Sse2::SSE2_XORPD);

    public static void SSE2_check_NM_EXCEPTION() {
        // SSE2なしならUD(無効オペコード例外)を発生させる
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 26) == 0) {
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

    public static void SSE2_setTag() {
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

    public static float SSE2_ROUND_FLOAT(float val) {
        return Sse.SSE_ROUND(val);
    }

    public static double SSE2_ROUND_DOUBLE(double val) {
        double floorval = 0;
        int rndbit = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr) >>> 13 & 0x3;
        switch (rndbit) {
        case 0:
            floorval = Libc.floor(val);
            if (val - floorval > 0.5) {
                return floorval + (double) 1;
            } else if (val - floorval < 0.5) {
                return floorval;
            } else {
                if (Libc.floor(floorval / (double) 2) == floorval / (double) 2) {
                    return floorval;
                } else {
                    return floorval + (double) 1;
                }
            }
        case 1:
            return Libc.floor(val);
        case 2:
            return Libc.ceil(val);
        case 3:
            if (val < (double) 0) {
                return Libc.ceil(val);
            } else {
                return Libc.floor(val);
            }
        default:
            return val;
        }
    }

    /**
     * SSE2 interface
     * コードが長くなるのでやや強引に共通化
     * xmm/m128 -> xmm
     */
    public static void SSE_PART_GETDATA1DATA2_PD(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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

    public static void SSE_PART_GETDATA1DATA2_SD(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st32(data2, data2buf);
        }
    }

    public static void SSE_PART_GETDATA1DATA2_S_UINT32(int data1, int data2, int data2buf) {
        SSE_PART_GETDATA1DATA2_SD(data1, data2, data2buf);
    }

    public static void SSE_PART_GETDATA1DATA2_SD_UINT64(int data1, int data2, int data2buf) {
        SSE_PART_GETDATA1DATA2_SD(data1, data2, data2buf);
    }

    /**
     * xmm/m64 -> xmm
     */
    public static void SSE_PART_GETDATA1DATA2_PDm64(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st32(data2, data2buf);
        }
    }

    public static void SSE_PART_GETDATA1DATA2_SDm64(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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

    /**
     * mm/m128 -> xmm
     */
    public static void SSE_PART_GETDATA1DATA2_PD_MMX2XMM(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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

    public static void SSE_PART_GETDATA1DATA2_SD_MMX2XMM(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
     * xmm/m128 -> mm
     */
    public static void SSE_PART_GETDATA1DATA2_PD_XMM2MMX(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st64(data2buf, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st64(data2buf + 8, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 8));
            st32(data2, data2buf);
        }
    }

    public static void SSE_PART_GETDATA1DATA2_SD_XMM2MMX(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st64(data2buf, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2, data2buf);
        }
    }

    /**
     * reg/m32 -> xmm
     */
    public static void SSE_PART_GETDATA1DATA2_SD_REG2XMM(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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

    public static void SSE_PART_GETDATA1DATA2_SD_XMM2REG(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st64(data2buf, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            st32(data2, data2buf);
        }
    }

    public static void SSE2_ADDPD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            stf64(ld32(data1_p) + i * 8, ldf64(ld32(data1_p) + i * 8) + ldf64(ld32(data2_p) + i * 8));
        }
        leave(fp + 32);
    }

    public static void SSE2_ADDSD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_SD(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), ldf64(ld32(data1_p)) + ldf64(ld32(data2_p)));
        leave(fp + 32);
    }

    public static void SSE2_ANDNPD() {
        Sse.SSE_ANDNPS();
    }

    public static void SSE2_ANDPD() {
        Sse.SSE_ANDPS();
    }

    public static void SSE2_CMPPD() {
        final int fp = enter(32);
        int idx = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int data1ui32 = 0;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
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
            for (i = 0; i < 2; i++) {
                st32(data1ui32 + (i * 2 + 0) * 4, st32(data1ui32 + (i * 2 + 1) * 4, ldf64(ld32(data1_p) + i * 8) == ldf64(ld32(data2_p) + i * 8) ? 0xffffffff : 0x00000000));
            }
            break;
        case 1:
            for (i = 0; i < 2; i++) {
                st32(data1ui32 + (i * 2 + 0) * 4, st32(data1ui32 + (i * 2 + 1) * 4, ldf64(ld32(data1_p) + i * 8) < ldf64(ld32(data2_p) + i * 8) ? 0xffffffff : 0x00000000));
            }
            break;
        case 2:
            for (i = 0; i < 2; i++) {
                st32(data1ui32 + (i * 2 + 0) * 4, st32(data1ui32 + (i * 2 + 1) * 4, ldf64(ld32(data1_p) + i * 8) <= ldf64(ld32(data2_p) + i * 8) ? 0xffffffff : 0x00000000));
            }
            break;
        case 3:
            for (i = 0; i < 2; i++) {
                st32(data1ui32 + (i * 2 + 0) * 4, st32(data1ui32 + (i * 2 + 1) * 4, Libc.__j_isnan(ldf64(ld32(data1_p) + i * 8)) != 0 || Libc.__j_isnan(ldf64(ld32(data2_p) + i * 8)) != 0 ? 0xffffffff : 0x00000000));
            }
            break;
        case 4:
            for (i = 0; i < 2; i++) {
                st32(data1ui32 + (i * 2 + 0) * 4, st32(data1ui32 + (i * 2 + 1) * 4, ldf64(ld32(data1_p) + i * 8) != ldf64(ld32(data2_p) + i * 8) ? 0xffffffff : 0x00000000));
            }
            break;
        case 5:
            for (i = 0; i < 2; i++) {
                st32(data1ui32 + (i * 2 + 0) * 4, st32(data1ui32 + (i * 2 + 1) * 4, ldf64(ld32(data1_p) + i * 8) >= ldf64(ld32(data2_p) + i * 8) ? 0xffffffff : 0x00000000));
            }
            break;
        case 6:
            for (i = 0; i < 2; i++) {
                st32(data1ui32 + (i * 2 + 0) * 4, st32(data1ui32 + (i * 2 + 1) * 4, ldf64(ld32(data1_p) + i * 8) > ldf64(ld32(data2_p) + i * 8) ? 0xffffffff : 0x00000000));
            }
            break;
        case 7:
            for (i = 0; i < 2; i++) {
                st32(data1ui32 + (i * 2 + 0) * 4, st32(data1ui32 + (i * 2 + 1) * 4, Libc.__j_isnan(ldf64(ld32(data1_p) + i * 8)) == 0 && Libc.__j_isnan(ldf64(ld32(data2_p) + i * 8)) == 0 ? 0xffffffff : 0x00000000));
            }
            break;
        }
        leave(fp + 32);
    }

    public static void SSE2_CMPSD() {
        final int fp = enter(32);
        int idx = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int data1ui32 = 0;
        SSE_PART_GETDATA1DATA2_SD(data1_p, data2_p, data2buf);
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
            st32(data1ui32, st32(data1ui32 + 4, ldf64(ld32(data1_p)) == ldf64(ld32(data2_p)) ? 0xffffffff : 0x00000000));
            break;
        case 1:
            st32(data1ui32, st32(data1ui32 + 4, ldf64(ld32(data1_p)) < ldf64(ld32(data2_p)) ? 0xffffffff : 0x00000000));
            break;
        case 2:
            st32(data1ui32, st32(data1ui32 + 4, ldf64(ld32(data1_p)) <= ldf64(ld32(data2_p)) ? 0xffffffff : 0x00000000));
            break;
        case 3:
            st32(data1ui32, st32(data1ui32 + 4, Libc.__j_isnan(ldf64(ld32(data1_p))) != 0 || Libc.__j_isnan(ldf64(ld32(data2_p))) != 0 ? 0xffffffff : 0x00000000));
            break;
        case 4:
            st32(data1ui32, st32(data1ui32 + 4, ldf64(ld32(data1_p)) != ldf64(ld32(data2_p)) ? 0xffffffff : 0x00000000));
            break;
        case 5:
            st32(data1ui32, st32(data1ui32 + 4, ldf64(ld32(data1_p)) >= ldf64(ld32(data2_p)) ? 0xffffffff : 0x00000000));
            break;
        case 6:
            st32(data1ui32, st32(data1ui32 + 4, ldf64(ld32(data1_p)) > ldf64(ld32(data2_p)) ? 0xffffffff : 0x00000000));
            break;
        case 7:
            st32(data1ui32, st32(data1ui32 + 4, Libc.__j_isnan(ldf64(ld32(data1_p))) == 0 && Libc.__j_isnan(ldf64(ld32(data2_p))) == 0 ? 0xffffffff : 0x00000000));
            break;
        }
        leave(fp + 32);
    }

    public static void SSE2_COMISD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_SD(data1_p, data2_p, data2buf);
        if (Libc.__j_isnan(ldf64(ld32(data1_p))) != 0 || Libc.__j_isnan(ldf64(ld32(data2_p))) != 0) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6) | 1 << 6);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 2) | 1 << 2);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0) | 1 << 0);
        } else if (ldf64(ld32(data1_p)) > ldf64(ld32(data2_p))) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6) | 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 2) | 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0) | 0);
        } else if (ldf64(ld32(data1_p)) < ldf64(ld32(data2_p))) {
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

    public static void SSE2_CVTPI2PD() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        SSE_PART_GETDATA1DATA2_PD_MMX2XMM(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), (double) ld32(ld32(data2_p)));
        stf64(ld32(data1_p) + 8, (double) ld32(ld32(data2_p) + 4));
        leave(fp + 16);
    }

    public static void SSE2_CVTPD2PI() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD_XMM2MMX(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), (int) SSE2_ROUND_DOUBLE(ldf64(ld32(data2_p))));
        st32(ld32(data1_p) + 4, (int) SSE2_ROUND_DOUBLE(ldf64(ld32(data2_p) + 8)));
        leave(fp + 32);
    }

    public static void SSE2_CVTSI2SD() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        SSE_PART_GETDATA1DATA2_SD_REG2XMM(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), (double) ld32(ld32(data2_p)));
        leave(fp + 16);
    }

    public static void SSE2_CVTSD2SI() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_SD_XMM2REG(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), (int) SSE2_ROUND_DOUBLE(ldf64(ld32(data2_p))));
        leave(fp + 32);
    }

    public static void SSE2_CVTTPD2PI() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD_XMM2MMX(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), (int) ldf64(ld32(data2_p)));
        st32(ld32(data1_p) + 4, (int) ldf64(ld32(data2_p) + 8));
        leave(fp + 32);
    }

    public static void SSE2_CVTTSD2SI() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_SD_XMM2REG(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), (int) ldf64(ld32(data2_p)));
        leave(fp + 32);
    }

    public static void SSE2_CVTPD2PS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), (float) ldf64(ld32(data2_p)));
        stf32(ld32(data1_p) + 4, (float) ldf64(ld32(data2_p) + 8));
        stf32(ld32(data1_p) + 8, stf32(ld32(data1_p) + 12, (float) 0));
        leave(fp + 32);
    }

    public static void SSE2_CVTPS2PD() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        SSE_PART_GETDATA1DATA2_PDm64(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), (double) ldf32(ld32(data2_p)));
        stf64(ld32(data1_p) + 8, (double) ldf32(ld32(data2_p) + 4));
        leave(fp + 16);
    }

    public static void SSE2_CVTSD2SS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_SD(data1_p, data2_p, data2buf);
        stf32(ld32(data1_p), (float) ldf64(ld32(data2_p)));
        leave(fp + 32);
    }

    public static void SSE2_CVTSS2SD() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        SSE_PART_GETDATA1DATA2_SDm64(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), (double) ldf32(ld32(data2_p)));
        leave(fp + 16);
    }

    public static void SSE2_CVTPD2DQ() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), (int) SSE2_ROUND_DOUBLE(ldf64(ld32(data2_p))));
        st32(ld32(data1_p) + 4, (int) SSE2_ROUND_DOUBLE(ldf64(ld32(data2_p) + 8)));
        st32(ld32(data1_p) + 8, st32(ld32(data1_p) + 12, 0));
        leave(fp + 32);
    }

    public static void SSE2_CVTTPD2DQ() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        st32(ld32(data1_p), (int) ldf64(ld32(data2_p)));
        st32(ld32(data1_p) + 4, (int) ldf64(ld32(data2_p) + 8));
        st32(ld32(data1_p) + 8, st32(ld32(data1_p) + 12, 0));
        leave(fp + 32);
    }

    public static void SSE2_CVTDQ2PD() {
        final int fp = enter(16);
        final int data2buf = fp + 0;
        final int data1_p = fp + 8;
        final int data2_p = fp + 12;
        SSE_PART_GETDATA1DATA2_PDm64(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), (double) ld32(ld32(data2_p)));
        stf64(ld32(data1_p) + 8, (double) ld32(ld32(data2_p) + 4));
        leave(fp + 16);
    }

    public static void SSE2_CVTPS2DQ() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, (int) SSE2_ROUND_FLOAT(ldf32(ld32(data2_p) + i * 4)));
        }
        leave(fp + 32);
    }

    public static void SSE2_CVTTPS2DQ() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, (int) ldf32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE2_CVTDQ2PS() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            stf32(ld32(data1_p) + i * 4, (float) ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    public static void SSE2_DIVPD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            stf64(ld32(data1_p) + i * 8, ldf64(ld32(data1_p) + i * 8) / ldf64(ld32(data2_p) + i * 8));
        }
        leave(fp + 32);
    }

    public static void SSE2_DIVSD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_SD(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), ldf64(ld32(data1_p)) / ldf64(ld32(data2_p)));
        leave(fp + 32);
    }

    public static void SSE2_MAXPD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            if (Libc.__j_isnan(ldf64(ld32(data1_p) + i * 8)) != 0 || Libc.__j_isnan(ldf64(ld32(data2_p) + i * 8)) != 0) {
                stf64(ld32(data1_p) + i * 8, ldf64(ld32(data2_p) + i * 8));
            } else {
                stf64(ld32(data1_p) + i * 8, ldf64(ld32(data1_p) + i * 8) > ldf64(ld32(data2_p) + i * 8) ? ldf64(ld32(data1_p) + i * 8) : ldf64(ld32(data2_p) + i * 8));
            }
        }
        leave(fp + 32);
    }

    public static void SSE2_MAXSD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_SD(data1_p, data2_p, data2buf);
        if (Libc.__j_isnan(ldf64(ld32(data1_p))) != 0 || Libc.__j_isnan(ldf64(ld32(data2_p))) != 0) {
            stf64(ld32(data1_p), ldf64(ld32(data2_p)));
        } else {
            stf64(ld32(data1_p), ldf64(ld32(data1_p)) > ldf64(ld32(data2_p)) ? ldf64(ld32(data1_p)) : ldf64(ld32(data2_p)));
        }
        leave(fp + 32);
    }

    public static void SSE2_MINPD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            if (Libc.__j_isnan(ldf64(ld32(data1_p) + i * 8)) != 0 || Libc.__j_isnan(ldf64(ld32(data2_p) + i * 8)) != 0) {
                stf64(ld32(data1_p) + i * 8, ldf64(ld32(data2_p) + i * 8));
            } else {
                stf64(ld32(data1_p) + i * 8, ldf64(ld32(data1_p) + i * 8) < ldf64(ld32(data2_p) + i * 8) ? ldf64(ld32(data1_p) + i * 8) : ldf64(ld32(data2_p) + i * 8));
            }
        }
        leave(fp + 32);
    }

    public static void SSE2_MINSD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_SD(data1_p, data2_p, data2buf);
        if (Libc.__j_isnan(ldf64(ld32(data1_p))) != 0 || Libc.__j_isnan(ldf64(ld32(data2_p))) != 0) {
            stf64(ld32(data1_p), ldf64(ld32(data2_p)));
        } else {
            stf64(ld32(data1_p), ldf64(ld32(data1_p)) < ldf64(ld32(data2_p)) ? ldf64(ld32(data1_p)) : ldf64(ld32(data2_p)));
        }
        leave(fp + 32);
    }

    public static void SSE2_MOVAPDmem2xmm() {
        Sse.SSE_MOVAPSmem2xmm();
    }

    public static void SSE2_MOVAPDxmm2mem() {
        Sse.SSE_MOVAPSxmm2mem();
    }

    public static void SSE2_MOVHPDmem2xmm() {
        Sse.SSE_MOVHPSmem2xmm();
    }

    public static void SSE2_MOVHPDxmm2mem() {
        Sse.SSE_MOVHPSxmm2mem();
    }

    public static void SSE2_MOVLPDmem2xmm() {
        Sse.SSE_MOVLPSmem2xmm();
    }

    public static void SSE2_MOVLPDxmm2mem() {
        Sse.SSE_MOVLPSxmm2mem();
    }

    public static void SSE2_MOVMSKPD() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        int data2 = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
        st32(data1, ld32(data2 + 4) >>> 31 & 0x1 | ld32(data2 + 12) >>> 30 & 0x2);
    }

    public static void SSE2_MOVSDmem2xmm() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st64(data2buf + SSEREG.q, Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 0));
            data2 = data2buf + SSEREG.f64;
            st64(data1 + 8, 0L);
        }
        stf64(data1, ldf64(data2));
        leave(fp + 16);
    }

    public static void SSE2_MOVSDxmm2mem() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        int data2 = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            stf64(data2, ldf64(data1));
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 0, ld64(data1));
        }
    }

    public static void SSE2_MOVUPDmem2xmm() {
        SSE2_MOVAPDmem2xmm();
        // エミュレーションではアライメント制限がないのでMOVAPDと同じ
    }

    public static void SSE2_MOVUPDxmm2mem() {
        SSE2_MOVAPDxmm2mem();
        // エミュレーションではアライメント制限がないのでMOVAPDと同じ
    }

    public static void SSE2_MULPD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            stf64(ld32(data1_p) + i * 8, ldf64(ld32(data1_p) + i * 8) * ldf64(ld32(data2_p) + i * 8));
        }
        leave(fp + 32);
    }

    public static void SSE2_MULSD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_SD(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), ldf64(ld32(data1_p)) * ldf64(ld32(data2_p)));
        leave(fp + 32);
    }

    public static void SSE2_ORPD() {
        Sse.SSE_ORPS();
    }

    public static void SSE2_SHUFPD() {
        final int fp = enter(48);
        int imm8 = 0;
        final int data2buf = fp + 0;
        final int data1buf = fp + 16;
        final int data1_p = fp + 32;
        final int data2_p = fp + 36;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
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
            stf64(data1buf + i * 8, ldf64(ld32(data1_p) + i * 8));
        }
        stf64(ld32(data1_p), ldf64(data1buf + (imm8 & 0x1) * 8));
        imm8 = imm8 >>> 1;
        stf64(ld32(data1_p) + 8, ldf64(ld32(data2_p) + (imm8 & 0x1) * 8));
        leave(fp + 48);
    }

    public static void SSE2_SQRTPD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            stf64(ld32(data1_p) + i * 8, Libc.sqrt(ldf64(ld32(data2_p) + i * 8)));
        }
        leave(fp + 32);
    }

    public static void SSE2_SQRTSD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_SD(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), Libc.sqrt(ldf64(ld32(data2_p))));
        leave(fp + 32);
    }

    /**
     * void SSE2_STMXCSR(UINT32 maddr)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_SUBPD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            stf64(ld32(data1_p) + i * 8, ldf64(ld32(data1_p) + i * 8) - ldf64(ld32(data2_p) + i * 8));
        }
        leave(fp + 32);
    }

    public static void SSE2_SUBSD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_SD(data1_p, data2_p, data2buf);
        stf64(ld32(data1_p), ldf64(ld32(data1_p)) - ldf64(ld32(data2_p)));
        leave(fp + 32);
    }

    public static void SSE2_UCOMISD() {
        Sse.SSE_COMISS();
        // XXX: とりあえず例外は考えないのでCOMISSと同じ
    }

    public static void SSE2_UNPCKHPD() {
        final int fp = enter(48);
        final int data1buf = fp + 0;
        final int data2buf = fp + 16;
        final int data1_p = fp + 32;
        final int data2_p = fp + 36;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            stf64(data1buf + i * 8, ldf64(ld32(data1_p) + i * 8));
        }
        stf64(ld32(data1_p), ldf64(data1buf + 8));
        stf64(ld32(data1_p) + 8, ldf64(ld32(data2_p) + 8));
        leave(fp + 48);
    }

    public static void SSE2_UNPCKLPD() {
        final int fp = enter(48);
        final int data1buf = fp + 0;
        final int data2buf = fp + 16;
        final int data1_p = fp + 32;
        final int data2_p = fp + 36;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            stf64(data1buf + i * 8, ldf64(ld32(data1_p) + i * 8));
        }
        stf64(ld32(data1_p), ldf64(data1buf));
        stf64(ld32(data1_p) + 8, ldf64(ld32(data2_p)));
        leave(fp + 48);
    }

    public static void SSE2_XORPD() {
        Sse.SSE_XORPS();
    }

    public static void SSE2_MOVDrm2xmm() {
        int op = 0;
        int src = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul32, src);
        st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul32 + 4, st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul32 + 8, st32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul32 + 12, 0)));
    }

    public static void SSE2_MOVDxmm2rm() {
        int op = 0;
        int src = 0;
        int madr = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
        src = ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul32);
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            st32(ld32(Ia32.reg32_b20 + op * 4), src);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, src);
        }
    }

    public static void SSE2_MOVDQAmem2xmm() {
        Sse.SSE_MOVAPSmem2xmm();
    }

    public static void SSE2_MOVDQAxmm2mem() {
        Sse.SSE_MOVAPSxmm2mem();
    }

    public static void SSE2_MOVDQUmem2xmm() {
        SSE2_MOVDQAmem2xmm();
        // エミュレーションではアライメント制限がないのでMOVDQAと同じ
    }

    public static void SSE2_MOVDQUxmm2mem() {
        SSE2_MOVDQAxmm2mem();
        // エミュレーションではアライメント制限がないのでMOVDQAと同じ
    }

    public static void SSE2_MOVQ2DQ() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul64, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ll));
            // idxとsubが逆かも。要検証
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul64 + 8, 0L);
        } else {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
    }

    public static void SSE2_MOVDQ2Q() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF + XMM_REG.ul64));
        } else {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
    }

    public static void SSE2_MOVQmem2xmm() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul64 + 8, 0L);
        }
    }

    public static void SSE2_MOVQxmm2mem() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF + XMM_REG.ul64, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul64));
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF + XMM_REG.ul64));
        }
    }

    public static void SSE2_PACKSSDW() {
        final int fp = enter(32);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcreg2buf = fp + 0;
        int srcreg1 = 0;
        int srcreg2 = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 16;
        int i = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
            srcreg2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcreg2buf + SSEREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcreg2buf + SSEREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(srcreg2buf + SSEREG.d + 8, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 8));
            st32(srcreg2buf + SSEREG.d + 12, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 12));
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
            srcreg2 = srcreg2buf + SSEREG.d;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
        }
        for (i = 0; i < 4; i++) {
            if (ld32(srcreg1 + i * 4) > 32767) {
                st16(dstregbuf + i * 2, 32767);
            } else if (ld32(srcreg1 + i * 4) < -32768) {
                st16(dstregbuf + i * 2, -32768);
            } else {
                st16(dstregbuf + i * 2, (short) ld32(srcreg1 + i * 4));
            }
        }
        for (i = 0; i < 4; i++) {
            if (ld32(srcreg2 + i * 4) > 32767) {
                st16(dstregbuf + (i + 4) * 2, 32767);
            } else if (ld32(srcreg2 + i * 4) < -32768) {
                st16(dstregbuf + (i + 4) * 2, -32768);
            } else {
                st16(dstregbuf + (i + 4) * 2, (short) ld32(srcreg2 + i * 4));
            }
        }
        for (i = 0; i < 8; i++) {
            st16(dstreg + i * 2, lds16(dstregbuf + i * 2));
        }
        leave(fp + 32);
    }

    public static void SSE2_PACKSSWB() {
        final int fp = enter(32);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcreg2buf = fp + 0;
        int srcreg1 = 0;
        int srcreg2 = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 16;
        int i = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
            srcreg2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcreg2buf + SSEREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcreg2buf + SSEREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(srcreg2buf + SSEREG.d + 8, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 8));
            st32(srcreg2buf + SSEREG.d + 12, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 12));
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
            srcreg2 = srcreg2buf + SSEREG.w;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
        }
        for (i = 0; i < 8; i++) {
            if (lds16(srcreg1 + i * 2) > 127) {
                st8(dstregbuf + i, 127);
            } else if (lds16(srcreg1 + i * 2) < -128) {
                st8(dstregbuf + i, -128);
            } else {
                st8(dstregbuf + i, (byte) lds16(srcreg1 + i * 2));
            }
        }
        for (i = 0; i < 8; i++) {
            if (lds16(srcreg2 + i * 2) > 127) {
                st8(dstregbuf + (i + 8), 127);
            } else if (lds16(srcreg2 + i * 2) < -128) {
                st8(dstregbuf + (i + 8), -128);
            } else {
                st8(dstregbuf + (i + 8), (byte) lds16(srcreg2 + i * 2));
            }
        }
        for (i = 0; i < 16; i++) {
            st8(dstreg + i, lds8(dstregbuf + i));
        }
        leave(fp + 32);
    }

    public static void SSE2_PACKUSWB() {
        final int fp = enter(32);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int srcreg2buf = fp + 0;
        int srcreg1 = 0;
        int srcreg2 = 0;
        int dstreg = 0;
        final int dstregbuf = fp + 16;
        int i = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
            srcreg2 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            st32(srcreg2buf + SSEREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(srcreg2buf + SSEREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(srcreg2buf + SSEREG.d + 8, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 8));
            st32(srcreg2buf + SSEREG.d + 12, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 12));
            srcreg1 = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
            srcreg2 = srcreg2buf + SSEREG.w;
            dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + idx * XMM_REG.SIZEOF;
        }
        for (i = 0; i < 8; i++) {
            if (lds16(srcreg1 + i * 2) > 255) {
                st8(dstregbuf + i, 255);
            } else if (lds16(srcreg1 + i * 2) < 0) {
                st8(dstregbuf + i, 0);
            } else {
                st8(dstregbuf + i, lds16(srcreg1 + i * 2) & 0xff);
            }
        }
        for (i = 0; i < 8; i++) {
            if (lds16(srcreg2 + i * 2) > 255) {
                st8(dstregbuf + (i + 8), 255);
            } else if (lds16(srcreg2 + i * 2) < 0) {
                st8(dstregbuf + (i + 8), 0);
            } else {
                st8(dstregbuf + (i + 8), lds16(srcreg2 + i * 2) & 0xff);
            }
        }
        for (i = 0; i < 16; i++) {
            st8(dstreg + i, ldu8(dstregbuf + i));
        }
        leave(fp + 32);
    }

    public static void SSE2_PADDQmm() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll) + ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ll));
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll) + Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr));
        }
    }

    public static void SSE2_PADDQxmm() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8, ld64(ld32(data1_p) + i * 8) + ld64(ld32(data2_p) + i * 8));
        }
        leave(fp + 32);
    }

    public static void SSE2_PADDB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, ldu8(ld32(data1_p) + i) + ldu8(ld32(data2_p) + i) & 0xff);
        }
        leave(fp + 32);
    }

    public static void SSE2_PADDW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, ldu16(ld32(data1_p) + i * 2) + ldu16(ld32(data2_p) + i * 2) & 0xffff);
        }
        leave(fp + 32);
    }

    public static void SSE2_PADDD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(ld32(data1_p) + i * 4) + ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_PADDQ(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PADDSB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            int cbuf = lds8(ld32(data1_p) + i) + lds8(ld32(data2_p) + i);
            if (cbuf > 127) {
                st8(ld32(data1_p) + i, 127);
            } else if (cbuf < -128) {
                st8(ld32(data1_p) + i, -128);
            } else {
                st8(ld32(data1_p) + i, (byte) cbuf);
            }
        }
        leave(fp + 32);
    }

    public static void SSE2_PADDSW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            int cbuf = lds16(ld32(data1_p) + i * 2) + lds16(ld32(data2_p) + i * 2);
            if (cbuf > 32767) {
                st16(ld32(data1_p) + i * 2, 32767);
            } else if (cbuf < -32768) {
                st16(ld32(data1_p) + i * 2, -32768);
            } else {
                st16(ld32(data1_p) + i * 2, (short) cbuf);
            }
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_PADDSD(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PADDSQ(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PADDUSB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            int cbuf = ldu8(ld32(data1_p) + i) + ldu8(ld32(data2_p) + i);
            if (cbuf > 255) {
                st8(ld32(data1_p) + i, 255);
            } else {
                st8(ld32(data1_p) + i, cbuf & 0xff);
            }
        }
        leave(fp + 32);
    }

    public static void SSE2_PADDUSW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            int cbuf = ldu16(ld32(data1_p) + i * 2) + ldu16(ld32(data2_p) + i * 2);
            if (Integer.compareUnsigned(cbuf, 65535) > 0) {
                st16(ld32(data1_p) + i * 2, 65535);
            } else {
                st16(ld32(data1_p) + i * 2, cbuf & 0xffff);
            }
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_PADDUSD(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PADDUSQ(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PAND() {
        Sse.SSE_ANDPS();
    }

    public static void SSE2_PANDN() {
        Sse.SSE_ANDNPS();
    }

    public static void SSE2_PAVGB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, (ldu8(ld32(data1_p) + i) + ldu8(ld32(data2_p) + i) + 1) / 2);
        }
        leave(fp + 32);
    }

    public static void SSE2_PAVGW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, (ldu16(ld32(data1_p) + i * 2) + ldu16(ld32(data2_p) + i * 2) + 1) / 2);
        }
        leave(fp + 32);
    }

    public static void SSE2_PCMPEQB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, ldu8(ld32(data1_p) + i) == ldu8(ld32(data2_p) + i) ? 0xff : 0x00);
        }
        leave(fp + 32);
    }

    public static void SSE2_PCMPEQW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, ldu16(ld32(data1_p) + i * 2) == ldu16(ld32(data2_p) + i * 2) ? 0xffff : 0x00);
        }
        leave(fp + 32);
    }

    public static void SSE2_PCMPEQD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(ld32(data1_p) + i * 4) == ld32(ld32(data2_p) + i * 4) ? 0xffffffff : 0x00);
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_PCMPEQQ(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PCMPGTB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, (byte) (lds8(ld32(data1_p) + i) > lds8(ld32(data2_p) + i) ? 0xff : 0x00));
        }
        leave(fp + 32);
    }

    public static void SSE2_PCMPGTW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, (short) (lds16(ld32(data1_p) + i * 2) > lds16(ld32(data2_p) + i * 2) ? 0xffff : 0x00));
        }
        leave(fp + 32);
    }

    public static void SSE2_PCMPGTD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(ld32(data1_p) + i * 4) > ld32(ld32(data2_p) + i * 4) ? 0xffffffff : 0x00);
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_PCMPGTQ(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PEXTRW() {
        int imm8 = 0;
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        int data2 = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
        st32(data1, ldu16(data2 + (imm8 & 0x7) * 2));
    }

    public static void SSE2_PINSRW() {
        int imm8 = 0;
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        int data2 = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
        st16(data1 + (imm8 & 0x7) * 2, data2);
    }

    public static void SSE2_PMADD() {
        final int fp = enter(48);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int data1dbuf = fp + 24;
        int data1d = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        data1d = ld32(data1_p);
        st32(data1dbuf, lds16(ld32(data2_p)) * lds16(ld32(data1_p)) + lds16(ld32(data2_p) + 2) * lds16(ld32(data1_p) + 2));
        st32(data1dbuf + 4, lds16(ld32(data2_p) + 4) * lds16(ld32(data1_p) + 4) + lds16(ld32(data2_p) + 6) * lds16(ld32(data1_p) + 6));
        st32(data1dbuf + 8, lds16(ld32(data2_p) + 8) * lds16(ld32(data1_p) + 8) + lds16(ld32(data2_p) + 10) * lds16(ld32(data1_p) + 10));
        st32(data1dbuf + 12, lds16(ld32(data2_p) + 12) * lds16(ld32(data1_p) + 12) + lds16(ld32(data2_p) + 14) * lds16(ld32(data1_p) + 14));
        st32(data1d, ld32(data1dbuf));
        st32(data1d + 4, ld32(data1dbuf + 4));
        st32(data1d + 8, ld32(data1dbuf + 8));
        st32(data1d + 12, ld32(data1dbuf + 12));
        leave(fp + 48);
    }

    public static void SSE2_PMAXSW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, lds16(ld32(data1_p) + i * 2) > lds16(ld32(data2_p) + i * 2) ? lds16(ld32(data1_p) + i * 2) : lds16(ld32(data2_p) + i * 2));
        }
        leave(fp + 32);
    }

    public static void SSE2_PMAXUB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, ldu8(ld32(data1_p) + i) > ldu8(ld32(data2_p) + i) ? ldu8(ld32(data1_p) + i) : ldu8(ld32(data2_p) + i));
        }
        leave(fp + 32);
    }

    public static void SSE2_PMINSW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, lds16(ld32(data1_p) + i * 2) < lds16(ld32(data2_p) + i * 2) ? lds16(ld32(data1_p) + i * 2) : lds16(ld32(data2_p) + i * 2));
        }
        leave(fp + 32);
    }

    public static void SSE2_PMINUB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, ldu8(ld32(data1_p) + i) < ldu8(ld32(data2_p) + i) ? ldu8(ld32(data1_p) + i) : ldu8(ld32(data2_p) + i));
        }
        leave(fp + 32);
    }

    public static void SSE2_PMOVMSKB() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        int data2 = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
        st32(data1, ldu8(data2) >> 7 & 0x1 | ldu8(data2 + 1) >> 6 & 0x2 | ldu8(data2 + 2) >> 5 & 0x4 | ldu8(data2 + 3) >> 4 & 0x8 | ldu8(data2 + 4) >> 3 & 0x10 | ldu8(data2 + 5) >> 2 & 0x20 | ldu8(data2 + 6) >> 1 & 0x40 | ldu8(data2 + 7) >> 0 & 0x80 | (ldu8(data2 + 8) >> 7 & 0x1) << 8 | (ldu8(data2 + 9) >> 6 & 0x2) << 8 | (ldu8(data2 + 10) >> 5 & 0x4) << 8 | (ldu8(data2 + 11) >> 4 & 0x8) << 8 | (ldu8(data2 + 12) >> 3 & 0x10) << 8 | (ldu8(data2 + 13) >> 2 & 0x20) << 8 | (ldu8(data2 + 14) >> 1 & 0x40) << 8 | (ldu8(data2 + 15) >> 0 & 0x80) << 8);
    }

    public static void SSE2_PMULHUW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st32(data2buf + SSEREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(data2buf + SSEREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(data2buf + SSEREG.d + 8, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 8));
            st32(data2buf + SSEREG.d + 12, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 12));
            data2 = data2buf + SSEREG.w;
        }
        for (i = 0; i < 8; i++) {
            st16(data1 + i * 2, ldu16(data2 + i * 2) * ldu16(data1 + i * 2) >>> 16 & 0xffff);
        }
        leave(fp + 16);
    }

    public static void SSE2_PMULHW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st32(data2buf + SSEREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(data2buf + SSEREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(data2buf + SSEREG.d + 8, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 8));
            st32(data2buf + SSEREG.d + 12, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 12));
            data2 = data2buf + SSEREG.w;
        }
        for (i = 0; i < 8; i++) {
            st16(data1 + i * 2, (short) (lds16(data2 + i * 2) * lds16(data1 + i * 2) >> 16 & 0xffff));
        }
        leave(fp + 16);
    }

    public static void SSE2_PMULLW() {
        final int fp = enter(16);
        int op = 0;
        int idx = 0;
        int sub = 0;
        final int data2buf = fp + 0;
        int data1 = 0;
        int data2 = 0;
        int i = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st32(data2buf + SSEREG.d, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr));
            st32(data2buf + SSEREG.d + 4, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 4));
            st32(data2buf + SSEREG.d + 8, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 8));
            st32(data2buf + SSEREG.d + 12, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr + 12));
            data2 = data2buf + SSEREG.w;
        }
        for (i = 0; i < 8; i++) {
            st16(data1 + i * 2, (short) (lds16(data2 + i * 2) * lds16(data1 + i * 2) & 0xffff));
        }
        leave(fp + 16);
    }

    public static void SSE2_PMULUDQmm() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll, (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.l + FP_REG_anon.lower) & 0xffffffffL) * (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.l + FP_REG_anon.lower) & 0xffffffffL));
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll, (ld32(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.l + FP_REG_anon.lower) & 0xffffffffL) * (Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr) & (0xffffffff & 0xffffffffL)));
        }
    }

    public static void SSE2_PMULUDQxmm() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8, (ld64(ld32(data1_p) + i * 8) & (0xffffffff & 0xffffffffL)) * (ld64(ld32(data2_p) + i * 8) & (0xffffffff & 0xffffffffL)));
        }
        leave(fp + 32);
    }

    public static void SSE2_POR() {
        Sse.SSE_ORPS();
    }

    public static void SSE2_PSADBW() {
        final int fp = enter(32);
        int temp1 = 0;
        int temp = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        temp = 0;
        for (i = 0; i < 8; i++) {
            temp1 = ldu8(ld32(data2_p) + i) - ldu8(ld32(data1_p) + i);
            temp = temp + ((temp1 < 0 ? -temp1 : temp1) & 0xffff) & 0xffff;
        }
        st16(ld32(data2_p), temp);
        st16(ld32(data2_p) + 2, 0);
        st16(ld32(data2_p) + 4, 0);
        st16(ld32(data2_p) + 6, 0);
        temp = 0;
        for (i = 8; i < 16; i++) {
            temp1 = ldu8(ld32(data2_p) + i) - ldu8(ld32(data1_p) + i);
            temp = temp + ((temp1 < 0 ? -temp1 : temp1) & 0xffff) & 0xffff;
        }
        st16(ld32(data2_p) + 8, temp);
        st16(ld32(data2_p) + 10, 0);
        st16(ld32(data2_p) + 12, 0);
        st16(ld32(data2_p) + 14, 0);
        leave(fp + 32);
    }

    public static void SSE2_PSHUFLW() {
        final int fp = enter(48);
        int imm8 = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int dstbuf = fp + 24;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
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
            st16(dstbuf + i * 2, ldu16(ld32(data2_p) + (imm8 & 0x3) * 2));
            imm8 = imm8 >>> 2;
        }
        for (i = 0; i < 4; i++) {
            st16(ld32(data1_p) + i * 2, ldu16(dstbuf + i * 2));
        }
        for (i = 4; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, ldu16(ld32(data2_p) + i * 2));
        }
        leave(fp + 48);
    }

    public static void SSE2_PSHUFHW() {
        final int fp = enter(48);
        int imm8 = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int dstbuf = fp + 24;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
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
            st16(ld32(data1_p) + i * 2, ldu16(ld32(data2_p) + i * 2));
        }
        for (i = 4; i < 8; i++) {
            st16(dstbuf + i * 2, ldu16(ld32(data2_p) + (4 + (imm8 & 0x3)) * 2));
            imm8 = imm8 >>> 2;
        }
        for (i = 4; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, ldu16(dstbuf + i * 2));
        }
        leave(fp + 48);
    }

    public static void SSE2_PSHUFD() {
        final int fp = enter(48);
        int imm8 = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int dstbuf = fp + 24;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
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
            st32(dstbuf + i * 4, ld32(ld32(data2_p) + (imm8 & 0x3) * 4));
            imm8 = imm8 >>> 2;
        }
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(dstbuf + i * 4));
        }
        leave(fp + 48);
    }

    /**
     * void SSE2_PSLLDQ(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSLLB(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PSLLW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int shift = 0;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        shift = ld32(ld32(data2_p));
        if (ld32(ld32(data2_p) + 4) != 0 || ld32(ld32(data2_p) + 8) != 0 || ld32(ld32(data2_p) + 12) != 0) {
            shift = 0xffffffff;
        }
        // XXX: とりあえずレジスタ内容が消えるくらい大きなシフト量にしておく
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, (Integer.compareUnsigned(shift, 16) >= 0 ? 0 : ldu16(ld32(data1_p) + i * 2) << (shift & 0xffff)) & 0xffff);
        }
        leave(fp + 32);
    }

    public static void SSE2_PSLLD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int shift = 0;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        shift = ld32(ld32(data2_p));
        if (ld32(ld32(data2_p) + 4) != 0 || ld32(ld32(data2_p) + 8) != 0 || ld32(ld32(data2_p) + 12) != 0) {
            shift = 0xffffffff;
        }
        // XXX: とりあえずレジスタ内容が消えるくらい大きなシフト量にしておく
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, Integer.compareUnsigned(shift, 32) >= 0 ? 0 : ld32(ld32(data1_p) + i * 4) << shift);
        }
        leave(fp + 32);
    }

    public static void SSE2_PSLLQ() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int shift = 0;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        shift = ld32(ld32(data2_p));
        if (ld32(ld32(data2_p) + 4) != 0 || ld32(ld32(data2_p) + 8) != 0 || ld32(ld32(data2_p) + 12) != 0) {
            shift = 0xffffffff;
        }
        // XXX: とりあえずレジスタ内容が消えるくらい大きなシフト量にしておく
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8, Integer.compareUnsigned(shift, 64) >= 0 ? 0L : ld64(ld32(data1_p) + i * 8) << (shift & 0xffffffffL));
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_PSLLBimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSLLWimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSLLDimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSLLQimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSRAB(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PSRAW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int shift = 0;
        int signval = 0;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        shift = ld32(ld32(data2_p));
        if (ld32(ld32(data2_p) + 4) != 0 || ld32(ld32(data2_p) + 8) != 0 || ld32(ld32(data2_p) + 12) != 0) {
            shift = 0xffffffff;
        }
        // XXX: とりあえずレジスタ内容が消えるくらい大きなシフト量にしておく
        // 無理やり算術シフト（怪しい）
        if (Integer.compareUnsigned(16, shift) <= 0) {
            signval = 0xffff;
        } else {
            int rshift = 16 - shift;
            signval = 0xffff >> rshift << rshift & 0xffff;
        }
        for (i = 0; i < 8; i++) {
            if (lds16(ld32(data1_p) + i * 2) < 0) {
                st16(ld32(data1_p) + i * 2, (ldu16(ld32(data1_p) + i * 2) >> shift | signval) & 0xffff);
            } else {
                st16(ld32(data1_p) + i * 2, (Integer.compareUnsigned(shift, 16) >= 0 ? 0 : ldu16(ld32(data1_p) + i * 2) >> (shift & 0xffff)) & 0xffff);
            }
        }
        leave(fp + 32);
    }

    public static void SSE2_PSRAD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int shift = 0;
        int signval = 0;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        shift = ld32(ld32(data2_p));
        if (ld32(ld32(data2_p) + 4) != 0 || ld32(ld32(data2_p) + 8) != 0 || ld32(ld32(data2_p) + 12) != 0) {
            shift = 0xffffffff;
        }
        // XXX: とりあえずレジスタ内容が消えるくらい大きなシフト量にしておく
        // 無理やり算術シフト（怪しい）
        if (Integer.compareUnsigned(32, shift) <= 0) {
            signval = 0xffffffff;
        } else {
            int rshift = 32 - shift;
            signval = 0xffffffff >>> rshift << rshift;
        }
        for (i = 0; i < 2; i++) {
            if (ld32(ld32(data1_p) + i * 4) < 0) {
                st32(ld32(data1_p) + i * 4, ld32(ld32(data1_p) + i * 4) >>> shift | signval);
            } else {
                st32(ld32(data1_p) + i * 4, Integer.compareUnsigned(shift, 32) >= 0 ? 0 : ld32(ld32(data1_p) + i * 4) >>> shift);
            }
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_PSRAQ(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSRABimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSRAWimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSRADimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSRAQimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSRLDQ(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSRLB(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PSRLW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int shift = 0;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        shift = ld32(ld32(data2_p));
        if (ld32(ld32(data2_p) + 4) != 0 || ld32(ld32(data2_p) + 8) != 0 || ld32(ld32(data2_p) + 12) != 0) {
            shift = 0xffffffff;
        }
        // XXX: とりあえずレジスタ内容が消えるくらい大きなシフト量にしておく
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, (Integer.compareUnsigned(shift, 16) >= 0 ? 0 : ldu16(ld32(data1_p) + i * 2) >> (shift & 0xffff)) & 0xffff);
        }
        leave(fp + 32);
    }

    public static void SSE2_PSRLD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int shift = 0;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        shift = ld32(ld32(data2_p));
        if (ld32(ld32(data2_p) + 4) != 0 || ld32(ld32(data2_p) + 8) != 0 || ld32(ld32(data2_p) + 12) != 0) {
            shift = 0xffffffff;
        }
        // XXX: とりあえずレジスタ内容が消えるくらい大きなシフト量にしておく
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, Integer.compareUnsigned(shift, 32) >= 0 ? 0 : ld32(ld32(data1_p) + i * 4) >>> shift);
        }
        leave(fp + 32);
    }

    public static void SSE2_PSRLQ() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int shift = 0;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        shift = ld32(ld32(data2_p));
        if (ld32(ld32(data2_p) + 4) != 0 || ld32(ld32(data2_p) + 8) != 0 || ld32(ld32(data2_p) + 12) != 0) {
            shift = 0xffffffff;
        }
        // XXX: とりあえずレジスタ内容が消えるくらい大きなシフト量にしておく
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8, Integer.compareUnsigned(shift, 64) >= 0 ? 0L : ld64(ld32(data1_p) + i * 8) >>> (shift & 0xffffffffL));
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_PSRLBimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSRLWimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSRLDimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSRLQimm(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PSxxWimm() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        int signval = 0;
        int i = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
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
            for (i = 0; i < 8; i++) {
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
            for (i = 0; i < 8; i++) {
                if (lds16(dstreg + i * 2) < 0) {
                    st16(dstreg + i * 2, (ldu16(dstreg + i * 2) >> shift | signval) & 0xffff);
                } else {
                    st16(dstreg + i * 2, (Integer.compareUnsigned(shift, 16) >= 0 ? 0 : ldu16(dstreg + i * 2) >> (shift & 0xffff)) & 0xffff);
                }
            }
            break;
        case 6:
            for (i = 0; i < 8; i++) {
                st16(dstreg + i * 2, (Integer.compareUnsigned(shift, 16) >= 0 ? 0 : ldu16(dstreg + i * 2) << (shift & 0xffff)) & 0xffff);
            }
            break;
        default:
            break;
        }
    }

    public static void SSE2_PSxxDimm() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        int signval = 0;
        int i = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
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
            for (i = 0; i < 4; i++) {
                if (ld32(dstreg + i * 4) < 0) {
                    st32(dstreg + i * 4, ld32(dstreg + i * 4) >>> shift | signval);
                } else {
                    st32(dstreg + i * 4, Integer.compareUnsigned(shift, 32) >= 0 ? 0 : ld32(dstreg + i * 4) >>> (shift & 0xffff));
                }
            }
            break;
        case 6:
            for (i = 0; i < 4; i++) {
                st32(dstreg + i * 4, Integer.compareUnsigned(shift, 32) >= 0 ? 0 : ld32(dstreg + i * 4) << shift);
            }
            break;
        default:
            break;
        }
    }

    public static void SSE2_PSxxQimm() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int shift = 0;
        int dstreg = 0;
        int i = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
        dstreg = Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.xmm_reg + sub * XMM_REG.SIZEOF;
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
                st64(dstreg + i * 8, Integer.compareUnsigned(shift, 64) >= 0 ? 0L : ld64(dstreg + i * 8) >>> (shift & 0xffffffffL));
            }
            break;
        case 3:
            shift *= 8;
            // シフト量はバイト数で指定
            if (shift == 0) {
            } else if (Integer.compareUnsigned(shift, 128) >= 0) {
                // シフトが128以上の時
                st64(dstreg, st64(dstreg + 8, 0L));
            } else if (Integer.compareUnsigned(shift, 64) >= 0) {
                // シフトが64以上の時
                st64(dstreg, ld64(dstreg + 8) >>> shift - 64);
                st64(dstreg + 8, 0L);
            } else {
                // シフトが64より小さい時
                st64(dstreg, ld64(dstreg) >>> shift | ld64(dstreg + 8) << 64 - shift);
                // 下位QWORD右シフト＆上から降りてきたビットをOR
                st64(dstreg + 8, ld64(dstreg + 8) >>> shift);
            }
            break;
        case 4:
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
            break;
        case 6:
            for (i = 0; i < 2; i++) {
                st64(dstreg + i * 8, Integer.compareUnsigned(shift, 64) >= 0 ? 0L : ld64(dstreg + i * 8) << (shift & 0xffffffffL));
            }
            break;
        case 7:
            shift *= 8;
            // シフト量はバイト数で指定
            if (shift == 0) {
            } else if (Integer.compareUnsigned(shift, 128) >= 0) {
                // シフトが128以上の時
                st64(dstreg, st64(dstreg + 8, 0L));
            } else if (Integer.compareUnsigned(shift, 64) >= 0) {
                // シフトが64以上の時
                st64(dstreg + 8, ld64(dstreg) << shift - 64);
                st64(dstreg, 0L);
            } else {
                // シフトが64より小さい時
                st64(dstreg + 8, ld64(dstreg + 8) << shift | ld64(dstreg) >>> 64 - shift);
                // 上位QWORD左シフト＆下から上がってきたビットをOR
                st64(dstreg, ld64(dstreg) << shift);
            }
            break;
        default:
            break;
        }
    }

    public static void SSE2_PSUBQmm() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE2_check_NM_EXCEPTION();
        SSE2_setTag();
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
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll) - ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + sub * FP_REG.SIZEOF + FP_REG.ll));
        } else {
            int madr = 0;
            madr = Resolve_h.calc_ea_dst(op);
            st64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll, ld64(Ia32.i386core + I386CORE.s + I386STAT.fpu_stat + FPU_STAT_S.reg + idx * FP_REG.SIZEOF + FP_REG.ll) - Cpu_mem.cpu_vmemoryread_q(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr));
        }
    }

    public static void SSE2_PSUBQxmm() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st64(ld32(data1_p) + i * 8, ld64(ld32(data1_p) + i * 8) - ld64(ld32(data2_p) + i * 8));
        }
        leave(fp + 32);
    }

    public static void SSE2_PSUBB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, ldu8(ld32(data1_p) + i) - ldu8(ld32(data2_p) + i) & 0xff);
        }
        leave(fp + 32);
    }

    public static void SSE2_PSUBW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, ldu16(ld32(data1_p) + i * 2) - ldu16(ld32(data2_p) + i * 2) & 0xffff);
        }
        leave(fp + 32);
    }

    public static void SSE2_PSUBD() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(ld32(data1_p) + i * 4) - ld32(ld32(data2_p) + i * 4));
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_PSUBQ(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PSUBSB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            int cbuf = lds8(ld32(data1_p) + i) - lds8(ld32(data2_p) + i);
            if (cbuf > 127) {
                st8(ld32(data1_p) + i, 127);
            } else if (cbuf < -128) {
                st8(ld32(data1_p) + i, -128);
            } else {
                st8(ld32(data1_p) + i, (byte) cbuf);
            }
        }
        leave(fp + 32);
    }

    public static void SSE2_PSUBSW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            int cbuf = lds16(ld32(data1_p) + i * 2) - lds16(ld32(data2_p) + i * 2);
            if (cbuf > 32767) {
                st16(ld32(data1_p) + i * 2, 32767);
            } else if (cbuf < -32768) {
                st16(ld32(data1_p) + i * 2, -32768);
            } else {
                st16(ld32(data1_p) + i * 2, (short) cbuf);
            }
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_PSUBSD(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSUBSQ(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PSUBUSB() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
            int cbuf = ldu8(ld32(data1_p) + i) - ldu8(ld32(data2_p) + i);
            if (cbuf > 255) {
                st8(ld32(data1_p) + i, 255);
            } else if (cbuf < 0) {
                st8(ld32(data1_p) + i, 0);
            } else {
                st8(ld32(data1_p) + i, cbuf & 0xff);
            }
        }
        leave(fp + 32);
    }

    public static void SSE2_PSUBUSW() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            int cbuf = ldu16(ld32(data1_p) + i * 2) - ldu16(ld32(data2_p) + i * 2);
            if (cbuf > 65535) {
                st16(ld32(data1_p) + i * 2, 65535);
            } else if (cbuf < 0) {
                st16(ld32(data1_p) + i * 2, 0);
            } else {
                st16(ld32(data1_p) + i * 2, cbuf & 0xffff);
            }
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_PSUBUSD(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     * void SSE2_PSUBUSQ(void)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_PUNPCKHBW() {
        final int fp = enter(48);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int dstregbuf = fp + 24;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st8(dstregbuf + i * 2, ldu8(ld32(data1_p) + (i + 8)));
            st8(dstregbuf + (i * 2 + 1), ldu8(ld32(data2_p) + (i + 8)));
        }
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, ldu8(dstregbuf + i));
        }
        leave(fp + 48);
    }

    public static void SSE2_PUNPCKHWD() {
        final int fp = enter(48);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int dstregbuf = fp + 24;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st16(dstregbuf + i * 2 * 2, ldu16(ld32(data1_p) + (i + 4) * 2));
            st16(dstregbuf + (i * 2 + 1) * 2, ldu16(ld32(data2_p) + (i + 4) * 2));
        }
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, ldu16(dstregbuf + i * 2));
        }
        leave(fp + 48);
    }

    public static void SSE2_PUNPCKHDQ() {
        final int fp = enter(48);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int dstregbuf = fp + 24;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st32(dstregbuf + i * 2 * 4, ld32(ld32(data1_p) + (i + 2) * 4));
            st32(dstregbuf + (i * 2 + 1) * 4, ld32(ld32(data2_p) + (i + 2) * 4));
        }
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(dstregbuf + i * 4));
        }
        leave(fp + 48);
    }

    public static void SSE2_PUNPCKHQDQ() {
        final int fp = enter(48);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int dstregbuf = fp + 24;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        st64(dstregbuf, ld64(ld32(data1_p) + 8));
        st64(dstregbuf + 8, ld64(ld32(data2_p) + 8));
        st64(ld32(data1_p), ld64(dstregbuf));
        st64(ld32(data1_p) + 8, ld64(dstregbuf + 8));
        leave(fp + 48);
    }

    public static void SSE2_PUNPCKLBW() {
        final int fp = enter(48);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int dstregbuf = fp + 24;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 8; i++) {
            st8(dstregbuf + i * 2, ldu8(ld32(data1_p) + i));
            st8(dstregbuf + (i * 2 + 1), ldu8(ld32(data2_p) + i));
        }
        for (i = 0; i < 16; i++) {
            st8(ld32(data1_p) + i, ldu8(dstregbuf + i));
        }
        leave(fp + 48);
    }

    public static void SSE2_PUNPCKLWD() {
        final int fp = enter(48);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int dstregbuf = fp + 24;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 4; i++) {
            st16(dstregbuf + i * 2 * 2, ldu16(ld32(data1_p) + i * 2));
            st16(dstregbuf + (i * 2 + 1) * 2, ldu16(ld32(data2_p) + i * 2));
        }
        for (i = 0; i < 8; i++) {
            st16(ld32(data1_p) + i * 2, ldu16(dstregbuf + i * 2));
        }
        leave(fp + 48);
    }

    public static void SSE2_PUNPCKLDQ() {
        final int fp = enter(48);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int dstregbuf = fp + 24;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            st32(dstregbuf + i * 2 * 4, ld32(ld32(data1_p) + i * 4));
            st32(dstregbuf + (i * 2 + 1) * 4, ld32(ld32(data2_p) + i * 4));
        }
        for (i = 0; i < 4; i++) {
            st32(ld32(data1_p) + i * 4, ld32(dstregbuf + i * 4));
        }
        leave(fp + 48);
    }

    public static void SSE2_PUNPCKLQDQ() {
        final int fp = enter(48);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        final int dstregbuf = fp + 24;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        st64(dstregbuf, ld64(ld32(data1_p)));
        st64(dstregbuf + 8, ld64(ld32(data2_p)));
        st64(ld32(data1_p), ld64(dstregbuf));
        st64(ld32(data1_p) + 8, ld64(dstregbuf + 8));
        leave(fp + 48);
    }

    public static void SSE2_PXOR() {
        Sse.SSE_XORPS();
    }

    public static void SSE2_MASKMOVDQU() {
        final int fp = enter(32);
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        int i = 0;
        SSE_PART_GETDATA1DATA2_PD_UINT64(data1_p, data2_p, data2buf);
        for (i = 0; i < 16; i++) {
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
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 16 & 0xffff);
        } else {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d) - 16);
        }
        leave(fp + 32);
    }

    /**
     * void SSE2_CLFLUSH(UINT32 op)
     * {
     * EXCEPTION(UD_EXCEPTION, 0);
     * }
     */
    public static void SSE2_MOVNTPD() {
        Sse.SSE_MOVNTPS();
    }

    public static void SSE2_MOVNTDQ() {
        Sse.SSE_MOVNTPS();
    }

    public static void SSE2_MOVNTI() {
        int op = 0;
        int idx = 0;
        int sub = 0;
        int data1 = 0;
        // SSE2なしならUD(無効オペコード例外)を発生させる
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 26) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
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
        // これ合ってる？
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        } else {
            int maddr = 0;
            maddr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), maddr, ld32(data1));
        }
    }

    public static void SSE2_PAUSE() {
        // Nothing to do
    }
}

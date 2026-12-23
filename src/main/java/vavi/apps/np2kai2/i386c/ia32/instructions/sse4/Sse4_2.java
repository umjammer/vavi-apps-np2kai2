// ported from np2kai: i386c/ia32/instructions/sse4/sse4_2.c

package vavi.apps.np2kai2.i386c.ia32.instructions.sse4;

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
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.XMM_REG;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sse4_2.c
 */
@SuppressWarnings("unused")
public final class Sse4_2 {

    private Sse4_2() {}

    public static final int fp_SSE4_2_CRC32_Gy_Eb = fn((Fn.V_) Sse4_2::SSE4_2_CRC32_Gy_Eb);
    public static final int fp_SSE4_2_CRC32_Gy_Eb_16 = fn((Fn.V_) Sse4_2::SSE4_2_CRC32_Gy_Eb_16);
    public static final int fp_SSE4_2_CRC32_Gy_Ev = fn((Fn.V_) Sse4_2::SSE4_2_CRC32_Gy_Ev);
    public static final int fp_SSE4_2_CRC32_Gy_Ev_16 = fn((Fn.V_) Sse4_2::SSE4_2_CRC32_Gy_Ev_16);
    public static final int fp_SSE4_2_PCMPESTRI = fn((Fn.V_) Sse4_2::SSE4_2_PCMPESTRI);
    public static final int fp_SSE4_2_PCMPESTRM = fn((Fn.V_) Sse4_2::SSE4_2_PCMPESTRM);
    public static final int fp_SSE4_2_PCMPGTQ = fn((Fn.V_) Sse4_2::SSE4_2_PCMPGTQ);
    public static final int fp_SSE4_2_PCMPISTRI = fn((Fn.V_) Sse4_2::SSE4_2_PCMPISTRI);
    public static final int fp_SSE4_2_PCMPISTRM = fn((Fn.V_) Sse4_2::SSE4_2_PCMPISTRM);
    public static final int fp_SSE4_2_POPCNT_16 = fn((Fn.V_) Sse4_2::SSE4_2_POPCNT_16);
    public static final int fp_SSE4_2_POPCNT_32 = fn((Fn.V_) Sse4_2::SSE4_2_POPCNT_32);

    public static void SSE4_2_check_NM_EXCEPTION() {
        // SSE4.2 Ȃ  Ȃ UD(     I y R [ h  O) 𔭐
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 20) == 0) {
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

    public static void SSE4_2_setTag() {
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
     * SSE4.2 interface
     * R [ h       Ȃ ̂ł ⋭   ɋ  ʉ
     * xmm/m128 -> xmm
     */
    public static void SSE_PART_GETDATA1DATA2_PD(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE4_2_check_NM_EXCEPTION();
        SSE4_2_setTag();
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

    public static void MMX_PART_GETDATA1DATA2_PD(int data1, int data2, int data2buf) {
        int op = 0;
        int idx = 0;
        int sub = 0;
        SSE4_2_check_NM_EXCEPTION();
        SSE4_2_setTag();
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

    /**
     * Referenced code at box86/64 for string simd implementation, thanks ptitSeb!
     */
    public static int overrideIfDataInvalid(int data1, int data2, int data2buf, int cmpmode, int lmem, int lreg, int iii0, int iii1) {
        int valid1 = iii1 < lreg ? 1 : 0;
        int valid2 = iii0 < lmem ? 1 : 0;
        if (valid1 == 0 && valid2 == 0) {
            switch (cmpmode >> 2 & 3) {
            case 0:
            case 1:
                return 0;
            case 2:
            case 3:
                return 1;
            }
        }
        if (valid1 == 0 && valid2 != 0) {
            switch (cmpmode >> 2 & 3) {
            case 0:
            case 1:
            case 2:
                return 0;
            case 3:
                return 1;
            }
        }
        if (valid1 != 0 && valid2 == 0) {
            if ((cmpmode >> 2 & 3) == 1) {
                switch (cmpmode >> 2 & 3) {
                case 0:
                    return (iii1 & 1) != 0 ? (ldu8(data2 + iii1 * 1 * 4) >= ldu8(data1 + iii0 * 1 * 4) ? 1 : 0) : ldu8(data2 + iii1 * 1 * 4) <= ldu8(data1 + iii0 * 1 * 4) ? 1 : 0;
                case 1:
                    return (iii1 & 1) != 0 ? (ldu16(data2 + iii1 * 2 * 4) >= ldu16(data1 + iii0 * 2 * 4) ? 1 : 0) : ldu16(data2 + iii1 * 2 * 4) <= ldu16(data1 + iii0 * 2 * 4) ? 1 : 0;
                case 2:
                    return (iii1 & 1) != 0 ? (lds8(data2 + iii1 * 1 * 4) >= lds8(data1 + iii0 * 1 * 4) ? 1 : 0) : lds8(data2 + iii1 * 1 * 4) <= lds8(data1 + iii0 * 1 * 4) ? 1 : 0;
                case 3:
                    return (iii1 & 1) != 0 ? (lds16(data2 + iii1 * 2 * 4) >= lds16(data1 + iii0 * 2 * 4) ? 1 : 0) : lds16(data2 + iii1 * 2 * 4) <= lds16(data1 + iii0 * 2 * 4) ? 1 : 0;
                }
            } else {
                switch (cmpmode & 1) {
                case 0:
                    return ldu8(data2 + iii1 * 1 * 4) == ldu8(data1 + iii0 * 1 * 4) ? 1 : 0;
                case 1:
                    return ldu16(data2 + iii1 * 2 * 4) >= ldu16(data1 + iii0 * 2 * 4) ? 1 : 0;
                }
            }
        }
        return 0;
    }

    public static int sse42_compare_string_explicit_len(int data1, int data2, int data2buf, int cmpmode, int lmem, int lreg) {
        int IntRes1 = 0;
        int IntRes2 = 0;
        int n_packed = (cmpmode & 1) != 0 ? 8 : 16;
        int iii0 = 0;
        int iii1 = 0;
        if (lreg < 0) {
            lreg = -lreg;
        }
        if (lmem < 0) {
            lmem = -lmem;
        }
        if (lreg > n_packed) {
            lreg = n_packed;
        }
        if (lmem > n_packed) {
            lmem = n_packed;
        }
        switch (cmpmode >> 2 & 3) {
        case 0:
            for (iii0 = 0; iii0 < n_packed; iii0++) {
                for (iii1 = 0; iii1 < n_packed; iii1++) {
                    IntRes1 |= overrideIfDataInvalid(data1, data2, data2buf, cmpmode, lmem, lreg, iii0, iii1) << iii0;
                }
            }
            break;
        case 1:
            for (iii0 = 0; iii0 < n_packed; iii0++) {
                for (iii1 = 0; iii1 < n_packed; iii1++) {
                    IntRes1 |= (overrideIfDataInvalid(data1, data2, data2buf, cmpmode, lmem, lreg, iii0, iii1) & overrideIfDataInvalid(data1, data2, data2buf, cmpmode, lmem, lreg, iii0, iii1 + 1)) << iii0;
                }
            }
            break;
        case 2:
            for (iii0 = 0; iii0 < n_packed; iii0++) {
                IntRes1 |= overrideIfDataInvalid(data1, data2, data2buf, cmpmode, lmem, lreg, iii0, iii0) << iii0;
            }
            break;
        case 3:
            IntRes1 = (1 << n_packed) - 1;
            for (iii0 = 0; iii0 < n_packed; iii0++) {
                for (iii1 = 0; iii1 < n_packed; iii1++) {
                    int iii2 = iii0 + iii1;
                    IntRes1 &= (1 << n_packed) - 1 ^ 1 << iii0 | overrideIfDataInvalid(data1, data2, data2buf, cmpmode, lmem, lreg, iii2, iii1) << iii0;
                }
            }
            break;
        }
        IntRes2 = IntRes1;
        switch (cmpmode >> 4 & 3) {
        case 1:
            IntRes2 ^= (1 << n_packed) - 1;
            break;
        case 3:
            IntRes2 ^= (1 << lmem) - 1;
            break;
        }
        if (IntRes2 != 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 0);
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 0));
        }
        if (lmem < n_packed) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 6);
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
        }
        if (lreg < n_packed) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 7);
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 7));
        }
        if ((IntRes2 & 1) != 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 11);
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 11));
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 4));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 2));
        return IntRes2;
    }

    public static int sse42_compare_string_inplicit_len(int data1, int data2, int data2buf, int cmpmode) {
        int lmem = 0;
        int lreg = 0;
        if ((cmpmode & 1) != 0) {
            while (lmem < 8 && ldu16(data1 + lmem * 2 * 4) != 0) {
                lmem++;
            }
            while (lreg < 8 && ldu16(data2 + lreg * 2 * 4) != 0) {
                lreg++;
            }
        } else {
            while (lmem < 16 && ldu8(data1 + lmem * 1 * 4) != 0) {
                lmem++;
            }
            while (lreg < 16 && ldu8(data2 + lreg * 1 * 4) != 0) {
                lreg++;
            }
        }
        return sse42_compare_string_explicit_len(data1, data2, data2buf, cmpmode, lmem, lreg);
    }

    public static void SSE4_2_PCMPGTQ() {
        final int fp = enter(32);
        int i = 0;
        final int data2buf = fp + 0;
        final int data1_p = fp + 16;
        final int data2_p = fp + 20;
        SSE_PART_GETDATA1DATA2_PD(data1_p, data2_p, data2buf);
        for (i = 0; i < 2; i++) {
            if (ld64(ld32(data1_p) + i * 8) > ld64(ld32(data2_p) + i * 8)) {
                st64(ld32(data1_p) + i * 8, 0xFFFFFFFFFFFFFFFFL);
            } else {
                st64(ld32(data1_p) + i * 8, 0L);
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_2_PCMPESTRM() {
        final int fp = enter(32);
        int i = 0;
        int tmp = 0;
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
        tmp = sse42_compare_string_explicit_len(data1_p, data2_p, data2buf, op, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
        if ((op & 64) != 0) {
            switch (op & 1) {
            case 0:
                for (i = 0; i < 16; i++) {
                    st8(ld32(data1_p) + i * 1, (tmp >>> i & 1) != 0 ? 0xff : 0x00);
                }
                break;
            case 1:
                for (i = 0; i < 8; i++) {
                    st16(ld32(data1_p) + i * 2, (tmp >>> i & 1) != 0 ? 0xffff : 0x0000);
                }
                break;
            }
        } else {
            for (i = 0; i < 16; i++) {
                st8(ld32(data1_p) + i, 0);
            }
            st16(ld32(data1_p) + i * 2, tmp & 0xffff);
        }
        leave(fp + 32);
    }

    public static void SSE4_2_PCMPESTRI() {
        final int fp = enter(32);
        int i = 0;
        int tmp = 0;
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
        tmp = sse42_compare_string_explicit_len(data1_p, data2_p, data2buf, op, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d));
        if (tmp == 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, (op & 1) != 0 ? 8 : 16);
        } else if ((op & 64) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, 31);
            for (i = 0; i < 32; i++) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - ((tmp >>> i & 1) != 0 ? 0 : 1));
            }
        } else {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, 0);
            for (i = 0; i < 32; i++) {
                if ((tmp >>> i & 1) != 0) {
                    break;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) + 1);
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_2_PCMPISTRM() {
        final int fp = enter(32);
        int i = 0;
        int tmp = 0;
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
        tmp = sse42_compare_string_inplicit_len(data1_p, data2_p, data2buf, op);
        if ((op & 64) != 0) {
            switch (op & 1) {
            case 0:
                for (i = 0; i < 16; i++) {
                    st8(ld32(data1_p) + i * 1, (tmp >>> i & 1) != 0 ? 0xff : 0x00);
                }
                break;
            case 1:
                for (i = 0; i < 8; i++) {
                    st16(ld32(data1_p) + i * 2, (tmp >>> i & 1) != 0 ? 0xffff : 0x0000);
                }
                break;
            }
        } else {
            for (i = 0; i < 16; i++) {
                st8(ld32(data1_p) + i, 0);
            }
            st16(ld32(data1_p) + i * 2, tmp & 0xffff);
        }
        leave(fp + 32);
    }

    public static void SSE4_2_PCMPISTRI() {
        final int fp = enter(32);
        int i = 0;
        int tmp = 0;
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
        tmp = sse42_compare_string_inplicit_len(data1_p, data2_p, data2buf, op);
        if (tmp == 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, (op & 1) != 0 ? 8 : 16);
        } else if ((op & 64) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, 31);
            for (i = 0; i < 32; i++) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - ((tmp >>> i & 1) != 0 ? 0 : 1));
            }
        } else {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, 0);
            for (i = 0; i < 32; i++) {
                if ((tmp >>> i & 1) != 0) {
                    break;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) + 1);
            }
        }
        leave(fp + 32);
    }

    public static void SSE4_2_CRC32_Gy_Eb() {
        int i = 0;
        int op = 0;
        int out = 0;
        int dst = 0;
        int madr = 0;
        int tmp = 0;
        int src = 0;
        tmp = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 21);
            }
            src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 24);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        out = ld32(Ia32.reg32_b53 + op * 4);
        tmp = ld32(out);
        tmp ^= src;
        for (i = 0; i < 8; i++) {
            if ((tmp & 1) != 0) {
                tmp = tmp >>> 1 ^ 0x82f63b78;
            } else {
                tmp = tmp >>> 1;
            }
        }
        st32(out, tmp);
    }

    public static void SSE4_2_CRC32_Gy_Eb_16() {
        int i = 0;
        int op = 0;
        int out = 0;
        int dst = 0;
        int madr = 0;
        int tmp = 0;
        int src = 0;
        tmp = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 21);
            }
            src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 24);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        out = ld32(Ia32.reg16_b53 + op * 4);
        tmp = ld32(out);
        tmp ^= src;
        for (i = 0; i < 8; i++) {
            if ((tmp & 1) != 0) {
                tmp = tmp >>> 1 ^ 0x82f63b78;
            } else {
                tmp = tmp >>> 1;
            }
        }
        st32(out, tmp);
    }

    public static void SSE4_2_CRC32_Gy_Ev() {
        int i = 0;
        int j = 0;
        int op = 0;
        int out = 0;
        int dst = 0;
        int madr = 0;
        int tmp = 0;
        int src = 0;
        tmp = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 21);
            }
            src = ld32(ld32(Ia32.reg32_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 24);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        out = ld32(Ia32.reg32_b53 + op * 4);
        tmp = ld32(out);
        for (j = 0; j < 4; j++) {
            tmp ^= src >>> j * 8 & 0xFF;
            for (i = 0; i < 8; i++) {
                if ((tmp & 1) != 0) {
                    tmp = tmp >>> 1 ^ 0x82f63b78;
                } else {
                    tmp = tmp >>> 1;
                }
            }
        }
        st32(out, tmp);
    }

    public static void SSE4_2_CRC32_Gy_Ev_16() {
        int i = 0;
        int j = 0;
        int op = 0;
        int out = 0;
        int dst = 0;
        int madr = 0;
        int tmp = 0;
        int src = 0;
        tmp = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 21);
            }
            src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 24);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        out = ld32(Ia32.reg16_b53 + op * 4);
        tmp = ld32(out);
        for (j = 0; j < 2; j++) {
            tmp ^= src >>> j * 8 & 0xFF;
            for (i = 0; i < 8; i++) {
                if ((tmp & 1) != 0) {
                    tmp = tmp >>> 1 ^ 0x82f63b78;
                } else {
                    tmp = tmp >>> 1;
                }
            }
        }
        st32(out, tmp);
    }

    public static void SSE4_2_POPCNT_16() {
        int i = 0;
        int op = 0;
        int out = 0;
        int dst = 0;
        int madr = 0;
        int tmp = 0;
        int src = 0;
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 23) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
            return;
        }
        tmp = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 21);
            }
            src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 24);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        for (i = 0; i < 16; i++) {
            tmp += src >>> i & 1;
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        out = ld32(Ia32.reg16_b53 + op * 4);
        st16(out, tmp & 0xffff);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 0));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 7));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 11));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 4));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 2));
        if (tmp == 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 6);
        }
    }

    public static void SSE4_2_POPCNT_32() {
        int i = 0;
        int op = 0;
        int out = 0;
        int dst = 0;
        int madr = 0;
        int tmp = 0;
        int src = 0;
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 23) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
            return;
        }
        tmp = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 21);
            }
            src = ld32(ld32(Ia32.reg32_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 24);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        for (i = 0; i < 32; i++) {
            tmp += src >>> i & 1;
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        out = ld32(Ia32.reg32_b53 + op * 4);
        st32(out, tmp);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 0));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 7));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 11));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 4));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 2));
        if (tmp == 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 6);
        }
    }
}

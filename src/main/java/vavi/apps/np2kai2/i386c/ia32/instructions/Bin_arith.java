// ported from np2kai: i386c/ia32/instructions/bin_arith.c

package vavi.apps.np2kai2.i386c.ia32.instructions;

import vavi.apps.np2kai2.i386c.Cpucore;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386CPUID;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bin_arith.c
 */
@SuppressWarnings("unused")
public final class Bin_arith {

    private Bin_arith() {}

    public static final int fp_ADC1 = fn((Fn.I_II) Bin_arith::ADC1);
    public static final int fp_ADC2 = fn((Fn.I_II) Bin_arith::ADC2);
    public static final int fp_ADC4 = fn((Fn.I_II) Bin_arith::ADC4);
    public static final int fp_ADC_ALIb = fn((Fn.V_) Bin_arith::ADC_ALIb);
    public static final int fp_ADC_AXIw = fn((Fn.V_) Bin_arith::ADC_AXIw);
    public static final int fp_ADC_EAXId = fn((Fn.V_) Bin_arith::ADC_EAXId);
    public static final int fp_ADC_EbGb = fn((Fn.V_) Bin_arith::ADC_EbGb);
    public static final int fp_ADC_EbIb = fn((Fn.V_II) Bin_arith::ADC_EbIb);
    public static final int fp_ADC_EbIb_ext = fn((Fn.V_II) Bin_arith::ADC_EbIb_ext);
    public static final int fp_ADC_EdGd = fn((Fn.V_) Bin_arith::ADC_EdGd);
    public static final int fp_ADC_EdIx = fn((Fn.V_II) Bin_arith::ADC_EdIx);
    public static final int fp_ADC_EdIx_ext = fn((Fn.V_II) Bin_arith::ADC_EdIx_ext);
    public static final int fp_ADC_EwGw = fn((Fn.V_) Bin_arith::ADC_EwGw);
    public static final int fp_ADC_EwIx = fn((Fn.V_II) Bin_arith::ADC_EwIx);
    public static final int fp_ADC_EwIx_ext = fn((Fn.V_II) Bin_arith::ADC_EwIx_ext);
    public static final int fp_ADC_GbEb = fn((Fn.V_) Bin_arith::ADC_GbEb);
    public static final int fp_ADC_GdEd = fn((Fn.V_) Bin_arith::ADC_GdEd);
    public static final int fp_ADC_GwEw = fn((Fn.V_) Bin_arith::ADC_GwEw);
    public static final int fp_ADD1 = fn((Fn.I_II) Bin_arith::ADD1);
    public static final int fp_ADD2 = fn((Fn.I_II) Bin_arith::ADD2);
    public static final int fp_ADD4 = fn((Fn.I_II) Bin_arith::ADD4);
    public static final int fp_ADD_ALIb = fn((Fn.V_) Bin_arith::ADD_ALIb);
    public static final int fp_ADD_AXIw = fn((Fn.V_) Bin_arith::ADD_AXIw);
    public static final int fp_ADD_EAXId = fn((Fn.V_) Bin_arith::ADD_EAXId);
    public static final int fp_ADD_EbGb = fn((Fn.V_) Bin_arith::ADD_EbGb);
    public static final int fp_ADD_EbIb = fn((Fn.V_II) Bin_arith::ADD_EbIb);
    public static final int fp_ADD_EbIb_ext = fn((Fn.V_II) Bin_arith::ADD_EbIb_ext);
    public static final int fp_ADD_EdGd = fn((Fn.V_) Bin_arith::ADD_EdGd);
    public static final int fp_ADD_EdIx = fn((Fn.V_II) Bin_arith::ADD_EdIx);
    public static final int fp_ADD_EdIx_ext = fn((Fn.V_II) Bin_arith::ADD_EdIx_ext);
    public static final int fp_ADD_EwGw = fn((Fn.V_) Bin_arith::ADD_EwGw);
    public static final int fp_ADD_EwIx = fn((Fn.V_II) Bin_arith::ADD_EwIx);
    public static final int fp_ADD_EwIx_ext = fn((Fn.V_II) Bin_arith::ADD_EwIx_ext);
    public static final int fp_ADD_GbEb = fn((Fn.V_) Bin_arith::ADD_GbEb);
    public static final int fp_ADD_GdEd = fn((Fn.V_) Bin_arith::ADD_GdEd);
    public static final int fp_ADD_GwEw = fn((Fn.V_) Bin_arith::ADD_GwEw);
    public static final int fp_CMP_ALIb = fn((Fn.V_) Bin_arith::CMP_ALIb);
    public static final int fp_CMP_AXIw = fn((Fn.V_) Bin_arith::CMP_AXIw);
    public static final int fp_CMP_EAXId = fn((Fn.V_) Bin_arith::CMP_EAXId);
    public static final int fp_CMP_EbGb = fn((Fn.V_) Bin_arith::CMP_EbGb);
    public static final int fp_CMP_EbIb = fn((Fn.V_II) Bin_arith::CMP_EbIb);
    public static final int fp_CMP_EbIb_ext = fn((Fn.V_II) Bin_arith::CMP_EbIb_ext);
    public static final int fp_CMP_EdGd = fn((Fn.V_) Bin_arith::CMP_EdGd);
    public static final int fp_CMP_EdIx = fn((Fn.V_II) Bin_arith::CMP_EdIx);
    public static final int fp_CMP_EdIx_ext = fn((Fn.V_II) Bin_arith::CMP_EdIx_ext);
    public static final int fp_CMP_EwGw = fn((Fn.V_) Bin_arith::CMP_EwGw);
    public static final int fp_CMP_EwIx = fn((Fn.V_II) Bin_arith::CMP_EwIx);
    public static final int fp_CMP_EwIx_ext = fn((Fn.V_II) Bin_arith::CMP_EwIx_ext);
    public static final int fp_CMP_GbEb = fn((Fn.V_) Bin_arith::CMP_GbEb);
    public static final int fp_CMP_GdEd = fn((Fn.V_) Bin_arith::CMP_GdEd);
    public static final int fp_CMP_GwEw = fn((Fn.V_) Bin_arith::CMP_GwEw);
    public static final int fp_DEC1 = fn((Fn.I_II) Bin_arith::DEC1);
    public static final int fp_DEC2 = fn((Fn.I_II) Bin_arith::DEC2);
    public static final int fp_DEC4 = fn((Fn.I_II) Bin_arith::DEC4);
    public static final int fp_DEC_AX = fn((Fn.V_) Bin_arith::DEC_AX);
    public static final int fp_DEC_BP = fn((Fn.V_) Bin_arith::DEC_BP);
    public static final int fp_DEC_BX = fn((Fn.V_) Bin_arith::DEC_BX);
    public static final int fp_DEC_CX = fn((Fn.V_) Bin_arith::DEC_CX);
    public static final int fp_DEC_DI = fn((Fn.V_) Bin_arith::DEC_DI);
    public static final int fp_DEC_DX = fn((Fn.V_) Bin_arith::DEC_DX);
    public static final int fp_DEC_EAX = fn((Fn.V_) Bin_arith::DEC_EAX);
    public static final int fp_DEC_EBP = fn((Fn.V_) Bin_arith::DEC_EBP);
    public static final int fp_DEC_EBX = fn((Fn.V_) Bin_arith::DEC_EBX);
    public static final int fp_DEC_ECX = fn((Fn.V_) Bin_arith::DEC_ECX);
    public static final int fp_DEC_EDI = fn((Fn.V_) Bin_arith::DEC_EDI);
    public static final int fp_DEC_EDX = fn((Fn.V_) Bin_arith::DEC_EDX);
    public static final int fp_DEC_ESI = fn((Fn.V_) Bin_arith::DEC_ESI);
    public static final int fp_DEC_ESP = fn((Fn.V_) Bin_arith::DEC_ESP);
    public static final int fp_DEC_Eb = fn((Fn.V_I) Bin_arith::DEC_Eb);
    public static final int fp_DEC_Ed = fn((Fn.V_I) Bin_arith::DEC_Ed);
    public static final int fp_DEC_Ew = fn((Fn.V_I) Bin_arith::DEC_Ew);
    public static final int fp_DEC_SI = fn((Fn.V_) Bin_arith::DEC_SI);
    public static final int fp_DEC_SP = fn((Fn.V_) Bin_arith::DEC_SP);
    public static final int fp_DIV_ALEb = fn((Fn.V_I) Bin_arith::DIV_ALEb);
    public static final int fp_DIV_AXEw = fn((Fn.V_I) Bin_arith::DIV_AXEw);
    public static final int fp_DIV_EAXEd = fn((Fn.V_I) Bin_arith::DIV_EAXEd);
    public static final int fp_IDIV_ALEb = fn((Fn.V_I) Bin_arith::IDIV_ALEb);
    public static final int fp_IDIV_AXEw = fn((Fn.V_I) Bin_arith::IDIV_AXEw);
    public static final int fp_IDIV_EAXEd = fn((Fn.V_I) Bin_arith::IDIV_EAXEd);
    public static final int fp_IMUL_ALEb = fn((Fn.V_I) Bin_arith::IMUL_ALEb);
    public static final int fp_IMUL_AXEw = fn((Fn.V_I) Bin_arith::IMUL_AXEw);
    public static final int fp_IMUL_EAXEd = fn((Fn.V_I) Bin_arith::IMUL_EAXEd);
    public static final int fp_IMUL_GdEd = fn((Fn.V_) Bin_arith::IMUL_GdEd);
    public static final int fp_IMUL_GdEdIb = fn((Fn.V_) Bin_arith::IMUL_GdEdIb);
    public static final int fp_IMUL_GdEdId = fn((Fn.V_) Bin_arith::IMUL_GdEdId);
    public static final int fp_IMUL_GwEw = fn((Fn.V_) Bin_arith::IMUL_GwEw);
    public static final int fp_IMUL_GwEwIb = fn((Fn.V_) Bin_arith::IMUL_GwEwIb);
    public static final int fp_IMUL_GwEwIw = fn((Fn.V_) Bin_arith::IMUL_GwEwIw);
    public static final int fp_INC1 = fn((Fn.I_II) Bin_arith::INC1);
    public static final int fp_INC2 = fn((Fn.I_II) Bin_arith::INC2);
    public static final int fp_INC4 = fn((Fn.I_II) Bin_arith::INC4);
    public static final int fp_INC_AX = fn((Fn.V_) Bin_arith::INC_AX);
    public static final int fp_INC_BP = fn((Fn.V_) Bin_arith::INC_BP);
    public static final int fp_INC_BX = fn((Fn.V_) Bin_arith::INC_BX);
    public static final int fp_INC_CX = fn((Fn.V_) Bin_arith::INC_CX);
    public static final int fp_INC_DI = fn((Fn.V_) Bin_arith::INC_DI);
    public static final int fp_INC_DX = fn((Fn.V_) Bin_arith::INC_DX);
    public static final int fp_INC_EAX = fn((Fn.V_) Bin_arith::INC_EAX);
    public static final int fp_INC_EBP = fn((Fn.V_) Bin_arith::INC_EBP);
    public static final int fp_INC_EBX = fn((Fn.V_) Bin_arith::INC_EBX);
    public static final int fp_INC_ECX = fn((Fn.V_) Bin_arith::INC_ECX);
    public static final int fp_INC_EDI = fn((Fn.V_) Bin_arith::INC_EDI);
    public static final int fp_INC_EDX = fn((Fn.V_) Bin_arith::INC_EDX);
    public static final int fp_INC_ESI = fn((Fn.V_) Bin_arith::INC_ESI);
    public static final int fp_INC_ESP = fn((Fn.V_) Bin_arith::INC_ESP);
    public static final int fp_INC_Eb = fn((Fn.V_I) Bin_arith::INC_Eb);
    public static final int fp_INC_Ed = fn((Fn.V_I) Bin_arith::INC_Ed);
    public static final int fp_INC_Ew = fn((Fn.V_I) Bin_arith::INC_Ew);
    public static final int fp_INC_SI = fn((Fn.V_) Bin_arith::INC_SI);
    public static final int fp_INC_SP = fn((Fn.V_) Bin_arith::INC_SP);
    public static final int fp_MUL_ALEb = fn((Fn.V_I) Bin_arith::MUL_ALEb);
    public static final int fp_MUL_AXEw = fn((Fn.V_I) Bin_arith::MUL_AXEw);
    public static final int fp_MUL_EAXEd = fn((Fn.V_I) Bin_arith::MUL_EAXEd);
    public static final int fp_NEG1 = fn((Fn.I_II) Bin_arith::NEG1);
    public static final int fp_NEG2 = fn((Fn.I_II) Bin_arith::NEG2);
    public static final int fp_NEG4 = fn((Fn.I_II) Bin_arith::NEG4);
    public static final int fp_NEG_Eb = fn((Fn.V_I) Bin_arith::NEG_Eb);
    public static final int fp_NEG_Ed = fn((Fn.V_I) Bin_arith::NEG_Ed);
    public static final int fp_NEG_Ew = fn((Fn.V_I) Bin_arith::NEG_Ew);
    public static final int fp_SBB1 = fn((Fn.I_II) Bin_arith::SBB1);
    public static final int fp_SBB2 = fn((Fn.I_II) Bin_arith::SBB2);
    public static final int fp_SBB4 = fn((Fn.I_II) Bin_arith::SBB4);
    public static final int fp_SBB_ALIb = fn((Fn.V_) Bin_arith::SBB_ALIb);
    public static final int fp_SBB_AXIw = fn((Fn.V_) Bin_arith::SBB_AXIw);
    public static final int fp_SBB_EAXId = fn((Fn.V_) Bin_arith::SBB_EAXId);
    public static final int fp_SBB_EbGb = fn((Fn.V_) Bin_arith::SBB_EbGb);
    public static final int fp_SBB_EbIb = fn((Fn.V_II) Bin_arith::SBB_EbIb);
    public static final int fp_SBB_EbIb_ext = fn((Fn.V_II) Bin_arith::SBB_EbIb_ext);
    public static final int fp_SBB_EdGd = fn((Fn.V_) Bin_arith::SBB_EdGd);
    public static final int fp_SBB_EdIx = fn((Fn.V_II) Bin_arith::SBB_EdIx);
    public static final int fp_SBB_EdIx_ext = fn((Fn.V_II) Bin_arith::SBB_EdIx_ext);
    public static final int fp_SBB_EwGw = fn((Fn.V_) Bin_arith::SBB_EwGw);
    public static final int fp_SBB_EwIx = fn((Fn.V_II) Bin_arith::SBB_EwIx);
    public static final int fp_SBB_EwIx_ext = fn((Fn.V_II) Bin_arith::SBB_EwIx_ext);
    public static final int fp_SBB_GbEb = fn((Fn.V_) Bin_arith::SBB_GbEb);
    public static final int fp_SBB_GdEd = fn((Fn.V_) Bin_arith::SBB_GdEd);
    public static final int fp_SBB_GwEw = fn((Fn.V_) Bin_arith::SBB_GwEw);
    public static final int fp_SUB1 = fn((Fn.I_II) Bin_arith::SUB1);
    public static final int fp_SUB2 = fn((Fn.I_II) Bin_arith::SUB2);
    public static final int fp_SUB4 = fn((Fn.I_II) Bin_arith::SUB4);
    public static final int fp_SUB_ALIb = fn((Fn.V_) Bin_arith::SUB_ALIb);
    public static final int fp_SUB_AXIw = fn((Fn.V_) Bin_arith::SUB_AXIw);
    public static final int fp_SUB_EAXId = fn((Fn.V_) Bin_arith::SUB_EAXId);
    public static final int fp_SUB_EbGb = fn((Fn.V_) Bin_arith::SUB_EbGb);
    public static final int fp_SUB_EbIb = fn((Fn.V_II) Bin_arith::SUB_EbIb);
    public static final int fp_SUB_EbIb_ext = fn((Fn.V_II) Bin_arith::SUB_EbIb_ext);
    public static final int fp_SUB_EdGd = fn((Fn.V_) Bin_arith::SUB_EdGd);
    public static final int fp_SUB_EdIx = fn((Fn.V_II) Bin_arith::SUB_EdIx);
    public static final int fp_SUB_EdIx_ext = fn((Fn.V_II) Bin_arith::SUB_EdIx_ext);
    public static final int fp_SUB_EwGw = fn((Fn.V_) Bin_arith::SUB_EwGw);
    public static final int fp_SUB_EwIx = fn((Fn.V_II) Bin_arith::SUB_EwIx);
    public static final int fp_SUB_EwIx_ext = fn((Fn.V_II) Bin_arith::SUB_EwIx_ext);
    public static final int fp_SUB_GbEb = fn((Fn.V_) Bin_arith::SUB_GbEb);
    public static final int fp_SUB_GdEd = fn((Fn.V_) Bin_arith::SUB_GdEd);
    public static final int fp_SUB_GwEw = fn((Fn.V_) Bin_arith::SUB_GwEw);

    /**
     * arith
     */
    public static int ADD1(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        return res;
    }

    /**
     * arith
     */
    public static int ADD2(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        return res;
    }

    /**
     * arith
     */
    public static int ADD4(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(res, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        return res;
    }

    /**
     * arith
     */
    public static void ADD_EbGb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ldu8(ld32(Ia32.reg8_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            {
                res = src + dst;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
            }
            st8(out, res & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADD1, src);
        }
    }

    /**
     * arith
     */
    public static void ADD_EwGw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ldu16(ld32(Ia32.reg16_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                res = src + dst;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x8000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                if ((res & 0xffff0000) != 0) {
                    res &= 0x0000ffff;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
            }
            st16(out, res & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADD2, src);
        }
    }

    /**
     * arith
     */
    public static void ADD_EdGd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ld32(ld32(Ia32.reg32_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                res = src + dst;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80000000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                if (Integer.compareUnsigned(res, src) < 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                if (res == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                if ((res & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
            }
            st32(out, res);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADD4, src);
        }
    }

    /**
     * arith
     */
    public static void ADD_GbEb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg8_b53 + op * 4);
        }
        dst = ldu8(out);
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(out, res & 0xff);
    }

    /**
     * arith
     */
    public static void ADD_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        dst = ldu16(out);
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(out, res & 0xffff);
    }

    /**
     * arith
     */
    public static void ADD_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        dst = ld32(out);
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(res, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(out, res);
    }

    /**
     * arith
     */
    public static void ADD_ALIb() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, res & 0xff);
    }

    /**
     * arith
     */
    public static void ADD_AXIw() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, res & 0xffff);
    }

    /**
     * arith
     */
    public static void ADD_EAXId() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(res, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, res);
    }

    /**
     * arith
     */
    public static void ADD_EbIb(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ldu8(regp);
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(regp, res & 0xff);
    }

    /**
     * arith
     */
    public static void ADD_EbIb_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADD1, src);
    }

    /**
     * arith
     */
    public static void ADD_EwIx(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ldu16(regp);
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(regp, res & 0xffff);
    }

    /**
     * arith
     */
    public static void ADD_EwIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADD2, src);
    }

    /**
     * arith
     */
    public static void ADD_EdIx(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ld32(regp);
        {
            res = src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(res, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(regp, res);
    }

    /**
     * arith
     */
    public static void ADD_EdIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADD4, src);
    }

    public static int ADC1(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) + src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        return res;
    }

    public static int ADC2(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) + src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        return res;
    }

    public static int ADC4(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            int __c = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            res = src + dst + __c;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (__c == 0 && Integer.compareUnsigned(res, src) < 0 || __c != 0 && Integer.compareUnsigned(res, src) <= 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        return res;
    }

    public static void ADC_EbGb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ldu8(ld32(Ia32.reg8_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            {
                res = (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) + src + dst;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
            }
            st8(out, res & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADC1, src);
        }
    }

    public static void ADC_EwGw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ldu16(ld32(Ia32.reg16_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                res = (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) + src + dst;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x8000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                if ((res & 0xffff0000) != 0) {
                    res &= 0x0000ffff;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
            }
            st16(out, res & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADC2, src);
        }
    }

    public static void ADC_EdGd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ld32(ld32(Ia32.reg32_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                int __c = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                res = src + dst + __c;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80000000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                if (__c == 0 && Integer.compareUnsigned(res, src) < 0 || __c != 0 && Integer.compareUnsigned(res, src) <= 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                if (res == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                if ((res & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
            }
            st32(out, res);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADC4, src);
        }
    }

    public static void ADC_GbEb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg8_b53 + op * 4);
        }
        dst = ldu8(out);
        {
            res = (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) + src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(out, res & 0xff);
    }

    public static void ADC_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        dst = ldu16(out);
        {
            res = (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) + src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(out, res & 0xffff);
    }

    public static void ADC_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        dst = ld32(out);
        {
            int __c = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            res = src + dst + __c;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (__c == 0 && Integer.compareUnsigned(res, src) < 0 || __c != 0 && Integer.compareUnsigned(res, src) <= 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(out, res);
    }

    public static void ADC_ALIb() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        {
            res = (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) + src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, res & 0xff);
    }

    public static void ADC_AXIw() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        {
            res = (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) + src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, res & 0xffff);
    }

    public static void ADC_EAXId() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
        {
            int __c = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            res = src + dst + __c;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (__c == 0 && Integer.compareUnsigned(res, src) < 0 || __c != 0 && Integer.compareUnsigned(res, src) <= 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, res);
    }

    public static void ADC_EbIb(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ldu8(regp);
        {
            res = (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) + src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(regp, res & 0xff);
    }

    public static void ADC_EbIb_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADC1, src);
    }

    public static void ADC_EwIx(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ldu16(regp);
        {
            res = (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) + src + dst;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(regp, res & 0xffff);
    }

    public static void ADC_EwIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADC2, src);
    }

    public static void ADC_EdIx(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ld32(regp);
        {
            int __c = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            res = src + dst + __c;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (res ^ src) & (res ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (__c == 0 && Integer.compareUnsigned(res, src) < 0 || __c != 0 && Integer.compareUnsigned(res, src) <= 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(regp, res);
    }

    public static void ADC_EdIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ADC4, src);
    }

    public static int SUB1(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        return res;
    }

    public static int SUB2(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        return res;
    }

    public static int SUB4(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(dst, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        return res;
    }

    public static void SUB_EbGb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ldu8(ld32(Ia32.reg8_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            {
                res = dst - src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
            }
            st8(out, res & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SUB1, src);
        }
    }

    public static void SUB_EwGw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ldu16(ld32(Ia32.reg16_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                res = dst - src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                if ((res & 0xffff0000) != 0) {
                    res &= 0x0000ffff;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
            }
            st16(out, res & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SUB2, src);
        }
    }

    public static void SUB_EdGd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ld32(ld32(Ia32.reg32_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                res = dst - src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                if (Integer.compareUnsigned(dst, src) < 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                if (res == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                if ((res & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
            }
            st32(out, res);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SUB4, src);
        }
    }

    public static void SUB_GbEb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg8_b53 + op * 4);
        }
        dst = ldu8(out);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(out, res & 0xff);
    }

    public static void SUB_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        dst = ldu16(out);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(out, res & 0xffff);
    }

    public static void SUB_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        dst = ld32(out);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(dst, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(out, res);
    }

    public static void SUB_ALIb() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, res & 0xff);
    }

    public static void SUB_AXIw() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, res & 0xffff);
    }

    public static void SUB_EAXId() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(dst, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, res);
    }

    public static void SUB_EbIb(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ldu8(regp);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(regp, res & 0xff);
    }

    public static void SUB_EbIb_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SUB1, src);
    }

    public static void SUB_EwIx(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ldu16(regp);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(regp, res & 0xffff);
    }

    public static void SUB_EwIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SUB2, src);
    }

    public static void SUB_EdIx(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ld32(regp);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(dst, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(regp, res);
    }

    public static void SUB_EdIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SUB4, src);
    }

    public static int SBB1(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = dst - src - (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        return res;
    }

    public static int SBB2(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            res = dst - src - (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        return res;
    }

    public static int SBB4(int dst, int arg) {
        int src = arg;
        int res = 0;
        {
            int __c = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            res = dst - src - __c;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (__c == 0 && Integer.compareUnsigned(dst, src) < 0 || __c != 0 && Integer.compareUnsigned(dst, src) <= 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        return res;
    }

    public static void SBB_EbGb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ldu8(ld32(Ia32.reg8_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            {
                res = dst - src - (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
            }
            st8(out, res & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SBB1, src);
        }
    }

    public static void SBB_EwGw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ldu16(ld32(Ia32.reg16_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                res = dst - src - (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                if ((res & 0xffff0000) != 0) {
                    res &= 0x0000ffff;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
            }
            st16(out, res & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SBB2, src);
        }
    }

    public static void SBB_EdGd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ld32(ld32(Ia32.reg32_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                int __c = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                res = dst - src - __c;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
                if (__c == 0 && Integer.compareUnsigned(dst, src) < 0 || __c != 0 && Integer.compareUnsigned(dst, src) <= 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                if (res == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                if ((res & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
            }
            st32(out, res);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SBB4, src);
        }
    }

    public static void SBB_GbEb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg8_b53 + op * 4);
        }
        dst = ldu8(out);
        {
            res = dst - src - (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(out, res & 0xff);
    }

    public static void SBB_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        dst = ldu16(out);
        {
            res = dst - src - (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(out, res & 0xffff);
    }

    public static void SBB_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        dst = ld32(out);
        {
            int __c = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            res = dst - src - __c;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (__c == 0 && Integer.compareUnsigned(dst, src) < 0 || __c != 0 && Integer.compareUnsigned(dst, src) <= 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(out, res);
    }

    public static void SBB_ALIb() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        {
            res = dst - src - (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, res & 0xff);
    }

    public static void SBB_AXIw() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        {
            res = dst - src - (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, res & 0xffff);
    }

    public static void SBB_EAXId() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
        {
            int __c = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            res = dst - src - __c;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (__c == 0 && Integer.compareUnsigned(dst, src) < 0 || __c != 0 && Integer.compareUnsigned(dst, src) <= 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, res);
    }

    public static void SBB_EbIb(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ldu8(regp);
        {
            res = dst - src - (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
        st8(regp, res & 0xff);
    }

    public static void SBB_EbIb_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SBB1, src);
    }

    public static void SBB_EwIx(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ldu16(regp);
        {
            res = dst - src - (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
        st16(regp, res & 0xffff);
    }

    public static void SBB_EwIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SBB2, src);
    }

    public static void SBB_EdIx(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ld32(regp);
        {
            int __c = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            res = dst - src - __c;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (__c == 0 && Integer.compareUnsigned(dst, src) < 0 || __c != 0 && Integer.compareUnsigned(dst, src) <= 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
        st32(regp, res);
    }

    public static void SBB_EdIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SBB4, src);
    }

    /**
     * IMUL
     */
    public static void IMUL_ALEb(int op) {
        int madr = 0;
        int res = 0;
        int src = 0;
        int dst = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 13);
            }
            src = (byte) ldu8(ld32(Ia32.reg8_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 16);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = (byte) Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        dst = (byte) ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            res = dst * src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, res + 0x80 & 0xffffff00);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, res & 0xffff);
    }

    public static void IMUL_AXEw(int op) {
        int madr = 0;
        int res = 0;
        int src = 0;
        int dst = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 21);
            }
            src = (short) ldu16(ld32(Ia32.reg16_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 24);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = (short) Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        dst = (short) ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            res = dst * src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, res + 0x8000 & 0xffff0000);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, res & 0xffff);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, res >> 16 & 0xffff);
    }

    public static void IMUL_EAXEd(int op) {
        int madr = 0;
        long res = 0;
        int src = 0;
        int dst = 0;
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
        dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            res = (long) dst * (long) src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (int) (res + 0x80000000L >>> 32));
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, (int) res);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, (int) (res >> 32));
    }

    public static void IMUL_GwEw() {
        int out = 0;
        int op = 0;
        int res = 0;
        int src = 0;
        int dst = 0;
        {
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
                src = (short) ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 27);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = (short) Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        dst = (short) ldu16(out);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            res = dst * src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, res + 0x8000 & 0xffff0000);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st16(out, res & 0xffff);
    }

    public static void IMUL_GdEd() {
        int out = 0;
        int op = 0;
        long res = 0;
        int src = 0;
        int dst = 0;
        {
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
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 27);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        dst = ld32(out);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            res = (long) dst * (long) src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (int) (res + 0x80000000L >>> 32));
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st32(out, (int) res);
    }

    public static void IMUL_GwEwIb() {
        int out = 0;
        int op = 0;
        int res = 0;
        int src = 0;
        int dst = 0;
        {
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
                src = (short) ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 24);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = (short) Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        {
            dst = (short) ((byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) & 0xffff);
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            res = dst * src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, res + 0x8000 & 0xffff0000);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st16(out, res & 0xffff);
    }

    public static void IMUL_GdEdIb() {
        int out = 0;
        int op = 0;
        long res = 0;
        int src = 0;
        int dst = 0;
        {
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
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 24);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        {
            dst = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            res = (long) dst * (long) src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (int) (res + 0x80000000L >>> 32));
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st32(out, (int) res);
    }

    public static void IMUL_GwEwIw() {
        int out = 0;
        int op = 0;
        int res = 0;
        int src = 0;
        int dst = 0;
        {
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
                src = (short) ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 24);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = (short) Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        {
            dst = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            res = dst * src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, res + 0x8000 & 0xffff0000);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st16(out, res & 0xffff);
    }

    public static void IMUL_GdEdId() {
        int out = 0;
        int op = 0;
        long res = 0;
        int src = 0;
        int dst = 0;
        {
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
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 24);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        {
            dst = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            res = (long) dst * (long) src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (int) (res + 0x80000000L >>> 32));
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st32(out, (int) res);
    }

    /**
     * MUL
     */
    public static void MUL_ALEb(int op) {
        int res = 0;
        int madr = 0;
        int src = 0;
        int dst = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 13);
            }
            src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 16);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        dst = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            res = dst * src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, res >>> 8);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, res & 0xffff);
    }

    public static void MUL_AXEw(int op) {
        int res = 0;
        int madr = 0;
        int src = 0;
        int dst = 0;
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
        dst = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            res = dst * src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, res >>> 16);
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, res & 0xffff);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, res >>> 16);
    }

    public static void MUL_EAXEd(int op) {
        int res = 0;
        int madr = 0;
        int src = 0;
        int dst = 0;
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
        dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
        {
            long __v = 0;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 7 | 1 << 4 | 1 << 2));
            __v = (dst & 0xffffffffL) * (src & 0xffffffffL);
            res = (int) __v;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (int) (__v >>> 32));
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, res);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag));
    }

    /**
     * IDIV
     */
    public static void IDIV_ALEb(int op) {
        int madr = 0;
        int tmp = 0;
        int r = 0;
        int src = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 17);
            }
            src = (byte) ldu8(ld32(Ia32.reg8_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 25);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = (byte) Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        tmp = (short) ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        if (src != 0) {
            r = (short) (tmp / src);
            if ((r + 0x80 & 0xff00) == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, (byte) r & 0xff);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, tmp % src & 0xff);
                if (ld32(Ia32.i386cpuid + I386CPUID.cpu_family) == 4) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) ^ 1 << 4);
                }
                return;
            }
        }
        Exception.exception(Exception_h.DE_EXCEPTION, 0);
    }

    public static void IDIV_AXEw(int op) {
        int tmp = 0;
        int r = 0;
        int madr = 0;
        int src = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 17);
            }
            src = (short) ldu16(ld32(Ia32.reg16_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 25);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = (short) Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        tmp = (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) << 16) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        if (src != 0 && tmp != -2147483647 - 1) {
            r = tmp / src;
            if ((r + 0x8000 & 0xffff0000) == 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, (short) r & 0xffff);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, tmp % src & 0xffff);
                if (ld32(Ia32.i386cpuid + I386CPUID.cpu_family) == 4) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) ^ 1 << 4);
                }
                return;
            }
        }
        Exception.exception(Exception_h.DE_EXCEPTION, 0);
    }

    public static void IDIV_EAXEd(int op) {
        long tmp = 0;
        long r = 0;
        int src = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 17);
            }
            src = ld32(ld32(Ia32.reg32_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 25);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        tmp = ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d) & 0xffffffffL) << 32) + (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d) & 0xffffffffL);
        if (src != 0 && tmp != 0x8000000000000000L) {
            r = tmp / (long) src;
            if ((r + 0x80000000L & 0xffffffff00000000L) == 0L) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, (int) r);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, (int) (tmp % (long) src));
                if (ld32(Ia32.i386cpuid + I386CPUID.cpu_family) == 4) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) ^ 1 << 4);
                }
                return;
            }
        }
        Exception.exception(Exception_h.DE_EXCEPTION, 0);
    }

    /**
     * DIV
     */
    public static void DIV_ALEb(int op) {
        int madr = 0;
        int tmp = 0;
        int src = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 17);
            }
            src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 25);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        tmp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        if (src != 0) {
            if (tmp < src << 8) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, tmp / src & 0xff);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, tmp % src & 0xff);
                if (ld32(Ia32.i386cpuid + I386CPUID.cpu_family) == 4) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) ^ 1 << 4);
                }
                return;
            }
        }
        Exception.exception(Exception_h.DE_EXCEPTION, 0);
    }

    public static void DIV_AXEw(int op) {
        int madr = 0;
        int tmp = 0;
        int src = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 17);
            }
            src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 25);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        tmp = (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) << 16) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        if (src != 0) {
            if (Integer.compareUnsigned(tmp, src << 16) < 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, Integer.divideUnsigned(tmp, src) & 0xffff);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Integer.remainderUnsigned(tmp, src));
                if (ld32(Ia32.i386cpuid + I386CPUID.cpu_family) == 4) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) ^ 1 << 4);
                }
                return;
            }
        }
        Exception.exception(Exception_h.DE_EXCEPTION, 0);
    }

    public static void DIV_EAXEd(int op) {
        int madr = 0;
        long tmp = 0;
        int src = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 17);
            }
            src = ld32(ld32(Ia32.reg32_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 25);
            }
            madr = Resolve_h.calc_ea_dst(op);
            src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        tmp = ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d) & 0xffffffffL) << 32) + (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d) & 0xffffffffL);
        if (src != 0) {
            if (Long.compareUnsigned(tmp, (src & 0xffffffffL) << 32) < 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, (int) Long.divideUnsigned(tmp, src & 0xffffffffL));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, (int) Long.remainderUnsigned(tmp, src & 0xffffffffL));
                if (ld32(Ia32.i386cpuid + I386CPUID.cpu_family) == 4) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) ^ 1 << 4);
                }
                return;
            }
        }
        Exception.exception(Exception_h.DE_EXCEPTION, 0);
    }

    /**
     * INC
     */
    public static int INC1(int dst, int arg) {
        {
            int __b = dst & 0xff;
            __b = __b + 1 & 0xff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + __b));
            dst = __b;
        }
        return dst;
    }

    /**
     * INC
     */
    public static int INC2(int dst, int arg) {
        {
            int __b = dst & 0xffff;
            __b = __b + 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            dst = __b;
        }
        return dst;
    }

    /**
     * INC
     */
    public static int INC4(int dst, int arg) {
        {
            int __b = dst;
            __b++;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            dst = __b;
        }
        return dst;
    }

    /**
     * INC
     */
    public static void INC_Eb(int op) {
        int out = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            {
                int __b = dst & 0xff;
                __b = __b + 1 & 0xff;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ dst) & 0x80);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + __b));
                dst = __b;
            }
            st8(out, dst & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_INC1, 0);
        }
    }

    /**
     * INC
     */
    public static void INC_Ew(int op) {
        int out = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                int __b = dst & 0xffff;
                __b = __b + 1 & 0xffff;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ dst) & 0x8000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
                dst = __b;
            }
            st16(out, dst & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_INC2, 0);
        }
    }

    /**
     * INC
     */
    public static void INC_Ed(int op) {
        int out = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                int __b = dst;
                __b++;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ dst) & 0x80000000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
                if (__b == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                if ((__b & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
                dst = __b;
            }
            st32(out, dst);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_INC4, 0);
        }
    }

    public static void INC_AX() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
            __b = __b + 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_CX() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b + 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_DX() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b + 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_BX() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b + 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_SP() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b + 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_BP() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b + 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_SI() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b + 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_DI() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b + 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_EAX() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
            __b++;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_ECX() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
            __b++;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_EDX() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d);
            __b++;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_EBX() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d);
            __b++;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_ESP() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
            __b++;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_EBP() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d);
            __b++;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_ESI() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d);
            __b++;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void INC_EDI() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d);
            __b++;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, __b & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    /**
     * DEC
     */
    public static int DEC1(int dst, int arg) {
        {
            int __b = dst & 0xff;
            __b = __b - 1 & 0xff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & (__b ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + __b));
            dst = __b;
        }
        return dst;
    }

    /**
     * DEC
     */
    public static int DEC2(int dst, int arg) {
        {
            int __b = dst & 0xffff;
            __b = __b - 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & (__b ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            dst = __b;
        }
        return dst;
    }

    /**
     * DEC
     */
    public static int DEC4(int dst, int arg) {
        {
            int __b = dst;
            __b--;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & (__b ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            dst = __b;
        }
        return dst;
    }

    /**
     * DEC
     */
    public static void DEC_Eb(int op) {
        int out = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            {
                int __b = dst & 0xff;
                __b = __b - 1 & 0xff;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & (__b ^ dst) & 0x80);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + __b));
                dst = __b;
            }
            st8(out, dst & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_DEC1, 0);
        }
    }

    /**
     * DEC
     */
    public static void DEC_Ew(int op) {
        int out = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                int __b = dst & 0xffff;
                __b = __b - 1 & 0xffff;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & (__b ^ dst) & 0x8000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
                dst = __b;
            }
            st16(out, dst & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_DEC2, 0);
        }
    }

    /**
     * DEC
     */
    public static void DEC_Ed(int op) {
        int out = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                int __b = dst;
                __b--;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & (__b ^ dst) & 0x80000000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ dst) & 1 << 4);
                if (__b == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                if ((__b & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
                dst = __b;
            }
            st32(out, dst);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_DEC4, 0);
        }
    }

    public static void DEC_AX() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
            __b = __b - 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w) & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_CX() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b - 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_DX() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b - 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_BX() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b - 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_SP() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b - 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_BP() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b - 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_SI() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b - 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_DI() {
        {
            int __b = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            __b = __b - 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + __b));
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_EAX() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
            __b--;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d) & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_ECX() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
            __b--;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_EDX() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d);
            __b--;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d) & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_EBX() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d);
            __b--;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d) & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_ESP() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
            __b--;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_EBP() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d);
            __b--;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d) & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_ESI() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d);
            __b--;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d) & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    public static void DEC_EDI() {
        {
            int __b = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d);
            __b--;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d) & (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d)) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (__b ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d)) & 1 << 4);
            if (__b == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((__b & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (__b & 0xff)) & 1 << 2);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d, __b);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
    }

    /**
     * NEG
     */
    public static int NEG1(int src, int arg) {
        int dst = 0;
        {
            dst = 0 - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & src & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0x1ff)));
        }
        return dst;
    }

    public static int NEG2(int src, int arg) {
        int dst = 0;
        {
            dst = 0 - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & src & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (dst ^ src) & 1 << 4);
            if ((dst & 0xffff0000) != 0) {
                dst &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        return dst;
    }

    public static int NEG4(int src, int arg) {
        int dst = 0;
        {
            dst = 0 - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & src & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (dst ^ src) & 1 << 4);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            } else {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
        }
        return dst;
    }

    public static void NEG_Eb(int op) {
        int out = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            src = ldu8(out);
            {
                dst = 0 - src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & src & 0x80);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (dst ^ src) & 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0x1ff)));
            }
            st8(out, dst & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_NEG1, 0);
        }
    }

    public static void NEG_Ew(int op) {
        int out = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            src = ldu16(out);
            {
                dst = 0 - src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & src & 0x8000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (dst ^ src) & 1 << 4);
                if ((dst & 0xffff0000) != 0) {
                    dst &= 0x0000ffff;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
            }
            st16(out, dst & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_NEG2, 0);
        }
    }

    public static void NEG_Ed(int op) {
        int out = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            src = ld32(out);
            {
                dst = 0 - src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, dst & src & 0x80000000);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (dst ^ src) & 1 << 4);
                if (dst == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                } else {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                if ((dst & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            }
            st32(out, dst);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_NEG4, 0);
        }
    }

    /**
     * CMP
     */
    public static void CMP_EbGb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ldu8(ld32(Ia32.reg8_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
    }

    public static void CMP_EwGw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ldu16(ld32(Ia32.reg16_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
    }

    public static void CMP_EdGd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        int madr = 0;
        {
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
            src = ld32(ld32(Ia32.reg32_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(dst, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
    }

    public static void CMP_GbEb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg8_b53 + op * 4);
        }
        dst = ldu8(out);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
    }

    public static void CMP_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        dst = ldu16(out);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
    }

    public static void CMP_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int res = 0;
        {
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
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        dst = ld32(out);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(dst, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
    }

    public static void CMP_ALIb() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
    }

    public static void CMP_AXIw() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
    }

    public static void CMP_EAXId() {
        int src = 0;
        int dst = 0;
        int res = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        {
            src = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(dst, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
    }

    public static void CMP_EbIb(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ldu8(regp);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
    }

    public static void CMP_EbIb_ext(int madr, int src) {
        int dst = 0;
        int res = 0;
        dst = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0x1ff)));
        }
    }

    public static void CMP_EwIx(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ldu16(regp);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
    }

    public static void CMP_EwIx_ext(int madr, int src) {
        int dst = 0;
        int res = 0;
        dst = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if ((res & 0xffff0000) != 0) {
                res &= 0x0000ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (res & 0xffff)));
        }
    }

    public static void CMP_EdIx(int regp, int src) {
        int dst = 0;
        int res = 0;
        dst = ld32(regp);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(dst, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
    }

    public static void CMP_EdIx_ext(int madr, int src) {
        int dst = 0;
        int res = 0;
        dst = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        {
            res = dst - src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ res) & (dst ^ src) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (res ^ dst ^ src) & 1 << 4);
            if (Integer.compareUnsigned(dst, src) < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (res == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((res & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (res & 0xff)) & 1 << 2);
        }
    }
}

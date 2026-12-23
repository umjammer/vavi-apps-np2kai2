// ported from np2kai: i386c/ia32/resolve.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * resolve.c
 */
@SuppressWarnings("unused")
public final class Resolve {

    private Resolve() {}

    public static final int calc_ea_dst_tbl = alloc(1024, 4);
    public static final int calc_ea32_dst_tbl = alloc(1024, 4);
    public static final int c_ea_dst_tbl = alloc(96, 4);
    public static final int c_ea32_dst_tbl = alloc(96, 4);

    public static final int fp_ea32_disp32 = fn((Fn.I_) Resolve::ea32_disp32);
    public static final int fp_ea32_eax = fn((Fn.I_) Resolve::ea32_eax);
    public static final int fp_ea32_eax_disp32 = fn((Fn.I_) Resolve::ea32_eax_disp32);
    public static final int fp_ea32_eax_disp8 = fn((Fn.I_) Resolve::ea32_eax_disp8);
    public static final int fp_ea32_ebp_disp32 = fn((Fn.I_) Resolve::ea32_ebp_disp32);
    public static final int fp_ea32_ebp_disp8 = fn((Fn.I_) Resolve::ea32_ebp_disp8);
    public static final int fp_ea32_ebx = fn((Fn.I_) Resolve::ea32_ebx);
    public static final int fp_ea32_ebx_disp32 = fn((Fn.I_) Resolve::ea32_ebx_disp32);
    public static final int fp_ea32_ebx_disp8 = fn((Fn.I_) Resolve::ea32_ebx_disp8);
    public static final int fp_ea32_ecx = fn((Fn.I_) Resolve::ea32_ecx);
    public static final int fp_ea32_ecx_disp32 = fn((Fn.I_) Resolve::ea32_ecx_disp32);
    public static final int fp_ea32_ecx_disp8 = fn((Fn.I_) Resolve::ea32_ecx_disp8);
    public static final int fp_ea32_edi = fn((Fn.I_) Resolve::ea32_edi);
    public static final int fp_ea32_edi_disp32 = fn((Fn.I_) Resolve::ea32_edi_disp32);
    public static final int fp_ea32_edi_disp8 = fn((Fn.I_) Resolve::ea32_edi_disp8);
    public static final int fp_ea32_edx = fn((Fn.I_) Resolve::ea32_edx);
    public static final int fp_ea32_edx_disp32 = fn((Fn.I_) Resolve::ea32_edx_disp32);
    public static final int fp_ea32_edx_disp8 = fn((Fn.I_) Resolve::ea32_edx_disp8);
    public static final int fp_ea32_esi = fn((Fn.I_) Resolve::ea32_esi);
    public static final int fp_ea32_esi_disp32 = fn((Fn.I_) Resolve::ea32_esi_disp32);
    public static final int fp_ea32_esi_disp8 = fn((Fn.I_) Resolve::ea32_esi_disp8);
    public static final int fp_ea32_sib = fn((Fn.I_) Resolve::ea32_sib);
    public static final int fp_ea32_sib_disp32 = fn((Fn.I_) Resolve::ea32_sib_disp32);
    public static final int fp_ea32_sib_disp8 = fn((Fn.I_) Resolve::ea32_sib_disp8);
    public static final int fp_ea_bp_di = fn((Fn.I_) Resolve::ea_bp_di);
    public static final int fp_ea_bp_di_disp16 = fn((Fn.I_) Resolve::ea_bp_di_disp16);
    public static final int fp_ea_bp_di_disp8 = fn((Fn.I_) Resolve::ea_bp_di_disp8);
    public static final int fp_ea_bp_disp16 = fn((Fn.I_) Resolve::ea_bp_disp16);
    public static final int fp_ea_bp_disp8 = fn((Fn.I_) Resolve::ea_bp_disp8);
    public static final int fp_ea_bp_si = fn((Fn.I_) Resolve::ea_bp_si);
    public static final int fp_ea_bp_si_disp16 = fn((Fn.I_) Resolve::ea_bp_si_disp16);
    public static final int fp_ea_bp_si_disp8 = fn((Fn.I_) Resolve::ea_bp_si_disp8);
    public static final int fp_ea_bx = fn((Fn.I_) Resolve::ea_bx);
    public static final int fp_ea_bx_di = fn((Fn.I_) Resolve::ea_bx_di);
    public static final int fp_ea_bx_di_disp16 = fn((Fn.I_) Resolve::ea_bx_di_disp16);
    public static final int fp_ea_bx_di_disp8 = fn((Fn.I_) Resolve::ea_bx_di_disp8);
    public static final int fp_ea_bx_disp16 = fn((Fn.I_) Resolve::ea_bx_disp16);
    public static final int fp_ea_bx_disp8 = fn((Fn.I_) Resolve::ea_bx_disp8);
    public static final int fp_ea_bx_si = fn((Fn.I_) Resolve::ea_bx_si);
    public static final int fp_ea_bx_si_disp16 = fn((Fn.I_) Resolve::ea_bx_si_disp16);
    public static final int fp_ea_bx_si_disp8 = fn((Fn.I_) Resolve::ea_bx_si_disp8);
    public static final int fp_ea_di = fn((Fn.I_) Resolve::ea_di);
    public static final int fp_ea_di_disp16 = fn((Fn.I_) Resolve::ea_di_disp16);
    public static final int fp_ea_di_disp8 = fn((Fn.I_) Resolve::ea_di_disp8);
    public static final int fp_ea_disp16 = fn((Fn.I_) Resolve::ea_disp16);
    public static final int fp_ea_nop = fn((Fn.I_) Resolve::ea_nop);
    public static final int fp_ea_si = fn((Fn.I_) Resolve::ea_si);
    public static final int fp_ea_si_disp16 = fn((Fn.I_) Resolve::ea_si_disp16);
    public static final int fp_ea_si_disp8 = fn((Fn.I_) Resolve::ea_si_disp8);

    static final int s_0 = cstr("ea_nop");
    static final int s_1 = cstr("ea32_sib: invalid base = %d");

    /** initial values of the static data */
    public static void init_() {
        init32(c_ea_dst_tbl,
                fp_ea_bx_si, fp_ea_bx_di, fp_ea_bp_si, fp_ea_bp_di, fp_ea_si, fp_ea_di, fp_ea_disp16, fp_ea_bx, fp_ea_bx_si_disp8, fp_ea_bx_di_disp8, fp_ea_bp_si_disp8, fp_ea_bp_di_disp8, fp_ea_si_disp8, fp_ea_di_disp8, fp_ea_bp_disp8, fp_ea_bx_disp8,
                fp_ea_bx_si_disp16, fp_ea_bx_di_disp16, fp_ea_bp_si_disp16, fp_ea_bp_di_disp16, fp_ea_si_disp16, fp_ea_di_disp16, fp_ea_bp_disp16, fp_ea_bx_disp16);
        init32(c_ea32_dst_tbl,
                fp_ea32_eax, fp_ea32_ecx, fp_ea32_edx, fp_ea32_ebx, fp_ea32_sib, fp_ea32_disp32, fp_ea32_esi, fp_ea32_edi, fp_ea32_eax_disp8, fp_ea32_ecx_disp8, fp_ea32_edx_disp8, fp_ea32_ebx_disp8, fp_ea32_sib_disp8, fp_ea32_ebp_disp8, fp_ea32_esi_disp8, fp_ea32_edi_disp8,
                fp_ea32_eax_disp32, fp_ea32_ecx_disp32, fp_ea32_edx_disp32, fp_ea32_ebx_disp32, fp_ea32_sib_disp32, fp_ea32_ebp_disp32, fp_ea32_esi_disp32, fp_ea32_edi_disp32);
    }

    /**
     * common
     */
    public static int ea_nop() {
        Interface.ia32_panic(s_0, 0);
        return 0;
    }

    /**
     * 16bit
     * ea_dest
     */
    public static int ea_bx_si() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bx_si_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) & 0xffff;
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bx_si_disp16() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bx_di() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bx_di_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) & 0xffff;
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bx_di_disp16() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bp_si() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bp_si_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) & 0xffff;
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bp_si_disp16() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bp_di() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bp_di_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) & 0xffff;
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bp_di_disp16() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_si() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_si_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) & 0xffff;
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_si_disp16() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_di() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_di_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) & 0xffff;
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_di_disp16() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_disp16() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs;
    }

    public static int ea_bp_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) & 0xffff;
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bp_disp16() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bx() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bx_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) & 0xffff;
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    public static int ea_bx_disp16() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
    }

    /**
     * 32bit
     * ea_dest 32
     */
    public static int ea32_eax() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
    }

    public static int ea32_ecx() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_edx() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_ebx() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_sib() {
        int dst = 0;
        int op = 0;
        int base = 0;
        int idx = 0;
        int scale = 0;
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
        base = op & 7;
        idx = op >>> 3 & 7;
        scale = op >>> 6 & 3;
        switch (base) {
        case 0:
        case 1:
        case 2:
        case 3:
        case 6:
        case 7:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
            dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + base * REG32.SIZEOF + REG32.d);
            break;
        case 4:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
            dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
            break;
        case 5:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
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
            break;
        default:
            dst = 0;
            // compiler happy
            Interface.ia32_panic(s_1, va(base));
            break;
        }
        if (idx != 4) {
            dst += ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + idx * REG32.SIZEOF + REG32.d) << scale;
        }
        return dst;
    }

    public static int ea32_disp32() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs;
    }

    public static int ea32_esi() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_edi() {
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_eax_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
    }

    public static int ea32_ecx_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_edx_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_ebx_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_sib_disp8() {
        int adrs = 0;
        int op = 0;
        int base = 0;
        int idx = 0;
        int scale = 0;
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
        base = op & 7;
        idx = op >>> 3 & 7;
        scale = op >>> 6 & 3;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        switch (base) {
        case 0:
        case 1:
        case 2:
        case 3:
        case 6:
        case 7:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
            break;
        case 4:
        case 5:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
            break;
        }
        if (idx != 4) {
            adrs = adrs + (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + idx * REG32.SIZEOF + REG32.d) << scale);
        }
        return ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + base * REG32.SIZEOF + REG32.d) + adrs;
    }

    public static int ea32_ebp_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_esi_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_edi_disp8() {
        int adrs = 0;
        {
            adrs = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_eax_disp32() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
    }

    public static int ea32_ecx_disp32() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_edx_disp32() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_ebx_disp32() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_sib_disp32() {
        int adrs = 0;
        int op = 0;
        int base = 0;
        int idx = 0;
        int scale = 0;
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
        base = op & 7;
        idx = op >>> 3 & 7;
        scale = op >>> 6 & 3;
        {
            adrs = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        switch (base) {
        case 0:
        case 1:
        case 2:
        case 3:
        case 6:
        case 7:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
            break;
        case 4:
        case 5:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
            break;
        }
        if (idx != 4) {
            adrs += ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + idx * REG32.SIZEOF + REG32.d) << scale;
        }
        return ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + base * REG32.SIZEOF + REG32.d) + adrs;
    }

    public static int ea32_ebp_disp32() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_SS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_esi_disp32() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d);
    }

    public static int ea32_edi_disp32() {
        int adrs = 0;
        {
            adrs = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        return adrs + ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d);
    }

    /**
     * init table
     */
    public static void resolve_init() {
        int i = 0;
        int pos = 0;
        for (i = 0; i < 0xc0; i++) {
            pos = (i >> 3 & 0x18) + (i & 0x07);
            st32(calc_ea_dst_tbl + i * 4, ld32(c_ea_dst_tbl + pos * 4));
            st32(calc_ea32_dst_tbl + i * 4, ld32(c_ea32_dst_tbl + pos * 4));
        }
        for (; i < 0x100; i++) {
            st32(calc_ea_dst_tbl + i * 4, fp_ea_nop);
            st32(calc_ea32_dst_tbl + i * 4, fp_ea_nop);
        }
    }
}

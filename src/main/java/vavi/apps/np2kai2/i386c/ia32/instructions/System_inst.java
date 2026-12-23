// ported from np2kai: i386c/ia32/instructions/system_inst.c

package vavi.apps.np2kai2.i386c.ia32.instructions;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Interface;
import vavi.apps.np2kai2.i386c.ia32.Paging;
import vavi.apps.np2kai2.i386c.ia32.Paging_h;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.i386c.ia32.Segments;
import vavi.apps.np2kai2.i386c.ia32.Task;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386CPUID;
import vavi.apps.np2kai2.struct.I386MSR_REG;
import vavi.apps.np2kai2.struct.I386MSR_anon;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.struct.descriptor_t_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon;
import vavi.apps.np2kai2.struct.selector_t;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * system_inst.c
 */
@SuppressWarnings("unused")
public final class System_inst {

    private System_inst() {}

    public static int gameport_tsccounter = 0;
    public static long RDTSC_tsc_last = 0L;
    public static long RDTSC_tsc_cur = 0L;

    public static final int fp_ARPL_EwGw = fn((Fn.V_) System_inst::ARPL_EwGw);
    public static final int fp_CLTS = fn((Fn.V_) System_inst::CLTS);
    public static final int fp_HLT = fn((Fn.V_) System_inst::HLT);
    public static final int fp_INVD = fn((Fn.V_) System_inst::INVD);
    public static final int fp_INVLPG = fn((Fn.V_I) System_inst::INVLPG);
    public static final int fp_LAR_GdEw = fn((Fn.V_) System_inst::LAR_GdEw);
    public static final int fp_LAR_GwEw = fn((Fn.V_) System_inst::LAR_GwEw);
    public static final int fp_LGDT_Ms = fn((Fn.V_I) System_inst::LGDT_Ms);
    public static final int fp_LIDT_Ms = fn((Fn.V_I) System_inst::LIDT_Ms);
    public static final int fp_LLDT_Ew = fn((Fn.V_I) System_inst::LLDT_Ew);
    public static final int fp_LMSW_Ew = fn((Fn.V_I) System_inst::LMSW_Ew);
    public static final int fp_LSL_GdEw = fn((Fn.V_) System_inst::LSL_GdEw);
    public static final int fp_LSL_GwEw = fn((Fn.V_) System_inst::LSL_GwEw);
    public static final int fp_LTR_Ew = fn((Fn.V_I) System_inst::LTR_Ew);
    public static final int fp_MOV_CdRd = fn((Fn.V_) System_inst::MOV_CdRd);
    public static final int fp_MOV_DdRd = fn((Fn.V_) System_inst::MOV_DdRd);
    public static final int fp_MOV_RdCd = fn((Fn.V_) System_inst::MOV_RdCd);
    public static final int fp_MOV_RdDd = fn((Fn.V_) System_inst::MOV_RdDd);
    public static final int fp_MOV_RdTd = fn((Fn.V_) System_inst::MOV_RdTd);
    public static final int fp_MOV_TdRd = fn((Fn.V_) System_inst::MOV_TdRd);
    public static final int fp_RDMSR = fn((Fn.V_) System_inst::RDMSR);
    public static final int fp_RDPMC = fn((Fn.V_) System_inst::RDPMC);
    public static final int fp_RDTSC = fn((Fn.V_) System_inst::RDTSC);
    public static final int fp_RSM = fn((Fn.V_) System_inst::RSM);
    public static final int fp_SGDT_Ms = fn((Fn.V_I) System_inst::SGDT_Ms);
    public static final int fp_SIDT_Ms = fn((Fn.V_I) System_inst::SIDT_Ms);
    public static final int fp_SLDT_Ew = fn((Fn.V_I) System_inst::SLDT_Ew);
    public static final int fp_SMSW_Ew = fn((Fn.V_I) System_inst::SMSW_Ew);
    public static final int fp_STR_Ew = fn((Fn.V_I) System_inst::STR_Ew);
    public static final int fp_SYSENTER = fn((Fn.V_) System_inst::SYSENTER);
    public static final int fp_SYSEXIT = fn((Fn.V_) System_inst::SYSEXIT);
    public static final int fp_VERR_Ew = fn((Fn.V_I) System_inst::VERR_Ew);
    public static final int fp_VERW_Ew = fn((Fn.V_I) System_inst::VERW_Ew);
    public static final int fp_WBINVD = fn((Fn.V_) System_inst::WBINVD);
    public static final int fp_WRMSR = fn((Fn.V_) System_inst::WRMSR);
    public static final int fp__LOCK = fn((Fn.V_) System_inst::_LOCK);

    static final int s_0 = cstr("MOV_CdRd: CR4 <- 0x%08x");
    static final int s_1 = cstr("MOV_CdRd: CR reg index (%d)");
    static final int s_2 = cstr("MOV_RdCd: CR reg index (%d)");
    static final int s_3 = cstr("MOV_DdRd: DR reg index (%d)");
    static final int s_4 = cstr("MOV_RdDd: DR reg index (%d)");
    static final int s_5 = cstr("RSM: not implemented yet!");
    static final int s_6 = cstr("MOV_TdRd: not implemented yet!");
    static final int s_7 = cstr("MOV_RdTd: not implemented yet!");

    public static void LGDT_Ms(int op) {
        int madr = 0;
        int base = 0;
        int limit = 0;
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                }
                madr = Resolve_h.calc_ea_dst(op);
                limit = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
                base = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2);
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    base &= 0x00ffffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_base, base);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_limit, limit);
                return;
            }
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void SGDT_Ms(int op) {
        int madr = 0;
        int base = 0;
        int limit = 0;
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
            }
            limit = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_limit);
            base = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_base);
            // SGDTではi386以降常時32bitでStoreされるらしい。
            // 新しめのIntel SDMの擬似コードではそのように書かれている
            // if (!CPU_INST_OP32) {
            // base &= 0x00ffffff;
            // }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, limit);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2, base);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LLDT_Ew(int op) {
        int madr = 0;
        int src = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 0) {
                if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                    }
                    src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
                } else {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                    }
                    madr = Resolve_h.calc_ea_dst(op);
                    src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
                }
                Segments.load_ldtr(src, Exception_h.GP_EXCEPTION);
                return;
            }
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void SLDT_Ew(int op) {
        int madr = 0;
        int ldtr = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
            ldtr = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.ldtr);
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
                    st32(ld32(Ia32.reg32_b20 + op * 4), ldtr);
                } else {
                    st16(ld32(Ia32.reg16_b20 + op * 4), ldtr);
                }
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                }
                madr = Resolve_h.calc_ea_dst(op);
                Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, ldtr);
            }
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LTR_Ew(int op) {
        int madr = 0;
        int src = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 0) {
                if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                    }
                    src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
                } else {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                    }
                    madr = Resolve_h.calc_ea_dst(op);
                    src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
                }
                Task.load_tr(src);
                return;
            }
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void STR_Ew(int op) {
        int madr = 0;
        int tr = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
            tr = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.tr);
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
                    st32(ld32(Ia32.reg32_b20 + op * 4), tr);
                } else {
                    st16(ld32(Ia32.reg16_b20 + op * 4), tr);
                }
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                }
                madr = Resolve_h.calc_ea_dst(op);
                Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, tr);
            }
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LIDT_Ms(int op) {
        int madr = 0;
        int base = 0;
        int limit = 0;
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                }
                madr = Resolve_h.calc_ea_dst(op);
                limit = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
                base = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2);
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    base &= 0x00ffffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_base, base);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_limit, limit);
                return;
            }
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void SIDT_Ms(int op) {
        int madr = 0;
        int base = 0;
        int limit = 0;
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
            }
            limit = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_limit);
            base = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_base);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                base &= 0x00ffffff;
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, limit);
            Cpu_mem.cpu_vmemorywrite_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2, base);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void MOV_CdRd() {
        int op = 0;
        int src = 0;
        int reg = 0;
        int idx = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0)) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            idx = op >>> 3 & 7;
            switch (idx) {
            case 0:
                if ((src & (1 << 0 | 1 << 31)) == 1 << 31) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                if ((src & (1 << 29 | 1 << 30)) == 1 << 29) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                reg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0);
                src &= 1 << 0 | 1 << 1 | 1 << 2 | 1 << 3 | 1 << 4 | 1 << 5 | 1 << 16 | 1 << 18 | 1 << 29 | 1 << 30 | 1 << 31;
                if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 0) != 0) {
                    src |= 1 << 4;
                } else {
                    src |= 1 << 2 | 1 << 5;
                    src &= ~(1 << 1 | 1 << 4);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0, src);
                if (((reg ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0)) & (1 << 0 | 1 << 31)) != 0) {
                    Paging.tlb_flush_all();
                }
                if (((reg ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0)) & 1 << 0) != 0) {
                    if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 0) != 0) {
                        Ia32.change_pm(1);
                    }
                }
                if (((reg ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0)) & 1 << 31) != 0) {
                    if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 31) != 0) {
                        Ia32.change_pg(1);
                    } else {
                        Ia32.change_pg(0);
                    }
                }
                if (((reg ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0)) & 1 << 0) != 0) {
                    if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 0) == 0) {
                        Ia32.change_pm(0);
                    }
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.page_wp, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1 << 16) != 0 ? 0x10 : 0);
                Paging.tlb_update_access_flags();
                break;
            case 2:
                reg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr2);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr2, src);
                // page fault linear address
                break;
            case 3:
                reg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr3);
                Ia32.set_cr3(src);
                break;
            case 4:
                reg = 1 << 8;
                // allow bit
                if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 13) != 0) {
                    reg |= 1 << 7;
                }
                if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 1) != 0) {
                    reg |= 1 << 1 | 1 << 0;
                }
                if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 24) != 0) {
                    reg |= 1 << 9;
                }
                if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 25) != 0) {
                    reg |= 1 << 10;
                }
                if ((src & ~reg) != 0) {
                    // if (src & 0xfffffc00) {
                    if ((src & 0xfffff800) != 0) {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                    if ((src & ~reg) != 1 << 3) {
                        // XXX: debug extentionは警告しない
                        Interface.ia32_warning(s_0, va(src));
                    }
                }
                reg = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4, src);
                if (((reg ^ ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4)) & (1 << 4 | 1 << 7 | 1 << 5 | 1 << 1 | 1 << 0 | 1 << 9 | 1 << 10)) != 0) {
                    Paging.tlb_flush_all();
                }
                break;
            default:
                Interface.ia32_panic(s_1, va(idx));
                // NOTREACHED
                break;
            }
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void MOV_RdCd() {
        int out = 0;
        int op = 0;
        int idx = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0)) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            idx = op >>> 3 & 7;
            switch (idx) {
            case 0:
                st32(out, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0));
                break;
            case 2:
                st32(out, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr2));
                break;
            case 3:
                st32(out, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr3));
                break;
            case 4:
                st32(out, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4));
                break;
            default:
                Interface.ia32_panic(s_2, va(idx));
                // NOTREACHED
                break;
            }
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LMSW_Ew(int op) {
        int src = 0;
        int madr = 0;
        int cr0 = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 0) {
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
                }
                madr = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            }
            cr0 = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & ~0xe);
            // can't switch back from protected mode
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) | src & 0xf);
            // TS, EM, MP, PE
            if ((cr0 & 1 << 0) == 0 && (src & 1 << 0) != 0) {
                Ia32.change_pm(1);
            }
            return;
        }
        Exception.exception(Exception_h.GP_EXCEPTION, 0);
    }

    public static void SMSW_Ew(int op) {
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
                st32(ld32(Ia32.reg32_b20 + op * 4), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 0xffff);
            } else {
                st16(ld32(Ia32.reg16_b20 + op * 4), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 0xffff);
            }
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 0xffff);
        }
    }

    public static void CLTS() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0)) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & ~(1 << 3));
    }

    public static void ARPL_EwGw() {
        int op = 0;
        int madr = 0;
        int src = 0;
        int dst = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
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
                dst = ldu16(ld32(Ia32.reg16_b20 + op * 4));
                if ((dst & 3) < (src & 3)) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                    dst &= ~3;
                    dst |= src & 3;
                    st16(ld32(Ia32.reg16_b20 + op * 4), dst & 0xffff);
                } else {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                }
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
                }
                madr = Resolve_h.calc_ea_dst(op);
                dst = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
                if ((dst & 3) < (src & 3)) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                    dst &= ~3;
                    dst |= src & 3;
                    Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, dst & 0xffff);
                } else {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                }
            }
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    /**
     * DPL
     */
    public static void LAR_GwEw() {
        final int fp = enter(48);
        final int sel = fp + 0;
        int out = 0;
        int op = 0;
        int h = 0;
        int rv = 0;
        int selector = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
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
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                    }
                    selector = ldu16(ld32(Ia32.reg16_b20 + op * 4));
                } else {
                    int __t = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                    }
                    __t = Resolve_h.calc_ea_dst(op);
                    selector = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
                }
                out = ld32(Ia32.reg16_b53 + op * 4);
            }
            rv = Segments.parse_selector(sel, selector);
            if (rv < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                leave(fp + 48);
                return;
            }
            if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0) {
                // code or data segment
                if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0 || ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
                    // data or non-conforming code segment
                    if (ldu8(sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) || ldu8(sel + selector_t.desc + descriptor_t.dpl) < ldu16(sel + selector_t.rpl)) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                        leave(fp + 48);
                        return;
                    }
                }
            } else {
                // system segment
                switch (ldu8(sel + selector_t.desc + descriptor_t.type)) {
                case 0x01:
                case 0x02:
                case 0x03:
                case 0x04:
                case 0x05:
                case 0x09:
                case 0x0b:
                case 0x0c:
                    break;
                default:
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                    leave(fp + 48);
                    return;
                }
            }
            h = Paging_h.cpu_lmemoryread_d(ld32(sel + selector_t.addr) + 4, 1 << 2 | 0);
            st16(out, h & 0xff00);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            leave(fp + 48);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
        leave(fp + 48);
    }

    public static void LAR_GdEw() {
        final int fp = enter(48);
        final int sel = fp + 0;
        int out = 0;
        int op = 0;
        int h = 0;
        int rv = 0;
        int selector = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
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
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                    }
                    selector = ld32(ld32(Ia32.reg32_b20 + op * 4));
                } else {
                    int __t = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                    }
                    __t = Resolve_h.calc_ea_dst(op);
                    selector = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
                }
                out = ld32(Ia32.reg32_b53 + op * 4);
            }
            rv = Segments.parse_selector(sel, selector & 0xffff);
            if (rv < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                leave(fp + 48);
                return;
            }
            if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0) {
                // code or data segment
                if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0 || ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
                    // data or non-conforming code segment
                    if (ldu8(sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) || ldu8(sel + selector_t.desc + descriptor_t.dpl) < ldu16(sel + selector_t.rpl)) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                        leave(fp + 48);
                        return;
                    }
                }
            } else {
                // system segment
                switch (ldu8(sel + selector_t.desc + descriptor_t.type)) {
                case 0x01:
                case 0x02:
                case 0x03:
                case 0x04:
                case 0x05:
                case 0x09:
                case 0x0b:
                case 0x0c:
                    break;
                default:
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                    leave(fp + 48);
                    return;
                }
            }
            h = Paging_h.cpu_lmemoryread_d(ld32(sel + selector_t.addr) + 4, 1 << 2 | 0);
            st32(out, h & 0x00ffff00);
            // 0x00fxff00, x?
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            leave(fp + 48);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
        leave(fp + 48);
    }

    public static void LSL_GwEw() {
        final int fp = enter(48);
        final int sel = fp + 0;
        int out = 0;
        int op = 0;
        int rv = 0;
        int selector = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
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
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                    }
                    selector = ldu16(ld32(Ia32.reg16_b20 + op * 4));
                } else {
                    int __t = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                    }
                    __t = Resolve_h.calc_ea_dst(op);
                    selector = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
                }
                out = ld32(Ia32.reg16_b53 + op * 4);
            }
            rv = Segments.parse_selector(sel, selector);
            if (rv < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                leave(fp + 48);
                return;
            }
            if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0) {
                // code or data segment
                if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0 || ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
                    // data or non-conforming code segment
                    if (ldu8(sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) || ldu8(sel + selector_t.desc + descriptor_t.dpl) < ldu16(sel + selector_t.rpl)) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                        leave(fp + 48);
                        return;
                    }
                }
            } else {
                // system segment
                switch (ldu8(sel + selector_t.desc + descriptor_t.type)) {
                case 0x01:
                case 0x02:
                case 0x03:
                case 0x09:
                case 0x0b:
                    break;
                default:
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                    leave(fp + 48);
                    return;
                }
            }
            st16(out, ld32(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) & 0xffff);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            leave(fp + 48);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
        leave(fp + 48);
    }

    public static void LSL_GdEw() {
        final int fp = enter(48);
        final int sel = fp + 0;
        int out = 0;
        int op = 0;
        int rv = 0;
        int selector = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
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
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                    }
                    selector = ld32(ld32(Ia32.reg32_b20 + op * 4));
                } else {
                    int __t = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                    }
                    __t = Resolve_h.calc_ea_dst(op);
                    selector = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
                }
                out = ld32(Ia32.reg32_b53 + op * 4);
            }
            rv = Segments.parse_selector(sel, selector & 0xffff);
            if (rv < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                leave(fp + 48);
                return;
            }
            if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0) {
                // code or data segment
                if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0 || ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
                    // data or non-conforming code segment
                    if (ldu8(sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) || ldu8(sel + selector_t.desc + descriptor_t.dpl) < ldu16(sel + selector_t.rpl)) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                        leave(fp + 48);
                        return;
                    }
                }
            } else {
                // system segment
                switch (ldu8(sel + selector_t.desc + descriptor_t.type)) {
                case 0x01:
                case 0x02:
                case 0x03:
                case 0x09:
                case 0x0b:
                    break;
                default:
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                    leave(fp + 48);
                    return;
                }
            }
            st32(out, ld32(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            leave(fp + 48);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
        leave(fp + 48);
    }

    public static void VERR_Ew(int op) {
        final int fp = enter(48);
        final int sel = fp + 0;
        int madr = 0;
        int rv = 0;
        int selector = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                selector = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                }
                madr = Resolve_h.calc_ea_dst(op);
                selector = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            }
            rv = Segments.parse_selector(sel, selector);
            if (rv < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                leave(fp + 48);
                return;
            }
            // system segment
            if (ldu8(sel + selector_t.desc + descriptor_t.s) == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                leave(fp + 48);
                return;
            }
            // data or non-conforming code segment
            if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0 || ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
                if (ldu8(sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) || ldu8(sel + selector_t.desc + descriptor_t.dpl) < ldu16(sel + selector_t.rpl)) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                    leave(fp + 48);
                    return;
                }
            }
            // code segment is not readable
            if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                leave(fp + 48);
                return;
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            leave(fp + 48);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
        leave(fp + 48);
    }

    public static void VERW_Ew(int op) {
        final int fp = enter(48);
        final int sel = fp + 0;
        int madr = 0;
        int rv = 0;
        int selector = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
                }
                selector = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
                }
                madr = Resolve_h.calc_ea_dst(op);
                selector = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            }
            rv = Segments.parse_selector(sel, selector);
            if (rv < 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                leave(fp + 48);
                return;
            }
            // system segment || code segment
            if (ldu8(sel + selector_t.desc + descriptor_t.s) == 0 || ldu8(sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                leave(fp + 48);
                return;
            }
            // data segment is not writable
            if (ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                leave(fp + 48);
                return;
            }
            // privilege level
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > ldu8(sel + selector_t.desc + descriptor_t.dpl) || ldu16(sel + selector_t.rpl) > ldu8(sel + selector_t.desc + descriptor_t.dpl)) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 6));
                leave(fp + 48);
                return;
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            leave(fp + 48);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
        leave(fp + 48);
    }

    public static void MOV_DdRd() {
        int src = 0;
        int op = 0;
        int idx = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0)) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 28) & 1 << 13) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24) | 1 << 13);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 28, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 28) & ~(1 << 13));
                Exception.exception(Exception_h.DB_EXCEPTION, 0);
            }
            src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            idx = op >>> 3 & 7;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + idx * 4, src);
            switch (idx) {
            case 0:
            case 1:
            case 2:
            case 3:
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + idx * 4, src);
                break;
            case 6:
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24, src);
                break;
            case 7:
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 28, src);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.bp, 0);
                break;
            default:
                Interface.ia32_panic(s_3, va(idx));
                // NOTREACHED
                break;
            }
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void MOV_RdDd() {
        int out = 0;
        int op = 0;
        int idx = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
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
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0)) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 28) & 1 << 13) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24) | 1 << 13);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 28, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 28) & ~(1 << 13));
                Exception.exception(Exception_h.DB_EXCEPTION, 0);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            idx = op >>> 3 & 7;
            switch (idx) {
            case 0:
            case 1:
            case 2:
            case 3:
                st32(out, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + idx * 4));
                break;
            case 4:
            case 6:
                st32(out, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24) & 0x0000f00f | 0xffff0ff0);
                break;
            case 7:
                st32(out, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 28));
                break;
            default:
                Interface.ia32_panic(s_4, va(idx));
                // NOTREACHED
                break;
            }
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void INVD() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0)) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
    }

    public static void WBINVD() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0)) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
    }

    public static void INVLPG(int op) {
        int sdp = 0;
        int madr = 0;
        int idx = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0)) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
            }
            madr = Resolve_h.calc_ea_dst(op);
            idx = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base);
            sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
            if (ldu8(sdp + descriptor_t.valid) == 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            switch (ldu8(sdp + descriptor_t.type)) {
            case 4:
            case 5:
            case 6:
            case 7:
                if (Integer.compareUnsigned(madr, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) <= 0) {
                    Exception.exception(idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION, 0);
                }
                break;
            default:
                if (Integer.compareUnsigned(madr, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION, 0);
                }
                break;
            }
            Paging.tlb_flush_page(ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + madr);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void _LOCK() {
    }

    public static void HLT() {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, -1);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.hlt, 1);
    }

    public static void RSM() {
        Interface.ia32_panic(s_5, 0);
    }

    public static void RDMSR() {
        int idx = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0)) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        idx = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
        switch (idx) {
        case 0x174:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, (int) (ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_cs) >>> 32 & (0xffffffff & 0xffffffffL)));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, (int) (ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_cs) & (0xffffffff & 0xffffffffL)));
            break;
        case 0x175:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, (int) (ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_esp) >>> 32 & (0xffffffff & 0xffffffffL)));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, (int) (ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_esp) & (0xffffffff & 0xffffffffL)));
            break;
        case 0x176:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, (int) (ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_eip) >>> 32 & (0xffffffff & 0xffffffffL)));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, (int) (ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_eip) & (0xffffffff & 0xffffffffL)));
            break;
        case 0x10:
            RDTSC();
            break;
        case 0x2c:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, 0x00000000);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, 0xfee00800);
            break;
            // case 0x1b:
            // CPU_EDX = 0x00000000;
            // CPU_EAX = 0x00000010;
            // break;
        default:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, 0));
            // EXCEPTION(GP_EXCEPTION, 0); // XXX: とりあえず通す
            break;
        }
    }

    public static void WRMSR() {
        int idx = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0)) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        idx = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
        switch (idx) {
        case 0x174:
            st64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_cs, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d) & 0xffffffffL) << 32 | ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d) & 0xffffffffL);
            break;
        case 0x175:
            st64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_esp, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d) & 0xffffffffL) << 32 | ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d) & 0xffffffffL);
            break;
        case 0x176:
            st64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_eip, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d) & 0xffffffffL) << 32 | ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d) & 0xffffffffL);
            break;
            // MTRR への書き込み時 tlb_flush_all();
        default:
            break;
        }
    }

    public static void RDTSC() {
        if (ldu8(Pccore.np2cfg + NP2CFG.consttsc) != 0) {
            // CPUクロックに依存しないカウンタ値にする
            long tsc_tmp = 0;
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) != -1) {
                tsc_tmp = ld64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc) - (Integer.divideUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) * ld32(Pccore.pccore + PCCORE.maxmultiple), ld32(Pccore.pccore + PCCORE.multiple)) & 0xffffffffL);
            } else {
                tsc_tmp = ld64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, (int) (tsc_tmp >>> 32 & (0xffffffff & 0xffffffffL)));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, (int) (tsc_tmp & (0xffffffff & 0xffffffffL)));
        } else {
            // CPUクロックに依存するカウンタ値にする
            long tsc_tmp = 0;
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) != -1) {
                tsc_tmp = ld64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc) - (Integer.divideUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) * ld32(Pccore.pccore + PCCORE.maxmultiple), ld32(Pccore.pccore + PCCORE.multiple)) & 0xffffffffL);
            } else {
                tsc_tmp = ld64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc);
            }
            RDTSC_tsc_cur += Long.divideUnsigned((tsc_tmp - RDTSC_tsc_last) * (ld32(Pccore.pccore + PCCORE.multiple) & 0xffffffffL), ld32(Pccore.pccore + PCCORE.maxmultiple) & 0xffffffffL);
            RDTSC_tsc_last = tsc_tmp;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, (int) (RDTSC_tsc_cur >>> 32 & (0xffffffff & 0xffffffffL)));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, (int) (RDTSC_tsc_cur & (0xffffffff & 0xffffffffL)));
        }
        if (gameport_tsccounter < 2147483647) {
            gameport_tsccounter++;
        }
    }

    public static void RDPMC() {
        int idx = 0;
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 8) == 0) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0)) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
        }
        idx = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
        switch (idx) {
        default:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, 0));
        }
    }

    public static void MOV_TdRd() {
        Interface.ia32_panic(s_6, 0);
    }

    public static void MOV_RdTd() {
        Interface.ia32_panic(s_7, 0);
    }

    /**
     * 中途半端＆ノーチェック注意
     */
    public static void SYSENTER() {
        // SEPなしならUD(無効オペコード例外)を発生させる
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 11) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        // プロテクトモードチェック
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        // MSRレジスタチェック
        if (ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_cs) == 0L) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & ~(1 << 17 | 1 << 9 | 1 << 16));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, (int) ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_cs) & 0xffff);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2) + 8 & 0xffff);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, (int) ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_esp));
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, (int) ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_eip));
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl, 0);
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 3 ? 1 << 3 : 0);
    }

    /**
     * 中途半端＆ノーチェック注意
     */
    public static void SYSEXIT() {
        // SEPなしならUD(無効オペコード例外)を発生させる
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 11) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        }
        // プロテクトモードチェック
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        // MSRレジスタチェック
        if (ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_cs) == 0L) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        // 特権レベルチェック
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, (int) ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_cs) + 16 & 0xffff);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4, (int) ld64(Ia32.i386msr + 8 + I386MSR_anon.reg + I386MSR_REG.ia32_sysenter_cs) + 24 & 0xffff);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d));
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d));
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl, 3);
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 3 ? 1 << 3 : 0);
    }
}

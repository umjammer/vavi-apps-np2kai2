// ported from np2kai: i386c/ia32/instructions/misc_inst.c

package vavi.apps.np2kai2.i386c.ia32.instructions;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Inst_table;
import vavi.apps.np2kai2.i386c.ia32.Interface;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386CPUID;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * misc_inst.c
 */
@SuppressWarnings("unused")
public final class Misc_inst {

    private Misc_inst() {}

    public static final int fp_AddrSize = fn((Fn.V_) Misc_inst::AddrSize);
    public static final int fp_LEA_GdM = fn((Fn.V_) Misc_inst::LEA_GdM);
    public static final int fp_LEA_GwM = fn((Fn.V_) Misc_inst::LEA_GwM);
    public static final int fp_LOADALL = fn((Fn.V_) Misc_inst::LOADALL);
    public static final int fp_LOADALL286 = fn((Fn.V_) Misc_inst::LOADALL286);
    public static final int fp_OpSize = fn((Fn.V_) Misc_inst::OpSize);
    public static final int fp_Prefix_CS = fn((Fn.V_) Misc_inst::Prefix_CS);
    public static final int fp_Prefix_DS = fn((Fn.V_) Misc_inst::Prefix_DS);
    public static final int fp_Prefix_ES = fn((Fn.V_) Misc_inst::Prefix_ES);
    public static final int fp_Prefix_FS = fn((Fn.V_) Misc_inst::Prefix_FS);
    public static final int fp_Prefix_GS = fn((Fn.V_) Misc_inst::Prefix_GS);
    public static final int fp_Prefix_SS = fn((Fn.V_) Misc_inst::Prefix_SS);
    public static final int fp_SALC = fn((Fn.V_) Misc_inst::SALC);
    public static final int fp_UD2 = fn((Fn.V_) Misc_inst::UD2);
    public static final int fp_XLAT = fn((Fn.V_) Misc_inst::XLAT);
    public static final int fp__2byte_ESC16 = fn((Fn.V_) Misc_inst::_2byte_ESC16);
    public static final int fp__2byte_ESC32 = fn((Fn.V_) Misc_inst::_2byte_ESC32);
    public static final int fp__3byte_38ESC = fn((Fn.V_) Misc_inst::_3byte_38ESC);
    public static final int fp__3byte_38ESC_16 = fn((Fn.V_) Misc_inst::_3byte_38ESC_16);
    public static final int fp__3byte_3AESC = fn((Fn.V_) Misc_inst::_3byte_3AESC);
    public static final int fp__CPUID = fn((Fn.V_) Misc_inst::_CPUID);
    public static final int fp__NOP = fn((Fn.V_) Misc_inst::_NOP);

    static final int s_0 = cstr("AuthenticAMD");
    static final int s_1 = cstr("%s%u MHz");
    static final int s_2 = cstr("LOADALL286: not implemented yet.");
    static final int s_3 = cstr("LOADALL: not implemented yet.");

    public static void LEA_GwM() {
        int out = 0;
        int op = 0;
        int dst = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
            dst = Resolve_h.calc_ea_dst(op);
            st16(out, dst & 0xffff);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LEA_GdM() {
        int out = 0;
        int op = 0;
        int dst = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
            dst = Resolve_h.calc_ea_dst(op);
            st32(out, dst);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void _NOP() {
        // In real mode/VM86 the NOP hook is only used by the option Sound BIOS
        // area and the main BIOS area.  Avoid calling ia32_bioscall() for every
        // ordinary NOP executed by guest software.
        // Protected mode is intentionally left on the legacy path because the
        // same NOP hook is also used by the PCI BIOS32 entry point.
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            int adrs = 0;
            adrs = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d) + (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2) << 4);
            if (Integer.compareUnsigned(adrs, 0xc8000) >= 0 && Integer.compareUnsigned(adrs, 0xd8000) < 0 || Integer.compareUnsigned(adrs, 0xf8000) >= 0 && Integer.compareUnsigned(adrs, 0x100000) < 0) {
                Interface.ia32_bioscall();
            }
        } else {
            Interface.ia32_bioscall();
        }
    }

    public static void UD2() {
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void XLAT() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used) == 0 ? Cpu_h.CPU_DS_INDEX : ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base));
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l)));
        } else {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d) + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l)));
        }
    }

    public static void _CPUID() {
        final int fp = enter(64);
        switch (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d)) {
        case 0:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor) | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 1) << 8 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 2) << 16 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 3) << 24);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 4) | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 4 + 1) << 8 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 4 + 2) << 16 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 4 + 3) << 24);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 8) | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 8 + 1) << 8 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 8 + 2) << 16 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 8 + 3) << 24);
            break;
        case 1:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, (ld32(Ia32.i386cpuid + I386CPUID.cpu_family) >>> 4 & 0xff) << 20 | (ld32(Ia32.i386cpuid + I386CPUID.cpu_model) >>> 4 & 0xf) << 16 | (ld32(Ia32.i386cpuid + I386CPUID.cpu_family) & 0xf) << 8 | (ld32(Ia32.i386cpuid + I386CPUID.cpu_model) & 0xf) << 4 | ld32(Ia32.i386cpuid + I386CPUID.cpu_stepping) & 0xf);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386cpuid + I386CPUID.cpu_brandid));
            if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 19) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d) | 8 << 8);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & (1 << 0 | 1 << 9 | 1 << 19 | 1 << 20 | 1 << 23));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & (1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 23 | 1 << 24 | 1 << 25 | 1 << 19 | 1 << 26 | 1 << 11));
            break;
        case 2:
            if (Integer.compareUnsigned(ld32(Ia32.i386cpuid + I386CPUID.cpu_family), 6) >= 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, 0x1);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, 0x43);
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, 0);
            }
            break;
        case 0x80000000:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, 0x80000004);
            if (Libc.strncmp(Ia32.i386cpuid + I386CPUID.cpu_vendor, s_0, 12) == 0) {
                // AMD判定
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor) | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 1) << 8 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 2) << 16 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 3) << 24);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 4) | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 4 + 1) << 8 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 4 + 2) << 16 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 4 + 3) << 24);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 8) | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 8 + 1) << 8 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 8 + 2) << 16 | ldu8(Ia32.i386cpuid + I386CPUID.cpu_vendor + 8 + 3) << 24);
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, 0);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, 0);
            }
            break;
        case 0x80000001:
            if (Libc.strncmp(Ia32.i386cpuid + I386CPUID.cpu_vendor, s_0, 12) == 0) {
                // AMD判定
                if (Integer.compareUnsigned(ld32(Ia32.i386cpuid + I386CPUID.cpu_family), 6) >= 0 || ld32(Ia32.i386cpuid + I386CPUID.cpu_family) == 5 && Integer.compareUnsigned(ld32(Ia32.i386cpuid + I386CPUID.cpu_model), 6) >= 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, ld32(Ia32.i386cpuid + I386CPUID.cpu_family) + 1 << 8 | ld32(Ia32.i386cpuid + I386CPUID.cpu_model) << 4 | ld32(Ia32.i386cpuid + I386CPUID.cpu_stepping));
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, ld32(Ia32.i386cpuid + I386CPUID.cpu_family) << 8 | ld32(Ia32.i386cpuid + I386CPUID.cpu_model) << 4 | ld32(Ia32.i386cpuid + I386CPUID.cpu_stepping));
                }
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, 0);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, 0);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ex_ecx) & 1 << 6);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ex) & (1 << 31 | 1 << 30));
            break;
        case 0x80000002:
        case 0x80000003:
        case 0x80000004:
            {
                int clkMHz = 0;
                final int cpu_brandstringbuf = fp + 0;
                fill(cpu_brandstringbuf, 0, 64);
                st8(cpu_brandstringbuf, 0);
                int stroffset = (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d) - 0x80000002) * 16;
                clkMHz = Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 1000) / 1000;
                Libc.sprintf(cpu_brandstringbuf, s_1, va(Ia32.i386cpuid + I386CPUID.cpu_brandstring, clkMHz));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, ldu8(cpu_brandstringbuf + stroffset) | ldu8(cpu_brandstringbuf + stroffset + 1) << 8 | ldu8(cpu_brandstringbuf + stroffset + 2) << 16 | ldu8(cpu_brandstringbuf + stroffset + 3) << 24);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d, ldu8(cpu_brandstringbuf + stroffset + 4) | ldu8(cpu_brandstringbuf + stroffset + 4 + 1) << 8 | ldu8(cpu_brandstringbuf + stroffset + 4 + 2) << 16 | ldu8(cpu_brandstringbuf + stroffset + 4 + 3) << 24);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ldu8(cpu_brandstringbuf + stroffset + 8) | ldu8(cpu_brandstringbuf + stroffset + 8 + 1) << 8 | ldu8(cpu_brandstringbuf + stroffset + 8 + 2) << 16 | ldu8(cpu_brandstringbuf + stroffset + 8 + 3) << 24);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, ldu8(cpu_brandstringbuf + stroffset + 12) | ldu8(cpu_brandstringbuf + stroffset + 12 + 1) << 8 | ldu8(cpu_brandstringbuf + stroffset + 12 + 2) << 16 | ldu8(cpu_brandstringbuf + stroffset + 12 + 3) << 24);
            }
            break;
        }
        leave(fp + 64);
    }

    /**
     * undoc 8086
     */
    public static void SALC() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) != 0 ? 0xff : 0);
    }

    /**
     * undoc 286
     */
    public static void LOADALL286() {
        Interface.ia32_panic(s_2, 0);
    }

    /**
     * undoc 386
     */
    public static void LOADALL() {
        Interface.ia32_panic(s_3, 0);
    }

    public static void OpSize() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0 ? 1 : 0);
    }

    public static void AddrSize() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.as_32) == 0 ? 1 : 0);
    }

    public static void _2byte_ESC16() {
        int op = 0;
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
        if (ld32(Inst_table.insttable_2byte660F_32 + op * 4) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0 ? 1 : 0)) {
            Fn.V_(ld32(Inst_table.insttable_2byte660F_32 + op * 4)).call();
        } else if (ld32(Inst_table.insttable_2byteF20F_32 + op * 4) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) == 0xf2) {
            Fn.V_(ld32(Inst_table.insttable_2byteF20F_32 + op * 4)).call();
        } else if (ld32(Inst_table.insttable_2byteF30F_32 + op * 4) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) == 0xf3) {
            Fn.V_(ld32(Inst_table.insttable_2byteF30F_32 + op * 4)).call();
        } else {
            Fn.V_(ld32(Inst_table.insttable_2byte + op * 4)).call();
        }
    }

    public static void _2byte_ESC32() {
        int op = 0;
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
        if (ld32(Inst_table.insttable_2byte660F_32 + op * 4) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0 ? 1 : 0)) {
            Fn.V_(ld32(Inst_table.insttable_2byte660F_32 + op * 4)).call();
        } else if (ld32(Inst_table.insttable_2byteF20F_32 + op * 4) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) == 0xf2) {
            Fn.V_(ld32(Inst_table.insttable_2byteF20F_32 + op * 4)).call();
        } else if (ld32(Inst_table.insttable_2byteF30F_32 + op * 4) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) == 0xf3) {
            Fn.V_(ld32(Inst_table.insttable_2byteF30F_32 + op * 4)).call();
        } else {
            Fn.V_(ld32(Inst_table.insttable_2byte + 1024 + op * 4)).call();
        }
    }

    public static void _3byte_38ESC() {
        int op = 0;
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 9) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        } else {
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
            if (ld32(Inst_table.insttable_3byte660F38_32 + op * 4) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0 ? 1 : 0)) {
                Fn.V_(ld32(Inst_table.insttable_3byte660F38_32 + op * 4)).call();
                return;
            } else if (ld32(Inst_table.insttable_3byteF20F38_32 + op * 4) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) == 0xf2) {
                Fn.V_(ld32(Inst_table.insttable_3byteF20F38_32 + op * 4)).call();
                return;
            } else if (ld32(Inst_table.insttable_2byte0F38_32 + op * 4) != 0) {
                Fn.V_(ld32(Inst_table.insttable_2byte0F38_32 + op * 4)).call();
                return;
            } else {
                Exception.exception(Exception_h.UD_EXCEPTION, 0);
            }
        }
    }

    public static void _3byte_38ESC_16() {
        int op = 0;
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 9) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        } else {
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
            if (ld32(Inst_table.insttable_3byte660F38_32 + op * 4) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0 ? 1 : 0)) {
                Fn.V_(ld32(Inst_table.insttable_3byte660F38_32 + op * 4)).call();
                return;
            } else if (ld32(Inst_table.insttable_3byteF20F38_16 + op * 4) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.rep_used) == 0xf2) {
                Fn.V_(ld32(Inst_table.insttable_3byteF20F38_16 + op * 4)).call();
                return;
            } else if (ld32(Inst_table.insttable_2byte0F38_32 + op * 4) != 0) {
                Fn.V_(ld32(Inst_table.insttable_2byte0F38_32 + op * 4)).call();
                return;
            } else {
                Exception.exception(Exception_h.UD_EXCEPTION, 0);
            }
        }
    }

    public static void _3byte_3AESC() {
        int op = 0;
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature_ecx) & 1 << 9) == 0) {
            Exception.exception(Exception_h.UD_EXCEPTION, 0);
        } else {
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
            if (ld32(Inst_table.insttable_3byte660F3A_32 + op * 4) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0 ? 1 : 0)) {
                Fn.V_(ld32(Inst_table.insttable_3byte660F3A_32 + op * 4)).call();
                return;
            } else if (ld32(Inst_table.insttable_2byte0F3A_32 + op * 4) != 0) {
                Fn.V_(ld32(Inst_table.insttable_2byte0F3A_32 + op * 4)).call();
                return;
            } else {
                Exception.exception(Exception_h.UD_EXCEPTION, 0);
            }
        }
    }

    public static void Prefix_ES() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used, 1);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, Cpu_h.CPU_ES_INDEX);
    }

    public static void Prefix_CS() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used, 1);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, Cpu_h.CPU_CS_INDEX);
    }

    public static void Prefix_SS() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used, 1);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, Cpu_h.CPU_SS_INDEX);
    }

    public static void Prefix_DS() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used, 1);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, Cpu_h.CPU_DS_INDEX);
    }

    public static void Prefix_FS() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used, 1);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, Cpu_h.CPU_FS_INDEX);
    }

    public static void Prefix_GS() {
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_used, 1);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base, Cpu_h.CPU_GS_INDEX);
    }
}

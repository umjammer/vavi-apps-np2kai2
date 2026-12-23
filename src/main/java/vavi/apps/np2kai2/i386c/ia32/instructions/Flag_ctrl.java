// ported from np2kai: i386c/ia32/instructions/flag_ctrl.c

package vavi.apps.np2kai2.i386c.ia32.instructions;

import vavi.apps.np2kai2.i386c.ia32.Cpu;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * flag_ctrl.c
 */
@SuppressWarnings("unused")
public final class Flag_ctrl {

    private Flag_ctrl() {}

    public static final int fp_CLC = fn((Fn.V_) Flag_ctrl::CLC);
    public static final int fp_CLD = fn((Fn.V_) Flag_ctrl::CLD);
    public static final int fp_CLI = fn((Fn.V_) Flag_ctrl::CLI);
    public static final int fp_CMC = fn((Fn.V_) Flag_ctrl::CMC);
    public static final int fp_LAHF = fn((Fn.V_) Flag_ctrl::LAHF);
    public static final int fp_POPFD_Fd = fn((Fn.V_) Flag_ctrl::POPFD_Fd);
    public static final int fp_POPF_Fw = fn((Fn.V_) Flag_ctrl::POPF_Fw);
    public static final int fp_PUSHFD_Fd = fn((Fn.V_) Flag_ctrl::PUSHFD_Fd);
    public static final int fp_PUSHF_Fw = fn((Fn.V_) Flag_ctrl::PUSHF_Fw);
    public static final int fp_SAHF = fn((Fn.V_) Flag_ctrl::SAHF);
    public static final int fp_STC = fn((Fn.V_) Flag_ctrl::STC);
    public static final int fp_STD = fn((Fn.V_) Flag_ctrl::STD);
    public static final int fp_STI = fn((Fn.V_) Flag_ctrl::STI);

    /**
     * flag contol instructions
     */
    public static void STC() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
    }

    public static void CLC() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
    }

    public static void CMC() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) ^ 1 << 0);
    }

    public static void CLD() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 10));
    }

    public static void STD() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 10);
    }

    public static void LAHF() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 0 | 1 << 2 | 1 << 4 | 1 << 6 | 1 << 7) | 0x2);
    }

    public static void SAHF() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & (1 << 0 | 1 << 2 | 1 << 4 | 1 << 6 | 1 << 7) | 0x2);
    }

    /**
     * PUSHF/POPF
     */
    public static void PUSHF_Fw() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0 || (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12 == 3) {
            int flags = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 0xf7ff | (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0 ? 1 << 11 : 0) | 2;
            flags = flags & (1 << 0 | 1 << 2 | 1 << 4 | 1 << 6 | 1 << 7 | 1 << 8 | 1 << 9 | 1 << 10 | 1 << 11 | 3 << 12 | 1 << 14) | 2;
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    {
                        int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                        Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, flags);
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                    }
                } else {
                    {
                        int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                        Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, flags);
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                    }
                }
            }
            return;
        }
        // VM86 && IOPL != 3
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 0) != 0) {
            int flags = 0;
            if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 20) != 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            flags = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 0xf7ff | (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0 ? 1 << 11 : 0) | 2;
            flags = flags & (1 << 0 | 1 << 2 | 1 << 4 | 1 << 6 | 1 << 7 | 1 << 8 | 1 << 9 | 1 << 10 | 1 << 11 | 3 << 12 | 1 << 14) | 2;
            flags = flags & ~(1 << 9) | ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 19) != 0 ? 1 << 9 : 0);
            flags = flags | 3 << 12;
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    {
                        int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                        Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, flags);
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                    }
                } else {
                    {
                        int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                        Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, flags);
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                    }
                }
            }
            return;
        }
        Exception.exception(Exception_h.GP_EXCEPTION, 0);
    }

    public static void PUSHFD_Fd() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0 || (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12 == 3) {
            int flags = (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 0xfffff7ff | (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0 ? 1 << 11 : 0) | 2) & ~(1 << 16 | 1 << 17);
            flags = flags & (1 << 0 | 1 << 2 | 1 << 4 | 1 << 6 | 1 << 7 | 1 << 8 | 1 << 9 | 1 << 10 | 1 << 11 | 3 << 12 | 1 << 14 | 1 << 16 | 1 << 17 | 1 << 18 | 1 << 19 | 1 << 20 | 1 << 21) | 2;
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    {
                        int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                        Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, flags);
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                    }
                } else {
                    {
                        int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                        Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, flags);
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                    }
                }
            }
            return;
        }
        // VM86 && IOPL != 3
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 0) != 0) {
            int flags = 0;
            if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 20) != 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            flags = (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 0xfffff7ff | (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0 ? 1 << 11 : 0) | 2) & ~(1 << 16 | 1 << 17 | 1 << 19 | 1 << 20);
            flags = flags & (1 << 0 | 1 << 2 | 1 << 4 | 1 << 6 | 1 << 7 | 1 << 8 | 1 << 9 | 1 << 10 | 1 << 11 | 3 << 12 | 1 << 14 | 1 << 16 | 1 << 17 | 1 << 18 | 1 << 19 | 1 << 20 | 1 << 21) | 2;
            flags = flags & ~(1 << 9) | ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 19) != 0 ? 1 << 9 : 0);
            flags |= 3 << 12;
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    {
                        int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                        Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, flags);
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                    }
                } else {
                    {
                        int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                        Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, flags);
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                    }
                }
            }
            return;
        }
        Exception.exception(Exception_h.GP_EXCEPTION, 0);
    }

    public static void POPF_Fw() {
        int flags = 0;
        int mask = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
            // Real Mode
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                    }
                } else {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                    }
                }
            }
            mask = 1 << 9 | 3 << 12;
        } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
            // Protected Mode
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                    }
                } else {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                    }
                }
            }
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 0) {
                mask = 1 << 9 | 3 << 12;
            } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) <= (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12) {
                mask = 1 << 9;
            } else {
                mask = 0;
            }
        } else if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12 == 3) {
            // Virtual-8086 Mode, IOPL == 3
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                    }
                } else {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                    }
                }
            }
            mask = 1 << 9;
        } else {
            // Virtual-8086 Mode, IOPL != 3
            if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 0) != 0) {
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            flags = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                        }
                    } else {
                        {
                            flags = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                        }
                    }
                }
                if ((flags & 1 << 9) != 0 && (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 20) != 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                flags = flags & ~(1 << 19) | ((flags & 1 << 9) != 0 ? 1 << 19 : 0);
                mask = 1 << 19;
            } else {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
                flags = 0;
                mask = 0;
            }
        }
        Ia32.set_eflags(flags, mask);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
        {
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.baseclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock));
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, 0);
            }
        }
    }

    public static void POPFD_Fd() {
        int flags = 0;
        int mask = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
            // Real Mode
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                    }
                } else {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                    }
                }
            }
            flags &= ~(1 << 16 | 1 << 19 | 1 << 20);
            mask = 1 << 9 | 3 << 12 | 1 << 16 | 1 << 19 | 1 << 20;
        } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
            // Protected Mode
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                    }
                } else {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                    }
                }
            }
            flags &= ~(1 << 16);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 0) {
                flags &= ~(1 << 20 | 1 << 19);
                mask = 1 << 9 | 3 << 12 | 1 << 16 | 1 << 19 | 1 << 20;
            } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) <= (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12) {
                flags &= ~(1 << 20 | 1 << 19);
                mask = 1 << 9 | 1 << 16 | 1 << 19 | 1 << 20;
            } else {
                mask = 1 << 16;
            }
        } else if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12 == 3) {
            // Virtual-8086 Mode, IOPL == 3
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                    }
                } else {
                    {
                        flags = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                    }
                }
            }
            mask = 1 << 9;
        } else {
            // Virtual-8086 Mode, IOPL != 3
            if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 0) != 0) {
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            flags = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                        }
                    } else {
                        {
                            flags = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                        }
                    }
                }
                if ((flags & 1 << 9) != 0 && (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 20) != 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                flags = flags & ~(1 << 19) | ((flags & 1 << 9) != 0 ? 1 << 19 : 0);
                mask = 1 << 19 | 1 << 16;
            } else {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
                flags = 0;
                mask = 0;
            }
        }
        Ia32.set_eflags(flags, mask);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
        {
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.baseclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock));
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, 0);
            }
        }
    }

    public static void STI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12) {
                    if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 1) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 3) {
                        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 20) != 0) {
                            Exception.exception(Exception_h.GP_EXCEPTION, 0);
                        } else {
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) | 1 << 19);
                            return;
                        }
                    } else {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                }
            } else {
                if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12 < 3) {
                    if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 0) != 0) {
                        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 20) != 0) {
                            Exception.exception(Exception_h.GP_EXCEPTION, 0);
                        } else {
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) | 1 << 19);
                            return;
                        }
                    } else {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                }
            }
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 9);
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap, (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 1 << 8) == 1 << 8 ? 1 : 0);
        Cpu.exec_1step();
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24) | 1 << 14);
            Exception.interrupt(1, Exception_h.INTR_TYPE_EXCEPTION, 0, 0);
        }
        {
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.baseclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock));
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, 0);
            }
        }
    }

    public static void CLI() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12) {
                    if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 1) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 3) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & ~(1 << 19));
                        return;
                    } else {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                }
            } else {
                if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12 < 3) {
                    if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 0) != 0) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & ~(1 << 19));
                        return;
                    } else {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                }
            }
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 9));
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap, 0);
    }
}

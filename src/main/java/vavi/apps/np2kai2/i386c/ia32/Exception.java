// ported from np2kai: i386c/ia32/exception.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.struct.descriptor_t_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon_2;
import vavi.apps.np2kai2.struct.selector_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * exception.c
 */
@SuppressWarnings("unused")
public final class Exception {

    private Exception() {}

    public static final int exception_str = alloc(80, 4);
    public static final int exctype = alloc(80, 4);
    public static final int dftable = alloc(64, 4);

    static final int s_0 = cstr("DE_EXCEPTION");
    static final int s_1 = cstr("DB_EXCEPTION");
    static final int s_2 = cstr("NMI_EXCEPTION");
    static final int s_3 = cstr("BP_EXCEPTION");
    static final int s_4 = cstr("OF_EXCEPTION");
    static final int s_5 = cstr("BR_EXCEPTION");
    static final int s_6 = cstr("UD_EXCEPTION");
    static final int s_7 = cstr("NM_EXCEPTION");
    static final int s_8 = cstr("DF_EXCEPTION");
    static final int s_9 = cstr("CoProcesser Segment Overrun");
    static final int s_10 = cstr("TS_EXCEPTION");
    static final int s_11 = cstr("NP_EXCEPTION");
    static final int s_12 = cstr("SS_EXCEPTION");
    static final int s_13 = cstr("GP_EXCEPTION");
    static final int s_14 = cstr("PF_EXCEPTION");
    static final int s_15 = cstr("Reserved");
    static final int s_16 = cstr("MF_EXCEPTION");
    static final int s_17 = cstr("AC_EXCEPTION");
    static final int s_18 = cstr("MC_EXCEPTION");
    static final int s_19 = cstr("XF_EXCEPTION");
    static final int s_20 = cstr("exception: catch triple fault!");
    static final int s_21 = cstr("exception: unknown exception (%d)");
    static final int s_22 = cstr("interrupt: gate descriptor type is invalid (type = %d)");
    static final int s_23 = cstr("interrupt: 16bit gate && VM86");

    /** initial values of the static data */
    public static void init_() {
        init32(exception_str,
                s_0, s_1, s_2, s_3, s_4, s_5, s_6, s_7, s_8, s_9, s_10, s_11, s_12, s_13, s_14, s_15,
                s_16, s_17, s_18, s_19);
        init32(exctype, 1, 0, 0, 0, 0, 0, 0, 0, 3, 0, 1, 1, 1, 1, 2);
        init32(dftable, 0, 0, 0, 1);
        init32(dftable + 16, 0, 1, 0, 1);
        init32(dftable + 32, 0, 1, 1, 1);
        init32(dftable + 48, 1, 1, 1, 1);
    }

    public static void exception(int num, int error_code) {
        int errorp = 0;
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.nerror, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.nerror) + 1 & 0xff);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.nerror) >= 3 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.nerror) == 2 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.prev_exception) == Exception_h.DF_EXCEPTION) {
            // Triple fault
            Interface.ia32_panic(s_20, 0);
        }
        switch (num) {
        case Exception_h.UD_EXCEPTION:
        case Exception_h.DE_EXCEPTION:
        case Exception_h.DB_EXCEPTION:
        case Exception_h.BR_EXCEPTION:
        case Exception_h.NM_EXCEPTION:
        case Exception_h.MF_EXCEPTION:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d));
            }
            // FALLTHROUGH
        case Exception_h.NMI_EXCEPTION:
        case Exception_h.BP_EXCEPTION:
        case Exception_h.OF_EXCEPTION:
            errorp = 0;
            break;
        case Exception_h.DF_EXCEPTION:
            errorp = 1;
            error_code = 0;
            break;
        case Exception_h.AC_EXCEPTION:
            error_code = 0;
            // FALLTHROUGH
        case Exception_h.TS_EXCEPTION:
        case Exception_h.NP_EXCEPTION:
        case Exception_h.SS_EXCEPTION:
        case Exception_h.GP_EXCEPTION:
        case Exception_h.PF_EXCEPTION:
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d));
            }
            errorp = 1;
            break;
        default:
            Interface.ia32_panic(s_21, va(num));
            break;
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.nerror) >= 2) {
            if (ld32(dftable + ld32(exctype + ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.prev_exception) * 4) * 16 + ld32(exctype + num * 4) * 4) != 0) {
                num = Exception_h.DF_EXCEPTION;
                errorp = 1;
                error_code = 0;
            }
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.prev_exception, num & 0xff);
        interrupt(num, Exception_h.INTR_TYPE_EXCEPTION, errorp, error_code);
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.nerror, 0);
        Libc.longjmp(Cpu.exec_1step_jmpbuf, 1);
        throw unreachable();
    }

    public static void interrupt(int num, int intrtype, int errorp, int error_code) {
        final int fp = enter(32);
        final int gsd = fp + 0;
        int idt_idx = 0;
        int new_ip = 0;
        int new_cs = 0;
        int exc_errcode = 0;
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
            // real mode
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 20);
            }
            idt_idx = num * 4;
            if (Integer.compareUnsigned(idt_idx + 3, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_limit)) > 0) {
                exception(Exception_h.GP_EXCEPTION, idt_idx + 2);
            }
            if (intrtype == Exception_h.INTR_TYPE_EXTINTR && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.hlt) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.hlt, 0);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 0xf7ff | (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0 ? 1 << 11 : 0) | 2);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            {
                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w));
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & ~(1 << 8 | 1 << 9 | 1 << 18 | 1 << 16));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap, 0);
            new_ip = Cpumem.memp_read16_fast(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_base) + idt_idx);
            new_cs = Cpumem.memp_read16_fast(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_base) + idt_idx + 2);
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        } else {
            // protected mode
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 200);
            }
            // Linux, FreeBSD, NetBSD, OpenBSD system call
            idt_idx = num * 8;
            exc_errcode = idt_idx + 2;
            if (intrtype != Exception_h.INTR_TYPE_SOFTINTR) {
                exc_errcode++;
            }
            if (Integer.compareUnsigned(idt_idx + 7, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_limit)) > 0) {
                exception(Exception_h.GP_EXCEPTION, exc_errcode);
            }
            // load a gate descriptor from interrupt descriptor table
            Libc.memset(gsd, 0, descriptor_t.SIZEOF);
            Segments.load_descriptor(gsd, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_base) + idt_idx);
            if (ldu8(gsd + descriptor_t.valid) == 0) {
                exception(Exception_h.GP_EXCEPTION, exc_errcode);
            }
            if (ldu8(gsd + descriptor_t.s) != 0) {
                exception(Exception_h.GP_EXCEPTION, exc_errcode);
            }
            switch (ldu8(gsd + descriptor_t.type)) {
            case 0x05:
            case 0x06:
            case 0x0e:
            case 0x07:
            case 0x0f:
                break;
            default:
                exception(Exception_h.GP_EXCEPTION, exc_errcode);
                break;
            }
            // 5.10.1.1. 例外／割り込みハンドラ・プロシージャの保護
            if (intrtype == Exception_h.INTR_TYPE_SOFTINTR && ldu8(gsd + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                exception(Exception_h.GP_EXCEPTION, exc_errcode);
            }
            if (ldu8(gsd + descriptor_t.p) == 0) {
                exception(Exception_h.NP_EXCEPTION, exc_errcode);
            }
            if (intrtype == Exception_h.INTR_TYPE_EXTINTR && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.hlt) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.hlt, 0);
            }
            switch (ldu8(gsd + descriptor_t.type)) {
            case 0x05:
                interrupt_task_gate(gsd, intrtype, errorp, error_code);
                break;
            case 0x06:
            case 0x0e:
            case 0x07:
            case 0x0f:
                interrupt_intr_or_trap(gsd, intrtype, errorp, error_code);
                break;
            default:
                exception(Exception_h.GP_EXCEPTION, exc_errcode);
                break;
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
        leave(fp + 32);
    }

    public static void interrupt_task_gate(int gsdp, int intrtype, int errorp, int error_code) {
        final int fp = enter(48);
        final int task_sel = fp + 0;
        int exc_errcode = 0;
        int rv = 0;
        rv = Segments.parse_selector(task_sel, ldu16(gsdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.selector));
        exc_errcode = ldu16(task_sel + selector_t.idx);
        if (intrtype != Exception_h.INTR_TYPE_SOFTINTR) {
            exc_errcode++;
        }
        if (rv < 0 || ldu8(task_sel + selector_t.ldt) != 0 || ldu8(task_sel + selector_t.desc + descriptor_t.s) != 0) {
            exception(Exception_h.GP_EXCEPTION, exc_errcode);
        }
        // check gate type
        switch (ldu8(task_sel + selector_t.desc + descriptor_t.type)) {
        case 0x01:
        case 0x09:
            break;
        case 0x03:
        case 0x0b:
            // FALLTHROUGH
        default:
            exception(Exception_h.GP_EXCEPTION, exc_errcode);
            break;
        }
        // not present
        if (Segments.selector_is_not_present(task_sel) != 0) {
            exception(Exception_h.NP_EXCEPTION, exc_errcode);
        }
        Task.task_switch(task_sel, Task_h.TASK_SWITCH_INTR);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        if (errorp != 0) {
            if (ldu8(task_sel + selector_t.desc + descriptor_t.type) == 0x09) {
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, error_code);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    } else {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, error_code);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    }
                }
            } else {
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, error_code & 0xffff);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    } else {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, error_code & 0xffff);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    }
                }
            }
        }
        // out of range
        if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            exception(Exception_h.GP_EXCEPTION, 0);
        }
        leave(fp + 48);
    }

    public static void interrupt_intr_or_trap(int gsdp, int intrtype, int errorp, int error_code) {
        final int fp = enter(80);
        final int cs_sel = fp + 0;
        final int ss_sel = fp + 36;
        int stacksize = 0;
        int old_flags = 0;
        int new_flags = 0;
        int mask = 0;
        int sp = 0;
        int new_ip = 0;
        final int new_sp_p = fp + 72;
        int old_ip = 0;
        int old_sp = 0;
        int old_cs = 0;
        int old_ss = 0;
        final int new_ss_p = fp + 76;
        int is32bit = 0;
        int exc_errcode = 0;
        int rv = 0;
        new_ip = ld32(gsdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.offset);
        old_ss = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4);
        old_cs = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2);
        old_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d);
        old_sp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
        old_flags = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 0xfffff7ff | (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0 ? 1 << 11 : 0) | 2;
        new_flags = (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 0xfffff7ff | (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0 ? 1 << 11 : 0) | 2) & ~(1 << 8 | 1 << 16 | 1 << 14 | 1 << 17);
        mask = 1 << 8 | 1 << 16 | 1 << 14 | 1 << 17;
        switch (ldu8(gsdp + descriptor_t.type)) {
        case 0x06:
        case 0x0e:
            new_flags &= ~(1 << 9);
            mask |= 1 << 9;
            break;
        case 0x07:
        case 0x0f:
            break;
        default:
            Interface.ia32_panic(s_22, va(ldu8(gsdp + descriptor_t.type)));
            break;
        }
        exc_errcode = ldu16(gsdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.selector) & ~3;
        if (intrtype != Exception_h.INTR_TYPE_SOFTINTR) {
            exc_errcode++;
        }
        rv = Segments.parse_selector(cs_sel, ldu16(gsdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.selector));
        if (rv < 0) {
            exception(Exception_h.GP_EXCEPTION, exc_errcode);
        }
        // check segment type
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.s) == 0) {
            exception(Exception_h.GP_EXCEPTION, exc_errcode);
        }
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0) {
            exception(Exception_h.GP_EXCEPTION, exc_errcode);
        }
        // check privilege level
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) > ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            exception(Exception_h.GP_EXCEPTION, exc_errcode);
        }
        // not present
        if (Segments.selector_is_not_present(cs_sel) != 0) {
            exception(Exception_h.NP_EXCEPTION, exc_errcode);
        }
        is32bit = (ldu8(gsdp + descriptor_t.type) & 0x08) != 0 ? 1 : 0;
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0 && ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            stacksize = errorp != 0 ? 12 : 10;
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
            } else {
                // VM86
                if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) != 0) {
                    // 16.3.1.1
                    exception(Exception_h.GP_EXCEPTION, exc_errcode);
                }
                stacksize += 8;
            }
            if (is32bit != 0) {
                stacksize *= 2;
            }
            // get stack pointer from TSS
            Task.get_stack_pointer_from_tss(ldu8(cs_sel + selector_t.desc + descriptor_t.dpl), new_ss_p, new_sp_p);
            // parse stack segment descriptor
            rv = Segments.parse_selector(ss_sel, ldu16(new_ss_p));
            // update exception error code
            exc_errcode = ldu16(ss_sel + selector_t.idx);
            if (intrtype != Exception_h.INTR_TYPE_SOFTINTR) {
                exc_errcode++;
            }
            if (rv < 0) {
                exception(Exception_h.TS_EXCEPTION, exc_errcode);
            }
            // check privilege level
            if (ldu16(ss_sel + selector_t.rpl) != ldu8(cs_sel + selector_t.desc + descriptor_t.dpl)) {
                exception(Exception_h.TS_EXCEPTION, exc_errcode);
            }
            if (ldu8(ss_sel + selector_t.desc + descriptor_t.dpl) != ldu8(cs_sel + selector_t.desc + descriptor_t.dpl)) {
                exception(Exception_h.TS_EXCEPTION, exc_errcode);
            }
            // stack segment must be writable data segment.
            if (ldu8(ss_sel + selector_t.desc + descriptor_t.s) == 0) {
                exception(Exception_h.TS_EXCEPTION, exc_errcode);
            }
            if (ldu8(ss_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0) {
                exception(Exception_h.TS_EXCEPTION, exc_errcode);
            }
            if (ldu8(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
                exception(Exception_h.TS_EXCEPTION, exc_errcode);
            }
            // not present
            if (Segments.selector_is_not_present(ss_sel) != 0) {
                exception(Exception_h.SS_EXCEPTION, exc_errcode);
            }
            // check stack room size
            Cpu_mem.cpu_stack_push_check(ldu16(ss_sel + selector_t.idx), ss_sel + selector_t.desc, ld32(new_sp_p), stacksize, ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0);
            // out of range
            if (Integer.compareUnsigned(new_ip, ld32(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                exception(Exception_h.GP_EXCEPTION, 0);
            }
            Segments.load_ss(ldu16(ss_sel + selector_t.selector), ss_sel + selector_t.desc, ldu8(cs_sel + selector_t.desc + descriptor_t.dpl));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(new_sp_p));
            Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu8(cs_sel + selector_t.desc + descriptor_t.dpl));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            if (is32bit != 0) {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
                    {
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                            {
                                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10));
                                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                            }
                        } else {
                            {
                                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10));
                                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                            }
                        }
                    }
                    {
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                            {
                                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8));
                                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                            }
                        } else {
                            {
                                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8));
                                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                            }
                        }
                    }
                    {
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                            {
                                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6));
                                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                            }
                        } else {
                            {
                                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6));
                                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                            }
                        }
                    }
                    {
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                            {
                                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
                                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                            }
                        } else {
                            {
                                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
                                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                            }
                        }
                    }
                    Segments.load_segreg(Cpu_h.CPU_GS_INDEX, 0, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 5 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 5 * descriptor_t.SIZEOF + descriptor_t.valid, 0);
                    Segments.load_segreg(Cpu_h.CPU_FS_INDEX, 0, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 4 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 4 * descriptor_t.SIZEOF + descriptor_t.valid, 0);
                    Segments.load_segreg(Cpu_h.CPU_DS_INDEX, 0, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 3 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 3 * descriptor_t.SIZEOF + descriptor_t.valid, 0);
                    Segments.load_segreg(Cpu_h.CPU_ES_INDEX, 0, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg, Exception_h.GP_EXCEPTION);
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + descriptor_t.valid, 0);
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, old_ss);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    } else {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, old_ss);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, old_sp);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    } else {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, old_sp);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, old_flags);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    } else {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, old_flags);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, old_cs);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    } else {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, old_cs);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, old_ip);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    } else {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, old_ip);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    }
                }
                if (errorp != 0) {
                    {
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                            {
                                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, error_code);
                                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                            }
                        } else {
                            {
                                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, error_code);
                                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                            }
                        }
                    }
                }
            } else {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
                    Interface.ia32_panic(s_23, 0);
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, old_ss);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    } else {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, old_ss);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, old_sp & 0xffff);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    } else {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, old_sp & 0xffff);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, old_flags & 0xffff);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    } else {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, old_flags & 0xffff);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, old_cs);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    } else {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, old_cs);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, old_ip & 0xffff);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    } else {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, old_ip & 0xffff);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    }
                }
                if (errorp != 0) {
                    {
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                            {
                                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, error_code & 0xffff);
                                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                            }
                        } else {
                            {
                                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, error_code & 0xffff);
                                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                            }
                        }
                    }
                }
            }
        } else {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
                exception(Exception_h.GP_EXCEPTION, exc_errcode);
            }
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0 && ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) != ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                exception(Exception_h.GP_EXCEPTION, exc_errcode);
            }
            stacksize = errorp != 0 ? 8 : 6;
            if (is32bit != 0) {
                stacksize *= 2;
            }
            // check stack room size
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                sp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
            } else {
                sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            }
            // 17.1
            // コールゲート、割り込みゲート、またはトラップゲートを通じて
            // プログラムの制御を他のコード・セグメントに移行するときは、
            // 移行中に使用されるオペランド・サイズは使用されるゲートの
            // タイプ（16 ビットまたは32 ビット）によって決まる（移行命
            // 令のD フラグ、プリフィックスのいずれにもよらない）。
            Cpu_mem.cpu_stack_push_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, stacksize, is32bit);
            // out of range
            if (Integer.compareUnsigned(new_ip, ld32(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                exception(Exception_h.GP_EXCEPTION, 0);
            }
            Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            if (is32bit != 0) {
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, old_flags);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    } else {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, old_flags);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, old_cs);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    } else {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, old_cs);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, old_ip);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    } else {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, old_ip);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    }
                }
                if (errorp != 0) {
                    {
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                            {
                                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, error_code);
                                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                            }
                        } else {
                            {
                                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                                Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, error_code);
                                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                            }
                        }
                    }
                }
            } else {
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, old_flags & 0xffff);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    } else {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, old_flags & 0xffff);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, old_cs);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    } else {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, old_cs);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, old_ip & 0xffff);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    } else {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, old_ip & 0xffff);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    }
                }
                if (errorp != 0) {
                    {
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                            {
                                int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, error_code & 0xffff);
                                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                            }
                        } else {
                            {
                                int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                                Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, error_code & 0xffff);
                                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                            }
                        }
                    }
                }
            }
        }
        Ia32.set_eflags(new_flags, mask);
        leave(fp + 80);
    }
}

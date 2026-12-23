// ported from np2kai: i386c/ia32/ctrlxfer.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_INST;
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
 * ctrlxfer.c
 */
@SuppressWarnings("unused")
public final class Ctrlxfer {

    private Ctrlxfer() {}

    static final int s_0 = cstr("IRET_pm: 16bit mode");

    public static void JMPfar_pm(int selector, int new_ip) {
        final int fp = enter(48);
        final int jmp_sel = fp + 0;
        int rv = 0;
        rv = Segments.parse_selector(jmp_sel, selector);
        if (rv < 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(jmp_sel + selector_t.idx));
        }
        if (ldu8(jmp_sel + selector_t.desc + descriptor_t.s) != 0) {
            // check segment type
            if (ldu8(jmp_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(jmp_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0) {
                // data segment
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(jmp_sel + selector_t.idx));
            }
            // code segment descriptor
            JMPfar_pm_code_segment(jmp_sel, new_ip);
        } else {
            // system descriptor
            switch (ldu8(jmp_sel + selector_t.desc + descriptor_t.type)) {
            case 0x04:
            case 0x0c:
                JMPfar_pm_call_gate(jmp_sel);
                break;
            case 0x05:
                JMPfar_pm_task_gate(jmp_sel);
                break;
            case 0x01:
            case 0x09:
                JMPfar_pm_tss(jmp_sel);
                break;
            case 0x03:
            case 0x0b:
                // FALLTHROUGH
            default:
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(jmp_sel + selector_t.idx));
                break;
            }
        }
        leave(fp + 48);
    }

    /**
     * JMPfar: code segment
     */
    public static void JMPfar_pm_code_segment(int cs_sel, int new_ip) {
        // check privilege level
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
            // 下巻 p.119 4.8.1.1.
            if (ldu16(cs_sel + selector_t.rpl) > ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) != ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
        } else {
            // 下巻 p.120 4.8.1.2.
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) > ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
        }
        // not present
        if (Segments.selector_is_not_present(cs_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // out of range
        if (Integer.compareUnsigned(new_ip, ld32(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl));
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
    }

    /**
     * JMPfar: call gate
     */
    public static void JMPfar_pm_call_gate(int callgate_sel) {
        final int fp = enter(48);
        final int cs_sel = fp + 0;
        int rv = 0;
        // check privilege level
        if (ldu8(callgate_sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(callgate_sel + selector_t.idx));
        }
        if (ldu8(callgate_sel + selector_t.desc + descriptor_t.dpl) < ldu16(callgate_sel + selector_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(callgate_sel + selector_t.idx));
        }
        // not present
        if (Segments.selector_is_not_present(callgate_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(callgate_sel + selector_t.idx));
        }
        // parse code segment selector
        rv = Segments.parse_selector(cs_sel, ldu16(callgate_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.selector));
        if (rv < 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // check segment type
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.s) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // check privilege level
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
            // 下巻 p.119 4.8.1.1.
            if (ldu16(cs_sel + selector_t.rpl) > ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) != ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
        } else {
            // 下巻 p.120 4.8.1.2.
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) > ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
        }
        // not present
        if (Segments.selector_is_not_present(cs_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // out of range
        if (Integer.compareUnsigned(ld32(callgate_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.offset), ld32(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl));
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(callgate_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.offset));
        leave(fp + 48);
    }

    /**
     * JMPfar: task gate
     */
    public static void JMPfar_pm_task_gate(int taskgate_sel) {
        final int fp = enter(48);
        final int tss_sel = fp + 0;
        int rv = 0;
        // check privilege level
        if (ldu8(taskgate_sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(taskgate_sel + selector_t.idx));
        }
        if (ldu8(taskgate_sel + selector_t.desc + descriptor_t.dpl) < ldu16(taskgate_sel + selector_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(taskgate_sel + selector_t.idx));
        }
        // not present
        if (Segments.selector_is_not_present(taskgate_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(taskgate_sel + selector_t.idx));
        }
        // parse tss selector
        rv = Segments.parse_selector(tss_sel, ldu16(taskgate_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.selector));
        if (rv < 0 || ldu8(tss_sel + selector_t.ldt) != 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        // check descriptor type
        switch (ldu8(tss_sel + selector_t.desc + descriptor_t.type)) {
        case 0x01:
        case 0x09:
            break;
        case 0x03:
        case 0x0b:
            // FALLTHROUGH
        default:
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
            break;
        }
        // not present
        if (Segments.selector_is_not_present(tss_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        Task.task_switch(tss_sel, Task_h.TASK_SWITCH_JMP);
        // out of range
        if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        leave(fp + 48);
    }

    /**
     * JMPfar: TSS
     */
    public static void JMPfar_pm_tss(int tss_sel) {
        // check privilege level
        if (ldu8(tss_sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        if (ldu8(tss_sel + selector_t.desc + descriptor_t.dpl) < ldu16(tss_sel + selector_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        // not present
        if (Segments.selector_is_not_present(tss_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        Task.task_switch(tss_sel, Task_h.TASK_SWITCH_JMP);
        // out of range
        if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
    }

    public static void CALLfar_pm(int selector, int new_ip) {
        final int fp = enter(48);
        final int call_sel = fp + 0;
        int rv = 0;
        rv = Segments.parse_selector(call_sel, selector);
        if (rv < 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(call_sel + selector_t.idx));
        }
        if (ldu8(call_sel + selector_t.desc + descriptor_t.s) != 0) {
            // code or data segment descriptor
            if (ldu8(call_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(call_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0) {
                // data segment
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(call_sel + selector_t.idx));
            }
            // code segment descriptor
            CALLfar_pm_code_segment(call_sel, new_ip);
        } else {
            // system descriptor
            switch (ldu8(call_sel + selector_t.desc + descriptor_t.type)) {
            case 0x04:
            case 0x0c:
                CALLfar_pm_call_gate(call_sel);
                break;
            case 0x05:
                CALLfar_pm_task_gate(call_sel);
                break;
            case 0x01:
            case 0x09:
                CALLfar_pm_tss(call_sel);
                break;
            case 0x03:
            case 0x0b:
                // FALLTHROUGH
            default:
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(call_sel + selector_t.idx));
                break;
            }
        }
        leave(fp + 48);
    }

    public static void current_stack_push16(int sp, int value, int ss32) {
        int mask = 0;
        int new_sp = 0;
        mask = ss32 != 0 ? 0xffffffff : 0x0000ffff;
        new_sp = ld32(sp) - 2 & mask;
        Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, new_sp, value);
        st32(sp, new_sp);
    }

    public static void current_stack_push32(int sp, int value, int ss32) {
        int mask = 0;
        int new_sp = 0;
        mask = ss32 != 0 ? 0xffffffff : 0x0000ffff;
        new_sp = ld32(sp) - 4 & mask;
        Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, new_sp, value);
        st32(sp, new_sp);
    }

    public static void commit_current_stack_pointer(int sp) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, sp);
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, sp & 0xffff);
        }
    }

    /**
     * CALLfar_pm: code segment
     */
    public static void CALLfar_pm_code_segment(int cs_sel, int new_ip) {
        final int fp = enter(16);
        int sp = 0;
        final int tmp_sp_p = fp + 0;
        // check privilege level
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
            // 下巻 p.119 4.8.1.1.
            if (ldu16(cs_sel + selector_t.rpl) > ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) != ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
        } else {
            // 下巻 p.120 4.8.1.2.
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) > ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
        }
        // not present
        if (Segments.selector_is_not_present(cs_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
            sp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
        } else {
            sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
            Cpu_mem.cpu_stack_push_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 8, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
            // out of range
            if (Integer.compareUnsigned(new_ip, ld32(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            st32(tmp_sp_p, sp);
            current_stack_push32(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? 1 : 0);
            current_stack_push32(tmp_sp_p, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? 1 : 0);
        } else {
            Cpu_mem.cpu_stack_push_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 4, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
            // out of range
            if (Integer.compareUnsigned(new_ip, ld32(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            st32(tmp_sp_p, sp);
            current_stack_push16(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? 1 : 0);
            current_stack_push16(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? 1 : 0);
        }
        // Commit only after all faultable stack writes succeeded.
        commit_current_stack_pointer(ld32(tmp_sp_p));
        Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl));
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        leave(fp + 16);
    }

    public static void CALLfar_pm_call_gate(int callgate_sel) {
        final int fp = enter(48);
        final int cs_sel = fp + 0;
        int rv = 0;
        // check privilege level
        if (ldu8(callgate_sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(callgate_sel + selector_t.idx));
        }
        if (ldu8(callgate_sel + selector_t.desc + descriptor_t.dpl) < ldu16(callgate_sel + selector_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(callgate_sel + selector_t.idx));
        }
        // not present
        if (Segments.selector_is_not_present(callgate_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(callgate_sel + selector_t.idx));
        }
        // parse code segment descriptor
        rv = Segments.parse_selector(cs_sel, ldu16(callgate_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.selector));
        if (rv < 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // check segment type
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.s) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // check privilege level
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) > ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // not present
        if (Segments.selector_is_not_present(cs_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // out of range
        if (Integer.compareUnsigned(ld32(callgate_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.offset), ld32(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0 && ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            CALLfar_pm_call_gate_more_privilege(callgate_sel, cs_sel);
        } else {
            CALLfar_pm_call_gate_same_privilege(callgate_sel, cs_sel);
        }
        leave(fp + 48);
    }

    /**
     * CALLfar_pm: call gate (SAME-PRIVILEGE)
     */
    public static void CALLfar_pm_call_gate_same_privilege(int callgate_sel, int cs_sel) {
        final int fp = enter(16);
        int sp = 0;
        final int tmp_sp_p = fp + 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
            sp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
        } else {
            sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        }
        if (ldu8(callgate_sel + selector_t.desc + descriptor_t.type) == 0x0c) {
            Cpu_mem.cpu_stack_push_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 8, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
            st32(tmp_sp_p, sp);
            current_stack_push32(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? 1 : 0);
            current_stack_push32(tmp_sp_p, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? 1 : 0);
        } else {
            Cpu_mem.cpu_stack_push_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 4, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
            st32(tmp_sp_p, sp);
            current_stack_push16(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? 1 : 0);
            current_stack_push16(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w), ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? 1 : 0);
        }
        // Commit only after all faultable stack writes succeeded.
        commit_current_stack_pointer(ld32(tmp_sp_p));
        Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl));
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(callgate_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.offset));
        leave(fp + 16);
    }

    public static void callgate_stack_push16(int ss_sel, int sp, int value, int ss32, int ucrw) {
        int mask = 0;
        int new_sp = 0;
        int laddr = 0;
        mask = ss32 != 0 ? 0xffffffff : 0x0000ffff;
        new_sp = ld32(sp) - 2 & mask;
        laddr = ld32(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + new_sp;
        Paging_h.cpu_lmemorywrite_w(laddr, value, 1 << 0 | 1 << 2 | ucrw);
        st32(sp, new_sp);
    }

    public static void callgate_stack_push32(int ss_sel, int sp, int value, int ss32, int ucrw) {
        int mask = 0;
        int new_sp = 0;
        int laddr = 0;
        mask = ss32 != 0 ? 0xffffffff : 0x0000ffff;
        new_sp = ld32(sp) - 4 & mask;
        laddr = ld32(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + new_sp;
        Paging_h.cpu_lmemorywrite_d(laddr, value, 1 << 0 | 1 << 2 | ucrw);
        st32(sp, new_sp);
    }

    /**
     * CALLfar_pm: call gate (MORE-PRIVILEGE)
     */
    public static void CALLfar_pm_call_gate_more_privilege(int callgate_sel, int cs_sel) {
        final int fp = enter(192);
        final int param = fp + 0;
        // copy param
        final int ss_sel = fp + 128;
        int stacksize = 0;
        int old_eip = 0;
        int old_esp = 0;
        final int new_esp_p = fp + 164;
        int old_cs = 0;
        int old_ss = 0;
        final int new_ss_p = fp + 168;
        int param_count = 0;
        int i = 0;
        int rv = 0;
        // save register
        old_cs = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2);
        old_ss = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4);
        old_eip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d);
        old_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
            old_esp &= 0xffff;
        }
        // get stack pointer from TSS
        Task.get_stack_pointer_from_tss(ldu8(cs_sel + selector_t.desc + descriptor_t.dpl), new_ss_p, new_esp_p);
        // parse stack segment descriptor
        rv = Segments.parse_selector(ss_sel, ldu16(new_ss_p));
        if (rv < 0) {
            Exception.exception(Exception_h.TS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        // check privilege level
        if (ldu16(ss_sel + selector_t.rpl) != ldu8(cs_sel + selector_t.desc + descriptor_t.dpl)) {
            Exception.exception(Exception_h.TS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        if (ldu8(ss_sel + selector_t.desc + descriptor_t.dpl) != ldu8(cs_sel + selector_t.desc + descriptor_t.dpl)) {
            Exception.exception(Exception_h.TS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        // stack segment must be writable data segment.
        if (ldu8(ss_sel + selector_t.desc + descriptor_t.s) == 0) {
            Exception.exception(Exception_h.TS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        if (ldu8(ss_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0) {
            Exception.exception(Exception_h.TS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        if (ldu8(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
            Exception.exception(Exception_h.TS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        // not present
        if (Segments.selector_is_not_present(ss_sel) != 0) {
            Exception.exception(Exception_h.SS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        param_count = ldu8(callgate_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.count);
        // stack size must be based on call gate type, not target CS D-bit.
        if (ldu8(callgate_sel + selector_t.desc + descriptor_t.type) == 0x0c) {
            stacksize = 16 + param_count * 4;
        } else {
            stacksize = 8 + param_count * 2;
        }
        Cpu_mem.cpu_stack_push_check(ldu16(ss_sel + selector_t.idx), ss_sel + selector_t.desc, ld32(new_esp_p), stacksize, ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0);
        // Page access privilege for the new stack.
        // During a more-privilege call, stack writes are effectively done at
        // the destination privilege level.
        rv = ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) == 3 ? 1 << 3 : 0;
        if (ldu8(callgate_sel + selector_t.desc + descriptor_t.type) == 0x0c) {
            final int tmp_esp_p = fp + 172;
            // Read parameters from old stack before changing CPU state.
            for (i = 0; i < param_count; i++) {
                st32(param + i * 4, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, old_esp + i * 4));
            }
            st32(tmp_esp_p, ld32(new_esp_p));
            // Write the new stack frame without loading SS/CS yet.
            // If #PF happens here, the CPU still points to the original
            // call gate instruction, which is required for a fault.
            callgate_stack_push32(ss_sel, tmp_esp_p, old_ss, ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0, rv);
            callgate_stack_push32(ss_sel, tmp_esp_p, old_esp, ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0, rv);
            for (i = param_count; i > 0; i--) {
                callgate_stack_push32(ss_sel, tmp_esp_p, ld32(param + (i - 1) * 4), ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0, rv);
            }
            callgate_stack_push32(ss_sel, tmp_esp_p, old_cs, ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0, rv);
            callgate_stack_push32(ss_sel, tmp_esp_p, old_eip, ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0, rv);
            // Commit only after all faultable memory accesses succeeded.
            Segments.load_ss(ldu16(ss_sel + selector_t.selector), ss_sel + selector_t.desc, ldu8(ss_sel + selector_t.desc + descriptor_t.dpl));
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(tmp_esp_p));
            } else {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ld32(tmp_esp_p) & 0xffff);
            }
            Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu8(cs_sel + selector_t.desc + descriptor_t.dpl));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(callgate_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.offset));
        } else {
            final int tmp_esp_p = fp + 176;
            for (i = 0; i < param_count; i++) {
                st32(param + i * 4, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, old_esp + i * 2));
            }
            st32(tmp_esp_p, ld32(new_esp_p));
            callgate_stack_push16(ss_sel, tmp_esp_p, old_ss, ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0, rv);
            callgate_stack_push16(ss_sel, tmp_esp_p, old_esp & 0xffff, ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0, rv);
            for (i = param_count; i > 0; i--) {
                callgate_stack_push16(ss_sel, tmp_esp_p, ld32(param + (i - 1) * 4) & 0xffff, ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0, rv);
            }
            callgate_stack_push16(ss_sel, tmp_esp_p, old_cs, ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0, rv);
            callgate_stack_push16(ss_sel, tmp_esp_p, old_eip & 0xffff, ldu8(ss_sel + selector_t.desc + descriptor_t.d) != 0 ? 1 : 0, rv);
            Segments.load_ss(ldu16(ss_sel + selector_t.selector), ss_sel + selector_t.desc, ldu8(ss_sel + selector_t.desc + descriptor_t.dpl));
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(tmp_esp_p));
            } else {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ld32(tmp_esp_p) & 0xffff);
            }
            Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu8(cs_sel + selector_t.desc + descriptor_t.dpl));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(callgate_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.offset));
        }
        leave(fp + 192);
    }

    /**
     * CALLfar_pm: task gate
     */
    public static void CALLfar_pm_task_gate(int taskgate_sel) {
        final int fp = enter(48);
        final int tss_sel = fp + 0;
        int rv = 0;
        // check privilege level
        if (ldu8(taskgate_sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(taskgate_sel + selector_t.idx));
        }
        if (ldu8(taskgate_sel + selector_t.desc + descriptor_t.dpl) < ldu16(taskgate_sel + selector_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(taskgate_sel + selector_t.idx));
        }
        // not present
        if (Segments.selector_is_not_present(taskgate_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(taskgate_sel + selector_t.idx));
        }
        // tss descriptor
        rv = Segments.parse_selector(tss_sel, ldu16(taskgate_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.selector));
        if (rv < 0 || ldu8(tss_sel + selector_t.ldt) != 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        // check descriptor type
        switch (ldu8(tss_sel + selector_t.desc + descriptor_t.type)) {
        case 0x01:
        case 0x09:
            break;
        case 0x03:
        case 0x0b:
            // FALLTHROUGH
        default:
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
            break;
        }
        // not present
        if (Segments.selector_is_not_present(tss_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        Task.task_switch(tss_sel, Task_h.TASK_SWITCH_CALL);
        // out of range
        if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        leave(fp + 48);
    }

    /**
     * CALLfar_pm: TSS
     */
    public static void CALLfar_pm_tss(int tss_sel) {
        // check privilege level
        if (ldu8(tss_sel + selector_t.desc + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        if (ldu8(tss_sel + selector_t.desc + descriptor_t.dpl) < ldu16(tss_sel + selector_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        // not present
        if (Segments.selector_is_not_present(tss_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        Task.task_switch(tss_sel, Task_h.TASK_SWITCH_CALL);
        // out of range
        if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
    }

    /**
     * RETfar_pm
     */
    public static void RETfar_pm(int nbytes) {
        final int fp = enter(112);
        final int cs_sel = fp + 0;
        final int ss_sel = fp + 36;
        final int temp_sel = fp + 72;
        int sdp = 0;
        int sp = 0;
        int new_ip = 0;
        int new_sp = 0;
        int new_cs = 0;
        int new_ss = 0;
        int rv = 0;
        int i = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
            sp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
        } else {
            sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
            Cpu_mem.cpu_stack_pop_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, nbytes + 8, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
            new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, sp);
            new_cs = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 4);
        } else {
            Cpu_mem.cpu_stack_pop_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, nbytes + 4, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
            new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp);
            new_cs = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 2);
        }
        rv = Segments.parse_selector(cs_sel, new_cs);
        if (rv < 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // check segment type
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.s) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // check privilege level
        if (ldu16(cs_sel + selector_t.rpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // if (!SEG_IS_CONFORMING_CODE(&cs_sel.desc) && (cs_sel.desc.dpl > cs_sel.rpl)) {
        // VERBOSE(("RETfar_pm: NON-COMFORMING-CODE-SEGMENT and DPL(%d) > RPL(%d)", cs_sel.desc.dpl, cs_sel.rpl));
        // EXCEPTION(GP_EXCEPTION, cs_sel.idx);
        // }
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) != ldu16(cs_sel + selector_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
        } else {
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) > ldu16(cs_sel + selector_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
        }
        // not present
        if (Segments.selector_is_not_present(cs_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        if (ldu16(cs_sel + selector_t.rpl) == ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            // check code segment limit
            if (Integer.compareUnsigned(new_ip, ld32(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
                nbytes += 8;
            } else {
                nbytes += 4;
            }
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + nbytes);
            } else {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + (nbytes & 0xffff) & 0xffff);
            }
            Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        } else {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
                Cpu_mem.cpu_stack_pop_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 8 + 8 + nbytes, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
                new_sp = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, sp + 8 + nbytes);
                new_ss = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 8 + nbytes + 4);
            } else {
                Cpu_mem.cpu_stack_pop_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 4 + 4 + nbytes, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
                new_sp = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 4 + nbytes);
                new_ss = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 4 + nbytes + 2);
            }
            rv = Segments.parse_selector(ss_sel, new_ss);
            if (rv < 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, rv == -2 ? 0 : ldu16(ss_sel + selector_t.idx));
            }
            // stack segment must be writable data segment.
            if (ldu8(ss_sel + selector_t.desc + descriptor_t.s) == 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
            if (ldu8(ss_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
            if (ldu8(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
            // check privilege level
            if (ldu16(ss_sel + selector_t.rpl) != ldu16(cs_sel + selector_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
            if (ldu8(ss_sel + selector_t.desc + descriptor_t.dpl) != ldu16(cs_sel + selector_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
            // not present
            if (Segments.selector_is_not_present(ss_sel) != 0) {
                Exception.exception(Exception_h.SS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
            }
            // check code segment limit
            if (Integer.compareUnsigned(new_ip, ld32(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            Segments.load_ss(ldu16(ss_sel + selector_t.selector), ss_sel + selector_t.desc, ldu16(cs_sel + selector_t.rpl));
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, new_sp + nbytes);
            } else {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, new_sp + nbytes & 0xffff);
            }
            Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu16(cs_sel + selector_t.rpl));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            // check segment register
            for (i = 0; i < Cpu_h.CPU_SEGREG_NUM; i++) {
                if (i == Cpu_h.CPU_SS_INDEX || i == Cpu_h.CPU_CS_INDEX) {
                    continue;
                }
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + i * descriptor_t.SIZEOF;
                if ((ldu8(sdp + descriptor_t.s) != 0 && ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0 || ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > ldu8(sdp + descriptor_t.dpl)) {
                    // current segment descriptor is invalid
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + i * 2, 0);
                    Libc.memset(sdp, 0, descriptor_t.SIZEOF);
                    continue;
                }
                // Reload segment descriptor
                rv = Segments.parse_selector(temp_sel, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + i * 2));
                if (rv < 0) {
                    // segment register is invalid
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + i * 2, 0);
                    Libc.memset(sdp, 0, descriptor_t.SIZEOF);
                    continue;
                }
                // - system segment
                // - execute-only code segment
                // - data or conforming code segment && CPL > DPL
                if (ldu8(temp_sel + selector_t.desc + descriptor_t.s) == 0 || ldu8(temp_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(temp_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0 && ldu8(temp_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0 || (ldu8(temp_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(temp_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0 || ldu8(temp_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > ldu8(temp_sel + selector_t.desc + descriptor_t.dpl)) {
                    // segment descriptor is invalid
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + i * 2, 0);
                    Libc.memset(sdp, 0, descriptor_t.SIZEOF);
                }
            }
        }
        leave(fp + 112);
    }

    public static void IRET_pm() {
        int sp = 0;
        int new_ip = 0;
        int new_flags = 0;
        int new_cs = 0;
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 17) == 0 && (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 14) != 0) {
            // TASK-RETURN: PE=1, VM=0, NT=1
            IRET_pm_nested_task();
        } else {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                sp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
            } else {
                sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            }
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
                Cpu_mem.cpu_stack_pop_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 12, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
                new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, sp);
                new_cs = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 4);
                new_flags = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, sp + 8);
            } else {
                Cpu_mem.cpu_stack_pop_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 6, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
                new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp);
                new_cs = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 2);
                new_flags = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 4);
            }
            if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 17) != 0) {
                // RETURN-FROM-VIRTUAL-8086-MODE
                IRET_pm_return_from_vm86(new_cs, new_ip, new_flags);
            } else if ((new_flags & 1 << 17) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 0) {
                // RETURN-TO-VIRTUAL-8086-MODE
                IRET_pm_return_to_vm86(new_cs, new_ip, new_flags);
            } else {
                // PROTECTED-MODE-RETURN
                IRET_pm_protected_mode_return(new_cs, new_ip, new_flags);
            }
        }
    }

    /**
     * IRET_pm: NT_FLAG
     */
    public static void IRET_pm_nested_task() {
        final int fp = enter(48);
        final int tss_sel = fp + 0;
        int new_tss = 0;
        int rv = 0;
        new_tss = Task.get_backlink_selector_from_tss();
        rv = Segments.parse_selector(tss_sel, new_tss);
        if (rv < 0 || ldu8(tss_sel + selector_t.ldt) != 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        // check system segment
        if (ldu8(tss_sel + selector_t.desc + descriptor_t.s) != 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        switch (ldu8(tss_sel + selector_t.desc + descriptor_t.type)) {
        case 0x03:
        case 0x0b:
            break;
        case 0x01:
        case 0x09:
            // FALLTHROUGH
        default:
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
            break;
        }
        // not present
        if (Segments.selector_is_not_present(tss_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(tss_sel + selector_t.idx));
        }
        Task.task_switch(tss_sel, Task_h.TASK_SWITCH_IRET);
        // out of range
        if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        leave(fp + 48);
    }

    /**
     * IRET_pm: PROTECTED-MODE-RETURN
     */
    public static void IRET_pm_protected_mode_return(int new_cs, int new_ip, int new_flags) {
        final int fp = enter(48);
        final int cs_sel = fp + 0;
        int rv = 0;
        // PROTECTED-MODE-RETURN
        rv = Segments.parse_selector(cs_sel, new_cs);
        if (rv < 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // check code segment descriptor
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.s) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // check privilege level
        if (ldu16(cs_sel + selector_t.rpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        // if (SEG_IS_CONFORMING_CODE(&cs_sel.desc) && (cs_sel.desc.dpl > cs_sel.rpl)) {
        // VERBOSE(("IRET_pm: CONFORMING-CODE-SEGMENT and DPL(%d) > RPL(%d)", cs_sel.desc.dpl, cs_sel.rpl));
        // EXCEPTION(GP_EXCEPTION, cs_sel.idx);
        // }
        if (ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) != ldu16(cs_sel + selector_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
        } else {
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) > ldu16(cs_sel + selector_t.rpl)) {
                Exception.exception(Exception_h.GP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
        }
        // not present
        if (Segments.selector_is_not_present(cs_sel) != 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
        }
        if (ldu16(cs_sel + selector_t.rpl) > ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
            IRET_pm_protected_mode_return_outer_privilege(cs_sel, new_ip, new_flags);
        } else {
            IRET_pm_protected_mode_return_same_privilege(cs_sel, new_ip, new_flags);
        }
        leave(fp + 48);
    }

    /**
     * IRET_pm: SAME-PRIVILEGE
     */
    public static void IRET_pm_protected_mode_return_same_privilege(int cs_sel, int new_ip, int new_flags) {
        int mask = 0;
        int stacksize = 0;
        // check code segment limit
        if (Integer.compareUnsigned(new_ip, ld32(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        mask = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
            mask |= 1 << 16;
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) <= (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12) {
            mask |= 1 << 9;
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 0) {
            mask |= 3 << 12;
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
                mask |= 1 << 17 | 1 << 19 | 1 << 20;
            }
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
            stacksize = 12;
        } else {
            stacksize = 6;
        }
        // set new register
        Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl));
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + stacksize);
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + (stacksize & 0xffff) & 0xffff);
        }
        Ia32.set_eflags(new_flags, mask);
    }

    /**
     * IRET_pm: OUTER-PRIVILEGE
     */
    public static void IRET_pm_protected_mode_return_outer_privilege(int cs_sel, int new_ip, int new_flags) {
        final int fp = enter(48);
        int sdp = 0;
        final int ss_sel = fp + 0;
        int mask = 0;
        int sp = 0;
        int new_sp = 0;
        int new_ss = 0;
        int rv = 0;
        int i = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
            sp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
        } else {
            sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
            Cpu_mem.cpu_stack_pop_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 20, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
            new_sp = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, sp + 12);
            new_ss = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 16);
        } else {
            Cpu_mem.cpu_stack_pop_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 10, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
            new_sp = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 6);
            new_ss = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 8);
        }
        rv = Segments.parse_selector(ss_sel, new_ss);
        if (rv < 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, rv == -2 ? 0 : ldu16(ss_sel + selector_t.idx));
        }
        // check privilege level
        if (ldu16(ss_sel + selector_t.rpl) != ldu16(cs_sel + selector_t.rpl)) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        // stack segment must be writable data segment.
        if (ldu8(ss_sel + selector_t.desc + descriptor_t.s) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        if (ldu8(ss_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        if (ldu8(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        // not present
        if (Segments.selector_is_not_present(ss_sel) != 0) {
            Exception.exception(Exception_h.SS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
        }
        // check code segment limit
        if (Integer.compareUnsigned(new_ip, ld32(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        mask = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
            mask |= 1 << 16;
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) <= (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12) {
            mask |= 1 << 9;
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) == 0) {
            mask |= 3 << 12;
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
                mask |= 1 << 17 | 1 << 19 | 1 << 20;
            }
        }
        // set new register
        Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu16(cs_sel + selector_t.rpl));
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        Segments.load_ss(ldu16(ss_sel + selector_t.selector), ss_sel + selector_t.desc, ldu16(cs_sel + selector_t.rpl));
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, new_sp);
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, new_sp & 0xffff);
        }
        Ia32.set_eflags(new_flags, mask);
        // check segment register
        for (i = 0; i < Cpu_h.CPU_SEGREG_NUM; i++) {
            if (i != Cpu_h.CPU_CS_INDEX && i != Cpu_h.CPU_SS_INDEX) {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + i * descriptor_t.SIZEOF;
                if ((ldu8(sdp + descriptor_t.s) != 0 && ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0 || ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) && ldu8(sdp + descriptor_t.dpl) < ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl)) {
                    // segment register is invalid
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + i * 2, 0);
                    Libc.memset(sdp, 0, descriptor_t.SIZEOF);
                }
            }
        }
        leave(fp + 48);
    }

    /**
     * IRET_pm: new_flags & VM_FLAG
     */
    public static void IRET_pm_return_to_vm86(int new_cs, int new_ip, int new_flags) {
        final int fp = enter(16);
        final int segsel = fp + 0;
        int sp = 0;
        int new_sp = 0;
        int i = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
            Interface.ia32_panic(s_0, 0);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
            sp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
        } else {
            sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        }
        Cpu_mem.cpu_stack_pop_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 36, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
        new_sp = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, sp + 12);
        st16(segsel + 4, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 16));
        st16(segsel, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 20));
        st16(segsel + 6, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 24));
        st16(segsel + 8, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 28));
        st16(segsel + 10, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, sp + 32));
        st16(segsel + 2, new_cs);
        for (i = 0; i < Cpu_h.CPU_SEGREG_NUM; i++) {
            Segments.segdesc_init(i, ldu16(segsel + i * 2), Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + i * descriptor_t.SIZEOF);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, new_sp);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip & 0xffff);
        // to VM86 mode
        Ia32.set_eflags(new_flags, 3 << 12 | 1 << 9 | 1 << 17 | 1 << 16 | 1 << 19 | 1 << 20);
        leave(fp + 16);
    }

    /**
     * IRET_pm: VM_FLAG
     */
    public static void IRET_pm_return_from_vm86(int new_cs, int new_ip, int new_flags) {
        int stacksize = 0;
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12 == 3) {
            // vme_emulate:
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
                stacksize = 12;
            } else {
                stacksize = 6;
            }
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + stacksize);
            } else {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + stacksize & 0xffff);
            }
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            Ia32.set_eflags(new_flags, 1 << 9 | 1 << 16);
            return;
        }
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 0) != 0) {
            // Virtual-8086 mode extensions emulate IRET in VM86 when
            // IOPL < 3.  The real IF bit is not modified; the IF bit
            // from the stack image is copied to VIF instead.  If the
            // guest is trying to enable virtual interrupts while VIP is
            // set, the operation traps to the VM86 monitor.
            if ((new_flags & 1 << 9) != 0 && (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 20) != 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) != 0) {
                stacksize = 12;
            } else {
                stacksize = 6;
            }
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + stacksize);
            } else {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + (stacksize & 0xffff) & 0xffff);
            }
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            new_flags = new_flags & ~(1 << 19) | ((new_flags & 1 << 9) != 0 ? 1 << 19 : 0) | ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 9;
            Ia32.set_eflags(new_flags, 1 << 19 | 1 << 16);
            return;
        }
        Exception.exception(Exception_h.GP_EXCEPTION, 0);
    }
}

// ported from np2kai: i386c/ia32/task.c

package vavi.apps.np2kai2.i386c.ia32;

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
import vavi.apps.np2kai2.struct.selector_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * task.c
 */
@SuppressWarnings("unused")
public final class Task {

    private Task() {}

    static final int s_0 = cstr("set_task_busy: already busy(%04x:%08x)");
    static final int s_1 = cstr("get_stack_pointer_from_tss: task register is invalid (%d)\n");
    static final int s_2 = cstr("get_backlink_selector_from_tss: task register has invalid type (%d)\n");
    static final int s_3 = cstr("task_switch: current task descriptor type is invalid.");
    static final int s_4 = cstr("task_switch: descriptor type is invalid.");
    static final int s_5 = cstr("task_switch: task switch type is invalid");
    static final int s_6 = cstr("task_switch: new task is not busy");

    public static void set_task_busy(int selector) {
        int addr = 0;
        int h = 0;
        addr = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_base) + (selector & ~7);
        h = Paging_h.cpu_lmemoryread_d(addr + 4, 1 << 2 | 0);
        if ((h & 1 << 9) == 0) {
            h |= 1 << 9;
            Paging_h.cpu_lmemorywrite_d(addr + 4, h, 1 << 0 | 1 << 2 | 0);
        } else {
            Interface.ia32_panic(s_0, va(selector, h));
        }
    }

    public static void set_task_free(int selector) {
        int addr = 0;
        int h = 0;
        // freeは何度実行してもよい　実機確認済み
        addr = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_base) + (selector & ~7);
        h = Paging_h.cpu_lmemoryread_d(addr + 4, 1 << 2 | 0);
        h &= ~(1 << 9);
        Paging_h.cpu_lmemorywrite_d(addr + 4, h, 1 << 0 | 1 << 2 | 0);
    }

    public static void load_tr(int selector) {
        final int fp = enter(48);
        final int task_sel = fp + 0;
        int rv = 0;
        int iobase = 0;
        rv = Segments.parse_selector(task_sel, selector);
        if (rv < 0 || ldu8(task_sel + selector_t.ldt) != 0 || ldu8(task_sel + selector_t.desc + descriptor_t.s) != 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(task_sel + selector_t.idx));
        }
        // check descriptor type & stack room size
        switch (ldu8(task_sel + selector_t.desc + descriptor_t.type)) {
        case 0x01:
            if (Integer.compareUnsigned(ld32(task_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit), 44 - 1) < 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(task_sel + selector_t.idx));
            }
            iobase = 0;
            break;
        case 0x09:
            if (Integer.compareUnsigned(ld32(task_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit), 104 - 1) < 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(task_sel + selector_t.idx));
            }
            iobase = Paging_h.cpu_lmemoryread_w(ld32(task_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + 102, 1 << 2 | 0);
            break;
        default:
            Exception.exception(Exception_h.GP_EXCEPTION, ldu16(task_sel + selector_t.idx));
            leave(fp + 48);
            return;
        }
        // not present
        rv = Segments.selector_is_not_present(task_sel);
        if (rv < 0) {
            Exception.exception(Exception_h.NP_EXCEPTION, ldu16(task_sel + selector_t.idx));
        }
        set_task_busy(ldu16(task_sel + selector_t.selector));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.tr, ldu16(task_sel + selector_t.selector));
        copy(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr, task_sel + selector_t.desc, descriptor_t.SIZEOF);
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type) | 0x02);
        // I/O deny bitmap
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.iolimit, 0);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type) == 0x0b) {
            if (Integer.compareUnsigned(iobase, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) < 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.iolimit, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) - iobase & 0xffff);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ioaddr, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + iobase);
            }
        }
        if (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.iolimit) == 0) {
        }
        leave(fp + 48);
    }

    public static void get_stack_pointer_from_tss(int pl, int new_ss, int new_esp) {
        int tss_stack_addr = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type) == 0x0b) {
            tss_stack_addr = pl * 8 + 4;
            if (Integer.compareUnsigned(tss_stack_addr + 7, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.tr) & ~3);
            }
            tss_stack_addr += ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase);
            st32(new_esp, Paging_h.cpu_lmemoryread_d(tss_stack_addr, 1 << 2 | 0));
            st16(new_ss, Paging_h.cpu_lmemoryread_w(tss_stack_addr + 4, 1 << 2 | 0));
        } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type) == 0x03) {
            tss_stack_addr = pl * 4 + 2;
            if (Integer.compareUnsigned(tss_stack_addr + 3, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.tr) & ~3);
            }
            tss_stack_addr += ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase);
            st32(new_esp, Paging_h.cpu_lmemoryread_w(tss_stack_addr, 1 << 2 | 0));
            st16(new_ss, Paging_h.cpu_lmemoryread_w(tss_stack_addr + 2, 1 << 2 | 0));
        } else {
            Interface.ia32_panic(s_1, va(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type)));
        }
    }

    public static int get_backlink_selector_from_tss() {
        int backlink = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type) == 0x0b) {
            if (Integer.compareUnsigned(4, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.tr) & ~3);
            }
        } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type) == 0x03) {
            if (Integer.compareUnsigned(2, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.tr) & ~3);
            }
        } else {
            Interface.ia32_panic(s_2, va(ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type)));
        }
        backlink = Paging_h.cpu_lmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase), 1 << 2 | 0);
        return backlink;
    }

    public static void task_switch(int task_sel, int type) {
        final int fp = enter(128);
        final int regs = fp + 0;
        int eip = 0;
        int new_flags = 0;
        int cr3 = 0;
        final int sreg = fp + 32;
        int ldtr = 0;
        int iobase = 0;
        int t = 0;
        final int cs_sel = fp + 44;
        final int ss_sel = fp + 80;
        int rv = 0;
        int cur_base = 0;
        // current task state
        int task_base = 0;
        // new task state
        int old_flags = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 0xfffff7ff | (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0 ? 1 << 11 : 0) | 2;
        int task16 = 0;
        int cur_task16 = 0;
        int i = 0;
        // TRで決まる
        switch (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type)) {
        case 0x09:
        case 0x0b:
            cur_task16 = 0;
            break;
        case 0x01:
        case 0x03:
            cur_task16 = 1;
            break;
        default:
            Interface.ia32_panic(s_3, 0);
            cur_task16 = 0;
            // compiler happy
            break;
        }
        switch (ldu8(task_sel + selector_t.desc + descriptor_t.type)) {
        case 0x09:
        case 0x0b:
            if (Integer.compareUnsigned(ld32(task_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit), 104 - 1) < 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(task_sel + selector_t.idx));
            }
            task16 = 0;
            break;
        case 0x01:
        case 0x03:
            if (Integer.compareUnsigned(ld32(task_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit), 44 - 1) < 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(task_sel + selector_t.idx));
            }
            task16 = 1;
            break;
        default:
            Interface.ia32_panic(s_4, 0);
            task16 = 0;
            // compiler happy
            break;
        }
        cur_base = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase);
        // cur_paddr = laddr_to_paddr(cur_base, CPU_PAGE_WRITE_DATA|CPU_MODE_SUPERVISER);
        task_base = ld32(task_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase);
        // task_paddr = laddr_to_paddr(task_base, CPU_PAGE_WRITE_DATA|CPU_MODE_SUPERVISER);
        // VERBOSE(("task_switch: current task (%04x) = 0x%08x:%08x (p0x%08x)",
        // CPU_TR, cur_base, CPU_TR_LIMIT, cur_paddr));
        // VERBOSE(("task_switch: new task (%04x) = 0x%08x:%08x (p0x%08x)",
        // task_sel->selector, task_base, task_sel->desc.u.seg.limit,
        // task_paddr));
        // VERBOSE(("task_switch: %dbit task switch", task16 ? 16 : 32));
        // load task state
        if (task16 == 0) {
            cr3 = Paging_h.cpu_lmemoryread_d(task_base + 28, 1 << 2 | 0);
            eip = Paging_h.cpu_lmemoryread_d(task_base + 32, 1 << 2 | 0);
            new_flags = Paging_h.cpu_lmemoryread_d(task_base + 36, 1 << 2 | 0);
            for (i = 0; Integer.compareUnsigned(i, Cpu_h.CPU_REG_NUM) < 0; i++) {
                st32(regs + i * 4, Paging_h.cpu_lmemoryread_d(task_base + 40 + i * 4, 1 << 2 | 0));
            }
            for (i = 0; Integer.compareUnsigned(i, Cpu_h.CPU_SEGREG_NUM) < 0; i++) {
                st16(sreg + i * 2, Paging_h.cpu_lmemoryread_w(task_base + 72 + i * 4, 1 << 2 | 0));
            }
            ldtr = Paging_h.cpu_lmemoryread_w(task_base + 96, 1 << 2 | 0);
            t = Paging_h.cpu_lmemoryread_w(task_base + 100, 1 << 2 | 0);
            if ((t & 1) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.bp_ev, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.bp_ev) | 1 << 6);
            }
            iobase = Paging_h.cpu_lmemoryread_w(task_base + 102, 1 << 2 | 0);
        } else {
            eip = Paging_h.cpu_lmemoryread_w(task_base + 14, 1 << 2 | 0);
            new_flags = Paging_h.cpu_lmemoryread_w(task_base + 16, 1 << 2 | 0);
            for (i = 0; Integer.compareUnsigned(i, Cpu_h.CPU_REG_NUM) < 0; i++) {
                st32(regs + i * 4, Paging_h.cpu_lmemoryread_w(task_base + 18 + i * 2, 1 << 2 | 0));
            }
            for (i = 0; Integer.compareUnsigned(i, Cpu_h.CPU_SEGREG286_NUM) < 0; i++) {
                st16(sreg + i * 2, Paging_h.cpu_lmemoryread_w(task_base + 34 + i * 2, 1 << 2 | 0));
            }
            for (; Integer.compareUnsigned(i, Cpu_h.CPU_SEGREG_NUM) < 0; i++) {
                st16(sreg + i * 2, 0);
            }
            ldtr = Paging_h.cpu_lmemoryread_w(task_base + 42, 1 << 2 | 0);
            iobase = 0;
            t = 0;
        }
        // if IRET or JMP, clear busy flag in this task: need
        // if IRET, clear NT_FLAG in current EFLAG: need
        switch (type) {
        case Task_h.TASK_SWITCH_IRET:
            old_flags &= ~(1 << 14);
            // FALLTHROUGH
        case Task_h.TASK_SWITCH_JMP:
            set_task_free(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.tr));
            break;
        case Task_h.TASK_SWITCH_CALL:
        case Task_h.TASK_SWITCH_INTR:
            break;
        default:
            Interface.ia32_panic(s_5, 0);
            break;
        }
        // store current task state in current TSS
        if (cur_task16 == 0) {
            Paging_h.cpu_lmemorywrite_d(cur_base + 32, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d), 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_d(cur_base + 36, old_flags, 1 << 0 | 1 << 2 | 0);
            for (i = 0; Integer.compareUnsigned(i, Cpu_h.CPU_REG_NUM) < 0; i++) {
                Paging_h.cpu_lmemorywrite_d(cur_base + 40 + i * 4, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + i * REG32.SIZEOF + REG32.d), 1 << 0 | 1 << 2 | 0);
            }
            for (i = 0; Integer.compareUnsigned(i, Cpu_h.CPU_SEGREG_NUM) < 0; i++) {
                Paging_h.cpu_lmemorywrite_w(cur_base + 72 + i * 4, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + i * 2), 1 << 0 | 1 << 2 | 0);
            }
        } else {
            Paging_h.cpu_lmemorywrite_w(cur_base + 14, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w), 1 << 0 | 1 << 2 | 0);
            Paging_h.cpu_lmemorywrite_w(cur_base + 16, old_flags & 0xffff, 1 << 0 | 1 << 2 | 0);
            for (i = 0; Integer.compareUnsigned(i, Cpu_h.CPU_REG_NUM) < 0; i++) {
                Paging_h.cpu_lmemorywrite_w(cur_base + 18 + i * 2, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + i * REG32.SIZEOF + REG32.w + REG32_anon_2.w), 1 << 0 | 1 << 2 | 0);
            }
            for (i = 0; Integer.compareUnsigned(i, Cpu_h.CPU_SEGREG286_NUM) < 0; i++) {
                Paging_h.cpu_lmemorywrite_w(cur_base + 34 + i * 2, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + i * 2), 1 << 0 | 1 << 2 | 0);
            }
        }
        // set back link selector
        switch (type) {
        case Task_h.TASK_SWITCH_CALL:
        case Task_h.TASK_SWITCH_INTR:
            Paging_h.cpu_lmemorywrite_w(task_base, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.tr), 1 << 0 | 1 << 2 | 0);
            break;
        case Task_h.TASK_SWITCH_IRET:
        case Task_h.TASK_SWITCH_JMP:
            break;
        default:
            Interface.ia32_panic(s_5, 0);
            break;
        }
        // Now task switching!
        // if CALL, INTR, set EFLAGS image NT_FLAG
        // if CALL, INTR, JMP set busy flag
        switch (type) {
        case Task_h.TASK_SWITCH_CALL:
        case Task_h.TASK_SWITCH_INTR:
            new_flags |= 1 << 14;
            // FALLTHROUGH
        case Task_h.TASK_SWITCH_JMP:
            set_task_busy(ldu16(task_sel + selector_t.selector));
            break;
        case Task_h.TASK_SWITCH_IRET:
            if (ldu8(task_sel + selector_t.desc + descriptor_t.valid) != 0) {
                int h = 0;
                h = Paging_h.cpu_lmemoryread_d(ld32(task_sel + selector_t.addr) + 4, 1 << 2 | 0);
                if ((h & 1 << 9) == 0) {
                    Interface.ia32_panic(s_6, 0);
                }
            }
            break;
        default:
            Interface.ia32_panic(s_5, 0);
            break;
        }
        // load task selector to CPU_TR
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.tr, ldu16(task_sel + selector_t.selector));
        copy(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr, task_sel + selector_t.desc, descriptor_t.SIZEOF);
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type) | 0x02);
        // set CR0 image CPU_CR0_TS
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) | 1 << 3);
        // load task state (CR3, EIP, GPR, segregs, LDTR, EFLAGS)
        // set new CR3
        if (task16 == 0) {
            Ia32.set_cr3(cr3);
        }
        // set new EIP, GPR, segregs
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, eip);
        for (i = 0; Integer.compareUnsigned(i, Cpu_h.CPU_REG_NUM) < 0; i++) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + i * REG32.SIZEOF + REG32.d, ld32(regs + i * 4));
        }
        for (i = 0; Integer.compareUnsigned(i, Cpu_h.CPU_SEGREG_NUM) < 0; i++) {
            Segments.segdesc_init(i, ldu16(sreg + i * 2), Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + i * descriptor_t.SIZEOF);
            // invalidate segreg descriptor
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + i * descriptor_t.SIZEOF + descriptor_t.valid, 0);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
        // load new LDTR
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ldtr + descriptor_t.valid, 0);
        Segments.load_ldtr(ldtr, Exception_h.TS_EXCEPTION);
        // I/O deny bitmap
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.iolimit, 0);
        if (task16 == 0 && iobase != 0 && Integer.compareUnsigned(iobase, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) < 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.iolimit, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) - iobase & 0xffff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ioaddr, task_base + iobase);
        }
        // set new EFLAGS
        Ia32.set_eflags(new_flags, 1 << 9 | 3 << 12 | 1 << 16 | 1 << 17 | 1 << 19 | 1 << 20);
        // set new segment register
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0) {
            // load CS
            rv = Segments.parse_selector(cs_sel, ldu16(sreg + 2));
            if (rv < 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
            // CS must be code segment
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.s) == 0 || ldu8(cs_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
            // check privilege level
            if (ldu8(cs_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
                // non-confirming code segment
                if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) != ldu16(cs_sel + selector_t.rpl)) {
                    Exception.exception(Exception_h.TS_EXCEPTION, ldu16(cs_sel + selector_t.idx));
                }
            } else {
                // conforming code segment
                if (ldu8(cs_sel + selector_t.desc + descriptor_t.dpl) > ldu16(cs_sel + selector_t.rpl)) {
                    Exception.exception(Exception_h.TS_EXCEPTION, ldu16(cs_sel + selector_t.idx));
                }
            }
            // code segment is not present
            rv = Segments.selector_is_not_present(cs_sel);
            if (rv < 0) {
                Exception.exception(Exception_h.NP_EXCEPTION, ldu16(cs_sel + selector_t.idx));
            }
            // load SS
            rv = Segments.parse_selector(ss_sel, ldu16(sreg + 4));
            if (rv < 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
            }
            // SS must be writable data segment
            if (ldu8(ss_sel + selector_t.desc + descriptor_t.s) == 0 || ldu8(ss_sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0 || ldu8(ss_sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
            }
            // check privilege level
            if (ldu8(ss_sel + selector_t.desc + descriptor_t.dpl) != ldu16(cs_sel + selector_t.rpl) || ldu8(ss_sel + selector_t.desc + descriptor_t.dpl) != ldu16(ss_sel + selector_t.rpl)) {
                Exception.exception(Exception_h.TS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
            }
            // stack segment is not present
            rv = Segments.selector_is_not_present(ss_sel);
            if (rv < 0) {
                Exception.exception(Exception_h.SS_EXCEPTION, ldu16(ss_sel + selector_t.idx));
            }
            // Now loading SS register
            Segments.load_ss(ldu16(ss_sel + selector_t.selector), ss_sel + selector_t.desc, ldu16(cs_sel + selector_t.rpl));
            // load ES, DS, FS, GS segment register
            Segments.load_segreg(Cpu_h.CPU_ES_INDEX, ldu16(sreg), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg, Exception_h.TS_EXCEPTION);
            Segments.load_segreg(Cpu_h.CPU_DS_INDEX, ldu16(sreg + 6), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 3 * descriptor_t.SIZEOF, Exception_h.TS_EXCEPTION);
            Segments.load_segreg(Cpu_h.CPU_FS_INDEX, ldu16(sreg + 8), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 4 * descriptor_t.SIZEOF, Exception_h.TS_EXCEPTION);
            Segments.load_segreg(Cpu_h.CPU_GS_INDEX, ldu16(sreg + 10), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 5 * descriptor_t.SIZEOF, Exception_h.TS_EXCEPTION);
            // Now loading CS register
            Segments.load_cs(ldu16(cs_sel + selector_t.selector), cs_sel + selector_t.desc, ldu16(cs_sel + selector_t.rpl));
        }
        leave(fp + 128);
    }
}

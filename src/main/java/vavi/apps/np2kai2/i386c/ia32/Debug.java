// ported from np2kai: i386c/ia32/debug.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.instructions.Fpu;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.struct.descriptor_t_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * debug.c
 */
@SuppressWarnings("unused")
public final class Debug {

    private Debug() {}

    /**
     * register strings
     */
    public static final int reg8_str = alloc(32, 4);
    public static final int reg16_str = alloc(32, 4);
    public static final int reg32_str = alloc(32, 4);
    public static final int sreg_str = alloc(24, 4);
    public static final int cpu_reg2str_buf = alloc(512, 4);
    public static final int a20str_buf = alloc(32, 4);

    static final int s_0 = cstr("al");
    static final int s_1 = cstr("cl");
    static final int s_2 = cstr("dl");
    static final int s_3 = cstr("bl");
    static final int s_4 = cstr("ah");
    static final int s_5 = cstr("ch");
    static final int s_6 = cstr("dh");
    static final int s_7 = cstr("bh");
    static final int s_8 = cstr("ax");
    static final int s_9 = cstr("cx");
    static final int s_10 = cstr("dx");
    static final int s_11 = cstr("bx");
    static final int s_12 = cstr("sp");
    static final int s_13 = cstr("bp");
    static final int s_14 = cstr("si");
    static final int s_15 = cstr("di");
    static final int s_16 = cstr("eax");
    static final int s_17 = cstr("ecx");
    static final int s_18 = cstr("edx");
    static final int s_19 = cstr("ebx");
    static final int s_20 = cstr("esp");
    static final int s_21 = cstr("ebp");
    static final int s_22 = cstr("esi");
    static final int s_23 = cstr("edi");
    static final int s_24 = cstr("es");
    static final int s_25 = cstr("cs");
    static final int s_26 = cstr("ss");
    static final int s_27 = cstr("ds");
    static final int s_28 = cstr("fs");
    static final int s_29 = cstr("gs");
    static final int s_30 = cstr("eax=%08x ecx=%08x edx=%08x ebx=%08x\nesp=%08x ebp=%08x esi=%08x edi=%08x\neip=%08x prev_eip=%08x\ncs=%04x ss=%04x ds=%04x es=%04x fs=%04x gs=%04x\neflag=%08x [ ID=%d VIP=%d VIF=%d AC=%d VM=%d RF=%d NT=%d IOPL=%d %s %s %s TF=%d %s %s %s %s %s ]\ngdtr=%08x:%04x idtr=%08x:%04x\nldtr=%04x(%08x:%04x) tr=%04x(%08x:%04x)\ncr0=%08x cr1=%08x cr2=%08x cr3=%08x cr4=%08x mxcsr=%08x");
    static final int s_31 = cstr("OV");
    static final int s_32 = cstr("NV");
    static final int s_33 = cstr("UP");
    static final int s_34 = cstr("DN");
    static final int s_35 = cstr("DI");
    static final int s_36 = cstr("EI");
    static final int s_37 = cstr("NG");
    static final int s_38 = cstr("PL");
    static final int s_39 = cstr("ZR");
    static final int s_40 = cstr("NZ");
    static final int s_41 = cstr("AC");
    static final int s_42 = cstr("NA");
    static final int s_43 = cstr("PE");
    static final int s_44 = cstr("PO");
    static final int s_45 = cstr("CY");
    static final int s_46 = cstr("NC");
    static final int s_47 = cstr("a20line=%s\n");
    static final int s_48 = cstr("enable");
    static final int s_49 = cstr("disable");
    static final int s_50 = cstr("\n");
    static final int s_51 = cstr("%s");

    /** initial values of the static data */
    public static void init_() {
        init32(reg8_str, s_0, s_1, s_2, s_3, s_4, s_5, s_6, s_7);
        init32(reg16_str, s_8, s_9, s_10, s_11, s_12, s_13, s_14, s_15);
        init32(reg32_str, s_16, s_17, s_18, s_19, s_20, s_21, s_22, s_23);
        init32(sreg_str, s_24, s_25, s_26, s_27, s_28, s_29);
    }

    public static int cpu_reg2str() {
        Libc.snprintf(cpu_reg2str_buf, 512, s_30, va(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d), (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 21) != 0 ? 1 : 0, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 20) != 0 ? 1 : 0, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 19) != 0 ? 1 : 0, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 18) != 0 ? 1 : 0, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 17) != 0 ? 1 : 0, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 16) != 0 ? 1 : 0, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 14) != 0 ? 1 : 0, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) >>> 12 & 3, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0 ? s_31 : s_32, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 10) != 0 ? s_33 : s_34, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 9) != 0 ? s_35 : s_36, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 8) != 0 ? 1 : 0, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 7) != 0 ? s_37 : s_38, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 6) != 0 ? s_39 : s_40, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 4) != 0 ? s_41 : s_42, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 2) != 0 ? s_43 : s_44, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 0) != 0 ? s_45 : s_46, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_base), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_limit), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_base), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_limit), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.ldtr), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ldtr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ldtr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.tr), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr1), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr2), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr3), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr)));
        return cpu_reg2str_buf;
    }

    public static int a20str() {
        Libc.snprintf(a20str_buf, 32, s_47, va(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask) == 0xffffffff ? s_48 : s_49));
        return a20str_buf;
    }

    public static void put_cpuinfo() {
        final int fp = enter(2048);
        final int buf = fp + 0;
        Libc.strcpy(buf, cpu_reg2str());
        Libc.strcat(buf, s_50);
        Libc.strcat(buf, Fpu.fpu_reg2str());
        Libc.strcat(buf, s_50);
        Libc.strcat(buf, a20str());
        Libc.printf(s_51, va(buf));
        leave(fp + 2048);
    }

    public static void dbg_printf(int str, int va) {
        final int fp = enter(1040);
        final int buf = fp + 0;
        final int ap_p = fp + 1024;
        st32(ap_p, va);
        Libc.vsnprintf(buf, 1024, str, ld32(ap_p));
        st8(buf + 1022, 0);
        Libc.strcat(buf, s_50);
        Libc.printf(s_51, va(buf));
        leave(fp + 1040);
    }

    public static void memory_dump(int idx, int madr) {
        final int fp = enter(16);
        int addr = 0;
        int size = 0;
        int s = 0;
        int i = 0;
        final int buf = fp + 0;
        int c = 0;
        if (Integer.compareUnsigned(madr, 0x80) < 0) {
            size = madr + 0x80;
            addr = 0;
        } else {
            size = 0x100;
            addr = madr - 0x80;
        }
        for (s = 0; Integer.compareUnsigned(s, size) < 0; s++) {
            if (Integer.remainderUnsigned(s, 16) == 0) {
                Libc.memset(buf, '.', 16);
            }
            c = Cpu_mem.cpu_vmemoryread_b(idx, addr + s);
            if (c >= 0x20 && c <= 0x7e) {
                st8(buf + Integer.remainderUnsigned(s, 16), c);
            }
            if (Integer.remainderUnsigned(s, 16) == 15) {
                for (i = 0; Integer.compareUnsigned(i, 16) < 0; i++) {
                }
            }
        }
        leave(fp + 16);
    }

    public static void gdtr_dump(int base, int limit) {
        final int fp = enter(16);
        final int v = fp + 0;
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, limit) < 0; i += 8) {
            st32(v, Paging_h.cpu_lmemoryread_d(base + i, 1 << 2 | 0));
            st32(v + 4, Paging_h.cpu_lmemoryread_d(base + i + 4, 1 << 2 | 0));
        }
        leave(fp + 16);
    }

    public static void ldtr_dump(int base, int limit) {
        final int fp = enter(16);
        final int v = fp + 0;
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, limit) < 0; i += 8) {
            st32(v, Paging_h.cpu_lmemoryread_d(base + i, 1 << 2 | 0));
            st32(v + 4, Paging_h.cpu_lmemoryread_d(base + i + 4, 1 << 2 | 0));
        }
        leave(fp + 16);
    }

    public static void idtr_dump(int base, int limit) {
        final int fp = enter(16);
        final int v = fp + 0;
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, limit) < 0; i += 8) {
            st32(v, Paging_h.cpu_lmemoryread_d(base + i, 1 << 2 | 0));
            st32(v + 4, Paging_h.cpu_lmemoryread_d(base + i + 4, 1 << 2 | 0));
        }
        leave(fp + 16);
    }

    public static void tr_dump(int selector, int base, int limit) {
        int v = 0;
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, limit) < 0; i += 4) {
            v = Paging_h.cpu_lmemoryread_d(base + i, 1 << 2 | 0);
        }
    }

    public static int pde_dump(int base, int idx) {
        int paddr = 0;
        int v = 0;
        int i = 0;
        if (idx < 0 && idx > -8192) {
            idx = -idx;
            for (i = 0; i < idx; i++) {
                paddr = base & 0xfffff000 | idx << 2;
                v = Cpumem.memp_read32_fast(paddr);
            }
            paddr = 0;
        } else if (idx < 8192) {
            paddr = base & 0xfffff000 | idx << 2;
            v = Cpumem.memp_read32_fast(paddr);
        } else {
            paddr = 0;
        }
        return paddr;
    }

    public static void segdesc_dump(int sdp) {
    }

    public static int convert_laddr_to_paddr(int laddr) {
        int paddr = 0;
        // physical address
        int pde_addr = 0;
        // page directory entry address
        int pde = 0;
        // page directory entry
        int pte_addr = 0;
        // page table entry address
        int pte = 0;
        // page table entry
        pde_addr = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr3) & 0xfffff000 | laddr >>> 20 & 0xffc;
        pde = Cpumem.memp_read32_fast(pde_addr);
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 4) != 0 && (pde & 1 << 7) != 0) {
            // 4MB page size
            paddr = pde & 0xffc00000 | laddr & 0x003fffff;
        } else {
            // 4KB page size
            pte_addr = pde & 0xfffff000 | laddr >>> 10 & 0xffc;
            pte = Cpumem.memp_read32_fast(pte_addr);
            paddr = pte & 0xfffff000 | laddr & 0x00000fff;
        }
        return paddr;
    }

    public static int convert_vaddr_to_paddr(int idx, int offset) {
        int sdp = 0;
        int laddr = 0;
        if (Integer.compareUnsigned(idx, Cpu_h.CPU_SEGREG_NUM) < 0) {
            sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
            if (ldu8(sdp + descriptor_t.valid) != 0) {
                laddr = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                return convert_laddr_to_paddr(laddr);
            }
        }
        return 0;
    }
}

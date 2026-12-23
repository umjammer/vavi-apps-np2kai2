// ported from np2kai: i386c/ia32/ia32.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386CPUID;
import vavi.apps.np2kai2.struct.I386EXT;
import vavi.apps.np2kai2.struct.I386MSR;
import vavi.apps.np2kai2.struct.I386MSR_anon;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.descriptor_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ia32.c
 */
@SuppressWarnings("unused")
public final class Ia32 {

    private Ia32() {}

    public static final int i386core = alloc(I386CORE.SIZEOF, 8);
    public static final int reg8_b20 = alloc(1024, 4);
    public static final int reg8_b53 = alloc(1024, 4);
    public static final int reg16_b20 = alloc(1024, 4);
    public static final int reg16_b53 = alloc(1024, 4);
    public static final int reg32_b20 = alloc(1024, 4);
    public static final int reg32_b53 = alloc(1024, 4);
    public static final int i386cpuid = alloc(I386CPUID.SIZEOF, 4);
    public static final int i386msr = alloc(I386MSR.SIZEOF, 8);

    /** initial values of the static data */
    public static void init_() {
        st32(i386cpuid + I386CPUID.version, 1);
        stz(i386cpuid + I386CPUID.cpu_vendor, "GenuineIntel");
        st32(i386cpuid + I386CPUID.cpu_family, 6);
        st32(i386cpuid + I386CPUID.cpu_model, 7);
        st32(i386cpuid + I386CPUID.cpu_stepping, 2);
        st32(i386cpuid + I386CPUID.cpu_feature, 1 << 0 | 1 << 8 | 1 << 4 | 1 << 1 | 1 << 15 | 1 << 24 | 1 << 23 | 1 << 19 | 1 << 25);
        stz(i386cpuid + I386CPUID.cpu_brandstring, "Intel(R) Pentium(R) III CPU ");
        st32(i386cpuid + I386CPUID.cpu_brandid, 0x2);
    }

    public static void ia32_init() {
        int i = 0;
        st32(i386msr + I386MSR.version, 1);
        st32(i386cpuid + I386CPUID.version, 1);
        Libc.memset(i386core + I386CORE.s, 0, I386STAT.SIZEOF);
        Interface.ia32_initreg();
        Libc.memset(i386msr + 8 + I386MSR_anon.regs, 0, 256);
        for (i = 0; i < 0x100; i++) {
            // 8bit
            if ((i & 0x20) != 0) {
                // h
                st32(reg8_b53 + i * 4, i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + (i >> 3 & 3) * REG32.SIZEOF + REG32.b + REG32_anon.h);
            } else {
                // l
                st32(reg8_b53 + i * 4, i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + (i >> 3 & 3) * REG32.SIZEOF + REG32.b + REG32_anon.l);
            }
            if ((i & 0x04) != 0) {
                // h
                st32(reg8_b20 + i * 4, i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + (i & 3) * REG32.SIZEOF + REG32.b + REG32_anon.h);
            } else {
                // l
                st32(reg8_b20 + i * 4, i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + (i & 3) * REG32.SIZEOF + REG32.b + REG32_anon.l);
            }
            // 16bit
            st32(reg16_b53 + i * 4, i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + (i >> 3 & 7) * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            st32(reg16_b20 + i * 4, i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + (i & 7) * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            // 32bit
            st32(reg32_b53 + i * 4, i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + (i >> 3 & 7) * REG32.SIZEOF + REG32.d);
            st32(reg32_b20 + i * 4, i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + (i & 7) * REG32.SIZEOF + REG32.d);
        }
        Resolve.resolve_init();
    }

    public static void ia32_setextsize(int size) {
        // #if defined(SUPPORT_LARGE_MEMORY)&&defined(_WIN32) && !defined(MEMTRACE) && !defined(MEMCHECK)
        // static int vallocflag = 0;
        // static int vallocsize = 0;
        // static LPVOID memblock = NULL;
        // #endif
        if (ld32(i386core + I386CORE.e + I386EXT.extsize) != size) {
            int extmem = 0;
            extmem = ld32(i386core + I386CORE.e + I386EXT.ext);
            if (extmem != 0) {
                // #if defined(SUPPORT_LARGE_MEMORY) && defined(_WIN32) && !defined(MEMTRACE) && !defined(MEMCHECK)
                // if(vallocflag){
                // VirtualFree((LPVOID)extmem, vallocsize, MEM_DECOMMIT);
                // VirtualFree(memblock, 0, MEM_RELEASE);
                // vallocflag = 0;
                // }else
                // #endif
                {
                    Libc.free(extmem);
                }
                extmem = 0;
            }
            if (size != 0) {
                // #if defined(SUPPORT_LARGE_MEMORY) && defined(_WIN32) && !defined(MEMTRACE) && !defined(MEMCHECK)
                // if(size > (255 << 20)){
                // HANDLE hp = OpenProcess(PROCESS_ALL_ACCESS, TRUE, GetCurrentProcessId());
                // vallocsize = size + 16;
                // SetProcessWorkingSetSize(hp, vallocsize + 50*1024*1024, vallocsize + 50*1024*1024);
                // CloseHandle(hp);
                // memblock = VirtualAlloc(NULL, vallocsize, MEM_RESERVE, PAGE_READWRITE);
                // extmem = (UINT8 *)VirtualAlloc(memblock, vallocsize, MEM_COMMIT, PAGE_READWRITE);
                // if(!extmem){
                // extmem = (UINT8 *)_MALLOC(size + 16, "EXTMEM");
                // }else{
                // vallocflag = 1;
                // }
                // }else
                // #endif
                {
                    extmem = Libc.malloc(size + 16);
                }
            }
            if (extmem != 0) {
                Libc.memset(extmem, 0, size + 16);
                st32(i386core + I386CORE.e + I386EXT.ext, extmem);
                st32(i386core + I386CORE.e + I386EXT.extsize, size);
                st32(i386core + I386CORE.e + I386EXT.extbase, ld32(i386core + I386CORE.e + I386EXT.ext) - 0x100000);
                st32(i386core + I386CORE.e + I386EXT.extlimit16mb, Integer.compareUnsigned(size + 0x100000, 0xf00000) < 0 ? size + 0x100000 : 0xf00000);
                st32(i386core + I386CORE.e + I386EXT.extlimit4gb, size + 0x100000);
            } else {
                if (size != 0) {
                }
                st32(i386core + I386CORE.e + I386EXT.ext, 0);
                st32(i386core + I386CORE.e + I386EXT.extsize, 0);
                st32(i386core + I386CORE.e + I386EXT.extbase, 0);
                st32(i386core + I386CORE.e + I386EXT.extlimit16mb, 0);
                st32(i386core + I386CORE.e + I386EXT.extlimit4gb, 0);
            }
        }
        st32(i386core + I386CORE.e + I386EXT.ems, Cpumem.mem + 0xc0000);
        st32(i386core + I386CORE.e + I386EXT.ems + 4, Cpumem.mem + 0xc4000);
        st32(i386core + I386CORE.e + I386EXT.ems + 8, Cpumem.mem + 0xc8000);
        st32(i386core + I386CORE.e + I386EXT.ems + 12, Cpumem.mem + 0xcc000);
        // MMIOマップ再構築
        Cpumem.memp_mmio_map_reset();
    }

    public static void ia32_setemm(int frame, int addr) {
        int ptr = 0;
        frame &= 3;
        if (Integer.compareUnsigned(addr, 0x110000) < 0) {
            ptr = Cpumem.mem + addr;
        } else if (Integer.compareUnsigned(addr - 0x100000 + 0x4000, ld32(i386core + I386CORE.e + I386EXT.extsize)) <= 0) {
            ptr = ld32(i386core + I386CORE.e + I386EXT.ext) + (addr - 0x100000);
        } else {
            ptr = Cpumem.mem + 0xc0000 + (frame << 14);
        }
        st32(i386core + I386CORE.e + I386EXT.ems + frame * 4, ptr);
    }

    /**
     * モード遷移
     */
    public static void change_pm(int onoff) {
        if (onoff != 0) {
        } else {
        }
        st8(i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32, st8(i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32, st8(i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32, st8(i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.as_32, 0))));
        st8(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32, 0);
        set_cpl(0);
        st8(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode, onoff);
    }

    public static void change_pg(int onoff) {
        if (onoff != 0) {
        } else {
        }
        st8(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging, onoff);
    }

    public static void change_vm(int onoff) {
        int i = 0;
        st8(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86, onoff);
        if (onoff != 0) {
            for (i = 0; i < Cpu_h.CPU_SEGREG_NUM; i++) {
                Segments.load_segreg(i, ldu16(i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + i * 2), i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + i * 2, i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + i * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            }
            st8(i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32, st8(i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32, st8(i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32, st8(i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.as_32, 0))));
            st8(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32, 0);
            set_cpl(3);
        } else {
        }
    }

    /**
     * flags
     */
    public static void modify_eflags(int new_flags, int mask) {
        int orig = ld32(i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d);
        new_flags &= 1 << 0 | 1 << 2 | 1 << 4 | 1 << 6 | 1 << 7 | 1 << 8 | 1 << 9 | 1 << 10 | 1 << 11 | 3 << 12 | 1 << 14 | 1 << 16 | 1 << 17 | 1 << 18 | 1 << 19 | 1 << 20 | 1 << 21;
        mask &= 1 << 0 | 1 << 2 | 1 << 4 | 1 << 6 | 1 << 7 | 1 << 8 | 1 << 9 | 1 << 10 | 1 << 11 | 3 << 12 | 1 << 14 | 1 << 16 | 1 << 17 | 1 << 18 | 1 << 19 | 1 << 20 | 1 << 21;
        st32(i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d, (ld32(i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 0xfffff7ff | (ld32(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0 ? 1 << 11 : 0) | 2) & ~mask | new_flags & mask);
        st32(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, ldu16(i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 1 << 11);
        st8(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap, (ldu16(i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 1 << 8) == 1 << 8 ? 1 : 0);
        if (ldu8(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0) {
            if (((orig ^ ld32(i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d)) & 1 << 17) != 0) {
                if ((ld32(i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 17) != 0) {
                    change_vm(1);
                } else {
                    change_vm(0);
                }
            }
        }
    }

    public static void set_flags(int new_flags, int mask) {
        mask = mask & (1 << 9 | 3 << 12);
        mask = mask | (1 << 0 | 1 << 2 | 1 << 4 | 1 << 6 | 1 << 7 | 1 << 8 | 1 << 10 | 1 << 11 | 1 << 14);
        modify_eflags(new_flags, mask);
    }

    public static void set_eflags(int new_flags, int mask) {
        mask &= 1 << 9 | 3 << 12 | 1 << 16 | 1 << 17 | 1 << 19 | 1 << 20;
        mask |= 1 << 0 | 1 << 2 | 1 << 4 | 1 << 6 | 1 << 7 | 1 << 8 | 1 << 10 | 1 << 11 | 1 << 14;
        mask |= 1 << 18 | 1 << 21;
        mask &= ~ld32(i386cpuid + I386CPUID.cpu_eflags_mask);
        modify_eflags(new_flags, mask);
    }

    /**
     * CR3 (Page Directory Entry base physical address)
     */
    public static void set_cr3(int new_cr3) {
        st32(i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr3, new_cr3 & (0xfffff000 | 1 << 3 | 1 << 4));
        st32(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.pde_base, ld32(i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr3) & 0xfffff000);
        Paging.tlb_flush();
    }

    /**
     * CPL (Current Privilege Level)
     */
    public static void set_cpl(int new_cpl) {
        int cpl = new_cpl & 3;
        st8(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl, cpl & 0xff);
        st8(i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode, cpl == 3 ? 1 << 3 : 0);
    }
}

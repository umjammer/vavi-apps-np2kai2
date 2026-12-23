// ported from np2kai: i386c/ia32/interface.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.bios.Bios;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.instructions.Fpu;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.mem.Dmax86;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.LongJmp;
import vavi.apps.np2kai2.sound.Soundrom;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386CPUID;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCSTAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct._DMAC;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.struct.descriptor_t_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * interface.c
 */
@SuppressWarnings("unused")
public final class Interface {

    private Interface() {}

    static final int s_0 = cstr("\n");

    public static void ia32_initreg() {
        int i = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.seg_base, 0xffffffff);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.d, 6 << 8 | 7 << 4 | 2);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d, 2);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0, 1 << 30 | 1 << 29);
        if ((ld32(Ia32.i386cpuid + I386CPUID.cpu_feature) & 1 << 0) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) | 1 << 4);
            // FPU present
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & ~(1 << 2));
        } else {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) | (1 << 2 | 1 << 5));
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & ~(1 << 1 | 1 << 4));
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.mxcsr, 0x1f80);
        st64(Ia32.i386core + I386CORE.s + I386STAT.cpu_tsc, 0L);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_base, 0x0);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_limit, 0xffff);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_base, 0x0);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.idtr_limit, 0xffff);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ldtr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, 0x0);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ldtr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, 0xffff);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, 0x0);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, 0xffff);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24, 0xffff1ff0);
        for (i = 0; i < Cpu_h.CPU_SEGREG_NUM; i++) {
            Segments.segdesc_init(i, 0, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + i * descriptor_t.SIZEOF);
        }
        Segments.load_segreg(Cpu_h.CPU_CS_INDEX, 0xf000, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, 0xffff0000);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, 0xfff0);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask, 0x000fffff);
        Paging.tlb_init();
        Fpu.fpu_initialize(1);
    }

    public static void ia32reset() {
        Libc.memset(Ia32.i386core + I386CORE.s, 0, I386STAT.SIZEOF);
        ia32_initreg();
        // HAXMレジスタ→猫レジスタにコピー
        // MMIOマップリセット
        Cpumem.memp_mmio_map_reset();
    }

    public static void ia32shut() {
        Libc.memset(Ia32.i386core + I386CORE.s, 0, I386STAT.cpu_type);
        ia32_initreg();
    }

    public static void ia32a20enable(int enable) {
        int newmask = enable != 0 ? 0xffffffff : 0x000fffff;
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask) != newmask) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask, newmask);
            Paging.tlb_flush_all();
        }
    }

    /**
     * #pragma optimize("", off)
     */
    public static void ia32() {
        final int sp_ = sp();
        int jmp_ = 0;
        for (;;) {
            try {
                ia32_body(jmp_);
                return;
            } catch (LongJmp e) {
                if (e.buf != Cpu.exec_1step_jmpbuf) throw e;
                leave(sp_);
                jmp_ = e.val;
            }
        }
    }

    private static void ia32_body(int jmp_) {
        switch (jmp_) {
        case 0:
            break;
        case 1:
            break;
        case 2:
            return;
        default:
            break;
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap) == 0 && ldu8(Iocore.dmac + _DMAC.working) == 0) {
            Cpu.exec_allstep();
        } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap) == 0) {
            do {
                Cpu.exec_1step();
                Dmax86.dmax86();
            } while (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0);
        } else {
            do {
                Cpu.exec_1step();
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap) != 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24) | 1 << 14);
                    Exception.interrupt(1, Exception_h.INTR_TYPE_EXCEPTION, 0, 0);
                }
                Dmax86.dmax86();
            } while (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0);
        }
    }

    public static void ia32_step() {
        final int sp_ = sp();
        int jmp_ = 0;
        for (;;) {
            try {
                ia32_step_body(jmp_);
                return;
            } catch (LongJmp e) {
                if (e.buf != Cpu.exec_1step_jmpbuf) throw e;
                leave(sp_);
                jmp_ = e.val;
            }
        }
    }

    private static void ia32_step_body(int jmp_) {
        switch (jmp_) {
        case 0:
            break;
        case 1:
            break;
        case 2:
            return;
        default:
            break;
        }
        do {
            Cpu.exec_1step();
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap) != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.dr + 24) | 1 << 14);
                Exception.interrupt(1, Exception_h.INTR_TYPE_EXCEPTION, 0, 0);
            }
            if (ldu8(Iocore.dmac + _DMAC.working) != 0) {
                Dmax86.dmax86();
            }
        } while (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0);
    }

    /**
     * #pragma optimize("", on)
     */
    public static void ia32_interrupt(int vect, int soft) {
        // TRACEOUT(("int (%x, %x) PE=%d VM=%d",  vect, soft, CPU_STAT_PM, CPU_STAT_VM86));
        // i386haxfunc_vcpu_interrupt(vect);
        {
            if (soft == 0) {
                Exception.interrupt(vect, Exception_h.INTR_TYPE_EXTINTR, 0, 0);
            } else {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12 < 3) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                Exception.interrupt(vect, Exception_h.INTR_TYPE_SOFTINTR, 0, 0);
            }
        }
    }

    /**
     * error function
     */
    public static void ia32_panic(int str, int va) {
        final int fp = enter(2064);
        final int buf = fp + 0;
        final int ap_p = fp + 2048;
        st32(ap_p, va);
        Libc.vsnprintf(buf, 2048, str, ld32(ap_p));
        Libc.strcat(buf, s_0);
        Libc.strcat(buf, Debug.cpu_reg2str());
        Pccore.pccore_reset();
        st8(Pccore.pcstat + PCSTAT.screendispflag, 0);
        Libc.longjmp(Cpu.exec_1step_jmpbuf, 2);
        throw unreachable();
    }

    public static void ia32_warning(int str, int va) {
        final int fp = enter(1040);
        final int buf = fp + 0;
        final int ap_p = fp + 1024;
        st32(ap_p, va);
        Libc.vsnprintf(buf, 1024, str, ld32(ap_p));
        Libc.strcat(buf, s_0);
        leave(fp + 1040);
    }

    public static void ia32_printf(int str, int va) {
        final int fp = enter(1040);
        final int buf = fp + 0;
        final int ap_p = fp + 1024;
        st32(ap_p, va);
        Libc.vsnprintf(buf, 1024, str, ld32(ap_p));
        Libc.strcat(buf, s_0);
        leave(fp + 1040);
    }

    /**
     * bios call interface
     */
    public static void ia32_bioscall() {
        int adrs = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            adrs = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d) + (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2) << 4);
            if (Soundrom.soundrom_biosfunc(adrs) != 0) {
                Segments.load_segreg(Cpu_h.CPU_ES_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg, Exception_h.GP_EXCEPTION);
                Segments.load_segreg(Cpu_h.CPU_CS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
                Segments.load_segreg(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
                Segments.load_segreg(Cpu_h.CPU_DS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 3 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            } else if (Integer.compareUnsigned(adrs, 0xf8000) >= 0 && Integer.compareUnsigned(adrs, 0x100000) < 0) {
                Bios.biosfunc(adrs);
                Segments.load_segreg(Cpu_h.CPU_ES_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg, Exception_h.GP_EXCEPTION);
                Segments.load_segreg(Cpu_h.CPU_CS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
                Segments.load_segreg(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
                Segments.load_segreg(Cpu_h.CPU_DS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 3 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            }
        } else {
            adrs = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d);
            if (Bios.bios32func(adrs) != 0) {
            }
        }
    }
}

// ported from np2kai: i386c/ia32/cpu_io.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.descriptor_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cpu_io.c
 */
@SuppressWarnings("unused")
public final class Cpu_io {

    private Cpu_io() {}

    public static void check_io(int port, int len) {
        int off = 0;
        int map = 0;
        int mask = 0;
        if (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.iolimit) == 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        if (Integer.divideUnsigned(port + len, 8) >= ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.iolimit)) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        off = Integer.divideUnsigned(port, 8);
        mask = (1 << len) - 1 << Integer.remainderUnsigned(port, 8) & 0xffff;
        map = Paging_h.cpu_lmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ioaddr) + off, 1 << 2 | 0);
        if ((map & mask) != 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
    }

    public static int cpu_in(int port) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12)) {
            check_io(port, 1);
        }
        return Iocore.iocore_inp8(port);
    }

    public static int cpu_in_w(int port) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12)) {
            check_io(port, 2);
        }
        return Iocore.iocore_inp16(port);
    }

    public static int cpu_in_d(int port) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12)) {
            check_io(port, 4);
        }
        return Iocore.iocore_inp32(port);
    }

    public static void cpu_out(int port, int data) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12)) {
            check_io(port, 1);
        }
        Iocore.iocore_out8(port, data);
    }

    public static void cpu_out_w(int port, int data) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12)) {
            check_io(port, 2);
        }
        Iocore.iocore_out16(port, data);
    }

    public static void cpu_out_d(int port, int data) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12)) {
            check_io(port, 4);
        }
        Iocore.iocore_out32(port, data);
    }
}

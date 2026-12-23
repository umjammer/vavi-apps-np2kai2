// ported from np2kai: i386c/ia32/paging.h

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG80;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * paging.h
 */
@SuppressWarnings("unused")
public final class Paging_h {

    private Paging_h() {}

    /**
     * linear address memory access function with TLB
     * RMW
     */
    public static int cpu_lmemory_RMW_b(int laddr, int func, int arg) {
        int result = 0;
        int value = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            value = Cpumem.memp_read8_fast(laddr);
            result = Fn.I_II(func).call(value, arg);
            Cpumem.memp_write8_fast(laddr, result & 0xff);
            return value;
        }
        return Paging.cpu_memory_access_la_RMW_b(laddr, func, arg);
    }

    public static int cpu_lmemory_RMW_w(int laddr, int func, int arg) {
        int result = 0;
        int value = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            value = Cpumem.memp_read16_fast(laddr);
            result = Fn.I_II(func).call(value, arg);
            Cpumem.memp_write16_fast(laddr, result & 0xffff);
            return value;
        }
        return Paging.cpu_memory_access_la_RMW_w(laddr, func, arg);
    }

    public static int cpu_lmemory_RMW_d(int laddr, int func, int arg) {
        int result = 0;
        int value = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            value = Cpumem.memp_read32_fast(laddr);
            result = Fn.I_II(func).call(value, arg);
            Cpumem.memp_write32_fast(laddr, result);
            return value;
        }
        return Paging.cpu_memory_access_la_RMW_d(laddr, func, arg);
    }

    /**
     * read
     */
    public static int cpu_lmemoryread_b(int laddr, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            return Cpumem.memp_read8_fast(laddr);
        }
        return Paging.cpu_linear_memory_read_b(laddr, ucrw);
    }

    public static int cpu_lmemoryread_b_codefetch(int laddr, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            return Cpumem.memp_read8_codefetch_fast(laddr);
        }
        return Paging.cpu_linear_memory_read_b_codefetch(laddr, ucrw);
    }

    public static int cpu_lmemoryread_w(int laddr, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            return Cpumem.memp_read16_fast(laddr);
        }
        return Paging.cpu_linear_memory_read_w(laddr, ucrw);
    }

    public static int cpu_lmemoryread_w_codefetch(int laddr, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            return Cpumem.memp_read16_codefetch_fast(laddr);
        }
        return Paging.cpu_linear_memory_read_w_codefetch(laddr, ucrw);
    }

    public static int cpu_lmemoryread_d(int laddr, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            return Cpumem.memp_read32_fast(laddr);
        }
        return Paging.cpu_linear_memory_read_d(laddr, ucrw);
    }

    public static int cpu_lmemoryread_d_codefetch(int laddr, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            return Cpumem.memp_read32_codefetch_fast(laddr);
        }
        return Paging.cpu_linear_memory_read_d_codefetch(laddr, ucrw);
    }

    public static long cpu_lmemoryread_q(int laddr, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            return Cpu_mem.cpu_memoryread_q(laddr);
        }
        return Paging.cpu_linear_memory_read_q(laddr, ucrw);
    }

    public static int cpu_lmemoryread_f(int laddr, int ucrw, int ret_) {
        final int fp = enter(32);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            copy(ret_, Cpu_mem.cpu_memoryread_f(laddr, fp + 0), REG80.SIZEOF);
            leave(fp + 32);
            return ret_;
        }
        copy(ret_, Paging.cpu_linear_memory_read_f(laddr, ucrw, fp + 12), REG80.SIZEOF);
        leave(fp + 32);
        return ret_;
    }

    public static void cpu_lmemoryreads(int laddr, int dat, int leng, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            Cpumem.memp_reads(laddr, dat, leng);
        } else {
            Paging.cpu_linear_memory_reads(laddr, dat, leng, ucrw);
        }
    }

    /**
     * write
     */
    public static void cpu_lmemorywrite_b(int laddr, int value, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            Cpumem.memp_write8_fast(laddr, value);
            return;
        }
        Paging.cpu_linear_memory_write_b(laddr, value, ucrw);
    }

    public static void cpu_lmemorywrite_w(int laddr, int value, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            Cpumem.memp_write16_fast(laddr, value);
            return;
        }
        Paging.cpu_linear_memory_write_w(laddr, value, ucrw);
    }

    public static void cpu_lmemorywrite_d(int laddr, int value, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            Cpumem.memp_write32_fast(laddr, value);
            return;
        }
        Paging.cpu_linear_memory_write_d(laddr, value, ucrw);
    }

    public static void cpu_lmemorywrite_q(int laddr, long value, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            Cpu_mem.cpu_memorywrite_q(laddr, value);
            return;
        }
        Paging.cpu_linear_memory_write_q(laddr, value, ucrw);
    }

    public static void cpu_lmemorywrite_f(int laddr, int value, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            Cpu_mem.cpu_memorywrite_f(laddr, value);
            return;
        }
        Paging.cpu_linear_memory_write_f(laddr, value, ucrw);
    }

    public static void cpu_lmemorywrites(int laddr, int dat, int leng, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            Cpumem.memp_writes(laddr, dat, leng);
        } else {
            Paging.cpu_linear_memory_writes(laddr, dat, leng, ucrw);
        }
    }

    public static int laddr_to_paddr(int laddr, int ucrw) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            return laddr;
        }
        return Paging.laddr2paddr(laddr, ucrw);
    }
}

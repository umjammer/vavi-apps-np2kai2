// ported from np2kai: i386c/ia32/paging.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG80;
import vavi.apps.np2kai2.struct.REG80_anon;
import vavi.apps.np2kai2.struct.codefetch_cache_entry_t;
import vavi.apps.np2kai2.struct.tlb_entry;
import vavi.apps.np2kai2.struct.tlb_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * paging.c
 */
@SuppressWarnings("unused")
public final class Paging {

    private Paging() {}

    public static final int tlb = alloc(2 * tlb_t.SIZEOF, 4);
    public static final int tlb_data_read_fast_flags = alloc(8, 4);
    public static final int tlb_data_write_fast_flags = alloc(8, 4);
    public static final int tlb_code_read_fast_flags = alloc(8, 4);
    public static final int codefetch_cache = alloc(codefetch_cache_entry_t.SIZEOF, 4);

    static final int s_0 = cstr("cpu_memory_access_la_RMW_d: out of range (remain=%d)\n");
    static final int s_1 = cstr("cpu_linear_memory_read_d: out of range (remain=%d)\n");
    static final int s_2 = cstr("cpu_linear_memory_read_q: out of range (remain=%d)\n");
    static final int s_3 = cstr("cpu_linear_memory_write_d: out of range (remain=%d)\n");
    static final int s_4 = cstr("cpu_linear_memory_write_q: out of range (remain=%d)\n");

    /** initial values of the static data */
    public static void init_() {
        init32(tlb_data_read_fast_flags, 0x00000001, 0x00000002);
        init32(tlb_data_write_fast_flags, 0x00000004, 0x00000010);
        init32(tlb_code_read_fast_flags, 0x00000020, 0x00000040);
    }

    public static int tlb_lookup_data_read_fast(int laddr, int ucrw) {
        int ep = 0;
        int flag = 0;
        int idx = 0;
        idx = laddr >>> 12 & (1 << 6) - 1;
        ep = tlb + tlb_t.entry + idx * tlb_entry.SIZEOF;
        flag = ld32(tlb_data_read_fast_flags + ((ucrw & 1 << 3) >> 3) * 4);
        if ((ld32(ep + tlb_entry.tag) & 1 << 0) != 0 && (laddr & ~((1 << 12) - 1)) == (ld32(ep + tlb_entry.tag) & ~((1 << 12) - 1)) && (ld32(ep + tlb_entry.fast_flags) & flag) != 0) {
            return ep;
        }
        return 0;
    }

    public static int tlb_lookup_data_write_fast(int laddr, int ucrw) {
        int ep = 0;
        int flag = 0;
        int idx = 0;
        idx = laddr >>> 12 & (1 << 6) - 1;
        ep = tlb + tlb_t.entry + idx * tlb_entry.SIZEOF;
        flag = ld32(tlb_data_write_fast_flags + ((ucrw & 1 << 3) >> 3) * 4);
        if ((ld32(ep + tlb_entry.tag) & 1 << 0) != 0 && (laddr & ~((1 << 12) - 1)) == (ld32(ep + tlb_entry.tag) & ~((1 << 12) - 1)) && (ld32(ep + tlb_entry.fast_flags) & flag) != 0) {
            return ep;
        }
        return 0;
    }

    public static int tlb_lookup_code_fast(int laddr, int ucrw) {
        int ep = 0;
        int flag = 0;
        int idx = 0;
        idx = laddr >>> 12 & (1 << 6) - 1;
        ep = tlb + 1 * tlb_t.SIZEOF + tlb_t.entry + idx * tlb_entry.SIZEOF;
        flag = ld32(tlb_code_read_fast_flags + ((ucrw & 1 << 3) >> 3) * 4);
        if ((ld32(ep + tlb_entry.tag) & 1 << 0) != 0 && (laddr & ~((1 << 12) - 1)) == (ld32(ep + tlb_entry.tag) & ~((1 << 12) - 1)) && (ld32(ep + tlb_entry.fast_flags) & flag) != 0) {
            return ep;
        }
        return 0;
    }

    public static int tlb_lookup_fast(int laddr, int ucrw) {
        // Preserve the original precedence for the unlikely WRITE|CODE case.
        if ((ucrw & 1 << 0) != 0) {
            return tlb_lookup_data_write_fast(laddr, ucrw);
        }
        if ((ucrw & 1 << 1) != 0) {
            return tlb_lookup_code_fast(laddr, ucrw);
        }
        return tlb_lookup_data_read_fast(laddr, ucrw);
    }

    public static int tlb_make_fast_flags(int entry, int bit, int n, int direct) {
        int flags = 0;
        int writable = 0;
        int user = 0;
        flags = 0x00000001;
        writable = (bit & 1 << 1) != 0 ? 1 : 0;
        user = (bit & 1 << 2) != 0 ? 1 : 0;
        if (user != 0) {
            flags |= 0x00000002;
        }
        if (n == 1) {
            flags |= 0x00000020;
            if (user != 0) {
                flags |= 0x00000040;
            }
        }
        if ((entry & 1 << 6) != 0) {
            flags |= 0x00000004;
            if (writable != 0) {
                flags |= 0x00000008;
                if (user != 0) {
                    flags |= 0x00000010;
                }
            }
        }
        if (direct != 0) {
            flags |= 0x00000100;
            if ((flags & (0x00000004 | 0x00000008 | 0x00000010)) != 0) {
                flags |= 0x00000200;
            }
        }
        return flags;
    }

    public static void tlb_update_access_flags() {
        st32(tlb_data_read_fast_flags, 0x00000001);
        st32(tlb_data_read_fast_flags + 4, 0x00000002);
        st32(tlb_data_write_fast_flags, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.page_wp) != 0 ? 0x00000008 : 0x00000004);
        st32(tlb_data_write_fast_flags + 4, 0x00000010);
        st32(tlb_code_read_fast_flags, 0x00000020);
        st32(tlb_code_read_fast_flags + 4, 0x00000040);
    }

    public static void codefetch_cache_invalidate() {
        st32(codefetch_cache + codefetch_cache_entry_t.host_page, 0);
    }

    public static void codefetch_cache_invalidate_page(int laddr) {
        if (ld32(codefetch_cache + codefetch_cache_entry_t.host_page) != 0 && ld32(codefetch_cache + codefetch_cache_entry_t.lpage) == (laddr & ~(0x1000 - 1))) {
            st32(codefetch_cache + codefetch_cache_entry_t.host_page, 0);
        }
    }

    public static int codefetch_cache_lookup(int laddr, int ucrw) {
        if (ld32(codefetch_cache + codefetch_cache_entry_t.host_page) != 0 && ld32(codefetch_cache + codefetch_cache_entry_t.lpage) == (laddr & ~(0x1000 - 1)) && ld32(codefetch_cache + codefetch_cache_entry_t.ucrw) == ucrw) {
            return ld32(codefetch_cache + codefetch_cache_entry_t.host_page);
        }
        return 0;
    }

    public static int codefetch_cache_update(int laddr, int ucrw, int ep) {
        if (ep != 0 && (ld32(ep + tlb_entry.fast_flags) & 0x00000100) != 0) {
            st32(codefetch_cache + codefetch_cache_entry_t.lpage, laddr & ~(0x1000 - 1));
            st32(codefetch_cache + codefetch_cache_entry_t.ucrw, ucrw);
            st32(codefetch_cache + codefetch_cache_entry_t.host_page, ld32(ep + tlb_entry.host_page));
            return ld32(ep + tlb_entry.host_page);
        }
        return 0;
    }

    /**
     * linear memory access
     * RMW
     */
    public static int cpu_memory_access_la_RMW_b(int laddr, int func, int arg) {
        int ucrw = 1 << 0 | 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode);
        int paddr = 0;
        int result = 0;
        int value = 0;
        paddr = paging(laddr, ucrw);
        value = Cpumem.memp_read8_fast(paddr);
        result = Fn.I_II(func).call(value, arg);
        Cpumem.memp_write8_fast(paddr, result & 0xff);
        return value;
    }

    public static int cpu_memory_access_la_RMW_w(int laddr, int func, int arg) {
        final int fp = enter(16);
        int ucrw = 1 << 0 | 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode);
        final int paddr = fp + 0;
        int result = 0;
        int value = 0;
        st32(paddr, paging(laddr, ucrw));
        if ((laddr + 1 & 0x1000 - 1) != 0) {
            value = Cpumem.memp_read16_fast(ld32(paddr));
            result = Fn.I_II(func).call(value, arg);
            Cpumem.memp_write16_fast(ld32(paddr), result & 0xffff);
            leave(fp + 16);
            return value;
        }
        st32(paddr + 4, paging(laddr + 1, ucrw));
        value = Cpumem.memp_read8_fast(ld32(paddr));
        value = value + (Cpumem.memp_read8_fast(ld32(paddr + 4)) << 8) & 0xffff;
        result = Fn.I_II(func).call(value, arg);
        Cpumem.memp_write8_fast(ld32(paddr), result & 0xff);
        Cpumem.memp_write8_fast(ld32(paddr + 4), result >>> 8 & 0xff);
        leave(fp + 16);
        return value;
    }

    public static int cpu_memory_access_la_RMW_d(int laddr, int func, int arg) {
        final int fp = enter(16);
        int ucrw = 1 << 0 | 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode);
        final int paddr = fp + 0;
        int result = 0;
        int value = 0;
        int remain = 0;
        st32(paddr, paging(laddr, ucrw));
        remain = 0x1000 - (laddr & 0x1000 - 1);
        if (remain >= 4) {
            value = Cpumem.memp_read32_fast(ld32(paddr));
            result = Fn.I_II(func).call(value, arg);
            Cpumem.memp_write32_fast(ld32(paddr), result);
            leave(fp + 16);
            return value;
        }
        st32(paddr + 4, paging(laddr + remain, ucrw));
        switch (remain) {
        case 3:
            value = Cpumem.memp_read8_fast(ld32(paddr));
            value += Cpumem.memp_read16_fast(ld32(paddr) + 1) << 8;
            value += Cpumem.memp_read8_fast(ld32(paddr + 4)) << 24;
            result = Fn.I_II(func).call(value, arg);
            Cpumem.memp_write8_fast(ld32(paddr), result & 0xff);
            Cpumem.memp_write16_fast(ld32(paddr) + 1, result >>> 8 & 0xffff);
            Cpumem.memp_write8_fast(ld32(paddr + 4), result >>> 24);
            break;
        case 2:
            value = Cpumem.memp_read16_fast(ld32(paddr));
            value += Cpumem.memp_read16_fast(ld32(paddr + 4)) << 16;
            result = Fn.I_II(func).call(value, arg);
            Cpumem.memp_write16_fast(ld32(paddr), result & 0xffff);
            Cpumem.memp_write16_fast(ld32(paddr + 4), result >>> 16);
            break;
        case 1:
            value = Cpumem.memp_read8_fast(ld32(paddr));
            value += Cpumem.memp_read16_fast(ld32(paddr + 4)) << 8;
            value += Cpumem.memp_read8_fast(ld32(paddr + 4) + 2) << 24;
            result = Fn.I_II(func).call(value, arg);
            Cpumem.memp_write8_fast(ld32(paddr), result & 0xff);
            Cpumem.memp_write16_fast(ld32(paddr + 4), result >>> 8 & 0xffff);
            Cpumem.memp_write8_fast(ld32(paddr + 4) + 2, result >>> 24);
            break;
        default:
            Interface.ia32_panic(s_0, va(remain));
            value = 0;
            // XXX compiler happy
            break;
        }
        leave(fp + 16);
        return value;
    }

    /**
     * read
     */
    public static int cpu_linear_memory_read_b(int laddr, int ucrw) {
        int ep = 0;
        int offset = 0;
        ep = tlb_lookup_data_read_fast(laddr, ucrw);
        if (ep != 0) {
            offset = laddr & 0x1000 - 1;
            if ((ld32(ep + tlb_entry.fast_flags) & 0x00000100) != 0) {
                return ldu8(ld32(ep + tlb_entry.host_page) + offset);
            }
            return Cpumem.memp_read8_fast(ld32(ep + tlb_entry.paddr) + offset);
        }
        return Cpumem.memp_read8_fast(paging_walk(laddr, ucrw, 0));
    }

    public static int cpu_linear_memory_read_b_codefetch(int laddr, int ucrw) {
        int ep = 0;
        int offset = 0;
        int host_page = 0;
        offset = laddr & 0x1000 - 1;
        host_page = codefetch_cache_lookup(laddr, ucrw);
        if (host_page != 0) {
            return ldu8(host_page + offset);
        }
        ep = tlb_lookup_code_fast(laddr, ucrw);
        if (ep != 0) {
            host_page = codefetch_cache_update(laddr, ucrw, ep);
            if (host_page != 0) {
                return ldu8(host_page + offset);
            }
            return Cpumem.memp_read8_codefetch_fast(ld32(ep + tlb_entry.paddr) + offset);
        }
        return Cpumem.memp_read8_codefetch_fast(paging_walk(laddr, ucrw, 0));
    }

    public static int cpu_linear_memory_read_w(int laddr, int ucrw) {
        final int fp = enter(16);
        final int paddr = fp + 0;
        int value = 0;
        int ep = 0;
        int offset = 0;
        ep = tlb_lookup_data_read_fast(laddr, ucrw);
        if (ep != 0) {
            offset = laddr & 0x1000 - 1;
            if ((laddr + 1 & 0x1000 - 1) != 0) {
                if ((ld32(ep + tlb_entry.fast_flags) & 0x00000100) != 0) {
                    return leave(fp + 16, ldu8(ld32(ep + tlb_entry.host_page) + offset) | ldu8(ld32(ep + tlb_entry.host_page) + offset + 1) << 8);
                }
                return leave(fp + 16, Cpumem.memp_read16_fast(ld32(ep + tlb_entry.paddr) + offset));
            }
            st32(paddr, ld32(ep + tlb_entry.paddr) + offset);
        } else {
            st32(paddr, paging_walk(laddr, ucrw, 0));
            if ((laddr + 1 & 0x1000 - 1) != 0) {
                return leave(fp + 16, Cpumem.memp_read16_fast(ld32(paddr)));
            }
        }
        st32(paddr + 4, paging(laddr + 1, ucrw));
        value = Cpumem.memp_read8_fast(ld32(paddr));
        value = value | Cpumem.memp_read8_fast(ld32(paddr + 4)) << 8;
        leave(fp + 16);
        return value;
    }

    public static int cpu_linear_memory_read_w_codefetch(int laddr, int ucrw) {
        final int fp = enter(16);
        final int paddr = fp + 0;
        int value = 0;
        int ep = 0;
        int offset = 0;
        int host_page = 0;
        offset = laddr & 0x1000 - 1;
        if ((laddr + 1 & 0x1000 - 1) != 0) {
            host_page = codefetch_cache_lookup(laddr, ucrw);
            if (host_page != 0) {
                return leave(fp + 16, ldu8(host_page + offset) | ldu8(host_page + offset + 1) << 8);
            }
        }
        ep = tlb_lookup_code_fast(laddr, ucrw);
        if (ep != 0) {
            if ((laddr + 1 & 0x1000 - 1) != 0) {
                host_page = codefetch_cache_update(laddr, ucrw, ep);
                if (host_page != 0) {
                    return leave(fp + 16, ldu8(host_page + offset) | ldu8(host_page + offset + 1) << 8);
                }
                return leave(fp + 16, Cpumem.memp_read16_codefetch_fast(ld32(ep + tlb_entry.paddr) + offset));
            }
            st32(paddr, ld32(ep + tlb_entry.paddr) + offset);
        } else {
            st32(paddr, paging_walk(laddr, ucrw, 0));
            if ((laddr + 1 & 0x1000 - 1) != 0) {
                return leave(fp + 16, Cpumem.memp_read16_codefetch_fast(ld32(paddr)));
            }
        }
        st32(paddr + 4, paging(laddr + 1, ucrw));
        value = Cpumem.memp_read8_codefetch_fast(ld32(paddr));
        value = value | Cpumem.memp_read8_codefetch_fast(ld32(paddr + 4)) << 8;
        leave(fp + 16);
        return value;
    }

    public static int cpu_linear_memory_read_d(int laddr, int ucrw) {
        final int fp = enter(16);
        final int paddr = fp + 0;
        int value = 0;
        int remain = 0;
        {
            int ep = 0;
            int offset = 0;
            ep = tlb_lookup_data_read_fast(laddr, ucrw);
            if (ep != 0) {
                offset = laddr & 0x1000 - 1;
                remain = 0x1000 - offset;
                if (Integer.compareUnsigned(remain, 4) >= 0) {
                    if ((ld32(ep + tlb_entry.fast_flags) & 0x00000100) != 0) {
                        return leave(fp + 16, ldu8(ld32(ep + tlb_entry.host_page) + offset) | ldu8(ld32(ep + tlb_entry.host_page) + offset + 1) << 8 | ldu8(ld32(ep + tlb_entry.host_page) + offset + 2) << 16 | ldu8(ld32(ep + tlb_entry.host_page) + offset + 3) << 24);
                    }
                    return leave(fp + 16, Cpumem.memp_read32_fast(ld32(ep + tlb_entry.paddr) + offset));
                }
                st32(paddr, ld32(ep + tlb_entry.paddr) + offset);
            } else {
                st32(paddr, paging_walk(laddr, ucrw, 0));
                remain = 0x1000 - (laddr & 0x1000 - 1);
                if (Integer.compareUnsigned(remain, 4) >= 0) {
                    return leave(fp + 16, Cpumem.memp_read32_fast(ld32(paddr)));
                }
            }
        }
        st32(paddr + 4, paging(laddr + remain, ucrw));
        switch (remain) {
        case 3:
            value = Cpumem.memp_read8_fast(ld32(paddr));
            value |= Cpumem.memp_read16_fast(ld32(paddr) + 1) << 8;
            value |= Cpumem.memp_read8_fast(ld32(paddr + 4)) << 24;
            break;
        case 2:
            value = Cpumem.memp_read16_fast(ld32(paddr));
            value |= Cpumem.memp_read16_fast(ld32(paddr + 4)) << 16;
            break;
        case 1:
            value = Cpumem.memp_read8_fast(ld32(paddr));
            value |= Cpumem.memp_read16_fast(ld32(paddr + 4)) << 8;
            value |= Cpumem.memp_read8_fast(ld32(paddr + 4) + 2) << 24;
            break;
        default:
            Interface.ia32_panic(s_1, va(remain));
            value = 0;
            // XXX compiler happy
            break;
        }
        leave(fp + 16);
        return value;
    }

    public static int cpu_linear_memory_read_d_codefetch(int laddr, int ucrw) {
        final int fp = enter(16);
        final int paddr = fp + 0;
        int value = 0;
        int remain = 0;
        {
            int ep = 0;
            int offset = 0;
            int host_page = 0;
            offset = laddr & 0x1000 - 1;
            remain = 0x1000 - offset;
            if (Integer.compareUnsigned(remain, 4) >= 0) {
                host_page = codefetch_cache_lookup(laddr, ucrw);
                if (host_page != 0) {
                    return leave(fp + 16, ldu8(host_page + offset) | ldu8(host_page + offset + 1) << 8 | ldu8(host_page + offset + 2) << 16 | ldu8(host_page + offset + 3) << 24);
                }
            }
            ep = tlb_lookup_code_fast(laddr, ucrw);
            if (ep != 0) {
                if (Integer.compareUnsigned(remain, 4) >= 0) {
                    host_page = codefetch_cache_update(laddr, ucrw, ep);
                    if (host_page != 0) {
                        return leave(fp + 16, ldu8(host_page + offset) | ldu8(host_page + offset + 1) << 8 | ldu8(host_page + offset + 2) << 16 | ldu8(host_page + offset + 3) << 24);
                    }
                    return leave(fp + 16, Cpumem.memp_read32_codefetch_fast(ld32(ep + tlb_entry.paddr) + offset));
                }
                st32(paddr, ld32(ep + tlb_entry.paddr) + offset);
            } else {
                st32(paddr, paging_walk(laddr, ucrw, 0));
                if (Integer.compareUnsigned(remain, 4) >= 0) {
                    return leave(fp + 16, Cpumem.memp_read32_codefetch_fast(ld32(paddr)));
                }
            }
        }
        st32(paddr + 4, paging(laddr + remain, ucrw));
        switch (remain) {
        case 3:
            value = Cpumem.memp_read8_codefetch_fast(ld32(paddr));
            value |= Cpumem.memp_read16_codefetch_fast(ld32(paddr) + 1) << 8;
            value |= Cpumem.memp_read8_codefetch_fast(ld32(paddr + 4)) << 24;
            break;
        case 2:
            value = Cpumem.memp_read16_codefetch_fast(ld32(paddr));
            value |= Cpumem.memp_read16_codefetch_fast(ld32(paddr + 4)) << 16;
            break;
        case 1:
            value = Cpumem.memp_read8_codefetch_fast(ld32(paddr));
            value |= Cpumem.memp_read16_codefetch_fast(ld32(paddr + 4)) << 8;
            value |= Cpumem.memp_read8_codefetch_fast(ld32(paddr + 4) + 2) << 24;
            break;
        default:
            Interface.ia32_panic(s_1, va(remain));
            value = 0;
            // XXX compiler happy
            break;
        }
        leave(fp + 16);
        return value;
    }

    public static long cpu_linear_memory_read_q(int laddr, int ucrw) {
        final int fp = enter(16);
        final int paddr = fp + 0;
        long value = 0;
        int remain = 0;
        {
            int ep = 0;
            int offset = 0;
            int host = 0;
            ep = tlb_lookup_data_read_fast(laddr, ucrw);
            if (ep != 0) {
                offset = laddr & 0x1000 - 1;
                remain = 0x1000 - offset;
                if (Integer.compareUnsigned(remain, 8) >= 0) {
                    if ((ld32(ep + tlb_entry.fast_flags) & 0x00000100) != 0) {
                        host = ld32(ep + tlb_entry.host_page) + offset;
                        value = (ldu8(host) | ldu8(host + 1) << 8 | ldu8(host + 2) << 16 | ldu8(host + 3) << 24) & 0xffffffffL;
                        value |= ((ldu8(host + 4) | ldu8(host + 4 + 1) << 8 | ldu8(host + 4 + 2) << 16 | ldu8(host + 4 + 3) << 24) & 0xffffffffL) << 32;
                        leave(fp + 16);
                        return value;
                    }
                    return leave(fp + 16, Cpu_mem.cpu_memoryread_q(ld32(ep + tlb_entry.paddr) + offset));
                }
                st32(paddr, ld32(ep + tlb_entry.paddr) + offset);
            } else {
                st32(paddr, paging_walk(laddr, ucrw, 0));
                remain = 0x1000 - (laddr & 0x1000 - 1);
                if (Integer.compareUnsigned(remain, 8) >= 0) {
                    return leave(fp + 16, Cpu_mem.cpu_memoryread_q(ld32(paddr)));
                }
            }
        }
        st32(paddr + 4, paging(laddr + remain, ucrw));
        switch (remain) {
        case 7:
            value = (long) Cpumem.memp_read8_fast(ld32(paddr));
            value += (long) Cpumem.memp_read16_fast(ld32(paddr) + 1) << 8;
            value += (Cpumem.memp_read32_fast(ld32(paddr) + 3) & 0xffffffffL) << 24;
            value += (long) Cpumem.memp_read8_fast(ld32(paddr + 4)) << 56;
            break;
        case 6:
            value = (long) Cpumem.memp_read16_fast(ld32(paddr));
            value += (Cpumem.memp_read32_fast(ld32(paddr) + 2) & 0xffffffffL) << 16;
            value += (long) Cpumem.memp_read16_fast(ld32(paddr + 4)) << 48;
            break;
        case 5:
            value = (long) Cpumem.memp_read8_fast(ld32(paddr));
            value += (Cpumem.memp_read32_fast(ld32(paddr) + 1) & 0xffffffffL) << 8;
            value += (long) Cpumem.memp_read16_fast(ld32(paddr + 4)) << 40;
            value += (long) Cpumem.memp_read8_fast(ld32(paddr + 4) + 2) << 56;
            break;
        case 4:
            value = Cpumem.memp_read32_fast(ld32(paddr)) & 0xffffffffL;
            value += (Cpumem.memp_read32_fast(ld32(paddr + 4)) & 0xffffffffL) << 32;
            break;
        case 3:
            value = (long) Cpumem.memp_read8_fast(ld32(paddr));
            value += (long) Cpumem.memp_read16_fast(ld32(paddr) + 1) << 8;
            value += (Cpumem.memp_read32_fast(ld32(paddr + 4)) & 0xffffffffL) << 24;
            value += (long) Cpumem.memp_read8_fast(ld32(paddr + 4) + 4) << 56;
            break;
        case 2:
            value = (long) Cpumem.memp_read16_fast(ld32(paddr));
            value += (Cpumem.memp_read32_fast(ld32(paddr + 4)) & 0xffffffffL) << 16;
            value += (long) Cpumem.memp_read16_fast(ld32(paddr + 4) + 4) << 48;
            break;
        case 1:
            value = (long) Cpumem.memp_read8_fast(ld32(paddr));
            value += (Cpumem.memp_read32_fast(ld32(paddr + 4)) & 0xffffffffL) << 8;
            value += (long) Cpumem.memp_read16_fast(ld32(paddr + 4) + 4) << 40;
            value += (long) Cpumem.memp_read8_fast(ld32(paddr + 4) + 6) << 56;
            break;
        default:
            Interface.ia32_panic(s_2, va(remain));
            value = 0L;
            // XXX compiler happy
            break;
        }
        leave(fp + 16);
        return value;
    }

    public static int cpu_linear_memory_read_f(int laddr, int ucrw, int ret_) {
        final int fp = enter(48);
        final int paddr = fp + 0;
        final int value = fp + 8;
        int remain = 0;
        int size = 0;
        int i = 0;
        int j = 0;
        size = 10;
        {
            int ep = 0;
            int offset = 0;
            int host = 0;
            ep = tlb_lookup_data_read_fast(laddr, ucrw);
            if (ep != 0) {
                offset = laddr & 0x1000 - 1;
                remain = 0x1000 - offset;
                if (Integer.compareUnsigned(remain, size) >= 0) {
                    if ((ld32(ep + tlb_entry.fast_flags) & 0x00000100) != 0) {
                        host = ld32(ep + tlb_entry.host_page) + offset;
                        st32(value + REG80.d + REG80_anon.l, ldu8(host) | ldu8(host + 1) << 8 | ldu8(host + 2) << 16 | ldu8(host + 3) << 24);
                        st32(value + REG80.d + REG80_anon.l + 4, ldu8(host + 4) | ldu8(host + 4 + 1) << 8 | ldu8(host + 4 + 2) << 16 | ldu8(host + 4 + 3) << 24);
                        st16(value + REG80.d + REG80_anon.h, ldu8(host + 8) | ldu8(host + 8 + 1) << 8);
                        copy(ret_, value, REG80.SIZEOF);
                        leave(fp + 48);
                        return ret_;
                    }
                    copy(ret_, Cpu_mem.cpu_memoryread_f(ld32(ep + tlb_entry.paddr) + offset, fp + 20), REG80.SIZEOF);
                    leave(fp + 48);
                    return ret_;
                }
                st32(paddr, ld32(ep + tlb_entry.paddr) + offset);
            } else {
                st32(paddr, paging_walk(laddr, ucrw, 0));
                remain = 0x1000 - (laddr & 0x1000 - 1);
                if (Integer.compareUnsigned(remain, size) >= 0) {
                    copy(ret_, Cpu_mem.cpu_memoryread_f(ld32(paddr), fp + 32), REG80.SIZEOF);
                    leave(fp + 48);
                    return ret_;
                }
            }
        }
        st32(paddr + 4, paging(laddr + remain, ucrw));
        for (i = 0; Integer.compareUnsigned(i, remain) < 0; i++) {
            st8(value + REG80.b + i, Cpumem.memp_read8_fast(ld32(paddr) + i));
        }
        for (j = 0; Integer.compareUnsigned(i, size) < 0; i++, j++) {
            st8(value + REG80.b + i, Cpumem.memp_read8_fast(ld32(paddr + 4) + j));
        }
        copy(ret_, value, REG80.SIZEOF);
        leave(fp + 48);
        return ret_;
    }

    public static void cpu_linear_memory_reads(int laddr, int dat, int leng, int ucrw) {
        int paddr = 0;
        long value = 0;
        int p = dat;
        while (leng != 0) {
            int inPageSize = 0x1000 - (laddr & 0x1000 - 1);
            inPageSize = Integer.compareUnsigned(inPageSize, leng) < 0 ? inPageSize : leng;
            {
                int ep = 0;
                int offset = 0;
                ep = tlb_lookup_data_read_fast(laddr, ucrw);
                if (ep != 0) {
                    offset = laddr & 0x1000 - 1;
                    if ((ld32(ep + tlb_entry.fast_flags) & 0x00000100) != 0) {
                        Libc.memcpy(p, ld32(ep + tlb_entry.host_page) + offset, inPageSize);
                    } else {
                        Cpumem.memp_reads(ld32(ep + tlb_entry.paddr) + offset, p, inPageSize);
                    }
                } else {
                    paddr = paging_walk(laddr, ucrw, 0);
                    Cpumem.memp_reads(paddr, p, inPageSize);
                }
            }
            p += inPageSize;
            laddr += inPageSize;
            leng -= inPageSize;
        }
    }

    /**
     * write
     */
    public static void cpu_linear_memory_write_b(int laddr, int value, int ucrw) {
        int ep = 0;
        int offset = 0;
        ep = tlb_lookup_data_write_fast(laddr, ucrw);
        if (ep != 0) {
            offset = laddr & 0x1000 - 1;
            if ((ld32(ep + tlb_entry.fast_flags) & 0x00000200) != 0) {
                st8(ld32(ep + tlb_entry.host_page) + offset, value);
                return;
            }
            Cpumem.memp_write8_fast(ld32(ep + tlb_entry.paddr) + offset, value);
            return;
        }
        Cpumem.memp_write8_fast(paging_walk(laddr, ucrw, 0), value);
    }

    public static void cpu_linear_memory_write_w(int laddr, int value, int ucrw) {
        final int fp = enter(16);
        final int paddr = fp + 0;
        {
            int ep = 0;
            int offset = 0;
            ep = tlb_lookup_data_write_fast(laddr, ucrw);
            if (ep != 0) {
                offset = laddr & 0x1000 - 1;
                if ((laddr + 1 & 0x1000 - 1) != 0) {
                    if ((ld32(ep + tlb_entry.fast_flags) & 0x00000200) != 0) {
                        st8(ld32(ep + tlb_entry.host_page) + offset, value & 0xff);
                        st8(ld32(ep + tlb_entry.host_page) + offset + 1, value >> 8);
                        leave(fp + 16);
                        return;
                    }
                    Cpumem.memp_write16_fast(ld32(ep + tlb_entry.paddr) + offset, value);
                    leave(fp + 16);
                    return;
                }
                st32(paddr, ld32(ep + tlb_entry.paddr) + offset);
            } else {
                st32(paddr, paging_walk(laddr, ucrw, 0));
                if ((laddr + 1 & 0x1000 - 1) != 0) {
                    Cpumem.memp_write16_fast(ld32(paddr), value);
                    leave(fp + 16);
                    return;
                }
            }
        }
        st32(paddr + 4, paging(laddr + 1, ucrw));
        Cpumem.memp_write8_fast(ld32(paddr), value & 0xff);
        Cpumem.memp_write8_fast(ld32(paddr + 4), value >> 8);
        leave(fp + 16);
    }

    public static void cpu_linear_memory_write_d(int laddr, int value, int ucrw) {
        final int fp = enter(16);
        final int paddr = fp + 0;
        int remain = 0;
        {
            int ep = 0;
            int offset = 0;
            ep = tlb_lookup_data_write_fast(laddr, ucrw);
            if (ep != 0) {
                offset = laddr & 0x1000 - 1;
                remain = 0x1000 - offset;
                if (Integer.compareUnsigned(remain, 4) >= 0) {
                    if ((ld32(ep + tlb_entry.fast_flags) & 0x00000200) != 0) {
                        st8(ld32(ep + tlb_entry.host_page) + offset, value & 0xff);
                        st8(ld32(ep + tlb_entry.host_page) + offset + 1, value >>> 8 & 0xff);
                        st8(ld32(ep + tlb_entry.host_page) + offset + 2, value >>> 16 & 0xff);
                        st8(ld32(ep + tlb_entry.host_page) + offset + 3, value >>> 24);
                        leave(fp + 16);
                        return;
                    }
                    Cpumem.memp_write32_fast(ld32(ep + tlb_entry.paddr) + offset, value);
                    leave(fp + 16);
                    return;
                }
                st32(paddr, ld32(ep + tlb_entry.paddr) + offset);
            } else {
                st32(paddr, paging_walk(laddr, ucrw, 0));
                remain = 0x1000 - (laddr & 0x1000 - 1);
                if (Integer.compareUnsigned(remain, 4) >= 0) {
                    Cpumem.memp_write32_fast(ld32(paddr), value);
                    leave(fp + 16);
                    return;
                }
            }
        }
        st32(paddr + 4, paging(laddr + remain, ucrw));
        switch (remain) {
        case 3:
            Cpumem.memp_write8_fast(ld32(paddr), value & 0xff);
            Cpumem.memp_write16_fast(ld32(paddr) + 1, value >>> 8 & 0xffff);
            Cpumem.memp_write8_fast(ld32(paddr + 4), value >>> 24);
            break;
        case 2:
            Cpumem.memp_write16_fast(ld32(paddr), value & 0xffff);
            Cpumem.memp_write16_fast(ld32(paddr + 4), value >>> 16);
            break;
        case 1:
            Cpumem.memp_write8_fast(ld32(paddr), value & 0xff);
            Cpumem.memp_write16_fast(ld32(paddr + 4), value >>> 8 & 0xffff);
            Cpumem.memp_write8_fast(ld32(paddr + 4) + 2, value >>> 24);
            break;
        default:
            Interface.ia32_panic(s_3, va(remain));
            break;
        }
        leave(fp + 16);
    }

    public static void cpu_linear_memory_write_q(int laddr, long value, int ucrw) {
        final int fp = enter(16);
        final int paddr = fp + 0;
        int remain = 0;
        {
            int ep = 0;
            int offset = 0;
            int host = 0;
            ep = tlb_lookup_data_write_fast(laddr, ucrw);
            if (ep != 0) {
                offset = laddr & 0x1000 - 1;
                remain = 0x1000 - offset;
                if (Integer.compareUnsigned(remain, 8) >= 0) {
                    if ((ld32(ep + tlb_entry.fast_flags) & 0x00000200) != 0) {
                        host = ld32(ep + tlb_entry.host_page) + offset;
                        st8(host, (int) value & 0xff);
                        st8(host + 1, (int) value >>> 8 & 0xff);
                        st8(host + 2, (int) value >>> 16 & 0xff);
                        st8(host + 3, (int) value >>> 24);
                        st8(host + 4, (int) (value >>> 32) & 0xff);
                        st8(host + 4 + 1, (int) (value >>> 32) >>> 8 & 0xff);
                        st8(host + 4 + 2, (int) (value >>> 32) >>> 16 & 0xff);
                        st8(host + 4 + 3, (int) (value >>> 32) >>> 24);
                        leave(fp + 16);
                        return;
                    }
                    Cpu_mem.cpu_memorywrite_q(ld32(ep + tlb_entry.paddr) + offset, value);
                    leave(fp + 16);
                    return;
                }
                st32(paddr, ld32(ep + tlb_entry.paddr) + offset);
            } else {
                st32(paddr, paging_walk(laddr, ucrw, 0));
                remain = 0x1000 - (laddr & 0x1000 - 1);
                if (Integer.compareUnsigned(remain, 8) >= 0) {
                    Cpu_mem.cpu_memorywrite_q(ld32(paddr), value);
                    leave(fp + 16);
                    return;
                }
            }
        }
        st32(paddr + 4, paging(laddr + remain, ucrw));
        switch (remain) {
        case 7:
            Cpumem.memp_write8_fast(ld32(paddr), (int) value & 0xff);
            Cpumem.memp_write16_fast(ld32(paddr) + 1, (int) (value >>> 8) & 0xffff);
            Cpumem.memp_write32_fast(ld32(paddr) + 3, (int) (value >>> 24));
            Cpumem.memp_write8_fast(ld32(paddr + 4), (int) (value >>> 56));
            break;
        case 6:
            Cpumem.memp_write16_fast(ld32(paddr), (int) value & 0xffff);
            Cpumem.memp_write32_fast(ld32(paddr) + 2, (int) (value >>> 16));
            Cpumem.memp_write16_fast(ld32(paddr + 4), (int) (value >>> 48));
            break;
        case 5:
            Cpumem.memp_write8_fast(ld32(paddr), (int) value & 0xff);
            Cpumem.memp_write32_fast(ld32(paddr) + 1, (int) (value >>> 8));
            Cpumem.memp_write16_fast(ld32(paddr + 4), (int) (value >>> 40) & 0xffff);
            Cpumem.memp_write8_fast(ld32(paddr + 4) + 2, (int) (value >>> 56));
            break;
        case 4:
            Cpumem.memp_write32_fast(ld32(paddr), (int) value);
            Cpumem.memp_write32_fast(ld32(paddr + 4), (int) (value >>> 32));
            break;
        case 3:
            Cpumem.memp_write8_fast(ld32(paddr), (int) value & 0xff);
            Cpumem.memp_write16_fast(ld32(paddr) + 1, (int) (value >>> 8) & 0xffff);
            Cpumem.memp_write32_fast(ld32(paddr + 4), (int) (value >>> 24));
            Cpumem.memp_write8_fast(ld32(paddr + 4) + 4, (int) (value >>> 56));
            break;
        case 2:
            Cpumem.memp_write16_fast(ld32(paddr), (int) value & 0xffff);
            Cpumem.memp_write32_fast(ld32(paddr + 4), (int) (value >>> 16));
            Cpumem.memp_write16_fast(ld32(paddr + 4) + 4, (int) (value >>> 48));
            break;
        case 1:
            Cpumem.memp_write8_fast(ld32(paddr), (int) value & 0xff);
            Cpumem.memp_write32_fast(ld32(paddr + 4), (int) (value >>> 8));
            Cpumem.memp_write16_fast(ld32(paddr + 4) + 4, (int) (value >>> 40) & 0xffff);
            Cpumem.memp_write8_fast(ld32(paddr + 4) + 6, (int) (value >>> 56));
            break;
        default:
            Interface.ia32_panic(s_4, va(remain));
            break;
        }
        leave(fp + 16);
    }

    public static void cpu_linear_memory_write_f(int laddr, int value, int ucrw) {
        final int fp = enter(16);
        final int paddr = fp + 0;
        int remain = 0;
        int size = 0;
        int i = 0;
        int j = 0;
        size = 10;
        {
            int ep = 0;
            int offset = 0;
            int host = 0;
            ep = tlb_lookup_data_write_fast(laddr, ucrw);
            if (ep != 0) {
                offset = laddr & 0x1000 - 1;
                remain = 0x1000 - offset;
                if (Integer.compareUnsigned(remain, size) >= 0) {
                    if ((ld32(ep + tlb_entry.fast_flags) & 0x00000200) != 0) {
                        host = ld32(ep + tlb_entry.host_page) + offset;
                        st8(host, ld32(value + REG80.d + REG80_anon.l) & 0xff);
                        st8(host + 1, ld32(value + REG80.d + REG80_anon.l) >>> 8 & 0xff);
                        st8(host + 2, ld32(value + REG80.d + REG80_anon.l) >>> 16 & 0xff);
                        st8(host + 3, ld32(value + REG80.d + REG80_anon.l) >>> 24);
                        st8(host + 4, ld32(value + REG80.d + REG80_anon.l + 4) & 0xff);
                        st8(host + 4 + 1, ld32(value + REG80.d + REG80_anon.l + 4) >>> 8 & 0xff);
                        st8(host + 4 + 2, ld32(value + REG80.d + REG80_anon.l + 4) >>> 16 & 0xff);
                        st8(host + 4 + 3, ld32(value + REG80.d + REG80_anon.l + 4) >>> 24);
                        st8(host + 8, ldu16(value + REG80.d + REG80_anon.h) & 0xff);
                        st8(host + 8 + 1, ldu16(value + REG80.d + REG80_anon.h) >> 8);
                        leave(fp + 16);
                        return;
                    }
                    Cpu_mem.cpu_memorywrite_f(ld32(ep + tlb_entry.paddr) + offset, value);
                    leave(fp + 16);
                    return;
                }
                st32(paddr, ld32(ep + tlb_entry.paddr) + offset);
            } else {
                st32(paddr, paging_walk(laddr, ucrw, 0));
                remain = 0x1000 - (laddr & 0x1000 - 1);
                if (Integer.compareUnsigned(remain, size) >= 0) {
                    Cpu_mem.cpu_memorywrite_f(ld32(paddr), value);
                    leave(fp + 16);
                    return;
                }
            }
        }
        st32(paddr + 4, paging(laddr + remain, ucrw));
        for (i = 0; Integer.compareUnsigned(i, remain) < 0; i++) {
            Cpumem.memp_write8_fast(ld32(paddr) + i, ldu8(value + REG80.b + i));
        }
        for (j = 0; Integer.compareUnsigned(i, size) < 0; i++, j++) {
            Cpumem.memp_write8_fast(ld32(paddr + 4) + j, ldu8(value + REG80.b + i));
        }
        leave(fp + 16);
    }

    public static void cpu_linear_memory_writes(int laddr, int dat, int leng, int ucrw) {
        int paddr = 0;
        long value = 0;
        int p = dat;
        while (leng != 0) {
            int inPageSize = 0x1000 - (laddr & 0x1000 - 1);
            inPageSize = Integer.compareUnsigned(inPageSize, leng) < 0 ? inPageSize : leng;
            {
                int ep = 0;
                int offset = 0;
                ep = tlb_lookup_data_write_fast(laddr, ucrw);
                if (ep != 0) {
                    offset = laddr & 0x1000 - 1;
                    if ((ld32(ep + tlb_entry.fast_flags) & 0x00000200) != 0) {
                        Libc.memcpy(ld32(ep + tlb_entry.host_page) + offset, p, inPageSize);
                    } else {
                        Cpumem.memp_writes(ld32(ep + tlb_entry.paddr) + offset, p, inPageSize);
                    }
                } else {
                    paddr = paging_walk(laddr, ucrw, 0);
                    Cpumem.memp_writes(paddr, p, inPageSize);
                }
            }
            p += inPageSize;
            laddr += inPageSize;
            leng -= inPageSize;
        }
    }

    /**
     * linear address memory access function
     */
    public static void cpu_memory_access_la_region(int laddr, int length, int ucrw, int data) {
        int paddr = 0;
        int remain = 0;
        // page remain
        int r = 0;
        while (length != 0) {
            remain = 0x1000 - (laddr & 0x1000 - 1);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
                paddr = laddr;
            } else {
                paddr = paging(laddr, ucrw);
            }
            r = Integer.compareUnsigned(remain, length) > 0 ? length : remain;
            if ((ucrw & 1 << 0) == 0) {
                Cpumem.memp_reads(paddr, data, r);
            } else {
                Cpumem.memp_writes(paddr, data, r);
            }
            laddr += r;
            data += r;
            length -= r;
        }
    }

    public static int laddr2paddr(int laddr, int ucrw) {
        return paging(laddr, ucrw);
    }

    /**
     * paging
     */
    public static int paging(int laddr, int ucrw) {
        int ep = 0;
        // HAXMはエミュレーションTLBを使わない
        ep = tlb_lookup_fast(laddr, ucrw);
        if (ep != 0) {
            return ld32(ep + tlb_entry.paddr) + (laddr & 0x1000 - 1);
        }
        return paging_walk(laddr, ucrw, 0);
    }

    public static int paging_walk(int laddr, int ucrw, int cached_ep) {
        int ep = 0;
        int paddr = 0;
        int pde_addr = 0;
        int pde = 0;
        int pte_addr = 0;
        int pte = 0;
        int bit = 0;
        int err = 0;
        L1: {
            // physical address
            // page directory entry address
            // page directory entry
            // page table entry address
            // page table entry
            if (cached_ep != 0) {
                st32(cached_ep, 0);
            }
            pde_addr = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.pde_base) + (laddr >>> 20 & 0xffc);
            pde = Cpumem.memp_read32_paging_fast(pde_addr);
            if ((pde & 1 << 0) == 0) {
                err = 0;
                break L1;
            }
            if ((pde & 1 << 5) == 0) {
                pde |= 1 << 5;
                Cpumem.memp_write32_paging_fast(pde_addr, pde);
            }
            // HAXMは4MBページのことがある
            // 4MB page size
            {
                // 4KB page size
                pte_addr = (pde & 0xfffff000) + (laddr >>> 10 & 0xffc);
                pte = Cpumem.memp_read32_paging_fast(pte_addr);
                if ((pte & 1 << 0) == 0) {
                    err = 0;
                    break L1;
                }
                if ((pte & 1 << 5) == 0) {
                    pte |= 1 << 5;
                    Cpumem.memp_write32_paging_fast(pte_addr, pte);
                }
                // make physical address
                paddr = (pte & 0xfffff000) + (laddr & 0x1000 - 1);
                bit = ucrw & (1 << 0 | 1 << 3);
                bit |= pde & pte & (1 << 1 | 1 << 2);
                bit |= ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.page_wp);
                if ((0xd0ddd0ff & 1 << bit) == 0) {
                    err = 1;
                    break L1;
                }
                if ((ucrw & 1 << 0) != 0 && (pte & 1 << 6) == 0) {
                    pte |= 1 << 6;
                    Cpumem.memp_write32_paging_fast(pte_addr, pte);
                }
                ep = tlb_update(laddr, pte, (bit & (1 << 1 | 1 << 2)) + ((ucrw & 1 << 1) != 0 ? 1 : 0));
                if (cached_ep != 0) {
                    st32(cached_ep, ep);
                }
            }
            return paddr;
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr2, laddr);
        err |= (ucrw & 1 << 0) << 1;
        err |= (ucrw & 1 << 3) >> 1;
        Exception.exception(Exception_h.PF_EXCEPTION, err);
        return 0;
    }

    /**
     * TLB
     */
    public static void tlb_init() {
        Libc.memset(tlb, 0, 2 * tlb_t.SIZEOF);
        tlb_update_access_flags();
        codefetch_cache_invalidate();
    }

    public static void tlb_flush() {
        int ep = 0;
        int i = 0;
        int n = 0;
        // Keep the precomputed CR0.WP-dependent write flag synchronized.
        tlb_update_access_flags();
        codefetch_cache_invalidate();
        for (n = 0; n < 2; n++) {
            for (i = 0; i < 1 << 6; i++) {
                ep = tlb + n * tlb_t.SIZEOF + tlb_t.entry + i * tlb_entry.SIZEOF;
                if ((ld32(ep + tlb_entry.tag) & 1 << 0) != 0 && !false) {
                    st32(ep + tlb_entry.tag, 0);
                }
            }
        }
    }

    public static void tlb_flush_all() {
        tlb_init();
    }

    public static void tlb_flush_page(int laddr) {
        int ep = 0;
        int idx = 0;
        int n = 0;
        codefetch_cache_invalidate_page(laddr);
        idx = laddr >>> 12 & (1 << 6) - 1;
        for (n = 0; n < 2; n++) {
            ep = tlb + n * tlb_t.SIZEOF + tlb_t.entry + idx * tlb_entry.SIZEOF;
            if ((ld32(ep + tlb_entry.tag) & 1 << 0) != 0) {
                if ((laddr & ~((1 << 12) - 1)) == (ld32(ep + tlb_entry.tag) & ~((1 << 12) - 1))) {
                    st32(ep + tlb_entry.tag, 0);
                }
            }
        }
    }

    public static int tlb_lookup(int laddr, int ucrw) {
        return tlb_lookup_fast(laddr, ucrw);
    }

    public static int tlb_update(int laddr, int entry, int bit) {
        int ep = 0;
        int idx = 0;
        int n = 0;
        n = bit & 1;
        idx = laddr >>> 12 & (1 << 6) - 1;
        ep = tlb + n * tlb_t.SIZEOF + tlb_t.entry + idx * tlb_entry.SIZEOF;
        if (n == 1) {
            codefetch_cache_invalidate_page(laddr);
        }
        st32(ep + tlb_entry.tag, 1 << 0);
        {
            st32(ep + tlb_entry.tag, ld32(ep + tlb_entry.tag) & ~~((1 << 12) - 1));
            st32(ep + tlb_entry.tag, ld32(ep + tlb_entry.tag) | laddr & ~((1 << 12) - 1));
        }
        {
            st32(ep + tlb_entry.tag, ld32(ep + tlb_entry.tag) | entry & (1 << 8 | 1 << 6));
            st32(ep + tlb_entry.tag, ld32(ep + tlb_entry.tag) | bit & (1 << 1 | 1 << 2));
        }
        st32(ep + tlb_entry.paddr, entry & 0xfffff000);
        st32(ep + tlb_entry.host_page, Cpumem.memp_get_direct_host_page(ld32(ep + tlb_entry.paddr)));
        st32(ep + tlb_entry.fast_flags, tlb_make_fast_flags(entry, bit, n, ld32(ep + tlb_entry.host_page) != 0 ? 1 : 0));
        return ep;
    }
}

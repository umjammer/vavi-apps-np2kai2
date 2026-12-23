// ported from np2kai: i386c/ia32/cpu_mem.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG80;
import vavi.apps.np2kai2.struct.REG80_anon;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.struct.descriptor_t_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cpu_mem.c
 */
@SuppressWarnings("unused")
public final class Cpu_mem {

    private Cpu_mem() {}

    public static int check_limit_upstairs(int sdp, int offset, int len, int is32bit) {
        int limit = 0;
        int end = 0;
        L1: {
            len--;
            end = offset + len;
            if (ldu8(sdp + descriptor_t.s) != 0 && ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0 && ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) != 0) {
                // expand-down data segment
                limit = is32bit != 0 ? 0xffffffff : 0x0000ffff;
                if (Integer.compareUnsigned(ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit), limit) >= 0) {
                    break L1;
                }
                if (ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) == 0) {
                    //   32bit       16bit
                    // +-------+   +-------+ FFFFFFFFh
                    // |       |   |       |
                    // |       |   +  [1]  + 0000FFFFh
                    // | valid |   |       |
                    // |       |   +-------+ 0000FFFFh - len -1
                    // |       |   | valid |
                    // +-------+   +-------+ 00000000h
                    // Expand-down segments start at limit + 1.  Therefore
                    // offset 0 is not valid even when the descriptor limit is 0.
                    if (Integer.compareUnsigned(len, limit) > 0 || Integer.compareUnsigned(end, offset) < 0 || offset == 0 || Integer.compareUnsigned(end, limit) > 0) {
                        // upper bound
                        break L1;
                    }
                } else {
                    //   32bit       16bit
                    // +-------+   +-------+ FFFFFFFFh
                    // |  [2]  |   |       |
                    // +-------+   +.......+ FFFFFFFFh - len - 1
                    // |       |   |  [2]  |
                    // |       |   +.......+ 0000FFFFh
                    // | valid |   |       |
                    // |       |   +-------+ 0000FFFFh - len - 1
                    // |       |   | valid |
                    // +-------+   +-------+ seg.limit
                    // |  [1]  |   |  [1]  |
                    // +-------+   +-------+ 00000000h
                    if (Integer.compareUnsigned(len, limit - ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0 || Integer.compareUnsigned(end, offset) < 0 || Integer.compareUnsigned(offset, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) <= 0 || Integer.compareUnsigned(end, limit) > 0) {
                        // [2]
                        break L1;
                    }
                }
            } else {
                // expand-up data or code segment
                if (ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) == 0xffffffff) {
                    //  16/32bit
                    // +-------+ FFFFFFFFh
                    // |       |
                    // |       |
                    // | valid |
                    // |       |
                    // |       |
                    // +-------+ 00000000h
                    st8(sdp + descriptor_t.flag, ldu8(sdp + descriptor_t.flag) | 1 << 2);
                } else {
                    //  16/32bit
                    // +-------+ FFFFFFFFh
                    // |       |
                    // |       |
                    // |  [1]  |
                    // +.......+ seg.limit
                    // |       |
                    // +-------+ seg.limit - len - 1
                    // | valid |
                    // +-------+ 00000000h
                    if (Integer.compareUnsigned(len, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0 || Integer.compareUnsigned(end, offset) < 0 || Integer.compareUnsigned(end, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                        // [1]
                        break L1;
                    }
                }
            }
            return 1;
        }
        // Ok!
        return 0;
    }

    public static void cpu_memoryread_check(int sdp, int offset, int len, int e) {
        L1: {
            if (ldu8(sdp + descriptor_t.valid) == 0) {
                e = Exception_h.GP_EXCEPTION;
                break L1;
            }
            if (ldu8(sdp + descriptor_t.p) == 0 || ldu8(sdp + descriptor_t.s) == 0 || ldu8(sdp + descriptor_t.s) != 0 && ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0 && ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
                break L1;
            }
            switch (ldu8(sdp + descriptor_t.type)) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 10:
            case 11:
            case 14:
            case 15:
                if (!(check_limit_upstairs(sdp, offset, len, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                    break L1;
                }
                break;
            default:
                break L1;
            }
            st8(sdp + descriptor_t.flag, ldu8(sdp + descriptor_t.flag) | 1 << 0);
            return;
        }
        Exception.exception(e, 0);
    }

    public static void cpu_memorywrite_check(int sdp, int offset, int len, int e) {
        L1: {
            if (ldu8(sdp + descriptor_t.valid) == 0) {
                e = Exception_h.GP_EXCEPTION;
                break L1;
            }
            if (ldu8(sdp + descriptor_t.p) == 0 || ldu8(sdp + descriptor_t.s) == 0 || ldu8(sdp + descriptor_t.s) != 0 && ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0 || ldu8(sdp + descriptor_t.s) != 0 && ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0 && ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
                break L1;
            }
            switch (ldu8(sdp + descriptor_t.type)) {
            case 2:
            case 3:
            case 6:
            case 7:
                if (!(check_limit_upstairs(sdp, offset, len, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                    break L1;
                }
                break;
            default:
                break L1;
            }
            st8(sdp + descriptor_t.flag, ldu8(sdp + descriptor_t.flag) | (1 << 1 | 1 << 0));
            return;
        }
        Exception.exception(e, 0);
    }

    public static void cpu_stack_push_check(int s, int sdp, int sp, int len, int is32bit) {
        int limit = 0;
        int seglimit = 0;
        int start = 0;
        L1: {
            len--;
            if (ldu8(sdp + descriptor_t.valid) == 0 || ldu8(sdp + descriptor_t.p) == 0 || ldu8(sdp + descriptor_t.s) == 0 || ldu8(sdp + descriptor_t.s) != 0 && ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0 || ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
                break L1;
            }
            // start = sp - len;
            // limit = is32bit ? 0xffffffff : 0x0000ffff;
            limit = is32bit != 0 ? 0xffffffff : 0x0000ffff;
            sp = sp - 1 & limit;
            start = sp - len & limit;
            if (ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) != 0) {
                // expand-down stack
                if (ldu8(sdp + descriptor_t.d) == 0) {
                    if (Integer.compareUnsigned(sp, limit) > 0) {
                        // [*]
                        break L1;
                    }
                }
                if (Integer.compareUnsigned(ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit), limit) >= 0) {
                    break L1;
                }
                if (ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) == 0) {
                    //   32bit       16bit
                    // +-------+   +-------+ FFFFFFFFh
                    // |       |   |  [*]  |
                    // |       |   +-------+ 0000FFFFh
                    // | valid |   |       |
                    // |       |   | valid |
                    // |       |   |       |
                    // +-------+   +-------+ 00000000h
                    if (ldu8(sdp + descriptor_t.d) == 0) {
                        if (Integer.compareUnsigned(sp, limit) > 0) {
                            // [1]
                            break L1;
                        }
                    } else {
                        st8(sdp + descriptor_t.flag, ldu8(sdp + descriptor_t.flag) | 1 << 2);
                    }
                } else {
                    //   32bit       16bit
                    // +-------+   +-------+ FFFFFFFFh
                    // |       |   |  [*]  |
                    // | valid |   +-------+ 0000FFFFh
                    // |       |   | valid |
                    // +-------+   +-------+ seg.limit + len - 1
                    // |       |   |       |
                    // +..[1]..+   +..[1]..+ seg.limit
                    // |       |   |       |
                    // +-------+   +-------+ 00000000h
                    if (Integer.compareUnsigned(len, limit - ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0 || Integer.compareUnsigned(start, sp) > 0 || Integer.compareUnsigned(start, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) < 0) {
                        // [1]
                        break L1;
                    }
                }
            } else {
                // expand-up stack
                seglimit = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit);
                if (Integer.compareUnsigned(seglimit, limit) > 0) {
                    seglimit = limit;
                }
                if (seglimit == limit) {
                    //   32bit       16bit
                    // +-------+   +-------+ FFFFFFFFh
                    // |       |   |  [1]  |
                    // |       |   +-------+ 0000FFFFh
                    // | valid |   |       |
                    // |       |   | valid |
                    // |       |   |       |
                    // +-------+   +-------+ 00000000h
                    if (ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) == 0xffffffff) {
                        st8(sdp + descriptor_t.flag, ldu8(sdp + descriptor_t.flag) | 1 << 2);
                    }
                } else {
                    //   32bit       16bit
                    // +-------+   +-------+ FFFFFFFFh
                    // |       |   |       |
                    // |  [1]  |   +  [1]  + 0000FFFFh
                    // |       |   |       |
                    // +-------+   +-------+ seg.limit
                    // | valid |   | valid |
                    // +.......+   +.......+ len - 1
                    // |  [+]  |   |  [+]  |
                    // +-------+   +-------+ 00000000h
                    // [+]: wrap check
                    if (Integer.compareUnsigned(len, seglimit) > 0 || Integer.compareUnsigned(start, sp) > 0 || Integer.compareUnsigned(sp, seglimit + 1) > 0) {
                        // [1]
                        break L1;
                    }
                }
            }
            return;
        }
        Exception.exception(Exception_h.SS_EXCEPTION, s & 0xfffc);
    }

    public static void cpu_stack_pop_check(int s, int sdp, int sp, int len, int is32bit) {
        L1: {
            if (ldu8(sdp + descriptor_t.valid) == 0 || ldu8(sdp + descriptor_t.p) == 0 || ldu8(sdp + descriptor_t.s) == 0 || ldu8(sdp + descriptor_t.s) != 0 && ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0 || ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
                break L1;
            }
            if (check_limit_upstairs(sdp, sp, len, is32bit) == 0) {
                break L1;
            }
            return;
        }
        Exception.exception(Exception_h.SS_EXCEPTION, s & 0xfffc);
    }

    /**
     * code fetch
     */
    public static int cpu_codefetch(int offset) {
        int ucrw = 1 << 1 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode);
        int sdp = 0;
        int addr = 0;
        sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF;
        addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
            return Cpumem.memp_read8_codefetch_fast(addr);
        }
        if (Integer.compareUnsigned(offset, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) <= 0) {
            return Paging_h.cpu_lmemoryread_b_codefetch(addr, ucrw);
        }
        Exception.exception(Exception_h.GP_EXCEPTION, 0);
        return 0;
    }

    public static int cpu_codefetch_w(int offset) {
        int ucrw = 1 << 1 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode);
        int sdp = 0;
        int addr = 0;
        sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF;
        addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
            return Cpumem.memp_read16_codefetch_fast(addr);
        }
        if (Integer.compareUnsigned(offset, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) - 1) <= 0) {
            return Paging_h.cpu_lmemoryread_w_codefetch(addr, ucrw);
        }
        Exception.exception(Exception_h.GP_EXCEPTION, 0);
        return 0;
    }

    public static int cpu_codefetch_d(int offset) {
        int ucrw = 1 << 1 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode);
        int sdp = 0;
        int addr = 0;
        sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF;
        addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
            return Cpumem.memp_read32_codefetch_fast(addr);
        }
        if (Integer.compareUnsigned(offset, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) - 3) <= 0) {
            return Paging_h.cpu_lmemoryread_d_codefetch(addr, ucrw);
        }
        Exception.exception(Exception_h.GP_EXCEPTION, 0);
        return 0;
    }

    /**
     * additional physical address memory access functions
     */
    public static long cpu_memoryread_q(int paddr) {
        long value = 0;
        value = Cpumem.memp_read32_fast(paddr) & 0xffffffffL;
        value += (Cpumem.memp_read32_fast(paddr + 4) & 0xffffffffL) << 32;
        return value;
    }

    public static void cpu_memorywrite_q(int paddr, long value) {
        Cpumem.memp_write32_fast(paddr, (int) value);
        Cpumem.memp_write32_fast(paddr + 4, (int) (value >>> 32));
    }

    public static int cpu_memoryread_f(int paddr, int ret_) {
        final int fp = enter(16);
        final int value = fp + 0;
        // int i;
        // for (i = 0; i < (int)sizeof(REG80); ++i) {
        // value.b[i] = cpu_memoryread(paddr + i);
        // }
        st32(value + REG80.d + REG80_anon.l, Cpumem.memp_read32_fast(paddr));
        st32(value + REG80.d + REG80_anon.l + 4, Cpumem.memp_read32_fast(paddr + 4));
        st16(value + REG80.d + REG80_anon.h, Cpumem.memp_read16_fast(paddr + 8));
        copy(ret_, value, REG80.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static void cpu_memorywrite_f(int paddr, int value) {
        // int i;
        // for (i = 0; i < (int)sizeof(REG80); ++i) {
        // cpu_memorywrite(paddr + i, value->b[i]);
        // }
        Cpumem.memp_write32_fast(paddr, ld32(value + REG80.d + REG80_anon.l));
        Cpumem.memp_write32_fast(paddr + 4, ld32(value + REG80.d + REG80_anon.l + 4));
        Cpumem.memp_write16_fast(paddr + 8, ldu16(value + REG80.d + REG80_anon.h));
    }

    public static void cpu_vmemorywrite_prepare_common(int idx, int offset, int length, int paddr, int remain) {
        int sdp = 0;
        int addr = 0;
        int first = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    st32(paddr, addr);
                    if (remain != 0) {
                        st32(remain, length);
                    }
                    return;
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 1) == 0) {
                    cpu_memorywrite_check(sdp, offset, length, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, length, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
                    st32(paddr, addr);
                    if (remain != 0) {
                        st32(remain, length);
                    }
                    return;
                }
                first = 0x1000 - (addr & 0x1000 - 1);
                st32(paddr, Paging.laddr2paddr(addr, 1 << 0 | 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode)));
                if (Integer.compareUnsigned(first, length) < 0) {
                    st32(paddr + 4, Paging.laddr2paddr(addr + first, 1 << 0 | 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode)));
                    if (remain != 0) {
                        st32(remain, first);
                    }
                } else if (remain != 0) {
                    st32(remain, length);
                }
                return;
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
    }

    public static void cpu_vmemorywrite_prepare_b(int idx, int offset, int paddr) {
        final int fp = enter(16);
        final int tmp = fp + 0;
        final int remain_p = fp + 8;
        cpu_vmemorywrite_prepare_common(idx, offset, 1, tmp, remain_p);
        st32(paddr, ld32(tmp));
        leave(fp + 16);
    }

    public static void cpu_vmemorywrite_prepare_w(int idx, int offset, int paddr, int remain) {
        cpu_vmemorywrite_prepare_common(idx, offset, 2, paddr, remain);
    }

    public static void cpu_vmemorywrite_prepare_d(int idx, int offset, int paddr, int remain) {
        cpu_vmemorywrite_prepare_common(idx, offset, 4, paddr, remain);
    }

    public static void cpu_vmemorywrite_commit_w(int paddr, int remain, int data) {
        if (Integer.compareUnsigned(remain, 2) >= 0) {
            Cpumem.memp_write16_fast(ld32(paddr), data);
        } else {
            Cpumem.memp_write8_fast(ld32(paddr), data & 0xff);
            Cpumem.memp_write8_fast(ld32(paddr + 4), data >> 8);
        }
    }

    public static void cpu_vmemorywrite_commit_d(int paddr, int remain, int data) {
        switch (remain) {
        case 1:
            Cpumem.memp_write8_fast(ld32(paddr), data & 0xff);
            Cpumem.memp_write16_fast(ld32(paddr + 4), data >>> 8 & 0xffff);
            Cpumem.memp_write8_fast(ld32(paddr + 4) + 2, data >>> 24);
            break;
        case 2:
            Cpumem.memp_write16_fast(ld32(paddr), data & 0xffff);
            Cpumem.memp_write16_fast(ld32(paddr + 4), data >>> 16);
            break;
        case 3:
            Cpumem.memp_write8_fast(ld32(paddr), data & 0xff);
            Cpumem.memp_write16_fast(ld32(paddr) + 1, data >>> 8 & 0xffff);
            Cpumem.memp_write8_fast(ld32(paddr + 4), data >>> 24);
            break;
        default:
            Cpumem.memp_write32_fast(ld32(paddr), data);
            break;
        }
    }

    public static int cpu_vmemoryread_b(int idx, int offset) {
        int sdp = 0;
        int addr = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    return Cpumem.memp_read8_fast(addr);
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 0) == 0) {
                    cpu_memoryread_check(sdp, offset, 1, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 1, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                return Paging_h.cpu_lmemoryread_b(addr, 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
        return 0;
    }

    public static void cpu_vmemorywrite_b(int idx, int offset, int value) {
        int sdp = 0;
        int addr = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    Cpumem.memp_write8_fast(addr, value);
                    return;
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 1) == 0) {
                    cpu_memorywrite_check(sdp, offset, 1, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 1, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                Paging_h.cpu_lmemorywrite_b(addr, value, 1 << 0 | 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
                return;
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
    }

    public static int cpu_vmemory_RMW_b(int idx, int offset, int func, int arg) {
        int sdp = 0;
        int addr = 0;
        int result = 0;
        int value = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    value = Cpumem.memp_read8_fast(addr);
                    result = Fn.I_II(func).call(value, arg);
                    Cpumem.memp_write8_fast(addr, result & 0xff);
                    return value;
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 1) == 0) {
                    cpu_memorywrite_check(sdp, offset, 1, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 1, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                return Paging_h.cpu_lmemory_RMW_b(addr, func, arg);
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
        return 0;
    }

    public static int cpu_vmemoryread_w(int idx, int offset) {
        int sdp = 0;
        int addr = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    return Cpumem.memp_read16_fast(addr);
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 0) == 0) {
                    cpu_memoryread_check(sdp, offset, 2, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 2, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                return Paging_h.cpu_lmemoryread_w(addr, 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
        return 0;
    }

    public static void cpu_vmemorywrite_w(int idx, int offset, int value) {
        int sdp = 0;
        int addr = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    Cpumem.memp_write16_fast(addr, value);
                    return;
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 1) == 0) {
                    cpu_memorywrite_check(sdp, offset, 2, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 2, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                Paging_h.cpu_lmemorywrite_w(addr, value, 1 << 0 | 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
                return;
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
    }

    public static int cpu_vmemory_RMW_w(int idx, int offset, int func, int arg) {
        int sdp = 0;
        int addr = 0;
        int result = 0;
        int value = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    value = Cpumem.memp_read16_fast(addr);
                    result = Fn.I_II(func).call(value, arg);
                    Cpumem.memp_write16_fast(addr, result & 0xffff);
                    return value;
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 1) == 0) {
                    cpu_memorywrite_check(sdp, offset, 2, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 2, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                return Paging_h.cpu_lmemory_RMW_w(addr, func, arg);
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
        return 0;
    }

    public static int cpu_vmemoryread_d(int idx, int offset) {
        int sdp = 0;
        int addr = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    return Cpumem.memp_read32_fast(addr);
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 0) == 0) {
                    cpu_memoryread_check(sdp, offset, 4, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 4, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                return Paging_h.cpu_lmemoryread_d(addr, 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
        return 0;
    }

    public static void cpu_vmemorywrite_d(int idx, int offset, int value) {
        int sdp = 0;
        int addr = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    Cpumem.memp_write32_fast(addr, value);
                    return;
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 1) == 0) {
                    cpu_memorywrite_check(sdp, offset, 4, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 4, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                Paging_h.cpu_lmemorywrite_d(addr, value, 1 << 0 | 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
                return;
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
    }

    public static int cpu_vmemory_RMW_d(int idx, int offset, int func, int arg) {
        int sdp = 0;
        int addr = 0;
        int result = 0;
        int value = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    value = Cpumem.memp_read32_fast(addr);
                    result = Fn.I_II(func).call(value, arg);
                    Cpumem.memp_write32_fast(addr, result);
                    return value;
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 1) == 0) {
                    cpu_memorywrite_check(sdp, offset, 4, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 4, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                return Paging_h.cpu_lmemory_RMW_d(addr, func, arg);
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
        return 0;
    }

    public static long cpu_vmemoryread_q(int idx, int offset) {
        int sdp = 0;
        int addr = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    return cpu_memoryread_q(addr);
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 0) == 0) {
                    cpu_memoryread_check(sdp, offset, 8, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 8, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                return Paging_h.cpu_lmemoryread_q(addr, 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
        return 0L;
    }

    public static void cpu_vmemorywrite_q(int idx, int offset, long value) {
        int sdp = 0;
        int addr = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    cpu_memorywrite_q(addr, value);
                    return;
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 1) == 0) {
                    cpu_memorywrite_check(sdp, offset, 8, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 8, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                Paging_h.cpu_lmemorywrite_q(addr, value, 1 << 0 | 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
                return;
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
    }

    public static int cpu_vmemoryread_f(int idx, int offset, int ret_) {
        final int fp = enter(48);
        int sdp = 0;
        int addr = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    copy(ret_, cpu_memoryread_f(addr, fp + 0), REG80.SIZEOF);
                    leave(fp + 48);
                    return ret_;
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 0) == 0) {
                    cpu_memoryread_check(sdp, offset, 10, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 10, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                copy(ret_, Paging_h.cpu_lmemoryread_f(addr, 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode), fp + 12), REG80.SIZEOF);
                leave(fp + 48);
                return ret_;
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
        {
            final int dummy = fp + 24;
            Libc.memset(dummy, 0, REG80.SIZEOF);
            copy(ret_, dummy, REG80.SIZEOF);
            leave(fp + 48);
            return ret_;
        }
    }

    public static void cpu_vmemorywrite_f(int idx, int offset, int value) {
        int sdp = 0;
        int addr = 0;
        int exc = 0;
        L2: {
            L1: {
                sdp = Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + idx * descriptor_t.SIZEOF;
                addr = ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) + offset;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
                    cpu_memorywrite_f(addr, value);
                    return;
                }
                if (ldu8(sdp + descriptor_t.valid) == 0) {
                    exc = Exception_h.GP_EXCEPTION;
                    break L2;
                }
                if ((ldu8(sdp + descriptor_t.flag) & 1 << 1) == 0) {
                    cpu_memorywrite_check(sdp, offset, 10, idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION);
                } else if ((ldu8(sdp + descriptor_t.flag) & 1 << 2) == 0) {
                    if (!(check_limit_upstairs(sdp, offset, 10, ldu8(sdp + descriptor_t.d) != 0 ? 1 : 0) != 0)) {
                        break L1;
                    }
                }
                Paging_h.cpu_lmemorywrite_f(addr, value, 1 << 0 | 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
                return;
            }
            exc = idx == Cpu_h.CPU_SS_INDEX ? Exception_h.SS_EXCEPTION : Exception_h.GP_EXCEPTION;
        }
        Exception.exception(exc, 0);
    }
}

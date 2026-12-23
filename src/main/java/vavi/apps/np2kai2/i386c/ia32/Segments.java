// ported from np2kai: i386c/ia32/segments.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.struct.descriptor_t_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon_2;
import vavi.apps.np2kai2.struct.selector_t;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * segments.c
 */
@SuppressWarnings("unused")
public final class Segments {

    private Segments() {}

    static final int s_0 = cstr("load_segreg: CS");
    static final int s_1 = cstr("load_segreg(): segment register index is invalid");

    public static void load_segreg(int idx, int selector, int sregp, int sdp, int exc) {
        final int fp = enter(48);
        final int sel = fp + 0;
        int rv = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            // real-mode or vm86 mode
            st16(sregp, selector);
            segdesc_set_default(idx, selector, sel + selector_t.desc);
            copy(sdp, sel + selector_t.desc, descriptor_t.SIZEOF);
            leave(fp + 48);
            return;
        }
        // protected mode
        if (idx == Cpu_h.CPU_CS_INDEX) {
            Interface.ia32_panic(s_0, 0);
        }
        rv = parse_selector(sel, selector);
        if (rv < 0) {
            if (rv != -2 || idx == Cpu_h.CPU_SS_INDEX) {
                Exception.exception(exc, ldu16(sel + selector_t.idx));
            }
            // null selector
            st16(sregp, ldu16(sel + selector_t.selector));
            Libc.memset(sdp, 0, descriptor_t.SIZEOF);
            leave(fp + 48);
            return;
        }
        switch (idx) {
        case Cpu_h.CPU_SS_INDEX:
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != ldu16(sel + selector_t.rpl) || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) != ldu8(sel + selector_t.desc + descriptor_t.dpl) || ldu8(sel + selector_t.desc + descriptor_t.s) == 0 || ldu8(sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0 || ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
                Exception.exception(exc, ldu16(sel + selector_t.idx));
            }
            // not present
            rv = selector_is_not_present(sel);
            if (rv < 0) {
                Exception.exception(Exception_h.SS_EXCEPTION, ldu16(sel + selector_t.idx));
            }
            load_ss(ldu16(sel + selector_t.selector), sel + selector_t.desc, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl));
            break;
        case Cpu_h.CPU_ES_INDEX:
        case Cpu_h.CPU_DS_INDEX:
        case Cpu_h.CPU_FS_INDEX:
        case Cpu_h.CPU_GS_INDEX:
            if (ldu8(sel + selector_t.desc + descriptor_t.s) == 0 || ldu8(sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr) == 0) {
                Exception.exception(exc, ldu16(sel + selector_t.idx));
            }
            if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0 && ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c) == 0 || ldu8(sel + selector_t.desc + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec) == 0) {
                // check privilege level
                if (ldu16(sel + selector_t.rpl) > ldu8(sel + selector_t.desc + descriptor_t.dpl) || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.rpl) > ldu8(sel + selector_t.desc + descriptor_t.dpl)) {
                    Exception.exception(exc, ldu16(sel + selector_t.idx));
                }
            }
            // not present
            rv = selector_is_not_present(sel);
            if (rv < 0) {
                Exception.exception(Exception_h.NP_EXCEPTION, ldu16(sel + selector_t.idx));
            }
            st16(sregp, ldu16(sel + selector_t.selector));
            copy(sdp, sel + selector_t.desc, descriptor_t.SIZEOF);
            break;
        default:
            Interface.ia32_panic(s_1, 0);
            break;
        }
        leave(fp + 48);
    }

    /**
     * load SS register
     */
    public static void load_ss(int selector, int sdp, int cpl) {
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32, ldu8(sdp + descriptor_t.d));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4, selector & ~3 | cpl & 3);
        copy(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sdp, descriptor_t.SIZEOF);
    }

    /**
     * load CS register
     */
    public static void load_cs(int selector, int sdp, int new_cpl) {
        int cpl = new_cpl & 3;
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32, st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32, st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32, st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.as_32, ldu8(sdp + descriptor_t.d)))));
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, (selector & ~3 | cpl) & 0xffff);
        copy(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, sdp, descriptor_t.SIZEOF);
        Ia32.set_cpl(cpl);
    }

    /**
     * load LDT register
     */
    public static void load_ldtr(int selector, int exc) {
        final int fp = enter(48);
        final int sel = fp + 0;
        int rv = 0;
        Libc.memset(sel, 0, selector_t.SIZEOF);
        rv = parse_selector(sel, selector);
        if (rv < 0 || ldu8(sel + selector_t.ldt) != 0) {
            if (rv == -2) {
                // null segment
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.ldtr, 0);
                Libc.memset(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ldtr, 0, descriptor_t.SIZEOF);
                leave(fp + 48);
                return;
            }
            Exception.exception(exc, ldu16(sel + selector_t.idx));
        }
        // check descriptor type
        if (ldu8(sel + selector_t.desc + descriptor_t.s) != 0 || ldu8(sel + selector_t.desc + descriptor_t.type) != 0x02) {
            Exception.exception(exc, ldu16(sel + selector_t.idx));
        }
        // not present
        rv = selector_is_not_present(sel);
        if (rv < 0) {
            Exception.exception(exc == Exception_h.TS_EXCEPTION ? Exception_h.TS_EXCEPTION : Exception_h.NP_EXCEPTION, ldu16(sel + selector_t.idx));
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.ldtr, ldu16(sel + selector_t.selector));
        copy(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ldtr, sel + selector_t.desc, descriptor_t.SIZEOF);
        leave(fp + 48);
    }

    public static void load_descriptor(int sdp, int addr) {
        int l = 0;
        int h = 0;
        l = Paging_h.cpu_lmemoryread_d(addr, 1 << 2 | 0);
        h = Paging_h.cpu_lmemoryread_d(addr + 4, 1 << 2 | 0);
        Libc.memset(sdp, 0, descriptor_t.SIZEOF);
        st8(sdp + descriptor_t.flag, 0);
        st8(sdp + descriptor_t.p, (h & 1 << 15) != 0 ? 1 : 0);
        st8(sdp + descriptor_t.type, (h & 0xf << 8) >> 8);
        st8(sdp + descriptor_t.dpl, (h & 3 << 13) >> 13);
        st8(sdp + descriptor_t.s, (h & 1 << 12) != 0 ? 1 : 0);
        if (ldu8(sdp + descriptor_t.s) != 0) {
            // code/data
            st8(sdp + descriptor_t.valid, 1);
            st8(sdp + descriptor_t.d, (h & 1 << 22) != 0 ? 1 : 0);
            st8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c, (h & 1 << 11) != 0 ? 1 : 0);
            st8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.g, (h & 1 << 23) != 0 ? 1 : 0);
            st8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr, (ldu8(sdp + descriptor_t.type) & 0x02) != 0 ? 1 : 0);
            st8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec, (ldu8(sdp + descriptor_t.type) & 0x04) != 0 ? 1 : 0);
            st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, l >>> 16 & 0xffff);
            st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) | (h & 0xff) << 16);
            st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) | h & 0xff000000);
            st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, h & 0xf0000 | l & 0xffff);
            if (ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.g) != 0) {
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) << 12);
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) | 0xfff);
            }
        } else {
            // system
            switch (ldu8(sdp + descriptor_t.type)) {
            case 0x02:
                st8(sdp + descriptor_t.valid, 1);
                st8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.g, (h & 1 << 23) != 0 ? 1 : 0);
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, h & 0xff000000);
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) | (h & 0xff) << 16);
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) | l >>> 16);
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, h & 0xf0000);
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) | l & 0xffff);
                if (ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.g) != 0) {
                    st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) << 12);
                    st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) | 0xfff);
                }
                break;
            case 0x05:
                st8(sdp + descriptor_t.valid, 1);
                st16(sdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.selector, l >>> 16);
                break;
            case 0x01:
            case 0x03:
            case 0x09:
            case 0x0b:
                st8(sdp + descriptor_t.valid, 1);
                st8(sdp + descriptor_t.d, (h & 1 << 11) != 0 ? 1 : 0);
                st8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.g, (h & 1 << 23) != 0 ? 1 : 0);
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, h & 0xff000000);
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) | (h & 0xff) << 16);
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase) | l >>> 16);
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, h & 0xf0000);
                st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) | l & 0xffff);
                if (ldu8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.g) != 0) {
                    st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) << 12);
                    st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, ld32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit) | 0xfff);
                }
                break;
            case 0x04:
            case 0x06:
            case 0x07:
                if ((h & 0x0000000e0) == 0) {
                    st8(sdp + descriptor_t.valid, 1);
                    st8(sdp + descriptor_t.d, (h & 1 << 11) != 0 ? 1 : 0);
                    st16(sdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.selector, l >>> 16);
                    st32(sdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.offset, l & 0xffff);
                    st8(sdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.count, h & 0x1f);
                } else {
                    st8(sdp + descriptor_t.valid, 0);
                }
                break;
            case 0x0c:
            case 0x0e:
            case 0x0f:
                if ((h & 0x0000000e0) == 0) {
                    st8(sdp + descriptor_t.valid, 1);
                    st8(sdp + descriptor_t.d, (h & 1 << 11) != 0 ? 1 : 0);
                    st16(sdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.selector, l >>> 16);
                    st32(sdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.offset, h & 0xffff0000);
                    st32(sdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.offset, ld32(sdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.offset) | l & 0xffff);
                    st8(sdp + descriptor_t.u + descriptor_t_anon.gate + descriptor_t_anon_anon_2.count, h & 0x1f);
                } else {
                    st8(sdp + descriptor_t.valid, 0);
                }
                break;
            case 0:
            case 8:
            case 10:
            case 13:
            default:
                st8(sdp + descriptor_t.valid, 0);
                break;
            }
        }
    }

    public static int parse_selector(int ssp, int selector) {
        int base = 0;
        int limit = 0;
        int idx = 0;
        st16(ssp + selector_t.selector, selector);
        st16(ssp + selector_t.idx, selector & ~3);
        st16(ssp + selector_t.rpl, selector & 3);
        st8(ssp + selector_t.ldt, selector & 1 << 2);
        // descriptor table
        idx = selector & ~7;
        if (ldu8(ssp + selector_t.ldt) != 0) {
            // LDT
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ldtr + descriptor_t.valid) == 0) {
                return -1;
            }
            base = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ldtr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase);
            limit = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ldtr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit);
        } else {
            // check null segment
            if (idx == 0) {
                return -2;
            }
            base = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_base);
            limit = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.gdtr_limit);
        }
        if (Integer.compareUnsigned(idx + 7, limit) > 0) {
            return -3;
        }
        // load descriptor
        st32(ssp + selector_t.addr, base + idx);
        load_descriptor(ssp + selector_t.desc, ld32(ssp + selector_t.addr));
        if (ldu8(ssp + selector_t.desc + descriptor_t.valid) == 0) {
            return -4;
        }
        return 0;
    }

    public static int selector_is_not_present(int ssp) {
        int h = 0;
        // not present
        if (ldu8(ssp + selector_t.desc + descriptor_t.p) == 0) {
            return -1;
        }
        // set access bit if code/data segment descriptor
        if (ldu8(ssp + selector_t.desc + descriptor_t.s) != 0) {
            h = Paging_h.cpu_lmemoryread_d(ld32(ssp + selector_t.addr) + 4, 1 << 2 | 0);
            if ((h & 1 << 8) == 0) {
                h |= 1 << 8;
                Paging_h.cpu_lmemorywrite_d(ld32(ssp + selector_t.addr) + 4, h, 1 << 0 | 1 << 2 | 0);
            }
        }
        return 0;
    }

    public static void segdesc_init(int idx, int sreg, int sdp) {
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + idx * 2, sreg);
        segdesc_set_default(idx, sreg, sdp);
    }

    public static void segdesc_set_default(int idx, int selector, int sdp) {
        st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase, selector << 4);
        st32(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit, 0xffff);
        st8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.c, idx == Cpu_h.CPU_CS_INDEX ? 1 : 0);
        // code or data
        st8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.g, 0);
        // non 4k factor scale
        st8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.wr, 1);
        // execute/read(CS) or read/write(others)
        st8(sdp + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.ec, 0);
        // nonconforming(CS) or expand-up(others)
        st8(sdp + descriptor_t.valid, 1);
        // valid
        st8(sdp + descriptor_t.p, 1);
        // present
        st8(sdp + descriptor_t.type, (0x02 << 8 | (idx == Cpu_h.CPU_CS_INDEX ? 1 << 11 : 0)) & 0xff);
        // readable code/writable data segment
        st8(sdp + descriptor_t.dpl, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 ? 3 : 0);
        // descriptor privilege level
        st8(sdp + descriptor_t.rpl, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 ? 3 : 0);
        // request privilege level
        st8(sdp + descriptor_t.s, 1);
        // code/data
        st8(sdp + descriptor_t.d, 0);
        // 16bit
        st8(sdp + descriptor_t.flag, 1 << 0 | 1 << 1);
    }
}

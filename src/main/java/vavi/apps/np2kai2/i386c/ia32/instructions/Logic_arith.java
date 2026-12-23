// ported from np2kai: i386c/ia32/instructions/logic_arith.c

package vavi.apps.np2kai2.i386c.ia32.instructions;

import vavi.apps.np2kai2.i386c.Cpucore;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * logic_arith.c
 */
@SuppressWarnings("unused")
public final class Logic_arith {

    private Logic_arith() {}

    public static final int fp_AND1 = fn((Fn.I_II) Logic_arith::AND1);
    public static final int fp_AND2 = fn((Fn.I_II) Logic_arith::AND2);
    public static final int fp_AND4 = fn((Fn.I_II) Logic_arith::AND4);
    public static final int fp_AND_ALIb = fn((Fn.V_) Logic_arith::AND_ALIb);
    public static final int fp_AND_AXIw = fn((Fn.V_) Logic_arith::AND_AXIw);
    public static final int fp_AND_EAXId = fn((Fn.V_) Logic_arith::AND_EAXId);
    public static final int fp_AND_EbGb = fn((Fn.V_) Logic_arith::AND_EbGb);
    public static final int fp_AND_EbIb = fn((Fn.V_II) Logic_arith::AND_EbIb);
    public static final int fp_AND_EbIb_ext = fn((Fn.V_II) Logic_arith::AND_EbIb_ext);
    public static final int fp_AND_EdGd = fn((Fn.V_) Logic_arith::AND_EdGd);
    public static final int fp_AND_EdIx = fn((Fn.V_II) Logic_arith::AND_EdIx);
    public static final int fp_AND_EdIx_ext = fn((Fn.V_II) Logic_arith::AND_EdIx_ext);
    public static final int fp_AND_EwGw = fn((Fn.V_) Logic_arith::AND_EwGw);
    public static final int fp_AND_EwIx = fn((Fn.V_II) Logic_arith::AND_EwIx);
    public static final int fp_AND_EwIx_ext = fn((Fn.V_II) Logic_arith::AND_EwIx_ext);
    public static final int fp_AND_GbEb = fn((Fn.V_) Logic_arith::AND_GbEb);
    public static final int fp_AND_GdEd = fn((Fn.V_) Logic_arith::AND_GdEd);
    public static final int fp_AND_GwEw = fn((Fn.V_) Logic_arith::AND_GwEw);
    public static final int fp_NOT1 = fn((Fn.I_II) Logic_arith::NOT1);
    public static final int fp_NOT2 = fn((Fn.I_II) Logic_arith::NOT2);
    public static final int fp_NOT4 = fn((Fn.I_II) Logic_arith::NOT4);
    public static final int fp_NOT_Eb = fn((Fn.V_I) Logic_arith::NOT_Eb);
    public static final int fp_NOT_Ed = fn((Fn.V_I) Logic_arith::NOT_Ed);
    public static final int fp_NOT_Ew = fn((Fn.V_I) Logic_arith::NOT_Ew);
    public static final int fp_OR1 = fn((Fn.I_II) Logic_arith::OR1);
    public static final int fp_OR2 = fn((Fn.I_II) Logic_arith::OR2);
    public static final int fp_OR4 = fn((Fn.I_II) Logic_arith::OR4);
    public static final int fp_OR_ALIb = fn((Fn.V_) Logic_arith::OR_ALIb);
    public static final int fp_OR_AXIw = fn((Fn.V_) Logic_arith::OR_AXIw);
    public static final int fp_OR_EAXId = fn((Fn.V_) Logic_arith::OR_EAXId);
    public static final int fp_OR_EbGb = fn((Fn.V_) Logic_arith::OR_EbGb);
    public static final int fp_OR_EbIb = fn((Fn.V_II) Logic_arith::OR_EbIb);
    public static final int fp_OR_EbIb_ext = fn((Fn.V_II) Logic_arith::OR_EbIb_ext);
    public static final int fp_OR_EdGd = fn((Fn.V_) Logic_arith::OR_EdGd);
    public static final int fp_OR_EdIx = fn((Fn.V_II) Logic_arith::OR_EdIx);
    public static final int fp_OR_EdIx_ext = fn((Fn.V_II) Logic_arith::OR_EdIx_ext);
    public static final int fp_OR_EwGw = fn((Fn.V_) Logic_arith::OR_EwGw);
    public static final int fp_OR_EwIx = fn((Fn.V_II) Logic_arith::OR_EwIx);
    public static final int fp_OR_EwIx_ext = fn((Fn.V_II) Logic_arith::OR_EwIx_ext);
    public static final int fp_OR_GbEb = fn((Fn.V_) Logic_arith::OR_GbEb);
    public static final int fp_OR_GdEd = fn((Fn.V_) Logic_arith::OR_GdEd);
    public static final int fp_OR_GwEw = fn((Fn.V_) Logic_arith::OR_GwEw);
    public static final int fp_XOR1 = fn((Fn.I_II) Logic_arith::XOR1);
    public static final int fp_XOR2 = fn((Fn.I_II) Logic_arith::XOR2);
    public static final int fp_XOR4 = fn((Fn.I_II) Logic_arith::XOR4);
    public static final int fp_XOR_ALIb = fn((Fn.V_) Logic_arith::XOR_ALIb);
    public static final int fp_XOR_AXIw = fn((Fn.V_) Logic_arith::XOR_AXIw);
    public static final int fp_XOR_EAXId = fn((Fn.V_) Logic_arith::XOR_EAXId);
    public static final int fp_XOR_EbGb = fn((Fn.V_) Logic_arith::XOR_EbGb);
    public static final int fp_XOR_EbIb = fn((Fn.V_II) Logic_arith::XOR_EbIb);
    public static final int fp_XOR_EbIb_ext = fn((Fn.V_II) Logic_arith::XOR_EbIb_ext);
    public static final int fp_XOR_EdGd = fn((Fn.V_) Logic_arith::XOR_EdGd);
    public static final int fp_XOR_EdIx = fn((Fn.V_II) Logic_arith::XOR_EdIx);
    public static final int fp_XOR_EdIx_ext = fn((Fn.V_II) Logic_arith::XOR_EdIx_ext);
    public static final int fp_XOR_EwGw = fn((Fn.V_) Logic_arith::XOR_EwGw);
    public static final int fp_XOR_EwIx = fn((Fn.V_II) Logic_arith::XOR_EwIx);
    public static final int fp_XOR_EwIx_ext = fn((Fn.V_II) Logic_arith::XOR_EwIx_ext);
    public static final int fp_XOR_GbEb = fn((Fn.V_) Logic_arith::XOR_GbEb);
    public static final int fp_XOR_GdEd = fn((Fn.V_) Logic_arith::XOR_GdEd);
    public static final int fp_XOR_GwEw = fn((Fn.V_) Logic_arith::XOR_GwEw);

    /**
     * AND
     */
    public static int AND1(int dst, int arg) {
        int src = arg;
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        return dst;
    }

    /**
     * AND
     */
    public static int AND2(int dst, int arg) {
        int src = arg;
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        return dst;
    }

    /**
     * AND
     */
    public static int AND4(int dst, int arg) {
        int src = arg;
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        return dst;
    }

    /**
     * AND
     */
    public static void AND_EbGb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            src = ldu8(ld32(Ia32.reg8_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            {
                dst &= src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
            }
            st8(out, dst & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_AND1, src);
        }
    }

    /**
     * AND
     */
    public static void AND_EwGw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            src = ldu16(ld32(Ia32.reg16_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                dst &= src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
            }
            st16(out, dst & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_AND2, src);
        }
    }

    /**
     * AND
     */
    public static void AND_EdGd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            src = ld32(ld32(Ia32.reg32_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                dst &= src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
                if (dst == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                if ((dst & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
            }
            st32(out, dst);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_AND4, src);
        }
    }

    /**
     * AND
     */
    public static void AND_GbEb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg8_b53 + op * 4);
        }
        dst = ldu8(out);
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        st8(out, dst & 0xff);
    }

    /**
     * AND
     */
    public static void AND_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        dst = ldu16(out);
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        st16(out, dst & 0xffff);
    }

    /**
     * AND
     */
    public static void AND_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        dst = ld32(out);
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        st32(out, dst);
    }

    /**
     * AND
     */
    public static void AND_ALIb() {
        int src = 0;
        int dst = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            src = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, dst & 0xff);
    }

    /**
     * AND
     */
    public static void AND_AXIw() {
        int src = 0;
        int dst = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            src = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, dst & 0xffff);
    }

    /**
     * AND
     */
    public static void AND_EAXId() {
        int src = 0;
        int dst = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            src = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, dst);
    }

    /**
     * AND
     */
    public static void AND_EbIb(int regp, int src) {
        int dst = 0;
        dst = ldu8(regp);
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        st8(regp, dst & 0xff);
    }

    /**
     * AND
     */
    public static void AND_EbIb_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_AND1, src);
    }

    /**
     * AND
     */
    public static void AND_EwIx(int regp, int src) {
        int dst = 0;
        dst = ldu16(regp);
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        st16(regp, dst & 0xffff);
    }

    /**
     * AND
     */
    public static void AND_EwIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_AND2, src);
    }

    /**
     * AND
     */
    public static void AND_EdIx(int regp, int src) {
        int dst = 0;
        dst = ld32(regp);
        {
            dst &= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        st32(regp, dst);
    }

    /**
     * AND
     */
    public static void AND_EdIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_AND4, src);
    }

    /**
     * OR
     */
    public static int OR1(int dst, int arg) {
        int src = arg;
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        return dst;
    }

    /**
     * OR
     */
    public static int OR2(int dst, int arg) {
        int src = arg;
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        return dst;
    }

    /**
     * OR
     */
    public static int OR4(int dst, int arg) {
        int src = arg;
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        return dst;
    }

    /**
     * OR
     */
    public static void OR_EbGb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            src = ldu8(ld32(Ia32.reg8_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            {
                dst |= src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
            }
            st8(out, dst & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_OR1, src);
        }
    }

    /**
     * OR
     */
    public static void OR_EwGw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            src = ldu16(ld32(Ia32.reg16_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                dst |= src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
            }
            st16(out, dst & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_OR2, src);
        }
    }

    /**
     * OR
     */
    public static void OR_EdGd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            src = ld32(ld32(Ia32.reg32_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                dst |= src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
                if (dst == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                if ((dst & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
            }
            st32(out, dst);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_OR4, src);
        }
    }

    /**
     * OR
     */
    public static void OR_GbEb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg8_b53 + op * 4);
        }
        dst = ldu8(out);
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        st8(out, dst & 0xff);
    }

    /**
     * OR
     */
    public static void OR_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        dst = ldu16(out);
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        st16(out, dst & 0xffff);
    }

    /**
     * OR
     */
    public static void OR_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        dst = ld32(out);
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        st32(out, dst);
    }

    /**
     * OR
     */
    public static void OR_ALIb() {
        int src = 0;
        int dst = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            src = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, dst & 0xff);
    }

    /**
     * OR
     */
    public static void OR_AXIw() {
        int src = 0;
        int dst = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            src = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, dst & 0xffff);
    }

    /**
     * OR
     */
    public static void OR_EAXId() {
        int src = 0;
        int dst = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            src = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, dst);
    }

    /**
     * OR
     */
    public static void OR_EbIb(int regp, int src) {
        int dst = 0;
        dst = ldu8(regp);
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        st8(regp, dst & 0xff);
    }

    /**
     * OR
     */
    public static void OR_EbIb_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_OR1, src);
    }

    /**
     * OR
     */
    public static void OR_EwIx(int regp, int src) {
        int dst = 0;
        dst = ldu16(regp);
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        st16(regp, dst & 0xffff);
    }

    /**
     * OR
     */
    public static void OR_EwIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_OR2, src);
    }

    /**
     * OR
     */
    public static void OR_EdIx(int regp, int src) {
        int dst = 0;
        dst = ld32(regp);
        {
            dst |= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        st32(regp, dst);
    }

    /**
     * OR
     */
    public static void OR_EdIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_OR4, src);
    }

    /**
     * XOR
     */
    public static int XOR1(int dst, int arg) {
        int src = arg;
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        return dst;
    }

    /**
     * XOR
     */
    public static int XOR2(int dst, int arg) {
        int src = arg;
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        return dst;
    }

    /**
     * XOR
     */
    public static int XOR4(int dst, int arg) {
        int src = arg;
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        return dst;
    }

    /**
     * XOR
     */
    public static void XOR_EbGb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            src = ldu8(ld32(Ia32.reg8_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            {
                dst ^= src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
            }
            st8(out, dst & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XOR1, src);
        }
    }

    /**
     * XOR
     */
    public static void XOR_EwGw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            src = ldu16(ld32(Ia32.reg16_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                dst ^= src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
            }
            st16(out, dst & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XOR2, src);
        }
    }

    /**
     * XOR
     */
    public static void XOR_EdGd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        int madr = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            src = ld32(ld32(Ia32.reg32_b53 + op * 4));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                dst ^= src;
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
                if (dst == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                if ((dst & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
            }
            st32(out, dst);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XOR4, src);
        }
    }

    /**
     * XOR
     */
    public static void XOR_GbEb() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu8(ld32(Ia32.reg8_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg8_b53 + op * 4);
        }
        dst = ldu8(out);
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        st8(out, dst & 0xff);
    }

    /**
     * XOR
     */
    public static void XOR_GwEw() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ldu16(ld32(Ia32.reg16_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg16_b53 + op * 4);
        }
        dst = ldu16(out);
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        st16(out, dst & 0xffff);
    }

    /**
     * XOR
     */
    public static void XOR_GdEd() {
        int out = 0;
        int op = 0;
        int src = 0;
        int dst = 0;
        {
            {
                op = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            if (Integer.compareUnsigned(op, 0xc0) >= 0) {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                src = ld32(ld32(Ia32.reg32_b20 + op * 4));
            } else {
                int __t = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                __t = Resolve_h.calc_ea_dst(op);
                src = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), __t);
            }
            out = ld32(Ia32.reg32_b53 + op * 4);
        }
        dst = ld32(out);
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        st32(out, dst);
    }

    /**
     * XOR
     */
    public static void XOR_ALIb() {
        int src = 0;
        int dst = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            src = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, dst & 0xff);
    }

    /**
     * XOR
     */
    public static void XOR_AXIw() {
        int src = 0;
        int dst = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            src = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, dst & 0xffff);
    }

    /**
     * XOR
     */
    public static void XOR_EAXId() {
        int src = 0;
        int dst = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
        }
        {
            src = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        dst = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d);
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.d, dst);
    }

    /**
     * XOR
     */
    public static void XOR_EbIb(int regp, int src) {
        int dst = 0;
        dst = ldu8(regp);
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)));
        }
        st8(regp, dst & 0xff);
    }

    /**
     * XOR
     */
    public static void XOR_EbIb_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XOR1, src);
    }

    /**
     * XOR
     */
    public static void XOR_EwIx(int regp, int src) {
        int dst = 0;
        dst = ldu16(regp);
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)));
        }
        st16(regp, dst & 0xffff);
    }

    /**
     * XOR
     */
    public static void XOR_EwIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XOR2, src);
    }

    /**
     * XOR
     */
    public static void XOR_EdIx(int regp, int src) {
        int dst = 0;
        dst = ld32(regp);
        {
            dst ^= src;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        st32(regp, dst);
    }

    /**
     * XOR
     */
    public static void XOR_EdIx_ext(int madr, int src) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_XOR4, src);
    }

    /**
     * NOT
     */
    public static int NOT1(int dst, int arg) {
        {
            dst ^= 0xff;
        }
        return dst;
    }

    /**
     * NOT
     */
    public static int NOT2(int dst, int arg) {
        {
            dst ^= 0xffff;
        }
        return dst;
    }

    /**
     * NOT
     */
    public static int NOT4(int dst, int arg) {
        {
            dst ^= 0xffffffff;
        }
        return dst;
    }

    /**
     * NOT
     */
    public static void NOT_Eb(int op) {
        int out = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            dst = ldu8(out);
            {
                dst ^= 0xff;
            }
            st8(out, dst & 0xff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_NOT1, 0);
        }
    }

    /**
     * NOT
     */
    public static void NOT_Ew(int op) {
        int out = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                dst ^= 0xffff;
            }
            st16(out, dst & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_NOT2, 0);
        }
    }

    /**
     * NOT
     */
    public static void NOT_Ed(int op) {
        int out = 0;
        int dst = 0;
        int madr = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                dst ^= 0xffffffff;
            }
            st32(out, dst);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_NOT4, 0);
        }
    }
}

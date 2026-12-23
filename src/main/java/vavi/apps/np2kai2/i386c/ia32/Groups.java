// ported from np2kai: i386c/ia32/groups.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.i386c.ia32.instructions.sse3.Sse3;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * groups.c
 */
@SuppressWarnings("unused")
public final class Groups {

    private Groups() {}

    public static final int fp_Grp1_EbIb = fn((Fn.V_) Groups::Grp1_EbIb);
    public static final int fp_Grp1_EdIb = fn((Fn.V_) Groups::Grp1_EdIb);
    public static final int fp_Grp1_EdId = fn((Fn.V_) Groups::Grp1_EdId);
    public static final int fp_Grp1_EwIb = fn((Fn.V_) Groups::Grp1_EwIb);
    public static final int fp_Grp1_EwIw = fn((Fn.V_) Groups::Grp1_EwIw);
    public static final int fp_Grp2_Eb = fn((Fn.V_) Groups::Grp2_Eb);
    public static final int fp_Grp2_EbCL = fn((Fn.V_) Groups::Grp2_EbCL);
    public static final int fp_Grp2_EbIb = fn((Fn.V_) Groups::Grp2_EbIb);
    public static final int fp_Grp2_Ed = fn((Fn.V_) Groups::Grp2_Ed);
    public static final int fp_Grp2_EdCL = fn((Fn.V_) Groups::Grp2_EdCL);
    public static final int fp_Grp2_EdIb = fn((Fn.V_) Groups::Grp2_EdIb);
    public static final int fp_Grp2_Ew = fn((Fn.V_) Groups::Grp2_Ew);
    public static final int fp_Grp2_EwCL = fn((Fn.V_) Groups::Grp2_EwCL);
    public static final int fp_Grp2_EwIb = fn((Fn.V_) Groups::Grp2_EwIb);
    public static final int fp_Grp3_Eb = fn((Fn.V_) Groups::Grp3_Eb);
    public static final int fp_Grp3_Ed = fn((Fn.V_) Groups::Grp3_Ed);
    public static final int fp_Grp3_Ew = fn((Fn.V_) Groups::Grp3_Ew);
    public static final int fp_Grp4 = fn((Fn.V_) Groups::Grp4);
    public static final int fp_Grp5_Ed = fn((Fn.V_) Groups::Grp5_Ed);
    public static final int fp_Grp5_Ew = fn((Fn.V_) Groups::Grp5_Ew);
    public static final int fp_Grp6 = fn((Fn.V_) Groups::Grp6);
    public static final int fp_Grp7 = fn((Fn.V_) Groups::Grp7);
    public static final int fp_Grp8_EdIb = fn((Fn.V_) Groups::Grp8_EdIb);
    public static final int fp_Grp8_EwIb = fn((Fn.V_) Groups::Grp8_EwIb);
    public static final int fp_Grp9 = fn((Fn.V_) Groups::Grp9);

    /**
     * group 1
     */
    public static void Grp1_EbIb() {
        int out = 0;
        int madr = 0;
        int op = 0;
        int src = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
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
            Fn.V_II(ld32(Inst_table.insttable_G1EbIb + idx * 4)).call(out, src);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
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
            Fn.V_II(ld32(Inst_table.insttable_G1EbIb_ext + idx * 4)).call(madr, src);
        }
    }

    public static void Grp1_EwIb() {
        int out = 0;
        int madr = 0;
        int src = 0;
        int op = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            {
                src = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) & 0xffff;
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Fn.V_II(ld32(Inst_table.insttable_G1EwIx + idx * 4)).call(out, src);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                src = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)) & 0xffff;
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Fn.V_II(ld32(Inst_table.insttable_G1EwIx_ext + idx * 4)).call(madr, src);
        }
    }

    public static void Grp1_EdIb() {
        int out = 0;
        int madr = 0;
        int src = 0;
        int op = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            {
                src = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Fn.V_II(ld32(Inst_table.insttable_G1EdIx + idx * 4)).call(out, src);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                src = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Fn.V_II(ld32(Inst_table.insttable_G1EdIx_ext + idx * 4)).call(madr, src);
        }
    }

    public static void Grp1_EwIw() {
        int out = 0;
        int madr = 0;
        int src = 0;
        int op = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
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
            Fn.V_II(ld32(Inst_table.insttable_G1EwIx + idx * 4)).call(out, src);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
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
            Fn.V_II(ld32(Inst_table.insttable_G1EwIx_ext + idx * 4)).call(madr, src);
        }
    }

    public static void Grp1_EdId() {
        int out = 0;
        int madr = 0;
        int src = 0;
        int op = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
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
            Fn.V_II(ld32(Inst_table.insttable_G1EdIx + idx * 4)).call(out, src);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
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
            Fn.V_II(ld32(Inst_table.insttable_G1EdIx_ext + idx * 4)).call(madr, src);
        }
    }

    /**
     * group 2
     */
    public static void Grp2_EbIb() {
        int out = 0;
        int madr = 0;
        int op = 0;
        int cl = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            {
                cl = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - (cl & 0x1f));
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EbCL + idx * 4)).call(out, cl);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                cl = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - (cl & 0x1f));
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EbCL_ext + idx * 4)).call(madr, cl);
        }
    }

    public static void Grp2_EwIb() {
        int out = 0;
        int madr = 0;
        int op = 0;
        int cl = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            {
                cl = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - (cl & 0x1f));
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EwCL + idx * 4)).call(out, cl);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                cl = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - (cl & 0x1f));
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EwCL_ext + idx * 4)).call(madr, cl);
        }
    }

    public static void Grp2_EdIb() {
        int out = 0;
        int madr = 0;
        int op = 0;
        int cl = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            {
                cl = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - (cl & 0x1f));
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EdCL + idx * 4)).call(out, cl);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                cl = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - (cl & 0x1f));
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EdCL_ext + idx * 4)).call(madr, cl);
        }
    }

    public static void Grp2_Eb() {
        int op = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            Fn.V_I(ld32(Inst_table.insttable_G2Eb + idx * 4)).call(ld32(Ia32.reg8_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            Fn.V_I(ld32(Inst_table.insttable_G2Eb_ext + idx * 4)).call(Resolve_h.calc_ea_dst(op));
        }
    }

    public static void Grp2_Ew() {
        int op = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            Fn.V_I(ld32(Inst_table.insttable_G2Ew + idx * 4)).call(ld32(Ia32.reg16_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            Fn.V_I(ld32(Inst_table.insttable_G2Ew_ext + idx * 4)).call(Resolve_h.calc_ea_dst(op));
        }
    }

    public static void Grp2_Ed() {
        int op = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
            }
            Fn.V_I(ld32(Inst_table.insttable_G2Ed + idx * 4)).call(ld32(Ia32.reg32_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            Fn.V_I(ld32(Inst_table.insttable_G2Ed_ext + idx * 4)).call(Resolve_h.calc_ea_dst(op));
        }
    }

    public static void Grp2_EbCL() {
        int out = 0;
        int madr = 0;
        int op = 0;
        int cl = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            out = ld32(Ia32.reg8_b20 + op * 4);
            cl = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l);
            cl &= 0x1f;
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - cl);
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EbCL + idx * 4)).call(out, cl);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
            }
            madr = Resolve_h.calc_ea_dst(op);
            cl = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l);
            cl &= 0x1f;
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - cl);
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EbCL_ext + idx * 4)).call(madr, cl);
        }
    }

    public static void Grp2_EwCL() {
        int out = 0;
        int madr = 0;
        int op = 0;
        int cl = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            cl = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l);
            cl &= 0x1f;
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - cl);
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EwCL + idx * 4)).call(out, cl);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
            }
            madr = Resolve_h.calc_ea_dst(op);
            cl = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l);
            cl &= 0x1f;
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - cl);
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EwCL_ext + idx * 4)).call(madr, cl);
        }
    }

    public static void Grp2_EdCL() {
        int out = 0;
        int madr = 0;
        int op = 0;
        int cl = 0;
        int idx = 0;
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
        idx = op >>> 3 & 7;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 5);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            cl = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l);
            cl &= 0x1f;
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - cl);
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EdCL + idx * 4)).call(out, cl);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
            }
            madr = Resolve_h.calc_ea_dst(op);
            cl = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l);
            cl &= 0x1f;
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - cl);
            }
            Fn.V_II(ld32(Inst_table.insttable_G2EdCL_ext + idx * 4)).call(madr, cl);
        }
    }

    /**
     * group 3
     */
    public static void Grp3_Eb() {
        int op = 0;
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
        Fn.V_I(ld32(Inst_table.insttable_G3Eb + (op >>> 3 & 7) * 4)).call(op);
    }

    public static void Grp3_Ew() {
        int op = 0;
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
        Fn.V_I(ld32(Inst_table.insttable_G3Ew + (op >>> 3 & 7) * 4)).call(op);
    }

    public static void Grp3_Ed() {
        int op = 0;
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
        Fn.V_I(ld32(Inst_table.insttable_G3Ed + (op >>> 3 & 7) * 4)).call(op);
    }

    /**
     * group 4
     */
    public static void Grp4() {
        int op = 0;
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
        Fn.V_I(ld32(Inst_table.insttable_G4 + (op >>> 3 & 7) * 4)).call(op);
    }

    /**
     * group 5
     */
    public static void Grp5_Ew() {
        int op = 0;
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
        Fn.V_I(ld32(Inst_table.insttable_G5Ew + (op >>> 3 & 7) * 4)).call(op);
    }

    public static void Grp5_Ed() {
        int op = 0;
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
        Fn.V_I(ld32(Inst_table.insttable_G5Ed + (op >>> 3 & 7) * 4)).call(op);
    }

    /**
     * group 6
     */
    public static void Grp6() {
        int op = 0;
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
        Fn.V_I(ld32(Inst_table.insttable_G6 + (op >>> 3 & 7) * 4)).call(op);
    }

    /**
     * group 7
     */
    public static void Grp7() {
        int op = 0;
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
        if (op == 0xC8) {
            Sse3.SSE3_MONITOR();
            return;
        }
        if (op == 0xC9) {
            Sse3.SSE3_MWAIT();
            return;
        }
        Fn.V_I(ld32(Inst_table.insttable_G7 + (op >>> 3 & 7) * 4)).call(op);
    }

    /**
     * group 8
     */
    public static void Grp8_EwIb() {
        int op = 0;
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
        Fn.V_I(ld32(Inst_table.insttable_G8EwIb + (op >>> 3 & 7) * 4)).call(op);
    }

    public static void Grp8_EdIb() {
        int op = 0;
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
        Fn.V_I(ld32(Inst_table.insttable_G8EdIb + (op >>> 3 & 7) * 4)).call(op);
    }

    /**
     * group 9
     */
    public static void Grp9() {
        int op = 0;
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
        Fn.V_I(ld32(Inst_table.insttable_G9 + (op >>> 3 & 7) * 4)).call(op);
    }
}

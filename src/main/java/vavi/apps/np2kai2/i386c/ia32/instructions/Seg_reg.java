// ported from np2kai: i386c/ia32/instructions/seg_reg.c

package vavi.apps.np2kai2.i386c.ia32.instructions;

import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.i386c.ia32.Segments;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * seg_reg.c
 */
@SuppressWarnings("unused")
public final class Seg_reg {

    private Seg_reg() {}

    public static final int fp_LDS_GdMp = fn((Fn.V_) Seg_reg::LDS_GdMp);
    public static final int fp_LDS_GwMp = fn((Fn.V_) Seg_reg::LDS_GwMp);
    public static final int fp_LES_GdMp = fn((Fn.V_) Seg_reg::LES_GdMp);
    public static final int fp_LES_GwMp = fn((Fn.V_) Seg_reg::LES_GwMp);
    public static final int fp_LFS_GdMp = fn((Fn.V_) Seg_reg::LFS_GdMp);
    public static final int fp_LFS_GwMp = fn((Fn.V_) Seg_reg::LFS_GwMp);
    public static final int fp_LGS_GdMp = fn((Fn.V_) Seg_reg::LGS_GdMp);
    public static final int fp_LGS_GwMp = fn((Fn.V_) Seg_reg::LGS_GwMp);
    public static final int fp_LSS_GdMp = fn((Fn.V_) Seg_reg::LSS_GdMp);
    public static final int fp_LSS_GwMp = fn((Fn.V_) Seg_reg::LSS_GwMp);

    public static void LES_GwMp() {
        int out = 0;
        int op = 0;
        int dst = 0;
        int madr = 0;
        int sreg = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            out = ld32(Ia32.reg16_b53 + op * 4);
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            sreg = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2);
            Segments.load_segreg(Cpu_h.CPU_ES_INDEX, sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg, Exception_h.GP_EXCEPTION);
            st16(out, dst & 0xffff);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LES_GdMp() {
        int out = 0;
        int op = 0;
        int dst = 0;
        int madr = 0;
        int sreg = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            out = ld32(Ia32.reg32_b53 + op * 4);
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            sreg = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4);
            Segments.load_segreg(Cpu_h.CPU_ES_INDEX, sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg, Exception_h.GP_EXCEPTION);
            st32(out, dst);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LSS_GwMp() {
        int out = 0;
        int op = 0;
        int dst = 0;
        int madr = 0;
        int sreg = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            out = ld32(Ia32.reg16_b53 + op * 4);
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            sreg = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2);
            Segments.load_segreg(Cpu_h.CPU_SS_INDEX, sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st16(out, dst & 0xffff);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LSS_GdMp() {
        int out = 0;
        int op = 0;
        int dst = 0;
        int madr = 0;
        int sreg = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            out = ld32(Ia32.reg32_b53 + op * 4);
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            sreg = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4);
            Segments.load_segreg(Cpu_h.CPU_SS_INDEX, sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(out, dst);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LDS_GwMp() {
        int out = 0;
        int op = 0;
        int dst = 0;
        int madr = 0;
        int sreg = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            out = ld32(Ia32.reg16_b53 + op * 4);
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            sreg = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2);
            Segments.load_segreg(Cpu_h.CPU_DS_INDEX, sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 3 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st16(out, dst & 0xffff);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LDS_GdMp() {
        int out = 0;
        int op = 0;
        int dst = 0;
        int madr = 0;
        int sreg = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            out = ld32(Ia32.reg32_b53 + op * 4);
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            sreg = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4);
            Segments.load_segreg(Cpu_h.CPU_DS_INDEX, sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 3 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(out, dst);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LFS_GwMp() {
        int out = 0;
        int op = 0;
        int dst = 0;
        int madr = 0;
        int sreg = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            out = ld32(Ia32.reg16_b53 + op * 4);
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            sreg = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2);
            Segments.load_segreg(Cpu_h.CPU_FS_INDEX, sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 4 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st16(out, dst & 0xffff);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LFS_GdMp() {
        int out = 0;
        int op = 0;
        int dst = 0;
        int madr = 0;
        int sreg = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            out = ld32(Ia32.reg32_b53 + op * 4);
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            sreg = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4);
            Segments.load_segreg(Cpu_h.CPU_FS_INDEX, sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 8, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 4 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(out, dst);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LGS_GwMp() {
        int out = 0;
        int op = 0;
        int dst = 0;
        int madr = 0;
        int sreg = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            out = ld32(Ia32.reg16_b53 + op * 4);
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            sreg = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2);
            Segments.load_segreg(Cpu_h.CPU_GS_INDEX, sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 5 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st16(out, dst & 0xffff);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void LGS_GdMp() {
        int out = 0;
        int op = 0;
        int dst = 0;
        int madr = 0;
        int sreg = 0;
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
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            out = ld32(Ia32.reg32_b53 + op * 4);
            madr = Resolve_h.calc_ea_dst(op);
            dst = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            sreg = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4);
            Segments.load_segreg(Cpu_h.CPU_GS_INDEX, sreg, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 10, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 5 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(out, dst);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }
}

// ported from np2kai: i386c/ia32/instructions/fpu/fpdummy.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu;

import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fpdummy.c
 */
@SuppressWarnings("unused")
public final class Fpdummy {

    private Fpdummy() {}

    public static final int fp_NOFPU_ESC0 = fn((Fn.V_) Fpdummy::NOFPU_ESC0);
    public static final int fp_NOFPU_ESC1 = fn((Fn.V_) Fpdummy::NOFPU_ESC1);
    public static final int fp_NOFPU_ESC2 = fn((Fn.V_) Fpdummy::NOFPU_ESC2);
    public static final int fp_NOFPU_ESC3 = fn((Fn.V_) Fpdummy::NOFPU_ESC3);
    public static final int fp_NOFPU_ESC4 = fn((Fn.V_) Fpdummy::NOFPU_ESC4);
    public static final int fp_NOFPU_ESC5 = fn((Fn.V_) Fpdummy::NOFPU_ESC5);
    public static final int fp_NOFPU_ESC6 = fn((Fn.V_) Fpdummy::NOFPU_ESC6);
    public static final int fp_NOFPU_ESC7 = fn((Fn.V_) Fpdummy::NOFPU_ESC7);
    public static final int fp_NOFPU_FPU_FXSAVERSTOR = fn((Fn.V_) Fpdummy::NOFPU_FPU_FXSAVERSTOR);

    public static void NOFPU_FPU_FINIT() {
    }

    public static void NOFPU_FPU_FXSAVERSTOR() {
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void NOFPU_ESC0() {
        int op = 0;
        int madr = 0;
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
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
    }

    public static void NOFPU_ESC1() {
        int op = 0;
        int madr = 0;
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
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            switch (op & 0x38) {
            case 0x28:
                Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
                break;
            case 0x38:
                Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, 0xffff);
                break;
            default:
                Exception.exception(Exception_h.NM_EXCEPTION, 0);
                break;
            }
        }
    }

    public static void NOFPU_ESC2() {
        int op = 0;
        int madr = 0;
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
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
    }

    public static void NOFPU_ESC3() {
        int op = 0;
        int madr = 0;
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
            if (op != 0xe3) {
                Exception.exception(Exception_h.NM_EXCEPTION, 0);
            }
            // FNINIT
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
    }

    public static void NOFPU_ESC4() {
        int op = 0;
        int madr = 0;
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
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
    }

    public static void NOFPU_ESC5() {
        int op = 0;
        int madr = 0;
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
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            if ((op >>> 3 & 7) != 7) {
                Exception.exception(Exception_h.NM_EXCEPTION, 0);
            }
            // FSTSW
            Cpu_mem.cpu_vmemorywrite_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, 0xffff);
        }
    }

    public static void NOFPU_ESC6() {
        int op = 0;
        int madr = 0;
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
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
    }

    public static void NOFPU_ESC7() {
        int op = 0;
        int madr = 0;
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
            if (op != 0xe0) {
                Exception.exception(Exception_h.NM_EXCEPTION, 0);
            }
            // FSTSW AX
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w, 0xffff);
        } else {
            madr = Resolve_h.calc_ea_dst(op);
            Exception.exception(Exception_h.NM_EXCEPTION, 0);
        }
    }
}

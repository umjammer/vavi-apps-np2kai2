// ported from np2kai: i386c/ia32/instructions/ctrl_trans.c

package vavi.apps.np2kai2.i386c.ia32.instructions;

import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Cpu_mem;
import vavi.apps.np2kai2.i386c.ia32.Ctrlxfer;
import vavi.apps.np2kai2.i386c.ia32.Exception;
import vavi.apps.np2kai2.i386c.ia32.Exception_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Paging_h;
import vavi.apps.np2kai2.i386c.ia32.Resolve_h;
import vavi.apps.np2kai2.i386c.ia32.Segments;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.descriptor_t;
import vavi.apps.np2kai2.struct.descriptor_t_anon;
import vavi.apps.np2kai2.struct.descriptor_t_anon_anon;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * ctrl_trans.c
 */
@SuppressWarnings("unused")
public final class Ctrl_trans {

    private Ctrl_trans() {}

    public static final int fp_BOUND_GdMa = fn((Fn.V_) Ctrl_trans::BOUND_GdMa);
    public static final int fp_BOUND_GwMa = fn((Fn.V_) Ctrl_trans::BOUND_GwMa);
    public static final int fp_CALL16_Ap = fn((Fn.V_) Ctrl_trans::CALL16_Ap);
    public static final int fp_CALL16_Ep = fn((Fn.V_I) Ctrl_trans::CALL16_Ep);
    public static final int fp_CALL32_Ap = fn((Fn.V_) Ctrl_trans::CALL32_Ap);
    public static final int fp_CALL32_Ep = fn((Fn.V_I) Ctrl_trans::CALL32_Ep);
    public static final int fp_CALL_Ad = fn((Fn.V_) Ctrl_trans::CALL_Ad);
    public static final int fp_CALL_Aw = fn((Fn.V_) Ctrl_trans::CALL_Aw);
    public static final int fp_CALL_Ed = fn((Fn.V_I) Ctrl_trans::CALL_Ed);
    public static final int fp_CALL_Ew = fn((Fn.V_I) Ctrl_trans::CALL_Ew);
    public static final int fp_ENTER16_IwIb = fn((Fn.V_) Ctrl_trans::ENTER16_IwIb);
    public static final int fp_ENTER32_IwIb = fn((Fn.V_) Ctrl_trans::ENTER32_IwIb);
    public static final int fp_INT1 = fn((Fn.V_) Ctrl_trans::INT1);
    public static final int fp_INT3 = fn((Fn.V_) Ctrl_trans::INT3);
    public static final int fp_INTO = fn((Fn.V_) Ctrl_trans::INTO);
    public static final int fp_INT_Ib = fn((Fn.V_) Ctrl_trans::INT_Ib);
    public static final int fp_IRET = fn((Fn.V_) Ctrl_trans::IRET);
    public static final int fp_JA_Jb = fn((Fn.V_) Ctrl_trans::JA_Jb);
    public static final int fp_JA_Jd = fn((Fn.V_) Ctrl_trans::JA_Jd);
    public static final int fp_JA_Jw = fn((Fn.V_) Ctrl_trans::JA_Jw);
    public static final int fp_JC_Jb = fn((Fn.V_) Ctrl_trans::JC_Jb);
    public static final int fp_JC_Jd = fn((Fn.V_) Ctrl_trans::JC_Jd);
    public static final int fp_JC_Jw = fn((Fn.V_) Ctrl_trans::JC_Jw);
    public static final int fp_JLE_Jb = fn((Fn.V_) Ctrl_trans::JLE_Jb);
    public static final int fp_JLE_Jd = fn((Fn.V_) Ctrl_trans::JLE_Jd);
    public static final int fp_JLE_Jw = fn((Fn.V_) Ctrl_trans::JLE_Jw);
    public static final int fp_JL_Jb = fn((Fn.V_) Ctrl_trans::JL_Jb);
    public static final int fp_JL_Jd = fn((Fn.V_) Ctrl_trans::JL_Jd);
    public static final int fp_JL_Jw = fn((Fn.V_) Ctrl_trans::JL_Jw);
    public static final int fp_JMP16_Ap = fn((Fn.V_) Ctrl_trans::JMP16_Ap);
    public static final int fp_JMP16_Ep = fn((Fn.V_I) Ctrl_trans::JMP16_Ep);
    public static final int fp_JMP32_Ap = fn((Fn.V_) Ctrl_trans::JMP32_Ap);
    public static final int fp_JMP32_Ep = fn((Fn.V_I) Ctrl_trans::JMP32_Ep);
    public static final int fp_JMP_Ed = fn((Fn.V_I) Ctrl_trans::JMP_Ed);
    public static final int fp_JMP_Ew = fn((Fn.V_I) Ctrl_trans::JMP_Ew);
    public static final int fp_JMP_Jb = fn((Fn.V_) Ctrl_trans::JMP_Jb);
    public static final int fp_JMP_Jd = fn((Fn.V_) Ctrl_trans::JMP_Jd);
    public static final int fp_JMP_Jw = fn((Fn.V_) Ctrl_trans::JMP_Jw);
    public static final int fp_JNA_Jb = fn((Fn.V_) Ctrl_trans::JNA_Jb);
    public static final int fp_JNA_Jd = fn((Fn.V_) Ctrl_trans::JNA_Jd);
    public static final int fp_JNA_Jw = fn((Fn.V_) Ctrl_trans::JNA_Jw);
    public static final int fp_JNC_Jb = fn((Fn.V_) Ctrl_trans::JNC_Jb);
    public static final int fp_JNC_Jd = fn((Fn.V_) Ctrl_trans::JNC_Jd);
    public static final int fp_JNC_Jw = fn((Fn.V_) Ctrl_trans::JNC_Jw);
    public static final int fp_JNLE_Jb = fn((Fn.V_) Ctrl_trans::JNLE_Jb);
    public static final int fp_JNLE_Jd = fn((Fn.V_) Ctrl_trans::JNLE_Jd);
    public static final int fp_JNLE_Jw = fn((Fn.V_) Ctrl_trans::JNLE_Jw);
    public static final int fp_JNL_Jb = fn((Fn.V_) Ctrl_trans::JNL_Jb);
    public static final int fp_JNL_Jd = fn((Fn.V_) Ctrl_trans::JNL_Jd);
    public static final int fp_JNL_Jw = fn((Fn.V_) Ctrl_trans::JNL_Jw);
    public static final int fp_JNO_Jb = fn((Fn.V_) Ctrl_trans::JNO_Jb);
    public static final int fp_JNO_Jd = fn((Fn.V_) Ctrl_trans::JNO_Jd);
    public static final int fp_JNO_Jw = fn((Fn.V_) Ctrl_trans::JNO_Jw);
    public static final int fp_JNP_Jb = fn((Fn.V_) Ctrl_trans::JNP_Jb);
    public static final int fp_JNP_Jd = fn((Fn.V_) Ctrl_trans::JNP_Jd);
    public static final int fp_JNP_Jw = fn((Fn.V_) Ctrl_trans::JNP_Jw);
    public static final int fp_JNS_Jb = fn((Fn.V_) Ctrl_trans::JNS_Jb);
    public static final int fp_JNS_Jd = fn((Fn.V_) Ctrl_trans::JNS_Jd);
    public static final int fp_JNS_Jw = fn((Fn.V_) Ctrl_trans::JNS_Jw);
    public static final int fp_JNZ_Jb = fn((Fn.V_) Ctrl_trans::JNZ_Jb);
    public static final int fp_JNZ_Jd = fn((Fn.V_) Ctrl_trans::JNZ_Jd);
    public static final int fp_JNZ_Jw = fn((Fn.V_) Ctrl_trans::JNZ_Jw);
    public static final int fp_JO_Jb = fn((Fn.V_) Ctrl_trans::JO_Jb);
    public static final int fp_JO_Jd = fn((Fn.V_) Ctrl_trans::JO_Jd);
    public static final int fp_JO_Jw = fn((Fn.V_) Ctrl_trans::JO_Jw);
    public static final int fp_JP_Jb = fn((Fn.V_) Ctrl_trans::JP_Jb);
    public static final int fp_JP_Jd = fn((Fn.V_) Ctrl_trans::JP_Jd);
    public static final int fp_JP_Jw = fn((Fn.V_) Ctrl_trans::JP_Jw);
    public static final int fp_JS_Jb = fn((Fn.V_) Ctrl_trans::JS_Jb);
    public static final int fp_JS_Jd = fn((Fn.V_) Ctrl_trans::JS_Jd);
    public static final int fp_JS_Jw = fn((Fn.V_) Ctrl_trans::JS_Jw);
    public static final int fp_JZ_Jb = fn((Fn.V_) Ctrl_trans::JZ_Jb);
    public static final int fp_JZ_Jd = fn((Fn.V_) Ctrl_trans::JZ_Jd);
    public static final int fp_JZ_Jw = fn((Fn.V_) Ctrl_trans::JZ_Jw);
    public static final int fp_JeCXZ_Jb = fn((Fn.V_) Ctrl_trans::JeCXZ_Jb);
    public static final int fp_LEAVE = fn((Fn.V_) Ctrl_trans::LEAVE);
    public static final int fp_LOOPE_Jb = fn((Fn.V_) Ctrl_trans::LOOPE_Jb);
    public static final int fp_LOOPNE_Jb = fn((Fn.V_) Ctrl_trans::LOOPNE_Jb);
    public static final int fp_LOOP_Jb = fn((Fn.V_) Ctrl_trans::LOOP_Jb);
    public static final int fp_RETfar16 = fn((Fn.V_) Ctrl_trans::RETfar16);
    public static final int fp_RETfar16_Iw = fn((Fn.V_) Ctrl_trans::RETfar16_Iw);
    public static final int fp_RETfar32 = fn((Fn.V_) Ctrl_trans::RETfar32);
    public static final int fp_RETfar32_Iw = fn((Fn.V_) Ctrl_trans::RETfar32_Iw);
    public static final int fp_RETnear16 = fn((Fn.V_) Ctrl_trans::RETnear16);
    public static final int fp_RETnear16_Iw = fn((Fn.V_) Ctrl_trans::RETnear16_Iw);
    public static final int fp_RETnear32 = fn((Fn.V_) Ctrl_trans::RETnear32);
    public static final int fp_RETnear32_Iw = fn((Fn.V_) Ctrl_trans::RETnear32_Iw);

    public static void current_stack_push16(int sp, int value) {
        int mask = 0;
        int new_sp = 0;
        mask = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? 0xffffffff : 0x0000ffff;
        new_sp = ld32(sp) - 2 & mask;
        Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, new_sp, value);
        st32(sp, new_sp);
    }

    public static void current_stack_push32(int sp, int value) {
        int mask = 0;
        int new_sp = 0;
        mask = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? 0xffffffff : 0x0000ffff;
        new_sp = ld32(sp) - 4 & mask;
        Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, new_sp, value);
        st32(sp, new_sp);
    }

    public static void commit_current_stack_pointer(int sp) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, sp);
        } else {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, sp & 0xffff);
        }
    }

    public static int vme_int_redirect_allowed(int vect) {
        int iobase = 0;
        int redir_base = 0;
        int off = 0;
        int map = 0;
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr4) & 1 << 0) == 0) {
            return 1 == 0 ? 1 : 0;
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.type) != 0x0b) {
            return 1 == 0 ? 1 : 0;
        }
        if (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.iolimit) == 0) {
            return 1 == 0 ? 1 : 0;
        }
        if (Integer.compareUnsigned(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ioaddr), ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase)) < 0) {
            return 1 == 0 ? 1 : 0;
        }
        // In a 32-bit TSS used with VME, the 256-bit interrupt-redirection
        // bitmap is the 32 bytes immediately before the I/O permission bitmap.
        // A clear bit means emulate the software interrupt in VM86; a set bit
        // means trap to the VM86 monitor with #GP(0).
        iobase = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ioaddr) - ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.tr + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.segbase);
        if (Integer.compareUnsigned(iobase, 32) < 0) {
            return 1 == 0 ? 1 : 0;
        }
        redir_base = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ioaddr) - 32;
        off = vect >>> 3;
        map = Paging_h.cpu_lmemoryread_b(redir_base + off, 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
        return (map & 1 << (vect & 7)) == 0 ? 1 : 0;
    }

    public static void vme_redirect_int(int vect) {
        int idt_idx = 0;
        int new_ip = 0;
        int new_cs = 0;
        int flags = 0;
        idt_idx = vect * 4;
        if (Integer.compareUnsigned(idt_idx + 3, 0xffff) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        // The redirected interrupt uses the VM86 real-mode IVT at linear 0.
        new_ip = Paging_h.cpu_lmemoryread_w(idt_idx, 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
        new_cs = Paging_h.cpu_lmemoryread_w(idt_idx + 2, 1 << 2 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.user_mode));
        flags = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 0xf7ff | (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0 ? 1 << 11 : 0) | 2;
        flags = flags & ~(1 << 9) | ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 1 << 19) != 0 ? 1 << 9 : 0);
        flags = flags | 3 << 12;
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, flags);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, flags);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & ~(1 << 8 | 1 << 19 | 1 << 18 | 1 << 16));
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.trap, 0);
        Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    /**
     * JMP
     */
    public static void JMP_Jb() {
        {
            int __new_ip = 0;
            int __dest = 0;
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            {
                __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                __new_ip &= 0xffff;
            }
            if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
        }
    }

    public static void JMP_Jw() {
        {
            int __new_ip = 0;
            int __dest = 0;
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            {
                __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
            if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
        }
    }

    public static void JMP_Jd() {
        {
            int __new_ip = 0;
            int __dest = 0;
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            {
                __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
            if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
        }
    }

    public static void JMP_Ew(int op) {
        int madr = 0;
        int new_ip = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            new_ip = ldu16(ld32(Ia32.reg16_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
            }
            madr = Resolve_h.calc_ea_dst(op);
            new_ip = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
    }

    public static void JMP_Ed(int op) {
        int madr = 0;
        int new_ip = 0;
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            new_ip = ld32(ld32(Ia32.reg32_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
            }
            madr = Resolve_h.calc_ea_dst(op);
            new_ip = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
    }

    public static void JMP16_Ap() {
        final int fp = enter(32);
        final int sd = fp + 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
        }
        {
            new_ip = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            new_cs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            // Real mode or VM86 mode
            // check new instrunction pointer with new code segment
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, sreg_p, sd, Exception_h.GP_EXCEPTION);
            if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        } else {
            // Protected mode
            Ctrlxfer.JMPfar_pm(new_cs, new_ip);
        }
        leave(fp + 32);
    }

    public static void JMP32_Ap() {
        final int fp = enter(32);
        final int sd = fp + 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
        }
        {
            new_ip = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            new_cs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            // Real mode or VM86 mode
            // check new instrunction pointer with new code segment
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, sreg_p, sd, Exception_h.GP_EXCEPTION);
            if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        } else {
            // Protected mode
            Ctrlxfer.JMPfar_pm(new_cs, new_ip);
        }
        leave(fp + 32);
    }

    public static void JMP16_Ep(int op) {
        final int fp = enter(32);
        final int sd = fp + 0;
        int madr = 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
        }
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            madr = Resolve_h.calc_ea_dst(op);
            new_ip = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            new_cs = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
                // Real mode or VM86 mode
                // check new instrunction pointer with new code segment
                Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, sreg_p, sd, Exception_h.GP_EXCEPTION);
                if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            } else {
                // Protected mode
                Ctrlxfer.JMPfar_pm(new_cs, new_ip);
            }
            leave(fp + 32);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
        leave(fp + 32);
    }

    public static void JMP32_Ep(int op) {
        final int fp = enter(32);
        final int sd = fp + 0;
        int madr = 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
        }
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            madr = Resolve_h.calc_ea_dst(op);
            new_ip = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            new_cs = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
                // Real mode or VM86 mode
                // check new instrunction pointer with new code segment
                Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, sreg_p, sd, Exception_h.GP_EXCEPTION);
                if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            } else {
                // Protected mode
                Ctrlxfer.JMPfar_pm(new_cs, new_ip);
            }
            leave(fp + 32);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
        leave(fp + 32);
    }

    /**
     * jo
     */
    public static void JO_Jb() {
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JO_Jw() {
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JO_Jd() {
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jno
     */
    public static void JNO_Jb() {
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNO_Jw() {
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNO_Jd() {
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jc
     */
    public static void JC_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JC_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JC_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jnc
     */
    public static void JNC_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNC_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNC_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jz
     */
    public static void JZ_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JZ_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JZ_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jnz
     */
    public static void JNZ_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNZ_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNZ_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jna
     */
    public static void JNA_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 0)) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNA_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 0)) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNA_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 0)) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * ja
     */
    public static void JA_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 0)) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JA_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 0)) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JA_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & (1 << 6 | 1 << 0)) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * js
     */
    public static void JS_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JS_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JS_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jns
     */
    public static void JNS_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNS_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNS_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jp
     */
    public static void JP_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JP_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JP_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) == 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jnp
     */
    public static void JNP_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNP_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNP_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 2) != 0) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jl
     */
    public static void JL_Jb() {
        if (((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) == (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JL_Jw() {
        if (((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) == (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JL_Jd() {
        if (((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) == (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jnl
     */
    public static void JNL_Jb() {
        if (((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) != (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNL_Jw() {
        if (((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) != (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNL_Jd() {
        if (((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) != (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jle
     */
    public static void JLE_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0 && ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) == (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JLE_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0 && ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) == (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JLE_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0 && ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) == (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jnle
     */
    public static void JNLE_Jb() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0 || ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) != (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                    __new_ip &= 0xffff;
                }
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNLE_Jw() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0 || ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) != (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w) + __dest & 0xffff;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    public static void JNLE_Jd() {
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0 || ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 7) == 0 ? 1 : 0) != (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0 ? 1 : 0)) {
            {
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 2);
                }
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
        } else {
            {
                int __new_ip = 0;
                int __dest = 0;
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
                }
                {
                    __dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
                __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
            }
        }
    }

    /**
     * jcxz
     */
    public static void JeCXZ_Jb() {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            if (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) == 0) {
                {
                    int __new_ip = 0;
                    int __dest = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
                    }
                    {
                        __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                        {
                            int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                                __tmp_ip &= 0xffff;
                            }
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                        }
                    }
                    __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                        __new_ip &= 0xffff;
                    }
                    if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
                }
            } else {
                {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 4);
                    }
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
            }
        } else {
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) == 0) {
                {
                    int __new_ip = 0;
                    int __dest = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
                    }
                    {
                        __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                        {
                            int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                                __tmp_ip &= 0xffff;
                            }
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                        }
                    }
                    __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                        __new_ip &= 0xffff;
                    }
                    if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
                }
            } else {
                {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 4);
                    }
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
            }
        }
    }

    /**
     * LOOPcc
     * loopne
     */
    public static void LOOPNE_Jb() {
        int cx = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            cx = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            if (--cx != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
                {
                    int __new_ip = 0;
                    int __dest = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
                    }
                    {
                        __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                        {
                            int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                                __tmp_ip &= 0xffff;
                            }
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                        }
                    }
                    __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                        __new_ip &= 0xffff;
                    }
                    if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
                }
            } else {
                {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 4);
                    }
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
            }
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 1 & 0xffff);
        } else {
            cx = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
            if (--cx != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) == 0) {
                {
                    int __new_ip = 0;
                    int __dest = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
                    }
                    {
                        __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                        {
                            int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                                __tmp_ip &= 0xffff;
                            }
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                        }
                    }
                    __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                        __new_ip &= 0xffff;
                    }
                    if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
                }
            } else {
                {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 4);
                    }
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - 1);
        }
    }

    /**
     * loope
     */
    public static void LOOPE_Jb() {
        int cx = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            cx = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            if (--cx != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
                {
                    int __new_ip = 0;
                    int __dest = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
                    }
                    {
                        __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                        {
                            int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                                __tmp_ip &= 0xffff;
                            }
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                        }
                    }
                    __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                        __new_ip &= 0xffff;
                    }
                    if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
                }
            } else {
                {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 4);
                    }
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
            }
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 1 & 0xffff);
        } else {
            cx = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
            if (--cx != 0 && (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 6) != 0) {
                {
                    int __new_ip = 0;
                    int __dest = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
                    }
                    {
                        __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                        {
                            int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                                __tmp_ip &= 0xffff;
                            }
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                        }
                    }
                    __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                        __new_ip &= 0xffff;
                    }
                    if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
                }
            } else {
                {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 4);
                    }
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - 1);
        }
    }

    /**
     * loop
     */
    public static void LOOP_Jb() {
        int cx = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            cx = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            if (--cx != 0) {
                {
                    int __new_ip = 0;
                    int __dest = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
                    }
                    {
                        __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                        {
                            int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                                __tmp_ip &= 0xffff;
                            }
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                        }
                    }
                    __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                        __new_ip &= 0xffff;
                    }
                    if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
                }
            } else {
                {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 4);
                    }
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
            }
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 1 & 0xffff);
        } else {
            cx = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d);
            if (--cx != 0) {
                {
                    int __new_ip = 0;
                    int __dest = 0;
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 8);
                    }
                    {
                        __dest = (byte) Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                        {
                            int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                                __tmp_ip &= 0xffff;
                            }
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                        }
                    }
                    __new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + __dest;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                        __new_ip &= 0xffff;
                    }
                    if (Integer.compareUnsigned(__new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                        Exception.exception(Exception_h.GP_EXCEPTION, 0);
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __new_ip);
                }
            } else {
                {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 4);
                    }
                    {
                        int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                            __tmp_ip &= 0xffff;
                        }
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                    }
                }
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.d) - 1);
        }
    }

    /**
     * CALL
     */
    public static void CALL_Aw() {
        int new_ip = 0;
        int dest = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            dest = (short) Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + dest & 0xffff;
        if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void CALL_Ad() {
        int new_ip = 0;
        int dest = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            dest = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        new_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + dest;
        if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void CALL_Ew(int op) {
        int madr = 0;
        int new_ip = 0;
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            new_ip = ldu16(ld32(Ia32.reg16_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
            }
            madr = Resolve_h.calc_ea_dst(op);
            new_ip = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void CALL_Ed(int op) {
        int madr = 0;
        int new_ip = 0;
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            new_ip = ld32(ld32(Ia32.reg32_b20 + op * 4));
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
            }
            madr = Resolve_h.calc_ea_dst(op);
            new_ip = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
        }
        if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void CALL16_Ap() {
        final int fp = enter(32);
        final int sd = fp + 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        int sp = 0;
        final int tmp_sp_p = fp + 28;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 13);
        }
        {
            new_ip = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            new_cs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            // Real mode or VM86 mode
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, sreg_p, sd, Exception_h.GP_EXCEPTION);
            if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            sp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) : ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            Cpu_mem.cpu_stack_push_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 4, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
            st32(tmp_sp_p, sp);
            current_stack_push16(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
            current_stack_push16(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w));
            // Commit only after all faultable stack writes succeeded.
            commit_current_stack_pointer(ld32(tmp_sp_p));
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        } else {
            // Protected mode
            Ctrlxfer.CALLfar_pm(new_cs, new_ip);
        }
        leave(fp + 32);
    }

    public static void CALL32_Ap() {
        final int fp = enter(32);
        final int sd = fp + 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        int sp = 0;
        final int tmp_sp_p = fp + 28;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 13);
        }
        {
            new_ip = Cpu_mem.cpu_codefetch_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 4;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            new_cs = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            // Real mode or VM86 mode
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, sreg_p, sd, Exception_h.GP_EXCEPTION);
            if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            sp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) : ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
            Cpu_mem.cpu_stack_push_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 8, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
            st32(tmp_sp_p, sp);
            current_stack_push32(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
            current_stack_push32(tmp_sp_p, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            // Commit only after all faultable stack writes succeeded.
            commit_current_stack_pointer(ld32(tmp_sp_p));
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        } else {
            // Protected mode
            Ctrlxfer.CALLfar_pm(new_cs, new_ip);
        }
        leave(fp + 32);
    }

    public static void CALL16_Ep(int op) {
        final int fp = enter(32);
        final int sd = fp + 0;
        int madr = 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        int sp = 0;
        final int tmp_sp_p = fp + 28;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 16);
        }
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            madr = Resolve_h.calc_ea_dst(op);
            new_ip = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            new_cs = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
                // Real mode or VM86 mode
                Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, sreg_p, sd, Exception_h.GP_EXCEPTION);
                if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                sp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) : ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                Cpu_mem.cpu_stack_push_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 4, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
                st32(tmp_sp_p, sp);
                current_stack_push16(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
                current_stack_push16(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.w + REG32_anon_2.w));
                // Commit only after all faultable stack writes succeeded.
                commit_current_stack_pointer(ld32(tmp_sp_p));
                Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            } else {
                // Protected mode
                Ctrlxfer.CALLfar_pm(new_cs, new_ip);
            }
            leave(fp + 32);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
        leave(fp + 32);
    }

    public static void CALL32_Ep(int op) {
        final int fp = enter(32);
        final int sd = fp + 0;
        int madr = 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        int sp = 0;
        final int tmp_sp_p = fp + 28;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 16);
        }
        if (Integer.compareUnsigned(op, 0xc0) < 0) {
            madr = Resolve_h.calc_ea_dst(op);
            new_ip = Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr);
            new_cs = Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
                // Real mode or VM86 mode
                Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, sreg_p, sd, Exception_h.GP_EXCEPTION);
                if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                    Exception.exception(Exception_h.GP_EXCEPTION, 0);
                }
                sp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0 ? ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) : ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                Cpu_mem.cpu_stack_push_check(Cpu_h.CPU_SS_INDEX, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF, sp, 8, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 2 * descriptor_t.SIZEOF + descriptor_t.d) != 0 ? 1 : 0);
                st32(tmp_sp_p, sp);
                current_stack_push32(tmp_sp_p, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2));
                current_stack_push32(tmp_sp_p, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                // Commit only after all faultable stack writes succeeded.
                commit_current_stack_pointer(ld32(tmp_sp_p));
                Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            } else {
                // Protected mode
                Ctrlxfer.CALLfar_pm(new_cs, new_ip);
            }
            leave(fp + 32);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
        leave(fp + 32);
    }

    /**
     * RET
     */
    public static void RETnear16() {
        int new_ip = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
        if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void RETnear32() {
        int new_ip = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
        if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void RETnear16_Iw() {
        int new_ip = 0;
        int size = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            size = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                }
            } else {
                {
                    new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                }
            }
        }
        if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + size & 0xffff);
        } else {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + size);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void RETnear32_Iw() {
        int new_ip = 0;
        int size = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            size = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                }
            } else {
                {
                    new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                }
            }
        }
        if (Integer.compareUnsigned(new_ip, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
            Exception.exception(Exception_h.GP_EXCEPTION, 0);
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + size & 0xffff);
        } else {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + size);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void RETfar16() {
        final int fp = enter(32);
        final int sd = fp + 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 15);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            // Real mode or VM86 mode
            {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
            }
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    {
                        new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                    }
                } else {
                    {
                        new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                    }
                }
            }
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    {
                        new_cs = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                    }
                } else {
                    {
                        new_cs = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                    }
                }
            }
            // check new instrunction pointer with new code segment
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, sreg_p, sd, Exception_h.GP_EXCEPTION);
            if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
            }
        } else {
            // Protected mode
            Ctrlxfer.RETfar_pm(0);
        }
        leave(fp + 32);
    }

    public static void RETfar32() {
        final int fp = enter(32);
        final int sd = fp + 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 15);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            // Real mode or VM86 mode
            {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
            }
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    {
                        new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                    }
                } else {
                    {
                        new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                    }
                }
            }
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    {
                        new_cs = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                    }
                } else {
                    {
                        new_cs = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                    }
                }
            }
            // check new instrunction pointer with new code segment
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs & 0xffff, sreg_p, sd, Exception_h.GP_EXCEPTION);
            if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs & 0xffff, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
            }
        } else {
            // Protected mode
            Ctrlxfer.RETfar_pm(0);
        }
        leave(fp + 32);
    }

    public static void RETfar16_Iw() {
        final int fp = enter(32);
        final int sd = fp + 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        int size = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 15);
        }
        {
            size = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            // Real mode or VM86 mode
            {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
            }
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    {
                        new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                    }
                } else {
                    {
                        new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                    }
                }
            }
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    {
                        new_cs = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                    }
                } else {
                    {
                        new_cs = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                    }
                }
            }
            // check new instrunction pointer with new code segment
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, sreg_p, sd, Exception_h.GP_EXCEPTION);
            if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + size & 0xffff);
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + size);
            }
            {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
            }
        } else {
            // Protected mode
            Ctrlxfer.RETfar_pm(size);
        }
        leave(fp + 32);
    }

    public static void RETfar32_Iw() {
        final int fp = enter(32);
        final int sd = fp + 0;
        int new_ip = 0;
        int new_cs = 0;
        final int sreg_p = fp + 24;
        int size = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 15);
        }
        {
            size = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            // Real mode or VM86 mode
            {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
            }
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    {
                        new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                    }
                } else {
                    {
                        new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                    }
                }
            }
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    {
                        new_cs = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                    }
                } else {
                    {
                        new_cs = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                    }
                }
            }
            // check new instrunction pointer with new code segment
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs & 0xffff, sreg_p, sd, Exception_h.GP_EXCEPTION);
            if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs & 0xffff, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + size & 0xffff);
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + size);
            }
            {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
            }
        } else {
            // Protected mode
            Ctrlxfer.RETfar_pm(size);
        }
        leave(fp + 32);
    }

    public static void IRET() {
        final int fp = enter(32);
        final int sd = fp + 0;
        int new_ip = 0;
        int new_flags = 0;
        int new_cs = 0;
        int mask = 0;
        final int sreg_p = fp + 24;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 22);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0) {
            // Real mode
            {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
            }
            mask = 1 << 9 | 3 << 12;
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                        }
                    } else {
                        {
                            new_ip = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            new_cs = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                        }
                    } else {
                        {
                            new_cs = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            new_flags = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                        }
                    } else {
                        {
                            new_flags = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                        }
                    }
                }
            } else {
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                        }
                    } else {
                        {
                            new_ip = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            new_cs = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                        }
                    } else {
                        {
                            new_cs = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                        }
                    }
                }
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            new_flags = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                        }
                    } else {
                        {
                            new_flags = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                        }
                    }
                }
                mask |= 1 << 16;
            }
            // check new instrunction pointer with new code segment
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs & 0xffff, sreg_p, sd, Exception_h.GP_EXCEPTION);
            if (Integer.compareUnsigned(new_ip, ld32(sd + descriptor_t.u + descriptor_t_anon.seg + descriptor_t_anon_anon.limit)) > 0) {
                Exception.exception(Exception_h.GP_EXCEPTION, 0);
            }
            Segments.load_segreg(Cpu_h.CPU_CS_INDEX, new_cs & 0xffff, Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 2, Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.sreg + 1 * descriptor_t.SIZEOF, Exception_h.GP_EXCEPTION);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, new_ip);
            Ia32.set_eflags(new_flags, mask);
            {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
            }
        } else {
            // Protected mode
            Ctrlxfer.IRET_pm();
        }
        {
            if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.baseclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock));
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, 0);
            }
        }
        leave(fp + 32);
    }

    /**
     * INT
     */
    public static void INT1() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 33);
        }
        Exception.interrupt(1, Exception_h.INTR_TYPE_SOFTINTR, 0, 0);
    }

    public static void INT3() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 33);
        }
        Exception.interrupt(3, Exception_h.INTR_TYPE_SOFTINTR, 0, 0);
    }

    public static void INTO() {
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag) == 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            return;
        }
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 35);
        }
        Exception.interrupt(4, Exception_h.INTR_TYPE_SOFTINTR, 0, 0);
    }

    public static void INT_Ib() {
        int vect = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 37);
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) == 0 || ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) == 0 || (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.d) & 3 << 12) >> 12 == 3) {
            {
                vect = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Exception.interrupt(vect, Exception_h.INTR_TYPE_SOFTINTR, 0, 0);
            return;
        }
        {
            vect = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        if (vme_int_redirect_allowed(vect) != 0) {
            vme_redirect_int(vect);
            return;
        }
        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_eip + REG32.d));
        Exception.exception(Exception_h.GP_EXCEPTION, 0);
    }

    public static void BOUND_GwMa() {
        int op = 0;
        int madr = 0;
        int reg = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 13);
        }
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
            reg = ldu16(ld32(Ia32.reg16_b53 + op * 4));
            madr = Resolve_h.calc_ea_dst(op);
            if (reg >= Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr) && reg <= Cpu_mem.cpu_vmemoryread_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 2)) {
                return;
            }
            Exception.exception(Exception_h.BR_EXCEPTION, 0);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void BOUND_GdMa() {
        int op = 0;
        int madr = 0;
        int reg = 0;
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 13);
        }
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
            reg = ld32(ld32(Ia32.reg32_b53 + op * 4));
            madr = Resolve_h.calc_ea_dst(op);
            if (Integer.compareUnsigned(reg, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr)) >= 0 && Integer.compareUnsigned(reg, Cpu_mem.cpu_vmemoryread_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr + 4)) <= 0) {
                return;
            }
            Exception.exception(Exception_h.BR_EXCEPTION, 0);
            return;
        }
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    /**
     * STACK
     */
    public static void ENTER16_IwIb() {
        int sp = 0;
        int bp = 0;
        int val = 0;
        int dimsize = 0;
        int new_bp = 0;
        int level = 0;
        {
            dimsize = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            level = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        level = level & 0x1f;
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            } else {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                    Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            }
        }
        if (level == 0) {
            // enter level=0
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
            }
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - dimsize & 0xffff);
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - dimsize);
            }
        } else {
            level = level - 1 & 0xff;
            if (level == 0) {
                // enter level=1
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 15);
                }
                sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, sp & 0xffff);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    } else {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                            Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, sp & 0xffff);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    }
                }
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, sp & 0xffff);
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - dimsize & 0xffff);
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - dimsize);
                }
            } else {
                // enter level=2-31
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - (12 + level * 4));
                }
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    bp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                    new_bp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                    while (first(level, level = level - 1 & 0xff) != 0) {
                        bp -= 2;
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff);
                        val = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, bp);
                        Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), val & 0xffff);
                    }
                    {
                        int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 2 & 0xffff;
                        Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_sp, new_bp);
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                    }
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, new_bp);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - dimsize & 0xffff);
                } else {
                    bp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d);
                    new_bp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                    while (first(level, level = level - 1 & 0xff) != 0) {
                        bp -= 2;
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2);
                        val = Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, bp);
                        Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d), val & 0xffff);
                    }
                    {
                        int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 2;
                        Cpu_mem.cpu_vmemorywrite_w(Cpu_h.CPU_SS_INDEX, __new_esp, new_bp);
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                    }
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, new_bp);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - dimsize);
                }
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void ENTER32_IwIb() {
        int sp = 0;
        int bp = 0;
        int new_bp = 0;
        int val = 0;
        int dimsize = 0;
        int level = 0;
        {
            dimsize = Cpu_mem.cpu_codefetch_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 2;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        {
            level = Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d));
            {
                int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                    __tmp_ip &= 0xffff;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
            }
        }
        level = level & 0x1f;
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                {
                    int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                }
            } else {
                {
                    int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                    Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d));
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                }
            }
        }
        if (level == 0) {
            // enter level=0
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 11);
            }
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - dimsize & 0xffff);
            } else {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - dimsize);
            }
        } else {
            level = level - 1 & 0xff;
            if (level == 0) {
                // enter level=1
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 15);
                }
                sp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
                {
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                        {
                            int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, sp);
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                        }
                    } else {
                        {
                            int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                            Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, sp);
                            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                        }
                    }
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, sp);
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - dimsize);
                } else {
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - dimsize & 0xffff);
                }
            } else {
                // enter level=2-31
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - (12 + level * 4));
                }
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    bp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d);
                    new_bp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
                    while (first(level, level = level - 1 & 0xff) != 0) {
                        bp -= 4;
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4);
                        val = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, bp);
                        Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d), val);
                    }
                    {
                        int __new_esp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - 4;
                        Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_esp, new_bp);
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, __new_esp);
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, new_bp);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) - dimsize);
                } else {
                    bp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                    new_bp = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d);
                    while (first(level, level = level - 1 & 0xff) != 0) {
                        bp -= 4;
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff);
                        val = Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, bp);
                        Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), val);
                    }
                    {
                        int __new_sp = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 4 & 0xffff;
                        Cpu_mem.cpu_vmemorywrite_d(Cpu_h.CPU_SS_INDEX, __new_sp, new_bp);
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, __new_sp);
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, new_bp);
                    st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - dimsize & 0xffff);
                }
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }

    public static void LEAVE() {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 4);
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.prev_esp + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d));
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
        } else {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d));
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.op_32) == 0) {
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) == 0) {
                    {
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2 & 0xffff);
                    }
                } else {
                    {
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, Cpu_mem.cpu_vmemoryread_w(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 2);
                    }
                }
            }
        } else {
            {
                if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ss_32) != 0) {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d)));
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d, ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.d) + 4);
                    }
                } else {
                    {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.d, Cpu_mem.cpu_vmemoryread_d(Cpu_h.CPU_SS_INDEX, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w)));
                        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4 & 0xffff);
                    }
                }
            }
        }
        {
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.backout_sp, 0);
        }
    }
}

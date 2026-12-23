// ported from np2kai: i386c/ia32/instructions/shift_rotate.c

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
import vavi.apps.np2kai2.struct.SHxD_arg;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * shift_rotate.c
 */
@SuppressWarnings("unused")
public final class Shift_rotate {

    private Shift_rotate() {}

    public static final int fp_RCL1 = fn((Fn.I_II) Shift_rotate::RCL1);
    public static final int fp_RCL2 = fn((Fn.I_II) Shift_rotate::RCL2);
    public static final int fp_RCL4 = fn((Fn.I_II) Shift_rotate::RCL4);
    public static final int fp_RCLCL1 = fn((Fn.I_II) Shift_rotate::RCLCL1);
    public static final int fp_RCLCL2 = fn((Fn.I_II) Shift_rotate::RCLCL2);
    public static final int fp_RCLCL4 = fn((Fn.I_II) Shift_rotate::RCLCL4);
    public static final int fp_RCL_Eb = fn((Fn.V_I) Shift_rotate::RCL_Eb);
    public static final int fp_RCL_EbCL = fn((Fn.V_II) Shift_rotate::RCL_EbCL);
    public static final int fp_RCL_EbCL_ext = fn((Fn.V_II) Shift_rotate::RCL_EbCL_ext);
    public static final int fp_RCL_Eb_ext = fn((Fn.V_I) Shift_rotate::RCL_Eb_ext);
    public static final int fp_RCL_Ed = fn((Fn.V_I) Shift_rotate::RCL_Ed);
    public static final int fp_RCL_EdCL = fn((Fn.V_II) Shift_rotate::RCL_EdCL);
    public static final int fp_RCL_EdCL_ext = fn((Fn.V_II) Shift_rotate::RCL_EdCL_ext);
    public static final int fp_RCL_Ed_ext = fn((Fn.V_I) Shift_rotate::RCL_Ed_ext);
    public static final int fp_RCL_Ew = fn((Fn.V_I) Shift_rotate::RCL_Ew);
    public static final int fp_RCL_EwCL = fn((Fn.V_II) Shift_rotate::RCL_EwCL);
    public static final int fp_RCL_EwCL_ext = fn((Fn.V_II) Shift_rotate::RCL_EwCL_ext);
    public static final int fp_RCL_Ew_ext = fn((Fn.V_I) Shift_rotate::RCL_Ew_ext);
    public static final int fp_RCR1 = fn((Fn.I_II) Shift_rotate::RCR1);
    public static final int fp_RCR2 = fn((Fn.I_II) Shift_rotate::RCR2);
    public static final int fp_RCR4 = fn((Fn.I_II) Shift_rotate::RCR4);
    public static final int fp_RCRCL1 = fn((Fn.I_II) Shift_rotate::RCRCL1);
    public static final int fp_RCRCL2 = fn((Fn.I_II) Shift_rotate::RCRCL2);
    public static final int fp_RCRCL4 = fn((Fn.I_II) Shift_rotate::RCRCL4);
    public static final int fp_RCR_Eb = fn((Fn.V_I) Shift_rotate::RCR_Eb);
    public static final int fp_RCR_EbCL = fn((Fn.V_II) Shift_rotate::RCR_EbCL);
    public static final int fp_RCR_EbCL_ext = fn((Fn.V_II) Shift_rotate::RCR_EbCL_ext);
    public static final int fp_RCR_Eb_ext = fn((Fn.V_I) Shift_rotate::RCR_Eb_ext);
    public static final int fp_RCR_Ed = fn((Fn.V_I) Shift_rotate::RCR_Ed);
    public static final int fp_RCR_EdCL = fn((Fn.V_II) Shift_rotate::RCR_EdCL);
    public static final int fp_RCR_EdCL_ext = fn((Fn.V_II) Shift_rotate::RCR_EdCL_ext);
    public static final int fp_RCR_Ed_ext = fn((Fn.V_I) Shift_rotate::RCR_Ed_ext);
    public static final int fp_RCR_Ew = fn((Fn.V_I) Shift_rotate::RCR_Ew);
    public static final int fp_RCR_EwCL = fn((Fn.V_II) Shift_rotate::RCR_EwCL);
    public static final int fp_RCR_EwCL_ext = fn((Fn.V_II) Shift_rotate::RCR_EwCL_ext);
    public static final int fp_RCR_Ew_ext = fn((Fn.V_I) Shift_rotate::RCR_Ew_ext);
    public static final int fp_ROL1 = fn((Fn.I_II) Shift_rotate::ROL1);
    public static final int fp_ROL2 = fn((Fn.I_II) Shift_rotate::ROL2);
    public static final int fp_ROL4 = fn((Fn.I_II) Shift_rotate::ROL4);
    public static final int fp_ROLCL1 = fn((Fn.I_II) Shift_rotate::ROLCL1);
    public static final int fp_ROLCL2 = fn((Fn.I_II) Shift_rotate::ROLCL2);
    public static final int fp_ROLCL4 = fn((Fn.I_II) Shift_rotate::ROLCL4);
    public static final int fp_ROL_Eb = fn((Fn.V_I) Shift_rotate::ROL_Eb);
    public static final int fp_ROL_EbCL = fn((Fn.V_II) Shift_rotate::ROL_EbCL);
    public static final int fp_ROL_EbCL_ext = fn((Fn.V_II) Shift_rotate::ROL_EbCL_ext);
    public static final int fp_ROL_Eb_ext = fn((Fn.V_I) Shift_rotate::ROL_Eb_ext);
    public static final int fp_ROL_Ed = fn((Fn.V_I) Shift_rotate::ROL_Ed);
    public static final int fp_ROL_EdCL = fn((Fn.V_II) Shift_rotate::ROL_EdCL);
    public static final int fp_ROL_EdCL_ext = fn((Fn.V_II) Shift_rotate::ROL_EdCL_ext);
    public static final int fp_ROL_Ed_ext = fn((Fn.V_I) Shift_rotate::ROL_Ed_ext);
    public static final int fp_ROL_Ew = fn((Fn.V_I) Shift_rotate::ROL_Ew);
    public static final int fp_ROL_EwCL = fn((Fn.V_II) Shift_rotate::ROL_EwCL);
    public static final int fp_ROL_EwCL_ext = fn((Fn.V_II) Shift_rotate::ROL_EwCL_ext);
    public static final int fp_ROL_Ew_ext = fn((Fn.V_I) Shift_rotate::ROL_Ew_ext);
    public static final int fp_ROR1 = fn((Fn.I_II) Shift_rotate::ROR1);
    public static final int fp_ROR2 = fn((Fn.I_II) Shift_rotate::ROR2);
    public static final int fp_ROR4 = fn((Fn.I_II) Shift_rotate::ROR4);
    public static final int fp_RORCL1 = fn((Fn.I_II) Shift_rotate::RORCL1);
    public static final int fp_RORCL2 = fn((Fn.I_II) Shift_rotate::RORCL2);
    public static final int fp_RORCL4 = fn((Fn.I_II) Shift_rotate::RORCL4);
    public static final int fp_ROR_Eb = fn((Fn.V_I) Shift_rotate::ROR_Eb);
    public static final int fp_ROR_EbCL = fn((Fn.V_II) Shift_rotate::ROR_EbCL);
    public static final int fp_ROR_EbCL_ext = fn((Fn.V_II) Shift_rotate::ROR_EbCL_ext);
    public static final int fp_ROR_Eb_ext = fn((Fn.V_I) Shift_rotate::ROR_Eb_ext);
    public static final int fp_ROR_Ed = fn((Fn.V_I) Shift_rotate::ROR_Ed);
    public static final int fp_ROR_EdCL = fn((Fn.V_II) Shift_rotate::ROR_EdCL);
    public static final int fp_ROR_EdCL_ext = fn((Fn.V_II) Shift_rotate::ROR_EdCL_ext);
    public static final int fp_ROR_Ed_ext = fn((Fn.V_I) Shift_rotate::ROR_Ed_ext);
    public static final int fp_ROR_Ew = fn((Fn.V_I) Shift_rotate::ROR_Ew);
    public static final int fp_ROR_EwCL = fn((Fn.V_II) Shift_rotate::ROR_EwCL);
    public static final int fp_ROR_EwCL_ext = fn((Fn.V_II) Shift_rotate::ROR_EwCL_ext);
    public static final int fp_ROR_Ew_ext = fn((Fn.V_I) Shift_rotate::ROR_Ew_ext);
    public static final int fp_SAR1 = fn((Fn.I_II) Shift_rotate::SAR1);
    public static final int fp_SAR2 = fn((Fn.I_II) Shift_rotate::SAR2);
    public static final int fp_SAR4 = fn((Fn.I_II) Shift_rotate::SAR4);
    public static final int fp_SARCL1 = fn((Fn.I_II) Shift_rotate::SARCL1);
    public static final int fp_SARCL2 = fn((Fn.I_II) Shift_rotate::SARCL2);
    public static final int fp_SARCL4 = fn((Fn.I_II) Shift_rotate::SARCL4);
    public static final int fp_SAR_Eb = fn((Fn.V_I) Shift_rotate::SAR_Eb);
    public static final int fp_SAR_EbCL = fn((Fn.V_II) Shift_rotate::SAR_EbCL);
    public static final int fp_SAR_EbCL_ext = fn((Fn.V_II) Shift_rotate::SAR_EbCL_ext);
    public static final int fp_SAR_Eb_ext = fn((Fn.V_I) Shift_rotate::SAR_Eb_ext);
    public static final int fp_SAR_Ed = fn((Fn.V_I) Shift_rotate::SAR_Ed);
    public static final int fp_SAR_EdCL = fn((Fn.V_II) Shift_rotate::SAR_EdCL);
    public static final int fp_SAR_EdCL_ext = fn((Fn.V_II) Shift_rotate::SAR_EdCL_ext);
    public static final int fp_SAR_Ed_ext = fn((Fn.V_I) Shift_rotate::SAR_Ed_ext);
    public static final int fp_SAR_Ew = fn((Fn.V_I) Shift_rotate::SAR_Ew);
    public static final int fp_SAR_EwCL = fn((Fn.V_II) Shift_rotate::SAR_EwCL);
    public static final int fp_SAR_EwCL_ext = fn((Fn.V_II) Shift_rotate::SAR_EwCL_ext);
    public static final int fp_SAR_Ew_ext = fn((Fn.V_I) Shift_rotate::SAR_Ew_ext);
    public static final int fp_SHL1 = fn((Fn.I_II) Shift_rotate::SHL1);
    public static final int fp_SHL2 = fn((Fn.I_II) Shift_rotate::SHL2);
    public static final int fp_SHL4 = fn((Fn.I_II) Shift_rotate::SHL4);
    public static final int fp_SHLCL1 = fn((Fn.I_II) Shift_rotate::SHLCL1);
    public static final int fp_SHLCL2 = fn((Fn.I_II) Shift_rotate::SHLCL2);
    public static final int fp_SHLCL4 = fn((Fn.I_II) Shift_rotate::SHLCL4);
    public static final int fp_SHLD2 = fn((Fn.I_II) Shift_rotate::SHLD2);
    public static final int fp_SHLD4 = fn((Fn.I_II) Shift_rotate::SHLD4);
    public static final int fp_SHLD_EdGdCL = fn((Fn.V_) Shift_rotate::SHLD_EdGdCL);
    public static final int fp_SHLD_EdGdIb = fn((Fn.V_) Shift_rotate::SHLD_EdGdIb);
    public static final int fp_SHLD_EwGwCL = fn((Fn.V_) Shift_rotate::SHLD_EwGwCL);
    public static final int fp_SHLD_EwGwIb = fn((Fn.V_) Shift_rotate::SHLD_EwGwIb);
    public static final int fp_SHL_Eb = fn((Fn.V_I) Shift_rotate::SHL_Eb);
    public static final int fp_SHL_EbCL = fn((Fn.V_II) Shift_rotate::SHL_EbCL);
    public static final int fp_SHL_EbCL_ext = fn((Fn.V_II) Shift_rotate::SHL_EbCL_ext);
    public static final int fp_SHL_Eb_ext = fn((Fn.V_I) Shift_rotate::SHL_Eb_ext);
    public static final int fp_SHL_Ed = fn((Fn.V_I) Shift_rotate::SHL_Ed);
    public static final int fp_SHL_EdCL = fn((Fn.V_II) Shift_rotate::SHL_EdCL);
    public static final int fp_SHL_EdCL_ext = fn((Fn.V_II) Shift_rotate::SHL_EdCL_ext);
    public static final int fp_SHL_Ed_ext = fn((Fn.V_I) Shift_rotate::SHL_Ed_ext);
    public static final int fp_SHL_Ew = fn((Fn.V_I) Shift_rotate::SHL_Ew);
    public static final int fp_SHL_EwCL = fn((Fn.V_II) Shift_rotate::SHL_EwCL);
    public static final int fp_SHL_EwCL_ext = fn((Fn.V_II) Shift_rotate::SHL_EwCL_ext);
    public static final int fp_SHL_Ew_ext = fn((Fn.V_I) Shift_rotate::SHL_Ew_ext);
    public static final int fp_SHR1 = fn((Fn.I_II) Shift_rotate::SHR1);
    public static final int fp_SHR2 = fn((Fn.I_II) Shift_rotate::SHR2);
    public static final int fp_SHR4 = fn((Fn.I_II) Shift_rotate::SHR4);
    public static final int fp_SHRCL1 = fn((Fn.I_II) Shift_rotate::SHRCL1);
    public static final int fp_SHRCL2 = fn((Fn.I_II) Shift_rotate::SHRCL2);
    public static final int fp_SHRCL4 = fn((Fn.I_II) Shift_rotate::SHRCL4);
    public static final int fp_SHRD2 = fn((Fn.I_II) Shift_rotate::SHRD2);
    public static final int fp_SHRD4 = fn((Fn.I_II) Shift_rotate::SHRD4);
    public static final int fp_SHRD_EdGdCL = fn((Fn.V_) Shift_rotate::SHRD_EdGdCL);
    public static final int fp_SHRD_EdGdIb = fn((Fn.V_) Shift_rotate::SHRD_EdGdIb);
    public static final int fp_SHRD_EwGwCL = fn((Fn.V_) Shift_rotate::SHRD_EwGwCL);
    public static final int fp_SHRD_EwGwIb = fn((Fn.V_) Shift_rotate::SHRD_EwGwIb);
    public static final int fp_SHR_Eb = fn((Fn.V_I) Shift_rotate::SHR_Eb);
    public static final int fp_SHR_EbCL = fn((Fn.V_II) Shift_rotate::SHR_EbCL);
    public static final int fp_SHR_EbCL_ext = fn((Fn.V_II) Shift_rotate::SHR_EbCL_ext);
    public static final int fp_SHR_Eb_ext = fn((Fn.V_I) Shift_rotate::SHR_Eb_ext);
    public static final int fp_SHR_Ed = fn((Fn.V_I) Shift_rotate::SHR_Ed);
    public static final int fp_SHR_EdCL = fn((Fn.V_II) Shift_rotate::SHR_EdCL);
    public static final int fp_SHR_EdCL_ext = fn((Fn.V_II) Shift_rotate::SHR_EdCL_ext);
    public static final int fp_SHR_Ed_ext = fn((Fn.V_I) Shift_rotate::SHR_Ed_ext);
    public static final int fp_SHR_Ew = fn((Fn.V_I) Shift_rotate::SHR_Ew);
    public static final int fp_SHR_EwCL = fn((Fn.V_II) Shift_rotate::SHR_EwCL);
    public static final int fp_SHR_EwCL_ext = fn((Fn.V_II) Shift_rotate::SHR_EwCL_ext);
    public static final int fp_SHR_Ew_ext = fn((Fn.V_I) Shift_rotate::SHR_Ew_ext);

    /**
     * shift
     */
    public static int SAR1(int src, int arg) {
        int dst = 0;
        {
            dst = (byte) src >> 1 & 0xff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) | 1 << 4 | src & 1);
        }
        return dst;
    }

    /**
     * shift
     */
    public static int SAR2(int src, int arg) {
        int dst = 0;
        {
            dst = (short) src >> 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4 | src & 1);
        }
        return dst;
    }

    /**
     * shift
     */
    public static int SAR4(int src, int arg) {
        int dst = 0;
        {
            dst = src >> 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, 1 << 4 | src & 1);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            } else if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
        }
        return dst;
    }

    /**
     * shift
     */
    public static int SARCL1(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src = (byte) src >> cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src = (byte) src >> 1 & 0xff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.iflags + (src & 0xff)) | 1 << 4));
            }
            dst = src;
        }
        return dst;
    }

    /**
     * shift
     */
    public static int SARCL2(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src = (short) src >> cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src = (short) src >> 1 & 0xffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (src & 0xffff)));
            }
            dst = src;
        }
        return dst;
    }

    /**
     * shift
     */
    public static int SARCL4(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src = src >> cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src = src >> 1;
                if (src == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                } else if ((src & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (src & 0xff)) & 1 << 2);
            }
            dst = src;
        }
        return dst;
    }

    /**
     * shift
     */
    public static void SAR_Eb(int out) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            dst = (byte) src >> 1 & 0xff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) | 1 << 4 | src & 1);
        }
        st8(out, dst & 0xff);
    }

    /**
     * shift
     */
    public static void SAR_Eb_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SAR1, 0);
    }

    /**
     * shift
     */
    public static void SAR_Ew(int out) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            dst = (short) src >> 1 & 0xffff;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4 | src & 1);
        }
        st16(out, dst & 0xffff);
    }

    /**
     * shift
     */
    public static void SAR_Ew_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SAR2, 0);
    }

    /**
     * shift
     */
    public static void SAR_Ed(int out) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            dst = src >> 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, 1 << 4 | src & 1);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            } else if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
        }
        st32(out, dst);
    }

    /**
     * shift
     */
    public static void SAR_Ed_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SAR4, 0);
    }

    /**
     * shift
     */
    public static void SAR_EbCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src = (byte) src >> cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src = (byte) src >> 1 & 0xff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.iflags + (src & 0xff)) | 1 << 4));
            }
            dst = src;
        }
        st8(out, dst & 0xff);
    }

    /**
     * shift
     */
    public static void SAR_EbCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SARCL1, cl);
    }

    /**
     * shift
     */
    public static void SAR_EwCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src = (short) src >> cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src = (short) src >> 1 & 0xffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (src & 0xffff)));
            }
            dst = src;
        }
        st16(out, dst & 0xffff);
    }

    /**
     * shift
     */
    public static void SAR_EwCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SARCL2, cl);
    }

    /**
     * shift
     */
    public static void SAR_EdCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src = src >> cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src = src >> 1;
                if (src == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                } else if ((src & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (src & 0xff)) & 1 << 2);
            }
            dst = src;
        }
        st32(out, dst);
    }

    /**
     * shift
     */
    public static void SAR_EdCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SARCL4, cl);
    }

    public static int SHR1(int src, int arg) {
        int dst = 0;
        {
            dst = src >>> 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) | 1 << 4 | src & 1);
        }
        return dst;
    }

    public static int SHR2(int src, int arg) {
        int dst = 0;
        {
            dst = src >>> 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4 | src & 1);
        }
        return dst;
    }

    public static int SHR4(int src, int arg) {
        int dst = 0;
        {
            dst = src >>> 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, 1 << 4 | src & 1);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
        }
        return dst;
    }

    public static int SHRCL1(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src >>>= cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x80);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src >>>= 1;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.iflags + (src & 0xff)) | 1 << 4));
            }
            dst = src;
        }
        return dst;
    }

    public static int SHRCL2(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src >>>= cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x8000);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src >>>= 1;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (src & 0xffff)));
            }
            dst = src;
        }
        return dst;
    }

    public static int SHRCL4(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src >>>= cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x80000000);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src >>>= 1;
                if (src == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (src & 0xff)) & 1 << 2);
            }
            dst = src;
        }
        return dst;
    }

    public static void SHR_Eb(int out) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            dst = src >>> 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0xff)) | 1 << 4 | src & 1);
        }
        st8(out, dst & 0xff);
    }

    public static void SHR_Eb_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHR1, 0);
    }

    public static void SHR_Ew(int out) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            dst = src >>> 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4 | src & 1);
        }
        st16(out, dst & 0xffff);
    }

    public static void SHR_Ew_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHR2, 0);
    }

    public static void SHR_Ed(int out) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            dst = src >>> 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, 1 << 4 | src & 1);
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            }
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
        }
        st32(out, dst);
    }

    public static void SHR_Ed_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHR4, 0);
    }

    public static void SHR_EbCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src >>>= cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x80);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src >>>= 1;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.iflags + (src & 0xff)) | 1 << 4));
            }
            dst = src;
        }
        st8(out, dst & 0xff);
    }

    public static void SHR_EbCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHRCL1, cl);
    }

    public static void SHR_EwCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src >>>= cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x8000);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src >>>= 1;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.szpflag_w + (src & 0xffff)));
            }
            dst = src;
        }
        st16(out, dst & 0xffff);
    }

    public static void SHR_EwCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHRCL2, cl);
    }

    public static void SHR_EdCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src >>>= cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src & 0x80000000);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src & 1);
                src >>>= 1;
                if (src == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (src & 0xff)) & 1 << 2);
            }
            dst = src;
        }
        st32(out, dst);
    }

    public static void SHR_EdCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHRCL4, cl);
    }

    public static int SHL1(int src, int arg) {
        int dst = 0;
        {
            dst = src << 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0x1ff)) | 1 << 4);
        }
        return dst;
    }

    public static int SHL2(int src, int arg) {
        int dst = 0;
        {
            dst = src << 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4 | dst >>> 16) & 0xff);
        }
        return dst;
    }

    public static int SHL4(int src, int arg) {
        int dst = 0;
        {
            dst = src << 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, 1 << 4 | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if ((src & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            } else if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        return dst;
    }

    public static int SHLCL1(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x40 & 0x80);
                }
                src <<= cl;
                src &= 0x1ff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (src & 0x1ff)) | 1 << 4);
            }
            dst = src;
        }
        return dst;
    }

    public static int SHLCL2(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x4000 & 0x8000);
                }
                src <<= cl;
                src &= 0x1ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (src & 0xffff)) | 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src >>> 16 & 0xff);
            }
            dst = src;
        }
        return dst;
    }

    public static int SHLCL4(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src <<= cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x40000000 & 0x80000000);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, 1 << 4);
                if ((src & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                src <<= 1;
                if (src == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                } else if ((src & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (src & 0xff)) & 1 << 2);
            }
            dst = src;
        }
        return dst;
    }

    public static void SHL_Eb(int out) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            dst = src << 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (dst & 0x1ff)) | 1 << 4);
        }
        st8(out, dst & 0xff);
    }

    public static void SHL_Eb_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHL1, 0);
    }

    public static void SHL_Ew(int out) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            dst = src << 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x8000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4 | dst >>> 16) & 0xff);
        }
        st16(out, dst & 0xffff);
    }

    public static void SHL_Ew_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHL2, 0);
    }

    public static void SHL_Ed(int out) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            dst = src << 1;
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80000000);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, 1 << 4 | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            if ((src & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
            }
            if (dst == 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
            } else if ((dst & 0x80000000) != 0) {
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
            }
        }
        st32(out, dst);
    }

    public static void SHL_Ed_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHL4, 0);
    }

    public static void SHL_EbCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x40 & 0x80);
                }
                src <<= cl;
                src &= 0x1ff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.iflags + (src & 0x1ff)) | 1 << 4);
            }
            dst = src;
        }
        st8(out, dst & 0xff);
    }

    public static void SHL_EbCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHLCL1, cl);
    }

    public static void SHL_EwCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x4000 & 0x8000);
                }
                src <<= cl;
                src &= 0x1ffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Cpucore.szpflag_w + (src & 0xffff)) | 1 << 4);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src >>> 16 & 0xff);
            }
            dst = src;
        }
        st16(out, dst & 0xffff);
    }

    public static void SHL_EwCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHLCL2, cl);
    }

    public static void SHL_EdCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl--;
                if (cl != 0) {
                    src <<= cl;
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x40000000 & 0x80000000);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, 1 << 4);
                if ((src & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 0);
                }
                src <<= 1;
                if (src == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                } else if ((src & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (src & 0xff)) & 1 << 2);
            }
            dst = src;
        }
        st32(out, dst);
    }

    public static void SHL_EdCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHLCL4, cl);
    }

    public static int SHRD2(int dst, int arg) {
        int p = arg;
        int src = ld32(p + SHxD_arg.src);
        int cl = ld32(p + SHxD_arg.cl);
        {
            cl &= 0x1f;
            if (cl != 0 && Integer.compareUnsigned(cl, 16) < 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst >>> 15 ^ src) & 1);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> cl - 1 & 1);
                dst |= src << 16;
                dst >>>= cl;
                dst &= 0xffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4));
            } else if (Integer.compareUnsigned(cl, 15) > 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 17) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src >>> 15 ^ src) & 1);
                }
                if (cl == 16) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> 15 & 1);
                } else {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src >>> cl - 17 & 1);
                }
                dst = dst << 16 | src;
                dst >>>= cl - 16;
                dst &= 0xffff;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4));
            }
        }
        return dst;
    }

    public static int SHRD4(int dst, int arg) {
        int p = arg;
        int src = ld32(p + SHxD_arg.src);
        int cl = ld32(p + SHxD_arg.cl);
        {
            cl &= 0x1f;
            if (cl != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst >>> 31 ^ src) & 1);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> cl - 1 & 1);
                dst >>>= cl;
                dst |= src << 32 - cl;
                if (dst == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                } else if ((dst & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            }
        }
        return dst;
    }

    public static void SHRD_EwGwIb() {
        final int fp = enter(16);
        final int arg = fp + 0;
        int out = 0;
        int op = 0;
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
            st32(arg + SHxD_arg.src, ldu16(ld32(Ia32.reg16_b53 + op * 4)));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            {
                st32(arg + SHxD_arg.cl, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                st32(arg + SHxD_arg.cl, ld32(arg + SHxD_arg.cl) & 0x1f);
                if (ld32(arg + SHxD_arg.cl) != 0 && Integer.compareUnsigned(ld32(arg + SHxD_arg.cl), 16) < 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 1) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst >>> 15 ^ ld32(arg + SHxD_arg.src)) & 1);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> ld32(arg + SHxD_arg.cl) - 1 & 1);
                    dst |= ld32(arg + SHxD_arg.src) << 16;
                    dst >>>= ld32(arg + SHxD_arg.cl);
                    dst &= 0xffff;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4));
                } else if (Integer.compareUnsigned(ld32(arg + SHxD_arg.cl), 15) > 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 17) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (ld32(arg + SHxD_arg.src) >>> 15 ^ ld32(arg + SHxD_arg.src)) & 1);
                    }
                    if (ld32(arg + SHxD_arg.cl) == 16) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> 15 & 1);
                    } else {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ld32(arg + SHxD_arg.src) >>> ld32(arg + SHxD_arg.cl) - 17 & 1);
                    }
                    dst = dst << 16 | ld32(arg + SHxD_arg.src);
                    dst >>>= ld32(arg + SHxD_arg.cl) - 16;
                    dst &= 0xffff;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4));
                }
            }
            st16(out, dst & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                st32(arg + SHxD_arg.cl, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHRD2, arg);
        }
        leave(fp + 16);
    }

    public static void SHRD_EdGdIb() {
        final int fp = enter(16);
        final int arg = fp + 0;
        int out = 0;
        int op = 0;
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
            st32(arg + SHxD_arg.src, ld32(ld32(Ia32.reg32_b53 + op * 4)));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            {
                st32(arg + SHxD_arg.cl, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                st32(arg + SHxD_arg.cl, ld32(arg + SHxD_arg.cl) & 0x1f);
                if (ld32(arg + SHxD_arg.cl) != 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 1) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst >>> 31 ^ ld32(arg + SHxD_arg.src)) & 1);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> ld32(arg + SHxD_arg.cl) - 1 & 1);
                    dst >>>= ld32(arg + SHxD_arg.cl);
                    dst |= ld32(arg + SHxD_arg.src) << 32 - ld32(arg + SHxD_arg.cl);
                    if (dst == 0) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                    } else if ((dst & 0x80000000) != 0) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
                }
            }
            st32(out, dst);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                st32(arg + SHxD_arg.cl, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHRD4, arg);
        }
        leave(fp + 16);
    }

    public static void SHRD_EwGwCL() {
        final int fp = enter(16);
        final int arg = fp + 0;
        int out = 0;
        int op = 0;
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
            st32(arg + SHxD_arg.src, ldu16(ld32(Ia32.reg16_b53 + op * 4)));
        }
        st32(arg + SHxD_arg.cl, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l));
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                st32(arg + SHxD_arg.cl, ld32(arg + SHxD_arg.cl) & 0x1f);
                if (ld32(arg + SHxD_arg.cl) != 0 && Integer.compareUnsigned(ld32(arg + SHxD_arg.cl), 16) < 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 1) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst >>> 15 ^ ld32(arg + SHxD_arg.src)) & 1);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> ld32(arg + SHxD_arg.cl) - 1 & 1);
                    dst |= ld32(arg + SHxD_arg.src) << 16;
                    dst >>>= ld32(arg + SHxD_arg.cl);
                    dst &= 0xffff;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4));
                } else if (Integer.compareUnsigned(ld32(arg + SHxD_arg.cl), 15) > 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 17) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (ld32(arg + SHxD_arg.src) >>> 15 ^ ld32(arg + SHxD_arg.src)) & 1);
                    }
                    if (ld32(arg + SHxD_arg.cl) == 16) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> 15 & 1);
                    } else {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ld32(arg + SHxD_arg.src) >>> ld32(arg + SHxD_arg.cl) - 17 & 1);
                    }
                    dst = dst << 16 | ld32(arg + SHxD_arg.src);
                    dst >>>= ld32(arg + SHxD_arg.cl) - 16;
                    dst &= 0xffff;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + (dst & 0xffff)) | 1 << 4));
                }
            }
            st16(out, dst & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHRD2, arg);
        }
        leave(fp + 16);
    }

    public static void SHRD_EdGdCL() {
        final int fp = enter(16);
        final int arg = fp + 0;
        int out = 0;
        int op = 0;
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
            st32(arg + SHxD_arg.src, ld32(ld32(Ia32.reg32_b53 + op * 4)));
        }
        st32(arg + SHxD_arg.cl, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l));
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                st32(arg + SHxD_arg.cl, ld32(arg + SHxD_arg.cl) & 0x1f);
                if (ld32(arg + SHxD_arg.cl) != 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 1) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst >>> 31 ^ ld32(arg + SHxD_arg.src)) & 1);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> ld32(arg + SHxD_arg.cl) - 1 & 1);
                    dst >>>= ld32(arg + SHxD_arg.cl);
                    dst |= ld32(arg + SHxD_arg.src) << 32 - ld32(arg + SHxD_arg.cl);
                    if (dst == 0) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                    } else if ((dst & 0x80000000) != 0) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
                }
            }
            st32(out, dst);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHRD4, arg);
        }
        leave(fp + 16);
    }

    public static int SHLD2(int dst, int arg) {
        int p = arg;
        int src = ld32(p + SHxD_arg.src);
        int cl = ld32(p + SHxD_arg.cl);
        {
            cl &= 0x1f;
            if (cl != 0 && Integer.compareUnsigned(cl, 16) < 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ dst << 1) & 0x8000);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> 16 - cl & 1);
                dst = dst << 16 | src;
                dst <<= cl;
                dst >>>= 16;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + dst) | 1 << 4));
            } else if (Integer.compareUnsigned(cl, 15) > 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 17) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ src << 1) & 0x8000);
                }
                if (cl == 16) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst & 1);
                } else {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, src >>> 32 - cl & 1);
                }
                dst |= src << 16;
                dst <<= cl - 16;
                dst >>>= 16;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + dst) | 1 << 4));
            }
        }
        return dst;
    }

    public static int SHLD4(int dst, int arg) {
        int p = arg;
        int src = ld32(p + SHxD_arg.src);
        int cl = ld32(p + SHxD_arg.cl);
        {
            cl &= 0x1f;
            if (cl != 0) {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ dst << 1) & 0x80000000);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> 32 - cl & 1);
                dst <<= cl;
                dst |= src >>> 32 - cl;
                if (dst == 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                } else if ((dst & 0x80000000) != 0) {
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
            }
        }
        return dst;
    }

    public static void SHLD_EwGwIb() {
        final int fp = enter(16);
        final int arg = fp + 0;
        int out = 0;
        int op = 0;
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
            st32(arg + SHxD_arg.src, ldu16(ld32(Ia32.reg16_b53 + op * 4)));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            {
                st32(arg + SHxD_arg.cl, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                st32(arg + SHxD_arg.cl, ld32(arg + SHxD_arg.cl) & 0x1f);
                if (ld32(arg + SHxD_arg.cl) != 0 && Integer.compareUnsigned(ld32(arg + SHxD_arg.cl), 16) < 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 1) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ dst << 1) & 0x8000);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> 16 - ld32(arg + SHxD_arg.cl) & 1);
                    dst = dst << 16 | ld32(arg + SHxD_arg.src);
                    dst <<= ld32(arg + SHxD_arg.cl);
                    dst >>>= 16;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + dst) | 1 << 4));
                } else if (Integer.compareUnsigned(ld32(arg + SHxD_arg.cl), 15) > 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 17) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (ld32(arg + SHxD_arg.src) ^ ld32(arg + SHxD_arg.src) << 1) & 0x8000);
                    }
                    if (ld32(arg + SHxD_arg.cl) == 16) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst & 1);
                    } else {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ld32(arg + SHxD_arg.src) >>> 32 - ld32(arg + SHxD_arg.cl) & 1);
                    }
                    dst |= ld32(arg + SHxD_arg.src) << 16;
                    dst <<= ld32(arg + SHxD_arg.cl) - 16;
                    dst >>>= 16;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + dst) | 1 << 4));
                }
            }
            st16(out, dst & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                st32(arg + SHxD_arg.cl, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHLD2, arg);
        }
        leave(fp + 16);
    }

    public static void SHLD_EdGdIb() {
        final int fp = enter(16);
        final int arg = fp + 0;
        int out = 0;
        int op = 0;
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
            st32(arg + SHxD_arg.src, ld32(ld32(Ia32.reg32_b53 + op * 4)));
        }
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            {
                st32(arg + SHxD_arg.cl, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                st32(arg + SHxD_arg.cl, ld32(arg + SHxD_arg.cl) & 0x1f);
                if (ld32(arg + SHxD_arg.cl) != 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 1) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ dst << 1) & 0x80000000);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> 32 - ld32(arg + SHxD_arg.cl) & 1);
                    dst <<= ld32(arg + SHxD_arg.cl);
                    dst |= ld32(arg + SHxD_arg.src) >>> 32 - ld32(arg + SHxD_arg.cl);
                    if (dst == 0) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                    } else if ((dst & 0x80000000) != 0) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
                }
            }
            st32(out, dst);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            {
                st32(arg + SHxD_arg.cl, Cpu_mem.cpu_codefetch(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d)));
                {
                    int __tmp_ip = ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d) + 1;
                    if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst_default + CPU_INST.op_32) == 0) {
                        __tmp_ip &= 0xffff;
                    }
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eip + REG32.d, __tmp_ip);
                }
            }
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHLD4, arg);
        }
        leave(fp + 16);
    }

    public static void SHLD_EwGwCL() {
        final int fp = enter(16);
        final int arg = fp + 0;
        int out = 0;
        int op = 0;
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
            st32(arg + SHxD_arg.src, ldu16(ld32(Ia32.reg16_b53 + op * 4)));
        }
        st32(arg + SHxD_arg.cl, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l));
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            out = ld32(Ia32.reg16_b20 + op * 4);
            dst = ldu16(out);
            {
                st32(arg + SHxD_arg.cl, ld32(arg + SHxD_arg.cl) & 0x1f);
                if (ld32(arg + SHxD_arg.cl) != 0 && Integer.compareUnsigned(ld32(arg + SHxD_arg.cl), 16) < 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 1) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ dst << 1) & 0x8000);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> 16 - ld32(arg + SHxD_arg.cl) & 1);
                    dst = dst << 16 | ld32(arg + SHxD_arg.src);
                    dst <<= ld32(arg + SHxD_arg.cl);
                    dst >>>= 16;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + dst) | 1 << 4));
                } else if (Integer.compareUnsigned(ld32(arg + SHxD_arg.cl), 15) > 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 17) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (ld32(arg + SHxD_arg.src) ^ ld32(arg + SHxD_arg.src) << 1) & 0x8000);
                    }
                    if (ld32(arg + SHxD_arg.cl) == 16) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst & 1);
                    } else {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ld32(arg + SHxD_arg.src) >>> 32 - ld32(arg + SHxD_arg.cl) & 1);
                    }
                    dst |= ld32(arg + SHxD_arg.src) << 16;
                    dst <<= ld32(arg + SHxD_arg.cl) - 16;
                    dst >>>= 16;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | (ldu8(Cpucore.szpflag_w + dst) | 1 << 4));
                }
            }
            st16(out, dst & 0xffff);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHLD2, arg);
        }
        leave(fp + 16);
    }

    public static void SHLD_EdGdCL() {
        final int fp = enter(16);
        final int arg = fp + 0;
        int out = 0;
        int op = 0;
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
            st32(arg + SHxD_arg.src, ld32(ld32(Ia32.reg32_b53 + op * 4)));
        }
        st32(arg + SHxD_arg.cl, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.b + REG32_anon.l));
        if (Integer.compareUnsigned(op, 0xc0) >= 0) {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 3);
            }
            out = ld32(Ia32.reg32_b20 + op * 4);
            dst = ld32(out);
            {
                st32(arg + SHxD_arg.cl, ld32(arg + SHxD_arg.cl) & 0x1f);
                if (ld32(arg + SHxD_arg.cl) != 0) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                    if (ld32(arg + SHxD_arg.cl) == 1) {
                        st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (dst ^ dst << 1) & 0x80000000);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, dst >>> 32 - ld32(arg + SHxD_arg.cl) & 1);
                    dst <<= ld32(arg + SHxD_arg.cl);
                    dst |= ld32(arg + SHxD_arg.src) >>> 32 - ld32(arg + SHxD_arg.cl);
                    if (dst == 0) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 6);
                    } else if ((dst & 0x80000000) != 0) {
                        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | 1 << 7);
                    }
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | ldu8(Cpucore.iflags + (dst & 0xff)) & 1 << 2);
                }
            }
            st32(out, dst);
        } else {
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - 7);
            }
            madr = Resolve_h.calc_ea_dst(op);
            Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_SHLD4, arg);
        }
        leave(fp + 16);
    }

    /**
     * rotate
     */
    public static int ROR1(int src, int arg) {
        int dst = 0;
        {
            int tmp = src & 1;
            dst = (tmp << 7) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
        }
        return dst;
    }

    /**
     * rotate
     */
    public static int ROR2(int src, int arg) {
        int dst = 0;
        {
            int tmp = src & 1;
            dst = (tmp << 15) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x8000);
        }
        return dst;
    }

    /**
     * rotate
     */
    public static int ROR4(int src, int arg) {
        int dst = 0;
        {
            int tmp = src & 1;
            dst = (tmp << 31) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80000000);
        }
        return dst;
    }

    /**
     * rotate
     */
    public static int RORCL1(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl = cl - 1 & 7;
                if (cl != 0) {
                    src = src >>> cl | src << 8 - cl;
                    src &= 0xff;
                }
                {
                    int tmp = src & 1;
                    dst = (tmp << 7) + (src >>> 1);
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
                }
            } else {
                dst = src;
            }
        }
        return dst;
    }

    /**
     * rotate
     */
    public static int RORCL2(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = 0;
                cl--;
                if (cl != 0) {
                    cl &= 0x0f;
                    src = src >>> cl | src << 16 - cl;
                    src &= 0xffff;
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src >>> 15 ^ src & 1);
                }
                tmp = src & 1;
                src = (tmp << 15) + (src >>> 1);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        return dst;
    }

    /**
     * rotate
     */
    public static int RORCL4(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = 0;
                cl--;
                if (cl != 0) {
                    src = src >>> cl | src << 32 - cl;
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src >>> 31 ^ src & 1);
                }
                tmp = src & 1;
                src = (tmp << 31) + (src >>> 1);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        return dst;
    }

    /**
     * rotate
     */
    public static void ROR_Eb(int out) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            int tmp = src & 1;
            dst = (tmp << 7) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
        }
        st8(out, dst & 0xff);
    }

    /**
     * rotate
     */
    public static void ROR_Eb_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ROR1, 0);
    }

    /**
     * rotate
     */
    public static void ROR_Ew(int out) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            int tmp = src & 1;
            dst = (tmp << 15) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x8000);
        }
        st16(out, dst & 0xffff);
    }

    /**
     * rotate
     */
    public static void ROR_Ew_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ROR2, 0);
    }

    /**
     * rotate
     */
    public static void ROR_Ed(int out) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            int tmp = src & 1;
            dst = (tmp << 31) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80000000);
        }
        st32(out, dst);
    }

    /**
     * rotate
     */
    public static void ROR_Ed_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ROR4, 0);
    }

    /**
     * rotate
     */
    public static void ROR_EbCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl = cl - 1 & 7;
                if (cl != 0) {
                    src = src >>> cl | src << 8 - cl;
                    src &= 0xff;
                }
                {
                    int tmp = src & 1;
                    dst = (tmp << 7) + (src >>> 1);
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
                }
            } else {
                dst = src;
            }
        }
        st8(out, dst & 0xff);
    }

    /**
     * rotate
     */
    public static void ROR_EbCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RORCL1, cl);
    }

    /**
     * rotate
     */
    public static void ROR_EwCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = 0;
                cl--;
                if (cl != 0) {
                    cl &= 0x0f;
                    src = src >>> cl | src << 16 - cl;
                    src &= 0xffff;
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src >>> 15 ^ src & 1);
                }
                tmp = src & 1;
                src = (tmp << 15) + (src >>> 1);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        st16(out, dst & 0xffff);
    }

    /**
     * rotate
     */
    public static void ROR_EwCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RORCL2, cl);
    }

    /**
     * rotate
     */
    public static void ROR_EdCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = 0;
                cl--;
                if (cl != 0) {
                    src = src >>> cl | src << 32 - cl;
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src >>> 31 ^ src & 1);
                }
                tmp = src & 1;
                src = (tmp << 31) + (src >>> 1);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        st32(out, dst);
    }

    /**
     * rotate
     */
    public static void ROR_EdCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RORCL4, cl);
    }

    public static int ROL1(int src, int arg) {
        int dst = 0;
        {
            int tmp = src >>> 7;
            dst = (src << 1) + tmp;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
        }
        return dst;
    }

    public static int ROL2(int src, int arg) {
        int dst = 0;
        {
            int tmp = src >>> 15;
            dst = (src << 1) + tmp;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x8000);
        }
        return dst;
    }

    public static int ROL4(int src, int arg) {
        int dst = 0;
        {
            int tmp = src >>> 31;
            dst = (src << 1) + tmp;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80000000);
        }
        return dst;
    }

    public static int ROLCL1(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl = cl - 1 & 7;
                if (cl != 0) {
                    src = src << cl | src >>> 8 - cl;
                    src &= 0xff;
                }
                {
                    int tmp = src >>> 7;
                    dst = (src << 1) + tmp;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
                }
            } else {
                dst = src;
            }
        }
        return dst;
    }

    public static int ROLCL2(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = 0;
                cl--;
                if (cl != 0) {
                    cl &= 0x0f;
                    src = src << cl | src >>> 16 - cl;
                    src &= 0xffff;
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x4000 & 0x8000);
                }
                tmp = src >>> 15;
                src = (src << 1) + tmp;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        return dst;
    }

    public static int ROLCL4(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = 0;
                cl--;
                if (cl != 0) {
                    src = src << cl | src >>> 32 - cl;
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x40000000 & 0x80000000);
                }
                tmp = src >>> 31;
                src = (src << 1) + tmp;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        return dst;
    }

    public static void ROL_Eb(int out) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            int tmp = src >>> 7;
            dst = (src << 1) + tmp;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
        }
        st8(out, dst & 0xff);
    }

    public static void ROL_Eb_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ROL1, 0);
    }

    public static void ROL_Ew(int out) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            int tmp = src >>> 15;
            dst = (src << 1) + tmp;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x8000);
        }
        st16(out, dst & 0xffff);
    }

    public static void ROL_Ew_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ROL2, 0);
    }

    public static void ROL_Ed(int out) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            int tmp = src >>> 31;
            dst = (src << 1) + tmp;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80000000);
        }
        st32(out, dst);
    }

    public static void ROL_Ed_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ROL4, 0);
    }

    public static void ROL_EbCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                cl = cl - 1 & 7;
                if (cl != 0) {
                    src = src << cl | src >>> 8 - cl;
                    src &= 0xff;
                }
                {
                    int tmp = src >>> 7;
                    dst = (src << 1) + tmp;
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                    st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
                }
            } else {
                dst = src;
            }
        }
        st8(out, dst & 0xff);
    }

    public static void ROL_EbCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ROLCL1, cl);
    }

    public static void ROL_EwCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = 0;
                cl--;
                if (cl != 0) {
                    cl &= 0x0f;
                    src = src << cl | src >>> 16 - cl;
                    src &= 0xffff;
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x4000 & 0x8000);
                }
                tmp = src >>> 15;
                src = (src << 1) + tmp;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        st16(out, dst & 0xffff);
    }

    public static void ROL_EwCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ROLCL2, cl);
    }

    public static void ROL_EdCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = 0;
                cl--;
                if (cl != 0) {
                    src = src << cl | src >>> 32 - cl;
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                } else {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x40000000 & 0x80000000);
                }
                tmp = src >>> 31;
                src = (src << 1) + tmp;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        st32(out, dst);
    }

    public static void ROL_EdCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_ROLCL4, cl);
    }

    public static int RCR1(int src, int arg) {
        int dst = 0;
        {
            dst = ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) << 7) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src & 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
        }
        return dst;
    }

    public static int RCR2(int src, int arg) {
        int dst = 0;
        {
            dst = ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) << 15) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src & 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x8000);
        }
        return dst;
    }

    public static int RCR4(int src, int arg) {
        int dst = 0;
        {
            dst = ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) << 31) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src & 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80000000);
        }
        return dst;
    }

    public static int RCRCL1(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                while (cl-- != 0) {
                    src |= tmp << 8;
                    tmp = src & 1;
                    src >>>= 1;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ src >>> 1) & 0x40);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        return dst;
    }

    public static int RCRCL2(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src >>> 15 ^ tmp);
                }
                while (cl-- != 0) {
                    src |= tmp << 16;
                    tmp = src & 1;
                    src >>>= 1;
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        return dst;
    }

    public static int RCRCL4(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src >>> 31 ^ tmp);
                }
                while (cl-- != 0) {
                    int tmp2 = src & 1;
                    src = tmp << 31 | src >>> 1;
                    tmp = tmp2;
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        return dst;
    }

    public static void RCR_Eb(int out) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            dst = ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) << 7) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src & 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
        }
        st8(out, dst & 0xff);
    }

    public static void RCR_Eb_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCR1, 0);
    }

    public static void RCR_Ew(int out) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            dst = ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) << 15) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src & 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x8000);
        }
        st16(out, dst & 0xffff);
    }

    public static void RCR_Ew_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCR2, 0);
    }

    public static void RCR_Ed(int out) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            dst = ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0) << 31) + (src >>> 1);
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src & 1);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80000000);
        }
        st32(out, dst);
    }

    public static void RCR_Ed_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCR4, 0);
    }

    public static void RCR_EbCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                while (cl-- != 0) {
                    src |= tmp << 8;
                    tmp = src & 1;
                    src >>>= 1;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ src >>> 1) & 0x40);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        st8(out, dst & 0xff);
    }

    public static void RCR_EbCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCRCL1, cl);
    }

    public static void RCR_EwCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src >>> 15 ^ tmp);
                }
                while (cl-- != 0) {
                    src |= tmp << 16;
                    tmp = src & 1;
                    src >>>= 1;
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        st16(out, dst & 0xffff);
    }

    public static void RCR_EwCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCRCL2, cl);
    }

    public static void RCR_EdCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src >>> 31 ^ tmp);
                }
                while (cl-- != 0) {
                    int tmp2 = src & 1;
                    src = tmp << 31 | src >>> 1;
                    tmp = tmp2;
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        st32(out, dst);
    }

    public static void RCR_EdCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCRCL4, cl);
    }

    public static int RCL1(int src, int arg) {
        int dst = 0;
        {
            dst = src << 1 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src >>> 7) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
        }
        return dst;
    }

    public static int RCL2(int src, int arg) {
        int dst = 0;
        {
            dst = src << 1 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src >>> 15) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x8000);
        }
        return dst;
    }

    public static int RCL4(int src, int arg) {
        int dst = 0;
        {
            dst = src << 1 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src >>> 31);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80000000);
        }
        return dst;
    }

    public static int RCLCL1(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                while (cl-- != 0) {
                    src = (src << 1 | tmp) & 0x1ff;
                    tmp = src >>> 8;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ src >>> 1) & 0x80);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        return dst;
    }

    public static int RCLCL2(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x4000 & 0x8000);
                }
                while (cl-- != 0) {
                    src = (src << 1 | tmp) & 0x1ffff;
                    tmp = src >>> 16;
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        return dst;
    }

    public static int RCLCL4(int src, int arg) {
        int cl = arg;
        int dst = 0;
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x40000000 & 0x80000000);
                }
                while (cl-- != 0) {
                    int tmp2 = src & 0x80000000;
                    src = src << 1 | tmp & 1;
                    tmp = tmp2 >>> 31;
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        return dst;
    }

    public static void RCL_Eb(int out) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            dst = src << 1 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src >>> 7) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80);
        }
        st8(out, dst & 0xff);
    }

    public static void RCL_Eb_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCL1, 0);
    }

    public static void RCL_Ew(int out) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            dst = src << 1 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src >>> 15) & 0xff);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x8000);
        }
        st16(out, dst & 0xffff);
    }

    public static void RCL_Ew_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCL2, 0);
    }

    public static void RCL_Ed(int out) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            dst = src << 1 | ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | src >>> 31);
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ dst) & 0x80000000);
        }
        st32(out, dst);
    }

    public static void RCL_Ed_ext(int madr) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCL4, 0);
    }

    public static void RCL_EbCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu8(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                while (cl-- != 0) {
                    src = (src << 1 | tmp) & 0x1ff;
                    tmp = src >>> 8;
                }
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, (src ^ src >>> 1) & 0x80);
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        st8(out, dst & 0xff);
    }

    public static void RCL_EbCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_b(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCLCL1, cl);
    }

    public static void RCL_EwCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ldu16(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x4000 & 0x8000);
                }
                while (cl-- != 0) {
                    src = (src << 1 | tmp) & 0x1ffff;
                    tmp = src >>> 16;
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        st16(out, dst & 0xffff);
    }

    public static void RCL_EwCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_w(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCLCL2, cl);
    }

    public static void RCL_EdCL(int out, int cl) {
        int src = 0;
        int dst = 0;
        src = ld32(out);
        {
            cl &= 0x1f;
            if (cl != 0) {
                int tmp = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & 1 << 0;
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) & ~(1 << 0));
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, 0);
                if (cl == 1) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.ovflag, src + 0x40000000 & 0x80000000);
                }
                while (cl-- != 0) {
                    int tmp2 = src & 0x80000000;
                    src = src << 1 | tmp & 1;
                    tmp = tmp2 >>> 31;
                }
                st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l, (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.b + REG32_anon.l) | tmp) & 0xff);
            }
            dst = src;
        }
        st32(out, dst);
    }

    public static void RCL_EdCL_ext(int madr, int cl) {
        Cpu_mem.cpu_vmemory_RMW_d(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.seg_base), madr, fp_RCLCL4, cl);
    }
}

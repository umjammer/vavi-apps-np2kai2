// ported from np2kai: bios/bios1f.c

package vavi.apps.np2kai2.bios;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Paging;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._PCIDEV;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bios1f.c
 */
@SuppressWarnings("unused")
public final class Bios1f {

    private Bios1f() {}

    public static int bios0x1f_90() {
        final int fp = enter(256);
        final int work = fp + 0;
        int srclimit = 0;
        int srcaddr = 0;
        int dstlimit = 0;
        int dstaddr = 0;
        int srcbase = 0;
        int dstbase = 0;
        int leng = 0;
        int l = 0;
        L2: {
            L1: {
                Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 0x10, work, 0x10);
                srclimit = ldu8(work) + (ldu8(work + 1) << 8) + 1;
                srcaddr = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 6 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                if (Integer.compareUnsigned(srclimit, srcaddr) <= 0) {
                    break L2;
                }
                dstlimit = ldu8(work + 8) + (ldu8(work + 9) << 8) + 1;
                dstaddr = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
                if (Integer.compareUnsigned(dstlimit, dstaddr) <= 0) {
                    break L2;
                }
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask, 1 == 1 ? 0xffffffff : 0x000fffff);
                    Paging.tlb_flush_all();
                }
                srcbase = ldu8(work + 2) + (ldu8(work + 3) << 8) + (ldu8(work + 4) << 16);
                dstbase = ldu8(work + 10) + (ldu8(work + 11) << 8) + (ldu8(work + 12) << 16);
                leng = (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) - 1 & 0xffff) + 1;
                // TRACEOUT(("move %.8x %.8x %.4x", srcbase + srcaddr, dstbase + dstaddr, leng));
                do {
                    l = Integer.compareUnsigned(leng, 256) < 0 ? leng : 256;
                    l = Integer.compareUnsigned(l, srclimit - srcaddr) < 0 ? l : srclimit - srcaddr;
                    l = Integer.compareUnsigned(l, dstlimit - dstaddr) < 0 ? l : dstlimit - dstaddr;
                    if (l == 0) {
                        {
                            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask, 1 == 0 ? 0xffffffff : 0x000fffff);
                            Paging.tlb_flush_all();
                        }
                        break L1;
                    }
                    Cpumem.meml_reads(srcbase + srcaddr, work, l);
                    Cpumem.meml_writes(dstbase + dstaddr, work, l);
                    srcaddr = srcaddr + l & 0xffff;
                    dstaddr = dstaddr + l & 0xffff;
                    leng -= l;
                } while (leng != 0);
                {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask, 1 == 0 ? 0xffffffff : 0x000fffff);
                    Paging.tlb_flush_all();
                }
                leave(fp + 256);
                return 0;
            }
        }
        return leave(fp + 256, 1 << 0);
    }

    public static int bios0x1f_CC() {
        // int 1Ah AH=B1と同じ？
        if (ldu8(Iocore.pcidev + _PCIDEV.enable) != 0) {
            Bios1a.bios0x1a_pci_part(0);
        }
        return 1 << 0;
    }

    public static void bios0x1f() {
        int cflag = 0;
        int flag = 0;
        if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x80) == 0) {
            return;
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) == 0xCC) {
            cflag = bios0x1f_CC();
        } else if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) & 0x10) == 0) {
            cflag = 0;
        } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) == 0x90) {
            cflag = bios0x1f_90();
        } else {
            return;
        }
        flag = Cpumem.memr_read8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4) & ~(1 << 0);
        flag = flag | cflag;
        Cpumem.memr_write8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 4 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4, flag);
    }
}

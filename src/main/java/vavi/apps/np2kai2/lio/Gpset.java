// ported from np2kai: lio/gpset.c

package vavi.apps.np2kai2.lio;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.GPOINT2;
import vavi.apps.np2kai2.struct.GPSET;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.LIODRAW;
import vavi.apps.np2kai2.struct.LIOWORK;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._GLIO;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gpset.c
 */
@SuppressWarnings("unused")
public final class Gpset {

    private Gpset() {}

    /**
     * ---- PSET
     */
    public static int lio_gpset(int lio) {
        final int fp = enter(16);
        final int dat = fp + 0;
        int x = 0;
        int y = 0;
        Lio.lio_updatedraw(lio);
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GPSET.SIZEOF);
        x = (short) (ldu8(dat + GPSET.x) | ldu8(dat + GPSET.x + 1) << 8);
        y = (short) (ldu8(dat + GPSET.y) | ldu8(dat + GPSET.y + 1) << 8);
        if (ldu8(dat + GPSET.pal) == 0xff) {
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) == 1) {
                st8(dat + GPSET.pal, ldu8(lio + _GLIO.work + LIOWORK.fgcolor));
            } else if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h) == 2) {
                st8(dat + GPSET.pal, ldu8(lio + _GLIO.work + LIOWORK.bgcolor));
            } else {
                leave(fp + 16);
                return Lio_h.LIO_ILLEGALFUNC;
            }
        }
        if (ldu8(dat + GPSET.pal) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
            leave(fp + 16);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        Lio.lio_pset(lio, x, y, ldu8(dat + GPSET.pal));
        leave(fp + 16);
        return Lio_h.LIO_SUCCESS;
    }

    /**
     * ---- GPOINT2
     */
    public static int lio_gpoint2(int lio) {
        final int fp = enter(16);
        final int dat = fp + 0;
        int x = 0;
        int y = 0;
        int ret = 0;
        int addr = 0;
        int sft = 0;
        int pl = 0;
        int ptr = 0;
        Lio.lio_updatedraw(lio);
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GPOINT2.SIZEOF);
        x = (short) (ldu8(dat + GPOINT2.x) | ldu8(dat + GPOINT2.x + 1) << 8);
        y = (short) (ldu8(dat + GPOINT2.y) | ldu8(dat + GPOINT2.y + 1) << 8);
        if (lds16(lio + _GLIO.draw + LIODRAW.x1) > x || lds16(lio + _GLIO.draw + LIODRAW.x2) < x || lds16(lio + _GLIO.draw + LIODRAW.y1) > y || lds16(lio + _GLIO.draw + LIODRAW.y2) < y) {
            ret = 0xff;
        } else {
            ret = 0;
            addr = (x >> 3) + y * 80;
            if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_UPPER) != 0) {
                addr += 16000;
            }
            addr += ld32(lio + _GLIO.draw + LIODRAW.base);
            sft = ~x & 7;
            if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) == 0) {
                for (pl = 0; Integer.compareUnsigned(pl, 3) < 0; pl++) {
                    ptr = Cpumem.mem + addr + ld32(Lio.lioplaneadrs + pl * 4);
                    ret = ret + ((ldu8(ptr) >> sft & 1) << pl) & 0xff;
                }
                if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_4BPP) != 0) {
                    ptr = Cpumem.mem + addr + ld32(Lio.lioplaneadrs + 12);
                    ret = ret + ((ldu8(ptr) >> sft & 1) << 3) & 0xff;
                }
            } else {
                ptr = Cpumem.mem + addr + ld32(Lio.lioplaneadrs + (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_PMASK) * 4);
                ret = ldu8(ptr) >> sft & 1;
            }
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, ret);
        leave(fp + 16);
        return Lio_h.LIO_SUCCESS;
    }
}

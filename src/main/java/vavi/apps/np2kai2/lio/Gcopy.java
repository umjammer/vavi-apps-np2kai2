// ported from np2kai: lio/gcopy.c

package vavi.apps.np2kai2.lio;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.LIOWORK;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._GLIO;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gcopy.c
 */
@SuppressWarnings("unused")
public final class Gcopy {

    private Gcopy() {}

    public static int gcopy_bit_at_addr(int base, int addr, int pl, int sft) {
        int ptr = 0;
        ptr = Cpumem.mem + base + addr + ld32(Lio.lioplaneadrs + pl * 4);
        return ldu8(ptr) >> sft & 1;
    }

    public static int gcopy_display_pixel(int lio, int x, int y) {
        int colorbit = 0;
        int addr = 0;
        int sft = 0;
        int base = 0;
        int pageoff = 0;
        int plane = 0;
        int bit = 0;
        int pl = 0;
        int pal = 0;
        colorbit = ldu8(lio + _GLIO.palmode) == 2 ? 4 : 3;
        addr = y * 80 + (x >> 3);
        sft = ~x & 7;
        if (ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 0 || ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 3) {
            if (ldu8(lio + _GLIO.work + LIOWORK.plane) == 0 || ldu8(lio + _GLIO.work + LIOWORK.plane) == 1 << colorbit) {
                return 0;
            }
            base = ldu8(lio + _GLIO.work + LIOWORK.disp) != 0 ? 0x100000 : 0;
            pageoff = 0;
            if (ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 0 && (ldu8(lio + _GLIO.work + LIOWORK.plane) & 2) != 0) {
                pageoff = 16000;
            }
            pal = 0;
            for (pl = 0; Integer.compareUnsigned(pl, 3) < 0; pl++) {
                pal = pal | gcopy_bit_at_addr(base + pageoff, addr, pl, sft) << pl & 0xff;
            }
            if (colorbit == 4) {
                pal = pal | gcopy_bit_at_addr(base + pageoff, addr, 3, sft) << 3 & 0xff;
            }
            return pal != 0 ? 1 : 0;
        } else {
            base = ldu8(lio + _GLIO.work + LIOWORK.disp) != 0 ? 0x100000 : 0;
            plane = ldu8(lio + _GLIO.work + LIOWORK.plane);
            if (ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 1) {
                for (bit = 0; Integer.compareUnsigned(bit, colorbit * 2) < 0; bit++) {
                    if ((plane & 1 << bit) == 0) {
                        continue;
                    }
                    pl = Integer.remainderUnsigned(bit, colorbit);
                    pageoff = Integer.compareUnsigned(bit, colorbit) >= 0 ? 16000 : 0;
                    if (gcopy_bit_at_addr(base + pageoff, addr, pl, sft) != 0) {
                        return 1;
                    }
                }
            } else {
                for (bit = 0; Integer.compareUnsigned(bit, colorbit) < 0; bit++) {
                    if ((plane & 1 << bit) != 0 && gcopy_bit_at_addr(base, addr, bit, sft) != 0) {
                        return 1;
                    }
                }
            }
        }
        return 0;
    }

    public static int lio_gcopy(int lio) {
        int x = 0;
        int y = 0;
        int width = 0;
        int code = 0;
        int group = 0;
        int height = 0;
        int outbytes = 0;
        int maxy = 0;
        int xp = 0;
        int r = 0;
        int b0 = 0;
        int b1 = 0;
        int off = 0;
        int seg = 0;
        x = (short) ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.w + REG32_anon_2.w);
        y = (short) ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        width = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & 0xff;
        if (width == 0) {
            width = 256;
        }
        code = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 8 & 0xff;
        if (code == 2 || code == 4 || code == 8) {
            group = code;
            height = code;
            outbytes = 1;
        } else if (code == 0x82 || code == 0x84) {
            group = code & 0x7f;
            height = group * 2;
            outbytes = 2;
        } else {
            return Lio_h.LIO_ILLEGALFUNC;
        }
        maxy = ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 0 || ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 1 ? 200 : 400;
        if (x < 0 || y < 0 || (x & 7) != 0 || (width & 7) != 0 || Integer.compareUnsigned(x + width, 640) > 0 || Integer.compareUnsigned(y + height, maxy) > 0) {
            return Lio_h.LIO_ILLEGALFUNC;
        }
        off = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 7 * REG32.SIZEOF + REG32.w + REG32_anon_2.w);
        seg = ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg);
        for (xp = 0; Integer.compareUnsigned(xp, width) < 0; xp++) {
            b0 = 0;
            b1 = 0;
            if (outbytes == 1) {
                for (r = 0; Integer.compareUnsigned(r, height) < 0; r++) {
                    if (gcopy_display_pixel(lio, (short) (x + xp), (short) (y + r)) != 0) {
                        b0 = b0 | 1 << r & 0xff;
                    }
                }
                Cpumem.memr_write8(seg, off++, b0);
            } else {
                for (r = 0; Integer.compareUnsigned(r, group) < 0; r++) {
                    if (gcopy_display_pixel(lio, (short) (x + xp), (short) (y + r)) != 0) {
                        b0 = b0 | 1 << r * 2 & 0xff;
                    }
                    if (gcopy_display_pixel(lio, (short) (x + xp), (short) (y + group + r)) != 0) {
                        b1 = b1 | 1 << r * 2 & 0xff;
                    }
                }
                Cpumem.memr_write8(seg, off++, b0);
                Cpumem.memr_write8(seg, off++, b1);
            }
        }
        return Lio_h.LIO_SUCCESS;
    }
}

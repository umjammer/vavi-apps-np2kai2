// ported from np2kai: lio/gpaint.c

package vavi.apps.np2kai2.lio;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.GPAINT1;
import vavi.apps.np2kai2.struct.GPAINT2;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.LIODRAW;
import vavi.apps.np2kai2.struct.LIOWORK;
import vavi.apps.np2kai2.struct.PAINTCTX;
import vavi.apps.np2kai2.struct.PAINTPT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._GLIO;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gpaint.c
 */
@SuppressWarnings("unused")
public final class Gpaint {

    private Gpaint() {}

    public static final int PAINT_SOLID = 0;
    public static final int PAINT_TILE = 1;

    public static final int paintmark = alloc(32000, 4);

    public static int paint_colorbits(int lio) {
        return (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_4BPP) != 0 ? 4 : 3;
    }

    public static int paint_planes(int lio) {
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) != 0) {
            return 1;
        }
        return paint_colorbits(lio);
    }

    public static int paint_fullheight(int lio) {
        if (ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 0 || ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 1) {
            return 200;
        }
        return 400;
    }

    public static int paint_pageoff(int lio) {
        return (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_UPPER) != 0 ? 16000 : 0;
    }

    public static int paint_getpixel(int lio, int x, int y) {
        int addr = 0;
        int sft = 0;
        int pl = 0;
        int ret = 0;
        int ptr = 0;
        if (x < lds16(lio + _GLIO.draw + LIODRAW.x1) || x > lds16(lio + _GLIO.draw + LIODRAW.x2) || y < lds16(lio + _GLIO.draw + LIODRAW.y1) || y > lds16(lio + _GLIO.draw + LIODRAW.y2)) {
            return 0xff;
        }
        addr = y * 80 + (x >> 3);
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_UPPER) != 0) {
            addr += 16000;
        }
        addr += ld32(lio + _GLIO.draw + LIODRAW.base);
        sft = ~x & 7;
        ret = 0;
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) == 0) {
            for (pl = 0; Integer.compareUnsigned(pl, 3) < 0; pl++) {
                ptr = Cpumem.mem + addr + ld32(Lio.lioplaneadrs + pl * 4);
                ret = ret | (ldu8(ptr) >> sft & 1) << pl & 0xff;
            }
            if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_4BPP) != 0) {
                ptr = Cpumem.mem + addr + ld32(Lio.lioplaneadrs + 12);
                ret = ret | (ldu8(ptr) >> sft & 1) << 3;
            }
        } else {
            ptr = Cpumem.mem + addr + ld32(Lio.lioplaneadrs + (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_PMASK) * 4);
            ret = ldu8(ptr) >> sft & 1;
        }
        return ret;
    }

    public static int paint_is_marked(int x, int y) {
        int p = 0;
        p = y * 640 + x;
        return ldu8(paintmark + (p >>> 3)) >> (p & 7) & 1;
    }

    public static void paint_set_mark(int x, int y) {
        int p = 0;
        p = y * 640 + x;
        st8(paintmark + (p >>> 3), ldu8(paintmark + (p >>> 3)) | 1 << (p & 7));
    }

    public static int paint_canfill(int lio, int ctx, int x, int y) {
        if (x < lds16(lio + _GLIO.draw + LIODRAW.x1) || x > lds16(lio + _GLIO.draw + LIODRAW.x2) || y < lds16(lio + _GLIO.draw + LIODRAW.y1) || y > lds16(lio + _GLIO.draw + LIODRAW.y2)) {
            return 0;
        }
        if (paint_is_marked(x, y) != 0) {
            return 0;
        }
        return paint_getpixel(lio, x, y) != ldu8(ctx + PAINTCTX.bdpal) ? 1 : 0;
    }

    public static int paint_tilepal(int lio, int ctx, int x, int y) {
        int row = 0;
        int bit = 0;
        int pl = 0;
        int pal = 0;
        if (ld32(ctx + PAINTCTX.rows) == 0) {
            return 0;
        }
        row = Integer.remainderUnsigned(y - lds16(lio + _GLIO.draw + LIODRAW.y1), ld32(ctx + PAINTCTX.rows));
        bit = 0x80 >> (x - lds16(lio + _GLIO.draw + LIODRAW.x1) & 7);
        pal = 0;
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) != 0) {
            pal = (ldu8(ctx + PAINTCTX.pat + row) & bit) != 0 ? 1 : 0;
        } else {
            for (pl = 0; Integer.compareUnsigned(pl, ld32(ctx + PAINTCTX.planes)) < 0; pl++) {
                if ((ldu8(ctx + PAINTCTX.pat + (row * ld32(ctx + PAINTCTX.planes) + pl)) & bit) != 0) {
                    pal = pal | 1 << pl & 0xff;
                }
            }
        }
        return pal;
    }

    public static void paint_putpixel(int lio, int ctx, int x, int y) {
        int pal = 0;
        if (ldu8(ctx + PAINTCTX.type) == PAINT_TILE) {
            pal = paint_tilepal(lio, ctx, x, y);
        } else {
            pal = ldu8(ctx + PAINTCTX.pal);
        }
        Lio.lio_pset(lio, x, y, pal);
    }

    public static int paint_stack_push(int workstart, int workend, int sp, int x, int y) {
        int off = 0;
        off = workstart + (ld32(sp) << 2);
        if (Integer.compareUnsigned(off + 4, workend) > 0) {
            return 0;
        }
        Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), off, x & 0xffff);
        Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), off + 2, y & 0xffff);
        st32(sp, ld32(sp) + 1);
        return 1;
    }

    public static int paint_stack_pop(int workstart, int sp, int pt) {
        int off = 0;
        if (ld32(sp) == 0) {
            return 0;
        }
        st32(sp, ld32(sp) - 1);
        off = workstart + (ld32(sp) << 2);
        st16(pt + PAINTPT.x, (short) Cpumem.memr_read16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), off));
        st16(pt + PAINTPT.y, (short) Cpumem.memr_read16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), off + 2));
        return 1;
    }

    public static int paint_fill(int lio, int ctx, int sx, int sy, int workstart, int workend) {
        final int fp = enter(16);
        final int sp_p = fp + 0;
        final int pt = fp + 4;
        int x = 0;
        int y = 0;
        int xl = 0;
        int xr = 0;
        int xs = 0;
        int xx = 0;
        int inrun = 0;
        if (sx < lds16(lio + _GLIO.draw + LIODRAW.x1) || sx > lds16(lio + _GLIO.draw + LIODRAW.x2) || sy < lds16(lio + _GLIO.draw + LIODRAW.y1) || sy > lds16(lio + _GLIO.draw + LIODRAW.y2)) {
            leave(fp + 16);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        if (Integer.compareUnsigned(workend, workstart) <= 0 || Integer.compareUnsigned(workend - workstart, 16) < 0) {
            leave(fp + 16);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        Libc.memset(paintmark, 0, 32000);
        if (paint_canfill(lio, ctx, sx, sy) == 0) {
            leave(fp + 16);
            return Lio_h.LIO_SUCCESS;
        }
        st32(sp_p, 0);
        if (paint_stack_push(workstart, workend, sp_p, sx, sy) == 0) {
            leave(fp + 16);
            return Lio_h.LIO_OUTOFMEMORY;
        }
        while (paint_stack_pop(workstart, sp_p, pt) != 0) {
            x = lds16(pt + PAINTPT.x);
            y = lds16(pt + PAINTPT.y);
            if (paint_canfill(lio, ctx, x, y) == 0) {
                continue;
            }
            xl = x;
            while (xl > lds16(lio + _GLIO.draw + LIODRAW.x1) && paint_canfill(lio, ctx, (short) (xl - 1), y) != 0) {
                xl = (short) (xl - 1);
            }
            xr = x;
            while (xr < lds16(lio + _GLIO.draw + LIODRAW.x2) && paint_canfill(lio, ctx, (short) (xr + 1), y) != 0) {
                xr = (short) (xr + 1);
            }
            for (xx = xl; xx <= xr; xx = (short) (xx + 1)) {
                paint_set_mark(xx, y);
                paint_putpixel(lio, ctx, xx, y);
            }
            if (y > lds16(lio + _GLIO.draw + LIODRAW.y1)) {
                xs = xl;
                inrun = 0;
                for (xx = xl; xx <= xr; xx = (short) (xx + 1)) {
                    if (paint_canfill(lio, ctx, xx, (short) (y - 1)) != 0) {
                        if (inrun == 0) {
                            xs = xx;
                            inrun = 1;
                        }
                    } else if (inrun != 0) {
                        if (paint_stack_push(workstart, workend, sp_p, xs, (short) (y - 1)) == 0) {
                            leave(fp + 16);
                            return Lio_h.LIO_OUTOFMEMORY;
                        }
                        inrun = 0;
                    }
                }
                if (inrun != 0) {
                    if (paint_stack_push(workstart, workend, sp_p, xs, (short) (y - 1)) == 0) {
                        leave(fp + 16);
                        return Lio_h.LIO_OUTOFMEMORY;
                    }
                }
            }
            if (y < lds16(lio + _GLIO.draw + LIODRAW.y2)) {
                xs = xl;
                inrun = 0;
                for (xx = xl; xx <= xr; xx = (short) (xx + 1)) {
                    if (paint_canfill(lio, ctx, xx, (short) (y + 1)) != 0) {
                        if (inrun == 0) {
                            xs = xx;
                            inrun = 1;
                        }
                    } else if (inrun != 0) {
                        if (paint_stack_push(workstart, workend, sp_p, xs, (short) (y + 1)) == 0) {
                            leave(fp + 16);
                            return Lio_h.LIO_OUTOFMEMORY;
                        }
                        inrun = 0;
                    }
                }
                if (inrun != 0) {
                    if (paint_stack_push(workstart, workend, sp_p, xs, (short) (y + 1)) == 0) {
                        leave(fp + 16);
                        return Lio_h.LIO_OUTOFMEMORY;
                    }
                }
            }
        }
        st32(lio + _GLIO.wait_, ld32(lio + _GLIO.wait_) + (lds16(lio + _GLIO.draw + LIODRAW.x2) - lds16(lio + _GLIO.draw + LIODRAW.x1) + 1) * (lds16(lio + _GLIO.draw + LIODRAW.y2) - lds16(lio + _GLIO.draw + LIODRAW.y1) + 1));
        leave(fp + 16);
        return Lio_h.LIO_SUCCESS;
    }

    public static int lio_gpaint1(int lio) {
        final int fp = enter(288);
        final int dat = fp + 0;
        final int ctx = fp + 12;
        int x = 0;
        int y = 0;
        int workstart = 0;
        int workend = 0;
        Lio.lio_updatedraw(lio);
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GPAINT1.SIZEOF);
        x = (short) (ldu8(dat + GPAINT1.x) | ldu8(dat + GPAINT1.x + 1) << 8);
        y = (short) (ldu8(dat + GPAINT1.y) | ldu8(dat + GPAINT1.y + 1) << 8);
        st8(ctx + PAINTCTX.type, PAINT_SOLID);
        st8(ctx + PAINTCTX.pal, ldu8(dat + GPAINT1.pal));
        if (ldu8(ctx + PAINTCTX.pal) == 0xff) {
            st8(ctx + PAINTCTX.pal, ldu8(lio + _GLIO.work + LIOWORK.fgcolor));
        }
        if (ldu8(ctx + PAINTCTX.pal) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
            leave(fp + 288);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        st8(ctx + PAINTCTX.bdpal, ldu8(dat + GPAINT1.bdpal));
        if (ldu8(ctx + PAINTCTX.bdpal) == 0xff) {
            st8(ctx + PAINTCTX.bdpal, ldu8(ctx + PAINTCTX.pal));
        }
        if (ldu8(ctx + PAINTCTX.bdpal) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
            leave(fp + 288);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        st32(ctx + PAINTCTX.patleng, 0);
        st32(ctx + PAINTCTX.planes, 0);
        st32(ctx + PAINTCTX.rows, 0);
        workend = ldu8(dat + GPAINT1.workend) | ldu8(dat + GPAINT1.workend + 1) << 8;
        workstart = ldu8(dat + GPAINT1.workstart) | ldu8(dat + GPAINT1.workstart + 1) << 8;
        return leave(fp + 288, paint_fill(lio, ctx, x, y, workstart, workend));
    }

    public static int lio_gpaint2(int lio) {
        final int fp = enter(304);
        final int dat = fp + 0;
        final int ctx = fp + 20;
        int x = 0;
        int y = 0;
        int workstart = 0;
        int workend = 0;
        int tileoff = 0;
        int tileseg = 0;
        Lio.lio_updatedraw(lio);
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GPAINT2.SIZEOF);
        x = (short) (ldu8(dat + GPAINT2.x) | ldu8(dat + GPAINT2.x + 1) << 8);
        y = (short) (ldu8(dat + GPAINT2.y) | ldu8(dat + GPAINT2.y + 1) << 8);
        st8(ctx + PAINTCTX.type, PAINT_TILE);
        st8(ctx + PAINTCTX.pal, 0);
        st8(ctx + PAINTCTX.bdpal, ldu8(dat + GPAINT2.bdpal));
        if (ldu8(ctx + PAINTCTX.bdpal) == 0xff) {
            st8(ctx + PAINTCTX.bdpal, ldu8(lio + _GLIO.work + LIOWORK.fgcolor));
        }
        if (ldu8(ctx + PAINTCTX.bdpal) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
            leave(fp + 304);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        st32(ctx + PAINTCTX.planes, paint_planes(lio));
        st32(ctx + PAINTCTX.patleng, ldu8(dat + GPAINT2.patleng));
        if (Integer.compareUnsigned(ld32(ctx + PAINTCTX.patleng), ld32(ctx + PAINTCTX.planes)) < 0 || ld32(ctx + PAINTCTX.planes) == 0 || Integer.remainderUnsigned(ld32(ctx + PAINTCTX.patleng), ld32(ctx + PAINTCTX.planes)) != 0) {
            leave(fp + 304);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        st32(ctx + PAINTCTX.rows, Integer.divideUnsigned(ld32(ctx + PAINTCTX.patleng), ld32(ctx + PAINTCTX.planes)));
        tileoff = ldu8(dat + GPAINT2.off) | ldu8(dat + GPAINT2.off + 1) << 8;
        tileseg = ldu8(dat + GPAINT2.seg) | ldu8(dat + GPAINT2.seg + 1) << 8;
        Cpumem.memr_reads(tileseg, tileoff, ctx + PAINTCTX.pat, ld32(ctx + PAINTCTX.patleng));
        workend = ldu8(dat + GPAINT2.workend) | ldu8(dat + GPAINT2.workend + 1) << 8;
        workstart = ldu8(dat + GPAINT2.workstart) | ldu8(dat + GPAINT2.workstart + 1) << 8;
        return leave(fp + 304, paint_fill(lio, ctx, x, y, workstart, workend));
    }
}

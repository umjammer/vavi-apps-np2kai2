// ported from np2kai: lio/gcircle.c

package vavi.apps.np2kai2.lio;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.GCIRCLE;
import vavi.apps.np2kai2.struct.GCSPAN;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.LIODRAW;
import vavi.apps.np2kai2.struct.LIOVEC;
import vavi.apps.np2kai2.struct.LIOWORK;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._GLIO;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gcircle.c
 */
@SuppressWarnings("unused")
public final class Gcircle {

    private Gcircle() {}

    /**
     * ---- ヘルパー
     */
    public static int gc_posmod(int v, int m) {
        int r = 0;
        r = v % m;
        if (r < 0) {
            r += m;
        }
        return r;
    }

    /**
     * 座標系は数学と同じ右上が正
     */
    public static int gc_vec_from_point(int cx, int cy, int x, int y, int ret_) {
        final int fp = enter(16);
        final int v = fp + 0;
        st32(v + LIOVEC.x, x - cx);
        st32(v + LIOVEC.y, cy - y);
        if (ld32(v + LIOVEC.x) == 0 && ld32(v + LIOVEC.y) == 0) {
            st32(v + LIOVEC.x, 1);
        }
        copy(ret_, v, LIOVEC.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int gc_half(int v) {
        return ld32(v + LIOVEC.y) < 0 || ld32(v + LIOVEC.y) == 0 && ld32(v + LIOVEC.x) < 0 ? 1 : 0;
    }

    public static int gc_anglecmp(int a, int b) {
        int ha = 0;
        int hb = 0;
        double cr = 0;
        ha = gc_half(a);
        hb = gc_half(b);
        if (ha != hb) {
            return ha - hb;
        }
        cr = (double) ld32(a + LIOVEC.x) * (double) ld32(b + LIOVEC.y) - (double) ld32(a + LIOVEC.y) * (double) ld32(b + LIOVEC.x);
        if (cr > (double) 0) {
            return -1;
        }
        if (cr < (double) 0) {
            return 1;
        }
        return 0;
    }

    public static int gc_angle_le(int a, int b) {
        return gc_anglecmp(a, b) <= 0 ? 1 : 0;
    }

    public static int gc_same_dir(int a, int b) {
        double cr = 0;
        double dot = 0;
        cr = (double) ld32(a + LIOVEC.x) * (double) ld32(b + LIOVEC.y) - (double) ld32(a + LIOVEC.y) * (double) ld32(b + LIOVEC.x);
        dot = (double) ld32(a + LIOVEC.x) * (double) ld32(b + LIOVEC.x) + (double) ld32(a + LIOVEC.y) * (double) ld32(b + LIOVEC.y);
        return cr == (double) 0 && dot > (double) 0 ? 1 : 0;
    }

    public static int gc_arc_contains(int cx, int cy, int x, int y, int sv, int ev, int usearc, int fullarc, int onepoint) {
        final int fp = enter(16);
        final int pv = fp + 0;
        int se = 0;
        if (usearc == 0 || fullarc != 0) {
            leave(fp + 16);
            return 1;
        }
        if (x == cx && y == cy) {
            return leave(fp + 16, onepoint == 0 ? 1 : 0);
        }
        copy(pv, gc_vec_from_point(cx, cy, x, y, fp + 8), LIOVEC.SIZEOF);
        if (onepoint != 0) {
            return leave(fp + 16, gc_same_dir(sv, pv));
        }
        se = gc_anglecmp(sv, ev);
        if (se <= 0) {
            return leave(fp + 16, gc_angle_le(sv, pv) != 0 && gc_angle_le(pv, ev) != 0 ? 1 : 0);
        }
        return leave(fp + 16, gc_angle_le(sv, pv) != 0 || gc_angle_le(pv, ev) != 0 ? 1 : 0);
    }

    public static void gc_drawline(int lio, int x1, int y1, int x2, int y2, int pal) {
        int dx = 0;
        int dy = 0;
        int sx = 0;
        int sy = 0;
        int err = 0;
        int e2 = 0;
        dx = x2 - x1;
        if (dx < 0) {
            dx = 0 - dx;
        }
        dy = y2 - y1;
        if (dy < 0) {
            dy = 0 - dy;
        }
        sx = x1 < x2 ? 1 : -1;
        sy = y1 < y2 ? 1 : -1;
        err = dx - dy;
        for (; ; ) {
            Lio.lio_pset(lio, x1, y1, pal);
            if (x1 == x2 && y1 == y2) {
                break;
            }
            e2 = err << 1;
            if (e2 > -dy) {
                err -= dy;
                x1 = (short) (x1 + sx);
            }
            if (e2 < dx) {
                err += dx;
                y1 = (short) (y1 + sy);
            }
        }
    }

    public static void gc_draw4(int lio, int x, int y, int d1, int d2, int pal, int waitcnt) {
        int x1 = 0;
        int x2 = 0;
        int y1 = 0;
        int y2 = 0;
        x1 = (short) (x - d1);
        x2 = (short) (x + d1);
        y1 = (short) (y - d2);
        y2 = (short) (y + d2);
        Lio.lio_pset(lio, x1, y1, pal);
        Lio.lio_pset(lio, x1, y2, pal);
        Lio.lio_pset(lio, x2, y1, pal);
        Lio.lio_pset(lio, x2, y2, pal);
        st32(waitcnt, ld32(waitcnt) + 4);
    }

    public static void gc_draw_circle_outline(int lio, int cx, int cy, int r, int pal, int waitcnt) {
        int d1 = 0;
        int d2 = 0;
        int d3 = 0;
        d1 = 0;
        d2 = r;
        d3 = (short) (0 - r);
        while (d1 <= d2) {
            gc_draw4(lio, cx, cy, d1, d2, pal, waitcnt);
            gc_draw4(lio, cx, cy, d2, d1, pal, waitcnt);
            d1 = (short) (d1 + 1);
            d3 = (short) (d3 + d1 * 2 - 1);
            if (d3 >= 0) {
                d2 = (short) (d2 - 1);
                d3 = (short) (d3 - d2 * 2);
            }
        }
    }

    public static double gc_angle_from_point(int cx, int cy, int rx, int ry, int x, int y) {
        double ax = 0;
        double ay = 0;
        if (rx == 0 || ry == 0) {
            return 0.0;
        }
        ax = (double) (x - cx) * (double) ry;
        ay = (double) (0 - (y - cy)) * (double) rx;
        return Libc.atan2(ay, ax);
    }

    public static void gc_draw_parametric_outline(int lio, int cx, int cy, int rx, int ry, int sx, int sy, int ex, int ey, int usearc, int fullarc, int pal, int waitcnt) {
        int maxr = 0;
        int n = 0;
        int i = 0;
        double a0 = 0;
        double a1 = 0;
        double a = 0;
        int px = 0;
        int py = 0;
        if (rx == 0 && ry == 0) {
            Lio.lio_pset(lio, cx, cy, pal);
            st32(waitcnt, ld32(waitcnt) + 1);
            return;
        }
        if (rx == 0) {
            gc_drawline(lio, cx, (short) (cy - ry), cx, (short) (cy + ry), pal);
            st32(waitcnt, ld32(waitcnt) + (ry * 2 + 1));
            return;
        }
        if (ry == 0) {
            gc_drawline(lio, (short) (cx - rx), cy, (short) (cx + rx), cy, pal);
            st32(waitcnt, ld32(waitcnt) + (rx * 2 + 1));
            return;
        }
        a0 = 0.0;
        a1 = 2.0 * 3.14159265358979323846;
        if (usearc != 0 && fullarc == 0) {
            a0 = gc_angle_from_point(cx, cy, rx, ry, sx, sy);
            a1 = gc_angle_from_point(cx, cy, rx, ry, ex, ey);
            while (a1 < a0 + 1e-9) {
                a1 += 2.0 * 3.14159265358979323846;
            }
        }
        maxr = rx > ry ? rx : ry;
        n = (int) ((a1 - a0) * (double) maxr) + 1;
        if (n < 1) {
            n = 1;
        }
        for (i = 0; i <= n; i++) {
            a = a0 + (a1 - a0) * (double) i / (double) n;
            px = (short) (cx + ((double) rx * Libc.cos(a) >= 0.0 ? (short) ((int) ((double) rx * Libc.cos(a) + 0.5)) : (short) ((int) ((double) rx * Libc.cos(a) - 0.5))));
            py = (short) (cy - ((double) ry * Libc.sin(a) >= 0.0 ? (short) ((int) ((double) ry * Libc.sin(a) + 0.5)) : (short) ((int) ((double) ry * Libc.sin(a) - 0.5))));
            Lio.lio_pset(lio, px, py, pal);
            st32(waitcnt, ld32(waitcnt) + 1);
        }
    }

    public static void gc_span_clear(int spans, int height) {
        int i = 0;
        for (i = 0; i < height; i++) {
            st16(spans + i * GCSPAN.SIZEOF + GCSPAN.x1, 0);
            st16(spans + i * GCSPAN.SIZEOF + GCSPAN.x2, 0);
            st8(spans + i * GCSPAN.SIZEOF + GCSPAN.used, 0);
        }
    }

    public static void gc_span_add(int spans, int ytop, int ybottom, int x, int y) {
        int idx = 0;
        if (y < ytop || y > ybottom) {
            return;
        }
        idx = y - ytop;
        if (ldu8(spans + idx * GCSPAN.SIZEOF + GCSPAN.used) == 0) {
            st16(spans + idx * GCSPAN.SIZEOF + GCSPAN.x1, x);
            st16(spans + idx * GCSPAN.SIZEOF + GCSPAN.x2, x);
            st8(spans + idx * GCSPAN.SIZEOF + GCSPAN.used, 1);
        } else {
            if (x < lds16(spans + idx * GCSPAN.SIZEOF + GCSPAN.x1)) {
                st16(spans + idx * GCSPAN.SIZEOF + GCSPAN.x1, x);
            }
            if (x > lds16(spans + idx * GCSPAN.SIZEOF + GCSPAN.x2)) {
                st16(spans + idx * GCSPAN.SIZEOF + GCSPAN.x2, x);
            }
        }
    }

    public static void gc_span_add4(int spans, int ytop, int ybottom, int x, int y, int d1, int d2) {
        gc_span_add(spans, ytop, ybottom, (short) (x - d1), (short) (y - d2));
        gc_span_add(spans, ytop, ybottom, (short) (x - d1), (short) (y + d2));
        gc_span_add(spans, ytop, ybottom, (short) (x + d1), (short) (y - d2));
        gc_span_add(spans, ytop, ybottom, (short) (x + d1), (short) (y + d2));
    }

    public static void gc_make_circle_spans(int spans, int ytop, int ybottom, int cx, int cy, int r) {
        int d1 = 0;
        int d2 = 0;
        int d3 = 0;
        d1 = 0;
        d2 = r;
        d3 = (short) (0 - r);
        while (d1 <= d2) {
            gc_span_add4(spans, ytop, ybottom, cx, cy, d1, d2);
            gc_span_add4(spans, ytop, ybottom, cx, cy, d2, d1);
            d1 = (short) (d1 + 1);
            d3 = (short) (d3 + d1 * 2 - 1);
            if (d3 >= 0) {
                d2 = (short) (d2 - 1);
                d3 = (short) (d3 - d2 * 2);
            }
        }
    }

    public static void gc_span_line(int spans, int ytop, int ybottom, int x1, int y1, int x2, int y2) {
        int dx = 0;
        int dy = 0;
        int sx = 0;
        int sy = 0;
        int err = 0;
        int e2 = 0;
        dx = x2 - x1;
        if (dx < 0) {
            dx = 0 - dx;
        }
        dy = y2 - y1;
        if (dy < 0) {
            dy = 0 - dy;
        }
        sx = x1 < x2 ? 1 : -1;
        sy = y1 < y2 ? 1 : -1;
        err = dx - dy;
        for (; ; ) {
            gc_span_add(spans, ytop, ybottom, x1, y1);
            if (x1 == x2 && y1 == y2) {
                break;
            }
            e2 = err << 1;
            if (e2 > -dy) {
                err -= dy;
                x1 = (short) (x1 + sx);
            }
            if (e2 < dx) {
                err += dx;
                y1 = (short) (y1 + sy);
            }
        }
    }

    public static void gc_make_parametric_spans(int spans, int ytop, int ybottom, int cx, int cy, int rx, int ry, int sx, int sy, int ex, int ey, int usearc, int fullarc) {
        int maxr = 0;
        int n = 0;
        int i = 0;
        double a0 = 0;
        double a1 = 0;
        double a = 0;
        int px = 0;
        int py = 0;
        if (rx == 0 && ry == 0) {
            gc_span_add(spans, ytop, ybottom, cx, cy);
            return;
        }
        if (rx == 0) {
            for (py = (short) (cy - ry); py <= (short) (cy + ry); py = (short) (py + 1)) {
                gc_span_add(spans, ytop, ybottom, cx, py);
            }
            return;
        }
        if (ry == 0) {
            gc_span_add(spans, ytop, ybottom, (short) (cx - rx), cy);
            gc_span_add(spans, ytop, ybottom, (short) (cx + rx), cy);
            return;
        }
        a0 = 0.0;
        a1 = 2.0 * 3.14159265358979323846;
        if (usearc != 0 && fullarc == 0) {
            a0 = gc_angle_from_point(cx, cy, rx, ry, sx, sy);
            a1 = gc_angle_from_point(cx, cy, rx, ry, ex, ey);
            while (a1 < a0 + 1e-9) {
                a1 += 2.0 * 3.14159265358979323846;
            }
        }
        maxr = rx > ry ? rx : ry;
        n = (int) ((a1 - a0) * (double) maxr) + 1;
        if (n < 1) {
            n = 1;
        }
        for (i = 0; i <= n; i++) {
            a = a0 + (a1 - a0) * (double) i / (double) n;
            px = (short) (cx + ((double) rx * Libc.cos(a) >= 0.0 ? (short) ((int) ((double) rx * Libc.cos(a) + 0.5)) : (short) ((int) ((double) rx * Libc.cos(a) - 0.5))));
            py = (short) (cy - ((double) ry * Libc.sin(a) >= 0.0 ? (short) ((int) ((double) ry * Libc.sin(a) + 0.5)) : (short) ((int) ((double) ry * Libc.sin(a) - 0.5))));
            gc_span_add(spans, ytop, ybottom, px, py);
        }
    }

    public static int gc_tilepal(int lio, int dat, int x, int y, int planes) {
        int pl = 0;
        int idx = 0;
        int seg = 0;
        int off = 0;
        int bit = 0;
        int pal = 0;
        seg = ldu8(dat + GCIRCLE.seg) | ldu8(dat + GCIRCLE.seg + 1) << 8;
        off = ldu8(dat + GCIRCLE.off) | ldu8(dat + GCIRCLE.off + 1) << 8;
        bit = 0x80 >> gc_posmod(x - lds16(lio + _GLIO.draw + LIODRAW.x1), 8) & 0xff;
        pal = 0;
        for (pl = 0; Integer.compareUnsigned(pl, planes) < 0; pl++) {
            idx = gc_posmod((y - lds16(lio + _GLIO.draw + LIODRAW.y1)) * planes + pl, ldu8(dat + GCIRCLE.pat));
            if ((Cpumem.memr_read8(seg, off + idx) & bit) != 0) {
                pal = pal | 1 << pl & 0xff;
            }
        }
        return pal;
    }

    public static int gc_fillpal(int lio, int dat, int x, int y, int arcpal) {
        int planes = 0;
        if ((ldu8(dat + GCIRCLE.flag) & 0x40) == 0) {
            if (ldu8(dat + GCIRCLE.pat) == 0xff) {
                return arcpal;
            }
            return ldu8(dat + GCIRCLE.pat);
        }
        planes = 1;
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) == 0) {
            planes = (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_4BPP) != 0 ? 4 : 3;
        }
        return gc_tilepal(lio, dat, x, y, planes);
    }

    /**
     * ---- GCIRCLE
     */
    public static int lio_gcircle(int lio) {
        final int fp = enter(64);
        final int dat = fp + 0;
        int cx = 0;
        int cy = 0;
        int rx = 0;
        int ry = 0;
        int sx = 0;
        int sy = 0;
        int ex = 0;
        int ey = 0;
        int y = 0;
        int pal = 0;
        int fpal = 0;
        final int sv = fp + 24;
        final int ev = fp + 32;
        int usearc = 0;
        int fullarc = 0;
        int onepoint = 0;
        int fill = 0;
        int planes = 0;
        final int waitcnt_p = fp + 40;
        L1: {
            Lio.lio_updatedraw(lio);
            Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GCIRCLE.SIZEOF);
            if ((ldu8(dat + GCIRCLE.flag) & 0x80) != 0) {
                break L1;
            }
            cx = (short) (ldu8(dat + GCIRCLE.cx) | ldu8(dat + GCIRCLE.cx + 1) << 8);
            cy = (short) (ldu8(dat + GCIRCLE.cy) | ldu8(dat + GCIRCLE.cy + 1) << 8);
            rx = (short) (ldu8(dat + GCIRCLE.rx) | ldu8(dat + GCIRCLE.rx + 1) << 8);
            ry = (short) (ldu8(dat + GCIRCLE.ry) | ldu8(dat + GCIRCLE.ry + 1) << 8);
            if (rx < 0 || ry < 0) {
                break L1;
            }
            pal = ldu8(dat + GCIRCLE.pal);
            if (pal == 0xff) {
                pal = ldu8(lio + _GLIO.work + LIOWORK.fgcolor);
            }
            if (pal >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
                break L1;
            }
            if ((ldu8(dat + GCIRCLE.flag) & 0x20) != 0 && (ldu8(dat + GCIRCLE.flag) & 0x40) == 0 && ldu8(dat + GCIRCLE.pat) != 0xff && ldu8(dat + GCIRCLE.pat) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
                break L1;
            }
            if ((ldu8(dat + GCIRCLE.flag) & 0x20) != 0 && (ldu8(dat + GCIRCLE.flag) & 0x40) != 0) {
                planes = 1;
                if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) == 0) {
                    planes = (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_4BPP) != 0 ? 4 : 3;
                }
                if (ldu8(dat + GCIRCLE.pat) < planes) {
                    break L1;
                }
            }
            sx = (ldu8(dat + GCIRCLE.flag) & 0x01) != 0 ? (short) (ldu8(dat + GCIRCLE.sx) | ldu8(dat + GCIRCLE.sx + 1) << 8) : (short) (cx + rx);
            sy = (ldu8(dat + GCIRCLE.flag) & 0x01) != 0 ? (short) (ldu8(dat + GCIRCLE.sy) | ldu8(dat + GCIRCLE.sy + 1) << 8) : cy;
            ex = (ldu8(dat + GCIRCLE.flag) & 0x04) != 0 ? (short) (ldu8(dat + GCIRCLE.ex) | ldu8(dat + GCIRCLE.ex + 1) << 8) : (short) (cx + rx);
            ey = (ldu8(dat + GCIRCLE.flag) & 0x04) != 0 ? (short) (ldu8(dat + GCIRCLE.ey) | ldu8(dat + GCIRCLE.ey + 1) << 8) : cy;
            copy(sv, gc_vec_from_point(cx, cy, sx, sy, fp + 44), LIOVEC.SIZEOF);
            copy(ev, gc_vec_from_point(cx, cy, ex, ey, fp + 52), LIOVEC.SIZEOF);
            usearc = (ldu8(dat + GCIRCLE.flag) & (0x01 | 0x04)) != 0 ? 1 : 0;
            onepoint = 0;
            fullarc = usearc == 0 ? 1 : 0;
            if (usearc != 0 && gc_same_dir(sv, ev) != 0) {
                if ((ldu8(dat + GCIRCLE.flag) & 0x10) != 0) {
                    onepoint = 1;
                    fullarc = 0;
                } else {
                    fullarc = 1;
                }
            }
            st32(waitcnt_p, 0);
            fill = (ldu8(dat + GCIRCLE.flag) & 0x20) != 0 && onepoint == 0 ? 1 : 0;
            if (fill != 0) {
                int ytop = 0;
                int ybottom = 0;
                int height = 0;
                int idx = 0;
                int x1 = 0;
                int x2 = 0;
                int fx = 0;
                int spans = 0;
                ytop = cy - ry;
                ybottom = cy + ry;
                if (ytop < lds16(lio + _GLIO.draw + LIODRAW.y1)) {
                    ytop = lds16(lio + _GLIO.draw + LIODRAW.y1);
                }
                if (ybottom > lds16(lio + _GLIO.draw + LIODRAW.y2)) {
                    ybottom = lds16(lio + _GLIO.draw + LIODRAW.y2);
                }
                if (ytop <= ybottom) {
                    height = ybottom - ytop + 1;
                    spans = Libc.malloc(GCSPAN.SIZEOF * height);
                    if (spans == 0) {
                        leave(fp + 64);
                        return Lio_h.LIO_OUTOFMEMORY;
                    }
                    gc_span_clear(spans, height);
                    if (usearc == 0 && rx == ry) {
                        gc_make_circle_spans(spans, ytop, ybottom, cx, cy, rx);
                    } else {
                        gc_make_parametric_spans(spans, ytop, ybottom, cx, cy, rx, ry, sx, sy, ex, ey, usearc, fullarc);
                        if (usearc != 0 && fullarc == 0) {
                            gc_span_line(spans, ytop, ybottom, cx, cy, sx, sy);
                            gc_span_line(spans, ytop, ybottom, cx, cy, ex, ey);
                        }
                    }
                    for (idx = 0; idx < height; idx++) {
                        if (ldu8(spans + idx * GCSPAN.SIZEOF + GCSPAN.used) == 0) {
                            continue;
                        }
                        y = (short) (ytop + idx);
                        x1 = lds16(spans + idx * GCSPAN.SIZEOF + GCSPAN.x1);
                        x2 = lds16(spans + idx * GCSPAN.SIZEOF + GCSPAN.x2);
                        if (x1 > x2) {
                            continue;
                        }
                        if (usearc == 0 || fullarc != 0) {
                            if ((ldu8(dat + GCIRCLE.flag) & 0x40) == 0) {
                                fpal = gc_fillpal(lio, dat, x1, y, pal);
                                Lio.lio_line(lio, x1, x2, y, fpal);
                                if (x1 < lds16(lio + _GLIO.draw + LIODRAW.x1)) {
                                    x1 = lds16(lio + _GLIO.draw + LIODRAW.x1);
                                }
                                if (x2 > lds16(lio + _GLIO.draw + LIODRAW.x2)) {
                                    x2 = lds16(lio + _GLIO.draw + LIODRAW.x2);
                                }
                                if (x1 <= x2) {
                                    st32(waitcnt_p, ld32(waitcnt_p) + (x2 - x1 + 1));
                                }
                            } else {
                                if (x1 < lds16(lio + _GLIO.draw + LIODRAW.x1)) {
                                    x1 = lds16(lio + _GLIO.draw + LIODRAW.x1);
                                }
                                if (x2 > lds16(lio + _GLIO.draw + LIODRAW.x2)) {
                                    x2 = lds16(lio + _GLIO.draw + LIODRAW.x2);
                                }
                                for (fx = x1; fx <= x2; fx = (short) (fx + 1)) {
                                    fpal = gc_fillpal(lio, dat, fx, y, pal);
                                    Lio.lio_pset(lio, fx, y, fpal);
                                    st32(waitcnt_p, ld32(waitcnt_p) + 1);
                                }
                            }
                        } else {
                            if (x1 < lds16(lio + _GLIO.draw + LIODRAW.x1)) {
                                x1 = lds16(lio + _GLIO.draw + LIODRAW.x1);
                            }
                            if (x2 > lds16(lio + _GLIO.draw + LIODRAW.x2)) {
                                x2 = lds16(lio + _GLIO.draw + LIODRAW.x2);
                            }
                            for (fx = x1; fx <= x2; fx = (short) (fx + 1)) {
                                if (gc_arc_contains(cx, cy, fx, y, sv, ev, usearc, fullarc, onepoint) != 0) {
                                    fpal = gc_fillpal(lio, dat, fx, y, pal);
                                    Lio.lio_pset(lio, fx, y, fpal);
                                    st32(waitcnt_p, ld32(waitcnt_p) + 1);
                                }
                            }
                        }
                    }
                    Libc.free(spans);
                }
            }
            if (onepoint != 0) {
                Lio.lio_pset(lio, sx, sy, pal);
                st32(waitcnt_p, ld32(waitcnt_p) + 1);
            } else if (usearc == 0 && rx == ry) {
                gc_draw_circle_outline(lio, cx, cy, rx, pal, waitcnt_p);
            } else {
                gc_draw_parametric_outline(lio, cx, cy, rx, ry, sx, sy, ex, ey, usearc, fullarc, pal, waitcnt_p);
            }
            if ((ldu8(dat + GCIRCLE.flag) & 0x02) != 0 && fullarc == 0) {
                gc_drawline(lio, cx, cy, sx, sy, pal);
            }
            if ((ldu8(dat + GCIRCLE.flag) & 0x08) != 0 && fullarc == 0) {
                gc_drawline(lio, cx, cy, ex, ey, pal);
            }
            st32(lio + _GLIO.wait_, ld32(lio + _GLIO.wait_) + ld32(waitcnt_p) * (10 + 10 + 10));
            leave(fp + 64);
            return Lio_h.LIO_SUCCESS;
        }
        leave(fp + 64);
        return Lio_h.LIO_ILLEGALFUNC;
    }
}

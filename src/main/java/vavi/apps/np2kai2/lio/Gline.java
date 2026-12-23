// ported from np2kai: lio/gline.c

package vavi.apps.np2kai2.lio;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Gdc_sub;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.GLINE;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.LINEPT;
import vavi.apps.np2kai2.struct.LIODRAW;
import vavi.apps.np2kai2.struct.LIOWORK;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._GLIO;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gline.c
 */
@SuppressWarnings("unused")
public final class Gline {

    private Gline() {}

    public static int gettileplanes(int lio) {
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) != 0) {
            return 1;
        }
        return (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_4BPP) != 0 ? 4 : 3;
    }

    public static int checktileleng(int lio, int leng) {
        int planes = 0;
        if (leng == 0) {
            return 1 == 0 ? 1 : 0;
        }
        planes = gettileplanes(lio);
        return Integer.compareUnsigned(leng, planes) >= 0 && Integer.remainderUnsigned(leng, planes) == 0 ? 1 : 0;
    }

    public static int divfloor_int(int num, int den) {
        int q = 0;
        int r = 0;
        q = num / den;
        r = num % den;
        if (r != 0 && (r < 0 ? 1 : 0) != (den < 0 ? 1 : 0)) {
            q--;
        }
        return q;
    }

    public static int clipcode(int lio, int x, int y) {
        int code = 0;
        code = 0;
        if (x < lds16(lio + _GLIO.draw + LIODRAW.x1)) {
            code |= 1;
        } else if (x > lds16(lio + _GLIO.draw + LIODRAW.x2)) {
            code |= 2;
        }
        if (y < lds16(lio + _GLIO.draw + LIODRAW.y1)) {
            code |= 4;
        } else if (y > lds16(lio + _GLIO.draw + LIODRAW.y2)) {
            code |= 8;
        }
        return code;
    }

    public static int clipline_directional_floor(int lio, int lp) {
        int x1 = 0;
        int y1 = 0;
        int x2 = 0;
        int y2 = 0;
        int code1 = 0;
        int code2 = 0;
        int code = 0;
        int dx = 0;
        int dy = 0;
        int i = 0;
        x1 = ld32(lp + LINEPT.x1);
        y1 = ld32(lp + LINEPT.y1);
        x2 = ld32(lp + LINEPT.x2);
        y2 = ld32(lp + LINEPT.y2);
        for (i = 0; i < 16; i++) {
            code1 = clipcode(lio, x1, y1);
            code2 = clipcode(lio, x2, y2);
            if ((code1 | code2) == 0) {
                st32(lp + LINEPT.x1, x1);
                st32(lp + LINEPT.y1, y1);
                st32(lp + LINEPT.x2, x2);
                st32(lp + LINEPT.y2, y2);
                return 1 == 1 ? 1 : 0;
            }
            if ((code1 & code2) != 0) {
                return 1 == 0 ? 1 : 0;
            }
            if (code1 != 0) {
                code = code1;
                dx = x2 - x1;
                dy = y2 - y1;
                if ((code & 1) != 0) {
                    if (dx == 0) {
                        return 1 == 0 ? 1 : 0;
                    }
                    y1 += divfloor_int(dy * (lds16(lio + _GLIO.draw + LIODRAW.x1) - x1), dx);
                    x1 = lds16(lio + _GLIO.draw + LIODRAW.x1);
                } else if ((code & 2) != 0) {
                    if (dx == 0) {
                        return 1 == 0 ? 1 : 0;
                    }
                    y1 += divfloor_int(dy * (lds16(lio + _GLIO.draw + LIODRAW.x2) - x1), dx);
                    x1 = lds16(lio + _GLIO.draw + LIODRAW.x2);
                } else if ((code & 4) != 0) {
                    if (dy == 0) {
                        return 1 == 0 ? 1 : 0;
                    }
                    x1 += divfloor_int(dx * (lds16(lio + _GLIO.draw + LIODRAW.y1) - y1), dy);
                    y1 = lds16(lio + _GLIO.draw + LIODRAW.y1);
                } else {
                    if (dy == 0) {
                        return 1 == 0 ? 1 : 0;
                    }
                    x1 += divfloor_int(dx * (lds16(lio + _GLIO.draw + LIODRAW.y2) - y1), dy);
                    y1 = lds16(lio + _GLIO.draw + LIODRAW.y2);
                }
            } else {
                code = code2;
                dx = x1 - x2;
                dy = y1 - y2;
                if ((code & 1) != 0) {
                    if (dx == 0) {
                        return 1 == 0 ? 1 : 0;
                    }
                    y2 += divfloor_int(dy * (lds16(lio + _GLIO.draw + LIODRAW.x1) - x2), dx);
                    x2 = lds16(lio + _GLIO.draw + LIODRAW.x1);
                } else if ((code & 2) != 0) {
                    if (dx == 0) {
                        return 1 == 0 ? 1 : 0;
                    }
                    y2 += divfloor_int(dy * (lds16(lio + _GLIO.draw + LIODRAW.x2) - x2), dx);
                    x2 = lds16(lio + _GLIO.draw + LIODRAW.x2);
                } else if ((code & 4) != 0) {
                    if (dy == 0) {
                        return 1 == 0 ? 1 : 0;
                    }
                    x2 += divfloor_int(dx * (lds16(lio + _GLIO.draw + LIODRAW.y1) - y2), dy);
                    y2 = lds16(lio + _GLIO.draw + LIODRAW.y1);
                } else {
                    if (dy == 0) {
                        return 1 == 0 ? 1 : 0;
                    }
                    x2 += divfloor_int(dx * (lds16(lio + _GLIO.draw + LIODRAW.y2) - y2), dy);
                    y2 = lds16(lio + _GLIO.draw + LIODRAW.y2);
                }
            }
        }
        return 1 == 0 ? 1 : 0;
    }

    public static void gline(int lio, int lp, int pat) {
        final int fp = enter(32);
        int x1 = 0;
        int y1 = 0;
        int x2 = 0;
        int y2 = 0;
        int swap = 0;
        int tmp = 0;
        int width = 0;
        int height = 0;
        int d1 = 0;
        int d2 = 0;
        L1: {
            x1 = ld32(lp + LINEPT.x1);
            y1 = ld32(lp + LINEPT.y1);
            x2 = ld32(lp + LINEPT.x2);
            y2 = ld32(lp + LINEPT.y2);
            // �т�[�ۂ����
            swap = 0;
            if (x1 > x2) {
                final int clp = fp + 0;
                copy(clp, lp, LINEPT.SIZEOF);
                if (clipline_directional_floor(lio, clp) == 0) {
                    leave(fp + 32);
                    return;
                }
                x1 = ld32(clp + LINEPT.x1);
                y1 = ld32(clp + LINEPT.y1);
                x2 = ld32(clp + LINEPT.x2);
                y2 = ld32(clp + LINEPT.y2);
                break L1;
            }
            if (x1 > lds16(lio + _GLIO.draw + LIODRAW.x2) || x2 < lds16(lio + _GLIO.draw + LIODRAW.x1)) {
                leave(fp + 32);
                return;
            }
            width = x2 - x1;
            height = y2 - y1;
            d1 = lds16(lio + _GLIO.draw + LIODRAW.x1) - x1;
            d2 = x2 - lds16(lio + _GLIO.draw + LIODRAW.x2);
            if (d1 > 0) {
                x1 = lds16(lio + _GLIO.draw + LIODRAW.x1);
                y1 += height * d1 * 2 / width + 1 >> 1;
            }
            if (d2 > 0) {
                x2 = lds16(lio + _GLIO.draw + LIODRAW.x2);
                y2 -= height * d2 * 2 / width + 1 >> 1;
            }
            if (swap != 0) {
                tmp = x1;
                x1 = x2;
                x2 = tmp;
                tmp = y1;
                y1 = y2;
                y2 = tmp;
            }
            swap = 0;
            if (y1 > y2) {
                tmp = x1;
                x1 = x2;
                x2 = tmp;
                tmp = y1;
                y1 = y2;
                y2 = tmp;
            }
            if (y1 > lds16(lio + _GLIO.draw + LIODRAW.y2) || y2 < lds16(lio + _GLIO.draw + LIODRAW.y1)) {
                leave(fp + 32);
                return;
            }
            width = x2 - x1;
            height = y2 - y1;
            d1 = lds16(lio + _GLIO.draw + LIODRAW.y1) - y1;
            d2 = y2 - lds16(lio + _GLIO.draw + LIODRAW.y2);
            if (d1 > 0) {
                y1 = lds16(lio + _GLIO.draw + LIODRAW.y1);
                x1 += width * d1 * 2 / height + 1 >> 1;
            }
            if (d2 > 0) {
                y2 = lds16(lio + _GLIO.draw + LIODRAW.y2);
                x2 -= width * d2 * 2 / height + 1 >> 1;
            }
            if (swap != 0) {
                tmp = x1;
                x1 = x2;
                x2 = tmp;
                tmp = y1;
                y1 = y2;
                y2 = tmp;
            }
        }
        // �i�񂾋����v�Z
        d1 = x1 - ld32(lp + LINEPT.x1);
        if (d1 < 0) {
            d1 = 0 - d1;
        }
        d2 = y1 - ld32(lp + LINEPT.y1);
        if (d2 < 0) {
            d2 = 0 - d2;
        }
        d1 = (d1 > d2 ? d1 : d2) & 15;
        pat = (pat >> d1 | pat << 16 - d1) & 0xffff;
        {
            int dx = 0;
            int dy = 0;
            int sx = 0;
            int sy = 0;
            int err = 0;
            int e2 = 0;
            int lpat = 0;
            dx = x2 - x1;
            if (dx < 0) {
                dx = -dx;
            }
            dy = y2 - y1;
            if (dy < 0) {
                dy = -dy;
            }
            sx = x1 < x2 ? 1 : -1;
            sy = y1 < y2 ? 1 : -1;
            err = dx - dy;
            lpat = pat;
            for (; ; ) {
                if ((lpat & 1) != 0) {
                    Lio.lio_pset(lio, (short) x1, (short) y1, ldu8(lp + LINEPT.pal));
                }
                lpat = (lpat >> 1 | lpat << 15) & 0xffff;
                if (x1 == x2 && y1 == y2) {
                    break;
                }
                e2 = err << 1;
                if (e2 > -dy) {
                    err -= dy;
                    x1 += sx;
                }
                if (e2 < dx) {
                    err += dx;
                    y1 += sy;
                }
            }
        }
        leave(fp + 32);
    }

    public static void glineb(int lio, int lp, int pat) {
        final int fp = enter(32);
        final int lpt = fp + 0;
        copy(lpt, lp, LINEPT.SIZEOF);
        st32(lpt + LINEPT.y2, ld32(lp + LINEPT.y1));
        gline(lio, lpt, pat);
        st32(lpt + LINEPT.y2, ld32(lp + LINEPT.y2));
        st32(lpt + LINEPT.x2, ld32(lp + LINEPT.x1));
        gline(lio, lpt, pat);
        st32(lpt + LINEPT.x2, ld32(lp + LINEPT.x2));
        st32(lpt + LINEPT.x1, ld32(lp + LINEPT.x2));
        gline(lio, lpt, pat);
        st32(lpt + LINEPT.x1, ld32(lp + LINEPT.x1));
        st32(lpt + LINEPT.y1, ld32(lp + LINEPT.y2));
        gline(lio, lpt, pat);
        st32(lpt + LINEPT.y1, ld32(lp + LINEPT.y1));
        leave(fp + 32);
    }

    public static int gbox_tilepal(int lio, int tile, int leng, int x, int y, int planes) {
        int row = 0;
        int idx = 0;
        int pl = 0;
        int bit = 0;
        int pal = 0;
        row = Integer.remainderUnsigned((y - lds16(lio + _GLIO.draw + LIODRAW.y1)) * planes, leng);
        bit = 0x80 >> (x - lds16(lio + _GLIO.draw + LIODRAW.x1) & 7);
        pal = 0;
        for (pl = 0; Integer.compareUnsigned(pl, planes) < 0; pl++) {
            idx = row + pl;
            if (Integer.compareUnsigned(idx, leng) >= 0) {
                idx -= leng;
            }
            if ((ldu8(tile + idx) & bit) != 0) {
                pal = pal | 1 << pl & 0xff;
            }
        }
        return pal;
    }

    public static void gbox(int lio, int lp, int tile, int leng) {
        int x1 = 0;
        int y1 = 0;
        int x2 = 0;
        int y2 = 0;
        int tmp = 0;
        int x = 0;
        int planes = 0;
        int pal = 0;
        x1 = ld32(lp + LINEPT.x1);
        y1 = ld32(lp + LINEPT.y1);
        x2 = ld32(lp + LINEPT.x2);
        y2 = ld32(lp + LINEPT.y2);
        if (x1 > x2) {
            tmp = x1;
            x1 = x2;
            x2 = tmp;
        }
        if (y1 > y2) {
            tmp = y1;
            y1 = y2;
            y2 = tmp;
        }
        if (x1 > lds16(lio + _GLIO.draw + LIODRAW.x2) || x2 < lds16(lio + _GLIO.draw + LIODRAW.x1) || y1 > lds16(lio + _GLIO.draw + LIODRAW.y2) || y2 < lds16(lio + _GLIO.draw + LIODRAW.y1)) {
            return;
        }
        x1 = x1 > lds16(lio + _GLIO.draw + LIODRAW.x1) ? x1 : lds16(lio + _GLIO.draw + LIODRAW.x1);
        y1 = y1 > lds16(lio + _GLIO.draw + LIODRAW.y1) ? y1 : lds16(lio + _GLIO.draw + LIODRAW.y1);
        x2 = x2 < lds16(lio + _GLIO.draw + LIODRAW.x2) ? x2 : lds16(lio + _GLIO.draw + LIODRAW.x2);
        y2 = y2 < lds16(lio + _GLIO.draw + LIODRAW.y2) ? y2 : lds16(lio + _GLIO.draw + LIODRAW.y2);
        if (leng == 0) {
            while (y1 <= y2) {
                Lio.lio_line(lio, (short) x1, (short) x2, (short) y1, ldu8(lp + LINEPT.pal));
                y1++;
            }
            return;
        }
        planes = gettileplanes(lio);
        while (y1 <= y2) {
            for (x = x1; x <= x2; x++) {
                pal = gbox_tilepal(lio, tile, leng, x, y1, planes);
                Lio.lio_pset(lio, (short) x, (short) y1, pal);
            }
            y1++;
        }
    }

    /**
     * ---- CLS
     */
    public static int lio_gcls(int lio) {
        final int fp = enter(32);
        final int lp = fp + 0;
        Lio.lio_updatedraw(lio);
        st32(lp + LINEPT.x1, lds16(lio + _GLIO.draw + LIODRAW.x1));
        st32(lp + LINEPT.y1, lds16(lio + _GLIO.draw + LIODRAW.y1));
        st32(lp + LINEPT.x2, lds16(lio + _GLIO.draw + LIODRAW.x2));
        st32(lp + LINEPT.y2, lds16(lio + _GLIO.draw + LIODRAW.y2));
        st8(lp + LINEPT.pal, ldu8(lio + _GLIO.work + LIOWORK.bgcolor));
        gbox(lio, lp, 0, 0);
        leave(fp + 32);
        return Lio_h.LIO_SUCCESS;
    }

    public static int lio_gline(int lio) {
        final int fp = enter(304);
        final int dat = fp + 0;
        final int lp = fp + 20;
        int pat = 0;
        int leng = 0;
        final int tile = fp + 40;
        L1: {
            // UINT	lengmin;
            Lio.lio_updatedraw(lio);
            Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GLINE.SIZEOF);
            st32(lp + LINEPT.x1, (short) (ldu8(dat + GLINE.x1) | ldu8(dat + GLINE.x1 + 1) << 8));
            st32(lp + LINEPT.y1, (short) (ldu8(dat + GLINE.y1) | ldu8(dat + GLINE.y1 + 1) << 8));
            st32(lp + LINEPT.x2, (short) (ldu8(dat + GLINE.x2) | ldu8(dat + GLINE.x2 + 1) << 8));
            st32(lp + LINEPT.y2, (short) (ldu8(dat + GLINE.y2) | ldu8(dat + GLINE.y2 + 1) << 8));
            if (ldu8(dat + GLINE.pal) == 0xff) {
                st8(dat + GLINE.pal, ldu8(lio + _GLIO.work + LIOWORK.fgcolor));
            }
            if (ldu8(dat + GLINE.pal) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax) || ldu8(dat + GLINE.sw) > 2) {
                break L1;
            }
            pat = 0xffff;
            if (ldu8(dat + GLINE.type) < 2) {
                // sw=2�i�^�C���p�^�[���j�͓h��Ԃ��̎��̂ݗL��
                if (ldu8(dat + GLINE.sw) == 2) {
                    break L1;
                }
                if (ldu8(dat + GLINE.sw) == 1) {
                    pat = (ldu8(Gdc_sub.gdcbitreverse + (ldu8(dat + GLINE.style) & 0xff)) << 8) + ldu8(Gdc_sub.gdcbitreverse + (ldu8(dat + GLINE.style + 1) & 0xff));
                }
                st8(lp + LINEPT.pal, ldu8(dat + GLINE.pal));
                if (ldu8(dat + GLINE.type) == 0) {
                    gline(lio, lp, pat);
                } else {
                    glineb(lio, lp, pat);
                }
            } else if (ldu8(dat + GLINE.type) == 2) {
                leng = 0;
                if (ldu8(dat + GLINE.sw) == 2) {
                    leng = ldu8(dat + GLINE.patleng);
                    if (checktileleng(lio, leng) == 0) {
                        break L1;
                    }
                    Cpumem.memr_reads(ldu8(dat + GLINE.seg) | ldu8(dat + GLINE.seg + 1) << 8, ldu8(dat + GLINE.off) | ldu8(dat + GLINE.off + 1) << 8, tile, leng);
                }
                if (ldu8(dat + GLINE.sw) != 1) {
                    st8(lp + LINEPT.pal, ldu8(dat + GLINE.pal));
                    gbox(lio, lp, tile, leng);
                } else {
                    if (ldu8(dat + GLINE.style) == 0xff) {
                        st8(dat + GLINE.style, ldu8(lio + _GLIO.work + LIOWORK.fgcolor));
                        if (ldu8(dat + GLINE.style) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
                            st8(dat + GLINE.style, ldu8(dat + GLINE.style) & (ldu8(lio + _GLIO.draw + LIODRAW.palmax) - 1 & 0xff));
                        }
                        st8(lp + LINEPT.pal, ldu8(dat + GLINE.style));
                        gbox(lio, lp, tile, leng);
                    } else {
                        if (ldu8(dat + GLINE.style) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
                            break L1;
                        }
                        st8(lp + LINEPT.pal, ldu8(dat + GLINE.style));
                        gbox(lio, lp, tile, leng);
                        st8(lp + LINEPT.pal, ldu8(dat + GLINE.pal));
                        glineb(lio, lp, 0xffff);
                    }
                }
            } else {
                break L1;
            }
            leave(fp + 304);
            return Lio_h.LIO_SUCCESS;
        }
        leave(fp + 304);
        return Lio_h.LIO_ILLEGALFUNC;
    }
}

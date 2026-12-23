// ported from np2kai: io/gdc_sub.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.GDCVECT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.VECTDIR;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCDATA;
import vavi.apps.np2kai2.struct._GDCPSET;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gdc_sub.c
 */
@SuppressWarnings("unused")
public final class Gdc_sub {

    private Gdc_sub() {}

    public static final int RT_MULBIT = 15;
    public static final int RT_TABLEBIT = 12;
    public static final int RT_TABLEMAX = 4096;

    public static final int gdc_rt = alloc(8194, 4);
    public static final int gdcplaneseg = alloc(16, 4);
    public static final int vectdir = alloc(16 * VECTDIR.SIZEOF, 4);
    public static final int gdcbitreverse = alloc(256, 4);

    public static final int fp_gdcslavewait = fn((Fn.V_I) Gdc_sub::gdcslavewait);
    public static final int fp_gdcsub_vectc = fn((Fn.V_IIII) Gdc_sub::gdcsub_vectc);
    public static final int fp_gdcsub_vectl = fn((Fn.V_IIII) Gdc_sub::gdcsub_vectl);
    public static final int fp_gdcsub_vectr = fn((Fn.V_IIII) Gdc_sub::gdcsub_vectr);

    /** initial values of the static data */
    public static void init_() {
        init32(gdcplaneseg, 0x0e0000, 0x0a8000, 0x0b0000, 0x0b8000);
        st16(vectdir + VECTDIR.y, 1);
        st16(vectdir + VECTDIR.x2, 1);
        st16(vectdir + 1 * VECTDIR.SIZEOF + VECTDIR.x, 1);
        st16(vectdir + 1 * VECTDIR.SIZEOF + VECTDIR.y, 1);
        st16(vectdir + 1 * VECTDIR.SIZEOF + VECTDIR.x2, 1);
        st16(vectdir + 1 * VECTDIR.SIZEOF + VECTDIR.y2, -1);
        st16(vectdir + 2 * VECTDIR.SIZEOF + VECTDIR.x, 1);
        st16(vectdir + 2 * VECTDIR.SIZEOF + VECTDIR.y2, -1);
        st16(vectdir + 3 * VECTDIR.SIZEOF + VECTDIR.x, 1);
        st16(vectdir + 3 * VECTDIR.SIZEOF + VECTDIR.y, -1);
        st16(vectdir + 3 * VECTDIR.SIZEOF + VECTDIR.x2, -1);
        st16(vectdir + 3 * VECTDIR.SIZEOF + VECTDIR.y2, -1);
        st16(vectdir + 4 * VECTDIR.SIZEOF + VECTDIR.y, -1);
        st16(vectdir + 4 * VECTDIR.SIZEOF + VECTDIR.x2, -1);
        st16(vectdir + 5 * VECTDIR.SIZEOF + VECTDIR.x, -1);
        st16(vectdir + 5 * VECTDIR.SIZEOF + VECTDIR.y, -1);
        st16(vectdir + 5 * VECTDIR.SIZEOF + VECTDIR.x2, -1);
        st16(vectdir + 5 * VECTDIR.SIZEOF + VECTDIR.y2, 1);
        st16(vectdir + 6 * VECTDIR.SIZEOF + VECTDIR.x, -1);
        st16(vectdir + 6 * VECTDIR.SIZEOF + VECTDIR.y2, 1);
        st16(vectdir + 7 * VECTDIR.SIZEOF + VECTDIR.x, -1);
        st16(vectdir + 7 * VECTDIR.SIZEOF + VECTDIR.y, 1);
        st16(vectdir + 7 * VECTDIR.SIZEOF + VECTDIR.x2, 1);
        st16(vectdir + 7 * VECTDIR.SIZEOF + VECTDIR.y2, 1);
        st16(vectdir + 8 * VECTDIR.SIZEOF + VECTDIR.y, 1);
        st16(vectdir + 8 * VECTDIR.SIZEOF + VECTDIR.x2, 1);
        st16(vectdir + 8 * VECTDIR.SIZEOF + VECTDIR.y2, 1);
        st16(vectdir + 9 * VECTDIR.SIZEOF + VECTDIR.x, 1);
        st16(vectdir + 9 * VECTDIR.SIZEOF + VECTDIR.y, 1);
        st16(vectdir + 9 * VECTDIR.SIZEOF + VECTDIR.x2, 1);
        st16(vectdir + 10 * VECTDIR.SIZEOF + VECTDIR.x, 1);
        st16(vectdir + 10 * VECTDIR.SIZEOF + VECTDIR.x2, 1);
        st16(vectdir + 10 * VECTDIR.SIZEOF + VECTDIR.y2, -1);
        st16(vectdir + 11 * VECTDIR.SIZEOF + VECTDIR.x, 1);
        st16(vectdir + 11 * VECTDIR.SIZEOF + VECTDIR.y, -1);
        st16(vectdir + 11 * VECTDIR.SIZEOF + VECTDIR.y2, -1);
        st16(vectdir + 12 * VECTDIR.SIZEOF + VECTDIR.y, -1);
        st16(vectdir + 12 * VECTDIR.SIZEOF + VECTDIR.x2, -1);
        st16(vectdir + 12 * VECTDIR.SIZEOF + VECTDIR.y2, -1);
        st16(vectdir + 13 * VECTDIR.SIZEOF + VECTDIR.x, -1);
        st16(vectdir + 13 * VECTDIR.SIZEOF + VECTDIR.y, -1);
        st16(vectdir + 13 * VECTDIR.SIZEOF + VECTDIR.x2, -1);
        st16(vectdir + 14 * VECTDIR.SIZEOF + VECTDIR.x, -1);
        st16(vectdir + 14 * VECTDIR.SIZEOF + VECTDIR.x2, -1);
        st16(vectdir + 14 * VECTDIR.SIZEOF + VECTDIR.y2, 1);
        st16(vectdir + 15 * VECTDIR.SIZEOF + VECTDIR.x, -1);
        st16(vectdir + 15 * VECTDIR.SIZEOF + VECTDIR.y, 1);
        st16(vectdir + 15 * VECTDIR.SIZEOF + VECTDIR.y2, 1);
        init8(gdcbitreverse,
                0x00, 0x80, 0x40, 0xc0, 0x20, 0xa0, 0x60, 0xe0, 0x10, 0x90, 0x50, 0xd0, 0x30, 0xb0, 0x70, 0xf0,
                0x08, 0x88, 0x48, 0xc8, 0x28, 0xa8, 0x68, 0xe8, 0x18, 0x98, 0x58, 0xd8, 0x38, 0xb8, 0x78, 0xf8,
                0x04, 0x84, 0x44, 0xc4, 0x24, 0xa4, 0x64, 0xe4, 0x14, 0x94, 0x54, 0xd4, 0x34, 0xb4, 0x74, 0xf4,
                0x0c, 0x8c, 0x4c, 0xcc, 0x2c, 0xac, 0x6c, 0xec, 0x1c, 0x9c, 0x5c, 0xdc, 0x3c, 0xbc, 0x7c, 0xfc,
                0x02, 0x82, 0x42, 0xc2, 0x22, 0xa2, 0x62, 0xe2, 0x12, 0x92, 0x52, 0xd2, 0x32, 0xb2, 0x72, 0xf2,
                0x0a, 0x8a, 0x4a, 0xca, 0x2a, 0xaa, 0x6a, 0xea, 0x1a, 0x9a, 0x5a, 0xda, 0x3a, 0xba, 0x7a, 0xfa,
                0x06, 0x86, 0x46, 0xc6, 0x26, 0xa6, 0x66, 0xe6, 0x16, 0x96, 0x56, 0xd6, 0x36, 0xb6, 0x76, 0xf6,
                0x0e, 0x8e, 0x4e, 0xce, 0x2e, 0xae, 0x6e, 0xee, 0x1e, 0x9e, 0x5e, 0xde, 0x3e, 0xbe, 0x7e, 0xfe,
                0x01, 0x81, 0x41, 0xc1, 0x21, 0xa1, 0x61, 0xe1, 0x11, 0x91, 0x51, 0xd1, 0x31, 0xb1, 0x71, 0xf1,
                0x09, 0x89, 0x49, 0xc9, 0x29, 0xa9, 0x69, 0xe9, 0x19, 0x99, 0x59, 0xd9, 0x39, 0xb9, 0x79, 0xf9,
                0x05, 0x85, 0x45, 0xc5, 0x25, 0xa5, 0x65, 0xe5, 0x15, 0x95, 0x55, 0xd5, 0x35, 0xb5, 0x75, 0xf5,
                0x0d, 0x8d, 0x4d, 0xcd, 0x2d, 0xad, 0x6d, 0xed, 0x1d, 0x9d, 0x5d, 0xdd, 0x3d, 0xbd, 0x7d, 0xfd,
                0x03, 0x83, 0x43, 0xc3, 0x23, 0xa3, 0x63, 0xe3, 0x13, 0x93, 0x53, 0xd3, 0x33, 0xb3, 0x73, 0xf3,
                0x0b, 0x8b, 0x4b, 0xcb, 0x2b, 0xab, 0x6b, 0xeb, 0x1b, 0x9b, 0x5b, 0xdb, 0x3b, 0xbb, 0x7b, 0xfb,
                0x07, 0x87, 0x47, 0xc7, 0x27, 0xa7, 0x67, 0xe7, 0x17, 0x97, 0x57, 0xd7, 0x37, 0xb7, 0x77, 0xf7,
                0x0f, 0x8f, 0x4f, 0xcf, 0x2f, 0xaf, 0x6f, 0xef, 0x1f, 0x9f, 0x5f, 0xdf, 0x3f, 0xbf, 0x7f, 0xff);
    }

    public static void gdcsub_initialize() {
        int i = 0;
        for (i = 0; i <= RT_TABLEMAX; i++) {
            st16(gdc_rt + i * 2, (int) ((double) (1 << RT_MULBIT) * ((double) 1 - Libc.sqrt((double) 1 - Libc.pow(0.70710678118654 * (double) i / (double) RT_TABLEMAX, (double) 2)))) & 0xffff);
        }
    }

    public static void gdcslavewait(int item) {
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            st8(Iocore.gdc + _GDC.s_drawing, 0);
        }
    }

    public static void gdcsub_setslavewait(int wait_) {
        int clk = 0;
        clk = Nevent.nevent_getremain(Nevent_h.NEVENT_GDCSLAVE);
        if (clk < 0) {
            clk = 0;
        }
        st8(Iocore.gdc + _GDC.s_drawing, 8);
        // GDC DRAWING!
        Nevent.nevent_set(Nevent_h.NEVENT_GDCSLAVE, clk + wait_, fp_gdcslavewait, Nevent_h.NEVENT_ABSOLUTE);
    }

    public static void calc_gdcslavewait(int dots) {
        int clk = 0;
        clk = dots;
        if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0) {
            clk *= 22464;
        } else {
            clk *= 27648;
        }
        clk = clk * ld32(Pccore.pccore + PCCORE.multiple);
        clk /= 15625;
        clk = clk + 30 * ld32(Pccore.pccore + PCCORE.multiple);
        gdcsub_setslavewait(clk);
    }

    public static void gdcsub_setvectl(int vect, int xx1, int yy1, int xx2, int yy2) {
        int ope = 0;
        int dy = 0;
        int dx = 0;
        int tmp = 0;
        ope = 0;
        dy = yy2 - yy1;
        if (dy < 0) {
            dy = 0 - dy;
        }
        dx = xx2 - xx1;
        if (dx == 0) {
            if (yy1 <= yy2) {
                ope = 7;
            } else {
                ope = 3;
            }
        } else {
            if (dx > 0) {
                if (yy1 >= yy2) {
                    ope += 2;
                }
            } else {
                dx = 0 - dx;
                ope += 4;
                if (yy1 <= yy2) {
                    ope += 2;
                }
            }
            if ((ope & 2) != 0) {
                if (dx <= dy) {
                    ope += 1;
                }
            } else {
                if (dx >= dy) {
                    ope += 1;
                }
            }
        }
        if ((ope + 1 & 2) == 0) {
            tmp = dx;
            dx = dy;
            dy = tmp;
        }
        st8(vect + GDCVECT.ope, ope + 0x08 & 0xff);
        st8(vect + GDCVECT.DC, dx & 0xffff & 0xff);
        st8(vect + GDCVECT.DC + 1, (dx & 0xffff) >> 8);
        dy = dy * 2;
        st8(vect + GDCVECT.D1, dy & 0xffff & 0xff);
        st8(vect + GDCVECT.D1 + 1, (dy & 0xffff) >> 8);
        dy -= dx;
        st8(vect + GDCVECT.D, dy & 0xffff & 0xff);
        st8(vect + GDCVECT.D + 1, (dy & 0xffff) >> 8);
        dy -= dx;
        st8(vect + GDCVECT.D2, dy & 0xffff & 0xff);
        st8(vect + GDCVECT.D2 + 1, (dy & 0xffff) >> 8);
    }

    public static void gdcsub_vect0(int csrw, int vect, int pat, int ope) {
    }

    public static void gdcsub_vectp(int csrw, int vect, int pat, int ope) {
        final int fp = enter(32);
        final int pset = fp + 0;
        Gdc_pset.gdcpset_prepare(pset, csrw, pat, ope);
        Gdc_pset.gdcpset(pset, ldu16(pset + _GDCPSET.x), ldu16(pset + _GDCPSET.y));
        calc_gdcslavewait(ld32(pset + _GDCPSET.dots));
        leave(fp + 32);
    }

    public static void gdcsub_vectl(int csrw, int vect, int pat, int ope) {
        final int fp = enter(32);
        final int pset = fp + 0;
        int dc = 0;
        int x = 0;
        int y = 0;
        int i = 0;
        int step = 0;
        int d1 = 0;
        Gdc_pset.gdcpset_prepare(pset, csrw, pat, ope);
        dc = (ldu8(vect + GDCVECT.DC) | ldu8(vect + GDCVECT.DC + 1) << 8) & 0x3fff;
        if (dc == 0) {
            Gdc_pset.gdcpset(pset, ldu16(pset + _GDCPSET.x), ldu16(pset + _GDCPSET.y));
        } else {
            x = ldu16(pset + _GDCPSET.x);
            y = ldu16(pset + _GDCPSET.y);
            d1 = ldu8(vect + GDCVECT.D1) | ldu8(vect + GDCVECT.D1 + 1) << 8;
            switch (ldu8(vect + GDCVECT.ope) & 7) {
            case 0:
                for (i = 0; Integer.compareUnsigned(i, dc) <= 0; i++) {
                    step = Integer.divideUnsigned(d1 * i, dc) + 1 >>> 1 & 0xffff;
                    Gdc_pset.gdcpset(pset, x + step & 0xffff, first(y, y = y + 1 & 0xffff));
                }
                break;
            case 1:
                for (i = 0; Integer.compareUnsigned(i, dc) <= 0; i++) {
                    step = Integer.divideUnsigned(d1 * i, dc) + 1 >>> 1 & 0xffff;
                    Gdc_pset.gdcpset(pset, first(x, x = x + 1 & 0xffff), y + step & 0xffff);
                }
                break;
            case 2:
                for (i = 0; Integer.compareUnsigned(i, dc) <= 0; i++) {
                    step = Integer.divideUnsigned(d1 * i, dc) + 1 >>> 1 & 0xffff;
                    Gdc_pset.gdcpset(pset, first(x, x = x + 1 & 0xffff), y - step & 0xffff);
                }
                break;
            case 3:
                for (i = 0; Integer.compareUnsigned(i, dc) <= 0; i++) {
                    step = Integer.divideUnsigned(d1 * i, dc) + 1 >>> 1 & 0xffff;
                    Gdc_pset.gdcpset(pset, x + step & 0xffff, first(y, y = y - 1 & 0xffff));
                }
                break;
            case 4:
                for (i = 0; Integer.compareUnsigned(i, dc) <= 0; i++) {
                    step = Integer.divideUnsigned(d1 * i, dc) + 1 >>> 1 & 0xffff;
                    Gdc_pset.gdcpset(pset, x - step & 0xffff, first(y, y = y - 1 & 0xffff));
                }
                break;
            case 5:
                for (i = 0; Integer.compareUnsigned(i, dc) <= 0; i++) {
                    step = Integer.divideUnsigned(d1 * i, dc) + 1 >>> 1 & 0xffff;
                    Gdc_pset.gdcpset(pset, first(x, x = x - 1 & 0xffff), y - step & 0xffff);
                }
                break;
            case 6:
                for (i = 0; Integer.compareUnsigned(i, dc) <= 0; i++) {
                    step = Integer.divideUnsigned(d1 * i, dc) + 1 >>> 1 & 0xffff;
                    Gdc_pset.gdcpset(pset, first(x, x = x - 1 & 0xffff), y + step & 0xffff);
                }
                break;
            case 7:
                for (i = 0; Integer.compareUnsigned(i, dc) <= 0; i++) {
                    step = Integer.divideUnsigned(d1 * i, dc) + 1 >>> 1 & 0xffff;
                    Gdc_pset.gdcpset(pset, x - step & 0xffff, first(y, y = y + 1 & 0xffff));
                }
                break;
            }
        }
        calc_gdcslavewait(ld32(pset + _GDCPSET.dots));
        leave(fp + 32);
    }

    public static void gdcsub_vectt(int csrw, int vect, int pat, int ope) {
        final int fp = enter(32);
        final int pset = fp + 0;
        int multiple = 0;
        int sx = 0;
        int dir = 0;
        int muly = 0;
        int cx = 0;
        int cy = 0;
        int xrem = 0;
        int mulx = 0;
        if ((ldu8(vect + GDCVECT.ope) & 0x80) != 0) {
            // SL
            pat = (ldu8(gdcbitreverse + (pat & 0xff)) << 8) + ldu8(gdcbitreverse + (pat >> 8 & 0xff));
        }
        Gdc_pset.gdcpset_prepare(pset, csrw, 0xffff, ope);
        multiple = (ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_ZOOM) & 15) + 1;
        sx = ldu8(vect + GDCVECT.D) | ldu8(vect + GDCVECT.D + 1) << 8;
        sx = (sx - 1 & 0x3fff) + 1;
        if (Integer.compareUnsigned(sx, 768) >= 0) {
            sx = 768;
        }
        dir = vectdir + (ldu8(vect + GDCVECT.ope) & 7) * VECTDIR.SIZEOF;
        muly = multiple;
        while (first(muly, muly = muly - 1 & 0xff) != 0) {
            cx = ldu16(pset + _GDCPSET.x);
            cy = ldu16(pset + _GDCPSET.y);
            xrem = sx;
            while (xrem-- != 0) {
                mulx = multiple;
                if ((pat & 1) != 0) {
                    pat = pat >> 1;
                    pat = pat | 0x8000;
                    while (first(mulx, mulx = mulx - 1 & 0xff) != 0) {
                        Gdc_pset.gdcpset(pset, cx, cy);
                        cx = cx + lds16(dir + VECTDIR.x) & 0xffff;
                        cy = cy + lds16(dir + VECTDIR.y) & 0xffff;
                    }
                } else {
                    pat = pat >> 1;
                    while (first(mulx, mulx = mulx - 1 & 0xff) != 0) {
                        cx = cx + lds16(dir + VECTDIR.x) & 0xffff;
                        cy = cy + lds16(dir + VECTDIR.y) & 0xffff;
                    }
                }
            }
            st16(pset + _GDCPSET.x, ldu16(pset + _GDCPSET.x) + lds16(dir + VECTDIR.x2) & 0xffff);
            st16(pset + _GDCPSET.y, ldu16(pset + _GDCPSET.y) + lds16(dir + VECTDIR.y2) & 0xffff);
        }
        calc_gdcslavewait(ld32(pset + _GDCPSET.dots));
        leave(fp + 32);
    }

    public static void gdcsub_vectc(int csrw, int vect, int pat, int ope) {
        final int fp = enter(32);
        final int pset = fp + 0;
        int r = 0;
        int m = 0;
        int i = 0;
        int t = 0;
        int x = 0;
        int y = 0;
        int s = 0;
        Gdc_pset.gdcpset_prepare(pset, csrw, pat, ope);
        r = (ldu8(vect + GDCVECT.D) | ldu8(vect + GDCVECT.D + 1) << 8) & 0x3fff;
        m = Integer.divideUnsigned(r * 10000 + 14141, 14142);
        if (m == 0) {
            Gdc_pset.gdcpset(pset, ldu16(pset + _GDCPSET.x), ldu16(pset + _GDCPSET.y));
        } else {
            i = (ldu8(vect + GDCVECT.DM) | ldu8(vect + GDCVECT.DM + 1) << 8) & 0x3fff;
            t = (ldu8(vect + GDCVECT.DC) | ldu8(vect + GDCVECT.DC + 1) << 8) & 0x3fff;
            x = ldu16(pset + _GDCPSET.x);
            y = ldu16(pset + _GDCPSET.y);
            if (Integer.compareUnsigned(t, m) > 0) {
                t = m;
            }
            switch (ldu8(vect + GDCVECT.ope) & 7) {
            case 0:
                for (; Integer.compareUnsigned(i, t) <= 0; i++) {
                    s = ldu16(gdc_rt + Integer.divideUnsigned(i << RT_TABLEBIT, m) * 2) * r;
                    s = s + (1 << RT_MULBIT - 1) >>> RT_MULBIT;
                    Gdc_pset.gdcpset(pset, x + s & 0xffff, y + i & 0xffff);
                }
                break;
            case 1:
                for (; Integer.compareUnsigned(i, t) <= 0; i++) {
                    s = ldu16(gdc_rt + Integer.divideUnsigned(i << RT_TABLEBIT, m) * 2) * r;
                    s = s + (1 << RT_MULBIT - 1) >>> RT_MULBIT;
                    Gdc_pset.gdcpset(pset, x + i & 0xffff, y + s & 0xffff);
                }
                break;
            case 2:
                for (; Integer.compareUnsigned(i, t) <= 0; i++) {
                    s = ldu16(gdc_rt + Integer.divideUnsigned(i << RT_TABLEBIT, m) * 2) * r;
                    s = s + (1 << RT_MULBIT - 1) >>> RT_MULBIT;
                    Gdc_pset.gdcpset(pset, x + i & 0xffff, y - s & 0xffff);
                }
                break;
            case 3:
                for (; Integer.compareUnsigned(i, t) <= 0; i++) {
                    s = ldu16(gdc_rt + Integer.divideUnsigned(i << RT_TABLEBIT, m) * 2) * r;
                    s = s + (1 << RT_MULBIT - 1) >>> RT_MULBIT;
                    Gdc_pset.gdcpset(pset, x + s & 0xffff, y - i & 0xffff);
                }
                break;
            case 4:
                for (; Integer.compareUnsigned(i, t) <= 0; i++) {
                    s = ldu16(gdc_rt + Integer.divideUnsigned(i << RT_TABLEBIT, m) * 2) * r;
                    s = s + (1 << RT_MULBIT - 1) >>> RT_MULBIT;
                    Gdc_pset.gdcpset(pset, x - s & 0xffff, y - i & 0xffff);
                }
                break;
            case 5:
                for (; Integer.compareUnsigned(i, t) <= 0; i++) {
                    s = ldu16(gdc_rt + Integer.divideUnsigned(i << RT_TABLEBIT, m) * 2) * r;
                    s = s + (1 << RT_MULBIT - 1) >>> RT_MULBIT;
                    Gdc_pset.gdcpset(pset, x - i & 0xffff, y - s & 0xffff);
                }
                break;
            case 6:
                for (; Integer.compareUnsigned(i, t) <= 0; i++) {
                    s = ldu16(gdc_rt + Integer.divideUnsigned(i << RT_TABLEBIT, m) * 2) * r;
                    s = s + (1 << RT_MULBIT - 1) >>> RT_MULBIT;
                    Gdc_pset.gdcpset(pset, x - i & 0xffff, y + s & 0xffff);
                }
                break;
            case 7:
                for (; Integer.compareUnsigned(i, t) <= 0; i++) {
                    s = ldu16(gdc_rt + Integer.divideUnsigned(i << RT_TABLEBIT, m) * 2) * r;
                    s = s + (1 << RT_MULBIT - 1) >>> RT_MULBIT;
                    Gdc_pset.gdcpset(pset, x - s & 0xffff, y + i & 0xffff);
                }
                break;
            }
        }
        calc_gdcslavewait(ld32(pset + _GDCPSET.dots));
        leave(fp + 32);
    }

    public static void gdcsub_vectr(int csrw, int vect, int pat, int ope) {
        final int fp = enter(32);
        final int pset = fp + 0;
        int d = 0;
        int d2 = 0;
        int x = 0;
        int y = 0;
        int i = 0;
        int dir = 0;
        Gdc_pset.gdcpset_prepare(pset, csrw, pat, ope);
        d = (ldu8(vect + GDCVECT.D) | ldu8(vect + GDCVECT.D + 1) << 8) & 0x3fff;
        d2 = (ldu8(vect + GDCVECT.D2) | ldu8(vect + GDCVECT.D2 + 1) << 8) & 0x3fff;
        x = ldu16(pset + _GDCPSET.x);
        y = ldu16(pset + _GDCPSET.y);
        dir = vectdir + (ldu8(vect + GDCVECT.ope) & 7) * VECTDIR.SIZEOF;
        for (i = 0; Integer.compareUnsigned(i, d) < 0; i++) {
            Gdc_pset.gdcpset(pset, x, y);
            x = x + lds16(dir + VECTDIR.x) & 0xffff;
            y = y + lds16(dir + VECTDIR.y) & 0xffff;
        }
        for (i = 0; Integer.compareUnsigned(i, d2) < 0; i++) {
            Gdc_pset.gdcpset(pset, x, y);
            x = x + lds16(dir + VECTDIR.x2) & 0xffff;
            y = y + lds16(dir + VECTDIR.y2) & 0xffff;
        }
        for (i = 0; Integer.compareUnsigned(i, d) < 0; i++) {
            Gdc_pset.gdcpset(pset, x, y);
            x = x - lds16(dir + VECTDIR.x) & 0xffff;
            y = y - lds16(dir + VECTDIR.y) & 0xffff;
        }
        for (i = 0; Integer.compareUnsigned(i, d2) < 0; i++) {
            Gdc_pset.gdcpset(pset, x, y);
            x = x - lds16(dir + VECTDIR.x2) & 0xffff;
            y = y - lds16(dir + VECTDIR.y2) & 0xffff;
        }
        calc_gdcslavewait(ld32(pset + _GDCPSET.dots));
        leave(fp + 32);
    }

    public static void gdcsub_text(int csrw, int vect, int pat, int ope) {
        final int fp = enter(32);
        final int pset = fp + 0;
        int multiple = 0;
        int sx = 0;
        int sy = 0;
        int dir = 0;
        int patnum = 0;
        int muly = 0;
        int cx = 0;
        int cy = 0;
        int xrem = 0;
        int bit = 0;
        int mulx = 0;
        Gdc_pset.gdcpset_prepare(pset, csrw, 0xffff, ope);
        multiple = (ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_ZOOM) & 15) + 1;
        sy = ldu8(vect + GDCVECT.DC) | ldu8(vect + GDCVECT.DC + 1) << 8;
        sy = (sy & 0x3fff) + 1;
        sx = ldu8(vect + GDCVECT.D) | ldu8(vect + GDCVECT.D + 1) << 8;
        sx = (sx - 1 & 0x3fff) + 1;
        // てきとーにリミット
        if (Integer.compareUnsigned(sx, 768) >= 0) {
            sx = 768;
        }
        if (Integer.compareUnsigned(sy, 768) >= 0) {
            sy = 768;
        }
        dir = vectdir + (((ldu8(vect + GDCVECT.ope) & 0x80) >> 4) + (ldu8(vect + GDCVECT.ope) & 7)) * VECTDIR.SIZEOF;
        patnum = 0;
        while (sy-- != 0) {
            muly = multiple;
            patnum--;
            while (first(muly, muly = muly - 1 & 0xff) != 0) {
                cx = ldu16(pset + _GDCPSET.x);
                cy = ldu16(pset + _GDCPSET.y);
                bit = ldu8(pat + (patnum & 7));
                xrem = sx;
                while (xrem-- != 0) {
                    mulx = multiple;
                    if ((bit & 1) != 0) {
                        bit = bit >> 1;
                        bit = bit | 0x80;
                        while (first(mulx, mulx = mulx - 1 & 0xff) != 0) {
                            Gdc_pset.gdcpset(pset, cx, cy);
                            cx = cx + lds16(dir + VECTDIR.x) & 0xffff;
                            cy = cy + lds16(dir + VECTDIR.y) & 0xffff;
                        }
                    } else {
                        bit = bit >> 1;
                        while (first(mulx, mulx = mulx - 1 & 0xff) != 0) {
                            cx = cx + lds16(dir + VECTDIR.x) & 0xffff;
                            cy = cy + lds16(dir + VECTDIR.y) & 0xffff;
                        }
                    }
                }
                st16(pset + _GDCPSET.x, ldu16(pset + _GDCPSET.x) + lds16(dir + VECTDIR.x2) & 0xffff);
                st16(pset + _GDCPSET.y, ldu16(pset + _GDCPSET.y) + lds16(dir + VECTDIR.y2) & 0xffff);
            }
        }
        calc_gdcslavewait(ld32(pset + _GDCPSET.dots));
        leave(fp + 32);
    }

    public static void gdcsub_write() {
        int mask = 0;
        int data = 0;
        int adrs = 0;
        int leng = 0;
        int ptr = 0;
        int updatebit = 0;
        mask = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_MASK) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_MASK + 1) << 8;
        switch (ldu8(Iocore.gdc + _GDC.s + _GDCDATA.cmd) & 0x18) {
        case 0x00:
            data = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CODE) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CODE + 1) << 8;
            break;
        case 0x10:
            mask = mask & 0x00ff;
            data = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CODE);
            break;
        case 0x18:
            mask = mask & 0xff00;
            data = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CODE) << 8;
            break;
        default:
            return;
        }
        // これって uPD7220でも有効？
        adrs = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 1) << 8 | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 2) << 16 | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 3) << 24;
        leng = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_VECTW + 1) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_VECTW + 1 + 1) << 8;
        leng++;
        ptr = Cpumem.mem;
        if (ldu8(Iocore.gdcs + _GDCS.access) == 0) {
            updatebit = 0x0101;
        } else {
            ptr += 0x100000;
            updatebit = 0x0202;
        }
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | updatebit & 0xff);
        ptr += ld32(gdcplaneseg + (adrs >>> 14 & 3) * 4);
        adrs = (adrs & 0x3fff) << 1;
        calc_gdcslavewait(leng);
        switch (ldu8(Iocore.gdc + _GDC.s + _GDCDATA.cmd) & 0x03) {
        case 0x00:
            data = data & mask;
            mask = ~mask & 0xffff;
            do {
                st16(ptr + adrs, ldu16(ptr + adrs) & mask);
                st16(ptr + adrs, ldu16(ptr + adrs) | data);
                st16(Vram.vramupdate + adrs, ldu16(Vram.vramupdate + adrs) | updatebit);
                adrs = adrs + 2 & 0x7ffe;
            } while (--leng != 0);
            break;
        case 0x01:
            data = data & mask;
            do {
                st16(ptr + adrs, ldu16(ptr + adrs) ^ data);
                st16(Vram.vramupdate + adrs, ldu16(Vram.vramupdate + adrs) | updatebit);
                adrs = adrs + 2 & 0x7ffe;
            } while (--leng != 0);
            break;
        case 0x02:
            data = data & mask;
            do {
                st16(ptr + adrs, ldu16(ptr + adrs) & data);
                st16(Vram.vramupdate + adrs, ldu16(Vram.vramupdate + adrs) | updatebit);
                adrs = adrs + 2 & 0x7ffe;
            } while (--leng != 0);
            break;
        case 0x03:
            data = data & mask;
            do {
                st16(ptr + adrs, ldu16(ptr + adrs) | data);
                st16(Vram.vramupdate + adrs, ldu16(Vram.vramupdate + adrs) | updatebit);
                adrs = adrs + 2 & 0x7ffe;
            } while (--leng != 0);
            break;
        }
    }
}

// ported from np2kai: lio/gscreen.c

package vavi.apps.np2kai2.lio;

import vavi.apps.np2kai2.bios.Bios18;
import vavi.apps.np2kai2.bios.Biosmem_h;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Gdc;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.GCOLOR1;
import vavi.apps.np2kai2.struct.GCOLOR2;
import vavi.apps.np2kai2.struct.GSCREEN;
import vavi.apps.np2kai2.struct.GVIEW;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.LIODRAW;
import vavi.apps.np2kai2.struct.LIOWORK;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.RGB32;
import vavi.apps.np2kai2.struct.RGB32_anon;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._GLIO;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.vram.Vram_h;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gscreen.c
 */
@SuppressWarnings("unused")
public final class Gscreen {

    private Gscreen() {}

    public static void gview_vectl(int lio, int x1, int y1, int x2, int y2, int pal) {
        int dx = 0;
        int dy = 0;
        int sx = 0;
        int sy = 0;
        int err = 0;
        int e2 = 0;
        if (y1 == y2) {
            Lio.lio_line(lio, (short) x1, (short) x2, (short) y1, pal);
            return;
        }
        if (x1 == x2) {
            if (y1 > y2) {
                int tmp = y1;
                y1 = y2;
                y2 = tmp;
            }
            while (y1 <= y2) {
                Lio.lio_pset(lio, (short) x1, (short) y1, pal);
                y1++;
            }
            return;
        }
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
        for (; ; ) {
            Lio.lio_pset(lio, (short) x1, (short) y1, pal);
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

    public static void gview_box(int lio, int pal) {
        int y = 0;
        y = lds16(lio + _GLIO.draw + LIODRAW.y1);
        while (y <= lds16(lio + _GLIO.draw + LIODRAW.y2)) {
            gview_vectl(lio, lds16(lio + _GLIO.draw + LIODRAW.x1), y, lds16(lio + _GLIO.draw + LIODRAW.x2), y, pal);
            y++;
        }
    }

    public static void gview_frame(int lio, int pal) {
        gview_vectl(lio, lds16(lio + _GLIO.draw + LIODRAW.x1), lds16(lio + _GLIO.draw + LIODRAW.y1), lds16(lio + _GLIO.draw + LIODRAW.x2), lds16(lio + _GLIO.draw + LIODRAW.y1), pal);
        gview_vectl(lio, lds16(lio + _GLIO.draw + LIODRAW.x1), lds16(lio + _GLIO.draw + LIODRAW.y2), lds16(lio + _GLIO.draw + LIODRAW.x2), lds16(lio + _GLIO.draw + LIODRAW.y2), pal);
        gview_vectl(lio, lds16(lio + _GLIO.draw + LIODRAW.x1), lds16(lio + _GLIO.draw + LIODRAW.y1), lds16(lio + _GLIO.draw + LIODRAW.x1), lds16(lio + _GLIO.draw + LIODRAW.y2), pal);
        gview_vectl(lio, lds16(lio + _GLIO.draw + LIODRAW.x2), lds16(lio + _GLIO.draw + LIODRAW.y1), lds16(lio + _GLIO.draw + LIODRAW.x2), lds16(lio + _GLIO.draw + LIODRAW.y2), pal);
    }

    /**
     * ---- INIT
     */
    public static int lio_ginit(int lio) {
        int i = 0;
        st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) & ~(1 << Vram_h.VOPBIT_ACCESS));
        Cpumem.memm_vram(ld32(Vram.vramop + _VRAMOP.operate));
        Bios18.bios0x18_42(0x80);
        Bios18.bios0x18_40();
        Iocore.iocore_out8(0x006a, 0);
        Gdc.gdc_paletteinit();
        Libc.memset(lio + _GLIO.work, 0, LIOWORK.SIZEOF);
        // lio->work.scrnmode = 0;
        // lio->work.pos = 0;
        st8(lio + _GLIO.work + LIOWORK.plane, 1);
        // lio->work.bgcolor = 0;
        st8(lio + _GLIO.work + LIOWORK.fgcolor, 7);
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            st8(lio + _GLIO.work + LIOWORK.color + i, i & 0xff);
        }
        // STOREINTELWORD(lio->work.viewx1, 0);
        // STOREINTELWORD(lio->work.viewy1, 0);
        st8(lio + _GLIO.work + LIOWORK.viewx2, 127);
        st8(lio + _GLIO.work + LIOWORK.viewx2 + 1, 639 >> 8);
        st8(lio + _GLIO.work + LIOWORK.viewy2, 143);
        st8(lio + _GLIO.work + LIOWORK.viewy2 + 1, 399 >> 8);
        st8(lio + _GLIO.palmode, 0);
        Cpumem.memr_writes(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), 0x0620, lio + _GLIO.work, LIOWORK.SIZEOF);
        Cpumem.memr_write8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), 0x0a08, ldu8(lio + _GLIO.palmode));
        return Lio_h.LIO_SUCCESS;
    }

    public static int gscreen_decode_active(int scrnmode, int colorbit, int raw, int pos, int access) {
        int p = 0;
        int a = 0;
        a = raw;
        switch (scrnmode) {
        case 0:
            p = a & 1;
            a = a >> 1;
            break;
        case 1:
            p = a % (colorbit * 2) & 0xff;
            a = a / (colorbit * 2) & 0xff;
            break;
        case 2:
            p = a % colorbit & 0xff;
            a = a / colorbit & 0xff;
            break;
        case 3:
        default:
            p = 0;
            break;
        }
        if (a >= 2) {
            return 1 == 0 ? 1 : 0;
        }
        st8(pos, p);
        st8(access, a);
        return 1 == 1 ? 1 : 0;
    }

    public static int gscreen_decode_display(int scrnmode, int colorbit, int raw, int plane, int bank) {
        int p = 0;
        int b = 0;
        int upperbit = 0;
        int planemax = 0;
        int mono = 0;
        upperbit = 1 << colorbit & 0xff;
        p = raw & (2 << colorbit) - 1;
        b = raw >> colorbit + 1 & 0xff;
        if (b >= 2) {
            return 1 == 0 ? 1 : 0;
        }
        switch (scrnmode) {
        case 0:
            planemax = 2;
            // display page 1 or 2
            break;
        case 1:
            planemax = upperbit * 2 - 1 & 0xff;
            break;
        case 2:
            planemax = upperbit - 1 & 0xff;
            break;
        case 3:
        default:
            planemax = 1;
            break;
        }
        mono = scrnmode + 1 >> 1 & 1;
        if (mono != 0 || scrnmode == 3) {
            if (p == 0 || p == upperbit) {
                st8(plane, p);
                st8(bank, b);
                return 1 == 1 ? 1 : 0;
            }
        } else if (p == 0) {
            st8(plane, p);
            st8(bank, b);
            return 1 == 1 ? 1 : 0;
        }
        if (p > planemax) {
            return 1 == 0 ? 1 : 0;
        }
        st8(plane, p);
        st8(bank, b);
        return 1 == 1 ? 1 : 0;
    }

    public static int gscreen_make_crtmode(int scrnmode, int colorbit, int plane, int bank) {
        int upperbit = 0;
        int lowmask = 0;
        int mode = 0;
        upperbit = 1 << colorbit & 0xff;
        lowmask = upperbit - 1 & 0xff;
        if (plane == 0 || (scrnmode != 0 || colorbit != 3) && plane == upperbit) {
            return 0xc0;
        }
        switch (scrnmode) {
        case 0:
            mode = plane == 2 ? 0x40 : 0x80;
            break;
        case 1:
            mode = (plane & upperbit) != 0 ? 0x60 : 0xa0;
            break;
        case 2:
            mode = (plane & lowmask) != 0 ? 0xe0 : 0xc0;
            break;
        case 3:
        default:
            mode = (plane & 1) != 0 ? 0xc0 : 0xc0;
            break;
        }
        mode = mode | bank << 4 & 0xff;
        return mode;
    }

    /**
     * ---- SCREEN
     */
    public static int lio_gscreen(int lio) {
        final int fp = enter(32);
        final int dat = fp + 0;
        int colorbit = 0;
        int oldscrnmode = 0;
        int scrnmode = 0;
        final int pos_p = fp + 4;
        final int access_p = fp + 8;
        final int plane_p = fp + 12;
        final int dispbank_p = fp + 16;
        int crtmode = 0;
        int mode_changed = 0;
        L1: {
            colorbit = ldu8(lio + _GLIO.palmode) == 2 ? 4 : 3;
            Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GSCREEN.SIZEOF);
            oldscrnmode = ldu8(lio + _GLIO.work + LIOWORK.scrnmode);
            scrnmode = ldu8(dat + GSCREEN.mode) == 0xff ? oldscrnmode : ldu8(dat + GSCREEN.mode);
            if (scrnmode >= 4) {
                break L1;
            }
            if (ldu8(dat + GSCREEN.mode) != 0xff && scrnmode >= 2 && (ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) & 0x40) == 0) {
                break L1;
            }
            if (ldu8(dat + GSCREEN.sw) != 0xff && ldu8(dat + GSCREEN.sw) >= 4) {
                break L1;
            }
            mode_changed = scrnmode != oldscrnmode ? 1 : 0;
            if (ldu8(dat + GSCREEN.act) == 0xff) {
                st8(pos_p, mode_changed != 0 ? 0 : ldu8(lio + _GLIO.work + LIOWORK.pos));
                st8(access_p, mode_changed != 0 ? 0 : ldu8(lio + _GLIO.work + LIOWORK.access));
            } else if (gscreen_decode_active(scrnmode, colorbit & 0xff, ldu8(dat + GSCREEN.act), pos_p, access_p) == 0) {
                break L1;
            }
            if (ldu8(dat + GSCREEN.disp) == 0xff) {
                st8(plane_p, mode_changed != 0 ? 1 : ldu8(lio + _GLIO.work + LIOWORK.plane));
                st8(dispbank_p, mode_changed != 0 ? 0 : ldu8(lio + _GLIO.work + LIOWORK.disp));
            } else if (gscreen_decode_display(scrnmode, colorbit & 0xff, ldu8(dat + GSCREEN.disp), plane_p, dispbank_p) == 0) {
                break L1;
            }
            crtmode = gscreen_make_crtmode(scrnmode, colorbit & 0xff, ldu8(plane_p), ldu8(dispbank_p));
            if (ldu8(dat + GSCREEN.sw) != 0xff) {
                if ((ldu8(dat + GSCREEN.sw) & 2) != 0) {
                    Bios18.bios0x18_41();
                } else {
                    Bios18.bios0x18_40();
                }
            }
            st8(lio + _GLIO.work + LIOWORK.scrnmode, scrnmode);
            st8(lio + _GLIO.work + LIOWORK.pos, ldu8(pos_p));
            st8(lio + _GLIO.work + LIOWORK.access, ldu8(access_p));
            st8(lio + _GLIO.work + LIOWORK.plane, ldu8(plane_p));
            st8(lio + _GLIO.work + LIOWORK.disp, ldu8(dispbank_p));
            if (mode_changed != 0) {
                st8(lio + _GLIO.work + LIOWORK.viewx1, 0);
                st8(lio + _GLIO.work + LIOWORK.viewx1 + 1, 0 >> 8);
                st8(lio + _GLIO.work + LIOWORK.viewy1, 0);
                st8(lio + _GLIO.work + LIOWORK.viewy1 + 1, 0 >> 8);
                st8(lio + _GLIO.work + LIOWORK.viewx2, 127);
                st8(lio + _GLIO.work + LIOWORK.viewx2 + 1, 639 >> 8);
                st8(lio + _GLIO.work + LIOWORK.viewy2, ((scrnmode & 2) != 0 ? 399 : 199) & 0xff);
                st8(lio + _GLIO.work + LIOWORK.viewy2 + 1, ((scrnmode & 2) != 0 ? 399 : 199) >> 8);
            }
            Bios18.bios0x18_42(crtmode);
            Iocore.iocore_out8(0x00a6, ldu8(lio + _GLIO.work + LIOWORK.access));
            Cpumem.memr_writes(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), 0x0620, lio + _GLIO.work, LIOWORK.SIZEOF);
            st8(Iocore.gdcs + _GDCS.palchange, 1);
            leave(fp + 32);
            return Lio_h.LIO_SUCCESS;
        }
        leave(fp + 32);
        return Lio_h.LIO_ILLEGALFUNC;
    }

    /**
     * ---- VIEW
     */
    public static int lio_gview(int lio) {
        final int fp = enter(16);
        final int dat = fp + 0;
        int x1 = 0;
        int y1 = 0;
        int x2 = 0;
        int y2 = 0;
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GVIEW.SIZEOF);
        x1 = (short) (ldu8(dat + GVIEW.x1) | ldu8(dat + GVIEW.x1 + 1) << 8);
        y1 = (short) (ldu8(dat + GVIEW.y1) | ldu8(dat + GVIEW.y1 + 1) << 8);
        x2 = (short) (ldu8(dat + GVIEW.x2) | ldu8(dat + GVIEW.x2 + 1) << 8);
        y2 = (short) (ldu8(dat + GVIEW.y2) | ldu8(dat + GVIEW.y2 + 1) << 8);
        if (x1 >= x2 || y1 >= y2) {
            leave(fp + 16);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        Lio.lio_updatedraw(lio);
        if (ldu8(dat + GVIEW.vdraw_bg) != 0xff && ldu8(dat + GVIEW.vdraw_bg) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
            leave(fp + 16);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        if (ldu8(dat + GVIEW.vdraw_ln) != 0xff && ldu8(dat + GVIEW.vdraw_ln) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
            leave(fp + 16);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        st8(lio + _GLIO.work + LIOWORK.viewx1, x1 & 0xffff & 0xff);
        st8(lio + _GLIO.work + LIOWORK.viewx1 + 1, (x1 & 0xffff) >> 8);
        st8(lio + _GLIO.work + LIOWORK.viewy1, y1 & 0xffff & 0xff);
        st8(lio + _GLIO.work + LIOWORK.viewy1 + 1, (y1 & 0xffff) >> 8);
        st8(lio + _GLIO.work + LIOWORK.viewx2, x2 & 0xffff & 0xff);
        st8(lio + _GLIO.work + LIOWORK.viewx2 + 1, (x2 & 0xffff) >> 8);
        st8(lio + _GLIO.work + LIOWORK.viewy2, y2 & 0xffff & 0xff);
        st8(lio + _GLIO.work + LIOWORK.viewy2 + 1, (y2 & 0xffff) >> 8);
        Cpumem.memr_writes(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), 0x0620, lio + _GLIO.work, LIOWORK.SIZEOF);
        // Viewの矩形輪郭・塗りつぶし描画
        if (ldu8(dat + GVIEW.vdraw_bg) != 0xff || ldu8(dat + GVIEW.vdraw_ln) != 0xff) {
            Lio.lio_updatedraw(lio);
            if (ldu8(dat + GVIEW.vdraw_bg) != 0xff) {
                gview_box(lio, ldu8(dat + GVIEW.vdraw_bg));
            }
            if (ldu8(dat + GVIEW.vdraw_ln) != 0xff) {
                gview_frame(lio, ldu8(dat + GVIEW.vdraw_ln));
            }
        }
        leave(fp + 16);
        return Lio_h.LIO_SUCCESS;
    }

    /**
     * ---- COLOR1
     */
    public static int lio_gcolor1(int lio) {
        final int fp = enter(16);
        final int dat = fp + 0;
        L1: {
            Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GCOLOR1.SIZEOF);
            if (ldu8(dat + GCOLOR1.bgcolor) != 0xff) {
                st8(lio + _GLIO.work + LIOWORK.bgcolor, ldu8(dat + GCOLOR1.bgcolor));
            }
            if (ldu8(dat + GCOLOR1.fgcolor) != 0xff) {
                st8(lio + _GLIO.work + LIOWORK.fgcolor, ldu8(dat + GCOLOR1.fgcolor));
            }
            if (ldu8(dat + GCOLOR1.palmode) != 0xff) {
                if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) & 1) == 0) {
                    // 8color lio
                    st8(dat + GCOLOR1.palmode, 0);
                } else {
                    if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_PRXCRT) & 4) == 0) {
                        // have e-plane?
                        break L1;
                    }
                    if (ldu8(dat + GCOLOR1.palmode) == 0) {
                        Iocore.iocore_out8(0x006a, 0);
                    } else {
                        Iocore.iocore_out8(0x006a, 1);
                    }
                }
                st8(lio + _GLIO.palmode, ldu8(dat + GCOLOR1.palmode));
            }
            Cpumem.memr_writes(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), 0x0620, lio + _GLIO.work, LIOWORK.SIZEOF);
            Cpumem.memr_write8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), 0x0a08, ldu8(lio + _GLIO.palmode));
            st8(Iocore.gdcs + _GDCS.palchange, 1);
            leave(fp + 16);
            return Lio_h.LIO_SUCCESS;
        }
        leave(fp + 16);
        return Lio_h.LIO_ILLEGALFUNC;
    }

    /**
     * ---- COLOR2
     */
    public static int lio_gcolor2(int lio) {
        final int fp = enter(16);
        final int dat = fp + 0;
        L1: {
            Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GCOLOR2.SIZEOF);
            if (ldu8(dat + GCOLOR2.pal) >= (ldu8(lio + _GLIO.palmode) == 2 ? 16 : 8)) {
                break L1;
            }
            if (ldu8(lio + _GLIO.palmode) == 0) {
                if (ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 1 || ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 2) {
                    // モノクロパレット 根拠無し
                    st8(dat + GCOLOR2.color1, (ldu8(dat + GCOLOR2.color1) & 1) != 0 ? 7 : 0);
                    st8(lio + _GLIO.work + LIOWORK.color + ldu8(dat + GCOLOR2.pal), ldu8(dat + GCOLOR2.color1));
                    Gdc.gdc_setdegitalpal(ldu8(dat + GCOLOR2.pal), ldu8(dat + GCOLOR2.color1));
                } else {
                    st8(dat + GCOLOR2.color1, ldu8(dat + GCOLOR2.color1) & 7);
                    st8(lio + _GLIO.work + LIOWORK.color + ldu8(dat + GCOLOR2.pal), ldu8(dat + GCOLOR2.color1));
                    Gdc.gdc_setdegitalpal(ldu8(dat + GCOLOR2.pal), ldu8(dat + GCOLOR2.color1));
                }
            } else {
                Gdc.gdc_setanalogpal(ldu8(dat + GCOLOR2.pal), RGB32.p + RGB32_anon.b, ldu8(dat + GCOLOR2.color1) & 0x0f);
                Gdc.gdc_setanalogpal(ldu8(dat + GCOLOR2.pal), RGB32.p + RGB32_anon.r, ldu8(dat + GCOLOR2.color1) >> 4);
                Gdc.gdc_setanalogpal(ldu8(dat + GCOLOR2.pal), RGB32.p + RGB32_anon.g, ldu8(dat + GCOLOR2.color2) & 0x0f);
            }
            Cpumem.memr_writes(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), 0x0620, lio + _GLIO.work, LIOWORK.SIZEOF);
            st8(Iocore.gdcs + _GDCS.palchange, 1);
            leave(fp + 16);
            return Lio_h.LIO_SUCCESS;
        }
        leave(fp + 16);
        return Lio_h.LIO_ILLEGALFUNC;
    }
}

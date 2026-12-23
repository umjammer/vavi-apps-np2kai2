// ported from np2kai: vram/scrndraw.c

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.io.Gdc_cmd_h;
import vavi.apps.np2kai2.io.Gdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Scrnmng;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2WAB;
import vavi.apps.np2kai2.struct.NP2WABWND;
import vavi.apps.np2kai2.struct.PAL1EVENT;
import vavi.apps.np2kai2.struct.PALEVENT;
import vavi.apps.np2kai2.struct.PCSTAT;
import vavi.apps.np2kai2.struct.RGB32;
import vavi.apps.np2kai2.struct.SCRNSURF;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCDATA;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._SDRAW;
import vavi.apps.np2kai2.wab.Wab;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * scrndraw.c
 */
@SuppressWarnings("unused")
public final class Scrndraw {

    private Scrndraw() {}

    public static final int renewal_line = alloc(800, 4);
    public static final int np2_tram = alloc(819200, 4);
    public static final int np2_vram = alloc(1638400, 4);
    public static int redrawpending = 0;
    public static int bPreEnable;

    public static void updateallline(int update) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, Scrndraw_h.SURFACE_HEIGHT) < 0; i += 4) {
            st32(renewal_line + i, ld32(renewal_line + i) | update);
        }
    }

    public static void scrndraw_updateallline() {
        redrawpending = 1;
    }

    public static void scrndraw_initialize() {
        Libc.memset(np2_tram, 0, 819200);
        Libc.memset(np2_vram, 0, 1638400);
        updateallline(0x80808080);
    }

    public static void scrndraw_changepalette() {
        if (16 == 8) {
            return;
        }
        updateallline(0x80808080);
    }

    public static int rasterdraw(int sdrawfn, int sdraw, int maxy) {
        final int fp = enter(64);
        final int pal = fp + 0;
        int clk = 0;
        int event = 0;
        int eventterm = 0;
        int nextupdate = 0;
        int y = 0;
        // TRACEOUT(("rasterdraw: maxy = %d", maxy));
        Libc.memcpy(pal, Palettes.palevent + PALEVENT.pal, 16 * RGB32.SIZEOF);
        clk = maxy;
        clk += 2;
        clk += ldu8(Pccore.np2cfg + NP2CFG.realpal);
        clk -= 32;
        clk += ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 5) >> 2 & 0x3f;
        clk = clk * ld32(Iocore.gdc + _GDC.rasterclock);
        event = Palettes.palevent + PALEVENT.event;
        eventterm = event + ld32(Palettes.palevent + PALEVENT.events) * PAL1EVENT.SIZEOF;
        nextupdate = 0;
        for (y = 2; y < maxy; y += 2) {
            if (event >= eventterm) {
                break;
            }
            // お弁当はあった？
            if (clk < ld32(event + PAL1EVENT.clock)) {
                if ((ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) & 1) == 0) {
                    Palettes.pal_makeanalog(pal, 0xffff);
                } else {
                    Palettes.pal_makeanalog_lcd(pal, 0xffff);
                }
                if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                    st32(Palettes.np2_pal32 + RGB32.d, ld32(Palettes.np2_pal32 + 10 * RGB32.SIZEOF + RGB32.d));
                    st16(Palettes.np2_pal16, ldu16(Palettes.np2_pal16 + 20));
                }
                Fn.V_II(sdrawfn).call(sdraw, y);
                nextupdate = y;
                // お弁当を食べる
                while (clk < ld32(event + PAL1EVENT.clock)) {
                    st8(pal + ldu16(event + PAL1EVENT.color), ldu8(event + PAL1EVENT.value));
                    event += PAL1EVENT.SIZEOF;
                    if (event >= eventterm) {
                        break;
                    }
                }
            }
            clk = clk - 2 * ld32(Iocore.gdc + _GDC.rasterclock);
        }
        if (nextupdate < maxy) {
            if ((ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) & 1) == 0) {
                Palettes.pal_makeanalog(pal, 0xffff);
            } else {
                Palettes.pal_makeanalog_lcd(pal, 0xffff);
            }
            if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                st32(Palettes.np2_pal32 + RGB32.d, ld32(Palettes.np2_pal32 + 10 * RGB32.SIZEOF + RGB32.d));
                st16(Palettes.np2_pal16, ldu16(Palettes.np2_pal16 + 20));
            }
            Fn.V_II(sdrawfn).call(sdraw, maxy);
        }
        if (ld32(Palettes.palevent + PALEVENT.vsyncpal) != 0) {
            leave(fp + 64);
            return 2;
        } else if (nextupdate != 0) {
            for (y = 0; y < nextupdate; y += 2) {
                st16(renewal_line + y, ldu16(renewal_line + y) | 0x8080);
            }
            leave(fp + 64);
            return 1;
        } else {
            leave(fp + 64);
            return 0;
        }
    }

    public static int scrndraw_draw(int redraw) {
        final int fp = enter(848);
        int ret = 0;
        int surf = 0;
        int sdrawfn = 0;
        final int sdraw = fp + 0;
        int bit = 0;
        int i = 0;
        int height = 0;
        L2: {
            L1: {
                if (redraw != 0 || redrawpending != 0) {
                    updateallline(0x80808080);
                    redrawpending = 0;
                }
                ret = 0;
                if ((ldu8(Wab.np2wab + NP2WAB.relay) & 0x3) != 0) {
                    Wab.np2wab_drawframe();
                    if (ld32(Wab.np2wabwnd + NP2WABWND.multiwindow) == 0) {
                        // XXX: ウィンドウアクセラレータ動作中は内蔵グラフィックを描画しない
                        ret = 1;
                        leave(fp + 848);
                        return ret;
                    }
                }
                surf = Scrnmng.scrnmng_surflock();
                if (surf == 0) {
                    break L2;
                }
                if ((ld32(Iocore.gdc + _GDC.analog) & 2) != 0) {
                    sdrawfn = Sdraw.sdraw_getproctblex(surf);
                } else {
                    sdrawfn = Sdraw.sdraw_getproctbl(surf);
                }
                if (sdrawfn == 0) {
                    break L1;
                }
                bit = 0x00;
                if ((ldu8(Iocore.gdc + _GDC.mode1) & 0x80) != 0) {
                    // ver0.28
                    if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & Gdc_h.GDCSCRN_ENABLE) != 0) {
                        if ((ld32(Iocore.gdc + _GDC.analog) & 6) == 6) {
                            bit = bit | 0x01;
                        } else {
                            bit = (bit | 1 << ldu8(Iocore.gdcs + _GDCS.disp)) & 0xff;
                        }
                    }
                    if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ENABLE) != 0) {
                        bit = bit | 4;
                    } else if ((ldu8(Iocore.gdc + _GDC.mode1) & 2) != 0) {
                    }
                }
                bit = bit | 0x80;
                for (i = 0; i < Scrndraw_h.SURFACE_HEIGHT; i++) {
                    st8(sdraw + _SDRAW.dirty + i, ldu8(renewal_line + i) & bit);
                    if (ldu8(sdraw + _SDRAW.dirty + i) != 0) {
                        st8(renewal_line + i, ldu8(renewal_line + i) & ~bit);
                    }
                }
                height = ld32(surf + SCRNSURF.height);
                do {
                    if ((ld32(Iocore.gdc + _GDC.analog) & 2) != 0) {
                        break;
                    }
                    if ((ldu8(Iocore.gdc + _GDC.crt15khz) & 2) != 0) {
                        sdrawfn += 48;
                        height >>= 1;
                        break;
                    }
                    if ((ldu8(Iocore.gdc + _GDC.mode1) & 0x10) != 0) {
                        sdrawfn += 16;
                        if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                            sdrawfn += 16;
                        }
                    }
                } while (false);
                switch (bit & 7) {
                case 1:
                    sdrawfn += 8;
                    st32(sdraw + _SDRAW.src, np2_vram);
                    break;
                case 2:
                    sdrawfn += 8;
                    st32(sdraw + _SDRAW.src, np2_vram + 819200);
                    break;
                case 4:
                    sdrawfn += 4;
                    st32(sdraw + _SDRAW.src, np2_tram);
                    break;
                case 5:
                    sdrawfn += 12;
                    st32(sdraw + _SDRAW.src, np2_vram);
                    st32(sdraw + _SDRAW.src2, np2_tram);
                    break;
                case 6:
                    sdrawfn += 12;
                    st32(sdraw + _SDRAW.src, np2_vram + 819200);
                    st32(sdraw + _SDRAW.src2, np2_tram);
                    break;
                }
                Sdraw.bVFEnable = Videofilter.VideoFilter_GetEnable(Videofilter.hVFMng1) & (ldu8(Pccore.np2cfg + NP2CFG.vf1_bmponly) == 0 ? 1 : 0);
                Sdraw.bVFImport = 1 == 0 ? 1 : 0;
                if (Sdraw.bVFEnable != 0) {
                    if ((bit & 3) != 0) {
                        Videofilter.VideoFilter_Import98(Videofilter.hVFMng1, (bit & 1) != 0 ? np2_vram : np2_vram + 819200, sdraw + _SDRAW.dirty, (ld32(Iocore.gdc + _GDC.analog) & 2) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
                        Sdraw.bVFImport = 1 == 1 ? 1 : 0;
                        Videofilter.VideoFilter_Calc(Videofilter.hVFMng1);
                    }
                }
                if (bPreEnable != Sdraw.bVFEnable) {
                    Libc.memset(sdraw + _SDRAW.dirty, 1, Scrndraw_h.SURFACE_HEIGHT);
                    bPreEnable = Sdraw.bVFEnable;
                }
                st32(sdraw + _SDRAW.dst, ld32(surf + SCRNSURF.ptr));
                st32(sdraw + _SDRAW.width, ld32(surf + SCRNSURF.width));
                st32(sdraw + _SDRAW.xbytes, ld32(surf + SCRNSURF.xalign) * ld32(surf + SCRNSURF.width));
                st32(sdraw + _SDRAW.y, 0);
                st32(sdraw + _SDRAW.xalign, ld32(surf + SCRNSURF.xalign));
                st32(sdraw + _SDRAW.yalign, ld32(surf + SCRNSURF.yalign));
                if (Sdraw.bVFEnable != 0) {
                    st32(sdraw + _SDRAW.vfDest, Videofilter.VideoFilter_GetDest(Videofilter.hVFMng1));
                    st16(sdraw + _SDRAW.vfW, Videofilter.VideoFilter_GetWidth(Videofilter.hVFMng1));
                } else {
                    st32(sdraw + _SDRAW.vfDest, 0);
                    st16(sdraw + _SDRAW.vfW, 0);
                }
                if ((ld32(Iocore.gdc + _GDC.analog) & 3) != 1 || Integer.compareUnsigned(ld32(Palettes.palevent + PALEVENT.events), 1024) >= 0) {
                    Fn.V_II(ld32(sdrawfn)).call(sdraw, height);
                } else {
                    ret = rasterdraw(ld32(sdrawfn), sdraw, height);
                }
            }
            Scrnmng.scrnmng_surfunlock(surf);
        }
        leave(fp + 848);
        return ret;
    }

    public static void scrndraw_redraw() {
        Palettes.pal_change(1);
        Dispsync.dispsync_renewalmode();
        scrndraw_updateallline();
        st8(Pccore.pcstat + PCSTAT.screenupdate, 1);
    }
}

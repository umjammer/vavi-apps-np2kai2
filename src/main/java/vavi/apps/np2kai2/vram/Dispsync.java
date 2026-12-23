// ported from np2kai: vram/dispsync.c

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.io.Gdc_cmd_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Scrnmng;
import vavi.apps.np2kai2.struct.DSYNC;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCDATA;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * dispsync.c
 */
@SuppressWarnings("unused")
public final class Dispsync {

    private Dispsync() {}

    public static final int dsync = alloc(DSYNC.SIZEOF, 4);

    public static void dispsync_initialize() {
        Libc.memset(dsync, 0, DSYNC.SIZEOF);
        st32(dsync + DSYNC.textymax, 400);
        st32(dsync + DSYNC.grphymax, 400);
        st32(dsync + DSYNC.scrnxmax, 640);
        st32(dsync + DSYNC.scrnxextend, 0);
        st32(dsync + DSYNC.scrnymax, 400);
        st32(dsync + DSYNC.gdcwovrg, ldu8(Pccore.np2cfg + NP2CFG.gdcwovrg));
    }

    public static int dispsync_renewalmode() {
        int disp = 0;
        if (!false) {
            return 1 == 0 ? 1 : 0;
        }
        disp = 0;
        if ((ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) & 1) == 0 && (ldu8(Iocore.gdc + _GDC.display) & 7) < 3) {
            disp = 1;
        }
        if (ld32(dsync + DSYNC.scrnxextend) != disp) {
            st32(dsync + DSYNC.scrnxextend, disp);
            return 1 == 1 ? 1 : 0;
        }
        return 1 == 0 ? 1 : 0;
    }

    public static int dispsync_renewalhorizontal() {
        int hbp = 0;
        int cr = 0;
        int scrnxpos = 0;
        int scrnxmax = 0;
        hbp = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 4) & 0x1f;
        cr = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 1);
        scrnxpos = 0;
        if (Integer.compareUnsigned(hbp, 7) >= 0) {
            scrnxpos = hbp - 7;
        }
        scrnxmax = cr + 2;
        if (ld32(dsync + DSYNC.gdcwovrg) != 0) {
            // 80桁以上を許可
            if (Integer.compareUnsigned(scrnxpos + scrnxmax, Maketext_h.TEXTXMAX) > 0) {
                scrnxmax = Integer.compareUnsigned(scrnxmax, Maketext_h.TEXTXMAX) < 0 ? scrnxmax : Maketext_h.TEXTXMAX;
                scrnxpos = Maketext_h.TEXTXMAX - scrnxmax;
            }
        } else {
            // 標準では80桁までしか認めない
            if (Integer.compareUnsigned(scrnxpos + scrnxmax, 80) > 0) {
                scrnxmax = Integer.compareUnsigned(scrnxmax, 80) < 0 ? scrnxmax : 80;
                scrnxpos = 80 - scrnxmax;
            }
        }
        scrnxpos <<= 3;
        scrnxmax <<= 3;
        if (ld32(dsync + DSYNC.scrnxpos) != scrnxpos || ld32(dsync + DSYNC.scrnxmax) != scrnxmax) {
            st32(dsync + DSYNC.scrnxpos, scrnxpos);
            st32(dsync + DSYNC.scrnxmax, scrnxmax);
            Scrnmng.scrnmng_setwidth(scrnxpos, scrnxmax);
            return 1 == 1 ? 1 : 0;
        } else {
            return 1 == 0 ? 1 : 0;
        }
    }

    public static int dispsync_renewalvertical() {
        int text_vbp = 0;
        int grph_vbp = 0;
        int textymax = 0;
        int grphymax = 0;
        int scrnymax = 0;
        text_vbp = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 7) >> 2;
        grph_vbp = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + 7) >> 2;
        if (Integer.compareUnsigned(text_vbp, grph_vbp) >= 0) {
            text_vbp -= grph_vbp;
            grph_vbp = 0;
        } else {
            grph_vbp -= text_vbp;
            text_vbp = 0;
        }
        textymax = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 6) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 6 + 1) << 8;
        textymax = (textymax - 1 & 0x3ff) + 1;
        textymax += text_vbp;
        grphymax = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + 6) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + 6 + 1) << 8;
        grphymax = (grphymax - 1 & 0x3ff) + 1;
        grphymax += grph_vbp;
        if ((ldu8(Iocore.gdc + _GDC.crt15khz) & 2) != 0) {
            textymax *= 2;
            grphymax *= 2;
        }
        if (Integer.compareUnsigned(textymax, Scrndraw_h.SURFACE_HEIGHT) > 0) {
            textymax = Scrndraw_h.SURFACE_HEIGHT;
        }
        if (Integer.compareUnsigned(grphymax, Scrndraw_h.SURFACE_HEIGHT) > 0) {
            grphymax = Scrndraw_h.SURFACE_HEIGHT;
        }
        if (ld32(dsync + DSYNC.text_vbp) == text_vbp && ld32(dsync + DSYNC.grph_vbp) == grph_vbp && ld32(dsync + DSYNC.textymax) == textymax && ld32(dsync + DSYNC.grphymax) == grphymax) {
            return 1 == 0 ? 1 : 0;
        }
        st32(dsync + DSYNC.text_vbp, text_vbp);
        st32(dsync + DSYNC.grph_vbp, grph_vbp);
        st32(dsync + DSYNC.textymax, textymax);
        st32(dsync + DSYNC.grphymax, grphymax);
        scrnymax = Integer.compareUnsigned(grphymax, textymax) > 0 ? grphymax : textymax;
        scrnymax = scrnymax + 7 & ~7;
        if (ld32(dsync + DSYNC.scrnymax) != scrnymax) {
            st32(dsync + DSYNC.scrnymax, scrnymax);
            Scrnmng.scrnmng_setheight(0, scrnymax);
        }
        st32(dsync + DSYNC.textvad, text_vbp * Scrndraw_h.SURFACE_WIDTH);
        st32(dsync + DSYNC.grphvad, grph_vbp * Scrndraw_h.SURFACE_WIDTH);
        if (text_vbp != 0) {
            Libc.memset(Scrndraw.np2_tram, 0, text_vbp * Scrndraw_h.SURFACE_WIDTH);
        }
        if (scrnymax - textymax != 0) {
            Libc.memset(Scrndraw.np2_tram + textymax * Scrndraw_h.SURFACE_WIDTH, 0, (scrnymax - textymax) * Scrndraw_h.SURFACE_WIDTH);
        }
        if (grph_vbp != 0) {
            Libc.memset(Scrndraw.np2_vram, 0, grph_vbp * Scrndraw_h.SURFACE_WIDTH);
            Libc.memset(Scrndraw.np2_vram + 819200, 0, grph_vbp * Scrndraw_h.SURFACE_WIDTH);
        }
        if (scrnymax - grphymax != 0) {
            Libc.memset(Scrndraw.np2_vram + grphymax * Scrndraw_h.SURFACE_WIDTH, 0, (scrnymax - grphymax) * Scrndraw_h.SURFACE_WIDTH);
            Libc.memset(Scrndraw.np2_vram + 819200 + grphymax * Scrndraw_h.SURFACE_WIDTH, 0, (scrnymax - grphymax) * Scrndraw_h.SURFACE_WIDTH);
        }
        return 1 == 1 ? 1 : 0;
    }

    public static void dispsync_updateoverrange() {
        st32(dsync + DSYNC.gdcwovrg, ldu8(Pccore.np2cfg + NP2CFG.gdcwovrg));
        // 98標準グラフィックで画面幅80桁超えを認める
        dispsync_renewalhorizontal();
    }
}

// ported from np2kai: vram/palettes.c

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.io.Gdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Scrnmng;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PALEVENT;
import vavi.apps.np2kai2.struct.PCSTAT;
import vavi.apps.np2kai2.struct.RGB32;
import vavi.apps.np2kai2.struct.RGB32_anon;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCS;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * palettes.c
 */
@SuppressWarnings("unused")
public final class Palettes {

    private Palettes() {}

    public static final int np2_pal32 = alloc(456 * RGB32.SIZEOF, 4);
    public static final int np2_pal16 = alloc(912, 4);
    public static final int palevent = alloc(PALEVENT.SIZEOF, 4);
    public static final int degpal1 = alloc(8 * RGB32.SIZEOF, 4);
    public static final int degpal2 = alloc(8 * RGB32.SIZEOF, 4);
    public static final int anapal1 = alloc(16, 4);
    public static final int anapal2 = alloc(16, 4);
    public static final int lcdpal = alloc(15 * RGB32.SIZEOF, 4);
    public static final int lcdtbl = alloc(4096, 4);
    public static final int pal_monotable = alloc(16, 4);
    public static final int lcdpal_a = alloc(27, 4);
    public static final int deftbl = alloc(4, 4);

    /** initial values of the static data */
    public static void init_() {
        init8(pal_monotable, 0, 0, 0, 0, 1, 1, 1, 1, 0, 0, 0, 0, 1, 1, 1, 1);
        init8(lcdpal_a,
                0, 1, 2, 3, 5, 2, 4, 4, 6, 7, 9, 2, 11, 13, 2, 4,
                4, 6, 8, 8, 10, 8, 8, 10, 12, 12, 14);
        init8(deftbl, 0x04, 0x15, 0x26, 0x37);
    }

    public static void pal_makegrad(int pal, int pals, int bg, int fg) {
        int i = 0;
        if (pals >= 2) {
            pals--;
            for (i = 0; i <= pals; i++) {
                st8(pal + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.b, Integer.divideUnsigned((fg >>> 0 & 0x0000ff) * i + (bg >>> 0 & 0x0000ff) * (pals - i), pals) & 0xff);
                st8(pal + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.g, Integer.divideUnsigned((fg >>> 8 & 0x0000ff) * i + (bg >>> 8 & 0x0000ff) * (pals - i), pals) & 0xff);
                st8(pal + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.r, Integer.divideUnsigned((fg >>> 16 & 0x0000ff) * i + (bg >>> 16 & 0x0000ff) * (pals - i), pals) & 0xff);
                st8(pal + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.e, 0);
            }
        }
    }

    public static void pal_initlcdtable() {
        int i = 0;
        int j = 0;
        for (i = 0; Integer.compareUnsigned(i, 0x1000) < 0; i++) {
            j = 0;
            if ((i & 0x00f) >= 0x004) {
                // b
                j++;
                if ((i & 0x00f) >= 0x00b) {
                    j++;
                }
            }
            if ((i & 0x0f0) >= 0x040) {
                // r
                j += 3;
                if ((i & 0x0f0) >= 0x0b0) {
                    j += 3;
                }
            }
            if ((i & 0xf00) >= 0x400) {
                // g
                j += 9;
                if ((i & 0xf00) >= 0xb00) {
                    j += 9;
                }
            }
            st8(lcdtbl + i, ldu8(lcdpal_a + j));
        }
    }

    public static void pal_makelcdpal() {
        if ((ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) & 2) == 0) {
            pal_makegrad(lcdpal, 15, ld32(Pccore.np2cfg + NP2CFG.BG_COLOR), ld32(Pccore.np2cfg + NP2CFG.FG_COLOR));
        } else {
            pal_makegrad(lcdpal, 15, ld32(Pccore.np2cfg + NP2CFG.FG_COLOR), ld32(Pccore.np2cfg + NP2CFG.BG_COLOR));
        }
    }

    public static void pal_makeskiptable() {
        final int fp = enter(16);
        int i = 0;
        final int pal = fp + 0;
        int ana = 0;
        for (i = 0; i < 8; i++) {
            st8(pal + RGB32.p + RGB32_anon.b, i & 1);
            st8(pal + RGB32.p + RGB32_anon.r, i >> 1 & 1);
            st8(pal + RGB32.p + RGB32_anon.g, i >> 2 & 1);
            st8(pal + RGB32.p + RGB32_anon.e, 0);
            st32(degpal1 + i * RGB32.SIZEOF + RGB32.d, ld32(pal + RGB32.d) * 255);
            st32(degpal2 + i * RGB32.SIZEOF + RGB32.d, ld32(pal + RGB32.d) * ldu16(Pccore.np2cfg + NP2CFG.skiplight));
        }
        for (i = 0; i < 16; i++) {
            ana = i * 0x11 & 0xff;
            st8(anapal1 + i, ana);
            st8(anapal2 + i, ldu16(Pccore.np2cfg + NP2CFG.skiplight) * ldu8(anapal1 + i) / 255 & 0xff);
        }
        leave(fp + 16);
    }

    public static void pal_makeanalog(int pal, int bit) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, Palettes_h.NP2PALS_GRPH) < 0; i++, pal += RGB32.SIZEOF) {
            if ((bit & 1 << i) != 0) {
                st8(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b, ldu8(anapal1 + (ldu8(pal + RGB32.p + RGB32_anon.b) & 15)));
                st8(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g, ldu8(anapal1 + (ldu8(pal + RGB32.p + RGB32_anon.g) & 15)));
                st8(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r, ldu8(anapal1 + (ldu8(pal + RGB32.p + RGB32_anon.r) & 15)));
                if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                    st8(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b, ldu8(anapal2 + (ldu8(pal + RGB32.p + RGB32_anon.b) & 15)));
                    st8(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g, ldu8(anapal2 + (ldu8(pal + RGB32.p + RGB32_anon.g) & 15)));
                    st8(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r, ldu8(anapal2 + (ldu8(pal + RGB32.p + RGB32_anon.r) & 15)));
                }
            }
        }
        if (16 == 16) {
            for (i = 0; Integer.compareUnsigned(i, Palettes_h.NP2PALS_GRPH) < 0; i++) {
                if ((bit & 1 << i) != 0) {
                    st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH) * 2, Scrnmng.scrnmng_makepal16(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF));
                    st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP) * 2, Scrnmng.scrnmng_makepal16(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF));
                }
            }
        }
    }

    public static void pal_makedegital(int paltbl) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
            st32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 0) * RGB32.SIZEOF + RGB32.d, st32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 8) * RGB32.SIZEOF + RGB32.d, ld32(degpal1 + (ldu8(paltbl + i) >> 4 & 7) * RGB32.SIZEOF + RGB32.d)));
            st32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 4) * RGB32.SIZEOF + RGB32.d, st32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 12) * RGB32.SIZEOF + RGB32.d, ld32(degpal1 + (ldu8(paltbl + i) & 7) * RGB32.SIZEOF + RGB32.d)));
            if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                st32(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP + 0) * RGB32.SIZEOF + RGB32.d, st32(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP + 8) * RGB32.SIZEOF + RGB32.d, ld32(degpal2 + (ldu8(paltbl + i) >> 4 & 7) * RGB32.SIZEOF + RGB32.d)));
                st32(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP + 4) * RGB32.SIZEOF + RGB32.d, st32(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP + 12) * RGB32.SIZEOF + RGB32.d, ld32(degpal2 + (ldu8(paltbl + i) & 7) * RGB32.SIZEOF + RGB32.d)));
            }
        }
        if (16 == 16) {
            for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
                st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH + 0) * 2, st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH + 8) * 2, Scrnmng.scrnmng_makepal16(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 0) * RGB32.SIZEOF)));
                st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH + 4) * 2, st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH + 12) * 2, Scrnmng.scrnmng_makepal16(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 4) * RGB32.SIZEOF)));
            }
            if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
                    st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP + 0) * 2, st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP + 8) * 2, Scrnmng.scrnmng_makepal16(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP + 0) * RGB32.SIZEOF)));
                    st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP + 4) * 2, st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP + 12) * 2, Scrnmng.scrnmng_makepal16(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP + 4) * RGB32.SIZEOF)));
                }
            }
        }
    }

    public static void pal_makedegital_mono(int paltbl) {
        int i = 0;
        int pal16 = 0;
        if ((ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) & 3) == 3) {
            // LCD mode
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                st32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d, ld32(lcdpal + i * RGB32.SIZEOF + RGB32.d));
            }
            st32(np2_pal32 + 34 * RGB32.SIZEOF + RGB32.d, 0xffffff);
            if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                    st32(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.d, ld32(lcdpal + i * RGB32.SIZEOF + RGB32.d));
                }
            }
        }
        if (16 == 16) {
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                pal16 = Scrnmng.scrnmng_makepal16(lcdpal + i * RGB32.SIZEOF);
                st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH) * 2, pal16);
            }
            st16(np2_pal16 + 68, Scrnmng.scrnmng_makepal16(np2_pal32 + 34 * RGB32.SIZEOF));
            if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                    pal16 = Scrnmng.scrnmng_makepal16(lcdpal + i * RGB32.SIZEOF);
                    st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP) * 2, pal16);
                }
            }
        } else {
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                st32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d, ld32(degpal1 + i * RGB32.SIZEOF + RGB32.d));
            }
            st32(np2_pal32 + 34 * RGB32.SIZEOF + RGB32.d, 0x0000000);
            if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                    st32(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.d, ld32(degpal1 + i * RGB32.SIZEOF + RGB32.d));
                }
            }
            if (16 == 16) {
                for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                    pal16 = Scrnmng.scrnmng_makepal16(degpal1 + i * RGB32.SIZEOF);
                    st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH) * 2, pal16);
                }
                st16(np2_pal16 + 68, Scrnmng.scrnmng_makepal16(np2_pal32 + 34 * RGB32.SIZEOF));
                if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                    for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                        pal16 = Scrnmng.scrnmng_makepal16(degpal1 + i * RGB32.SIZEOF);
                        st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP) * 2, pal16);
                    }
                }
            }
        }
    }

    public static void pal_makeanalog_lcd(int pal, int bit) {
        int i = 0;
        int j = 0;
        for (i = 0; Integer.compareUnsigned(i, Palettes_h.NP2PALS_GRPH) < 0; i++, pal += RGB32.SIZEOF) {
            if ((bit & 1 << i) != 0) {
                j = ldu8(pal + RGB32.p + RGB32_anon.b) & 15;
                j |= (ldu8(pal + RGB32.p + RGB32_anon.r) & 15) << 4;
                j |= (ldu8(pal + RGB32.p + RGB32_anon.g) & 15) << 8;
                st32(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.d, st32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d, ld32(lcdpal + ldu8(lcdtbl + j) * RGB32.SIZEOF + RGB32.d)));
            }
        }
        if (16 == 16) {
            for (i = 0; Integer.compareUnsigned(i, Palettes_h.NP2PALS_GRPH) < 0; i++) {
                if ((bit & 1 << i) != 0) {
                    st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH) * 2, st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP) * 2, Scrnmng.scrnmng_makepal16(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF)));
                }
            }
        }
    }

    public static void pal_makedegital_lcd(int paltbl) {
        int i = 0;
        int pal32 = 0;
        int pal16 = 0;
        for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
            pal32 = ld32(lcdpal + (ldu8(paltbl + i) >> 3 & 14) * RGB32.SIZEOF + RGB32.d);
            st32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 0) * RGB32.SIZEOF + RGB32.d, pal32);
            st32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 8) * RGB32.SIZEOF + RGB32.d, pal32);
            pal32 = ld32(lcdpal + (ldu8(paltbl + i) << 1 & 14) * RGB32.SIZEOF + RGB32.d);
            st32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 4) * RGB32.SIZEOF + RGB32.d, pal32);
            st32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 12) * RGB32.SIZEOF + RGB32.d, pal32);
            if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                pal32 = ld32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 0) * RGB32.SIZEOF + RGB32.d);
                st32(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP + 0) * RGB32.SIZEOF + RGB32.d, pal32);
                st32(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP + 8) * RGB32.SIZEOF + RGB32.d, pal32);
                pal32 = ld32(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 4) * RGB32.SIZEOF + RGB32.d);
                st32(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP + 4) * RGB32.SIZEOF + RGB32.d, pal32);
                st32(np2_pal32 + (i + Palettes_h.NP2PAL_SKIP + 12) * RGB32.SIZEOF + RGB32.d, pal32);
            }
        }
        if (16 == 16) {
            for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
                pal16 = Scrnmng.scrnmng_makepal16(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 0) * RGB32.SIZEOF);
                st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH + 0) * 2, pal16);
                st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH + 8) * 2, pal16);
                pal16 = Scrnmng.scrnmng_makepal16(np2_pal32 + (i + Palettes_h.NP2PAL_GRPH + 4) * RGB32.SIZEOF);
                st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH + 4) * 2, pal16);
                st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH + 12) * 2, pal16);
            }
            if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
                for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
                    pal16 = ldu16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH + 0) * 2);
                    st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP + 0) * 2, pal16);
                    st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP + 8) * 2, pal16);
                    pal16 = ldu16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPH + 4) * 2);
                    st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP + 4) * 2, pal16);
                    st16(np2_pal16 + (i + Palettes_h.NP2PAL_SKIP + 12) * 2, pal16);
                }
            }
        }
    }

    public static void pal_maketext() {
        int i = 0;
        int j = 0;
        int k = 0;
        int pal16 = 0;
        k = Palettes_h.NP2PAL_TEXT2;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            st32(np2_pal32 + (i + 1 + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.d, ld32(degpal1 + i * RGB32.SIZEOF + RGB32.d));
            st32(np2_pal32 + (i + 1 + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.d, ld32(degpal1 + i * RGB32.SIZEOF + RGB32.d));
            for (j = 0; Integer.compareUnsigned(j, Palettes_h.NP2PALS_GRPH) < 0; j++, k++) {
                st32(np2_pal32 + k * RGB32.SIZEOF + RGB32.d, ld32(degpal1 + i * RGB32.SIZEOF + RGB32.d));
            }
        }
        copy(np2_pal32 + 170 * RGB32.SIZEOF, np2_pal32 + 171 * RGB32.SIZEOF, RGB32.SIZEOF);
        if (16 == 16) {
            k = Palettes_h.NP2PAL_TEXT2;
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                pal16 = Scrnmng.scrnmng_makepal16(degpal1 + i * RGB32.SIZEOF);
                st16(np2_pal16 + (i + 1 + Palettes_h.NP2PAL_TEXT) * 2, pal16);
                st16(np2_pal16 + (i + 1 + Palettes_h.NP2PAL_TEXT3) * 2, pal16);
                for (j = 0; Integer.compareUnsigned(j, Palettes_h.NP2PALS_GRPH) < 0; j++, k++) {
                    st16(np2_pal16 + k * 2, pal16);
                }
            }
            st16(np2_pal16 + 340, ldu16(np2_pal16 + 342));
        }
    }

    public static void pal_maketext_lcd() {
        int i = 0;
        int j = 0;
        int k = 0;
        int pal16 = 0;
        k = Palettes_h.NP2PAL_TEXT2;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            st32(np2_pal32 + (i + 1 + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.d, ld32(lcdpal + i * 2 * RGB32.SIZEOF + RGB32.d));
            st32(np2_pal32 + (i + 1 + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.d, ld32(lcdpal + i * 2 * RGB32.SIZEOF + RGB32.d));
            for (j = 0; Integer.compareUnsigned(j, Palettes_h.NP2PALS_GRPH) < 0; j++, k++) {
                st32(np2_pal32 + k * RGB32.SIZEOF + RGB32.d, ld32(lcdpal + i * 2 * RGB32.SIZEOF + RGB32.d));
            }
        }
        copy(np2_pal32 + 170 * RGB32.SIZEOF, np2_pal32 + 171 * RGB32.SIZEOF, RGB32.SIZEOF);
        if (16 == 16) {
            k = Palettes_h.NP2PAL_TEXT2;
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                pal16 = Scrnmng.scrnmng_makepal16(lcdpal + i * 2 * RGB32.SIZEOF);
                st16(np2_pal16 + (i + 1 + Palettes_h.NP2PAL_TEXT) * 2, pal16);
                st16(np2_pal16 + (i + 1 + Palettes_h.NP2PAL_TEXT3) * 2, pal16);
                for (j = 0; Integer.compareUnsigned(j, Palettes_h.NP2PALS_GRPH) < 0; j++, k++) {
                    st16(np2_pal16 + k * 2, pal16);
                }
            }
            st16(np2_pal16 + 340, ldu16(np2_pal16 + 342));
        }
    }

    public static void pal_maketext256() {
        int i = 0;
        int pal16 = 0;
        for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
            st32(np2_pal32 + (i + 1 + Palettes_h.NP2PAL_TEXTEX) * RGB32.SIZEOF + RGB32.d, ld32(degpal1 + i * RGB32.SIZEOF + RGB32.d));
            st32(np2_pal32 + (i + 1 + Palettes_h.NP2PAL_TEXTEX3) * RGB32.SIZEOF + RGB32.d, ld32(degpal1 + i * RGB32.SIZEOF + RGB32.d));
        }
        if (16 == 16) {
            for (i = 0; Integer.compareUnsigned(i, 8) < 0; i++) {
                pal16 = Scrnmng.scrnmng_makepal16(degpal1 + i * RGB32.SIZEOF);
                st16(np2_pal16 + (i + 1 + Palettes_h.NP2PAL_TEXTEX) * 2, pal16);
                st16(np2_pal16 + (i + 1 + Palettes_h.NP2PAL_TEXTEX3) * 2, pal16);
            }
        }
    }

    public static void pal_makeingmono() {
        // ver0.28/pr4
        int i = 0;
        if (ld32(Iocore.gdc + _GDC.analog) != 0) {
            for (i = 0; i < 16; i++) {
                st8(pal_monotable + i, ldu8(Iocore.gdc + _GDC.anapal + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.g) & 8);
            }
        } else {
            for (i = 0; i < 4; i++) {
                st8(pal_monotable + (i + 0), ldu8(Iocore.gdc + _GDC.degpal + i) & 0x40);
                st8(pal_monotable + (i + 8), ldu8(Iocore.gdc + _GDC.degpal + i) & 0x40);
                st8(pal_monotable + (i + 4), ldu8(Iocore.gdc + _GDC.degpal + i) & 0x4);
                st8(pal_monotable + (i + 12), ldu8(Iocore.gdc + _GDC.degpal + i) & 0x4);
            }
        }
    }

    public static void pal_make9821(int pal) {
        int i = 0;
        int p = 0;
        p = np2_pal32 + 200 * RGB32.SIZEOF;
        for (i = 0; i < 256; i++) {
            st8(p + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.g, ldu8(pal + (i * 4 + 0)));
            st8(p + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.r, ldu8(pal + (i * 4 + 1)));
            st8(p + i * RGB32.SIZEOF + RGB32.p + RGB32_anon.b, ldu8(pal + (i * 4 + 2)));
        }
        st32(np2_pal32 + 190 * RGB32.SIZEOF + RGB32.d, ld32(np2_pal32 + 200 * RGB32.SIZEOF + RGB32.d));
        if (16 == 16) {
            for (i = 0; i < 256; i++) {
                st16(np2_pal16 + (i + Palettes_h.NP2PAL_GRPHEX) * 2, Scrnmng.scrnmng_makepal16(np2_pal32 + (i + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF));
            }
            st16(np2_pal16 + 380, ldu16(np2_pal16 + 400));
        }
    }

    public static void pal_change(int textpalset) {
        if (textpalset != 0) {
            if ((ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) & 1) == 0) {
                pal_maketext();
            } else {
                pal_maketext_lcd();
            }
            st32(np2_pal32 + RGB32.d, ld32(np2_pal32 + 42 * RGB32.SIZEOF + RGB32.d));
            st16(np2_pal16, ldu16(np2_pal16 + 84));
            pal_maketext256();
        }
        if ((ld32(Iocore.gdc + _GDC.analog) & 2) != 0) {
            pal_make9821(Iocore.gdc + _GDC.anareg + 48);
            Scrndraw.scrndraw_changepalette();
            return;
        }
        if ((ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) & 1) == 0) {
            if ((ldu8(Iocore.gdc + _GDC.mode1) & 2) != 0) {
                if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ENABLE) != 0) {
                    pal_makedegital(deftbl);
                } else {
                    pal_makedegital_mono(Iocore.gdc + _GDC.degpal);
                }
                pal_makeingmono();
            } else {
                if (ld32(Iocore.gdc + _GDC.analog) != 0) {
                    pal_makeanalog(Iocore.gdc + _GDC.anapal, 0xffff);
                } else {
                    pal_makedegital(Iocore.gdc + _GDC.degpal);
                }
            }
        } else {
            if ((ldu8(Iocore.gdc + _GDC.mode1) & 2) != 0) {
                if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & Gdc_h.GDCSCRN_ENABLE) != 0) {
                    pal_makedegital(deftbl);
                } else {
                    pal_makedegital_mono(Iocore.gdc + _GDC.degpal);
                }
                pal_makeingmono();
            } else {
                if (ld32(Iocore.gdc + _GDC.analog) != 0) {
                    pal_makeanalog_lcd(Iocore.gdc + _GDC.anapal, 0xffff);
                } else {
                    pal_makedegital_lcd(Iocore.gdc + _GDC.degpal);
                }
            }
        }
        if (ldu8(Pccore.np2cfg + NP2CFG.skipline) != 0) {
            st32(np2_pal32 + RGB32.d, ld32(np2_pal32 + 10 * RGB32.SIZEOF + RGB32.d));
            st16(np2_pal16, ldu16(np2_pal16 + 20));
        }
        Scrndraw.scrndraw_changepalette();
    }

    public static void pal_eventclear() {
        st16(palevent + PALEVENT.anabit, 0);
        st32(palevent + PALEVENT.events, 0);
        if (ldu8(Pccore.pcstat + PCSTAT.drawframe) == 0 || ldu8(Pccore.np2cfg + NP2CFG.RASTER) == 0 || 16 == 8) {
            st32(palevent + PALEVENT.events, ld32(palevent + PALEVENT.events) - 1);
        } else {
            Libc.memcpy(palevent + PALEVENT.pal, Iocore.gdc + _GDC.anapal, 16 * RGB32.SIZEOF);
            st32(palevent + PALEVENT.vsyncpal, 0);
        }
    }
}

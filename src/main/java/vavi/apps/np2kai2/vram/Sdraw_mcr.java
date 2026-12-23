// ported from np2kai: vram/sdraw.mcr

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.sdl.Scrnmng_h;
import vavi.apps.np2kai2.struct.RGB32;
import vavi.apps.np2kai2.struct.RGB32_anon;
import vavi.apps.np2kai2.struct._SDRAW;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sdraw.mcr
 */
@SuppressWarnings("unused")
public final class Sdraw_mcr {

    private Sdraw_mcr() {}

    public static final int sdraw8p = alloc(64, 4);
    public static final int sdraw8n = alloc(64, 4);
    public static final int sdraw16p = alloc(64, 4);
    public static final int sdraw16n = alloc(64, 4);
    public static final int sdraw24p = alloc(64, 4);
    public static final int sdraw24n = alloc(64, 4);
    public static final int sdraw32p = alloc(64, 4);
    public static final int sdraw32n = alloc(64, 4);

    public static final int fp_sdraw16n_0 = fn((Fn.V_II) Sdraw_mcr::sdraw16n_0);
    public static final int fp_sdraw16n_2 = fn((Fn.V_II) Sdraw_mcr::sdraw16n_2);
    public static final int fp_sdraw16n_2d = fn((Fn.V_II) Sdraw_mcr::sdraw16n_2d);
    public static final int fp_sdraw16n_2i = fn((Fn.V_II) Sdraw_mcr::sdraw16n_2i);
    public static final int fp_sdraw16n_2ie = fn((Fn.V_II) Sdraw_mcr::sdraw16n_2ie);
    public static final int fp_sdraw16n_g = fn((Fn.V_II) Sdraw_mcr::sdraw16n_g);
    public static final int fp_sdraw16n_gd = fn((Fn.V_II) Sdraw_mcr::sdraw16n_gd);
    public static final int fp_sdraw16n_gi = fn((Fn.V_II) Sdraw_mcr::sdraw16n_gi);
    public static final int fp_sdraw16n_gie = fn((Fn.V_II) Sdraw_mcr::sdraw16n_gie);
    public static final int fp_sdraw16n_t = fn((Fn.V_II) Sdraw_mcr::sdraw16n_t);
    public static final int fp_sdraw16n_td = fn((Fn.V_II) Sdraw_mcr::sdraw16n_td);
    public static final int fp_sdraw16n_ti = fn((Fn.V_II) Sdraw_mcr::sdraw16n_ti);
    public static final int fp_sdraw16p_0 = fn((Fn.V_II) Sdraw_mcr::sdraw16p_0);
    public static final int fp_sdraw16p_1 = fn((Fn.V_II) Sdraw_mcr::sdraw16p_1);
    public static final int fp_sdraw16p_1d = fn((Fn.V_II) Sdraw_mcr::sdraw16p_1d);
    public static final int fp_sdraw16p_2 = fn((Fn.V_II) Sdraw_mcr::sdraw16p_2);
    public static final int fp_sdraw16p_2d = fn((Fn.V_II) Sdraw_mcr::sdraw16p_2d);
    public static final int fp_sdraw16p_2i = fn((Fn.V_II) Sdraw_mcr::sdraw16p_2i);
    public static final int fp_sdraw16p_2ie = fn((Fn.V_II) Sdraw_mcr::sdraw16p_2ie);
    public static final int fp_sdraw16p_gi = fn((Fn.V_II) Sdraw_mcr::sdraw16p_gi);
    public static final int fp_sdraw16p_gie = fn((Fn.V_II) Sdraw_mcr::sdraw16p_gie);
    public static final int fp_sdraw16p_ti = fn((Fn.V_II) Sdraw_mcr::sdraw16p_ti);
    public static final int fp_sdraw24n_0 = fn((Fn.V_II) Sdraw_mcr::sdraw24n_0);
    public static final int fp_sdraw24n_2 = fn((Fn.V_II) Sdraw_mcr::sdraw24n_2);
    public static final int fp_sdraw24n_2d = fn((Fn.V_II) Sdraw_mcr::sdraw24n_2d);
    public static final int fp_sdraw24n_2i = fn((Fn.V_II) Sdraw_mcr::sdraw24n_2i);
    public static final int fp_sdraw24n_2ie = fn((Fn.V_II) Sdraw_mcr::sdraw24n_2ie);
    public static final int fp_sdraw24n_g = fn((Fn.V_II) Sdraw_mcr::sdraw24n_g);
    public static final int fp_sdraw24n_gd = fn((Fn.V_II) Sdraw_mcr::sdraw24n_gd);
    public static final int fp_sdraw24n_gi = fn((Fn.V_II) Sdraw_mcr::sdraw24n_gi);
    public static final int fp_sdraw24n_gie = fn((Fn.V_II) Sdraw_mcr::sdraw24n_gie);
    public static final int fp_sdraw24n_t = fn((Fn.V_II) Sdraw_mcr::sdraw24n_t);
    public static final int fp_sdraw24n_td = fn((Fn.V_II) Sdraw_mcr::sdraw24n_td);
    public static final int fp_sdraw24n_ti = fn((Fn.V_II) Sdraw_mcr::sdraw24n_ti);
    public static final int fp_sdraw24p_0 = fn((Fn.V_II) Sdraw_mcr::sdraw24p_0);
    public static final int fp_sdraw24p_1 = fn((Fn.V_II) Sdraw_mcr::sdraw24p_1);
    public static final int fp_sdraw24p_1d = fn((Fn.V_II) Sdraw_mcr::sdraw24p_1d);
    public static final int fp_sdraw24p_2 = fn((Fn.V_II) Sdraw_mcr::sdraw24p_2);
    public static final int fp_sdraw24p_2d = fn((Fn.V_II) Sdraw_mcr::sdraw24p_2d);
    public static final int fp_sdraw24p_2i = fn((Fn.V_II) Sdraw_mcr::sdraw24p_2i);
    public static final int fp_sdraw24p_2ie = fn((Fn.V_II) Sdraw_mcr::sdraw24p_2ie);
    public static final int fp_sdraw24p_gi = fn((Fn.V_II) Sdraw_mcr::sdraw24p_gi);
    public static final int fp_sdraw24p_gie = fn((Fn.V_II) Sdraw_mcr::sdraw24p_gie);
    public static final int fp_sdraw24p_ti = fn((Fn.V_II) Sdraw_mcr::sdraw24p_ti);
    public static final int fp_sdraw32n_0 = fn((Fn.V_II) Sdraw_mcr::sdraw32n_0);
    public static final int fp_sdraw32n_2 = fn((Fn.V_II) Sdraw_mcr::sdraw32n_2);
    public static final int fp_sdraw32n_2d = fn((Fn.V_II) Sdraw_mcr::sdraw32n_2d);
    public static final int fp_sdraw32n_2i = fn((Fn.V_II) Sdraw_mcr::sdraw32n_2i);
    public static final int fp_sdraw32n_2ie = fn((Fn.V_II) Sdraw_mcr::sdraw32n_2ie);
    public static final int fp_sdraw32n_g = fn((Fn.V_II) Sdraw_mcr::sdraw32n_g);
    public static final int fp_sdraw32n_gd = fn((Fn.V_II) Sdraw_mcr::sdraw32n_gd);
    public static final int fp_sdraw32n_gi = fn((Fn.V_II) Sdraw_mcr::sdraw32n_gi);
    public static final int fp_sdraw32n_gie = fn((Fn.V_II) Sdraw_mcr::sdraw32n_gie);
    public static final int fp_sdraw32n_t = fn((Fn.V_II) Sdraw_mcr::sdraw32n_t);
    public static final int fp_sdraw32n_td = fn((Fn.V_II) Sdraw_mcr::sdraw32n_td);
    public static final int fp_sdraw32n_ti = fn((Fn.V_II) Sdraw_mcr::sdraw32n_ti);
    public static final int fp_sdraw32p_0 = fn((Fn.V_II) Sdraw_mcr::sdraw32p_0);
    public static final int fp_sdraw32p_1 = fn((Fn.V_II) Sdraw_mcr::sdraw32p_1);
    public static final int fp_sdraw32p_1d = fn((Fn.V_II) Sdraw_mcr::sdraw32p_1d);
    public static final int fp_sdraw32p_2 = fn((Fn.V_II) Sdraw_mcr::sdraw32p_2);
    public static final int fp_sdraw32p_2d = fn((Fn.V_II) Sdraw_mcr::sdraw32p_2d);
    public static final int fp_sdraw32p_2i = fn((Fn.V_II) Sdraw_mcr::sdraw32p_2i);
    public static final int fp_sdraw32p_2ie = fn((Fn.V_II) Sdraw_mcr::sdraw32p_2ie);
    public static final int fp_sdraw32p_gi = fn((Fn.V_II) Sdraw_mcr::sdraw32p_gi);
    public static final int fp_sdraw32p_gie = fn((Fn.V_II) Sdraw_mcr::sdraw32p_gie);
    public static final int fp_sdraw32p_ti = fn((Fn.V_II) Sdraw_mcr::sdraw32p_ti);
    public static final int fp_sdraw8n_0 = fn((Fn.V_II) Sdraw_mcr::sdraw8n_0);
    public static final int fp_sdraw8n_2 = fn((Fn.V_II) Sdraw_mcr::sdraw8n_2);
    public static final int fp_sdraw8n_2d = fn((Fn.V_II) Sdraw_mcr::sdraw8n_2d);
    public static final int fp_sdraw8n_2i = fn((Fn.V_II) Sdraw_mcr::sdraw8n_2i);
    public static final int fp_sdraw8n_2ie = fn((Fn.V_II) Sdraw_mcr::sdraw8n_2ie);
    public static final int fp_sdraw8n_g = fn((Fn.V_II) Sdraw_mcr::sdraw8n_g);
    public static final int fp_sdraw8n_gd = fn((Fn.V_II) Sdraw_mcr::sdraw8n_gd);
    public static final int fp_sdraw8n_gi = fn((Fn.V_II) Sdraw_mcr::sdraw8n_gi);
    public static final int fp_sdraw8n_gie = fn((Fn.V_II) Sdraw_mcr::sdraw8n_gie);
    public static final int fp_sdraw8n_t = fn((Fn.V_II) Sdraw_mcr::sdraw8n_t);
    public static final int fp_sdraw8n_td = fn((Fn.V_II) Sdraw_mcr::sdraw8n_td);
    public static final int fp_sdraw8n_ti = fn((Fn.V_II) Sdraw_mcr::sdraw8n_ti);
    public static final int fp_sdraw8p_0 = fn((Fn.V_II) Sdraw_mcr::sdraw8p_0);
    public static final int fp_sdraw8p_1 = fn((Fn.V_II) Sdraw_mcr::sdraw8p_1);
    public static final int fp_sdraw8p_1d = fn((Fn.V_II) Sdraw_mcr::sdraw8p_1d);
    public static final int fp_sdraw8p_2 = fn((Fn.V_II) Sdraw_mcr::sdraw8p_2);
    public static final int fp_sdraw8p_2d = fn((Fn.V_II) Sdraw_mcr::sdraw8p_2d);
    public static final int fp_sdraw8p_2i = fn((Fn.V_II) Sdraw_mcr::sdraw8p_2i);
    public static final int fp_sdraw8p_2ie = fn((Fn.V_II) Sdraw_mcr::sdraw8p_2ie);
    public static final int fp_sdraw8p_gi = fn((Fn.V_II) Sdraw_mcr::sdraw8p_gi);
    public static final int fp_sdraw8p_gie = fn((Fn.V_II) Sdraw_mcr::sdraw8p_gie);
    public static final int fp_sdraw8p_ti = fn((Fn.V_II) Sdraw_mcr::sdraw8p_ti);

    /** initial values of the static data */
    public static void init_() {
        init32(sdraw8p, fp_sdraw8p_0, fp_sdraw8p_1, fp_sdraw8p_1, fp_sdraw8p_2, fp_sdraw8p_0, fp_sdraw8p_ti, fp_sdraw8p_gi, fp_sdraw8p_2i, fp_sdraw8p_0, fp_sdraw8p_ti, fp_sdraw8p_gie, fp_sdraw8p_2ie, fp_sdraw8p_0, fp_sdraw8p_1d, fp_sdraw8p_1d, fp_sdraw8p_2d);
        init32(sdraw8n, fp_sdraw8n_0, fp_sdraw8n_t, fp_sdraw8n_g, fp_sdraw8n_2, fp_sdraw8n_0, fp_sdraw8n_ti, fp_sdraw8n_gi, fp_sdraw8n_2i, fp_sdraw8n_0, fp_sdraw8n_ti, fp_sdraw8n_gie, fp_sdraw8n_2ie, fp_sdraw8n_0, fp_sdraw8n_td, fp_sdraw8n_gd, fp_sdraw8n_2d);
        init32(sdraw16p, fp_sdraw16p_0, fp_sdraw16p_1, fp_sdraw16p_1, fp_sdraw16p_2, fp_sdraw16p_0, fp_sdraw16p_ti, fp_sdraw16p_gi, fp_sdraw16p_2i, fp_sdraw16p_0, fp_sdraw16p_ti, fp_sdraw16p_gie, fp_sdraw16p_2ie, fp_sdraw16p_0, fp_sdraw16p_1d, fp_sdraw16p_1d, fp_sdraw16p_2d);
        init32(sdraw16n, fp_sdraw16n_0, fp_sdraw16n_t, fp_sdraw16n_g, fp_sdraw16n_2, fp_sdraw16n_0, fp_sdraw16n_ti, fp_sdraw16n_gi, fp_sdraw16n_2i, fp_sdraw16n_0, fp_sdraw16n_ti, fp_sdraw16n_gie, fp_sdraw16n_2ie, fp_sdraw16n_0, fp_sdraw16n_td, fp_sdraw16n_gd, fp_sdraw16n_2d);
        init32(sdraw24p, fp_sdraw24p_0, fp_sdraw24p_1, fp_sdraw24p_1, fp_sdraw24p_2, fp_sdraw24p_0, fp_sdraw24p_ti, fp_sdraw24p_gi, fp_sdraw24p_2i, fp_sdraw24p_0, fp_sdraw24p_ti, fp_sdraw24p_gie, fp_sdraw24p_2ie, fp_sdraw24p_0, fp_sdraw24p_1d, fp_sdraw24p_1d, fp_sdraw24p_2d);
        init32(sdraw24n, fp_sdraw24n_0, fp_sdraw24n_t, fp_sdraw24n_g, fp_sdraw24n_2, fp_sdraw24n_0, fp_sdraw24n_ti, fp_sdraw24n_gi, fp_sdraw24n_2i, fp_sdraw24n_0, fp_sdraw24n_ti, fp_sdraw24n_gie, fp_sdraw24n_2ie, fp_sdraw24n_0, fp_sdraw24n_td, fp_sdraw24n_gd, fp_sdraw24n_2d);
        init32(sdraw32p, fp_sdraw32p_0, fp_sdraw32p_1, fp_sdraw32p_1, fp_sdraw32p_2, fp_sdraw32p_0, fp_sdraw32p_ti, fp_sdraw32p_gi, fp_sdraw32p_2i, fp_sdraw32p_0, fp_sdraw32p_ti, fp_sdraw32p_gie, fp_sdraw32p_2ie, fp_sdraw32p_0, fp_sdraw32p_1d, fp_sdraw32p_1d, fp_sdraw32p_2d);
        init32(sdraw32n, fp_sdraw32n_0, fp_sdraw32n_t, fp_sdraw32n_g, fp_sdraw32n_2, fp_sdraw32n_0, fp_sdraw32n_ti, fp_sdraw32n_gi, fp_sdraw32n_2i, fp_sdraw32n_0, fp_sdraw32n_ti, fp_sdraw32n_gie, fp_sdraw32n_2ie, fp_sdraw32n_0, fp_sdraw32n_td, fp_sdraw32n_gd, fp_sdraw32n_2d);
    }

    /**
     * ---- plasma display
     * vram off
     */
    public static void sdraw8p_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(p, Palettes_h.NP2PAL_TEXT2 + Scrndraw_h.START_PAL);
                    p += ld32(sdraw + _SDRAW.xalign);
                }
                p -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.dst, p);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text or grph 1プレーン
     */
    public static void sdraw8p_1(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st8(q, ldu8(p + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph
     */
    public static void sdraw8p_2(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + (grph:interleave)
     */
    public static void sdraw8p_ti(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st8(q, ldu8(p + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(q, (ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT + Scrndraw_h.START_PAL);
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave
     */
    public static void sdraw8p_gi(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0) {
                        st8(q, ldu8(p + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(q, Palettes_h.NP2PAL_TEXT + Scrndraw_h.START_PAL);
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave
     */
    public static void sdraw8p_2i(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(r, (ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT + Scrndraw_h.START_PAL);
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave ex
     */
    public static void sdraw8p_gie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st8(q, ldu8(p + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(q, ldu8(p + x) + Palettes_h.NP2PAL_SKIP + Scrndraw_h.START_PAL & 0xff);
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave ex
     */
    public static void sdraw8p_2ie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x) >> 4;
                    if (c == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PALS_TXT & 0xff;
                    }
                    st8(r, c + Palettes_h.NP2PAL_TEXT + Scrndraw_h.START_PAL & 0xff);
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text or grph 1プレーン(15kHz)
     */
    public static void sdraw8p_1d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                        st8(q, c + Scrndraw_h.START_PAL & 0xff);
                        st8(q + a, c + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph (15kHz)
     */
    public static void sdraw8p_2d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        c = ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH;
                        st8(r, c + Scrndraw_h.START_PAL & 0xff);
                        st8(r + a, c + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * vram off
     */
    public static void sdraw8n_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(p, Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    p += ld32(sdraw + _SDRAW.xalign);
                    st8(p, Palettes_h.NP2PAL_TEXT2 + Scrndraw_h.START_PAL);
                }
                p -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.dst, p);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text 1プレーン
     */
    public static void sdraw8n_t(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, (ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(q, ldu8(p + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st8(q, Palettes_h.NP2PAL_TEXT2 + Scrndraw_h.START_PAL);
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph 1プレーン
     */
    public static void sdraw8n_g(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st8(q, ldu8(p + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph
     */
    public static void sdraw8n_2(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(r, (ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st8(r, ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                } else {
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + (grph:interleave)
     */
    public static void sdraw8n_ti(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, (ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st8(q, ldu8(p + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st8(q, Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL);
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st8(q, (ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(q, (ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT + Scrndraw_h.START_PAL);
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st8(q, Palettes_h.NP2PAL_TEXT + Scrndraw_h.START_PAL);
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave
     */
    public static void sdraw8n_gi(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st8(q, ldu8(p + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st8(q, Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    st8(q, Palettes_h.NP2PAL_TEXT + Scrndraw_h.START_PAL);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave
     */
    public static void sdraw8n_2i(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(r, (ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st8(r, ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                } else {
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st8(r, (ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(r, (ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT + Scrndraw_h.START_PAL);
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                st8(r, Palettes_h.NP2PAL_TEXT + Scrndraw_h.START_PAL);
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave ex
     */
    public static void sdraw8n_gie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                st8(q, Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st8(q, ldu8(p + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st8(q, Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    st8(q, ldu8(p + x) + Palettes_h.NP2PAL_SKIP + Scrndraw_h.START_PAL & 0xff);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave ex
     */
    public static void sdraw8n_2ie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                st8(r, (ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st8(r, ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH + Scrndraw_h.START_PAL & 0xff);
                } else {
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st8(r, (ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x) >> 4;
                    if (c == 0) {
                        c = ldu8(p + (x - 1)) + Palettes_h.NP2PALS_TXT & 0xff;
                    }
                    st8(r, c + Palettes_h.NP2PAL_TEXT + Scrndraw_h.START_PAL & 0xff);
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                st8(r, ldu8(p + (x - 1)) + Palettes_h.NP2PAL_SKIP + Scrndraw_h.START_PAL & 0xff);
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text 1プレーン (15kHz)
     */
    public static void sdraw8n_td(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                c = (ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3;
                st8(q, c + Scrndraw_h.START_PAL & 0xff);
                st8(q + a, c + Scrndraw_h.START_PAL & 0xff);
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                    st8(q, c + Scrndraw_h.START_PAL & 0xff);
                    st8(q + a, c + Scrndraw_h.START_PAL & 0xff);
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st8(q, Palettes_h.NP2PAL_TEXT2 + Scrndraw_h.START_PAL);
                st8(q + a, Palettes_h.NP2PAL_TEXT2 + Scrndraw_h.START_PAL);
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph 1プレーン (15kHz)
     */
    public static void sdraw8n_gd(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                st8(q + a, Palettes_h.NP2PAL_TEXT3 + Scrndraw_h.START_PAL);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                        st8(q, c + Scrndraw_h.START_PAL & 0xff);
                        st8(q + a, c + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph (15kHz)
     */
    public static void sdraw8n_2d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                c = (ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3;
                st8(r, c + Scrndraw_h.START_PAL & 0xff);
                st8(r + a, c + Scrndraw_h.START_PAL & 0xff);
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        c = ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH;
                        st8(r, c + Scrndraw_h.START_PAL & 0xff);
                        st8(r + a, c + Scrndraw_h.START_PAL & 0xff);
                    } else {
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    c = ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH;
                    st8(r, c + Scrndraw_h.START_PAL & 0xff);
                    st8(r + a, c + Scrndraw_h.START_PAL & 0xff);
                } else {
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * ---- plasma display
     * vram off
     */
    public static void sdraw16p_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st16(p, ldu16(Palettes.np2_pal16 + 84));
                    p += ld32(sdraw + _SDRAW.xalign);
                }
                p -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.dst, p);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text or grph 1プレーン
     */
    public static void sdraw16p_1(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph
     */
    public static void sdraw16p_2(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st16(r, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + (grph:interleave)
     */
    public static void sdraw16p_ti(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st16(q, ldu16(Palettes.np2_pal16 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT) * 2));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave
     */
    public static void sdraw16p_gi(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0) {
                        st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st16(q, ldu16(Palettes.np2_pal16));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave
     */
    public static void sdraw16p_2i(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st16(r, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st16(r, ldu16(Palettes.np2_pal16 + ((ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT) * 2));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave ex
     */
    public static void sdraw16p_gie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_SKIP) * 2));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave ex
     */
    public static void sdraw16p_2ie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st16(r, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x) >> 4;
                    if (c == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PALS_TXT & 0xff;
                    }
                    st16(r, ldu16(Palettes.np2_pal16 + (c + Palettes_h.NP2PAL_TEXT) * 2));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text or grph 1プレーン(15kHz)
     */
    public static void sdraw16p_1d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                        st16(q, ldu16(Palettes.np2_pal16 + c * 2));
                        st16(q + a, ldu16(Palettes.np2_pal16 + c * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q + a, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph (15kHz)
     */
    public static void sdraw16p_2d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        c = ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH;
                        st16(r, ldu16(Palettes.np2_pal16 + c * 2));
                        st16(r + a, ldu16(Palettes.np2_pal16 + c * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(r + a, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * vram off
     */
    public static void sdraw16n_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st16(p, ldu16(Palettes.np2_pal16 + 340));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    p += ld32(sdraw + _SDRAW.xalign);
                    st16(p, ldu16(Palettes.np2_pal16 + 84));
                }
                p -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.dst, p);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text 1プレーン
     */
    public static void sdraw16n_t(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st16(q, ldu16(Palettes.np2_pal16 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * 2));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st16(q, ldu16(Palettes.np2_pal16 + 84));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph 1プレーン
     */
    public static void sdraw16n_g(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st16(q, ldu16(Palettes.np2_pal16 + 340));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph
     */
    public static void sdraw16n_2(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st16(r, ldu16(Palettes.np2_pal16 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * 2));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st16(r, ldu16(Palettes.np2_pal16 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                            st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st16(r, ldu16(Palettes.np2_pal16 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * 2));
                } else {
                    {
                        int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                        st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                    }
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + (grph:interleave)
     */
    public static void sdraw16n_ti(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st16(q, ldu16(Palettes.np2_pal16 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * 2));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st16(q, ldu16(Palettes.np2_pal16 + 52));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st16(q, ldu16(Palettes.np2_pal16 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * 2));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st16(q, ldu16(Palettes.np2_pal16 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT) * 2));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st16(q, ldu16(Palettes.np2_pal16));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave
     */
    public static void sdraw16n_gi(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st16(q, ldu16(Palettes.np2_pal16 + 340));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st16(q, ldu16(Palettes.np2_pal16 + 340));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    st16(q, ldu16(Palettes.np2_pal16));
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave
     */
    public static void sdraw16n_2i(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st16(r, ldu16(Palettes.np2_pal16 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * 2));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st16(r, ldu16(Palettes.np2_pal16 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                            st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st16(r, ldu16(Palettes.np2_pal16 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * 2));
                } else {
                    {
                        int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                        st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                    }
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st16(r, ldu16(Palettes.np2_pal16 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * 2));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st16(r, ldu16(Palettes.np2_pal16 + ((ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT) * 2));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                st16(r, ldu16(Palettes.np2_pal16));
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave ex
     */
    public static void sdraw16n_gie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                st16(q, ldu16(Palettes.np2_pal16 + 340));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st16(q, ldu16(Palettes.np2_pal16 + 340));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_SKIP) * 2));
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave ex
     */
    public static void sdraw16n_2ie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                st16(r, ldu16(Palettes.np2_pal16 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * 2));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st16(r, ldu16(Palettes.np2_pal16 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                            st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st16(r, ldu16(Palettes.np2_pal16 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * 2));
                } else {
                    {
                        int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                        st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                    }
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st16(r, ldu16(Palettes.np2_pal16 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * 2));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x) >> 4;
                    if (c == 0) {
                        c = ldu8(p + (x - 1)) + Palettes_h.NP2PALS_TXT & 0xff;
                    }
                    st16(r, ldu16(Palettes.np2_pal16 + (c + Palettes_h.NP2PAL_TEXT) * 2));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                st16(r, ldu16(Palettes.np2_pal16 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_SKIP) * 2));
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text 1プレーン (15kHz)
     */
    public static void sdraw16n_td(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                c = (ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3;
                st16(q, ldu16(Palettes.np2_pal16 + c * 2));
                st16(q + a, ldu16(Palettes.np2_pal16 + c * 2));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                    st16(q, ldu16(Palettes.np2_pal16 + c * 2));
                    st16(q + a, ldu16(Palettes.np2_pal16 + c * 2));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st16(q, ldu16(Palettes.np2_pal16 + 84));
                st16(q + a, ldu16(Palettes.np2_pal16 + 84));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph 1プレーン (15kHz)
     */
    public static void sdraw16n_gd(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st16(q, ldu16(Palettes.np2_pal16 + 340));
                st16(q + a, ldu16(Palettes.np2_pal16 + 340));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                        st16(q, ldu16(Palettes.np2_pal16 + c * 2));
                        st16(q + a, ldu16(Palettes.np2_pal16 + c * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + ((y + 1) * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st16(q, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph (15kHz)
     */
    public static void sdraw16n_2d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                c = (ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3;
                st16(r, ldu16(Palettes.np2_pal16 + c * 2));
                st16(r + a, ldu16(Palettes.np2_pal16 + c * 2));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        c = ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH;
                        st16(r, ldu16(Palettes.np2_pal16 + c * 2));
                        st16(r + a, ldu16(Palettes.np2_pal16 + c * 2));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                            st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + ((y + 1) * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                            st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    c = ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH;
                    st16(r, ldu16(Palettes.np2_pal16 + c * 2));
                    st16(r + a, ldu16(Palettes.np2_pal16 + c * 2));
                } else {
                    {
                        int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                        st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                    }
                    {
                        int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + ((y + 1) * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                        st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                    }
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * ---- plasma display
     * vram off
     */
    public static void sdraw24p_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(p, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(p + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(p + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    p += ld32(sdraw + _SDRAW.xalign);
                }
                p -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.dst, p);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text or grph 1プレーン
     */
    public static void sdraw24p_1(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q, _vp >>> 16 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph
     */
    public static void sdraw24p_2(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(r, _vp >>> 16 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + (grph:interleave)
     */
    public static void sdraw24p_ti(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q, _vp >>> 16 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(q, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave
     */
    public static void sdraw24p_gi(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0) {
                        st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q, _vp >>> 16 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(q, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.r));
                    st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.g));
                    st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.b));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave
     */
    public static void sdraw24p_2i(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(r, _vp >>> 16 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(r, ldu8(Palettes.np2_pal32 + ((ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave ex
     */
    public static void sdraw24p_gie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q, _vp >>> 16 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave ex
     */
    public static void sdraw24p_2ie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(r, _vp >>> 16 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x) >> 4;
                    if (c == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PALS_TXT & 0xff;
                    }
                    st8(r, ldu8(Palettes.np2_pal32 + (c + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (c + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (c + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text or grph 1プレーン(15kHz)
     */
    public static void sdraw24p_1d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                        st8(q, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                        st8(q + a, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + a + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + a + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q, _vp >>> 16 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q + a, _vp >>> 16 & 0xFF);
                            st8(q + a + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + a + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph (15kHz)
     */
    public static void sdraw24p_2d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        c = ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH;
                        st8(r, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                        st8(r + a, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + a + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + a + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(r, _vp >>> 16 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(r + a, _vp >>> 16 & 0xFF);
                            st8(r + a + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(r + a + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * vram off
     */
    public static void sdraw24n_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(p, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(p + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(p + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    p += ld32(sdraw + _SDRAW.xalign);
                    st8(p, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(p + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(p + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                }
                p -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.dst, p);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text 1プレーン
     */
    public static void sdraw24n_t(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st8(q, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph 1プレーン
     */
    public static void sdraw24n_g(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q, _vp >>> 16 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph
     */
    public static void sdraw24n_2(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(r, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                            st8(r, _vp >>> 16 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st8(r, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                } else {
                    {
                        int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                        st8(r, _vp >>> 16 & 0xFF);
                        st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                        st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                    }
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + (grph:interleave)
     */
    public static void sdraw24n_ti(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q, _vp >>> 16 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st8(q, ldu8(Palettes.np2_pal32 + 26 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 26 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 26 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st8(q, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(q, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st8(q, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.b));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave
     */
    public static void sdraw24n_gi(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q, _vp >>> 16 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st8(q, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    st8(q, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.r));
                    st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.g));
                    st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.b));
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave
     */
    public static void sdraw24n_2i(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(r, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                            st8(r, _vp >>> 16 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st8(r, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                } else {
                    {
                        int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                        st8(r, _vp >>> 16 & 0xFF);
                        st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                        st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                    }
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st8(r, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(r, ldu8(Palettes.np2_pal32 + ((ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                st8(r, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.r));
                st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.g));
                st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + RGB32.p + RGB32_anon.b));
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave ex
     */
    public static void sdraw24n_gie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                st8(q, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q, _vp >>> 16 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st8(q, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave ex
     */
    public static void sdraw24n_2ie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                st8(r, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st8(r, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                            st8(r, _vp >>> 16 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st8(r, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                } else {
                    {
                        int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                        st8(r, _vp >>> 16 & 0xFF);
                        st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                        st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                    }
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st8(r, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x) >> 4;
                    if (c == 0) {
                        c = ldu8(p + (x - 1)) + Palettes_h.NP2PALS_TXT & 0xff;
                    }
                    st8(r, ldu8(Palettes.np2_pal32 + (c + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (c + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (c + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                st8(r, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text 1プレーン (15kHz)
     */
    public static void sdraw24n_td(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                c = (ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3;
                st8(q, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                st8(q + a, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + a + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + a + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                    st8(q, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    st8(q + a, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(q + a + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(q + a + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st8(q, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                st8(q + a, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + a + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + a + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph 1プレーン (15kHz)
     */
    public static void sdraw24n_gd(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                st8(q + a, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + a + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + a + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                        st8(q, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                        st8(q + a, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + a + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + a + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q, _vp >>> 16 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + ((y + 1) * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                            st8(q, _vp >>> 16 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(q + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph (15kHz)
     */
    public static void sdraw24n_2d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                c = (ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3;
                st8(r, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                st8(r + a, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(r + a + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(r + a + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        c = ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH;
                        st8(r, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                        st8(r + a, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + a + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + a + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                            st8(r, _vp >>> 16 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                        {
                            int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + ((y + 1) * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                            st8(r, _vp >>> 16 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                            st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    c = ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH;
                    st8(r, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    st8(r + a, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(r + a + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(r + a + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                } else {
                    {
                        int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                        st8(r, _vp >>> 16 & 0xFF);
                        st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                        st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                    }
                    {
                        int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + ((y + 1) * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                        st8(r, _vp >>> 16 & 0xFF);
                        st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                        st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                    }
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * ---- plasma display
     * vram off
     */
    public static void sdraw32p_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st32(p, ld32(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.d));
                    p += ld32(sdraw + _SDRAW.xalign);
                }
                p -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.dst, p);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text or grph 1プレーン
     */
    public static void sdraw32p_1(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(q, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph
     */
    public static void sdraw32p_2(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st32(r, ld32(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + (grph:interleave)
     */
    public static void sdraw32p_ti(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(q, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st32(q, ld32(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.d));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave
     */
    public static void sdraw32p_gi(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0) {
                        st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(q, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st32(q, ld32(Palettes.np2_pal32 + RGB32.d));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave
     */
    public static void sdraw32p_2i(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st32(r, ld32(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st32(r, ld32(Palettes.np2_pal32 + ((ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.d));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave ex
     */
    public static void sdraw32p_gie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(q, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.d));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave ex
     */
    public static void sdraw32p_2ie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st32(r, ld32(Palettes.np2_pal32 + (ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x) >> 4;
                    if (c == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PALS_TXT & 0xff;
                    }
                    st32(r, ld32(Palettes.np2_pal32 + (c + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.d));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text or grph 1プレーン(15kHz)
     */
    public static void sdraw32p_1d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                        st32(q, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                        st32(q + a, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(q, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                        st32(q + a, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph (15kHz)
     */
    public static void sdraw32p_2d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        c = ldu8(p + x) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH;
                        st32(r, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                        st32(r + a, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                        st32(r + a, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * vram off
     */
    public static void sdraw32n_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st32(p, ld32(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.d));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    p += ld32(sdraw + _SDRAW.xalign);
                    st32(p, ld32(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.d));
                }
                p -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.dst, p);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text 1プレーン
     */
    public static void sdraw32n_t(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st32(q, ld32(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.d));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st32(q, ld32(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.d));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph 1プレーン
     */
    public static void sdraw32n_g(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st32(q, ld32(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.d));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(q, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph
     */
    public static void sdraw32n_2(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st32(r, ld32(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.d));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st32(r, ld32(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4));
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st32(r, ld32(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                } else {
                    st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4));
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + (grph:interleave)
     */
    public static void sdraw32n_ti(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st32(q, ld32(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.d));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || Sdraw.bVFImport == 0) {
                        st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(q, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st32(q, ld32(Palettes.np2_pal32 + 26 * RGB32.SIZEOF + RGB32.d));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st32(q, ld32(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.d));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st32(q, ld32(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.d));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st32(q, ld32(Palettes.np2_pal32 + RGB32.d));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave
     */
    public static void sdraw32n_gi(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st32(q, ld32(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.d));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(q, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st32(q, ld32(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.d));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    st32(q, ld32(Palettes.np2_pal32 + RGB32.d));
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave
     */
    public static void sdraw32n_2i(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st32(r, ld32(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.d));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st32(r, ld32(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4));
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st32(r, ld32(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                } else {
                    st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4));
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st32(r, ld32(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.d));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st32(r, ld32(Palettes.np2_pal32 + ((ldu8(q + x) >> 4) + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.d));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                st32(r, ld32(Palettes.np2_pal32 + RGB32.d));
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph:interleave ex
     */
    public static void sdraw32n_gie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                st32(q, ld32(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.d));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(q, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st32(q, ld32(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.d));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.d));
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph:interleave ex
     */
    public static void sdraw32n_2ie(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(sdraw + _SDRAW.dirty + (y + 1), ldu8(sdraw + _SDRAW.dirty + (y + 1)) | 0xff);
                st32(r, ld32(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.d));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        st32(r, ld32(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4));
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    st32(r, ld32(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH) * RGB32.SIZEOF + RGB32.d));
                } else {
                    st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4));
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            if (ldu8(sdraw + _SDRAW.dirty + (y + 1)) != 0) {
                st32(r, ld32(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.d));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x) >> 4;
                    if (c == 0) {
                        c = ldu8(p + (x - 1)) + Palettes_h.NP2PALS_TXT & 0xff;
                    }
                    st32(r, ld32(Palettes.np2_pal32 + (c + Palettes_h.NP2PAL_TEXT) * RGB32.SIZEOF + RGB32.d));
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                st32(r, ld32(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_SKIP) * RGB32.SIZEOF + RGB32.d));
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += 2048;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += ld32(sdraw + _SDRAW.yalign);
            y += 2;
        } while (y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text 1プレーン (15kHz)
     */
    public static void sdraw32n_td(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                c = (ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXT3;
                st32(q, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                st32(q + a, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                    st32(q, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                    st32(q + a, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st32(q, ld32(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.d));
                st32(q + a, ld32(Palettes.np2_pal32 + 42 * RGB32.SIZEOF + RGB32.d));
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * grph 1プレーン (15kHz)
     */
    public static void sdraw32n_gd(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st32(q, ld32(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.d));
                st32(q + a, ld32(Palettes.np2_pal32 + 170 * RGB32.SIZEOF + RGB32.d));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        c = ldu8(p + x) + Palettes_h.NP2PAL_GRPH;
                        st32(q, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                        st32(q + a, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(q, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                        st32(q, ld32(ld32(sdraw + _SDRAW.vfDest) + ((y + 1) * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                    }
                }
                q -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.dst, q);
        st32(sdraw + _SDRAW.y, y);
    }

    /**
     * text + grph (15kHz)
     */
    public static void sdraw32n_2d(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int r = 0;
        int a = 0;
        int y = 0;
        int x = 0;
        int c = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.src2);
        r = ld32(sdraw + _SDRAW.dst);
        a = ld32(sdraw + _SDRAW.yalign);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                c = (ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3;
                st32(r, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                st32(r + a, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    if (Sdraw.bVFEnable == 0 || ldu8(q + x) != 0) {
                        c = ldu8(p + (x - 1)) + ldu8(q + x) + Palettes_h.NP2PAL_GRPH;
                        st32(r, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                        st32(r + a, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                    } else {
                        st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4));
                        st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + ((y + 1) * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4));
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                if (Sdraw.bVFEnable == 0) {
                    c = ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPH;
                    st32(r, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                    st32(r + a, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                } else {
                    st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4));
                    st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + ((y + 1) * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4));
                }
                r -= ld32(sdraw + _SDRAW.xbytes);
            }
            p += Scrndraw_h.SURFACE_WIDTH;
            q += Scrndraw_h.SURFACE_WIDTH;
            r += a * 2;
        } while (++y < maxy);
        st32(sdraw + _SDRAW.src, p);
        st32(sdraw + _SDRAW.src2, q);
        st32(sdraw + _SDRAW.dst, r);
        st32(sdraw + _SDRAW.y, y);
    }
}

// ported from np2kai: vram/sdrawex.mcr

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.sdl.Scrnmng_h;
import vavi.apps.np2kai2.struct.RGB32;
import vavi.apps.np2kai2.struct.RGB32_anon;
import vavi.apps.np2kai2.struct._SDRAW;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sdrawex.mcr
 */
@SuppressWarnings("unused")
public final class Sdrawex_mcr {

    private Sdrawex_mcr() {}

    public static final int sdraw16pex = alloc(16, 4);
    public static final int sdraw16nex = alloc(16, 4);
    public static final int sdraw24pex = alloc(16, 4);
    public static final int sdraw24nex = alloc(16, 4);
    public static final int sdraw32pex = alloc(16, 4);
    public static final int sdraw32nex = alloc(16, 4);

    public static final int fp_sdraw16nex_0 = fn((Fn.V_II) Sdrawex_mcr::sdraw16nex_0);
    public static final int fp_sdraw16nex_2 = fn((Fn.V_II) Sdrawex_mcr::sdraw16nex_2);
    public static final int fp_sdraw16nex_g = fn((Fn.V_II) Sdrawex_mcr::sdraw16nex_g);
    public static final int fp_sdraw16nex_t = fn((Fn.V_II) Sdrawex_mcr::sdraw16nex_t);
    public static final int fp_sdraw16pex_0 = fn((Fn.V_II) Sdrawex_mcr::sdraw16pex_0);
    public static final int fp_sdraw16pex_2 = fn((Fn.V_II) Sdrawex_mcr::sdraw16pex_2);
    public static final int fp_sdraw16pex_g = fn((Fn.V_II) Sdrawex_mcr::sdraw16pex_g);
    public static final int fp_sdraw16pex_t = fn((Fn.V_II) Sdrawex_mcr::sdraw16pex_t);
    public static final int fp_sdraw24nex_0 = fn((Fn.V_II) Sdrawex_mcr::sdraw24nex_0);
    public static final int fp_sdraw24nex_2 = fn((Fn.V_II) Sdrawex_mcr::sdraw24nex_2);
    public static final int fp_sdraw24nex_g = fn((Fn.V_II) Sdrawex_mcr::sdraw24nex_g);
    public static final int fp_sdraw24nex_t = fn((Fn.V_II) Sdrawex_mcr::sdraw24nex_t);
    public static final int fp_sdraw24pex_0 = fn((Fn.V_II) Sdrawex_mcr::sdraw24pex_0);
    public static final int fp_sdraw24pex_2 = fn((Fn.V_II) Sdrawex_mcr::sdraw24pex_2);
    public static final int fp_sdraw24pex_g = fn((Fn.V_II) Sdrawex_mcr::sdraw24pex_g);
    public static final int fp_sdraw24pex_t = fn((Fn.V_II) Sdrawex_mcr::sdraw24pex_t);
    public static final int fp_sdraw32nex_0 = fn((Fn.V_II) Sdrawex_mcr::sdraw32nex_0);
    public static final int fp_sdraw32nex_2 = fn((Fn.V_II) Sdrawex_mcr::sdraw32nex_2);
    public static final int fp_sdraw32nex_g = fn((Fn.V_II) Sdrawex_mcr::sdraw32nex_g);
    public static final int fp_sdraw32nex_t = fn((Fn.V_II) Sdrawex_mcr::sdraw32nex_t);
    public static final int fp_sdraw32pex_0 = fn((Fn.V_II) Sdrawex_mcr::sdraw32pex_0);
    public static final int fp_sdraw32pex_2 = fn((Fn.V_II) Sdrawex_mcr::sdraw32pex_2);
    public static final int fp_sdraw32pex_g = fn((Fn.V_II) Sdrawex_mcr::sdraw32pex_g);
    public static final int fp_sdraw32pex_t = fn((Fn.V_II) Sdrawex_mcr::sdraw32pex_t);

    /** initial values of the static data */
    public static void init_() {
        init32(sdraw16pex, fp_sdraw16pex_0, fp_sdraw16pex_t, fp_sdraw16pex_g, fp_sdraw16pex_2);
        init32(sdraw16nex, fp_sdraw16nex_0, fp_sdraw16nex_t, fp_sdraw16nex_g, fp_sdraw16nex_2);
        init32(sdraw24pex, fp_sdraw24pex_0, fp_sdraw24pex_t, fp_sdraw24pex_g, fp_sdraw24pex_2);
        init32(sdraw24nex, fp_sdraw24nex_0, fp_sdraw24nex_t, fp_sdraw24nex_g, fp_sdraw24nex_2);
        init32(sdraw32pex, fp_sdraw32pex_0, fp_sdraw32pex_t, fp_sdraw32pex_g, fp_sdraw32pex_2);
        init32(sdraw32nex, fp_sdraw32nex_0, fp_sdraw32nex_t, fp_sdraw32nex_g, fp_sdraw32nex_2);
    }

    /**
     * ---- plasma display
     * vram off
     */
    public static void sdraw16pex_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st16(p, ldu16(Palettes.np2_pal16 + 360));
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
     * text 1プレーン
     */
    public static void sdraw16pex_t(int sdraw, int maxy) {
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
                    st16(q, ldu16(Palettes.np2_pal16 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXTEX) * 2));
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
     * grph 1プレーン
     */
    public static void sdraw16pex_g(int sdraw, int maxy) {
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
                        st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX) * 2));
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
    public static void sdraw16pex_2(int sdraw, int maxy) {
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
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x);
                    if (c != 0) {
                        c = (c >> 4) + Palettes_h.NP2PAL_TEXTEX;
                        st16(r, ldu16(Palettes.np2_pal16 + c * 2));
                    } else {
                        if (Sdraw.bVFEnable != 0) {
                            {
                                int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                                st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                            }
                        } else {
                            c = ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX;
                            st16(r, ldu16(Palettes.np2_pal16 + c * 2));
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
     * vram off
     */
    public static void sdraw16nex_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st16(p, ldu16(Palettes.np2_pal16 + 380));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    p += ld32(sdraw + _SDRAW.xalign);
                    st16(p, ldu16(Palettes.np2_pal16 + 360));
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
    public static void sdraw16nex_t(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st16(q, ldu16(Palettes.np2_pal16 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXTEX3) * 2));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st16(q, ldu16(Palettes.np2_pal16 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXTEX) * 2));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st16(q, ldu16(Palettes.np2_pal16 + 360));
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
    public static void sdraw16nex_g(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st16(q, ldu16(Palettes.np2_pal16 + 380));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st16(q, ldu16(Palettes.np2_pal16 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX) * 2));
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
    public static void sdraw16nex_2(int sdraw, int maxy) {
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
                st16(r, ldu16(Palettes.np2_pal16 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * 2));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x);
                    if (c != 0) {
                        c = (c >> 4) + Palettes_h.NP2PAL_TEXTEX;
                        st16(r, ldu16(Palettes.np2_pal16 + c * 2));
                    } else {
                        if (Sdraw.bVFEnable != 0) {
                            {
                                int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                                st16(r, (_vp & 0xF8) >> 3 | (_vp & 0xFC00) >> 5 | (_vp & 0xF80000) >> 8);
                            }
                        } else {
                            c = ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPHEX;
                            st16(r, ldu16(Palettes.np2_pal16 + c * 2));
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                st16(r, ldu16(Palettes.np2_pal16 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPHEX) * 2));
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
     * ---- plasma display
     * vram off
     */
    public static void sdraw24pex_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(p, ldu8(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(p + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(p + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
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
     * text 1プレーン
     */
    public static void sdraw24pex_t(int sdraw, int maxy) {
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
                    st8(q, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXTEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXTEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXTEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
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
     * grph 1プレーン
     */
    public static void sdraw24pex_g(int sdraw, int maxy) {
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
                        st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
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
    public static void sdraw24pex_2(int sdraw, int maxy) {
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
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x);
                    if (c != 0) {
                        c = (c >> 4) + Palettes_h.NP2PAL_TEXTEX;
                        st8(r, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        if (Sdraw.bVFEnable != 0) {
                            {
                                int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4);
                                st8(r, _vp >>> 16 & 0xFF);
                                st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                                st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                            }
                        } else {
                            c = ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX;
                            st8(r, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                            st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                            st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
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
     * vram off
     */
    public static void sdraw24nex_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(p, ldu8(Palettes.np2_pal32 + 190 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(p + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 190 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(p + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 190 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    p += ld32(sdraw + _SDRAW.xalign);
                    st8(p, ldu8(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(p + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(p + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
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
    public static void sdraw24nex_t(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXTEX3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXTEX3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXTEX3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st8(q, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXTEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                    st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXTEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                    st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXTEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st8(q, ldu8(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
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
    public static void sdraw24nex_g(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st8(q, ldu8(Palettes.np2_pal32 + 190 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + 190 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + 190 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st8(q, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(q + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(q + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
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
    public static void sdraw24nex_2(int sdraw, int maxy) {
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
                st8(r, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x);
                    if (c != 0) {
                        c = (c >> 4) + Palettes_h.NP2PAL_TEXTEX;
                        st8(r, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                        st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                    } else {
                        if (Sdraw.bVFEnable != 0) {
                            {
                                int _vp = ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4);
                                st8(r, _vp >>> 16 & 0xFF);
                                st8(r + Scrnmng_h.RGB24_G, _vp >>> 8 & 0xFF);
                                st8(r + Scrnmng_h.RGB24_B, _vp & 0xFF);
                            }
                        } else {
                            c = ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPHEX;
                            st8(r, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                            st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                            st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                st8(r, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                st8(r + Scrnmng_h.RGB24_G, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                st8(r + Scrnmng_h.RGB24_B, ldu8(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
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
     * ---- plasma display
     * vram off
     */
    public static void sdraw32pex_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    st32(p, ld32(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.d));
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
     * text 1プレーン
     */
    public static void sdraw32pex_t(int sdraw, int maxy) {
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
                    st32(q, ld32(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXTEX) * RGB32.SIZEOF + RGB32.d));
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
     * grph 1プレーン
     */
    public static void sdraw32pex_g(int sdraw, int maxy) {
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
                        st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.d));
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
    public static void sdraw32pex_2(int sdraw, int maxy) {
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
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x);
                    if (c != 0) {
                        c = (c >> 4) + Palettes_h.NP2PAL_TEXTEX;
                        st32(r, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                    } else {
                        if (Sdraw.bVFEnable != 0) {
                            st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + x) * 4));
                        } else {
                            c = ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX;
                            st32(r, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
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
     * vram off
     */
    public static void sdraw32nex_0(int sdraw, int maxy) {
        int p = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st32(p, ld32(Palettes.np2_pal32 + 190 * RGB32.SIZEOF + RGB32.d));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    p += ld32(sdraw + _SDRAW.xalign);
                    st32(p, ld32(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.d));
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
    public static void sdraw32nex_t(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st32(q, ld32(Palettes.np2_pal32 + ((ldu8(p) >> 4) + Palettes_h.NP2PAL_TEXTEX3) * RGB32.SIZEOF + RGB32.d));
                q += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    st32(q, ld32(Palettes.np2_pal32 + ((ldu8(p + x) >> 4) + Palettes_h.NP2PAL_TEXTEX) * RGB32.SIZEOF + RGB32.d));
                    q += ld32(sdraw + _SDRAW.xalign);
                }
                st32(q, ld32(Palettes.np2_pal32 + 180 * RGB32.SIZEOF + RGB32.d));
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
    public static void sdraw32nex_g(int sdraw, int maxy) {
        int p = 0;
        int q = 0;
        int y = 0;
        int x = 0;
        p = ld32(sdraw + _SDRAW.src);
        q = ld32(sdraw + _SDRAW.dst);
        y = ld32(sdraw + _SDRAW.y);
        do {
            if (ldu8(sdraw + _SDRAW.dirty + y) != 0) {
                st32(q, ld32(Palettes.np2_pal32 + 190 * RGB32.SIZEOF + RGB32.d));
                for (x = 0; x < ld32(sdraw + _SDRAW.width); x++) {
                    q += ld32(sdraw + _SDRAW.xalign);
                    if (Sdraw.bVFEnable == 0) {
                        st32(q, ld32(Palettes.np2_pal32 + (ldu8(p + x) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.d));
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
    public static void sdraw32nex_2(int sdraw, int maxy) {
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
                st32(r, ld32(Palettes.np2_pal32 + ((ldu8(q) >> 4) + Palettes_h.NP2PAL_TEXT3) * RGB32.SIZEOF + RGB32.d));
                r += ld32(sdraw + _SDRAW.xalign);
                for (x = 1; x < ld32(sdraw + _SDRAW.width); x++) {
                    c = ldu8(q + x);
                    if (c != 0) {
                        c = (c >> 4) + Palettes_h.NP2PAL_TEXTEX;
                        st32(r, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                    } else {
                        if (Sdraw.bVFEnable != 0) {
                            st32(r, ld32(ld32(sdraw + _SDRAW.vfDest) + (y * ldu16(sdraw + _SDRAW.vfW) + (x - 1)) * 4));
                        } else {
                            c = ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPHEX;
                            st32(r, ld32(Palettes.np2_pal32 + c * RGB32.SIZEOF + RGB32.d));
                        }
                    }
                    r += ld32(sdraw + _SDRAW.xalign);
                }
                st32(r, ld32(Palettes.np2_pal32 + (ldu8(p + (x - 1)) + Palettes_h.NP2PAL_GRPHEX) * RGB32.SIZEOF + RGB32.d));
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
}

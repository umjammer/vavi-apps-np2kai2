// ported from np2kai: sdl/fontmng.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.struct.FNTCTBL;
import vavi.apps.np2kai2.struct.POINT_T;
import vavi.apps.np2kai2.struct.SDL_Color;
import vavi.apps.np2kai2.struct.SDL_PixelFormat;
import vavi.apps.np2kai2.struct.SDL_Surface;
import vavi.apps.np2kai2.struct.TagFontManager;
import vavi.apps.np2kai2.struct._FNTDAT;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fontmng.c
 */
@SuppressWarnings("unused")
public final class Fontmng {

    private Fontmng() {}

    /**
     * ! White
     */
    public static final int s_white = alloc(SDL_Color.SIZEOF, 4);
    /**
     * ! Font face
     */
    public static final int s_sFontName = alloc(4096, 4);

    static final int s_0 = cstr("Couldn't initialize TTF: %s\n");
    static final int s_1 = cstr("Couldn't load %d points font from %s: %s\n");

    /** initial values of the static data */
    public static void init_() {
        st8(s_white + SDL_Color.r, 0xff);
        st8(s_white + SDL_Color.g, 0xff);
        st8(s_white + SDL_Color.b, 0xff);
        stz(s_sFontName, "./default.ttf");
    }

    public static int fdatgetcache(int fhdl, int c, int pfdat) {
        int r = 0;
        int fct = 0;
        int pos = 0;
        int prev = 0;
        int cnt = 0;
        r = 1 == 0 ? 1 : 0;
        fct = fhdl + TagFontManager.cache;
        cnt = ld32(fhdl + TagFontManager.caches);
        pos = ld32(fhdl + TagFontManager.cachehead);
        prev = 64;
        while (cnt-- != 0) {
            if (ldu16(fct + pos * FNTCTBL.SIZEOF + FNTCTBL.str) != c) {
                prev = pos;
                pos = ldu16(fct + pos * FNTCTBL.SIZEOF + FNTCTBL.next);
                continue;
            }
            if (Integer.compareUnsigned(prev, 64) < 0) {
                st16(fct + prev * FNTCTBL.SIZEOF + FNTCTBL.next, ldu16(fct + pos * FNTCTBL.SIZEOF + FNTCTBL.next));
                st16(fct + pos * FNTCTBL.SIZEOF + FNTCTBL.next, ld32(fhdl + TagFontManager.cachehead) & 0xffff);
                st32(fhdl + TagFontManager.cachehead, pos);
            }
            r = 1 == 1 ? 1 : 0;
            break;
        }
        if (r == (1 == 0 ? 1 : 0)) {
            if (Integer.compareUnsigned(ld32(fhdl + TagFontManager.caches), 64) < 0) {
                pos = ld32(fhdl + TagFontManager.caches);
                st32(fhdl + TagFontManager.caches, ld32(fhdl + TagFontManager.caches) + 1);
            } else {
                pos = prev;
            }
            st16(fct + pos * FNTCTBL.SIZEOF + FNTCTBL.str, c);
            st16(fct + pos * FNTCTBL.SIZEOF + FNTCTBL.next, ld32(fhdl + TagFontManager.cachehead) & 0xffff);
            st32(fhdl + TagFontManager.cachehead, pos);
        }
        if (pfdat != 0) {
            st32(pfdat, fhdl + 1 * TagFontManager.SIZEOF + pos * ld32(fhdl + TagFontManager.fontalign));
        }
        return r;
    }

    /**
     * Initialize
     * @retval SUCCESS Succeeded
     * @retval FAILURE Failed
     */
    public static int fontmng_init() {
        if (Sdl.TTF_Init() < 0) {
            Libc.fprintf(Libc.stderr, s_0, va(Sdl.SDL_GetError()));
            return Common_h.FAILURE;
        }
        Libc.atexit(Libc.fp_TTF_Quit);
        // defined(SUPPORT_SDL_TTF)
        return Common_h.SUCCESS;
    }

    /**
     * Sets font face
     * @param[in] name name
     */
    public static void fontmng_setdeffontname(int name) {
        Milstr.milutf8_ncpy(s_sFontName, name, 4096 / 1);
    }

    /**
     * Creates instance
     */
    public static int fontmng_create(int size, int type, int fontface) {
        int fontalign = 0;
        int fontwork = 0;
        int allocsize = 0;
        int ret = 0;
        int ttf_font = 0;
        int ptsize = 0;
        // defined(SUPPORT_SDL_TTF)
        if (size < 0) {
            size = -size;
        }
        if (size < 6) {
            size = 6;
        } else if (size > 128) {
            size = 128;
        }
        if (size < 10) {
            type |= Fontmng_h.FDAT_ALIAS;
        } else if (size < 16) {
            type &= ~Fontmng_h.FDAT_BOLD;
        }
        ptsize = size;
        if ((type & Fontmng_h.FDAT_ALIAS) != 0) {
            ptsize *= 2;
        }
        ttf_font = Sdl.TTF_OpenFont(s_sFontName, ptsize);
        if (ttf_font == 0) {
            Libc.fprintf(Libc.stderr, s_1, va(ptsize, s_sFontName, Sdl.SDL_GetError()));
            if (size < 12) {
                return 0;
            }
            ptsize = size;
            type &= Fontmng_h.FDAT_PROPORTIONAL;
        }
        // defined(SUPPORT_SDL_TTF)
        // defined(SUPPORT_SDL_TTF)
        fontalign = _FNTDAT.SIZEOF + size * size;
        fontalign = fontalign + 3 & ~3;
        fontwork = fontalign * 64;
        allocsize = TagFontManager.SIZEOF + fontwork;
        ret = Libc.malloc(allocsize);
        if (ret == 0) {
            Sdl.TTF_CloseFont(ttf_font);
            // defined(SUPPORT_SDL_TTF)
            return 0;
        }
        Libc.memset(ret, 0, allocsize);
        st32(ret + TagFontManager.fontsize, size);
        st32(ret + TagFontManager.fonttype, type);
        st32(ret + TagFontManager.ttf_font, ttf_font);
        st32(ret + TagFontManager.ptsize, ptsize);
        st32(ret + TagFontManager.fontalign, fontalign);
        // defined(SUPPORT_SDL_TTF)
        return ret;
    }

    /**
     * Destroy
     * @param[in] hdl Handle
     */
    public static void fontmng_destroy(int hdl) {
        int _this = 0;
        _this = hdl;
        if (_this != 0) {
            Sdl.TTF_CloseFont(ld32(_this + TagFontManager.ttf_font));
            // defined(SUPPORT_SDL_TTF)
            Libc.free(_this);
        }
    }

    /**
     * Sets font header
     * @param[in] _this Instance
     * @param[out] fdat Data header
     * @param[in] s SDL_Surface
     */
    public static void AnkSetFontHeader(int _this, int fdat, int width) {
        if ((ld32(_this + TagFontManager.fonttype) & Fontmng_h.FDAT_PROPORTIONAL) != 0) {
            st32(fdat + _FNTDAT.width, width);
            st32(fdat + _FNTDAT.pitch, width + 1);
            st32(fdat + _FNTDAT.height, ld32(_this + TagFontManager.fontsize));
        } else {
            st32(fdat + _FNTDAT.width, width > ld32(_this + TagFontManager.fontsize) >> 1 ? width : ld32(_this + TagFontManager.fontsize) >> 1);
            st32(fdat + _FNTDAT.pitch, (ld32(_this + TagFontManager.fontsize) >> 1) + 1);
            st32(fdat + _FNTDAT.height, ld32(_this + TagFontManager.fontsize));
        }
    }

    /**
     * Gets font length
     * @param[in] _this Instance
     * @param[out] fdat Data
     * @param[in] c Charactor
     */
    public static void AnkGetLength1(int _this, int fdat, int c) {
        c = c - 0x20 & 0xffff;
        if (c < 0 || c >= 0x60) {
            c = 0x1f;
        }
        AnkSetFontHeader(_this, fdat, ldu8(Ank12_res.ankfont + c * 12));
    }

    /**
     * Gets font face (TTF)
     * @param[in] _this Instance
     * @param[out] fdat Data
     * @param[in] c Charactor
     */
    public static void AnkGetFont1(int _this, int fdat, int c) {
        int src = 0;
        int width = 0;
        int dst = 0;
        int x = 0;
        int y = 0;
        c = c - 0x20 & 0xffff;
        if (c < 0 || c >= 0x60) {
            c = 0x1f;
        }
        src = Ank12_res.ankfont + c * 12;
        width = ldu8(src++);
        AnkSetFontHeader(_this, fdat, width);
        dst = fdat + 1 * _FNTDAT.SIZEOF;
        Libc.memset(dst, 0, ld32(fdat + _FNTDAT.width) * ld32(fdat + _FNTDAT.height));
        dst += (ld32(fdat + _FNTDAT.height) - 12) / 2 * ld32(fdat + _FNTDAT.width);
        dst += (ld32(fdat + _FNTDAT.width) - width) / 2;
        for (y = 0; y < 12 - 1; y++) {
            dst += ld32(fdat + _FNTDAT.width);
            for (x = 0; x < width; x++) {
                st8(dst + x, (ldu8(src) & 0x80 >> x) != 0 ? 0xff : 0x00);
            }
            src++;
        }
    }

    /**
     * Sets font header (TTF)
     * @param[in] _this Instance
     * @param[out] fdat Data header
     * @param[in] s SDL_Surface
     */
    public static void TTFSetFontHeader(int _this, int fdat, int s) {
        int width = 0;
        int height = 0;
        int pitch = 0;
        if (s != 0) {
            width = ld32(s + SDL_Surface.w) < ld32(_this + TagFontManager.ptsize) ? ld32(s + SDL_Surface.w) : ld32(_this + TagFontManager.ptsize);
            height = ld32(s + SDL_Surface.h) < ld32(_this + TagFontManager.ptsize) ? ld32(s + SDL_Surface.h) : ld32(_this + TagFontManager.ptsize);
        } else {
            width = ld32(_this + TagFontManager.fontsize);
            height = ld32(_this + TagFontManager.fontsize);
        }
        pitch = width;
        if ((ld32(_this + TagFontManager.fonttype) & Fontmng_h.FDAT_ALIAS) != 0) {
            width = width + 1 >> 1;
            pitch = width >> 1;
            height = height + 1 >> 1;
        }
        st32(fdat + _FNTDAT.width, width);
        st32(fdat + _FNTDAT.pitch, pitch);
        st32(fdat + _FNTDAT.height, height);
    }

    /**
     * Get pixel
     * @param[in] s SDL_Surface
     * @param[in] x x
     * @param[in] y y
     * @return pixel
     */
    public static int TTFGetPixelDepth(int s, int x, int y) {
        int nXAlign = 0;
        int ptr = 0;
        if (x >= 0 && x < ld32(s + SDL_Surface.w) && y >= 0 && y < ld32(s + SDL_Surface.h)) {
            nXAlign = ldu8(ld32(s + SDL_Surface.format) + SDL_PixelFormat.BytesPerPixel);
            ptr = ld32(s + SDL_Surface.pixels) + y * ld32(s + SDL_Surface.pitch) + x * nXAlign;
            switch (nXAlign) {
            case 1:
                return ldu8(ptr) != 0 ? Fontmng_h.FDAT_DEPTH : 0;
            case 3:
            case 4:
                return ldu8(ptr) * Fontmng_h.FDAT_DEPTH / 255;
            }
        }
        return 0;
    }

    /**
     * Gets font length (TTF)
     * @param[in] _this Instance
     * @param[out] fdat Data
     * @param[in] c Charactor
     */
    public static void TTFGetLength1(int _this, int fdat, int c) {
        final int fp = enter(16);
        final int sString = fp + 0;
        int s = 0;
        st16(sString, c);
        st16(sString + 2, 0);
        s = 0;
        if (ld32(_this + TagFontManager.ttf_font) != 0) {
            s = Sdl.TTF_RenderUNICODE_Solid(ld32(_this + TagFontManager.ttf_font), sString, s_white);
        }
        if (s != 0) {
            TTFSetFontHeader(_this, fdat, s);
            Sdl.SDL_FreeSurface(s);
        } else {
            AnkGetLength1(_this, fdat, c);
        }
        leave(fp + 16);
    }

    /**
     * Gets font face (TTF)
     * @param[in] _this Instance
     * @param[out] fdat Data
     * @param[in] c Charactor
     */
    public static void TTFGetFont1(int _this, int fdat, int c) {
        final int fp = enter(16);
        final int sString = fp + 0;
        int s = 0;
        int dst = 0;
        int x = 0;
        int y = 0;
        int depth = 0;
        final int minx_p = fp + 4;
        final int maxy_p = fp + 8;
        final int advance_p = fp + 12;
        st16(sString, c);
        st16(sString + 2, 0);
        s = 0;
        if (ld32(_this + TagFontManager.ttf_font) != 0) {
            s = Sdl.TTF_RenderUNICODE_Solid(ld32(_this + TagFontManager.ttf_font), sString, s_white);
        }
        if (s != 0) {
            TTFSetFontHeader(_this, fdat, s);
            dst = fdat + 1 * _FNTDAT.SIZEOF;
            if ((ld32(_this + TagFontManager.fonttype) & Fontmng_h.FDAT_ALIAS) != 0) {
                Sdl.TTF_GlyphMetrics(ld32(_this + TagFontManager.ttf_font), c, minx_p, 0, 0, maxy_p, advance_p);
                for (y = 0; y < ld32(fdat + _FNTDAT.height); y++) {
                    for (x = 0; x < ld32(fdat + _FNTDAT.width); x++) {
                        depth = TTFGetPixelDepth(s, (x - ld32(minx_p)) * 2 + 0, (y + (Sdl.TTF_FontAscent(ld32(_this + TagFontManager.ttf_font)) - ld32(maxy_p))) * 2 + 0);
                        depth += TTFGetPixelDepth(s, (x - ld32(minx_p)) * 2 + 1, (y + (Sdl.TTF_FontAscent(ld32(_this + TagFontManager.ttf_font)) - ld32(maxy_p))) * 2 + 0);
                        depth += TTFGetPixelDepth(s, (x - ld32(minx_p)) * 2 + 0, (y + (Sdl.TTF_FontAscent(ld32(_this + TagFontManager.ttf_font)) - ld32(maxy_p))) * 2 + 1);
                        depth += TTFGetPixelDepth(s, (x - ld32(minx_p)) * 2 + 1, (y + (Sdl.TTF_FontAscent(ld32(_this + TagFontManager.ttf_font)) - ld32(maxy_p))) * 2 + 1);
                    }
                }
            } else {
                Sdl.TTF_GlyphMetrics(ld32(_this + TagFontManager.ttf_font), c, minx_p, 0, 0, maxy_p, advance_p);
                for (y = 0; y < ld32(fdat + _FNTDAT.height); y++) {
                    for (x = 0; x < ld32(fdat + _FNTDAT.width); x++) {
                        st8(dst++, TTFGetPixelDepth(s, x - ld32(minx_p), y + (Sdl.TTF_FontAscent(ld32(_this + TagFontManager.ttf_font)) - ld32(maxy_p))));
                    }
                }
            }
            Sdl.SDL_FreeSurface(s);
        } else {
            AnkGetFont1(_this, fdat, c);
        }
        leave(fp + 16);
    }

    /**
     * Get charactor
     * @param[in,out] lppString Pointer
     * @return Charactor
     */
    public static int GetChar(int lppString) {
        int lpString = 0;
        int c = 0;
        lpString = ld32(lppString);
        if (lpString == 0) {
            return 0;
        }
        c = 0;
        if ((lds8(lpString) & 0x80) == 0) {
            c = lds8(lpString) & 0x7f;
            lpString++;
        } else if ((lds8(lpString) & 0xe0) == 0xc0 && (lds8(lpString + 1) & 0xc0) == 0x80) {
            c = (lds8(lpString) & 0x1f) << 6 | lds8(lpString + 1) & 0x3f;
            lpString += 2;
        } else if ((lds8(lpString) & 0xf0) == 0xe0 && (lds8(lpString + 1) & 0xc0) == 0x80 && (lds8(lpString + 2) & 0xc0) == 0x80) {
            c = (lds8(lpString) & 0x0f) << 12 | (lds8(lpString + 1) & 0x3f) << 6 | lds8(lpString + 2) & 0x3f;
            lpString += 3;
        }
        st32(lppString, lpString);
        return c;
    }

    /**
     * Get font size
     * @param[in] hdl Handle
     * @param[in] lpString String
     * @param[out] pt Size
     * @retval SUCCESS Succeeded
     * @retval FAILURE Failed
     */
    public static int fontmng_getsize(int hdl, int lpString, int pt) {
        final int fp = enter(16);
        final int lpString_p = fp + 0;
        st32(lpString_p, lpString);
        int _this = 0;
        int nWidth = 0;
        int c = 0;
        final int fontData = fp + 4;
        _this = hdl;
        if (_this == 0 || ld32(lpString_p) == 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        nWidth = 0;
        while (true) {
            c = GetChar(lpString_p);
            if (c == 0) {
                break;
            }
            TTFGetLength1(_this, fontData, c);
            nWidth += ld32(fontData + _FNTDAT.pitch);
        }
        if (pt != 0) {
            st32(pt + POINT_T.x, nWidth);
            st32(pt + POINT_T.y, ld32(_this + TagFontManager.fontsize));
        }
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    /**
     * Get draw area
     * @param[in] hdl Handle
     * @param[in] lpString String
     * @param[out] pt An area
     * @retval SUCCESS Succeeded
     * @retval FAILURE Failed
     */
    public static int fontmng_getdrawsize(int hdl, int lpString, int pt) {
        final int fp = enter(16);
        final int lpString_p = fp + 0;
        st32(lpString_p, lpString);
        int _this = 0;
        int nWidth = 0;
        int nPosX = 0;
        int c = 0;
        final int fontData = fp + 4;
        _this = hdl;
        if (_this == 0) {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
        nWidth = 0;
        nPosX = 0;
        while (true) {
            c = GetChar(lpString_p);
            if (c == 0) {
                break;
            }
            TTFGetLength1(_this, fontData, c);
            nWidth = nPosX + (ld32(fontData + _FNTDAT.width) > ld32(fontData + _FNTDAT.pitch) ? ld32(fontData + _FNTDAT.width) : ld32(fontData + _FNTDAT.pitch));
            nPosX += ld32(fontData + _FNTDAT.pitch);
        }
        if (pt != 0) {
            st32(pt + POINT_T.x, nWidth);
            st32(pt + POINT_T.y, ld32(_this + TagFontManager.fontsize));
        }
        leave(fp + 16);
        return Common_h.SUCCESS;
    }

    /**
     * Get font data
     * @param[in] hdl Handle
     * @param[in] lpString String
     * @return Data
     */
    public static int fontmng_get(int hdl, int lpString) {
        final int fp = enter(16);
        final int lpString_p = fp + 0;
        st32(lpString_p, lpString);
        int _this = 0;
        int c = 0;
        final int fontData_p = fp + 4;
        _this = hdl;
        if (_this == 0) {
            leave(fp + 16);
            return 0;
        }
        c = GetChar(lpString_p);
        if (c == 0) {
            leave(fp + 16);
            return 0;
        }
        if (fdatgetcache(_this, c, fontData_p) != 0) {
            return leave(fp + 16, ld32(fontData_p));
        }
        // ! defined(FONTMNG_CACHE)
        // ! defined(FONTMNG_CACHE)
        TTFGetFont1(_this, ld32(fontData_p), c);
        return leave(fp + 16, ld32(fontData_p));
    }
}

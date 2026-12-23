// ported from np2kai: sdl/scrnmng.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.embed.menubase.Menubase;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.struct.DRAWRECT;
import vavi.apps.np2kai2.struct.MENUBASE;
import vavi.apps.np2kai2.struct.NP2WAB;
import vavi.apps.np2kai2.struct.NP2WABWND;
import vavi.apps.np2kai2.struct.RECT_T;
import vavi.apps.np2kai2.struct.RGB32;
import vavi.apps.np2kai2.struct.RGB32_anon;
import vavi.apps.np2kai2.struct.SCRNMENU;
import vavi.apps.np2kai2.struct.SCRNMNG;
import vavi.apps.np2kai2.struct.SCRNSURF;
import vavi.apps.np2kai2.struct.SDL_Surface;
import vavi.apps.np2kai2.struct._VRAMHDL;
import vavi.apps.np2kai2.wab.Wab;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * scrnmng.c
 */
@SuppressWarnings("unused")
public final class Scrnmng {

    private Scrnmng() {}

    public static final int scrnmng = alloc(SCRNMNG.SIZEOF, 4);
    public static final int scrnsurf = alloc(SCRNSURF.SIZEOF, 4);
    public static int s_window;
    public static int s_renderer;
    public static int s_texture;
    public static final int app_name = alloc(28, 4);

    static final int s_0 = cstr("Error: SDL_Init: %s\n");

    /** initial values of the static data */
    public static void init_() {
        stz(app_name, "Neko Project II kai + IA-32");
    }

    public static int calcdrawrect(int dr, int rt) {
        int pos = 0;
        st32(dr + DRAWRECT.xalign, ld32(scrnmng + SCRNMNG.bpp) / 8);
        st32(dr + DRAWRECT.yalign, ld32(scrnmng + SCRNMNG.width) * ld32(dr + DRAWRECT.xalign));
        st32(dr + DRAWRECT.srcpos, 0);
        st32(dr + DRAWRECT.dstpos, 0);
        st32(dr + DRAWRECT.width, ld32(scrnmng + SCRNMNG.width));
        st32(dr + DRAWRECT.height, ld32(scrnmng + SCRNMNG.height));
        if (rt != 0) {
            pos = ld32(rt + RECT_T.left) > 0 ? ld32(rt + RECT_T.left) : 0;
            st32(dr + DRAWRECT.srcpos, ld32(dr + DRAWRECT.srcpos) + pos);
            st32(dr + DRAWRECT.dstpos, ld32(dr + DRAWRECT.dstpos) + pos * ld32(dr + DRAWRECT.xalign));
            st32(dr + DRAWRECT.width, (ld32(rt + RECT_T.right) < ld32(dr + DRAWRECT.width) ? ld32(rt + RECT_T.right) : ld32(dr + DRAWRECT.width)) - pos);
            pos = ld32(rt + RECT_T.top) > 0 ? ld32(rt + RECT_T.top) : 0;
            st32(dr + DRAWRECT.srcpos, ld32(dr + DRAWRECT.srcpos) + pos * ld32(scrnmng + SCRNMNG.width));
            st32(dr + DRAWRECT.dstpos, ld32(dr + DRAWRECT.dstpos) + pos * ld32(dr + DRAWRECT.yalign));
            st32(dr + DRAWRECT.height, (ld32(rt + RECT_T.bottom) < ld32(dr + DRAWRECT.height) ? ld32(rt + RECT_T.bottom) : ld32(dr + DRAWRECT.height)) - pos);
        }
        if (ld32(dr + DRAWRECT.width) <= 0 || ld32(dr + DRAWRECT.height) <= 0) {
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static void scrnmng_initialize() {
        st32(scrnmng + SCRNMNG.width, 640);
        st32(scrnmng + SCRNMNG.height, 400);
    }

    public static void scrnmng_getsize(int pw, int ph) {
        st32(pw, ld32(scrnmng + SCRNMNG.width));
        st32(ph, ld32(scrnmng + SCRNMNG.height));
    }

    public static int scrnmng_create(int mode) {
        if (Np2.draw32bit != 0) {
            st32(scrnmng + SCRNMNG.bpp, 32);
        } else {
            st32(scrnmng + SCRNMNG.bpp, 16);
        }
        // __LIBRETRO__
        if (Sdl.SDL_InitSubSystem(0x00000020 | 0x00000001) < 0) {
            Libc.fprintf(Libc.stderr, s_0, va(Sdl.SDL_GetError()));
            return Common_h.FAILURE;
        }
        if ((mode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
            s_window = Sdl.SDL_CreateWindow(app_name, 0x1FFF0000 | 0, 0x1FFF0000 | 0, ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.width), 0);
        } else {
            s_window = Sdl.SDL_CreateWindow(app_name, 0x1FFF0000 | 0, 0x1FFF0000 | 0, ld32(scrnmng + SCRNMNG.width), ld32(scrnmng + SCRNMNG.height), 0);
        }
        s_renderer = Sdl.SDL_CreateRenderer(s_window, -1, 0);
        if ((mode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
            Sdl.SDL_RenderSetLogicalSize(s_renderer, ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.width));
        } else {
            Sdl.SDL_RenderSetLogicalSize(s_renderer, ld32(scrnmng + SCRNMNG.width), ld32(scrnmng + SCRNMNG.height));
        }
        switch (ld32(scrnmng + SCRNMNG.bpp)) {
        case 16:
            if ((mode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 353701890, 0, ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.width));
            } else {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 353701890, 0, ld32(scrnmng + SCRNMNG.width), ld32(scrnmng + SCRNMNG.height));
            }
            st32(scrnmng + SCRNMNG.pc98surf, Sdl.SDL_CreateRGBSurface(0, ld32(scrnmng + SCRNMNG.width), ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.bpp), 0xf800, 0x07e0, 0x001f, 0));
            st32(scrnmng + SCRNMNG.dispsurf, Sdl.SDL_CreateRGBSurface(0, ld32(scrnmng + SCRNMNG.width), ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.bpp), 0xf800, 0x07e0, 0x001f, 0));
            break;
        case 32:
            if ((mode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 372645892, 0, ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.width));
            } else {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 372645892, 0, ld32(scrnmng + SCRNMNG.width), ld32(scrnmng + SCRNMNG.height));
            }
            st32(scrnmng + SCRNMNG.pc98surf, Sdl.SDL_CreateRGBSurface(0, ld32(scrnmng + SCRNMNG.width), ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.bpp), 0x00FF0000, 0x0000FF00, 0x000000FF, 0xFF000000));
            st32(scrnmng + SCRNMNG.dispsurf, Sdl.SDL_CreateRGBSurface(0, ld32(scrnmng + SCRNMNG.width), ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.bpp), 0x00FF0000, 0x0000FF00, 0x000000FF, 0xFF000000));
            break;
        }
        // __LIBRETRO__
        st32(scrnsurf + SCRNSURF.width, ld32(scrnmng + SCRNMNG.width));
        st32(scrnsurf + SCRNSURF.height, ld32(scrnmng + SCRNMNG.height));
        st32(scrnsurf + SCRNSURF.xalign, ld32(scrnmng + SCRNMNG.bpp) / 8);
        // bytes per pixel
        st32(scrnsurf + SCRNSURF.yalign, ld32(scrnmng + SCRNMNG.width) * ld32(scrnsurf + SCRNSURF.xalign));
        // bytes per line
        st32(scrnsurf + SCRNSURF.extend, 0);
        // ?
        st8(scrnmng + SCRNMNG.enable, 1 == 1 ? 1 : 0);
        if ((mode & Scrnmng_h.SCRNMODE_FULLSCREEN) != 0 && (ld32(scrnmng + SCRNMNG.flag) & Scrnmng_h.SCRNFLAG_FULLSCREEN) == 0) {
            st32(scrnmng + SCRNMNG.flag, ld32(scrnmng + SCRNMNG.flag) | Scrnmng_h.SCRNFLAG_FULLSCREEN);
            Sdl.SDL_SetWindowFullscreen(s_window, 4097);
        } else {
            if ((mode & Scrnmng_h.SCRNMODE_FULLSCREEN) == 0 && (ld32(scrnmng + SCRNMNG.flag) & Scrnmng_h.SCRNFLAG_FULLSCREEN) != 0) {
                st32(scrnmng + SCRNMNG.flag, ld32(scrnmng + SCRNMNG.flag) & ~Scrnmng_h.SCRNFLAG_FULLSCREEN);
            }
        }
        // __LIBRETRO__
        return Common_h.SUCCESS;
    }

    public static void scrnmng_destroy() {
        if (Menubase.menuvram != 0) {
            Menubase.menubase_close();
        }
        st8(scrnmng + SCRNMNG.enable, 1 == 0 ? 1 : 0);
        Sdl.SDL_FreeSurface(ld32(scrnmng + SCRNMNG.pc98surf));
        Sdl.SDL_FreeSurface(ld32(scrnmng + SCRNMNG.dispsurf));
        Sdl.SDL_DestroyTexture(s_texture);
        Sdl.SDL_DestroyRenderer(s_renderer);
        Sdl.SDL_DestroyWindow(s_window);
    }

    public static int scrnmng_makepal16(int pal32) {
        int ret = 0;
        ret = (ldu8(pal32 + RGB32.p + RGB32_anon.r) & 0xf8) << 8;
        ret = ret + ((ldu8(pal32 + RGB32.p + RGB32_anon.g) & 0xfc) << 3) & 0xffff;
        ret = ret + (ldu8(pal32 + RGB32.p + RGB32_anon.b) >> 3) & 0xffff;
        return ret;
    }

    public static void scrnmng_setwidth(int posx, int width) {
        if (Menubase.menuvram != 0) {
            Menubase.menubase_close();
        }
        // __LIBRETRO__
        Sdl.SDL_FreeSurface(ld32(scrnmng + SCRNMNG.pc98surf));
        Sdl.SDL_FreeSurface(ld32(scrnmng + SCRNMNG.dispsurf));
        Sdl.SDL_DestroyTexture(s_texture);
        if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
            Sdl.SDL_SetWindowSize(s_window, ld32(scrnmng + SCRNMNG.height), width);
        } else {
            Sdl.SDL_SetWindowSize(s_window, width, ld32(scrnmng + SCRNMNG.height));
        }
        if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
            Sdl.SDL_RenderSetLogicalSize(s_renderer, ld32(scrnmng + SCRNMNG.height), width);
        } else {
            Sdl.SDL_RenderSetLogicalSize(s_renderer, width, ld32(scrnmng + SCRNMNG.height));
        }
        switch (ld32(scrnmng + SCRNMNG.bpp)) {
        case 16:
            if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 353701890, 0, ld32(scrnmng + SCRNMNG.height), width);
            } else {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 353701890, 0, width, ld32(scrnmng + SCRNMNG.height));
            }
            st32(scrnmng + SCRNMNG.pc98surf, Sdl.SDL_CreateRGBSurface(0, width, ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.bpp), 0xf800, 0x07e0, 0x001f, 0));
            st32(scrnmng + SCRNMNG.dispsurf, Sdl.SDL_CreateRGBSurface(0, width, ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.bpp), 0xf800, 0x07e0, 0x001f, 0));
            break;
        case 32:
            if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 372645892, 0, ld32(scrnmng + SCRNMNG.height), width);
            } else {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 372645892, 0, width, ld32(scrnmng + SCRNMNG.height));
            }
            st32(scrnmng + SCRNMNG.pc98surf, Sdl.SDL_CreateRGBSurface(0, width, ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.bpp), 0x00FF0000, 0x0000FF00, 0x000000FF, 0xFF000000));
            st32(scrnmng + SCRNMNG.dispsurf, Sdl.SDL_CreateRGBSurface(0, width, ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.bpp), 0x00FF0000, 0x0000FF00, 0x000000FF, 0xFF000000));
            break;
        }
        // __LIBRETRO__
        st32(scrnmng + SCRNMNG.width, width);
        st32(scrnsurf + SCRNSURF.width, width);
        st32(Menubase.menubase + MENUBASE.width, width);
    }

    public static void scrnmng_setheight(int posy, int height) {
        if (Menubase.menuvram != 0) {
            Menubase.menubase_close();
        }
        // __LIBRETRO__
        Sdl.SDL_FreeSurface(ld32(scrnmng + SCRNMNG.pc98surf));
        Sdl.SDL_FreeSurface(ld32(scrnmng + SCRNMNG.dispsurf));
        Sdl.SDL_DestroyTexture(s_texture);
        if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
            Sdl.SDL_SetWindowSize(s_window, height, ld32(scrnmng + SCRNMNG.width));
        } else {
            Sdl.SDL_SetWindowSize(s_window, ld32(scrnmng + SCRNMNG.width), height);
        }
        if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
            Sdl.SDL_RenderSetLogicalSize(s_renderer, height, ld32(scrnmng + SCRNMNG.width));
        } else {
            Sdl.SDL_RenderSetLogicalSize(s_renderer, ld32(scrnmng + SCRNMNG.width), height);
        }
        switch (ld32(scrnmng + SCRNMNG.bpp)) {
        case 16:
            if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 353701890, 0, height, ld32(scrnmng + SCRNMNG.width));
            } else {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 353701890, 0, ld32(scrnmng + SCRNMNG.width), height);
            }
            st32(scrnmng + SCRNMNG.pc98surf, Sdl.SDL_CreateRGBSurface(0, ld32(scrnmng + SCRNMNG.width), height, ld32(scrnmng + SCRNMNG.bpp), 0xf800, 0x07e0, 0x001f, 0));
            st32(scrnmng + SCRNMNG.dispsurf, Sdl.SDL_CreateRGBSurface(0, ld32(scrnmng + SCRNMNG.width), height, ld32(scrnmng + SCRNMNG.bpp), 0xf800, 0x07e0, 0x001f, 0));
            break;
        case 32:
            if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) != 0) {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 372645892, 0, height, ld32(scrnmng + SCRNMNG.width));
            } else {
                s_texture = Sdl.SDL_CreateTexture(s_renderer, 372645892, 0, ld32(scrnmng + SCRNMNG.width), height);
            }
            st32(scrnmng + SCRNMNG.pc98surf, Sdl.SDL_CreateRGBSurface(0, ld32(scrnmng + SCRNMNG.width), height, ld32(scrnmng + SCRNMNG.bpp), 0x00FF0000, 0x0000FF00, 0x000000FF, 0xFF000000));
            st32(scrnmng + SCRNMNG.dispsurf, Sdl.SDL_CreateRGBSurface(0, ld32(scrnmng + SCRNMNG.width), height, ld32(scrnmng + SCRNMNG.bpp), 0x00FF0000, 0x0000FF00, 0x000000FF, 0xFF000000));
            break;
        }
        st32(scrnmng + SCRNMNG.height, height);
        // __LIBRETRO__
        st32(scrnmng + SCRNMNG.height, height);
        st32(scrnsurf + SCRNSURF.height, height);
        st32(Menubase.menubase + MENUBASE.height, height);
    }

    public static int scrnmng_makerotatesurface(int bLeft) {
        int output = 0;
        int x = 0;
        int y = 0;
        switch (ld32(scrnmng + SCRNMNG.bpp)) {
        case 16:
            output = Sdl.SDL_CreateRGBSurface(0, ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.width), ld32(scrnmng + SCRNMNG.bpp), 0xf800, 0x07e0, 0x001f, 0);
            if (output != 0) {
                Sdl.SDL_LockSurface(output);
                for (y = 0; y < ld32(scrnmng + SCRNMNG.height); y++) {
                    for (x = 0; x < ld32(scrnmng + SCRNMNG.width); x++) {
                        if (bLeft != 0) {
                            st16(ld32(output + SDL_Surface.pixels) + (ld32(scrnmng + SCRNMNG.height) * (ld32(scrnmng + SCRNMNG.width) - 1 - x) + y) * 2, ldu16(ld32(ld32(scrnmng + SCRNMNG.dispsurf) + SDL_Surface.pixels) + (ld32(scrnmng + SCRNMNG.width) * y + x) * 2));
                        } else {
                            st16(ld32(output + SDL_Surface.pixels) + (ld32(scrnmng + SCRNMNG.height) * x + (ld32(scrnmng + SCRNMNG.height) - 1) - y) * 2, ldu16(ld32(ld32(scrnmng + SCRNMNG.dispsurf) + SDL_Surface.pixels) + (ld32(scrnmng + SCRNMNG.width) * y + x) * 2));
                        }
                    }
                }
                Sdl.SDL_UnlockSurface(output);
            }
            break;
        case 32:
            output = Sdl.SDL_CreateRGBSurface(0, ld32(scrnmng + SCRNMNG.height), ld32(scrnmng + SCRNMNG.width), ld32(scrnmng + SCRNMNG.bpp), 0x00FF0000, 0x0000FF00, 0x000000FF, 0xFF000000);
            if (output != 0) {
                Sdl.SDL_LockSurface(output);
                for (y = 0; y < ld32(scrnmng + SCRNMNG.height); y++) {
                    for (x = 0; x < ld32(scrnmng + SCRNMNG.width); x++) {
                        if (bLeft != 0) {
                            st32(ld32(output + SDL_Surface.pixels) + (ld32(scrnmng + SCRNMNG.height) * (ld32(scrnmng + SCRNMNG.width) - 1 - x) + y) * 4, ld32(ld32(ld32(scrnmng + SCRNMNG.dispsurf) + SDL_Surface.pixels) + (ld32(scrnmng + SCRNMNG.width) * y + x) * 4));
                        } else {
                            st32(ld32(output + SDL_Surface.pixels) + (ld32(scrnmng + SCRNMNG.height) * x + (ld32(scrnmng + SCRNMNG.height) - 1) - y) * 4, ld32(ld32(ld32(scrnmng + SCRNMNG.dispsurf) + SDL_Surface.pixels) + (ld32(scrnmng + SCRNMNG.width) * y + x) * 4));
                        }
                    }
                }
                Sdl.SDL_UnlockSurface(output);
            }
            break;
        }
        return output;
    }

    public static int scrnmng_surflock() {
        if (ldu8(scrnmng + SCRNMNG.enable) == 0) {
            return 0;
        }
        if (ld32(scrnmng + SCRNMNG.pc98surf) != 0) {
            st32(scrnsurf + SCRNSURF.width, ld32(scrnmng + SCRNMNG.width));
            st32(scrnsurf + SCRNSURF.height, ld32(scrnmng + SCRNMNG.height));
            st32(scrnsurf + SCRNSURF.bpp, ld32(scrnmng + SCRNMNG.bpp));
            st32(scrnsurf + SCRNSURF.xalign, ld32(scrnmng + SCRNMNG.bpp) / 8);
            st32(scrnsurf + SCRNSURF.yalign, ld32(scrnsurf + SCRNSURF.width) * ld32(scrnsurf + SCRNSURF.xalign));
            st32(scrnsurf + SCRNSURF.extend, 0);
            // __LIBRETRO__
            Sdl.SDL_LockSurface(ld32(scrnmng + SCRNMNG.pc98surf));
            st32(scrnsurf + SCRNSURF.ptr, ld32(ld32(scrnmng + SCRNMNG.pc98surf) + SDL_Surface.pixels));
        }
        return scrnsurf;
    }

    public static void scrnmng_surfunlock(int surf) {
        final int fp = enter(16);
        if (ld32(scrnmng + SCRNMNG.pc98surf) != 0) {
            Sdl.SDL_UnlockSurface(ld32(scrnmng + SCRNMNG.pc98surf));
            Sdl.SDL_LockSurface(ld32(scrnmng + SCRNMNG.dispsurf));
            Libc.memcpy(ld32(ld32(scrnmng + SCRNMNG.dispsurf) + SDL_Surface.pixels), ld32(ld32(scrnmng + SCRNMNG.pc98surf) + SDL_Surface.pixels), ld32(scrnmng + SCRNMNG.width) * ld32(scrnmng + SCRNMNG.height) * ld32(scrnmng + SCRNMNG.bpp) / 8);
            Sdl.SDL_UnlockSurface(ld32(scrnmng + SCRNMNG.dispsurf));
            // __LIBRETRO__
            if (Menubase.menuvram != 0) {
                final int rect = fp + 0;
                st32(rect + RECT_T.left, 0);
                st32(rect + RECT_T.top, 0);
                st32(rect + RECT_T.right, ld32(scrnmng + SCRNMNG.width));
                st32(rect + RECT_T.bottom, ld32(scrnmng + SCRNMNG.height));
                scrnmng_menudraw(rect);
            }
        }
        scrnmng_update();
        leave(fp + 16);
    }

    public static int scrnmng_entermenu(int smenu) {
        if (smenu == 0) {
            return Common_h.FAILURE;
        }
        st32(smenu + SCRNMENU.width, ld32(scrnmng + SCRNMNG.width));
        st32(smenu + SCRNMENU.height, ld32(scrnmng + SCRNMNG.height));
        st32(smenu + SCRNMENU.bpp, ld32(scrnmng + SCRNMNG.bpp));
        Mousemng.mousemng_showcursor(s_window);
        // __LIBRETRO__
        return Common_h.SUCCESS;
    }

    public static void scrnmng_leavemenu() {
        Mousemng.mousemng_hidecursor(s_window);
    }

    public static void scrnmng_updatecursor() {
    }

    public static void scrnmng_menudraw(int rct) {
        final int fp = enter(32);
        if (Menubase.menuvram == 0) {
            leave(fp + 32);
            return;
        }
        if (ldu8(scrnmng + SCRNMNG.enable) == 0) {
            leave(fp + 32);
            return;
        }
        if (ld32(scrnmng + SCRNMNG.dispsurf) != 0) {
            int pc98surf = 0;
            int dispsurf = 0;
            int p = 0;
            int q = 0;
            int r = 0;
            int a = 0;
            int salign = 0;
            int dalign = 0;
            int x = 0;
            final int dr = fp + 0;
            Sdl.SDL_LockSurface(ld32(scrnmng + SCRNMNG.dispsurf));
            pc98surf = ld32(ld32(scrnmng + SCRNMNG.pc98surf) + SDL_Surface.pixels);
            dispsurf = ld32(ld32(scrnmng + SCRNMNG.dispsurf) + SDL_Surface.pixels);
            // __LIBRETRO__
            if (calcdrawrect(dr, rct) == Common_h.SUCCESS) {
                switch (ld32(scrnmng + SCRNMNG.bpp)) {
                case 16:
                    p = pc98surf + ld32(dr + DRAWRECT.srcpos) * ld32(dr + DRAWRECT.xalign);
                    q = ld32(Menubase.menuvram + _VRAMHDL.ptr) + ld32(dr + DRAWRECT.srcpos) * ld32(dr + DRAWRECT.xalign);
                    r = dispsurf + ld32(dr + DRAWRECT.dstpos);
                    a = ld32(Menubase.menuvram + _VRAMHDL.alpha) + ld32(dr + DRAWRECT.srcpos);
                    salign = ld32(Menubase.menuvram + _VRAMHDL.width);
                    dalign = ld32(dr + DRAWRECT.yalign) - ld32(dr + DRAWRECT.width) * ld32(dr + DRAWRECT.xalign);
                    do {
                        x = 0;
                        do {
                            if (ldu8(a + x) != 0) {
                                if ((ldu8(a + x) & 2) != 0) {
                                    st32(r, ld32(q + x * 2));
                                } else {
                                    st8(a + x, 0);
                                    st32(r, ld32(p + x * 2));
                                }
                            }
                            r += ld32(dr + DRAWRECT.xalign);
                        } while (++x < ld32(dr + DRAWRECT.width));
                        p += salign * 2;
                        q += salign * 2;
                        r += dalign;
                        a += salign;
                    } while (st32(dr + DRAWRECT.height, ld32(dr + DRAWRECT.height) - 1) != 0);
                    break;
                case 32:
                    p = pc98surf + ld32(dr + DRAWRECT.srcpos) * ld32(dr + DRAWRECT.xalign);
                    q = ld32(Menubase.menuvram + _VRAMHDL.ptr) + ld32(dr + DRAWRECT.srcpos) * ld32(dr + DRAWRECT.xalign);
                    r = dispsurf + ld32(dr + DRAWRECT.dstpos);
                    a = ld32(Menubase.menuvram + _VRAMHDL.alpha) + ld32(dr + DRAWRECT.srcpos);
                    salign = ld32(Menubase.menuvram + _VRAMHDL.width);
                    dalign = ld32(dr + DRAWRECT.yalign) - ld32(dr + DRAWRECT.width) * ld32(dr + DRAWRECT.xalign);
                    do {
                        x = 0;
                        do {
                            if (ldu8(a + x) != 0) {
                                if ((ldu8(a + x) & 2) != 0) {
                                    st32(r, ld32(q + x * 4));
                                } else {
                                    st8(a + x, 0);
                                    st32(r, ld32(p + x * 4));
                                }
                            }
                            r += ld32(dr + DRAWRECT.xalign);
                        } while (++x < ld32(dr + DRAWRECT.width));
                        p += salign * 4;
                        q += salign * 4;
                        r += dalign;
                        a += salign;
                    } while (st32(dr + DRAWRECT.height, ld32(dr + DRAWRECT.height) - 1) != 0);
                    break;
                }
                Sdl.SDL_UnlockSurface(ld32(scrnmng + SCRNMNG.dispsurf));
                // __LIBRETRO__
                scrnmng_update();
            }
        }
        leave(fp + 32);
    }

    public static void scrnmng_update() {
        if (ldu8(scrnmng + SCRNMNG.enable) == 0) {
            return;
        }
        int usesurface = 0;
        if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) == Scrnmng_h.SCRNMODE_ROTATELEFT) {
            usesurface = scrnmng_makerotatesurface(1);
            Sdl.SDL_UpdateTexture(s_texture, 0, ld32(usesurface + SDL_Surface.pixels), ld32(usesurface + SDL_Surface.pitch));
            Sdl.SDL_FreeSurface(usesurface);
        } else if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) == Scrnmng_h.SCRNMODE_ROTATERIGHT) {
            usesurface = scrnmng_makerotatesurface(0);
            Sdl.SDL_UpdateTexture(s_texture, 0, ld32(usesurface + SDL_Surface.pixels), ld32(usesurface + SDL_Surface.pitch));
            Sdl.SDL_FreeSurface(usesurface);
        } else {
            Sdl.SDL_UpdateTexture(s_texture, 0, ld32(ld32(scrnmng + SCRNMNG.dispsurf) + SDL_Surface.pixels), ld32(ld32(scrnmng + SCRNMNG.dispsurf) + SDL_Surface.pitch));
        }
        Sdl.SDL_RenderClear(s_renderer);
        Sdl.SDL_RenderCopy(s_renderer, s_texture, 0, 0);
        Sdl.SDL_RenderPresent(s_renderer);
    }

    /**
     * fullscreen resolution
     */
    public static void scrnmng_updatefsres() {
    }

    /**
     * transmit WAB display
     */
    public static void scrnmng_blthdc() {
    }

    public static void scrnmng_bltwab() {
        final int fp = enter(16);
        if (ld32(scrnmng + SCRNMNG.pc98surf) != 0) {
            Sdl.SDL_LockSurface(ld32(scrnmng + SCRNMNG.pc98surf));
            {
                // port: the accelerator picture is 0x00RRGGBB, np2wab.realWidth pixels a line
                int x = 0;
                int y = 0;
                for (y = 0; y < ld32(ld32(scrnmng + SCRNMNG.pc98surf) + SDL_Surface.h); y++) {
                    int src = ld32(Wab.np2wabwnd + NP2WABWND.pBuffer) + y * ld32(Wab.np2wab + NP2WAB.realWidth) * 4;
                    int dst = ld32(ld32(scrnmng + SCRNMNG.pc98surf) + SDL_Surface.pixels) + y * ld32(ld32(scrnmng + SCRNMNG.pc98surf) + SDL_Surface.pitch);
                    for (x = 0; x < ld32(ld32(scrnmng + SCRNMNG.pc98surf) + SDL_Surface.w); x++) {
                        int c = x < ld32(Wab.np2wab + NP2WAB.realWidth) && y < ld32(Wab.np2wab + NP2WAB.realHeight) ? ld32(src + x * 4) : 0;
                        if (ld32(scrnmng + SCRNMNG.bpp) == 32) {
                            st32(dst + x * 4, c);
                        } else {
                            st16(dst + x * 2, c >>> 8 & 0xf800 | c >>> 5 & 0x07e0 | c >>> 3 & 0x001f);
                        }
                    }
                }
            }
            Sdl.SDL_UnlockSurface(ld32(scrnmng + SCRNMNG.pc98surf));
            Sdl.SDL_LockSurface(ld32(scrnmng + SCRNMNG.dispsurf));
            Libc.memcpy(ld32(ld32(scrnmng + SCRNMNG.dispsurf) + SDL_Surface.pixels), ld32(ld32(scrnmng + SCRNMNG.pc98surf) + SDL_Surface.pixels), ld32(scrnmng + SCRNMNG.width) * ld32(scrnmng + SCRNMNG.height) * ld32(scrnmng + SCRNMNG.bpp) / 8);
            Sdl.SDL_UnlockSurface(ld32(scrnmng + SCRNMNG.dispsurf));
            if (Menubase.menuvram != 0) {
                final int rect = fp + 0;
                st32(rect + RECT_T.left, 0);
                st32(rect + RECT_T.top, 0);
                st32(rect + RECT_T.right, ld32(scrnmng + SCRNMNG.width));
                st32(rect + RECT_T.bottom, ld32(scrnmng + SCRNMNG.height));
                scrnmng_menudraw(rect);
            }
            scrnmng_update();
        }
        leave(fp + 16);
    }
}

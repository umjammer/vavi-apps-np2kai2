// ported from np2kai: sdl/taskmng.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.embed.menubase.Menubase;
import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.struct.SCRNMNG;
import vavi.apps.np2kai2.struct.SDL_Event;
import vavi.apps.np2kai2.struct.SDL_KeyboardEvent;
import vavi.apps.np2kai2.struct.SDL_Keysym;
import vavi.apps.np2kai2.struct.SDL_MouseButtonEvent;
import vavi.apps.np2kai2.struct.SDL_MouseMotionEvent;
import vavi.apps.np2kai2.struct._VRAMHDL;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * taskmng.c
 */
@SuppressWarnings("unused")
public final class Taskmng {

    private Taskmng() {}

    public static int task_avail;
    public static int mx = 320;
    public static int my = 240;

    public static void sighandler(int signo) {
        task_avail = 1 == 0 ? 1 : 0;
    }

    public static void taskmng_initialize() {
        task_avail = 1 == 1 ? 1 : 0;
    }

    public static void taskmng_exit() {
        task_avail = 1 == 0 ? 1 : 0;
    }

    public static void taskmng_rol() {
        final int fp = enter(64);
        final int e = fp + 0;
        if (task_avail == 0 || Sdl.SDL_PollEvent(e) == 0) {
            leave(fp + 64);
            return;
        }
        switch (ld32(e + SDL_Event.type)) {
        case 1024:
            if (Menubase.menuvram == 0) {
                Mousemng.mousemng_onmove(e + SDL_Event.motion);
            } else {
                if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) == Scrnmng_h.SCRNMODE_ROTATELEFT) {
                    mx = ld32(Menubase.menuvram + _VRAMHDL.width) - 1 - ld32(e + SDL_Event.motion + SDL_MouseMotionEvent.y);
                    my = ld32(e + SDL_Event.motion + SDL_MouseMotionEvent.x);
                } else if ((Np2.scrnmode & Scrnmng_h.SCRNMODE_ROTATEMASK) == Scrnmng_h.SCRNMODE_ROTATERIGHT) {
                    mx = ld32(e + SDL_Event.motion + SDL_MouseMotionEvent.y);
                    my = ld32(Menubase.menuvram + _VRAMHDL.height) - 1 - ld32(e + SDL_Event.motion + SDL_MouseMotionEvent.x);
                } else {
                    mx = ld32(e + SDL_Event.motion + SDL_MouseMotionEvent.x);
                    my = ld32(e + SDL_Event.motion + SDL_MouseMotionEvent.y);
                }
                Menubase.menubase_moving(mx, my, 0);
            }
            break;
        case 1026:
            switch (ldu8(e + SDL_Event.button + SDL_MouseButtonEvent.button)) {
            case 1:
                if (Menubase.menuvram != 0) {
                    // menubase_moving(e.button.x, e.button.y, 2);
                    Menubase.menubase_moving(mx, my, 2);
                } else {
                    Mousemng.mousemng_buttonevent(e + SDL_Event.button);
                }
                break;
            case 3:
                if (Menubase.menuvram == 0) {
                    Mousemng.mousemng_buttonevent(e + SDL_Event.button);
                }
                break;
            }
            break;
        case 1025:
            switch (ldu8(e + SDL_Event.button + SDL_MouseButtonEvent.button)) {
            case 1:
                if (Menubase.menuvram != 0) {
                    // menubase_moving(e.button.x, e.button.y, 1);
                    Menubase.menubase_moving(mx, my, 1);
                } else {
                    Mousemng.mousemng_buttonevent(e + SDL_Event.button);
                }
                break;
            case 3:
                if (Menubase.menuvram == 0) {
                    Mousemng.mousemng_buttonevent(e + SDL_Event.button);
                }
                break;
            case 2:
                if (Menubase.menuvram == 0) {
                    // sysmenu_menuopen(0, e.button.x, e.button.y);
                    Sysmenu.sysmenu_menuopen(0, mx, my);
                } else {
                    Menubase.menubase_close();
                }
                break;
            }
            break;
        case 768:
            if (ld32(e + SDL_Event.key + SDL_KeyboardEvent.keysym + SDL_Keysym.scancode) == 68) {
                // in web browsers, F11 is commonly occupied. Use CTRL+F11
                if (Menubase.menuvram == 0) {
                    Sysmenu.sysmenu_menuopen(0, 0, 0);
                } else {
                    Menubase.menubase_close();
                }
            }
            // use CTRL+F12 to lock mouse like win32 builds do
            // use command-f to toggle fullscreen/windowed mode
            // use command-f to toggle fullscreen/windowed mode
            if (ldu16(e + SDL_Event.key + SDL_KeyboardEvent.keysym + SDL_Keysym.mod) == 1024 || ldu16(e + SDL_Event.key + SDL_KeyboardEvent.keysym + SDL_Keysym.mod) == 2048) {
                if (ld32(e + SDL_Event.key + SDL_KeyboardEvent.keysym + SDL_Keysym.scancode) == 9) {
                    if ((ld32(Scrnmng.scrnmng + SCRNMNG.flag) & Scrnmng_h.SCRNFLAG_FULLSCREEN) == 0) {
                        Np2.changescreen(Np2.scrnmode | Scrnmng_h.SCRNMODE_FULLSCREEN);
                    } else {
                        Np2.changescreen(Np2.scrnmode & ~Scrnmng_h.SCRNMODE_FULLSCREEN);
                    }
                }
            } else {
                Kbtrans.sdlkbd_keydown(ld32(e + SDL_Event.key + SDL_KeyboardEvent.keysym + SDL_Keysym.scancode));
            }
            break;
        case 769:
            Kbtrans.sdlkbd_keyup(ld32(e + SDL_Event.key + SDL_KeyboardEvent.keysym + SDL_Keysym.scancode));
            break;
        case 256:
            task_avail = 1 == 0 ? 1 : 0;
            break;
        }
        leave(fp + 64);
    }

    public static int taskmng_sleep(int tick) {
        int base = 0;
        base = Sdl.SDL_GetTicks();
        while (task_avail != 0 && Integer.compareUnsigned(Sdl.SDL_GetTicks() - base, tick) < 0) {
            taskmng_rol();
            // emscripten_sleep_with_yield(1);
        }
        return task_avail;
    }
}

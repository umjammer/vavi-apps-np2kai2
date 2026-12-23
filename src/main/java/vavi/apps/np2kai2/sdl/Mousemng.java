// ported from np2kai: sdl/mousemng.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.struct.MOUSEMNG;
import vavi.apps.np2kai2.struct.SDL_MouseButtonEvent;
import vavi.apps.np2kai2.struct.SDL_MouseMotionEvent;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * mousemng.c
 */
@SuppressWarnings("unused")
public final class Mousemng {

    private Mousemng() {}

    public static final int mousemng = alloc(MOUSEMNG.SIZEOF, 4);

    public static int mousemng_getstat(int x, int y, int clear) {
        st16(x, lds16(mousemng + MOUSEMNG.x));
        st16(y, lds16(mousemng + MOUSEMNG.y));
        if (clear != 0) {
            st16(mousemng + MOUSEMNG.x, 0);
            st16(mousemng + MOUSEMNG.y, 0);
        }
        return ldu8(mousemng + MOUSEMNG.btn);
    }

    public static void mousecapture(int capture) {
    }

    public static void mousemng_initialize() {
        Libc.memset(mousemng, 0, MOUSEMNG.SIZEOF);
        st8(mousemng + MOUSEMNG.btn, Mousemng_h.uPD8255A_LEFTBIT | Mousemng_h.uPD8255A_RIGHTBIT);
        st32(mousemng + MOUSEMNG.flag, 1 << Mousemng_h.MOUSEPROC_SYSTEM);
        st8(mousemng + MOUSEMNG.showcount, 1);
    }

    public static void mousemng_sync(int pmx, int pmy) {
        st16(mousemng + MOUSEMNG.x, (short) (lds16(mousemng + MOUSEMNG.x) + pmx));
        st16(mousemng + MOUSEMNG.y, (short) (lds16(mousemng + MOUSEMNG.y) + pmy));
    }

    public static void mousemng_buttonevent(int button) {
        int bit = 0;
        // if(!captured)
        // {
        // if (button->button == SDL_BUTTON_LEFT && button->type == SDL_MOUSEBUTTONUP)
        // mousemng_enable(MOUSEPROC_SYSTEM);
        // }
        switch (ldu8(button + SDL_MouseButtonEvent.button)) {
        case 1:
            bit = Mousemng_h.uPD8255A_LEFTBIT;
            break;
        case 3:
            bit = Mousemng_h.uPD8255A_RIGHTBIT;
            break;
        default:
            return;
        }
        if (ld32(button + SDL_MouseButtonEvent.type) == 1025) {
            st8(mousemng + MOUSEMNG.btn, ldu8(mousemng + MOUSEMNG.btn) & ~bit);
        } else {
            st8(mousemng + MOUSEMNG.btn, ldu8(mousemng + MOUSEMNG.btn) | bit);
        }
    }

    public static void mousemng_enable(int proc) {
        int bit = 0;
        bit = 1 << proc;
        if ((ld32(mousemng + MOUSEMNG.flag) & bit) != 0) {
            st32(mousemng + MOUSEMNG.flag, ld32(mousemng + MOUSEMNG.flag) & ~bit);
            if (ld32(mousemng + MOUSEMNG.flag) == 0) {
                mousecapture(1 == 1 ? 1 : 0);
            }
        }
    }

    public static void mousemng_disable(int proc) {
        if (ld32(mousemng + MOUSEMNG.flag) == 0) {
            mousecapture(1 == 0 ? 1 : 0);
        }
        st32(mousemng + MOUSEMNG.flag, ld32(mousemng + MOUSEMNG.flag) | 1 << proc);
    }

    public static void mousemng_toggle(int proc) {
        if (ld32(mousemng + MOUSEMNG.flag) == 0) {
            mousecapture(1 == 0 ? 1 : 0);
        }
        st32(mousemng + MOUSEMNG.flag, ld32(mousemng + MOUSEMNG.flag) ^ 1 << proc);
        if (ld32(mousemng + MOUSEMNG.flag) == 0) {
            mousecapture(1 == 1 ? 1 : 0);
        }
    }

    public static void mousemng_hidecursor(int window) {
        if (st8(mousemng + MOUSEMNG.showcount, ldu8(mousemng + MOUSEMNG.showcount) - 1 & 0xff) == 0) {
            Sdl.SDL_ShowCursor(0);
            Sdl.SDL_SetRelativeMouseMode(1);
        }
    }

    public static void mousemng_showcursor(int window) {
        if (first(ldu8(mousemng + MOUSEMNG.showcount), st8(mousemng + MOUSEMNG.showcount, ldu8(mousemng + MOUSEMNG.showcount) + 1 & 0xff)) == 0) {
            Sdl.SDL_ShowCursor(1);
            Sdl.SDL_SetRelativeMouseMode(0);
        }
    }

    public static void mousemng_onmove(int motion) {
        st16(mousemng + MOUSEMNG.x, (short) (lds16(mousemng + MOUSEMNG.x) + ld32(motion + SDL_MouseMotionEvent.xrel)));
        st16(mousemng + MOUSEMNG.y, (short) (lds16(mousemng + MOUSEMNG.y) + ld32(motion + SDL_MouseMotionEvent.yrel)));
    }
}

// ported from np2kai: generic/softkbd.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Keystat;
import vavi.apps.np2kai2.Keystat_h;
import vavi.apps.np2kai2.common.Bmpdata;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CMNBMP;
import vavi.apps.np2kai2.struct.CMNPAL;
import vavi.apps.np2kai2.struct.CMNVRAM;
import vavi.apps.np2kai2.struct.SOFTKBD;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * softkbd.c
 */
@SuppressWarnings("unused")
public final class Softkbd {

    private Softkbd() {}

    public static final int softkbd = alloc(SOFTKBD.SIZEOF, 4);

    public static void ledpaint(int vram) {
        int col = 0;
        col = (ldu8(softkbd + SOFTKBD.led) & 4) != 0 ? 9 : 8;
        Cmndraw.cmndraw_fill(vram, 6, 0, 2, 6, softkbd + SOFTKBD.pal + col * CMNPAL.SIZEOF);
        col = (ldu8(softkbd + SOFTKBD.led) & 8) != 0 ? 9 : 8;
        Cmndraw.cmndraw_fill(vram, 15, 0, 2, 6, softkbd + SOFTKBD.pal + col * CMNPAL.SIZEOF);
    }

    public static void loadbmp(int filename) {
        int ptr = 0;
        st32(softkbd + SOFTKBD.ptr, 0);
        ptr = Bmpdata.bmpdata_solvedata(Softkbd3_res.np2kbd_bmp);
        if (ptr != 0) {
            if (Cmndraw.cmndraw_bmp4inf(softkbd + SOFTKBD.bmp, ptr) == Common_h.SUCCESS) {
                st32(softkbd + SOFTKBD.ptr, ptr);
            } else {
                Libc.free(ptr);
            }
        }
        st8(softkbd + SOFTKBD.flag, ldu8(softkbd + SOFTKBD.flag) | Softkbd_h.SOFTKEY_FLAGREDRAW);
    }

    public static void softkbd_initialize() {
        st8(softkbd + SOFTKBD.key, 0xff);
        st8(softkbd + SOFTKBD.led, 0);
        loadbmp(0);
    }

    public static void softkbd_deinitialize() {
        int ptr = 0;
        ptr = ld32(softkbd + SOFTKBD.ptr);
        st32(softkbd + SOFTKBD.ptr, 0);
        if (ptr != 0) {
            Libc.free(ptr);
        }
    }

    public static int softkbd_getsize(int width, int height) {
        if (ld32(softkbd + SOFTKBD.ptr) == 0) {
            return Common_h.FAILURE;
        }
        if (width != 0) {
            st32(width, ld32(softkbd + SOFTKBD.bmp + CMNBMP.width));
        }
        if (height != 0) {
            st32(height, ld32(softkbd + SOFTKBD.bmp + CMNBMP.height));
        }
        return Common_h.SUCCESS;
    }

    public static int softkbd_process() {
        return ldu8(softkbd + SOFTKBD.flag);
    }

    public static int softkbd_paint(int vram, int cnv, int redraw) {
        int flag = 0;
        int ret = 0;
        flag = ldu8(softkbd + SOFTKBD.flag);
        st8(softkbd + SOFTKBD.flag, 0);
        if (redraw != 0) {
            flag = Softkbd_h.SOFTKEY_FLAGREDRAW | Softkbd_h.SOFTKEY_FLAGDRAW;
        }
        ret = 1 == 0 ? 1 : 0;
        if ((flag & Softkbd_h.SOFTKEY_FLAGREDRAW) != 0 && vram != 0 && cnv != 0) {
            Fn.V_IIII(cnv).call(softkbd + SOFTKBD.pal, softkbd + SOFTKBD.bmp + CMNBMP.paltbl, ld32(softkbd + SOFTKBD.bmp + CMNBMP.pals), ld32(vram + CMNVRAM.bpp));
            Cmndraw.cmndraw_bmp16(vram, ld32(softkbd + SOFTKBD.ptr), cnv, Cmndraw_h.CMNBMP_LEFT | Cmndraw_h.CMNBMP_TOP);
            ret = 1 == 1 ? 1 : 0;
        }
        if ((flag & Softkbd_h.SOFTKEY_FLAGDRAW) != 0) {
            ledpaint(vram);
            ret = 1 == 1 ? 1 : 0;
        }
        return ret;
    }

    public static int softkbd_down(int x, int y) {
        final int fp = enter(16);
        final int key_p = fp + 0;
        softkbd_up();
        st8(key_p, Softkbd3_res.getsoftkbd(x, y) & 0xff);
        if (ldu8(key_p) == 0xfe) {
            return leave(fp + 16, 1 == 1 ? 1 : 0);
        } else if (ldu8(key_p) != 0xff) {
            Keystat.keystat_down(key_p, 1, Keystat_h.NKEYREF_SOFTKBD);
            st8(softkbd + SOFTKBD.key, ldu8(key_p));
        }
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    public static void softkbd_up() {
        if (ldu8(softkbd + SOFTKBD.key) != 0xff) {
            Keystat.keystat_up(softkbd + SOFTKBD.key, 1, Keystat_h.NKEYREF_SOFTKBD);
            st8(softkbd + SOFTKBD.key, 0xff);
        }
    }

    public static void softkbd_led(int led) {
        if (ldu8(softkbd + SOFTKBD.led) != led) {
            st8(softkbd + SOFTKBD.led, led);
            st8(softkbd + SOFTKBD.flag, ldu8(softkbd + SOFTKBD.flag) | Softkbd_h.SOFTKEY_FLAGDRAW);
        }
    }
}

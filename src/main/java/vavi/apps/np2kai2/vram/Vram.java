// ported from np2kai: vram/vram.c

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct._VRAMOP;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * vram.c
 */
@SuppressWarnings("unused")
public final class Vram {

    private Vram() {}

    public static final int vramop = alloc(_VRAMOP.SIZEOF, 4);
    public static final int tramupdate = alloc(4096, 4);
    public static final int vramupdate = alloc(32768, 4);
    public static final int vramex = alloc(524288, 4);

    public static void vram_initialize() {
        Libc.memset(vramop, 0, _VRAMOP.SIZEOF);
        Cpumem.memm_vram(0);
    }
}

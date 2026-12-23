// ported from np2kai: generic/memdbg32.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CMNPAL;
import vavi.apps.np2kai2.struct.CMNVRAM;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.MEMDBG32;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.RGB32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * memdbg32.c
 */
@SuppressWarnings("unused")
public final class Memdbg32 {

    private Memdbg32() {}

    public static final int memdbg32 = alloc(MEMDBG32.SIZEOF, 4);
    public static final int _mode0 = alloc(10, 4);
    public static final int _mode1 = alloc(15, 4);
    public static final int _mode2 = alloc(10, 4);
    public static final int modestr = alloc(12, 4);
    public static final int md32pal = alloc(7 * RGB32.SIZEOF, 4);

    static final int s_0 = cstr("%x");

    /** initial values of the static data */
    public static void init_() {
        stz(_mode0, "Real Mode");
        stz(_mode1, "Protected Mode");
        stz(_mode2, "Virtual86");
        init32(modestr, _mode0, _mode1, _mode2);
        st32(md32pal + RGB32.d, (0x33 << 16) + (0x33 << 8) + (0x33 << 0));
        st32(md32pal + 1 * RGB32.SIZEOF + RGB32.d, (0x00 << 16) + (0x00 << 8) + (0x00 << 0));
        st32(md32pal + 2 * RGB32.SIZEOF + RGB32.d, (0xff << 16) + (0xaa << 8) + (0x00 << 0));
        st32(md32pal + 3 * RGB32.SIZEOF + RGB32.d, (0xff << 16) + (0x00 << 8) + (0x00 << 0));
        st32(md32pal + 4 * RGB32.SIZEOF + RGB32.d, (0x11 << 16) + (0x88 << 8) + (0x11 << 0));
        st32(md32pal + 5 * RGB32.SIZEOF + RGB32.d, (0x00 << 16) + (0xff << 8) + (0x00 << 0));
        st32(md32pal + 6 * RGB32.SIZEOF + RGB32.d, (0xff << 16) + (0xff << 8) + (0xff << 0));
    }

    public static void memdbg32_initialize() {
        Libc.memset(memdbg32, 0, MEMDBG32.SIZEOF);
        st32(memdbg32 + MEMDBG32.width, Memdbg32_h.MEMDBG32_BLOCKW * 128 + 8);
        st32(memdbg32 + MEMDBG32.height, Memdbg32_h.MEMDBG32_BLOCKH * 2 * 16 + 8);
    }

    public static void memdbg32_getsize(int width, int height) {
        if (width != 0) {
            st32(width, ld32(memdbg32 + MEMDBG32.width));
        }
        if (height != 0) {
            st32(height, ld32(memdbg32 + MEMDBG32.height));
        }
    }

    public static int memdbg32_process() {
        return Memdbg32_h.MEMDBG32_FLAGDRAW;
    }

    public static int memdbg32_paint(int vram, int cnv, int redraw) {
        final int fp = enter(8464);
        int mode = 0;
        final int use = fp + 0;
        final int pd = fp + 4352;
        int pdmax = 0;
        int i = 0;
        int j = 0;
        int pde = 0;
        int pdea = 0;
        int pte = 0;
        final int str = fp + 8448;
        mode = 0;
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0) {
            mode = 1;
        }
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0) {
            mode = 2;
        }
        if (ld32(memdbg32 + MEMDBG32.mode) != mode) {
            st32(memdbg32 + MEMDBG32.mode, mode);
            redraw = 1 == 1 ? 1 : 0;
        }
        if (redraw == 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) == 0) {
            return leave(fp + 8464, 1 == 0 ? 1 : 0);
        }
        if (vram == 0) {
            return leave(fp + 8464, 1 == 0 ? 1 : 0);
        }
        if (ld32(memdbg32 + MEMDBG32.bpp) != ld32(vram + CMNVRAM.bpp) || redraw != 0) {
            if (cnv == 0) {
                return leave(fp + 8464, 1 == 0 ? 1 : 0);
            }
            Fn.V_IIII(cnv).call(memdbg32 + MEMDBG32.pal, md32pal, Memdbg32_h.MEMDBG32_PALS, ld32(vram + CMNVRAM.bpp));
            st32(memdbg32 + MEMDBG32.bpp, ld32(vram + CMNVRAM.bpp));
        }
        Cmndraw.cmndraw_fill(vram, 0, 0, ld32(memdbg32 + MEMDBG32.width), ld32(memdbg32 + MEMDBG32.height), memdbg32 + MEMDBG32.pal + 1 * CMNPAL.SIZEOF);
        Libc.memset(use, 0, 4352);
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.paging) != 0) {
            pdmax = 0;
            for (i = 0; Integer.compareUnsigned(i, 1024) < 0; i++) {
                pde = Cpumem.memp_read32_fast(ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.pde_base) + i * 4);
                if ((pde & 1 << 0) != 0) {
                    for (j = 0; Integer.compareUnsigned(j, pdmax) < 0; j++) {
                        if (((pde ^ ld32(pd + j * 4)) & 0xfffff000) == 0) {
                            break;
                        }
                    }
                    if (Integer.compareUnsigned(j, pdmax) < 0) {
                        st32(pd + j * 4, ld32(pd + j * 4) | pde & 1 << 5);
                    } else {
                        st32(pd + pdmax++ * 4, pde);
                    }
                }
            }
            for (i = 0; Integer.compareUnsigned(i, pdmax) < 0; i++) {
                pde = ld32(pd + i * 4);
                pdea = pde & 0xfffff000;
                for (j = 0; Integer.compareUnsigned(j, 1024) < 0; j++) {
                    pte = Cpumem.memp_read32_fast(pdea + j * 4);
                    if ((pte & 1 << 0) != 0 && Integer.compareUnsigned(pte, 0x1000000 / 16 * 16 / 128 * 128) < 0) {
                        if ((pde & 1 << 5) != 0 && (pte & 1 << 5) != 0) {
                            st8(use + (pte >>> 12), Memdbg32_h.MEMDBG32_PALPAGE1);
                        } else if (ldu8(use + (pte >>> 12)) == 0) {
                            st8(use + (pte >>> 12), Memdbg32_h.MEMDBG32_PALPAGE0);
                        }
                    }
                }
            }
        } else {
            Libc.memset(use, Memdbg32_h.MEMDBG32_PALREAL, 256);
            Libc.memset(use + 4000, Memdbg32_h.MEMDBG32_PALREAL, 0x60000 >> 12);
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu16(Pccore.pccore + PCCORE.extmem) != 0) {
                Libc.memset(use + 256, Memdbg32_h.MEMDBG32_PALPM, 128 * 2 * ldu16(Pccore.pccore + PCCORE.extmem) < 4352 - 256 ? 128 * 2 * ldu16(Pccore.pccore + PCCORE.extmem) : 4352 - 256);
            }
        }
        for (i = 0; Integer.compareUnsigned(i, 16 * 2) < 0; i++) {
            for (j = 0; Integer.compareUnsigned(j, 128) < 0; j++) {
                Cmndraw.cmndraw_fill(vram, 8 + j * Memdbg32_h.MEMDBG32_BLOCKW, i * Memdbg32_h.MEMDBG32_BLOCKH, Memdbg32_h.MEMDBG32_BLOCKW - 1, Memdbg32_h.MEMDBG32_BLOCKH - 1, memdbg32 + MEMDBG32.pal + ldu8(use + (i * 128 + j)) * CMNPAL.SIZEOF);
            }
        }
        for (i = 0; Integer.compareUnsigned(i, 16) < 0; i++) {
            Libc.sprintf(str, s_0, va(i));
            Cmndraw.cmddraw_text8(vram, 0, i * Memdbg32_h.MEMDBG32_BLOCKH * 2, str, memdbg32 + MEMDBG32.pal + 6 * CMNPAL.SIZEOF);
        }
        Cmndraw.cmddraw_text8(vram, 0, ld32(memdbg32 + MEMDBG32.height) - 8, ld32(modestr + mode * 4), memdbg32 + MEMDBG32.pal + 6 * CMNPAL.SIZEOF);
        return leave(fp + 8464, 1 == 1 ? 1 : 0);
    }
}

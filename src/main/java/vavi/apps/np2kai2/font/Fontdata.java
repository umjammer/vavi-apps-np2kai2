// ported from np2kai: font/fontdata.c

package vavi.apps.np2kai2.font;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fontdata.c
 */
@SuppressWarnings("unused")
public final class Fontdata {

    private Fontdata() {}

    public static final int pc88ankname = alloc(9, 4);
    public static final int pc88knj1name = alloc(11, 4);
    public static final int pc88knj2name = alloc(11, 4);
    public static final int pc98fontname = alloc(9, 4);
    public static final int pc98fontname_s = alloc(9, 4);
    public static final int v98fontname = alloc(9, 4);
    public static final int v98fontname_s = alloc(9, 4);
    public static final int fm7ankname = alloc(13, 4);
    public static final int fm7knjname = alloc(10, 4);
    public static final int x1ank1name = alloc(11, 4);
    public static final int x1ank2name = alloc(11, 4);
    public static final int x1knjname = alloc(11, 4);
    public static final int x68kfontname = alloc(10, 4);
    public static final int x68kfontname_s = alloc(10, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(pc88ankname, "PC88.FNT");
        stz(pc88knj1name, "KANJI1.ROM");
        stz(pc88knj2name, "KANJI2.ROM");
        stz(pc98fontname, "FONT.BMP");
        stz(pc98fontname_s, "font.bmp");
        stz(v98fontname, "FONT.ROM");
        stz(v98fontname_s, "font.rom");
        stz(fm7ankname, "SUBSYS_C.ROM");
        stz(fm7knjname, "KANJI.ROM");
        stz(x1ank1name, "FNT0808.X1");
        stz(x1ank2name, "FNT0816.X1");
        stz(x1knjname, "FNT1616.X1");
        stz(x68kfontname, "CGROM.DAT");
        stz(x68kfontname_s, "cgrom.dat");
    }

    public static void patch29(int jish, int src) {
        int i = 0;
        int p = 0;
        p = Cpumem.mem + 0x110000 + 0x21000 + (jish << 4);
        for (i = 0x21; Integer.compareUnsigned(i, 0x7f) < 0; i++) {
            Libc.memcpy(p, src, 16);
            p += 0x1000;
            src += 16;
        }
    }

    public static void patch2c() {
        int i = 0;
        int j = 0;
        int p = 0;
        int q = 0;
        p = Fontdata_res.fontdata_2c;
        q = Cpumem.mem + 0x110000 + 0x240c0;
        for (i = 0x24; Integer.compareUnsigned(i, 0x70) < 0; i++) {
            for (j = 0; Integer.compareUnsigned(j, 16) < 0; j++) {
                st8(q + (j + 0x800), ldu8(p));
                st8(q + (j + 0x000), ldu8(p + 1));
                p += 2;
            }
            q += 0x1000;
        }
    }

    public static void fontdata_ank8store(int ptr, int pos, int cnt) {
        int dat = 0;
        dat = Cpumem.mem + 0x110000 + 0x82000 + pos * 16;
        while (cnt-- != 0) {
            Libc.memcpy(dat, ptr, 8);
            dat += 16;
            ptr += 8;
        }
    }

    public static void fontdata_patch16a() {
        Libc.memcpy(Cpumem.mem + 0x110000 + 0x80000, Fontdata_res.fontdata_16, 32 * 16);
    }

    public static void fontdata_patch16b() {
        Libc.memcpy(Cpumem.mem + 0x110000 + 0x80800, Fontdata_res.fontdata_16 + 512, 32 * 16);
        Libc.memcpy(Cpumem.mem + 0x110000 + 0x80e00, Fontdata_res.fontdata_16 + 1024, 32 * 16);
    }

    public static void fontdata_patchjis() {
        patch29(0x09, Fontdata_res.fontdata_29);
        patch29(0x0a, Fontdata_res.fontdata_2a);
        patch29(0x0b, Fontdata_res.fontdata_2b);
        patch2c();
    }
}

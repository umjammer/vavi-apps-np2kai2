// ported from np2kai: font/fontx1.c

package vavi.apps.np2kai2.font;

import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Parts;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fontx1.c
 */
@SuppressWarnings("unused")
public final class Fontx1 {

    private Fontx1() {}

    public static void x1knjcpy(int dst, int src, int from, int to) {
        int i = 0;
        int j = 0;
        int k = 0;
        int p = 0;
        int q = 0;
        int sjis = 0;
        for (i = from; i < to; i++) {
            q = dst + 0x21000 + (i << 4);
            for (j = 0x21; j < 0x7f; j++) {
                p = 0;
                // 漢字のポインタを求める
                sjis = Parts.jis2sjis(i + 0x20 << 8 | j);
                if (Integer.compareUnsigned(sjis, 0x8140) >= 0 && Integer.compareUnsigned(sjis, 0x84c0) < 0) {
                    p = src + (sjis - 0x8140 << 5);
                } else if (Integer.compareUnsigned(sjis, 0x8890) >= 0 && Integer.compareUnsigned(sjis, 0xa000) < 0) {
                    p = src + 0x07000 + (sjis - 0x8890 << 5);
                } else if (Integer.compareUnsigned(sjis, 0xe040) >= 0 && Integer.compareUnsigned(sjis, 0xeab0) < 0) {
                    p = src + 0x35e00 + (sjis - 0xe040 << 5);
                }
                if (p != 0) {
                    // 規格内コードならば
                    // コピーする
                    for (k = 0; k < 16; k++) {
                        st8(q + k, ldu8(p++));
                        st8(q + k + 0x800, ldu8(p++));
                    }
                }
                q += 0x1000;
            }
        }
    }

    public static int fontx1_read(int filename, int loading) {
        final int fp = enter(4096);
        int fh = 0;
        int work = 0;
        final int fname = fp + 0;
        L1: {
            work = Libc.malloc(306176);
            if (work == 0) {
                break L1;
            }
            Milstr.milutf8_ncpy(fname, filename, 4096 / 1);
            // 8dot ANKを読み込む必要はある？
            if ((loading & Fontdata_h.FONT_ANK8) != 0) {
                Dosio.file_cutname(fname);
                Dosio.file_catname(fname, Fontdata.x1ank1name, 4096 / 1);
                fh = Dosio.file_open_rb(fname);
                if (fh != 0) {
                    if (Dosio.file_read(fh, work, 2048) == 2048) {
                        loading = loading & ~Fontdata_h.FONT_ANK8;
                        Fontdata.fontdata_ank8store(work + 0x100, 0x20, 0x60);
                        Fontdata.fontdata_ank8store(work + 0x500, 0xa0, 0x40);
                    }
                    Dosio.file_close(fh);
                }
            }
            // 16dot ANKを読み込む必要はあるか？
            if ((loading & Fontdata_h.FONTLOAD_ANK) != 0) {
                Dosio.file_cutname(fname);
                Dosio.file_catname(fname, Fontdata.x1ank2name, 4096 / 1);
                fh = Dosio.file_open_rb(fname);
                if (fh != 0) {
                    if (Dosio.file_read(fh, work, 4096) == 4096) {
                        // 16dot ASCIIを読む必要があるか
                        if ((loading & Fontdata_h.FONT_ANK16a) != 0) {
                            loading = loading & ~Fontdata_h.FONT_ANK16a;
                            Libc.memcpy(Cpumem.mem + 0x110000 + 0x80200, work + 0x200, 0x60 * 16);
                            Fontdata.fontdata_patch16a();
                        }
                        // 16dot ANK(0x80〜)を読む必要があるか
                        if ((loading & Fontdata_h.FONT_ANK16b) != 0) {
                            loading = loading & ~Fontdata_h.FONT_ANK16b;
                            Libc.memcpy(Cpumem.mem + 0x110000 + 0x80a00, work + 0xa00, 0x40 * 16);
                            Fontdata.fontdata_patch16b();
                        }
                    }
                    Dosio.file_close(fh);
                }
            }
            // 漢字を読み込む必要はあるか？
            if ((loading & (Fontdata_h.FONT_KNJ1 | Fontdata_h.FONT_KNJ2)) != 0) {
                Dosio.file_cutname(fname);
                Dosio.file_catname(fname, Fontdata.x1knjname, 4096 / 1);
                fh = Dosio.file_open_rb(fname);
                if (fh != 0) {
                    if (Dosio.file_read(fh, work, 306176) == 306176) {
                        // 第一水準漢字を読み込む？
                        if ((loading & Fontdata_h.FONT_KNJ1) != 0) {
                            loading = loading & ~Fontdata_h.FONT_KNJ1;
                            x1knjcpy(Cpumem.mem + 0x110000, work, 0x01, 0x30);
                            Fontdata.fontdata_patchjis();
                        }
                        // 第二水準を読む必要はある？
                        if ((loading & Fontdata_h.FONT_KNJ2) != 0) {
                            loading = loading & ~Fontdata_h.FONT_KNJ2;
                            x1knjcpy(Cpumem.mem + 0x110000, work, 0x31, 0x50);
                        }
                    }
                    Dosio.file_close(fh);
                }
            }
            // メモリを解放する
            Libc.free(work);
        }
        leave(fp + 4096);
        return loading;
    }
}

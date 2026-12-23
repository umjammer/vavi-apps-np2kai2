// ported from np2kai: font/fontfm7.c

package vavi.apps.np2kai2.font;

import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fontfm7.c
 */
@SuppressWarnings("unused")
public final class Fontfm7 {

    private Fontfm7() {}

    public static void fm7ankcpy(int dst, int src, int from, int to) {
        int y = 0;
        int p = 0;
        int ank = 0;
        for (ank = from; ank < to; ank++) {
            // ANKフォントのスタート位置
            p = src + 0x6000 + (ank & 0x1f) * 0x20 + (ank / 0x20 - 1) * 0x400;
            for (y = 0; y < 16; y++) {
                st8(dst++, ldu8(p));
                p += 2;
            }
        }
    }

    public static void fm7knjcpy(int dst, int src, int from, int to) {
        int i = 0;
        int j = 0;
        int k = 0;
        int p = 0;
        int q = 0;
        for (i = from; i < to; i++) {
            q = dst + 0x21000 + (i << 4);
            for (j = 0x21; j < 0x7f; j++) {
                p = 0;
                // 漢字のポインタを求める
                if (i >= 0x01 && i < 0x08) {
                    // 2121〜277e
                    p = src + (j & 0x1f) * 0x20 + i * 0x400;
                    if (j >= 0x60) {
                        p += 0x2000;
                    } else if (j >= 0x40) {
                        p += 0x4000;
                    }
                } else if (i >= 0x10 && i < 0x20) {
                    // 3021〜3f7e
                    p = src + 0x08000 + (j & 0x1f) * 0x20 + (i - 0x10) * 0x400 + (j / 0x20 - 1) * 0x4000;
                } else if (i >= 0x20 && i < 0x50) {
                    // 4021〜4f7e
                    p = src + 0x14000 + (j & 0x1f) * 0x20 + (i - 0x20) * 0x400 + (j / 0x20 - 1) * 0x4000;
                }
                if (p != 0) {
                    // 規格内コードならば
                    // コピーする
                    for (k = 0; k < 16; k++) {
                        st8(q + k, ldu8(p));
                        st8(q + k + 0x800, ldu8(p + 1));
                        p += 2;
                    }
                }
                q += 0x1000;
            }
        }
    }

    public static int fontfm7_read(int filename, int loading) {
        final int fp = enter(4096);
        int fh = 0;
        int work = 0;
        final int fname = fp + 0;
        L1: {
            work = Libc.malloc(0x20000);
            if (work == 0) {
                break L1;
            }
            Milstr.milutf8_ncpy(fname, filename, 4096 / 1);
            // 8dot ANKを読み込む必要はある？
            if ((loading & Fontdata_h.FONT_ANK8) != 0) {
                Dosio.file_cutname(fname);
                Dosio.file_catname(fname, Fontdata.fm7ankname, 4096 / 1);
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
            // 16dot ASCII 及び 漢字を読み込む必要はあるか？
            if ((loading & (Fontdata_h.FONT_ANK16a | Fontdata_h.FONT_KNJ1)) != 0) {
                Dosio.file_cutname(fname);
                Dosio.file_catname(fname, Fontdata.fm7knjname, 4096 / 1);
                fh = Dosio.file_open_rb(fname);
                if (fh != 0) {
                    if (Dosio.file_read(fh, work, 0x20000) == 0x20000) {
                        // 16dot ASCIIを読み込む？
                        if ((loading & Fontdata_h.FONT_ANK16a) != 0) {
                            loading = loading & ~Fontdata_h.FONT_ANK16a;
                            fm7ankcpy(Cpumem.mem + 0x110000 + 0x80200, work, 0x20, 0x7f);
                            Fontdata.fontdata_patch16a();
                        }
                        // 第一水準漢字を読み込む？
                        if ((loading & Fontdata_h.FONT_KNJ1) != 0) {
                            loading = loading & ~Fontdata_h.FONT_KNJ1;
                            fm7knjcpy(Cpumem.mem + 0x110000, work, 0x01, 0x30);
                            Fontdata.fontdata_patchjis();
                        }
                    }
                    Dosio.file_close(fh);
                }
            }
            Libc.free(work);
        }
        leave(fp + 4096);
        return loading;
    }
}

// ported from np2kai: font/fontx68k.c

package vavi.apps.np2kai2.font;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fontx68k.c
 */
@SuppressWarnings("unused")
public final class Fontx68k {

    private Fontx68k() {}

    public static void x68kknjcpy(int dst, int src, int from, int to) {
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
                    p = src + ((i - 0x01) * 0x5e + (j - 0x21)) * 0x20;
                } else if (i >= 0x10 && i < 0x30) {
                    // 3021〜5f7e
                    p = src + 0x05e00 + ((i - 0x10) * 0x5e + (j - 0x21)) * 0x20;
                } else if (i >= 0x30 && i < 0x54) {
                    // 5021〜737e
                    p = src + 0x1d600 + ((i - 0x30) * 0x5e + (j - 0x21)) * 0x20;
                } else if (i == 0x54 && j < 0x25) {
                    // 7421〜7424
                    p = src + 0x1d600 + ((0x54 - 0x30) * 0x5e + (j - 0x21)) * 0x20;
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

    public static int fontx68k_read(int filename, int loading) {
        int fh = 0;
        int work = 0;
        L3: {
            L2: {
                L1: {
                    // ファイルをオープン
                    fh = Dosio.file_open_rb(filename);
                    if (fh == 0) {
                        break L3;
                    }
                    // メモリアロケート
                    work = Libc.malloc(0x3b800);
                    if (work == 0) {
                        break L2;
                    }
                    // CGROM.DAT の読み込み
                    if (Dosio.file_read(fh, work, 0x3b800) != 0x3b800) {
                        break L1;
                    }
                    // 8dot ANKを読む必要があるか
                    if ((loading & Fontdata_h.FONT_ANK8) != 0) {
                        loading = loading & ~Fontdata_h.FONT_ANK8;
                        Fontdata.fontdata_ank8store(work + 0x3a100, 0x20, 0x60);
                        Fontdata.fontdata_ank8store(work + 0x3a500, 0xa0, 0x40);
                    }
                    // 16dot ASCIIを読む必要があるか
                    if ((loading & Fontdata_h.FONT_ANK16a) != 0) {
                        loading = loading & ~Fontdata_h.FONT_ANK16a;
                        Libc.memcpy(Cpumem.mem + 0x110000 + 0x80200, work + 0x3aa00, 0x60 * 16);
                        Fontdata.fontdata_patch16a();
                    }
                    // 16dot ANK(0x80〜)を読む必要があるか
                    if ((loading & Fontdata_h.FONT_ANK16b) != 0) {
                        loading = loading & ~Fontdata_h.FONT_ANK16b;
                        Libc.memcpy(Cpumem.mem + 0x110000 + 0x80a00, work + 0x3b200, 0x40 * 16);
                        Fontdata.fontdata_patch16b();
                    }
                    // 第一水準漢字を読み込む？
                    if ((loading & Fontdata_h.FONT_KNJ1) != 0) {
                        loading = loading & ~Fontdata_h.FONT_KNJ1;
                        x68kknjcpy(Cpumem.mem + 0x110000, work, 0x01, 0x30);
                        Fontdata.fontdata_patchjis();
                    }
                    // 第二水準を読む必要はある？
                    if ((loading & Fontdata_h.FONT_KNJ2) != 0) {
                        loading = loading & ~Fontdata_h.FONT_KNJ2;
                        x68kknjcpy(Cpumem.mem + 0x110000, work, 0x30, 0x60);
                    }
                }
                Libc.free(work);
            }
            Dosio.file_close(fh);
        }
        return loading;
    }
}

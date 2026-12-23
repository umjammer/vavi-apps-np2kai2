// ported from np2kai: font/fontpc88.c

package vavi.apps.np2kai2.font;

import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fontpc88.c
 */
@SuppressWarnings("unused")
public final class Fontpc88 {

    private Fontpc88() {}

    public static void pc88knjcpy1(int dst, int src, int from, int to) {
        int i = 0;
        int j = 0;
        int k = 0;
        int p = 0;
        int q = 0;
        for (i = from; i < to; i++) {
            q = dst + 0x21000 + (i << 4);
            for (j = 0x21; j < 0x7f; j++) {
                p = 0;
                // BITMAP上の漢字のポインタを求める
                // 2121〜277e
                if (i >= 0x01 && i <= 0x07) {
                    p = src + (j & 0x1f) * 0x20 + i * 0x400 + (j & 0x60) * 0x100;
                } else if (i >= 0x10 && i <= 0x2f) {
                    p = src + (j & 0x1f) * 0x20 + (i & 0x7) * 0x400 + ((i - 0x10) / 0x8 ^ 2) * 0x2000 + (j & 0x60) / 0x20 * 0x8000;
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

    public static void pc88knjcpy2(int dst, int src, int from, int to) {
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
                // 7021〜737e
                if (i >= 0x50 && i <= 0x53) {
                    p = src + (j & 0x1f) * 0x20 + (i - 0x50) * 0x400 + (j & 0x60) * 0x100;
                } else if (i >= 0x30 && i <= 0x4f) {
                    p = src + (j & 0x1f) * 0x20 + (i & 0x7) * 0x400 + (i - 0x30) / 0x8 * 0x2000 + (j & 0x60) / 0x20 * 0x8000;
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

    public static int fontpc88_read(int filename, int loading) {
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
            // 第２水準以外を読む必要はある？
            if ((loading & (Fontdata_h.FONT_ANK8 | Fontdata_h.FONTLOAD_ANK | Fontdata_h.FONT_KNJ1)) != 0) {
                // あったら読み込んでみる
                Dosio.file_cutname(fname);
                Dosio.file_catname(fname, Fontdata.pc88knj1name, 4096 / 1);
                fh = Dosio.file_open_rb(fname);
                if (fh != 0) {
                    if (Dosio.file_read(fh, work, 0x20000) == 0x20000) {
                        // 8dot ANKを読む必要があるか
                        if ((loading & Fontdata_h.FONT_ANK8) != 0) {
                            loading = loading & ~Fontdata_h.FONT_ANK8;
                            Fontdata.fontdata_ank8store(work + 0x1000, 0, 256);
                        }
                        // 16dot ASCIIを読む必要があるか
                        if ((loading & Fontdata_h.FONT_ANK16a) != 0) {
                            loading = loading & ~Fontdata_h.FONT_ANK16a;
                            Libc.memcpy(Cpumem.mem + 0x110000 + 0x80000, work, 16 * 128);
                        }
                        // 16dot ANK(0x80〜)を読む必要があるか
                        if ((loading & Fontdata_h.FONT_ANK16b) != 0) {
                            loading = loading & ~Fontdata_h.FONT_ANK16b;
                            Libc.memcpy(Cpumem.mem + 0x110000 + 0x80800, work + 0x0800, 16 * 128);
                        }
                        // 第一水準漢字を読み込む？
                        if ((loading & Fontdata_h.FONT_KNJ1) != 0) {
                            loading = loading & ~Fontdata_h.FONT_KNJ1;
                            pc88knjcpy1(Cpumem.mem + 0x110000, work, 0x01, 0x30);
                            Fontdata.fontdata_patchjis();
                        }
                    }
                    // クローズして セクション終わり
                    Dosio.file_close(fh);
                }
            }
            // 第２水準を読む必要はある？
            if ((loading & Fontdata_h.FONT_KNJ2) != 0) {
                // あったら読み込んでみる
                Dosio.file_cutname(fname);
                Dosio.file_catname(fname, Fontdata.pc88knj2name, 4096 / 1);
                fh = Dosio.file_open_rb(fname);
                if (fh != 0) {
                    if (Dosio.file_read(fh, work, 0x20000) == 0x20000) {
                        loading = loading & ~Fontdata_h.FONT_KNJ2;
                        pc88knjcpy2(Cpumem.mem + 0x110000, work, 0x31, 0x56);
                    }
                    // クローズして セクション終わり
                    Dosio.file_close(fh);
                }
            }
            // ANKを読み込む必要はある？
            if ((loading & (Fontdata_h.FONT_ANK8 | Fontdata_h.FONTLOAD_ANK)) != 0) {
                // あったら読み込んでみる
                Dosio.file_cutname(fname);
                Dosio.file_catname(fname, Fontdata.pc88ankname, 4096 / 1);
                fh = Dosio.file_open_rb(fname);
                if (fh != 0) {
                    // 読み込んでみる
                    if (Dosio.file_read(fh, work, 0x1800) == 0x1800) {
                        // 8dot ANKを読む必要があるか
                        if ((loading & Fontdata_h.FONT_ANK8) != 0) {
                            loading = loading & ~Fontdata_h.FONT_ANK8;
                            Fontdata.fontdata_ank8store(work, 0, 256);
                        }
                        // 16dot ASCIIを読む必要があるか
                        if ((loading & Fontdata_h.FONT_ANK16a) != 0) {
                            loading = loading & ~Fontdata_h.FONT_ANK16a;
                            Libc.memcpy(Cpumem.mem + 0x110000 + 0x80000, work + 0x0800, 16 * 128);
                        }
                        // 16dot ANK(0x80〜)を読む必要があるか
                        if ((loading & Fontdata_h.FONT_ANK16b) != 0) {
                            loading = loading & ~Fontdata_h.FONT_ANK16b;
                            Libc.memcpy(Cpumem.mem + 0x110000 + 0x80800, work + 0x1000, 16 * 128);
                        }
                    }
                    // クローズして ANKは終わり
                    Dosio.file_close(fh);
                }
            }
            Libc.free(work);
        }
        leave(fp + 4096);
        return loading;
    }
}

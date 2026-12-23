// ported from np2kai: font/fontv98.c

package vavi.apps.np2kai2.font;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fontv98.c
 */
@SuppressWarnings("unused")
public final class Fontv98 {

    private Fontv98() {}

    public static void v98knjcpy(int dst, int src, int from, int to) {
        int i = 0;
        int j = 0;
        int k = 0;
        int p = 0;
        int q = 0;
        for (i = from; i < to; i++) {
            p = src + 0x1800 + 0x60 * 32 * (i - 1);
            q = dst + 0x20000 + (i << 4);
            for (j = 0x20; j < 0x80; j++) {
                for (k = 0; k < 16; k++) {
                    st8(q + 0x800, ldu8(p + 16));
                    st8(q++, ldu8(p++));
                }
                p += 16;
                q += 4080;
            }
        }
    }

    public static int fontv98_read(int filename, int loading) {
        int fh = 0;
        int v98fnt = 0;
        L3: {
            L2: {
                L1: {
                    if ((loading & Fontdata_h.FONTLOAD_ALL) == 0) {
                        break L3;
                    }
                    // ファイルをオープン
                    fh = Dosio.file_open_rb(filename);
                    if (fh == 0) {
                        break L3;
                    }
                    v98fnt = Libc.malloc(0x46800);
                    if (v98fnt == 0) {
                        break L2;
                    }
                    // FONT.ROM の読み込み
                    if (Dosio.file_read(fh, v98fnt, 0x46800) != 0x46800) {
                        break L1;
                    }
                    // 8x8 フォントを読む必要がある？
                    if ((loading & Fontdata_h.FONT_ANK8) != 0) {
                        loading = loading & ~Fontdata_h.FONT_ANK8;
                        Fontdata.fontdata_ank8store(v98fnt, 0, 256);
                    }
                    // 8x16 フォント(〜0x7f)を読む必要がある？
                    if ((loading & Fontdata_h.FONT_ANK16a) != 0) {
                        loading = loading & ~Fontdata_h.FONT_ANK16a;
                        Libc.memcpy(Cpumem.mem + 0x110000 + 0x80000, v98fnt + 0x0800, 16 * 128);
                    }
                    // 8x16 フォント(0x80〜)を読む必要がある？
                    if ((loading & Fontdata_h.FONT_ANK16b) != 0) {
                        loading = loading & ~Fontdata_h.FONT_ANK16b;
                        Libc.memcpy(Cpumem.mem + 0x110000 + 0x80800, v98fnt + 0x1000, 16 * 128);
                    }
                    // 第一水準漢字を読む必要がある？
                    if ((loading & Fontdata_h.FONT_KNJ1) != 0) {
                        loading = loading & ~Fontdata_h.FONT_KNJ1;
                        v98knjcpy(Cpumem.mem + 0x110000, v98fnt, 0x01, 0x30);
                    }
                    // 第二水準漢字を読む必要がある？
                    if ((loading & Fontdata_h.FONT_KNJ2) != 0) {
                        loading = loading & ~Fontdata_h.FONT_KNJ2;
                        v98knjcpy(Cpumem.mem + 0x110000, v98fnt, 0x30, 0x56);
                    }
                    // 拡張漢字を読む必要がある？
                    if ((loading & Fontdata_h.FONT_KNJ3) != 0) {
                        loading = loading & ~Fontdata_h.FONT_KNJ3;
                        v98knjcpy(Cpumem.mem + 0x110000, v98fnt, 0x58, 0x5d);
                    }
                }
                Libc.free(v98fnt);
            }
            Dosio.file_close(fh);
        }
        // 後始末
        return loading;
    }
}

// ported from np2kai: font/fontpc98.c

package vavi.apps.np2kai2.font;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.common.Bmpdata;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.BMPDATA;
import vavi.apps.np2kai2.struct.BMPFILE;
import vavi.apps.np2kai2.struct.BMPINFO;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fontpc98.c
 */
@SuppressWarnings("unused")
public final class Fontpc98 {

    private Fontpc98() {}

    public static void pc98ankcpy(int dst, int src, int from, int to) {
        int y = 0;
        int p = 0;
        int ank = 0;
        for (ank = from; ank < to; ank++) {
            // ANKフォントのスタート位置
            p = src + 524288 + ank;
            for (y = 0; y < 16; y++) {
                p -= 256;
                // BMPなのでポインタは引かれる
                st8(dst++, ~ldu8(p) & 0xff);
            }
        }
    }

    public static void pc98knjcpy(int dst, int src, int from, int to) {
        int i = 0;
        int j = 0;
        int k = 0;
        int p = 0;
        int q = 0;
        for (i = from; i < to; i++) {
            p = src + 524288 + (i << 1) - 4096;
            q = dst + 0x1000 + (i << 4);
            for (j = 1; j < 0x80; j++) {
                for (k = 0; k < 16; k++) {
                    p -= 256;
                    st8(q + 0x800, ~ldu8(p + 1) & 0xff);
                    st8(q++, ~ldu8(p) & 0xff);
                }
                q += 4080;
            }
        }
    }

    public static int fontpc98_read(int filename, int loading) {
        final int fp = enter(80);
        int fh = 0;
        final int bf = fp + 0;
        final int bi = fp + 16;
        int bmpdata = 0;
        final int bd = fp + 56;
        int fptr = 0;
        L3: {
            L2: {
                L1: {
                    if ((loading & Fontdata_h.FONTLOAD_16) == 0) {
                        break L3;
                    }
                    // ファイルをオープン
                    fh = Dosio.file_open_rb(filename);
                    if (fh == 0) {
                        break L3;
                    }
                    // BITMAPFILEHEADER の読み込み
                    if (Dosio.file_read(fh, bf, BMPFILE.SIZEOF) != BMPFILE.SIZEOF || ldu8(bf + BMPFILE.bfType) != 'B' || ldu8(bf + BMPFILE.bfType + 1) != 'M') {
                        break L2;
                    }
                    // BITMAPINFOHEADER の読み込み
                    if (Dosio.file_read(fh, bi, BMPINFO.SIZEOF) != BMPINFO.SIZEOF || Bmpdata.bmpdata_getinfo(bi, bd) != Common_h.SUCCESS || ld32(bd + BMPDATA.width) != 2048 || ld32(bd + BMPDATA.height) != 2048 || ld32(bd + BMPDATA.bpp) != 1 || (ldu8(bi + BMPINFO.biSizeImage) | ldu8(bi + BMPINFO.biSizeImage + 1) << 8 | ldu8(bi + BMPINFO.biSizeImage + 2) << 16 | ldu8(bi + BMPINFO.biSizeImage + 3) << 24) != 2048 / 8 * 2048) {
                        break L2;
                    }
                    // BITMAPデータ頭だし
                    fptr = ldu8(bf + BMPFILE.bfOffBits) | ldu8(bf + BMPFILE.bfOffBits + 1) << 8 | ldu8(bf + BMPFILE.bfOffBits + 2) << 16 | ldu8(bf + BMPFILE.bfOffBits + 3) << 24;
                    if (Dosio.file_seek(fh, (long) fptr, 0) != (long) fptr) {
                        break L2;
                    }
                    // メモリアロケート
                    bmpdata = Libc.malloc(2048 / 8 * 2048);
                    if (bmpdata == 0) {
                        break L2;
                    }
                    // BITMAPデータの読みだし
                    if (Dosio.file_read(fh, bmpdata, 2048 / 8 * 2048) != 2048 / 8 * 2048) {
                        break L1;
                    }
                    // 8x16 フォント(〜0x7f)を読む必要がある？
                    if ((loading & Fontdata_h.FONT_ANK16a) != 0) {
                        loading = loading & ~Fontdata_h.FONT_ANK16a;
                        pc98ankcpy(Cpumem.mem + 0x110000 + 0x80000, bmpdata, 0x000, 0x080);
                    }
                    // 8x16 フォント(0x80〜)を読む必要がある？
                    if ((loading & Fontdata_h.FONT_ANK16b) != 0) {
                        loading = loading & ~Fontdata_h.FONT_ANK16b;
                        pc98ankcpy(Cpumem.mem + 0x110000 + 0x80800, bmpdata, 0x080, 0x100);
                    }
                    // 第一水準漢字を読む必要がある？
                    if ((loading & Fontdata_h.FONT_KNJ1) != 0) {
                        loading = loading & ~Fontdata_h.FONT_KNJ1;
                        pc98knjcpy(Cpumem.mem + 0x110000, bmpdata, 0x01, 0x30);
                    }
                    // 第二水準漢字を読む必要がある？
                    if ((loading & Fontdata_h.FONT_KNJ2) != 0) {
                        loading = loading & ~Fontdata_h.FONT_KNJ2;
                        pc98knjcpy(Cpumem.mem + 0x110000, bmpdata, 0x30, 0x56);
                    }
                    // 拡張漢字を読む必要がある？
                    if ((loading & Fontdata_h.FONT_KNJ3) != 0) {
                        loading = loading & ~Fontdata_h.FONT_KNJ3;
                        pc98knjcpy(Cpumem.mem + 0x110000, bmpdata, 0x58, 0x60);
                    }
                }
                Libc.free(bmpdata);
            }
            Dosio.file_close(fh);
        }
        leave(fp + 80);
        return loading;
    }
}

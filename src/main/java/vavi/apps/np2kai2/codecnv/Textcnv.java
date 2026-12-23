// ported from np2kai: codecnv/textcnv.c

package vavi.apps.np2kai2.codecnv;

import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.TCINF;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * textcnv.c
 */
@SuppressWarnings("unused")
public final class Textcnv {

    private Textcnv() {}

    public static int textcnv_getinfo(int inf, int hdr, int hdrsize) {
        final int fp = enter(16);
        int textcode = 0;
        final int info = fp + 0;
        textcode = Textcnv_h.TEXTCNV_DEFAULT;
        Libc.memset(info, 0, TCINF.SIZEOF);
        if (Integer.compareUnsigned(hdrsize, 3) >= 0 && ldu8(hdr) == 0xef && ldu8(hdr + 1) == 0xbb && ldu8(hdr + 2) == 0xbf) {
            // UTF-8
            textcode = Textcnv_h.TEXTCNV_UTF8;
            st8(info + TCINF.width, 1);
            st8(info + TCINF.hdrsize, 3);
        } else if (Integer.compareUnsigned(hdrsize, 2) >= 0 && ldu8(hdr) == 0xff && ldu8(hdr + 1) == 0xfe) {
            // UCSLE
            textcode = Textcnv_h.TEXTCNV_UCS2;
            st8(info + TCINF.width, 2);
            st8(info + TCINF.hdrsize, 2);
        } else if (Integer.compareUnsigned(hdrsize, 2) >= 0 && ldu8(hdr) == 0xfe && ldu8(hdr + 1) == 0xff) {
            // UCS2BE
            // UCSLE
            textcode = Textcnv_h.TEXTCNV_UCS2;
            st8(info + TCINF.xendian, 1);
            st8(info + TCINF.width, 2);
            st8(info + TCINF.hdrsize, 2);
        } else {
            st8(info + TCINF.width, 1);
        }
        switch (textcode) {
        case Textcnv_h.TEXTCNV_UTF8:
            st8(info + TCINF.caps, Textcnv_h.TEXTCNV_READ | Textcnv_h.TEXTCNV_WRITE);
            break;
        case Textcnv_h.TEXTCNV_UCS2:
            st8(info + TCINF.caps, Textcnv_h.TEXTCNV_READ | Textcnv_h.TEXTCNV_WRITE);
            st32(info + TCINF.tooem, Ucs2utf8.fp_codecnv_ucs2toutf8);
            st32(info + TCINF.fromoem, Utf8ucs2.fp_codecnv_utf8toucs2);
            break;
        }
        // defined(OSLANG_*)
        // defined(OSLANG_*)
        if (inf != 0) {
            copy(inf, info, TCINF.SIZEOF);
        }
        return leave(fp + 16, ldu8(info + TCINF.caps));
    }
}

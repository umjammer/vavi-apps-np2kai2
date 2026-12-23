// ported from np2kai: vram/maketext.c

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.font.Font;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.io.Gdc_cmd_h;
import vavi.apps.np2kai2.io.Gdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.DSYNC;
import vavi.apps.np2kai2.struct.TRAM_T;
import vavi.apps.np2kai2.struct._CRTC;
import vavi.apps.np2kai2.struct._CRTC_anon;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCDATA;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * maketext.c
 */
@SuppressWarnings("unused")
public final class Maketext {

    private Maketext() {}

    public static final int tramflag = alloc(TRAM_T.SIZEOF, 4);
    public static final int text_table = alloc(2048, 4);
    public static final int text_tblx2 = alloc(4096, 4);

    public static void maketext_initialize() {
        int i = 0;
        int j = 0;
        int bit = 0;
        Libc.memset(text_table, 0, 2048);
        for (i = 0; i < 8; i++) {
            for (j = 0; j < 16; j++) {
                for (bit = 1; bit < 0x10; bit = bit << 1 & 0xff) {
                    st32(text_table + (i * 16 + j) * 4, ld32(text_table + (i * 16 + j) * 4) << 8);
                    st32(text_table + (i * 16 + j + 128) * 4, ld32(text_table + (i * 16 + j + 128) * 4) << 8);
                    if ((j & bit) != 0) {
                        st32(text_table + (i * 16 + j) * 4, ld32(text_table + (i * 16 + j) * 4) | i + 1 << 4);
                    } else {
                        st32(text_table + (i * 16 + j + 128) * 4, ld32(text_table + (i * 16 + j + 128) * 4) | i + 1 << 4);
                    }
                }
            }
        }
        for (i = 0; i < 256; i++) {
            st32(text_table + (i + 256) * 4, ld32(text_table + (i ^ 0x80) * 4));
        }
        for (i = 0; i < 512; i++) {
            st32(text_tblx2 + i * 8, ld32(text_table + i * 4) & 0x000000ff);
            st32(text_tblx2 + i * 8, ld32(text_tblx2 + i * 8) | (ld32(text_table + i * 4) & 0x0000ffff) << 8);
            st32(text_tblx2 + i * 8, ld32(text_tblx2 + i * 8) | (ld32(text_table + i * 4) & 0x0000ff00) << 16);
            st32(text_tblx2 + i * 8 + 4, (ld32(text_table + i * 4) & 0x00ff0000) >> 16);
            st32(text_tblx2 + i * 8 + 4, ld32(text_tblx2 + i * 8 + 4) | (ld32(text_table + i * 4) & 0xffff0000) >>> 8);
            st32(text_tblx2 + i * 8 + 4, ld32(text_tblx2 + i * 8 + 4) | ld32(text_table + i * 4) & 0xff000000);
        }
    }

    public static void maketext_reset() {
        Libc.memset(tramflag, 0, TRAM_T.SIZEOF);
    }

    public static int dirtyonblink() {
        int ret = 0;
        int i = 0;
        ret = 0;
        for (i = 0; i < 0x1000; i++) {
            if ((ldu8(Cpumem.mem + (0xa2000 + i * 2)) & Maketext_h.TXTATR_BL) != 0) {
                ret = 1;
                st8(Vram.tramupdate + i, ldu8(Vram.tramupdate + i) | 1);
            }
        }
        return ret;
    }

    public static int maketext_curblink() {
        int ret = 0;
        int csrw = 0;
        ret = 0;
        if ((ldu8(tramflag + TRAM_T.renewal) & 1) != 0) {
            st8(tramflag + TRAM_T.curdisp, ldu8(tramflag + TRAM_T.count) & 1);
            if ((ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM) & 0x80) == 0) {
                st8(tramflag + TRAM_T.curdisp, 0);
            } else if ((ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 10) & 0x20) != 0) {
                st8(tramflag + TRAM_T.curdisp, 1);
            }
            csrw = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 1) << 8;
            if (ldu8(tramflag + TRAM_T.curdisp) != ldu8(tramflag + TRAM_T.curdisplast) || ldu16(tramflag + TRAM_T.curpos) != csrw) {
                if (ldu8(tramflag + TRAM_T.curdisplast) != 0 && ldu16(tramflag + TRAM_T.curpos) < 0x1000) {
                    st8(Vram.tramupdate + ldu16(tramflag + TRAM_T.curpos), ldu8(Vram.tramupdate + ldu16(tramflag + TRAM_T.curpos)) | 1);
                }
                st8(tramflag + TRAM_T.curdisplast, ldu8(tramflag + TRAM_T.curdisp));
                st16(tramflag + TRAM_T.curpos, csrw);
                if (ldu8(tramflag + TRAM_T.curdisplast) != 0 && ldu16(tramflag + TRAM_T.curpos) < 0x1000) {
                    st8(Vram.tramupdate + ldu16(tramflag + TRAM_T.curpos), ldu8(Vram.tramupdate + ldu16(tramflag + TRAM_T.curpos)) | 1);
                }
                ret = Gdc_h.GDCSCRN_REDRAW;
            }
        }
        if ((ldu8(tramflag + TRAM_T.renewal) & 2) != 0) {
            st8(tramflag + TRAM_T.blinkdisp, (ldu8(tramflag + TRAM_T.count) & 3) != 0 ? 1 : 0);
            if (ldu8(tramflag + TRAM_T.blink) != 0) {
                st8(tramflag + TRAM_T.blink, dirtyonblink());
                if (ldu8(tramflag + TRAM_T.blink) != 0) {
                    ret = Gdc_h.GDCSCRN_REDRAW;
                }
            }
        }
        st8(tramflag + TRAM_T.renewal, 0);
        return ret;
    }

    public static void maketext(int text_renewal) {
        final int fp = enter(912);
        int multiple = 0;
        int TEXT_LR = 0;
        int TEXT_PL = 0;
        int TEXT_BL = 0;
        int TEXT_CL = 0;
        int TEXT_SUR = 0;
        int TEXT_SDR = 0;
        int topline = 0;
        int lines = 0;
        int nowline = 0;
        int wait2 = 0;
        int pitch = 0;
        int csrw = 0;
        int esi = 0;
        int scroll = 0;
        int scrp = 0;
        int wait1 = 0;
        int LRcnt = 0;
        int reloadline = 0;
        int new_flag = 0;
        int cur_line = 0;
        int linecnt = 0;
        int q = 0;
        int y = 0;
        int line_effect = 0;
        // for gcc
        int x = 0;
        final int bitmap = fp + 0;
        final int curx = fp + 512;
        final int color = fp + 644;
        if (text_renewal != 0) {
            st8(tramflag + TRAM_T.gaiji, 0);
        }
        multiple = (ldu8(Iocore.gdc + _GDC.mode1) & 8) == 0 && (ldu8(Iocore.gdc + _GDC.crt15khz) & 1) == 0 ? 0x20 : 0x00;
        TEXT_LR = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM) & 0x1f;
        TEXT_PL = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.pl);
        TEXT_BL = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.bl) + 1;
        TEXT_CL = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.cl);
        TEXT_SUR = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.sur);
        TEXT_SDR = -1;
        if (TEXT_CL > 16) {
            TEXT_CL = 16;
        }
        if (TEXT_PL >= 16) {
            topline = TEXT_PL - 32;
            lines = TEXT_BL;
        } else {
            topline = TEXT_PL;
            lines = TEXT_BL - topline;
            if (lines <= 0) {
                lines += 32;
            }
        }
        nowline = topline;
        wait2 = 0;
        if (TEXT_SUR == 0) {
            wait2 = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl);
            TEXT_SDR = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.sdr) + 1;
        } else {
            TEXT_SUR = 32 - TEXT_SUR;
        }
        pitch = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH) & 0xfe;
        csrw = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 1) << 8;
        esi = (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 1) << 8) & 0x0fff;
        scroll = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2 + 1) << 8;
        scroll = (scroll & 0x3fff) >> 4;
        scrp = 0;
        wait1 = 0;
        LRcnt = 0;
        reloadline = 1 == 0 ? 1 : 0;
        new_flag = 0;
        cur_line = -1;
        linecnt = 0;
        q = Scrndraw.np2_tram + ld32(Dispsync.dsync + DSYNC.textvad);
        for (y = ld32(Dispsync.dsync + DSYNC.text_vbp); Integer.compareUnsigned(y, ld32(Dispsync.dsync + DSYNC.textymax)) < 0; ) {
            if (wait1 == 0) {
                if (first(LRcnt, LRcnt = LRcnt - 1 & 0xff) == 0) {
                    LRcnt = TEXT_LR;
                    reloadline = 1 == 1 ? 1 : 0;
                }
            } else {
                wait1 = wait1 - 1 & 0xff;
            }
            if (reloadline != 0) {
                reloadline = 1 == 0 ? 1 : 0;
                new_flag = text_renewal;
                cur_line = -1;
                line_effect = 0;
                if (new_flag == 0) {
                    int edi = 0;
                    edi = esi;
                    for (x = 0; x < Maketext_h.TEXTXMAX; x++) {
                        if (ldu8(Vram.tramupdate + edi) != 0) {
                            new_flag = 1;
                            break;
                        }
                        edi = edi + 1 & 0x0fff;
                    }
                }
                if (new_flag != 0) {
                    int edi = 0;
                    int gaiji1st = 0;
                    int kanji2nd = 0;
                    int lastbitp = 0;
                    edi = esi;
                    gaiji1st = 0;
                    kanji2nd = 1 == 0 ? 1 : 0;
                    lastbitp = 0;
                    for (x = 0; x < Maketext_h.TEXTXMAX; x++) {
                        // width80
                        if (edi == csrw) {
                            cur_line = x;
                        }
                        st8(curx + x, ldu8(Cpumem.mem + (0xa2000 + edi * 2)) & ~Maketext_h.TEXTATR_RGB);
                        line_effect = line_effect | ldu8(curx + x);
                        st16(color + x * 2, (ldu8(Cpumem.mem + (0xa2000 + edi * 2)) & Maketext_h.TEXTATR_RGB) >> 1);
                        if ((ldu8(curx + x) & Maketext_h.TXTATR_RV) != 0) {
                            // text reverse
                            st16(color + x * 2, ldu16(color + x * 2) | 0x80);
                        }
                        if (kanji2nd != 0) {
                            kanji2nd = 1 == 0 ? 1 : 0;
                            st32(bitmap + x * 4, lastbitp + 0x800);
                            st8(curx + (x - 1), ldu8(curx + (x - 1)) | 0x80);
                            st8(curx + x, ldu8(curx + x) | ldu8(curx + (x - 1)) & 0x20);
                        } else if ((ldu8(Cpumem.mem + (0xa0001 + edi * 2)) & ldu8(Iocore.gdc + _GDC.bitac)) == 0) {
                            gaiji1st = 0;
                            if ((ldu8(Iocore.gdc + _GDC.mode1) & 8) != 0) {
                                st32(bitmap + x * 4, 0x80000 + (ldu8(Cpumem.mem + (0xa0000 + edi * 2)) << 4));
                                if ((ldu8(curx + x) & Maketext_h.TXTATR_BG) != 0 && (ldu8(Iocore.gdc + _GDC.mode1) & 1) != 0) {
                                    st32(bitmap + x * 4, ld32(bitmap + x * 4) + 0x1000);
                                }
                            } else {
                                st32(bitmap + x * 4, 0x82000 + (ldu8(Cpumem.mem + (0xa0000 + edi * 2)) << 4));
                                st8(curx + x, ldu8(curx + x) | multiple);
                                // ver0.74
                                if ((ldu8(curx + x) & Maketext_h.TXTATR_BG) != 0 && (ldu8(Iocore.gdc + _GDC.mode1) & 1) != 0) {
                                    st32(bitmap + x * 4, ld32(bitmap + x * 4) + 8);
                                }
                            }
                        } else {
                            int kc = 0;
                            kc = ldu8(Cpumem.mem + 0xa0000 + edi * 2) | ldu8(Cpumem.mem + 0xa0000 + edi * 2 + 1) << 8;
                            st32(bitmap + x * 4, (kc & 0x7f7f) << 4);
                            kc &= 0x7f;
                            // ver0.78
                            if (kc == 0x56 || kc == 0x57) {
                                st8(tramflag + TRAM_T.gaiji, 1);
                                if (gaiji1st != 0 && ld32(bitmap + x * 4) == (lastbitp & ~15)) {
                                    st8(curx + (x - 1), ldu8(curx + (x - 1)) | 0x80);
                                }
                                st32(bitmap + x * 4, ld32(bitmap + x * 4) + gaiji1st);
                                gaiji1st ^= 0x800;
                            } else {
                                gaiji1st = 0;
                                if (Integer.compareUnsigned(kc, 0x09) < 0 || Integer.compareUnsigned(kc, 0x0c) >= 0) {
                                    kanji2nd = 1 == 1 ? 1 : 0;
                                }
                            }
                            if ((ldu8(curx + x) & Maketext_h.TXTATR_BG) != 0 && (ldu8(Iocore.gdc + _GDC.mode1) & 1) != 0) {
                                st8(curx + x, ldu8(curx + x) | 0x20);
                                st32(bitmap + x * 4, ld32(bitmap + x * 4) + 8);
                            } else if ((ldu8(Iocore.gdc + _GDC.mode1) & 8) == 0) {
                                st8(curx + x, ldu8(curx + x) | multiple);
                            }
                        }
                        lastbitp = ld32(bitmap + x * 4);
                        if ((ldu8(curx + x) & Maketext_h.TXTATR_ST) == 0) {
                            st32(bitmap + x * 4, 0);
                        } else if ((ldu8(curx + x) & Maketext_h.TXTATR_BL) != 0) {
                            st8(tramflag + TRAM_T.blink, 1);
                            if (ldu8(tramflag + TRAM_T.blinkdisp) == 0) {
                                st32(bitmap + x * 4, 0);
                            }
                        }
                        edi = edi + 1 & 0x0fff;
                    }
                    if (ldu8(tramflag + TRAM_T.curdisp) == 0) {
                        cur_line = -1;
                    }
                }
                esi = esi + pitch & 0x0fff;
            }
            if (TEXT_SDR == 0 && nowline >= topline + ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl)) {
                nowline = topline;
                TEXT_SDR--;
                wait1 = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl);
            }
            if (wait2 == 0) {
                if (new_flag != 0) {
                    st8(Scrndraw.renewal_line + y, ldu8(Scrndraw.renewal_line + y) | 4);
                    if (cur_line >= 0) {
                        if (nowline >= (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 10) & 0x1f) && nowline <= ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 11) >> 3) {
                            st16(color + cur_line * 2, ldu16(color + cur_line * 2) | 256);
                            if ((ldu8(curx + cur_line) & 0x80) != 0) {
                                st16(color + (cur_line + 1) * 2, ldu16(color + (cur_line + 1) * 2) | 256);
                            }
                        } else {
                            st16(color + cur_line * 2, ldu16(color + cur_line * 2) & ~256);
                            if ((ldu8(curx + cur_line) & 0x80) != 0) {
                                st16(color + (cur_line + 1) * 2, ldu16(color + (cur_line + 1) * 2) & ~256);
                            }
                        }
                    }
                    if (nowline >= 0 && nowline < TEXT_CL) {
                        // width80
                        for (x = 0; x < Maketext_h.TEXTXMAX; x++) {
                            int fntline = 0;
                            int data = 0;
                            fntline = nowline;
                            if ((ldu8(curx + x) & 0x20) != 0) {
                                fntline >>= 1;
                            }
                            if (fntline == 0) {
                                Font.hook_fontrom(ld32(bitmap + x * 4) + (fntline & 0x0f));
                                Font.hf_codeul = 0;
                            }
                            data = ldu8(Cpumem.mem + 0x110000 + (ld32(bitmap + x * 4) + (fntline & 0x0f)));
                            st32(q, ld32(text_table + (ldu16(color + x * 2) + (data >> 4)) * 4));
                            st32(q + 4, ld32(text_table + (ldu16(color + x * 2) + (data & 15)) * 4));
                            q += 8;
                        }
                    } else {
                        // width80
                        for (x = 0; x < Maketext_h.TEXTXMAX; x++) {
                            st32(q, ld32(text_table + ldu16(color + x * 2) * 4));
                            st32(q + 4, ld32(text_table + ldu16(color + x * 2) * 4));
                            q += 8;
                        }
                    }
                    if ((line_effect & Maketext_h.TXTATR_UL) != 0 && nowline + 1 == lines) {
                        // アンダーライン位置
                        // width80
                        q -= 1024;
                        q += 4;
                        for (x = 0; x < Maketext_h.TEXTXMAX - 1; x++) {
                            if ((ldu8(curx + x) & Maketext_h.TXTATR_UL) != 0) {
                                st32(q, ld32(text_table + ((ldu16(color + x * 2) & 0x70) + 0x0f) * 4));
                                st32(q + 4, ld32(text_table + ((ldu16(color + (x + 1) * 2) & 0x70) + 0x0f) * 4));
                            }
                            q += 8;
                        }
                        if ((ldu8(curx + 127) & Maketext_h.TXTATR_UL) != 0) {
                            st32(q, ld32(text_table + ((ldu16(color + 254) & 0x70) + 0x0f) * 4));
                        }
                        q += 4;
                    }
                    if ((line_effect & Maketext_h.TXTATR_VL) != 0 && (ldu8(Iocore.gdc + _GDC.mode1) & 1) == 0) {
                        // width80
                        q -= 1024;
                        for (x = 0; x < Maketext_h.TEXTXMAX; x++) {
                            if ((ldu8(curx + x) & Maketext_h.TXTATR_VL) != 0) {
                                // text_table[] を 使ってないので注意
                                st8(q + 4, ldu8(q + 4) | (ldu16(color + x * 2) & 0x70) + 0x10);
                            }
                            q += 8;
                        }
                    }
                } else {
                    q += 1024;
                }
                y++;
                if (--scroll == 0) {
                    scrp = scrp + 4 & 0x0c;
                    esi = (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + scrp) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + scrp + 1) << 8) & 0x0fff;
                    scroll = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + scrp + 2) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + scrp + 2 + 1) << 8;
                    scroll = (scroll & 0x3fff) >> 4;
                    reloadline = 1 == 1 ? 1 : 0;
                }
            } else {
                wait2 = wait2 - 1 & 0xff;
            }
            nowline++;
            if (TEXT_SDR != 0 && nowline >= lines) {
                nowline = topline;
                TEXT_SDR--;
                if (++linecnt == TEXT_SUR) {
                    wait2 = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl);
                    TEXT_SDR = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.sdr) + 1;
                }
            }
        }
        Libc.memset(Vram.tramupdate, 0, 4096);
        leave(fp + 912);
    }

    public static void maketext40(int text_renewal) {
        final int fp = enter(912);
        int multiple = 0;
        int TEXT_LR = 0;
        int TEXT_PL = 0;
        int TEXT_BL = 0;
        int TEXT_CL = 0;
        int TEXT_SUR = 0;
        int TEXT_SDR = 0;
        int topline = 0;
        int lines = 0;
        int nowline = 0;
        int wait2 = 0;
        int pitch = 0;
        int csrw = 0;
        int esi = 0;
        int scroll = 0;
        int scrp = 0;
        int wait1 = 0;
        int LRcnt = 0;
        int reloadline = 0;
        int new_flag = 0;
        int cur_line = 0;
        int linecnt = 0;
        int q = 0;
        int y = 0;
        int line_effect = 0;
        // for gcc
        int x = 0;
        final int bitmap = fp + 0;
        final int curx = fp + 512;
        final int color = fp + 644;
        if (text_renewal != 0) {
            st8(tramflag + TRAM_T.gaiji, 0);
        }
        multiple = (ldu8(Iocore.gdc + _GDC.mode1) & 8) == 0 && (ldu8(Iocore.gdc + _GDC.crt15khz) & 1) == 0 ? 0x20 : 0x00;
        TEXT_LR = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM) & 0x1f;
        TEXT_PL = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.pl);
        TEXT_BL = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.bl) + 1;
        TEXT_CL = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.cl);
        TEXT_SUR = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.sur);
        TEXT_SDR = -1;
        if (TEXT_CL > 16) {
            TEXT_CL = 16;
        }
        if (TEXT_PL >= 16) {
            topline = TEXT_PL - 32;
            lines = TEXT_BL;
        } else {
            topline = TEXT_PL;
            lines = TEXT_BL - topline;
            if (lines <= 0) {
                lines += 32;
            }
        }
        nowline = topline;
        wait2 = 0;
        if (TEXT_SUR == 0) {
            wait2 = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl);
            TEXT_SDR = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.sdr) + 1;
        } else {
            TEXT_SUR = 32 - TEXT_SUR;
        }
        pitch = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH) & 0xfe;
        csrw = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 1) << 8;
        esi = (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 1) << 8) & 0x0fff;
        scroll = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2 + 1) << 8;
        scroll = (scroll & 0x3fff) >> 4;
        scrp = 0;
        wait1 = 0;
        LRcnt = 0;
        reloadline = 1 == 0 ? 1 : 0;
        new_flag = 0;
        cur_line = -1;
        linecnt = 0;
        q = Scrndraw.np2_tram + ld32(Dispsync.dsync + DSYNC.textvad);
        for (y = ld32(Dispsync.dsync + DSYNC.text_vbp); Integer.compareUnsigned(y, ld32(Dispsync.dsync + DSYNC.textymax)) < 0; ) {
            if (wait1 == 0) {
                if (first(LRcnt, LRcnt = LRcnt - 1 & 0xff) == 0) {
                    LRcnt = TEXT_LR;
                    reloadline = 1 == 1 ? 1 : 0;
                }
            } else {
                wait1 = wait1 - 1 & 0xff;
            }
            if (reloadline != 0) {
                reloadline = 1 == 0 ? 1 : 0;
                new_flag = text_renewal;
                cur_line = -1;
                line_effect = 0;
                if (new_flag == 0) {
                    int edi = 0;
                    edi = esi;
                    for (x = 0; x < Maketext_h.TEXTXMAX; x++) {
                        if (ldu8(Vram.tramupdate + edi) != 0) {
                            new_flag = 1;
                            break;
                        }
                        edi = edi + 1 & 0x0fff;
                    }
                }
                if (new_flag != 0) {
                    int edi = 0;
                    int gaiji1st = 0;
                    int kanji2nd = 0;
                    int lastbitp = 0;
                    edi = esi;
                    gaiji1st = 0;
                    kanji2nd = 1 == 0 ? 1 : 0;
                    lastbitp = 0;
                    for (x = 0; x < Maketext_h.TEXTXMAX / 2; x++) {
                        // width40
                        if (edi == csrw) {
                            cur_line = x;
                        }
                        st8(curx + x, ldu8(Cpumem.mem + (0xa2000 + edi * 2)) & ~Maketext_h.TEXTATR_RGB);
                        line_effect = line_effect | ldu8(curx + x);
                        st16(color + x * 2, (ldu8(Cpumem.mem + (0xa2000 + edi * 2)) & Maketext_h.TEXTATR_RGB) >> 1);
                        if ((ldu8(curx + x) & Maketext_h.TXTATR_RV) != 0) {
                            // text reverse
                            st16(color + x * 2, ldu16(color + x * 2) | 0x80);
                        }
                        if (kanji2nd != 0) {
                            kanji2nd = 1 == 0 ? 1 : 0;
                            st32(bitmap + x * 4, lastbitp + 0x800);
                            st8(curx + (x - 1), ldu8(curx + (x - 1)) | 0x80);
                            st8(curx + x, ldu8(curx + x) | ldu8(curx + (x - 1)) & 0x20);
                        } else if ((ldu8(Cpumem.mem + (0xa0001 + edi * 2)) & ldu8(Iocore.gdc + _GDC.bitac)) == 0) {
                            gaiji1st = 0;
                            if ((ldu8(Iocore.gdc + _GDC.mode1) & 8) != 0) {
                                st32(bitmap + x * 4, 0x80000 + (ldu8(Cpumem.mem + (0xa0000 + edi * 2)) << 4));
                                if ((ldu8(curx + x) & Maketext_h.TXTATR_BG) != 0 && (ldu8(Iocore.gdc + _GDC.mode1) & 1) != 0) {
                                    st32(bitmap + x * 4, ld32(bitmap + x * 4) + 0x1000);
                                }
                            } else {
                                st32(bitmap + x * 4, 0x82000 + (ldu8(Cpumem.mem + (0xa0000 + edi * 2)) << 4));
                                st8(curx + x, ldu8(curx + x) | multiple);
                                // ver0.74
                                if ((ldu8(curx + x) & Maketext_h.TXTATR_BG) != 0 && (ldu8(Iocore.gdc + _GDC.mode1) & 1) != 0) {
                                    st32(bitmap + x * 4, ld32(bitmap + x * 4) + 8);
                                }
                            }
                        } else {
                            int kc = 0;
                            kc = ldu8(Cpumem.mem + 0xa0000 + edi * 2) | ldu8(Cpumem.mem + 0xa0000 + edi * 2 + 1) << 8;
                            st32(bitmap + x * 4, (kc & 0x7f7f) << 4);
                            kc &= 0x7f;
                            // ver0.78
                            if (kc == 0x56 || kc == 0x57) {
                                st8(tramflag + TRAM_T.gaiji, 1);
                                if (gaiji1st != 0 && ld32(bitmap + x * 4) == (lastbitp & ~15)) {
                                    st8(curx + (x - 1), ldu8(curx + (x - 1)) | 0x80);
                                }
                                st32(bitmap + x * 4, ld32(bitmap + x * 4) + gaiji1st);
                                gaiji1st ^= 0x800;
                            } else {
                                gaiji1st = 0;
                                if (Integer.compareUnsigned(kc, 0x09) < 0 || Integer.compareUnsigned(kc, 0x0c) >= 0) {
                                    kanji2nd = 1 == 1 ? 1 : 0;
                                }
                            }
                            if ((ldu8(curx + x) & Maketext_h.TXTATR_BG) != 0 && (ldu8(Iocore.gdc + _GDC.mode1) & 1) != 0) {
                                st8(curx + x, ldu8(curx + x) | 0x20);
                                st32(bitmap + x * 4, ld32(bitmap + x * 4) + 8);
                            } else if ((ldu8(Iocore.gdc + _GDC.mode1) & 8) == 0) {
                                st8(curx + x, ldu8(curx + x) | multiple);
                            }
                        }
                        lastbitp = ld32(bitmap + x * 4);
                        if ((ldu8(curx + x) & Maketext_h.TXTATR_ST) == 0) {
                            st32(bitmap + x * 4, 0);
                        } else if ((ldu8(curx + x) & Maketext_h.TXTATR_BL) != 0) {
                            st8(tramflag + TRAM_T.blink, 1);
                            if (ldu8(tramflag + TRAM_T.blinkdisp) == 0) {
                                st32(bitmap + x * 4, 0);
                            }
                        }
                        edi = edi + 2 & 0x0fff;
                    }
                    if (ldu8(tramflag + TRAM_T.curdisp) == 0) {
                        cur_line = -1;
                    }
                }
                esi = esi + pitch & 0x0fff;
            }
            if (TEXT_SDR == 0 && nowline >= topline + ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl)) {
                nowline = topline;
                TEXT_SDR--;
                wait1 = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl);
            }
            if (wait2 == 0) {
                if (new_flag != 0) {
                    st8(Scrndraw.renewal_line + y, ldu8(Scrndraw.renewal_line + y) | 4);
                    if (cur_line >= 0) {
                        if (nowline >= (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 10) & 0x1f) && nowline <= ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 11) >> 3) {
                            st16(color + cur_line * 2, ldu16(color + cur_line * 2) | 256);
                            if ((ldu8(curx + cur_line) & 0x80) != 0) {
                                st16(color + (cur_line + 1) * 2, ldu16(color + (cur_line + 1) * 2) | 256);
                            }
                        } else {
                            st16(color + cur_line * 2, ldu16(color + cur_line * 2) & ~256);
                            if ((ldu8(curx + cur_line) & 0x80) != 0) {
                                st16(color + (cur_line + 1) * 2, ldu16(color + (cur_line + 1) * 2) & ~256);
                            }
                        }
                    }
                    if (nowline >= 0 && nowline < TEXT_CL) {
                        // width40
                        for (x = 0; x < Maketext_h.TEXTXMAX / 2; x++) {
                            int fntline = 0;
                            int data = 0;
                            fntline = nowline;
                            if ((ldu8(curx + x) & 0x20) != 0) {
                                fntline >>= 1;
                            }
                            if (fntline == 0) {
                                Font.hook_fontrom(ld32(bitmap + x * 4) + (fntline & 0x0f));
                                Font.hf_codeul = 0;
                            }
                            data = ldu8(Cpumem.mem + 0x110000 + (ld32(bitmap + x * 4) + (fntline & 0x0f)));
                            st32(q, ld32(text_tblx2 + (ldu16(color + x * 2) + (data >> 4)) * 8));
                            st32(q + 4, ld32(text_tblx2 + (ldu16(color + x * 2) + (data >> 4)) * 8 + 4));
                            st32(q + 8, ld32(text_tblx2 + (ldu16(color + x * 2) + (data & 0xf)) * 8));
                            st32(q + 12, ld32(text_tblx2 + (ldu16(color + x * 2) + (data & 0xf)) * 8 + 4));
                            q += 16;
                        }
                    } else {
                        // width40
                        for (x = 0; x < Maketext_h.TEXTXMAX / 2; x++) {
                            st32(q, ld32(text_table + ldu16(color + x * 2) * 4));
                            st32(q + 4, ld32(text_table + ldu16(color + x * 2) * 4));
                            st32(q + 8, ld32(text_table + ldu16(color + x * 2) * 4));
                            st32(q + 12, ld32(text_table + ldu16(color + x * 2) * 4));
                            q += 16;
                        }
                    }
                    if ((line_effect & Maketext_h.TXTATR_UL) != 0 && nowline + 1 == lines) {
                        // アンダーライン位置
                        // width40
                        q -= 1024;
                        q += 4;
                        for (x = 0; x < Maketext_h.TEXTXMAX / 2 - 1; x++) {
                            if ((ldu8(curx + x) & 8) != 0) {
                                st32(q, ld32(text_table + ((ldu16(color + x * 2) & 0x70) + 0x0f) * 4));
                                st32(q + 4, ld32(text_table + ((ldu16(color + x * 2) & 0x70) + 0x0f) * 4));
                                st32(q + 8, ld32(text_table + ((ldu16(color + x * 2) & 0x70) + 0x0f) * 4));
                                st32(q + 12, ld32(text_table + ((ldu16(color + (x + 1) * 2) & 0x70) + 0x0f) * 4));
                            }
                            q += 16;
                        }
                        if ((ldu8(curx + 63) & Maketext_h.TXTATR_UL) != 0) {
                            st32(q, ld32(text_table + ((ldu16(color + 254) & 0x70) + 0x0f) * 4));
                            st32(q + 4, ld32(text_table + ((ldu16(color + 254) & 0x70) + 0x0f) * 4));
                            st32(q + 8, ld32(text_table + ((ldu16(color + 254) & 0x70) + 0x0f) * 4));
                        }
                        q += 12;
                    }
                    if ((line_effect & Maketext_h.TXTATR_VL) != 0 && (ldu8(Iocore.gdc + _GDC.mode1) & 1) == 0) {
                        // width40
                        q -= 1024;
                        for (x = 0; x < Maketext_h.TEXTXMAX / 2; x++) {
                            if ((ldu8(curx + x) & Maketext_h.TXTATR_VL) != 0) {
                                // text_table[] を 使ってないので注意
                                st8(q + 4, ldu8(q + 4) | (ldu16(color + x * 2) & 0x70) + 0x10);
                                st8(q + 12, ldu8(q + 12) | (ldu16(color + x * 2) & 0x70) + 0x10);
                            }
                            q += 16;
                        }
                    }
                } else {
                    q += 1024;
                }
                y++;
                if (--scroll == 0) {
                    scrp = scrp + 4 & 0x0c;
                    esi = (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + scrp) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + scrp + 1) << 8) & 0x0fff;
                    scroll = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + scrp + 2) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + scrp + 2 + 1) << 8;
                    scroll = (scroll & 0x3fff) >> 4;
                    reloadline = 1 == 1 ? 1 : 0;
                }
            } else {
                wait2 = wait2 - 1 & 0xff;
            }
            nowline++;
            if (TEXT_SDR != 0 && nowline >= lines) {
                nowline = topline;
                TEXT_SDR--;
                if (++linecnt == TEXT_SUR) {
                    wait2 = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl);
                    TEXT_SDR = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.sdr) + 1;
                }
            }
        }
        Libc.memset(Vram.tramupdate, 0, 4096);
        leave(fp + 912);
    }
}

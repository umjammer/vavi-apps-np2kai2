// ported from np2kai: font/font.c

package vavi.apps.np2kai2.font;

import vavi.apps.np2kai2.codecnv.Jisucs2;
import vavi.apps.np2kai2.codecnv.Ucs2utf8;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct._CGROM;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * font.c
 */
@SuppressWarnings("unused")
public final class Font {

    private Font() {}

    public static final int fonttmpname = alloc(9, 4);
    public static int hf_enable;
    public static int hf_codeul;
    public static int hf_count;
    public static int hf_file;
    public static int hf_type;
    public static int hf_prespc;
    public static final int hf_buffer = alloc(65536, 4);
    public static final int hf_u16buffer = alloc(131072, 4);
    public static int hf_bufloc;
    public static int hf_fucOutput = 0;

    public static final int fp_hook_fontrom_defoutput = fn((Fn.V_I) Font::hook_fontrom_defoutput);

    static final int s_0 = cstr("\n");
    static final int s_1 = cstr("hook_fontrom.txt");

    /** initial values of the static data */
    public static void init_() {
        stz(fonttmpname, "font.tmp");
        hf_bufloc = hf_buffer;
    }

    /**
     * Initializes CGROM
     */
    public static void font_initialize() {
        Libc.memset(Cpumem.mem + 0x110000, 0, 0x84000);
        font_setchargraph(1 == 0 ? 1 : 0);
    }

    /**
     * Builds charactor graphics
     * @param[in] epson If this parameter is FALSE, patched NEC charactor
     */
    public static void font_setchargraph(int epson) {
        int p = 0;
        int q = 0;
        int i = 0;
        int j = 0;
        int dbit = 0;
        p = Cpumem.mem + 0x110000 + 0x81000;
        q = Cpumem.mem + 0x110000 + 0x82000;
        for (i = 0; Integer.compareUnsigned(i, 256) < 0; i++) {
            q += 8;
            for (j = 0; Integer.compareUnsigned(j, 4) < 0; j++) {
                dbit = 0;
                if ((i & 0x01 << j) != 0) {
                    dbit |= 0xf0f0f0f0;
                }
                if ((i & 0x10 << j) != 0) {
                    dbit |= 0x0f0f0f0f;
                }
                st32(p, dbit);
                p += 4;
                st16(q, dbit & 0xffff);
                q += 2;
            }
        }
        if (epson == 0) {
            st16(Cpumem.mem + 0x110000 + 0x81000 + 3872, 0);
            st8(Cpumem.mem + 0x110000 + 534416, 0);
        }
    }

    /**
     * Retrieves the font type of the specified file.
     * @param[in] fname The name of the font file
     * @return font type
     */
    public static int fonttypecheck(int fname) {
        int p = 0;
        p = Dosio.file_getext(fname);
        if (Milstr.milutf8_cmp(p, Strres.str_bmp) == 0) {
            return Fontdata_h.FONTTYPE_PC98;
        }
        if (Milstr.milutf8_cmp(p, Strres.str_bmp_b) == 0) {
            return Fontdata_h.FONTTYPE_PC98;
        }
        p = Dosio.file_getname(fname);
        if (Milstr.milutf8_cmp(p, Fontdata.v98fontname) == 0) {
            return Fontdata_h.FONTTYPE_V98;
        }
        if (Milstr.milutf8_cmp(p, Fontdata.v98fontname_s) == 0) {
            return Fontdata_h.FONTTYPE_V98;
        }
        if (Milstr.milutf8_cmp(p, Fontdata.pc88ankname) == 0 || Milstr.milutf8_cmp(p, Fontdata.pc88knj1name) == 0 || Milstr.milutf8_cmp(p, Fontdata.pc88knj2name) == 0) {
            return Fontdata_h.FONTTYPE_PC88;
        }
        if (Milstr.milutf8_cmp(p, Fontdata.fm7ankname) == 0 || Milstr.milutf8_cmp(p, Fontdata.fm7knjname) == 0) {
            return Fontdata_h.FONTTYPE_FM7;
        }
        if (Milstr.milutf8_cmp(p, Fontdata.x1ank1name) == 0 || Milstr.milutf8_cmp(p, Fontdata.x1ank2name) == 0 || Milstr.milutf8_cmp(p, Fontdata.x1knjname) == 0) {
            return Fontdata_h.FONTTYPE_X1;
        }
        if (Milstr.milutf8_cmp(p, Fontdata.x68kfontname) == 0) {
            return Fontdata_h.FONTTYPE_X68;
        }
        if (Milstr.milutf8_cmp(p, Fontdata.x68kfontname_s) == 0) {
            return Fontdata_h.FONTTYPE_X68;
        }
        return Fontdata_h.FONTTYPE_NONE;
    }

    /**
     * Loads font files
     * @param[in] filename The name of the font file
     * @param[in] force If this parameter is TRUE, load file always
     *                  If this parameter is FALSE, load when font is not ready
     * @return font type
     */
    public static int font_load(int filename, int force, int defaultfontface) {
        final int fp = enter(4096);
        int i = 0;
        int p = 0;
        int q = 0;
        int j = 0;
        final int fname = fp + 0;
        int type = 0;
        int loading = 0;
        if (filename != 0) {
            Milstr.milutf8_ncpy(fname, filename, 4096 / 1);
        } else {
            st8(fname, 0);
        }
        type = fonttypecheck(fname);
        if (type == 0 && force == 0) {
            leave(fp + 4096);
            return 0;
        }
        // 外字: font[??560-??57f], font[??d60-??d7f] は削らないように…
        for (i = 0; Integer.compareUnsigned(i, 0x80) < 0; i++) {
            q = Cpumem.mem + 0x110000 + (i << 12);
            Libc.memset(q, 0, 0x0560 - 0x000);
            Libc.memset(q + 0x580, 0, 0x0d60 - 0x580);
            Libc.memset(q + 0xd80, 0, 0x1000 - 0xd80);
        }
        Fontdata.fontdata_ank8store(Fontdata_res.fontdata_8, 0, 256);
        p = Fontdata_res.fontdata_8;
        q = Cpumem.mem + 0x110000 + 0x80000;
        for (i = 0; Integer.compareUnsigned(i, 256) < 0; i++) {
            for (j = 0; Integer.compareUnsigned(j, 8) < 0; j++) {
                st8(q, ldu8(p));
                st8(q + 1, ldu8(p));
                p += 1;
                q += 2;
            }
        }
        loading = 0xff;
        switch (type) {
        case Fontdata_h.FONTTYPE_PC98:
            loading = Fontpc98.fontpc98_read(fname, loading);
            break;
        case Fontdata_h.FONTTYPE_V98:
            loading = Fontv98.fontv98_read(fname, loading);
            break;
        case Fontdata_h.FONTTYPE_PC88:
            loading = Fontpc88.fontpc88_read(fname, loading);
            break;
        case Fontdata_h.FONTTYPE_FM7:
            loading = Fontfm7.fontfm7_read(fname, loading);
            break;
        case Fontdata_h.FONTTYPE_X1:
            loading = Fontx1.fontx1_read(fname, loading);
            break;
        case Fontdata_h.FONTTYPE_X68:
            loading = Fontx68k.fontx68k_read(fname, loading);
            break;
        }
        loading = Fontpc98.fontpc98_read(Dosio.file_getcd(Fontdata.pc98fontname), loading);
        loading = Fontpc98.fontpc98_read(Dosio.file_getcd(Fontdata.pc98fontname_s), loading);
        loading = Fontv98.fontv98_read(Dosio.file_getcd(Fontdata.v98fontname), loading);
        loading = Fontv98.fontv98_read(Dosio.file_getcd(Fontdata.v98fontname_s), loading);
        loading = Fontpc88.fontpc88_read(Dosio.file_getcd(Fontdata.pc88ankname), loading);
        if ((loading & Fontdata_h.FONTLOAD_16) != 0) {
            Milstr.milutf8_ncpy(fname, Dosio.file_getcd(fonttmpname), 4096 / 1);
            if (Dosio.file_attr(fname) == -1) {
                Fontmake.makepc98bmp(fname, defaultfontface);
            }
            loading = Fontpc98.fontpc98_read(fname, loading);
        }
        leave(fp + 4096);
        return type;
    }

    public static void hook_fontrom_defoutput(int strString) {
        if (hf_file != 0) {
            Dosio.file_write(hf_file, strString, Libc.strlen(strString));
            Dosio.file_write(hf_file, s_0, 1);
        }
    }

    public static void hook_fontrom_setoutput(int fncOutput) {
        hf_fucOutput = fncOutput;
    }

    public static void hook_fontrom_defenable() {
        if (hf_file == 0) {
            hook_fontrom_setoutput(fp_hook_fontrom_defoutput);
            hf_file = Dosio.file_create_c(s_1);
            if (hf_file == 0) {
                hf_enable = 0;
            }
        }
    }

    public static void hook_fontrom_defdisable() {
        if (hf_file != 0) {
            hook_fontrom_flush();
            Dosio.file_close(hf_file);
            hf_file = 0;
        }
    }

    public static void hook_fontrom_flush() {
        final int fp = enter(16);
        final int ntype_p = fp + 0;
        if (hf_enable != 1) {
            leave(fp + 16);
            return;
        }
        if (hf_bufloc != hf_buffer) {
            st8(hf_bufloc, 0);
            hf_bufloc++;
            Jisucs2.codecnv_jistoucs2(ntype_p, hf_u16buffer, 0x10000, hf_buffer, 0xffffffff, hf_type);
            Ucs2utf8.codecnv_ucs2toutf8(hf_buffer, 0x10000, hf_u16buffer, 0xffffffff);
            if (hf_fucOutput != 0) {
                Fn.V_I(hf_fucOutput).call(hf_buffer);
            }
            hf_bufloc = hf_buffer;
        }
        leave(fp + 16);
    }

    public static void hook_fontrom(int u32Address) {
        int c = 0;
        int spc = 0;
        int output = 0;
        int jis = 0;
        int address_org = 0;
        if (hf_enable != 1) {
            return;
        }
        u32Address >>>= 4;
        if (Integer.compareUnsigned(u32Address, 0x8000) >= 0) {
            c = u32Address & 0xFF;
            // if(c <= 0x1B || (c >= 0xF8 && c <= 0xFB) || c >= 0xFD) {
            if (Integer.compareUnsigned(c, 0x1F) <= 0 || Integer.compareUnsigned(c, 0x7F) >= 0) {
                hf_prespc = 1;
                output = 1;
            } else if (c == 0x20 && hf_prespc != 0) {
                output = 1;
            } else {
                if (c == 0x20) {
                    hf_prespc = 1;
                } else {
                    hf_prespc = 0;
                }
                if (Integer.compareUnsigned(c, 0x20) >= 0 && Integer.compareUnsigned(c, 0x7E) <= 0) {
                    if (hf_type != 0) {
                        st8(hf_bufloc, 0x1B);
                        hf_bufloc++;
                        st8(hf_bufloc, 0x28);
                        hf_bufloc++;
                        st8(hf_bufloc, 0x42);
                        hf_bufloc++;
                        hf_type = 0;
                    }
                }
                st8(hf_bufloc, (byte) c);
                hf_bufloc++;
                if (hf_bufloc - hf_buffer >= 0x10000 - 0x1000) {
                    output = 1;
                }
            }
        } else {
            if (u32Address == 0x7FFF) {
                hf_prespc = 0;
                c = ld32(Iocore.cgrom + _CGROM.code) >>> 8 & 0x7F;
                if (Integer.compareUnsigned(c, 0x21) >= 0 && Integer.compareUnsigned(c, 0x5F) <= 0) {
                    if (hf_type != 1) {
                        st8(hf_bufloc, 0x1B);
                        hf_bufloc++;
                        st8(hf_bufloc, 0x28);
                        hf_bufloc++;
                        st8(hf_bufloc, 0x49);
                        hf_bufloc++;
                        hf_type = 1;
                    }
                    st8(hf_bufloc, (byte) c);
                    hf_bufloc++;
                    if (hf_bufloc - hf_buffer >= 0x10000 - 0x1000) {
                        output = 1;
                    }
                } else {
                    return;
                }
            } else {
                if ((u32Address & 0x80) != 0) {
                    return;
                }
                u32Address &= 0x7F7F;
                jis = (u32Address & 0x7F) + 0x20 << 8 | u32Address >>> 8 & 0x7F;
                if (jis >= 0x2121 && jis <= 0x7C7E && (jis & 0x7F) >= 0x21 && (jis & 0x7F) <= 0x7E) {
                    if (hf_prespc != 0 && jis == 0x2121) {
                        output = 1;
                    } else {
                        if (jis == 0x2121) {
                            hf_prespc = 1;
                        } else {
                            hf_prespc = 0;
                        }
                        if (hf_type != 2) {
                            st8(hf_bufloc, 0x1B);
                            hf_bufloc++;
                            st8(hf_bufloc, 0x24);
                            hf_bufloc++;
                            st8(hf_bufloc, 0x42);
                            hf_bufloc++;
                            hf_type = 2;
                        }
                        st8(hf_bufloc, jis >> 8 & 0x7F);
                        hf_bufloc++;
                        st8(hf_bufloc, jis & 0x7F);
                        hf_bufloc++;
                        if (hf_bufloc - hf_buffer >= 0x10000 - 0x1000) {
                            output = 1;
                        }
                    }
                } else {
                    hf_prespc = 1;
                    output = 1;
                }
            }
        }
        if (output != 0) {
            hook_fontrom_flush();
        }
    }
}

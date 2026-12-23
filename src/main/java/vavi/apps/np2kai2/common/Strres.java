// ported from np2kai: common/strres.c

package vavi.apps.np2kai2.common;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * strres.c
 */
@SuppressWarnings("unused")
public final class Strres {

    private Strres() {}

    public static final int str_utf8 = alloc(3, 4);
    public static final int str_ucs2 = alloc(2, 4);
    public static final int str_null = alloc(1, 4);
    public static final int str_space = alloc(2, 4);
    public static final int str_dot = alloc(2, 4);
    public static final int str_cr = alloc(2, 4);
    public static final int str_crlf = alloc(3, 4);
    public static final int str_ini = alloc(4, 4);
    public static final int str_cfg = alloc(4, 4);
    public static final int str_sav = alloc(4, 4);
    public static final int str_bmp = alloc(4, 4);
    public static final int str_bmp_b = alloc(4, 4);
    public static final int str_d88 = alloc(4, 4);
    public static final int str_d98 = alloc(4, 4);
    public static final int str_88d = alloc(4, 4);
    public static final int str_98d = alloc(4, 4);
    public static final int str_thd = alloc(4, 4);
    public static final int str_hdi = alloc(4, 4);
    public static final int str_fdi = alloc(4, 4);
    public static final int str_hdd = alloc(4, 4);
    public static final int str_nhd = alloc(4, 4);
    public static final int str_vhd = alloc(4, 4);
    public static final int str_slh = alloc(4, 4);
    public static final int str_hdn = alloc(4, 4);
    public static final int str_hds = alloc(4, 4);
    public static final int str_hdm = alloc(4, 4);
    public static final int str_hd4 = alloc(4, 4);
    public static final int str_d = alloc(3, 4);
    public static final int str_u = alloc(3, 4);
    public static final int str_lld = alloc(5, 4);
    public static final int str_llu = alloc(5, 4);
    public static final int str_x = alloc(3, 4);
    public static final int str_2d = alloc(5, 4);
    public static final int str_2x = alloc(5, 4);
    public static final int str_4x = alloc(5, 4);
    public static final int str_4X = alloc(5, 4);
    public static final int str_false = alloc(6, 4);
    public static final int str_true = alloc(5, 4);
    public static final int str_posx = alloc(5, 4);
    public static final int str_posy = alloc(5, 4);
    public static final int str_width = alloc(6, 4);
    public static final int str_height = alloc(7, 4);
    public static final int str_np2 = alloc(20, 4);
    public static final int str_resume = alloc(7, 4);
    public static final int str_VM = alloc(3, 4);
    public static final int str_VX = alloc(3, 4);
    public static final int str_EPSON = alloc(6, 4);
    public static final int str_biosrom = alloc(9, 4);
    public static final int str_sasirom = alloc(9, 4);
    public static final int str_scsirom = alloc(9, 4);

    /** initial values of the static data */
    public static void init_() {
        init8(str_utf8, 0xef, 0xbb, 0xbf);
        init16(str_ucs2, 0xfeff);
        stz(str_space, " ");
        stz(str_dot, ".");
        stz(str_cr, "\r");
        stz(str_crlf, "\r\n");
        stz(str_ini, "ini");
        stz(str_cfg, "cfg");
        stz(str_sav, "sav");
        stz(str_bmp, "bmp");
        stz(str_bmp_b, "BMP");
        stz(str_d88, "d88");
        stz(str_d98, "d98");
        stz(str_88d, "88d");
        stz(str_98d, "98d");
        stz(str_thd, "thd");
        stz(str_hdi, "hdi");
        stz(str_fdi, "fdi");
        stz(str_hdd, "hdd");
        stz(str_nhd, "nhd");
        stz(str_vhd, "vhd");
        stz(str_slh, "slh");
        stz(str_hdn, "hdn");
        stz(str_hds, "hds");
        stz(str_hdm, "hdm");
        stz(str_hd4, "hd4");
        stz(str_d, "%d");
        stz(str_u, "%u");
        stz(str_lld, "%lld");
        stz(str_llu, "%llu");
        stz(str_x, "%x");
        stz(str_2d, "%.2d");
        stz(str_2x, "%.2x");
        stz(str_4x, "%.4x");
        stz(str_4X, "%.4X");
        stz(str_false, "false");
        stz(str_true, "true");
        stz(str_posx, "posx");
        stz(str_posy, "posy");
        stz(str_width, "width");
        stz(str_height, "height");
        stz(str_np2, "Neko Project II kai");
        stz(str_resume, "Resume");
        stz(str_VM, "VM");
        stz(str_VX, "VX");
        stz(str_EPSON, "EPSON");
        stz(str_biosrom, "bios.rom");
        stz(str_sasirom, "sasi.rom");
        stz(str_scsirom, "scsi.rom");
    }
}

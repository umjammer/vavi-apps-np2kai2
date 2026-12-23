// ported from np2kai: embed/menubase/menures.c

package vavi.apps.np2kai2.embed.menubase;

import vavi.apps.np2kai2.struct.MENURES2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * menures.c
 */
@SuppressWarnings("unused")
public final class Menures {

    private Menures() {}

    public static final int mstr_fontcheck = alloc(2, 4);
    public static final int mstr_ok = alloc(3, 4);
    public static final int mstr_cancel = alloc(7, 4);
    public static final int mstr_abort = alloc(6, 4);
    public static final int mstr_retry = alloc(6, 4);
    public static final int mstr_ignore = alloc(7, 4);
    public static final int mstr_yes = alloc(4, 4);
    public static final int mstr_no = alloc(3, 4);
    /**
     * ---- minimize, close
     */
    public static final int minimize1 = alloc(4, 4);
    public static final int menures_minimize = alloc(MENURES2.SIZEOF, 4);
    public static final int close1 = alloc(14, 4);
    public static final int menures_close = alloc(MENURES2.SIZEOF, 4);
    /**
     * ---- sys
     */
    public static final int scheck = alloc(7, 4);
    public static final int snext = alloc(9, 4);
    public static final int menures_sys = alloc(2 * MENURES2.SIZEOF, 4);
    /**
     * ---- radio
     */
    public static final int radio = alloc(43, 4);
    public static final int radiog = alloc(43, 4);
    public static final int radiohit = alloc(7, 4);
    public static final int menures_radio = alloc(3 * MENURES2.SIZEOF, 4);
    /**
     * ---- check
     */
    public static final int checkhit = alloc(11, 4);
    public static final int menures_check = alloc(MENURES2.SIZEOF, 4);
    /**
     * ---- btn
     */
    public static final int btnup = alloc(7, 4);
    public static final int btndn = alloc(7, 4);
    public static final int menures_scrbtn = alloc(2 * MENURES2.SIZEOF, 4);
    /**
     * ---- slider
     */
    public static final int menures_slddat = alloc(1095, 4);
    public static final int menures_sldpos = alloc(72, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(mstr_fontcheck, " ");
        stz(mstr_ok, "OK");
        stz(mstr_cancel, "Cancel");
        stz(mstr_abort, "Abort");
        stz(mstr_retry, "Retry");
        stz(mstr_ignore, "Ignore");
        stz(mstr_yes, "Yes");
        stz(mstr_no, "No");
        init8(minimize1, 0x6d, 0x66, 0x96, 0x00);
        st32(menures_minimize + MENURES2.width, 12);
        st32(menures_minimize + MENURES2.height, 10);
        st32(menures_minimize + MENURES2.pat, minimize1);
        init8(close1, 0xe8, 0x42, 0x52, 0x22, 0x72, 0x84, 0x29, 0x98, 0x74, 0x22, 0x52, 0x42, 0x92, 0x0a);
        st32(menures_close + MENURES2.width, 12);
        st32(menures_close + MENURES2.height, 10);
        st32(menures_close + MENURES2.pat, close1);
        init8(scheck, 0xda, 0x41, 0x11, 0x42, 0x63, 0xb1, 0x0c);
        init8(snext, 0xc9, 0x71, 0x62, 0x53, 0x44, 0x53, 0x62, 0xb1, 0x03);
        st32(menures_sys + MENURES2.width, 8);
        st32(menures_sys + MENURES2.height, 16);
        st32(menures_sys + MENURES2.pat, scheck);
        st32(menures_sys + 1 * MENURES2.SIZEOF + MENURES2.width, 8);
        st32(menures_sys + 1 * MENURES2.SIZEOF + MENURES2.height, 16);
        st32(menures_sys + 1 * MENURES2.SIZEOF + MENURES2.pat, snext);
        init8(radio,
                0x08, 0x48, 0x0a, 0x44, 0x58, 0x44, 0x07, 0x54, 0x85, 0x51, 0x25, 0x00, 0x54, 0x1a, 0x23, 0x40,
                0xc5, 0x31, 0x42, 0xc5, 0x31, 0x42, 0xc5, 0x31, 0x42, 0xc5, 0x31, 0x02, 0x54, 0x1a, 0x23, 0x00,
                0x34, 0x83, 0x31, 0x23, 0x07, 0x22, 0x38, 0x22, 0x0a, 0x28, 0x08);
        init8(radiog,
                0x08, 0x48, 0x0a, 0x44, 0x58, 0x44, 0x07, 0x54, 0x85, 0x56, 0x25, 0x00, 0x54, 0x6a, 0x23, 0x40,
                0xc5, 0x36, 0x42, 0xc5, 0x36, 0x42, 0xc5, 0x36, 0x42, 0xc5, 0x36, 0x02, 0x54, 0x6a, 0x23, 0x00,
                0x34, 0x83, 0x36, 0x23, 0x07, 0x22, 0x38, 0x22, 0x0a, 0x28, 0x08);
        init8(radiohit, 0x5b, 0x82, 0x49, 0x88, 0x84, 0x29, 0x5b);
        st32(menures_radio + MENURES2.width, 12);
        st32(menures_radio + MENURES2.height, 12);
        st32(menures_radio + MENURES2.pat, radio);
        st32(menures_radio + 1 * MENURES2.SIZEOF + MENURES2.width, 12);
        st32(menures_radio + 1 * MENURES2.SIZEOF + MENURES2.height, 12);
        st32(menures_radio + 1 * MENURES2.SIZEOF + MENURES2.pat, radiog);
        st32(menures_radio + 2 * MENURES2.SIZEOF + MENURES2.width, 12);
        st32(menures_radio + 2 * MENURES2.SIZEOF + MENURES2.height, 12);
        st32(menures_radio + 2 * MENURES2.SIZEOF + MENURES2.pat, radiohit);
        init8(checkhit, 0x09, 0x71, 0x22, 0x31, 0x23, 0x12, 0x33, 0x55, 0x73, 0x81, 0x0e);
        st32(menures_check + MENURES2.width, 9);
        st32(menures_check + MENURES2.height, 9);
        st32(menures_check + MENURES2.pat, checkhit);
        init8(btnup, 0x5b, 0x81, 0x3a, 0x88, 0x65, 0xb7, 0x03);
        init8(btndn, 0x2b, 0x67, 0x85, 0x38, 0xa8, 0xb1, 0x06);
        st32(menures_scrbtn + MENURES2.width, 12);
        st32(menures_scrbtn + MENURES2.height, 12);
        st32(menures_scrbtn + MENURES2.pat, btnup);
        st32(menures_scrbtn + 1 * MENURES2.SIZEOF + MENURES2.width, 12);
        st32(menures_scrbtn + 1 * MENURES2.SIZEOF + MENURES2.height, 12);
        st32(menures_scrbtn + 1 * MENURES2.SIZEOF + MENURES2.pat, btndn);
        load(menures_slddat, "Menures.menures_slddat.bin", 1095);
        init16(menures_sldpos, 0, 21, 42, 61, 80, 100, 120, 132, 144, 153, 163, 176);
        init16(menures_sldpos + 24, 189, 221, 257, 286, 320, 351, 386, 404, 424, 440, 457, 478);
        init16(menures_sldpos + 48, 499, 553, 615, 665, 723, 776, 837, 879, 926, 961, 1000, 1047);
    }
}

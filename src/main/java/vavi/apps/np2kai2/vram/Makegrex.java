// ported from np2kai: vram/makegrex.c

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.io.Gdc_cmd_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.DSYNC;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCDATA;
import vavi.apps.np2kai2.struct._MKGREX;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * makegrex.c
 */
@SuppressWarnings("unused")
public final class Makegrex {

    private Makegrex() {}

    public static final int fp_grphput_all = fn((Fn.I_II) Makegrex::grphput_all);
    public static final int fp_grphput_all0 = fn((Fn.I_II) Makegrex::grphput_all0);
    public static final int fp_grphput_all1 = fn((Fn.I_II) Makegrex::grphput_all1);
    public static final int fp_grphput_indirty = fn((Fn.I_II) Makegrex::grphput_indirty);
    public static final int fp_grphput_indirty0 = fn((Fn.I_II) Makegrex::grphput_indirty0);
    public static final int fp_grphput_indirty1 = fn((Fn.I_II) Makegrex::grphput_indirty1);
    public static final int fp_makegrphex = fn((Fn.V_II) Makegrex::makegrphex);

    public static int grphput_indirty0(int mkgrex, int gpos) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int vad = 0;
        int remain = 0;
        int vc = 0;
        int p = 0;
        int pterm = 0;
        copy(mg, mkgrex, _MKGREX.SIZEOF);
        vad = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 1) << 8;
        vad = vad << 1 & 0x7fff;
        remain = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2 + 1) << 8;
        remain = (remain & 0x3fff) >> 4;
        while (true) {
            vc = vad;
            p = ld32(mg + _MKGREX.vm);
            pterm = p + 1024;
            do {
                if ((ldu8(Vram.vramupdate + vc) & 1) != 0) {
                    st8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney), ldu8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney)) | 1);
                    st32(p, ld32(Vram.vramex + vc * 8));
                    st32(p + 4, ld32(Vram.vramex + vc * 8 + 4));
                }
                vc = vc + 1 & 0x7fff;
                p += 8;
            } while (p < pterm);
            st32(mg + _MKGREX.liney, ld32(mg + _MKGREX.liney) + 1);
            if (Integer.compareUnsigned(ld32(mg + _MKGREX.liney), ld32(Dispsync.dsync + DSYNC.grphymax)) >= 0) {
                return leave(fp + 16, 1 == 1 ? 1 : 0);
            }
            st32(mg + _MKGREX.vm, ld32(mg + _MKGREX.vm) + 1024);
            remain--;
            if (remain == 0) {
                break;
            }
            vad = vad + ld32(mg + _MKGREX.pitch) & 0x7fff;
        }
        st32(mkgrex + _MKGREX.vm, ld32(mg + _MKGREX.vm));
        st32(mkgrex + _MKGREX.liney, ld32(mg + _MKGREX.liney));
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    public static int grphput_all0(int mkgrex, int gpos) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int vad = 0;
        int remain = 0;
        int vc = 0;
        int p = 0;
        int pterm = 0;
        copy(mg, mkgrex, _MKGREX.SIZEOF);
        vad = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 1) << 8;
        vad = vad << 1 & 0x7fff;
        remain = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2 + 1) << 8;
        remain = (remain & 0x3fff) >> 4;
        while (true) {
            vc = vad;
            p = ld32(mg + _MKGREX.vm);
            pterm = p + 1024;
            do {
                st32(p, ld32(Vram.vramex + vc * 8));
                st32(p + 4, ld32(Vram.vramex + vc * 8 + 4));
                vc = vc + 1 & 0x7fff;
                p += 8;
            } while (p < pterm);
            st8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney), ldu8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney)) | 1);
            st32(mg + _MKGREX.liney, ld32(mg + _MKGREX.liney) + 1);
            if (Integer.compareUnsigned(ld32(mg + _MKGREX.liney), ld32(Dispsync.dsync + DSYNC.grphymax)) >= 0) {
                return leave(fp + 16, 1 == 1 ? 1 : 0);
            }
            st32(mg + _MKGREX.vm, ld32(mg + _MKGREX.vm) + 1024);
            remain--;
            if (remain == 0) {
                break;
            }
            vad = vad + ld32(mg + _MKGREX.pitch) & 0x7fff;
        }
        st32(mkgrex + _MKGREX.vm, ld32(mg + _MKGREX.vm));
        st32(mkgrex + _MKGREX.liney, ld32(mg + _MKGREX.liney));
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    public static int grphput_indirty1(int mkgrex, int gpos) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int vad = 0;
        int remain = 0;
        int vc = 0;
        int p = 0;
        int pterm = 0;
        copy(mg, mkgrex, _MKGREX.SIZEOF);
        vad = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 1) << 8;
        vad = vad << 1 & 0x7fff;
        remain = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2 + 1) << 8;
        remain = (remain & 0x3fff) >> 4;
        while (true) {
            vc = vad;
            p = ld32(mg + _MKGREX.vm);
            pterm = p + 1024;
            do {
                if ((ldu8(Vram.vramupdate + vc) & 2) != 0) {
                    st8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney), ldu8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney)) | 2);
                    st32(p, ld32(Vram.vramex + 0x40000 + vc * 8));
                    st32(p + 4, ld32(Vram.vramex + 0x40000 + vc * 8 + 4));
                }
                vc = vc + 1 & 0x7fff;
                p += 8;
            } while (p < pterm);
            st32(mg + _MKGREX.liney, ld32(mg + _MKGREX.liney) + 1);
            if (Integer.compareUnsigned(ld32(mg + _MKGREX.liney), ld32(Dispsync.dsync + DSYNC.grphymax)) >= 0) {
                return leave(fp + 16, 1 == 1 ? 1 : 0);
            }
            st32(mg + _MKGREX.vm, ld32(mg + _MKGREX.vm) + 1024);
            remain--;
            if (remain == 0) {
                break;
            }
            vad = vad + ld32(mg + _MKGREX.pitch) & 0x7fff;
        }
        st32(mkgrex + _MKGREX.vm, ld32(mg + _MKGREX.vm));
        st32(mkgrex + _MKGREX.liney, ld32(mg + _MKGREX.liney));
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    public static int grphput_all1(int mkgrex, int gpos) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int vad = 0;
        int remain = 0;
        int vc = 0;
        int p = 0;
        int pterm = 0;
        copy(mg, mkgrex, _MKGREX.SIZEOF);
        vad = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 1) << 8;
        vad = vad << 1 & 0x7fff;
        remain = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2 + 1) << 8;
        remain = (remain & 0x3fff) >> 4;
        while (true) {
            vc = vad;
            p = ld32(mg + _MKGREX.vm);
            pterm = p + 1024;
            do {
                st32(p, ld32(Vram.vramex + 0x40000 + vc * 8));
                st32(p + 4, ld32(Vram.vramex + 0x40000 + vc * 8 + 4));
                vc = vc + 1 & 0x7fff;
                p += 8;
            } while (p < pterm);
            st8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney), ldu8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney)) | 2);
            st32(mg + _MKGREX.liney, ld32(mg + _MKGREX.liney) + 1);
            if (Integer.compareUnsigned(ld32(mg + _MKGREX.liney), ld32(Dispsync.dsync + DSYNC.grphymax)) >= 0) {
                return leave(fp + 16, 1 == 1 ? 1 : 0);
            }
            st32(mg + _MKGREX.vm, ld32(mg + _MKGREX.vm) + 1024);
            remain--;
            if (remain == 0) {
                break;
            }
            vad = vad + ld32(mg + _MKGREX.pitch) & 0x7fff;
        }
        st32(mkgrex + _MKGREX.vm, ld32(mg + _MKGREX.vm));
        st32(mkgrex + _MKGREX.liney, ld32(mg + _MKGREX.liney));
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    /**
     * ---- all
     */
    public static int grphput_indirty(int mkgrex, int gpos) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int vad = 0;
        int remain = 0;
        int vc = 0;
        int p = 0;
        int pterm = 0;
        copy(mg, mkgrex, _MKGREX.SIZEOF);
        vad = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 1) << 8;
        vad = vad << 1 & 0xffff;
        remain = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2 + 1) << 8;
        remain = (remain & 0x7fff) >> 4;
        while (true) {
            vc = vad;
            p = ld32(mg + _MKGREX.vm);
            pterm = p + 1024;
            do {
                if ((ldu8(Vram.vramupdate + (vc & 0x7fff)) & 3) != 0) {
                    st8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney), ldu8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney)) | 3);
                    st32(p, ld32(Vram.vramex + vc * 8));
                    st32(p + 4, ld32(Vram.vramex + vc * 8 + 4));
                }
                vc = vc + 1 & 0xffff;
                p += 8;
            } while (p < pterm);
            st32(mg + _MKGREX.liney, ld32(mg + _MKGREX.liney) + 1);
            if (Integer.compareUnsigned(ld32(mg + _MKGREX.liney), ld32(Dispsync.dsync + DSYNC.grphymax)) >= 0) {
                return leave(fp + 16, 1 == 1 ? 1 : 0);
            }
            st32(mg + _MKGREX.vm, ld32(mg + _MKGREX.vm) + 1024);
            remain--;
            if (remain == 0) {
                break;
            }
            vad = vad + ld32(mg + _MKGREX.pitch) & 0xffff;
        }
        st32(mkgrex + _MKGREX.vm, ld32(mg + _MKGREX.vm));
        st32(mkgrex + _MKGREX.liney, ld32(mg + _MKGREX.liney));
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    public static int grphput_all(int mkgrex, int gpos) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int vad = 0;
        int remain = 0;
        int vc = 0;
        int p = 0;
        int pterm = 0;
        copy(mg, mkgrex, _MKGREX.SIZEOF);
        vad = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 1) << 8;
        vad = vad << 1 & 0xffff;
        remain = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2 + 1) << 8;
        remain = (remain & 0x7fff) >> 4;
        while (true) {
            vc = vad;
            p = ld32(mg + _MKGREX.vm);
            pterm = p + 1024;
            do {
                st32(p, ld32(Vram.vramex + vc * 8));
                st32(p + 4, ld32(Vram.vramex + vc * 8 + 4));
                vc = vc + 1 & 0xffff;
                p += 8;
            } while (p < pterm);
            st8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney), ldu8(Scrndraw.renewal_line + ld32(mg + _MKGREX.liney)) | 3);
            st32(mg + _MKGREX.liney, ld32(mg + _MKGREX.liney) + 1);
            if (Integer.compareUnsigned(ld32(mg + _MKGREX.liney), ld32(Dispsync.dsync + DSYNC.grphymax)) >= 0) {
                return leave(fp + 16, 1 == 1 ? 1 : 0);
            }
            st32(mg + _MKGREX.vm, ld32(mg + _MKGREX.vm) + 1024);
            remain--;
            if (remain == 0) {
                break;
            }
            vad = vad + ld32(mg + _MKGREX.pitch) & 0xffff;
        }
        st32(mkgrex + _MKGREX.vm, ld32(mg + _MKGREX.vm));
        st32(mkgrex + _MKGREX.liney, ld32(mg + _MKGREX.liney));
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    public static void makegrphex(int page, int alldraw) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int i = 0;
        int grphput = 0;
        int mask = 0;
        st32(mg + _MKGREX.pitch, ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH));
        if ((ldu8(Iocore.gdc + _GDC.clock) & 0x80) == 0) {
            st32(mg + _MKGREX.pitch, ld32(mg + _MKGREX.pitch) << 1);
        }
        st32(mg + _MKGREX.pitch, ld32(mg + _MKGREX.pitch) & 0xfe);
        st32(mg + _MKGREX.liney, ld32(Dispsync.dsync + DSYNC.grph_vbp));
        if ((ld32(Iocore.gdc + _GDC.analog) & 4) != 0) {
            st32(mg + _MKGREX.vm, Scrndraw.np2_vram + ld32(Dispsync.dsync + DSYNC.grphvad));
            grphput = alldraw != 0 ? fp_grphput_all : fp_grphput_indirty;
            mask = ~0x03030303;
        } else if (page == 0) {
            st32(mg + _MKGREX.vm, Scrndraw.np2_vram + ld32(Dispsync.dsync + DSYNC.grphvad));
            grphput = alldraw != 0 ? fp_grphput_all0 : fp_grphput_indirty0;
            mask = ~0x01010101;
        } else {
            st32(mg + _MKGREX.vm, Scrndraw.np2_vram + 819200 + ld32(Dispsync.dsync + DSYNC.grphvad));
            grphput = alldraw != 0 ? fp_grphput_all1 : fp_grphput_indirty1;
            mask = ~0x02020202;
        }
        while (true) {
            if (Fn.I_II(grphput).call(mg, 0) != 0) {
                break;
            }
            if (Fn.I_II(grphput).call(mg, 4) != 0) {
                break;
            }
        }
        for (i = 0; i < 0x8000; i += 4) {
            st32(Vram.vramupdate + i, ld32(Vram.vramupdate + i) & mask);
        }
        leave(fp + 16);
    }
}

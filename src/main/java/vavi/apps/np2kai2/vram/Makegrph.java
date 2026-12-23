// ported from np2kai: vram/makegrph.c

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.io.Gdc_cmd_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.struct.DSYNC;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCDATA;
import vavi.apps.np2kai2.struct._MKGRPH;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * makegrph.c
 */
@SuppressWarnings("unused")
public final class Makegrph {

    private Makegrph() {}

    public static final int grph_table = alloc(8192, 4);

    public static final int fp_makegrph = fn((Fn.V_II) Makegrph::makegrph);

    public static void makegrph_initialize() {
        int i = 0;
        int j = 0;
        int bit = 0;
        int tmp = 0;
        tmp = 0;
        for (i = 0; i < 256; i++) {
            for (bit = 1; bit < 0x10; bit = bit << 1 & 0xff) {
                tmp <<= 8;
                if ((i & bit) != 0) {
                    tmp++;
                }
            }
            for (j = 0; j < 4; j++, tmp <<= 1) {
                st32(grph_table + (j * 512 + i * 2 + 1) * 4, tmp);
            }
            for (; bit != 0; bit = bit << 1 & 0xff) {
                tmp <<= 8;
                if ((i & bit) != 0) {
                    tmp++;
                }
            }
            for (j = 0; j < 4; j++, tmp <<= 1) {
                st32(grph_table + (j * 512 + i * 2 + 0) * 4, tmp);
            }
        }
    }

    public static int grphput_indirty0(int mkgrph, int gpos) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int vad = 0;
        int remain = 0;
        int pitch = 0;
        int mul = 0;
        int vc = 0;
        int p = 0;
        int pterm = 0;
        copy(mg, mkgrph, _MKGRPH.SIZEOF);
        vad = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 1) << 8;
        vad = vad << 1 & 0x7fff;
        remain = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2 + 1) << 8;
        pitch = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH);
        if ((remain & 1 << 14) == 0) {
            pitch <<= 1;
        }
        pitch &= 0xfe;
        remain = (remain & 0x3fff) >> 4;
        mul = ld32(mg + _MKGRPH.lr);
        while (true) {
            if ((ld32(mg + _MKGRPH.liney) & 1) == 0 || (ldu8(Iocore.gdc + _GDC.mode1) & 0x10) == 0) {
                vc = vad;
                p = ld32(mg + _MKGRPH.vm);
                pterm = p + 1024;
                do {
                    if ((ldu8(Vram.vramupdate + vc) & 1) != 0) {
                        st8(Scrndraw.renewal_line + ld32(mg + _MKGRPH.liney), ldu8(Scrndraw.renewal_line + ld32(mg + _MKGRPH.liney)) | 1);
                        {
                            int dat = 0;
                            int l32 = 0;
                            int r32 = 0;
                            dat = ldu8(Cpumem.mem + (vc + 0x0a8000));
                            l32 = ld32(grph_table + (dat * 2 + 0 * 0x200 + 0) * 4);
                            r32 = ld32(grph_table + (dat * 2 + 0 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x0b0000));
                            l32 += ld32(grph_table + (dat * 2 + 1 * 0x200 + 0) * 4);
                            r32 += ld32(grph_table + (dat * 2 + 1 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x0b8000));
                            l32 += ld32(grph_table + (dat * 2 + 2 * 0x200 + 0) * 4);
                            r32 += ld32(grph_table + (dat * 2 + 2 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x0e0000));
                            l32 += ld32(grph_table + (dat * 2 + 3 * 0x200 + 0) * 4);
                            r32 += ld32(grph_table + (dat * 2 + 3 * 0x200 + 1) * 4);
                            st32(p, l32);
                            st32(p + 4, r32);
                        }
                    }
                    vc = vc + 1 & 0x7fff;
                    p += 8;
                } while (p < pterm);
            }
            st32(mg + _MKGRPH.liney, ld32(mg + _MKGRPH.liney) + 1);
            if (Integer.compareUnsigned(ld32(mg + _MKGRPH.liney), ld32(Dispsync.dsync + DSYNC.grphymax)) >= 0) {
                return leave(fp + 16, 1 == 1 ? 1 : 0);
            }
            st32(mg + _MKGRPH.vm, ld32(mg + _MKGRPH.vm) + 1024);
            remain--;
            if (remain == 0) {
                break;
            }
            mul--;
            if (mul == 0) {
                mul = ld32(mg + _MKGRPH.lr);
                vad = vad + pitch & 0x7fff;
            }
        }
        st32(mkgrph + _MKGRPH.vm, ld32(mg + _MKGRPH.vm));
        st32(mkgrph + _MKGRPH.liney, ld32(mg + _MKGRPH.liney));
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    public static int grphput_indirty1(int mkgrph, int gpos) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int vad = 0;
        int remain = 0;
        int pitch = 0;
        int mul = 0;
        int vc = 0;
        int p = 0;
        int pterm = 0;
        copy(mg, mkgrph, _MKGRPH.SIZEOF);
        vad = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 1) << 8;
        vad = vad << 1 & 0x7fff;
        remain = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2 + 1) << 8;
        pitch = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH);
        if ((remain & 1 << 14) == 0) {
            pitch <<= 1;
        }
        pitch &= 0xfe;
        remain = (remain & 0x3fff) >> 4;
        mul = ld32(mg + _MKGRPH.lr);
        while (true) {
            if ((ld32(mg + _MKGRPH.liney) & 1) == 0 || (ldu8(Iocore.gdc + _GDC.mode1) & 0x10) == 0) {
                vc = vad;
                p = ld32(mg + _MKGRPH.vm);
                pterm = p + 1024;
                do {
                    if ((ldu8(Vram.vramupdate + vc) & 2) != 0) {
                        st8(Scrndraw.renewal_line + ld32(mg + _MKGRPH.liney), ldu8(Scrndraw.renewal_line + ld32(mg + _MKGRPH.liney)) | 2);
                        {
                            int dat = 0;
                            int l32 = 0;
                            int r32 = 0;
                            dat = ldu8(Cpumem.mem + (vc + 0x100000 + 0x0a8000));
                            l32 = ld32(grph_table + (dat * 2 + 0 * 0x200 + 0) * 4);
                            r32 = ld32(grph_table + (dat * 2 + 0 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x100000 + 0x0b0000));
                            l32 += ld32(grph_table + (dat * 2 + 1 * 0x200 + 0) * 4);
                            r32 += ld32(grph_table + (dat * 2 + 1 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x100000 + 0x0b8000));
                            l32 += ld32(grph_table + (dat * 2 + 2 * 0x200 + 0) * 4);
                            r32 += ld32(grph_table + (dat * 2 + 2 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x100000 + 0x0e0000));
                            l32 += ld32(grph_table + (dat * 2 + 3 * 0x200 + 0) * 4);
                            r32 += ld32(grph_table + (dat * 2 + 3 * 0x200 + 1) * 4);
                            st32(p, l32);
                            st32(p + 4, r32);
                        }
                    }
                    vc = vc + 1 & 0x7fff;
                    p += 8;
                } while (p < pterm);
            }
            st32(mg + _MKGRPH.liney, ld32(mg + _MKGRPH.liney) + 1);
            if (Integer.compareUnsigned(ld32(mg + _MKGRPH.liney), ld32(Dispsync.dsync + DSYNC.grphymax)) >= 0) {
                return leave(fp + 16, 1 == 1 ? 1 : 0);
            }
            st32(mg + _MKGRPH.vm, ld32(mg + _MKGRPH.vm) + 1024);
            remain--;
            if (remain == 0) {
                break;
            }
            mul--;
            if (mul == 0) {
                mul = ld32(mg + _MKGRPH.lr);
                vad = vad + pitch & 0x7fff;
            }
        }
        st32(mkgrph + _MKGRPH.vm, ld32(mg + _MKGRPH.vm));
        st32(mkgrph + _MKGRPH.liney, ld32(mg + _MKGRPH.liney));
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    public static int grphput_all0(int mkgrph, int gpos) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int vad = 0;
        int remain = 0;
        int pitch = 0;
        int mul = 0;
        int vc = 0;
        int p = 0;
        int pterm = 0;
        copy(mg, mkgrph, _MKGRPH.SIZEOF);
        vad = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 1) << 8;
        vad = vad << 1 & 0x7fff;
        remain = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2 + 1) << 8;
        pitch = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH);
        if ((remain & 1 << 14) == 0) {
            pitch <<= 1;
        }
        pitch &= 0xfe;
        remain = (remain & 0x3fff) >> 4;
        mul = ld32(mg + _MKGRPH.lr);
        while (true) {
            if ((ld32(mg + _MKGRPH.liney) & 1) == 0 || (ldu8(Iocore.gdc + _GDC.mode1) & 0x10) == 0) {
                vc = vad;
                p = ld32(mg + _MKGRPH.vm);
                pterm = p + 1024;
                do {
                    {
                        int dat = 0;
                        int l32 = 0;
                        int r32 = 0;
                        dat = ldu8(Cpumem.mem + (vc + 0x0a8000));
                        l32 = ld32(grph_table + (dat * 2 + 0 * 0x200 + 0) * 4);
                        r32 = ld32(grph_table + (dat * 2 + 0 * 0x200 + 1) * 4);
                        dat = ldu8(Cpumem.mem + (vc + 0x0b0000));
                        l32 += ld32(grph_table + (dat * 2 + 1 * 0x200 + 0) * 4);
                        r32 += ld32(grph_table + (dat * 2 + 1 * 0x200 + 1) * 4);
                        dat = ldu8(Cpumem.mem + (vc + 0x0b8000));
                        l32 += ld32(grph_table + (dat * 2 + 2 * 0x200 + 0) * 4);
                        r32 += ld32(grph_table + (dat * 2 + 2 * 0x200 + 1) * 4);
                        dat = ldu8(Cpumem.mem + (vc + 0x0e0000));
                        l32 += ld32(grph_table + (dat * 2 + 3 * 0x200 + 0) * 4);
                        r32 += ld32(grph_table + (dat * 2 + 3 * 0x200 + 1) * 4);
                        st32(p, l32);
                        st32(p + 4, r32);
                    }
                    vc = vc + 1 & 0x7fff;
                    p += 8;
                } while (p < pterm);
            }
            st8(Scrndraw.renewal_line + ld32(mg + _MKGRPH.liney), ldu8(Scrndraw.renewal_line + ld32(mg + _MKGRPH.liney)) | 1);
            st32(mg + _MKGRPH.liney, ld32(mg + _MKGRPH.liney) + 1);
            if (Integer.compareUnsigned(ld32(mg + _MKGRPH.liney), ld32(Dispsync.dsync + DSYNC.grphymax)) >= 0) {
                return leave(fp + 16, 1 == 1 ? 1 : 0);
            }
            st32(mg + _MKGRPH.vm, ld32(mg + _MKGRPH.vm) + 1024);
            remain--;
            if (remain == 0) {
                break;
            }
            mul--;
            if (mul == 0) {
                mul = ld32(mg + _MKGRPH.lr);
                vad = vad + pitch & 0x7fff;
            }
        }
        st32(mkgrph + _MKGRPH.vm, ld32(mg + _MKGRPH.vm));
        st32(mkgrph + _MKGRPH.liney, ld32(mg + _MKGRPH.liney));
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    public static int grphput_all1(int mkgrph, int gpos) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int vad = 0;
        int remain = 0;
        int pitch = 0;
        int mul = 0;
        int vc = 0;
        int p = 0;
        int pterm = 0;
        copy(mg, mkgrph, _MKGRPH.SIZEOF);
        vad = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 1) << 8;
        vad = vad << 1 & 0x7fff;
        remain = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + gpos + 2 + 1) << 8;
        pitch = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH);
        if ((remain & 1 << 14) == 0) {
            pitch <<= 1;
        }
        pitch &= 0xfe;
        remain = (remain & 0x3fff) >> 4;
        mul = ld32(mg + _MKGRPH.lr);
        while (true) {
            if ((ld32(mg + _MKGRPH.liney) & 1) == 0 || (ldu8(Iocore.gdc + _GDC.mode1) & 0x10) == 0) {
                vc = vad;
                p = ld32(mg + _MKGRPH.vm);
                pterm = p + 1024;
                do {
                    {
                        int dat = 0;
                        int l32 = 0;
                        int r32 = 0;
                        dat = ldu8(Cpumem.mem + (vc + 0x100000 + 0x0a8000));
                        l32 = ld32(grph_table + (dat * 2 + 0 * 0x200 + 0) * 4);
                        r32 = ld32(grph_table + (dat * 2 + 0 * 0x200 + 1) * 4);
                        dat = ldu8(Cpumem.mem + (vc + 0x100000 + 0x0b0000));
                        l32 += ld32(grph_table + (dat * 2 + 1 * 0x200 + 0) * 4);
                        r32 += ld32(grph_table + (dat * 2 + 1 * 0x200 + 1) * 4);
                        dat = ldu8(Cpumem.mem + (vc + 0x100000 + 0x0b8000));
                        l32 += ld32(grph_table + (dat * 2 + 2 * 0x200 + 0) * 4);
                        r32 += ld32(grph_table + (dat * 2 + 2 * 0x200 + 1) * 4);
                        dat = ldu8(Cpumem.mem + (vc + 0x100000 + 0x0e0000));
                        l32 += ld32(grph_table + (dat * 2 + 3 * 0x200 + 0) * 4);
                        r32 += ld32(grph_table + (dat * 2 + 3 * 0x200 + 1) * 4);
                        st32(p, l32);
                        st32(p + 4, r32);
                    }
                    vc = vc + 1 & 0x7fff;
                    p += 8;
                } while (p < pterm);
            }
            st8(Scrndraw.renewal_line + ld32(mg + _MKGRPH.liney), ldu8(Scrndraw.renewal_line + ld32(mg + _MKGRPH.liney)) | 2);
            st32(mg + _MKGRPH.liney, ld32(mg + _MKGRPH.liney) + 1);
            if (Integer.compareUnsigned(ld32(mg + _MKGRPH.liney), ld32(Dispsync.dsync + DSYNC.grphymax)) >= 0) {
                return leave(fp + 16, 1 == 1 ? 1 : 0);
            }
            st32(mg + _MKGRPH.vm, ld32(mg + _MKGRPH.vm) + 1024);
            remain--;
            if (remain == 0) {
                break;
            }
            mul--;
            if (mul == 0) {
                mul = ld32(mg + _MKGRPH.lr);
                vad = vad + pitch & 0x7fff;
            }
        }
        st32(mkgrph + _MKGRPH.vm, ld32(mg + _MKGRPH.vm));
        st32(mkgrph + _MKGRPH.liney, ld32(mg + _MKGRPH.liney));
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    public static void makegrph(int page, int alldraw) {
        final int fp = enter(16);
        final int mg = fp + 0;
        int i = 0;
        // mg.pitch = gdc.s.para[GDC_PITCH];
        // if (!(gdc.clock & 0x80)) {
        // mg.pitch <<= 1;
        // }
        // mg.pitch &= 0xfe;
        st32(mg + _MKGRPH.lr, (ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM) & 0x1f) + 1);
        st32(mg + _MKGRPH.liney, ld32(Dispsync.dsync + DSYNC.grph_vbp));
        if (page == 0) {
            st32(mg + _MKGRPH.vm, Scrndraw.np2_vram + ld32(Dispsync.dsync + DSYNC.grphvad));
            if (alldraw == 0) {
                while (true) {
                    if (grphput_indirty0(mg, 0) != 0) {
                        break;
                    }
                    if (grphput_indirty0(mg, 4) != 0) {
                        break;
                    }
                    if (ldu8(Pccore.np2cfg + NP2CFG.uPD72020) != 0) {
                        continue;
                    }
                    if (grphput_indirty0(mg, 8) != 0) {
                        break;
                    }
                    if (grphput_indirty0(mg, 12) != 0) {
                        break;
                    }
                }
            } else {
                while (true) {
                    if (grphput_all0(mg, 0) != 0) {
                        break;
                    }
                    if (grphput_all0(mg, 4) != 0) {
                        break;
                    }
                    if (ldu8(Pccore.np2cfg + NP2CFG.uPD72020) != 0) {
                        continue;
                    }
                    if (grphput_all0(mg, 8) != 0) {
                        break;
                    }
                    if (grphput_all0(mg, 12) != 0) {
                        break;
                    }
                }
            }
            for (i = 0; i < 0x8000; i += 4) {
                st32(Vram.vramupdate + i, ld32(Vram.vramupdate + i) & ~0x01010101);
            }
        } else {
            st32(mg + _MKGRPH.vm, Scrndraw.np2_vram + 819200 + ld32(Dispsync.dsync + DSYNC.grphvad));
            if (alldraw == 0) {
                while (true) {
                    if (grphput_indirty1(mg, 0) != 0) {
                        break;
                    }
                    if (grphput_indirty1(mg, 4) != 0) {
                        break;
                    }
                    if (ldu8(Pccore.np2cfg + NP2CFG.uPD72020) != 0) {
                        continue;
                    }
                    if (grphput_indirty1(mg, 8) != 0) {
                        break;
                    }
                    if (grphput_indirty1(mg, 12) != 0) {
                        break;
                    }
                }
            } else {
                while (true) {
                    if (grphput_all1(mg, 0) != 0) {
                        break;
                    }
                    if (grphput_all1(mg, 4) != 0) {
                        break;
                    }
                    if (ldu8(Pccore.np2cfg + NP2CFG.uPD72020) != 0) {
                        continue;
                    }
                    if (grphput_all1(mg, 8) != 0) {
                        break;
                    }
                    if (grphput_all1(mg, 12) != 0) {
                        break;
                    }
                }
            }
            for (i = 0; i < 0x8000; i += 4) {
                st32(Vram.vramupdate + i, ld32(Vram.vramupdate + i) & ~0x02020202);
            }
        }
        leave(fp + 16);
    }
}

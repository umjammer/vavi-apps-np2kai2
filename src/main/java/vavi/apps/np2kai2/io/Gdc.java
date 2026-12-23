// ported from np2kai: io/gdc.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Timing;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.GDCCLK;
import vavi.apps.np2kai2.struct.GDCCMD;
import vavi.apps.np2kai2.struct.GDCVECT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PAL1EVENT;
import vavi.apps.np2kai2.struct.PALEVENT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.PCSTAT;
import vavi.apps.np2kai2.struct.RGB32;
import vavi.apps.np2kai2.struct.RGB32_anon;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCDATA;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._GRCG;
import vavi.apps.np2kai2.struct._NEVENT;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.vram.Palettes;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.vram.Vram_h;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gdc.c
 */
@SuppressWarnings("unused")
public final class Gdc {

    private Gdc() {}

    /**
     * 31kHzの時の動作クロックが不明…
     */
    public static final int gdcclk = alloc(3 * GDCCLK.SIZEOF, 4);
    public static final int defsyncm15 = alloc(8, 4);
    public static final int defsyncs15 = alloc(8, 4);
    public static final int defsyncm24 = alloc(8, 4);
    public static final int defsyncs24 = alloc(8, 4);
    public static final int defdegpal = alloc(4, 4);
    public static final int defanapal = alloc(32, 4);
    /**
     * ---- I/F
     */
    public static final int gdco60 = alloc(32, 4);
    public static final int gdcoa0 = alloc(32, 4);
    public static final int gdci60 = alloc(32, 4);
    public static final int gdcia0 = alloc(32, 4);

    public static final int fp_gdc_bind = fn((Fn.V_) Gdc::gdc_bind);
    public static final int fp_gdc_i60 = fn((Fn.I_I) Gdc::gdc_i60);
    public static final int fp_gdc_i62 = fn((Fn.I_I) Gdc::gdc_i62);
    public static final int fp_gdc_i68 = fn((Fn.I_I) Gdc::gdc_i68);
    public static final int fp_gdc_i6a = fn((Fn.I_I) Gdc::gdc_i6a);
    public static final int fp_gdc_i9a0 = fn((Fn.I_I) Gdc::gdc_i9a0);
    public static final int fp_gdc_i9a8 = fn((Fn.I_I) Gdc::gdc_i9a8);
    public static final int fp_gdc_ia0 = fn((Fn.I_I) Gdc::gdc_ia0);
    public static final int fp_gdc_ia2 = fn((Fn.I_I) Gdc::gdc_ia2);
    public static final int fp_gdc_ia4 = fn((Fn.I_I) Gdc::gdc_ia4);
    public static final int fp_gdc_ia6 = fn((Fn.I_I) Gdc::gdc_ia6);
    public static final int fp_gdc_ia8 = fn((Fn.I_I) Gdc::gdc_ia8);
    public static final int fp_gdc_iaa = fn((Fn.I_I) Gdc::gdc_iaa);
    public static final int fp_gdc_iac = fn((Fn.I_I) Gdc::gdc_iac);
    public static final int fp_gdc_iae = fn((Fn.I_I) Gdc::gdc_iae);
    public static final int fp_gdc_o60 = fn((Fn.V_II) Gdc::gdc_o60);
    public static final int fp_gdc_o62 = fn((Fn.V_II) Gdc::gdc_o62);
    public static final int fp_gdc_o64 = fn((Fn.V_II) Gdc::gdc_o64);
    public static final int fp_gdc_o68 = fn((Fn.V_II) Gdc::gdc_o68);
    public static final int fp_gdc_o6a = fn((Fn.V_II) Gdc::gdc_o6a);
    public static final int fp_gdc_o6e = fn((Fn.V_II) Gdc::gdc_o6e);
    public static final int fp_gdc_o9a0 = fn((Fn.V_II) Gdc::gdc_o9a0);
    public static final int fp_gdc_o9a8 = fn((Fn.V_II) Gdc::gdc_o9a8);
    public static final int fp_gdc_oa0 = fn((Fn.V_II) Gdc::gdc_oa0);
    public static final int fp_gdc_oa2 = fn((Fn.V_II) Gdc::gdc_oa2);
    public static final int fp_gdc_oa4 = fn((Fn.V_II) Gdc::gdc_oa4);
    public static final int fp_gdc_oa6 = fn((Fn.V_II) Gdc::gdc_oa6);
    public static final int fp_gdc_oa8 = fn((Fn.V_II) Gdc::gdc_oa8);
    public static final int fp_gdc_oaa = fn((Fn.V_II) Gdc::gdc_oaa);
    public static final int fp_gdc_oac = fn((Fn.V_II) Gdc::gdc_oac);
    public static final int fp_gdc_oae = fn((Fn.V_II) Gdc::gdc_oae);
    public static final int fp_gdc_reset = fn((Fn.V_I) Gdc::gdc_reset);

    /** initial values of the static data */
    public static void init_() {
        st32(gdcclk + GDCCLK.clock, 14318180 / 8);
        st32(gdcclk + GDCCLK.minx, 112 - 8);
        st32(gdcclk + GDCCLK.maxx, 112 + 8);
        st32(gdcclk + GDCCLK.miny, 200);
        st32(gdcclk + GDCCLK.maxy, 300);
        st32(gdcclk + 1 * GDCCLK.SIZEOF + GDCCLK.clock, 21052600 / 8);
        st32(gdcclk + 1 * GDCCLK.SIZEOF + GDCCLK.minx, 106 - 6);
        st32(gdcclk + 1 * GDCCLK.SIZEOF + GDCCLK.maxx, 106 + 6);
        st32(gdcclk + 1 * GDCCLK.SIZEOF + GDCCLK.miny, 400);
        st32(gdcclk + 1 * GDCCLK.SIZEOF + GDCCLK.maxy, 575);
        st32(gdcclk + 2 * GDCCLK.SIZEOF + GDCCLK.clock, 25260000 / 8);
        st32(gdcclk + 2 * GDCCLK.SIZEOF + GDCCLK.minx, 100 - 8);
        st32(gdcclk + 2 * GDCCLK.SIZEOF + GDCCLK.maxx, 100 + 8);
        st32(gdcclk + 2 * GDCCLK.SIZEOF + GDCCLK.miny, 400);
        st32(gdcclk + 2 * GDCCLK.SIZEOF + GDCCLK.maxy, 575);
        init8(defsyncm15, 0x10, 0x4e, 0x07, 0x25, 0x0d, 0x0f, 0xc8, 0x94);
        init8(defsyncs15, 0x06, 0x26, 0x03, 0x11, 0x86, 0x0f, 0xc8, 0x94);
        init8(defsyncm24, 0x10, 0x4e, 0x07, 0x25, 0x07, 0x07, 0x90, 0x65);
        init8(defsyncs24, 0x06, 0x26, 0x03, 0x11, 0x83, 0x07, 0x90, 0x65);
        init8(defdegpal, 0x04, 0x15, 0x26, 0x37);
        init16(defanapal, 0x000, 0x007, 0x070, 0x077, 0x700, 0x707, 0x770, 0x777, 0x444, 0x00f, 0x0f0, 0x0ff, 0xf00, 0xf0f, 0xff0, 0xfff);
        init32(gdco60, fp_gdc_o60, fp_gdc_o62, fp_gdc_o64, 0, fp_gdc_o68, fp_gdc_o6a, 0, fp_gdc_o6e);
        init32(gdcoa0, fp_gdc_oa0, fp_gdc_oa2, fp_gdc_oa4, fp_gdc_oa6, fp_gdc_oa8, fp_gdc_oaa, fp_gdc_oac, fp_gdc_oae);
        init32(gdci60, fp_gdc_i60, fp_gdc_i62, 0, 0, fp_gdc_i68, fp_gdc_i6a);
        init32(gdcia0, fp_gdc_ia0, fp_gdc_ia2, fp_gdc_ia4, fp_gdc_ia6, fp_gdc_ia8, fp_gdc_iaa, fp_gdc_iac, fp_gdc_iae);
    }

    public static void gdc_setdegitalpal(int color, int value) {
        if ((color & 4) != 0) {
            color &= 3;
            value = value & 0x0f;
            if (((ldu8(Iocore.gdc + _GDC.degpal + color) ^ value) & 0x07) != 0) {
                st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
            }
            st8(Iocore.gdc + _GDC.degpal + color, ldu8(Iocore.gdc + _GDC.degpal + color) & 0xf0);
            st8(Iocore.gdc + _GDC.degpal + color, ldu8(Iocore.gdc + _GDC.degpal + color) | value);
        } else {
            color &= 3;
            value = value << 4 & 0xff;
            if (((ldu8(Iocore.gdc + _GDC.degpal + color) ^ value) & 0x70) != 0) {
                st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
            }
            st8(Iocore.gdc + _GDC.degpal + color, ldu8(Iocore.gdc + _GDC.degpal + color) & 0x0f);
            st8(Iocore.gdc + _GDC.degpal + color, ldu8(Iocore.gdc + _GDC.degpal + color) | value);
        }
    }

    public static void gdc_setdegpalpack(int color, int value) {
        if (((ldu8(Iocore.gdc + _GDC.degpal + color) ^ value) & 0x77) != 0) {
            st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
        }
        st8(Iocore.gdc + _GDC.degpal + color, value);
    }

    public static void gdc_setanalogpal(int color, int rgb, int value) {
        int ptr = 0;
        int event = 0;
        ptr = Iocore.gdc + _GDC.anapal + color * RGB32.SIZEOF + rgb;
        if (((ldu8(ptr) ^ value) & 0x0f) != 0) {
            st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
            if (Integer.compareUnsigned(ld32(Palettes.palevent + PALEVENT.events), 1024) < 0) {
                if (ldu8(Iocore.gdc + _GDC.vsync) == 0) {
                    event = Palettes.palevent + PALEVENT.event + ld32(Palettes.palevent + PALEVENT.events) * PAL1EVENT.SIZEOF;
                    st32(event + PAL1EVENT.clock, ld32(Nevent.g_nevent + _NEVENT.item + _NEVENTITEM.clock) - (ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock)));
                    st16(event + PAL1EVENT.color, color * RGB32.SIZEOF + rgb & 0xffff);
                    st8(event + PAL1EVENT.value, value);
                    st32(Palettes.palevent + PALEVENT.events, ld32(Palettes.palevent + PALEVENT.events) + 1);
                } else {
                    st32(Palettes.palevent + PALEVENT.vsyncpal, 1);
                }
            }
        }
        st8(ptr, value);
    }

    public static void gdc_setanalogpalall(int paltbl) {
        int c = 0;
        int pal = 0;
        for (c = 0; Integer.compareUnsigned(c, 16) < 0; c++) {
            pal = ldu16((paltbl += 2) - 2);
            st8(Iocore.gdc + _GDC.anareg + (c * 3 + 0), pal >>> 8 & 15);
            st8(Iocore.gdc + _GDC.anareg + (c * 3 + 1), pal >>> 4 & 15);
            st8(Iocore.gdc + _GDC.anareg + (c * 3 + 2), pal >>> 0 & 15);
            gdc_setanalogpal(c, RGB32.p + RGB32_anon.g, pal >>> 8 & 15);
            gdc_setanalogpal(c, RGB32.p + RGB32_anon.r, pal >>> 4 & 15);
            gdc_setanalogpal(c, RGB32.p + RGB32_anon.b, pal >>> 0 & 15);
        }
    }

    public static void gdc_paletteinit() {
        int c = 0;
        Libc.memcpy(Iocore.gdc + _GDC.degpal, defdegpal, 4);
        for (c = 0; c < 8; c++) {
            st8(Iocore.gdc + _GDC.anapal + (c + 0) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b, (c & 1) != 0 ? 0x0f : 0);
            st8(Iocore.gdc + _GDC.anapal + (c + 8) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b, (c & 1) != 0 ? 0x0a : 0);
            st8(Iocore.gdc + _GDC.anapal + (c + 0) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r, (c & 2) != 0 ? 0x0f : 0);
            st8(Iocore.gdc + _GDC.anapal + (c + 8) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r, (c & 2) != 0 ? 0x0a : 0);
            st8(Iocore.gdc + _GDC.anapal + (c + 0) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g, (c & 4) != 0 ? 0x0f : 0);
            st8(Iocore.gdc + _GDC.anapal + (c + 8) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g, (c & 4) != 0 ? 0x0a : 0);
        }
        st8(Iocore.gdc + _GDC.anapal + 8 * RGB32.SIZEOF + RGB32.p + RGB32_anon.b, 0x07);
        st8(Iocore.gdc + _GDC.anapal + 8 * RGB32.SIZEOF + RGB32.p + RGB32_anon.r, 0x07);
        st8(Iocore.gdc + _GDC.anapal + 8 * RGB32.SIZEOF + RGB32.p + RGB32_anon.g, 0x07);
        st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
    }

    public static void gdc_analogext(int extend) {
        if (extend != 0) {
            st32(Iocore.gdc + _GDC.analog, ld32(Iocore.gdc + _GDC.analog) | 1 << Gdc_h.GDCANALOG_256);
            st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) | 1 << Vram_h.VOPBIT_VGA);
        } else {
            st32(Iocore.gdc + _GDC.analog, ld32(Iocore.gdc + _GDC.analog) & ~(1 << Gdc_h.GDCANALOG_256));
            st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) & ~(1 << Vram_h.VOPBIT_VGA));
        }
        st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | (Gdc_h.GDCSCRN_EXT | Gdc_h.GDCSCRN_ALLDRAW2));
        Cpumem.memm_vram(ld32(Vram.vramop + _VRAMOP.operate));
    }

    public static void gdc_vectreset(int item) {
        st8(item + _GDCDATA.para + 33, 0x00);
        st8(item + _GDCDATA.para + 34, 0x00);
        st8(item + _GDCDATA.para + 35, 0x08);
        st8(item + _GDCDATA.para + 36, 0x00);
        st8(item + _GDCDATA.para + 37, 0x08);
        st8(item + _GDCDATA.para + 38, 0x00);
        st8(item + _GDCDATA.para + 39, 0xff);
        st8(item + _GDCDATA.para + 40, 0xff);
        st8(item + _GDCDATA.para + 41, 0xff);
        st8(item + _GDCDATA.para + 42, 0xff);
    }

    public static void vectdraw() {
        int csrw = 0;
        int vect = 0;
        int textw = 0;
        int ope = 0;
        csrw = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 1) << 8 | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 2) << 16 | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 3) << 24;
        vect = Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_VECTW;
        textw = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_TEXTW) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_TEXTW + 1) << 8;
        ope = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_WRITE);
        if ((ldu8(vect + GDCVECT.ope) & 0x78) == 0) {
            Gdc_sub.gdcsub_vectp(csrw, vect, textw, ope);
        }
        if ((ldu8(vect + GDCVECT.ope) & 0x08) != 0) {
            Gdc_sub.gdcsub_vectl(csrw, vect, textw, ope);
        }
        if ((ldu8(vect + GDCVECT.ope) & 0x10) != 0) {
            // undocumented
            Gdc_sub.gdcsub_vectt(csrw, vect, textw, ope);
        }
        if ((ldu8(vect + GDCVECT.ope) & 0x20) != 0) {
            Gdc_sub.gdcsub_vectc(csrw, vect, textw, ope);
        }
        if ((ldu8(vect + GDCVECT.ope) & 0x40) != 0) {
            Gdc_sub.gdcsub_vectr(csrw, vect, textw, ope);
        }
        gdc_vectreset(Iocore.gdc + _GDC.s);
    }

    public static void textdraw() {
        int csrw = 0;
        int vect = 0;
        int textw = 0;
        int ope = 0;
        csrw = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 1) << 8 | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 2) << 16 | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRW + 3) << 24;
        vect = Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_VECTW;
        textw = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + 27);
        textw = (textw << 8) + textw & 0xffff;
        ope = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_WRITE);
        if ((ldu8(vect + GDCVECT.ope) & 0x78) == 0) {
            Gdc_sub.gdcsub_vectp(csrw, vect, textw, ope);
        }
        if ((ldu8(vect + GDCVECT.ope) & 0x08) != 0) {
            // undocumented
            Gdc_sub.gdcsub_vectl(csrw, vect, textw, ope);
        }
        if ((ldu8(vect + GDCVECT.ope) & 0x10) != 0) {
            Gdc_sub.gdcsub_text(csrw, vect, Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_TEXTW, ope);
        }
        if ((ldu8(vect + GDCVECT.ope) & 0x20) != 0) {
            // undocumented
            Gdc_sub.gdcsub_vectc(csrw, vect, textw, ope);
        }
        if ((ldu8(vect + GDCVECT.ope) & 0x40) != 0) {
            // undocumented
            Gdc_sub.gdcsub_vectr(csrw, vect, textw, ope);
        }
        gdc_vectreset(Iocore.gdc + _GDC.s);
    }

    public static void gdc_work(int id) {
        int item = 0;
        int dispflag = 0;
        int i = 0;
        int data = 0;
        item = id == Gdc_h.GDCWORK_MASTER ? Iocore.gdc + _GDC.m : Iocore.gdc + _GDC.s;
        dispflag = id == Gdc_h.GDCWORK_MASTER ? Iocore.gdcs + _GDCS.textdisp : Iocore.gdcs + _GDCS.grphdisp;
        for (i = 0; Integer.compareUnsigned(i, ldu16(item + _GDCDATA.cnt)) < 0; i++) {
            data = ldu16(item + _GDCDATA.fifo + i * 2) & 0xff;
            if ((ldu16(item + _GDCDATA.fifo + i * 2) & 0xff00) != 0) {
                st8(item + _GDCDATA.cmd, data);
                st8(item + _GDCDATA.paracb, 0);
                if ((data & 0x60) == 0x20) {
                    st8(item + _GDCDATA.para + Gdc_cmd_h.GDC_WRITE, data);
                    switch (data & 0x18) {
                    case 0x00:
                        st8(item + _GDCDATA.rcv, 2);
                        st8(item + _GDCDATA.paracb, 1);
                        break;
                    case 0x10:
                    case 0x18:
                        st8(item + _GDCDATA.rcv, 1);
                        st8(item + _GDCDATA.paracb, 1);
                        break;
                    default:
                        st8(item + _GDCDATA.rcv, 0);
                        break;
                    }
                    st8(item + _GDCDATA.ptr, Gdc_cmd_h.GDC_CODE);
                    st8(item + _GDCDATA.snd, 0);
                    continue;
                }
                switch (data) {
                case Gdc_cmd_h.CMD_START_:
                case Gdc_cmd_h.CMD_START:
                case Gdc_cmd_h.CMD_SYNC_ON:
                    st8(dispflag, ldu8(dispflag) | (Gdc_h.GDCSCRN_ENABLE | Gdc_h.GDCSCRN_ALLDRAW2));
                    st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
                    break;
                case Gdc_cmd_h.CMD_STOP_:
                case Gdc_cmd_h.CMD_STOP:
                case Gdc_cmd_h.CMD_SYNC_OFF:
                    st8(dispflag, ldu8(dispflag) & ~Gdc_h.GDCSCRN_ENABLE);
                    // (*dispflag) |= GDCSCRN_ALLDRAW2;
                    st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
                    break;
                case Gdc_cmd_h.CMD_VECTE:
                    if (id != Gdc_h.GDCWORK_MASTER) {
                        vectdraw();
                    }
                    break;
                case Gdc_cmd_h.CMD_TEXTE:
                    if (id != Gdc_h.GDCWORK_MASTER) {
                        textdraw();
                    }
                    break;
                }
                st8(item + _GDCDATA.ptr, ldu8(Gdc_cmd_tbl.gdc_cmd + data * GDCCMD.SIZEOF + GDCCMD.pos));
                st8(item + _GDCDATA.rcv, ldu8(Gdc_cmd_tbl.gdc_cmd + data * GDCCMD.SIZEOF + GDCCMD.outdatas));
                st8(item + _GDCDATA.snd, ldu8(Gdc_cmd_tbl.gdc_cmd + data * GDCCMD.SIZEOF + GDCCMD.indatas));
                if (ldu8(item + _GDCDATA.snd) != 0) {
                    switch (ldu8(item + _GDCDATA.ptr)) {
                    case Gdc_cmd_h.GDC_CSRR:
                        st8(item + _GDCDATA.para + 48, ldu8(item + _GDCDATA.para + 43));
                        st8(item + _GDCDATA.para + 49, ldu8(item + _GDCDATA.para + 44));
                        st8(item + _GDCDATA.para + 50, ldu8(item + _GDCDATA.para + 45) & 3);
                        st8(item + _GDCDATA.para + 51, 0);
                        st8(item + _GDCDATA.para + 52, 0);
                        break;
                    }
                }
            } else if (ldu8(item + _GDCDATA.rcv) != 0) {
                if (ldu8(item + _GDCDATA.para + ldu8(item + _GDCDATA.ptr)) != data) {
                    st8(item + _GDCDATA.para + ldu8(item + _GDCDATA.ptr), data);
                    st8(dispflag, ldu8(dispflag) | ldu8(Gdc_cmd_tbl.gdc_dirtyflag + id * 56 + ldu8(item + _GDCDATA.ptr)));
                }
                st8(item + _GDCDATA.ptr, ldu8(item + _GDCDATA.ptr) + 1 & 0xff);
                st8(item + _GDCDATA.rcv, ldu8(item + _GDCDATA.rcv) - 1 & 0xff);
                if (ldu8(item + _GDCDATA.rcv) == 0 && id == Gdc_h.GDCWORK_SLAVE && (ldu8(item + _GDCDATA.cmd) & 0xe4) == 0x20) {
                    Gdc_sub.gdcsub_write();
                    st8(item + _GDCDATA.paracb, 0);
                }
            }
        }
        st16(item + _GDCDATA.cnt, 0);
    }

    /**
     * BIOSとかで弄った時にリセット
     */
    public static void gdc_forceready(int id) {
        int item = 0;
        item = id == Gdc_h.GDCWORK_MASTER ? Iocore.gdc + _GDC.m : Iocore.gdc + _GDC.s;
        if (ldu16(item + _GDCDATA.cnt) != 0) {
            gdc_work(id);
        }
        st8(item + _GDCDATA.rcv, 0);
        st8(item + _GDCDATA.snd, 0);
    }

    public static void gdc_updateclock() {
        int tmp = 0;
        int cr = 0;
        int hfbs = 0;
        int vfbs = 0;
        int lf = 0;
        int x = 0;
        int y = 0;
        int cnt = 0;
        int clk = 0;
        int hclock = 0;
        cr = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 1) + 2;
        tmp = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 2) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 2 + 1) << 8;
        hfbs = tmp & 0x1f;
        // HS
        hfbs += tmp >>> 10;
        // HFP
        vfbs = tmp >>> 5 & 0x1f;
        // VS
        hfbs += ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 4) & 0x3f;
        // HFP
        vfbs += ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 5) & 0x3f;
        // VFP
        tmp = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 6) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + 6 + 1) << 8;
        lf = (tmp - 1 & 0x3ff) + 1;
        vfbs += tmp >>> 10;
        // VBP
        hfbs += 3;
        x = cr + hfbs;
        if (vfbs == 0) {
            vfbs = 1;
        }
        y = lf + vfbs;
        // TRACEOUT(("h %d:%d / v %d:%d", cr, x, lf, y));
        if ((ldu8(Iocore.gdc + _GDC.display) & 1 << Gdc_h.GDCDISP_31) != 0) {
            clk = gdcclk + 2 * GDCCLK.SIZEOF;
        } else if ((ldu8(Iocore.gdc + _GDC.crt15khz) & 2) == 0) {
            // 24.83±300Hz
            clk = gdcclk + 1 * GDCCLK.SIZEOF;
        } else {
            // 15.98±300Hz
            clk = gdcclk;
        }
        if (Integer.compareUnsigned(x, ld32(clk + GDCCLK.minx)) < 0) {
            cr = Integer.divideUnsigned(ld32(clk + GDCCLK.minx) * cr, x);
            x = ld32(clk + GDCCLK.minx);
        } else if (Integer.compareUnsigned(x, ld32(clk + GDCCLK.maxx)) > 0) {
            cr = Integer.divideUnsigned(ld32(clk + GDCCLK.maxx) * cr, x);
            x = ld32(clk + GDCCLK.maxx);
        }
        if (Integer.compareUnsigned(y, ld32(clk + GDCCLK.miny)) < 0) {
            lf = Integer.divideUnsigned(ld32(clk + GDCCLK.miny) * lf, y);
            y = ld32(clk + GDCCLK.miny);
        } else if (Integer.compareUnsigned(y, ld32(clk + GDCCLK.maxy)) > 0) {
            lf = Integer.divideUnsigned(ld32(clk + GDCCLK.maxy) * lf, y);
            y = ld32(clk + GDCCLK.maxy);
        }
        hclock = Integer.divideUnsigned(ld32(clk + GDCCLK.clock), x);
        st32(Iocore.gdc + _GDC.hclock, hclock);
        st32(Iocore.gdc + _GDC.vclock, Integer.divideUnsigned(hclock * 10, y));
        cnt = Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.baseclock) * y, hclock);
        cnt *= ld32(Pccore.pccore + PCCORE.multiple);
        st32(Iocore.gdc + _GDC.rasterclock, Integer.divideUnsigned(cnt, y));
        st32(Iocore.gdc + _GDC.hsyncclock, Integer.divideUnsigned(ld32(Iocore.gdc + _GDC.rasterclock) * cr, x));
        st32(Iocore.gdc + _GDC.dispclock, ld32(Iocore.gdc + _GDC.rasterclock) * lf);
        st32(Iocore.gdc + _GDC.vsyncclock, cnt - ld32(Iocore.gdc + _GDC.dispclock));
        Timing.timing_setrate(y, hclock);
    }

    public static void gdc_restorekacmode() {
        int bit = 0;
        bit = ldu8(Pccore.np2cfg + NP2CFG.uPD72020) == 0 && (ldu8(Iocore.gdc + _GDC.mode1) & 0x20) != 0 ? 0x00 : 0xff;
        if (ldu8(Iocore.gdc + _GDC.bitac) != bit) {
            st8(Iocore.gdc + _GDC.bitac, bit);
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
        }
    }

    /**
     * ---- I/O master
     */
    public static void gdc_o60(int port, int dat) {
        if (ldu16(Iocore.gdc + _GDC.m + _GDCDATA.cnt) < 32) {
            st16(Iocore.gdc + _GDC.m + _GDCDATA.fifo + first(ldu16(Iocore.gdc + _GDC.m + _GDCDATA.cnt), st16(Iocore.gdc + _GDC.m + _GDCDATA.cnt, ldu16(Iocore.gdc + _GDC.m + _GDCDATA.cnt) + 1 & 0xffff)) * 2, dat);
        }
    }

    public static void gdc_o62(int port, int dat) {
        if (ldu16(Iocore.gdc + _GDC.m + _GDCDATA.cnt) < 32) {
            st16(Iocore.gdc + _GDC.m + _GDCDATA.fifo + first(ldu16(Iocore.gdc + _GDC.m + _GDCDATA.cnt), st16(Iocore.gdc + _GDC.m + _GDCDATA.cnt, ldu16(Iocore.gdc + _GDC.m + _GDCDATA.cnt) + 1 & 0xffff)) * 2, 0x100 | dat);
        }
        gdc_work(Gdc_h.GDCWORK_MASTER);
    }

    public static void gdc_o64(int port, int dat) {
        st8(Iocore.gdc + _GDC.vsyncint, 1);
    }

    public static void gdc_o68(int port, int dat) {
        int bit = 0;
        if ((dat & 0xf0) == 0) {
            bit = 1 << (dat >> 1 & 7);
            if ((dat & 1) != 0) {
                st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) | bit);
            } else {
                st8(Iocore.gdc + _GDC.mode1, ldu8(Iocore.gdc + _GDC.mode1) & ~bit);
            }
            if ((bit & (0x01 | 0x04 | 0x10)) != 0) {
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
            } else if (bit == 0x02) {
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
                st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
            } else if (bit == 0x08) {
                st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
            } else if (bit == 0x20) {
                gdc_restorekacmode();
            } else if (bit == 0x80) {
                st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
            }
            st8(Iocore.gdcs + _GDCS.msw_accessable, ldu8(Iocore.gdc + _GDC.mode1) & 0x40);
        }
    }

    public static void gdc_o6a(int port, int dat) {
        int bit = 0;
        if ((dat & 0xf8) == 0) {
            bit = dat >> 1 & 3;
            dat = dat & 1;
            if (((ldu8(Iocore.gdc + _GDC.mode2) >> bit ^ dat) & 1) == 0) {
                return;
            }
            st8(Iocore.gdc + _GDC.mode2, (ldu8(Iocore.gdc + _GDC.mode2) ^ 1 << bit) & 0xff);
            switch (bit) {
            case 0:
                if ((ldu8(Iocore.gdc + _GDC.display) & 1 << Gdc_h.GDCDISP_ANALOG) != 0) {
                    st32(Iocore.gdc + _GDC.analog, ld32(Iocore.gdc + _GDC.analog) & ~(1 << Gdc_h.GDCANALOG_16));
                    st32(Iocore.gdc + _GDC.analog, ld32(Iocore.gdc + _GDC.analog) | dat << Gdc_h.GDCANALOG_16);
                    st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
                    st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) & ~(1 << Vram_h.VOPBIT_ANALOG));
                    st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) | dat << Vram_h.VOPBIT_ANALOG);
                    Cpumem.memm_vram(ld32(Vram.vramop + _VRAMOP.operate));
                }
                break;
            case 2:
                if ((ldu8(Iocore.gdc + _GDC.mode2) & 0x08) != 0 && ldu8(Iocore.grcg + _GRCG.chip) == 3) {
                    st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) & ~(1 << Vram_h.VOPBIT_EGC));
                    st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) | dat << Vram_h.VOPBIT_EGC);
                    Cpumem.memm_vram(ld32(Vram.vramop + _VRAMOP.operate));
                }
                break;
            }
            st8(Iocore.gdcs + _GDCS.mode2, ldu8(Iocore.gdc + _GDC.mode2));
        } else {
            switch (dat) {
            case 0x20:
                if ((ldu8(Iocore.gdc + _GDC.mode2) & 0x08) != 0) {
                    gdc_analogext(1 == 0 ? 1 : 0);
                }
                break;
            case 0x21:
                if ((ldu8(Iocore.gdc + _GDC.mode2) & 0x08) != 0) {
                    gdc_analogext(1 == 1 ? 1 : 0);
                }
                break;
            case 0x68:
                st32(Iocore.gdc + _GDC.analog, ld32(Iocore.gdc + _GDC.analog) & ~(1 << Gdc_h.GDCANALOG_256E));
                break;
            case 0x69:
                st32(Iocore.gdc + _GDC.analog, ld32(Iocore.gdc + _GDC.analog) | 1 << Gdc_h.GDCANALOG_256E);
                break;
            case 0x40:
            case 0x80:
                st8(Iocore.gdc + _GDC.display, ldu8(Iocore.gdc + _GDC.display) & ~(1 << Gdc_h.GDCDISP_PLAZMA));
                st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_EXT);
                break;
            case 0x41:
            case 0x81:
                st8(Iocore.gdc + _GDC.display, ldu8(Iocore.gdc + _GDC.display) | 1 << Gdc_h.GDCDISP_PLAZMA);
                st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_EXT);
                break;
            case 0x82:
                st8(Iocore.gdc + _GDC.clock, ldu8(Iocore.gdc + _GDC.clock) & ~1);
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_EXT);
                break;
            case 0x83:
                st8(Iocore.gdc + _GDC.clock, ldu8(Iocore.gdc + _GDC.clock) | 1);
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_EXT);
                break;
            case 0x84:
                st8(Iocore.gdc + _GDC.clock, ldu8(Iocore.gdc + _GDC.clock) & ~2);
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_EXT);
                break;
            case 0x85:
                st8(Iocore.gdc + _GDC.clock, ldu8(Iocore.gdc + _GDC.clock) | 2);
                st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_EXT);
                break;
            }
        }
    }

    public static void gdc_o6e(int port, int dat) {
        switch (dat) {
        case 0:
            st8(Iocore.gdc + _GDC.crt15khz, ldu8(Iocore.gdc + _GDC.crt15khz) & ~1);
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
            break;
        case 1:
            st8(Iocore.gdc + _GDC.crt15khz, ldu8(Iocore.gdc + _GDC.crt15khz) | 1);
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
            break;
        }
    }

    public static int gdc_i60(int port) {
        int ret = 0;
        int remain = 0;
        ret = 0x80 | ldu8(Iocore.gdc + _GDC.vsync);
        // | m_drawing;
        remain = Nevent.nevent_getremain(Nevent_h.NEVENT_FLAMES);
        if (remain >= 0) {
            if (Integer.compareUnsigned(Integer.remainderUnsigned(remain, ld32(Iocore.gdc + _GDC.rasterclock)), ld32(Iocore.gdc + _GDC.hsyncclock)) < 0) {
                ret = ret | 0x40;
            }
        }
        if (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.snd) != 0) {
            ret = ret | 0x01;
        }
        if (ldu16(Iocore.gdc + _GDC.m + _GDCDATA.cnt) >= 32) {
            ret = ret | 0x02;
        }
        if (ldu16(Iocore.gdc + _GDC.m + _GDCDATA.cnt) == 0) {
            ret = ret | 0x04;
        } else {
            gdc_work(Gdc_h.GDCWORK_MASTER);
        }
        // ToDo: フェッチキューを参照するように…
        // je
        // jne
        // クロックイベントの誤差修正
        if (ld32(Nevent.g_nevent + _NEVENT.item + _NEVENTITEM.clock) < ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock)) {
            ret = ret ^ 0x20;
        }
        return ret;
    }

    public static int gdc_i62(int port) {
        if (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.snd) != 0) {
            st8(Iocore.gdc + _GDC.m + _GDCDATA.snd, ldu8(Iocore.gdc + _GDC.m + _GDCDATA.snd) - 1 & 0xff);
            return ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + first(ldu8(Iocore.gdc + _GDC.m + _GDCDATA.ptr), st8(Iocore.gdc + _GDC.m + _GDCDATA.ptr, ldu8(Iocore.gdc + _GDC.m + _GDCDATA.ptr) + 1 & 0xff)));
        }
        return 0xff;
    }

    public static int gdc_i68(int port) {
        return ldu8(Iocore.gdc + _GDC.mode1);
    }

    public static int gdc_i6a(int port) {
        return ldu8(Iocore.gdc + _GDC.mode2);
    }

    /**
     * ---- I/O slave
     */
    public static void gdc_oa0(int port, int dat) {
        if (ldu16(Iocore.gdc + _GDC.s + _GDCDATA.cnt) < 32) {
            st16(Iocore.gdc + _GDC.s + _GDCDATA.fifo + first(ldu16(Iocore.gdc + _GDC.s + _GDCDATA.cnt), st16(Iocore.gdc + _GDC.s + _GDCDATA.cnt, ldu16(Iocore.gdc + _GDC.s + _GDCDATA.cnt) + 1 & 0xffff)) * 2, dat);
        }
        // TRACEOUT(("GDC-B %.2x [%.4x:%.4x]", dat, CPU_CS, CPU_IP));
        if (ldu8(Iocore.gdc + _GDC.s + _GDCDATA.paracb) != 0) {
            gdc_work(Gdc_h.GDCWORK_SLAVE);
        }
    }

    public static void gdc_oa2(int port, int dat) {
        if (ldu16(Iocore.gdc + _GDC.s + _GDCDATA.cnt) < 32) {
            st16(Iocore.gdc + _GDC.s + _GDCDATA.fifo + first(ldu16(Iocore.gdc + _GDC.s + _GDCDATA.cnt), st16(Iocore.gdc + _GDC.s + _GDCDATA.cnt, ldu16(Iocore.gdc + _GDC.s + _GDCDATA.cnt) + 1 & 0xffff)) * 2, 0x100 | dat);
        }
        // TRACEOUT(("GDC-A %.2x", dat));
        gdc_work(Gdc_h.GDCWORK_SLAVE);
    }

    public static void gdc_oa4(int port, int dat) {
        if (((ldu8(Iocore.gdcs + _GDCS.disp) ^ dat) & 1) != 0) {
            st8(Iocore.gdcs + _GDCS.disp, dat & 1);
            st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
        }
    }

    public static void gdc_oa6(int port, int dat) {
        dat = dat & 1;
        if (ldu8(Iocore.gdcs + _GDCS.access) != dat) {
            st8(Iocore.gdcs + _GDCS.access, dat);
            st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) & ~(1 << Vram_h.VOPBIT_ACCESS));
            st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) | dat << Vram_h.VOPBIT_ACCESS);
            Cpumem.memm_vram(ld32(Vram.vramop + _VRAMOP.operate));
        }
    }

    public static int gdc_ia0(int port) {
        int ret = 0;
        int remain = 0;
        ret = 0x80 | ldu8(Iocore.gdc + _GDC.vsync) | ldu8(Iocore.gdc + _GDC.s_drawing);
        remain = Nevent.nevent_getremain(Nevent_h.NEVENT_FLAMES);
        if (remain >= 0) {
            if (Integer.compareUnsigned(Integer.remainderUnsigned(remain, ld32(Iocore.gdc + _GDC.rasterclock)), ld32(Iocore.gdc + _GDC.hsyncclock)) < 0) {
                ret = ret | 0x40;
            }
        }
        if (ldu8(Iocore.gdc + _GDC.s + _GDCDATA.snd) != 0) {
            ret = ret | 0x01;
        }
        if (ldu16(Iocore.gdc + _GDC.s + _GDCDATA.cnt) >= 32) {
            ret = ret | 0x02;
        }
        if (ldu16(Iocore.gdc + _GDC.s + _GDCDATA.cnt) == 0) {
            ret = ret | 0x04;
        } else {
            gdc_work(Gdc_h.GDCWORK_SLAVE);
        }
        // je
        // jne
        // クロックイベントの誤差修正
        if (ld32(Nevent.g_nevent + _NEVENT.item + _NEVENTITEM.clock) < ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock)) {
            ret = ret ^ 0x20;
        }
        return ret;
    }

    public static int gdc_ia2(int port) {
        if (ldu8(Iocore.gdc + _GDC.s + _GDCDATA.snd) != 0) {
            st8(Iocore.gdc + _GDC.s + _GDCDATA.snd, ldu8(Iocore.gdc + _GDC.s + _GDCDATA.snd) - 1 & 0xff);
            return ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + first(ldu8(Iocore.gdc + _GDC.s + _GDCDATA.ptr), st8(Iocore.gdc + _GDC.s + _GDCDATA.ptr, ldu8(Iocore.gdc + _GDC.s + _GDCDATA.ptr) + 1 & 0xff)));
        }
        return 0xff;
    }

    public static int gdc_ia4(int port) {
        return ldu8(Iocore.gdcs + _GDCS.disp);
    }

    public static int gdc_ia6(int port) {
        return ldu8(Iocore.gdcs + _GDCS.access);
    }

    /**
     * ---- I/O palette
     */
    public static void gdc_oa8(int port, int dat) {
        if ((ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256) + (1 << Gdc_h.GDCANALOG_16)) != 0) {
            st32(Iocore.gdc + _GDC.palnum, dat);
        } else {
            gdc_setdegpalpack(3, dat);
        }
    }

    public static void gdc_oaa(int port, int dat) {
        if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_256) != 0) {
            st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
            st8(Iocore.gdc + _GDC.anareg + (16 * 3 + ld32(Iocore.gdc + _GDC.palnum) * 4 + 0), dat);
        } else if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_16) != 0) {
            st8(Iocore.gdc + _GDC.anareg + (ld32(Iocore.gdc + _GDC.palnum) * 3 + 0), dat);
            gdc_setanalogpal(ld32(Iocore.gdc + _GDC.palnum) & 15, RGB32.p + RGB32_anon.g, dat);
        } else {
            gdc_setdegpalpack(1, dat);
        }
    }

    public static void gdc_oac(int port, int dat) {
        if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_256) != 0) {
            st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
            st8(Iocore.gdc + _GDC.anareg + (16 * 3 + ld32(Iocore.gdc + _GDC.palnum) * 4 + 1), dat);
        } else if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_16) != 0) {
            st8(Iocore.gdc + _GDC.anareg + (ld32(Iocore.gdc + _GDC.palnum) * 3 + 1), dat);
            gdc_setanalogpal(ld32(Iocore.gdc + _GDC.palnum) & 15, RGB32.p + RGB32_anon.r, dat);
        } else {
            gdc_setdegpalpack(2, dat);
        }
    }

    public static void gdc_oae(int port, int dat) {
        if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_256) != 0) {
            st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
            st8(Iocore.gdc + _GDC.anareg + (16 * 3 + ld32(Iocore.gdc + _GDC.palnum) * 4 + 2), dat);
        } else if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_16) != 0) {
            st8(Iocore.gdc + _GDC.anareg + (ld32(Iocore.gdc + _GDC.palnum) * 3 + 2), dat);
            gdc_setanalogpal(ld32(Iocore.gdc + _GDC.palnum) & 15, RGB32.p + RGB32_anon.b, dat);
        } else {
            gdc_setdegpalpack(0, dat);
        }
    }

    public static int gdc_ia8(int port) {
        if ((ld32(Iocore.gdc + _GDC.analog) & (1 << Gdc_h.GDCANALOG_256) + (1 << Gdc_h.GDCANALOG_16)) != 0) {
            return ld32(Iocore.gdc + _GDC.palnum) & 0xff;
        }
        return ldu8(Iocore.gdc + _GDC.degpal + 3);
    }

    public static int gdc_iaa(int port) {
        if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_256) != 0) {
            return ldu8(Iocore.gdc + _GDC.anareg + (16 * 3 + ld32(Iocore.gdc + _GDC.palnum) * 4 + 0));
        }
        if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_16) != 0) {
            return ldu8(Iocore.gdc + _GDC.anareg + (ld32(Iocore.gdc + _GDC.palnum) * 3 + 0));
        }
        return ldu8(Iocore.gdc + _GDC.degpal + 1);
    }

    public static int gdc_iac(int port) {
        if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_256) != 0) {
            return ldu8(Iocore.gdc + _GDC.anareg + (16 * 3 + ld32(Iocore.gdc + _GDC.palnum) * 4 + 1));
        }
        if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_16) != 0) {
            return ldu8(Iocore.gdc + _GDC.anareg + (ld32(Iocore.gdc + _GDC.palnum) * 3 + 1));
        }
        return ldu8(Iocore.gdc + _GDC.degpal + 2);
    }

    public static int gdc_iae(int port) {
        if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_256) != 0) {
            return ldu8(Iocore.gdc + _GDC.anareg + (16 * 3 + ld32(Iocore.gdc + _GDC.palnum) * 4 + 2));
        }
        if ((ld32(Iocore.gdc + _GDC.analog) & 1 << Gdc_h.GDCANALOG_16) != 0) {
            return ldu8(Iocore.gdc + _GDC.anareg + (ld32(Iocore.gdc + _GDC.palnum) * 3 + 2));
        }
        return ldu8(Iocore.gdc + _GDC.degpal);
    }

    public static void gdc_o9a0(int port, int dat) {
        st8(Iocore.gdc + _GDC.ff2, dat);
    }

    public static int gdc_i9a0(int port) {
        int ret = 0;
        ret = 0;
        switch (ldu8(Iocore.gdc + _GDC.ff2)) {
        case 0x00:
            ret = 0xff;
            break;
        case 0x01:
            ret = ldu8(Iocore.gdc + _GDC.mode1) >> 1 & 1;
            break;
        case 0x02:
            ret = ldu8(Iocore.gdc + _GDC.mode1) >> 4 & 1;
            break;
        case 0x03:
            ret = ldu8(Iocore.gdc + _GDC.mode1) >> 7 & 1;
            break;
        case 0x04:
            ret = ldu8(Iocore.gdc + _GDC.mode2) >> 0 & 1;
            break;
        case 0x05:
            ret = ldu8(Iocore.gdc + _GDC.display) >> Gdc_h.GDCDISP_PLAZMA & 1;
            break;
        case 0x07:
            ret = ldu8(Iocore.gdc + _GDC.mode2) >> 2 & 1;
            break;
        case 0x08:
            ret = ldu8(Iocore.gdc + _GDC.mode2) >> 3 & 1;
            break;
        case 0x09:
            ret = ldu8(Iocore.gdc + _GDC.clock) >> 0 & 1;
            break;
        case 0x0a:
            ret = ld32(Iocore.gdc + _GDC.analog) >> Gdc_h.GDCANALOG_256 & 1;
            break;
        case 0x0b:
            ret = 1;
            break;
        case 0x0d:
            ret = ld32(Iocore.gdc + _GDC.analog) >> Gdc_h.GDCANALOG_256E & 1;
            break;
        }
        ret = ret | ldu8(Iocore.gdc + _GDC.clock) & 2;
        return ret;
    }

    public static void gdc_o9a8(int port, int dat) {
        if (((ldu8(Iocore.gdc + _GDC.display) ^ dat << Gdc_h.GDCDISP_31) & 1 << Gdc_h.GDCDISP_31) != 0) {
            st8(Iocore.gdc + _GDC.display, ldu8(Iocore.gdc + _GDC.display) ^ 1 << Gdc_h.GDCDISP_31);
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_EXT);
        }
    }

    public static int gdc_i9a8(int port) {
        return ldu8(Iocore.gdc + _GDC.display) >> Gdc_h.GDCDISP_31 & 1;
    }

    public static void gdc_biosreset() {
        int i = 0;
        int j = 0;
        int tmp = 0;
        int pal = 0;
        if ((ldu8(Pccore.pccore + PCCORE.dipsw) & 0x01) == 0) {
            st8(Iocore.gdc + _GDC.mode1, 0x98);
            st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 9, 0x0f);
            st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 10, 0xc0);
            st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 11, 0x7b);
            Libc.memcpy(Iocore.gdc + _GDC.m + _GDCDATA.para, defsyncm24, 8);
            st8(Iocore.gdc + _GDC.s + _GDCDATA.para + 9, 1);
            Libc.memcpy(Iocore.gdc + _GDC.s + _GDCDATA.para, defsyncs24, 8);
        } else {
            st8(Iocore.gdc + _GDC.crt15khz, 3);
            st8(Iocore.gdc + _GDC.mode1, 0x80);
            st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 9, 0x07);
            st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 10, 0xc0);
            st8(Iocore.gdc + _GDC.m + _GDCDATA.para + 11, 0x3b);
            Libc.memcpy(Iocore.gdc + _GDC.m + _GDCDATA.para, defsyncm15, 8);
            Libc.memcpy(Iocore.gdc + _GDC.s + _GDCDATA.para, defsyncs15, 8);
        }
        if ((ldu8(Pccore.pccore + PCCORE.dipsw) & 0x80) != 0) {
            st8(Iocore.gdc + _GDC.s + _GDCDATA.para, 0x16);
        }
        gdc_vectreset(Iocore.gdc + _GDC.m);
        gdc_vectreset(Iocore.gdc + _GDC.s);
        st8(Iocore.gdc + _GDC.clock, 0);
        st8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH, 80);
        st8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH, 40);
        st8(Iocore.gdc + _GDC.bitac, 0xff);
        // vram bank
        st8(Iocore.gdcs + _GDCS.disp, 0);
        st8(Iocore.gdcs + _GDCS.access, 0);
        st32(Iocore.gdc + _GDC.analog, ld32(Iocore.gdc + _GDC.analog) & ~(1 << Gdc_h.GDCANALOG_16));
        st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
        st8(Iocore.gdc + _GDC.mode2, ldu8(Iocore.gdc + _GDC.mode2) & ~(1 << 0));
        st8(Iocore.gdc + _GDC.mode2, ldu8(Iocore.gdc + _GDC.mode2) & ~(1 << 2));
        st8(Iocore.gdc + _GDC.mode2, ldu8(Iocore.gdc + _GDC.mode2) & ~(1 << 3));
        st8(Iocore.gdcs + _GDCS.mode2, ldu8(Iocore.gdc + _GDC.mode2));
        st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) & ~(1 << Vram_h.VOPBIT_ACCESS));
        st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) & ~(1 << Vram_h.VOPBIT_EGC));
        st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) & ~(1 << Vram_h.VOPBIT_ANALOG));
        st32(Iocore.gdc + _GDC.analog, ld32(Iocore.gdc + _GDC.analog) & ~(1 << Gdc_h.GDCANALOG_256));
        st32(Vram.vramop + _VRAMOP.operate, ld32(Vram.vramop + _VRAMOP.operate) & ~(1 << Vram_h.VOPBIT_VGA));
        Cpumem.memm_vram(ld32(Vram.vramop + _VRAMOP.operate));
        // palette
        Libc.memcpy(Iocore.gdc + _GDC.degpal, defdegpal, 4);
        if ((ldu8(Iocore.gdc + _GDC.display) & 1 << Gdc_h.GDCDISP_ANALOG) != 0) {
            gdc_setanalogpalall(defanapal);
        }
        pal = Iocore.gdc + _GDC.anareg + 48;
        for (i = 0; Integer.compareUnsigned(i, 256) < 0; i += 8) {
            tmp = (i != 0 ? i - 4 : 0) & 0xff;
            st8(pal, tmp);
            st8(pal + 1, tmp);
            st8(pal + 2, tmp);
            pal += 4;
            for (j = 1; Integer.compareUnsigned(j, 8) < 0; j++) {
                st8(pal, (i + 7) * (j >>> 2 & 1) & 0xff);
                st8(pal + 1, (i + 7) * (j >>> 1 & 1) & 0xff);
                st8(pal + 2, (i + 7) * (j >>> 0 & 1) & 0xff);
                pal += 4;
            }
        }
        st8(Iocore.gdcs + _GDCS.textdisp, Gdc_h.GDCSCRN_ALLDRAW2 | Gdc_h.GDCSCRN_EXT);
        st8(Iocore.gdcs + _GDCS.grphdisp, Gdc_h.GDCSCRN_ALLDRAW2 | Gdc_h.GDCSCRN_EXT);
        st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
        st8(Pccore.pcstat + PCSTAT.screenupdate, ldu8(Pccore.pcstat + PCSTAT.screenupdate) | 2);
    }

    public static void gdc_reset(int pConfig) {
        Libc.memset(Iocore.gdc, 0, _GDC.SIZEOF);
        Libc.memset(Iocore.gdcs, 0, _GDCS.SIZEOF);
        {
            st8(Iocore.gdc + _GDC.display, ldu8(Iocore.gdc + _GDC.display) | 1 << Gdc_h.GDCDISP_ANALOG);
        }
        if ((ldu8(Pccore.pccore + PCCORE.dipsw) & 0x04) == 0) {
            // dipsw1-3 on
            st8(Iocore.gdc + _GDC.display, ldu8(Iocore.gdc + _GDC.display) | 1 << Gdc_h.GDCDISP_PLAZMA2);
        }
        gdc_biosreset();
    }

    public static void gdc_bind() {
        gdc_updateclock();
        Iocore.iocore_attachout(0x09a0, fp_gdc_o9a0);
        Iocore.iocore_attachinp(0x09a0, fp_gdc_i9a0);
        Iocore.iocore_attachout(0x09a8, fp_gdc_o9a8);
        Iocore.iocore_attachinp(0x09a8, fp_gdc_i9a8);
        Iocore.iocore_attachsysoutex(0x0060, 0x0cf1, gdco60, 8);
        Iocore.iocore_attachsysinpex(0x0060, 0x0cf1, gdci60, 8);
        Iocore.iocore_attachsysoutex(0x00a0, 0x0cf1, gdcoa0, 8);
        Iocore.iocore_attachsysinpex(0x00a0, 0x0cf1, gdcia0, 8);
    }
}

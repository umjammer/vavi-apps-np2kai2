// ported from np2kai: vram/scrnsave.c

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.common.Bmpdata;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.Png;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.struct.BMPDATA;
import vavi.apps.np2kai2.struct.BMPFILE;
import vavi.apps.np2kai2.struct.BMPINFO;
import vavi.apps.np2kai2.struct.BMPPAL;
import vavi.apps.np2kai2.struct.DSYNC;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.RGB32;
import vavi.apps.np2kai2.struct.RGB32_anon;
import vavi.apps.np2kai2.struct.SCRNDATA;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct.tagScrnSave;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * scrnsave.c
 */
@SuppressWarnings("unused")
public final class Scrnsave {

    private Scrnsave() {}

    public static final int fp_png_flush_func = fn((Fn.V_I) Scrnsave::png_flush_func);
    public static final int fp_png_write_func = fn((Fn.V_III) Scrnsave::png_write_func);
    public static final int fp_screenmix = fn((Fn.V_IIII) Scrnsave::screenmix);
    public static final int fp_screenmix2 = fn((Fn.V_IIII) Scrnsave::screenmix2);
    public static final int fp_screenmix3 = fn((Fn.V_IIII) Scrnsave::screenmix3);
    public static final int fp_screenmix4 = fn((Fn.V_IIII) Scrnsave::screenmix4);

    static final int s_0 = cstr("1.6.59");
    static final int s_1 = cstr("GIF87a");

    public static void screenmix(int dest, int src1, int src2, int normaldisp) {
        int x = 0;
        int y = 0;
        int i = 0;
        int vfDest = Sdraw.bVFEnable != 0 ? Videofilter.VideoFilter_GetDest(Videofilter.hVFMng1) : 0;
        int vfW = Sdraw.bVFEnable != 0 ? Videofilter.VideoFilter_GetWidth(Videofilter.hVFMng1) : 0;
        if (normaldisp != 0) {
            for (y = 0; y < Scrndraw_h.SURFACE_HEIGHT; y++) {
                for (x = 0; x < Scrndraw_h.SURFACE_WIDTH - 1; x++) {
                    i = y * Scrndraw_h.SURFACE_WIDTH + x;
                    st32(dest + i * 4, ldu8(src1 + (i + 1)));
                }
            }
            for (i = 0; i < Scrndraw_h.SURFACE_WIDTH * Scrndraw_h.SURFACE_HEIGHT; i++) {
                st32(dest + i * 4, ld32(dest + i * 4) + (ldu8(src2 + i) + Palettes_h.NP2PAL_GRPH));
            }
        } else {
            for (i = 0; i < Scrndraw_h.SURFACE_WIDTH * Scrndraw_h.SURFACE_HEIGHT; i++) {
                if (Sdraw.bVFEnable == 0) {
                    st32(dest + i * 4, ldu8(src1 + i) + ldu8(src2 + i) + Palettes_h.NP2PAL_GRPH);
                } else if (ldu8(src1 + i) != 0) {
                    st32(dest + i * 4, ldu8(src1 + i));
                } else {
                    st32(dest + i * 4, ld32(vfDest + (i / Scrndraw_h.SURFACE_WIDTH * vfW + i % Scrndraw_h.SURFACE_WIDTH) * 4));
                }
            }
        }
    }

    public static void screenmix2(int dest, int src1, int src2, int normaldisp) {
        int x = 0;
        int y = 0;
        int vfDest = Sdraw.bVFEnable != 0 ? Videofilter.VideoFilter_GetDest(Videofilter.hVFMng1) : 0;
        int vfW = Sdraw.bVFEnable != 0 ? Videofilter.VideoFilter_GetWidth(Videofilter.hVFMng1) : 0;
        if (normaldisp != 0) {
            for (y = 0; y < Scrndraw_h.SURFACE_HEIGHT / 2; y++) {
                for (x = 0; x < Scrndraw_h.SURFACE_WIDTH - 1; x++) {
                    st32(dest + x * 4, ldu8(src1 + (x + 1)) + ldu8(src2 + x) + Palettes_h.NP2PAL_GRPH);
                }
                st32(dest + 4092, ldu8(src2 + 1023) + Palettes_h.NP2PAL_GRPH);
                dest += 4096;
                src1 += Scrndraw_h.SURFACE_WIDTH;
                src2 += Scrndraw_h.SURFACE_WIDTH;
                for (x = 0; x < Scrndraw_h.SURFACE_WIDTH - 1; x++) {
                    st32(dest + x * 4, (ldu8(src1 + (x + 1)) >> 4) + Palettes_h.NP2PAL_TEXT);
                }
                st32(dest + 4092, Palettes_h.NP2PAL_TEXT);
                dest += 4096;
                src1 += Scrndraw_h.SURFACE_WIDTH;
                src2 += Scrndraw_h.SURFACE_WIDTH;
            }
        } else {
            for (y = 0; y < Scrndraw_h.SURFACE_HEIGHT / 2; y++) {
                for (x = 0; x < Scrndraw_h.SURFACE_WIDTH; x++) {
                    if (Sdraw.bVFEnable == 0) {
                        st32(dest + x * 4, ldu8(src1 + x) + ldu8(src2 + x) + Palettes_h.NP2PAL_GRPH);
                    } else if (ldu8(src1 + x) != 0) {
                        st32(dest + x * 4, ldu8(src1 + x));
                    } else {
                        st32(dest + x * 4, ld32(vfDest + (y * 2 * vfW + x) * 4));
                    }
                }
                dest += 4096;
                src1 += Scrndraw_h.SURFACE_WIDTH;
                src2 += Scrndraw_h.SURFACE_WIDTH;
                for (x = 0; x < Scrndraw_h.SURFACE_WIDTH; x++) {
                    st32(dest + x * 4, (ldu8(src1 + x) >> 4) + Palettes_h.NP2PAL_TEXT);
                }
                dest += 4096;
                src1 += Scrndraw_h.SURFACE_WIDTH;
                src2 += Scrndraw_h.SURFACE_WIDTH;
            }
        }
    }

    public static void screenmix3(int dest, int src1, int src2, int normaldisp) {
        int c = 0;
        int x = 0;
        int y = 0;
        int vfDest = Sdraw.bVFEnable != 0 ? Videofilter.VideoFilter_GetDest(Videofilter.hVFMng1) : 0;
        int vfW = Sdraw.bVFEnable != 0 ? Videofilter.VideoFilter_GetWidth(Videofilter.hVFMng1) : 0;
        if (normaldisp != 0) {
            for (y = 0; y < Scrndraw_h.SURFACE_HEIGHT / 2; y++) {
                // dest == src1, dest == src2 の時があるので…
                for (x = 0; x < Scrndraw_h.SURFACE_WIDTH - 1; x++) {
                    c = ldu8(src1 + (x + 1 + Scrndraw_h.SURFACE_WIDTH)) >> 4;
                    if (c == 0) {
                        c = ldu8(src2 + x) + Palettes_h.NP2PAL_SKIP;
                    }
                    st32(dest + (x + Scrndraw_h.SURFACE_WIDTH) * 4, c);
                    st32(dest + x * 4, ldu8(src1 + (x + 1)) + ldu8(src2 + x) + Palettes_h.NP2PAL_GRPH);
                }
                c = ldu8(src2 + 1023) + Palettes_h.NP2PAL_SKIP;
                st32(dest + 8188, c);
                st32(dest + 4092, ldu8(src2 + 1023) + Palettes_h.NP2PAL_GRPH);
                dest += 8192;
                src1 += 2048;
                src2 += 2048;
            }
        } else {
            for (y = 0; y < Scrndraw_h.SURFACE_HEIGHT / 2; y++) {
                // dest == src1, dest == src2 の時があるので…
                for (x = 0; x < Scrndraw_h.SURFACE_WIDTH; x++) {
                    c = ldu8(src1 + (x + Scrndraw_h.SURFACE_WIDTH)) >> 4;
                    if (c == 0) {
                        c = ldu8(src2 + x) + Palettes_h.NP2PAL_SKIP;
                    }
                    st32(dest + (x + Scrndraw_h.SURFACE_WIDTH) * 4, c);
                    if (Sdraw.bVFEnable == 0) {
                        st32(dest + x * 4, ldu8(src1 + x) + ldu8(src2 + x) + Palettes_h.NP2PAL_GRPH);
                    } else if (ldu8(src1 + x) != 0) {
                        st32(dest + x * 4, ldu8(src1 + x) + Palettes_h.NP2PAL_GRPH);
                    } else {
                        st32(dest + x * 4, ld32(vfDest + (y * 2 * vfW + x) * 4));
                    }
                }
                dest += 8192;
                src1 += 2048;
                src2 += 2048;
            }
        }
    }

    public static void screenmix4(int dest, int src1, int src2, int normaldisp) {
        int x = 0;
        int y = 0;
        int i = 0;
        int vfDest = Sdraw.bVFEnable != 0 ? Videofilter.VideoFilter_GetDest(Videofilter.hVFMng1) : 0;
        int vfW = Sdraw.bVFEnable != 0 ? Videofilter.VideoFilter_GetWidth(Videofilter.hVFMng1) : 0;
        if (normaldisp != 0) {
            for (y = 0; y < Scrndraw_h.SURFACE_HEIGHT; y++) {
                for (x = 0; x < Scrndraw_h.SURFACE_WIDTH; x++) {
                    i = y * Scrndraw_h.SURFACE_WIDTH + x;
                    if (x < Scrndraw_h.SURFACE_WIDTH - 1 && ldu8(src1 + (i + 1)) != 0) {
                        st32(dest + i * 4, (ldu8(src1 + (i + 1)) >> 4) + Palettes_h.NP2PAL_TEXTEX);
                    } else {
                        if (Sdraw.bVFEnable == 0) {
                            st32(dest + i * 4, ldu8(src2 + i) + Palettes_h.NP2PAL_GRPHEX);
                        } else {
                            st32(dest + i * 4, ld32(vfDest + (y * vfW + x) * 4));
                        }
                    }
                }
            }
        } else {
            for (i = 0; i < Scrndraw_h.SURFACE_WIDTH * Scrndraw_h.SURFACE_HEIGHT; i++) {
                if (ldu8(src1 + i) != 0) {
                    st32(dest + i * 4, (ldu8(src1 + i) >> 4) + Palettes_h.NP2PAL_TEXTEX);
                } else {
                    st32(dest + i * 4, ldu8(src2 + i) + Palettes_h.NP2PAL_GRPHEX);
                }
            }
        }
    }

    /**
     * Create
     * @return The handle of saver
     */
    public static int scrnsave_create() {
        final int fp = enter(5488);
        int width = 0;
        int height = 0;
        int sd = 0;
        int dat = 0;
        int scrnsize = 0;
        int datanull = 0;
        int datatext = 0;
        int datagrph = 0;
        int mix = 0;
        int s = 0;
        int pals = 0;
        final int remap = fp + 0;
        final int remapflag = fp + 1824;
        int x = 0;
        int y = 0;
        int col = 0;
        final int curpal = fp + 2280;
        int pos = 0;
        final int dirty = fp + 2284;
        int normaldisp = 0;
        L1: {
            normaldisp = 0;
            width = ld32(Dispsync.dsync + DSYNC.scrnxmax);
            height = ld32(Dispsync.dsync + DSYNC.scrnymax);
            if (width <= 0 || height <= 0) {
                break L1;
            }
            sd = Libc.malloc(SCRNDATA.SIZEOF);
            if (sd == 0) {
                break L1;
            }
            Libc.memset(sd, 0, SCRNDATA.SIZEOF);
            normaldisp = (ldu8(Pccore.np2cfg + NP2CFG.LCD_MODE) & 1) == 0 && (ldu8(Iocore.gdc + _GDC.display) & 7) < 3 ? 1 : 0;
            Libc.memset(dirty, 1, Scrndraw_h.SURFACE_HEIGHT);
            dat = sd + SCRNDATA.dat;
            scrnsize = Scrndraw_h.SURFACE_WIDTH * Scrndraw_h.SURFACE_HEIGHT;
            datanull = dat + scrnsize * (4 - 1);
            datatext = datanull;
            datagrph = datanull;
            if ((ldu8(Iocore.gdcs + _GDCS.textdisp) & 0x80) != 0) {
                datatext = Scrndraw.np2_tram;
            }
            if ((ldu8(Iocore.gdcs + _GDCS.grphdisp) & 0x80) != 0) {
                if ((ld32(Iocore.gdc + _GDC.analog) & 6) == 6) {
                    datagrph = Scrndraw.np2_vram;
                } else {
                    datagrph = Scrndraw.np2_vram + ldu8(Iocore.gdcs + _GDCS.disp) * 819200;
                }
            }
            if ((ld32(Iocore.gdc + _GDC.analog) & 2) != 0) {
                mix = fp_screenmix4;
            } else if ((ldu8(Iocore.gdc + _GDC.mode1) & 0x10) == 0) {
                mix = fp_screenmix;
            } else if (ldu8(Pccore.np2cfg + NP2CFG.skipline) == 0) {
                mix = fp_screenmix2;
            } else {
                mix = fp_screenmix3;
            }
            Sdraw.bVFEnable = Videofilter.VideoFilter_GetEnable(Videofilter.hVFMng1);
            if (Sdraw.bVFEnable != 0) {
                Videofilter.VideoFilter_Import98(Videofilter.hVFMng1, datagrph, dirty, (ld32(Iocore.gdc + _GDC.analog) & 2) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0);
                Videofilter.VideoFilter_Calc(Videofilter.hVFMng1);
            }
            Fn.V_IIII(mix).call(sd + SCRNDATA.dat, datatext, datagrph, normaldisp);
            st32(sd + SCRNDATA.width, width);
            st32(sd + SCRNDATA.height, height);
            st32(sd + SCRNDATA.pals, 16777216);
            st32(sd + SCRNDATA.type, Scrnsave_h.SCRNSAVE_24BIT);
            // パレット最適化
            leave(fp + 5488);
            return sd;
        }
        leave(fp + 5488);
        return 0;
    }

    /**
     * Destroy
     * @param[in] hdl The handle of saver
     */
    public static void scrnsave_destroy(int hdl) {
        if (hdl != 0) {
            Libc.free(hdl);
        }
    }

    /**
     * Get BPP
     * @param[in] hdl The handle of saver
     * @return bpp
     */
    public static int scrnsave_gettype(int hdl) {
        int ret = 0;
        if (hdl != 0) {
            ret = ld32(hdl + tagScrnSave.type);
        }
        return ret;
    }

    /**
     * ---- BMP
     */
    public static int scrnsave_writebmp(int hdl, int filename, int flag) {
        final int fp = enter(1104);
        int sd = 0;
        int fh = 0;
        final int bd = fp + 0;
        int type = 0;
        int palsize = 0;
        final int bf = fp + 12;
        int pos = 0;
        final int bi = fp + 28;
        final int palwork = fp + 68;
        int align = 0;
        int work = 0;
        int s = 0;
        int r = 0;
        int x = 0;
        final int curpal = fp + 1092;
        L3: {
            L2: {
                L1: {
                    if (hdl == 0) {
                        break L3;
                    }
                    sd = hdl;
                    fh = Dosio.file_create(filename);
                    if (fh == 0) {
                        break L3;
                    }
                    st32(bd + BMPDATA.width, ld32(sd + SCRNDATA.width));
                    st32(bd + BMPDATA.height, ld32(sd + SCRNDATA.height));
                    if (Integer.compareUnsigned(ld32(sd + SCRNDATA.pals), 2) <= 0) {
                        type = Scrnsave_h.SCRNSAVE_1BIT;
                        st32(bd + BMPDATA.bpp, 1);
                        palsize = 4 << 1;
                    } else if (Integer.compareUnsigned(ld32(sd + SCRNDATA.pals), 16) <= 0) {
                        type = Scrnsave_h.SCRNSAVE_4BIT;
                        st32(bd + BMPDATA.bpp, 4);
                        palsize = 4 << 4;
                    } else if (Integer.compareUnsigned(ld32(sd + SCRNDATA.pals), 256) <= 0) {
                        type = Scrnsave_h.SCRNSAVE_8BIT;
                        st32(bd + BMPDATA.bpp, 8);
                        palsize = 4 << 8;
                    } else {
                        type = Scrnsave_h.SCRNSAVE_24BIT;
                        st32(bd + BMPDATA.bpp, 24);
                        palsize = 0;
                    }
                    // Bitmap File
                    Libc.memset(bf, 0, BMPFILE.SIZEOF);
                    st8(bf + BMPFILE.bfType, 'B');
                    st8(bf + BMPFILE.bfType + 1, 'M');
                    pos = BMPFILE.SIZEOF + BMPINFO.SIZEOF + palsize;
                    st8(bf + BMPFILE.bfOffBits, pos & 0xff);
                    st8(bf + BMPFILE.bfOffBits + 1, pos >>> 8 & 0xff);
                    st8(bf + BMPFILE.bfOffBits + 2, pos >>> 16 & 0xff);
                    st8(bf + BMPFILE.bfOffBits + 3, pos >>> 24);
                    // Bitmap Info
                    Bmpdata.bmpdata_setinfo(bi, bd);
                    st8(bi + BMPINFO.biClrImportant, ld32(sd + SCRNDATA.pals) & 0xff);
                    st8(bi + BMPINFO.biClrImportant + 1, ld32(sd + SCRNDATA.pals) >>> 8 & 0xff);
                    st8(bi + BMPINFO.biClrImportant + 2, ld32(sd + SCRNDATA.pals) >>> 16 & 0xff);
                    st8(bi + BMPINFO.biClrImportant + 3, ld32(sd + SCRNDATA.pals) >>> 24);
                    align = Bmpdata.bmpdata_getalign(bi);
                    // Bitmap File (size)
                    st8(bf + BMPFILE.bfSize, BMPFILE.SIZEOF + BMPINFO.SIZEOF + palsize + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) & 0xff);
                    st8(bf + BMPFILE.bfSize + 1, BMPFILE.SIZEOF + BMPINFO.SIZEOF + palsize + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) >>> 8 & 0xff);
                    st8(bf + BMPFILE.bfSize + 2, BMPFILE.SIZEOF + BMPINFO.SIZEOF + palsize + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) >>> 16 & 0xff);
                    st8(bf + BMPFILE.bfSize + 3, BMPFILE.SIZEOF + BMPINFO.SIZEOF + palsize + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) >>> 24);
                    if (Dosio.file_write(fh, bf, BMPFILE.SIZEOF) != BMPFILE.SIZEOF) {
                        break L2;
                    }
                    if (Dosio.file_write(fh, bi, BMPINFO.SIZEOF) != BMPINFO.SIZEOF) {
                        break L2;
                    }
                    if (palsize != 0) {
                        Libc.memset(palwork, 0, palsize);
                        Libc.memcpy(palwork, sd + SCRNDATA.pal, ld32(sd + SCRNDATA.pals) * 4);
                        if (Dosio.file_write(fh, palwork, palsize) != palsize) {
                            break L2;
                        }
                    }
                    work = Libc.malloc(align);
                    if (work == 0) {
                        break L2;
                    }
                    Libc.memset(work, 0, align);
                    s = sd + SCRNDATA.dat + Scrndraw_h.SURFACE_WIDTH * ld32(bd + BMPDATA.height) * 4;
                    do {
                        s -= 4096;
                        switch (type) {
                        case Scrnsave_h.SCRNSAVE_1BIT:
                            Libc.memset(work, 0, align);
                            for (x = 0; x < ld32(bd + BMPDATA.width); x++) {
                                if (ld32(s + x * 4) != 0) {
                                    st8(work + (x >> 3), ldu8(work + (x >> 3)) | 0x80 >> (x & 7));
                                }
                            }
                            break;
                        case Scrnsave_h.SCRNSAVE_4BIT:
                            r = ld32(bd + BMPDATA.width) / 2;
                            for (x = 0; x < r; x++) {
                                st8(work + x, (ld32(s + (x * 2 + 0) * 4) << 4) + ld32(s + (x * 2 + 1) * 4) & 0xff);
                            }
                            if ((ld32(bd + BMPDATA.width) & 1) != 0) {
                                st8(work + x, ld32(s + (x * 2 + 0) * 4) << 4 & 0xff);
                            }
                            break;
                        case Scrnsave_h.SCRNSAVE_8BIT:
                            for (x = 0; x < ld32(bd + BMPDATA.width); x++) {
                                st8(work + x, ld32(s + x * 4) & 0xff);
                            }
                            break;
                        case Scrnsave_h.SCRNSAVE_24BIT:
                            for (x = 0; x < ld32(bd + BMPDATA.width); x++) {
                                if (Integer.compareUnsigned(ld32(s + x * 4), Palettes_h.NP2PAL_MAX) < 0) {
                                    st8(curpal + BMPPAL.rgb, ldu8(Palettes.np2_pal32 + ld32(s + x * 4) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                                    st8(curpal + BMPPAL.rgb + 1, ldu8(Palettes.np2_pal32 + ld32(s + x * 4) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                                    st8(curpal + BMPPAL.rgb + 2, ldu8(Palettes.np2_pal32 + ld32(s + x * 4) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                                } else {
                                    st32(curpal + BMPPAL.d, ld32(s + x * 4));
                                }
                                st8(work + (x * 3 + 0), ldu8(curpal + BMPPAL.rgb));
                                st8(work + (x * 3 + 1), ldu8(curpal + BMPPAL.rgb + 1));
                                st8(work + (x * 3 + 2), ldu8(curpal + BMPPAL.rgb + 2));
                            }
                            break;
                        }
                        if (Dosio.file_write(fh, work, align) != align) {
                            break L1;
                        }
                    } while (st32(bd + BMPDATA.height, ld32(bd + BMPDATA.height) - 1) != 0);
                    Dosio.file_close(fh);
                    Libc.free(work);
                    leave(fp + 1104);
                    return Common_h.SUCCESS;
                }
                Libc.free(work);
            }
            Dosio.file_close(fh);
            Dosio.file_delete(filename);
        }
        leave(fp + 1104);
        return Common_h.FAILURE;
    }

    public static int scrnsave_getbmp(int hdl, int lpbf, int lpbi, int lplppal, int lplppixels, int flag) {
        final int fp = enter(1104);
        int sd = 0;
        final int bd = fp + 0;
        int type = 0;
        int palsize = 0;
        final int bf = fp + 12;
        int pos = 0;
        final int bi = fp + 28;
        final int palwork = fp + 68;
        int align = 0;
        int work = 0;
        int s = 0;
        int r = 0;
        int x = 0;
        final int curpal = fp + 1092;
        int dstpix = 0;
        L1: {
            if (hdl == 0) {
                break L1;
            }
            sd = hdl;
            st32(bd + BMPDATA.width, ld32(sd + SCRNDATA.width));
            st32(bd + BMPDATA.height, ld32(sd + SCRNDATA.height));
            if (Integer.compareUnsigned(ld32(sd + SCRNDATA.pals), 2) <= 0) {
                type = Scrnsave_h.SCRNSAVE_1BIT;
                st32(bd + BMPDATA.bpp, 1);
                palsize = 4 << 1;
            } else if (Integer.compareUnsigned(ld32(sd + SCRNDATA.pals), 16) <= 0) {
                type = Scrnsave_h.SCRNSAVE_4BIT;
                st32(bd + BMPDATA.bpp, 4);
                palsize = 4 << 4;
            } else if (Integer.compareUnsigned(ld32(sd + SCRNDATA.pals), 256) <= 0) {
                type = Scrnsave_h.SCRNSAVE_8BIT;
                st32(bd + BMPDATA.bpp, 8);
                palsize = 4 << 8;
            } else {
                type = Scrnsave_h.SCRNSAVE_24BIT;
                st32(bd + BMPDATA.bpp, 24);
                palsize = 0;
            }
            // Bitmap File
            Libc.memset(bf, 0, BMPFILE.SIZEOF);
            st8(bf + BMPFILE.bfType, 'B');
            st8(bf + BMPFILE.bfType + 1, 'M');
            pos = BMPFILE.SIZEOF + BMPINFO.SIZEOF + palsize;
            st8(bf + BMPFILE.bfOffBits, pos & 0xff);
            st8(bf + BMPFILE.bfOffBits + 1, pos >>> 8 & 0xff);
            st8(bf + BMPFILE.bfOffBits + 2, pos >>> 16 & 0xff);
            st8(bf + BMPFILE.bfOffBits + 3, pos >>> 24);
            // Bitmap Info
            Bmpdata.bmpdata_setinfo(bi, bd);
            st8(bi + BMPINFO.biClrImportant, ld32(sd + SCRNDATA.pals) & 0xff);
            st8(bi + BMPINFO.biClrImportant + 1, ld32(sd + SCRNDATA.pals) >>> 8 & 0xff);
            st8(bi + BMPINFO.biClrImportant + 2, ld32(sd + SCRNDATA.pals) >>> 16 & 0xff);
            st8(bi + BMPINFO.biClrImportant + 3, ld32(sd + SCRNDATA.pals) >>> 24);
            align = Bmpdata.bmpdata_getalign(bi);
            Libc.memcpy(lpbi, bi, BMPINFO.SIZEOF);
            st32(lplppal, Libc.malloc(palsize));
            if (palsize != 0) {
                Libc.memset(palwork, 0, palsize);
                Libc.memcpy(palwork, sd + SCRNDATA.pal, ld32(sd + SCRNDATA.pals) * 4);
                Libc.memcpy(ld32(lplppal), palwork, palsize);
            }
            // Bitmap File (size)
            st8(bf + BMPFILE.bfSize, BMPFILE.SIZEOF + BMPINFO.SIZEOF + palsize + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) & 0xff);
            st8(bf + BMPFILE.bfSize + 1, BMPFILE.SIZEOF + BMPINFO.SIZEOF + palsize + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) >>> 8 & 0xff);
            st8(bf + BMPFILE.bfSize + 2, BMPFILE.SIZEOF + BMPINFO.SIZEOF + palsize + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) >>> 16 & 0xff);
            st8(bf + BMPFILE.bfSize + 3, BMPFILE.SIZEOF + BMPINFO.SIZEOF + palsize + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) >>> 24);
            Libc.memcpy(lpbf, bf, BMPFILE.SIZEOF);
            work = Libc.malloc(align);
            if (work == 0) {
                break L1;
            }
            Libc.memset(work, 0, align);
            st32(lplppixels, Libc.malloc(Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height)));
            dstpix = ld32(lplppixels);
            s = sd + SCRNDATA.dat + Scrndraw_h.SURFACE_WIDTH * ld32(bd + BMPDATA.height) * 4;
            do {
                s -= 4096;
                switch (type) {
                case Scrnsave_h.SCRNSAVE_1BIT:
                    Libc.memset(work, 0, align);
                    for (x = 0; x < ld32(bd + BMPDATA.width); x++) {
                        if (ld32(s + x * 4) != 0) {
                            st8(work + (x >> 3), ldu8(work + (x >> 3)) | 0x80 >> (x & 7));
                        }
                    }
                    break;
                case Scrnsave_h.SCRNSAVE_4BIT:
                    r = ld32(bd + BMPDATA.width) / 2;
                    for (x = 0; x < r; x++) {
                        st8(work + x, (ld32(s + (x * 2 + 0) * 4) << 4) + ld32(s + (x * 2 + 1) * 4) & 0xff);
                    }
                    if ((ld32(bd + BMPDATA.width) & 1) != 0) {
                        st8(work + x, ld32(s + (x * 2 + 0) * 4) << 4 & 0xff);
                    }
                    break;
                case Scrnsave_h.SCRNSAVE_8BIT:
                    for (x = 0; x < ld32(bd + BMPDATA.width); x++) {
                        st8(work + x, ld32(s + x * 4) & 0xff);
                    }
                    break;
                case Scrnsave_h.SCRNSAVE_24BIT:
                    for (x = 0; x < ld32(bd + BMPDATA.width); x++) {
                        st32(curpal + BMPPAL.d, ld32(sd + SCRNDATA.pal + ld32(s + x * 4) * BMPPAL.SIZEOF + BMPPAL.d));
                        st8(work + (x * 3 + 0), ldu8(curpal + BMPPAL.rgb));
                        st8(work + (x * 3 + 1), ldu8(curpal + BMPPAL.rgb + 1));
                        st8(work + (x * 3 + 2), ldu8(curpal + BMPPAL.rgb + 2));
                    }
                    break;
                }
                Libc.memcpy(dstpix, work, align);
                dstpix += align;
            } while (st32(bd + BMPDATA.height, ld32(bd + BMPDATA.height) - 1) != 0);
            Libc.free(work);
            leave(fp + 1104);
            return Common_h.SUCCESS;
        }
        // sswb_err3:
        // _MFREE(work);
        leave(fp + 1104);
        return Common_h.FAILURE;
    }

    public static void png_write_func(int png_ptr, int data, int length) {
        int fh = Png.png_get_io_ptr(png_ptr);
        Dosio.file_write(fh, data, length);
    }

    public static void png_flush_func(int png_ptr) {
    }

    public static int scrnsave_writepng(int hdl, int filename, int flag) {
        final int fp = enter(16);
        int sd = 0;
        int fh = 0;
        final int png_ptr_p = fp + 0;
        final int info_ptr_p = fp + 4;
        int s = 0;
        int y = 0;
        int row_pointer = 0;
        final int curpal = fp + 8;
        int x = 0;
        L2: {
            L1: {
                st32(png_ptr_p, 0);
                st32(info_ptr_p, 0);
                row_pointer = 0;
                if (hdl == 0) {
                    leave(fp + 16);
                    return Common_h.FAILURE;
                }
                sd = hdl;
                fh = Dosio.file_create(filename);
                if (fh == 0) {
                    leave(fp + 16);
                    return Common_h.FAILURE;
                }
                st32(png_ptr_p, Png.png_create_write_struct(s_0, 0, 0, 0));
                if (ld32(png_ptr_p) == 0) {
                    break L2;
                }
                st32(info_ptr_p, Png.png_create_info_struct(ld32(png_ptr_p)));
                if (ld32(info_ptr_p) == 0) {
                    break L1;
                }
                if (0 != 0) {
                    break L1;
                }
                Png.png_set_write_fn(ld32(png_ptr_p), fh, fp_png_write_func, fp_png_flush_func);
                Png.png_set_IHDR(ld32(png_ptr_p), ld32(info_ptr_p), ld32(sd + SCRNDATA.width), ld32(sd + SCRNDATA.height), 8, 2, 0, 0, 0);
                Png.png_write_info(ld32(png_ptr_p), ld32(info_ptr_p));
                row_pointer = Libc.malloc(ld32(sd + SCRNDATA.width) * 3);
                if (row_pointer == 0) {
                    break L1;
                }
                s = sd + SCRNDATA.dat;
                for (y = 0; y < ld32(sd + SCRNDATA.height); y++) {
                    for (x = 0; x < ld32(sd + SCRNDATA.width); x++) {
                        // s[x] may be either a palette index (when VideoFilter is
                        // inactive or in normaldisp mode) or a raw 32-bit BGR color
                        // (when VideoFilter wrote directly). Distinguish by range.
                        if (Integer.compareUnsigned(ld32(s + x * 4), Palettes_h.NP2PAL_MAX) < 0) {
                            st8(curpal + BMPPAL.rgb, ldu8(Palettes.np2_pal32 + ld32(s + x * 4) * RGB32.SIZEOF + RGB32.p + RGB32_anon.b));
                            st8(curpal + BMPPAL.rgb + 1, ldu8(Palettes.np2_pal32 + ld32(s + x * 4) * RGB32.SIZEOF + RGB32.p + RGB32_anon.g));
                            st8(curpal + BMPPAL.rgb + 2, ldu8(Palettes.np2_pal32 + ld32(s + x * 4) * RGB32.SIZEOF + RGB32.p + RGB32_anon.r));
                        } else {
                            st32(curpal + BMPPAL.d, ld32(s + x * 4));
                        }
                        st8(row_pointer + (x * 3 + 0), ldu8(curpal + BMPPAL.rgb + 2));
                        // R
                        st8(row_pointer + (x * 3 + 1), ldu8(curpal + BMPPAL.rgb + 1));
                        // G
                        st8(row_pointer + (x * 3 + 2), ldu8(curpal + BMPPAL.rgb));
                    }
                    Png.png_write_row(ld32(png_ptr_p), row_pointer);
                    s += 4096;
                }
                Libc.free(row_pointer);
                Png.png_write_end(ld32(png_ptr_p), 0);
                Png.png_destroy_write_struct(png_ptr_p, info_ptr_p);
                Dosio.file_close(fh);
                leave(fp + 16);
                return Common_h.SUCCESS;
            }
            if (row_pointer != 0) {
                Libc.free(row_pointer);
                row_pointer = 0;
            }
            Png.png_destroy_write_struct(png_ptr_p, info_ptr_p);
        }
        Dosio.file_close(fh);
        Dosio.file_delete(filename);
        leave(fp + 16);
        return Common_h.FAILURE;
    }

    public static int scrnsave_writegif(int hdl, int filename, int flag) {
        final int fp = enter(784);
        int sd = 0;
        int bpp = 0;
        int hash_code = 0;
        int hash_data = 0;
        int fh = 0;
        int r = 0;
        int s = 0;
        int codeclear = 0;
        int codeeoi = 0;
        int codefree = 0;
        int codemax = 0;
        int bits = 0;
        int bitcount = 0;
        int bitdata = 0;
        int bitdatas = 0;
        final int bitbuf = fp + 0;
        int x = 0;
        int y = 0;
        int b = 0;
        int c = 0;
        int i = 0;
        int disp = 0;
        L4: {
            L3: {
                L2: {
                    L1: {
                        if (hdl == 0) {
                            break L4;
                        }
                        sd = hdl;
                        bpp = 1;
                        while (Integer.compareUnsigned(ld32(sd + SCRNDATA.pals), 1 << bpp) > 0) {
                            bpp++;
                        }
                        if (Integer.compareUnsigned(bpp, 8) > 0) {
                            break L4;
                        }
                        hash_code = Libc.malloc(5003 * 4);
                        if (hash_code == 0) {
                            break L4;
                        }
                        hash_data = Libc.malloc(5003 * 4);
                        if (hash_data == 0) {
                            break L3;
                        }
                        fh = Dosio.file_create(filename);
                        if (fh == 0) {
                            break L2;
                        }
                        Libc.memcpy(bitbuf, s_1, 6);
                        st8(bitbuf + 6, ld32(sd + SCRNDATA.width) & 0xff);
                        st8(bitbuf + 6 + 1, ld32(sd + SCRNDATA.width) >> 8 & 0xff);
                        st8(bitbuf + 8, ld32(sd + SCRNDATA.height) & 0xff);
                        st8(bitbuf + 8 + 1, ld32(sd + SCRNDATA.height) >> 8 & 0xff);
                        if (Dosio.file_write(fh, bitbuf, 10) != 10) {
                            break L1;
                        }
                        Libc.memset(bitbuf, 0, 771);
                        st8(bitbuf, 0x80 + (8 - 1 << 4) + (bpp - 1) & 0xff);
                        // bitbuf[1] = 0;									// background
                        // bitbuf[2] = 0;									// reserved
                        for (r = 0; Integer.compareUnsigned(r, ld32(sd + SCRNDATA.pals)) < 0; r++) {
                            st8(bitbuf + (r * 3 + 3), ldu8(sd + SCRNDATA.pal + r * BMPPAL.SIZEOF + BMPPAL.rgb + 2));
                            // R
                            st8(bitbuf + (r * 3 + 4), ldu8(sd + SCRNDATA.pal + r * BMPPAL.SIZEOF + BMPPAL.rgb + 1));
                            // G
                            st8(bitbuf + (r * 3 + 5), ldu8(sd + SCRNDATA.pal + r * BMPPAL.SIZEOF + BMPPAL.rgb));
                        }
                        r = (1 << bpp) * 3 + 3;
                        if (Dosio.file_write(fh, bitbuf, r) != r) {
                            break L1;
                        }
                        st8(bitbuf, 0x2c);
                        // separator
                        st8(bitbuf + 1, 0);
                        st8(bitbuf + 1 + 1, 0 >> 8);
                        // sx
                        st8(bitbuf + 3, 0);
                        st8(bitbuf + 3 + 1, 0 >> 8);
                        // sy
                        st8(bitbuf + 5, ld32(sd + SCRNDATA.width) & 0xff);
                        st8(bitbuf + 5 + 1, ld32(sd + SCRNDATA.width) >> 8 & 0xff);
                        // cx
                        st8(bitbuf + 7, ld32(sd + SCRNDATA.height) & 0xff);
                        st8(bitbuf + 7 + 1, ld32(sd + SCRNDATA.height) >> 8 & 0xff);
                        // cy
                        st8(bitbuf + 9, 0);
                        // noninterlace
                        bpp = Integer.compareUnsigned(bpp, 2) > 0 ? bpp : 2;
                        st8(bitbuf + 10, bpp & 0xff);
                        if (Dosio.file_write(fh, bitbuf, 11) != 11) {
                            break L1;
                        }
                        codeclear = 1 << bpp;
                        codeeoi = codeclear + 1;
                        codefree = codeclear + 2;
                        codemax = (codeclear << 1) - 1;
                        bits = 0;
                        bitdata = 0;
                        bitdatas = 0;
                        bitcount = bpp + 1 & 0xff;
                        {
                            bitdata |= codeclear << bits;
                            bits = bits + bitcount & 0xff;
                            while (bits >= 8) {
                                st8(bitbuf + ++bitdatas, bitdata & 0xff);
                                if (Integer.compareUnsigned(bitdatas, 255) >= 0) {
                                    st8(bitbuf, bitdatas & 0xff);
                                    r = 1 + bitdatas;
                                    if (Dosio.file_write(fh, bitbuf, r) != r) {
                                        break L1;
                                    }
                                    bitdatas = 0;
                                }
                                bitdata >>>= 8;
                                bits = bits - 8 & 0xff;
                            }
                        }
                        Libc.memset(hash_code, 0, 5003 * 4);
                        x = 0;
                        y = 0;
                        s = sd + SCRNDATA.dat;
                        b = ld32(s + x++ * 4);
                        do {
                            while (x < ld32(sd + SCRNDATA.width)) {
                                c = ld32(s + x++ * 4);
                                i = (c << 12 - 8) + b;
                                c = (c << 16) + b;
                                if (i >= 5003) {
                                    i -= 5003;
                                }
                                disp = i != 0 ? i - 5003 : -1;
                                while (true) {
                                    if (ld32(hash_code + i * 4) == 0) {
                                        {
                                            bitdata |= b << bits;
                                            bits = bits + bitcount & 0xff;
                                            while (bits >= 8) {
                                                st8(bitbuf + ++bitdatas, bitdata & 0xff);
                                                if (Integer.compareUnsigned(bitdatas, 255) >= 0) {
                                                    st8(bitbuf, bitdatas & 0xff);
                                                    r = 1 + bitdatas;
                                                    if (Dosio.file_write(fh, bitbuf, r) != r) {
                                                        break L1;
                                                    }
                                                    bitdatas = 0;
                                                }
                                                bitdata >>>= 8;
                                                bits = bits - 8 & 0xff;
                                            }
                                        }
                                        {
                                            if (Integer.compareUnsigned(codefree, codemax) > 0) {
                                                bitcount = bitcount + 1 & 0xff;
                                                if (bitcount < 12) {
                                                    codemax = (codemax << 1) + 1;
                                                } else {
                                                    codemax = 1 << 12;
                                                }
                                            }
                                        }
                                        if (Integer.compareUnsigned(codefree, 1 << 12) < 0) {
                                            st32(hash_code + i * 4, codefree++);
                                            st32(hash_data + i * 4, c);
                                        } else {
                                            Libc.memset(hash_code, 0, 5003 * 4);
                                            {
                                                bitdata |= codeclear << bits;
                                                bits = bits + bitcount & 0xff;
                                                while (bits >= 8) {
                                                    st8(bitbuf + ++bitdatas, bitdata & 0xff);
                                                    if (Integer.compareUnsigned(bitdatas, 255) >= 0) {
                                                        st8(bitbuf, bitdatas & 0xff);
                                                        r = 1 + bitdatas;
                                                        if (Dosio.file_write(fh, bitbuf, r) != r) {
                                                            break L1;
                                                        }
                                                        bitdatas = 0;
                                                    }
                                                    bitdata >>>= 8;
                                                    bits = bits - 8 & 0xff;
                                                }
                                            }
                                            codefree = codeclear + 2;
                                            codemax = (codeclear << 1) - 1;
                                            bitcount = bpp + 1 & 0xff;
                                        }
                                        b = c >>> 16;
                                        break;
                                    } else if (ld32(hash_data + i * 4) == c) {
                                        b = ld32(hash_code + i * 4);
                                        break;
                                    } else {
                                        i += disp;
                                        if (i < 0) {
                                            i += 5003;
                                        }
                                    }
                                }
                            }
                            x = 0;
                            s += 4096;
                            y++;
                        } while (y < ld32(sd + SCRNDATA.height));
                        {
                            bitdata |= b << bits;
                            bits = bits + bitcount & 0xff;
                            while (bits >= 8) {
                                st8(bitbuf + ++bitdatas, bitdata & 0xff);
                                if (Integer.compareUnsigned(bitdatas, 255) >= 0) {
                                    st8(bitbuf, bitdatas & 0xff);
                                    r = 1 + bitdatas;
                                    if (Dosio.file_write(fh, bitbuf, r) != r) {
                                        break L1;
                                    }
                                    bitdatas = 0;
                                }
                                bitdata >>>= 8;
                                bits = bits - 8 & 0xff;
                            }
                        }
                        {
                            if (Integer.compareUnsigned(codefree, codemax) > 0) {
                                bitcount = bitcount + 1 & 0xff;
                                if (bitcount < 12) {
                                    codemax = (codemax << 1) + 1;
                                } else {
                                    codemax = 1 << 12;
                                }
                            }
                        }
                        {
                            bitdata |= codeeoi << bits;
                            bits = bits + bitcount & 0xff;
                            while (bits >= 8) {
                                st8(bitbuf + ++bitdatas, bitdata & 0xff);
                                if (Integer.compareUnsigned(bitdatas, 255) >= 0) {
                                    st8(bitbuf, bitdatas & 0xff);
                                    r = 1 + bitdatas;
                                    if (Dosio.file_write(fh, bitbuf, r) != r) {
                                        break L1;
                                    }
                                    bitdatas = 0;
                                }
                                bitdata >>>= 8;
                                bits = bits - 8 & 0xff;
                            }
                        }
                        {
                            if (bits != 0) {
                                st8(bitbuf + ++bitdatas, bitdata & 0xff);
                            }
                            if (bitdatas != 0) {
                                st8(bitbuf, bitdatas & 0xff);
                                r = 1 + bitdatas;
                                if (Dosio.file_write(fh, bitbuf, r) != r) {
                                    break L1;
                                }
                            }
                        }
                        st8(bitbuf, 0);
                        if (Dosio.file_write(fh, bitbuf, 1) != 1) {
                            break L1;
                        }
                        st8(bitbuf, 0x3b);
                        // terminator
                        if (Dosio.file_write(fh, bitbuf, 1) != 1) {
                            break L1;
                        }
                        Dosio.file_close(fh);
                        Libc.free(hash_data);
                        Libc.free(hash_code);
                        leave(fp + 784);
                        return Common_h.SUCCESS;
                    }
                    Dosio.file_close(fh);
                    Dosio.file_delete(filename);
                }
                Libc.free(hash_data);
            }
            Libc.free(hash_code);
        }
        leave(fp + 784);
        return Common_h.FAILURE;
    }
}

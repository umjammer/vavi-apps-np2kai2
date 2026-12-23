// ported from np2kai: vram/maketgrp.c

package vavi.apps.np2kai2.vram;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.io.Gdc_cmd_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.DSYNC;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._CRTC;
import vavi.apps.np2kai2.struct._CRTC_anon;
import vavi.apps.np2kai2.struct._GDC;
import vavi.apps.np2kai2.struct._GDCDATA;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * maketgrp.c
 */
@SuppressWarnings("unused")
public final class Maketgrp {

    private Maketgrp() {}

    public static void maketextgrph(int plane, int text_renewal, int grph_renewal) {
        final int fp = enter(1152);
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
        int m_pitch = 0;
        int esi = 0;
        int m_scr = 0;
        int m_scrp = 0;
        int s_pitch = 0;
        int ebp = 0;
        int s_scr = 0;
        int s_scrp = 0;
        int s_scrpmask = 0;
        int GRPH_LR = 0;
        int GRPH_LRcnt = 0;
        int ppage = 0;
        int gbit = 0;
        int ymax = 0;
        int q = 0;
        int wait1 = 0;
        int TEXT_LRcnt = 0;
        int reloadline = 0;
        int new_flag = 0;
        int linecnt = 0;
        int y = 0;
        int edi = 0;
        int x = 0;
        int i = 0;
        final int color = fp + 0;
        final int bit = fp + 128;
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
        m_pitch = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH) & 0xfe;
        esi = (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 1) << 8) & 0x0fff;
        m_scr = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2 + 1) << 8;
        m_scr = (m_scr & 0x3fff) >> 4;
        m_scrp = 0;
        s_pitch = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH);
        if ((ldu8(Iocore.gdc + _GDC.clock) & 0x80) == 0) {
            s_pitch <<= 1;
        }
        s_pitch &= 0xfe;
        ebp = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 1) << 8;
        ebp = ebp << 1 & 0x7fff;
        s_scr = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2 + 1) << 8;
        s_scr = (s_scr & 0x3fff) >> 4;
        s_scrp = 0;
        s_scrpmask = ldu8(Pccore.np2cfg + NP2CFG.uPD72020) != 0 ? 0x4 : 0xc;
        GRPH_LR = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM) & 0x1f;
        GRPH_LRcnt = GRPH_LR;
        // グラフのほーが上…
        if (Integer.compareUnsigned(ld32(Dispsync.dsync + DSYNC.text_vbp), ld32(Dispsync.dsync + DSYNC.grph_vbp)) > 0) {
            int remain = 0;
            remain = ld32(Dispsync.dsync + DSYNC.text_vbp) - ld32(Dispsync.dsync + DSYNC.grph_vbp);
            do {
                if (GRPH_LRcnt == 0) {
                    GRPH_LRcnt = GRPH_LR;
                    s_scr--;
                    if (s_scr == 0) {
                        s_scrp = s_scrp + 4 & s_scrpmask;
                        ebp = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 1) << 8;
                        ebp = ebp << 1 & 0x7fff;
                        s_scr = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 2 + 1) << 8;
                        s_scr = (s_scr & 0x3fff) >> 4;
                    } else {
                        ebp = ebp + s_pitch & 0x7fff;
                    }
                } else {
                    GRPH_LRcnt = GRPH_LRcnt - 1 & 0xff;
                }
            } while (--remain != 0);
        }
        ppage = plane != 0 ? 0x100000 : 0;
        gbit = 0x01010101 << plane;
        ymax = Integer.compareUnsigned(ld32(Dispsync.dsync + DSYNC.textymax), ld32(Dispsync.dsync + DSYNC.grphymax)) < 0 ? ld32(Dispsync.dsync + DSYNC.textymax) : ld32(Dispsync.dsync + DSYNC.grphymax);
        q = Scrndraw.np2_vram + plane * 819200 + ld32(Dispsync.dsync + DSYNC.textvad);
        wait1 = 0;
        TEXT_LRcnt = 0;
        reloadline = 1 == 0 ? 1 : 0;
        new_flag = 0;
        linecnt = 0;
        for (y = ld32(Dispsync.dsync + DSYNC.text_vbp); Integer.compareUnsigned(y, ymax) < 0; ) {
            if (wait1 == 0) {
                if (first(TEXT_LRcnt, TEXT_LRcnt = TEXT_LRcnt - 1 & 0xff) == 0) {
                    TEXT_LRcnt = TEXT_LR;
                    reloadline = 1 == 1 ? 1 : 0;
                }
            } else {
                wait1 = wait1 - 1 & 0xff;
            }
            if (reloadline != 0) {
                reloadline = 1 == 0 ? 1 : 0;
                new_flag = text_renewal;
                if (new_flag == 0) {
                    edi = esi;
                    for (x = 0; Integer.compareUnsigned(x, Maketext_h.TEXTXMAX) < 0; x++) {
                        if ((ldu8(Vram.tramupdate + edi) & 2) != 0) {
                            new_flag = 1;
                            break;
                        }
                        edi = edi + 1 & 0x0fff;
                    }
                }
                edi = esi;
                for (x = 0; Integer.compareUnsigned(x, Maketext_h.TEXTXMAX) < 0; x++) {
                    // width80
                    st8(color + x, (ldu8(Cpumem.mem + (0xa2000 + edi * 2)) & Maketext_h.TEXTATR_RGB) >> 5);
                    edi = edi + 1 & 0x0fff;
                }
                esi = esi + m_pitch & 0x0fff;
            }
            if (TEXT_SDR == 0 && nowline >= topline + ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl)) {
                nowline = topline;
                TEXT_SDR--;
                wait1 = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl);
            }
            if (wait2 == 0) {
                int grph_new = 0;
                grph_new = 0;
                if (Integer.compareUnsigned(y, ld32(Dispsync.dsync + DSYNC.grph_vbp)) >= 0) {
                    grph_new = new_flag | grph_renewal;
                    if (grph_new == 0) {
                        int vc = ebp;
                        for (x = 0; Integer.compareUnsigned(x, Maketext_h.TEXTXMAX) < 0; x++) {
                            if ((ldu8(Vram.vramupdate + vc) & (gbit & 0xff)) != 0) {
                                grph_new = 1;
                                break;
                            }
                            vc = vc + 1 & 0x7fff;
                        }
                    }
                }
                if (grph_new != 0) {
                    int vc = ebp + ppage;
                    int p = 0;
                    int d = 0;
                    int xdot = 0;
                    p = bit;
                    for (x = 0; Integer.compareUnsigned(x, Maketext_h.TEXTXMAX) < 0; x++) {
                        {
                            int dat = 0;
                            int l32 = 0;
                            int r32 = 0;
                            dat = ldu8(Cpumem.mem + (vc + 0x0a8000));
                            l32 = ld32(Makegrph.grph_table + (dat * 2 + 0 * 0x200 + 0) * 4);
                            r32 = ld32(Makegrph.grph_table + (dat * 2 + 0 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x0b0000));
                            l32 += ld32(Makegrph.grph_table + (dat * 2 + 1 * 0x200 + 0) * 4);
                            r32 += ld32(Makegrph.grph_table + (dat * 2 + 1 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x0b8000));
                            l32 += ld32(Makegrph.grph_table + (dat * 2 + 2 * 0x200 + 0) * 4);
                            r32 += ld32(Makegrph.grph_table + (dat * 2 + 2 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x0e0000));
                            l32 += ld32(Makegrph.grph_table + (dat * 2 + 3 * 0x200 + 0) * 4);
                            r32 += ld32(Makegrph.grph_table + (dat * 2 + 3 * 0x200 + 1) * 4);
                            st32(p, l32);
                            st32(p + 4, r32);
                        }
                        p += 8;
                        vc = vc + 1 & (0x100000 | 0x7fff);
                    }
                    d = bit;
                    Libc.memset(q, 0, Maketext_h.TEXTXMAX * 8);
                    // width80
                    xdot = 8 - ld32(Dispsync.dsync + DSYNC.scrnxextend);
                    for (x = 0; Integer.compareUnsigned(x, Maketext_h.TEXTXMAX) < 0; x++) {
                        do {
                            if (ldu8(Palettes.pal_monotable + ldu8(d++)) != 0) {
                                st8(q, ldu8(color + x));
                            }
                            q++;
                        } while (--xdot != 0);
                        xdot = 8;
                    }
                    q += ld32(Dispsync.dsync + DSYNC.scrnxextend);
                    st8(Scrndraw.renewal_line + y, ldu8(Scrndraw.renewal_line + y) | gbit & 0xff);
                } else {
                    q += 1024;
                }
                y++;
                m_scr--;
                if (m_scr == 0) {
                    m_scrp = m_scrp + 4 & 0x0c;
                    esi = (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + m_scrp) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + m_scrp + 1) << 8) & 0x0fff;
                    m_scr = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + m_scrp + 2) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + m_scrp + 2 + 1) << 8;
                    m_scr = (m_scr & 0x3fff) >> 4;
                    reloadline = 1 == 1 ? 1 : 0;
                }
                if (GRPH_LRcnt == 0) {
                    GRPH_LRcnt = GRPH_LR;
                    s_scr--;
                    if (s_scr == 0) {
                        s_scrp = s_scrp + 4 & s_scrpmask;
                        ebp = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 1) << 8;
                        ebp = ebp << 1 & 0x7fff;
                        s_scr = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 2 + 1) << 8;
                        s_scr = (s_scr & 0x3fff) >> 4;
                    } else {
                        ebp = ebp + s_pitch & 0x7fff;
                    }
                } else {
                    GRPH_LRcnt = GRPH_LRcnt - 1 & 0xff;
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
        gbit = ~gbit;
        for (i = 0; i < 0x8000; i += 4) {
            st32(Vram.vramupdate + i, ld32(Vram.vramupdate + i) & gbit);
        }
        leave(fp + 1152);
    }

    public static void maketextgrph40(int plane, int text_renewal, int grph_renewal) {
        final int fp = enter(1152);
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
        int m_pitch = 0;
        int esi = 0;
        int m_scr = 0;
        int m_scrp = 0;
        int s_pitch = 0;
        int ebp = 0;
        int s_scr = 0;
        int s_scrp = 0;
        int s_scrpmask = 0;
        int GRPH_LR = 0;
        int GRPH_LRcnt = 0;
        int ppage = 0;
        int gbit = 0;
        int ymax = 0;
        int q = 0;
        int wait1 = 0;
        int TEXT_LRcnt = 0;
        int reloadline = 0;
        int new_flag = 0;
        int linecnt = 0;
        int y = 0;
        int edi = 0;
        int x = 0;
        int i = 0;
        final int color = fp + 0;
        final int bit = fp + 128;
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
        m_pitch = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH) & 0xfe;
        esi = (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 1) << 8) & 0x0fff;
        m_scr = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2 + 1) << 8;
        m_scr = (m_scr & 0x3fff) >> 4;
        m_scrp = 0;
        s_pitch = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_PITCH);
        if ((ldu8(Iocore.gdc + _GDC.clock) & 0x80) == 0) {
            s_pitch <<= 1;
        }
        s_pitch &= 0xfe;
        ebp = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 1) << 8;
        ebp = ebp << 1 & 0x7fff;
        s_scr = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + 2 + 1) << 8;
        s_scr = (s_scr & 0x3fff) >> 4;
        s_scrp = 0;
        s_scrpmask = ldu8(Pccore.np2cfg + NP2CFG.uPD72020) != 0 ? 0x4 : 0xc;
        GRPH_LR = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_CSRFORM) & 0x1f;
        GRPH_LRcnt = GRPH_LR;
        // グラフのほーが上…
        if (Integer.compareUnsigned(ld32(Dispsync.dsync + DSYNC.text_vbp), ld32(Dispsync.dsync + DSYNC.grph_vbp)) > 0) {
            int remain = 0;
            remain = ld32(Dispsync.dsync + DSYNC.text_vbp) - ld32(Dispsync.dsync + DSYNC.grph_vbp);
            do {
                if (GRPH_LRcnt == 0) {
                    GRPH_LRcnt = GRPH_LR;
                    s_scr--;
                    if (s_scr == 0) {
                        s_scrp = s_scrp + 4 & s_scrpmask;
                        ebp = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 1) << 8;
                        ebp = ebp << 1 & 0x7fff;
                        s_scr = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 2 + 1) << 8;
                        s_scr = (s_scr & 0x3fff) >> 4;
                    } else {
                        ebp = ebp + s_pitch & 0x7fff;
                    }
                } else {
                    GRPH_LRcnt = GRPH_LRcnt - 1 & 0xff;
                }
            } while (--remain != 0);
        }
        ppage = plane != 0 ? 0x100000 : 0;
        gbit = 0x01010101 << plane;
        ymax = Integer.compareUnsigned(ld32(Dispsync.dsync + DSYNC.textymax), ld32(Dispsync.dsync + DSYNC.grphymax)) < 0 ? ld32(Dispsync.dsync + DSYNC.textymax) : ld32(Dispsync.dsync + DSYNC.grphymax);
        q = Scrndraw.np2_vram + plane * 819200 + ld32(Dispsync.dsync + DSYNC.textvad);
        wait1 = 0;
        TEXT_LRcnt = 0;
        reloadline = 1 == 0 ? 1 : 0;
        new_flag = 0;
        linecnt = 0;
        for (y = ld32(Dispsync.dsync + DSYNC.text_vbp); Integer.compareUnsigned(y, ymax) < 0; ) {
            if (wait1 == 0) {
                if (first(TEXT_LRcnt, TEXT_LRcnt = TEXT_LRcnt - 1 & 0xff) == 0) {
                    TEXT_LRcnt = TEXT_LR;
                    reloadline = 1 == 1 ? 1 : 0;
                }
            } else {
                wait1 = wait1 - 1 & 0xff;
            }
            if (reloadline != 0) {
                reloadline = 1 == 0 ? 1 : 0;
                new_flag = text_renewal;
                if (new_flag == 0) {
                    edi = esi;
                    for (x = 0; Integer.compareUnsigned(x, Maketext_h.TEXTXMAX) < 0; x++) {
                        if ((ldu8(Vram.tramupdate + edi) & 2) != 0) {
                            new_flag = 1;
                            break;
                        }
                        edi = edi + 1 & 0x0fff;
                    }
                }
                edi = esi;
                for (x = 0; Integer.compareUnsigned(x, Maketext_h.TEXTXMAX / 2) < 0; x++) {
                    // width40
                    st8(color + x, (ldu8(Cpumem.mem + (0xa2000 + edi * 2)) & Maketext_h.TEXTATR_RGB) >> 5);
                    edi = edi + 2 & 0x0fff;
                }
                esi = esi + m_pitch & 0x0fff;
            }
            if (TEXT_SDR == 0 && nowline >= topline + ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl)) {
                nowline = topline;
                TEXT_SDR--;
                wait1 = ldu8(Iocore.crtc + _CRTC.reg + _CRTC_anon.ssl);
            }
            if (wait2 == 0) {
                int grph_new = 0;
                grph_new = 0;
                if (Integer.compareUnsigned(y, ld32(Dispsync.dsync + DSYNC.grph_vbp)) >= 0) {
                    grph_new = new_flag | grph_renewal;
                    if (grph_new == 0) {
                        int vc = ebp;
                        for (x = 0; Integer.compareUnsigned(x, Maketext_h.TEXTXMAX) < 0; x++) {
                            if ((ldu8(Vram.vramupdate + vc) & (gbit & 0xff)) != 0) {
                                grph_new = 1;
                                break;
                            }
                            vc = vc + 1 & 0x7fff;
                        }
                    }
                }
                if (grph_new != 0) {
                    int vc = ebp + ppage;
                    int p = 0;
                    int d = 0;
                    int xdot = 0;
                    p = bit;
                    for (x = 0; Integer.compareUnsigned(x, Maketext_h.TEXTXMAX) < 0; x++) {
                        {
                            int dat = 0;
                            int l32 = 0;
                            int r32 = 0;
                            dat = ldu8(Cpumem.mem + (vc + 0x0a8000));
                            l32 = ld32(Makegrph.grph_table + (dat * 2 + 0 * 0x200 + 0) * 4);
                            r32 = ld32(Makegrph.grph_table + (dat * 2 + 0 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x0b0000));
                            l32 += ld32(Makegrph.grph_table + (dat * 2 + 1 * 0x200 + 0) * 4);
                            r32 += ld32(Makegrph.grph_table + (dat * 2 + 1 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x0b8000));
                            l32 += ld32(Makegrph.grph_table + (dat * 2 + 2 * 0x200 + 0) * 4);
                            r32 += ld32(Makegrph.grph_table + (dat * 2 + 2 * 0x200 + 1) * 4);
                            dat = ldu8(Cpumem.mem + (vc + 0x0e0000));
                            l32 += ld32(Makegrph.grph_table + (dat * 2 + 3 * 0x200 + 0) * 4);
                            r32 += ld32(Makegrph.grph_table + (dat * 2 + 3 * 0x200 + 1) * 4);
                            st32(p, l32);
                            st32(p + 4, r32);
                        }
                        p += 8;
                        vc = vc + 1 & (0x100000 | 0x7fff);
                    }
                    d = bit;
                    Libc.memset(q, 0, Maketext_h.TEXTXMAX * 8);
                    // width40
                    xdot = 16 - ld32(Dispsync.dsync + DSYNC.scrnxextend);
                    for (x = 0; Integer.compareUnsigned(x, Maketext_h.TEXTXMAX / 2) < 0; x++) {
                        do {
                            if (ldu8(Palettes.pal_monotable + ldu8(d++)) != 0) {
                                st8(q, ldu8(color + x));
                            }
                            q++;
                        } while (--xdot != 0);
                        xdot = 16;
                    }
                    q += ld32(Dispsync.dsync + DSYNC.scrnxextend);
                    st8(Scrndraw.renewal_line + y, ldu8(Scrndraw.renewal_line + y) | gbit & 0xff);
                } else {
                    q += 1024;
                }
                y++;
                m_scr--;
                if (m_scr == 0) {
                    m_scrp = m_scrp + 4 & 0x0c;
                    esi = (ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + m_scrp) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + m_scrp + 1) << 8) & 0x0fff;
                    m_scr = ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + m_scrp + 2) | ldu8(Iocore.gdc + _GDC.m + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + m_scrp + 2 + 1) << 8;
                    m_scr = (m_scr & 0x3fff) >> 4;
                    reloadline = 1 == 1 ? 1 : 0;
                }
                if (GRPH_LRcnt == 0) {
                    GRPH_LRcnt = GRPH_LR;
                    s_scr--;
                    if (s_scr == 0) {
                        s_scrp = s_scrp + 4 & s_scrpmask;
                        ebp = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 1) << 8;
                        ebp = ebp << 1 & 0x7fff;
                        s_scr = ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 2) | ldu8(Iocore.gdc + _GDC.s + _GDCDATA.para + Gdc_cmd_h.GDC_SCROLL + s_scrp + 2 + 1) << 8;
                        s_scr = (s_scr & 0x3fff) >> 4;
                    } else {
                        ebp = ebp + s_pitch & 0x7fff;
                    }
                } else {
                    GRPH_LRcnt = GRPH_LRcnt - 1 & 0xff;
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
        gbit = ~gbit;
        for (i = 0; i < 0x8000; i += 4) {
            st32(Vram.vramupdate + i, ld32(Vram.vramupdate + i) & gbit);
        }
        leave(fp + 1152);
    }
}

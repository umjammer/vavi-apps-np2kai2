// ported from np2kai: lio/lio.c

package vavi.apps.np2kai2.lio;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Gdc_sub;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.LIODRAW;
import vavi.apps.np2kai2.struct.LIOWORK;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._GLIO;
import vavi.apps.np2kai2.vram.Vram;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * lio.c
 */
@SuppressWarnings("unused")
public final class Lio {

    private Lio() {}

    public static final int lioplaneadrs = alloc(16, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(lioplaneadrs, 0x0a8000, 0x0b0000, 0x0b8000, 0x0e0000);
    }

    public static void lio_initialize() {
        Libc.memcpy(Cpumem.mem + 1022208, Lio_res.liorom, 1219);
    }

    public static void bios_lio(int cmd) {
        final int fp = enter(48);
        final int lio = fp + 0;
        int ret = 0;
        // TRACEOUT(("lio command %.2x", cmd));
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), 0x0620, lio + _GLIO.work, LIOWORK.SIZEOF);
        st8(lio + _GLIO.palmode, Cpumem.memr_read8(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), 0x0a08));
        st32(lio + _GLIO.wait_, 0);
        switch (cmd) {
        case 0x00:
            ret = Gscreen.lio_ginit(lio);
            break;
        case 0x01:
            ret = Gscreen.lio_gscreen(lio);
            break;
        case 0x02:
            ret = Gscreen.lio_gview(lio);
            break;
        case 0x03:
            ret = Gscreen.lio_gcolor1(lio);
            break;
        case 0x04:
            ret = Gscreen.lio_gcolor2(lio);
            break;
        case 0x05:
            ret = Gline.lio_gcls(lio);
            break;
        case 0x06:
            ret = Gpset.lio_gpset(lio);
            break;
        case 0x07:
            ret = Gline.lio_gline(lio);
            break;
        case 0x08:
            ret = Gcircle.lio_gcircle(lio);
            break;
        case 0x09:
            ret = Gpaint.lio_gpaint1(lio);
            break;
        case 0x0a:
            ret = Gpaint.lio_gpaint2(lio);
            break;
        case 0x0b:
            ret = Gput1.lio_gget(lio);
            break;
        case 0x0c:
            ret = Gput1.lio_gput1(lio);
            break;
        case 0x0d:
            ret = Gput1.lio_gput2(lio);
            break;
        case 0x0e:
            ret = Groll.lio_groll(lio);
            break;
        case 0x0f:
            ret = Gpset.lio_gpoint2(lio);
            break;
            // case 0x10:			// ce: GCOPY
            // ret = lio_gcopy(&lio);
            // break;
        default:
            ret = Lio_h.LIO_SUCCESS;
            break;
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h, ret);
        if (ld32(lio + _GLIO.wait_) != 0) {
            Gdc_sub.gdcsub_setslavewait(ld32(lio + _GLIO.wait_));
        }
        leave(fp + 48);
    }

    public static void lio_updatedraw(int lio) {
        int flag = 0;
        int colorbit = 0;
        int maxline = 0;
        int tmp = 0;
        flag = 0;
        colorbit = 3;
        maxline = 399;
        if (ldu8(lio + _GLIO.palmode) == 2) {
            flag = flag | Lio_h.LIODRAW_4BPP;
            colorbit = 4;
        }
        switch (ldu8(lio + _GLIO.work + LIOWORK.scrnmode)) {
        case 0:
            if ((ldu8(lio + _GLIO.work + LIOWORK.pos) & 1) != 0) {
                flag = flag | Lio_h.LIODRAW_UPPER;
            }
            maxline = 199;
            break;
        case 1:
            flag = (flag | ldu8(lio + _GLIO.work + LIOWORK.pos) % colorbit) & 0xff;
            flag = flag | Lio_h.LIODRAW_MONO;
            if (ldu8(lio + _GLIO.work + LIOWORK.pos) >= colorbit) {
                flag = flag | Lio_h.LIODRAW_UPPER;
            }
            maxline = 199;
            break;
        case 2:
            flag = (flag | ldu8(lio + _GLIO.work + LIOWORK.pos) % colorbit) & 0xff;
            flag = flag | Lio_h.LIODRAW_MONO;
            break;
        }
        st8(lio + _GLIO.draw + LIODRAW.flag, flag);
        st8(lio + _GLIO.draw + LIODRAW.palmax, 1 << colorbit & 0xff);
        tmp = (short) (ldu8(lio + _GLIO.work + LIOWORK.viewx1) | ldu8(lio + _GLIO.work + LIOWORK.viewx1 + 1) << 8);
        st16(lio + _GLIO.draw + LIODRAW.x1, tmp > 0 ? tmp : 0);
        tmp = (short) (ldu8(lio + _GLIO.work + LIOWORK.viewy1) | ldu8(lio + _GLIO.work + LIOWORK.viewy1 + 1) << 8);
        st16(lio + _GLIO.draw + LIODRAW.y1, tmp > 0 ? tmp : 0);
        tmp = (short) (ldu8(lio + _GLIO.work + LIOWORK.viewx2) | ldu8(lio + _GLIO.work + LIOWORK.viewx2 + 1) << 8);
        st16(lio + _GLIO.draw + LIODRAW.x2, tmp < 639 ? tmp : 639);
        tmp = (short) (ldu8(lio + _GLIO.work + LIOWORK.viewy2) | ldu8(lio + _GLIO.work + LIOWORK.viewy2 + 1) << 8);
        st16(lio + _GLIO.draw + LIODRAW.y2, tmp < maxline ? tmp : maxline);
        if (ldu8(lio + _GLIO.work + LIOWORK.access) == 0) {
            st32(lio + _GLIO.draw + LIODRAW.base, 0);
            st8(lio + _GLIO.draw + LIODRAW.bank, 0);
            st8(lio + _GLIO.draw + LIODRAW.sbit, 0x01);
        } else {
            st32(lio + _GLIO.draw + LIODRAW.base, 0x100000);
            st8(lio + _GLIO.draw + LIODRAW.bank, 1);
            st8(lio + _GLIO.draw + LIODRAW.sbit, 0x02);
        }
    }

    public static void pixed8(int lio, int addr, int bit, int pal) {
        int ptr = 0;
        addr = addr & 0x7fff;
        st8(Vram.vramupdate + addr, ldu8(Vram.vramupdate + addr) | ldu8(lio + _GLIO.draw + LIODRAW.sbit));
        ptr = Cpumem.mem + ld32(lio + _GLIO.draw + LIODRAW.base) + addr;
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) == 0) {
            if ((pal & 1) != 0) {
                st8(ptr + 0x0a8000, ldu8(ptr + 0x0a8000) | bit);
            } else {
                st8(ptr + 0x0a8000, ldu8(ptr + 0x0a8000) & ~bit);
            }
            if ((pal & 2) != 0) {
                st8(ptr + 0x0b0000, ldu8(ptr + 0x0b0000) | bit);
            } else {
                st8(ptr + 0x0b0000, ldu8(ptr + 0x0b0000) & ~bit);
            }
            if ((pal & 4) != 0) {
                st8(ptr + 0x0b8000, ldu8(ptr + 0x0b8000) | bit);
            } else {
                st8(ptr + 0x0b8000, ldu8(ptr + 0x0b8000) & ~bit);
            }
            if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_4BPP) != 0) {
                if ((pal & 8) != 0) {
                    st8(ptr + 0x0e0000, ldu8(ptr + 0x0e0000) | bit);
                } else {
                    st8(ptr + 0x0e0000, ldu8(ptr + 0x0e0000) & ~bit);
                }
            }
        } else {
            ptr += ld32(lioplaneadrs + (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_PMASK) * 4);
            if (pal != 0) {
                st8(ptr, ldu8(ptr) | bit);
            } else {
                st8(ptr, ldu8(ptr) & ~bit);
            }
        }
    }

    public static void lio_pset(int lio, int x, int y, int pal) {
        int addr = 0;
        int bit = 0;
        if (lds16(lio + _GLIO.draw + LIODRAW.x1) > x || lds16(lio + _GLIO.draw + LIODRAW.x2) < x || lds16(lio + _GLIO.draw + LIODRAW.y1) > y || lds16(lio + _GLIO.draw + LIODRAW.y2) < y) {
            return;
        }
        addr = y * 80 + (x >> 3);
        bit = 0x80 >> (x & 7);
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_UPPER) != 0) {
            addr += 16000;
        }
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | ldu8(lio + _GLIO.draw + LIODRAW.sbit));
        pixed8(lio, addr, bit, pal);
    }

    public static void lio_line(int lio, int x1, int x2, int y, int pal) {
        int addr = 0;
        int bit = 0;
        int dbit = 0;
        int width = 0;
        if (lds16(lio + _GLIO.draw + LIODRAW.y1) > y || lds16(lio + _GLIO.draw + LIODRAW.y2) < y) {
            return;
        }
        if (lds16(lio + _GLIO.draw + LIODRAW.x1) > x1) {
            x1 = lds16(lio + _GLIO.draw + LIODRAW.x1);
        }
        if (lds16(lio + _GLIO.draw + LIODRAW.x2) < x2) {
            x2 = lds16(lio + _GLIO.draw + LIODRAW.x2);
        }
        width = (short) (x2 - x1 + 1);
        if (width <= 0) {
            return;
        }
        addr = y * 80 + (x1 >> 3);
        bit = 0x80 >> (x1 & 7);
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_UPPER) != 0) {
            addr += 16000;
        }
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | ldu8(lio + _GLIO.draw + LIODRAW.sbit));
        dbit = 0;
        while (bit != 0 && width != 0) {
            dbit = dbit | bit;
            bit = bit >> 1;
            width = (short) (width - 1);
        }
        pixed8(lio, addr, dbit, pal);
        addr++;
        while (width >= 8) {
            width = (short) (width - 8);
            pixed8(lio, addr, 0xff, pal);
            addr++;
        }
        dbit = 0;
        bit = 0x80;
        while (bit != 0 && width != 0) {
            dbit = dbit | bit;
            bit = bit >> 1;
            width = (short) (width - 1);
        }
        if (dbit != 0) {
            pixed8(lio, addr, dbit, pal);
        }
    }
}

// ported from np2kai: lio/groll.c

package vavi.apps.np2kai2.lio;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.GROLL;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.LIODRAW;
import vavi.apps.np2kai2.struct.LIOWORK;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._GLIO;
import vavi.apps.np2kai2.vram.Vram;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * groll.c
 */
@SuppressWarnings("unused")
public final class Groll {

    private Groll() {}

    public static final int grollbuf = alloc(32000, 4);

    public static int groll_fullheight(int lio) {
        if (ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 0 || ldu8(lio + _GLIO.work + LIOWORK.scrnmode) == 1) {
            return 200;
        }
        return 400;
    }

    public static int groll_pageoff(int lio) {
        return (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_UPPER) != 0 ? 16000 : 0;
    }

    public static int groll_planemask(int lio) {
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) != 0) {
            return 1 << (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_PMASK);
        }
        return (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_4BPP) != 0 ? 0x0f : 0x07;
    }

    public static int lio_groll(int lio) {
        final int fp = enter(16);
        final int dat = fp + 0;
        int dy = 0;
        int dx = 0;
        int dxbyte = 0;
        int height = 0;
        int pageoff = 0;
        int mask = 0;
        int pl = 0;
        int y = 0;
        int b = 0;
        int srcy = 0;
        int srcb = 0;
        int base = 0;
        int fill = 0;
        int clrpal = 0;
        int ptr = 0;
        Lio.lio_updatedraw(lio);
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GROLL.SIZEOF);
        dy = (short) (ldu8(dat + GROLL.dy) | ldu8(dat + GROLL.dy + 1) << 8);
        dx = (short) (ldu8(dat + GROLL.dx) | ldu8(dat + GROLL.dx + 1) << 8);
        if (ldu8(dat + GROLL.clr) > 1) {
            leave(fp + 16);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        height = groll_fullheight(lio);
        if (dy <= -((short) height) || dy >= (short) height || dx < -639 || dx > 639) {
            leave(fp + 16);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        dxbyte = (short) (dx / 8);
        clrpal = ldu8(dat + GROLL.clr) != 0 ? ldu8(lio + _GLIO.work + LIOWORK.bgcolor) : 0;
        pageoff = groll_pageoff(lio);
        mask = groll_planemask(lio);
        for (pl = 0; Integer.compareUnsigned(pl, 4) < 0; pl++) {
            if ((mask & 1 << pl) == 0) {
                continue;
            }
            base = ld32(lio + _GLIO.draw + LIODRAW.base) + pageoff + ld32(Lio.lioplaneadrs + pl * 4);
            Libc.memcpy(grollbuf, Cpumem.mem + base, height * 80);
            fill = (clrpal & 1 << pl) != 0 ? 0xff : 0x00;
            ptr = Cpumem.mem + base;
            for (y = 0; Integer.compareUnsigned(y, height) < 0; y++) {
                for (b = 0; Integer.compareUnsigned(b, 80) < 0; b++) {
                    srcy = y + dy;
                    srcb = b + dxbyte;
                    if (srcy >= 0 && srcy < height && srcb >= 0 && srcb < 80) {
                        st8(ptr + (y * 80 + b), ldu8(grollbuf + (srcy * 80 + srcb)));
                    } else {
                        st8(ptr + (y * 80 + b), fill);
                    }
                }
            }
        }
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | ldu8(lio + _GLIO.draw + LIODRAW.sbit));
        for (y = 0; Integer.compareUnsigned(y, height * 80) < 0; y++) {
            st8(Vram.vramupdate + (pageoff + y & 0x7fff), ldu8(Vram.vramupdate + (pageoff + y & 0x7fff)) | ldu8(lio + _GLIO.draw + LIODRAW.sbit));
        }
        st32(lio + _GLIO.wait_, ld32(lio + _GLIO.wait_) + height * 80 * 4);
        leave(fp + 16);
        return Lio_h.LIO_SUCCESS;
    }
}

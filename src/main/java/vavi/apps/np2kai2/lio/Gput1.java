// ported from np2kai: lio/gput1.c

package vavi.apps.np2kai2.lio;

import vavi.apps.np2kai2.bios.Bios18;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.GETCNTX;
import vavi.apps.np2kai2.struct.GGET;
import vavi.apps.np2kai2.struct.GPUT1;
import vavi.apps.np2kai2.struct.GPUT2;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.LIODRAW;
import vavi.apps.np2kai2.struct.LIOPUT;
import vavi.apps.np2kai2.struct.LIOWORK;
import vavi.apps.np2kai2.struct.PUTCNTX;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._GLIO;
import vavi.apps.np2kai2.vram.Vram;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gput1.c
 */
@SuppressWarnings("unused")
public final class Gput1 {

    private Gput1() {}

    public static void getvram(int gt, int dst) {
        int baseptr = 0;
        int addr = 0;
        int width = 0;
        int dat = 0;
        int sft = 0;
        baseptr = ld32(gt + GETCNTX.baseptr);
        addr = ld32(gt + GETCNTX.addr);
        width = ld32(gt + GETCNTX.width);
        sft = 8 - ld32(gt + GETCNTX.sft);
        dat = ldu8(baseptr + (addr & 0x7fff));
        addr++;
        while (Integer.compareUnsigned(width, 8) > 0) {
            width -= 8;
            dat = (dat << 8) + ldu8(baseptr + (addr & 0x7fff));
            addr++;
            st8(dst, dat >>> sft & 0xff);
            dst++;
        }
        dat = (dat << 8) + ldu8(baseptr + (addr & 0x7fff));
        st8(dst, dat >>> sft & ldu8(gt + GETCNTX.mask));
    }

    public static void setdirty(int addr, int width, int height, int bit) {
        int r = 0;
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | bit);
        width = width + 7 >>> 3;
        while (height-- != 0) {
            r = 0;
            while (Integer.compareUnsigned(r, width) < 0) {
                st8(Vram.vramupdate + (addr + r & 0x7fff), ldu8(Vram.vramupdate + (addr + r & 0x7fff)) | bit);
                r++;
            }
            addr += 80;
        }
    }

    public static void putor(int pt) {
        int baseptr = 0;
        int addr = 0;
        int src = 0;
        int width = 0;
        int dat = 0;
        baseptr = ld32(pt + PUTCNTX.baseptr);
        addr = ld32(pt + PUTCNTX.addr);
        src = pt + PUTCNTX.pat;
        width = ld32(pt + PUTCNTX.width);
        dat = ldu8(src++);
        if (Integer.compareUnsigned(ld32(pt + PUTCNTX.sft) + width, 8) < 0) {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) | dat >>> ld32(pt + PUTCNTX.sft) & ldu8(pt + PUTCNTX.masklr));
        } else {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) | dat >>> ld32(pt + PUTCNTX.sft) & 0xff & ldu8(pt + PUTCNTX.maskl));
            addr++;
            width -= 8 - ld32(pt + PUTCNTX.sft);
            while (Integer.compareUnsigned(width, 8) > 0) {
                width -= 8;
                dat = (dat << 8) + ldu8(src);
                src++;
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) | dat >>> ld32(pt + PUTCNTX.sft) & 0xff);
                addr++;
            }
            if (width != 0) {
                dat = (dat << 8) + ldu8(src);
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) | dat >>> ld32(pt + PUTCNTX.sft) & 0xff & ldu8(pt + PUTCNTX.maskr));
            }
        }
    }

    public static void putorn(int pt) {
        int baseptr = 0;
        int addr = 0;
        int src = 0;
        int width = 0;
        int dat = 0;
        baseptr = ld32(pt + PUTCNTX.baseptr);
        addr = ld32(pt + PUTCNTX.addr);
        src = pt + PUTCNTX.pat;
        width = ld32(pt + PUTCNTX.width);
        dat = ldu8(src++);
        if (Integer.compareUnsigned(ld32(pt + PUTCNTX.sft) + width, 8) < 0) {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) | ~dat >>> ld32(pt + PUTCNTX.sft) & ldu8(pt + PUTCNTX.masklr));
        } else {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) | ~dat >>> ld32(pt + PUTCNTX.sft) & ldu8(pt + PUTCNTX.maskl));
            addr++;
            width -= 8 - ld32(pt + PUTCNTX.sft);
            while (Integer.compareUnsigned(width, 8) > 0) {
                width -= 8;
                dat = (dat << 8) + ldu8(src);
                src++;
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) | ~dat >>> ld32(pt + PUTCNTX.sft) & 0xff);
                addr++;
            }
            if (width != 0) {
                dat = (dat << 8) + ldu8(src);
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) | ~dat >>> ld32(pt + PUTCNTX.sft) & ldu8(pt + PUTCNTX.maskr));
            }
        }
    }

    public static void putand(int pt) {
        int baseptr = 0;
        int addr = 0;
        int src = 0;
        int width = 0;
        int dat = 0;
        baseptr = ld32(pt + PUTCNTX.baseptr);
        addr = ld32(pt + PUTCNTX.addr);
        src = pt + PUTCNTX.pat;
        width = ld32(pt + PUTCNTX.width);
        dat = ldu8(src++);
        if (Integer.compareUnsigned(ld32(pt + PUTCNTX.sft) + width, 8) < 0) {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) & ((dat >>> ld32(pt + PUTCNTX.sft) | ~ldu8(pt + PUTCNTX.masklr)) & 0xff));
        } else {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) & ((dat >>> ld32(pt + PUTCNTX.sft) | ~ldu8(pt + PUTCNTX.maskl)) & 0xff));
            addr++;
            width -= 8 - ld32(pt + PUTCNTX.sft);
            while (Integer.compareUnsigned(width, 8) > 0) {
                width -= 8;
                dat = (dat << 8) + ldu8(src);
                src++;
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) & (dat >>> ld32(pt + PUTCNTX.sft) & 0xff));
                addr++;
            }
            if (width != 0) {
                dat = (dat << 8) + ldu8(src);
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) & ((dat >>> ld32(pt + PUTCNTX.sft) | ~ldu8(pt + PUTCNTX.maskr)) & 0xff));
            }
        }
    }

    public static void putandn(int pt) {
        int baseptr = 0;
        int addr = 0;
        int src = 0;
        int width = 0;
        int dat = 0;
        baseptr = ld32(pt + PUTCNTX.baseptr);
        addr = ld32(pt + PUTCNTX.addr);
        src = pt + PUTCNTX.pat;
        width = ld32(pt + PUTCNTX.width);
        dat = ldu8(src++);
        if (Integer.compareUnsigned(ld32(pt + PUTCNTX.sft) + width, 8) < 0) {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) & (~(dat >>> ld32(pt + PUTCNTX.sft) & ldu8(pt + PUTCNTX.masklr)) & 0xff));
        } else {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) & (~(dat >>> ld32(pt + PUTCNTX.sft) & ldu8(pt + PUTCNTX.maskl)) & 0xff));
            addr++;
            width -= 8 - ld32(pt + PUTCNTX.sft);
            while (Integer.compareUnsigned(width, 8) > 0) {
                width -= 8;
                dat = (dat << 8) + ldu8(src);
                src++;
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) & (~dat >>> ld32(pt + PUTCNTX.sft) & 0xff));
                addr++;
            }
            if (width != 0) {
                dat = (dat << 8) + ldu8(src);
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) & (~(dat >>> ld32(pt + PUTCNTX.sft) & ldu8(pt + PUTCNTX.maskr)) & 0xff));
            }
        }
    }

    public static void putxor(int pt) {
        int baseptr = 0;
        int addr = 0;
        int src = 0;
        int width = 0;
        int dat = 0;
        baseptr = ld32(pt + PUTCNTX.baseptr);
        addr = ld32(pt + PUTCNTX.addr);
        src = pt + PUTCNTX.pat;
        width = ld32(pt + PUTCNTX.width);
        dat = ldu8(src++);
        if (Integer.compareUnsigned(ld32(pt + PUTCNTX.sft) + width, 8) < 0) {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) ^ dat >>> ld32(pt + PUTCNTX.sft) & ldu8(pt + PUTCNTX.masklr));
        } else {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) ^ dat >>> ld32(pt + PUTCNTX.sft) & 0xff & ldu8(pt + PUTCNTX.maskl));
            addr++;
            width -= 8 - ld32(pt + PUTCNTX.sft);
            while (Integer.compareUnsigned(width, 8) > 0) {
                width -= 8;
                dat = (dat << 8) + ldu8(src);
                src++;
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) ^ dat >>> ld32(pt + PUTCNTX.sft) & 0xff);
                addr++;
            }
            if (width != 0) {
                dat = (dat << 8) + ldu8(src);
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) ^ dat >>> ld32(pt + PUTCNTX.sft) & 0xff & ldu8(pt + PUTCNTX.maskr));
            }
        }
    }

    public static void putxorn(int pt) {
        int baseptr = 0;
        int addr = 0;
        int src = 0;
        int width = 0;
        int dat = 0;
        baseptr = ld32(pt + PUTCNTX.baseptr);
        addr = ld32(pt + PUTCNTX.addr);
        src = pt + PUTCNTX.pat;
        width = ld32(pt + PUTCNTX.width);
        dat = ldu8(src++);
        if (Integer.compareUnsigned(ld32(pt + PUTCNTX.sft) + width, 8) < 0) {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) ^ ~dat >>> ld32(pt + PUTCNTX.sft) & ldu8(pt + PUTCNTX.masklr));
        } else {
            st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) ^ ~dat >>> ld32(pt + PUTCNTX.sft) & ldu8(pt + PUTCNTX.maskl));
            addr++;
            width -= 8 - ld32(pt + PUTCNTX.sft);
            while (Integer.compareUnsigned(width, 8) > 0) {
                width -= 8;
                dat = (dat << 8) + ldu8(src);
                src++;
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) ^ ~dat >>> ld32(pt + PUTCNTX.sft) & 0xff);
                addr++;
            }
            if (width != 0) {
                dat = (dat << 8) + ldu8(src);
                st8(baseptr + (addr & 0x7fff), ldu8(baseptr + (addr & 0x7fff)) ^ ~dat >>> ld32(pt + PUTCNTX.sft) & ldu8(pt + PUTCNTX.maskr));
            }
        }
    }

    public static int getputplanemask(int lio) {
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) != 0) {
            return 1 << (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_PMASK);
        }
        return (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_4BPP) != 0 ? 0x0f : 0x07;
    }

    public static int getputplanes(int lio) {
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) != 0) {
            return 1;
        }
        return (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_4BPP) != 0 ? 4 : 3;
    }

    public static int putsub(int lio, int lput) {
        final int fp = enter(112);
        int addr = 0;
        final int pt = fp + 0;
        int datacnt = 0;
        int off = 0;
        int height = 0;
        int flag = 0;
        int pl = 0;
        int writecnt = 0;
        if (ldu16(lput + LIOPUT.width) == 0 || ldu16(lput + LIOPUT.height) == 0) {
            leave(fp + 112);
            return Lio_h.LIO_SUCCESS;
        }
        if (ldu8(lput + LIOPUT.mode) > 4 || lds16(lput + LIOPUT.x) < lds16(lio + _GLIO.draw + LIODRAW.x1) || lds16(lput + LIOPUT.y) < lds16(lio + _GLIO.draw + LIODRAW.y1) || lds16(lput + LIOPUT.x) + ldu16(lput + LIOPUT.width) - 1 > lds16(lio + _GLIO.draw + LIODRAW.x2) || lds16(lput + LIOPUT.y) + ldu16(lput + LIOPUT.height) - 1 > lds16(lio + _GLIO.draw + LIODRAW.y2)) {
            leave(fp + 112);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        addr = (lds16(lput + LIOPUT.x) >> 3) + lds16(lput + LIOPUT.y) * 80;
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_UPPER) != 0) {
            addr += 16000;
        }
        setdirty(addr, (lds16(lput + LIOPUT.x) & 7) + ldu16(lput + LIOPUT.width), ldu16(lput + LIOPUT.height), ldu8(lio + _GLIO.draw + LIODRAW.sbit));
        st32(pt + PUTCNTX.addr, addr);
        st32(pt + PUTCNTX.sft, lds16(lput + LIOPUT.x) & 7);
        st32(pt + PUTCNTX.width, ldu16(lput + LIOPUT.width));
        st8(pt + PUTCNTX.maskl, 0xff >> ld32(pt + PUTCNTX.sft) & 0xff);
        st8(pt + PUTCNTX.maskr, ~0x7f >> (ld32(pt + PUTCNTX.width) + ld32(pt + PUTCNTX.sft) - 1 & 7) & 0xff);
        st8(pt + PUTCNTX.masklr, ldu8(pt + PUTCNTX.maskl) >> ld32(pt + PUTCNTX.sft) & 0xff);
        datacnt = ldu16(lput + LIOPUT.width) + 7 >> 3;
        if (Integer.compareUnsigned(datacnt, 84) > 0) {
            leave(fp + 112);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        off = ldu16(lput + LIOPUT.off);
        flag = getputplanemask(lio);
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) != 0) {
            int pmask = 0;
            pmask = flag;
            if (ldu8(lput + LIOPUT.fg) != 0) {
                flag |= pmask << 4;
            }
            if (ldu8(lput + LIOPUT.bg) != 0) {
                flag |= pmask << 8;
            }
        } else {
            flag |= (ldu8(lput + LIOPUT.fg) & 15) << 4;
            flag |= (ldu8(lput + LIOPUT.bg) & 15) << 8;
        }
        // さて表示。
        writecnt = 0;
        height = ldu16(lput + LIOPUT.height);
        do {
            flag <<= 4;
            for (pl = 0; Integer.compareUnsigned(pl, 4) < 0; pl++) {
                flag >>>= 1;
                if ((flag & 8) != 0) {
                    st32(pt + PUTCNTX.baseptr, Cpumem.mem + ld32(lio + _GLIO.draw + LIODRAW.base) + ld32(Lio.lioplaneadrs + pl * 4));
                    Cpumem.memr_reads(ldu16(lput + LIOPUT.seg), off, pt + PUTCNTX.pat, datacnt);
                    if (ldu8(lput + LIOPUT.sw) != 0) {
                        off += datacnt;
                    }
                    switch (ldu8(lput + LIOPUT.mode)) {
                    case 0:
                        if ((flag & 8 << 4) != 0) {
                            putor(pt);
                        } else {
                            putandn(pt);
                        }
                        if ((flag & 8 << 8) != 0) {
                            putorn(pt);
                        } else {
                            putand(pt);
                        }
                        writecnt += 2;
                        break;
                    case 1:
                        if ((flag & 8 << 4) == 0) {
                            putor(pt);
                        } else {
                            putandn(pt);
                        }
                        if ((flag & 8 << 8) == 0) {
                            putorn(pt);
                        } else {
                            putand(pt);
                        }
                        writecnt += 2;
                        break;
                    case 2:
                        if ((flag & 8 << 4) != 0) {
                            putor(pt);
                            writecnt++;
                        }
                        if ((flag & 8 << 8) != 0) {
                            putorn(pt);
                            writecnt++;
                        }
                        break;
                    case 3:
                        if ((flag & 8 << 4) == 0) {
                            putandn(pt);
                            writecnt++;
                        }
                        if ((flag & 8 << 8) == 0) {
                            putand(pt);
                            writecnt++;
                        }
                        break;
                    case 4:
                        if ((flag & 8 << 4) != 0) {
                            putxor(pt);
                            writecnt++;
                        }
                        if ((flag & 8 << 8) != 0) {
                            putxorn(pt);
                            writecnt++;
                        }
                        break;
                    }
                }
            }
            st32(pt + PUTCNTX.addr, ld32(pt + PUTCNTX.addr) + 80);
            if (ldu8(lput + LIOPUT.sw) == 0) {
                off += datacnt;
            }
        } while (--height != 0);
        st32(lio + _GLIO.wait_, ld32(lio + _GLIO.wait_) + writecnt * datacnt * (10 + 10 + 10));
        leave(fp + 112);
        return Lio_h.LIO_SUCCESS;
    }

    /**
     * ---- GGET
     */
    public static int lio_gget(int lio) {
        final int fp = enter(128);
        final int dat = fp + 0;
        int x = 0;
        int y = 0;
        int x2 = 0;
        int y2 = 0;
        int off = 0;
        int seg = 0;
        int leng = 0;
        int size = 0;
        int datacnt = 0;
        int mask = 0;
        final int gt = fp + 16;
        final int pat = fp + 36;
        int pl = 0;
        Lio.lio_updatedraw(lio);
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GGET.SIZEOF);
        x = (short) (ldu8(dat + GGET.x1) | ldu8(dat + GGET.x1 + 1) << 8);
        y = (short) (ldu8(dat + GGET.y1) | ldu8(dat + GGET.y1 + 1) << 8);
        x2 = (short) (ldu8(dat + GGET.x2) | ldu8(dat + GGET.x2 + 1) << 8);
        y2 = (short) (ldu8(dat + GGET.y2) | ldu8(dat + GGET.y2 + 1) << 8);
        if (x < lds16(lio + _GLIO.draw + LIODRAW.x1) || y < lds16(lio + _GLIO.draw + LIODRAW.y1) || x2 > lds16(lio + _GLIO.draw + LIODRAW.x2) || y2 > lds16(lio + _GLIO.draw + LIODRAW.y2)) {
            leave(fp + 128);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        x2 = x2 - x + 1;
        y2 = y2 - y + 1;
        if (x2 <= 0 || y2 <= 0) {
            leave(fp + 128);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        off = ldu8(dat + GGET.off) | ldu8(dat + GGET.off + 1) << 8;
        seg = ldu8(dat + GGET.seg) | ldu8(dat + GGET.seg + 1) << 8;
        datacnt = x2 + 7 >> 3;
        size = datacnt * y2;
        leng = ldu8(dat + GGET.leng) | ldu8(dat + GGET.leng + 1) << 8;
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) == 0) {
            if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_4BPP) != 0) {
                size *= 4;
                mask = 0x0f;
            } else {
                size *= 3;
                mask = 0x07;
            }
        } else {
            mask = 1 << (ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_PMASK);
        }
        if (Integer.compareUnsigned(leng, size + 4) < 0) {
            leave(fp + 128);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        Cpumem.memr_write16(seg, off, x2 & 0xffff);
        Cpumem.memr_write16(seg, off + 2, y2 & 0xffff);
        off += 4;
        st32(gt + GETCNTX.addr, (x >> 3) + y * 80);
        if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_UPPER) != 0) {
            st32(gt + GETCNTX.addr, ld32(gt + GETCNTX.addr) + 16000);
        }
        st32(gt + GETCNTX.sft, x & 7);
        st32(gt + GETCNTX.width, x2);
        st8(gt + GETCNTX.mask, ~0x7f >> (x2 - 1 & 7) & 0xff);
        do {
            mask <<= 4;
            for (pl = 0; Integer.compareUnsigned(pl, 4) < 0; pl++) {
                mask >>>= 1;
                if ((mask & 8) != 0) {
                    st32(gt + GETCNTX.baseptr, Cpumem.mem + ld32(lio + _GLIO.draw + LIODRAW.base) + ld32(Lio.lioplaneadrs + pl * 4));
                    getvram(gt, pat);
                    Cpumem.memr_writes(seg, off, pat, datacnt);
                    off += datacnt;
                }
            }
            st32(gt + GETCNTX.addr, ld32(gt + GETCNTX.addr) + 80);
        } while (--y2 != 0);
        st32(lio + _GLIO.wait_, size * 12);
        leave(fp + 128);
        return Lio_h.LIO_SUCCESS;
    }

    /**
     * ---- GPUT1
     */
    public static int lio_gput1(int lio) {
        final int fp = enter(32);
        final int dat = fp + 0;
        final int lput = fp + 16;
        int leng = 0;
        int size = 0;
        Lio.lio_updatedraw(lio);
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GPUT1.SIZEOF);
        st16(lput + LIOPUT.x, (short) (ldu8(dat + GPUT1.x) | ldu8(dat + GPUT1.x + 1) << 8));
        st16(lput + LIOPUT.y, (short) (ldu8(dat + GPUT1.y) | ldu8(dat + GPUT1.y + 1) << 8));
        st16(lput + LIOPUT.off, (ldu8(dat + GPUT1.off) | ldu8(dat + GPUT1.off + 1) << 8) + 4 & 0xffff);
        st16(lput + LIOPUT.seg, ldu8(dat + GPUT1.seg) | ldu8(dat + GPUT1.seg + 1) << 8);
        st8(lput + LIOPUT.mode, ldu8(dat + GPUT1.mode));
        leng = ldu8(dat + GPUT1.leng) | ldu8(dat + GPUT1.leng + 1) << 8;
        st16(lput + LIOPUT.width, Cpumem.memr_read16(ldu16(lput + LIOPUT.seg), ldu16(lput + LIOPUT.off) - 4));
        st16(lput + LIOPUT.height, Cpumem.memr_read16(ldu16(lput + LIOPUT.seg), ldu16(lput + LIOPUT.off) - 2));
        if (ldu8(lput + LIOPUT.mode) > 4 || ldu8(dat + GPUT1.colorsw) > 1) {
            leave(fp + 32);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        size = (ldu16(lput + LIOPUT.width) + 7 >> 3) * ldu16(lput + LIOPUT.height);
        if (ldu8(dat + GPUT1.colorsw) != 0) {
            if (Integer.compareUnsigned(leng, size + 4) < 0) {
                leave(fp + 32);
                return Lio_h.LIO_ILLEGALFUNC;
            }
            st8(lput + LIOPUT.sw, 0);
            if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) != 0) {
                st8(lput + LIOPUT.fg, ldu8(dat + GPUT1.fg) != 0 ? 1 : 0);
                st8(lput + LIOPUT.bg, ldu8(dat + GPUT1.bg) != 0 ? 1 : 0);
            } else {
                if (ldu8(dat + GPUT1.fg) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax) || ldu8(dat + GPUT1.bg) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
                    leave(fp + 32);
                    return Lio_h.LIO_ILLEGALFUNC;
                }
                st8(lput + LIOPUT.fg, ldu8(dat + GPUT1.fg));
                st8(lput + LIOPUT.bg, ldu8(dat + GPUT1.bg));
            }
        } else {
            if (Integer.compareUnsigned(leng, size + 4) < 0) {
                leave(fp + 32);
                return Lio_h.LIO_ILLEGALFUNC;
            }
            st8(lput + LIOPUT.sw, 1);
            st8(lput + LIOPUT.fg, 0x0f);
            st8(lput + LIOPUT.bg, 0);
        }
        return leave(fp + 32, putsub(lio, lput));
    }

    /**
     * ---- GPUT2
     */
    public static int lio_gput2(int lio) {
        final int fp = enter(32);
        final int dat = fp + 0;
        final int lput = fp + 12;
        int jis = 0;
        int pat = 0;
        int size = 0;
        Lio.lio_updatedraw(lio);
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), dat, GPUT2.SIZEOF);
        st16(lput + LIOPUT.x, (short) (ldu8(dat + GPUT2.x) | ldu8(dat + GPUT2.x + 1) << 8));
        st16(lput + LIOPUT.y, (short) (ldu8(dat + GPUT2.y) | ldu8(dat + GPUT2.y + 1) << 8));
        st16(lput + LIOPUT.off, 0x104e);
        st16(lput + LIOPUT.seg, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6));
        jis = ldu8(dat + GPUT2.chr) | ldu8(dat + GPUT2.chr + 1) << 8;
        pat = 0;
        if (jis < 0x200) {
            if (jis < 0x80) {
                if (jis == 0x7c) {
                    pat = 1;
                } else if (jis == 0x7e) {
                    pat = 2;
                } else {
                    jis = jis + 0x2900 & 0xffff;
                }
            } else if (jis < 0x100) {
                if ((jis - 0x20 & 0x40) != 0) {
                    pat = (jis & 0x3f) + 3;
                } else {
                    jis = jis + 0x2980 & 0xffff;
                }
            } else {
                jis = jis & 0xff;
            }
        }
        if (pat == 0) {
            size = Bios18.bios0x18_14(ldu16(lput + LIOPUT.seg), 0x104c, jis);
        } else {
            Cpumem.memr_writes(ldu16(lput + LIOPUT.seg), ldu16(lput + LIOPUT.off), Cpumem.mem + 1022208 + Lio_h.LIO_FONT + (pat - 1 << 4), 0x10);
            size = 0x0102;
        }
        st16(lput + LIOPUT.width, (size & 0xff00) >> 8 - 3);
        st16(lput + LIOPUT.height, (size & 0xff) << 3);
        st8(lput + LIOPUT.mode, ldu8(dat + GPUT2.mode));
        st8(lput + LIOPUT.sw, 0);
        if (ldu8(dat + GPUT2.mode) > 4 || ldu8(dat + GPUT2.colorsw) > 1) {
            leave(fp + 32);
            return Lio_h.LIO_ILLEGALFUNC;
        }
        if (ldu8(dat + GPUT2.colorsw) != 0) {
            if ((ldu8(lio + _GLIO.draw + LIODRAW.flag) & Lio_h.LIODRAW_MONO) != 0) {
                st8(lput + LIOPUT.fg, ldu8(dat + GPUT2.fg) != 0 ? 1 : 0);
                st8(lput + LIOPUT.bg, ldu8(dat + GPUT2.bg) != 0 ? 1 : 0);
            } else {
                if (ldu8(dat + GPUT2.fg) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax) || ldu8(dat + GPUT2.bg) >= ldu8(lio + _GLIO.draw + LIODRAW.palmax)) {
                    leave(fp + 32);
                    return Lio_h.LIO_ILLEGALFUNC;
                }
                st8(lput + LIOPUT.fg, ldu8(dat + GPUT2.fg));
                st8(lput + LIOPUT.bg, ldu8(dat + GPUT2.bg));
            }
        } else {
            st8(lput + LIOPUT.fg, ldu8(lio + _GLIO.work + LIOWORK.fgcolor));
            st8(lput + LIOPUT.bg, ldu8(lio + _GLIO.work + LIOWORK.bgcolor));
        }
        return leave(fp + 32, putsub(lio, lput));
    }
}

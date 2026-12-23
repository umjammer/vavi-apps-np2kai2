// ported from np2kai: io/gdc_pset.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.mem.Memegc;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.PAIR16;
import vavi.apps.np2kai2.struct._GDCPSET;
import vavi.apps.np2kai2.struct._GDCPSET_anon;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._GRCG;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.vram.Vram_h;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * gdc_pset.c
 */
@SuppressWarnings("unused")
public final class Gdc_pset {

    private Gdc_pset() {}

    public static final int psettbl = alloc(32, 4);

    public static final int fp__clear = fn((Fn.V_III) Gdc_pset::_clear);
    public static final int fp__complemnt = fn((Fn.V_III) Gdc_pset::_complemnt);
    public static final int fp__nop = fn((Fn.V_III) Gdc_pset::_nop);
    public static final int fp__replace0 = fn((Fn.V_III) Gdc_pset::_replace0);
    public static final int fp__replace1 = fn((Fn.V_III) Gdc_pset::_replace1);
    public static final int fp__set = fn((Fn.V_III) Gdc_pset::_set);
    public static final int fp_withegc = fn((Fn.V_III) Gdc_pset::withegc);
    public static final int fp_withrmw = fn((Fn.V_III) Gdc_pset::withrmw);
    public static final int fp_withtdw = fn((Fn.V_III) Gdc_pset::withtdw);

    /** initial values of the static data */
    public static void init_() {
        init32(psettbl, fp__replace0, fp__replace1);
        init32(psettbl + 8, fp__nop, fp__complemnt);
        init32(psettbl + 16, fp__nop, fp__clear);
        init32(psettbl + 24, fp__nop, fp__set);
    }

    public static void _nop(int pset, int addr, int bit) {
    }

    public static void _replace0(int pset, int addr, int bit) {
        st8(Vram.vramupdate + addr, ldu8(Vram.vramupdate + addr) | ldu8(pset + _GDCPSET.update + PAIR16.b));
        st8(ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr, ldu8(ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr) & ~(0x80 >> bit));
    }

    public static void _replace1(int pset, int addr, int bit) {
        st8(Vram.vramupdate + addr, ldu8(Vram.vramupdate + addr) | ldu8(pset + _GDCPSET.update + PAIR16.b));
        st8(ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr, (ldu8(ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr) | 0x80 >> bit) & 0xff);
    }

    public static void _complemnt(int pset, int addr, int bit) {
        st8(Vram.vramupdate + addr, ldu8(Vram.vramupdate + addr) | ldu8(pset + _GDCPSET.update + PAIR16.b));
        st8(ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr, (ldu8(ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr) ^ 0x80 >> bit) & 0xff);
    }

    public static void _clear(int pset, int addr, int bit) {
        st8(Vram.vramupdate + addr, ldu8(Vram.vramupdate + addr) | ldu8(pset + _GDCPSET.update + PAIR16.b));
        st8(ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr, ldu8(ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr) & ~(0x80 >> bit));
    }

    public static void _set(int pset, int addr, int bit) {
        st8(Vram.vramupdate + addr, ldu8(Vram.vramupdate + addr) | ldu8(pset + _GDCPSET.update + PAIR16.b));
        st8(ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr, (ldu8(ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr) | 0x80 >> bit) & 0xff);
    }

    /**
     * ---- grcg
     */
    public static void withtdw(int pset, int addr, int bit) {
        int ptr = 0;
        addr &= ~1;
        st16(Vram.vramupdate + addr, ldu16(Vram.vramupdate + addr) | ldu16(pset + _GDCPSET.update + PAIR16.w));
        ptr = ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr;
        st16(ptr + 0x0a8000, ldu16(Iocore.grcg + _GRCG.tile + PAIR16.w));
        st16(ptr + 0x0b0000, ldu16(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.w));
        st16(ptr + 0x0b8000, ldu16(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.w));
        st16(ptr + 0x0e0000, ldu16(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.w));
    }

    public static void withrmw(int pset, int addr, int bit) {
        int ptr = 0;
        int data = 0;
        int mask = 0;
        st8(Vram.vramupdate + addr, ldu8(Vram.vramupdate + addr) | ldu8(pset + _GDCPSET.update + PAIR16.b));
        ptr = ld32(pset + _GDCPSET.base + _GDCPSET_anon.ptr) + addr;
        data = 0x80 >> bit & 0xff;
        mask = ~data & 0xff;
        st8(ptr + 0x0a8000, ldu8(ptr + 0x0a8000) & mask);
        st8(ptr + 0x0a8000, ldu8(ptr + 0x0a8000) | data & ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
        st8(ptr + 0x0b0000, ldu8(ptr + 0x0b0000) & mask);
        st8(ptr + 0x0b0000, ldu8(ptr + 0x0b0000) | data & ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
        st8(ptr + 0x0b8000, ldu8(ptr + 0x0b8000) & mask);
        st8(ptr + 0x0b8000, ldu8(ptr + 0x0b8000) | data & ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
        st8(ptr + 0x0e0000, ldu8(ptr + 0x0e0000) & mask);
        st8(ptr + 0x0e0000, ldu8(ptr + 0x0e0000) | data & ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
    }

    /**
     * ---- egc
     */
    public static void withegc(int pset, int addr, int bit) {
        int data = 0;
        data = 0x80 >> bit & 0xffff;
        if ((addr & 1) != 0) {
            addr &= ~1;
            data = data << 8 & 0xffff;
        }
        Memegc.egc_writeword(ld32(pset + _GDCPSET.base + _GDCPSET_anon.addr) + addr, data);
    }

    public static void gdcpset_prepare(int pset, int csrw, int pat, int op) {
        int base = 0;
        int update = 0;
        if ((ld32(Vram.vramop + _VRAMOP.operate) & 1 << Vram_h.VOPBIT_EGC) != 0) {
            st32(pset + _GDCPSET.func, fp__nop);
            st32(pset + _GDCPSET.func + 4, fp_withegc);
            st32(pset + _GDCPSET.base + _GDCPSET_anon.addr, ld32(Gdc_sub.gdcplaneseg + (csrw >>> 14 & 3) * 4));
        } else {
            base = Cpumem.mem;
            if (ldu8(Iocore.gdcs + _GDCS.access) == 0) {
                update = 1;
            } else {
                base += 0x100000;
                update = 2;
            }
            op = op & 3;
            if ((ld32(Iocore.grcg + _GRCG.gdcwithgrcg) & 0x8) == 0) {
                st32(pset + _GDCPSET.func, ld32(psettbl + op * 8));
                st32(pset + _GDCPSET.func + 4, ld32(psettbl + op * 8 + 4));
                st32(pset + _GDCPSET.base + _GDCPSET_anon.ptr, base + ld32(Gdc_sub.gdcplaneseg + (csrw >>> 14 & 3) * 4));
            } else {
                st32(pset + _GDCPSET.func, fp__nop);
                st32(pset + _GDCPSET.func + 4, (ld32(Iocore.grcg + _GRCG.gdcwithgrcg) & 0x4) != 0 ? fp_withrmw : fp_withtdw);
                st32(pset + _GDCPSET.base + _GDCPSET_anon.ptr, base);
            }
            st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | update);
            st8(pset + _GDCPSET.update + PAIR16.b, update);
            st8(pset + _GDCPSET.update + PAIR16.b + 1, update);
        }
        st16(pset + _GDCPSET.pattern, pat);
        st16(pset + _GDCPSET.x, ((csrw & 0x3fff) % 40 << 4) + (csrw >>> 20 & 0x0f));
        st16(pset + _GDCPSET.y, (csrw & 0x3fff) / 40);
        st32(pset + _GDCPSET.dots, 0);
    }

    public static void gdcpset(int pset, int x, int y) {
        int dot = 0;
        dot = ldu16(pset + _GDCPSET.pattern) & 1;
        st16(pset + _GDCPSET.pattern, (ldu16(pset + _GDCPSET.pattern) >> 1) + (dot << 15) & 0xffff);
        st32(pset + _GDCPSET.dots, ld32(pset + _GDCPSET.dots) + 1);
        x = x;
        y = y;
        if (y > 409) {
            return;
        } else if (y == 409) {
            if (x >= 384) {
                return;
            }
        } else {
            if (x >= 640) {
                return;
            }
        }
        Fn.V_III(ld32(pset + _GDCPSET.func + dot * 4)).call(pset, y * 80 + (x >> 3), x & 7);
    }
}

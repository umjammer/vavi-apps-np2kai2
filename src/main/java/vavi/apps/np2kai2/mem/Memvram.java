// ported from np2kai: mem/memvram.c

package vavi.apps.np2kai2.mem;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PAIR16;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._GRCG;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * memvram.c
 */
@SuppressWarnings("unused")
public final class Memvram {

    private Memvram() {}

    public static final int fp_memrmw0_wr16 = fn((Fn.V_II) Memvram::memrmw0_wr16);
    public static final int fp_memrmw0_wr32 = fn((Fn.V_II) Memvram::memrmw0_wr32);
    public static final int fp_memrmw0_wr8 = fn((Fn.V_II) Memvram::memrmw0_wr8);
    public static final int fp_memrmw1_wr16 = fn((Fn.V_II) Memvram::memrmw1_wr16);
    public static final int fp_memrmw1_wr32 = fn((Fn.V_II) Memvram::memrmw1_wr32);
    public static final int fp_memrmw1_wr8 = fn((Fn.V_II) Memvram::memrmw1_wr8);
    public static final int fp_memtcr0_rd16 = fn((Fn.I_I) Memvram::memtcr0_rd16);
    public static final int fp_memtcr0_rd32 = fn((Fn.I_I) Memvram::memtcr0_rd32);
    public static final int fp_memtcr0_rd8 = fn((Fn.I_I) Memvram::memtcr0_rd8);
    public static final int fp_memtcr1_rd16 = fn((Fn.I_I) Memvram::memtcr1_rd16);
    public static final int fp_memtcr1_rd32 = fn((Fn.I_I) Memvram::memtcr1_rd32);
    public static final int fp_memtcr1_rd8 = fn((Fn.I_I) Memvram::memtcr1_rd8);
    public static final int fp_memtdw0_wr16 = fn((Fn.V_II) Memvram::memtdw0_wr16);
    public static final int fp_memtdw0_wr32 = fn((Fn.V_II) Memvram::memtdw0_wr32);
    public static final int fp_memtdw0_wr8 = fn((Fn.V_II) Memvram::memtdw0_wr8);
    public static final int fp_memtdw1_wr16 = fn((Fn.V_II) Memvram::memtdw1_wr16);
    public static final int fp_memtdw1_wr32 = fn((Fn.V_II) Memvram::memtdw1_wr32);
    public static final int fp_memtdw1_wr8 = fn((Fn.V_II) Memvram::memtdw1_wr8);
    public static final int fp_memvram0_rd16 = fn((Fn.I_I) Memvram::memvram0_rd16);
    public static final int fp_memvram0_rd32 = fn((Fn.I_I) Memvram::memvram0_rd32);
    public static final int fp_memvram0_rd8 = fn((Fn.I_I) Memvram::memvram0_rd8);
    public static final int fp_memvram0_wr16 = fn((Fn.V_II) Memvram::memvram0_wr16);
    public static final int fp_memvram0_wr32 = fn((Fn.V_II) Memvram::memvram0_wr32);
    public static final int fp_memvram0_wr8 = fn((Fn.V_II) Memvram::memvram0_wr8);
    public static final int fp_memvram1_rd16 = fn((Fn.I_I) Memvram::memvram1_rd16);
    public static final int fp_memvram1_rd32 = fn((Fn.I_I) Memvram::memvram1_rd32);
    public static final int fp_memvram1_rd8 = fn((Fn.I_I) Memvram::memvram1_rd8);
    public static final int fp_memvram1_wr16 = fn((Fn.V_II) Memvram::memvram1_wr16);
    public static final int fp_memvram1_wr32 = fn((Fn.V_II) Memvram::memvram1_wr32);
    public static final int fp_memvram1_wr8 = fn((Fn.V_II) Memvram::memvram1_wr8);

    /**
     * ---- functions
     */
    public static int memvram0_rd8(int address) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.vramwait));
        return ldu8(Cpumem.mem + (address + 0 * 0x100000));
    }

    public static int memvram1_rd8(int address) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.vramwait));
        return ldu8(Cpumem.mem + (address + 1 * 0x100000));
    }

    public static int memvram0_rd16(int address) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.vramwait));
        return ldu8(Cpumem.mem + address) | ldu8(Cpumem.mem + address + 1) << 8;
    }

    public static int memvram1_rd16(int address) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.vramwait));
        return ldu8(Cpumem.mem + address + 1048576) | ldu8(Cpumem.mem + address + 1048576 + 1) << 8;
    }

    public static int memvram0_rd32(int address) {
        return memvram0_rd16(address) | memvram0_rd16(address + 2) << 16;
    }

    public static int memvram1_rd32(int address) {
        return memvram1_rd16(address) | memvram1_rd16(address + 2) << 16;
    }

    public static void memvram0_wr8(int address, int value) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.vramwait));
        st8(Cpumem.mem + (address + 0 * 0x100000), value);
        st8(Vram.vramupdate + (address & 0x7fff), ldu8(Vram.vramupdate + (address & 0x7fff)) | 1 << 0);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 0);
    }

    public static void memvram1_wr8(int address, int value) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.vramwait));
        st8(Cpumem.mem + (address + 1 * 0x100000), value);
        st8(Vram.vramupdate + (address & 0x7fff), ldu8(Vram.vramupdate + (address & 0x7fff)) | 1 << 1);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 1);
    }

    public static void memvram0_wr16(int address, int value) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.vramwait));
        st8(Cpumem.mem + address, value & 0xff);
        st8(Cpumem.mem + address + 1, value >> 8);
        st8(Vram.vramupdate + (address & 0x7fff), ldu8(Vram.vramupdate + (address & 0x7fff)) | 1 << 0);
        st8(Vram.vramupdate + (address + 1 & 0x7fff), ldu8(Vram.vramupdate + (address + 1 & 0x7fff)) | 1 << 0);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 0);
    }

    public static void memvram1_wr16(int address, int value) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.vramwait));
        st8(Cpumem.mem + address + 1048576, value & 0xff);
        st8(Cpumem.mem + address + 1048576 + 1, value >> 8);
        st8(Vram.vramupdate + (address & 0x7fff), ldu8(Vram.vramupdate + (address & 0x7fff)) | 1 << 1);
        st8(Vram.vramupdate + (address + 1 & 0x7fff), ldu8(Vram.vramupdate + (address + 1 & 0x7fff)) | 1 << 1);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 1);
    }

    public static void memvram0_wr32(int address, int value) {
        memvram0_wr16(address, value & 0xffff);
        memvram0_wr16(address + 2, value >>> 16);
    }

    public static void memvram1_wr32(int address, int value) {
        memvram1_wr16(address, value & 0xffff);
        memvram1_wr16(address + 2, value >>> 16);
    }

    public static int memtcr0_rd8(int address) {
        int vram = 0;
        int ret = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        vram = Cpumem.mem + (address & 0x7fff);
        ret = 0;
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            ret = ret | ldu8(vram + 0x0a8000) ^ ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            ret = ret | ldu8(vram + 0x0b0000) ^ ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            ret = ret | ldu8(vram + 0x0b8000) ^ ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            ret = ret | ldu8(vram + 0x0e0000) ^ ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b);
        }
        return ret ^ 0xff;
    }

    public static int memtcr1_rd8(int address) {
        int vram = 0;
        int ret = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        vram = Cpumem.mem + (address & 0x7fff) + 1048576;
        ret = 0;
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            ret = ret | ldu8(vram + 0x0a8000) ^ ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            ret = ret | ldu8(vram + 0x0b0000) ^ ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            ret = ret | ldu8(vram + 0x0b8000) ^ ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            ret = ret | ldu8(vram + 0x0e0000) ^ ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b);
        }
        return ret ^ 0xff;
    }

    public static int memtcr0_rd16(int address) {
        int vram = 0;
        int ret = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        ret = 0;
        vram = Cpumem.mem + (address & 0x7fff);
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            ret = ret | (ldu8(vram + 0x0a8000) | ldu8(vram + 0x0a8000 + 1) << 8) ^ ldu16(Iocore.grcg + _GRCG.tile + PAIR16.w);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            ret = ret | (ldu8(vram + 0x0b0000) | ldu8(vram + 0x0b0000 + 1) << 8) ^ ldu16(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.w);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            ret = ret | (ldu8(vram + 0x0b8000) | ldu8(vram + 0x0b8000 + 1) << 8) ^ ldu16(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.w);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            ret = ret | (ldu8(vram + 0x0e0000) | ldu8(vram + 0x0e0000 + 1) << 8) ^ ldu16(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.w);
        }
        return ~ret & 0xffff;
    }

    public static int memtcr1_rd16(int address) {
        int vram = 0;
        int ret = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        ret = 0;
        vram = Cpumem.mem + (address & 0x7fff) + 1048576;
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            ret = ret | (ldu8(vram + 0x0a8000) | ldu8(vram + 0x0a8000 + 1) << 8) ^ ldu16(Iocore.grcg + _GRCG.tile + PAIR16.w);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            ret = ret | (ldu8(vram + 0x0b0000) | ldu8(vram + 0x0b0000 + 1) << 8) ^ ldu16(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.w);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            ret = ret | (ldu8(vram + 0x0b8000) | ldu8(vram + 0x0b8000 + 1) << 8) ^ ldu16(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.w);
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            ret = ret | (ldu8(vram + 0x0e0000) | ldu8(vram + 0x0e0000 + 1) << 8) ^ ldu16(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.w);
        }
        return ~ret & 0xffff;
    }

    public static int memtcr0_rd32(int address) {
        int r = memtcr0_rd16(address);
        r |= memtcr0_rd16(address + 2) << 16;
        return r;
    }

    public static int memtcr1_rd32(int address) {
        int r = memtcr1_rd16(address);
        r |= memtcr1_rd16(address + 2) << 16;
        return r;
    }

    public static void memrmw0_wr8(int address, int value) {
        int mask = 0;
        int vram = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        mask = ~value & 0xff;
        address = address & 0x7fff;
        st8(Vram.vramupdate + address, ldu8(Vram.vramupdate + address) | 1 << 0);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 0);
        vram = Cpumem.mem + address;
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            st8(vram + 0x0a8000, ldu8(vram + 0x0a8000) & mask);
            st8(vram + 0x0a8000, ldu8(vram + 0x0a8000) | value & ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            st8(vram + 0x0b0000, ldu8(vram + 0x0b0000) & mask);
            st8(vram + 0x0b0000, ldu8(vram + 0x0b0000) | value & ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            st8(vram + 0x0b8000, ldu8(vram + 0x0b8000) & mask);
            st8(vram + 0x0b8000, ldu8(vram + 0x0b8000) | value & ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            st8(vram + 0x0e0000, ldu8(vram + 0x0e0000) & mask);
            st8(vram + 0x0e0000, ldu8(vram + 0x0e0000) | value & ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
        }
    }

    public static void memrmw1_wr8(int address, int value) {
        int mask = 0;
        int vram = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        mask = ~value & 0xff;
        address = address & 0x7fff;
        st8(Vram.vramupdate + address, ldu8(Vram.vramupdate + address) | 1 << 1);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 1);
        vram = Cpumem.mem + address + 1048576;
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            st8(vram + 0x0a8000, ldu8(vram + 0x0a8000) & mask);
            st8(vram + 0x0a8000, ldu8(vram + 0x0a8000) | value & ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            st8(vram + 0x0b0000, ldu8(vram + 0x0b0000) & mask);
            st8(vram + 0x0b0000, ldu8(vram + 0x0b0000) | value & ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            st8(vram + 0x0b8000, ldu8(vram + 0x0b8000) & mask);
            st8(vram + 0x0b8000, ldu8(vram + 0x0b8000) | value & ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            st8(vram + 0x0e0000, ldu8(vram + 0x0e0000) & mask);
            st8(vram + 0x0e0000, ldu8(vram + 0x0e0000) | value & ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
        }
    }

    public static void memrmw0_wr16(int address, int value) {
        int vram = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        address = address & 0x7fff;
        st8(Vram.vramupdate + (address + 0), ldu8(Vram.vramupdate + (address + 0)) | 1 << 0);
        st8(Vram.vramupdate + (address + 1), ldu8(Vram.vramupdate + (address + 1)) | 1 << 0);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 0);
        vram = Cpumem.mem + address;
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            int tmp = 0;
            tmp = value & 0xff;
            st8(vram + 688128, ldu8(vram + 688128) & ~tmp);
            st8(vram + 688128, ldu8(vram + 688128) | tmp & ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
            tmp = value >> 8;
            st8(vram + 688129, ldu8(vram + 688129) & ~tmp);
            st8(vram + 688129, ldu8(vram + 688129) | tmp & ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            int tmp = 0;
            tmp = value & 0xff;
            st8(vram + 720896, ldu8(vram + 720896) & ~tmp);
            st8(vram + 720896, ldu8(vram + 720896) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
            tmp = value >> 8;
            st8(vram + 720897, ldu8(vram + 720897) & ~tmp);
            st8(vram + 720897, ldu8(vram + 720897) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            int tmp = 0;
            tmp = value & 0xff;
            st8(vram + 753664, ldu8(vram + 753664) & ~tmp);
            st8(vram + 753664, ldu8(vram + 753664) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
            tmp = value >> 8;
            st8(vram + 753665, ldu8(vram + 753665) & ~tmp);
            st8(vram + 753665, ldu8(vram + 753665) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            int tmp = 0;
            tmp = value & 0xff;
            st8(vram + 917504, ldu8(vram + 917504) & ~tmp);
            st8(vram + 917504, ldu8(vram + 917504) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
            tmp = value >> 8;
            st8(vram + 917505, ldu8(vram + 917505) & ~tmp);
            st8(vram + 917505, ldu8(vram + 917505) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
        }
    }

    public static void memrmw1_wr16(int address, int value) {
        int vram = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        address = address & 0x7fff;
        st8(Vram.vramupdate + (address + 0), ldu8(Vram.vramupdate + (address + 0)) | 1 << 1);
        st8(Vram.vramupdate + (address + 1), ldu8(Vram.vramupdate + (address + 1)) | 1 << 1);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 1);
        vram = Cpumem.mem + address + 1048576;
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            int tmp = 0;
            tmp = value & 0xff;
            st8(vram + 688128, ldu8(vram + 688128) & ~tmp);
            st8(vram + 688128, ldu8(vram + 688128) | tmp & ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
            tmp = value >> 8;
            st8(vram + 688129, ldu8(vram + 688129) & ~tmp);
            st8(vram + 688129, ldu8(vram + 688129) | tmp & ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            int tmp = 0;
            tmp = value & 0xff;
            st8(vram + 720896, ldu8(vram + 720896) & ~tmp);
            st8(vram + 720896, ldu8(vram + 720896) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
            tmp = value >> 8;
            st8(vram + 720897, ldu8(vram + 720897) & ~tmp);
            st8(vram + 720897, ldu8(vram + 720897) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            int tmp = 0;
            tmp = value & 0xff;
            st8(vram + 753664, ldu8(vram + 753664) & ~tmp);
            st8(vram + 753664, ldu8(vram + 753664) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
            tmp = value >> 8;
            st8(vram + 753665, ldu8(vram + 753665) & ~tmp);
            st8(vram + 753665, ldu8(vram + 753665) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            int tmp = 0;
            tmp = value & 0xff;
            st8(vram + 917504, ldu8(vram + 917504) & ~tmp);
            st8(vram + 917504, ldu8(vram + 917504) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
            tmp = value >> 8;
            st8(vram + 917505, ldu8(vram + 917505) & ~tmp);
            st8(vram + 917505, ldu8(vram + 917505) | tmp & ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
        }
    }

    public static void memrmw0_wr32(int address, int value) {
        memrmw0_wr16(address, value & 0xffff);
        memrmw0_wr16(address + 2, value >>> 16);
    }

    public static void memrmw1_wr32(int address, int value) {
        memrmw1_wr16(address, value & 0xffff);
        memrmw1_wr16(address + 2, value >>> 16);
    }

    public static void memtdw0_wr8(int address, int value) {
        int vram = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        address = address & 0x7fff;
        st8(Vram.vramupdate + address, ldu8(Vram.vramupdate + address) | 1 << 0);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 0);
        vram = Cpumem.mem + address;
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            st8(vram + 0x0a8000, ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            st8(vram + 0x0b0000, ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            st8(vram + 0x0b8000, ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            st8(vram + 0x0e0000, ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
        }
    }

    public static void memtdw1_wr8(int address, int value) {
        int vram = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        address = address & 0x7fff;
        st8(Vram.vramupdate + address, ldu8(Vram.vramupdate + address) | 1 << 1);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 1);
        vram = Cpumem.mem + address + 1048576;
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            st8(vram + 0x0a8000, ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            st8(vram + 0x0b0000, ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            st8(vram + 0x0b8000, ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            st8(vram + 0x0e0000, ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
        }
    }

    public static void memtdw0_wr16(int address, int value) {
        int vram = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        address = address & 0x7fff;
        st8(Vram.vramupdate + (address + 0), ldu8(Vram.vramupdate + (address + 0)) | 1 << 0);
        st8(Vram.vramupdate + (address + 1), ldu8(Vram.vramupdate + (address + 1)) | 1 << 0);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 0);
        vram = Cpumem.mem + address;
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            st8(vram + 688128, ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
            st8(vram + 688129, ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            st8(vram + 720896, ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
            st8(vram + 720897, ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            st8(vram + 753664, ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
            st8(vram + 753665, ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            st8(vram + 917504, ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
            st8(vram + 917505, ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
        }
    }

    public static void memtdw1_wr16(int address, int value) {
        int vram = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.grcgwait));
        address = address & 0x7fff;
        st8(Vram.vramupdate + (address + 0), ldu8(Vram.vramupdate + (address + 0)) | 1 << 1);
        st8(Vram.vramupdate + (address + 1), ldu8(Vram.vramupdate + (address + 1)) | 1 << 1);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | 1 << 1);
        vram = Cpumem.mem + address + 1048576;
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 1) == 0) {
            st8(vram + 688128, ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
            st8(vram + 688129, ldu8(Iocore.grcg + _GRCG.tile + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 2) == 0) {
            st8(vram + 720896, ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
            st8(vram + 720897, ldu8(Iocore.grcg + _GRCG.tile + 1 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 4) == 0) {
            st8(vram + 753664, ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
            st8(vram + 753665, ldu8(Iocore.grcg + _GRCG.tile + 2 * PAIR16.SIZEOF + PAIR16.b));
        }
        if ((ldu8(Iocore.grcg + _GRCG.modereg) & 8) == 0) {
            st8(vram + 917504, ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
            st8(vram + 917505, ldu8(Iocore.grcg + _GRCG.tile + 3 * PAIR16.SIZEOF + PAIR16.b));
        }
    }

    public static void memtdw0_wr32(int address, int value) {
        memtdw0_wr16(address, value & 0xffff);
        memtdw0_wr16(address + 2, value >>> 16);
    }

    public static void memtdw1_wr32(int address, int value) {
        memtdw1_wr16(address, value & 0xffff);
        memtdw1_wr16(address + 2, value >>> 16);
    }
}

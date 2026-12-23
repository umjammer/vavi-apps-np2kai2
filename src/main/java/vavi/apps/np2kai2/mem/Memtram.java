// ported from np2kai: mem/memtram.c

package vavi.apps.np2kai2.mem;

import vavi.apps.np2kai2.font.Font;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct._CGWINDOW;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * memtram.c
 */
@SuppressWarnings("unused")
public final class Memtram {

    private Memtram() {}

    public static final int fp_memtram_rd16 = fn((Fn.I_I) Memtram::memtram_rd16);
    public static final int fp_memtram_rd32 = fn((Fn.I_I) Memtram::memtram_rd32);
    public static final int fp_memtram_rd8 = fn((Fn.I_I) Memtram::memtram_rd8);
    public static final int fp_memtram_wr16 = fn((Fn.V_II) Memtram::memtram_wr16);
    public static final int fp_memtram_wr32 = fn((Fn.V_II) Memtram::memtram_wr32);
    public static final int fp_memtram_wr8 = fn((Fn.V_II) Memtram::memtram_wr8);

    public static int memtram_rd8(int address) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.tramwait));
        if (Integer.compareUnsigned(address, 0xa4000) < 0) {
            return ldu8(Cpumem.mem + address);
        } else if (Integer.compareUnsigned(address, 0xa5000) < 0) {
            if (Font.hf_codeul != 0) {
                Font.hook_fontrom(ld32(Iocore.cgwindow + _CGWINDOW.low));
                Font.hf_codeul = 0;
            }
            if ((address & 1) != 0) {
                return ldu8(Cpumem.mem + 0x110000 + (ld32(Iocore.cgwindow + _CGWINDOW.high) + (address >>> 1 & 0x0f)));
            } else {
                return ldu8(Cpumem.mem + 0x110000 + (ld32(Iocore.cgwindow + _CGWINDOW.low) + (address >>> 1 & 0x0f)));
            }
        }
        return ldu8(Cpumem.mem + address);
    }

    public static int memtram_rd16(int address) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.tramwait));
        if (Font.hf_codeul != 0) {
            Font.hook_fontrom(ld32(Iocore.cgwindow + _CGWINDOW.low));
            Font.hf_codeul = 0;
        }
        if (Integer.compareUnsigned(address, 0xa4000 - 1) < 0) {
            return ldu8(Cpumem.mem + address) | ldu8(Cpumem.mem + address + 1) << 8;
        } else if (address == 0xa3fff) {
            return ldu8(Cpumem.mem + address) + (ldu8(Cpumem.mem + 0x110000 + ld32(Iocore.cgwindow + _CGWINDOW.low)) << 8);
        } else if (Integer.compareUnsigned(address, 0xa4fff) < 0) {
            if ((address & 1) != 0) {
                int ret = 0;
                ret = ldu8(Cpumem.mem + 0x110000 + (ld32(Iocore.cgwindow + _CGWINDOW.high) + (address >>> 1 & 0x0f)));
                ret = ret + (ldu8(Cpumem.mem + 0x110000 + (ld32(Iocore.cgwindow + _CGWINDOW.low) + (address + 1 >>> 1 & 0x0f))) << 8) & 0xffff;
                return ret;
            } else {
                int ret = 0;
                ret = ldu8(Cpumem.mem + 0x110000 + (ld32(Iocore.cgwindow + _CGWINDOW.low) + (address >>> 1 & 0x0f)));
                ret = ret + (ldu8(Cpumem.mem + 0x110000 + (ld32(Iocore.cgwindow + _CGWINDOW.high) + (address >>> 1 & 0x0f))) << 8) & 0xffff;
                return ret;
            }
        } else if (address == 0xa4fff) {
            return ldu8(Cpumem.mem + 0xa5000) << 8 | ldu8(Cpumem.mem + 0x110000 + (ld32(Iocore.cgwindow + _CGWINDOW.high) + 15));
        }
        return ldu8(Cpumem.mem + address) | ldu8(Cpumem.mem + address + 1) << 8;
    }

    public static int memtram_rd32(int address) {
        int r = memtram_rd16(address);
        r |= memtram_rd16(address + 2) << 16;
        return r;
    }

    public static void memtram_wr8(int address, int value) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.tramwait));
        if (Integer.compareUnsigned(address, 0xa2000) < 0) {
            st8(Cpumem.mem + address, value);
            st8(Vram.tramupdate + (address >>> 1 & 0x0fff), ldu8(Vram.tramupdate + (address >>> 1 & 0x0fff)) | 1);
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | 1);
        } else if (Integer.compareUnsigned(address, 0xa3fe0) < 0) {
            if ((address & 1) == 0) {
                st8(Cpumem.mem + address, value);
                st8(Vram.tramupdate + (address >>> 1 & 0x0fff), ldu8(Vram.tramupdate + (address >>> 1 & 0x0fff)) | 3);
                st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | 1);
            }
        } else if (Integer.compareUnsigned(address, 0xa4000) < 0) {
            if ((address & 1) == 0) {
                if ((address & 2) == 0 || ldu8(Iocore.gdcs + _GDCS.msw_accessable) != 0) {
                    st8(Cpumem.mem + address, value);
                    st8(Vram.tramupdate + (address >>> 1 & 0x0fff), ldu8(Vram.tramupdate + (address >>> 1 & 0x0fff)) | 3);
                    st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | 1);
                }
            }
        } else if (Integer.compareUnsigned(address, 0xa5000) < 0) {
            if ((address & 1) != 0 && (ldu8(Iocore.cgwindow + _CGWINDOW.writable) & 1) != 0) {
                st8(Iocore.cgwindow + _CGWINDOW.writable, ldu8(Iocore.cgwindow + _CGWINDOW.writable) | 0x80);
                st8(Cpumem.mem + 0x110000 + (ld32(Iocore.cgwindow + _CGWINDOW.high) + (address >>> 1 & 0x0f)), value);
            }
        }
    }

    public static void memtram_wr16(int address, int value) {
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - ld32(Vram.vramop + _VRAMOP.tramwait));
        if (Integer.compareUnsigned(address, 0xa1fff) < 0) {
            st8(Cpumem.mem + address, value & 0xff);
            st8(Cpumem.mem + address + 1, value >> 8);
            st8(Vram.tramupdate + (address >>> 1 & 0x0fff), ldu8(Vram.tramupdate + (address >>> 1 & 0x0fff)) | 1);
            st8(Vram.tramupdate + (address + 1 >>> 1 & 0x0fff), ldu8(Vram.tramupdate + (address + 1 >>> 1 & 0x0fff)) | 1);
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | 1);
        } else if (address == 0xa1fff) {
            st8(Cpumem.mem + address, value & 0xff);
            st8(Cpumem.mem + address + 1, value >> 8);
            st8(Vram.tramupdate, ldu8(Vram.tramupdate) | 3);
            st8(Vram.tramupdate + 0xfff, ldu8(Vram.tramupdate + 0xfff) | 1);
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | 1);
        } else if (Integer.compareUnsigned(address, 0xa3fe0) < 0) {
            if ((address & 1) != 0) {
                address++;
                value = value >> 8;
            }
            st8(Cpumem.mem + address, value & 0xff);
            st8(Vram.tramupdate + (address >>> 1 & 0x0fff), ldu8(Vram.tramupdate + (address >>> 1 & 0x0fff)) | 3);
            st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | 3);
        } else if (Integer.compareUnsigned(address, 0xa3fff) < 0) {
            if ((address & 1) != 0) {
                address++;
                value = value >> 8;
            }
            if ((address & 2) == 0 || ldu8(Iocore.gdcs + _GDCS.msw_accessable) != 0) {
                st8(Cpumem.mem + address, value & 0xff);
                st8(Vram.tramupdate + (address >>> 1 & 0x0fff), ldu8(Vram.tramupdate + (address >>> 1 & 0x0fff)) | 3);
                st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | 3);
            }
        } else if (Integer.compareUnsigned(address, 0xa5000) < 0) {
            if ((address & 1) == 0) {
                value = value >> 8;
            }
            if ((ldu8(Iocore.cgwindow + _CGWINDOW.writable) & 1) != 0) {
                st8(Iocore.cgwindow + _CGWINDOW.writable, ldu8(Iocore.cgwindow + _CGWINDOW.writable) | 0x80);
                st8(Cpumem.mem + 0x110000 + (ld32(Iocore.cgwindow + _CGWINDOW.high) + (address >>> 1 & 0x0f)), value & 0xff);
            }
        }
    }

    public static void memtram_wr32(int address, int value) {
        memtram_wr16(address, value & 0xffff);
        memtram_wr16(address + 2, value >>> 16);
    }
}

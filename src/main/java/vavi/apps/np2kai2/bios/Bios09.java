// ported from np2kai: bios/bios09.c

package vavi.apps.np2kai2.bios;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bios09.c
 */
@SuppressWarnings("unused")
public final class Bios09 {

    private Bios09() {}

    public static void bios0x09_init() {
        Iocore.iocore_out8(0x43, 0x3a);
        // keyboard reset-high
        Iocore.iocore_out8(0x43, 0x32);
        // keyboard reset-low
        Iocore.iocore_out8(0x43, 0x16);
        // error reset
        Libc.memset(Cpumem.mem + 0x00502, 0, 0x20);
        Libc.memset(Cpumem.mem + 0x00528, 0, 0x13);
        st16(Cpumem.mem + Biosmem_h.MEMW_KB_SHIFT_TBL, 0x0e00);
        st16(Cpumem.mem + Biosmem_h.MEMW_KB_BUF_HEAD, 0x0502);
        st16(Cpumem.mem + Biosmem_h.MEMW_KB_BUF_TAIL, 0x0502);
        st16(Cpumem.mem + Biosmem_h.MEMW_KB_CODE_OFF, 0x0e00);
        st16(Cpumem.mem + Biosmem_h.MEMW_KB_CODE_SEG, 0xfd80);
    }

    public static void updateshiftkey() {
        int shiftsts = 0;
        int base = 0;
        shiftsts = ldu8(Cpumem.mem + Biosmem_h.MEMB_SHIFT_STS);
        st8(Cpumem.mem + Biosmem_h.MEMB_MSW6, ldu8(Cpumem.mem + Biosmem_h.MEMB_MSW6) & 0x3f);
        // KEYBOARD LED
        st8(Cpumem.mem + Biosmem_h.MEMB_MSW6, ldu8(Cpumem.mem + Biosmem_h.MEMB_MSW6) | shiftsts << 5 & 0xff);
        if ((shiftsts & 0x10) != 0) {
            base = 7;
        } else if ((shiftsts & 0x08) != 0) {
            base = 6;
        } else {
            base = shiftsts & 7;
            if (Integer.compareUnsigned(base, 6) >= 0) {
                base -= 2;
            }
        }
        base = 0x0e00 + base * 0x60;
        st16(Cpumem.mem + Biosmem_h.MEMW_KB_SHIFT_TBL, base & 0xffff);
    }

    public static void bios0x09() {
        int key = 0;
        int pos = 0;
        int bit = 0;
        int code = 0;
        int base = 0;
        int kbbuftail = 0;
        key = ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l);
        pos = (key & 0x7f) >> 3;
        bit = 1 << (key & 7);
        if ((key & 0x80) == 0) {
            st8(Cpumem.mem + (Biosmem_h.MEMX_KB_KY_STS + pos), ldu8(Cpumem.mem + (Biosmem_h.MEMX_KB_KY_STS + pos)) | bit);
            code = 0xffff;
            base = ldu16(Cpumem.mem + Biosmem_h.MEMW_KB_SHIFT_TBL);
            base += 0xfd800;
            if (key <= 0x51) {
                if (key == 0x51 || key == 0x35 || key == 0x3e) {
                    code = ldu8(Cpumem.mem + (base + key)) << 8;
                    if (code == 0xff00) {
                        code = 0xffff;
                    }
                } else {
                    code = ldu8(Cpumem.mem + (base + key));
                    if (code != 0xff) {
                        code = code + (key << 8) & 0xffff;
                    } else {
                        code = 0xffff;
                    }
                }
            } else if (key < 0x60) {
                if (key == 0x5e) {
                    // home
                    code = 0xae00;
                }
            } else {
                if (key == 0x60) {
                } else if (key == 0x61) {
                } else if (key < 0x70) {
                    code = ldu8(Cpumem.mem + (base + key - 0x0c)) << 8;
                    if (code == 0xff00) {
                        code = 0xffff;
                    }
                } else if (key == 0x70 || key == 0x7d) {
                    // シフトキーの場合左右の区別をしない
                    st8(Cpumem.mem + Biosmem_h.MEMB_SHIFT_STS, ldu8(Cpumem.mem + Biosmem_h.MEMB_SHIFT_STS) | 0x1);
                    updateshiftkey();
                } else if (key < 0x75) {
                    st8(Cpumem.mem + Biosmem_h.MEMB_SHIFT_STS, ldu8(Cpumem.mem + Biosmem_h.MEMB_SHIFT_STS) | bit);
                    updateshiftkey();
                }
            }
            if (code != 0xffff) {
                if (ldu8(Cpumem.mem + Biosmem_h.MEMB_KB_COUNT) < 0x10) {
                    st8(Cpumem.mem + Biosmem_h.MEMB_KB_COUNT, ldu8(Cpumem.mem + Biosmem_h.MEMB_KB_COUNT) + 1 & 0xff);
                    kbbuftail = ldu16(Cpumem.mem + Biosmem_h.MEMW_KB_BUF_TAIL);
                    st16(Cpumem.mem + kbbuftail, code);
                    kbbuftail += 2;
                    if (Integer.compareUnsigned(kbbuftail, 0x522) >= 0) {
                        kbbuftail = 0x502;
                    }
                    st16(Cpumem.mem + Biosmem_h.MEMW_KB_BUF_TAIL, kbbuftail & 0xffff);
                }
            }
        } else {
            st8(Cpumem.mem + (Biosmem_h.MEMX_KB_KY_STS + pos), ldu8(Cpumem.mem + (Biosmem_h.MEMX_KB_KY_STS + pos)) & ~bit);
            if (key >= 0xf0 && key < 0xf5 || key == 0xfd) {
                if (key == 0xf0 || key == 0xfd) {
                    // シフトキーの場合左右の区別をしない
                    st8(Cpumem.mem + Biosmem_h.MEMB_SHIFT_STS, ldu8(Cpumem.mem + Biosmem_h.MEMB_SHIFT_STS) & ~0x1);
                } else {
                    st8(Cpumem.mem + Biosmem_h.MEMB_SHIFT_STS, ldu8(Cpumem.mem + Biosmem_h.MEMB_SHIFT_STS) & ~bit);
                }
                updateshiftkey();
            }
        }
    }
}

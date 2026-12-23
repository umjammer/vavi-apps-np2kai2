// ported from np2kai: bios/bios1c.c

package vavi.apps.np2kai2.bios;

import vavi.apps.np2kai2.Calendar;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pic_h;
import vavi.apps.np2kai2.struct.BIOSIOEMU;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct._PIC;
import vavi.apps.np2kai2.struct._PICITEM;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bios1c.c
 */
@SuppressWarnings("unused")
public final class Bios1c {

    private Bios1c() {}

    public static void bios0x1c() {
        final int fp = enter(16);
        final int buf = fp + 0;
        switch (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.h)) {
        case 0x00:
            Calendar.calendar_get(buf);
            Cpumem.memr_writes(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), buf, 6);
            break;
        case 0x01:
            Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), buf, 6);
            st8(Cpumem.mem + Biosmem_h.MEMB_MSW8, ldu8(buf));
            Calendar.calendar_set(buf);
            break;
        case 0x02:
            st16(Cpumem.mem + 0x0001c, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
            st16(Cpumem.mem + 0x0001e, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg));
            st16(Cpumem.mem + 0x0058a, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w));
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                Bios.biosioemu_enq8(0x77, 0x36);
            } else {
                Iocore.iocore_out8(0x77, 0x36);
            }
            // FALLTHROUGH
        case 0x03:
            if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.protected_mode) != 0 && ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.vm86) != 0 && (ldu8(Bios.biosioemu + BIOSIOEMU.enable) & 0xf) != 0 && ((ldu8(Bios.biosioemu + BIOSIOEMU.active) >>> 4) & 0xf) != 0) {
                Bios.biosioemu_enq8(0x71, 0x00);
                if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0) {
                    Bios.biosioemu_enq8(0x71, 0x4e);
                } else {
                    Bios.biosioemu_enq8(0x71, 0x60);
                }
            } else {
                Iocore.iocore_out8(0x71, 0x00);
                if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0) {
                    Iocore.iocore_out8(0x71, 0x4e);
                } else {
                    Iocore.iocore_out8(0x71, 0x60);
                }
            }
            st8(Iocore.pic + _PIC.pi + _PICITEM.imr, ldu8(Iocore.pic + _PIC.pi + _PICITEM.imr) & ~Pic_h.PIC_SYSTEMTIMER);
            break;
        case 0x80:
            st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l, (ldu8(Cpumem.mem + 0x04F3) >> 6) - 1 & 0x3);
            // 経過日数
            {
                int hrtimertimeuint = 0;
                hrtimertimeuint = (ldu8(Cpumem.mem + 0x04F1) | ldu8(Cpumem.mem + 0x04F1 + 1) << 8 | ldu8(Cpumem.mem + 0x04F1 + 2) << 16 | ldu8(Cpumem.mem + 0x04F1 + 3) << 24) & 0x3fffff;
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, hrtimertimeuint >>> 16 & 0x3f);
                st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w, hrtimertimeuint & 0xffff);
            }
            break;
        case 0x81:
            st8(Cpumem.mem + 0x04F3, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 1 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & 0x3f | (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + REG32.b + REG32_anon.l) & 0x3) << 6);
            st8(Cpumem.mem + 0x04F1, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) & 0xff);
            st8(Cpumem.mem + 0x04F1 + 1, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 2 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) >> 8);
            break;
        }
        leave(fp + 16);
    }
}

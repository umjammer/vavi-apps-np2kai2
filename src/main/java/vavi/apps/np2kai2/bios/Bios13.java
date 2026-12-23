// ported from np2kai: bios/bios13.c

package vavi.apps.np2kai2.bios;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.io.Fdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.struct._PIC;
import vavi.apps.np2kai2.struct._PICITEM;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bios13.c
 */
@SuppressWarnings("unused")
public final class Bios13 {

    private Bios13() {}

    public static void bios0x13() {
        int status = 0;
        int result = 0;
        int p = 0;
        int drv = 0;
        int drvbit = 0;
        // TRACE_("BIOS", 0x13);
        Iocore.iocore_out8(0x08, 0x20);
        if (ldu8(Iocore.pic + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.isr) == 0) {
            Iocore.iocore_out8(0x00, 0x20);
        }
        status = Iocore.iocore_inp8(0x0090);
        while (true) {
            if ((status & Fdc_h.FDCSTAT_CB) == 0) {
                if ((status & (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO)) != Fdc_h.FDCSTAT_RQM) {
                    break;
                }
                Iocore.iocore_out8(0x0090 + 2, 0x08);
                status = Iocore.iocore_inp8(0x0090);
            }
            if ((status & (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO | Fdc_h.FDCSTAT_CB)) != (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO | Fdc_h.FDCSTAT_CB)) {
                break;
            }
            result = Iocore.iocore_inp8(0x0090 + 2);
            if (result == Fdc_h.FDCRLT_IC1) {
                break;
            }
            drv = result & 3;
            drvbit = 1 << drv & 0xff;
            p = Cpumem.mem + Biosmem_h.MEMX_DISK_RESULT + drv * 8;
            while (true) {
                st8(p++, result);
                status = Iocore.iocore_inp8(0x0090);
                if ((status & (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO | Fdc_h.FDCSTAT_CB)) != (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO | Fdc_h.FDCSTAT_CB)) {
                    break;
                }
                result = Iocore.iocore_inp8(0x0090 + 2);
            }
            st8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTL, ldu8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTL) | drvbit);
        }
        if ((ldu8(Cpumem.mem + Biosmem_h.MEMB_SYS_TYPE) & 0x10) != 0) {
            if (ldu8(Cpumem.mem + 0x00485) != 0) {
                if (st8(Cpumem.mem + 0x00485, ldu8(Cpumem.mem + 0x00485) - 1 & 0xff) == 0) {
                    st8(Cpumem.mem + 0x005a4, ldu8(Cpumem.mem + 0x005a4) | 0x0f);
                }
            }
        }
    }
}

// ported from np2kai: bios/bios12.c

package vavi.apps.np2kai2.bios;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.io.Fdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._PIC;
import vavi.apps.np2kai2.struct._PICITEM;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * bios12.c
 */
@SuppressWarnings("unused")
public final class Bios12 {

    private Bios12() {}

    public static void bios0x12() {
        int status = 0;
        int result = 0;
        int p = 0;
        int drv = 0;
        int drvbit = 0;
        // TRACE_("BIOS", 0x12);
        Iocore.iocore_out8(0x08, 0x20);
        if (ldu8(Iocore.pic + _PIC.pi + 1 * _PICITEM.SIZEOF + _PICITEM.isr) == 0) {
            Iocore.iocore_out8(0x00, 0x20);
        }
        // @TODO: 本来はセンスするまでベクタをセットしてはいけない (ココに来てはならない)
        if (((0x00c8 >> 4 ^ ldu8(Iocore.fdc + _FDC.chgreg)) & 1) != 0) {
            return;
        }
        status = Iocore.iocore_inp8(0x00c8);
        while (true) {
            if ((status & Fdc_h.FDCSTAT_CB) == 0) {
                if ((status & (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO)) != Fdc_h.FDCSTAT_RQM) {
                    break;
                }
                Iocore.iocore_out8(0x00c8 + 2, 0x08);
                status = Iocore.iocore_inp8(0x00c8);
            }
            if ((status & (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO | Fdc_h.FDCSTAT_CB)) != (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO | Fdc_h.FDCSTAT_CB)) {
                break;
            }
            result = Iocore.iocore_inp8(0x00c8 + 2);
            if (result == Fdc_h.FDCRLT_IC1) {
                if (ldu8(Cpumem.mem + 0x005d7) != 0) {
                    st8(Cpumem.mem + 0x005d7, ldu8(Cpumem.mem + 0x005d7) - 1 & 0xff);
                }
                break;
            }
            drv = result & 3;
            drvbit = 0x10 << drv & 0xff;
            if ((result & (Fdc_h.FDCRLT_IC1 | Fdc_h.FDCRLT_SE)) != 0) {
                p = Cpumem.mem + 0x005d8 + drv * 2;
            } else {
                p = Cpumem.mem + 0x005d0;
            }
            while (true) {
                st8(p++, result);
                status = Iocore.iocore_inp8(0x00c8);
                if ((status & (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO | Fdc_h.FDCSTAT_CB)) != (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO | Fdc_h.FDCSTAT_CB)) {
                    break;
                }
                result = Iocore.iocore_inp8(0x00c8 + 2);
            }
            st8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH, ldu8(Cpumem.mem + Biosmem_h.MEMB_DISK_INTH) | drvbit);
        }
    }
}

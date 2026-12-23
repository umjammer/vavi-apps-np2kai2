// ported from np2kai: cbus/cbuscore.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.io.Bmsio;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pegc;
import vavi.apps.np2kai2.network.Lgy98;
import vavi.apps.np2kai2.network.Net;
import vavi.apps.np2kai2.wab.Cirrus_vga;
import vavi.apps.np2kai2.wab.Wab;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cbuscore.c
 */
@SuppressWarnings("unused")
public final class Cbuscore {

    private Cbuscore() {}

    public static final int resetfn = alloc(56, 4);
    public static final int bindfn = alloc(56, 4);

    /** initial values of the static data */
    public static void init_() {
        init32(resetfn, Cbuspnp.fp_cbuspnp_reset, Ideio.fp_ideio_reset, Net.fp_np2net_reset, Lgy98.fp_lgy98_reset, Cirrus_vga.fp_pc98_cirrus_vga_reset, Wab.fp_np2wab_reset, Sasiio.fp_sasiio_reset, Scsiio.fp_scsiio_reset, Pc9861k.fp_pc9861k_reset, Gpibio.fp_gpibio_reset, Pegc.fp_pegc_reset, Mpu98ii.fp_mpu98ii_reset, Smpu98.fp_smpu98_reset, Bmsio.fp_bmsio_reset);
        init32(bindfn, Cbuspnp.fp_cbuspnp_bind, Ideio.fp_ideio_bind, Net.fp_np2net_bind, Lgy98.fp_lgy98_bind, Wab.fp_np2wab_bind, Cirrus_vga.fp_pc98_cirrus_vga_bind, Sasiio.fp_sasiio_bind, Scsiio.fp_scsiio_bind, Pc9861k.fp_pc9861k_bind, Gpibio.fp_gpibio_bind, Pegc.fp_pegc_bind, Mpu98ii.fp_mpu98ii_bind, Smpu98.fp_smpu98_bind, Bmsio.fp_bmsio_bind);
    }

    public static void cbuscore_reset(int pConfig) {
        Iocore.iocore_cbreset(resetfn, 56 / 4, pConfig);
    }

    public static void cbuscore_bind() {
        Iocore.iocore_cbbind(bindfn, 56 / 4);
    }

    public static void cbuscore_attachsndex(int port, int out, int inp) {
        int i = 0;
        int outfn = 0;
        int inpfn = 0;
        for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
            outfn = ld32(out + i * 4);
            if (outfn != 0) {
                Iocore.iocore_attachsndout(port, outfn);
            }
            inpfn = ld32(inp + i * 4);
            if (inpfn != 0) {
                Iocore.iocore_attachsndinp(port, inpfn);
            }
            port += 2;
        }
    }

    public static void cbuscore_detachsndex(int port) {
        int i = 0;
        for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
            Iocore.iocore_detachsndout(port);
            Iocore.iocore_detachsndinp(port);
            port += 2;
        }
    }
}

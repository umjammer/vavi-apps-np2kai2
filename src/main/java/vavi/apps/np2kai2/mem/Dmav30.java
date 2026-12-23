// ported from np2kai: mem/dmav30.c

package vavi.apps.np2kai2.mem;

import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.io.Dmac_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.DMAPROC;
import vavi.apps.np2kai2.struct._DMAC;
import vavi.apps.np2kai2.struct._DMACH;
import vavi.apps.np2kai2.struct._DMACH_anon;
import vavi.apps.np2kai2.struct._DMACH_anon_2;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * dmav30.c
 */
@SuppressWarnings("unused")
public final class Dmav30 {

    private Dmav30() {}

    public static void dmav30() {
        int ch = 0;
        int bit = 0;
        if (ldu8(Iocore.dmac + _DMAC.working) != 0) {
            ch = Iocore.dmac + _DMAC.dmach;
            bit = 1;
            do {
                if ((ldu8(Iocore.dmac + _DMAC.working) & bit) != 0) {
                    // DMA working !
                    if (ldu16(ch + _DMACH.leng + _DMACH_anon.w) == 0) {
                        st8(Iocore.dmac + _DMAC.stat, ldu8(Iocore.dmac + _DMAC.stat) | bit);
                        st8(Iocore.dmac + _DMAC.working, ldu8(Iocore.dmac + _DMAC.working) & ~bit);
                        Fn.I_I(ld32(ch + _DMACH.proc + DMAPROC.extproc)).call(Dmac_h.DMAEXT_END);
                    }
                    st16(ch + _DMACH.leng + _DMACH_anon.w, ldu16(ch + _DMACH.leng + _DMACH_anon.w) - 1 & 0xffff);
                    switch (ldu8(ch + _DMACH.mode) & 0x0c) {
                    case 0x00:
                        Fn.I_(ld32(ch + _DMACH.proc + DMAPROC.inproc)).call();
                        break;
                    case 0x04:
                        Cpumem.memp_write8(ld32(ch + _DMACH.adrs + _DMACH_anon_2.d), Fn.I_(ld32(ch + _DMACH.proc + DMAPROC.inproc)).call());
                        break;
                    default:
                        Fn.V_I(ld32(ch + _DMACH.proc + DMAPROC.outproc)).call(Cpumem.memp_read8(ld32(ch + _DMACH.adrs + _DMACH_anon_2.d)));
                        break;
                    }
                    st16(ch + _DMACH.adrs + _DMACH_anon_2.w, ldu16(ch + _DMACH.adrs + _DMACH_anon_2.w) + ((ldu8(ch + _DMACH.mode) & 0x20) != 0 ? -1 : 1) & 0xffff);
                }
                ch += _DMACH.SIZEOF;
                bit = bit << 1 & 0xff;
            } while ((bit & 0x0f) != 0);
        }
    }
}

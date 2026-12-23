// ported from np2kai: io/cpuio.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Paging;
import vavi.apps.np2kai2.struct.CPU_STAT;
import vavi.apps.np2kai2.struct.CPU_SYSREGS;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._EPSONIO;
import vavi.apps.np2kai2.struct._NMIIO;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cpuio.c
 */
@SuppressWarnings("unused")
public final class Cpuio {

    private Cpuio() {}

    public static final int cpuioof0 = alloc(32, 4);
    public static final int cpuioif0 = alloc(32, 4);

    public static final int fp_cpuio_bind = fn((Fn.V_) Cpuio::cpuio_bind);
    public static final int fp_cpuio_if0 = fn((Fn.I_I) Cpuio::cpuio_if0);
    public static final int fp_cpuio_if2 = fn((Fn.I_I) Cpuio::cpuio_if2);
    public static final int fp_cpuio_if6 = fn((Fn.I_I) Cpuio::cpuio_if6);
    public static final int fp_cpuio_of0 = fn((Fn.V_II) Cpuio::cpuio_of0);
    public static final int fp_cpuio_of2 = fn((Fn.V_II) Cpuio::cpuio_of2);
    public static final int fp_cpuio_of6 = fn((Fn.V_II) Cpuio::cpuio_of6);

    /** initial values of the static data */
    public static void init_() {
        init32(cpuioof0, fp_cpuio_of0, fp_cpuio_of2, 0, fp_cpuio_of6);
        init32(cpuioif0, fp_cpuio_if0, fp_cpuio_if2, 0, fp_cpuio_if6);
    }

    /**
     * #ifdef SUPPORT_IDEIO
     * #include	<fdd/sxsi.h>
     * int ide_f0portread = 0;
     * #endif
     * ---- I/O
     */
    public static void cpuio_of0(int port, int dat) {
        st8(Iocore.epsonio + _EPSONIO.cpumode, (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_sysregs + CPU_SYSREGS.cr0) & 1) != 0 ? 'P' : 'R');
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask, 1 == 0 ? 0xffffffff : 0x000fffff);
            Paging.tlb_flush_all();
        }
        st8(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.resetreq, 1);
        Nevent.nevent_forceexit();
    }

    public static void cpuio_of1(int port, int dat) {
        // #ifdef SUPPORT_IDEIO
        // ide_f0portread = 1;
        // #endif
    }

    public static void cpuio_of2(int port, int dat) {
        {
            st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask, 1 == 1 ? 0xffffffff : 0x000fffff);
            Paging.tlb_flush_all();
        }
    }

    public static int cpuio_if0(int port) {
        int ret = 0;
        if ((ld32(Pccore.pccore + PCCORE.sound) & 0x80) == 0) {
            ret = 0x00;
        } else {
            // for AMD-98
            ret = 0x18;
        }
        // #ifdef SUPPORT_IDEIO
        // ret |= 0x20;
        // if(ide_f0portread){
        // if(sxsi_getdevtype(0)!=SXSIDEV_NC){
        // ret &= ~0x20;
        // }
        // ide_f0portread--;
        // }else{
        // if(sxsi_getdevtype(2)!=SXSIDEV_NC){
        // ret &= ~0x20;
        // }
        // }
        // #endif
        return ret;
    }

    public static int cpuio_if2(int port) {
        int ret = 0;
        ret = 0xff;
        ret = ret - (ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask) >>> 20 & 1) & 0xff;
        return ret;
    }

    public static void cpuio_of6(int port, int dat) {
        switch (dat) {
        case 0x02:
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask, 1 == 1 ? 0xffffffff : 0x000fffff);
                Paging.tlb_flush_all();
            }
            break;
        case 0x03:
            {
                st32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask, 1 == 0 ? 0xffffffff : 0x000fffff);
                Paging.tlb_flush_all();
            }
            break;
        }
    }

    public static int cpuio_if6(int port) {
        int ret = 0;
        ret = 0x00;
        if ((ld32(Ia32.i386core + I386CORE.s + I386STAT.cpu_stat + CPU_STAT.adrsmask) & 1 << 20) == 0) {
            ret = ret | 0x01;
        }
        if (ld32(Iocore.nmiio + _NMIIO.enable) != 0) {
            ret = ret | 0x02;
        }
        return ret;
    }

    public static void cpuio_bind() {
        Iocore.iocore_attachsysoutex(0x00f0, 0x0cf1, cpuioof0, 8);
        Iocore.iocore_attachsysinpex(0x00f0, 0x0cf1, cpuioif0, 8);
    }
}

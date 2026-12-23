// ported from np2kai: io/sysport.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.sound.Beepc;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._RS232C;
import vavi.apps.np2kai2.struct._SYSPORT;
import vavi.apps.np2kai2.struct._UPD4990;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * sysport.c
 */
@SuppressWarnings("unused")
public final class Sysport {

    private Sysport() {}

    /**
     * ---- I/F
     */
    public static final int syspo31 = alloc(16, 4);
    public static final int syspi31 = alloc(16, 4);

    public static final int fp_sysp_i31 = fn((Fn.I_I) Sysport::sysp_i31);
    public static final int fp_sysp_i33 = fn((Fn.I_I) Sysport::sysp_i33);
    public static final int fp_sysp_i35 = fn((Fn.I_I) Sysport::sysp_i35);
    public static final int fp_sysp_o35 = fn((Fn.V_II) Sysport::sysp_o35);
    public static final int fp_sysp_o37 = fn((Fn.V_II) Sysport::sysp_o37);
    public static final int fp_systemport_bind = fn((Fn.V_) Sysport::systemport_bind);
    public static final int fp_systemport_reset = fn((Fn.V_I) Sysport::systemport_reset);

    /** initial values of the static data */
    public static void init_() {
        init32(syspo31, 0, 0, fp_sysp_o35, fp_sysp_o37);
        init32(syspi31, fp_sysp_i31, fp_sysp_i33, fp_sysp_i35);
    }

    /**
     * ---- I/O
     */
    public static void sysp_o35(int port, int dat) {
        // int intreq = 0;
        if (((ldu8(Iocore.sysport + _SYSPORT.c) ^ dat) & 0x04) != 0) {
            // ver0.29
            st8(Iocore.rs232c + _RS232C.send, 1);
        }
        // if((sysport.c & 1) && !(dat & 1)){
        // if(rs232c.result & 2){
        // intreq = 1;
        // }
        // }
        // if((sysport.c & 2) && !(dat & 2)){
        // if(rs232c.result & 4){
        // intreq = 1;
        // }
        // }
        // if((sysport.c & 4) && !(dat & 4)){
        // if(rs232c.result & 1){
        // intreq = 1;
        // }
        // }
        // if(intreq){
        // pic_setirq(4);
        // }
        st8(Iocore.sysport + _SYSPORT.c, dat);
        Beepc.beep_oneventset();
    }

    public static void sysp_o37(int port, int dat) {
        int bit = 0;
        if ((dat & 0xf0) == 0) {
            bit = 1 << (dat >> 1) & 0xff;
            if ((dat & 1) != 0) {
                st8(Iocore.sysport + _SYSPORT.c, ldu8(Iocore.sysport + _SYSPORT.c) | bit);
            } else {
                st8(Iocore.sysport + _SYSPORT.c, ldu8(Iocore.sysport + _SYSPORT.c) & ~bit);
            }
            if (bit == 0x04) {
                // ver0.29
                st8(Iocore.rs232c + _RS232C.send, 1);
                if ((ldu8(Iocore.rs232c + _RS232C.result) & 2) != 0) {
                    Pic.pic_setirq(4);
                }
            } else if (bit == 0x08) {
                Beepc.beep_oneventset();
            }
        }
    }

    public static int sysp_i31(int port) {
        return ldu8(Pccore.pccore + PCCORE.dipsw + 1);
    }

    public static int sysp_i33(int port) {
        int ret = 0;
        ret = (~ldu8(Pccore.pccore + PCCORE.dipsw) & 1) << 3;
        ret = ret | Serial.rs232c_stat() & 0xe0;
        ret = ret | ldu8(Iocore.uPD4990 + _UPD4990.cdat);
        return ret;
    }

    public static int sysp_i35(int port) {
        return ldu8(Iocore.sysport + _SYSPORT.c);
    }

    public static void systemport_reset(int pConfig) {
        st8(Iocore.sysport + _SYSPORT.c, 0xf9);
        Beepc.beep_oneventset();
    }

    public static void systemport_bind() {
        Iocore.iocore_attachsysoutex(0x0031, 0xcf1, syspo31, 4);
        Iocore.iocore_attachsysinpex(0x0031, 0xcf1, syspi31, 4);
    }
}

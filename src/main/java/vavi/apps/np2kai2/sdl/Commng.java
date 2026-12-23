// ported from np2kai: sdl/commng.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.generic.Cmjasts;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.COMCFG;
import vavi.apps.np2kai2.struct.NP2OSCFG;
import vavi.apps.np2kai2.struct._COMMNG;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * commng.c
 */
@SuppressWarnings("unused")
public final class Commng {

    private Commng() {}

    public static final int com_nc = alloc(_COMMNG.SIZEOF, 4);

    public static final int fp_ncbeginblocktranster = fn((Fn.V_I) Commng::ncbeginblocktranster);
    public static final int fp_ncendblocktranster = fn((Fn.V_I) Commng::ncendblocktranster);
    public static final int fp_ncgetstat = fn((Fn.I_I) Commng::ncgetstat);
    public static final int fp_nclastwritesuccess = fn((Fn.I_I) Commng::nclastwritesuccess);
    public static final int fp_ncmsg = fn((Fn.I_III) Commng::ncmsg);
    public static final int fp_ncread = fn((Fn.I_II) Commng::ncread);
    public static final int fp_ncrelease = fn((Fn.V_I) Commng::ncrelease);
    public static final int fp_ncwrite = fn((Fn.I_II) Commng::ncwrite);
    public static final int fp_ncwriteretry = fn((Fn.I_I) Commng::ncwriteretry);

    /** initial values of the static data */
    public static void init_() {
        st32(com_nc + _COMMNG.connect, Commng_h.COMCONNECT_OFF);
        st32(com_nc + _COMMNG.read, fp_ncread);
        st32(com_nc + _COMMNG.write, fp_ncwrite);
        st32(com_nc + _COMMNG.writeretry, fp_ncwriteretry);
        st32(com_nc + _COMMNG.beginblocktranster, fp_ncbeginblocktranster);
        st32(com_nc + _COMMNG.endblocktranster, fp_ncendblocktranster);
        st32(com_nc + _COMMNG.lastwritesuccess, fp_nclastwritesuccess);
        st32(com_nc + _COMMNG.getstat, fp_ncgetstat);
        st32(com_nc + _COMMNG.msg, fp_ncmsg);
        st32(com_nc + _COMMNG.release, fp_ncrelease);
    }

    /**
     * ---- non connect
     */
    public static int ncread(int self, int data) {
        return 0;
    }

    public static int ncwrite(int self, int data) {
        return 0;
    }

    public static int ncwriteretry(int self) {
        return 1;
    }

    public static void ncbeginblocktranster(int self) {
        return;
    }

    public static void ncendblocktranster(int self) {
        return;
    }

    public static int nclastwritesuccess(int self) {
        return 1;
    }

    public static int ncgetstat(int self) {
        return 0xf0;
    }

    public static int ncmsg(int self, int msg, int param) {
        return 0;
    }

    public static void ncrelease(int self) {
        // Nothing to do
    }

    public static void commng_initialize() {
        Cmmidi.cmmidi_initailize();
    }

    public static int commng_create(int device, int onReset) {
        int ret = 0;
        int cfg = 0;
        ret = 0;
        switch (device) {
        case Commng_h.COMCREATE_SERIAL:
            cfg = Np2.np2oscfg + NP2OSCFG.com;
            break;
        case Commng_h.COMCREATE_PC9861K1:
            cfg = Np2.np2oscfg + NP2OSCFG.com + 1 * COMCFG.SIZEOF;
            break;
        case Commng_h.COMCREATE_PC9861K2:
            cfg = Np2.np2oscfg + NP2OSCFG.com + 2 * COMCFG.SIZEOF;
            break;
            // __LIBRETRO__
        case Commng_h.COMCREATE_MPU98II:
            cfg = Np2.np2oscfg + NP2OSCFG.mpu;
            break;
        case Commng_h.COMCREATE_SMPU98_A:
            cfg = Np2.np2oscfg + NP2OSCFG.smpuA;
            break;
        case Commng_h.COMCREATE_SMPU98_B:
            cfg = Np2.np2oscfg + NP2OSCFG.smpuB;
            break;
        case Commng_h.COMCREATE_PRINTER:
            cfg = 0;
            if (ldu8(Np2.np2oscfg + NP2OSCFG.jastsnd) != 0) {
                ret = Cmjasts.cmjasts_create();
            }
            break;
            // __LIBRETRO__
        default:
            cfg = 0;
            break;
        }
        if (cfg != 0) {
            if (ldu8(cfg + COMCFG.port) >= Commng_h.COMPORT_COM1 && ldu8(cfg + COMCFG.port) <= Commng_h.COMPORT_COM4) {
                if (onReset != 0) {
                    return 0;
                }
                ret = Cmserial.cmserial_create(ldu8(cfg + COMCFG.port) - Commng_h.COMPORT_COM1 + 1, ldu8(cfg + COMCFG.param), ld32(cfg + COMCFG.speed));
            } else if (ldu8(cfg + COMCFG.port) == Commng_h.COMPORT_MIDI) {
                if (onReset != 0) {
                    return 0;
                }
                ret = Cmmidi.cmmidi_create(device, cfg + COMCFG.mout, cfg + COMCFG.min, cfg + COMCFG.mdl);
                if (ret != 0) {
                    Fn.I_III(ld32(ret + _COMMNG.msg)).call(ret, Commng_h.COMMSG_MIMPIDEFFILE, cfg + COMCFG.def);
                    Fn.I_III(ld32(ret + _COMMNG.msg)).call(ret, Commng_h.COMMSG_MIMPIDEFEN, ldu8(cfg + COMCFG.def_en));
                }
            }
        }
        if (ret != 0) {
            return ret;
        }
        return com_nc;
    }

    public static void commng_destroy(int hdl) {
        if (hdl != 0) {
            if (ld32(hdl + _COMMNG.release) != 0) {
                Fn.V_I(ld32(hdl + _COMMNG.release)).call(hdl);
            }
        }
    }
}

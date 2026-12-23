// ported from np2kai: io/printif.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Pccore_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.sdl.Commng;
import vavi.apps.np2kai2.sdl.Commng_h;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._COMMNG;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * printif.c
 */
@SuppressWarnings("unused")
public final class Printif {

    private Printif() {}

    public static int cm_prt;
    public static int lastData = 0xff;
    public static int i44Data = 0x00;
    public static int selectBusyFlag = 0;
    public static int selectCounter = 0;
    public static int prtIEEE_data = 0xff;
    public static int prtIEEE_status = 0x00;
    public static int prtIEEE_control = 0x00;
    public static int prtIEEE_mode = 0x00;
    public static int i14bData = 0xff;
    public static int i14dData = 0x00;
    public static int i14eData = 0x01;
    /**
     * ---- I/F
     */
    public static final int prto40 = alloc(16, 4);
    public static final int prti40 = alloc(16, 4);

    public static final int fp_printif_bind = fn((Fn.V_) Printif::printif_bind);
    public static final int fp_printif_reset = fn((Fn.V_I) Printif::printif_reset);
    public static final int fp_prt_i140 = fn((Fn.I_I) Printif::prt_i140);
    public static final int fp_prt_i141 = fn((Fn.I_I) Printif::prt_i141);
    public static final int fp_prt_i142 = fn((Fn.I_I) Printif::prt_i142);
    public static final int fp_prt_i149 = fn((Fn.I_I) Printif::prt_i149);
    public static final int fp_prt_i14b = fn((Fn.I_I) Printif::prt_i14b);
    public static final int fp_prt_i14c = fn((Fn.I_I) Printif::prt_i14c);
    public static final int fp_prt_i14d = fn((Fn.I_I) Printif::prt_i14d);
    public static final int fp_prt_i14e = fn((Fn.I_I) Printif::prt_i14e);
    public static final int fp_prt_i40 = fn((Fn.I_I) Printif::prt_i40);
    public static final int fp_prt_i42 = fn((Fn.I_I) Printif::prt_i42);
    public static final int fp_prt_i44 = fn((Fn.I_I) Printif::prt_i44);
    public static final int fp_prt_o140 = fn((Fn.V_II) Printif::prt_o140);
    public static final int fp_prt_o141 = fn((Fn.V_II) Printif::prt_o141);
    public static final int fp_prt_o142 = fn((Fn.V_II) Printif::prt_o142);
    public static final int fp_prt_o149 = fn((Fn.V_II) Printif::prt_o149);
    public static final int fp_prt_o14b = fn((Fn.V_II) Printif::prt_o14b);
    public static final int fp_prt_o14c = fn((Fn.V_II) Printif::prt_o14c);
    public static final int fp_prt_o14d = fn((Fn.V_II) Printif::prt_o14d);
    public static final int fp_prt_o14e = fn((Fn.V_II) Printif::prt_o14e);
    public static final int fp_prt_o40 = fn((Fn.V_II) Printif::prt_o40);
    public static final int fp_prt_o44 = fn((Fn.V_II) Printif::prt_o44);

    /** initial values of the static data */
    public static void init_() {
        init32(prto40, fp_prt_o40, 0, fp_prt_o44);
        init32(prti40, fp_prt_i40, fp_prt_i42, fp_prt_i44);
    }

    /**
     * ---- I/O
     */
    public static void prt_o40(int port, int dat) {
        int prt = 0;
        prt = cm_prt;
        if (prt == 0) {
            prt = Commng.commng_create(Commng_h.COMCREATE_PRINTER, 1 == 0 ? 1 : 0);
            cm_prt = prt;
        }
        Fn.I_II(ld32(prt + _COMMNG.write)).call(prt, dat);
        lastData = dat;
        if (lastData == 0x11) {
            // DC1 Select
            // WORKAROUND: 制御文字でDC1
            // Selectを連続で送ってきているときはBUSYを一時的に立てる。本当はプリンタコマンドのSELECTに応答すべき？
            if (selectCounter > 5) {
                selectBusyFlag = 1;
            } else {
                selectCounter++;
            }
        } else {
            selectCounter = 0;
        }
    }

    public static void prt_o44(int port, int dat) {
        if ((i44Data & 0x80) == 0 && (dat & 0x80) != 0) {
        }
        i44Data = dat;
    }

    public static int prt_i40(int port) {
        return lastData;
    }

    public static int prt_i42(int port) {
        int ret = 0;
        ret = 0x84;
        if ((ldu8(Pccore.pccore + PCCORE.cpumode) & Pccore_h.CPUMODE_8MHZ) != 0) {
            ret = ret | 0x20;
        }
        if ((ldu8(Pccore.pccore + PCCORE.dipsw) & 4) != 0) {
            ret = ret | 0x10;
        }
        if ((ldu8(Pccore.pccore + PCCORE.dipsw) & 0x80) != 0) {
            ret = ret | 0x08;
        }
        if ((ldu8(Pccore.pccore + PCCORE.model) & Pccore_h.PCMODEL_EPSON) == 0) {
            if ((ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_type) & 0x01) != 0) {
                ret = ret | 0x02;
            }
        } else {
            if ((ldu8(Pccore.pccore + PCCORE.dipsw + 2) & 0x80) != 0) {
                ret = ret | 0x02;
            }
        }
        if (selectBusyFlag != 0) {
            // Selectすると一瞬だけBusyが立つ（負論理なのでビットは0になる）らしい
            ret = ret & ~0x04;
            selectBusyFlag = 0;
        }
        return ret;
    }

    public static int prt_i44(int port) {
        return i44Data;
    }

    public static void prt_o140(int port, int dat) {
        prtIEEE_data = dat;
    }

    public static void prt_o141(int port, int dat) {
    }

    public static void prt_o142(int port, int dat) {
        if ((prtIEEE_control & 0x01) == 0 && (dat & 0x01) != 0) {
            int prt = 0;
            prt = cm_prt;
            if (prt == 0) {
                prt = Commng.commng_create(Commng_h.COMCREATE_PRINTER, 1 == 0 ? 1 : 0);
                cm_prt = prt;
            }
            Fn.I_II(ld32(prt + _COMMNG.write)).call(prt, prtIEEE_data);
            prtIEEE_status = prtIEEE_status & ~0x40;
        }
        if ((prtIEEE_control & 0x04) != 0 && (dat & 0x04) == 0) {
            int prt = 0;
            prt = cm_prt;
            if (prt != 0) {
                Fn.I_III(ld32(prt + _COMMNG.msg)).call(prt, Commng_h.COMMSG_REOPEN, 0);
            }
        }
        prtIEEE_control = dat;
    }

    public static void prt_o149(int port, int dat) {
        prtIEEE_mode = dat;
    }

    public static void prt_o14b(int port, int dat) {
        // if ((i149Data & 0x10)) return;
        i14bData = dat;
    }

    public static void prt_o14c(int port, int dat) {
        int prt = 0;
        // if ((i149Data & 0x10)) return;
        // if ((i14eData & 0xe0) == 0x40) {
        // prt = cm_prt;
        // if (prt == NULL) {
        // prt = commng_create(COMCREATE_PRINTER, FALSE);
        // cm_prt = prt;
        // }
        // prt->write(prt, (UINT8)dat);
        // }
    }

    public static void prt_o14d(int port, int dat) {
        // if ((i149Data & 0x10)) return;
        i14dData = dat;
    }

    public static void prt_o14e(int port, int dat) {
        // if ((i149Data & 0x10)) return;
        i14eData = dat & 0xfc | i14eData & 0x3;
    }

    public static int prt_i140(int port) {
        // if ((i149Data & 0x10)) return 0xff;
        return prtIEEE_data;
    }

    public static int prt_i141(int port) {
        int prt = 0;
        int ret = prtIEEE_status | 0x80 | 0x08;
        prtIEEE_status = prtIEEE_status | 0x40;
        // XXX: ACKは読んだら戻す
        if ((prtIEEE_control & 0x08) != 0) {
            ret = ret | 0x10;
        }
        // if ((i149Data & 0x10)) return 0xff;
        prt = cm_prt;
        if (prt == 0) {
            prt = Commng.commng_create(Commng_h.COMCREATE_PRINTER, 1 == 0 ? 1 : 0);
            cm_prt = prt;
            if (prt == 0) {
                ret = ret & ~0x10;
            }
        }
        return ret;
    }

    public static int prt_i142(int port) {
        // if ((i149Data & 0x10)) return 0xff;
        return prtIEEE_control;
    }

    public static int prt_i149(int port) {
        return prtIEEE_mode;
    }

    public static int prt_i14b(int port) {
        // if ((i149Data & 0x10)) return 0xff;
        return i14bData;
    }

    public static int prt_i14c(int port) {
        // if ((i149Data & 0x10)) return 0xff;
        return 0xff;
    }

    public static int prt_i14d(int port) {
        // if ((i149Data & 0x10)) return 0xff;
        return i14dData;
    }

    public static int prt_i14e(int port) {
        // if ((i149Data & 0x10)) return 0xff;
        return i14eData;
    }

    public static void printif_reset(int pConfig) {
        Commng.commng_destroy(cm_prt);
        cm_prt = 0;
        // 適当な初期値
        selectBusyFlag = 0;
        prtIEEE_data = 0xff;
        prtIEEE_status = 0x00;
        prtIEEE_control = 0x00;
        prtIEEE_mode = 0x00;
        // 謎: Undocでbit 4は1=拡張パラレルポートモード,
        // 0=簡易セントロニクスモード（デフォルト）ということになっているが、Win2000は何も設定せずに拡張のポートへアクセスしに来る？？
        i14bData = 0xff;
        i14dData = 0x00;
        i14eData = 0x01;
    }

    public static void printif_bind() {
        Iocore.iocore_attachsysoutex(0x0040, 0x0cf1, prto40, 4);
        Iocore.iocore_attachsysinpex(0x0040, 0x0cf1, prti40, 4);
        Iocore.iocore_attachout(0x0140, fp_prt_o140);
        Iocore.iocore_attachout(0x0141, fp_prt_o141);
        Iocore.iocore_attachout(0x0142, fp_prt_o142);
        Iocore.iocore_attachout(0x0149, fp_prt_o149);
        Iocore.iocore_attachout(0x014b, fp_prt_o14b);
        Iocore.iocore_attachout(0x014c, fp_prt_o14c);
        Iocore.iocore_attachout(0x014d, fp_prt_o14d);
        Iocore.iocore_attachout(0x014e, fp_prt_o14e);
        Iocore.iocore_attachinp(0x0140, fp_prt_i140);
        Iocore.iocore_attachinp(0x0141, fp_prt_i141);
        Iocore.iocore_attachinp(0x0142, fp_prt_i142);
        Iocore.iocore_attachinp(0x0149, fp_prt_i149);
        Iocore.iocore_attachinp(0x014b, fp_prt_i14b);
        Iocore.iocore_attachinp(0x014c, fp_prt_i14c);
        Iocore.iocore_attachinp(0x014d, fp_prt_i14d);
        Iocore.iocore_attachinp(0x014e, fp_prt_i14e);
    }

    public static void printif_finalize() {
        Commng.commng_destroy(cm_prt);
        cm_prt = 0;
    }

    /**
     * Finish current print job
     */
    public static void printif_finishjob() {
        if (cm_prt != 0) {
            Fn.I_III(ld32(cm_prt + _COMMNG.msg)).call(cm_prt, Commng_h.COMMSG_REOPEN, 0);
        }
    }
}

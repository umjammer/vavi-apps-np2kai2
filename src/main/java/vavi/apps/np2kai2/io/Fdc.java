// ported from np2kai: io/fdc.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.diskimage.Fddfile_h;
import vavi.apps.np2kai2.fdd.Fdd_mtr;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._DMAC;
import vavi.apps.np2kai2.struct._DMACH;
import vavi.apps.np2kai2.struct._FDC;
import vavi.apps.np2kai2.struct._FDDFILE;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._NFDINFO;
import vavi.apps.np2kai2.struct.fdinfo;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fdc.c
 */
@SuppressWarnings("unused")
public final class Fdc {

    private Fdc() {}

    public static final int FDC_DMACH2HD = 2;
    public static final int FDC_DMACH2DD = 3;

    public static final int fdc_lasttreg = alloc(16, 4);
    public static final int FDCCMD_TABLE = alloc(32, 4);
    public static final int fdc_seeksndtimeout = alloc(16, 4);
    public static int fdc_diag_nfd1_mode;
    public static final int FDC_Ope = alloc(128, 4);
    /**
     * ---- I/F
     */
    public static final int fdco90 = alloc(16, 4);
    public static final int fdci90 = alloc(16, 4);
    public static final int fdcobe = alloc(4, 4);
    public static final int fdcibe = alloc(4, 4);

    public static final int fp_FDC_Invalid = fn((Fn.V_) Fdc::FDC_Invalid);
    public static final int fp_FDC_ReadData = fn((Fn.V_) Fdc::FDC_ReadData);
    public static final int fp_FDC_ReadDiagnostic = fn((Fn.V_) Fdc::FDC_ReadDiagnostic);
    public static final int fp_FDC_ReadID = fn((Fn.V_) Fdc::FDC_ReadID);
    public static final int fp_FDC_Recalibrate = fn((Fn.V_) Fdc::FDC_Recalibrate);
    public static final int fp_FDC_ScanEqual = fn((Fn.V_) Fdc::FDC_ScanEqual);
    public static final int fp_FDC_Seek = fn((Fn.V_) Fdc::FDC_Seek);
    public static final int fp_FDC_SenceintStatus = fn((Fn.V_) Fdc::FDC_SenceintStatus);
    public static final int fp_FDC_SenseDeviceStatus = fn((Fn.V_) Fdc::FDC_SenseDeviceStatus);
    public static final int fp_FDC_Specify = fn((Fn.V_) Fdc::FDC_Specify);
    public static final int fp_FDC_WriteData = fn((Fn.V_) Fdc::FDC_WriteData);
    public static final int fp_FDC_WriteID = fn((Fn.V_) Fdc::FDC_WriteID);
    public static final int fp_fdc_bind = fn((Fn.V_) Fdc::fdc_bind);
    public static final int fp_fdc_dataread = fn((Fn.I_) Fdc::fdc_dataread);
    public static final int fp_fdc_datawrite = fn((Fn.V_I) Fdc::fdc_datawrite);
    public static final int fp_fdc_dmafunc = fn((Fn.I_I) Fdc::fdc_dmafunc);
    public static final int fp_fdc_i4be = fn((Fn.I_I) Fdc::fdc_i4be);
    public static final int fp_fdc_i90 = fn((Fn.I_I) Fdc::fdc_i90);
    public static final int fp_fdc_i92 = fn((Fn.I_I) Fdc::fdc_i92);
    public static final int fp_fdc_i94 = fn((Fn.I_I) Fdc::fdc_i94);
    public static final int fp_fdc_ibe = fn((Fn.I_I) Fdc::fdc_ibe);
    public static final int fp_fdc_intwait = fn((Fn.V_I) Fdc::fdc_intwait);
    public static final int fp_fdc_o4be = fn((Fn.V_II) Fdc::fdc_o4be);
    public static final int fp_fdc_o92 = fn((Fn.V_II) Fdc::fdc_o92);
    public static final int fp_fdc_o94 = fn((Fn.V_II) Fdc::fdc_o94);
    public static final int fp_fdc_obe = fn((Fn.V_II) Fdc::fdc_obe);
    public static final int fp_fdc_reset = fn((Fn.V_I) Fdc::fdc_reset);

    /** initial values of the static data */
    public static void init_() {
        init8(FDCCMD_TABLE,
                0, 0, 8, 2, 1, 8, 8, 1, 0, 8, 1, 0, 8, 5, 0, 2,
                0, 8, 0, 0, 0, 0, 0, 0, 0, 8, 0, 0, 0, 8);
        init32(FDC_Ope,
                fp_FDC_Invalid, fp_FDC_Invalid, fp_FDC_ReadDiagnostic, fp_FDC_Specify, fp_FDC_SenseDeviceStatus, fp_FDC_WriteData, fp_FDC_ReadData, fp_FDC_Recalibrate, fp_FDC_SenceintStatus, fp_FDC_WriteData, fp_FDC_ReadID, fp_FDC_Invalid, fp_FDC_ReadData, fp_FDC_WriteID, fp_FDC_Invalid, fp_FDC_Seek,
                fp_FDC_Invalid, fp_FDC_ScanEqual, fp_FDC_Invalid, fp_FDC_Invalid, fp_FDC_Invalid, fp_FDC_Invalid, fp_FDC_Invalid, fp_FDC_Invalid, fp_FDC_Invalid, fp_FDC_ScanEqual, fp_FDC_Invalid, fp_FDC_Invalid, fp_FDC_Invalid, fp_FDC_ScanEqual, fp_FDC_Invalid, fp_FDC_Invalid);
        init32(fdco90, 0, fp_fdc_o92, fp_fdc_o94);
        init32(fdci90, fp_fdc_i90, fp_fdc_i92, fp_fdc_i94);
        init32(fdcobe, fp_fdc_obe);
        init32(fdcibe, fp_fdc_ibe);
    }

    public static void fdc_intwait(int item) {
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            st8(Iocore.fdc + _FDC.intreq, 1 == 1 ? 1 : 0);
            if ((ldu8(Iocore.fdc + _FDC.chgreg) & 1) != 0) {
                Pic.pic_setirq(0x0b);
            } else {
                Pic.pic_setirq(0x0a);
            }
        }
    }

    public static void fdc_interrupt() {
        Nevent.nevent_set(Nevent_h.NEVENT_FDCINT, 512, fp_fdc_intwait, Nevent_h.NEVENT_ABSOLUTE);
    }

    public static void fdc_interruptreset() {
        st8(Iocore.fdc + _FDC.intreq, 1 == 0 ? 1 : 0);
    }

    public static int fdc_isfdcinterrupt() {
        return ldu8(Iocore.fdc + _FDC.intreq) != 0 ? 1 : 0;
    }

    public static int fdc_dmafunc(int func) {
        // TRACEOUT(("fdc_dmafunc = %d", func));
        switch (func) {
        case Dmac_h.DMAEXT_START:
            return 1;
        case Dmac_h.DMAEXT_END:
            st8(Iocore.fdc + _FDC.tc, 1);
            break;
        }
        return 0;
    }

    public static void fdc_dmaready(int enable) {
        if ((ldu8(Iocore.fdc + _FDC.chgreg) & 1) != 0) {
            st8(Iocore.dmac + _DMAC.dmach + 2 * _DMACH.SIZEOF + _DMACH.ready, enable);
        } else {
            st8(Iocore.dmac + _DMAC.dmach + 3 * _DMACH.SIZEOF + _DMACH.ready, enable);
        }
    }

    public static void fdcsend_error7() {
        st8(Iocore.fdc + _FDC.tc, 0);
        st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_BUFSEND);
        st32(Iocore.fdc + _FDC.bufp, 0);
        st32(Iocore.fdc + _FDC.bufcnt, 7);
        st8(Iocore.fdc + _FDC.buf, ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) >>> 0 & 0xff);
        st8(Iocore.fdc + _FDC.buf + 1, ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) >>> 8 & 0xff);
        st8(Iocore.fdc + _FDC.buf + 2, ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) >>> 16 & 0xff);
        st8(Iocore.fdc + _FDC.buf + 3, ldu8(Iocore.fdc + _FDC.C));
        st8(Iocore.fdc + _FDC.buf + 4, ldu8(Iocore.fdc + _FDC.H));
        st8(Iocore.fdc + _FDC.buf + 5, ldu8(Iocore.fdc + _FDC.R));
        st8(Iocore.fdc + _FDC.buf + 6, ldu8(Iocore.fdc + _FDC.N));
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
        st8(Iocore.fdc + _FDC.status, (ldu8(Iocore.fdc + _FDC.status) | 1 << ldu8(Iocore.fdc + _FDC.us)) & 0xff);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_CB | Fdc_h.FDCSTAT_DIO));
        st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, 0);
        // ver0.29
        fdc_dmaready(0);
        Dmac.dmac_check();
        fdc_interrupt();
    }

    public static void fdcsend_success7() {
        st8(Iocore.fdc + _FDC.tc, 0);
        st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_BUFSEND);
        st32(Iocore.fdc + _FDC.bufp, 0);
        st32(Iocore.fdc + _FDC.bufcnt, 7);
        if (Fddfile.fdd_fdcresult() == (1 == 0 ? 1 : 0)) {
            st8(Iocore.fdc + _FDC.buf, (ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us)) & 0xff);
            st8(Iocore.fdc + _FDC.buf + 1, 0);
            st8(Iocore.fdc + _FDC.buf + 2, 0);
        } else {
            // FDイメージファイルがFDCリザルトコードを持っている場合は
            // (fdc.statに設定しているはずなので)そちらを設定
            st8(Iocore.fdc + _FDC.buf, (ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us) | ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) >>> 0 & 0xff) & 0xff);
            st8(Iocore.fdc + _FDC.buf + 1, ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) >>> 8 & 0xff);
            st8(Iocore.fdc + _FDC.buf + 2, ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) >>> 16 & 0xff);
        }
        st8(Iocore.fdc + _FDC.buf + 3, ldu8(Iocore.fdc + _FDC.C));
        st8(Iocore.fdc + _FDC.buf + 4, ldu8(Iocore.fdc + _FDC.H));
        st8(Iocore.fdc + _FDC.buf + 5, ldu8(Iocore.fdc + _FDC.R));
        st8(Iocore.fdc + _FDC.buf + 6, ldu8(Iocore.fdc + _FDC.N));
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
        st8(Iocore.fdc + _FDC.status, (ldu8(Iocore.fdc + _FDC.status) | 1 << ldu8(Iocore.fdc + _FDC.us)) & 0xff);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_CB | Fdc_h.FDCSTAT_DIO));
        st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, 0);
        // ver0.29
        fdc_dmaready(0);
        Dmac.dmac_check();
        fdc_interrupt();
    }

    public static int FDC_DriveCheck(int protectcheck) {
        // if (!fddfile[fdc.us].fname[0]) {
        if (Fddfile.fdd_diskready(ldu8(Iocore.fdc + _FDC.us)) == 0) {
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, Fdc_h.FDCRLT_IC0 | Fdc_h.FDCRLT_NR | ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us));
            fdcsend_error7();
            return 1 == 0 ? 1 : 0;
        } else if (protectcheck != 0 && Fddfile.fdd_diskprotect(ldu8(Iocore.fdc + _FDC.us)) != 0) {
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, Fdc_h.FDCRLT_IC0 | Fdc_h.FDCRLT_NW | ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us));
            fdcsend_error7();
            return 1 == 0 ? 1 : 0;
        }
        return 1 == 1 ? 1 : 0;
    }

    public static void get_mtmfsk() {
        st8(Iocore.fdc + _FDC.mt, ldu8(Iocore.fdc + _FDC.cmd) >> 7 & 1);
        st8(Iocore.fdc + _FDC.mf, ldu8(Iocore.fdc + _FDC.cmd) & 0x40);
        // ver0.29
        st8(Iocore.fdc + _FDC.sk, ldu8(Iocore.fdc + _FDC.cmd) >> 5 & 1);
    }

    public static void get_hdus() {
        st8(Iocore.fdc + _FDC.hd, ldu8(Iocore.fdc + _FDC.cmds) >> 2 & 1);
        st8(Iocore.fdc + _FDC.us, ldu8(Iocore.fdc + _FDC.cmds) & 3);
    }

    public static void get_chrn() {
        st8(Iocore.fdc + _FDC.C, ldu8(Iocore.fdc + _FDC.cmds + 1));
        st8(Iocore.fdc + _FDC.H, ldu8(Iocore.fdc + _FDC.cmds + 2));
        st8(Iocore.fdc + _FDC.R, ldu8(Iocore.fdc + _FDC.cmds + 3));
        st8(Iocore.fdc + _FDC.N, ldu8(Iocore.fdc + _FDC.cmds + 4));
    }

    public static void get_eotgsldtl() {
        st8(Iocore.fdc + _FDC.eot, ldu8(Iocore.fdc + _FDC.cmds + 5));
        st8(Iocore.fdc + _FDC.gpl, ldu8(Iocore.fdc + _FDC.cmds + 6));
        st8(Iocore.fdc + _FDC.dtl, ldu8(Iocore.fdc + _FDC.cmds + 7));
    }

    public static void FDC_Invalid() {
        // cmd: xx
        st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_BUFSEND);
        st32(Iocore.fdc + _FDC.bufcnt, 1);
        st32(Iocore.fdc + _FDC.bufp, 0);
        st8(Iocore.fdc + _FDC.buf, 0x80);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_CB | Fdc_h.FDCSTAT_DIO));
    }

    public static int fdc_nfd1_diag_target() {
        int drv = 0;
        // get_hdus()前なので、FDC状態を変更せずコマンドバイトから対象ドライブを得る
        drv = ldu8(Iocore.fdc + _FDC.cmds) & 3;
        return ldu8(Fddfile.fddfile + drv * _FDDFILE.SIZEOF + _FDDFILE.type) == Fddfile_h.DISKTYPE_NFD && ldu8(Fddfile.fddfile + drv * _FDDFILE.SIZEOF + _FDDFILE.inf + fdinfo.nfd + _NFDINFO.revision) != 0 ? 1 : 0;
    }

    public static void fdc_nfd1_diag_ready() {
        if (ldu8(Pccore.np2cfg + NP2CFG.MOTOR) != 0) {
            Fdd_mtr.fddmtrsnd_play(1, 1 == 1 ? 1 : 0);
        }
        st32(fdc_seeksndtimeout + ldu8(Iocore.fdc + _FDC.us) * 4, 60);
        st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_BUFSEND2);
        st32(Iocore.fdc + _FDC.bufp, 0);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
        st8(Iocore.fdc + _FDC.status, (ldu8(Iocore.fdc + _FDC.status) | 1 << ldu8(Iocore.fdc + _FDC.us)) & 0xff);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO | Fdc_h.FDCSTAT_CB));
        if (ldu8(Iocore.fdc + _FDC.nd) != 0) {
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_NDM);
        }
        fdc_dmaready(1);
        Dmac.dmac_check();
    }

    public static void FDC_ReadDiagnostic() {
        // cmd: 02
        // コマンド開始時にNFD r1かを確認　NFD以外は従来のREAD DATA
        if (ld32(Iocore.fdc + _FDC.event) == Fdc_h.FDCEVENT_CMDRECV) {
            fdc_diag_nfd1_mode = fdc_nfd1_diag_target();
        }
        if (fdc_diag_nfd1_mode == 0) {
            FDC_ReadData();
            return;
        }
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_CMDRECV:
            get_hdus();
            get_chrn();
            get_eotgsldtl();
            if (ld32(fdc_lasttreg + ldu8(Iocore.fdc + _FDC.us) * 4) != ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us))) {
                st8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.C));
            }
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us));
            if (!(FDC_DriveCheck(1 == 0 ? 1 : 0) != 0)) {
                fdc_diag_nfd1_mode = 1 == 0 ? 1 : 0;
                return;
            }
            if (Fddfile.fdd_diagread() == Common_h.SUCCESS) {
                fdc_nfd1_diag_ready();
                break;
            }
            // 0xc0は特殊読み込み情報無し。従来のREAD DATAへ切り替える
            if (Fddfile.fddlasterror == 0xc0) {
                fdc_diag_nfd1_mode = 1 == 0 ? 1 : 0;
                FDC_ReadData();
                break;
            }
            fdc_diag_nfd1_mode = 1 == 0 ? 1 : 0;
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(Iocore.fdc + _FDC.us) | ldu8(Iocore.fdc + _FDC.hd) << 2 | Fdc_h.FDCRLT_IC0 | Fdc_h.FDCRLT_ND);
            fdcsend_error7();
            break;
        case Fdc_h.FDCEVENT_NEXTDATA:
            fdc_diag_nfd1_mode = 1 == 0 ? 1 : 0;
            st32(Iocore.fdc + _FDC.bufcnt, 0);
            fdcsend_success7();
            break;
        default:
            fdc_diag_nfd1_mode = 1 == 0 ? 1 : 0;
            FDC_ReadData();
            break;
        }
    }

    public static void FDC_Specify() {
        // cmd: 03
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_CMDRECV:
            st8(Iocore.fdc + _FDC.srt, ldu8(Iocore.fdc + _FDC.cmds) >> 4);
            st8(Iocore.fdc + _FDC.hut, ldu8(Iocore.fdc + _FDC.cmds) & 0x0f);
            st8(Iocore.fdc + _FDC.hlt, ldu8(Iocore.fdc + _FDC.cmds + 1) >> 1);
            st8(Iocore.fdc + _FDC.nd, ldu8(Iocore.fdc + _FDC.cmds + 1) & 1);
            // fdc.stat[fdc.us] = (fdc.hd << 2) | fdc.us;
            break;
        }
        st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_NEUTRAL);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_RQM);
    }

    public static void FDC_SenseDeviceStatus() {
        // cmd: 04
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_CMDRECV:
            get_hdus();
            st8(Iocore.fdc + _FDC.buf, (ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us)) & 0xff);
            // fdc.stat[fdc.us] = (fdc.hd << 2) | fdc.us;
            // fdc.stat[fdc.us] = fdc.us;
            if ((ldu8(Iocore.fdc + _FDC.equip) & 1 << ldu8(Iocore.fdc + _FDC.us)) != 0) {
                st8(Iocore.fdc + _FDC.buf, ldu8(Iocore.fdc + _FDC.buf) | 0x08);
                if (ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)) == 0) {
                    st8(Iocore.fdc + _FDC.buf, ldu8(Iocore.fdc + _FDC.buf) | 0x10);
                }
                if (Fddfile.fdd_diskready(ldu8(Iocore.fdc + _FDC.us)) != 0 || (ldu8(Iocore.fdc + _FDC.ctrlreg) & 0x40) != 0) {
                    // 170107 念のため
                    st8(Iocore.fdc + _FDC.buf, ldu8(Iocore.fdc + _FDC.buf) | 0x20);
                }
                if (ldu8(Fddfile.fddfile + ldu8(Iocore.fdc + _FDC.us) * _FDDFILE.SIZEOF + _FDDFILE.protect) != 0) {
                    st8(Iocore.fdc + _FDC.buf, ldu8(Iocore.fdc + _FDC.buf) | 0x40);
                }
            } else {
                st8(Iocore.fdc + _FDC.buf, ldu8(Iocore.fdc + _FDC.buf) | 0x80);
            }
            // TRACEOUT(("FDC_SenseDeviceStatus %.2x", fdc.buf[0]));
            st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_BUFSEND);
            st32(Iocore.fdc + _FDC.bufcnt, 1);
            st32(Iocore.fdc + _FDC.bufp, 0);
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
            st8(Iocore.fdc + _FDC.status, (ldu8(Iocore.fdc + _FDC.status) | 1 << ldu8(Iocore.fdc + _FDC.us)) & 0xff);
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_CB | Fdc_h.FDCSTAT_DIO));
            break;
        default:
            st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_NEUTRAL);
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_RQM);
            break;
        }
    }

    public static int writesector() {
        st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us));
        if (!(FDC_DriveCheck(1 == 1 ? 1 : 0) != 0)) {
            return Common_h.FAILURE;
        }
        if (Fddfile.fdd_write() != 0) {
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(Iocore.fdc + _FDC.us) | ldu8(Iocore.fdc + _FDC.hd) << 2 | Fdc_h.FDCRLT_IC0 | Fdc_h.FDCRLT_ND);
            fdcsend_error7();
            return Common_h.FAILURE;
        }
        st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_BUFRECV);
        st32(Iocore.fdc + _FDC.bufcnt, 128 << ldu8(Iocore.fdc + _FDC.N));
        st32(Iocore.fdc + _FDC.bufp, 0);
        // fdc.status = FDCSTAT_RQM | FDCSTAT_NDM | FDCSTAT_CB;
        if (ldu8(Pccore.np2cfg + NP2CFG.MOTOR) != 0) {
            Fdd_mtr.fddmtrsnd_play(1, 1 == 1 ? 1 : 0);
        }
        st32(fdc_seeksndtimeout + ldu8(Iocore.fdc + _FDC.us) * 4, 60);
        fdc_dmaready(1);
        Dmac.dmac_check();
        return Common_h.SUCCESS;
    }

    public static void FDC_WriteData() {
        // cmd: 05
        // cmd: 09
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_CMDRECV:
            get_hdus();
            get_chrn();
            get_eotgsldtl();
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us));
            if (ld32(fdc_lasttreg + ldu8(Iocore.fdc + _FDC.us) * 4) != ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us))) {
                st8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.C));
            }
            if (FDC_DriveCheck(1 == 1 ? 1 : 0) != 0) {
                st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_BUFRECV);
                st32(Iocore.fdc + _FDC.bufcnt, 128 << ldu8(Iocore.fdc + _FDC.N));
                st32(Iocore.fdc + _FDC.bufp, 0);
                // ver0.27 ??
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
                st8(Iocore.fdc + _FDC.status, (ldu8(Iocore.fdc + _FDC.status) | 1 << ldu8(Iocore.fdc + _FDC.us)) & 0xff);
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_CB));
                if (ldu8(Iocore.fdc + _FDC.nd) != 0) {
                    st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_NDM);
                }
                fdc_dmaready(1);
                Dmac.dmac_check();
            }
            break;
        case Fdc_h.FDCEVENT_BUFRECV:
            if (writesector() != 0) {
                return;
            }
            // 170101 ST modified to work on Windows 9x/2000 form ...
            // if (fdc.tc) {
            // fdcsend_success7();
            // return;
            // }
            if (ldu8(Iocore.fdc + _FDC.tc) != 0 || first(ldu8(Iocore.fdc + _FDC.R), st8(Iocore.fdc + _FDC.R, ldu8(Iocore.fdc + _FDC.R) + 1 & 0xff)) == ldu8(Iocore.fdc + _FDC.eot)) {
                st8(Iocore.fdc + _FDC.R, 1);
                if (ldu8(Iocore.fdc + _FDC.mt) != 0) {
                    st8(Iocore.fdc + _FDC.hd, ldu8(Iocore.fdc + _FDC.hd) ^ 1);
                    st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us));
                    st8(Iocore.fdc + _FDC.H, ldu8(Iocore.fdc + _FDC.H) ^ 1);
                    if (ldu8(Iocore.fdc + _FDC.tc) != 0 || ldu8(Iocore.fdc + _FDC.H) == 0) {
                        st8(Iocore.fdc + _FDC.C, ldu8(Iocore.fdc + _FDC.C) + 1 & 0xff);
                        fdcsend_success7();
                        break;
                    }
                } else {
                    st8(Iocore.fdc + _FDC.C, ldu8(Iocore.fdc + _FDC.C) + 1 & 0xff);
                    fdcsend_success7();
                }
                // fdc.stat[fdc.us] = fdc.us | (fdc.hd << 2) |
                // FDCRLT_IC0 | FDCRLT_EN;
                // fdcsend_error7();
                break;
            }
            // 170101 ST modified to work on Windows 9x/2000 ... to
            break;
        default:
            st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_NEUTRAL);
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_RQM);
            break;
        }
    }

    public static void readsector() {
        st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(Iocore.fdc + _FDC.hd) << 2 | ldu8(Iocore.fdc + _FDC.us));
        if (!(FDC_DriveCheck(1 == 0 ? 1 : 0) != 0)) {
            return;
        }
        if (Fddfile.fdd_read() != 0) {
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(Iocore.fdc + _FDC.us) | ldu8(Iocore.fdc + _FDC.hd) << 2 | Fdc_h.FDCRLT_IC0 | Fdc_h.FDCRLT_ND);
            fdcsend_error7();
            return;
        }
        if (ldu8(Pccore.np2cfg + NP2CFG.MOTOR) != 0) {
            Fdd_mtr.fddmtrsnd_play(1, 1 == 1 ? 1 : 0);
        }
        st32(fdc_seeksndtimeout + ldu8(Iocore.fdc + _FDC.us) * 4, 60);
        st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_BUFSEND2);
        st32(Iocore.fdc + _FDC.bufp, 0);
        // ver0.27 ??
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
        st8(Iocore.fdc + _FDC.status, (ldu8(Iocore.fdc + _FDC.status) | 1 << ldu8(Iocore.fdc + _FDC.us)) & 0xff);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO | Fdc_h.FDCSTAT_CB));
        if (ldu8(Iocore.fdc + _FDC.nd) != 0) {
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_NDM);
        }
        fdc_dmaready(1);
        Dmac.dmac_check();
    }

    public static void FDC_ReadData() {
        // cmd: 06
        // cmd: 0c
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_CMDRECV:
            get_hdus();
            get_chrn();
            get_eotgsldtl();
            if (ld32(fdc_lasttreg + ldu8(Iocore.fdc + _FDC.us) * 4) != ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us))) {
                st8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.C));
            }
            readsector();
            break;
        case Fdc_h.FDCEVENT_NEXTDATA:
            st32(Iocore.fdc + _FDC.bufcnt, 0);
            if (first(ldu8(Iocore.fdc + _FDC.R), st8(Iocore.fdc + _FDC.R, ldu8(Iocore.fdc + _FDC.R) + 1 & 0xff)) == ldu8(Iocore.fdc + _FDC.eot)) {
                // 170101 ST modified to work on Windows 9x/2000 form ...
                st8(Iocore.fdc + _FDC.R, 1);
                if (ldu8(Iocore.fdc + _FDC.mt) != 0) {
                    st8(Iocore.fdc + _FDC.hd, ldu8(Iocore.fdc + _FDC.hd) ^ 1);
                    st8(Iocore.fdc + _FDC.H, ldu8(Iocore.fdc + _FDC.H) ^ 1);
                    if (ldu8(Iocore.fdc + _FDC.H) != 0) {
                        readsector();
                        break;
                    }
                }
                st8(Iocore.fdc + _FDC.C, ldu8(Iocore.fdc + _FDC.C) + 1 & 0xff);
                fdcsend_success7();
                // fdc.stat[fdc.us] = fdc.us | (fdc.hd << 2) |
                // FDCRLT_IC0 | FDCRLT_EN;
                // fdcsend_error7();
                break;
            }
            readsector();
            break;
        case Fdc_h.FDCEVENT_BUSY:
            break;
        default:
            st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_NEUTRAL);
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_RQM);
            break;
        }
    }

    public static void FDC_Recalibrate() {
        // cmd: 07
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_CMDRECV:
            get_hdus();
            // fdc.ncn = 0;
            // fdc.R = 1;						/* 170107 for Windows95 * /
            // fdc.crcn = fdc.R;				/* 170107 for Windows95 * /
            st8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.us));
            st8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us)) | Fdc_h.FDCRLT_SE);
            if ((ldu8(Iocore.fdc + _FDC.equip) & 1 << ldu8(Iocore.fdc + _FDC.us)) == 0) {
                st8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us)) | Fdc_h.FDCRLT_IC0);
                if ((ldu8(Iocore.fdc + _FDC.ctrlreg) & 0x40) == 0) {
                    // 強制ReadyでなければNR
                    st8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us)) | Fdc_h.FDCRLT_NR);
                } else {
                    // 強制ReadyならばNRは立たないがECが立つ(sector0が見つからないので)
                    st8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us)) | Fdc_h.FDCRLT_EC);
                }
            } else if (Fddfile.fdd_diskready(ldu8(Iocore.fdc + _FDC.us)) == 0) {
                // Win95, 98用
                st8(Iocore.fdc + _FDC.ncn, 0);
                st8(Iocore.fdc + _FDC.R, 1);
                // 170107 for Windows95
                st8(Iocore.fdc + _FDC.crcn, ldu8(Iocore.fdc + _FDC.R));
                // 170107 for Windows95
                if ((ldu8(Iocore.fdc + _FDC.ctrlreg) & 0x40) != 0) {
                    st8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.ncn));
                } else {
                    st8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us)) | Fdc_h.FDCRLT_NR);
                }
            } else {
                st8(Iocore.fdc + _FDC.ncn, 0);
                st8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.ncn));
                st8(Iocore.fdc + _FDC.R, 1);
                // 170107 for Windows95
                st8(Iocore.fdc + _FDC.crcn, ldu8(Iocore.fdc + _FDC.R));
                // 170107 for Windows95
                // 170107 for Windows95 form ...
                // if (fdd_seek()) {
                // fdc.stat[fdc.us] |= FDCRLT_IC0;
                if (Fddfile.fdd_diskready(ldu8(Iocore.fdc + _FDC.us)) != 0) {
                    if (ldu8(Pccore.np2cfg + NP2CFG.MOTOR) != 0) {
                        Fdd_mtr.fddmtrsnd_play(1, 1 == 1 ? 1 : 0);
                    }
                }
            }
            st8(Iocore.fdc + _FDC.int_timer + ldu8(Iocore.fdc + _FDC.us), 6);
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
            st8(Iocore.fdc + _FDC.status, (ldu8(Iocore.fdc + _FDC.status) | 1 << ldu8(Iocore.fdc + _FDC.us)) & 0xff);
            // fdc_interrupt();
            break;
        }
        st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_NEUTRAL);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_RQM);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & ~Fdc_h.FDCSTAT_CB);
    }

    public static void FDC_SenceintStatus() {
        // cmd: 08
        int i = 0;
        st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_BUFSEND);
        st32(Iocore.fdc + _FDC.bufp, 0);
        st32(Iocore.fdc + _FDC.bufcnt, 0);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_CB | Fdc_h.FDCSTAT_DIO));
        // if (fdc_isfdcinterrupt()) {
        // i = 0;
        if (ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) != 0) {
            st8(Iocore.fdc + _FDC.buf, ld32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4) & 0xff);
            st8(Iocore.fdc + _FDC.buf + 1, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)));
            st32(Iocore.fdc + _FDC.bufcnt, 2);
            st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, 0);
        } else {
            for (i = 0; i < 4; i++) {
                if (ld32(Iocore.fdc + _FDC.stat + i * 4) != 0) {
                    st8(Iocore.fdc + _FDC.buf, ld32(Iocore.fdc + _FDC.stat + i * 4) & 0xff);
                    st8(Iocore.fdc + _FDC.buf + 1, ldu8(Iocore.fdc + _FDC.treg + i));
                    st32(Iocore.fdc + _FDC.bufcnt, 2);
                    st32(Iocore.fdc + _FDC.stat + i * 4, 0);
                    // TRACEOUT(("fdc stat - %d [%.2x]", i, fdc.buf[0]));
                    break;
                }
            }
        }
        // for (; i<4; i++) {
        // if (fdc.stat[i]) {
        // break;
        // }
        // }
        // if (i >= 4) {
        // fdc_interruptreset();
        // }
        // }
        if (ld32(Iocore.fdc + _FDC.bufcnt) == 0) {
            st8(Iocore.fdc + _FDC.buf, Fdc_h.FDCRLT_IC1);
            st32(Iocore.fdc + _FDC.bufcnt, 1);
        } else if ((ldu8(Iocore.fdc + _FDC.ctrlreg) & 0x08) == 0) {
            // fdc.buf[0] |= 0x08;
            // fdc.bufcnt = 1;
            st8(Iocore.fdc + _FDC.ctrlreg, ldu8(Iocore.fdc + _FDC.ctrlreg) | 0x08);
        }
    }

    public static void FDC_ReadID() {
        // cmd: 0a
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_CMDRECV:
            st8(Iocore.fdc + _FDC.mf, ldu8(Iocore.fdc + _FDC.cmd) & 0x40);
            get_hdus();
            if (Fddfile.fdd_readid() == Common_h.SUCCESS) {
                fdcsend_success7();
                // fdc.status = 0x80; // TEST
                if (ldu8(Pccore.np2cfg + NP2CFG.MOTOR) != 0) {
                    Fdd_mtr.fddmtrsnd_play(1, 1 == 1 ? 1 : 0);
                }
            } else {
                st32(Iocore.fdc + _FDC.stat + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(Iocore.fdc + _FDC.us) | ldu8(Iocore.fdc + _FDC.hd) << 2 | Fdc_h.FDCRLT_IC0 | Fdc_h.FDCRLT_ND);
                fdcsend_error7();
            }
            break;
        }
    }

    public static void FDC_WriteID() {
        // cmd: 0d
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_CMDRECV:
            get_hdus();
            st8(Iocore.fdc + _FDC.N, ldu8(Iocore.fdc + _FDC.cmds + 1));
            st8(Iocore.fdc + _FDC.sc, ldu8(Iocore.fdc + _FDC.cmds + 2));
            st8(Iocore.fdc + _FDC.gpl, ldu8(Iocore.fdc + _FDC.cmds + 3));
            st8(Iocore.fdc + _FDC.d, ldu8(Iocore.fdc + _FDC.cmds + 4));
            if (FDC_DriveCheck(1 == 1 ? 1 : 0) != 0) {
                // TRACE_("FDC_WriteID FDC_DriveCheck", 0);
                if (Fddfile.fdd_formatinit() != 0) {
                    // TRACE_("FDC_WriteID fdd_formatinit", 0);
                    fdcsend_error7();
                    break;
                }
                // 170107 modified to work on Windows 9x/2000 form ...
                if (Fddfile.fdd_isformating() == 0) {
                    st8(Iocore.fdc + _FDC.crcn, 1);
                    fdcsend_success7();
                    break;
                }
                // 170107 modified to work on Windows 9x/2000 ... to
                // TRACE_("FDC_WriteID FDCEVENT_BUFRECV", 0);
                st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_BUFRECV);
                st32(Iocore.fdc + _FDC.bufcnt, 4);
                st32(Iocore.fdc + _FDC.bufp, 0);
                // ver0.27 ??
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
                st8(Iocore.fdc + _FDC.status, (ldu8(Iocore.fdc + _FDC.status) | 1 << ldu8(Iocore.fdc + _FDC.us)) & 0xff);
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_CB));
                if (ldu8(Iocore.fdc + _FDC.nd) != 0) {
                    st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_NDM);
                }
                fdc_dmaready(1);
                Dmac.dmac_check();
            }
            break;
        case Fdc_h.FDCEVENT_BUFRECV:
            if (Fddfile.fdd_formating(Iocore.fdc + _FDC.buf) != 0) {
                fdcsend_error7();
                break;
            }
            if (ldu8(Iocore.fdc + _FDC.tc) != 0 || Fddfile.fdd_isformating() == 0) {
                fdcsend_success7();
                return;
            }
            st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_BUFRECV);
            st32(Iocore.fdc + _FDC.bufcnt, 4);
            st32(Iocore.fdc + _FDC.bufp, 0);
            // ver0.27 ??
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
            st8(Iocore.fdc + _FDC.status, (ldu8(Iocore.fdc + _FDC.status) | 1 << ldu8(Iocore.fdc + _FDC.us)) & 0xff);
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_CB));
            if (ldu8(Iocore.fdc + _FDC.nd) != 0) {
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_NDM);
            }
            break;
        default:
            st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_NEUTRAL);
            st8(Iocore.fdc + _FDC.status, Fdc_h.FDCSTAT_RQM);
            break;
        }
    }

    public static void FDC_Seek() {
        // cmd: 0f
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_CMDRECV:
            get_hdus();
            // fdc.ncn = fdc.cmds[1];
            // fdc.treg[fdc.us] = fdc.ncn;
            // fdc.R = 1;
            // fdc.crcn = fdc.R;				/* 170107 for Windows95 * /
            // 170101 ST modified to work on Windows 9x/2000
            st8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.us));
            st8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us)) | Fdc_h.FDCRLT_SE);
            if (Fddfile.fdd_diskready(ldu8(Iocore.fdc + _FDC.us)) == 0) {
                st8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.int_stat + ldu8(Iocore.fdc + _FDC.us)) | (Fdc_h.FDCRLT_IC0 | Fdc_h.FDCRLT_NR));
            } else {
                int sdiff = ldu8(Iocore.fdc + _FDC.cmds + 1) - ldu8(Iocore.fdc + _FDC.ncn) & 0xff;
                st8(Iocore.fdc + _FDC.ncn, ldu8(Iocore.fdc + _FDC.cmds + 1));
                st8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us), ldu8(Iocore.fdc + _FDC.ncn));
                st8(Iocore.fdc + _FDC.R, 1);
                st8(Iocore.fdc + _FDC.crcn, ldu8(Iocore.fdc + _FDC.R));
                // 170107 for Windows95
                // 170107 for Windows95 form ...
                // if (fdd_seek()) {
                // fdc.stat[fdc.us] |= FDCRLT_IC0;
                if (ldu8(Pccore.np2cfg + NP2CFG.MOTOR) != 0) {
                    Fdd_mtr.fddmtrsnd_play(1, 1 == 1 ? 1 : 0);
                }
                st32(fdc_seeksndtimeout + ldu8(Iocore.fdc + _FDC.us) * 4, 60);
                // }
                st32(fdc_lasttreg + ldu8(Iocore.fdc + _FDC.us) * 4, ldu8(Iocore.fdc + _FDC.treg + ldu8(Iocore.fdc + _FDC.us)));
            }
            st8(Iocore.fdc + _FDC.int_timer + ldu8(Iocore.fdc + _FDC.us), 6);
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & 0x0f);
            st8(Iocore.fdc + _FDC.status, (ldu8(Iocore.fdc + _FDC.status) | 1 << ldu8(Iocore.fdc + _FDC.us)) & 0xff);
            // fdc_interrupt();
            break;
        }
        st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_NEUTRAL);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_RQM);
        st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & ~Fdc_h.FDCSTAT_CB);
    }

    public static void FDC_ScanEqual() {
        // cmd: 11, 19, 1d
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_CMDRECV:
            get_hdus();
            get_chrn();
            st8(Iocore.fdc + _FDC.eot, ldu8(Iocore.fdc + _FDC.cmds + 5));
            st8(Iocore.fdc + _FDC.gpl, ldu8(Iocore.fdc + _FDC.cmds + 6));
            st8(Iocore.fdc + _FDC.stp, ldu8(Iocore.fdc + _FDC.cmds + 7));
            break;
        }
    }

    public static void fdcstatusreset() {
        st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_NEUTRAL);
        st8(Iocore.fdc + _FDC.status, Fdc_h.FDCSTAT_RQM);
        fdc_diag_nfd1_mode = 1 == 0 ? 1 : 0;
    }

    public static void fdc_datawrite(int data) {
        // if ((fdc.status & (FDCSTAT_RQM | FDCSTAT_DIO)) == FDCSTAT_RQM) {
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_BUFRECV:
            st8(Iocore.fdc + _FDC.buf + first(ld32(Iocore.fdc + _FDC.bufp), st32(Iocore.fdc + _FDC.bufp, ld32(Iocore.fdc + _FDC.bufp) + 1)), data);
            if (st32(Iocore.fdc + _FDC.bufcnt, ld32(Iocore.fdc + _FDC.bufcnt) - 1) == 0 || ldu8(Iocore.fdc + _FDC.tc) != 0) {
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & ~Fdc_h.FDCSTAT_RQM);
                Fn.V_(ld32(FDC_Ope + (ldu8(Iocore.fdc + _FDC.cmd) & 0x1f) * 4)).call();
            }
            break;
        case Fdc_h.FDCEVENT_CMDRECV:
            st8(Iocore.fdc + _FDC.cmds + first(ld32(Iocore.fdc + _FDC.cmdp), st32(Iocore.fdc + _FDC.cmdp, ld32(Iocore.fdc + _FDC.cmdp) + 1)), data);
            if (st32(Iocore.fdc + _FDC.cmdcnt, ld32(Iocore.fdc + _FDC.cmdcnt) - 1) == 0) {
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & ~Fdc_h.FDCSTAT_RQM);
                Fn.V_(ld32(FDC_Ope + (ldu8(Iocore.fdc + _FDC.cmd) & 0x1f) * 4)).call();
            }
            break;
        default:
            st8(Iocore.fdc + _FDC.cmd, data);
            get_mtmfsk();
            st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_CB);
            // コマンド受けたらCBをセット
            if (ldu8(FDCCMD_TABLE + (data & 0x1f)) != 0) {
                st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_CMDRECV);
                st32(Iocore.fdc + _FDC.cmdp, 0);
                st32(Iocore.fdc + _FDC.cmdcnt, ldu8(FDCCMD_TABLE + (data & 0x1f)));
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_RQM);
            } else {
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & ~Fdc_h.FDCSTAT_RQM);
                Fn.V_(ld32(FDC_Ope + (ldu8(Iocore.fdc + _FDC.cmd) & 0x1f) * 4)).call();
            }
            break;
        }
    }

    public static int fdc_dataread() {
        int i = 0;
        // if ((fdc.status & (FDCSTAT_RQM | FDCSTAT_DIO))
        // == (FDCSTAT_RQM | FDCSTAT_DIO)) {
        switch (ld32(Iocore.fdc + _FDC.event)) {
        case Fdc_h.FDCEVENT_BUFSEND:
            st8(Iocore.fdc + _FDC.lastdata, ldu8(Iocore.fdc + _FDC.buf + first(ld32(Iocore.fdc + _FDC.bufp), st32(Iocore.fdc + _FDC.bufp, ld32(Iocore.fdc + _FDC.bufp) + 1))));
            if (st32(Iocore.fdc + _FDC.bufcnt, ld32(Iocore.fdc + _FDC.bufcnt) - 1) == 0) {
                st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_NEUTRAL);
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & ~(1 << ldu8(Iocore.fdc + _FDC.us)));
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & ~(Fdc_h.FDCSTAT_DIO | Fdc_h.FDCSTAT_CB));
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) | Fdc_h.FDCSTAT_RQM);
            }
            // 割り込みクリア処理
            for (i = 0; i < 4; i++) {
                if (ld32(Iocore.fdc + _FDC.stat + i * 4) != 0) {
                    break;
                }
            }
            if (i >= 4) {
                fdc_interruptreset();
            }
            break;
        case Fdc_h.FDCEVENT_BUFSEND2:
            if (ld32(Iocore.fdc + _FDC.bufcnt) != 0) {
                st8(Iocore.fdc + _FDC.lastdata, ldu8(Iocore.fdc + _FDC.buf + first(ld32(Iocore.fdc + _FDC.bufp), st32(Iocore.fdc + _FDC.bufp, ld32(Iocore.fdc + _FDC.bufp) + 1))));
                st32(Iocore.fdc + _FDC.bufcnt, ld32(Iocore.fdc + _FDC.bufcnt) - 1);
            }
            if (ldu8(Iocore.fdc + _FDC.tc) != 0) {
                if (ld32(Iocore.fdc + _FDC.bufcnt) == 0) {
                    // ver0.26
                    st8(Iocore.fdc + _FDC.R, ldu8(Iocore.fdc + _FDC.R) + 1 & 0xff);
                    if ((ldu8(Iocore.fdc + _FDC.cmd) & 0x80) != 0 && Fddfile.fdd_seeksector() != 0) {
                        st8(Iocore.fdc + _FDC.C, ldu8(Iocore.fdc + _FDC.C) + ldu8(Iocore.fdc + _FDC.hd) & 0xff);
                        st8(Iocore.fdc + _FDC.H, ldu8(Iocore.fdc + _FDC.hd) ^ 1);
                        st8(Iocore.fdc + _FDC.R, 1);
                    }
                }
                // 170101 ST modified to work on Windows 9x/2000
                st8(Iocore.fdc + _FDC.R, 1);
                fdcsend_success7();
            }
            if (ld32(Iocore.fdc + _FDC.bufcnt) == 0) {
                st32(Iocore.fdc + _FDC.event, Fdc_h.FDCEVENT_NEXTDATA);
                st8(Iocore.fdc + _FDC.status, ldu8(Iocore.fdc + _FDC.status) & ~(Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_NDM));
                Fn.V_(ld32(FDC_Ope + (ldu8(Iocore.fdc + _FDC.cmd) & 0x1f) * 4)).call();
            }
            break;
        }
        // }
        return ldu8(Iocore.fdc + _FDC.lastdata);
    }

    /**
     * SEEKとRECALIBRATEの割り込み通知処理
     */
    public static void fdc_intdelay() {
        int i = 0;
        for (i = 0; i < 4; i++) {
            if (ldu8(Iocore.fdc + _FDC.int_timer + i) != 0) {
                st8(Iocore.fdc + _FDC.int_timer + i, ldu8(Iocore.fdc + _FDC.int_timer + i) - 1 & 0xff);
                if (ldu8(Iocore.fdc + _FDC.int_timer + i) == 0) {
                    st32(Iocore.fdc + _FDC.stat + i * 4, ldu8(Iocore.fdc + _FDC.int_stat + i));
                    fdc_interrupt();
                }
            }
            if (ld32(fdc_seeksndtimeout + i * 4) > 0) {
                st32(fdc_seeksndtimeout + i * 4, ld32(fdc_seeksndtimeout + i * 4) - 1);
            }
        }
    }

    /**
     * ---- I/O
     */
    public static void fdc_o92(int port, int dat) {
        if (((port >>> 4 ^ ldu8(Iocore.fdc + _FDC.chgreg)) & 1) != 0) {
            return;
        }
        // * 170101 ST modified to work on Windows 9x/2000 form ... * /
        // if (fdc.status & FDCSTAT_DIO) {
        // fdc.status &= ~FDCSTAT_DIO;
        // fdc.status |= FDCSTAT_RQM;
        // }
        // * 170101 ST modified to work on Windows 9x/2000 ... to * /
        if ((ldu8(Iocore.fdc + _FDC.status) & (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO)) == Fdc_h.FDCSTAT_RQM) {
            fdc_datawrite(dat);
        }
    }

    public static void fdc_o94(int port, int dat) {
        int i = 0;
        if (((port >>> 4 ^ ldu8(Iocore.fdc + _FDC.chgreg)) & 1) != 0) {
            return;
        }
        if (((ldu8(Iocore.fdc + _FDC.ctrlreg) ^ dat) & 0x10) != 0) {
            fdcstatusreset();
            fdc_dmaready(0);
            Dmac.dmac_check();
        }
        // 170101 ST modified to work on Windows 9x/2000 form ...
        if (((ldu8(Iocore.fdc + _FDC.ctrlreg) ^ dat) & 0x80) != 0) {
            if ((dat & 0x80) != 0) {
                fdcstatusreset();
                if ((dat & 0x08) != 0) {
                    // XXX: Workaround for OSASK
                    // FDCリセット後 1,024ms以内にINTがアクティブになる
                    for (i = 0; i < 4; i = i + 1 & 0xff) {
                        st8(Iocore.fdc + _FDC.int_stat + i, ld32(Iocore.fdc + _FDC.stat + i * 4) & 0xff);
                        st8(Iocore.fdc + _FDC.int_timer + i, 6);
                    }
                }
            }
        }
        if ((ldu8(Iocore.fdc + _FDC.chgreg) & 4) != 0) {
            if (((ldu8(Iocore.fdc + _FDC.ctrlreg) ^ dat) & 0x08) != 0) {
                if ((dat & 0x08) != 0) {
                    for (i = 0; i < 4; i = i + 1 & 0xff) {
                        if (Fddfile.fdd_diskready(i) != 0) {
                            st8(Iocore.fdc + _FDC.int_stat + i, Fdc_h.FDCRLT_AI | i);
                            st8(Iocore.fdc + _FDC.int_timer + i, 6);
                            st8(Iocore.fdc + _FDC.status, (ldu8(Iocore.fdc + _FDC.status) | 1 << i) & 0xff);
                        }
                    }
                }
            }
        }
        // 170101 ST modified to work on Windows 9x/2000 ... to
        st8(Iocore.fdc + _FDC.ctrlreg, dat);
    }

    public static int fdc_i90(int port) {
        if (((port >>> 4 ^ ldu8(Iocore.fdc + _FDC.chgreg)) & 1) != 0) {
            return 0xff;
        }
        return ldu8(Iocore.fdc + _FDC.status);
    }

    public static int fdc_i92(int port) {
        int ret = 0;
        if (((port >>> 4 ^ ldu8(Iocore.fdc + _FDC.chgreg)) & 1) != 0) {
            return 0xff;
        }
        if ((ldu8(Iocore.fdc + _FDC.status) & (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO)) == (Fdc_h.FDCSTAT_RQM | Fdc_h.FDCSTAT_DIO)) {
            ret = fdc_dataread();
        } else {
            ret = ldu8(Iocore.fdc + _FDC.lastdata);
        }
        return ret;
    }

    public static int fdc_i94(int port) {
        int ret = 0;
        if (((port >>> 4 ^ ldu8(Iocore.fdc + _FDC.chgreg)) & 1) != 0) {
            return 0xff;
        }
        ret = 0x40;
        if ((port & 0x10) == 0) {
            ret = ret | 0x20;
            // DMA
            ret = ret | 0x10;
        }
        if ((ldu8(Pccore.pccore + PCCORE.dipsw) & 8) != 0) {
            ret = ret | 0x04;
        } else {
            ret = ret | 0x08;
        }
        return ret;
    }

    public static void fdc_obe(int port, int dat) {
        st8(Iocore.fdc + _FDC.chgreg, dat);
        if ((ldu8(Iocore.fdc + _FDC.chgreg) & 2) != 0) {
            st8(Iocore.fdc + _FDC.ctrlfd, Fddfile_h.DISKTYPE_2HD);
        } else {
            st8(Iocore.fdc + _FDC.ctrlfd, Fddfile_h.DISKTYPE_2DD);
        }
    }

    public static int fdc_ibe(int port) {
        return ldu8(Iocore.fdc + _FDC.chgreg) & 3 | 8 | 0xf0;
    }

    public static void fdc_o4be(int port, int dat) {
        st8(Iocore.fdc + _FDC.reg144, dat);
        if ((dat & 0x10) != 0) {
            st8(Iocore.fdc + _FDC.rpm + (dat >> 5 & 3), dat & 1);
        }
    }

    public static int fdc_i4be(int port) {
        return ldu8(Iocore.fdc + _FDC.rpm + (ldu8(Iocore.fdc + _FDC.reg144) >> 5 & 3)) | 0xfe;
    }

    public static void fdc_reset(int pConfig) {
        Libc.memset(Iocore.fdc, 0, _FDC.SIZEOF);
        fdc_diag_nfd1_mode = 1 == 0 ? 1 : 0;
        st8(Iocore.fdc + _FDC.equip, ldu8(pConfig + NP2CFG.fddequip));
        st8(Iocore.fdc + _FDC.support144, 1);
        fdcstatusreset();
        Dmac.dmac_attach(Dmac_h.DMADEV_2HD, FDC_DMACH2HD);
        Dmac.dmac_attach(Dmac_h.DMADEV_2DD, FDC_DMACH2DD);
        st8(Iocore.fdc + _FDC.ctrlfd, Fddfile_h.DISKTYPE_2HD);
        st8(Iocore.fdc + _FDC.chgreg, 3);
    }

    public static void fdc_bind() {
        Iocore.iocore_attachcmnoutex(0x0090, 0x00f9, fdco90, 4);
        Iocore.iocore_attachcmninpex(0x0090, 0x00f9, fdci90, 4);
        Iocore.iocore_attachcmnoutex(0x00c8, 0x00f9, fdco90, 4);
        Iocore.iocore_attachcmninpex(0x00c8, 0x00f9, fdci90, 4);
        if (ldu8(Iocore.fdc + _FDC.support144) != 0) {
            Iocore.iocore_attachout(0x04be, fp_fdc_o4be);
            Iocore.iocore_attachinp(0x04be, fp_fdc_i4be);
        }
        Iocore.iocore_attachsysoutex(0x00be, 0x0cff, fdcobe, 1);
        Iocore.iocore_attachsysinpex(0x00be, 0x0cff, fdcibe, 1);
    }
}

// ported from np2kai: cbus/atapicmd.c

package vavi.apps.np2kai2.cbus;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.fdd.Sxsi;
import vavi.apps.np2kai2.fdd.Sxsi_h;
import vavi.apps.np2kai2.fdd.Sxsicd;
import vavi.apps.np2kai2.io.Pic;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.IDEIO;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._CDTRK;
import vavi.apps.np2kai2.struct._IDEDRV;
import vavi.apps.np2kai2.struct._NEVENT;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._SXSIDEV;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * atapicmd.c
 */
@SuppressWarnings("unused")
public final class Atapicmd {

    private Atapicmd() {}

    /**
     * INQUIRY
     */
    public static final int cdrom_inquiry = alloc(36, 4);
    public static int mediachangeflag = 0;
    /**
     * page code changeable value
     */
    public static final int chgval_pagecode_01 = alloc(8, 4);
    public static final int chgval_pagecode_0d = alloc(8, 4);
    public static final int chgval_pagecode_0e = alloc(16, 4);
    public static final int chgval_pagecode_2a = alloc(20, 4);
    /**
     * page code default value
     */
    public static final int defval_pagecode_01 = alloc(8, 4);
    public static final int defval_pagecode_0d = alloc(8, 4);
    public static final int defval_pagecode_0e = alloc(16, 4);
    public static final int defval_pagecode_2a = alloc(20, 4);
    /**
     * "NEC CD-ROM" unique? (for neccdd.sys)
     * It's just a stub, all values are unknown...
     */
    public static final int chgval_pagecode_0f = alloc(16, 4);
    public static final int defval_pagecode_0f = alloc(16, 4);

    /** initial values of the static data */
    public static void init_() {
        init8(cdrom_inquiry,
                0x05, 0x80, 0x00, 0x21, 0x1f, 0x00, 0x00, 0x00, 'N', 'E', 'C', ' ', ' ', ' ', ' ', ' ',
                'C', 'D', '-', 'R', 'O', 'M', ' ', 'D', 'R', 'I', 'V', 'E', ':', '9', '8', ' ',
                '1', '.', '0', ' ');
        init8(chgval_pagecode_01, 0x00, 0x00, 0x37, 0xff, 0x00, 0x00, 0x00, 0x00);
        init8(chgval_pagecode_0d, 0x00, 0x00, 0x00, 0x0f, 0xff, 0xff, 0xff, 0xff);
        init8(chgval_pagecode_0e, 0x00, 0x00, 0x02, 0x00, 0x00, 0x00, 0xff, 0xff, 0x0f, 0xff, 0x0f, 0xff, 0x00, 0x00, 0x00, 0x00);
        init8(chgval_pagecode_2a,
                0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x02, 0xc2, 0x00, 0x02, 0x00, 0x00, 0x02, 0xc2,
                0x00, 0x00, 0x00, 0x00);
        init8(defval_pagecode_01, 0x01, 0x06, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00);
        init8(defval_pagecode_0d, 0x0d, 0x06, 0x00, 0x00, 0x00, 0x3c, 0x00, 0x4b);
        init8(defval_pagecode_0e, 0x0e, 0x0e, 0x04, 0x00, 0x00, 0x00, 0x00, 0x4b, 0x01, 0xff, 0x02, 0xff, 0x00, 0x00, 0x00, 0x00);
        init8(defval_pagecode_2a,
                0x2a, 0x12, 0x00, 0x00, 0x71, 0x65, 0x29, 0x07, 0x02, 0xc2, 0x00, 0xff, 0x00, 0x80, 0x02, 0xc2,
                0x00, 0x00, 0x00, 0x00);
        init8(chgval_pagecode_0f, 0x0f, 0x10, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00);
        init8(defval_pagecode_0f, 0x0f, 0x10, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00);
    }

    public static void senddata(int drv, int size, int limit) {
        size = Integer.compareUnsigned(size, limit) < 0 ? size : limit;
        st8(drv + _IDEDRV.sc, Ideio_h.IDEINTR_IO);
        st16(drv + _IDEDRV.cy, size & 0xffff);
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~(Ideio_h.IDESTAT_BSY | Ideio_h.IDESTAT_DMRD | Ideio_h.IDESTAT_SERV | Ideio_h.IDESTAT_CHK));
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | (Ideio_h.IDESTAT_DRQ | Ideio_h.IDESTAT_DSC));
        // XXX: set Drive Seek Complete bit np21w ver0.86 rev29
        st8(drv + _IDEDRV.error, 0);
        {
            st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
            st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_NO_SENSE << 4);
            st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_NO_SENSE);
        }
        st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_NO_ADDITIONAL_SENSE_INFORMATION);
        st8(drv + _IDEDRV.bufdir, Ideio_h.IDEDIR_IN);
        st8(drv + _IDEDRV.buftc, Ideio_h.IDETC_TRANSFEREND);
        st32(drv + _IDEDRV.bufpos, 0);
        st32(drv + _IDEDRV.bufsize, size);
        if ((ldu8(drv + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0) {
            // TRACEOUT(("atapicmd: senddata()"));
            st8(Ideio.ideio + IDEIO.bank, ldu8(Ideio.ideio + IDEIO.bank + 1) | 0x80);
            // ????
            Pic.pic_setirq(Ideio_h.IDE_IRQ);
        }
    }

    public static void cmddone(int drv) {
        st8(drv + _IDEDRV.sc, Ideio_h.IDEINTR_IO | Ideio_h.IDEINTR_CD);
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~(Ideio_h.IDESTAT_BSY | Ideio_h.IDESTAT_DRQ | Ideio_h.IDESTAT_SERV | Ideio_h.IDESTAT_CHK));
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | (Ideio_h.IDESTAT_DRDY | Ideio_h.IDESTAT_DSC));
        // XXX: set Drive Seek Complete bit np21w ver0.86 rev13
        st8(drv + _IDEDRV.error, 0);
        {
            st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
            st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_NO_SENSE << 4);
            st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_NO_SENSE);
        }
        st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_NO_ADDITIONAL_SENSE_INFORMATION);
        if ((ldu8(drv + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0) {
            // TRACEOUT(("atapicmd: cmddone()"));
            st8(Ideio.ideio + IDEIO.bank, ldu8(Ideio.ideio + IDEIO.bank + 1) | 0x80);
            // ????
            Pic.pic_setirq(Ideio_h.IDE_IRQ);
        }
    }

    public static void senderror(int drv) {
        // drv->sc = IDEINTR_IO;
        st8(drv + _IDEDRV.sc, Ideio_h.IDEINTR_IO | Ideio_h.IDEINTR_CD);
        // set Command or Data bit np21w ver0.86 rev38
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~(Ideio_h.IDESTAT_BSY | Ideio_h.IDESTAT_DMRD | Ideio_h.IDESTAT_SERV | Ideio_h.IDESTAT_DRQ));
        // clear DRQ bit np21w ver0.86 rev38
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | (Ideio_h.IDESTAT_CHK | Ideio_h.IDESTAT_DSC));
        if ((ldu8(drv + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0) {
            // TRACEOUT(("atapicmd: senderror()"));
            st8(Ideio.ideio + IDEIO.bank, ldu8(Ideio.ideio + IDEIO.bank + 1) | 0x80);
            // ????
            Pic.pic_setirq(Ideio_h.IDE_IRQ);
        }
    }

    public static void sendabort(int drv) {
        st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_ABORTED_COMMAND);
        st8(drv + _IDEDRV.error, Ideio_h.IDEERR_ABRT);
        senderror(drv);
    }

    public static void stop_daplay(int drv) {
        // "Play operation SHALL stopped" commands (INF-8090)
        // 0xA1 blank
        // 0x5B close track/session
        // 0x04 format unit
        // 0xA6 load/unload medium
        // 0x28 read(10)
        // 0xA8 read(12)
        // 0x58 repair rzone
        // 0x2B seek
        // 0x1B start/stop unit
        // 0x4E stop play/scan
        // 0x2F verify(10)
        // 0x2A write(10)
        // 0xAA write(12)
        // 0x2E write and verify(10)
        // "Play operation SHALL NOT stopped" commands (INF-8090)
        // 0x46 get configuration
        // 0x4A get event/status notification
        // 0x12 inquiry
        // 0xBD mechanism status
        // 0x55 mode select
        // 0x5A mode sense
        // 0x1E prevent allow medium removal
        // 0x5C read buffer capacity
        // 0x25 read capacity
        // 0x03 request sense
        // 0xA7 set read ahead
        // 0x35 synchronize cache(10)
        // 0x00 test unit ready
        if ((ldu8(Ideio.ideio + IDEIO.daplaying) & 1 << (ldu8(drv + _IDEDRV.sxsidrv) & 3)) != 0) {
            // stop playing audio
            st8(Ideio.ideio + IDEIO.daplaying, ldu8(Ideio.ideio + IDEIO.daplaying) & ~(1 << (ldu8(drv + _IDEDRV.sxsidrv) & 3)));
        }
        st32(drv + _IDEDRV.daflag, 0x13);
        st32(drv + _IDEDRV.dacurpos, 0);
        st32(drv + _IDEDRV.dalength, 0);
    }

    public static void atapicmd_a0(int drv) {
        int lba = 0;
        int leng = 0;
        int cmd = 0;
        cmd = ldu8(drv + _IDEDRV.buf);
        switch (cmd) {
        case 0x00:
            if ((ldu8(drv + _IDEDRV.media) & 1 << 0) == 0) {
                // medium not present
                {
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_NOT_READY << 4);
                    st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_NOT_READY);
                }
                st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_MEDIUM_NOT_PRESENT);
                if (ldu8(drv + _IDEDRV.sxsidrv) == Sxsi.cdchange_drv && ld32(Nevent.g_nevent + _NEVENT.item + 28 * _NEVENTITEM.SIZEOF + _NEVENTITEM.clock) > 0) {
                    if (mediachangeflag == 6) {
                        Nevent.nevent_set(Nevent_h.NEVENT_CDWAIT, 500, Sxsi.fp_cdchange_timeoutproc, Nevent_h.NEVENT_ABSOLUTE);
                    } else if (mediachangeflag == 0) {
                        Nevent.nevent_setbyms(Nevent_h.NEVENT_CDWAIT, 1000, Sxsi.fp_cdchange_timeoutproc, Nevent_h.NEVENT_ABSOLUTE);
                    }
                }
                if (mediachangeflag < 6) {
                    mediachangeflag++;
                }
                // drv->status |= IDESTAT_ERR;
                // drv->error = IDEERR_MCNG;
                senderror(drv);
                break;
            }
            if ((ldu8(drv + _IDEDRV.media) & 1 << 1) != 0) {
                int olderror = ldu8(drv + _IDEDRV.error);
                {
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_NOT_READY << 4);
                    st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_NOT_READY);
                }
                if (ldu8(drv + _IDEDRV.damsfbcd) != 0) {
                    // NECCDD.SYS
                    // if(mediachangeflag){
                    // if(mediachangeflag >= MEDIA_CHANGE_WAIT){
                    st8(drv + _IDEDRV.media, ldu8(drv + _IDEDRV.media) & ~(1 << 1));
                    st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_NOT_READY_TO_READY_TRANSITION);
                } else {
                    // for WinNT,2000 setup
                    // if(mediachangeflag >= MEDIA_CHANGE_WAIT){
                    st8(drv + _IDEDRV.media, ldu8(drv + _IDEDRV.media) & ~(1 << 1));
                    st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_MEDIUM_NOT_PRESENT);
                }
                // stop playing audio
                st8(Ideio.ideio + IDEIO.daplaying, ldu8(Ideio.ideio + IDEIO.daplaying) & ~(1 << (ldu8(drv + _IDEDRV.sxsidrv) & 3)));
                st32(drv + _IDEDRV.daflag, 0x13);
                st32(drv + _IDEDRV.dacurpos, 0);
                st32(drv + _IDEDRV.dalength, 0);
                senderror(drv);
                break;
            }
            mediachangeflag = 0;
            // if(drv->error & IDEERR_MCNG){
            // drv->status &= ~IDESTAT_ERR;
            // drv->error &= ~IDEERR_MCNG;
            // }
            cmddone(drv);
            break;
        case 0x03:
            leng = ldu8(drv + _IDEDRV.buf + 4);
            Libc.memset(drv + _IDEDRV.buf, 0, 18);
            st8(drv + _IDEDRV.buf, 0x70);
            st8(drv + _IDEDRV.buf + 2, ldu8(drv + _IDEDRV.sk));
            st8(drv + _IDEDRV.buf + 7, 11);
            // length
            st8(drv + _IDEDRV.buf + 12, ldu16(drv + _IDEDRV.asc) & 0xff);
            // Additional Sense Code
            st8(drv + _IDEDRV.buf + 13, ldu16(drv + _IDEDRV.asc) >> 8 & 0xff);
            // Additional Sense Code Qualifier (Optional)
            senddata(drv, 18, leng);
            break;
        case 0x12:
            leng = ldu8(drv + _IDEDRV.buf + 4);
            Libc.memcpy(drv + _IDEDRV.buf, cdrom_inquiry, 36);
            senddata(drv, 36, leng);
            break;
        case 0x1b:
            atapi_cmd_start_stop_unit(drv);
            break;
        case 0x1e:
            atapi_cmd_prevent_allow_medium_removal(drv);
            break;
        case 0x25:
            atapi_cmd_read_capacity(drv);
            break;
        case 0x28:
            lba = (ldu8(drv + _IDEDRV.buf + 2) << 24) + (ldu8(drv + _IDEDRV.buf + 3) << 16) + (ldu8(drv + _IDEDRV.buf + 4) << 8) + ldu8(drv + _IDEDRV.buf + 5);
            leng = (ldu8(drv + _IDEDRV.buf + 7) << 8) + ldu8(drv + _IDEDRV.buf + 8);
            atapi_cmd_read(drv, lba, leng);
            break;
        case 0xbe:
            lba = (ldu8(drv + _IDEDRV.buf + 2) << 24) + (ldu8(drv + _IDEDRV.buf + 3) << 16) + (ldu8(drv + _IDEDRV.buf + 4) << 8) + ldu8(drv + _IDEDRV.buf + 5);
            leng = (ldu8(drv + _IDEDRV.buf + 6) << 16) + (ldu8(drv + _IDEDRV.buf + 7) << 8) + ldu8(drv + _IDEDRV.buf + 8);
            atapi_cmd_read_cd(drv, lba, leng);
            break;
        case 0xb9:
            atapi_cmd_read_cd_msf(drv);
            break;
        case 0x2b:
            lba = (ldu8(drv + _IDEDRV.buf + 2) << 24) + (ldu8(drv + _IDEDRV.buf + 3) << 16) + (ldu8(drv + _IDEDRV.buf + 4) << 8) + ldu8(drv + _IDEDRV.buf + 5);
            atapi_cmd_seek(drv, lba);
            break;
        case 0x55:
            atapi_cmd_mode_select(drv);
            break;
        case 0x5a:
            atapi_cmd_mode_sense(drv);
            break;
        case 0x42:
            atapi_cmd_readsubch(drv);
            break;
        case 0x43:
            atapi_cmd_readtoc(drv);
            break;
        case 0x45:
            atapi_cmd_playaudio(drv);
            break;
        case 0x46:
            leng = ldu8(drv + _IDEDRV.buf + 7) | ldu8(drv + _IDEDRV.buf + 8) << 8;
            Libc.memset(drv + _IDEDRV.buf, 0, 512);
            st8(drv + _IDEDRV.buf + 10, 3);
            st8(drv + _IDEDRV.buf + 6, 8);
            if (leng == 0) {
                leng = 12;
            }
            senddata(drv, 512, leng);
            break;
        case 0x47:
            atapi_cmd_playaudiomsf(drv);
            break;
        case 0x4b:
            atapi_cmd_pauseresume(drv);
            break;
        case 0xbd:
            atapi_cmd_mechanismstatus(drv);
            break;
        default:
            sendabort(drv);
            break;
        }
    }

    public static void atapi_cmd_start_stop_unit(int drv) {
        int power = 0;
        int sxsi = 0;
        L1: {
            sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
            stop_daplay(drv);
            power = ldu8(drv + _IDEDRV.buf + 4) >> 4;
            if (power != 0) {
                // power control is not supported
                {
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST << 4);
                    st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST);
                }
                st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_INVALID_FIELD_IN_CDB);
                break L1;
            }
            switch (ldu8(drv + _IDEDRV.buf + 4) & 3) {
            case 0:
                break;
            case 1:
                if ((ldu8(drv + _IDEDRV.media) & 1 << 0) == 0) {
                    atapi_cmd_readtoc(drv);
                    return;
                }
                break;
            case 2:
                {
                    {
                        st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                        st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST << 4);
                        st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST);
                    }
                    st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_INVALID_FIELD_IN_CDB);
                    break L1;
                }
            case 3:
                {
                    {
                        st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                        st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST << 4);
                        st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST);
                    }
                    st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_INVALID_FIELD_IN_CDB);
                    break L1;
                }
            }
            if ((ldu8(drv + _IDEDRV.media) & 1 << 0) == 0) {
                // medium not present
                {
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_NOT_READY << 4);
                    st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_NOT_READY);
                }
                st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_MEDIUM_NOT_PRESENT);
                break L1;
            }
            // XXX play/read TOC, stop
            cmddone(drv);
            return;
        }
        senderror(drv);
    }

    /**
     * 0x1e: PREVENT/ALLOW MEDIUM REMOVAL
     */
    public static void atapi_cmd_prevent_allow_medium_removal(int drv) {
        // XXX
        cmddone(drv);
    }

    /**
     * 0x25: READ CAPACITY
     */
    public static void atapi_cmd_read_capacity(int drv) {
        // XXX
        int blklen = 2048;
        // drv->secsize;
        int b = drv + _IDEDRV.buf;
        int sxsi = 0;
        int totals = 0;
        sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
        if (sxsi == 0 || (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) == 0 && ldu8(drv + _IDEDRV.device) != Ideio_h.IDETYPE_CDROM) {
            senderror(drv);
            return;
        }
        totals = (int) ld64(sxsi + _SXSIDEV.totals);
        st8(b, totals >>> 24);
        st8(b + 1, totals >>> 16 & 0xff);
        st8(b + 2, totals >>> 8 & 0xff);
        st8(b + 3, totals & 0xff);
        st8(b + 4, blklen >>> 24);
        st8(b + 5, blklen >>> 16 & 0xff);
        st8(b + 6, blklen >>> 8 & 0xff);
        st8(b + 7, blklen & 0xff);
        senddata(drv, 8, 8);
    }

    public static void atapi_dataread(int drv) {
        int sxsi = 0;
        sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
        // エラー処理目茶苦茶〜
        if (ld32(drv + _IDEDRV.nsectors) == 0) {
            sendabort(drv);
            return;
        }
        st8(sxsi + _SXSIDEV.cdflag_ecc, ldu8(sxsi + _SXSIDEV.cdflag_ecc) & ~Sxsi_h.CD_ECC_BITMASK | Sxsi_h.CD_ECC_NOERROR);
        if (Sxsi.sxsi_read(ldu8(drv + _IDEDRV.sxsidrv), ld32(drv + _IDEDRV.sector) & 0xffffffffL, drv + _IDEDRV.buf, 2048) != 0) {
            {
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST << 4);
                st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST);
            }
            st16(drv + _IDEDRV.asc, 0x21);
            senderror(drv);
            st8(sxsi + _SXSIDEV.cdflag_ecc, ldu8(sxsi + _SXSIDEV.cdflag_ecc) & ~Sxsi_h.CD_ECC_BITMASK | Sxsi_h.CD_ECC_NOERROR);
            return;
        }
        // EDC/ECC check
        if (ldu8(Pccore.np2cfg + NP2CFG.usecdecc) != 0 && (ldu8(sxsi + _SXSIDEV.cdflag_ecc) & Sxsi_h.CD_ECC_BITMASK) == Sxsi_h.CD_ECC_ERROR) {
            {
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_MEDIUM_ERROR << 4);
                st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_MEDIUM_ERROR);
            }
            st8(drv + _IDEDRV.sk, 0x03);
            st16(drv + _IDEDRV.asc, 0x11);
            st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | Ideio_h.IDESTAT_ERR);
            st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Ideio_h.IDEERR_UNC);
            st8(sxsi + _SXSIDEV.cdflag_ecc, ldu8(sxsi + _SXSIDEV.cdflag_ecc) & ~Sxsi_h.CD_ECC_BITMASK | Sxsi_h.CD_ECC_NOERROR);
            senderror(drv);
            return;
        }
        st32(drv + _IDEDRV.sector, ld32(drv + _IDEDRV.sector) + 1);
        st32(drv + _IDEDRV.nsectors, ld32(drv + _IDEDRV.nsectors) - 1);
        st8(drv + _IDEDRV.sc, Ideio_h.IDEINTR_IO);
        st16(drv + _IDEDRV.cy, 2048);
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~(Ideio_h.IDESTAT_BSY | Ideio_h.IDESTAT_DMRD | Ideio_h.IDESTAT_SERV | Ideio_h.IDESTAT_CHK));
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | Ideio_h.IDESTAT_DRQ);
        st8(drv + _IDEDRV.error, 0);
        {
            st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
            st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_NO_SENSE << 4);
            st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_NO_SENSE);
        }
        st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_NO_ADDITIONAL_SENSE_INFORMATION);
        st8(drv + _IDEDRV.bufdir, Ideio_h.IDEDIR_IN);
        st8(drv + _IDEDRV.buftc, ld32(drv + _IDEDRV.nsectors) != 0 ? Ideio_h.IDETC_ATAPIREAD : Ideio_h.IDETC_TRANSFEREND);
        st32(drv + _IDEDRV.bufpos, 0);
        st32(drv + _IDEDRV.bufsize, 2048);
        if (ldu8(Pccore.np2cfg + NP2CFG.usecdecc) != 0 && (ldu8(sxsi + _SXSIDEV.cdflag_ecc) & Sxsi_h.CD_ECC_BITMASK) == Sxsi_h.CD_ECC_RECOVERED) {
            st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | Ideio_h.IDESTAT_CORR);
            {
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_RECOVERED_ERROR << 4);
                st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_RECOVERED_ERROR);
            }
            st16(drv + _IDEDRV.asc, 0x18);
        }
        st8(sxsi + _SXSIDEV.cdflag_ecc, ldu8(sxsi + _SXSIDEV.cdflag_ecc) & ~Sxsi_h.CD_ECC_BITMASK | Sxsi_h.CD_ECC_NOERROR);
        if ((ldu8(drv + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0) {
            // TRACEOUT(("atapicmd: senddata()"));
            st8(Ideio.ideio + IDEIO.bank, ldu8(Ideio.ideio + IDEIO.bank + 1) | 0x80);
            // ????
            Pic.pic_setirq(Ideio_h.IDE_IRQ);
        }
    }

    public static void atapi_dataread_end(int drv) {
        int sxsi = 0;
        sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
        st32(drv + _IDEDRV.sector, ld32(drv + _IDEDRV.sector) + 1);
        st32(drv + _IDEDRV.nsectors, ld32(drv + _IDEDRV.nsectors) - 1);
        st8(drv + _IDEDRV.sc, Ideio_h.IDEINTR_IO);
        st16(drv + _IDEDRV.cy, 2048);
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~(Ideio_h.IDESTAT_DMRD | Ideio_h.IDESTAT_SERV | Ideio_h.IDESTAT_CHK));
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | Ideio_h.IDESTAT_DRQ);
        st8(drv + _IDEDRV.error, 0);
        {
            st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
            st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_NO_SENSE << 4);
            st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_NO_SENSE);
        }
        st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_NO_ADDITIONAL_SENSE_INFORMATION);
        st8(drv + _IDEDRV.bufdir, Ideio_h.IDEDIR_IN);
        st8(drv + _IDEDRV.buftc, ld32(drv + _IDEDRV.nsectors) != 0 ? Ideio_h.IDETC_ATAPIREAD : Ideio_h.IDETC_TRANSFEREND);
        st32(drv + _IDEDRV.bufpos, 0);
        st32(drv + _IDEDRV.bufsize, 2048);
        if (ldu8(Pccore.np2cfg + NP2CFG.usecdecc) != 0 && (ldu8(sxsi + _SXSIDEV.cdflag_ecc) & Sxsi_h.CD_ECC_BITMASK) == Sxsi_h.CD_ECC_RECOVERED) {
            st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) | Ideio_h.IDESTAT_CORR);
            {
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_RECOVERED_ERROR << 4);
                st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_RECOVERED_ERROR);
            }
            st16(drv + _IDEDRV.asc, 0x18);
        }
        st8(sxsi + _SXSIDEV.cdflag_ecc, ldu8(sxsi + _SXSIDEV.cdflag_ecc) & ~Sxsi_h.CD_ECC_BITMASK | Sxsi_h.CD_ECC_NOERROR);
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_BSY);
        // 念のため直前で解除
        if ((ldu8(drv + _IDEDRV.ctrl) & Ideio_h.IDECTRL_NIEN) == 0) {
            // TRACEOUT(("atapicmd: senddata()"));
            st8(Ideio.ideio + IDEIO.bank, ldu8(Ideio.ideio + IDEIO.bank + 1) | 0x80);
            // ????
            Pic.pic_setirq(Ideio_h.IDE_IRQ);
        }
    }

    public static void atapi_dataread_errorend(int drv) {
        int sxsi = 0;
        sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
        st8(drv + _IDEDRV.status, ldu8(drv + _IDEDRV.status) & ~Ideio_h.IDESTAT_DRQ);
        {
            st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
            st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST << 4);
            st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST);
        }
        st16(drv + _IDEDRV.asc, 0x21);
        st8(sxsi + _SXSIDEV.cdflag_ecc, ldu8(sxsi + _SXSIDEV.cdflag_ecc) & ~Sxsi_h.CD_ECC_BITMASK | Sxsi_h.CD_ECC_NOERROR);
        senderror(drv);
    }

    public static void atapi_cmd_read(int drv, int lba, int nsec) {
        st32(drv + _IDEDRV.sector, lba);
        st32(drv + _IDEDRV.nsectors, nsec);
        atapi_dataread(drv);
    }

    public static void atapi_cmd_read_cd(int drv, int lba, int nsec) {
        final int fp = enter(2368);
        int bufsize = 0;
        st32(drv + _IDEDRV.sector, lba);
        st32(drv + _IDEDRV.nsectors, nsec);
        // エラー処理目茶苦茶〜
        if (ld32(drv + _IDEDRV.nsectors) == 0) {
            cmddone(drv);
            leave(fp + 2368);
            return;
        }
        int sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
        st8(sxsi + _SXSIDEV.cdflag_ecc, ldu8(sxsi + _SXSIDEV.cdflag_ecc) & ~Sxsi_h.CD_ECC_BITMASK | Sxsi_h.CD_ECC_NOERROR);
        final int tracks_p = fp + 0;
        st32(tracks_p, 0);
        int trk = Sxsicd.sxsicd_gettrk(sxsi, tracks_p);
        int isCDDA = 1;
        for (int i = 0; Integer.compareUnsigned(i, ld32(tracks_p)) < 0; i++) {
            if (Integer.compareUnsigned(ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.str_sec), ld32(drv + _IDEDRV.sector)) <= 0 && Integer.compareUnsigned(ld32(drv + _IDEDRV.sector), ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.end_sec)) <= 0) {
                isCDDA = ldu8(trk + i * _CDTRK.SIZEOF + _CDTRK.adr_ctl) == 0x10 ? 1 : 0;
                break;
            }
        }
        if (isCDDA != 0) {
            // Audio
            if (Sxsicd.sxsicd_readraw(sxsi, ld32(drv + _IDEDRV.sector) & 0xffffffffL, drv + _IDEDRV.buf) != Common_h.SUCCESS) {
                atapi_dataread_errorend(0);
                leave(fp + 2368);
                return;
            }
            bufsize = 2352;
        } else {
            final int rawdata = fp + 4;
            // MODE1 raw sector reference layout:
            // Sync          12 bytes  [0    .. 11]
            // Header         4 bytes  [12   .. 15]
            // User Data   2048 bytes  [16   .. 2063]
            // EDC            4 bytes  [2064 .. 2067]
            // Pad            8 bytes  [2068 .. 2075]
            // ECC          276 bytes  [2076 .. 2351]
            // 参照: MMC-3 Draft Revision 10g, 5.17 READ CD Command
            // https://www.13thmonkey.org/documentation/SCSI/mmc3r10g.pdf
            int data_selection = ldu8(drv + _IDEDRV.buf + 9);
            int header_code = data_selection >> 5 & 0x03;
            int has_header = header_code == 1 || header_code == 3 ? 1 : 0;
            int has_subheader = header_code == 2 || header_code == 3 ? 1 : 0;
            int has_sync = (data_selection & 0x80) != 0 && has_header != 0 ? 1 : 0;
            int has_data = (data_selection & 0x10) != 0 ? 1 : 0;
            int has_edcecc = (data_selection & 0x08) != 0 ? 1 : 0;
            // 条件がかなり複雑。
            // ATAPI CD-ROM Specificationの
            // Table 99 - Number of Bytes Returned Based on Data Selection Field
            // を参照
            if (Sxsicd.sxsicd_readraw(sxsi, ld32(drv + _IDEDRV.sector) & 0xffffffffL, rawdata) != Common_h.SUCCESS) {
                atapi_dataread_errorend(0);
                leave(fp + 2368);
                return;
            }
            bufsize = 0;
            int bufptr = drv + _IDEDRV.buf;
            if (has_sync != 0) {
                Libc.memcpy(bufptr, rawdata, 12);
                bufptr += 12;
                bufsize += 12;
            }
            if (has_header != 0) {
                Libc.memcpy(bufptr, rawdata + 12, 4);
                bufptr += 4;
                bufsize += 4;
            }
            if (has_subheader != 0) {
                if (has_data == 0) {
                    Libc.memset(bufptr, 0, 8);
                    bufptr += 8;
                    bufsize += 8;
                }
            }
            if (has_data != 0) {
                Libc.memcpy(bufptr, rawdata + 12 + 4 + 8, 2048);
                bufptr += 2048;
                bufsize += 2048;
            }
            if (has_edcecc != 0) {
                Libc.memcpy(bufptr, rawdata + 12 + 4 + 2048, 288);
                bufptr += 288;
                bufsize += 288;
            }
        }
        atapi_dataread_end(drv);
        st32(drv + _IDEDRV.bufsize, bufsize);
        st16(drv + _IDEDRV.cy, bufsize & 0xffff);
        leave(fp + 2368);
    }

    public static void atapi_cmd_read_cd_msf(int drv) {
        int pos = 0;
        int leng = 0;
        int M = 0;
        int S = 0;
        int F = 0;
        if (ldu8(drv + _IDEDRV.damsfbcd) != 0) {
            M = (ldu8(drv + _IDEDRV.buf + 3) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 3) & 0xf);
            S = (ldu8(drv + _IDEDRV.buf + 4) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 4) & 0xf);
            F = (ldu8(drv + _IDEDRV.buf + 5) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 5) & 0xf);
            pos = (M * 60 + S) * 75 + F;
            M = (ldu8(drv + _IDEDRV.buf + 6) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 6) & 0xf);
            S = (ldu8(drv + _IDEDRV.buf + 7) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 7) & 0xf);
            F = (ldu8(drv + _IDEDRV.buf + 8) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 8) & 0xf);
            leng = (M * 60 + S) * 75 + F;
        } else {
            M = ldu8(drv + _IDEDRV.buf + 3);
            S = ldu8(drv + _IDEDRV.buf + 4);
            F = ldu8(drv + _IDEDRV.buf + 5);
            pos = (M * 60 + S) * 75 + F;
            M = ldu8(drv + _IDEDRV.buf + 6);
            S = ldu8(drv + _IDEDRV.buf + 7);
            F = ldu8(drv + _IDEDRV.buf + 8);
            leng = (M * 60 + S) * 75 + F;
        }
        if (Integer.compareUnsigned(leng, pos) > 0) {
            leng -= pos;
        } else {
            leng = 0;
        }
        if (Integer.compareUnsigned(pos, 150) >= 0) {
            pos -= 150;
        } else {
            pos = 0;
        }
        atapi_cmd_read_cd(drv, pos, leng);
    }

    /**
     * 0x55: MODE SELECT
     */
    public static void atapi_cmd_mode_select(int drv) {
        int leng = 0;
        leng = (ldu8(drv + _IDEDRV.buf + 7) << 8) + ldu8(drv + _IDEDRV.buf + 8);
        if ((ldu8(drv + _IDEDRV.buf + 1) & 1) != 0) {
            // Saved Page is not supported
            {
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST << 4);
                st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST);
            }
            st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_INVALID_FIELD_IN_CDB);
            senderror(drv);
            return;
        }
        cmddone(drv);
    }

    /**
     * 0x5a: MODE SENSE
     */
    public static void atapi_cmd_mode_sense(int drv) {
        int ptr = 0;
        int leng = 0;
        int cnt = 0;
        int pctrl = 0;
        int pcode = 0;
        L1: {
            leng = (ldu8(drv + _IDEDRV.buf + 7) << 8) + ldu8(drv + _IDEDRV.buf + 8);
            pctrl = ldu8(drv + _IDEDRV.buf + 2) >> 6 & 3 & ~0x2;
            // 0: current, 1: changeable, 2: default
            pcode = ldu8(drv + _IDEDRV.buf + 2) & 0x3f;
            if (pctrl == 3) {
                // Saved Page is not supported
                // TRACEOUT(("Saved Page is not supported"));
                {
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST << 4);
                    st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST);
                }
                st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_SAVING_PARAMETERS_NOT_SUPPORTED);
                senderror(drv);
                return;
            }
            // Mode Parameter Header
            Libc.memset(drv + _IDEDRV.buf, 0, 8);
            if ((ldu8(drv + _IDEDRV.media) & 1 << 0) == 0) {
                st8(drv + _IDEDRV.buf + 2, 0x70);
            } else if ((ldu8(drv + _IDEDRV.media) & (1 << 2 | 1 << 3)) == 1 << 3) {
                st8(drv + _IDEDRV.buf + 2, 0x02);
            } else if ((ldu8(drv + _IDEDRV.media) & (1 << 2 | 1 << 3)) == (1 << 2 | 1 << 3)) {
                st8(drv + _IDEDRV.buf + 2, 0x03);
            } else {
                st8(drv + _IDEDRV.buf + 2, 0x01);
            }
            cnt = 8;
            if (Integer.compareUnsigned(cnt, leng) > 0) {
                break L1;
            }
            // Mode Page
            // TRACEOUT(("pcode = %.2x", pcode));
            switch (pcode) {
            case 0x0f:
                {
                    // some NEC CD-ROM specific support (required for neccdd.sys)
                    int p2a = 0;
                    int p = drv + _IDEDRV.buf + cnt;
                    if (pctrl == 1) {
                        p2a = chgval_pagecode_2a;
                        ptr = chgval_pagecode_0f;
                    } else {
                        p2a = defval_pagecode_2a;
                        ptr = defval_pagecode_0f;
                    }
                    Libc.memcpy(p, ptr, Integer.compareUnsigned(leng - cnt, 16) < 0 ? leng - cnt : 16);
                    st8(p + 4, ldu8(p2a + 4) & 1);
                    // byte04 bit0 = Audioplay supported?
                    st8(p + 4, ldu8(p + 4) | (ldu8(p2a + 6) & 2) << 6);
                    // byte04 bit7 = lock state?
                    st8(p + 4, ldu8(p + 4) | (ldu8(p2a + 5) & 4) << 2);
                    // byte04 bit4 = R-W supported?
                    st8(p + 5, (ldu8(p2a + 7) & 3) << 3);
                }
                cnt += 16;
                if (Integer.compareUnsigned(cnt, leng) > 0) {
                    break L1;
                }
                st8(drv + _IDEDRV.damsfbcd, 1);
                // XXX: NEC CD-ROMコマンドを飛ばしてきたらBCDモードにする･･･（暫定neccdd.sys判定）
                break;
            case 0x3f:
            case 0x01:
                if (pctrl == 1) {
                    ptr = chgval_pagecode_01;
                } else {
                    ptr = defval_pagecode_01;
                }
                Libc.memcpy(drv + _IDEDRV.buf + cnt, ptr, Integer.compareUnsigned(leng - cnt, 8) < 0 ? leng - cnt : 8);
                cnt += 8;
                if (Integer.compareUnsigned(cnt, leng) > 0) {
                    break L1;
                }
                if (pcode == 0x01) {
                    break;
                }
                // FALLTHROUGH
            case 0x0d:
                if (pctrl == 1) {
                    ptr = chgval_pagecode_0d;
                } else {
                    ptr = defval_pagecode_0d;
                }
                Libc.memcpy(drv + _IDEDRV.buf + cnt, ptr, Integer.compareUnsigned(leng - cnt, 8) < 0 ? leng - cnt : 8);
                cnt += 8;
                if (Integer.compareUnsigned(cnt, leng) > 0) {
                    break L1;
                }
                if (pcode == 0x0d) {
                    break;
                }
                // FALLTHROUGH
            case 0x0e:
                if (pctrl == 1) {
                    ptr = chgval_pagecode_0e;
                } else {
                    ptr = defval_pagecode_0e;
                }
                Libc.memcpy(drv + _IDEDRV.buf + cnt, ptr, Integer.compareUnsigned(leng - cnt, 16) < 0 ? leng - cnt : 16);
                cnt += 16;
                if (Integer.compareUnsigned(cnt, leng) > 0) {
                    break L1;
                }
                if (pcode == 0x0e) {
                    break;
                }
                // np2cfg.davolume = drv->buf[11];
                // FALLTHROUGH
            case 0x2a:
                if (pctrl == 1) {
                    ptr = chgval_pagecode_2a;
                } else {
                    ptr = defval_pagecode_2a;
                }
                Libc.memcpy(drv + _IDEDRV.buf + cnt, ptr, Integer.compareUnsigned(leng - cnt, 20) < 0 ? leng - cnt : 20);
                cnt += 20;
                if (Integer.compareUnsigned(cnt, leng) > 0) {
                    break L1;
                }
                // FALLTHROUGH
                break;
            default:
                {
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                    st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST << 4);
                    st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST);
                }
                st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_INVALID_FIELD_IN_CDB);
                senderror(drv);
                return;
            }
            st8(drv + _IDEDRV.buf, cnt - 2 >>> 8 & 0xff);
            st8(drv + _IDEDRV.buf + 1, cnt - 2 & 0xff);
            senddata(drv, cnt, leng);
            return;
        }
        if (Integer.compareUnsigned(cnt, 65536) >= 0) {
            {
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) & ~0xf0);
                st8(drv + _IDEDRV.error, ldu8(drv + _IDEDRV.error) | Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST << 4);
                st8(drv + _IDEDRV.sk, Atapicmd_h.ATAPI_SK_ILLEGAL_REQUEST);
            }
            st16(drv + _IDEDRV.asc, Atapicmd_h.ATAPI_ASC_INVALID_FIELD_IN_CDB);
            senderror(drv);
            return;
        }
        st8(drv + _IDEDRV.buf, leng - 2 >>> 8 & 0xff);
        st8(drv + _IDEDRV.buf + 1, leng - 2 & 0xff);
        senddata(drv, cnt, leng);
    }

    /**
     * ---- Audio
     */
    public static void storemsf(int ptr, int pos, int isBCD) {
        int f = 0;
        int m = 0;
        f = Integer.remainderUnsigned(pos, 75);
        pos = Integer.divideUnsigned(pos, 75);
        m = Integer.remainderUnsigned(pos, 60);
        pos = Integer.divideUnsigned(pos, 60);
        st8(ptr, 0);
        if (isBCD != 0) {
            if (Integer.compareUnsigned(pos, 99) > 0) {
                st8(ptr + 1, 0xff);
                st8(ptr + 2, 0x59);
                st8(ptr + 3, 0x74);
                return;
            }
            st8(ptr + 1, Integer.divideUnsigned(pos, 10) % 10 << 4 | Integer.remainderUnsigned(pos, 10));
            st8(ptr + 2, Integer.divideUnsigned(m, 10) % 10 << 4 | Integer.remainderUnsigned(m, 10));
            st8(ptr + 3, Integer.divideUnsigned(f, 10) % 10 << 4 | Integer.remainderUnsigned(f, 10));
        } else {
            if (Integer.compareUnsigned(pos, 0xff) > 0) {
                pos = 0xff;
                m = 59;
                f = 74;
            }
            st8(ptr + 1, pos & 0xff);
            st8(ptr + 2, m & 0xff);
            st8(ptr + 3, f & 0xff);
        }
    }

    public static void storelba(int ptr, int pos) {
        st8(ptr, pos >>> 24);
        st8(ptr + 1, pos >>> 16 & 0xff);
        st8(ptr + 2, pos >>> 8 & 0xff);
        st8(ptr + 3, pos & 0xff);
    }

    /**
     * 0x42: READ SUB CHANNEL
     */
    public static void atapi_cmd_readsubch(int drv) {
        final int fp = enter(16);
        int sxsi = 0;
        int subq = 0;
        int cmd = 0;
        int leng = 0;
        int trk = 0;
        final int tracks_p = fp + 0;
        int r = 0;
        int pos = 0;
        sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
        if (sxsi == 0 || ldu8(sxsi + _SXSIDEV.devtype) != Sxsi_h.SXSIDEV_CDROM || (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) == 0) {
            senderror(drv);
            leave(fp + 16);
            return;
        }
        trk = Sxsicd.sxsicd_gettrk(sxsi, tracks_p);
        leng = (ldu8(drv + _IDEDRV.buf + 7) << 8) + ldu8(drv + _IDEDRV.buf + 8);
        subq = ldu8(drv + _IDEDRV.buf + 2) & 0x40;
        cmd = ldu8(drv + _IDEDRV.buf + 3);
        st8(drv + _IDEDRV.buf, 0);
        st8(drv + _IDEDRV.buf + 1, ld32(drv + _IDEDRV.daflag) & 0xff);
        st8(drv + _IDEDRV.buf + 2, 0);
        st8(drv + _IDEDRV.buf + 3, 0);
        if (subq == 0) {
            senddata(drv, 4, leng);
            leave(fp + 16);
            return;
        }
        switch (cmd) {
        case 0x01:
            Libc.memset(drv + _IDEDRV.buf + 4, 0, 12);
            st8(drv + _IDEDRV.buf + 3, 0x12);
            st8(drv + _IDEDRV.buf + 4, 0x01);
            if (ld32(drv + _IDEDRV.daflag) != 0x15) {
                pos = ld32(drv + _IDEDRV.dacurpos);
                if (ld32(drv + _IDEDRV.daflag) == 0x12 || ld32(drv + _IDEDRV.daflag) == 0x13) {
                    pos += Libc.rand() & 7;
                }
                r = ld32(tracks_p);
                while (r != 0) {
                    r--;
                    if (Integer.compareUnsigned(ld32(trk + r * _CDTRK.SIZEOF + _CDTRK.pos), pos) <= 0) {
                        break;
                    }
                }
                st8(drv + _IDEDRV.buf + 5, ldu8(trk + r * _CDTRK.SIZEOF + _CDTRK.adr_ctl));
                st8(drv + _IDEDRV.buf + 6, ldu8(trk + r * _CDTRK.SIZEOF + _CDTRK.point));
                st8(drv + _IDEDRV.buf + 7, 1);
                storemsf(drv + _IDEDRV.buf + 8, pos + 150, ldu8(drv + _IDEDRV.damsfbcd));
                storemsf(drv + _IDEDRV.buf + 12, pos - ld32(trk + r * _CDTRK.SIZEOF + _CDTRK.pos), ldu8(drv + _IDEDRV.damsfbcd));
            }
            senddata(drv, 16, leng);
            break;
        default:
            senderror(drv);
            break;
        }
        leave(fp + 16);
    }

    /**
     * 0x43: READ TOC
     */
    public static void atapi_cmd_readtoc(int drv) {
        final int fp = enter(16);
        int sxsi = 0;
        int leng = 0;
        int format = 0;
        int trk = 0;
        final int tracks_p = fp + 0;
        int datasize = 0;
        int ptr = 0;
        int i = 0;
        int time = 0;
        // 追加(kaiD)
        int strack = 0;
        sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
        if (sxsi == 0 || ldu8(sxsi + _SXSIDEV.devtype) != Sxsi_h.SXSIDEV_CDROM || (ldu8(sxsi + _SXSIDEV.flag) & Sxsi_h.SXSIFLAG_READY) == 0) {
            senderror(drv);
            leave(fp + 16);
            return;
        }
        trk = Sxsicd.sxsicd_gettrk(sxsi, tracks_p);
        // 修正(kaiD)
        // こっちが正しいと思うんだけど…ドライバの違い？
        // "When Format in Byte 2 is zero, then Byte 9 is used" (SFF8020)
        time = (ldu8(drv + _IDEDRV.buf + 1) & 0x02) >> 0x01;
        // format = (drv->buf[2] & 0x0f);
        // if (format == 0)		// "When Format in Byte 2 is zero, then Byte 9 is used" (SFF8020)
        format = ldu8(drv + _IDEDRV.buf + 9) >> 6;
        leng = (ldu8(drv + _IDEDRV.buf + 7) << 8) + ldu8(drv + _IDEDRV.buf + 8);
        // SUPPORT_KAI_IMAGES
        // TRACEOUT(("atapi_cmd_readtoc fmt=%d leng=%d", format, leng));
        // SUPPORT_KAI_IMAGES
        strack = ldu8(drv + _IDEDRV.buf + 6);
        switch (format) {
        case 0:
            if (strack == 0) {
                strack = 1;
            } else if (strack == 0xaa) {
                strack = ld32(tracks_p) + 1 & 0xff;
            } else if (strack < 1 || Integer.compareUnsigned(strack, ld32(tracks_p) + 1) > 0) {
                senderror(drv);
                leave(fp + 16);
                return;
            }
            datasize = (ld32(tracks_p) - strack + 1) * 8 + 10;
            st8(drv + _IDEDRV.buf, datasize >>> 8 & 0xff);
            st8(drv + _IDEDRV.buf + 1, datasize >>> 0 & 0xff);
            st8(drv + _IDEDRV.buf + 2, 1);
            st8(drv + _IDEDRV.buf + 3, ld32(tracks_p) & 0xff);
            ptr = drv + _IDEDRV.buf + 4;
            // for (i=0; i<=tracks; i++) {
            // i = drv->buf[6];
            // if (i > 0) --i;
            // for (/* i=0 * /; i<=tracks; i++) {
            for (i = strack - 1; Integer.compareUnsigned(i, ld32(tracks_p)) <= 0; i++) {
                st8(ptr, 0);
                st8(ptr + 1, ldu8(trk + i * _CDTRK.SIZEOF + _CDTRK.adr_ctl));
                st8(ptr + 2, ldu8(trk + i * _CDTRK.SIZEOF + _CDTRK.point));
                st8(ptr + 3, 0);
                // storemsf(ptr + 4, (UINT32)(trk[i].pos + 150), drv->damsfbcd);
                if (time != 0) {
                    storemsf(ptr + 4, ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.pos) + 150, ldu8(drv + _IDEDRV.damsfbcd));
                } else {
                    storelba(ptr + 4, ld32(trk + i * _CDTRK.SIZEOF + _CDTRK.pos));
                }
                ptr += 8;
            }
            // senddata(drv, (tracks * 8) + 12, leng);
            senddata(drv, 2 + datasize, leng);
            st8(drv + _IDEDRV.media, ldu8(drv + _IDEDRV.media) & ~(1 << 1));
            break;
        case 1:
            Libc.memset(drv + _IDEDRV.buf, 0, 12);
            st8(drv + _IDEDRV.buf + 1, 0x0a);
            st8(drv + _IDEDRV.buf + 2, 0x01);
            st8(drv + _IDEDRV.buf + 3, 0x01);
            st8(drv + _IDEDRV.buf + 5, 0x14);
            st8(drv + _IDEDRV.buf + 6, 0x01);
            // drv->buf[10] = 0x02;
            if (time != 0) {
                storemsf(drv + _IDEDRV.buf + 8, 150, ldu8(drv + _IDEDRV.damsfbcd));
            } else {
                storelba(drv + _IDEDRV.buf + 8, 0);
            }
            senddata(drv, 12, leng);
            st8(drv + _IDEDRV.media, ldu8(drv + _IDEDRV.media) & ~(1 << 1));
            break;
        default:
            senderror(drv);
            break;
        }
        leave(fp + 16);
    }

    public static void atapi_cmd_playaudio_sub(int drv, int pos, int leng) {
        st8(Ideio.ideio + IDEIO.daplaying, ldu8(Ideio.ideio + IDEIO.daplaying) | 1 << (ldu8(drv + _IDEDRV.sxsidrv) & 3));
        st32(drv + _IDEDRV.daflag, 0x11);
        st32(drv + _IDEDRV.dacurpos, pos);
        st32(drv + _IDEDRV.dalength, leng);
        st32(drv + _IDEDRV.dabufrem, 0);
        cmddone(drv);
    }

    /**
     * 0x45: Play Audio
     */
    public static void atapi_cmd_playaudio(int drv) {
        int pos = 0;
        int leng = 0;
        pos = ldu8(drv + _IDEDRV.buf + 2) << 24 | ldu8(drv + _IDEDRV.buf + 3) << 16 | ldu8(drv + _IDEDRV.buf + 4) << 8 | ldu8(drv + _IDEDRV.buf + 5);
        leng = ldu8(drv + _IDEDRV.buf + 7) << 16 | ldu8(drv + _IDEDRV.buf + 8);
        atapi_cmd_playaudio_sub(drv, pos, leng);
    }

    /**
     * 0x47: Play Audio MSF
     */
    public static void atapi_cmd_playaudiomsf(int drv) {
        int pos = 0;
        int leng = 0;
        int M = 0;
        int S = 0;
        int F = 0;
        if (ldu8(drv + _IDEDRV.damsfbcd) != 0) {
            M = (ldu8(drv + _IDEDRV.buf + 3) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 3) & 0xf);
            S = (ldu8(drv + _IDEDRV.buf + 4) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 4) & 0xf);
            F = (ldu8(drv + _IDEDRV.buf + 5) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 5) & 0xf);
            pos = (M * 60 + S) * 75 + F;
            M = (ldu8(drv + _IDEDRV.buf + 6) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 6) & 0xf);
            S = (ldu8(drv + _IDEDRV.buf + 7) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 7) & 0xf);
            F = (ldu8(drv + _IDEDRV.buf + 8) >> 4 & 0xf) * 10 + (ldu8(drv + _IDEDRV.buf + 8) & 0xf);
            leng = (M * 60 + S) * 75 + F;
        } else {
            M = ldu8(drv + _IDEDRV.buf + 3);
            S = ldu8(drv + _IDEDRV.buf + 4);
            F = ldu8(drv + _IDEDRV.buf + 5);
            pos = (M * 60 + S) * 75 + F;
            M = ldu8(drv + _IDEDRV.buf + 6);
            S = ldu8(drv + _IDEDRV.buf + 7);
            F = ldu8(drv + _IDEDRV.buf + 8);
            leng = (M * 60 + S) * 75 + F;
        }
        if (Integer.compareUnsigned(leng, pos) > 0) {
            leng -= pos;
        } else {
            leng = 0;
        }
        if (Integer.compareUnsigned(pos, 150) >= 0) {
            pos -= 150;
        } else {
            pos = 0;
        }
        atapi_cmd_playaudio_sub(drv, pos, leng);
    }

    /**
     * 0x4B: PAUSE RESUME
     */
    public static void atapi_cmd_pauseresume(int drv) {
        if ((ldu8(drv + _IDEDRV.buf + 8) & 1) != 0) {
            // resume
            if (ld32(drv + _IDEDRV.daflag) == 0x12) {
                st8(Ideio.ideio + IDEIO.daplaying, ldu8(Ideio.ideio + IDEIO.daplaying) | 1 << (ldu8(drv + _IDEDRV.sxsidrv) & 3));
                st32(drv + _IDEDRV.daflag, 0x11);
            }
        } else {
            // pause
            if (ld32(drv + _IDEDRV.daflag) == 0x11) {
                st8(Ideio.ideio + IDEIO.daplaying, ldu8(Ideio.ideio + IDEIO.daplaying) & ~(1 << (ldu8(drv + _IDEDRV.sxsidrv) & 3)));
                st32(drv + _IDEDRV.daflag, 0x12);
            }
        }
        cmddone(drv);
    }

    /**
     * 0x2B: SEEK
     */
    public static void atapi_cmd_seek(int drv, int lba) {
        final int fp = enter(16);
        int trk = 0;
        final int tracks_p = fp + 0;
        int sxsi = 0;
        stop_daplay(drv);
        sxsi = Sxsi.sxsi_getptr(ldu8(drv + _IDEDRV.sxsidrv));
        trk = Sxsicd.sxsicd_gettrk(sxsi, tracks_p);
        if (Integer.compareUnsigned(lba, ld32(trk + (ld32(tracks_p) - 1) * _CDTRK.SIZEOF + _CDTRK.pos) + ld32(trk + (ld32(tracks_p) - 1) * _CDTRK.SIZEOF + _CDTRK.sectors)) < 0) {
            st32(drv + _IDEDRV.dacurpos, lba);
        }
        cmddone(drv);
        leave(fp + 16);
    }

    /**
     * 0xBD: MECHANISM STATUS
     */
    public static void atapi_cmd_mechanismstatus(int drv) {
        // SXSIDEV	sxsi;
        // sxsi = sxsi_getptr(drv->sxsidrv);
        // ZeroMemory(drv->buf, 12);
        // drv->buf[0] = 0x00;
        // drv->buf[1] = 0x00;
        // drv->buf[2] = drv->cy & 0xff; // LBA(MSB)
        // drv->buf[3] = (drv->cy >> 8) & 0xff; // LBA
        // drv->buf[4] = drv->sn; // LBA(LSB)
        // drv->buf[5] = 0x01;
        // drv->buf[6] = 0x00;
        // drv->buf[7] = 0x04;
        // drv->buf[8] = (sxsi->flag & SXSIFLAG_READY) ? 0x80 : 0x00; // XXX: CD挿入状態とか入れてやるべき？
        // drv->buf[9] = 0x00;
        // drv->buf[10] = 0x00;
        // drv->buf[11] = 0x00;
        // senddata(drv, 12, 12);
        sendabort(drv);
    }

    public static void atapi_initialize() {
    }

    public static void atapi_deinitialize() {
    }
}

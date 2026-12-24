// ported from np2kai: statsave.c

package vavi.apps.np2kai2;

import vavi.apps.np2kai2.bios.Bios;
import vavi.apps.np2kai2.cbus.Amd98;
import vavi.apps.np2kai2.cbus.Board14;
import vavi.apps.np2kai2.cbus.Boardws;
import vavi.apps.np2kai2.cbus.Cbuscore;
import vavi.apps.np2kai2.cbus.Mpu98ii;
import vavi.apps.np2kai2.cbus.Pc9861k;
import vavi.apps.np2kai2.cbus.Smpu98;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Strres;
import vavi.apps.np2kai2.diskimage.Fddfile;
import vavi.apps.np2kai2.fdd.Fdd_mtr;
import vavi.apps.np2kai2.fdd.Sxsi;
import vavi.apps.np2kai2.fdd.Sxsi_h;
import vavi.apps.np2kai2.generic.Hostdrv;
import vavi.apps.np2kai2.generic.Hostdrv9x;
import vavi.apps.np2kai2.generic.Hostdrvnt;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.i386c.ia32.Interface;
import vavi.apps.np2kai2.i386c.ia32.Paging;
import vavi.apps.np2kai2.i386c.ia32.instructions.Fpu;
import vavi.apps.np2kai2.io.Bmsio;
import vavi.apps.np2kai2.io.Dmac;
import vavi.apps.np2kai2.io.Dmac_h;
import vavi.apps.np2kai2.io.Gdc_h;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.io.Pcidev;
import vavi.apps.np2kai2.io.Pit;
import vavi.apps.np2kai2.io.Serial;
import vavi.apps.np2kai2.network.Lgy98;
import vavi.apps.np2kai2.network.Net;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Commng;
import vavi.apps.np2kai2.sdl.Commng_h;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Soundmng;
import vavi.apps.np2kai2.sound.Beepc;
import vavi.apps.np2kai2.sound.Fmboard;
import vavi.apps.np2kai2.sound.Opl3;
import vavi.apps.np2kai2.sound.Oplgenc;
import vavi.apps.np2kai2.sound.Opna;
import vavi.apps.np2kai2.sound.Opngenc;
import vavi.apps.np2kai2.sound.Pcm86c;
import vavi.apps.np2kai2.sound.Psggenc;
import vavi.apps.np2kai2.sound.Rhythmc;
import vavi.apps.np2kai2.sound.Sound;
import vavi.apps.np2kai2.sound.mamebsd.Np2interop;
import vavi.apps.np2kai2.struct.DMAPROC;
import vavi.apps.np2kai2.struct.DMA_INFO;
import vavi.apps.np2kai2.struct.DOSDATE;
import vavi.apps.np2kai2.struct.DOSTIME;
import vavi.apps.np2kai2.struct.DSP_INFO;
import vavi.apps.np2kai2.struct.ENUMTBL;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386EXT;
import vavi.apps.np2kai2.struct.MUSICGEN;
import vavi.apps.np2kai2.struct.MUSICGEN_OLD;
import vavi.apps.np2kai2.struct.NEVTITEM;
import vavi.apps.np2kai2.struct.NEVTSAVE;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2FENT;
import vavi.apps.np2kai2.struct.NP2FHDR;
import vavi.apps.np2kai2.struct.NP2WAB;
import vavi.apps.np2kai2.struct.OPL3;
import vavi.apps.np2kai2.struct.OPNA;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.PROCTBL;
import vavi.apps.np2kai2.struct.SB16;
import vavi.apps.np2kai2.struct.SFENTRY;
import vavi.apps.np2kai2.struct.STATPATH;
import vavi.apps.np2kai2.struct.SXSIDEVS;
import vavi.apps.np2kai2.struct.TRAM_T;
import vavi.apps.np2kai2.struct._BMSIOWORK;
import vavi.apps.np2kai2.struct._CGWINDOW;
import vavi.apps.np2kai2.struct._COMFLAG;
import vavi.apps.np2kai2.struct._COMMNG;
import vavi.apps.np2kai2.struct._CS4231;
import vavi.apps.np2kai2.struct._CS4231_OLD;
import vavi.apps.np2kai2.struct._DMAC;
import vavi.apps.np2kai2.struct._DMACH;
import vavi.apps.np2kai2.struct._EGC;
import vavi.apps.np2kai2.struct._EPSONIO;
import vavi.apps.np2kai2.struct._GDCS;
import vavi.apps.np2kai2.struct._NEVENT;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._PCM86;
import vavi.apps.np2kai2.struct._PCM86_OLD;
import vavi.apps.np2kai2.struct._PCM86_anon;
import vavi.apps.np2kai2.struct._PCM86_anon_anon;
import vavi.apps.np2kai2.struct._PIT;
import vavi.apps.np2kai2.struct._PITCH;
import vavi.apps.np2kai2.struct._RS232CFIFO;
import vavi.apps.np2kai2.struct._SFFILEH;
import vavi.apps.np2kai2.struct._STFLAGH;
import vavi.apps.np2kai2.struct._VRAMOP;
import vavi.apps.np2kai2.vram.Maketext;
import vavi.apps.np2kai2.vram.Vram;
import vavi.apps.np2kai2.wab.Cirrus_vga;
import vavi.apps.np2kai2.wab.Ga1280a;
import vavi.apps.np2kai2.wab.Wab;
import vavi.apps.np2kai2.wab.Wab_rly;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * statsave.c
 */
@SuppressWarnings("unused")
public final class Statsave {

    private Statsave() {}

    public static final int STATFLAG_BIN = 0;
    public static final int STATFLAG_TERM = 1;
    public static final int STATFLAG_COM = 2;
    public static final int STATFLAG_DMA = 3;
    public static final int STATFLAG_EGC = 4;
    public static final int STATFLAG_EPSON = 5;
    public static final int STATFLAG_EVT = 6;
    public static final int STATFLAG_EXT = 7;
    public static final int STATFLAG_FDD = 8;
    public static final int STATFLAG_FM = 9;
    public static final int STATFLAG_GIJ = 10;
    public static final int STATFLAG_HDRV = 11;
    public static final int STATFLAG_MEM = 12;
    public static final int STATFLAG_BMS = 13;
    public static final int STATFLAG_SXSI = 14;
    public static final int STATFLAG_HDRVNT = 15;
    public static final int STATFLAG_NPDISP = 16;
    public static final int STATFLAG_GA1280A = 17;
    public static final int STATFLAG_HDRV9X = 18;
    public static final int STATFLAG_MASK = 16383;
    public static final int STATFLAG_BWD_COMPATIBLE = 16384;
    public static final int STATFLAG_FWD_COMPATIBLE = 32768;
    public static final int SFFILEH_WRITE = 1;
    public static final int SFFILEH_BLOCK = 2;
    public static final int SFFILEH_ERROR = 4;
    public static final int FLAG_MG = 1;
    public static final int FLAG_OPNA1 = 2;
    public static final int FLAG_OPNA2 = 4;
    public static final int FLAG_OPNA3 = 8;
    public static final int FLAG_OPNA4 = 16;
    public static final int FLAG_OPNA5 = 32;
    public static final int FLAG_AMD98 = 64;
    public static final int FLAG_PCM86 = 128;
    public static final int FLAG_CS4231 = 256;
    public static final int FLAG_OPL3 = 512;
    public static final int FLAG_SB16 = 1024;

    public static int g_u8ControlState;
    public static final int m_strStateFilename = alloc(4096, 4);
    public static final int str_updated = alloc(12, 4);
    public static final int str_notfound = alloc(14, 4);
    /**
     * ---- fdd
     */
    public static final int str_fddx = alloc(6, 4);
    public static final int str_sasix = alloc(7, 4);
    public static final int str_scsix = alloc(7, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(str_updated, "%s: updated");
        stz(str_notfound, "%s: not found");
        stz(str_fddx, "FDD%u");
        stz(str_sasix, "IDE#%u");
        stz(str_scsix, "SCSI%u");
    }

    public static int statflag_open(int filename, int err, int errlen) {
        int fh = 0;
        int ret = 0;
        L2: {
            L1: {
                fh = Dosio.file_open_rb(filename);
                if (fh == 0) {
                    break L2;
                }
                ret = Libc.malloc(_SFFILEH.SIZEOF);
                if (ret == 0) {
                    break L1;
                }
                if (Dosio.file_read(fh, ret + _SFFILEH.f, NP2FHDR.SIZEOF) == NP2FHDR.SIZEOF && Libc.memcmp(ret + _SFFILEH.f, Statsave_tbl.np2flagdef, NP2FHDR.SIZEOF) == 0) {
                    Libc.memset(ret, 0, _SFFILEH.SIZEOF);
                    st32(ret + _SFFILEH.fh, fh);
                    st32(ret + _SFFILEH.secpos, NP2FHDR.SIZEOF);
                    if (err != 0 && errlen > 0) {
                        st8(err, 0);
                        st32(ret + _SFFILEH.sfh + _STFLAGH.err, err);
                        st32(ret + _SFFILEH.sfh + _STFLAGH.errlen, errlen);
                    }
                    return ret;
                }
                Libc.free(ret);
            }
            Dosio.file_close(fh);
        }
        return 0;
    }

    public static int statflag_closesection(int sffh) {
        final int fp = enter(16);
        int leng = 0;
        final int zero = fp + 0;
        L2: {
            L1: {
                if (sffh == 0) {
                    break L2;
                }
                if (ld32(sffh + _SFFILEH.stat) == (SFFILEH_BLOCK | SFFILEH_WRITE)) {
                    leng = 0 - ld32(sffh + _SFFILEH.sfh + _STFLAGH.hdr + NP2FENT.size) & 15;
                    if (leng != 0) {
                        Libc.memset(zero, 0, 16);
                        if (Dosio.file_write(ld32(sffh + _SFFILEH.fh), zero, leng) != leng) {
                            break L1;
                        }
                    }
                    if (Dosio.file_seek(ld32(sffh + _SFFILEH.fh), (long) ld32(sffh + _SFFILEH.secpos), 0) != (long) ld32(sffh + _SFFILEH.secpos) || Dosio.file_write(ld32(sffh + _SFFILEH.fh), sffh + _SFFILEH.sfh + _STFLAGH.hdr, NP2FENT.SIZEOF) != NP2FENT.SIZEOF) {
                        break L1;
                    }
                }
                if ((ld32(sffh + _SFFILEH.stat) & SFFILEH_BLOCK) != 0) {
                    st32(sffh + _SFFILEH.stat, ld32(sffh + _SFFILEH.stat) & ~SFFILEH_BLOCK);
                    st32(sffh + _SFFILEH.secpos, ld32(sffh + _SFFILEH.secpos) + (NP2FENT.SIZEOF + (ld32(sffh + _SFFILEH.sfh + _STFLAGH.hdr + NP2FENT.size) + 15 & ~15)));
                    if (Dosio.file_seek(ld32(sffh + _SFFILEH.fh), (long) ld32(sffh + _SFFILEH.secpos), 0) != (long) ld32(sffh + _SFFILEH.secpos)) {
                        break L1;
                    }
                }
                leave(fp + 16);
                return Statsave_h.STATFLAG_SUCCESS;
            }
            st32(sffh + _SFFILEH.stat, SFFILEH_ERROR);
        }
        leave(fp + 16);
        return Statsave_h.STATFLAG_FAILURE;
    }

    public static int statflag_readsection(int sffh) {
        int ret = 0;
        ret = statflag_closesection(sffh);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            return ret;
        }
        if (ld32(sffh + _SFFILEH.stat) == 0 && Dosio.file_read(ld32(sffh + _SFFILEH.fh), sffh + _SFFILEH.sfh + _STFLAGH.hdr, NP2FENT.SIZEOF) == NP2FENT.SIZEOF) {
            st32(sffh + _SFFILEH.stat, SFFILEH_BLOCK);
            st32(sffh + _SFFILEH.sfh + _STFLAGH.pos, 0);
            return Statsave_h.STATFLAG_SUCCESS;
        }
        st32(sffh + _SFFILEH.stat, SFFILEH_ERROR);
        return Statsave_h.STATFLAG_FAILURE;
    }

    public static int statflag_read(int sfh, int buf, int size) {
        L1: {
            if (sfh == 0 || buf == 0 || Integer.compareUnsigned(ld32(sfh + _STFLAGH.pos) + size, ld32(sfh + _STFLAGH.hdr + NP2FENT.size)) > 0) {
                break L1;
            }
            if (size != 0) {
                if (Dosio.file_read(ld32(sfh + _SFFILEH.fh), buf, size) != size) {
                    break L1;
                }
                st32(sfh + _STFLAGH.pos, ld32(sfh + _STFLAGH.pos) + size);
            }
            return Statsave_h.STATFLAG_SUCCESS;
        }
        return Statsave_h.STATFLAG_FAILURE;
    }

    public static int statflag_create(int filename) {
        int ret = 0;
        int fh = 0;
        L2: {
            L1: {
                ret = Libc.malloc(_SFFILEH.SIZEOF);
                if (ret == 0) {
                    break L2;
                }
                fh = Dosio.file_create(filename);
                if (fh == 0) {
                    break L1;
                }
                if (Dosio.file_write(fh, Statsave_tbl.np2flagdef, NP2FHDR.SIZEOF) == NP2FHDR.SIZEOF) {
                    Libc.memset(ret, 0, _SFFILEH.SIZEOF);
                    st32(ret + _SFFILEH.stat, SFFILEH_WRITE);
                    st32(ret + _SFFILEH.fh, fh);
                    st32(ret + _SFFILEH.secpos, NP2FHDR.SIZEOF);
                    return ret;
                }
                Dosio.file_close(fh);
                Dosio.file_delete(filename);
            }
            Libc.free(ret);
        }
        return 0;
    }

    public static int statflag_createsection(int sffh, int tbl) {
        int ret = 0;
        ret = statflag_closesection(sffh);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            return ret;
        }
        if (ld32(sffh + _SFFILEH.stat) != SFFILEH_WRITE) {
            st32(sffh + _SFFILEH.stat, SFFILEH_ERROR);
            return Statsave_h.STATFLAG_FAILURE;
        }
        Libc.memcpy(sffh + _SFFILEH.sfh + _STFLAGH.hdr + NP2FENT.index, tbl + SFENTRY.index, 10);
        st16(sffh + _SFFILEH.sfh + _STFLAGH.hdr + NP2FENT.ver, ldu16(tbl + SFENTRY.ver));
        st32(sffh + _SFFILEH.sfh + _STFLAGH.hdr + NP2FENT.size, 0);
        return Statsave_h.STATFLAG_SUCCESS;
    }

    public static int statflag_write(int sfh, int buf, int size) {
        int sffh = 0;
        L2: {
            L1: {
                if (sfh == 0) {
                    break L2;
                }
                sffh = sfh;
                if ((ld32(sffh + _SFFILEH.stat) & SFFILEH_WRITE) == 0) {
                    break L1;
                }
                if ((ld32(sffh + _SFFILEH.stat) & SFFILEH_BLOCK) == 0) {
                    st32(sffh + _SFFILEH.stat, ld32(sffh + _SFFILEH.stat) | SFFILEH_BLOCK);
                    st32(sfh + _STFLAGH.pos, 0);
                    if (Dosio.file_write(ld32(sffh + _SFFILEH.fh), sfh + _STFLAGH.hdr, NP2FENT.SIZEOF) != NP2FENT.SIZEOF) {
                        break L1;
                    }
                }
                if (size != 0) {
                    if (buf == 0 || Dosio.file_write(ld32(sffh + _SFFILEH.fh), buf, size) != size) {
                        break L1;
                    }
                    st32(sfh + _STFLAGH.pos, ld32(sfh + _STFLAGH.pos) + size);
                    if (Integer.compareUnsigned(ld32(sfh + _STFLAGH.hdr + NP2FENT.size), ld32(sfh + _STFLAGH.pos)) < 0) {
                        st32(sfh + _STFLAGH.hdr + NP2FENT.size, ld32(sfh + _STFLAGH.pos));
                    }
                }
                return Statsave_h.STATFLAG_SUCCESS;
            }
            st32(sffh + _SFFILEH.stat, SFFILEH_ERROR);
        }
        return Statsave_h.STATFLAG_FAILURE;
    }

    public static void statflag_close(int sffh) {
        if (sffh != 0) {
            statflag_closesection(sffh);
            Dosio.file_close(ld32(sffh + _SFFILEH.fh));
            Libc.free(sffh);
        }
    }

    public static void statflag_seterr(int sfh, int str) {
        if (sfh != 0 && ld32(sfh + _STFLAGH.errlen) != 0) {
            Milstr.milutf8_ncat(ld32(sfh + _STFLAGH.err), str, ld32(sfh + _STFLAGH.errlen));
            Milstr.milutf8_ncat(ld32(sfh + _STFLAGH.err), Strres.str_crlf + 1, ld32(sfh + _STFLAGH.errlen));
        }
    }

    /**
     * ---- function
     * 関数ポインタを intに変更。
     */
    public static int proc2num(int func, int tbl, int size) {
        int i = 0;
        for (i = 0; i < size; i++) {
            if (ld32(func) == ld32(tbl + PROCTBL.proc)) {
                st32(func, ld32(tbl + PROCTBL.id));
                return Common_h.SUCCESS;
            }
            tbl += PROCTBL.SIZEOF;
        }
        return Common_h.FAILURE;
    }

    public static int num2proc(int func, int tbl, int size) {
        int i = 0;
        for (i = 0; i < size; i++) {
            if (ld32(func) == ld32(tbl + PROCTBL.id)) {
                st32(func, ld32(tbl + PROCTBL.proc));
                return Common_h.SUCCESS;
            }
            tbl += PROCTBL.SIZEOF;
        }
        return Common_h.FAILURE;
    }

    public static int statflag_writepath(int sfh, int path, int ftype, int readonly) {
        final int fp = enter(4112);
        final int sp = fp + 0;
        int fh = 0;
        Libc.memset(sp, 0, STATPATH.SIZEOF);
        if (path != 0 && lds8(path) != 0) {
            Milstr.milutf8_ncpy(sp + STATPATH.path, path, 4096 / 1);
            st32(sp + STATPATH.ftype, ftype);
            st32(sp + STATPATH.readonly, readonly);
            fh = Dosio.file_open_rb(path);
            if (fh != 0) {
                Dosio.file_getdatetime(fh, sp + STATPATH.date, sp + STATPATH.time);
                Dosio.file_close(fh);
            }
        }
        return leave(fp + 4112, statflag_write(sfh, sp, STATPATH.SIZEOF));
    }

    public static int statflag_checkpath(int sfh, int dvname) {
        final int fp = enter(4384);
        int ret = 0;
        final int sp = fp + 0;
        int fh = 0;
        final int buf = fp + 4112;
        final int dosdate = fp + 4368;
        final int dostime = fp + 4372;
        ret = statflag_read(sfh, sp, STATPATH.SIZEOF);
        if (lds8(sp + STATPATH.path) != 0) {
            fh = Dosio.file_open_rb(sp + STATPATH.path);
            if (fh != 0) {
                Dosio.file_getdatetime(fh, dosdate, dostime);
                Dosio.file_close(fh);
                if (Libc.memcmp(sp + STATPATH.date, dosdate, DOSDATE.SIZEOF) != 0 || Libc.memcmp(sp + STATPATH.time, dostime, DOSTIME.SIZEOF) != 0) {
                    ret |= Statsave_h.STATFLAG_DISKCHG;
                    Libc.snprintf(buf, 256, str_updated, va(dvname));
                    statflag_seterr(sfh, buf);
                }
            } else {
                ret |= Statsave_h.STATFLAG_DISKCHG;
                Libc.snprintf(buf, 256, str_notfound, va(dvname));
                statflag_seterr(sfh, buf);
            }
        }
        leave(fp + 4384);
        return ret;
    }

    /**
     * ---- common
     */
    public static int flagsave_common(int sfh, int tbl) {
        return statflag_write(sfh, ld32(tbl + SFENTRY.arg1), ld32(tbl + SFENTRY.arg2));
    }

    public static int flagload_common(int sfh, int tbl) {
        Libc.memset(ld32(tbl + SFENTRY.arg1), 0, ld32(tbl + SFENTRY.arg2));
        return statflag_read(sfh, ld32(tbl + SFENTRY.arg1), Integer.compareUnsigned(ld32(tbl + SFENTRY.arg2), ld32(sfh + _STFLAGH.hdr + NP2FENT.size)) < 0 ? ld32(tbl + SFENTRY.arg2) : ld32(sfh + _STFLAGH.hdr + NP2FENT.size));
    }

    /**
     * ---- memory
     */
    public static int flagsave_mem(int sfh, int tbl) {
        int ret = 0;
        ret = statflag_write(sfh, Cpumem.mem, 0x110000);
        ret |= statflag_write(sfh, Cpumem.mem + 1736704, 0x18000);
        ret |= statflag_write(sfh, Cpumem.mem + 1966080, 0x8000);
        return ret;
    }

    public static int flagload_mem(int sfh, int tbl) {
        int ret = 0;
        ret = statflag_read(sfh, Cpumem.mem, 0x110000);
        ret |= statflag_read(sfh, Cpumem.mem + 1736704, 0x18000);
        ret |= statflag_read(sfh, Cpumem.mem + 1966080, 0x8000);
        return ret;
    }

    /**
     * ---- dma
     */
    public static int flagsave_dma(int sfh, int tbl) {
        final int fp = enter(352);
        int i = 0;
        final int dmabak = fp + 0;
        copy(dmabak, Iocore.dmac, _DMAC.SIZEOF);
        for (i = 0; i < 4; i++) {
            if (proc2num(dmabak + _DMAC.dmach + i * _DMACH.SIZEOF + _DMACH.proc + DMAPROC.outproc, Statsave_tbl.dmaproc, 11 * PROCTBL.SIZEOF / PROCTBL.SIZEOF) != 0 || proc2num(dmabak + _DMAC.dmach + i * _DMACH.SIZEOF + _DMACH.proc + DMAPROC.inproc, Statsave_tbl.dmaproc, 11 * PROCTBL.SIZEOF / PROCTBL.SIZEOF) != 0 || proc2num(dmabak + _DMAC.dmach + i * _DMACH.SIZEOF + _DMACH.proc + DMAPROC.extproc, Statsave_tbl.dmaproc, 11 * PROCTBL.SIZEOF / PROCTBL.SIZEOF) != 0) {
                leave(fp + 352);
                return Statsave_h.STATFLAG_FAILURE;
            }
        }
        return leave(fp + 352, statflag_write(sfh, dmabak, _DMAC.SIZEOF));
    }

    public static int flagload_dma(int sfh, int tbl) {
        int ret = 0;
        int i = 0;
        ret = statflag_read(sfh, Iocore.dmac, _DMAC.SIZEOF);
        for (i = 0; i < 4; i++) {
            if (num2proc(Iocore.dmac + _DMAC.dmach + i * _DMACH.SIZEOF + _DMACH.proc + DMAPROC.outproc, Statsave_tbl.dmaproc, 11 * PROCTBL.SIZEOF / PROCTBL.SIZEOF) != 0) {
                st32(Iocore.dmac + _DMAC.dmach + i * _DMACH.SIZEOF + _DMACH.proc + DMAPROC.outproc, Dmac.fp_dma_dummyout);
                ret |= Statsave_h.STATFLAG_WARNING;
            }
            if (num2proc(Iocore.dmac + _DMAC.dmach + i * _DMACH.SIZEOF + _DMACH.proc + DMAPROC.inproc, Statsave_tbl.dmaproc, 11 * PROCTBL.SIZEOF / PROCTBL.SIZEOF) != 0) {
                st32(Iocore.dmac + _DMAC.dmach + i * _DMACH.SIZEOF + _DMACH.proc + DMAPROC.inproc, Dmac.fp_dma_dummyin);
                ret |= Statsave_h.STATFLAG_WARNING;
            }
            if (num2proc(Iocore.dmac + _DMAC.dmach + i * _DMACH.SIZEOF + _DMACH.proc + DMAPROC.extproc, Statsave_tbl.dmaproc, 11 * PROCTBL.SIZEOF / PROCTBL.SIZEOF) != 0) {
                st32(Iocore.dmac + _DMAC.dmach + i * _DMACH.SIZEOF + _DMACH.proc + DMAPROC.extproc, Dmac.fp_dma_dummyproc);
                ret |= Statsave_h.STATFLAG_WARNING;
            }
        }
        return ret;
    }

    /**
     * ---- egc
     */
    public static int flagsave_egc(int sfh, int tbl) {
        final int fp = enter(640);
        final int egcbak = fp + 0;
        copy(egcbak, Iocore.egc, _EGC.SIZEOF);
        st32(egcbak + _EGC.inptr, ld32(egcbak + _EGC.inptr) - (Iocore.egc + _EGC.buf));
        st32(egcbak + _EGC.outptr, ld32(egcbak + _EGC.outptr) - (Iocore.egc + _EGC.buf));
        return leave(fp + 640, statflag_write(sfh, egcbak, _EGC.SIZEOF));
    }

    public static int flagload_egc(int sfh, int tbl) {
        int ret = 0;
        ret = statflag_read(sfh, Iocore.egc, _EGC.SIZEOF);
        st32(Iocore.egc + _EGC.inptr, ld32(Iocore.egc + _EGC.inptr) + (Iocore.egc + _EGC.buf));
        st32(Iocore.egc + _EGC.outptr, ld32(Iocore.egc + _EGC.outptr) + (Iocore.egc + _EGC.buf));
        return ret;
    }

    /**
     * ---- epson
     */
    public static int flagsave_epson(int sfh, int tbl) {
        int ret = 0;
        if ((ldu8(Pccore.pccore + PCCORE.model) & Pccore_h.PCMODEL_EPSON) == 0) {
            return Statsave_h.STATFLAG_SUCCESS;
        }
        ret = statflag_write(sfh, Iocore.epsonio, _EPSONIO.SIZEOF);
        ret |= statflag_write(sfh, Cpumem.mem + 0x1c0000, 0x8000);
        ret |= statflag_write(sfh, Cpumem.mem + 0x1e8000, 0x18000);
        return ret;
    }

    public static int flagload_epson(int sfh, int tbl) {
        int ret = 0;
        ret = statflag_read(sfh, Iocore.epsonio, _EPSONIO.SIZEOF);
        ret |= statflag_read(sfh, Cpumem.mem + 0x1c0000, 0x8000);
        ret |= statflag_read(sfh, Cpumem.mem + 0x1e8000, 0x18000);
        return ret;
    }

    public static int nevent_write(int sfh, int num) {
        final int fp = enter(16);
        final int nit = fp + 0;
        int i = 0;
        Libc.memset(nit, 0, NEVTITEM.SIZEOF);
        for (i = 0; Integer.compareUnsigned(i, 24 * ENUMTBL.SIZEOF / ENUMTBL.SIZEOF) < 0; i++) {
            if (ld32(Statsave_tbl.evtnum + i * ENUMTBL.SIZEOF + ENUMTBL.num) == num) {
                st32(nit + NEVTITEM.id, ld32(Statsave_tbl.evtnum + i * ENUMTBL.SIZEOF + ENUMTBL.id));
                break;
            }
        }
        st32(nit + NEVTITEM.clock, ld32(Nevent.g_nevent + _NEVENT.item + num * _NEVENTITEM.SIZEOF + _NEVENTITEM.clock));
        st32(nit + NEVTITEM.flag, ld32(Nevent.g_nevent + _NEVENT.item + num * _NEVENTITEM.SIZEOF + _NEVENTITEM.flag));
        st32(nit + NEVTITEM.proc, ld32(Nevent.g_nevent + _NEVENT.item + num * _NEVENTITEM.SIZEOF + _NEVENTITEM.proc));
        if (proc2num(nit + NEVTITEM.proc, Statsave_tbl.evtproc, 26 * PROCTBL.SIZEOF / PROCTBL.SIZEOF) != 0) {
            st32(nit + NEVTITEM.proc, 0);
        }
        return leave(fp + 16, statflag_write(sfh, nit, NEVTITEM.SIZEOF));
    }

    public static int flagsave_evt(int sfh, int tbl) {
        final int fp = enter(16);
        final int nevt = fp + 0;
        int ret = 0;
        int i = 0;
        st32(nevt + NEVTSAVE.readyevents, ld32(Nevent.g_nevent + _NEVENT.readyevents));
        st32(nevt + NEVTSAVE.waitevents, ld32(Nevent.g_nevent + _NEVENT.waitevents));
        ret = statflag_write(sfh, nevt, NEVTSAVE.SIZEOF);
        for (i = 0; Integer.compareUnsigned(i, ld32(nevt + NEVTSAVE.readyevents)) < 0; i++) {
            ret |= nevent_write(sfh, ld32(Nevent.g_nevent + _NEVENT.level + i * 4));
        }
        for (i = 0; Integer.compareUnsigned(i, ld32(nevt + NEVTSAVE.waitevents)) < 0; i++) {
            ret |= nevent_write(sfh, ld32(Nevent.g_nevent + _NEVENT.waitevent + i * 4));
        }
        leave(fp + 16);
        return ret;
    }

    public static int nevent_read(int sfh, int tbl, int pos) {
        final int fp = enter(16);
        int ret = 0;
        final int nit = fp + 0;
        int i = 0;
        int num = 0;
        ret = statflag_read(sfh, nit, NEVTITEM.SIZEOF);
        for (i = 0; Integer.compareUnsigned(i, 24 * ENUMTBL.SIZEOF / ENUMTBL.SIZEOF) < 0; i++) {
            if (ld32(nit + NEVTITEM.id) == ld32(Statsave_tbl.evtnum + i * ENUMTBL.SIZEOF + ENUMTBL.id)) {
                break;
            }
        }
        if (Integer.compareUnsigned(i, 24 * ENUMTBL.SIZEOF / ENUMTBL.SIZEOF) < 0) {
            num = ld32(Statsave_tbl.evtnum + i * ENUMTBL.SIZEOF + ENUMTBL.num);
            st32(Nevent.g_nevent + _NEVENT.item + num * _NEVENTITEM.SIZEOF + _NEVENTITEM.clock, ld32(nit + NEVTITEM.clock));
            st32(Nevent.g_nevent + _NEVENT.item + num * _NEVENTITEM.SIZEOF + _NEVENTITEM.flag, ld32(nit + NEVTITEM.flag));
            st32(Nevent.g_nevent + _NEVENT.item + num * _NEVENTITEM.SIZEOF + _NEVENTITEM.proc, ld32(nit + NEVTITEM.proc));
            if (num2proc(Nevent.g_nevent + _NEVENT.item + num * _NEVENTITEM.SIZEOF + _NEVENTITEM.proc, Statsave_tbl.evtproc, 26 * PROCTBL.SIZEOF / PROCTBL.SIZEOF) != 0) {
                ret |= Statsave_h.STATFLAG_WARNING;
            } else {
                st32(tbl + ld32(pos) * 4, num);
                st32(pos, ld32(pos) + 1);
            }
        } else {
            ret |= Statsave_h.STATFLAG_WARNING;
        }
        leave(fp + 16);
        return ret;
    }

    public static int flagload_evt(int sfh, int tbl) {
        final int fp = enter(16);
        int ret = 0;
        final int nevt = fp + 0;
        int i = 0;
        ret = statflag_read(sfh, nevt, NEVTSAVE.SIZEOF);
        st32(Nevent.g_nevent + _NEVENT.readyevents, 0);
        st32(Nevent.g_nevent + _NEVENT.waitevents, 0);
        for (i = 0; Integer.compareUnsigned(i, ld32(nevt + NEVTSAVE.readyevents)) < 0; i++) {
            ret |= nevent_read(sfh, Nevent.g_nevent + _NEVENT.level, Nevent.g_nevent + _NEVENT.readyevents);
        }
        for (i = 0; Integer.compareUnsigned(i, ld32(nevt + NEVTSAVE.waitevents)) < 0; i++) {
            ret |= nevent_read(sfh, Nevent.g_nevent + _NEVENT.waitevent, Nevent.g_nevent + _NEVENT.waitevents);
        }
        leave(fp + 16);
        return ret;
    }

    /**
     * ---- extmem
     */
    public static int flagsave_ext(int sfh, int tbl) {
        int ret = 0;
        ret = Statsave_h.STATFLAG_SUCCESS;
        if (ld32(Ia32.i386core + I386CORE.e + I386EXT.ext) != 0) {
            ret = statflag_write(sfh, ld32(Ia32.i386core + I386CORE.e + I386EXT.ext), ld32(Ia32.i386core + I386CORE.e + I386EXT.extsize));
        }
        return ret;
    }

    public static int flagload_ext(int sfh, int tbl) {
        int ret = 0;
        ret = Statsave_h.STATFLAG_SUCCESS;
        if (ld32(Ia32.i386core + I386CORE.e + I386EXT.ext) != 0) {
            ret = statflag_read(sfh, ld32(Ia32.i386core + I386CORE.e + I386EXT.ext), ld32(Ia32.i386core + I386CORE.e + I386EXT.extsize));
        }
        return ret;
    }

    /**
     * ---- gaiji
     */
    public static int flagsave_gij(int sfh, int tbl) {
        int ret = 0;
        int i = 0;
        int j = 0;
        int fnt = 0;
        ret = Statsave_h.STATFLAG_SUCCESS;
        for (i = 0; i < 2; i++) {
            fnt = Cpumem.mem + 0x110000 + (0x56 + (i << 7) << 4);
            for (j = 0; j < 0x80; j++) {
                ret |= statflag_write(sfh, fnt, 32);
                fnt += 0x1000;
            }
        }
        return ret;
    }

    public static int flagload_gij(int sfh, int tbl) {
        int ret = 0;
        int i = 0;
        int j = 0;
        int fnt = 0;
        ret = 0;
        for (i = 0; i < 2; i++) {
            fnt = Cpumem.mem + 0x110000 + (0x56 + (i << 7) << 4);
            for (j = 0; j < 0x80; j++) {
                ret |= statflag_read(sfh, fnt, 32);
                fnt += 0x1000;
            }
        }
        return ret;
    }

    /**
     * Gets flags
     * @param[in] nSoundID The sound ID
     * @return The flags
     */
    public static int GetSoundFlags(int nSoundID) {
        switch (nSoundID) {
        case Pccore_h.SOUNDID_PC_9801_14:
            return FLAG_MG;
        case Pccore_h.SOUNDID_PC_9801_26K:
        case Pccore_h.SOUNDID_LITTLEORCHESTRAL:
            return FLAG_OPNA1;
        case Pccore_h.SOUNDID_PC_9801_86:
            return FLAG_OPNA1 | FLAG_PCM86;
        case Pccore_h.SOUNDID_PC_9801_86_26K:
            return FLAG_OPNA1 | FLAG_OPNA2 | FLAG_PCM86;
        case Pccore_h.SOUNDID_PC_9801_118:
            return FLAG_OPNA1 | FLAG_OPL3 | FLAG_CS4231;
        case Pccore_h.SOUNDID_PC_9801_86_WSS:
            return FLAG_OPNA1 | FLAG_PCM86 | FLAG_CS4231;
        case Pccore_h.SOUNDID_PC_9801_86_118:
            return FLAG_OPNA1 | FLAG_OPNA2 | FLAG_OPL3 | FLAG_PCM86 | FLAG_CS4231;
        case Pccore_h.SOUNDID_MATE_X_PCM:
            return FLAG_OPNA1 | FLAG_CS4231;
        case Pccore_h.SOUNDID_PC_9801_86_ADPCM:
            return FLAG_OPNA1 | FLAG_PCM86;
        case Pccore_h.SOUNDID_WAVESTAR:
            return FLAG_OPNA1 | FLAG_PCM86 | FLAG_CS4231;
        case Pccore_h.SOUNDID_SPEAKBOARD:
            return FLAG_OPNA1;
        case Pccore_h.SOUNDID_SPARKBOARD:
            return FLAG_OPNA1 | FLAG_OPNA2;
        case Pccore_h.SOUNDID_AMD98:
            return FLAG_AMD98;
        case Pccore_h.SOUNDID_SOUNDORCHESTRA:
        case Pccore_h.SOUNDID_SOUNDORCHESTRAV:
            return FLAG_OPNA1 | FLAG_OPL3;
        case Pccore_h.SOUNDID_MULTIMEDIAORCHESTRA:
            return FLAG_OPNA1 | FLAG_OPL3;
        case Pccore_h.SOUNDID_SB16:
            return FLAG_OPL3 | FLAG_SB16;
        case Pccore_h.SOUNDID_PC_9801_86_SB16:
            return FLAG_OPNA1 | FLAG_PCM86 | FLAG_OPL3 | FLAG_SB16;
        case Pccore_h.SOUNDID_WSS_SB16:
            return FLAG_CS4231 | FLAG_OPL3 | FLAG_SB16;
        case Pccore_h.SOUNDID_PC_9801_86_WSS_SB16:
            return FLAG_OPNA1 | FLAG_PCM86 | FLAG_CS4231 | FLAG_OPL3 | FLAG_SB16;
        case Pccore_h.SOUNDID_PC_9801_118_SB16:
            return FLAG_OPNA1 | FLAG_OPNA2 | FLAG_OPL3 | FLAG_PCM86 | FLAG_CS4231 | FLAG_SB16;
        case Pccore_h.SOUNDID_PC_9801_86_118_SB16:
            return FLAG_OPNA1 | FLAG_OPNA2 | FLAG_PCM86 | FLAG_CS4231 | FLAG_OPL3 | FLAG_SB16;
        case Pccore_h.SOUNDID_PX1:
            return FLAG_OPNA1 | FLAG_OPNA2 | FLAG_OPNA3 | FLAG_OPNA4;
        case Pccore_h.SOUNDID_PX2:
            return FLAG_OPNA1 | FLAG_OPNA2 | FLAG_OPNA3 | FLAG_OPNA4 | FLAG_OPNA5 | FLAG_PCM86;
        default:
            return 0;
        }
    }

    public static int flagsave_fm(int sfh, int tbl) {
        final int fp = enter(16);
        int ret = 0;
        int nSaveFlags = 0;
        int i = 0;
        final int invalidSoundID_p = fp + 0;
        st32(invalidSoundID_p, Pccore_h.SOUNDID_INVALID);
        final int datalen_p = fp + 4;
        ret = statflag_write(sfh, invalidSoundID_p, 4);
        ret = statflag_write(sfh, Fmboard.g_nSoundID, 4);
        nSaveFlags = GetSoundFlags(ld32(Fmboard.g_nSoundID));
        if ((nSaveFlags & FLAG_MG) != 0) {
            st32(datalen_p, MUSICGEN.SIZEOF);
            ret |= statflag_write(sfh, datalen_p, 4);
            ret |= statflag_write(sfh, Board14.g_musicgen, MUSICGEN.SIZEOF);
        }
        for (i = 0; Integer.compareUnsigned(i, 5 * OPNA.SIZEOF / OPNA.SIZEOF) < 0; i++) {
            if ((nSaveFlags & FLAG_OPNA1 << i) != 0) {
                ret |= Opna.opna_sfsave(Fmboard.g_opna + i * OPNA.SIZEOF, sfh, tbl);
            }
        }
        if ((nSaveFlags & FLAG_PCM86) != 0) {
            st32(datalen_p, _PCM86.SIZEOF);
            ret |= statflag_write(sfh, datalen_p, 4);
            ret |= statflag_write(sfh, Fmboard.g_pcm86, _PCM86.SIZEOF);
        }
        if ((nSaveFlags & FLAG_CS4231) != 0) {
            st32(datalen_p, _CS4231.SIZEOF);
            ret |= statflag_write(sfh, datalen_p, 4);
            ret |= statflag_write(sfh, Fmboard.cs4231, _CS4231.SIZEOF);
        }
        if ((nSaveFlags & FLAG_AMD98) != 0) {
            ret |= Amd98.amd98_sfsave(sfh, tbl);
        }
        if ((nSaveFlags & FLAG_OPL3) != 0) {
            for (i = 0; Integer.compareUnsigned(i, 8 * OPL3.SIZEOF / OPL3.SIZEOF) < 0; i++) {
                ret |= Opl3.opl3_sfsave(Fmboard.g_opl3 + i * OPL3.SIZEOF, sfh, tbl);
            }
            {
                int buffer = 0;
                for (i = 0; Integer.compareUnsigned(i, 32 / 4) < 0; i++) {
                    if (ld32(Fmboard.g_mame_opl3 + i * 4) != 0) {
                        final int bufsize_p = fp + 8;
                        st32(bufsize_p, Np2interop.YMF262FlagSave(ld32(Fmboard.g_mame_opl3 + i * 4), 0));
                        buffer = Libc.malloc(ld32(bufsize_p));
                        Np2interop.YMF262FlagSave(ld32(Fmboard.g_mame_opl3 + i * 4), buffer);
                        ret |= statflag_write(sfh, bufsize_p, 4);
                        ret |= statflag_write(sfh, buffer, ld32(bufsize_p));
                        Libc.free(buffer);
                    } else {
                        final int tmpsize_p = fp + 12;
                        st32(tmpsize_p, 0);
                        ret |= statflag_write(sfh, tmpsize_p, 4);
                    }
                }
            }
        }
        if ((nSaveFlags & FLAG_SB16) != 0) {
            st32(datalen_p, SB16.SIZEOF);
            ret |= statflag_write(sfh, datalen_p, 4);
            ret |= statflag_write(sfh, Fmboard.g_sb16, SB16.SIZEOF);
        }
        leave(fp + 16);
        return ret;
    }

    public static int flagload_fm(int sfh, int tbl) {
        final int fp = enter(16);
        int ret = 0;
        final int nSoundID_p = fp + 0;
        int nSaveFlags = 0;
        int i = 0;
        final int datalen_p = fp + 4;
        ret = statflag_read(sfh, nSoundID_p, 4);
        if (ld32(nSoundID_p) == Pccore_h.SOUNDID_INVALID) {
            // new statsave
            // 新方式ステートセーブ：原則として構造体サイズを書くように変更。復元時に足りない部分は0で埋められる。メンバ順を入れ替えず追記していけば工夫により互換性維持が可能。
            ret = statflag_read(sfh, nSoundID_p, 4);
            if (ld32(Fmboard.g_nSoundID) != ld32(nSoundID_p)) {
                Fmboard.fmboard_reset(Pccore.np2cfg, ld32(nSoundID_p));
            }
            st32(Pccore.pccore + PCCORE.sound, ld32(nSoundID_p));
            nSaveFlags = GetSoundFlags(ld32(Fmboard.g_nSoundID));
            if ((nSaveFlags & FLAG_MG) != 0) {
                ret |= statflag_read(sfh, datalen_p, 4);
                if (Integer.compareUnsigned(ld32(datalen_p), MUSICGEN.SIZEOF) > 0) {
                    leave(fp + 16);
                    return Statsave_h.STATFLAG_FAILURE;
                }
                // 旧バージョンで読めないようにしておく（コメントアウトすると読めるようになるが、ちゃんと考えて設計しないと危険）
                ret |= statflag_read(sfh, Board14.g_musicgen, Integer.compareUnsigned(ld32(datalen_p), MUSICGEN.SIZEOF) < 0 ? ld32(datalen_p) : MUSICGEN.SIZEOF);
                if (Integer.compareUnsigned(ld32(datalen_p), MUSICGEN.SIZEOF) > 0) {
                    st32(sfh + _STFLAGH.pos, ld32(sfh + _STFLAGH.pos) + (ld32(datalen_p) - MUSICGEN.SIZEOF));
                } else {
                    Libc.memset(Board14.g_musicgen + ld32(datalen_p), 0, MUSICGEN.SIZEOF - ld32(datalen_p));
                }
                Board14.board14_allkeymake();
            }
            for (i = 0; Integer.compareUnsigned(i, 5 * OPNA.SIZEOF / OPNA.SIZEOF) < 0; i++) {
                if ((nSaveFlags & FLAG_OPNA1 << i) != 0) {
                    ret |= Opna.opna_sfload(Fmboard.g_opna + i * OPNA.SIZEOF, sfh, tbl);
                }
            }
            if ((nSaveFlags & FLAG_PCM86) != 0) {
                ret |= statflag_read(sfh, datalen_p, 4);
                if (Integer.compareUnsigned(ld32(datalen_p), _PCM86.SIZEOF) > 0) {
                    leave(fp + 16);
                    return Statsave_h.STATFLAG_FAILURE;
                }
                // 旧バージョンで読めないようにしておく（コメントアウトすると読めるようになるが、ちゃんと考えて設計しないと危険）
                ret |= statflag_read(sfh, Fmboard.g_pcm86, Integer.compareUnsigned(ld32(datalen_p), _PCM86.SIZEOF) < 0 ? ld32(datalen_p) : _PCM86.SIZEOF);
                if (Integer.compareUnsigned(ld32(datalen_p), _PCM86.SIZEOF) > 0) {
                    st32(sfh + _STFLAGH.pos, ld32(sfh + _STFLAGH.pos) + (ld32(datalen_p) - _PCM86.SIZEOF));
                } else {
                    Libc.memset(Fmboard.g_pcm86 + ld32(datalen_p), 0, _PCM86.SIZEOF - ld32(datalen_p));
                }
            }
            if ((nSaveFlags & FLAG_CS4231) != 0) {
                ret |= statflag_read(sfh, datalen_p, 4);
                if (Integer.compareUnsigned(ld32(datalen_p), _CS4231.SIZEOF) > 0) {
                    leave(fp + 16);
                    return Statsave_h.STATFLAG_FAILURE;
                }
                // 旧バージョンで読めないようにしておく（コメントアウトすると読めるようになるが、ちゃんと考えて設計しないと危険）
                ret |= statflag_read(sfh, Fmboard.cs4231, Integer.compareUnsigned(ld32(datalen_p), _CS4231.SIZEOF) < 0 ? ld32(datalen_p) : _CS4231.SIZEOF);
                if (Integer.compareUnsigned(ld32(datalen_p), _CS4231.SIZEOF) > 0) {
                    st32(sfh + _STFLAGH.pos, ld32(sfh + _STFLAGH.pos) + (ld32(datalen_p) - _CS4231.SIZEOF));
                } else {
                    Libc.memset(Fmboard.cs4231 + ld32(datalen_p), 0, _CS4231.SIZEOF - ld32(datalen_p));
                }
            }
            if ((nSaveFlags & FLAG_AMD98) != 0) {
                ret |= Amd98.amd98_sfload(sfh, tbl);
            }
            if ((nSaveFlags & FLAG_OPL3) != 0) {
                for (i = 0; Integer.compareUnsigned(i, 8 * OPL3.SIZEOF / OPL3.SIZEOF) < 0; i++) {
                    ret |= Opl3.opl3_sfload(Fmboard.g_opl3 + i * OPL3.SIZEOF, sfh, tbl);
                }
                for (i = 0; Integer.compareUnsigned(i, 32 / 4) < 0; i++) {
                    int buffer = 0;
                    final int bufsize_p = fp + 8;
                    st32(bufsize_p, 0);
                    ret |= statflag_read(sfh, bufsize_p, 4);
                    if (ld32(bufsize_p) != 0) {
                        buffer = Libc.malloc(ld32(bufsize_p));
                        ret |= statflag_read(sfh, buffer, ld32(bufsize_p));
                        if (ld32(Fmboard.g_mame_opl3 + i * 4) != 0) {
                            if (Np2interop.YMF262FlagLoad(ld32(Fmboard.g_mame_opl3 + i * 4), buffer, ld32(bufsize_p)) == 0) {
                                Libc.free(buffer);
                                ret = Statsave_h.STATFLAG_FAILURE;
                                break;
                            }
                        }
                        Libc.free(buffer);
                    }
                }
            }
            if ((nSaveFlags & FLAG_SB16) != 0) {
                ret |= statflag_read(sfh, datalen_p, 4);
                if (Integer.compareUnsigned(ld32(datalen_p), SB16.SIZEOF) > 0) {
                    leave(fp + 16);
                    return Statsave_h.STATFLAG_FAILURE;
                }
                // 旧バージョンで読めないようにしておく（コメントアウトすると読めるようになるが、ちゃんと考えて設計しないと危険）
                ret |= statflag_read(sfh, Fmboard.g_sb16, Integer.compareUnsigned(ld32(datalen_p), SB16.SIZEOF) < 0 ? ld32(datalen_p) : SB16.SIZEOF);
                if (Integer.compareUnsigned(ld32(datalen_p), SB16.SIZEOF) > 0) {
                    st32(sfh + _STFLAGH.pos, ld32(sfh + _STFLAGH.pos) + (ld32(datalen_p) - SB16.SIZEOF));
                } else {
                    Libc.memset(Fmboard.g_sb16 + ld32(datalen_p), 0, SB16.SIZEOF - ld32(datalen_p));
                }
            }
        } else {
            // old statsave
            nSaveFlags = GetSoundFlags(ld32(Fmboard.g_nSoundID));
            if ((nSaveFlags & FLAG_MG) != 0) {
                ret |= statflag_read(sfh, Board14.g_musicgen, MUSICGEN_OLD.SIZEOF);
                if (MUSICGEN_OLD.SIZEOF < MUSICGEN.SIZEOF) {
                    Libc.memset(Board14.g_musicgen + MUSICGEN_OLD.SIZEOF, 0, MUSICGEN.SIZEOF - MUSICGEN_OLD.SIZEOF);
                }
                Board14.board14_allkeymake();
            }
            for (i = 0; Integer.compareUnsigned(i, 5 * OPNA.SIZEOF / OPNA.SIZEOF) < 0; i++) {
                if ((nSaveFlags & FLAG_OPNA1 << i) != 0) {
                    ret |= Opna.opna_sfload(Fmboard.g_opna + i * OPNA.SIZEOF, sfh, tbl);
                }
            }
            if ((nSaveFlags & FLAG_PCM86) != 0) {
                ret |= statflag_read(sfh, Fmboard.g_pcm86, _PCM86_OLD.SIZEOF);
                if (_PCM86_OLD.SIZEOF < _PCM86.SIZEOF) {
                    Libc.memset(Fmboard.g_pcm86 + _PCM86_OLD.SIZEOF, 0, _PCM86.SIZEOF - _PCM86_OLD.SIZEOF);
                }
                st64(Fmboard.g_pcm86 + _PCM86.lastclock, ld32(Fmboard.g_pcm86 + 72 + _PCM86_anon.obsolate + _PCM86_anon_anon.lastclock_obsolate) & 0xffffffffL);
                st64(Fmboard.g_pcm86 + _PCM86.stepclock, ld32(Fmboard.g_pcm86 + 72 + _PCM86_anon.obsolate + _PCM86_anon_anon.stepclock_obsolate) & 0xffffffffL);
            }
            if ((nSaveFlags & FLAG_CS4231) != 0) {
                ret |= statflag_read(sfh, Fmboard.cs4231, _CS4231_OLD.SIZEOF);
                if (_CS4231_OLD.SIZEOF < _CS4231.SIZEOF) {
                    Libc.memset(Fmboard.cs4231 + _CS4231_OLD.SIZEOF, 0, _CS4231.SIZEOF - _CS4231_OLD.SIZEOF);
                }
            }
            if ((nSaveFlags & FLAG_AMD98) != 0) {
                ret |= Amd98.amd98_sfload(sfh, tbl);
            }
            if ((nSaveFlags & FLAG_OPL3) != 0) {
                for (i = 0; Integer.compareUnsigned(i, 8 * OPL3.SIZEOF / OPL3.SIZEOF) < 0; i++) {
                    ret |= Opl3.opl3_sfload(Fmboard.g_opl3 + i * OPL3.SIZEOF, sfh, tbl);
                }
                for (i = 0; Integer.compareUnsigned(i, 32 / 4) < 0; i++) {
                    int buffer = 0;
                    final int bufsize_p = fp + 12;
                    st32(bufsize_p, 0);
                    ret |= statflag_read(sfh, bufsize_p, 4);
                    if (ld32(bufsize_p) != 0) {
                        buffer = Libc.malloc(ld32(bufsize_p));
                        ret |= statflag_read(sfh, buffer, ld32(bufsize_p));
                        if (ld32(Fmboard.g_mame_opl3 + i * 4) != 0) {
                            if (Np2interop.YMF262FlagLoad(ld32(Fmboard.g_mame_opl3 + i * 4), buffer, ld32(bufsize_p)) == 0) {
                                Libc.free(buffer);
                                ret = Statsave_h.STATFLAG_FAILURE;
                                break;
                            }
                        }
                        Libc.free(buffer);
                    }
                }
            }
            if ((nSaveFlags & FLAG_SB16) != 0) {
                ret |= statflag_read(sfh, Fmboard.g_sb16, 4704);
                if (4704 < SB16.SIZEOF) {
                    Libc.memset(Fmboard.g_sb16 + 4704, 0, SB16.SIZEOF - 4704);
                }
            }
        }
        // 復元。 これ移動すること！
        Pcm86c.pcm86gen_update();
        if ((nSaveFlags & FLAG_PCM86) != 0) {
            Fmboard.fmboard_extenable(ldu8(Fmboard.g_pcm86 + _PCM86.soundflags) & 1);
        }
        if ((nSaveFlags & FLAG_CS4231) != 0) {
            Fmboard.fmboard_extenable(ldu8(Fmboard.cs4231 + _CS4231.extfunc) & 1);
        }
        if ((nSaveFlags & FLAG_SB16) != 0) {
            st32(Fmboard.g_sb16 + SB16.dsp_info + DSP_INFO.dma + DMA_INFO.dmach, Iocore.dmac + _DMAC.dmach + ldu8(Fmboard.g_sb16 + SB16.dmachnum) * _DMACH.SIZEOF);
            // DMAチャネル復元
            Dmac.dmac_attach(Dmac_h.DMADEV_CT1741, ldu8(Fmboard.g_sb16 + SB16.dmachnum));
        }
        leave(fp + 16);
        return ret;
    }

    public static int flagsave_fdd(int sfh, int tbl) {
        final int fp = enter(16);
        int ret = 0;
        int i = 0;
        int path = 0;
        final int ftype_p = fp + 0;
        final int ro_p = fp + 4;
        ret = Statsave_h.STATFLAG_SUCCESS;
        for (i = 0; i < 4; i = i + 1 & 0xff) {
            path = Fddfile.fdd_getfileex(i, ftype_p, ro_p);
            ret |= statflag_writepath(sfh, path, ld32(ftype_p), ld32(ro_p));
        }
        leave(fp + 16);
        return ret;
    }

    public static int flagcheck_fdd(int sfh, int tbl) {
        final int fp = enter(32);
        int ret = 0;
        int i = 0;
        final int buf = fp + 0;
        ret = Statsave_h.STATFLAG_SUCCESS;
        for (i = 0; i < 4; i++) {
            Libc.snprintf(buf, 32, str_fddx, va(i + 1));
            ret |= statflag_checkpath(sfh, buf);
        }
        leave(fp + 32);
        return ret;
    }

    public static int flagload_fdd(int sfh, int tbl) {
        final int fp = enter(4112);
        int ret = 0;
        int i = 0;
        final int sp = fp + 0;
        ret = Statsave_h.STATFLAG_SUCCESS;
        for (i = 0; i < 4; i = i + 1 & 0xff) {
            ret |= statflag_read(sfh, sp, STATPATH.SIZEOF);
            if (lds8(sp + STATPATH.path) != 0) {
                Fddfile.fdd_set(i, sp + STATPATH.path, ld32(sp + STATPATH.ftype), ld32(sp + STATPATH.readonly));
            }
        }
        leave(fp + 4112);
        return ret;
    }

    public static int flagsave_sxsi(int sfh, int tbl) {
        final int fp = enter(16);
        int ret = 0;
        int i = 0;
        final int sds = fp + 0;
        int path = 0;
        Sxsi.sxsi_allflash();
        ret = Statsave_h.STATFLAG_SUCCESS;
        for (i = 0; Integer.compareUnsigned(i, 4 / 1) < 0; i++) {
            st8(sds + SXSIDEVS.ide + i, Sxsi.sxsi_getdevtype(i & 0xff));
        }
        for (i = 0; Integer.compareUnsigned(i, 8 / 1) < 0; i++) {
            st8(sds + SXSIDEVS.scsi + i, Sxsi.sxsi_getdevtype(i + 0x20 & 0xff));
        }
        ret = statflag_write(sfh, sds, SXSIDEVS.SIZEOF);
        for (i = 0; Integer.compareUnsigned(i, 4 / 1) < 0; i++) {
            if (ldu8(sds + SXSIDEVS.ide + i) != Sxsi_h.SXSIDEV_NC) {
                // CD-ROMの場合、np2cfgを優先
                {
                    path = Sxsi.sxsi_getfilename(i & 0xff);
                }
                ret |= statflag_writepath(sfh, path, Common_h.FTYPE_NONE, 0);
            }
        }
        for (i = 0; Integer.compareUnsigned(i, 8 / 1) < 0; i++) {
            if (ldu8(sds + SXSIDEVS.scsi + i) != Sxsi_h.SXSIDEV_NC) {
                path = Sxsi.sxsi_getfilename(i + 0x20 & 0xff);
                ret |= statflag_writepath(sfh, path, Common_h.FTYPE_NONE, 0);
            }
        }
        leave(fp + 16);
        return ret;
    }

    public static int flagcheck_sxsi(int sfh, int tbl) {
        final int fp = enter(48);
        int ret = 0;
        final int sds = fp + 0;
        int i = 0;
        final int buf = fp + 12;
        Sxsi.sxsi_allflash();
        ret = statflag_read(sfh, sds, SXSIDEVS.SIZEOF);
        for (i = 0; Integer.compareUnsigned(i, 4 / 1) < 0; i++) {
            if (ldu8(sds + SXSIDEVS.ide + i) != Sxsi_h.SXSIDEV_NC) {
                if (ldu8(sds + SXSIDEVS.ide + i) != Sxsi_h.SXSIDEV_CDROM) {
                    Libc.snprintf(buf, 32, str_sasix, va(i + 1));
                    ret |= statflag_checkpath(sfh, buf);
                } else {
                    Libc.snprintf(buf, 32, str_sasix, va(i + 1));
                    statflag_checkpath(sfh, buf);
                }
            }
        }
        for (i = 0; Integer.compareUnsigned(i, 8 / 1) < 0; i++) {
            if (ldu8(sds + SXSIDEVS.scsi + i) != Sxsi_h.SXSIDEV_NC) {
                if (ldu8(sds + SXSIDEVS.scsi + i) != Sxsi_h.SXSIDEV_CDROM) {
                    Libc.snprintf(buf, 32, str_scsix, va(i));
                    ret |= statflag_checkpath(sfh, buf);
                } else {
                    Libc.snprintf(buf, 32, str_scsix, va(i));
                    statflag_checkpath(sfh, buf);
                }
            }
        }
        leave(fp + 48);
        return ret;
    }

    public static int flagload_sxsi(int sfh, int tbl) {
        final int fp = enter(4128);
        int ret = 0;
        final int sds = fp + 0;
        int i = 0;
        int drv = 0;
        final int sp = fp + 12;
        ret = statflag_read(sfh, sds, SXSIDEVS.SIZEOF);
        if (ret != Statsave_h.STATFLAG_SUCCESS) {
            leave(fp + 4128);
            return ret;
        }
        for (i = 0; Integer.compareUnsigned(i, 4 / 1) < 0; i++) {
            drv = i & 0xff;
            Sxsi.sxsi_setdevtype(drv, ldu8(sds + SXSIDEVS.ide + i));
            if (ldu8(sds + SXSIDEVS.ide + i) != Sxsi_h.SXSIDEV_NC) {
                ret |= statflag_read(sfh, sp, STATPATH.SIZEOF);
                Sxsi.sxsi_devopen(drv, sp + STATPATH.path);
            }
        }
        for (i = 0; Integer.compareUnsigned(i, 8 / 1) < 0; i++) {
            drv = i + 0x20 & 0xff;
            Sxsi.sxsi_setdevtype(drv, ldu8(sds + SXSIDEVS.scsi + i));
            if (ldu8(sds + SXSIDEVS.scsi + i) != Sxsi_h.SXSIDEV_NC) {
                ret |= statflag_read(sfh, sp, STATPATH.SIZEOF);
                Sxsi.sxsi_devopen(drv, sp + STATPATH.path);
            }
        }
        leave(fp + 4128);
        return ret;
    }

    /**
     * ---- com
     */
    public static int flagsave_com(int sfh, int tbl) {
        int device = 0;
        int cm = 0;
        int ret = 0;
        int flag = 0;
        device = ld32(tbl + SFENTRY.arg1);
        switch (device) {
        case 0:
            cm = Mpu98ii.cm_mpu98;
            break;
        case 1:
            cm = Serial.cm_rs232c;
            break;
        case 2:
            cm = ld32(Smpu98.cm_smpu98);
            break;
        case 3:
            cm = ld32(Smpu98.cm_smpu98 + 4);
            break;
        default:
            cm = 0;
            break;
        }
        ret = Statsave_h.STATFLAG_SUCCESS;
        if (cm != 0) {
            flag = Fn.I_III(ld32(cm + _COMMNG.msg)).call(cm, Commng_h.COMMSG_GETFLAG, 0);
            if (flag != 0) {
                ret |= statflag_write(sfh, flag, ld32(flag + _COMFLAG.size));
                Libc.free(flag);
            }
        }
        return ret;
    }

    public static int flagload_com(int sfh, int tbl) {
        final int fp = enter(16);
        int device = 0;
        int cm = 0;
        int ret = 0;
        final int fhdr = fp + 0;
        int flag = 0;
        L2: {
            L1: {
                ret = statflag_read(sfh, fhdr, _COMFLAG.SIZEOF);
                if (ret != Statsave_h.STATFLAG_SUCCESS) {
                    break L2;
                }
                if (Integer.compareUnsigned(ld32(fhdr + _COMFLAG.size), _COMFLAG.SIZEOF) < 0) {
                    break L2;
                }
                flag = Libc.malloc(ld32(fhdr + _COMFLAG.size));
                if (flag == 0) {
                    break L2;
                }
                Libc.memcpy(flag, fhdr, _COMFLAG.SIZEOF);
                ret |= statflag_read(sfh, flag + 1 * _COMFLAG.SIZEOF, ld32(fhdr + _COMFLAG.size) - _COMFLAG.SIZEOF);
                if (ret != Statsave_h.STATFLAG_SUCCESS) {
                    break L1;
                }
                device = ld32(tbl + SFENTRY.arg1);
                switch (device) {
                case 0:
                    Commng.commng_destroy(Mpu98ii.cm_mpu98);
                    cm = Commng.commng_create(Commng_h.COMCREATE_MPU98II, 1 == 0 ? 1 : 0);
                    Mpu98ii.cm_mpu98 = cm;
                    break;
                case 1:
                    Commng.commng_destroy(Serial.cm_rs232c);
                    cm = Commng.commng_create(Commng_h.COMCREATE_SERIAL, 1 == 0 ? 1 : 0);
                    Serial.cm_rs232c = cm;
                    break;
                case 2:
                    Commng.commng_destroy(ld32(Smpu98.cm_smpu98));
                    cm = Commng.commng_create(Commng_h.COMCREATE_SMPU98_A, 1 == 0 ? 1 : 0);
                    st32(Smpu98.cm_smpu98, cm);
                    break;
                case 3:
                    Commng.commng_destroy(ld32(Smpu98.cm_smpu98 + 4));
                    cm = Commng.commng_create(Commng_h.COMCREATE_SMPU98_B, 1 == 0 ? 1 : 0);
                    st32(Smpu98.cm_smpu98 + 4, cm);
                    break;
                default:
                    cm = 0;
                    break;
                }
                if (cm != 0) {
                    Fn.I_III(ld32(cm + _COMMNG.msg)).call(cm, Commng_h.COMMSG_SETFLAG, flag);
                }
            }
            Libc.free(flag);
        }
        leave(fp + 16);
        return ret;
    }

    public static int flagsave_bms(int sfh, int tbl) {
        int ret = 0;
        ret = Statsave_h.STATFLAG_SUCCESS;
        if (ld32(Bmsio.bmsiowork + _BMSIOWORK.bmsmem) != 0) {
            ret = statflag_write(sfh, ld32(Bmsio.bmsiowork + _BMSIOWORK.bmsmem), ld32(Bmsio.bmsiowork + _BMSIOWORK.bmsmemsize));
        }
        return ret;
    }

    public static int flagload_bms(int sfh, int tbl) {
        int ret = 0;
        ret = Statsave_h.STATFLAG_SUCCESS;
        if (ld32(Bmsio.bmsiowork + _BMSIOWORK.bmsmem) != 0) {
            ret = statflag_read(sfh, ld32(Bmsio.bmsiowork + _BMSIOWORK.bmsmem), ld32(Bmsio.bmsiowork + _BMSIOWORK.bmsmemsize));
        }
        return ret;
    }

    public static int flagcheck_versize(int sfh, int tbl) {
        if (ldu16(sfh + _STFLAGH.hdr + NP2FENT.ver) == ldu16(tbl + SFENTRY.ver) && (ld32(sfh + _STFLAGH.hdr + NP2FENT.size) == ld32(tbl + SFENTRY.arg2) || (ldu16(tbl + SFENTRY.type) & STATFLAG_BWD_COMPATIBLE) != 0 && Integer.compareUnsigned(ld32(sfh + _STFLAGH.hdr + NP2FENT.size), ld32(tbl + SFENTRY.arg2)) < 0 || (ldu16(tbl + SFENTRY.type) & STATFLAG_FWD_COMPATIBLE) != 0 && Integer.compareUnsigned(ld32(sfh + _STFLAGH.hdr + NP2FENT.size), ld32(tbl + SFENTRY.arg2)) > 0)) {
            return Statsave_h.STATFLAG_SUCCESS;
        }
        return Statsave_h.STATFLAG_FAILURE;
    }

    public static int flagcheck_veronly(int sfh, int tbl) {
        if (ldu16(sfh + _STFLAGH.hdr + NP2FENT.ver) == ldu16(tbl + SFENTRY.ver)) {
            return Statsave_h.STATFLAG_SUCCESS;
        }
        return Statsave_h.STATFLAG_FAILURE;
    }

    public static int statsave_save(int filename) {
        if (filename != 0) {
            Milstr.milutf8_ncpy(m_strStateFilename, filename, 4096);
            g_u8ControlState = 1;
        }
        return Common_h.SUCCESS;
    }

    public static int statsave_save_d() {
        int sffh = 0;
        int ret = 0;
        int tbl = 0;
        int tblterm = 0;
        st32(Pccore.pccore + PCCORE.sound, ld32(Fmboard.g_nSoundID));
        sffh = statflag_create(m_strStateFilename);
        if (sffh == 0) {
            return Statsave_h.STATFLAG_FAILURE;
        }
        Cirrus_vga.pc98_cirrus_vga_save();
        ret = Statsave_h.STATFLAG_SUCCESS;
        tbl = Statsave_tbl.np2tbl;
        tblterm = tbl + 67 * SFENTRY.SIZEOF;
        while (tbl < tblterm) {
            ret |= statflag_createsection(sffh, tbl);
            switch (ldu16(tbl + SFENTRY.type) & STATFLAG_MASK) {
            case STATFLAG_BIN:
            case STATFLAG_TERM:
                ret |= flagsave_common(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_COM:
                ret |= flagsave_com(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_DMA:
                ret |= flagsave_dma(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_EGC:
                ret |= flagsave_egc(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_EPSON:
                ret |= flagsave_epson(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_EVT:
                ret |= flagsave_evt(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_EXT:
                ret |= flagsave_ext(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_FDD:
                ret |= flagsave_fdd(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_FM:
                ret |= flagsave_fm(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_GIJ:
                ret |= flagsave_gij(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_HDRV:
                ret |= Hostdrv.hostdrv_sfsave(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_HDRV9X:
                ret |= Hostdrv9x.hostdrv9x_sfsave(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_HDRVNT:
                ret |= Hostdrvnt.hostdrvNT_sfsave(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_GA1280A:
                ret |= Ga1280a.ga1280a_sfsave(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_MEM:
                ret |= flagsave_mem(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_BMS:
                ret |= flagsave_bms(sffh + _SFFILEH.sfh, tbl);
                break;
            case STATFLAG_SXSI:
                ret |= flagsave_sxsi(sffh + _SFFILEH.sfh, tbl);
                break;
            }
            tbl += SFENTRY.SIZEOF;
        }
        statflag_close(sffh);
        return ret;
    }

    public static int statsave_check(int filename, int buf, int size) {
        int sffh = 0;
        int ret = 0;
        int done = 0;
        int tbl = 0;
        int tblterm = 0;
        sffh = statflag_open(filename, buf, size);
        if (sffh == 0) {
            return Statsave_h.STATFLAG_FAILURE;
        }
        done = 1 == 0 ? 1 : 0;
        ret = Statsave_h.STATFLAG_SUCCESS;
        while (done == 0 && ret != Statsave_h.STATFLAG_FAILURE) {
            ret |= statflag_readsection(sffh);
            tbl = Statsave_tbl.np2tbl;
            tblterm = tbl + 67 * SFENTRY.SIZEOF;
            while (tbl < tblterm) {
                if (Libc.memcmp(sffh + _SFFILEH.sfh + _STFLAGH.hdr + NP2FENT.index, tbl + SFENTRY.index, 10) == 0) {
                    break;
                }
                tbl += SFENTRY.SIZEOF;
            }
            if (tbl < tblterm) {
                switch (ldu16(tbl + SFENTRY.type) & STATFLAG_MASK) {
                case STATFLAG_BIN:
                case STATFLAG_MEM:
                    ret |= flagcheck_versize(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_TERM:
                    done = 1 == 1 ? 1 : 0;
                    break;
                case STATFLAG_COM:
                case STATFLAG_DMA:
                case STATFLAG_EGC:
                case STATFLAG_EPSON:
                case STATFLAG_EVT:
                case STATFLAG_EXT:
                case STATFLAG_GIJ:
                case STATFLAG_FM:
                    ret |= flagcheck_veronly(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_HDRV:
                    ret |= flagcheck_veronly(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_HDRV9X:
                    ret |= flagcheck_veronly(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_HDRVNT:
                    ret |= flagcheck_veronly(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_GA1280A:
                    ret |= flagcheck_veronly(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_FDD:
                    ret |= flagcheck_fdd(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_SXSI:
                    ret |= flagcheck_sxsi(sffh + _SFFILEH.sfh, tbl);
                    break;
                default:
                    ret |= Statsave_h.STATFLAG_WARNING;
                    break;
                }
            } else {
                ret |= Statsave_h.STATFLAG_WARNING;
            }
        }
        statflag_close(sffh);
        return ret;
    }

    public static int statsave_load(int filename) {
        if (filename != 0) {
            Milstr.milutf8_ncpy(m_strStateFilename, filename, 4096);
            g_u8ControlState = 2;
        }
        return Common_h.SUCCESS;
    }

    public static int statsave_load_d() {
        int sffh = 0;
        int ret = 0;
        int done = 0;
        int tbl = 0;
        int tblterm = 0;
        int i = 0;
        int usefmgen = 0;
        sffh = statflag_open(m_strStateFilename, 0, 0);
        if (sffh == 0) {
            return Statsave_h.STATFLAG_FAILURE;
        }
        // PCCORE read!
        ret = statflag_readsection(sffh);
        if (ret != Statsave_h.STATFLAG_SUCCESS || Libc.memcmp(sffh + _SFFILEH.sfh + _STFLAGH.hdr + NP2FENT.index, Statsave_tbl.np2tbl + SFENTRY.index, 10) != 0) {
            statflag_close(sffh);
            return Statsave_h.STATFLAG_FAILURE;
        }
        Soundmng.soundmng_stop();
        Serial.rs232c_midipanic();
        Mpu98ii.mpu98ii_midipanic();
        Smpu98.smpu98_midipanic();
        Pc9861k.pc9861k_midipanic();
        Sxsi.sxsi_alltrash();
        ret |= flagload_common(sffh + _SFFILEH.sfh, Statsave_tbl.np2tbl);
        Interface.ia32reset();
        Ia32.ia32_setextsize(ldu16(Pccore.pccore + PCCORE.extmem) << 20);
        Nevent.nevent_allreset();
        Sound.sound_changeclock();
        Beepc.beep_changeclock();
        Sound.sound_reset();
        Fdd_mtr.fddmtrsnd_bind();
        Wab_rly.wabrlysnd_bind();
        Iocore.iocore_reset(Pccore.np2cfg);
        // サウンドでpicを呼ぶので…
        Cbuscore.cbuscore_reset(Pccore.np2cfg);
        Fmboard.fmboard_reset(Pccore.np2cfg, ld32(Pccore.pccore + PCCORE.sound));
        done = 1 == 0 ? 1 : 0;
        while (done == 0 && ret != Statsave_h.STATFLAG_FAILURE) {
            ret |= statflag_readsection(sffh);
            tbl = Statsave_tbl.np2tbl + 1 * SFENTRY.SIZEOF;
            tblterm = Statsave_tbl.np2tbl + 67 * SFENTRY.SIZEOF;
            while (tbl < tblterm) {
                if (Libc.memcmp(sffh + _SFFILEH.sfh + _STFLAGH.hdr + NP2FENT.index, tbl + SFENTRY.index, 10) == 0) {
                    break;
                }
                tbl += SFENTRY.SIZEOF;
            }
            if (tbl < tblterm) {
                switch (ldu16(tbl + SFENTRY.type) & STATFLAG_MASK) {
                case STATFLAG_BIN:
                    ret |= flagload_common(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_TERM:
                    done = 1 == 1 ? 1 : 0;
                    break;
                case STATFLAG_COM:
                    ret |= flagload_com(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_DMA:
                    ret |= flagload_dma(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_EGC:
                    ret |= flagload_egc(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_EPSON:
                    ret |= flagload_epson(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_EVT:
                    ret |= flagload_evt(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_EXT:
                    ret |= flagload_ext(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_FDD:
                    ret |= flagload_fdd(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_FM:
                    ret |= flagload_fm(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_GIJ:
                    ret |= flagload_gij(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_HDRV:
                    ret |= Hostdrv.hostdrv_sfload(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_HDRV9X:
                    ret |= Hostdrv9x.hostdrv9x_sfload(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_HDRVNT:
                    ret |= Hostdrvnt.hostdrvNT_sfload(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_GA1280A:
                    ret |= Ga1280a.ga1280a_sfload(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_MEM:
                    ret |= flagload_mem(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_BMS:
                    ret |= flagload_bms(sffh + _SFFILEH.sfh, tbl);
                    break;
                case STATFLAG_SXSI:
                    ret |= flagload_sxsi(sffh + _SFFILEH.sfh, tbl);
                    break;
                default:
                    ret |= Statsave_h.STATFLAG_WARNING;
                    break;
                }
            } else {
                ret |= Statsave_h.STATFLAG_WARNING;
            }
        }
        statflag_close(sffh);
        // ステートセーブ互換性維持用
        if (ld32(Pccore.pccore + PCCORE.maxmultiple) == 0) {
            st32(Pccore.pccore + PCCORE.maxmultiple, ld32(Pccore.pccore + PCCORE.multiple));
        }
        // FPUロード
        Fpu.fpu_statesave_load();
        // I/O作り直し
        Cpumem.memm_arch((ldu8(Pccore.pccore + PCCORE.model) & Pccore_h.PCMODEL_EPSON) != 0 ? 1 : 0);
        Iocore.iocore_build();
        Iocore.iocore_bind();
        Cbuscore.cbuscore_bind();
        Fmboard.fmboard_bind();
        // DA/UAと要素番号の対応関係を初期化
        for (i = 0; Integer.compareUnsigned(i, 4) < 0; i++) {
            st32(Bios.sxsi_unittbl + i * 4, i);
        }
        if ((ldu8(Pccore.pccore + PCCORE.hddif) & Pccore_h.PCHDD_IDE) != 0) {
            int i_2 = 0;
            int idx = 0;
            int ncidx = 0;
            // 未接続のものを無視して接続順にDA/UAを割り当てる
            ncidx = idx = 0;
            for (i_2 = 0; i_2 < 4; i_2++) {
                if (Sxsi.sxsi_getdevtype(i_2 & 0xff) == Sxsi_h.SXSIDEV_HDD) {
                    st32(Bios.sxsi_unittbl + idx * 4, i_2);
                    idx++;
                } else {
                    ncidx = i_2;
                }
            }
            for (; idx < 4; idx++) {
                st32(Bios.sxsi_unittbl + idx * 4, ncidx);
            }
        }
        Pcidev.pcidev_bind();
        Fpu.fpu_initialize(0);
        Net.np2net_reset(Pccore.np2cfg);
        Net.np2net_bind();
        Lgy98.lgy98_bind();
        Wab.np2wab_bind();
        Cirrus_vga.pc98_cirrus_vga_bind();
        Cirrus_vga.pc98_cirrus_vga_load();
        Ga1280a.ga1280a_bind();
        // OPNAボリューム再設定
        for (i = 0; Integer.compareUnsigned(i, 5) < 0; i++) {
            usefmgen = usefmgen | ldu8(Fmboard.g_opna + i * OPNA.SIZEOF + OPNA.usefmgen);
        }
        if (ld32(Fmboard.g_nSoundID) == Pccore_h.SOUNDID_WAVESTAR) {
            Opngenc.opngen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * Boardws.boardws_getfmvolume() / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
            Psggenc.psggen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_ssg) * Boardws.boardws_getfmvolume() / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
            Rhythmc.rhythm_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_rhythm) * Boardws.boardws_getfmvolume() / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
            if (usefmgen != 0) {
                Opna.opna_fmgen_setallvolumeFM_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * Boardws.boardws_getfmvolume() / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
                Opna.opna_fmgen_setallvolumePSG_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_ssg) * Boardws.boardws_getfmvolume() / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
                Opna.opna_fmgen_setallvolumeRhythmTotal_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_rhythm) * Boardws.boardws_getfmvolume() / 15 * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
            }
        } else {
            Opngenc.opngen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
            Psggenc.psggen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_ssg) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
            Rhythmc.rhythm_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_rhythm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
            if (usefmgen != 0) {
                Opna.opna_fmgen_setallvolumeFM_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
                Opna.opna_fmgen_setallvolumePSG_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_ssg) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
                Opna.opna_fmgen_setallvolumeRhythmTotal_linear(ldu8(Pccore.np2cfg + NP2CFG.vol_rhythm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
            }
            Oplgenc.oplgen_setvol(ldu8(Pccore.np2cfg + NP2CFG.vol_fm) * ldu8(Pccore.np2cfg + NP2CFG.vol_master) / 100);
        }
        for (i = 0; Integer.compareUnsigned(i, 5 * OPNA.SIZEOF / OPNA.SIZEOF) < 0; i++) {
            Rhythmc.rhythm_update(Fmboard.g_opna + i * OPNA.SIZEOF + OPNA.rhythm);
        }
        st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_EXT);
        st8(Iocore.gdcs + _GDCS.textdisp, ldu8(Iocore.gdcs + _GDCS.textdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_EXT);
        st8(Iocore.gdcs + _GDCS.grphdisp, ldu8(Iocore.gdcs + _GDCS.grphdisp) | Gdc_h.GDCSCRN_ALLDRAW2);
        st8(Iocore.gdcs + _GDCS.palchange, Gdc_h.GDCSCRN_REDRAW);
        st8(Maketext.tramflag + TRAM_T.renewal, 1);
        st8(Iocore.cgwindow + _CGWINDOW.writable, ldu8(Iocore.cgwindow + _CGWINDOW.writable) | 0x80);
        Cpumem.memm_vram(ld32(Vram.vramop + _VRAMOP.operate));
        Fdd_mtr.fddmtr_reset();
        Soundmng.soundmng_play();
        {
            int wabaswtmp = ldu8(Pccore.np2cfg + NP2CFG.wabasw);
            st8(Pccore.np2cfg + NP2CFG.wabasw, 1);
            // リレー音を鳴らさない
            st8(Wab.np2wab + NP2WAB.relay, 0);
            Wab.np2wab_setRelayState((ld32(Wab.np2wab + NP2WAB.relaystateint) | ld32(Wab.np2wab + NP2WAB.relaystateext)) & 0xff);
            st32(Wab.np2wab + NP2WAB.realWidth, ld32(Wab.np2wab + NP2WAB.wndWidth));
            // XXX: ???
            st32(Wab.np2wab + NP2WAB.realHeight, ld32(Wab.np2wab + NP2WAB.wndHeight));
            // XXX: ???
            st32(Wab.np2wab + NP2WAB.lastWidth, 0);
            st32(Wab.np2wab + NP2WAB.lastHeight, 0);
            Wab.np2wab_setScreenSize(ld32(Wab.np2wab + NP2WAB.wndWidth), ld32(Wab.np2wab + NP2WAB.wndHeight));
            st8(Pccore.np2cfg + NP2CFG.wabasw, wabaswtmp);
        }
        Pit.pit_setrs232cspeed(ldu16(Iocore.pit + _PIT.ch + 2 * _PITCH.SIZEOF + _PITCH.value));
        Serial.rs232c_vfast_setrs232cspeed(ldu8(Iocore.rs232cfifo + _RS232CFIFO.vfast));
        // カーソル表示状態復元
        Paging.tlb_flush_all();
        // TLBクリア
        return ret;
    }

    public static int statsave_save_hdd(int ext) {
        int r = 0;
        r = Sxsi.sxsi_state_save(ext);
        if (r == Common_h.SUCCESS) {
            return Statsave_h.STATFLAG_SUCCESS;
        } else {
            return Statsave_h.STATFLAG_FAILURE;
        }
    }

    public static int statsave_load_hdd(int ext) {
        int r = 0;
        r = Sxsi.sxsi_state_load(ext);
        if (r == Common_h.SUCCESS) {
            return Statsave_h.STATFLAG_SUCCESS;
        } else {
            return Statsave_h.STATFLAG_FAILURE;
        }
    }
}

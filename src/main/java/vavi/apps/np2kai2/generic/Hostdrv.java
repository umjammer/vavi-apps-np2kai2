// ported from np2kai: generic/hostdrv.c

package vavi.apps.np2kai2.generic;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.Statsave;
import vavi.apps.np2kai2.Statsave_h;
import vavi.apps.np2kai2.common.Lstarray;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.i386c.Cpumem;
import vavi.apps.np2kai2.i386c.ia32.Cpu_h;
import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.io.Np2sysp;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Dosio_h;
import vavi.apps.np2kai2.struct.CPU_REGS;
import vavi.apps.np2kai2.struct.DOSDATE;
import vavi.apps.np2kai2.struct.DOSTIME;
import vavi.apps.np2kai2.struct.HDRVFILE;
import vavi.apps.np2kai2.struct.HDRVPATH;
import vavi.apps.np2kai2.struct.HOSTDRV;
import vavi.apps.np2kai2.struct.HOSTDRV_FINDHANDLE;
import vavi.apps.np2kai2.struct.HOSTDRV_HANDOFF;
import vavi.apps.np2kai2.struct.HOSTDRV_anon;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.IF4DOS;
import vavi.apps.np2kai2.struct.IF4INTR;
import vavi.apps.np2kai2.struct.IF4INTR8;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.REALPTR;
import vavi.apps.np2kai2.struct.REG32;
import vavi.apps.np2kai2.struct.REG32_anon_2;
import vavi.apps.np2kai2.struct.SFHDRV;
import vavi.apps.np2kai2.struct._CDS3;
import vavi.apps.np2kai2.struct._CDS4;
import vavi.apps.np2kai2.struct._DIRREC;
import vavi.apps.np2kai2.struct._HDRVHANDLE;
import vavi.apps.np2kai2.struct._HDRVLST;
import vavi.apps.np2kai2.struct._INTRST;
import vavi.apps.np2kai2.struct._INTRST_anon;
import vavi.apps.np2kai2.struct._SDA3;
import vavi.apps.np2kai2.struct._SDA4;
import vavi.apps.np2kai2.struct._SDACDS;
import vavi.apps.np2kai2.struct._SDACDS_anon;
import vavi.apps.np2kai2.struct._SDACDS_anon_2;
import vavi.apps.np2kai2.struct._SFTREC;
import vavi.apps.np2kai2.struct._SRCHREC;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * hostdrv.c
 */
@SuppressWarnings("unused")
public final class Hostdrv {

    private Hostdrv() {}

    public static int ROOTPATH_SIZE = 11 - 1;
    public static final int ROOTPATH = alloc(11, 4);
    public static final int hdd_volume = alloc(HDRVFILE.SIZEOF, 4);
    public static final int hostdrv = alloc(HOSTDRV.SIZEOF, 4);
    public static int hostdrv_findhandle_currentindex = 0xffffffff;
    public static final int hostdrv_findhandles = alloc(1024 * HOSTDRV_FINDHANDLE.SIZEOF, 4);
    public static int hostdrv_writepos = 0;
    public static int hostdrv_findhandles_count = 0;
    public static final int intr_func = alloc(188, 4);
    public static int hostdrv_findhandles_add_flistidx = 0;

    public static final int fp_change_currdir = fn((Fn.V_I) Hostdrv::change_currdir);
    public static final int fp_close_file = fn((Fn.V_I) Hostdrv::close_file);
    public static final int fp_commit_file = fn((Fn.V_I) Hostdrv::commit_file);
    public static final int fp_create_file = fn((Fn.V_I) Hostdrv::create_file);
    public static final int fp_delete_file = fn((Fn.V_I) Hostdrv::delete_file);
    public static final int fp_do_redir = fn((Fn.V_I) Hostdrv::do_redir);
    public static final int fp_ext_openfile = fn((Fn.V_I) Hostdrv::ext_openfile);
    public static final int fp_fhdl_wr = fn((Fn.I_II) Hostdrv::fhdl_wr);
    public static final int fp_find_first = fn((Fn.V_I) Hostdrv::find_first);
    public static final int fp_find_next = fn((Fn.V_I) Hostdrv::find_next);
    public static final int fp_flist_wr = fn((Fn.I_II) Hostdrv::flist_wr);
    public static final int fp_get_diskspace = fn((Fn.V_I) Hostdrv::get_diskspace);
    public static final int fp_get_fileattr = fn((Fn.V_I) Hostdrv::get_fileattr);
    public static final int fp_hostdrv_intr = fn((Fn.V_II) Hostdrv::hostdrv_intr);
    public static final int fp_hostdrv_mount = fn((Fn.V_II) Hostdrv::hostdrv_mount);
    public static final int fp_hostdrv_setn = fn((Fn.V_II) Hostdrv::hostdrv_setn);
    public static final int fp_hostdrv_unmount = fn((Fn.V_II) Hostdrv::hostdrv_unmount);
    public static final int fp_inst_check = fn((Fn.V_I) Hostdrv::inst_check);
    public static final int fp_lock_file = fn((Fn.V_I) Hostdrv::lock_file);
    public static final int fp_make_dir = fn((Fn.V_I) Hostdrv::make_dir);
    public static final int fp_open_file = fn((Fn.V_I) Hostdrv::open_file);
    public static final int fp_read_file = fn((Fn.V_I) Hostdrv::read_file);
    public static final int fp_remove_dir = fn((Fn.V_I) Hostdrv::remove_dir);
    public static final int fp_rename_file = fn((Fn.V_I) Hostdrv::rename_file);
    public static final int fp_seek_fromend = fn((Fn.V_I) Hostdrv::seek_fromend);
    public static final int fp_set_fileattr = fn((Fn.V_I) Hostdrv::set_fileattr);
    public static final int fp_unknownfunc_2d = fn((Fn.V_I) Hostdrv::unknownfunc_2d);
    public static final int fp_unlock_file = fn((Fn.V_I) Hostdrv::unlock_file);
    public static final int fp_write_file = fn((Fn.V_I) Hostdrv::write_file);

    static final int s_0 = cstr("\\");
    static final int s_1 = cstr("???????????");
    static final int s_2 = cstr("\\\\HOSTDRV\\");
    static final int s_3 = cstr("ng");
    static final int s_4 = cstr("ok");
    static final int s_5 = cstr("A:\\");
    static final int s_6 = cstr("pok");

    /** initial values of the static data */
    public static void init_() {
        stz(ROOTPATH, "\\\\HOSTDRV\\");
        init8(hdd_volume + HDRVFILE.fcbname, '_', 'H', 'O', 'S', 'T', 'D', 'R', 'I', 'V', 'E', '_');
        st32(hdd_volume + HDRVFILE.attr, 0x08);
        init32(intr_func,
                fp_inst_check, fp_remove_dir, 0, fp_make_dir, 0, fp_change_currdir, fp_close_file, fp_commit_file, fp_read_file, fp_write_file, fp_lock_file, fp_unlock_file, fp_get_diskspace, 0, fp_set_fileattr, fp_get_fileattr,
                0, fp_rename_file, 0, fp_delete_file, 0, 0, fp_open_file, fp_create_file, 0, 0, 0, fp_find_first, fp_find_next, 0, fp_do_redir, 0,
                0, fp_seek_fromend, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, fp_unknownfunc_2d, fp_ext_openfile);
    }

    public static void hostdrv_findhandles_add(int flist, int flistpos) {
        // 仮想的なクラスタ番号
        int i = 0;
        if (flist == 0) {
            // 無効
            hostdrv_findhandle_currentindex = 0xffffffff;
            return;
        }
        for (i = 0; i < 1024; i++) {
            if (ld32(hostdrv_findhandles + i * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flist) == flist) {
                hostdrv_findhandle_currentindex = i;
                return;
            }
        }
        // 新規
        if (hostdrv_writepos == hostdrv_findhandle_currentindex) {
            // 現在使用中の場所は破棄できないのでずらす
            hostdrv_writepos = Integer.remainderUnsigned(hostdrv_writepos + 1, 1024);
        }
        if (ld32(hostdrv_findhandles + hostdrv_writepos * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flist) != 0) {
            Lstarray.listarray_destroy(ld32(hostdrv_findhandles + hostdrv_writepos * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flist));
            // ハンドル閉じる
            // カウント減らす
            hostdrv_findhandles_count--;
        }
        st32(hostdrv_findhandles + hostdrv_writepos * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flist, flist);
        st32(hostdrv_findhandles + hostdrv_writepos * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flistpos, flistpos);
        st16(hostdrv_findhandles + hostdrv_writepos * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flistidx, hostdrv_findhandles_add_flistidx);
        hostdrv_findhandles_add_flistidx = hostdrv_findhandles_add_flistidx + 1 & 0xffff;
        // 現在有効なハンドルにする
        hostdrv_findhandle_currentindex = hostdrv_writepos;
        // 次の書き込み位置を指定
        hostdrv_writepos = Integer.remainderUnsigned(hostdrv_writepos + 1, 1024);
        // カウント増やす
        hostdrv_findhandles_count++;
    }

    public static void hostdrv_findhandles_setcurrentbyflistidx(int flistidx) {
        int i = 0;
        // 仮想クラスタ番号から検索ハンドルを選択
        for (i = 0; i < 1024; i++) {
            if (ld32(hostdrv_findhandles + i * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flist) != 0 && ldu16(hostdrv_findhandles + i * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flistidx) == flistidx) {
                hostdrv_findhandle_currentindex = i;
                return;
            }
        }
        hostdrv_findhandle_currentindex = 0xffffffff;
    }

    public static int hostdrv_findhandles_getcurrent() {
        if (hostdrv_findhandle_currentindex == 0xffffffff) {
            return 0;
        }
        // 現在有効なハンドルを取得
        return hostdrv_findhandles + hostdrv_findhandle_currentindex * HOSTDRV_FINDHANDLE.SIZEOF;
    }

    public static void hostdrv_findhandles_close() {
        if (hostdrv_findhandle_currentindex == 0xffffffff) {
            return;
        }
        // 現在有効なハンドルを閉じる
        st32(hostdrv_findhandles + hostdrv_findhandle_currentindex * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flist, 0);
        st32(hostdrv_findhandles + hostdrv_findhandle_currentindex * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flistpos, 0);
        // カウント減らす
        hostdrv_findhandles_count--;
        if (hostdrv_findhandle_currentindex + 1 == hostdrv_writepos) {
            // この項目の次が書き込み位置になっていたとき、書き込み位置を戻して無駄に場所を使うのを避ける
            hostdrv_writepos = hostdrv_findhandle_currentindex;
            if (Integer.compareUnsigned(hostdrv_findhandles_count, 1) > 0) {
                // 更に手前のデータがない位置まで書き込み位置を戻して無駄に場所を使うのを避ける
                int i = 0;
                for (i = 0; i < 1024; i++) {
                    int tmpWritePos = Integer.remainderUnsigned(hostdrv_writepos + 1024 - 1, 1024);
                    if (ld32(hostdrv_findhandles + tmpWritePos * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flist) != 0) {
                        break;
                    }
                    hostdrv_writepos = tmpWritePos;
                }
            }
        }
        hostdrv_findhandle_currentindex = 0xffffffff;
    }

    public static void hostdrv_findhandles_clear() {
        int i = 0;
        for (i = 0; i < 1024; i++) {
            if (ld32(hostdrv_findhandles + i * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flist) != 0) {
                Lstarray.listarray_destroy(ld32(hostdrv_findhandles + i * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flist));
                // ハンドル閉じる
                st32(hostdrv_findhandles + i * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flist, 0);
                st32(hostdrv_findhandles + i * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flistpos, 0);
                st16(hostdrv_findhandles + i * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flistidx, 0);
            }
        }
        // カウント0にする
        hostdrv_findhandles_count = 0;
    }

    /**
     * ---- i/f
     */
    public static void succeed(int intrst) {
        st8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l, ldu8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l) & ~(1 << 0));
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ax, Hostdrvs_h.ERR_NOERROR);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ax + 1, Hostdrvs_h.ERR_NOERROR >> 8);
    }

    public static void fail(int intrst, int err_code) {
        st8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l, ldu8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l) | 1 << 0);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ax, err_code & 0xff);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ax + 1, err_code >> 8);
    }

    public static void fetch_if4dos() {
        final int fp = enter(16);
        int off = 0;
        int seg = 0;
        final int if4dos = fp + 0;
        off = Cpumem.memr_read16(0x0000, 0x0600 + 0);
        seg = Cpumem.memr_read16(0x0000, 0x0600 + 2);
        Cpumem.memr_reads(seg, off, if4dos, IF4DOS.SIZEOF);
        st8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no, ldu8(if4dos + IF4DOS.drive_no));
        st8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.dosver_major, ldu8(if4dos + IF4DOS.dosver_major));
        st8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.dosver_minor, ldu8(if4dos + IF4DOS.dosver_minor));
        st16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.sda_off, ldu8(if4dos + IF4DOS.sda_off) | ldu8(if4dos + IF4DOS.sda_off + 1) << 8);
        st16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.sda_seg, ldu8(if4dos + IF4DOS.sda_seg) | ldu8(if4dos + IF4DOS.sda_seg + 1) << 8);
        Libc.memset(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff, 0, HOSTDRV_HANDOFF.SIZEOF);
        if ((ldu8(if4dos + IF4DOS.handoff_sig) | ldu8(if4dos + IF4DOS.handoff_sig + 1) << 8 | ldu8(if4dos + IF4DOS.handoff_sig + 2) << 16 | ldu8(if4dos + IF4DOS.handoff_sig + 3) << 24) == 0x32583948) {
            st16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_off, ldu8(if4dos + IF4DOS.cds_off) | ldu8(if4dos + IF4DOS.cds_off + 1) << 8);
            st16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_seg, ldu8(if4dos + IF4DOS.cds_seg) | ldu8(if4dos + IF4DOS.cds_seg + 1) << 8);
            st32(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_size, ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.dosver_major) == 3 ? _CDS3.SIZEOF : _CDS4.SIZEOF);
            if (ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_seg) != 0 || ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_off) != 0) {
                st8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.valid, 1 == 1 ? 1 : 0);
            }
        }
        leave(fp + 16);
    }

    public static void fetch_intr_regs(int is) {
        Cpumem.memr_reads(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), is + _INTRST.r, _INTRST_anon.SIZEOF);
    }

    public static void store_intr_regs(int is) {
        Cpumem.memr_writes(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w), is + _INTRST.r, _INTRST_anon.SIZEOF);
    }

    public static void fetch_sda_currcds(int sc) {
        int off = 0;
        int seg = 0;
        if (ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.dosver_major) == 3) {
            Cpumem.memr_reads(ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.sda_seg), ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.sda_off), sc + _SDACDS.ver3 + _SDACDS_anon.sda, _SDA3.SIZEOF);
            off = ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.cdsptr + REALPTR.off) | ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.cdsptr + REALPTR.off + 1) << 8;
            seg = ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.cdsptr + REALPTR.seg) | ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.cdsptr + REALPTR.seg + 1) << 8;
            Cpumem.memr_reads(seg, off, sc + _SDACDS.ver3 + _SDACDS_anon.cds, _CDS3.SIZEOF);
        } else {
            Cpumem.memr_reads(ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.sda_seg), ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.sda_off), sc + _SDACDS.ver4 + _SDACDS_anon_2.sda, _SDA4.SIZEOF);
            off = ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.cdsptr + REALPTR.off) | ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.cdsptr + REALPTR.off + 1) << 8;
            seg = ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.cdsptr + REALPTR.seg) | ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.cdsptr + REALPTR.seg + 1) << 8;
            Cpumem.memr_reads(seg, off, sc + _SDACDS.ver4 + _SDACDS_anon_2.cds, _CDS4.SIZEOF);
        }
    }

    public static void store_sda_currcds(int sc) {
        int off = 0;
        int seg = 0;
        if (ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.dosver_major) == 3) {
            Cpumem.memr_writes(ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.sda_seg), ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.sda_off), sc + _SDACDS.ver3 + _SDACDS_anon.sda, _SDA3.SIZEOF);
            off = ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.cdsptr + REALPTR.off) | ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.cdsptr + REALPTR.off + 1) << 8;
            seg = ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.cdsptr + REALPTR.seg) | ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.cdsptr + REALPTR.seg + 1) << 8;
            Cpumem.memr_writes(seg, off, sc + _SDACDS.ver3 + _SDACDS_anon.cds, _CDS3.SIZEOF);
        } else {
            Cpumem.memr_writes(ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.sda_seg), ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.sda_off), sc + _SDACDS.ver4 + _SDACDS_anon_2.sda, _SDA4.SIZEOF);
            off = ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.cdsptr + REALPTR.off) | ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.cdsptr + REALPTR.off + 1) << 8;
            seg = ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.cdsptr + REALPTR.seg) | ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.cdsptr + REALPTR.seg + 1) << 8;
            Cpumem.memr_writes(seg, off, sc + _SDACDS.ver4 + _SDACDS_anon_2.cds, _CDS4.SIZEOF);
        }
    }

    public static void fetch_sft(int is, int sft) {
        int off = 0;
        int seg = 0;
        off = ldu8(is + _INTRST.r + _INTRST_anon.w + IF4INTR.di) | ldu8(is + _INTRST.r + _INTRST_anon.w + IF4INTR.di + 1) << 8;
        seg = ldu8(is + _INTRST.r + _INTRST_anon.w + IF4INTR.es) | ldu8(is + _INTRST.r + _INTRST_anon.w + IF4INTR.es + 1) << 8;
        Cpumem.memr_reads(seg, off, sft, _SFTREC.SIZEOF);
    }

    public static void store_sft(int is, int sft) {
        int off = 0;
        int seg = 0;
        off = ldu8(is + _INTRST.r + _INTRST_anon.w + IF4INTR.di) | ldu8(is + _INTRST.r + _INTRST_anon.w + IF4INTR.di + 1) << 8;
        seg = ldu8(is + _INTRST.r + _INTRST_anon.w + IF4INTR.es) | ldu8(is + _INTRST.r + _INTRST_anon.w + IF4INTR.es + 1) << 8;
        Cpumem.memr_writes(seg, off, sft, _SFTREC.SIZEOF);
    }

    public static void store_srch(int is) {
        int srchrec = 0;
        // SDA内のSRCHRECにセット
        srchrec = ld32(is + _INTRST.srchrec_ptr);
        st8(srchrec + _SRCHREC.drive_no, 0xc0 | ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no));
        Libc.memcpy(srchrec + _SRCHREC.srch_mask, ld32(is + _INTRST.fcbname_ptr), 11);
        st8(srchrec + _SRCHREC.attr_mask, ldu8(ld32(is + _INTRST.srch_attr_ptr)));
        st8(srchrec + _SRCHREC.dir_entry_no, 255);
        st8(srchrec + _SRCHREC.dir_entry_no + 1, 65535 >> 8);
        st8(srchrec + _SRCHREC.dir_sector, (hostdrv_findhandle_currentindex == 0xffffffff ? 0xffff : ldu16(hostdrv_findhandles + hostdrv_findhandle_currentindex * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flistidx)) & 0xff);
        st8(srchrec + _SRCHREC.dir_sector + 1, (hostdrv_findhandle_currentindex == 0xffffffff ? 0xffff : ldu16(hostdrv_findhandles + hostdrv_findhandle_currentindex * HOSTDRV_FINDHANDLE.SIZEOF + HOSTDRV_FINDHANDLE.flistidx)) >> 8);
    }

    public static void store_dir(int is, int phdf) {
        int dirrec = 0;
        int attr = 0;
        int reg = 0;
        // SDA内のDIRRECにセット
        dirrec = ld32(is + _INTRST.dirrec_ptr);
        Libc.memcpy(dirrec + _DIRREC.file_name, phdf + HDRVFILE.fcbname, 11);
        attr = ld32(phdf + HDRVFILE.attr) & 0x3f;
        if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_WRITE) == 0) {
            attr = attr | 0x01;
        }
        st8(dirrec + _DIRREC.file_attr, attr);
        reg = 0;
        if ((ld32(phdf + HDRVFILE.caps) & Dosio_h.FLICAPS_TIME) != 0) {
            reg = reg | (ldu8(phdf + HDRVFILE.time + DOSTIME.hour) & 0x1f) << 11;
            reg = reg | (ldu8(phdf + HDRVFILE.time + DOSTIME.minute) & 0x3f) << 5;
            reg = reg | (ldu8(phdf + HDRVFILE.time + DOSTIME.second) & 0x3e) >> 1;
        }
        st8(dirrec + _DIRREC.file_time, reg & 0xff);
        st8(dirrec + _DIRREC.file_time + 1, reg >> 8);
        reg = 0;
        if ((ld32(phdf + HDRVFILE.caps) & Dosio_h.FLICAPS_DATE) != 0) {
            reg = reg | (ldu16(phdf + HDRVFILE.date + DOSDATE.year) - 1980 & 0x7f) << 9;
            reg = reg | (ldu8(phdf + HDRVFILE.date + DOSDATE.month) & 0x0f) << 5;
            reg = reg | ldu8(phdf + HDRVFILE.date + DOSDATE.day) & 0x1f;
        }
        st8(dirrec + _DIRREC.file_date, reg & 0xff);
        st8(dirrec + _DIRREC.file_date + 1, reg >> 8);
        st8(dirrec + _DIRREC.start_sector, 255);
        st8(dirrec + _DIRREC.start_sector + 1, 65535 >> 8);
        st8(dirrec + _DIRREC.file_size, ld32(phdf + HDRVFILE.size) & 0xff);
        st8(dirrec + _DIRREC.file_size + 1, ld32(phdf + HDRVFILE.size) >>> 8 & 0xff);
        st8(dirrec + _DIRREC.file_size + 2, ld32(phdf + HDRVFILE.size) >>> 16 & 0xff);
        st8(dirrec + _DIRREC.file_size + 3, ld32(phdf + HDRVFILE.size) >>> 24);
    }

    public static void fill_sft(int is, int sft, int num, int phdf) {
        int attr = 0;
        int reg = 0;
        attr = ld32(phdf + HDRVFILE.attr) & 0xff;
        if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_WRITE) == 0) {
            attr = attr | 0x01;
        }
        st8(sft + _SFTREC.file_attr, attr);
        st8(sft + _SFTREC.start_sector, num & 0xffff & 0xff);
        st8(sft + _SFTREC.start_sector + 1, (num & 0xffff) >> 8);
        reg = 0;
        if ((ld32(phdf + HDRVFILE.caps) & Dosio_h.FLICAPS_TIME) != 0) {
            reg = reg | (ldu8(phdf + HDRVFILE.time + DOSTIME.hour) & 0x1f) << 11;
            reg = reg | (ldu8(phdf + HDRVFILE.time + DOSTIME.minute) & 0x3f) << 5;
            reg = reg | (ldu8(phdf + HDRVFILE.time + DOSTIME.second) & 0x3e) >> 1;
        }
        st8(sft + _SFTREC.file_time, reg & 0xff);
        st8(sft + _SFTREC.file_time + 1, reg >> 8);
        reg = 0;
        if ((ld32(phdf + HDRVFILE.caps) & Dosio_h.FLICAPS_DATE) != 0) {
            reg = reg | (ldu16(phdf + HDRVFILE.date + DOSDATE.year) - 1980 & 0x7f) << 9;
            reg = reg | (ldu8(phdf + HDRVFILE.date + DOSDATE.month) & 0x0f) << 5;
            reg = reg | ldu8(phdf + HDRVFILE.date + DOSDATE.day) & 0x1f;
        }
        st8(sft + _SFTREC.file_date, reg & 0xff);
        st8(sft + _SFTREC.file_date + 1, reg >> 8);
        st8(sft + _SFTREC.file_size, ld32(phdf + HDRVFILE.size) & 0xff);
        st8(sft + _SFTREC.file_size + 1, ld32(phdf + HDRVFILE.size) >>> 8 & 0xff);
        st8(sft + _SFTREC.file_size + 2, ld32(phdf + HDRVFILE.size) >>> 16 & 0xff);
        st8(sft + _SFTREC.file_size + 3, ld32(phdf + HDRVFILE.size) >>> 24);
        st8(sft + _SFTREC.dir_sector, 255);
        st8(sft + _SFTREC.dir_sector + 1, 65535 >> 8);
        st8(sft + _SFTREC.dir_entry_no, 255);
        Libc.memcpy(sft + _SFTREC.file_name, ld32(is + _INTRST.fcbname_ptr), 11);
    }

    public static void init_sft(int sft) {
        if ((ldu8(sft + _SFTREC.open_mode + 1) & 0x80) != 0) {
            // fcb mode
            st8(sft + _SFTREC.open_mode, ldu8(sft + _SFTREC.open_mode) | 0xf0);
        } else {
            st8(sft + _SFTREC.open_mode, ldu8(sft + _SFTREC.open_mode) & 0x0f);
        }
        st8(sft + _SFTREC.dev_info_word, 0x40 | ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no));
        st8(sft + _SFTREC.dev_info_word + 1, 0x80);
        st8(sft + _SFTREC.dev_drvr_ptr, 0);
        st8(sft + _SFTREC.dev_drvr_ptr + 1, 0 >> 8);
        st8(sft + _SFTREC.dev_drvr_ptr + 2, 0 >> 16);
        st8(sft + _SFTREC.dev_drvr_ptr + 3, 0 >> 24);
        st8(sft + _SFTREC.file_pos, 0);
        st8(sft + _SFTREC.file_pos + 1, 0 >> 8);
        st8(sft + _SFTREC.file_pos + 2, 0 >> 16);
        st8(sft + _SFTREC.file_pos + 3, 0 >> 24);
        st8(sft + _SFTREC.rel_sector, 255);
        st8(sft + _SFTREC.rel_sector + 1, 65535 >> 8);
        st8(sft + _SFTREC.abs_sector, 255);
        st8(sft + _SFTREC.abs_sector + 1, 65535 >> 8);
        if ((ldu8(sft + _SFTREC.open_mode + 1) & 0x80) != 0) {
            // fcb mode
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 0);
        }
    }

    /**
     * SFT に格納された DOS 日時をホストファイルへ反映
     * DOS の COPY などはコピー元の日時をコピー先 SFT へ設定してから
     * commit/close を行うため、この値を書き戻す必要がある。
     */
    public static int hostdrv_set_file_datetime(int fh, int sft) {
        final int fp = enter(16);
        int datestamp = 0;
        int timestamp = 0;
        final int date = fp + 0;
        final int time = fp + 4;
        datestamp = ldu8(sft + _SFTREC.file_date) | ldu8(sft + _SFTREC.file_date + 1) << 8;
        timestamp = ldu8(sft + _SFTREC.file_time) | ldu8(sft + _SFTREC.file_time + 1) << 8;
        if (datestamp == 0) {
            leave(fp + 16);
            return Common_h.SUCCESS;
        }
        st16(date + DOSDATE.year, 1980 + (datestamp >> 9 & 0x7f));
        st8(date + DOSDATE.month, datestamp >> 5 & 0x0f);
        st8(date + DOSDATE.day, datestamp & 0x1f);
        st8(time + DOSTIME.hour, timestamp >> 11 & 0x1f);
        st8(time + DOSTIME.minute, timestamp >> 5 & 0x3f);
        st8(time + DOSTIME.second, (timestamp & 0x1f) << 1);
        return leave(fp + 16, Dosio.file_setdatetime(fh, date, time) == 0 ? Common_h.SUCCESS : Common_h.FAILURE);
    }

    public static int is_wildcards(int path) {
        int i = 0;
        for (i = 0; i < 11; i++) {
            if (lds8(path + i) == '?') {
                return 1 == 1 ? 1 : 0;
            }
        }
        return 1 == 0 ? 1 : 0;
    }

    /**
     * ぽいんた初期化
     */
    public static void setup_ptrs(int is, int sc) {
        int rootpath = 0;
        int off = 0;
        if (ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.dosver_major) == 3) {
            st32(is + _INTRST.fcbname_ptr, sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.fcb_name);
            st32(is + _INTRST.filename_ptr, sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.file_name + ROOTPATH_SIZE - 1);
            st32(is + _INTRST.fcbname_ptr_2, sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.fcb_name_2);
            st32(is + _INTRST.filename_ptr_2, sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.file_name_2 + ROOTPATH_SIZE - 1);
            st32(is + _INTRST.srchrec_ptr, sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.srchrec);
            st32(is + _INTRST.dirrec_ptr, sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.dirrec);
            st32(is + _INTRST.srchrec_ptr_2, sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.rename_srchrec);
            st32(is + _INTRST.dirrec_ptr_2, sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.rename_dirrec);
            st32(is + _INTRST.srch_attr_ptr, sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.srch_attr);
            rootpath = sc + _SDACDS.ver3 + _SDACDS_anon.cds + _CDS3.current_path;
            off = ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.cds + _CDS3.root_ofs) | ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.cds + _CDS3.root_ofs + 1) << 8;
            st32(is + _INTRST.root_path, rootpath);
            st32(is + _INTRST.current_path, rootpath + off);
        } else {
            st32(is + _INTRST.fcbname_ptr, sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.fcb_name);
            st32(is + _INTRST.filename_ptr, sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.file_name + ROOTPATH_SIZE - 1);
            st32(is + _INTRST.fcbname_ptr_2, sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.fcb_name_2);
            st32(is + _INTRST.filename_ptr_2, sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.file_name_2 + ROOTPATH_SIZE - 1);
            st32(is + _INTRST.srchrec_ptr, sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.srchrec);
            st32(is + _INTRST.dirrec_ptr, sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.dirrec);
            st32(is + _INTRST.srchrec_ptr_2, sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.rename_srchrec);
            st32(is + _INTRST.dirrec_ptr_2, sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.rename_dirrec);
            st32(is + _INTRST.srch_attr_ptr, sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.srch_attr);
            rootpath = sc + _SDACDS.ver4 + _SDACDS_anon_2.cds + _CDS4.current_path;
            off = ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.cds + _CDS4.root_ofs) | ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.cds + _CDS4.root_ofs + 1) << 8;
            st32(is + _INTRST.root_path, rootpath);
            st32(is + _INTRST.current_path, rootpath + off);
        }
    }

    public static int pathishostdrv(int is, int sc) {
        fetch_sda_currcds(sc);
        setup_ptrs(is, sc);
        if (Libc.memcmp(ld32(is + _INTRST.root_path), ROOTPATH, ROOTPATH_SIZE) != 0) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            // chain
            return Common_h.FAILURE;
        }
        if (ldu8(is + _INTRST.is_chardev) != 0) {
            fail(is, Hostdrvs_h.ERR_ACCESSDENIED);
            return Common_h.FAILURE;
        }
        return Common_h.SUCCESS;
    }

    public static int read_data(int num, int pos, int size, int seg, int off) {
        final int fp = enter(1024);
        int hdf = 0;
        int fh = 0;
        final int work = fp + 0;
        int r = 0;
        hdf = Lstarray.listarray_getitem(ld32(hostdrv + HOSTDRV.fhdl), num);
        if (hdf == 0 || ld32(hdf + _HDRVHANDLE.hdl) == 0) {
            leave(fp + 1024);
            return Common_h.FAILURE;
        }
        fh = ld32(hdf + _HDRVHANDLE.hdl);
        if (Dosio.file_seek(fh, (long) pos, 0) != (long) pos) {
            leave(fp + 1024);
            return Common_h.FAILURE;
        }
        while (size != 0) {
            r = Integer.compareUnsigned(size, 1024) < 0 ? size : 1024;
            if (Dosio.file_read(fh, work, r) != r) {
                leave(fp + 1024);
                return Common_h.FAILURE;
            }
            Cpumem.memr_writes(seg, off, work, r);
            off += r;
            size -= r;
        }
        leave(fp + 1024);
        return Common_h.SUCCESS;
    }

    public static int write_data(int num, int pos, int size, int seg, int off) {
        final int fp = enter(1024);
        int hdf = 0;
        int fh = 0;
        final int work = fp + 0;
        int r = 0;
        hdf = Lstarray.listarray_getitem(ld32(hostdrv + HOSTDRV.fhdl), num);
        if (hdf == 0 || ld32(hdf + _HDRVHANDLE.hdl) == 0) {
            leave(fp + 1024);
            return Common_h.FAILURE;
        }
        fh = ld32(hdf + _HDRVHANDLE.hdl);
        if (Dosio.file_seek(fh, (long) pos, 0) != (long) pos) {
            leave(fp + 1024);
            return Common_h.FAILURE;
        }
        if (size == 0) {
            Dosio.file_write(fh, work, 0);
        } else {
            do {
                r = Integer.compareUnsigned(size, 1024) < 0 ? size : 1024;
                Cpumem.memr_reads(seg, off, work, r);
                if (Dosio.file_write(fh, work, r) != r) {
                    leave(fp + 1024);
                    return Common_h.FAILURE;
                }
                off += r;
                size -= r;
            } while (size != 0);
        }
        leave(fp + 1024);
        return Common_h.SUCCESS;
    }

    public static int find_file(int is) {
        int hdl = 0;
        hdl = Lstarray.listarray_getitem(ld32(hostdrv + HOSTDRV.flist), ld32(hostdrv + HOSTDRV.stat + HOSTDRV_anon.flistpos));
        if (hdl != 0) {
            store_srch(is);
            store_dir(is, hdl + _HDRVLST.file);
            st32(hostdrv + HOSTDRV.stat + HOSTDRV_anon.flistpos, ld32(hostdrv + HOSTDRV.stat + HOSTDRV_anon.flistpos) + 1);
            return Common_h.SUCCESS;
        } else {
            Lstarray.listarray_destroy(ld32(hostdrv + HOSTDRV.flist));
            st32(hostdrv + HOSTDRV.flist, 0);
            return Common_h.FAILURE;
        }
    }

    /**
     * cmd in int2f11
     * 00
     */
    public static void inst_check(int intrst) {
        st8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l, ldu8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l) & ~(1 << 0));
        st8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.al, 0xff);
    }

    /**
     * 01
     */
    public static void remove_dir(int intrst) {
        final int fp = enter(5040);
        final int sc = fp + 0;
        int nResult = 0;
        final int hdp = fp + 912;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 5040);
            return;
        }
        nResult = Hostdrvs_h.ERR_NOERROR;
        do {
            if (is_wildcards(ld32(intrst + _INTRST.fcbname_ptr)) != 0) {
                nResult = Hostdrvs_h.ERR_PATHNOTFOUND;
                break;
            }
            if (Hostdrvs.hostdrvs_getrealpath(hdp, ld32(intrst + _INTRST.filename_ptr)) != Hostdrvs_h.ERR_NOERROR) {
                nResult = Hostdrvs_h.ERR_PATHNOTFOUND;
                break;
            }
            if ((ld32(hdp + HDRVPATH.file + HDRVFILE.attr) & 0x10) == 0 || Hostdrvs.hostdrvs_isroot(hdp) != 0) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_DELETE) == 0) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            if (Dosio.file_dirdelete(hdp + HDRVPATH.szPath) != 0) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            Hostdrvs.hostdrvs_invalidateshortnamecache();
            succeed(intrst);
            leave(fp + 5040);
            return;
        } while (false);
        fail(intrst, nResult & 0xffff);
        leave(fp + 5040);
    }

    /**
     * 03
     */
    public static void make_dir(int intrst) {
        final int fp = enter(5040);
        final int sc = fp + 0;
        int nResult = 0;
        final int hdp = fp + 912;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 5040);
            return;
        }
        nResult = Hostdrvs_h.ERR_NOERROR;
        do {
            if (is_wildcards(ld32(intrst + _INTRST.fcbname_ptr)) != 0) {
                nResult = Hostdrvs_h.ERR_PATHNOTFOUND;
                break;
            }
            nResult = Hostdrvs.hostdrvs_getrealpath(hdp, ld32(intrst + _INTRST.filename_ptr));
            if (nResult == Hostdrvs_h.ERR_NOERROR) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            } else if (nResult != Hostdrvs_h.ERR_FILENOTFOUND) {
                break;
            }
            if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_WRITE) == 0) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            if (Dosio.file_dircreate(hdp + HDRVPATH.szPath) != 0) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            Hostdrvs.hostdrvs_invalidateshortnamecache();
            nResult = Hostdrvs_h.ERR_NOERROR;
        } while (false);
        if (nResult == Hostdrvs_h.ERR_NOERROR) {
            succeed(intrst);
        } else {
            fail(intrst, nResult & 0xffff);
        }
        leave(fp + 5040);
    }

    /**
     * 05
     */
    public static void change_currdir(int intrst) {
        final int fp = enter(5040);
        final int sc = fp + 0;
        int ptr = 0;
        final int hdp = fp + 912;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 5040);
            return;
        }
        ptr = ld32(intrst + _INTRST.filename_ptr);
        if (lds8(ptr) == 0 || lds8(ptr) == '\\' && lds8(ptr + 1) == 0) {
            // るーと
            Libc.strcpy(ld32(intrst + _INTRST.filename_ptr), s_0);
            Libc.strcpy(ld32(intrst + _INTRST.current_path), ld32(intrst + _INTRST.filename_ptr));
            store_sda_currcds(sc);
            succeed(intrst);
            leave(fp + 5040);
            return;
        }
        if (Integer.compareUnsigned(Libc.strlen(ld32(intrst + _INTRST.filename_ptr)), 67 - ROOTPATH_SIZE) >= 0 || is_wildcards(ld32(intrst + _INTRST.fcbname_ptr)) != (1 == 0 ? 1 : 0) || Hostdrvs.hostdrvs_getrealpath(hdp, ptr) != Hostdrvs_h.ERR_NOERROR || lds8(hdp + HDRVPATH.file + HDRVFILE.fcbname) == ' ' || (ld32(hdp + HDRVPATH.file + HDRVFILE.attr) & 0x10) == 0) {
            fail(intrst, Hostdrvs_h.ERR_PATHNOTFOUND);
            leave(fp + 5040);
            return;
        }
        Libc.strcpy(ld32(intrst + _INTRST.current_path), ld32(intrst + _INTRST.filename_ptr));
        store_sda_currcds(sc);
        succeed(intrst);
        leave(fp + 5040);
    }

    /**
     * 06
     */
    public static void close_file(int intrst) {
        final int fp = enter(960);
        final int sc = fp + 0;
        final int sft = fp + 912;
        int handle_count = 0;
        int start_sector = 0;
        int hdf = 0;
        int datetime_result = 0;
        fetch_sda_currcds(sc);
        fetch_sft(intrst, sft);
        setup_ptrs(intrst, sc);
        datetime_result = Common_h.SUCCESS;
        if ((ldu8(sft + _SFTREC.dev_info_word) & 0x3f) != ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            // chain
            leave(fp + 960);
            return;
        }
        handle_count = ldu8(sft + _SFTREC.handle_count) | ldu8(sft + _SFTREC.handle_count + 1) << 8;
        if (handle_count != 0) {
            handle_count = handle_count - 1 & 0xffff;
        }
        if (handle_count == 0) {
            start_sector = ldu8(sft + _SFTREC.start_sector) | ldu8(sft + _SFTREC.start_sector + 1) << 8;
            hdf = Lstarray.listarray_getitem(ld32(hostdrv + HOSTDRV.fhdl), start_sector);
            if (hdf != 0) {
                if (ld32(hdf + _HDRVHANDLE.hdl) != 0) {
                    if ((ld32(hdf + _HDRVHANDLE.mode) & Hostdrv_h.HDFMODE_WRITE) != 0) {
                        datetime_result = hostdrv_set_file_datetime(ld32(hdf + _HDRVHANDLE.hdl), sft);
                    }
                    Dosio.file_close(ld32(hdf + _HDRVHANDLE.hdl));
                }
                st32(hdf + _HDRVHANDLE.hdl, 0);
                st8(hdf + _HDRVHANDLE.path, 0);
            }
        }
        st8(sft + _SFTREC.handle_count, handle_count & 0xff);
        st8(sft + _SFTREC.handle_count + 1, handle_count >> 8);
        store_sft(intrst, sft);
        if (datetime_result == Common_h.SUCCESS) {
            succeed(intrst);
        } else {
            fail(intrst, Hostdrvs_h.ERR_ACCESSDENIED);
        }
        leave(fp + 960);
    }

    /**
     * 07
     */
    public static void commit_file(int intrst) {
        final int fp = enter(960);
        final int sc = fp + 0;
        final int sft = fp + 912;
        int start_sector = 0;
        int hdf = 0;
        fetch_sda_currcds(sc);
        fetch_sft(intrst, sft);
        if ((ldu8(sft + _SFTREC.dev_info_word) & 0x3f) != ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            // chain
            leave(fp + 960);
            return;
        }
        // 日付を直す
        start_sector = ldu8(sft + _SFTREC.start_sector) | ldu8(sft + _SFTREC.start_sector + 1) << 8;
        hdf = Lstarray.listarray_getitem(ld32(hostdrv + HOSTDRV.fhdl), start_sector);
        if (hdf != 0 && ld32(hdf + _HDRVHANDLE.hdl) != 0 && (ld32(hdf + _HDRVHANDLE.mode) & Hostdrv_h.HDFMODE_WRITE) != 0) {
            if (hostdrv_set_file_datetime(ld32(hdf + _HDRVHANDLE.hdl), sft) != Common_h.SUCCESS) {
                fail(intrst, Hostdrvs_h.ERR_ACCESSDENIED);
                leave(fp + 960);
                return;
            }
        }
        succeed(intrst);
        leave(fp + 960);
    }

    /**
     * 08
     */
    public static void read_file(int intrst) {
        final int fp = enter(960);
        final int sc = fp + 0;
        final int sft = fp + 912;
        int cx = 0;
        int file_size = 0;
        int file_pos = 0;
        fetch_sda_currcds(sc);
        fetch_sft(intrst, sft);
        setup_ptrs(intrst, sc);
        if ((ldu8(sft + _SFTREC.dev_info_word) & 0x3f) != ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            // chain
            leave(fp + 960);
            return;
        }
        if ((ldu8(sft + _SFTREC.open_mode) & 1) != 0) {
            fail(intrst, Hostdrvs_h.ERR_ACCESSDENIED);
            leave(fp + 960);
            return;
        }
        cx = ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx) | ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx + 1) << 8;
        file_size = ldu8(sft + _SFTREC.file_size) | ldu8(sft + _SFTREC.file_size + 1) << 8 | ldu8(sft + _SFTREC.file_size + 2) << 16 | ldu8(sft + _SFTREC.file_size + 3) << 24;
        file_pos = ldu8(sft + _SFTREC.file_pos) | ldu8(sft + _SFTREC.file_pos + 1) << 8 | ldu8(sft + _SFTREC.file_pos + 2) << 16 | ldu8(sft + _SFTREC.file_pos + 3) << 24;
        if (Integer.compareUnsigned(cx, file_size - file_pos) > 0) {
            cx = file_size - file_pos & 0xffff;
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx, cx & 0xff);
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx + 1, cx >> 8);
        }
        if (cx == 0) {
            succeed(intrst);
            leave(fp + 960);
            return;
        }
        if (read_data(ldu8(sft + _SFTREC.start_sector) | ldu8(sft + _SFTREC.start_sector + 1) << 8, file_pos, cx, ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.seg) | ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.seg + 1) << 8, ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.off) | ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.off + 1) << 8) != Common_h.SUCCESS) {
            fail(intrst, Hostdrvs_h.ERR_READFAULT);
            leave(fp + 960);
            return;
        }
        file_pos += cx;
        st8(sft + _SFTREC.file_pos, file_pos & 0xff);
        st8(sft + _SFTREC.file_pos + 1, file_pos >>> 8 & 0xff);
        st8(sft + _SFTREC.file_pos + 2, file_pos >>> 16 & 0xff);
        st8(sft + _SFTREC.file_pos + 3, file_pos >>> 24);
        store_sft(intrst, sft);
        // store_sda_currcds(&sc);						// ver0.74 Yui / sdaは変更無し
        succeed(intrst);
        leave(fp + 960);
    }

    /**
     * 09
     */
    public static void write_file(int intrst) {
        final int fp = enter(960);
        final int sc = fp + 0;
        final int sft = fp + 912;
        int cx = 0;
        int file_size = 0;
        int file_pos = 0;
        fetch_sda_currcds(sc);
        fetch_sft(intrst, sft);
        setup_ptrs(intrst, sc);
        if ((ldu8(sft + _SFTREC.dev_info_word) & 0x3f) != ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            // chain
            leave(fp + 960);
            return;
        }
        if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_WRITE) == 0 || (ldu8(sft + _SFTREC.open_mode) & 3) == 0) {
            // read only
            fail(intrst, Hostdrvs_h.ERR_ACCESSDENIED);
            leave(fp + 960);
            return;
        }
        cx = ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx) | ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx + 1) << 8;
        file_size = ldu8(sft + _SFTREC.file_size) | ldu8(sft + _SFTREC.file_size + 1) << 8 | ldu8(sft + _SFTREC.file_size + 2) << 16 | ldu8(sft + _SFTREC.file_size + 3) << 24;
        file_pos = ldu8(sft + _SFTREC.file_pos) | ldu8(sft + _SFTREC.file_pos + 1) << 8 | ldu8(sft + _SFTREC.file_pos + 2) << 16 | ldu8(sft + _SFTREC.file_pos + 3) << 24;
        if (write_data(ldu8(sft + _SFTREC.start_sector) | ldu8(sft + _SFTREC.start_sector + 1) << 8, file_pos, cx, ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.seg) | ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.seg + 1) << 8, ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.off) | ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.off + 1) << 8) != Common_h.SUCCESS) {
            fail(intrst, Hostdrvs_h.ERR_WRITEFAULT);
            leave(fp + 960);
            return;
        }
        if (cx != 0) {
            file_pos += cx;
            if (Integer.compareUnsigned(file_size, file_pos) < 0) {
                file_size = file_pos;
            }
        } else {
            file_size = file_pos;
        }
        st8(sft + _SFTREC.file_size, file_size & 0xff);
        st8(sft + _SFTREC.file_size + 1, file_size >>> 8 & 0xff);
        st8(sft + _SFTREC.file_size + 2, file_size >>> 16 & 0xff);
        st8(sft + _SFTREC.file_size + 3, file_size >>> 24);
        st8(sft + _SFTREC.file_pos, file_pos & 0xff);
        st8(sft + _SFTREC.file_pos + 1, file_pos >>> 8 & 0xff);
        st8(sft + _SFTREC.file_pos + 2, file_pos >>> 16 & 0xff);
        st8(sft + _SFTREC.file_pos + 3, file_pos >>> 24);
        store_sft(intrst, sft);
        succeed(intrst);
        leave(fp + 960);
    }

    /**
     * 0A
     */
    public static void lock_file(int intrst) {
        final int fp = enter(960);
        final int sc = fp + 0;
        final int sft = fp + 912;
        fetch_sda_currcds(sc);
        fetch_sft(intrst, sft);
        if ((ldu8(sft + _SFTREC.dev_info_word) & 0x3f) != ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            // chain
            leave(fp + 960);
            return;
        }
        // 未実装
        leave(fp + 960);
    }

    /**
     * 0B
     */
    public static void unlock_file(int intrst) {
        final int fp = enter(960);
        final int sc = fp + 0;
        final int sft = fp + 912;
        fetch_sda_currcds(sc);
        fetch_sft(intrst, sft);
        if ((ldu8(sft + _SFTREC.dev_info_word) & 0x3f) != ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            // chain
            leave(fp + 960);
            return;
        }
        // 未実装
        leave(fp + 960);
    }

    /**
     * 0C
     */
    public static void get_diskspace(int intrst) {
        final int fp = enter(912);
        final int sc = fp + 0;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 912);
            return;
        }
        st8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l, ldu8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l) & ~(1 << 0));
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ax, 64);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ax + 1, 0xf840 >> 8);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.bx, 0);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.bx + 1, 0x8000 >> 8);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx, 0);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx + 1, 0x0200 >> 8);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.dx, 0);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.dx + 1, 0x8000 >> 8);
        leave(fp + 912);
    }

    /**
     * 0E
     */
    public static void set_fileattr(int intrst) {
        final int fp = enter(5040);
        final int sc = fp + 0;
        final int hdp = fp + 912;
        int attr = 0;
        int hostattr = 0;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 5040);
            return;
        }
        if (is_wildcards(ld32(intrst + _INTRST.fcbname_ptr)) != 0 || Hostdrvs.hostdrvs_getrealpath(hdp, ld32(intrst + _INTRST.filename_ptr)) != Hostdrvs_h.ERR_NOERROR) {
            fail(intrst, Hostdrvs_h.ERR_FILENOTFOUND);
            leave(fp + 5040);
            return;
        }
        if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_WRITE) == 0) {
            fail(intrst, Hostdrvs_h.ERR_ACCESSDENIED);
            leave(fp + 5040);
            return;
        }
        attr = Cpumem.memr_read16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + IF4INTR.SIZEOF) & 0x37;
        hostattr = Dosio.file_attr(hdp + HDRVPATH.szPath);
        succeed(intrst);
        leave(fp + 5040);
    }

    /**
     * 0F
     */
    public static void get_fileattr(int intrst) {
        final int fp = enter(5056);
        final int sc = fp + 0;
        final int hdp = fp + 912;
        int ax = 0;
        int fh = 0;
        int isRoot = 0;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 5056);
            return;
        }
        isRoot = lds8(ld32(intrst + _INTRST.filename_ptr)) == 0 || lds8(ld32(intrst + _INTRST.filename_ptr)) == '/' && lds8(ld32(intrst + _INTRST.filename_ptr) + 1) == 0 ? 1 : 0;
        if (isRoot == 0 && (Libc.strcmp(ld32(intrst + _INTRST.fcbname_ptr), s_1) != 0 || lds8(ld32(intrst + _INTRST.filename_ptr)) != 0)) {
            // XXX: Win用特例
            if (is_wildcards(ld32(intrst + _INTRST.fcbname_ptr)) != 0 || Hostdrvs.hostdrvs_getrealpath(hdp, ld32(intrst + _INTRST.filename_ptr)) != Hostdrvs_h.ERR_NOERROR) {
                fail(intrst, Hostdrvs_h.ERR_FILENOTFOUND);
                leave(fp + 5056);
                return;
            }
        } else {
            if (Hostdrvs.hostdrvs_getrealpath(hdp, ld32(intrst + _INTRST.filename_ptr)) != Hostdrvs_h.ERR_NOERROR) {
                fail(intrst, Hostdrvs_h.ERR_FILENOTFOUND);
                leave(fp + 5056);
                return;
            }
        }
        ax = ld32(hdp + HDRVPATH.file + HDRVFILE.attr) & 0x37;
        if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_WRITE) == 0) {
            ax = ax | 0x01;
        }
        st8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l, ldu8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l) & ~(1 << 0));
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ax, ax & 0xff);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ax + 1, ax >> 8);
        fh = Dosio.file_open(hdp + HDRVPATH.szPath);
        if (fh != 0) {
            final int date = fp + 5040;
            final int time = fp + 5044;
            int datestamp = 0;
            int timestamp = 0;
            int size = (int) Dosio.file_getsize(fh);
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.bx, size >>> 16 & 0xff);
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.bx + 1, size >>> 16 >> 8);
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.di, size & 0xffff & 0xff);
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.di + 1, (size & 0xffff) >> 8);
            Dosio.file_getdatetime(fh, date, time);
            datestamp = ((ldu16(date + DOSDATE.year) - 1980 & 0xffff) << 9 | ldu8(date + DOSDATE.month) << 5 | ldu8(date + DOSDATE.day)) & 0xffff;
            timestamp = (ldu8(time + DOSTIME.hour) << 11 | ldu8(time + DOSTIME.minute) << 5 | ldu8(time + DOSTIME.second) / 2) & 0xffff;
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.dx, datestamp & 0xff);
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.dx + 1, datestamp >> 8);
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx, timestamp & 0xff);
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx + 1, timestamp >> 8);
            Dosio.file_close(fh);
        }
        leave(fp + 5056);
    }

    /**
     * 11
     */
    public static void rename_file(int intrst) {
        final int fp = enter(17440);
        final int sc = fp + 0;
        int nResult = 0;
        final int hdp1 = fp + 912;
        final int fcbname1 = fp + 5040;
        final int hdp2 = fp + 5052;
        final int fcbname2 = fp + 9180;
        int lst = 0;
        int nIndex = 0;
        int phdl = 0;
        final int szPath = fp + 9192;
        final int hdp = fp + 13288;
        int i = 0;
        final int fcbname = fp + 17416;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 17440);
            return;
        }
        nResult = Hostdrvs_h.ERR_NOERROR;
        lst = 0;
        do {
            nResult = Hostdrvs.hostdrvs_getrealdir(hdp1, fcbname1, ld32(intrst + _INTRST.filename_ptr));
            if (nResult != Hostdrvs_h.ERR_NOERROR) {
                break;
            }
            nResult = Hostdrvs.hostdrvs_getrealdir(hdp2, fcbname2, ld32(intrst + _INTRST.filename_ptr_2));
            if (nResult != Hostdrvs_h.ERR_NOERROR) {
                break;
            }
            lst = Hostdrvs.hostdrvs_getpathlist(hdp1, fcbname1, 0x37);
            if (lst == 0) {
                nResult = Hostdrvs_h.ERR_FILENOTFOUND;
                break;
            }
            if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_DELETE) == 0) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            nIndex = 0;
            while (true) {
                phdl = Lstarray.listarray_getitem(lst, nIndex++);
                if (phdl == 0) {
                    break;
                }
                // .と..は不正
                if (lds8(phdl + _HDRVLST.szFilename) == '.' && lds8(phdl + _HDRVLST.szFilename + 1) == 0 || lds8(phdl + _HDRVLST.szFilename) == '.' && lds8(phdl + _HDRVLST.szFilename + 1) == '.' && lds8(phdl + _HDRVLST.szFilename + 2) == 0) {
                    nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                    break;
                }
                Milstr.milutf8_ncpy(szPath, hdp1 + HDRVPATH.szPath, 4096 / 1);
                Dosio.file_setseparator(szPath, 4096 / 1);
                Dosio.file_catname(szPath, phdl + _HDRVLST.szFilename, 4096 / 1);
                copy(hdp, hdp2, HDRVPATH.SIZEOF);
                for (i = 0; Integer.compareUnsigned(i, 11) < 0; i++) {
                    st8(fcbname + i, lds8(fcbname2 + i) != '?' ? lds8(fcbname2 + i) : lds8(phdl + _HDRVLST.file + HDRVFILE.fcbname + i));
                }
                if (Hostdrvs.hostdrvs_appendname(hdp, fcbname) != Hostdrvs_h.ERR_FILENOTFOUND) {
                    nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                    break;
                }
                if (Dosio.file_rename(szPath, hdp + HDRVPATH.szPath) != 0) {
                    nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                    break;
                }
                Hostdrvs.hostdrvs_invalidateshortnamecache();
            }
        } while (false);
        if (lst != 0) {
            Lstarray.listarray_destroy(lst);
        }
        if (nResult == Hostdrvs_h.ERR_NOERROR) {
            succeed(intrst);
        } else {
            fail(intrst, nResult & 0xffff);
        }
        leave(fp + 17440);
    }

    /**
     * 13
     */
    public static void delete_file(int intrst) {
        final int fp = enter(9152);
        final int sc = fp + 0;
        int nResult = 0;
        final int hdp = fp + 912;
        final int fcbname = fp + 5040;
        int lst = 0;
        int nIndex = 0;
        int phdl = 0;
        final int szPath = fp + 5052;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 9152);
            return;
        }
        nResult = Hostdrvs_h.ERR_NOERROR;
        lst = 0;
        do {
            nResult = Hostdrvs.hostdrvs_getrealdir(hdp, fcbname, ld32(intrst + _INTRST.filename_ptr));
            if (nResult != Hostdrvs_h.ERR_NOERROR) {
                break;
            }
            if (is_wildcards(fcbname) == 0) {
                nResult = Hostdrvs.hostdrvs_appendname(hdp, fcbname);
                if (nResult != Hostdrvs_h.ERR_NOERROR) {
                    break;
                }
                if ((ld32(hdp + HDRVPATH.file + HDRVFILE.attr) & 0x10) != 0) {
                    nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                    break;
                }
                if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_DELETE) == 0) {
                    nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                    break;
                }
                if (Dosio.file_delete(hdp + HDRVPATH.szPath) != 0) {
                    nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                    break;
                }
                Hostdrvs.hostdrvs_invalidateshortnamecache();
            } else {
                lst = Hostdrvs.hostdrvs_getpathlist(hdp, fcbname, 0x27);
                if (lst == 0) {
                    nResult = Hostdrvs_h.ERR_FILENOTFOUND;
                    break;
                }
                if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_DELETE) == 0) {
                    nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                    break;
                }
                nIndex = 0;
                while (true) {
                    phdl = Lstarray.listarray_getitem(lst, nIndex++);
                    if (phdl == 0) {
                        break;
                    }
                    Milstr.milutf8_ncpy(szPath, hdp + HDRVPATH.szPath, 4096 / 1);
                    Dosio.file_setseparator(szPath, 4096 / 1);
                    Dosio.file_catname(szPath, phdl + _HDRVLST.szFilename, 4096 / 1);
                    if (Dosio.file_delete(szPath) != 0) {
                        nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                        break;
                    }
                    Hostdrvs.hostdrvs_invalidateshortnamecache();
                }
            }
        } while (false);
        if (lst != 0) {
            Lstarray.listarray_destroy(lst);
        }
        if (nResult == Hostdrvs_h.ERR_NOERROR) {
            succeed(intrst);
        } else {
            fail(intrst, nResult & 0xffff);
        }
        leave(fp + 9152);
    }

    /**
     * 16
     */
    public static void open_file(int intrst) {
        final int fp = enter(5088);
        final int sc = fp + 0;
        final int sft = fp + 912;
        int nResult = 0;
        final int hdp = fp + 956;
        int nMode = 0;
        int fh = 0;
        int hdf = 0;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 5088);
            return;
        }
        fetch_sft(intrst, sft);
        nResult = Hostdrvs_h.ERR_NOERROR;
        do {
            if (is_wildcards(ld32(intrst + _INTRST.fcbname_ptr)) != 0) {
                nResult = Hostdrvs_h.ERR_FILENOTFOUND;
                break;
            }
            nResult = Hostdrvs.hostdrvs_getrealpath(hdp, ld32(intrst + _INTRST.filename_ptr));
            if (nResult != Hostdrvs_h.ERR_NOERROR) {
                break;
            }
            if ((ld32(hdp + HDRVPATH.file + HDRVFILE.attr) & 0x10) != 0) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            switch (ldu8(sft + _SFTREC.open_mode) & 7) {
            case 0:
                nMode = Hostdrv_h.HDFMODE_READ;
                break;
            case 1:
                nMode = Hostdrv_h.HDFMODE_WRITE;
                break;
            case 2:
                nMode = Hostdrv_h.HDFMODE_READ | Hostdrv_h.HDFMODE_WRITE;
                break;
            default:
                nMode = 0;
                break;
            }
            if (nMode == 0) {
                nResult = Hostdrvs_h.ERR_INVALDACCESSMODE;
                break;
            }
            if ((nMode & Hostdrv_h.HDFMODE_WRITE) != 0) {
                if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_WRITE) == 0) {
                    nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                    break;
                }
                fh = Dosio.file_open_rw(hdp + HDRVPATH.szPath);
            } else {
                fh = Dosio.file_open_rb(hdp + HDRVPATH.szPath);
            }
            if (fh == 0) {
                nResult = Hostdrvs_h.ERR_FILENOTFOUND;
                break;
            }
            hdf = Hostdrvs.hostdrvs_fhdlsea(ld32(hostdrv + HOSTDRV.fhdl));
            if (hdf == 0) {
                nResult = Hostdrvs_h.ERR_NOHANDLESLEFT;
                break;
            }
            st32(hdf + _HDRVHANDLE.hdl, fh);
            st32(hdf + _HDRVHANDLE.mode, nMode);
            Milstr.milutf8_ncpy(hdf + _HDRVHANDLE.path, hdp + HDRVPATH.szPath, 4096 / 1);
            fill_sft(intrst, sft, Lstarray.listarray_getpos(ld32(hostdrv + HOSTDRV.fhdl), hdf), hdp + HDRVPATH.file);
            init_sft(sft);
            store_sft(intrst, sft);
            store_sda_currcds(sc);
            succeed(intrst);
            leave(fp + 5088);
            return;
        } while (false);
        if (fh != 0) {
            Dosio.file_close(fh);
        }
        fail(intrst, nResult & 0xffff);
        leave(fp + 5088);
    }

    /**
     * 17
     */
    public static void create_file(int intrst) {
        final int fp = enter(5088);
        final int sc = fp + 0;
        final int sft = fp + 912;
        int nResult = 0;
        final int hdp = fp + 956;
        int hdf = 0;
        int fh = 0;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 5088);
            return;
        }
        fetch_sft(intrst, sft);
        nResult = Hostdrvs_h.ERR_NOERROR;
        do {
            if (is_wildcards(ld32(intrst + _INTRST.fcbname_ptr)) != 0) {
                nResult = Hostdrvs_h.ERR_FILENOTFOUND;
                break;
            }
            nResult = Hostdrvs.hostdrvs_getrealpath(hdp, ld32(intrst + _INTRST.filename_ptr));
            if (nResult == Hostdrvs_h.ERR_NOERROR) {
                if ((ld32(hdp + HDRVPATH.file + HDRVFILE.attr) & 0x10) != 0) {
                    nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                    break;
                }
            } else if (nResult == Hostdrvs_h.ERR_FILENOTFOUND) {
                nResult = Hostdrvs_h.ERR_NOERROR;
            } else {
                break;
            }
            if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_WRITE) == 0) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            hdf = Hostdrvs.hostdrvs_fhdlsea(ld32(hostdrv + HOSTDRV.fhdl));
            if (hdf == 0) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            fh = Dosio.file_create(hdp + HDRVPATH.szPath);
            if (fh == 0) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            Hostdrvs.hostdrvs_invalidateshortnamecache();
            st32(hdf + _HDRVHANDLE.hdl, fh);
            st32(hdf + _HDRVHANDLE.mode, Hostdrv_h.HDFMODE_READ | Hostdrv_h.HDFMODE_WRITE);
            Milstr.milutf8_ncpy(hdf + _HDRVHANDLE.path, hdp + HDRVPATH.szPath, 4096 / 1);
            fill_sft(intrst, sft, Lstarray.listarray_getpos(ld32(hostdrv + HOSTDRV.fhdl), hdf), hdp + HDRVPATH.file);
            init_sft(sft);
            store_sft(intrst, sft);
            store_sda_currcds(sc);
        } while (false);
        if (nResult == Hostdrvs_h.ERR_NOERROR) {
            succeed(intrst);
        } else {
            fail(intrst, nResult & 0xffff);
        }
        leave(fp + 5088);
    }

    /**
     * 1B
     */
    public static void find_first(int intrst) {
        final int fp = enter(5056);
        final int sc = fp + 0;
        final int hdp = fp + 912;
        final int fcbname = fp + 5040;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 5056);
            return;
        }
        if (ldu8(ld32(intrst + _INTRST.srch_attr_ptr)) == 0x08) {
            store_srch(intrst);
            store_dir(intrst, hdd_volume);
        } else {
            if (Hostdrvs.hostdrvs_getrealdir(hdp, fcbname, ld32(intrst + _INTRST.filename_ptr)) != Hostdrvs_h.ERR_NOERROR) {
                fail(intrst, Hostdrvs_h.ERR_PATHNOTFOUND);
                leave(fp + 5056);
                return;
            }
            st32(hostdrv + HOSTDRV.flist, Hostdrvs.hostdrvs_getpathlist(hdp, ld32(intrst + _INTRST.fcbname_ptr), ldu8(ld32(intrst + _INTRST.srch_attr_ptr))));
            st32(hostdrv + HOSTDRV.stat + HOSTDRV_anon.flistpos, 0);
            hostdrv_findhandles_add(ld32(hostdrv + HOSTDRV.flist), ld32(hostdrv + HOSTDRV.stat + HOSTDRV_anon.flistpos));
            if (find_file(intrst) != Common_h.SUCCESS) {
                hostdrv_findhandles_close();
                // 列挙失敗ならハンドル閉じる
                fail(intrst, Hostdrvs_h.ERR_FILENOTFOUND);
                leave(fp + 5056);
                return;
            }
        }
        store_sda_currcds(sc);
        succeed(intrst);
        leave(fp + 5056);
    }

    /**
     * 1C
     */
    public static void find_next(int intrst) {
        final int fp = enter(912);
        final int sc = fp + 0;
        int srchrec = 0;
        int flistidx = 0;
        int findHandle = 0;
        fetch_sda_currcds(sc);
        setup_ptrs(intrst, sc);
        srchrec = ld32(intrst + _INTRST.srchrec_ptr);
        if ((ldu8(srchrec + _SRCHREC.drive_no) & 0x40) == 0 || (ldu8(srchrec + _SRCHREC.drive_no) & 0x1f) != ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            // chain
            leave(fp + 912);
            return;
        }
        // DTAを読み取ってクラスタ番号を取得
        flistidx = Cpumem.memr_read16(ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.seg) | ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.seg + 1) << 8, (ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.off) | ldu8(sc + _SDACDS.ver3 + _SDACDS_anon.sda + _SDA3.current_dta + REALPTR.off + 1) << 8) + 0x0f);
        findHandle = hostdrv_findhandles_getcurrent();
        // 現在対象の場所と違う場所でfind_nextされたとき、検索ハンドルリストにあるか確認してそれを使用
        if (ld32(hostdrv + HOSTDRV.flist) == 0 || findHandle == 0 || ldu16(findHandle + HOSTDRV_FINDHANDLE.flistidx) != flistidx) {
            hostdrv_findhandles_setcurrentbyflistidx(flistidx);
            findHandle = hostdrv_findhandles_getcurrent();
            if (findHandle != 0) {
                // 退避していた検索ハンドルに置き換え
                st32(hostdrv + HOSTDRV.flist, ld32(findHandle + HOSTDRV_FINDHANDLE.flist));
                st32(hostdrv + HOSTDRV.stat + HOSTDRV_anon.flistpos, ld32(findHandle + HOSTDRV_FINDHANDLE.flistpos));
            } else {
                // 異常
                fail(intrst, Hostdrvs_h.ERR_NOMOREFILES);
                store_sda_currcds(sc);
                leave(fp + 912);
                return;
            }
        }
        if (find_file(intrst) != Common_h.SUCCESS) {
            hostdrv_findhandles_close();
            // 列挙が終わったならハンドル閉じる
            fail(intrst, Hostdrvs_h.ERR_NOMOREFILES);
            leave(fp + 912);
            return;
        }
        if (findHandle != 0) {
            st32(findHandle + HOSTDRV_FINDHANDLE.flistpos, ld32(hostdrv + HOSTDRV.stat + HOSTDRV_anon.flistpos));
        }
        store_sda_currcds(sc);
        succeed(intrst);
        leave(fp + 912);
    }

    /**
     * 1E
     */
    public static void do_redir(int intrst) {
        final int fp = enter(928);
        final int sc = fp + 0;
        int mode = 0;
        int bx = 0;
        final int tmp = fp + 912;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 928);
            return;
        }
        mode = Cpumem.memr_read16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 4), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 5 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + IF4INTR.SIZEOF);
        switch (mode) {
        case 0x5f02:
            bx = ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.bx) | ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.bx + 1) << 8;
            if (bx != 0) {
                fail(intrst, 0x12);
                leave(fp + 928);
                return;
            }
            Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 2, 4);
            Cpumem.memr_write16(ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.sreg + 6), ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.reg + 3 * REG32.SIZEOF + REG32.w + REG32_anon_2.w) + 4, 1);
            st8(tmp, (byte) ('A' + ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)));
            st8(tmp + 1, ':');
            st8(tmp + 2, 0);
            Cpumem.memr_writes(ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ds) | ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ds + 1) << 8, ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.si) | ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.si + 1) << 8, tmp, 3);
            Cpumem.memr_writes(ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.es) | ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.es + 1) << 8, ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.di) | ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.di + 1) << 8, ROOTPATH, ROOTPATH_SIZE + 1);
            break;
        default:
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            // chain
            leave(fp + 928);
            return;
        }
        succeed(intrst);
        leave(fp + 928);
    }

    /**
     * 21
     * dos4以降呼ばれることはあんまない・・・
     */
    public static void seek_fromend(int intrst) {
        final int fp = enter(960);
        final int sc = fp + 0;
        final int sft = fp + 912;
        int reg = 0;
        int pos = 0;
        int file_size = 0;
        fetch_sda_currcds(sc);
        fetch_sft(intrst, sft);
        if ((ldu8(sft + _SFTREC.dev_info_word) & 0x3f) != ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            // chain
            leave(fp + 960);
            return;
        }
        reg = ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx) | ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx + 1) << 8;
        pos = reg << 16;
        reg = ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.dx) | ldu8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.dx + 1) << 8;
        pos += reg;
        file_size = ldu8(sft + _SFTREC.file_size) | ldu8(sft + _SFTREC.file_size + 1) << 8 | ldu8(sft + _SFTREC.file_size + 2) << 16 | ldu8(sft + _SFTREC.file_size + 3) << 24;
        if (Integer.compareUnsigned(pos, file_size) > 0) {
            pos = file_size;
        }
        reg = pos >>> 16;
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.dx, reg & 0xff);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.dx + 1, reg >> 8);
        reg = pos & 0xffff;
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ax, reg & 0xff);
        st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.ax + 1, reg >> 8);
        pos = file_size - pos;
        st8(sft + _SFTREC.file_pos, pos & 0xff);
        st8(sft + _SFTREC.file_pos + 1, pos >>> 8 & 0xff);
        st8(sft + _SFTREC.file_pos + 2, pos >>> 16 & 0xff);
        st8(sft + _SFTREC.file_pos + 3, pos >>> 24);
        store_sft(intrst, sft);
        st8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l, ldu8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.flag_l) & ~(1 << 0));
        leave(fp + 960);
    }

    /**
     * 2D
     */
    public static void unknownfunc_2d(int intrst) {
        final int fp = enter(960);
        final int sc = fp + 0;
        final int sft = fp + 912;
        fetch_sda_currcds(sc);
        fetch_sft(intrst, sft);
        if ((ldu8(sft + _SFTREC.dev_info_word) & 0x3f) != ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)) {
            st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 6));
            // chain
            leave(fp + 960);
            return;
        }
        leave(fp + 960);
    }

    /**
     * 2E
     * for dos4+
     */
    public static void ext_openfile(int intrst) {
        final int fp = enter(5088);
        final int sc = fp + 0;
        final int sft = fp + 912;
        int nResult = 0;
        final int hdp = fp + 956;
        int mode = 0;
        int create = 0;
        int act = 0;
        int cx = 0;
        int fh = 0;
        int hdf = 0;
        if (pathishostdrv(intrst, sc) != Common_h.SUCCESS) {
            leave(fp + 5088);
            return;
        }
        fetch_sft(intrst, sft);
        nResult = Hostdrvs_h.ERR_NOERROR;
        do {
            if (is_wildcards(ld32(intrst + _INTRST.fcbname_ptr)) != 0) {
                nResult = Hostdrvs_h.ERR_FILENOTFOUND;
                break;
            }
            st8(sft + _SFTREC.open_mode, ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.mode_2E) & 0x7f);
            st8(sft + _SFTREC.open_mode + 1, ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.mode_2E + 1) & 0x00);
            switch (ldu8(sft + _SFTREC.open_mode) & 7) {
            case 1:
                mode = Hostdrv_h.HDFMODE_WRITE;
                break;
            case 2:
                mode = Hostdrv_h.HDFMODE_READ | Hostdrv_h.HDFMODE_WRITE;
                break;
            default:
                mode = Hostdrv_h.HDFMODE_READ;
                break;
            }
            act = ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.action_2E) | ldu8(sc + _SDACDS.ver4 + _SDACDS_anon_2.sda + _SDA4.action_2E + 1) << 8;
            create = 1 == 0 ? 1 : 0;
            nResult = Hostdrvs.hostdrvs_getrealpath(hdp, ld32(intrst + _INTRST.filename_ptr));
            if (nResult == Hostdrvs_h.ERR_NOERROR) {
                if ((ld32(hdp + HDRVPATH.file + HDRVFILE.attr) & 0x10) != 0) {
                    nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                }
                switch (act & 3) {
                case 1:
                    cx = 1;
                    break;
                case 2:
                    create = 1 == 1 ? 1 : 0;
                    cx = 3;
                    break;
                default:
                    nResult = Hostdrvs_h.ERR_FILE_EXISTS;
                    fail(intrst, nResult & 0xffff);
                    leave(fp + 5088);
                    return;
                }
            } else if (nResult == Hostdrvs_h.ERR_FILENOTFOUND) {
                if ((act & 0x10) != 0) {
                    create = 1 == 1 ? 1 : 0;
                    cx = 2;
                    nResult = Hostdrvs_h.ERR_NOERROR;
                }
            }
            if (nResult != Hostdrvs_h.ERR_NOERROR) {
                break;
            }
            fh = 0;
            if (create != 0) {
                if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_WRITE) != 0) {
                    fh = Dosio.file_create(hdp + HDRVPATH.szPath);
                }
            } else if ((mode & Hostdrv_h.HDFMODE_WRITE) != 0) {
                if ((ldu8(Pccore.np2cfg + NP2CFG.hdrvacc) & Hostdrv_h.HDFMODE_WRITE) != 0) {
                    fh = Dosio.file_open_rw(hdp + HDRVPATH.szPath);
                }
            } else {
                fh = Dosio.file_open_rb(hdp + HDRVPATH.szPath);
            }
            if (fh == 0) {
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            if (create != 0) {
                Hostdrvs.hostdrvs_invalidateshortnamecache();
            }
            hdf = Hostdrvs.hostdrvs_fhdlsea(ld32(hostdrv + HOSTDRV.fhdl));
            if (hdf == 0) {
                Dosio.file_close(fh);
                nResult = Hostdrvs_h.ERR_ACCESSDENIED;
                break;
            }
            st32(hdf + _HDRVHANDLE.hdl, fh);
            st32(hdf + _HDRVHANDLE.mode, mode);
            Milstr.milutf8_ncpy(hdf + _HDRVHANDLE.path, hdp + HDRVPATH.szPath, 4096 / 1);
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx, cx & 0xff);
            st8(intrst + _INTRST.r + _INTRST_anon.w + IF4INTR.cx + 1, cx >> 8);
            fill_sft(intrst, sft, Lstarray.listarray_getpos(ld32(hostdrv + HOSTDRV.fhdl), hdf), hdp + HDRVPATH.file);
            init_sft(sft);
            store_sft(intrst, sft);
            store_sda_currcds(sc);
        } while (false);
        if (nResult == Hostdrvs_h.ERR_NOERROR) {
            succeed(intrst);
        } else {
            fail(intrst, nResult & 0xffff);
        }
        leave(fp + 5088);
    }

    /**
     * 始めに一回だけ呼んでね(はーと
     */
    public static void hostdrv_initialize() {
        Libc.memset(hostdrv, 0, HOSTDRV.SIZEOF);
        st32(hostdrv + HOSTDRV.fhdl, Lstarray.listarray_new(_HDRVHANDLE.SIZEOF, 16));
        // 旧プロトコル互換セット
        ROOTPATH_SIZE = 11 - 1;
        Libc.strcpy(ROOTPATH, s_2);
    }

    /**
     * 終わりに一回だけ呼んでね(はーと
     */
    public static void hostdrv_deinitialize() {
        if (ld32(hostdrv + HOSTDRV.flist) != 0) {
            Lstarray.listarray_destroy(ld32(hostdrv + HOSTDRV.flist));
            st32(hostdrv + HOSTDRV.flist, 0);
            hostdrv_findhandles_close();
        }
        hostdrv_findhandles_clear();
        Hostdrvs.hostdrvs_fhdlallclose(ld32(hostdrv + HOSTDRV.fhdl));
        Lstarray.listarray_destroy(ld32(hostdrv + HOSTDRV.fhdl));
        Hostdrvs.hostdrvs_invalidateshortnamecache();
    }

    /**
     * リセットルーチンで呼ぶべしべし
     */
    public static void hostdrv_reset() {
        hostdrv_deinitialize();
        hostdrv_initialize();
    }

    /**
     * ---- for np2sysp
     */
    public static void hostdrv_mount(int arg1, int arg2) {
        if (lds8(Pccore.np2cfg + NP2CFG.hdrvroot) == 0 || ldu8(Pccore.np2cfg + NP2CFG.hdrvenable) == 0 || (ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount) & 0x3f) != 0) {
            Np2sysp.np2sysp_outstr(s_3, 0);
            return;
        }
        Hostdrvs.hostdrvs_invalidateshortnamecache();
        setbits8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount, 0, 6, 1);
        setbits8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.newprotocol, 6, 2, 0);
        fetch_if4dos();
        Np2sysp.np2sysp_outstr(s_4, 0);
    }

    public static void hostdrv_unmount(int arg1, int arg2) {
        if ((ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount) & 0x3f) != 0) {
            hostdrv_reset();
        }
    }

    public static void hostdrv_intr(int arg1, int arg2) {
        final int fp = enter(80);
        final int intrst = fp + 0;
        Libc.memset(intrst, 0, _INTRST.SIZEOF);
        st8(intrst + _INTRST.is_chardev, (ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & 1 << 0) == 0 ? 1 : 0);
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) & ~(1 << 0 | 1 << 6));
        // not fcb / chain
        if (ldu8(Pccore.np2cfg + NP2CFG.hdrvenable) == 0) {
            leave(fp + 80);
            return;
        }
        if ((ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount) & 0x3f) == 0) {
            leave(fp + 80);
            return;
        }
        // 2の場合常駐状態だが常にchainする（for HOSTDRV9x）
        if ((ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount) & 0x3f) == 2) {
            leave(fp + 80);
            return;
        }
        fetch_intr_regs(intrst);
        if (ldu8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.al) >= 188 / 4 || ld32(intr_func + ldu8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.al) * 4) == 0) {
            leave(fp + 80);
            return;
        }
        st16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w, ldu16(Ia32.i386core + I386CORE.s + I386STAT.cpu_regs + CPU_REGS.eflags + REG32.w + REG32_anon_2.w) | 1 << 6);
        // not chain
        Fn.V_I(ld32(intr_func + ldu8(intrst + _INTRST.r + _INTRST_anon.b + IF4INTR8.al) * 4)).call(intrst);
        store_intr_regs(intrst);
        leave(fp + 80);
    }

    public static void hostdrv_setn(int arg1, int arg2) {
        if ((ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount) & 0x3f) != 0) {
            // マウント中の場合新プロトコル有効化
            setbits8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.newprotocol, 6, 2, 1);
            // 新プロトコルセット
            ROOTPATH_SIZE = 4 - 1;
            Libc.strcpy(ROOTPATH, s_5);
            st8(ROOTPATH, (byte) ('A' + ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)));
        }
        Np2sysp.np2sysp_outstr(s_6, 0);
    }

    /**
     * ---- for win9x suspend
     */
    public static int hostdrv_ismounted() {
        return (ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount) & 0x3f) != 0 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
    }

    public static int hostdrv_issuspended() {
        return (ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount) & 0x3f) == 2 ? (1 == 1 ? 1 : 0) : 1 == 0 ? 1 : 0;
    }

    public static int hostdrv_iscddshidden() {
        return ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.hidden);
    }

    public static int hostdrv_getdriveno() {
        return (ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount) & 0x3f) != 0 ? ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no) : 0xffffffff;
    }

    /**
     * DOS版HOSTDRVを休止・再開する
     */
    public static void hostdrv_setsuspended(int suspend) {
        int flags = 0;
        if ((ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount) & 0x3f) == 0) {
            return;
        }
        if (suspend != 0) {
            if ((ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount) & 0x3f) == 2) {
                return;
            }
            // すでに休止中なら無視
            // CDSにあるHOSTDRVを一旦消す。こうしないとWin9xでドライブが残る。
            // CDS取得に対応した新版DOS HOSTDRVが必要
            if (ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.valid) != 0 && ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.hidden) == 0) {
                if (Integer.compareUnsigned(ld32(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_size), 100) > 0) {
                    return;
                }
                Cpumem.memr_reads(ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_seg), ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_off), hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_saved, ld32(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_size));
                flags = 0;
                Cpumem.memr_write16(ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_seg), ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_off) + 67, flags);
                st8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.hidden, 1 == 1 ? 1 : 0);
            }
            setbits8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount, 0, 6, 2);
        } else {
            // CDSを戻す
            if (ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.hidden) != 0) {
                Cpumem.memr_writes(ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_seg), ldu16(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_off), hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_saved, ld32(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.cds_size));
                st8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.handoff + HOSTDRV_HANDOFF.hidden, 1 == 0 ? 1 : 0);
            }
            setbits8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount, 0, 6, 1);
        }
    }

    public static int fhdl_wr(int vpItem, int vpArg) {
        final int fp = enter(16);
        int p = 0;
        final int len_p = fp + 0;
        p = vpItem + _HDRVHANDLE.path;
        st32(len_p, Libc.strlen(p));
        Statsave.statflag_write(vpArg, len_p, 4);
        if (ld32(len_p) != 0) {
            if (Integer.compareUnsigned(ld32(len_p), 4096) < 0) {
                Libc.memset(p + ld32(len_p), 0, (4096 - ld32(len_p)) * 1);
            }
            Statsave.statflag_write(vpArg, vpItem, _HDRVHANDLE.SIZEOF);
        }
        return leave(fp + 16, 1 == 0 ? 1 : 0);
    }

    public static int flist_wr(int vpItem, int vpArg) {
        int p = 0;
        int len = 0;
        p = vpItem + _HDRVLST.szFilename;
        len = Libc.strlen(p);
        if (Integer.compareUnsigned(len, 4096) < 0) {
            Libc.memset(p + len, 0, (4096 - len) * 1);
        }
        Statsave.statflag_write(vpArg, vpItem, _HDRVLST.SIZEOF);
        return 1 == 0 ? 1 : 0;
    }

    public static int hostdrv_sfsave(int sfh, int tbl) {
        final int fp = enter(16);
        final int sfhdrv = fp + 0;
        int ret = 0;
        if ((ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.is_mount) & 0x3f) == 0) {
            leave(fp + 16);
            return Statsave_h.STATFLAG_SUCCESS;
        }
        st32(sfhdrv + SFHDRV.stat, HOSTDRV_anon.SIZEOF);
        st32(sfhdrv + SFHDRV.files, Lstarray.listarray_getitems(ld32(hostdrv + HOSTDRV.fhdl)));
        st32(sfhdrv + SFHDRV.flists, Lstarray.listarray_getitems(ld32(hostdrv + HOSTDRV.flist)));
        ret = Statsave.statflag_write(sfh, sfhdrv, SFHDRV.SIZEOF);
        ret |= Statsave.statflag_write(sfh, hostdrv + HOSTDRV.stat, HOSTDRV_anon.SIZEOF);
        Lstarray.listarray_enum(ld32(hostdrv + HOSTDRV.fhdl), fp_fhdl_wr, sfh);
        Lstarray.listarray_enum(ld32(hostdrv + HOSTDRV.flist), fp_flist_wr, sfh);
        leave(fp + 16);
        return ret;
    }

    public static int hostdrv_sfload(int sfh, int tbl) {
        final int fp = enter(16);
        final int sfhdrv = fp + 0;
        int ret = 0;
        int i = 0;
        final int len_p = fp + 12;
        int hdf = 0;
        int fh = 0;
        int hdl = 0;
        hostdrv_deinitialize();
        hostdrv_initialize();
        Lstarray.listarray_clr(ld32(hostdrv + HOSTDRV.fhdl));
        Lstarray.listarray_clr(ld32(hostdrv + HOSTDRV.flist));
        ret = Statsave.statflag_read(sfh, sfhdrv, SFHDRV.SIZEOF);
        if (Integer.compareUnsigned(ld32(sfhdrv + SFHDRV.stat), HOSTDRV_anon.SIZEOF) > 0) {
            int dummy = 0;
            ret |= Statsave.statflag_read(sfh, hostdrv + HOSTDRV.stat, HOSTDRV_anon.SIZEOF);
            dummy = Libc.malloc(ld32(sfhdrv + SFHDRV.stat) - HOSTDRV_anon.SIZEOF);
            if (dummy == 0) {
                leave(fp + 16);
                return Statsave_h.STATFLAG_FAILURE;
            }
            Statsave.statflag_read(sfh, hostdrv + HOSTDRV.stat, ld32(sfhdrv + SFHDRV.stat) - HOSTDRV_anon.SIZEOF);
            Libc.free(dummy);
        } else {
            ret |= Statsave.statflag_read(sfh, hostdrv + HOSTDRV.stat, ld32(sfhdrv + SFHDRV.stat));
        }
        for (i = 0; Integer.compareUnsigned(i, ld32(sfhdrv + SFHDRV.files)) < 0; i++) {
            hdf = Lstarray.listarray_append(ld32(hostdrv + HOSTDRV.fhdl), 0);
            if (hdf == 0) {
                leave(fp + 16);
                return Statsave_h.STATFLAG_FAILURE;
            }
            ret |= Statsave.statflag_read(sfh, len_p, 4);
            if (ld32(len_p) != 0) {
                ret |= Statsave.statflag_read(sfh, hdf, _HDRVHANDLE.SIZEOF);
                if (Hostdrvs.hostdrvs_issafehostpath(hdf + _HDRVHANDLE.path) == 0) {
                    st32(hdf + _HDRVHANDLE.hdl, 0);
                    continue;
                }
                if ((ld32(hdf + _HDRVHANDLE.mode) & Hostdrv_h.HDFMODE_WRITE) != 0) {
                    fh = Dosio.file_open_rw(hdf + _HDRVHANDLE.path);
                } else {
                    fh = Dosio.file_open_rb(hdf + _HDRVHANDLE.path);
                }
                st32(hdf + _HDRVHANDLE.hdl, fh);
            }
        }
        if (ld32(sfhdrv + SFHDRV.flists) != 0) {
            st32(hostdrv + HOSTDRV.flist, Lstarray.listarray_new(_HDRVLST.SIZEOF, 64));
            for (i = 0; Integer.compareUnsigned(i, ld32(sfhdrv + SFHDRV.flists)) < 0; i++) {
                hdl = Lstarray.listarray_append(ld32(hostdrv + HOSTDRV.flist), 0);
                if (hdl == 0) {
                    leave(fp + 16);
                    return Statsave_h.STATFLAG_FAILURE;
                }
                ret |= Statsave.statflag_read(sfh, hdl, _HDRVLST.SIZEOF);
            }
        }
        if (((ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.newprotocol) >>> 6) & 0x3) == 1) {
            // 新プロトコルセット
            ROOTPATH_SIZE = 4 - 1;
            Libc.strcpy(ROOTPATH, s_5);
            st8(ROOTPATH, (byte) ('A' + ldu8(hostdrv + HOSTDRV.stat + HOSTDRV_anon.drive_no)));
        } else {
            // 旧プロトコル互換セット
            ROOTPATH_SIZE = 11 - 1;
            Libc.strcpy(ROOTPATH, s_2);
        }
        leave(fp + 16);
        return ret;
    }
}

// ported from np2kai: io/serial.c

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.Keystat;
import vavi.apps.np2kai2.Nevent;
import vavi.apps.np2kai2.Nevent_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Commng;
import vavi.apps.np2kai2.sdl.Commng_h;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct._COMMNG;
import vavi.apps.np2kai2.struct._KEYBRD;
import vavi.apps.np2kai2.struct._NEVENTITEM;
import vavi.apps.np2kai2.struct._PIT;
import vavi.apps.np2kai2.struct._PITCH;
import vavi.apps.np2kai2.struct._RS232C;
import vavi.apps.np2kai2.struct._RS232CFIFO;
import vavi.apps.np2kai2.struct._SYSPORT;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * serial.c
 */
@SuppressWarnings("unused")
public final class Serial {

    private Serial() {}

    public static final int keybrdo41 = alloc(8, 4);
    public static final int keybrdi41 = alloc(8, 4);
    /**
     * ---- RS-232C
     */
    public static int cm_rs232c = 0;
    public static final int rs232c_buf = alloc(64, 4);
    public static int rs232c_buf_rpos = 0;
    public static int rs232c_buf_wpos = 0;
    public static int rs232c_removecounter = 0;
    public static final int rs232c_fifo_writebuf = alloc(256, 4);
    public static int rs232c_fifo_writebuf_rpos = 0;
    public static int rs232c_fifo_writebuf_wpos = 0;
    public static final int rs232co30 = alloc(8, 4);
    public static final int rs232ci30 = alloc(8, 4);
    public static int rs232c_o30_lastfail = 0;
    public static int rs232c_i134_lastret = 0;

    public static final int fp_keyboard_bind = fn((Fn.V_) Serial::keyboard_bind);
    public static final int fp_keyboard_callback = fn((Fn.V_I) Serial::keyboard_callback);
    public static final int fp_keyboard_i41 = fn((Fn.I_I) Serial::keyboard_i41);
    public static final int fp_keyboard_i43 = fn((Fn.I_I) Serial::keyboard_i43);
    public static final int fp_keyboard_o41 = fn((Fn.V_II) Serial::keyboard_o41);
    public static final int fp_keyboard_o43 = fn((Fn.V_II) Serial::keyboard_o43);
    public static final int fp_keyboard_reset = fn((Fn.V_I) Serial::keyboard_reset);
    public static final int fp_rs232c_bind = fn((Fn.V_) Serial::rs232c_bind);
    public static final int fp_rs232c_i132 = fn((Fn.I_I) Serial::rs232c_i132);
    public static final int fp_rs232c_i134 = fn((Fn.I_I) Serial::rs232c_i134);
    public static final int fp_rs232c_i136 = fn((Fn.I_I) Serial::rs232c_i136);
    public static final int fp_rs232c_i138 = fn((Fn.I_I) Serial::rs232c_i138);
    public static final int fp_rs232c_i13a = fn((Fn.I_I) Serial::rs232c_i13a);
    public static final int fp_rs232c_i30 = fn((Fn.I_I) Serial::rs232c_i30);
    public static final int fp_rs232c_i32 = fn((Fn.I_I) Serial::rs232c_i32);
    public static final int fp_rs232c_o138 = fn((Fn.V_II) Serial::rs232c_o138);
    public static final int fp_rs232c_o13a = fn((Fn.V_II) Serial::rs232c_o13a);
    public static final int fp_rs232c_o30 = fn((Fn.V_II) Serial::rs232c_o30);
    public static final int fp_rs232c_o32 = fn((Fn.V_II) Serial::rs232c_o32);
    public static final int fp_rs232c_reset = fn((Fn.V_I) Serial::rs232c_reset);

    /** initial values of the static data */
    public static void init_() {
        init32(keybrdo41, fp_keyboard_o41, fp_keyboard_o43);
        init32(keybrdi41, fp_keyboard_i41, fp_keyboard_i43);
        init32(rs232co30, fp_rs232c_o30, fp_rs232c_o32);
        init32(rs232ci30, fp_rs232c_i30, fp_rs232c_i32);
    }

    /**
     * ---- Keyboard
     */
    public static void keyboard_callback(int item) {
        if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_SETEVENT) != 0) {
            if (ld32(Iocore.keybrd + _KEYBRD.ctrls) != 0 || ld32(Iocore.keybrd + _KEYBRD.buffers) != 0) {
                if ((ldu8(Iocore.keybrd + _KEYBRD.status) & 2) == 0) {
                    st8(Iocore.keybrd + _KEYBRD.status, ldu8(Iocore.keybrd + _KEYBRD.status) | 2);
                    if (ld32(Iocore.keybrd + _KEYBRD.ctrls) != 0) {
                        st32(Iocore.keybrd + _KEYBRD.ctrls, ld32(Iocore.keybrd + _KEYBRD.ctrls) - 1);
                        st8(Iocore.keybrd + _KEYBRD.data, ldu8(Iocore.keybrd + _KEYBRD.ctr + ld32(Iocore.keybrd + _KEYBRD.ctrpos)));
                        st32(Iocore.keybrd + _KEYBRD.ctrpos, ld32(Iocore.keybrd + _KEYBRD.ctrpos) + 1 & Serial_h.KB_CTRMASK);
                    } else if (ld32(Iocore.keybrd + _KEYBRD.buffers) != 0) {
                        st32(Iocore.keybrd + _KEYBRD.buffers, ld32(Iocore.keybrd + _KEYBRD.buffers) - 1);
                        st8(Iocore.keybrd + _KEYBRD.data, ldu8(Iocore.keybrd + _KEYBRD.buf + ld32(Iocore.keybrd + _KEYBRD.bufpos)));
                        st32(Iocore.keybrd + _KEYBRD.bufpos, ld32(Iocore.keybrd + _KEYBRD.bufpos) + 1 & Serial_h.KB_BUFMASK);
                    }
                }
                Pic.pic_setirq(1);
                Nevent.nevent_set(Nevent_h.NEVENT_KEYBOARD, ld32(Iocore.keybrd + _KEYBRD.xferclock), fp_keyboard_callback, Nevent_h.NEVENT_RELATIVE);
            }
        }
    }

    public static void keyboard_o41(int port, int dat) {
        if ((ldu8(Iocore.keybrd + _KEYBRD.cmd) & 1) != 0) {
            // TRACEOUT(("send -> %02x", dat));
            Keystat.keystat_ctrlsend(dat);
        } else {
            st8(Iocore.keybrd + _KEYBRD.mode, dat);
        }
    }

    public static void keyboard_o43(int port, int dat) {
        // TRACEOUT(("out43 -> %02x %.4x:%.8x", dat, CPU_CS, CPU_EIP));
        if ((dat & 0x08) == 0 && (ldu8(Iocore.keybrd + _KEYBRD.cmd) & 0x08) != 0) {
            keyboard_resetsignal();
        }
        if ((dat & 0x10) != 0) {
            st8(Iocore.keybrd + _KEYBRD.status, ldu8(Iocore.keybrd + _KEYBRD.status) & ~0x38);
        }
        st8(Iocore.keybrd + _KEYBRD.cmd, dat);
    }

    public static int keyboard_i41(int port) {
        st8(Iocore.keybrd + _KEYBRD.status, ldu8(Iocore.keybrd + _KEYBRD.status) & ~2);
        Pic.pic_resetirq(1);
        // TRACEOUT(("in41 -> %02x %.4x:%.8x", keybrd.data, CPU_CS, CPU_EIP));
        return ldu8(Iocore.keybrd + _KEYBRD.data);
    }

    public static int keyboard_i43(int port) {
        // TRACEOUT(("in43 -> %02x %.4x:%.8x", keybrd.status, CPU_CS, CPU_EIP));
        return ldu8(Iocore.keybrd + _KEYBRD.status) | 0x85;
    }

    public static void keyboard_reset(int pConfig) {
        Libc.memset(Iocore.keybrd, 0, _KEYBRD.SIZEOF);
        st8(Iocore.keybrd + _KEYBRD.data, 0xff);
        st8(Iocore.keybrd + _KEYBRD.mode, 0x5e);
    }

    public static void keyboard_bind() {
        Keystat.keystat_ctrlreset();
        keyboard_changeclock();
        Iocore.iocore_attachsysoutex(0x0041, 0x0cf1, keybrdo41, 2);
        Iocore.iocore_attachsysinpex(0x0041, 0x0cf1, keybrdi41, 2);
    }

    public static void keyboard_resetsignal() {
        Nevent.nevent_reset(Nevent_h.NEVENT_KEYBOARD);
        st8(Iocore.keybrd + _KEYBRD.cmd, 0);
        st8(Iocore.keybrd + _KEYBRD.status, 0);
        st32(Iocore.keybrd + _KEYBRD.ctrls, 0);
        st32(Iocore.keybrd + _KEYBRD.buffers, 0);
        Keystat.keystat_ctrlreset();
        Keystat.keystat_resendstat();
    }

    public static void keyboard_ctrl(int data) {
        if (data == 0xfa || data == 0xfc) {
            st32(Iocore.keybrd + _KEYBRD.ctrls, 0);
        }
        if (Integer.compareUnsigned(ld32(Iocore.keybrd + _KEYBRD.ctrls), Serial_h.KB_CTR) < 0) {
            st8(Iocore.keybrd + _KEYBRD.ctr + (ld32(Iocore.keybrd + _KEYBRD.ctrpos) + ld32(Iocore.keybrd + _KEYBRD.ctrls) & Serial_h.KB_CTRMASK), data);
            st32(Iocore.keybrd + _KEYBRD.ctrls, ld32(Iocore.keybrd + _KEYBRD.ctrls) + 1);
            if (Nevent.nevent_iswork(Nevent_h.NEVENT_KEYBOARD) == 0) {
                Nevent.nevent_set(Nevent_h.NEVENT_KEYBOARD, ld32(Iocore.keybrd + _KEYBRD.xferclock), fp_keyboard_callback, Nevent_h.NEVENT_ABSOLUTE);
            }
        }
    }

    public static void keyboard_send(int data) {
        if (Integer.compareUnsigned(ld32(Iocore.keybrd + _KEYBRD.buffers), Serial_h.KB_BUF) < 0) {
            st8(Iocore.keybrd + _KEYBRD.buf + (ld32(Iocore.keybrd + _KEYBRD.bufpos) + ld32(Iocore.keybrd + _KEYBRD.buffers) & Serial_h.KB_BUFMASK), data);
            st32(Iocore.keybrd + _KEYBRD.buffers, ld32(Iocore.keybrd + _KEYBRD.buffers) + 1);
            if (Nevent.nevent_iswork(Nevent_h.NEVENT_KEYBOARD) == 0) {
                Nevent.nevent_set(Nevent_h.NEVENT_KEYBOARD, ld32(Iocore.keybrd + _KEYBRD.xferclock), fp_keyboard_callback, Nevent_h.NEVENT_ABSOLUTE);
            }
        } else {
            st8(Iocore.keybrd + _KEYBRD.status, ldu8(Iocore.keybrd + _KEYBRD.status) | 0x10);
        }
    }

    public static void keyboard_changeclock() {
        st32(Iocore.keybrd + _KEYBRD.xferclock, Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 1920));
    }

    /**
     * RS-232C 送信リトライ
     */
    public static void rs232c_writeretry() {
        int ret = 0;
        // #if defined(SUPPORT_RS232C_FIFO)
        //  FIFOモードの時
        // if(rs232cfifo.port138 & 0x1){
        // if(rs232c_fifo_writebuf_wpos == rs232c_fifo_writebuf_rpos) return; // バッファ空なら何もしない
        // }else
        // #endif
        // {
        if ((ldu8(Iocore.rs232c + _RS232C.result) & 0x4) != 0) {
            return;
        }
        // }
        if (cm_rs232c != 0) {
            Fn.I_I(ld32(cm_rs232c + _COMMNG.writeretry)).call(cm_rs232c);
            // 送信リトライ
            ret = Fn.I_I(ld32(cm_rs232c + _COMMNG.lastwritesuccess)).call(cm_rs232c);
            // 送信成功かチェック
            if (ret == 0) {
                return;
            }
            // FIFOモードの時
            if ((ldu8(Iocore.rs232cfifo + _RS232CFIFO.port138) & 0x1) != 0) {
                int fifowbufused = 0;
                // バッファ読み取り位置を進める
                rs232c_fifo_writebuf_rpos = rs232c_fifo_writebuf_rpos + 1 & 256 - 1;
                fifowbufused = rs232c_fifo_writebuf_wpos - rs232c_fifo_writebuf_rpos & 256 - 1;
                if (fifowbufused > 256 * 3 / 4) {
                    st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) & ~0x1);
                } else {
                    st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) | 0x1);
                }
                if ((ldu8(Iocore.rs232c + _RS232C.result) & 0x5) == 0) {
                } else {
                    if ((ldu8(Iocore.sysport + _SYSPORT.c) & 6) != 0) {
                        // TxEMP, TxRDYで割り込み？
                        st8(Iocore.rs232c + _RS232C.send, 0);
                        st8(Iocore.rs232cfifo + _RS232CFIFO.irqflag, 1);
                        Pic.pic_setirq(4);
                    }
                }
                // バッファに溜まっているデータを書けるだけ書く
                while ((fifowbufused = rs232c_fifo_writebuf_wpos - rs232c_fifo_writebuf_rpos & 256 - 1) != 0) {
                    if (fifowbufused > 256 * 3 / 4) {
                        st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) & ~0x1);
                    } else {
                        st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) | 0x1);
                    }
                    Fn.I_II(ld32(cm_rs232c + _COMMNG.write)).call(cm_rs232c, ldu8(rs232c_fifo_writebuf + rs232c_fifo_writebuf_rpos));
                    ret = Fn.I_I(ld32(cm_rs232c + _COMMNG.lastwritesuccess)).call(cm_rs232c);
                    if (ret == 0) {
                        return;
                    } else {
                        // バッファ読み取り位置を進める
                        rs232c_fifo_writebuf_rpos = rs232c_fifo_writebuf_rpos + 1 & 256 - 1;
                    }
                }
                st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) | 0x5);
                // バッファ空きならTxEMP,TxRDYを立てる
                Fn.V_I(ld32(cm_rs232c + _COMMNG.endblocktranster)).call(cm_rs232c);
            } else {
                st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) | 0x5);
            }
            if ((ldu8(Iocore.sysport + _SYSPORT.c) & 6) != 0) {
                // TxEMP, TxRDYで割り込み？
                st8(Iocore.rs232c + _RS232C.send, 0);
                st8(Iocore.rs232cfifo + _RS232CFIFO.irqflag, 1);
                Pic.pic_setirq(4);
            } else {
                st8(Iocore.rs232c + _RS232C.send, 1);
            }
        }
    }

    /**
     * RS-232C 初期化 np2起動時に1回だけ呼ばれる
     */
    public static void rs232c_construct() {
        if (cm_rs232c != 0) {
            Commng.commng_destroy(cm_rs232c);
        }
        cm_rs232c = 0;
    }

    /**
     * RS-232C 初期化 np2終了時に1回だけ呼ばれる
     */
    public static void rs232c_destruct() {
        Commng.commng_destroy(cm_rs232c);
        cm_rs232c = 0;
    }

    /**
     * RS-232C ポートオープン 実際にアクセスされるまでポートオープンされない仕様
     */
    public static void rs232c_open() {
        if (cm_rs232c == 0) {
            cm_rs232c = Commng.commng_create(Commng_h.COMCREATE_SERIAL, 1 == 0 ? 1 : 0);
            Fn.I_III(ld32(cm_rs232c + _COMMNG.msg)).call(cm_rs232c, Commng_h.COMMSG_SETRSFLAG, ldu8(Iocore.rs232c + _RS232C.cmd) & 0x22);
        }
    }

    /**
     * RS-232C 通信用コールバック ボーレート÷8 回/秒で呼ばれる（例: 2400bpsなら2400/8 = 300回/秒）
     */
    public static void rs232c_callback() {
        int intr = 1 == 0 ? 1 : 0;
        // 割り込みフラグ
        int fifomode = 1 == 0 ? 1 : 0;
        // FIFOモードフラグ
        int bufused = 0;
        // 受信リングバッファ使用量
        int bufremoved = 1 == 0 ? 1 : 0;
        // 開いていなければRS-232Cポートオープン
        rs232c_open();
        // 送信に失敗していたらリトライ
        rs232c_writeretry();
        // 受信リングバッファの使用状況を取得
        bufused = rs232c_buf_wpos - rs232c_buf_rpos & (1 << 6) - 1;
        if (bufused == 0) {
            rs232c_removecounter = 0;
        }
        // 受信可（uPD8251 Recieve Enable）をチェック
        if ((ldu8(Iocore.rs232c + _RS232C.cmd) & 0x04) == 0 && bufused == 0) {
        } else {
            // 受信可能あるいは受信バッファに残りがあれば処理する
            // FIFOモードチェック
            fifomode = ldu8(Iocore.rs232cfifo + _RS232CFIFO.port138) & 0x1;
            if (fifomode != 0) {
                rs232c_removecounter = 0;
                // FIFOモードでは古いデータを消さない
                if (bufused == (1 << 6) - 1) {
                    if (ldu8(Iocore.rs232cfifo + _RS232CFIFO.irqflag) == 0) {
                        // 割り込みが消えていたら割り込み原因をセットして割り込み
                        st8(Iocore.rs232cfifo + _RS232CFIFO.irqflag, 2);
                        Pic.pic_setirq(4);
                    }
                    return;
                }
                if (ldu8(Iocore.rs232cfifo + _RS232CFIFO.irqflag) != 0) {
                    return;
                }
            }
            // 古いデータ削除カウンタをインクリメント
            rs232c_removecounter = (rs232c_removecounter + 1) % 16;
            if (bufused > 0 && rs232c_removecounter == 0 || bufused == (1 << 6) - 1) {
                rs232c_buf_rpos = rs232c_buf_rpos + 1 & (1 << 6) - 1;
                // カウンタが1周したら一番古いものを捨てる
                bufremoved = 1 == 1 ? 1 : 0;
            }
            // 受信可（uPD8251 Recieve Enable）の時、ポートから次のデータ読み取り
            if ((ldu8(Iocore.rs232c + _RS232C.cmd) & 0x04) != 0 && cm_rs232c != 0 && Fn.I_II(ld32(cm_rs232c + _COMMNG.read)).call(cm_rs232c, rs232c_buf + rs232c_buf_wpos) != 0) {
                rs232c_buf_wpos = rs232c_buf_wpos + 1 & (1 << 6) - 1;
            }
            // バッファにデータがあればI/Oポート読み取りデータにセットして割り込み
            if (rs232c_buf_rpos != rs232c_buf_wpos) {
                st8(Iocore.rs232c + _RS232C.data, ldu8(rs232c_buf + rs232c_buf_rpos));
                // データを1つ取り出し
                if ((ldu8(Iocore.rs232c + _RS232C.result) & 2) == 0 || bufremoved != 0) {
                    // RxRDYが既に立っていれば何もしない → 一部ソフト不具合発生のためバッファが破棄されたときのみ再割り込み
                    st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) | 2);
                    // RxRDYを立てる
                    if (fifomode != 0) {
                        // FIFOモードの時割り込み原因をセット
                        st8(Iocore.rs232cfifo + _RS232CFIFO.irqflag, 2);
                        // OutputDebugString(_T("READ INT!\n"));
                        intr = 1 == 1 ? 1 : 0;
                    } else if ((ldu8(Iocore.sysport + _SYSPORT.c) & 1) != 0) {
                        // FIFOモードでないとき、RxREビット（RxRDY割り込み有効）が立っていたら割り込み
                        intr = 1 == 1 ? 1 : 0;
                    }
                }
            }
        }
        // 送信済みフラグが立っているとき、TxRE, TxEEビット（TxRDY, TxEMP割り込み有効）が立っていたら割り込み
        if ((ldu8(Iocore.sysport + _SYSPORT.c) & 6) != 0) {
            if (ldu8(Iocore.rs232c + _RS232C.send) != 0) {
                st8(Iocore.rs232c + _RS232C.send, 0);
                // 送信済みフラグ解除
                // FIFOモードの時割り込み原因をセット
                st8(Iocore.rs232cfifo + _RS232CFIFO.irqflag, 1);
                intr = 1 == 1 ? 1 : 0;
            }
        }
        // WORKAROUND: TxEMP割り込み有効の時、バッファが空ならひたすら割り込み続ける（Win3.1が送信時に永久に割り込み待ちになるのを回避）
        // #if defined(SUPPORT_RS232C_FIFO)
        // if(!fifomode)
        // #endif
        if ((ldu8(Iocore.sysport + _SYSPORT.c) & 2) != 0) {
            if (ldu8(Iocore.rs232c + _RS232C.send) == 0) {
                intr = 1 == 1 ? 1 : 0;
            }
        }
        // 割り込みフラグが立っていれば割り込み
        if (intr != 0) {
            Pic.pic_setirq(4);
        }
    }

    /**
     * ステータス取得
     * bit 7: ~CI (RI, RING)
     * bit 6: ~CS (CTS)
     * bit 5: ~CD (DCD, RLSD)
     * bit 4: reserved
     * bit 3: reserved
     * bit 2: reserved
     * bit 1: reserved
     * bit 0: ~DSR (DR)
     */
    public static int rs232c_stat() {
        rs232c_open();
        if (cm_rs232c == 0) {
            cm_rs232c = Commng.commng_create(Commng_h.COMCREATE_SERIAL, 1 == 0 ? 1 : 0);
            return Fn.I_I(ld32(cm_rs232c + _COMMNG.getstat)).call(cm_rs232c);
        }
        return 0;
    }

    /**
     * エラー状態取得 (bit0: パリティ, bit1: オーバーラン, bit2: フレーミング, bit3: ブレーク信号)
     */
    public static int rs232c_geterror() {
        final int fp = enter(16);
        if (cm_rs232c != 0) {
            final int errorcode_p = fp + 0;
            st8(errorcode_p, 0);
            Fn.I_III(ld32(cm_rs232c + _COMMNG.msg)).call(cm_rs232c, Commng_h.COMMSG_GETERROR, errorcode_p);
            return leave(fp + 16, ldu8(errorcode_p));
        }
        leave(fp + 16);
        return 0;
    }

    /**
     * エラー消去
     */
    public static void rs232c_clearerror() {
        if (cm_rs232c != 0) {
            Fn.I_III(ld32(cm_rs232c + _COMMNG.msg)).call(cm_rs232c, Commng_h.COMMSG_CLRERROR, 0);
        }
    }

    /**
     * MIDI panic
     */
    public static void rs232c_midipanic() {
        if (cm_rs232c != 0) {
            Fn.I_III(ld32(cm_rs232c + _COMMNG.msg)).call(cm_rs232c, Commng_h.COMMSG_MIDIRESET, 0);
        }
    }

    /**
     * I/O 30h データレジスタ Write
     */
    public static void rs232c_o30(int port, int dat) {
        int ret = 0;
        int fifomode = 1 == 0 ? 1 : 0;
        // FIFOモードフラグ
        // FIFOモードでないとき130hは無効
        fifomode = ldu8(Iocore.rs232cfifo + _RS232CFIFO.port138) & 0x1;
        if (fifomode == 0 && port == 0x130) {
            rs232c_o30_lastfail = 0;
            return;
        }
        if ((ldu8(Iocore.rs232c + _RS232C.cmd) & 0x01) == 0) {
            return;
        }
        // 送信禁止なら抜ける
        if (cm_rs232c != 0) {
            rs232c_writeretry();
            // FIFOモードの時
            if (fifomode != 0) {
                int fifowbufused = 0;
                // バッファに入れる
                fifowbufused = rs232c_fifo_writebuf_wpos - rs232c_fifo_writebuf_rpos & 256 - 1;
                if (fifowbufused == 256 - 1) {
                    rs232c_fifo_writebuf_rpos = rs232c_fifo_writebuf_rpos + 1 & 256 - 1;
                }
                st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) & ~0x4);
                // TxEMPを消す
                if (fifowbufused > 256 * 3 / 4) {
                    st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) & ~0x1);
                } else {
                    st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) | 0x1);
                }
                st8(rs232c_fifo_writebuf + rs232c_fifo_writebuf_wpos, dat);
                rs232c_fifo_writebuf_wpos = rs232c_fifo_writebuf_wpos + 1 & 256 - 1;
                // バッファ書き込み位置を進める
                // バッファに溜まっているデータを書けるだけ書く
                while ((fifowbufused = rs232c_fifo_writebuf_wpos - rs232c_fifo_writebuf_rpos & 256 - 1) != 0) {
                    if (fifowbufused > 256 * 3 / 4) {
                        st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) & ~0x1);
                    } else {
                        st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) | 0x1);
                    }
                    Fn.I_II(ld32(cm_rs232c + _COMMNG.write)).call(cm_rs232c, ldu8(rs232c_fifo_writebuf + rs232c_fifo_writebuf_rpos));
                    ret = Fn.I_I(ld32(cm_rs232c + _COMMNG.lastwritesuccess)).call(cm_rs232c);
                    if (ret == 0) {
                        if (fifowbufused > 256 / 2) {
                            Fn.V_I(ld32(cm_rs232c + _COMMNG.beginblocktranster)).call(cm_rs232c);
                        }
                        if ((ldu8(Iocore.rs232c + _RS232C.result) & 0x5) == 0) {
                        } else {
                            // 1byteでも書けていたら割り込み
                            if ((ldu8(Iocore.sysport + _SYSPORT.c) & 6) != 0) {
                                // TxEMP, TxRDYで割り込み？
                                st8(Iocore.rs232c + _RS232C.send, 0);
                                st8(Iocore.rs232cfifo + _RS232CFIFO.irqflag, 1);
                                Pic.pic_setirq(4);
                            }
                            rs232c_o30_lastfail = 1;
                        }
                        return;
                    } else {
                        // バッファ読み取り位置を進める
                        rs232c_fifo_writebuf_rpos = rs232c_fifo_writebuf_rpos + 1 & 256 - 1;
                    }
                }
                st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) | 0x5);
                // バッファ空ならTxEMP,TxRDYを立てる
                Fn.V_I(ld32(cm_rs232c + _COMMNG.endblocktranster)).call(cm_rs232c);
            } else {
                Fn.I_II(ld32(cm_rs232c + _COMMNG.write)).call(cm_rs232c, dat);
                ret = Fn.I_I(ld32(cm_rs232c + _COMMNG.lastwritesuccess)).call(cm_rs232c);
                st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) & ~0x5);
                // 送信中はTxEMP, TxRDYを下ろす
                if (ret == 0) {
                    rs232c_o30_lastfail = 1;
                    return;
                }
                st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) | 0x5);
            }
        }
        if (rs232c_o30_lastfail != 0 && (ldu8(Iocore.sysport + _SYSPORT.c) & 6) != 0) {
            // 前回失敗していたら即割り込み
            st8(Iocore.rs232c + _RS232C.send, 0);
            st8(Iocore.rs232cfifo + _RS232CFIFO.irqflag, 1);
            Pic.pic_setirq(4);
        } else {
            st8(Iocore.rs232c + _RS232C.send, 1);
        }
        rs232c_o30_lastfail = 0;
    }

    /**
     * I/O 32h モードセット,コマンドワード Write
     */
    public static void rs232c_o32(int port, int dat) {
        if ((dat & 0xfd) == 0) {
            st32(Iocore.rs232c + _RS232C.dummyinst, ld32(Iocore.rs232c + _RS232C.dummyinst) + 1);
        } else {
            if (Integer.compareUnsigned(ld32(Iocore.rs232c + _RS232C.dummyinst), 3) >= 0 && dat == 0x40) {
                st8(Iocore.rs232c + _RS232C.pos, 0);
            }
            st32(Iocore.rs232c + _RS232C.dummyinst, 0);
        }
        switch (ldu8(Iocore.rs232c + _RS232C.pos)) {
        case 0x00:
            rs232c_clearerror();
            st8(Iocore.rs232c + _RS232C.pos, ldu8(Iocore.rs232c + _RS232C.pos) + 1 & 0xff);
            break;
        case 0x01:
            st8(Iocore.rs232c + _RS232C.rawmode, dat);
            if ((dat & 0x03) == 0) {
                st32(Iocore.rs232c + _RS232C.mul, 10 * 16);
            } else {
                st32(Iocore.rs232c + _RS232C.mul, (dat >> 1 & 6) + 10);
                if ((dat & 0x10) != 0) {
                    st32(Iocore.rs232c + _RS232C.mul, ld32(Iocore.rs232c + _RS232C.mul) + 2);
                }
                switch (dat & 0xc0) {
                case 0x80:
                    st32(Iocore.rs232c + _RS232C.mul, ld32(Iocore.rs232c + _RS232C.mul) + 3);
                    break;
                case 0xc0:
                    st32(Iocore.rs232c + _RS232C.mul, ld32(Iocore.rs232c + _RS232C.mul) + 4);
                    break;
                default:
                    st32(Iocore.rs232c + _RS232C.mul, ld32(Iocore.rs232c + _RS232C.mul) + 2);
                    break;
                }
                switch (dat & 0x03) {
                case 0x01:
                    st32(Iocore.rs232c + _RS232C.mul, ld32(Iocore.rs232c + _RS232C.mul) >>> 1);
                    break;
                case 0x03:
                    st32(Iocore.rs232c + _RS232C.mul, ld32(Iocore.rs232c + _RS232C.mul) * 32);
                    break;
                default:
                    st32(Iocore.rs232c + _RS232C.mul, ld32(Iocore.rs232c + _RS232C.mul) * 8);
                    break;
                }
            }
            Pit.pit_setrs232cspeed(ldu16(Iocore.pit + _PIT.ch + 2 * _PITCH.SIZEOF + _PITCH.value));
            st8(Iocore.rs232c + _RS232C.pos, ldu8(Iocore.rs232c + _RS232C.pos) + 1 & 0xff);
            break;
        case 0x02:
            if ((dat & 0x40) != 0) {
                // reset
                st8(Iocore.rs232c + _RS232C.pos, 1);
                rs232c_clearerror();
            }
            if ((dat & 0x10) != 0) {
                rs232c_clearerror();
            }
            if ((ldu8(Iocore.rs232c + _RS232C.cmd) & 0x04) == 0 && (dat & 0x04) != 0) {
                if (cm_rs232c != 0) {
                    Fn.I_III(ld32(cm_rs232c + _COMMNG.msg)).call(cm_rs232c, Commng_h.COMMSG_PURGE, Iocore.rs232c + _RS232C.cmd);
                }
            }
            st8(Iocore.rs232c + _RS232C.cmd, dat);
            if (cm_rs232c != 0) {
                Fn.I_III(ld32(cm_rs232c + _COMMNG.msg)).call(cm_rs232c, Commng_h.COMMSG_SETCOMMAND, Iocore.rs232c + _RS232C.cmd);
            }
            break;
        }
    }

    /**
     * I/O 30h データレジスタ Read
     */
    public static int rs232c_i30(int port) {
        int ret = ldu8(Iocore.rs232c + _RS232C.data);
        // FIFOモードでないとき130hは無効
        if ((ldu8(Iocore.rs232cfifo + _RS232CFIFO.port138) & 0x1) == 0 && port == 0x130) {
            return 0xff;
        }
        rs232c_writeretry();
        if (port == 0x130) {
            if (rs232c_buf_rpos == rs232c_buf_wpos) {
                // 無理矢理読む
                if (cm_rs232c != 0 && Fn.I_II(ld32(cm_rs232c + _COMMNG.read)).call(cm_rs232c, rs232c_buf + rs232c_buf_wpos) != 0) {
                    rs232c_buf_wpos = rs232c_buf_wpos + 1 & (1 << 6) - 1;
                    st8(Iocore.rs232c + _RS232C.data, ldu8(rs232c_buf + rs232c_buf_rpos));
                }
            }
        }
        if (rs232c_buf_rpos != rs232c_buf_wpos) {
            rs232c_buf_rpos = rs232c_buf_rpos + 1 & (1 << 6) - 1;
            // バッファ読み取り位置を1進める
            st8(Iocore.rs232c + _RS232C.data, ldu8(rs232c_buf + rs232c_buf_rpos));
        }
        if (port == 0x130) {
            if (rs232c_buf_rpos != rs232c_buf_wpos) {
                // 受信すべきデータがあるか確認
                int bufused = 0;
                // 受信リングバッファ使用量
                // 受信リングバッファの使用状況を取得
                bufused = rs232c_buf_wpos - rs232c_buf_rpos & (1 << 6) - 1;
                st8(Iocore.rs232c + _RS232C.data, ldu8(rs232c_buf + rs232c_buf_rpos));
                // 次のデータを取り出し
                if (bufused > (1 << 6) * 3 / 4) {
                    // バッファ残りが少ないので急いで割り込み
                    // if (sysport.c & 1) {
                    st8(Iocore.rs232cfifo + _RS232CFIFO.irqflag, 2);
                    Pic.pic_setirq(4);
                }
            } else {
                st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) & ~0x2);
                st8(Iocore.rs232cfifo + _RS232CFIFO.irqflag, 3);
                Pic.pic_setirq(4);
            }
        } else {
            int bufused = 0;
            // 受信リングバッファ使用量
            // 受信リングバッファの使用状況を取得
            bufused = rs232c_buf_wpos - rs232c_buf_rpos & (1 << 6) - 1;
            if (bufused > (1 << 6) * 3 / 4) {
                // バッファ残りが少ないので急いで割り込み
                if ((ldu8(Iocore.sysport + _SYSPORT.c) & 1) != 0) {
                    // FIFOモードでないとき、RxREビット（RxRDY割り込み有効）が立っていたら割り込み
                    Pic.pic_setirq(4);
                }
            } else {
                // 余裕があるので次のCallbackのタイミングで割り込み
                st8(Iocore.rs232c + _RS232C.result, ldu8(Iocore.rs232c + _RS232C.result) & ~0x2);
            }
        }
        rs232c_removecounter = 0;
        return ret;
    }

    /**
     * I/O 32h ステータス Read
     */
    public static int rs232c_i32(int port) {
        int ret = 0;
        rs232c_writeretry();
        ret = ldu8(Iocore.rs232c + _RS232C.result);
        ret = ret | (rs232c_geterror() & 7) << 3;
        if ((rs232c_stat() & 0x01) == 0) {
            return ret | 0x80;
        } else {
            return ret | 0x00;
        }
    }

    /**
     * I/O 132h FIFO ラインステータス
     * bit 3～7について UNDOCUMENTED 9801/9821 Vol.2に記載の内容は誤り
     * bit 7: 不明
     * bit 6: ブレイク信号受信
     * bit 5: フレーミングエラー
     * bit 4: オーバーランエラー
     * bit 3: パリティエラー
     * bit 2: RxRDY
     * bit 1: TxRDY
     * bit 0: TxEMP
     */
    public static int rs232c_i132(int port) {
        int ret = 0;
        int err = 0;
        // エラー状態(bit0: パリティ, bit1: オーバーラン, bit2: フレーミング, bit3: ブレーク信号)
        rs232c_writeretry();
        ret = ldu8(Iocore.rs232c + _RS232C.result);
        // bit0: TxRDY, bit1: RxRDY, bit2: TxEMP
        err = rs232c_geterror();
        ret = ret >> 2 & 0x1 | ret << 1 & 0x6 | err << 3 & 0x78;
        if ((rs232c_stat() & 0x01) == 0) {
            return ret | 0x80;
        } else {
            return ret | 0x00;
        }
    }

    public static int rs232c_i134(int port) {
        int ret = 0;
        int stat = rs232c_stat();
        // stat
        // bit 7: ~CI (RI, RING)
        // bit 6: ~CS (CTS)
        // bit 5: ~CD (DCD, RLSD)
        // bit 0: ~DSR (DR)
        if ((~stat & 0x20) != 0) {
            ret = ret | 0x80;
        }
        if ((~stat & 0x80) != 0) {
            ret = ret | 0x40;
        }
        if ((~stat & 0x01) != 0) {
            ret = ret | 0x20;
        }
        if ((~stat & 0x40) != 0) {
            ret = ret | 0x10;
        }
        ret = ret | (rs232c_i134_lastret >> 4 ^ ret) & 0xf;
        // diff
        rs232c_i134_lastret = ret;
        return ret;
    }

    /**
     * I/O 136h FIFO割り込み参照レジスタ
     */
    public static int rs232c_i136(int port) {
        st8(Iocore.rs232cfifo + _RS232CFIFO.port136, ldu8(Iocore.rs232cfifo + _RS232CFIFO.port136) ^ 0x40);
        if (ldu8(Iocore.rs232cfifo + _RS232CFIFO.irqflag) != 0) {
            st8(Iocore.rs232cfifo + _RS232CFIFO.port136, ldu8(Iocore.rs232cfifo + _RS232CFIFO.port136) & ~0xf);
            if (ldu8(Iocore.rs232cfifo + _RS232CFIFO.irqflag) == 3) {
                st8(Iocore.rs232cfifo + _RS232CFIFO.port136, ldu8(Iocore.rs232cfifo + _RS232CFIFO.port136) | 0x6);
            } else if (ldu8(Iocore.rs232cfifo + _RS232CFIFO.irqflag) == 2) {
                st8(Iocore.rs232cfifo + _RS232CFIFO.port136, ldu8(Iocore.rs232cfifo + _RS232CFIFO.port136) | 0x4);
            } else if (ldu8(Iocore.rs232cfifo + _RS232CFIFO.irqflag) == 1) {
                st8(Iocore.rs232cfifo + _RS232CFIFO.port136, ldu8(Iocore.rs232cfifo + _RS232CFIFO.port136) | 0x2);
            }
            st8(Iocore.rs232cfifo + _RS232CFIFO.irqflag, ldu8(Iocore.rs232cfifo + _RS232CFIFO.irqflag) & ~0x7);
            Pic.pic_resetirq(4);
        } else {
            st8(Iocore.rs232cfifo + _RS232CFIFO.port136, ldu8(Iocore.rs232cfifo + _RS232CFIFO.port136) | 0x1);
            Pic.pic_resetirq(4);
        }
        return ldu8(Iocore.rs232cfifo + _RS232CFIFO.port136);
    }

    /**
     * I/O 138h FIFOコントロールレジスタ
     */
    public static void rs232c_o138(int port, int dat) {
        if ((dat & 0x2) != 0) {
        }
        st8(Iocore.rs232cfifo + _RS232CFIFO.port138, dat);
    }

    public static int rs232c_i138(int port) {
        int ret = ldu8(Iocore.rs232cfifo + _RS232CFIFO.port138);
        return ret;
    }

    /**
     * V-FASTモード通信速度設定　関連: pit.c pit_setrs232cspeed
     */
    public static void rs232c_vfast_setrs232cspeed(int value) {
        final int fp = enter(80);
        if (value == 0) {
            leave(fp + 80);
            return;
        }
        if ((ldu8(Iocore.rs232cfifo + _RS232CFIFO.vfast) & 0x80) == 0) {
            leave(fp + 80);
            return;
        }
        // V FASTモードでない場合はなにもしない
        if (cm_rs232c != 0) {
            final int speedtbl = fp + 0;
            init32(speedtbl, 0, 115200, 57600, 38400, 28800, 0, 19200, 0, 14400, 0, 0, 0, 9600, 0, 0, 0);
            // V-FAST通信速度テーブル
            final int newspeed_p = fp + 64;
            st32(newspeed_p, ld32(speedtbl + (ldu8(Iocore.rs232cfifo + _RS232CFIFO.vfast) & 0xf) * 4));
            if (ld32(newspeed_p) != 0) {
                // 通信速度変更
                Fn.I_III(ld32(cm_rs232c + _COMMNG.msg)).call(cm_rs232c, Commng_h.COMMSG_CHANGESPEED, newspeed_p);
            } else {
                // V-FAST通信速度テーブルにないとき、通常の速度設定にする
                int pitch = 0;
                pitch = Iocore.pit + _PIT.ch + 2 * _PITCH.SIZEOF;
                Pit.pit_setrs232cspeed(ldu16(pitch + _PITCH.value));
            }
        }
        leave(fp + 80);
    }

    /**
     * V-FASTモードレジスタ
     */
    public static void rs232c_o13a(int port, int dat) {
        if ((ldu8(Iocore.rs232cfifo + _RS232CFIFO.vfast) & 0x80) != 0 && (dat & 0x80) == 0) {
            int pitch = 0;
            // V FASTモード解除
            st8(Iocore.rs232cfifo + _RS232CFIFO.vfast, dat);
            pitch = Iocore.pit + _PIT.ch + 2 * _PITCH.SIZEOF;
            Pit.pit_setrs232cspeed(ldu16(pitch + _PITCH.value));
        } else {
            // V FASTモードセット
            st8(Iocore.rs232cfifo + _RS232CFIFO.vfast, dat);
            rs232c_vfast_setrs232cspeed(ldu8(Iocore.rs232cfifo + _RS232CFIFO.vfast));
        }
        st8(Iocore.rs232cfifo + _RS232CFIFO.irqflag, ldu8(Iocore.rs232cfifo + _RS232CFIFO.irqflag) & ~0x7);
    }

    public static int rs232c_i13a(int port) {
        int ret = ldu8(Iocore.rs232cfifo + _RS232CFIFO.vfast);
        return ret;
    }

    public static void rs232c_reset(int pConfig) {
        Commng.commng_destroy(cm_rs232c);
        cm_rs232c = 0;
        st8(Iocore.rs232c + _RS232C.result, 0x05);
        st8(Iocore.rs232c + _RS232C.data, 0xff);
        st8(Iocore.rs232c + _RS232C.send, 1);
        st8(Iocore.rs232c + _RS232C.pos, 0);
        st8(Iocore.rs232c + _RS232C.cmd, 0x27);
        // デフォルトで送受信許可
        st8(Iocore.rs232c + _RS232C.cmd, 0);
        st8(Iocore.rs232c + _RS232C.cmdvalid, 1);
        // ステートセーブ互換性維持用
        st8(Iocore.rs232c + _RS232C.reserved, 0);
        st32(Iocore.rs232c + _RS232C.dummyinst, 0);
        st32(Iocore.rs232c + _RS232C.mul, 10 * 16);
        st8(Iocore.rs232c + _RS232C.rawmode, 0);
        Libc.memset(Iocore.rs232cfifo, 0, _RS232CFIFO.SIZEOF);
        if (cm_rs232c == 0) {
            cm_rs232c = Commng.commng_create(Commng_h.COMCREATE_SERIAL, 1 == 1 ? 1 : 0);
        }
    }

    public static void rs232c_bind() {
        Iocore.iocore_attachsysoutex(0x0030, 0x0cf1, rs232co30, 2);
        Iocore.iocore_attachsysinpex(0x0030, 0x0cf1, rs232ci30, 2);
        Iocore.iocore_attachout(0x130, fp_rs232c_o30);
        Iocore.iocore_attachinp(0x130, fp_rs232c_i30);
        Iocore.iocore_attachout(0x132, fp_rs232c_o32);
        Iocore.iocore_attachinp(0x132, fp_rs232c_i132);
        // iocore_attachout(0x134, rs232c_o134);
        Iocore.iocore_attachinp(0x134, fp_rs232c_i134);
        // iocore_attachout(0x136, rs232c_o136);
        Iocore.iocore_attachinp(0x136, fp_rs232c_i136);
        Iocore.iocore_attachout(0x138, fp_rs232c_o138);
        Iocore.iocore_attachinp(0x138, fp_rs232c_i138);
        Iocore.iocore_attachout(0x13a, fp_rs232c_o13a);
        Iocore.iocore_attachinp(0x13a, fp_rs232c_i13a);
        // ステートセーブ互換性維持用
        if (ldu8(Iocore.rs232c + _RS232C.cmdvalid) == 0) {
            st8(Iocore.rs232c + _RS232C.cmd, 0x27);
            // デフォルトで送受信許可
            st8(Iocore.rs232c + _RS232C.cmdvalid, 1);
        }
    }
}

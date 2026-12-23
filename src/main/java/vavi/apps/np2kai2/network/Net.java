// ported from np2kai: network/net.c

package vavi.apps.np2kai2.network;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2NET;
import vavi.apps.np2kai2.struct.ifreq;
import vavi.apps.np2kai2.struct.ifreq_anon;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * net.c
 */
@SuppressWarnings("unused")
public final class Net {

    private Net() {}

    public static final int np2net = alloc(NP2NET.SIZEOF, 4);
    public static final int np2net_tapName = alloc(4096, 4);
    public static int np2net_hThreadexit = 0;
    /**
     * for Linux
     */
    public static int np2net_hTap = -1;
    public static int np2net_hThreadE = 0;
    public static final int np2net_hThreadR = alloc(4, 4);
    public static final int np2net_hThreadW = alloc(4, 4);
    public static int np2net_thread_eventhandle = 0;
    public static final int np2net_membuf = alloc(2097152, 4);
    public static final int np2net_membuflen = alloc(512, 4);
    public static int np2net_membuf_readpos = 0;
    public static int np2net_membuf_writepos = 0;
    public static int np2net_pmm = 0;
    public static int np2net_highspeedmode = 0;
    public static int np2net_highspeeddatacount = 0;

    public static final int fp_np2net_ThreadFuncR = fn((Fn.I_I) Net::np2net_ThreadFuncR);
    public static final int fp_np2net_ThreadFuncW = fn((Fn.I_I) Net::np2net_ThreadFuncW);
    public static final int fp_np2net_bind = fn((Fn.V_) Net::np2net_bind);
    public static final int fp_np2net_default_recieve_packet = fn((Fn.V_II) Net::np2net_default_recieve_packet);
    public static final int fp_np2net_default_send_packet = fn((Fn.V_II) Net::np2net_default_send_packet);
    public static final int fp_np2net_reset = fn((Fn.V_I) Net::np2net_reset);

    static final int s_0 = cstr("TAP-Win32: ReadFile err");
    static final int s_1 = cstr("/dev/net/tun");
    static final int s_2 = cstr("tap%d");

    /**
     * for Linux
     * パケットデータを TAP へ書き出す
     */
    public static int doWriteTap(int hTap, int pSendBuf, int len) {
        int dwWriteLen = 0;
        if ((dwWriteLen = Libc.write(hTap, pSendBuf, len)) == 0xffffffff) {
            return -1;
        }
        // TRACEOUT(("LGY-98: send %u bytes\n", dwWriteLen));
        return 0;
    }

    /**
     * パケットデータをバッファに送る（実際の送信はnp2net_ThreadFuncW内で行われる）
     */
    public static int sendDataToBuffer(int pSendBuf, int len) {
        if (Integer.compareUnsigned(len, 16 * 1024) > 0) {
            return 1;
        }
        if (np2net_membuf_readpos == (np2net_membuf_writepos + 1) % 128) {
            np2net_highspeedmode = 1;
            while (np2net_membuf_readpos == (np2net_membuf_writepos + 1) % 128) {
                // Sleep(0); // バッファがいっぱいなので待つ
                return 1;
            }
        }
        if (Integer.compareUnsigned(16 * 1024, len) < 0) {
            return 1;
        }
        Libc.memcpy(np2net_membuf + np2net_membuf_writepos * 16384, pSendBuf, len);
        st32(np2net_membuflen + np2net_membuf_writepos * 4, len);
        np2net_membuf_writepos = (np2net_membuf_writepos + 1) % 128;
        return 0;
    }

    /**
     * パケット送信時に呼ばれる（デフォルト処理）
     */
    public static void np2net_default_send_packet(int buf, int size) {
        sendDataToBuffer(buf, size);
    }

    /**
     * パケット受信時に呼ばれる（デフォルト処理）
     */
    public static void np2net_default_recieve_packet(int buf, int size) {
    }

    /**
     * for Linux
     * 非同期で通信してみる（Write）
     */
    public static int np2net_ThreadFuncW(int thdata) {
        while (np2net_hThreadexit == 0) {
            if (ld32(np2net + NP2NET.recieve_packet) != fp_np2net_default_recieve_packet) {
                if (np2net_membuf_readpos != np2net_membuf_writepos) {
                    doWriteTap(np2net_hTap, np2net_membuf + np2net_membuf_readpos * 16384, ld32(np2net_membuflen + np2net_membuf_readpos * 4));
                    np2net_membuf_readpos = (np2net_membuf_readpos + 1) % 128;
                } else {
                    Libc.sched_yield();
                }
            } else {
                Libc.sleep(1000);
            }
        }
        return 0;
    }

    /**
     * 非同期で通信してみる（Read）
     */
    public static int np2net_ThreadFuncR(int thdata) {
        final int fp = enter(16384);
        int dwLen = 0;
        final int np2net_Buf = fp + 0;
        while (np2net_hThreadexit == 0) {
            if (Integer.compareUnsigned(dwLen = Libc.read(np2net_hTap, np2net_Buf, 16 * 1024), 0) < 0) {
                // 読み取りエラー
                Libc.printf(s_0, 0);
                Libc.sched_yield();
            } else {
                // 読み取り成功
                if (dwLen != 0) {
                    // TRACEOUT(("LGY-98: recieve %u bytes\n", dwLen));
                    Fn.V_II(ld32(np2net + NP2NET.recieve_packet)).call(np2net_Buf, dwLen);
                    // 受信できたので通知する
                    np2net_highspeeddatacount += dwLen;
                } else {
                    Libc.sched_yield();
                }
            }
        }
        leave(fp + 16384);
        return 0;
    }

    /**
     * TAPデバイスを閉じる
     */
    public static void np2net_closeTAP() {
        // TAP デバイスを非アクティブに
        if (np2net_hTap >= 0) {
            if (np2net_hThreadE != 0) {
                np2net_hThreadexit = 1;
                Libc.pthread_join(ld32(np2net_hThreadR), 0);
                Libc.pthread_join(ld32(np2net_hThreadW), 0);
                np2net_membuf_readpos = np2net_membuf_writepos;
                np2net_hThreadexit = 0;
                st32(np2net_hThreadR, 0);
                st32(np2net_hThreadW, 0);
                np2net_hThreadE = 0;
            }
            Libc.close(np2net_hTap);
            np2net_hTap = -1;
        }
    }

    /**
     * TAPデバイスを開く
     */
    public static int np2net_openTAP(int tapname) {
        final int fp = enter(32);
        // 指定された表示名から TAP の GUID を得る
        // TAP デバイスを開く
        // TAP デバイスをアクティブに
        final int ifr = fp + 0;
        np2net_hTap = Libc.open(s_1, 2, 0);
        if (np2net_hTap < 0) {
            leave(fp + 32);
            return 2;
        }
        Libc.memset(ifr, 0, ifreq.SIZEOF);
        st16(ifr + ifreq.ifr_ifru + ifreq_anon.ifru_flags, 2 | 0x1000);
        Libc.strcpy(ifr + ifreq.ifr_name, s_2);
        if (Libc.ioctl(np2net_hTap, 0x400454ca, va(ifr)) < 0) {
            np2net_closeTAP();
            leave(fp + 32);
            return 3;
        }
        if (Libc.pthread_create(np2net_hThreadR, 0, fp_np2net_ThreadFuncR, 0) != 0) {
            np2net_closeTAP();
            leave(fp + 32);
            return 3;
        }
        if (Libc.pthread_create(np2net_hThreadW, 0, fp_np2net_ThreadFuncW, 0) != 0) {
            np2net_closeTAP();
            leave(fp + 32);
            return 3;
        }
        // defined(_WINDOWS)
        leave(fp + 32);
        return 0;
    }

    /**
     * NP2起動時の処理
     */
    public static void np2net_init() {
        // defined(NP2_WIN)
        Libc.memset(np2net_tapName, 0, 4096);
        st32(np2net + NP2NET.send_packet, fp_np2net_default_send_packet);
        st32(np2net + NP2NET.recieve_packet, fp_np2net_default_recieve_packet);
    }

    /**
     * リセット時に呼ばれる？
     */
    public static void np2net_reset(int pConfig) {
        Libc.strcpy(np2net_tapName, pConfig + NP2CFG.np2nettap);
        if (ldu8(pConfig + NP2CFG.uselgy98) != 0) {
            // XXX: 使われていないならTAPデバイスはオープンしない
            np2net_openTAP(np2net_tapName);
        }
    }

    /**
     * リセット時に呼ばれる？（np2net_resetより後・iocore_attach〜が使える）
     */
    public static void np2net_bind() {
    }

    /**
     * NP2終了時の処理
     */
    public static void np2net_shutdown() {
        np2net_hThreadexit = 1;
        np2net_closeTAP();
        Lgy98.lgy98_shutdown();
    }
}

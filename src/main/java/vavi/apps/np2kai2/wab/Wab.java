// ported from np2kai: wab/wab.c

package vavi.apps.np2kai2.wab;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.common.Bmpdata;
import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.io.Iocore;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.sdl.Dosio;
import vavi.apps.np2kai2.sdl.Ini;
import vavi.apps.np2kai2.sdl.Ini_h;
import vavi.apps.np2kai2.sdl.Np2;
import vavi.apps.np2kai2.sdl.Scrnmng;
import vavi.apps.np2kai2.struct.BMPDATA;
import vavi.apps.np2kai2.struct.BMPFILE;
import vavi.apps.np2kai2.struct.BMPINFO;
import vavi.apps.np2kai2.struct.DSYNC;
import vavi.apps.np2kai2.struct.GA1280A;
import vavi.apps.np2kai2.struct.INITBL;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2WAB;
import vavi.apps.np2kai2.struct.NP2WABCFG;
import vavi.apps.np2kai2.struct.NP2WABWND;
import vavi.apps.np2kai2.struct.RECT;
import vavi.apps.np2kai2.vram.Dispsync;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * wab.c
 */
@SuppressWarnings("unused")
public final class Wab {

    private Wab() {}

    public static final int np2wab = alloc(NP2WAB.SIZEOF, 4);
    public static final int np2wabwnd = alloc(NP2WABWND.SIZEOF, 4);
    public static final int np2wabcfg = alloc(NP2WABCFG.SIZEOF, 4);
    public static final int g_Name = alloc(100, 4);
    public static int ga_exitThread = 0;
    public static int ga_threadmode = 1;
    public static int ga_lastwabwidth = 640;
    public static int ga_lastwabheight = 480;
    public static int ga_reqChangeWindowSize = 0;
    public static int ga_reqChangeWindowSize_w = 0;
    public static int ga_reqChangeWindowSize_h = 0;
    public static int ga_lastscalemode = 0;
    public static int ga_lastrealwidth = 0;
    public static int ga_lastrealheight = 0;
    public static int ga_screenupdated = 0;
    public static int np2wab_forceupdateflag = 0;
    public static final int np2wab_dirtyrect = alloc(RECT.SIZEOF, 4);
    public static final int s_wabwndini = alloc(5 * INITBL.SIZEOF, 4);

    public static final int fp_np2wab_bind = fn((Fn.V_) Wab::np2wab_bind);
    public static final int fp_np2wab_ifac = fn((Fn.I_I) Wab::np2wab_ifac);
    public static final int fp_np2wab_ofac = fn((Fn.V_II) Wab::np2wab_ofac);
    public static final int fp_np2wab_reset = fn((Fn.V_I) Wab::np2wab_reset);

    /** initial values of the static data */
    public static void init_() {
        stz(g_Name, "NP2 Window Accelerator");
        stz(s_wabwndini + INITBL.item, "WindposX");
        st16(s_wabwndini + INITBL.itemtype, Ini_h.INITYPE_SINT32);
        st32(s_wabwndini + INITBL.value, np2wabcfg + NP2WABCFG.posx);
        stz(s_wabwndini + 1 * INITBL.SIZEOF + INITBL.item, "WindposY");
        st16(s_wabwndini + 1 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_SINT32);
        st32(s_wabwndini + 1 * INITBL.SIZEOF + INITBL.value, np2wabcfg + NP2WABCFG.posy);
        stz(s_wabwndini + 2 * INITBL.SIZEOF + INITBL.item, "MULTIWND");
        st16(s_wabwndini + 2 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(s_wabwndini + 2 * INITBL.SIZEOF + INITBL.value, np2wabcfg + NP2WABCFG.multiwindow);
        stz(s_wabwndini + 3 * INITBL.SIZEOF + INITBL.item, "MULTHREAD");
        st16(s_wabwndini + 3 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(s_wabwndini + 3 * INITBL.SIZEOF + INITBL.value, np2wabcfg + NP2WABCFG.multithread);
        stz(s_wabwndini + 4 * INITBL.SIZEOF + INITBL.item, "HALFTONE");
        st16(s_wabwndini + 4 * INITBL.SIZEOF + INITBL.itemtype, Ini_h.INITYPE_BOOL);
        st32(s_wabwndini + 4 * INITBL.SIZEOF + INITBL.value, np2wabcfg + NP2WABCFG.halftone);
    }

    public static void np2wab_setDirtyRect(int r) {
        copy(np2wab_dirtyrect, r, RECT.SIZEOF);
    }

    public static int wab_tryenter_criticalsection() {
        return 1 == 1 ? 1 : 0;
    }

    public static void wab_enter_criticalsection() {
    }

    public static void wab_leave_criticalsection() {
    }

    public static void wab_init_criticalsection() {
    }

    public static void wab_delete_criticalsection() {
    }

    /**
     * 設定読み込み
     */
    public static void wabwin_readini() {
        final int fp = enter(4096);
        final int szPath = fp + 0;
        Libc.memset(np2wabcfg, 0, NP2WABCFG.SIZEOF);
        st32(np2wabcfg + NP2WABCFG.posx, 0);
        st32(np2wabcfg + NP2WABCFG.posy, 0);
        st32(np2wabcfg + NP2WABCFG.multithread, 1);
        st32(np2wabcfg + NP2WABCFG.multiwindow, 0);
        st32(np2wabcfg + NP2WABCFG.halftone, 0);
        Milstr.milutf8_ncpy(szPath, Np2.modulefile, 4096);
        Ini.ini_read(szPath, g_Name, s_wabwndini, 5 * INITBL.SIZEOF / INITBL.SIZEOF);
        leave(fp + 4096);
    }

    /**
     * 設定書き込み
     */
    public static void np2wab_forceupdate() {
        np2wab_forceupdateflag = 1;
        ga_screenupdated = 0;
    }

    /**
     * 設定書き込み
     */
    public static void wabwin_writeini() {
        final int fp = enter(16384);
        if (ld32(np2wabcfg + NP2WABCFG.readonly) == 0) {
            final int szPath = fp + 0;
            Milstr.milutf8_ncpy(szPath, Np2.modulefile, 16384);
            Ini.ini_write(szPath, g_Name, s_wabwndini, 5 * INITBL.SIZEOF / INITBL.SIZEOF);
        }
        leave(fp + 16384);
    }

    /**
     * 画面サイズ設定
     */
    public static void np2wab_setScreenSize(int width, int height) {
        int bufWidth = 0;
        int bufHeight = 0;
        if (width < 32 || height < 32) {
            width = 640;
            height = 480;
        }
        if (ld32(np2wabwnd + NP2WABWND.multiwindow) != 0) {
        } else {
            // 統合モードならエミュレーション領域サイズを更新する
            st32(np2wab + NP2WAB.wndWidth, ga_lastwabwidth = width);
            st32(np2wab + NP2WAB.wndHeight, ga_lastwabheight = height);
            if ((ldu8(np2wab + NP2WAB.relay) & 0x3) != 0) {
                Scrnmng.scrnmng_setwidth(0, width);
                Scrnmng.scrnmng_setheight(0, height);
                Scrnmng.scrnmng_updatefsres();
            }
        }
        // バッファサイズ変更が必要なら変更
        bufWidth = width > 640 ? width : 640;
        bufHeight = height > 480 ? height : 480;
        // とりあえずパレットは更新しておく
        st8(np2wab + NP2WAB.paletteChanged, 1);
        // 画面更新
        np2wab_forceupdateflag = 1;
    }

    /**
     * 画面サイズ設定マルチスレッド対応版（すぐに更新できない場合はnp2wab.ready=0に）
     */
    public static void np2wab_setScreenSizeMT(int width, int height) {
        if (ga_threadmode == 0) {
            // マルチスレッドモードでなければ直接呼び出し
            np2wab_setScreenSize(width, height);
            ga_lastrealwidth = width;
            ga_lastrealheight = height;
        } else {
            // マルチスレッドモードなら画面サイズ変更要求を出す
            ga_reqChangeWindowSize_w = width;
            ga_reqChangeWindowSize_h = height;
            ga_reqChangeWindowSize = 1;
            st32(np2wabwnd + NP2WABWND.ready, 0);
        }
        // 画面更新
        np2wab_forceupdateflag = 1;
    }

    /**
     * ウィンドウアクセラレータ別窓を等倍サイズに戻す
     */
    public static void np2wab_resetscreensize() {
        if (ld32(np2wabwnd + NP2WABWND.multiwindow) != 0) {
        }
        // 画面更新
        np2wab_forceupdateflag = 1;
    }

    public static void np2wab_drawWABWindow() {
        int scalemode = 0;
        int srcwidth = ld32(np2wab + NP2WAB.realWidth);
        int srcheight = ld32(np2wab + NP2WAB.realHeight);
        if (ga_lastrealwidth != srcwidth || ga_lastrealheight != srcheight) {
            // 解像度が変わっていたらウィンドウサイズも変える
            if (ga_reqChangeWindowSize == 0) {
                st8(np2wab + NP2WAB.paletteChanged, 1);
                np2wab_setScreenSizeMT(srcwidth, srcheight);
            }
            if (ld32(np2wabwnd + NP2WABWND.ready) == 0) {
                return;
            }
        }
        if (ld32(np2wabwnd + NP2WABWND.multiwindow) != 0) {
            // 別窓モード判定
            scalemode = ld32(np2wab + NP2WAB.wndWidth) != srcwidth || ld32(np2wab + NP2WAB.wndHeight) != srcheight ? 1 : 0;
            if (ga_lastscalemode != scalemode) {
                // 画面スケールが変わりました
                if (scalemode != 0) {
                }
                ga_lastscalemode = scalemode;
                st8(np2wab + NP2WAB.paletteChanged, 1);
            }
            if (scalemode != 0) {
                // 拡大縮小転送。とりあえず画面比は維持
                if (ld32(np2wab + NP2WAB.wndWidth) * srcheight > srcwidth * ld32(np2wab + NP2WAB.wndHeight)) {
                    // 横長
                    int dstw = srcwidth * ld32(np2wab + NP2WAB.wndHeight) / srcheight;
                    int dsth = ld32(np2wab + NP2WAB.wndHeight);
                    int mgnw = ld32(np2wab + NP2WAB.wndWidth) - dstw;
                    int shx = 0;
                    if ((mgnw & 0x1) != 0) {
                        shx = 1;
                    }
                    mgnw = mgnw >> 1;
                } else if (ld32(np2wab + NP2WAB.wndWidth) * srcheight < srcwidth * ld32(np2wab + NP2WAB.wndHeight)) {
                    // 縦長
                    int dstw = ld32(np2wab + NP2WAB.wndWidth);
                    int dsth = srcheight * ld32(np2wab + NP2WAB.wndWidth) / srcwidth;
                    int mgnh = ld32(np2wab + NP2WAB.wndHeight) - dsth;
                    int shy = 0;
                    if ((mgnh & 0x1) != 0) {
                        shy = 1;
                    }
                    mgnh = mgnh >> 1;
                }
            }
        } else {
            // DirectDrawに描かせる
            // scrnmng_blthdc(np2wabwnd.hDCBuf);
            // DirectDraw Surfaceに転送
            Scrnmng.scrnmng_blthdc();
            st32(np2wab_dirtyrect + RECT.left, 0);
            st32(np2wab_dirtyrect + RECT.right, 0);
            st32(np2wab_dirtyrect + RECT.top, 0);
            st32(np2wab_dirtyrect + RECT.bottom, 0);
        }
    }

    /**
     * 同期描画（ga_threadmodeが偽）
     */
    public static void np2wab_drawframe() {
        // マルチスレッドじゃない場合はここで描画処理
        if (ldu8(Ga1280a.ga1280a + GA1280A.active) != 0 ? Ga1280a.ga1280a_drawGraphic() != 0 : Fn.I_(ld32(np2wabwnd + NP2WABWND.drawframe)).call() != 0) {
            np2wab_drawWABWindow();
            if (ld32(np2wabwnd + NP2WABWND.multiwindow) == 0) {
                Scrnmng.scrnmng_bltwab();
                Scrnmng.scrnmng_update();
            }
        }
    }

    /**
     * 画面出力リレー制御
     */
    public static void np2wab_ofac(int port, int dat) {
        dat = dat & ~0xfc;
        if (ld32(np2wab + NP2WAB.relaystateext) != dat) {
            st32(np2wab + NP2WAB.relaystateext, dat & 0x3);
            np2wab_setRelayState((ld32(np2wab + NP2WAB.relaystateint) | ld32(np2wab + NP2WAB.relaystateext)) & 0xff);
        }
    }

    public static int np2wab_ifac(int port) {
        // TRACEOUT(("WAB: inp FACh get relay %04X", port));
        return (0xfc | ld32(np2wab + NP2WAB.relaystateext)) & 0xff;
    }

    public static void np2wab_init() {
        // クリティカルセクション初期化
        wab_init_criticalsection();
        //  専用INIセクション読み取り
        // wabwin_readini();
        // 後々要る物を保存しておく
        // ウィンドウアクセラレータ別窓を作る
        // HWNDとかHDCとかバッファ用ビットマップとかを先に作っておく
        st32(np2wabwnd + NP2WABWND.pBuffer, Libc.malloc(4096 * 4096 * 4));
    }

    /**
     * リセット時に呼ばれる？
     */
    public static void np2wab_reset(int pConfig) {
        // マルチスレッドモードなら先にスレッド処理を終了させる
        // while(((int)ResumeThread(ga_hThread))>0);
        // while(WaitForSingleObject(ga_hThread, 200)==WAIT_TIMEOUT){
        // ResumeThread(ga_hThread);
        // }
        // 描画を停止して設定初期化
        st32(np2wabwnd + NP2WABWND.ready, 0);
        ga_lastscalemode = 0;
        ga_lastrealwidth = 0;
        ga_lastrealheight = 0;
        ga_screenupdated = 0;
        st32(np2wab + NP2WAB.lastWidth, 0);
        st32(np2wab + NP2WAB.lastHeight, 0);
        st32(np2wab + NP2WAB.realWidth, 0);
        st32(np2wab + NP2WAB.realHeight, 0);
        st32(np2wab + NP2WAB.relaystateint, 0);
        st32(np2wab + NP2WAB.relaystateext, 0);
        np2wab_setRelayState((ld32(np2wab + NP2WAB.relaystateint) | ld32(np2wab + NP2WAB.relaystateext)) & 0xff);
        if (ld32(np2wabwnd + NP2WABWND.curWidth) != 640 || ld32(np2wabwnd + NP2WABWND.curHeight) != 480) {
            st32(np2wabwnd + NP2WABWND.curWidth, 640);
            st32(np2wabwnd + NP2WABWND.curHeight, 480);
        }
        // 設定値更新とか
        st32(np2wab + NP2WAB.wndWidth, 640);
        st32(np2wab + NP2WAB.wndHeight, 480);
        st32(np2wab + NP2WAB.fps, 60);
        ga_lastwabwidth = 0;
        ga_lastwabheight = 0;
        ga_reqChangeWindowSize = 0;
        // パレットを更新させる
        st8(np2wab + NP2WAB.paletteChanged, 1);
    }

    /**
     * リセット時に呼ばれる？（np2net_resetより後・iocore_attach〜が使える）
     */
    public static void np2wab_bind() {
        // マルチスレッドモードなら先にスレッド処理を終了させる
        // while(((int)ResumeThread(ga_hThread))>0);
        // while(WaitForSingleObject(ga_hThread, 200)==WAIT_TIMEOUT){
        // ResumeThread(ga_hThread);
        // }
        // I/Oポートマッピング（FAChは内蔵リレー切り替え）
        Iocore.iocore_attachout(0xfac, fp_np2wab_ofac);
        Iocore.iocore_attachinp(0xfac, fp_np2wab_ifac);
        // 設定値更新とか
        st32(np2wabwnd + NP2WABWND.multiwindow, ld32(np2wabcfg + NP2WABCFG.multiwindow));
        ga_threadmode = ld32(np2wabcfg + NP2WABCFG.multithread);
        //  画面消去
        // BitBlt(np2wabwnd.hDCBuf , 0 , 0 , WAB_MAX_WIDTH , WAB_MAX_HEIGHT , NULL , 0 , 0 , BLACKNESS);
        // scrnmng_blthdc(np2wabwnd.hDCBuf);
        // マルチスレッドモードならスレッド開始
        // パレットを更新させる
        st8(np2wab + NP2WAB.paletteChanged, 1);
        // 描画再開
        st32(np2wabwnd + NP2WABWND.ready, 1);
    }

    public static void np2wab_unbind() {
        Iocore.iocore_detachout(0xfac);
        Iocore.iocore_detachinp(0xfac);
    }

    /**
     * NP2終了時の処理
     */
    public static void np2wab_shutdown() {
        // マルチスレッドモードなら先にスレッド処理を終了させる
        // while(((int)ResumeThread(ga_hThread))>0);
        // if(WaitForSingleObject(ga_hThread, 1000)==WAIT_TIMEOUT){
        // ResumeThread(ga_hThread);
        // }
        // 諦めて強制終了
        // いろいろ解放
        Libc.free(ld32(np2wabwnd + NP2WABWND.pBuffer));
        // クリティカルセクション破棄
        wab_delete_criticalsection();
    }

    /**
     * 内蔵ディスプレイ切り替えリレー状態を設定する。stateのbit0は外部ｱｸｾﾗ(=1)/内蔵ｱｸｾﾗ(=0)切替、bit1は内蔵ｱｸｾﾗ(=1)/98ｸﾞﾗﾌ(=0)切替。他は0。
     * 外部・内部の区別をしていないので事実上どちらかのビットが1ならアクセラレータ表示になる
     */
    public static void np2wab_setRelayState(int state) {
        // bit0,1が変化しているか確認
        if ((ldu8(np2wab + NP2WAB.relay) & 0x3) != (state & 0x3)) {
            st8(np2wab + NP2WAB.relay, state & 0x3);
            if ((state & 0x3) != 0) {
                // リレーがON
                // カチッ
                if (ldu8(Pccore.np2cfg + NP2CFG.wabasw) == 0) {
                    Wab_rly.wabrly_switch();
                }
                // カチッ
                if (ld32(np2wabwnd + NP2WABWND.multiwindow) != 0) {
                } else {
                    // 統合モードなら画面を乗っ取る
                    {
                        np2wab_setScreenSize(ga_lastwabwidth, ga_lastwabheight);
                    }
                }
            } else {
                // リレーがOFF
                // カチッ
                if (ldu8(Pccore.np2cfg + NP2CFG.wabasw) == 0) {
                    Wab_rly.wabrly_switch();
                }
                // カチッ
                if (ld32(np2wabwnd + NP2WABWND.multiwindow) != 0) {
                    // 別窓モードなら別窓を消す
                    st32(np2wab + NP2WAB.lastWidth, 0);
                    st32(np2wab + NP2WAB.lastHeight, 0);
                } else {
                    // 統合モードなら画面を戻す
                    st32(np2wab + NP2WAB.lastWidth, 0);
                    st32(np2wab + NP2WAB.lastHeight, 0);
                    // XXX: 画面サイズを乗っ取る前に戻す
                    Scrnmng.scrnmng_setwidth(ld32(Dispsync.dsync + DSYNC.scrnxpos), ld32(Dispsync.dsync + DSYNC.scrnxmax));
                    // XXX: 画面幅を乗っ取る前に戻す
                    Scrnmng.scrnmng_setheight(0, ld32(Dispsync.dsync + DSYNC.scrnymax));
                    // XXX: 画面高さを乗っ取る前に戻す
                    Scrnmng.scrnmng_updatefsres();
                }
            }
        }
    }

    /**
     * ウィンドウアクセラレータ画面をBMPで取得
     */
    public static int np2wab_getbmp(int lpbf, int lpbi, int lplppal, int lplppixels) {
        final int fp = enter(112);
        final int bd = fp + 0;
        final int bf = fp + 12;
        int pos = 0;
        final int bi = fp + 28;
        final int bitmp = fp + 68;
        int align = 0;
        // int			r;
        // int			x;
        int dstpix = 0;
        int lpbits = 0;
        int buf = 0;
        int bufWidth = 0;
        int bufHeight = 0;
        // 24bit固定
        st32(bd + BMPDATA.width, ld32(np2wab + NP2WAB.wndWidth));
        st32(bd + BMPDATA.height, ld32(np2wab + NP2WAB.wndHeight));
        st32(bd + BMPDATA.bpp, 24);
        // Bitmap File
        Libc.memset(bf, 0, BMPFILE.SIZEOF);
        st8(bf + BMPFILE.bfType, 'B');
        st8(bf + BMPFILE.bfType + 1, 'M');
        pos = BMPFILE.SIZEOF + BMPINFO.SIZEOF;
        st8(bf + BMPFILE.bfOffBits, pos & 0xff);
        st8(bf + BMPFILE.bfOffBits + 1, pos >>> 8 & 0xff);
        st8(bf + BMPFILE.bfOffBits + 2, pos >>> 16 & 0xff);
        st8(bf + BMPFILE.bfOffBits + 3, pos >>> 24);
        // Bitmap Info
        Bmpdata.bmpdata_setinfo(bi, bd);
        st8(bi + BMPINFO.biClrImportant, 0);
        st8(bi + BMPINFO.biClrImportant + 1, 0 >> 8);
        st8(bi + BMPINFO.biClrImportant + 2, 0 >> 16);
        st8(bi + BMPINFO.biClrImportant + 3, 0 >> 24);
        align = Bmpdata.bmpdata_getalign(bi);
        Libc.memcpy(lpbi, bi, BMPINFO.SIZEOF);
        st32(lplppal, Libc.malloc(0));
        // freeで解放されても大丈夫なように（大抵NULLが入る）
        // Bitmap File (size)
        st8(bf + BMPFILE.bfSize, BMPFILE.SIZEOF + BMPINFO.SIZEOF + 0 + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) & 0xff);
        st8(bf + BMPFILE.bfSize + 1, BMPFILE.SIZEOF + BMPINFO.SIZEOF + 0 + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) >>> 8 & 0xff);
        st8(bf + BMPFILE.bfSize + 2, BMPFILE.SIZEOF + BMPINFO.SIZEOF + 0 + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) >>> 16 & 0xff);
        st8(bf + BMPFILE.bfSize + 3, BMPFILE.SIZEOF + BMPINFO.SIZEOF + 0 + Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height) >>> 24);
        Libc.memcpy(lpbf, bf, BMPFILE.SIZEOF);
        st32(lplppixels, Libc.malloc(Bmpdata.bmpdata_getalign(bi) * ld32(bd + BMPDATA.height)));
        dstpix = ld32(lplppixels);
        // Copy Pixels
        copy(bitmp, bi, BMPINFO.SIZEOF);
        bufWidth = ld32(np2wabwnd + NP2WABWND.curWidth);
        bufHeight = ld32(np2wabwnd + NP2WABWND.curHeight);
        st8(bitmp + BMPINFO.biWidth, bufWidth & 0xff);
        st8(bitmp + BMPINFO.biWidth + 1, bufWidth >> 8 & 0xff);
        st8(bitmp + BMPINFO.biWidth + 2, bufWidth >> 16 & 0xff);
        st8(bitmp + BMPINFO.biWidth + 3, bufWidth >> 24 & 0xff);
        st8(bitmp + BMPINFO.biHeight, bufHeight & 0xff);
        st8(bitmp + BMPINFO.biHeight + 1, bufHeight >> 8 & 0xff);
        st8(bitmp + BMPINFO.biHeight + 2, bufHeight >> 16 & 0xff);
        st8(bitmp + BMPINFO.biHeight + 3, bufHeight >> 24 & 0xff);
        buf = lpbits + (bufHeight - ld32(bd + BMPDATA.height)) * bufWidth * ld32(bd + BMPDATA.bpp) / 8;
        do {
            int i = 0;
            for (i = 0; i < ld32(np2wab + NP2WAB.wndWidth); i++) {
                st8(dstpix + i * 3, ldu8(buf + i * 4));
                st8(dstpix + (i * 3 + 1), ldu8(buf + (i * 4 + 1)));
                st8(dstpix + (i * 3 + 2), ldu8(buf + (i * 4 + 2)));
            }
            dstpix += ld32(np2wab + NP2WAB.wndWidth) * 3;
            buf -= ld32(np2wab + NP2WAB.wndWidth) * 4;
        } while (st32(bd + BMPDATA.height, ld32(bd + BMPDATA.height) - 1) != 0);
        leave(fp + 112);
        return Common_h.SUCCESS;
    }

    /**
     * ウィンドウアクセラレータ画面をBMPで保存
     */
    public static int np2wab_writebmp(int filename) {
        final int fp = enter(64);
        int fh = 0;
        final int bf = fp + 0;
        final int bi = fp + 16;
        final int lppal_p = fp + 56;
        final int lppixels_p = fp + 60;
        int pixelssize = 0;
        L2: {
            L1: {
                fh = Dosio.file_create(filename);
                if (fh == 0) {
                    break L2;
                }
                np2wab_getbmp(bf, bi, lppal_p, lppixels_p);
                // Bitmap File
                if (Dosio.file_write(fh, bf, BMPFILE.SIZEOF) != BMPFILE.SIZEOF) {
                    break L1;
                }
                // Bitmap Info (パレット不要)
                if (Dosio.file_write(fh, bi, BMPINFO.SIZEOF) != BMPINFO.SIZEOF) {
                    break L1;
                }
                // Pixels
                pixelssize = Bmpdata.bmpdata_getalign(bi) * (ldu8(bi + BMPINFO.biHeight) | ldu8(bi + BMPINFO.biHeight + 1) << 8 | ldu8(bi + BMPINFO.biHeight + 2) << 16 | ldu8(bi + BMPINFO.biHeight + 3) << 24);
                if (Dosio.file_write(fh, ld32(lppixels_p), pixelssize) != pixelssize) {
                    break L1;
                }
                Libc.free(ld32(lppal_p));
                Libc.free(ld32(lppixels_p));
                Dosio.file_close(fh);
                leave(fp + 64);
                return Common_h.SUCCESS;
            }
            Libc.free(ld32(lppal_p));
            Libc.free(ld32(lppixels_p));
        }
        // sswb_err2:
        // file_close(fh);
        // file_delete(filename);
        leave(fp + 64);
        return Common_h.FAILURE;
    }
}

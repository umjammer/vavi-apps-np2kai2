// ported from np2kai: keystat.c

package vavi.apps.np2kai2;

import vavi.apps.np2kai2.common.Milstr;
import vavi.apps.np2kai2.common.Textfile;
import vavi.apps.np2kai2.generic.Softkbd;
import vavi.apps.np2kai2.io.Serial;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.struct.KEYCTRL;
import vavi.apps.np2kai2.struct.KEYNAME;
import vavi.apps.np2kai2.struct.KEYSTAT;
import vavi.apps.np2kai2.struct.NKEYM;
import vavi.apps.np2kai2.struct.NKEYM15;
import vavi.apps.np2kai2.struct.NKEYM3;
import vavi.apps.np2kai2.struct.NKEYTBL;
import vavi.apps.np2kai2.struct.NP2CFG;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * keystat.c
 */
@SuppressWarnings("unused")
public final class Keystat {

    private Keystat() {}

    public static final int keyrepeat_buf = alloc(16, 4);
    public static int keyrepeat_index = 0;
    public static int keyrepeat_delay_flag;
    public static int keyrepeat_delay = 0;
    public static int keyrepeat_interval = 0;
    public static final int nkeytbl = alloc(NKEYTBL.SIZEOF, 4);
    public static final int keyctrl = alloc(KEYCTRL.SIZEOF, 4);
    public static final int keystat = alloc(KEYSTAT.SIZEOF, 4);
    /**
     * ---- config...
     */
    public static final int str_userkey1 = alloc(9, 4);
    public static final int str_userkey2 = alloc(9, 4);

    static final int s_0 = cstr("key.txt");

    /** initial values of the static data */
    public static void init_() {
        keyrepeat_delay_flag = 1 == 0 ? 1 : 0;
        stz(str_userkey1, "userkey1");
        stz(str_userkey2, "userkey2");
    }

    public static void keystat_initialize() {
        final int fp = enter(4096);
        final int path = fp + 0;
        Libc.memset(keyctrl, 0, KEYCTRL.SIZEOF);
        st8(keyctrl + KEYCTRL.keyrep, 0x21);
        st8(keyctrl + KEYCTRL.capsref, Keystat_h.NKEYREF_NC);
        st8(keyctrl + KEYCTRL.kanaref, Keystat_h.NKEYREF_NC);
        st8(keyctrl + KEYCTRL.kbdtype, 1);
        // KEYBOARD MODE WIN95
        Libc.memset(keystat, 0, KEYSTAT.SIZEOF);
        Libc.memset(keystat + KEYSTAT.ref, Keystat_h.NKEYREF_NC, 128);
        keystat_tblreset();
        Pccore.getbiospath(path, s_0, 4096 / 1);
        keystat_tblload(path);
        leave(fp + 4096);
    }

    public static void keystat_tblreset() {
        int i = 0;
        Libc.memset(nkeytbl, 0, NKEYTBL.SIZEOF);
        for (i = 0; Integer.compareUnsigned(i, 0x80) < 0; i++) {
            st8(nkeytbl + NKEYTBL.key + i * NKEYM3.SIZEOF + NKEYM3.keys, 1);
            st8(nkeytbl + NKEYTBL.key + i * NKEYM3.SIZEOF + NKEYM3.key, i & 0xff);
        }
        for (i = 0; Integer.compareUnsigned(i, 0x10) < 0; i++) {
            st8(nkeytbl + NKEYTBL.key + (i + 0x80) * NKEYM3.SIZEOF + NKEYM3.keys, 1);
            st8(nkeytbl + NKEYTBL.key + (i + 0x80) * NKEYM3.SIZEOF + NKEYM3.key, i + 0xf0 & 0xff);
        }
    }

    public static void keystat_tblset(int ref, int key, int cnt) {
        int nkey = 0;
        if (ref >= Keystat_h.NKEY_USER && ref < Keystat_h.NKEY_USER + Keystat_h.NKEY_USERKEYS) {
            nkey = nkeytbl + NKEYTBL.user + (ref - Keystat_h.NKEY_USER) * NKEYM15.SIZEOF;
            cnt = Integer.compareUnsigned(cnt, 15) < 0 ? cnt : 15;
        } else if (ref < Keystat_h.NKEY_SYSTEM) {
            nkey = nkeytbl + NKEYTBL.key + ref * NKEYM3.SIZEOF;
            cnt = Integer.compareUnsigned(cnt, 3) < 0 ? cnt : 3;
        } else {
            return;
        }
        st8(nkey + NKEYM.keys, cnt & 0xff);
        if (cnt != 0) {
            Libc.memcpy(nkey + NKEYM.key, key, cnt);
        }
    }

    public static int searchkeynum(int str, int user) {
        int n = 0;
        int nterm = 0;
        n = Keystat_tbl.s_keyname;
        nterm = Keystat_tbl.s_keyname + 113 * KEYNAME.SIZEOF;
        while (n < nterm) {
            if (Milstr.milutf8_cmp(n + KEYNAME.str, str) == 0) {
                return ldu8(n + KEYNAME.num);
            }
            n += KEYNAME.SIZEOF;
        }
        if (user != 0) {
            if (Milstr.milutf8_cmp(str_userkey1, str) == 0) {
                return Keystat_h.NKEY_USER + 0;
            }
            if (Milstr.milutf8_cmp(str_userkey2, str) == 0) {
                return Keystat_h.NKEY_USER + 1;
            }
        }
        return 0xff;
    }

    public static void keystat_tblload(int filename) {
        final int fp = enter(272);
        int tfh = 0;
        final int work = fp + 0;
        int p = 0;
        int q = 0;
        int r = 0;
        int ref = 0;
        final int key = fp + 256;
        int cnt = 0;
        L1: {
            tfh = Textfile.textfile_open(filename, 0x800);
            if (tfh == 0) {
                break L1;
            }
            while (Textfile.textfile_read(tfh, work, 256 / 1) == Common_h.SUCCESS) {
                p = Milstr.milstr_nextword(work);
                q = Milstr.milutf8_chr(p, 9);
                if (q == 0) {
                    q = Milstr.milutf8_chr(p, '=');
                }
                if (q == 0) {
                    continue;
                }
                st8(q++, 0);
                r = Milstr.milutf8_chr(p, ' ');
                if (r != 0) {
                    st8(r, 0);
                }
                ref = searchkeynum(p, 1 == 1 ? 1 : 0);
                if (ref == 0xff) {
                    continue;
                }
                cnt = 0;
                while (q != 0 && Integer.compareUnsigned(cnt, 16) < 0) {
                    p = Milstr.milstr_nextword(q);
                    q = Milstr.milutf8_chr(p, ' ');
                    if (q != 0) {
                        st8(q++, 0);
                    }
                    st8(key + cnt, searchkeynum(p, 1 == 0 ? 1 : 0));
                    if (ldu8(key + cnt) != 0xff) {
                        cnt++;
                    }
                }
                keystat_tblset(ref, key, cnt);
            }
            Textfile.textfile_close(tfh);
        }
        leave(fp + 272);
        return;
    }

    public static int getledstat() {
        int ret = 0;
        ret = 0;
        if (ldu8(keyctrl + KEYCTRL.kanaref) != Keystat_h.NKEYREF_NC) {
            ret = ret | 8;
        }
        if (ldu8(keyctrl + KEYCTRL.capsref) != Keystat_h.NKEYREF_NC) {
            ret = ret | 4;
        }
        return ret;
    }

    public static void reloadled() {
        st8(keyctrl + KEYCTRL.kanaref, ldu8(keystat + KEYSTAT.ref + 0x72));
        st8(keyctrl + KEYCTRL.capsref, ldu8(keystat + KEYSTAT.ref + 0x71));
        Softkbd.softkbd_led(getledstat());
    }

    public static void keystat_ctrlreset() {
        st8(keyctrl + KEYCTRL.reqparam, 0);
        st8(keystat + KEYSTAT.ref + 0x72, ldu8(keyctrl + KEYCTRL.kanaref));
        st8(keystat + KEYSTAT.ref + 0x71, ldu8(keyctrl + KEYCTRL.capsref));
        Softkbd.softkbd_led(getledstat());
    }

    public static void keystat_ctrlsend(int dat) {
        if (ldu8(keyctrl + KEYCTRL.reqparam) == 0) {
            st8(keyctrl + KEYCTRL.mode, dat);
            switch (dat) {
            case 0x95:
            case 0x9c:
            case 0x9d:
                st8(keyctrl + KEYCTRL.reqparam, 1);
                Serial.keyboard_ctrl(0xfa);
                break;
            case 0x96:
                Serial.keyboard_ctrl(0xfa);
                Serial.keyboard_ctrl(0xa0);
                Serial.keyboard_ctrl(0x83);
                break;
            case 0x9f:
                Serial.keyboard_ctrl(0xfa);
                Serial.keyboard_ctrl(0xa0);
                Serial.keyboard_ctrl(0x80);
                break;
            default:
                Serial.keyboard_ctrl(0xfc);
                break;
            }
        } else {
            switch (ldu8(keyctrl + KEYCTRL.mode)) {
            case 0x95:
                st8(keyctrl + KEYCTRL.kbdtype, dat);
                Serial.keyboard_ctrl(0xfa);
                break;
            case 0x9c:
                st8(keyctrl + KEYCTRL.keyrep, dat);
                Serial.keyboard_ctrl(0xfa);
                break;
            case 0x9d:
                if (dat == 0x60) {
                    Serial.keyboard_ctrl(0xfa);
                    Serial.keyboard_ctrl(0x70 + getledstat() & 0xff);
                } else if ((dat & 0xf0) == 0x70) {
                    Serial.keyboard_ctrl(0xfa);
                    st8(keystat + KEYSTAT.ref + 0x72, (dat & 8) != 0 ? Keystat_h.NKEYREF_uPD8255 : Keystat_h.NKEYREF_NC);
                    st8(keystat + KEYSTAT.ref + 0x71, (dat & 4) != 0 ? Keystat_h.NKEYREF_uPD8255 : Keystat_h.NKEYREF_NC);
                    reloadled();
                }
                break;
            }
            st8(keyctrl + KEYCTRL.reqparam, 0);
        }
    }

    public static void keystat_down(int key, int keys, int ref) {
        int keydata = 0;
        int keycode = 0;
        int data = 0;
        while (first(keys, keys = keys - 1 & 0xff) != 0) {
            keydata = ldu8(key++);
            keycode = keydata & 0x7f;
            if (keycode <= 0x70) {
                // 05/02/04
                if (ldu8(keystat + KEYSTAT.ref + keycode) != Keystat_h.NKEYREF_NC) {
                    // 0x70 = STOP AUTO REPEAT
                    if (ldu8(keyctrl + KEYCTRL.keyrep) != 0x70 && (ldu8(Keystat_tbl.kbexflag + keycode) & Keystat_tbl.KBEX_NONREP) == 0) {
                        if (ldu8(Pccore.np2cfg + NP2CFG.keyrepeat_enable) != 0) {
                            keystat_send(keycode + 0x80 & 0xff);
                        } else {
                            Serial.keyboard_send(keycode + 0x80 & 0xff);
                        }
                        st8(keystat + KEYSTAT.ref + keycode, Keystat_h.NKEYREF_NC);
                    }
                }
                if (ldu8(keystat + KEYSTAT.ref + keycode) == Keystat_h.NKEYREF_NC) {
                    if (ldu8(Pccore.np2cfg + NP2CFG.keyrepeat_enable) != 0) {
                        keystat_send(keycode);
                    } else {
                        Serial.keyboard_send(keycode);
                    }
                }
                st8(keystat + KEYSTAT.ref + keycode, ref);
            } else {
                if (ldu8(keyctrl + KEYCTRL.kbdtype) < 2) {
                    if (keycode == 0x7d) {
                        keycode = 0x70;
                    }
                }
                if (ldu8(keyctrl + KEYCTRL.kbdtype) < 3) {
                    if (keycode >= 0x75) {
                        continue;
                    }
                }
                if (ldu8(Pccore.np2cfg + NP2CFG.XSHIFT) != 0 && (keycode == 0x70 && (ldu8(Pccore.np2cfg + NP2CFG.XSHIFT) & 1) != 0 || keycode == 0x74 && (ldu8(Pccore.np2cfg + NP2CFG.XSHIFT) & 2) != 0 || keycode == 0x73 && (ldu8(Pccore.np2cfg + NP2CFG.XSHIFT) & 4) != 0)) {
                    keydata = keydata | 0x80;
                }
                if ((keydata & 0x80) == 0) {
                    // シフト
                    if (ldu8(keystat + KEYSTAT.ref + keycode) == Keystat_h.NKEYREF_NC) {
                        st8(keystat + KEYSTAT.ref + keycode, ref);
                        if (ldu8(Pccore.np2cfg + NP2CFG.keyrepeat_enable) != 0) {
                            keystat_send(keycode);
                        } else {
                            Serial.keyboard_send(keycode);
                        }
                    }
                } else {
                    // シフトメカニカル処理
                    if (ldu8(keystat + KEYSTAT.ref + keycode) == Keystat_h.NKEYREF_NC) {
                        st8(keystat + KEYSTAT.ref + keycode, ref);
                        data = keycode;
                    } else {
                        st8(keystat + KEYSTAT.ref + keycode, Keystat_h.NKEYREF_NC);
                        data = keycode + 0x80 & 0xff;
                    }
                    if (ldu8(Pccore.np2cfg + NP2CFG.keyrepeat_enable) != 0) {
                        keystat_send(data);
                    } else {
                        Serial.keyboard_send(data);
                    }
                }
                if (keycode == 0x71 || keycode == 0x72) {
                    reloadled();
                }
            }
        }
    }

    public static void keystat_up(int key, int keys, int ref) {
        int keydata = 0;
        int keycode = 0;
        while (first(keys, keys = keys - 1 & 0xff) != 0) {
            keydata = ldu8(key++);
            keycode = keydata & 0x7f;
            if (keycode <= 0x70) {
                if (ldu8(keystat + KEYSTAT.ref + keycode) == ref) {
                    st8(keystat + KEYSTAT.ref + keycode, Keystat_h.NKEYREF_NC);
                    if (ldu8(Pccore.np2cfg + NP2CFG.keyrepeat_enable) != 0) {
                        keystat_send(keycode + 0x80 & 0xff);
                    } else {
                        Serial.keyboard_send(keycode + 0x80 & 0xff);
                    }
                }
            } else {
                if (ldu8(keyctrl + KEYCTRL.kbdtype) < 2) {
                    if (keycode == 0x7d) {
                        keycode = 0x70;
                    }
                }
                if (ldu8(keyctrl + KEYCTRL.kbdtype) < 3) {
                    if (keycode >= 0x75) {
                        continue;
                    }
                }
                if (ldu8(Pccore.np2cfg + NP2CFG.XSHIFT) != 0 && (keycode == 0x70 && (ldu8(Pccore.np2cfg + NP2CFG.XSHIFT) & 1) != 0 || keycode == 0x74 && (ldu8(Pccore.np2cfg + NP2CFG.XSHIFT) & 2) != 0 || keycode == 0x73 && (ldu8(Pccore.np2cfg + NP2CFG.XSHIFT) & 4) != 0)) {
                    keydata = keydata | 0x80;
                }
                if ((keydata & 0x80) == 0) {
                    // シフト
                    if (ldu8(keystat + KEYSTAT.ref + keycode) != Keystat_h.NKEYREF_NC) {
                        st8(keystat + KEYSTAT.ref + keycode, Keystat_h.NKEYREF_NC);
                        if (ldu8(Pccore.np2cfg + NP2CFG.keyrepeat_enable) != 0) {
                            keystat_send(keycode + 0x80 & 0xff);
                        } else {
                            Serial.keyboard_send(keycode + 0x80 & 0xff);
                        }
                        if (keycode == 0x71 || keycode == 0x72) {
                            reloadled();
                        }
                    }
                }
            }
        }
    }

    public static void keystat_resendstat() {
        int i = 0;
        for (i = 0; i < 0x80; i = i + 1 & 0xff) {
            if (ldu8(keystat + KEYSTAT.ref + i) != Keystat_h.NKEYREF_NC) {
                Serial.keyboard_send(i);
            }
        }
        keyrepeat_delay_flag = 1 == 0 ? 1 : 0;
        keyrepeat_index = 0;
    }

    public static void keystat_keydown(int ref) {
        int shift = 0;
        int nkey = 0;
        if (ref >= Keystat_h.NKEY_USER && ref < Keystat_h.NKEY_USER + Keystat_h.NKEY_USERKEYS) {
            nkey = nkeytbl + NKEYTBL.user + (ref - Keystat_h.NKEY_USER) * NKEYM15.SIZEOF;
            keystat_down(nkey + NKEYM.key, ldu8(nkey + NKEYM.keys), Keystat_h.NKEYREF_USER);
        } else if (ref < Keystat_h.NKEY_SYSTEM) {
            if (ldu8(Pccore.np2cfg + NP2CFG.KEY_MODE) != 0) {
                shift = ldu8(Keystat_tbl.kbexflag + ref);
                if ((shift & Keystat_tbl.KBEX_JOYKEY) != 0) {
                    st8(keystat + KEYSTAT.extkey, ldu8(keystat + KEYSTAT.extkey) | 1 << (shift & 7));
                    return;
                }
            }
            nkey = nkeytbl + NKEYTBL.key + ref * NKEYM3.SIZEOF;
            keystat_down(nkey + NKEYM.key, ldu8(nkey + NKEYM.keys), ref);
        }
    }

    public static void keystat_keyup(int ref) {
        int shift = 0;
        int nkey = 0;
        if (ref >= Keystat_h.NKEY_USER && ref < Keystat_h.NKEY_USER + Keystat_h.NKEY_USERKEYS) {
            nkey = nkeytbl + NKEYTBL.user + (ref - Keystat_h.NKEY_USER) * NKEYM15.SIZEOF;
            keystat_up(nkey + NKEYM.key, ldu8(nkey + NKEYM.keys), Keystat_h.NKEYREF_USER);
        } else if (ref < Keystat_h.NKEY_SYSTEM) {
            if (ldu8(Pccore.np2cfg + NP2CFG.KEY_MODE) != 0) {
                shift = ldu8(Keystat_tbl.kbexflag + ref);
                if ((shift & Keystat_tbl.KBEX_JOYKEY) != 0) {
                    st8(keystat + KEYSTAT.extkey, ldu8(keystat + KEYSTAT.extkey) & ~(1 << (shift & 7)));
                    return;
                }
            }
            nkey = nkeytbl + NKEYTBL.key + ref * NKEYM3.SIZEOF;
            keystat_up(nkey + NKEYM.key, ldu8(nkey + NKEYM.keys), ref);
        }
    }

    public static void keystat_releaseref(int ref) {
        int i = 0;
        for (i = 0; i < 0x80; i = i + 1 & 0xff) {
            if (ldu8(keystat + KEYSTAT.ref + i) == ref) {
                st8(keystat + KEYSTAT.ref + i, Keystat_h.NKEYREF_NC);
                if (ldu8(Pccore.np2cfg + NP2CFG.keyrepeat_enable) != 0) {
                    keystat_send(i + 0x80 & 0xff);
                } else {
                    Serial.keyboard_send(i + 0x80 & 0xff);
                }
            }
        }
    }

    public static void keystat_resetjoykey() {
        int i = 0;
        st8(keystat + KEYSTAT.extkey, 0);
        for (i = 0; i < 0x80; i = i + 1 & 0xff) {
            if ((ldu8(Keystat_tbl.kbexflag + i) & Keystat_tbl.KBEX_JOYKEY) != 0) {
                keystat_releaseref(i);
            }
        }
    }

    public static void keystat_releasekey(int key) {
        key = key & 0x7f;
        if (key != 0x71 && key != 0x72) {
            if (ldu8(keystat + KEYSTAT.ref + key) != Keystat_h.NKEYREF_NC) {
                st8(keystat + KEYSTAT.ref + key, Keystat_h.NKEYREF_NC);
                if (ldu8(Pccore.np2cfg + NP2CFG.keyrepeat_enable) != 0) {
                    keystat_send(key + 0x80 & 0xff);
                } else {
                    Serial.keyboard_send(key + 0x80 & 0xff);
                }
            }
        }
    }

    public static void keystat_allrelease() {
        int i = 0;
        for (i = 0; i < 0x80; i = i + 1 & 0xff) {
            keystat_releasekey(i);
        }
    }

    public static int keystat_getjoy() {
        return ~ldu8(keystat + KEYSTAT.extkey) & 0xff;
    }

    public static int keystat_getmouse(int x, int y) {
        int btn = 0;
        int acc = 0;
        int tmp = 0;
        int ret = 0;
        btn = ~ldu8(keystat + KEYSTAT.extkey) & 0xff;
        acc = btn | ldu8(keystat + KEYSTAT.mouselast);
        st8(keystat + KEYSTAT.mouselast, btn);
        tmp = 0;
        if ((btn & 1) == 0) {
            tmp = (short) (tmp - ldu8(Keystat_tbl.mousedelta + ldu8(keystat + KEYSTAT.d_up)));
        }
        if ((acc & 1) == 0) {
            if (ldu8(keystat + KEYSTAT.d_up) < 18 / 1 - 1) {
                st8(keystat + KEYSTAT.d_up, ldu8(keystat + KEYSTAT.d_up) + 1 & 0xff);
            }
        } else {
            st8(keystat + KEYSTAT.d_up, 0);
        }
        if ((btn & 2) == 0) {
            tmp = (short) (tmp + ldu8(Keystat_tbl.mousedelta + ldu8(keystat + KEYSTAT.d_dn)));
        }
        if ((acc & 2) == 0) {
            if (ldu8(keystat + KEYSTAT.d_dn) < 18 / 1 - 1) {
                st8(keystat + KEYSTAT.d_dn, ldu8(keystat + KEYSTAT.d_dn) + 1 & 0xff);
            }
        } else {
            st8(keystat + KEYSTAT.d_dn, 0);
        }
        st16(y, (short) (lds16(y) + tmp));
        tmp = 0;
        if ((btn & 4) == 0) {
            tmp = (short) (tmp - ldu8(Keystat_tbl.mousedelta + ldu8(keystat + KEYSTAT.d_lt)));
        }
        if ((acc & 4) == 0) {
            if (ldu8(keystat + KEYSTAT.d_lt) < 18 / 1 - 1) {
                st8(keystat + KEYSTAT.d_lt, ldu8(keystat + KEYSTAT.d_lt) + 1 & 0xff);
            }
        } else {
            st8(keystat + KEYSTAT.d_lt, 0);
        }
        if ((btn & 8) == 0) {
            tmp = (short) (tmp + ldu8(Keystat_tbl.mousedelta + ldu8(keystat + KEYSTAT.d_rt)));
        }
        if ((acc & 8) == 0) {
            if (ldu8(keystat + KEYSTAT.d_rt) < 18 / 1 - 1) {
                st8(keystat + KEYSTAT.d_rt, ldu8(keystat + KEYSTAT.d_rt) + 1 & 0xff);
            }
        } else {
            st8(keystat + KEYSTAT.d_rt, 0);
        }
        st16(x, (short) (lds16(x) + tmp));
        ret = 0x5f;
        ret = ret + ((btn & 0x10) << 3) & 0xff;
        ret = ret + (btn & 0x20) & 0xff;
        return ret;
    }

    /**
     * キーコード変更
     */
    public static int cnvnewcode(int oldcode) {
        switch (oldcode) {
        case 0x71:
            return 0x81;
        case 0x72:
            return 0x82;
        case 0x79:
            return 0x71;
        case 0x7a:
            return 0x72;
        case 0x76:
            return 0x90;
            // NKEY_USER + 0
        case 0x77:
            return 0x91;
            // NKEY_USER + 1
        default:
            return oldcode;
        }
    }

    public static void keystat_senddata(int data) {
        int keycode = 0;
        keycode = cnvnewcode(data & 0x7f);
        if ((data & 0x80) == 0) {
            keystat_keydown(keycode);
        } else {
            keystat_keyup(keycode);
        }
    }

    public static void keystat_senddataraw(int data) {
        int keycode = 0;
        keycode = data & 0x7f;
        if ((data & 0x80) == 0) {
            keystat_keydown(keycode);
        } else {
            keystat_keyup(keycode);
        }
    }

    public static void keystat_forcerelease(int data) {
        int keycode = 0;
        keycode = cnvnewcode(data & 0x7f);
        keystat_releasekey(keycode);
    }

    /**
     * Keyrepeat
     */
    public static void keystat_send(int data) {
        int keycode = data & 0x7f;
        int i = 0;
        if ((ldu8(Keystat_tbl.kbexflag + keycode) & Keystat_tbl.KBEX_NONREP) != 0) {
            // none repeat key
            Serial.keyboard_send(data);
            return;
        }
        if ((data & 0x80) == 0) {
            // key down
            if (keyrepeat_index >= 16) {
                // keyreat buf full
                // Nothing
                return;
            }
            // If the keycode is stored in the repeat buffer, return
            for (i = 0; i < keyrepeat_index; i++) {
                if (ldu8(keyrepeat_buf + i) == keycode) {
                    return;
                }
            }
            // Add the keycode to keyrepeat buffer
            st8(keyrepeat_buf + keyrepeat_index, keycode);
            keyrepeat_index++;
            // Delay flag ON
            keyrepeat_delay_flag = 1 == 1 ? 1 : 0;
            keyrepeat_delay = Sdl.SDL_GetTicks();
            // Send keycode(make)
            Serial.keyboard_send(data);
        } else {
            // key up
            // Remove keycode from the keyrepeat buffer
            if (keyrepeat_index != 0) {
                for (i = keyrepeat_index - 1; i >= 0; i--) {
                    if (ldu8(keyrepeat_buf + i) == keycode) {
                        // Remove keycode from the keyrepeat buffer
                        if (i == keyrepeat_index - 1) {
                            keyrepeat_delay_flag = 1 == 1 ? 1 : 0;
                            keyrepeat_delay = Sdl.SDL_GetTicks();
                        }
                        for (; i < keyrepeat_index - 1; i++) {
                            st8(keyrepeat_buf + i, ldu8(keyrepeat_buf + (i + 1)));
                        }
                        keyrepeat_index--;
                        break;
                    }
                }
            }
            // Send keycode(break)
            Serial.keyboard_send(data);
        }
    }

    /**
     * keyrepeat interval processing
     */
    public static void keyrepeat_proc() {
        // If the keyrepeat buffer is empty, return
        if (keyrepeat_index == 0) {
            return;
        }
        if (keyrepeat_delay_flag != 0) {
            // If Delay flag is ON,
            int dt = Sdl.SDL_GetTicks() - keyrepeat_delay;
            // If it hasn't been (delay time - repeat time) yet, return
            if (Integer.compareUnsigned(dt, ldu16(Pccore.np2cfg + NP2CFG.keyrepeat_delay) - ldu16(Pccore.np2cfg + NP2CFG.keyrepeat_interval)) < 0) {
                return;
            }
            // Delay flag OFF
            keyrepeat_delay_flag = 1 == 0 ? 1 : 0;
            keyrepeat_delay = 0;
            keyrepeat_interval = Sdl.SDL_GetTicks();
        } else {
            // If Delay flag is OFF,
            int dt = Sdl.SDL_GetTicks() - keyrepeat_interval;
            // If is has been repeat time,
            if (Integer.compareUnsigned(dt, ldu16(Pccore.np2cfg + NP2CFG.keyrepeat_interval)) >= 0) {
                int keycode = ldu8(keyrepeat_buf + (keyrepeat_index - 1));
                keyrepeat_interval = Sdl.SDL_GetTicks();
                Serial.keyboard_send(keycode | 0x80);
                Serial.keyboard_send(keycode);
            }
        }
    }
}

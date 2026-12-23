// ported from np2kai: keystat.tbl

package vavi.apps.np2kai2;

import vavi.apps.np2kai2.struct.KEYNAME;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * keystat.tbl
 */
@SuppressWarnings("unused")
public final class Keystat_tbl {

    private Keystat_tbl() {}

    public static final int KBEX_JOYKEY = 64;
    public static final int KBEX_NONREP = 128;

    public static final int s_keyname = alloc(113 * KEYNAME.SIZEOF, 4);
    public static final int joykeytable = alloc(12, 4);
    public static final int kbexflag = alloc(144, 4);
    public static final int mousedelta = alloc(18, 4);

    /** initial values of the static data */
    public static void init_() {
        st8(s_keyname + KEYNAME.num, 0x00);
        stz(s_keyname + KEYNAME.str, "ESC");
        st8(s_keyname + 1 * KEYNAME.SIZEOF + KEYNAME.num, 0x01);
        stz(s_keyname + 1 * KEYNAME.SIZEOF + KEYNAME.str, "1");
        st8(s_keyname + 2 * KEYNAME.SIZEOF + KEYNAME.num, 0x02);
        stz(s_keyname + 2 * KEYNAME.SIZEOF + KEYNAME.str, "2");
        st8(s_keyname + 3 * KEYNAME.SIZEOF + KEYNAME.num, 0x03);
        stz(s_keyname + 3 * KEYNAME.SIZEOF + KEYNAME.str, "3");
        st8(s_keyname + 4 * KEYNAME.SIZEOF + KEYNAME.num, 0x04);
        stz(s_keyname + 4 * KEYNAME.SIZEOF + KEYNAME.str, "4");
        st8(s_keyname + 5 * KEYNAME.SIZEOF + KEYNAME.num, 0x05);
        stz(s_keyname + 5 * KEYNAME.SIZEOF + KEYNAME.str, "5");
        st8(s_keyname + 6 * KEYNAME.SIZEOF + KEYNAME.num, 0x06);
        stz(s_keyname + 6 * KEYNAME.SIZEOF + KEYNAME.str, "6");
        st8(s_keyname + 7 * KEYNAME.SIZEOF + KEYNAME.num, 0x07);
        stz(s_keyname + 7 * KEYNAME.SIZEOF + KEYNAME.str, "7");
        st8(s_keyname + 8 * KEYNAME.SIZEOF + KEYNAME.num, 0x08);
        stz(s_keyname + 8 * KEYNAME.SIZEOF + KEYNAME.str, "8");
        st8(s_keyname + 9 * KEYNAME.SIZEOF + KEYNAME.num, 0x09);
        stz(s_keyname + 9 * KEYNAME.SIZEOF + KEYNAME.str, "9");
        st8(s_keyname + 10 * KEYNAME.SIZEOF + KEYNAME.num, 0x0a);
        stz(s_keyname + 10 * KEYNAME.SIZEOF + KEYNAME.str, "0");
        st8(s_keyname + 11 * KEYNAME.SIZEOF + KEYNAME.num, 0x0b);
        stz(s_keyname + 11 * KEYNAME.SIZEOF + KEYNAME.str, "-");
        st8(s_keyname + 12 * KEYNAME.SIZEOF + KEYNAME.num, 0x0c);
        stz(s_keyname + 12 * KEYNAME.SIZEOF + KEYNAME.str, "^");
        st8(s_keyname + 13 * KEYNAME.SIZEOF + KEYNAME.num, 0x0d);
        stz(s_keyname + 13 * KEYNAME.SIZEOF + KEYNAME.str, "\\");
        st8(s_keyname + 14 * KEYNAME.SIZEOF + KEYNAME.num, 0x0e);
        stz(s_keyname + 14 * KEYNAME.SIZEOF + KEYNAME.str, "BS");
        st8(s_keyname + 15 * KEYNAME.SIZEOF + KEYNAME.num, 0x0f);
        stz(s_keyname + 15 * KEYNAME.SIZEOF + KEYNAME.str, "TAB");
        st8(s_keyname + 16 * KEYNAME.SIZEOF + KEYNAME.num, 0x10);
        stz(s_keyname + 16 * KEYNAME.SIZEOF + KEYNAME.str, "Q");
        st8(s_keyname + 17 * KEYNAME.SIZEOF + KEYNAME.num, 0x11);
        stz(s_keyname + 17 * KEYNAME.SIZEOF + KEYNAME.str, "W");
        st8(s_keyname + 18 * KEYNAME.SIZEOF + KEYNAME.num, 0x12);
        stz(s_keyname + 18 * KEYNAME.SIZEOF + KEYNAME.str, "E");
        st8(s_keyname + 19 * KEYNAME.SIZEOF + KEYNAME.num, 0x13);
        stz(s_keyname + 19 * KEYNAME.SIZEOF + KEYNAME.str, "R");
        st8(s_keyname + 20 * KEYNAME.SIZEOF + KEYNAME.num, 0x14);
        stz(s_keyname + 20 * KEYNAME.SIZEOF + KEYNAME.str, "T");
        st8(s_keyname + 21 * KEYNAME.SIZEOF + KEYNAME.num, 0x15);
        stz(s_keyname + 21 * KEYNAME.SIZEOF + KEYNAME.str, "Y");
        st8(s_keyname + 22 * KEYNAME.SIZEOF + KEYNAME.num, 0x16);
        stz(s_keyname + 22 * KEYNAME.SIZEOF + KEYNAME.str, "U");
        st8(s_keyname + 23 * KEYNAME.SIZEOF + KEYNAME.num, 0x17);
        stz(s_keyname + 23 * KEYNAME.SIZEOF + KEYNAME.str, "I");
        st8(s_keyname + 24 * KEYNAME.SIZEOF + KEYNAME.num, 0x18);
        stz(s_keyname + 24 * KEYNAME.SIZEOF + KEYNAME.str, "O");
        st8(s_keyname + 25 * KEYNAME.SIZEOF + KEYNAME.num, 0x19);
        stz(s_keyname + 25 * KEYNAME.SIZEOF + KEYNAME.str, "P");
        st8(s_keyname + 26 * KEYNAME.SIZEOF + KEYNAME.num, 0x1a);
        stz(s_keyname + 26 * KEYNAME.SIZEOF + KEYNAME.str, "@");
        st8(s_keyname + 27 * KEYNAME.SIZEOF + KEYNAME.num, 0x1b);
        stz(s_keyname + 27 * KEYNAME.SIZEOF + KEYNAME.str, "[");
        st8(s_keyname + 28 * KEYNAME.SIZEOF + KEYNAME.num, 0x1c);
        stz(s_keyname + 28 * KEYNAME.SIZEOF + KEYNAME.str, "RET");
        st8(s_keyname + 29 * KEYNAME.SIZEOF + KEYNAME.num, 0x1c);
        stz(s_keyname + 29 * KEYNAME.SIZEOF + KEYNAME.str, "ENTER");
        st8(s_keyname + 30 * KEYNAME.SIZEOF + KEYNAME.num, 0x1d);
        stz(s_keyname + 30 * KEYNAME.SIZEOF + KEYNAME.str, "A");
        st8(s_keyname + 31 * KEYNAME.SIZEOF + KEYNAME.num, 0x1e);
        stz(s_keyname + 31 * KEYNAME.SIZEOF + KEYNAME.str, "S");
        st8(s_keyname + 32 * KEYNAME.SIZEOF + KEYNAME.num, 0x1f);
        stz(s_keyname + 32 * KEYNAME.SIZEOF + KEYNAME.str, "D");
        st8(s_keyname + 33 * KEYNAME.SIZEOF + KEYNAME.num, 0x20);
        stz(s_keyname + 33 * KEYNAME.SIZEOF + KEYNAME.str, "F");
        st8(s_keyname + 34 * KEYNAME.SIZEOF + KEYNAME.num, 0x21);
        stz(s_keyname + 34 * KEYNAME.SIZEOF + KEYNAME.str, "G");
        st8(s_keyname + 35 * KEYNAME.SIZEOF + KEYNAME.num, 0x22);
        stz(s_keyname + 35 * KEYNAME.SIZEOF + KEYNAME.str, "H");
        st8(s_keyname + 36 * KEYNAME.SIZEOF + KEYNAME.num, 0x23);
        stz(s_keyname + 36 * KEYNAME.SIZEOF + KEYNAME.str, "J");
        st8(s_keyname + 37 * KEYNAME.SIZEOF + KEYNAME.num, 0x24);
        stz(s_keyname + 37 * KEYNAME.SIZEOF + KEYNAME.str, "K");
        st8(s_keyname + 38 * KEYNAME.SIZEOF + KEYNAME.num, 0x25);
        stz(s_keyname + 38 * KEYNAME.SIZEOF + KEYNAME.str, "L");
        st8(s_keyname + 39 * KEYNAME.SIZEOF + KEYNAME.num, 0x26);
        stz(s_keyname + 39 * KEYNAME.SIZEOF + KEYNAME.str, ";");
        st8(s_keyname + 40 * KEYNAME.SIZEOF + KEYNAME.num, 0x27);
        stz(s_keyname + 40 * KEYNAME.SIZEOF + KEYNAME.str, ":");
        st8(s_keyname + 41 * KEYNAME.SIZEOF + KEYNAME.num, 0x28);
        stz(s_keyname + 41 * KEYNAME.SIZEOF + KEYNAME.str, "]");
        st8(s_keyname + 42 * KEYNAME.SIZEOF + KEYNAME.num, 0x29);
        stz(s_keyname + 42 * KEYNAME.SIZEOF + KEYNAME.str, "Z");
        st8(s_keyname + 43 * KEYNAME.SIZEOF + KEYNAME.num, 0x2a);
        stz(s_keyname + 43 * KEYNAME.SIZEOF + KEYNAME.str, "X");
        st8(s_keyname + 44 * KEYNAME.SIZEOF + KEYNAME.num, 0x2b);
        stz(s_keyname + 44 * KEYNAME.SIZEOF + KEYNAME.str, "C");
        st8(s_keyname + 45 * KEYNAME.SIZEOF + KEYNAME.num, 0x2c);
        stz(s_keyname + 45 * KEYNAME.SIZEOF + KEYNAME.str, "V");
        st8(s_keyname + 46 * KEYNAME.SIZEOF + KEYNAME.num, 0x2d);
        stz(s_keyname + 46 * KEYNAME.SIZEOF + KEYNAME.str, "B");
        st8(s_keyname + 47 * KEYNAME.SIZEOF + KEYNAME.num, 0x2e);
        stz(s_keyname + 47 * KEYNAME.SIZEOF + KEYNAME.str, "N");
        st8(s_keyname + 48 * KEYNAME.SIZEOF + KEYNAME.num, 0x2f);
        stz(s_keyname + 48 * KEYNAME.SIZEOF + KEYNAME.str, "M");
        st8(s_keyname + 49 * KEYNAME.SIZEOF + KEYNAME.num, 0x30);
        stz(s_keyname + 49 * KEYNAME.SIZEOF + KEYNAME.str, ",");
        st8(s_keyname + 50 * KEYNAME.SIZEOF + KEYNAME.num, 0x31);
        stz(s_keyname + 50 * KEYNAME.SIZEOF + KEYNAME.str, ".");
        st8(s_keyname + 51 * KEYNAME.SIZEOF + KEYNAME.num, 0x32);
        stz(s_keyname + 51 * KEYNAME.SIZEOF + KEYNAME.str, "/");
        st8(s_keyname + 52 * KEYNAME.SIZEOF + KEYNAME.num, 0x33);
        stz(s_keyname + 52 * KEYNAME.SIZEOF + KEYNAME.str, "_");
        st8(s_keyname + 53 * KEYNAME.SIZEOF + KEYNAME.num, 0x34);
        stz(s_keyname + 53 * KEYNAME.SIZEOF + KEYNAME.str, "SPC");
        st8(s_keyname + 54 * KEYNAME.SIZEOF + KEYNAME.num, 0x35);
        stz(s_keyname + 54 * KEYNAME.SIZEOF + KEYNAME.str, "XFER");
        st8(s_keyname + 55 * KEYNAME.SIZEOF + KEYNAME.num, 0x36);
        stz(s_keyname + 55 * KEYNAME.SIZEOF + KEYNAME.str, "RLUP");
        st8(s_keyname + 56 * KEYNAME.SIZEOF + KEYNAME.num, 0x37);
        stz(s_keyname + 56 * KEYNAME.SIZEOF + KEYNAME.str, "RLDN");
        st8(s_keyname + 57 * KEYNAME.SIZEOF + KEYNAME.num, 0x38);
        stz(s_keyname + 57 * KEYNAME.SIZEOF + KEYNAME.str, "INS");
        st8(s_keyname + 58 * KEYNAME.SIZEOF + KEYNAME.num, 0x39);
        stz(s_keyname + 58 * KEYNAME.SIZEOF + KEYNAME.str, "DEL");
        st8(s_keyname + 59 * KEYNAME.SIZEOF + KEYNAME.num, 0x3a);
        stz(s_keyname + 59 * KEYNAME.SIZEOF + KEYNAME.str, "UP");
        st8(s_keyname + 60 * KEYNAME.SIZEOF + KEYNAME.num, 0x3b);
        stz(s_keyname + 60 * KEYNAME.SIZEOF + KEYNAME.str, "LEFT");
        st8(s_keyname + 61 * KEYNAME.SIZEOF + KEYNAME.num, 0x3c);
        stz(s_keyname + 61 * KEYNAME.SIZEOF + KEYNAME.str, "RIGHT");
        st8(s_keyname + 62 * KEYNAME.SIZEOF + KEYNAME.num, 0x3d);
        stz(s_keyname + 62 * KEYNAME.SIZEOF + KEYNAME.str, "DOWN");
        st8(s_keyname + 63 * KEYNAME.SIZEOF + KEYNAME.num, 0x3e);
        stz(s_keyname + 63 * KEYNAME.SIZEOF + KEYNAME.str, "HOME");
        st8(s_keyname + 64 * KEYNAME.SIZEOF + KEYNAME.num, 0x3e);
        stz(s_keyname + 64 * KEYNAME.SIZEOF + KEYNAME.str, "HMCR");
        st8(s_keyname + 65 * KEYNAME.SIZEOF + KEYNAME.num, 0x3f);
        stz(s_keyname + 65 * KEYNAME.SIZEOF + KEYNAME.str, "HELP");
        st8(s_keyname + 66 * KEYNAME.SIZEOF + KEYNAME.num, 0x3f);
        stz(s_keyname + 66 * KEYNAME.SIZEOF + KEYNAME.str, "END");
        st8(s_keyname + 67 * KEYNAME.SIZEOF + KEYNAME.num, 0x40);
        stz(s_keyname + 67 * KEYNAME.SIZEOF + KEYNAME.str, "[-]");
        st8(s_keyname + 68 * KEYNAME.SIZEOF + KEYNAME.num, 0x41);
        stz(s_keyname + 68 * KEYNAME.SIZEOF + KEYNAME.str, "[/]");
        st8(s_keyname + 69 * KEYNAME.SIZEOF + KEYNAME.num, 0x42);
        stz(s_keyname + 69 * KEYNAME.SIZEOF + KEYNAME.str, "[7]");
        st8(s_keyname + 70 * KEYNAME.SIZEOF + KEYNAME.num, 0x43);
        stz(s_keyname + 70 * KEYNAME.SIZEOF + KEYNAME.str, "[8]");
        st8(s_keyname + 71 * KEYNAME.SIZEOF + KEYNAME.num, 0x44);
        stz(s_keyname + 71 * KEYNAME.SIZEOF + KEYNAME.str, "[9]");
        st8(s_keyname + 72 * KEYNAME.SIZEOF + KEYNAME.num, 0x45);
        stz(s_keyname + 72 * KEYNAME.SIZEOF + KEYNAME.str, "[*]");
        st8(s_keyname + 73 * KEYNAME.SIZEOF + KEYNAME.num, 0x46);
        stz(s_keyname + 73 * KEYNAME.SIZEOF + KEYNAME.str, "[4]");
        st8(s_keyname + 74 * KEYNAME.SIZEOF + KEYNAME.num, 0x47);
        stz(s_keyname + 74 * KEYNAME.SIZEOF + KEYNAME.str, "[5]");
        st8(s_keyname + 75 * KEYNAME.SIZEOF + KEYNAME.num, 0x48);
        stz(s_keyname + 75 * KEYNAME.SIZEOF + KEYNAME.str, "[6]");
        st8(s_keyname + 76 * KEYNAME.SIZEOF + KEYNAME.num, 0x49);
        stz(s_keyname + 76 * KEYNAME.SIZEOF + KEYNAME.str, "[+]");
        st8(s_keyname + 77 * KEYNAME.SIZEOF + KEYNAME.num, 0x4a);
        stz(s_keyname + 77 * KEYNAME.SIZEOF + KEYNAME.str, "[1]");
        st8(s_keyname + 78 * KEYNAME.SIZEOF + KEYNAME.num, 0x4b);
        stz(s_keyname + 78 * KEYNAME.SIZEOF + KEYNAME.str, "[2]");
        st8(s_keyname + 79 * KEYNAME.SIZEOF + KEYNAME.num, 0x4c);
        stz(s_keyname + 79 * KEYNAME.SIZEOF + KEYNAME.str, "[3]");
        st8(s_keyname + 80 * KEYNAME.SIZEOF + KEYNAME.num, 0x4d);
        stz(s_keyname + 80 * KEYNAME.SIZEOF + KEYNAME.str, "[=]");
        st8(s_keyname + 81 * KEYNAME.SIZEOF + KEYNAME.num, 0x4d);
        stz(s_keyname + 81 * KEYNAME.SIZEOF + KEYNAME.str, "[EQU]");
        st8(s_keyname + 82 * KEYNAME.SIZEOF + KEYNAME.num, 0x4e);
        stz(s_keyname + 82 * KEYNAME.SIZEOF + KEYNAME.str, "[0]");
        st8(s_keyname + 83 * KEYNAME.SIZEOF + KEYNAME.num, 0x4f);
        stz(s_keyname + 83 * KEYNAME.SIZEOF + KEYNAME.str, "[,]");
        st8(s_keyname + 84 * KEYNAME.SIZEOF + KEYNAME.num, 0x50);
        stz(s_keyname + 84 * KEYNAME.SIZEOF + KEYNAME.str, "[.]");
        st8(s_keyname + 85 * KEYNAME.SIZEOF + KEYNAME.num, 0x51);
        stz(s_keyname + 85 * KEYNAME.SIZEOF + KEYNAME.str, "NFER");
        st8(s_keyname + 86 * KEYNAME.SIZEOF + KEYNAME.num, 0x52);
        stz(s_keyname + 86 * KEYNAME.SIZEOF + KEYNAME.str, "VF1");
        st8(s_keyname + 87 * KEYNAME.SIZEOF + KEYNAME.num, 0x53);
        stz(s_keyname + 87 * KEYNAME.SIZEOF + KEYNAME.str, "VF2");
        st8(s_keyname + 88 * KEYNAME.SIZEOF + KEYNAME.num, 0x54);
        stz(s_keyname + 88 * KEYNAME.SIZEOF + KEYNAME.str, "VF3");
        st8(s_keyname + 89 * KEYNAME.SIZEOF + KEYNAME.num, 0x55);
        stz(s_keyname + 89 * KEYNAME.SIZEOF + KEYNAME.str, "VF4");
        st8(s_keyname + 90 * KEYNAME.SIZEOF + KEYNAME.num, 0x56);
        stz(s_keyname + 90 * KEYNAME.SIZEOF + KEYNAME.str, "VF5");
        st8(s_keyname + 91 * KEYNAME.SIZEOF + KEYNAME.num, 0x60);
        stz(s_keyname + 91 * KEYNAME.SIZEOF + KEYNAME.str, "STOP");
        st8(s_keyname + 92 * KEYNAME.SIZEOF + KEYNAME.num, 0x61);
        stz(s_keyname + 92 * KEYNAME.SIZEOF + KEYNAME.str, "COPY");
        st8(s_keyname + 93 * KEYNAME.SIZEOF + KEYNAME.num, 0x62);
        stz(s_keyname + 93 * KEYNAME.SIZEOF + KEYNAME.str, "F1");
        st8(s_keyname + 94 * KEYNAME.SIZEOF + KEYNAME.num, 0x63);
        stz(s_keyname + 94 * KEYNAME.SIZEOF + KEYNAME.str, "F2");
        st8(s_keyname + 95 * KEYNAME.SIZEOF + KEYNAME.num, 0x64);
        stz(s_keyname + 95 * KEYNAME.SIZEOF + KEYNAME.str, "F3");
        st8(s_keyname + 96 * KEYNAME.SIZEOF + KEYNAME.num, 0x65);
        stz(s_keyname + 96 * KEYNAME.SIZEOF + KEYNAME.str, "F4");
        st8(s_keyname + 97 * KEYNAME.SIZEOF + KEYNAME.num, 0x66);
        stz(s_keyname + 97 * KEYNAME.SIZEOF + KEYNAME.str, "F5");
        st8(s_keyname + 98 * KEYNAME.SIZEOF + KEYNAME.num, 0x67);
        stz(s_keyname + 98 * KEYNAME.SIZEOF + KEYNAME.str, "F6");
        st8(s_keyname + 99 * KEYNAME.SIZEOF + KEYNAME.num, 0x68);
        stz(s_keyname + 99 * KEYNAME.SIZEOF + KEYNAME.str, "F7");
        st8(s_keyname + 100 * KEYNAME.SIZEOF + KEYNAME.num, 0x69);
        stz(s_keyname + 100 * KEYNAME.SIZEOF + KEYNAME.str, "F8");
        st8(s_keyname + 101 * KEYNAME.SIZEOF + KEYNAME.num, 0x6a);
        stz(s_keyname + 101 * KEYNAME.SIZEOF + KEYNAME.str, "F9");
        st8(s_keyname + 102 * KEYNAME.SIZEOF + KEYNAME.num, 0x6b);
        stz(s_keyname + 102 * KEYNAME.SIZEOF + KEYNAME.str, "F10");
        st8(s_keyname + 103 * KEYNAME.SIZEOF + KEYNAME.num, 0x70);
        stz(s_keyname + 103 * KEYNAME.SIZEOF + KEYNAME.str, "SHIFT");
        st8(s_keyname + 104 * KEYNAME.SIZEOF + KEYNAME.num, 0x71);
        stz(s_keyname + 104 * KEYNAME.SIZEOF + KEYNAME.str, "CAPS");
        st8(s_keyname + 105 * KEYNAME.SIZEOF + KEYNAME.num, 0x72);
        stz(s_keyname + 105 * KEYNAME.SIZEOF + KEYNAME.str, "KANA");
        st8(s_keyname + 106 * KEYNAME.SIZEOF + KEYNAME.num, 0x73);
        stz(s_keyname + 106 * KEYNAME.SIZEOF + KEYNAME.str, "GRPH");
        st8(s_keyname + 107 * KEYNAME.SIZEOF + KEYNAME.num, 0x73);
        stz(s_keyname + 107 * KEYNAME.SIZEOF + KEYNAME.str, "ALT");
        st8(s_keyname + 108 * KEYNAME.SIZEOF + KEYNAME.num, 0x74);
        stz(s_keyname + 108 * KEYNAME.SIZEOF + KEYNAME.str, "CTRL");
        st8(s_keyname + 109 * KEYNAME.SIZEOF + KEYNAME.num, 0x77);
        stz(s_keyname + 109 * KEYNAME.SIZEOF + KEYNAME.str, "LWIN");
        st8(s_keyname + 110 * KEYNAME.SIZEOF + KEYNAME.num, 0x78);
        stz(s_keyname + 110 * KEYNAME.SIZEOF + KEYNAME.str, "RWIN");
        st8(s_keyname + 111 * KEYNAME.SIZEOF + KEYNAME.num, 0x79);
        stz(s_keyname + 111 * KEYNAME.SIZEOF + KEYNAME.str, "APP");
        st8(s_keyname + 112 * KEYNAME.SIZEOF + KEYNAME.num, 0x7d);
        stz(s_keyname + 112 * KEYNAME.SIZEOF + KEYNAME.str, "RSHIFT");
        init8(joykeytable, 0x2a, 0x34, 0x29, 0x1c, 0x3c, 0x48, 0x3b, 0x46, 0x3d, 0x4b, 0x3a, 0x43);
        init8(kbexflag,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0x44, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0x44, 0x45, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0x45, 0, 0, 0, 2, 0, 0x40, 0x42, 0x43, 0x41, 0, 0,
                0, 0, 0, 0x40, 0, 0, 0x42, 0, 0x43, 0, 0, 0x41, 0, 0, 0, 0,
                0, 0, 0x80, 0x80, 0x80, 0x80, 0x80, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0x80, 0x80, 0x80, 0x80, 0x80, 0x80, 0x80, 0x80, 0x80, 0x80, 0, 0, 0, 0,
                0x80, 0x80, 0x80, 0x80, 0x80, 0, 0, 0, 0x80, 0x80, 0, 0, 0, 0x80);
        init8(mousedelta,
                1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3,
                3, 4);
    }
}

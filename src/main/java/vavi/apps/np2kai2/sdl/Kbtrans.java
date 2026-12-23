// ported from np2kai: sdl/kbtrans.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.Keystat;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.NP2OSCFG;
import vavi.apps.np2kai2.struct.SDLKCNV;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * kbtrans.c
 */
@SuppressWarnings("unused")
public final class Kbtrans {

    private Kbtrans() {}

    public static final int key_states = alloc(256, 4);
    /**
     * 101 keyboard key table
     */
    public static final int sdlcnv101 = alloc(102 * SDLKCNV.SIZEOF, 4);
    /**
     * 106 keyboard key table
     */
    public static final int sdlcnv106 = alloc(103 * SDLKCNV.SIZEOF, 4);

    /** initial values of the static data */
    public static void init_() {
        st32(sdlcnv101 + SDLKCNV.sdlkey, 72);
        st8(sdlcnv101 + SDLKCNV.keycode, 0x60);
        st32(sdlcnv101 + 1 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 70);
        st8(sdlcnv101 + 1 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x61);
        st32(sdlcnv101 + 2 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 58);
        st8(sdlcnv101 + 2 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x62);
        st32(sdlcnv101 + 3 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 59);
        st8(sdlcnv101 + 3 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x63);
        st32(sdlcnv101 + 4 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 60);
        st8(sdlcnv101 + 4 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x64);
        st32(sdlcnv101 + 5 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 61);
        st8(sdlcnv101 + 5 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x65);
        st32(sdlcnv101 + 6 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 62);
        st8(sdlcnv101 + 6 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x66);
        st32(sdlcnv101 + 7 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 63);
        st8(sdlcnv101 + 7 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x67);
        st32(sdlcnv101 + 8 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 64);
        st8(sdlcnv101 + 8 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x68);
        st32(sdlcnv101 + 9 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 65);
        st8(sdlcnv101 + 9 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x69);
        st32(sdlcnv101 + 10 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 66);
        st8(sdlcnv101 + 10 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x6a);
        st32(sdlcnv101 + 11 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 67);
        st8(sdlcnv101 + 11 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x6b);
        st32(sdlcnv101 + 12 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 41);
        st8(sdlcnv101 + 12 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x00);
        st32(sdlcnv101 + 13 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 30);
        st8(sdlcnv101 + 13 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x01);
        st32(sdlcnv101 + 14 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 31);
        st8(sdlcnv101 + 14 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x02);
        st32(sdlcnv101 + 15 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 32);
        st8(sdlcnv101 + 15 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x03);
        st32(sdlcnv101 + 16 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 33);
        st8(sdlcnv101 + 16 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x04);
        st32(sdlcnv101 + 17 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 34);
        st8(sdlcnv101 + 17 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x05);
        st32(sdlcnv101 + 18 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 35);
        st8(sdlcnv101 + 18 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x06);
        st32(sdlcnv101 + 19 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 36);
        st8(sdlcnv101 + 19 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x07);
        st32(sdlcnv101 + 20 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 37);
        st8(sdlcnv101 + 20 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x08);
        st32(sdlcnv101 + 21 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 38);
        st8(sdlcnv101 + 21 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x09);
        st32(sdlcnv101 + 22 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 39);
        st8(sdlcnv101 + 22 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0a);
        st32(sdlcnv101 + 23 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 45);
        st8(sdlcnv101 + 23 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0b);
        st32(sdlcnv101 + 24 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 46);
        st8(sdlcnv101 + 24 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0c);
        st32(sdlcnv101 + 25 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 53);
        st8(sdlcnv101 + 25 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0d);
        st32(sdlcnv101 + 26 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 42);
        st8(sdlcnv101 + 26 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0e);
        st32(sdlcnv101 + 27 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 43);
        st8(sdlcnv101 + 27 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0f);
        st32(sdlcnv101 + 28 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 20);
        st8(sdlcnv101 + 28 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x10);
        st32(sdlcnv101 + 29 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 26);
        st8(sdlcnv101 + 29 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x11);
        st32(sdlcnv101 + 30 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 8);
        st8(sdlcnv101 + 30 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x12);
        st32(sdlcnv101 + 31 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 21);
        st8(sdlcnv101 + 31 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x13);
        st32(sdlcnv101 + 32 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 23);
        st8(sdlcnv101 + 32 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x14);
        st32(sdlcnv101 + 33 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 28);
        st8(sdlcnv101 + 33 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x15);
        st32(sdlcnv101 + 34 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 24);
        st8(sdlcnv101 + 34 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x16);
        st32(sdlcnv101 + 35 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 12);
        st8(sdlcnv101 + 35 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x17);
        st32(sdlcnv101 + 36 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 18);
        st8(sdlcnv101 + 36 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x18);
        st32(sdlcnv101 + 37 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 19);
        st8(sdlcnv101 + 37 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x19);
        st32(sdlcnv101 + 38 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 47);
        st8(sdlcnv101 + 38 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1a);
        st32(sdlcnv101 + 39 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 48);
        st8(sdlcnv101 + 39 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1b);
        st32(sdlcnv101 + 40 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 40);
        st8(sdlcnv101 + 40 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1c);
        st32(sdlcnv101 + 41 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 224);
        st8(sdlcnv101 + 41 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x74);
        st32(sdlcnv101 + 42 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 57);
        st8(sdlcnv101 + 42 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x71);
        st32(sdlcnv101 + 43 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 4);
        st8(sdlcnv101 + 43 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1d);
        st32(sdlcnv101 + 44 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 22);
        st8(sdlcnv101 + 44 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1e);
        st32(sdlcnv101 + 45 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 7);
        st8(sdlcnv101 + 45 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1f);
        st32(sdlcnv101 + 46 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 9);
        st8(sdlcnv101 + 46 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x20);
        st32(sdlcnv101 + 47 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 10);
        st8(sdlcnv101 + 47 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x21);
        st32(sdlcnv101 + 48 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 11);
        st8(sdlcnv101 + 48 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x22);
        st32(sdlcnv101 + 49 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 13);
        st8(sdlcnv101 + 49 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x23);
        st32(sdlcnv101 + 50 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 14);
        st8(sdlcnv101 + 50 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x24);
        st32(sdlcnv101 + 51 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 15);
        st8(sdlcnv101 + 51 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x25);
        st32(sdlcnv101 + 52 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 51);
        st8(sdlcnv101 + 52 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x26);
        st32(sdlcnv101 + 53 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 52);
        st8(sdlcnv101 + 53 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x27);
        st32(sdlcnv101 + 54 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 49);
        st8(sdlcnv101 + 54 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x28);
        st32(sdlcnv101 + 55 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 225);
        st8(sdlcnv101 + 55 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x70);
        st32(sdlcnv101 + 56 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 29);
        st8(sdlcnv101 + 56 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x29);
        st32(sdlcnv101 + 57 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 27);
        st8(sdlcnv101 + 57 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2a);
        st32(sdlcnv101 + 58 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 6);
        st8(sdlcnv101 + 58 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2b);
        st32(sdlcnv101 + 59 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 25);
        st8(sdlcnv101 + 59 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2c);
        st32(sdlcnv101 + 60 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 5);
        st8(sdlcnv101 + 60 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2d);
        st32(sdlcnv101 + 61 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 17);
        st8(sdlcnv101 + 61 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2e);
        st32(sdlcnv101 + 62 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 16);
        st8(sdlcnv101 + 62 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2f);
        st32(sdlcnv101 + 63 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 54);
        st8(sdlcnv101 + 63 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x30);
        st32(sdlcnv101 + 64 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 55);
        st8(sdlcnv101 + 64 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x31);
        st32(sdlcnv101 + 65 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 56);
        st8(sdlcnv101 + 65 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x32);
        st32(sdlcnv101 + 66 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 229);
        st8(sdlcnv101 + 66 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x7d);
        st32(sdlcnv101 + 67 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 227);
        st8(sdlcnv101 + 67 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x77);
        st32(sdlcnv101 + 68 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 228);
        st8(sdlcnv101 + 68 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x73);
        st32(sdlcnv101 + 69 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 226);
        st8(sdlcnv101 + 69 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x51);
        st32(sdlcnv101 + 70 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 44);
        st8(sdlcnv101 + 70 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x34);
        st32(sdlcnv101 + 71 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 230);
        st8(sdlcnv101 + 71 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x35);
        st32(sdlcnv101 + 72 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 231);
        st8(sdlcnv101 + 72 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x78);
        st32(sdlcnv101 + 73 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 101);
        st8(sdlcnv101 + 73 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x79);
        st32(sdlcnv101 + 74 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 73);
        st8(sdlcnv101 + 74 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x38);
        st32(sdlcnv101 + 75 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 76);
        st8(sdlcnv101 + 75 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x39);
        st32(sdlcnv101 + 76 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 75);
        st8(sdlcnv101 + 76 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x36);
        st32(sdlcnv101 + 77 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 78);
        st8(sdlcnv101 + 77 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x37);
        st32(sdlcnv101 + 78 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 82);
        st8(sdlcnv101 + 78 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3a);
        st32(sdlcnv101 + 79 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 80);
        st8(sdlcnv101 + 79 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3b);
        st32(sdlcnv101 + 80 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 79);
        st8(sdlcnv101 + 80 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3c);
        st32(sdlcnv101 + 81 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 81);
        st8(sdlcnv101 + 81 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3d);
        st32(sdlcnv101 + 82 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 74);
        st8(sdlcnv101 + 82 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3e);
        st32(sdlcnv101 + 83 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 77);
        st8(sdlcnv101 + 83 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3f);
        st32(sdlcnv101 + 84 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 86);
        st8(sdlcnv101 + 84 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x40);
        st32(sdlcnv101 + 85 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 84);
        st8(sdlcnv101 + 85 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x41);
        st32(sdlcnv101 + 86 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 95);
        st8(sdlcnv101 + 86 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x42);
        st32(sdlcnv101 + 87 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 96);
        st8(sdlcnv101 + 87 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x43);
        st32(sdlcnv101 + 88 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 97);
        st8(sdlcnv101 + 88 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x44);
        st32(sdlcnv101 + 89 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 85);
        st8(sdlcnv101 + 89 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x45);
        st32(sdlcnv101 + 90 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 92);
        st8(sdlcnv101 + 90 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x46);
        st32(sdlcnv101 + 91 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 93);
        st8(sdlcnv101 + 91 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x47);
        st32(sdlcnv101 + 92 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 94);
        st8(sdlcnv101 + 92 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x48);
        st32(sdlcnv101 + 93 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 87);
        st8(sdlcnv101 + 93 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x49);
        st32(sdlcnv101 + 94 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 89);
        st8(sdlcnv101 + 94 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4a);
        st32(sdlcnv101 + 95 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 90);
        st8(sdlcnv101 + 95 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4b);
        st32(sdlcnv101 + 96 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 91);
        st8(sdlcnv101 + 96 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4c);
        st32(sdlcnv101 + 97 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 103);
        st8(sdlcnv101 + 97 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4d);
        st32(sdlcnv101 + 98 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 98);
        st8(sdlcnv101 + 98 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4e);
        st32(sdlcnv101 + 99 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 133);
        st8(sdlcnv101 + 99 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4f);
        st32(sdlcnv101 + 100 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 99);
        st8(sdlcnv101 + 100 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x50);
        st32(sdlcnv101 + 101 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 88);
        st8(sdlcnv101 + 101 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1c);
        st32(sdlcnv106 + SDLKCNV.sdlkey, 72);
        st8(sdlcnv106 + SDLKCNV.keycode, 0x60);
        st32(sdlcnv106 + 1 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 70);
        st8(sdlcnv106 + 1 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x61);
        st32(sdlcnv106 + 2 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 58);
        st8(sdlcnv106 + 2 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x62);
        st32(sdlcnv106 + 3 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 59);
        st8(sdlcnv106 + 3 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x63);
        st32(sdlcnv106 + 4 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 60);
        st8(sdlcnv106 + 4 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x64);
        st32(sdlcnv106 + 5 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 61);
        st8(sdlcnv106 + 5 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x65);
        st32(sdlcnv106 + 6 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 62);
        st8(sdlcnv106 + 6 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x66);
        st32(sdlcnv106 + 7 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 63);
        st8(sdlcnv106 + 7 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x67);
        st32(sdlcnv106 + 8 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 64);
        st8(sdlcnv106 + 8 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x68);
        st32(sdlcnv106 + 9 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 65);
        st8(sdlcnv106 + 9 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x69);
        st32(sdlcnv106 + 10 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 66);
        st8(sdlcnv106 + 10 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x6a);
        st32(sdlcnv106 + 11 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 67);
        st8(sdlcnv106 + 11 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x6b);
        st32(sdlcnv106 + 12 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 41);
        st8(sdlcnv106 + 12 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x00);
        st32(sdlcnv106 + 13 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 30);
        st8(sdlcnv106 + 13 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x01);
        st32(sdlcnv106 + 14 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 31);
        st8(sdlcnv106 + 14 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x02);
        st32(sdlcnv106 + 15 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 32);
        st8(sdlcnv106 + 15 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x03);
        st32(sdlcnv106 + 16 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 33);
        st8(sdlcnv106 + 16 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x04);
        st32(sdlcnv106 + 17 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 34);
        st8(sdlcnv106 + 17 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x05);
        st32(sdlcnv106 + 18 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 35);
        st8(sdlcnv106 + 18 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x06);
        st32(sdlcnv106 + 19 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 36);
        st8(sdlcnv106 + 19 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x07);
        st32(sdlcnv106 + 20 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 37);
        st8(sdlcnv106 + 20 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x08);
        st32(sdlcnv106 + 21 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 38);
        st8(sdlcnv106 + 21 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x09);
        st32(sdlcnv106 + 22 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 39);
        st8(sdlcnv106 + 22 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0a);
        st32(sdlcnv106 + 23 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 45);
        st8(sdlcnv106 + 23 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0b);
        st32(sdlcnv106 + 24 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 46);
        st8(sdlcnv106 + 24 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0c);
        st32(sdlcnv106 + 25 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 137);
        st8(sdlcnv106 + 25 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0d);
        st32(sdlcnv106 + 26 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 42);
        st8(sdlcnv106 + 26 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0e);
        st32(sdlcnv106 + 27 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 43);
        st8(sdlcnv106 + 27 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x0f);
        st32(sdlcnv106 + 28 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 20);
        st8(sdlcnv106 + 28 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x10);
        st32(sdlcnv106 + 29 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 26);
        st8(sdlcnv106 + 29 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x11);
        st32(sdlcnv106 + 30 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 8);
        st8(sdlcnv106 + 30 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x12);
        st32(sdlcnv106 + 31 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 21);
        st8(sdlcnv106 + 31 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x13);
        st32(sdlcnv106 + 32 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 23);
        st8(sdlcnv106 + 32 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x14);
        st32(sdlcnv106 + 33 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 28);
        st8(sdlcnv106 + 33 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x15);
        st32(sdlcnv106 + 34 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 24);
        st8(sdlcnv106 + 34 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x16);
        st32(sdlcnv106 + 35 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 12);
        st8(sdlcnv106 + 35 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x17);
        st32(sdlcnv106 + 36 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 18);
        st8(sdlcnv106 + 36 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x18);
        st32(sdlcnv106 + 37 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 19);
        st8(sdlcnv106 + 37 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x19);
        st32(sdlcnv106 + 38 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 47);
        st8(sdlcnv106 + 38 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1a);
        st32(sdlcnv106 + 39 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 48);
        st8(sdlcnv106 + 39 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1b);
        st32(sdlcnv106 + 40 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 40);
        st8(sdlcnv106 + 40 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1c);
        st32(sdlcnv106 + 41 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 224);
        st8(sdlcnv106 + 41 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x74);
        st32(sdlcnv106 + 42 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 57);
        st8(sdlcnv106 + 42 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x71);
        st32(sdlcnv106 + 43 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 4);
        st8(sdlcnv106 + 43 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1d);
        st32(sdlcnv106 + 44 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 22);
        st8(sdlcnv106 + 44 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1e);
        st32(sdlcnv106 + 45 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 7);
        st8(sdlcnv106 + 45 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1f);
        st32(sdlcnv106 + 46 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 9);
        st8(sdlcnv106 + 46 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x20);
        st32(sdlcnv106 + 47 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 10);
        st8(sdlcnv106 + 47 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x21);
        st32(sdlcnv106 + 48 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 11);
        st8(sdlcnv106 + 48 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x22);
        st32(sdlcnv106 + 49 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 13);
        st8(sdlcnv106 + 49 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x23);
        st32(sdlcnv106 + 50 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 14);
        st8(sdlcnv106 + 50 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x24);
        st32(sdlcnv106 + 51 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 15);
        st8(sdlcnv106 + 51 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x25);
        st32(sdlcnv106 + 52 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 51);
        st8(sdlcnv106 + 52 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x26);
        st32(sdlcnv106 + 53 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 52);
        st8(sdlcnv106 + 53 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x27);
        st32(sdlcnv106 + 54 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 49);
        st8(sdlcnv106 + 54 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x28);
        st32(sdlcnv106 + 55 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 225);
        st8(sdlcnv106 + 55 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x70);
        st32(sdlcnv106 + 56 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 29);
        st8(sdlcnv106 + 56 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x29);
        st32(sdlcnv106 + 57 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 27);
        st8(sdlcnv106 + 57 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2a);
        st32(sdlcnv106 + 58 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 6);
        st8(sdlcnv106 + 58 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2b);
        st32(sdlcnv106 + 59 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 25);
        st8(sdlcnv106 + 59 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2c);
        st32(sdlcnv106 + 60 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 5);
        st8(sdlcnv106 + 60 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2d);
        st32(sdlcnv106 + 61 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 17);
        st8(sdlcnv106 + 61 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2e);
        st32(sdlcnv106 + 62 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 16);
        st8(sdlcnv106 + 62 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x2f);
        st32(sdlcnv106 + 63 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 54);
        st8(sdlcnv106 + 63 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x30);
        st32(sdlcnv106 + 64 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 55);
        st8(sdlcnv106 + 64 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x31);
        st32(sdlcnv106 + 65 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 56);
        st8(sdlcnv106 + 65 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x32);
        st32(sdlcnv106 + 66 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 135);
        st8(sdlcnv106 + 66 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x33);
        st32(sdlcnv106 + 67 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 229);
        st8(sdlcnv106 + 67 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x7d);
        st32(sdlcnv106 + 68 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 227);
        st8(sdlcnv106 + 68 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x77);
        st32(sdlcnv106 + 69 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 228);
        st8(sdlcnv106 + 69 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x73);
        st32(sdlcnv106 + 70 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 226);
        st8(sdlcnv106 + 70 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x51);
        st32(sdlcnv106 + 71 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 44);
        st8(sdlcnv106 + 71 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x34);
        st32(sdlcnv106 + 72 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 230);
        st8(sdlcnv106 + 72 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x35);
        st32(sdlcnv106 + 73 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 231);
        st8(sdlcnv106 + 73 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x78);
        st32(sdlcnv106 + 74 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 101);
        st8(sdlcnv106 + 74 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x79);
        st32(sdlcnv106 + 75 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 73);
        st8(sdlcnv106 + 75 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x38);
        st32(sdlcnv106 + 76 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 76);
        st8(sdlcnv106 + 76 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x39);
        st32(sdlcnv106 + 77 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 75);
        st8(sdlcnv106 + 77 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x36);
        st32(sdlcnv106 + 78 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 78);
        st8(sdlcnv106 + 78 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x37);
        st32(sdlcnv106 + 79 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 82);
        st8(sdlcnv106 + 79 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3a);
        st32(sdlcnv106 + 80 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 80);
        st8(sdlcnv106 + 80 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3b);
        st32(sdlcnv106 + 81 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 79);
        st8(sdlcnv106 + 81 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3c);
        st32(sdlcnv106 + 82 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 81);
        st8(sdlcnv106 + 82 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3d);
        st32(sdlcnv106 + 83 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 74);
        st8(sdlcnv106 + 83 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3e);
        st32(sdlcnv106 + 84 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 77);
        st8(sdlcnv106 + 84 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x3f);
        st32(sdlcnv106 + 85 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 86);
        st8(sdlcnv106 + 85 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x40);
        st32(sdlcnv106 + 86 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 84);
        st8(sdlcnv106 + 86 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x41);
        st32(sdlcnv106 + 87 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 95);
        st8(sdlcnv106 + 87 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x42);
        st32(sdlcnv106 + 88 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 96);
        st8(sdlcnv106 + 88 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x43);
        st32(sdlcnv106 + 89 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 97);
        st8(sdlcnv106 + 89 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x44);
        st32(sdlcnv106 + 90 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 85);
        st8(sdlcnv106 + 90 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x45);
        st32(sdlcnv106 + 91 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 92);
        st8(sdlcnv106 + 91 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x46);
        st32(sdlcnv106 + 92 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 93);
        st8(sdlcnv106 + 92 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x47);
        st32(sdlcnv106 + 93 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 94);
        st8(sdlcnv106 + 93 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x48);
        st32(sdlcnv106 + 94 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 87);
        st8(sdlcnv106 + 94 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x49);
        st32(sdlcnv106 + 95 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 89);
        st8(sdlcnv106 + 95 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4a);
        st32(sdlcnv106 + 96 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 90);
        st8(sdlcnv106 + 96 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4b);
        st32(sdlcnv106 + 97 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 91);
        st8(sdlcnv106 + 97 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4c);
        st32(sdlcnv106 + 98 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 103);
        st8(sdlcnv106 + 98 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4d);
        st32(sdlcnv106 + 99 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 98);
        st8(sdlcnv106 + 99 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4e);
        st32(sdlcnv106 + 100 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 133);
        st8(sdlcnv106 + 100 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x4f);
        st32(sdlcnv106 + 101 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 99);
        st8(sdlcnv106 + 101 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x50);
        st32(sdlcnv106 + 102 * SDLKCNV.SIZEOF + SDLKCNV.sdlkey, 88);
        st8(sdlcnv106 + 102 * SDLKCNV.SIZEOF + SDLKCNV.keycode, 0x1c);
    }

    public static int getKey(int key) {
        int i = 0;
        int imax = 0;
        int sdlcnv = 0;
        if (ldu8(Np2.np2oscfg + NP2OSCFG.xrollkey) != 0) {
            if (key == 75) {
                key = 78;
            } else if (key == 78) {
                key = 75;
            }
        }
        if (ldu8(Np2.np2oscfg + NP2OSCFG.KEYBOARD) == Kbdmng_h.KEY_KEY101) {
            sdlcnv = sdlcnv101;
            imax = 102 * SDLKCNV.SIZEOF / SDLKCNV.SIZEOF;
        } else {
            sdlcnv = sdlcnv106;
            imax = 103 * SDLKCNV.SIZEOF / SDLKCNV.SIZEOF;
        }
        for (i = 0; Integer.compareUnsigned(i, imax) < 0; i++) {
            if (ld32(sdlcnv + i * SDLKCNV.SIZEOF + SDLKCNV.sdlkey) == key) {
                return ldu8(sdlcnv + i * SDLKCNV.SIZEOF + SDLKCNV.keycode);
            }
        }
        return 0xff;
    }

    /**
     * reset Key
     */
    public static void sdlkbd_reset() {
        Libc.memset(key_states, 0, 256);
    }

    /**
     * Key down
     * @param[in] key Key code
     */
    public static void sdlkbd_keydown(int key) {
        int data = 0;
        data = getKey(key);
        if (data != 0xff && ldu8(key_states + key) == 0) {
            Keystat.keystat_keydown(data);
            st8(key_states + key, 1);
        }
    }

    /**
     * Key up
     * @param[in] key Key code
     */
    public static void sdlkbd_keyup(int key) {
        int data = 0;
        data = getKey(key);
        if (data != 0xff && ldu8(key_states + key) != 0) {
            Keystat.keystat_keyup(data);
            st8(key_states + key, 0);
        }
    }
}

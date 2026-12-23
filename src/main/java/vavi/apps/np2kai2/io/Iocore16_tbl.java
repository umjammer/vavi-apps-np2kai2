// ported from np2kai: io/iocore16.tbl

package vavi.apps.np2kai2.io;

import vavi.apps.np2kai2.struct.TERMTBL;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * iocore16.tbl
 */
@SuppressWarnings("unused")
public final class Iocore16_tbl {

    private Iocore16_tbl() {}

    public static final int TERM_WORD = 1;
    public static final int TERM_ACTIVE = 2;
    public static final int TERM_PLUS = 3;
    public static final int TERM_MINUS = 4;
    public static final int TERM_EXT08 = 5;

    /**
     * word terminate
     */
    public static final int word_term = alloc(18, 4);
    /**
     * active terminate
     */
    public static final int active_term = alloc(7, 4);
    /**
     * upper +
     */
    public static final int plus_term = alloc(13, 4);
    /**
     * upper -
     */
    public static final int minus_term = alloc(18, 4);
    /**
     * extend
     */
    public static final int ext08_term = alloc(4, 4);
    public static final int termtbl = alloc(5 * TERMTBL.SIZEOF, 4);

    /** initial values of the static data */
    public static void init_() {
        init8(word_term,
                0x01, 0x03, 0x05, 0x07, 0x09, 0x0b, 0x0d, 0x0f, 0x15, 0x19, 0x1f, 0x21, 0x23, 0x25, 0x27, 0x29,
                0xf2, 0xf6);
        init8(active_term, 0xd0, 0xd2, 0xd4, 0xd6, 0xd8, 0xdc, 0xde);
        init8(plus_term, 0x30, 0x32, 0x34, 0x36, 0x40, 0x42, 0x44, 0x46, 0x71, 0x75, 0x79, 0xad, 0xaf);
        init8(minus_term,
                0x60, 0x62, 0x64, 0x68, 0x6a, 0x6c, 0x70, 0x72, 0x74, 0x76, 0x7a, 0x7c, 0xa0, 0xa2, 0xa4, 0xa6,
                0xa8, 0xac);
        init8(ext08_term, 0x20, 0x22, 0x24, 0x26);
        st32(termtbl + TERMTBL.item, word_term);
        st32(termtbl + TERMTBL.items, 18);
        st32(termtbl + 1 * TERMTBL.SIZEOF + TERMTBL.item, active_term);
        st32(termtbl + 1 * TERMTBL.SIZEOF + TERMTBL.items, 7);
        st32(termtbl + 2 * TERMTBL.SIZEOF + TERMTBL.item, plus_term);
        st32(termtbl + 2 * TERMTBL.SIZEOF + TERMTBL.items, 13);
        st32(termtbl + 3 * TERMTBL.SIZEOF + TERMTBL.item, minus_term);
        st32(termtbl + 3 * TERMTBL.SIZEOF + TERMTBL.items, 18);
        st32(termtbl + 4 * TERMTBL.SIZEOF + TERMTBL.item, ext08_term);
        st32(termtbl + 4 * TERMTBL.SIZEOF + TERMTBL.items, 4);
    }
}

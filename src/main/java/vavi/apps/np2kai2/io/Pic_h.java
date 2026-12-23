// ported from np2kai: io/pic.h

package vavi.apps.np2kai2.io;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * pic.h
 */
@SuppressWarnings("unused")
public final class Pic_h {

    private Pic_h() {}

    public static final int PIC_SYSTEMTIMER = 1;
    public static final int PIC_KEYBOARD = 2;
    public static final int PIC_CRTV = 4;
    public static final int PIC_INT0 = 8;
    public static final int PIC_RS232C = 16;
    public static final int PIC_INT1 = 32;
    public static final int PIC_INT2 = 64;
    public static final int PIC_SLAVE = 128;
    public static final int PIC_PRINTER = 1;
    public static final int PIC_INT3 = 2;
    public static final int PIC_INT41 = 4;
    public static final int PIC_INT42 = 8;
    public static final int PIC_INT5 = 16;
    public static final int PIC_INT6 = 32;
    public static final int PIC_NDP = 64;
    public static final int IRQ_INT0 = 3;
    public static final int IRQ_INT1 = 5;
    public static final int IRQ_INT2 = 6;
    public static final int IRQ_INT3 = 9;
    public static final int IRQ_INT41 = 10;
    public static final int IRQ_INT42 = 11;
    public static final int IRQ_INT5 = 12;
    public static final int IRQ_INT6 = 13;
}

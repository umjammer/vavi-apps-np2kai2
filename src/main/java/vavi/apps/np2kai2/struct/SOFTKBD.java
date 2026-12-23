// ported from np2kai: generic/softkbd.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SOFTKBD
 */
public final class SOFTKBD {

    private SOFTKBD() {}

    public static final int SIZEOF = 156;

    /** u8 */
    public static final int key = 0;
    /** u8 */
    public static final int key2 = 1;
    /** u8 */
    public static final int led = 2;
    /** u8 */
    public static final int flag = 3;
    /** void* */
    public static final int ptr = 4;
    /** struct CMNBMP */
    public static final int bmp = 8;
    /** struct CMNPAL[16] */
    public static final int pal = 92;
}

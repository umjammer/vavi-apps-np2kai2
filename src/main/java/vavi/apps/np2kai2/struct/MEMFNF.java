// ported from np2kai: i386c/cpumem.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct MEMFNF
 */
public final class MEMFNF {

    private MEMFNF() {}

    public static final int SIZEOF = 192;

    /** fn*[8] */
    public static final int rd8 = 0;
    /** fn*[8] */
    public static final int wr8 = 32;
    /** fn*[8] */
    public static final int rd16 = 64;
    /** fn*[8] */
    public static final int wr16 = 96;
    /** fn*[8] */
    public static final int rd32 = 128;
    /** fn*[8] */
    public static final int wr32 = 160;
}

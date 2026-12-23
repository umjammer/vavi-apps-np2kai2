// ported from np2kai: generic/hostdrvs.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct SFNUSEDSLOT
 */
public final class SFNUSEDSLOT {

    private SFNUSEDSLOT() {}

    public static final int SIZEOF = 12;

    /** s8[11] */
    public static final int fcbname = 0;
    /** bool */
    public static final int used = 11;
}

// ported from np2kai: cxx/if.h.std

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct ifreq
 */
public final class ifreq {

    private ifreq() {}

    public static final int SIZEOF = 32;

    /** s8[16] */
    public static final int ifr_name = 0;
    /** struct  */
    public static final int ifr_ifru = 16;
}

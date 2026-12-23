// ported from np2kai: i386c/ia32/paging.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct tlb_t
 */
public final class tlb_t {

    private tlb_t() {}

    public static final int SIZEOF = 1024;

    /** struct tlb_entry[64] */
    public static final int entry = 0;
}

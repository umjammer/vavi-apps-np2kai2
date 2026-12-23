// ported from np2kai: i386c/ia32/paging.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct tlb_entry
 */
public final class tlb_entry {

    private tlb_entry() {}

    public static final int SIZEOF = 16;

    /** u32 */
    public static final int tag = 0;
    /** u32 */
    public static final int paddr = 4;
    /** u8* */
    public static final int host_page = 8;
    /** u32 */
    public static final int fast_flags = 12;
}

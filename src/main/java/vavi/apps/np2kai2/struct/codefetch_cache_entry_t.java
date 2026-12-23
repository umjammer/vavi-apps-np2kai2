// ported from np2kai: i386c/ia32/paging.c

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct codefetch_cache_entry_t
 */
public final class codefetch_cache_entry_t {

    private codefetch_cache_entry_t() {}

    public static final int SIZEOF = 12;

    /** u32 */
    public static final int lpage = 0;
    /** s32 */
    public static final int ucrw = 4;
    /** u8* */
    public static final int host_page = 8;
}

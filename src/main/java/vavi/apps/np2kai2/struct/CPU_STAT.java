// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct CPU_STAT
 */
public final class CPU_STAT {

    private CPU_STAT() {}

    public static final int SIZEOF = 224;

    /** struct descriptor_t[6] */
    public static final int sreg = 0;
    /** struct descriptor_t */
    public static final int ldtr = 144;
    /** struct descriptor_t */
    public static final int tr = 168;
    /** u32 */
    public static final int adrsmask = 192;
    /** u32 */
    public static final int ovflag = 196;
    /** u8 */
    public static final int ss_32 = 200;
    /** u8 */
    public static final int resetreq = 201;
    /** u8 */
    public static final int trap = 202;
    /** u8 */
    public static final int page_wp = 203;
    /** u8 */
    public static final int protected_mode = 204;
    /** u8 */
    public static final int paging = 205;
    /** u8 */
    public static final int vm86 = 206;
    /** u8 */
    public static final int user_mode = 207;
    /** u8 */
    public static final int hlt = 208;
    /** u8 */
    public static final int bp = 209;
    /** u8 */
    public static final int bp_ev = 210;
    /** u8 */
    public static final int backout_sp = 211;
    /** u32 */
    public static final int pde_base = 212;
    /** u32 */
    public static final int ioaddr = 216;
    /** u16 */
    public static final int iolimit = 220;
    /** u8 */
    public static final int nerror = 222;
    /** u8 */
    public static final int prev_exception = 223;
}

// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct disasm_context_t
 */
public final class disasm_context_t {

    private disasm_context_t() {}

    public static final int SIZEOF = 356;

    /** u32 */
    public static final int val = 0;
    /** u32 */
    public static final int eip = 4;
    /** bool */
    public static final int op32 = 8;
    /** bool */
    public static final int as32 = 9;
    /** u32 */
    public static final int baseaddr = 12;
    /** u8[3] */
    public static final int opcode = 16;
    /** u8 */
    public static final int modrm = 19;
    /** u8 */
    public static final int sib = 20;
    /** bool */
    public static final int useseg = 21;
    /** s32 */
    public static final int seg = 24;
    /** u8[32] */
    public static final int opbyte = 28;
    /** s32 */
    public static final int nopbytes = 60;
    /** s8[256] */
    public static final int str = 64;
    /** u32 */
    public static final int remain = 320;
    /** s8* */
    public static final int next = 324;
    /** s8* */
    public static final int prefix = 328;
    /** s8* */
    public static final int op = 332;
    /** s8*[3] */
    public static final int arg = 336;
    /** s32 */
    public static final int narg = 348;
    /** s8 */
    public static final int pad = 352;
}

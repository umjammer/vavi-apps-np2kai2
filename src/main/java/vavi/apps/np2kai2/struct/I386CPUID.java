// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.struct;


/**
 * offsets of struct I386CPUID
 */
public final class I386CPUID {

    private I386CPUID() {}

    public static final int SIZEOF = 244;

    /** u32 */
    public static final int version = 0;
    /** s8[16] */
    public static final int cpu_vendor = 4;
    /** u32 */
    public static final int cpu_family = 20;
    /** u32 */
    public static final int cpu_model = 24;
    /** u32 */
    public static final int cpu_stepping = 28;
    /** u32 */
    public static final int cpu_feature = 32;
    /** u32 */
    public static final int cpu_feature_ex = 36;
    /** s8[64] */
    public static final int cpu_brandstring = 40;
    /** u32 */
    public static final int cpu_brandid = 104;
    /** u32 */
    public static final int cpu_feature_ecx = 108;
    /** u32 */
    public static final int cpu_eflags_mask = 112;
    /** u8 */
    public static final int allow_movCS = 116;
    /** u8[3] */
    public static final int reserved8 = 117;
    /** u32 */
    public static final int cpu_feature_ex_ecx = 120;
    /** u32[29] */
    public static final int reserved = 124;
    /** u8 */
    public static final int fpu_type = 240;
}

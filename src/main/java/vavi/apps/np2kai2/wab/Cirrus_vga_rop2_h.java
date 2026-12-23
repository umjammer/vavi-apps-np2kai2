// ported from np2kai: wab/cirrus_vga_rop2.h

package vavi.apps.np2kai2.wab;

import vavi.apps.np2kai2.struct.CirrusVGAState;
import vavi.apps.np2kai2.struct.NP2CLVGA;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cirrus_vga_rop2.h
 */
@SuppressWarnings("unused")
public final class Cirrus_vga_rop2_h {

    private Cirrus_vga_rop2_h() {}

    public static final int fp_cirrus_colorexpand_0_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_0_16);
    public static final int fp_cirrus_colorexpand_0_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_0_24);
    public static final int fp_cirrus_colorexpand_0_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_0_32);
    public static final int fp_cirrus_colorexpand_0_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_0_8);
    public static final int fp_cirrus_colorexpand_1_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_1_16);
    public static final int fp_cirrus_colorexpand_1_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_1_24);
    public static final int fp_cirrus_colorexpand_1_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_1_32);
    public static final int fp_cirrus_colorexpand_1_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_1_8);
    public static final int fp_cirrus_colorexpand_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notdst_16);
    public static final int fp_cirrus_colorexpand_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notdst_24);
    public static final int fp_cirrus_colorexpand_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notdst_32);
    public static final int fp_cirrus_colorexpand_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notdst_8);
    public static final int fp_cirrus_colorexpand_notsrc_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_16);
    public static final int fp_cirrus_colorexpand_notsrc_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_24);
    public static final int fp_cirrus_colorexpand_notsrc_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_32);
    public static final int fp_cirrus_colorexpand_notsrc_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_8);
    public static final int fp_cirrus_colorexpand_notsrc_and_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_and_dst_16);
    public static final int fp_cirrus_colorexpand_notsrc_and_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_and_dst_24);
    public static final int fp_cirrus_colorexpand_notsrc_and_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_and_dst_32);
    public static final int fp_cirrus_colorexpand_notsrc_and_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_and_dst_8);
    public static final int fp_cirrus_colorexpand_notsrc_and_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_and_notdst_16);
    public static final int fp_cirrus_colorexpand_notsrc_and_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_and_notdst_24);
    public static final int fp_cirrus_colorexpand_notsrc_and_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_and_notdst_32);
    public static final int fp_cirrus_colorexpand_notsrc_and_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_and_notdst_8);
    public static final int fp_cirrus_colorexpand_notsrc_or_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_or_dst_16);
    public static final int fp_cirrus_colorexpand_notsrc_or_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_or_dst_24);
    public static final int fp_cirrus_colorexpand_notsrc_or_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_or_dst_32);
    public static final int fp_cirrus_colorexpand_notsrc_or_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_or_dst_8);
    public static final int fp_cirrus_colorexpand_notsrc_or_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_or_notdst_16);
    public static final int fp_cirrus_colorexpand_notsrc_or_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_or_notdst_24);
    public static final int fp_cirrus_colorexpand_notsrc_or_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_or_notdst_32);
    public static final int fp_cirrus_colorexpand_notsrc_or_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_notsrc_or_notdst_8);
    public static final int fp_cirrus_colorexpand_pattern_0_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_0_16);
    public static final int fp_cirrus_colorexpand_pattern_0_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_0_24);
    public static final int fp_cirrus_colorexpand_pattern_0_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_0_32);
    public static final int fp_cirrus_colorexpand_pattern_0_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_0_8);
    public static final int fp_cirrus_colorexpand_pattern_1_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_1_16);
    public static final int fp_cirrus_colorexpand_pattern_1_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_1_24);
    public static final int fp_cirrus_colorexpand_pattern_1_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_1_32);
    public static final int fp_cirrus_colorexpand_pattern_1_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_1_8);
    public static final int fp_cirrus_colorexpand_pattern_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notdst_16);
    public static final int fp_cirrus_colorexpand_pattern_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notdst_24);
    public static final int fp_cirrus_colorexpand_pattern_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notdst_32);
    public static final int fp_cirrus_colorexpand_pattern_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notdst_8);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_16);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_24);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_32);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_8);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_and_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_and_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_and_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_and_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_and_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_and_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_and_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_and_dst_8);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_and_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_and_notdst_16);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_and_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_and_notdst_24);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_and_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_and_notdst_32);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_and_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_and_notdst_8);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_or_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_or_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_or_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_or_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_or_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_or_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_or_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_or_dst_8);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_or_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_or_notdst_16);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_or_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_or_notdst_24);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_or_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_or_notdst_32);
    public static final int fp_cirrus_colorexpand_pattern_notsrc_or_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_notsrc_or_notdst_8);
    public static final int fp_cirrus_colorexpand_pattern_src_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_16);
    public static final int fp_cirrus_colorexpand_pattern_src_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_24);
    public static final int fp_cirrus_colorexpand_pattern_src_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_32);
    public static final int fp_cirrus_colorexpand_pattern_src_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_8);
    public static final int fp_cirrus_colorexpand_pattern_src_and_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_and_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_src_and_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_and_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_src_and_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_and_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_src_and_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_and_dst_8);
    public static final int fp_cirrus_colorexpand_pattern_src_and_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_and_notdst_16);
    public static final int fp_cirrus_colorexpand_pattern_src_and_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_and_notdst_24);
    public static final int fp_cirrus_colorexpand_pattern_src_and_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_and_notdst_32);
    public static final int fp_cirrus_colorexpand_pattern_src_and_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_and_notdst_8);
    public static final int fp_cirrus_colorexpand_pattern_src_notxor_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_notxor_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_src_notxor_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_notxor_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_src_notxor_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_notxor_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_src_notxor_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_notxor_dst_8);
    public static final int fp_cirrus_colorexpand_pattern_src_or_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_or_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_src_or_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_or_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_src_or_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_or_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_src_or_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_or_dst_8);
    public static final int fp_cirrus_colorexpand_pattern_src_or_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_or_notdst_16);
    public static final int fp_cirrus_colorexpand_pattern_src_or_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_or_notdst_24);
    public static final int fp_cirrus_colorexpand_pattern_src_or_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_or_notdst_32);
    public static final int fp_cirrus_colorexpand_pattern_src_or_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_or_notdst_8);
    public static final int fp_cirrus_colorexpand_pattern_src_xor_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_xor_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_src_xor_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_xor_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_src_xor_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_xor_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_src_xor_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_src_xor_dst_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_0_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_0_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_0_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_0_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_0_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_0_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_0_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_0_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_1_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_1_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_1_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_1_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_1_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_1_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_1_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_1_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notdst_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notdst_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notdst_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notdst_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_and_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_and_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_and_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_and_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_and_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_and_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_and_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_and_dst_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_and_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_and_notdst_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_and_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_and_notdst_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_and_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_and_notdst_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_and_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_and_notdst_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_or_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_or_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_or_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_or_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_or_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_or_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_or_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_or_dst_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_or_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_or_notdst_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_or_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_or_notdst_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_or_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_or_notdst_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_notsrc_or_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_notsrc_or_notdst_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_and_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_and_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_and_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_and_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_and_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_and_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_and_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_and_dst_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_and_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_and_notdst_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_and_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_and_notdst_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_and_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_and_notdst_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_and_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_and_notdst_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_notxor_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_notxor_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_notxor_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_notxor_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_notxor_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_notxor_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_notxor_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_notxor_dst_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_or_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_or_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_or_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_or_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_or_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_or_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_or_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_or_dst_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_or_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_or_notdst_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_or_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_or_notdst_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_or_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_or_notdst_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_or_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_or_notdst_8);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_xor_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_xor_dst_16);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_xor_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_xor_dst_24);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_xor_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_xor_dst_32);
    public static final int fp_cirrus_colorexpand_pattern_transp_src_xor_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_pattern_transp_src_xor_dst_8);
    public static final int fp_cirrus_colorexpand_src_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_16);
    public static final int fp_cirrus_colorexpand_src_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_24);
    public static final int fp_cirrus_colorexpand_src_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_32);
    public static final int fp_cirrus_colorexpand_src_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_8);
    public static final int fp_cirrus_colorexpand_src_and_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_and_dst_16);
    public static final int fp_cirrus_colorexpand_src_and_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_and_dst_24);
    public static final int fp_cirrus_colorexpand_src_and_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_and_dst_32);
    public static final int fp_cirrus_colorexpand_src_and_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_and_dst_8);
    public static final int fp_cirrus_colorexpand_src_and_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_and_notdst_16);
    public static final int fp_cirrus_colorexpand_src_and_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_and_notdst_24);
    public static final int fp_cirrus_colorexpand_src_and_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_and_notdst_32);
    public static final int fp_cirrus_colorexpand_src_and_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_and_notdst_8);
    public static final int fp_cirrus_colorexpand_src_notxor_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_notxor_dst_16);
    public static final int fp_cirrus_colorexpand_src_notxor_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_notxor_dst_24);
    public static final int fp_cirrus_colorexpand_src_notxor_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_notxor_dst_32);
    public static final int fp_cirrus_colorexpand_src_notxor_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_notxor_dst_8);
    public static final int fp_cirrus_colorexpand_src_or_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_or_dst_16);
    public static final int fp_cirrus_colorexpand_src_or_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_or_dst_24);
    public static final int fp_cirrus_colorexpand_src_or_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_or_dst_32);
    public static final int fp_cirrus_colorexpand_src_or_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_or_dst_8);
    public static final int fp_cirrus_colorexpand_src_or_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_or_notdst_16);
    public static final int fp_cirrus_colorexpand_src_or_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_or_notdst_24);
    public static final int fp_cirrus_colorexpand_src_or_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_or_notdst_32);
    public static final int fp_cirrus_colorexpand_src_or_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_or_notdst_8);
    public static final int fp_cirrus_colorexpand_src_xor_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_xor_dst_16);
    public static final int fp_cirrus_colorexpand_src_xor_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_xor_dst_24);
    public static final int fp_cirrus_colorexpand_src_xor_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_xor_dst_32);
    public static final int fp_cirrus_colorexpand_src_xor_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_src_xor_dst_8);
    public static final int fp_cirrus_colorexpand_transp_0_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_0_16);
    public static final int fp_cirrus_colorexpand_transp_0_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_0_24);
    public static final int fp_cirrus_colorexpand_transp_0_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_0_32);
    public static final int fp_cirrus_colorexpand_transp_0_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_0_8);
    public static final int fp_cirrus_colorexpand_transp_1_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_1_16);
    public static final int fp_cirrus_colorexpand_transp_1_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_1_24);
    public static final int fp_cirrus_colorexpand_transp_1_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_1_32);
    public static final int fp_cirrus_colorexpand_transp_1_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_1_8);
    public static final int fp_cirrus_colorexpand_transp_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notdst_16);
    public static final int fp_cirrus_colorexpand_transp_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notdst_24);
    public static final int fp_cirrus_colorexpand_transp_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notdst_32);
    public static final int fp_cirrus_colorexpand_transp_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notdst_8);
    public static final int fp_cirrus_colorexpand_transp_notsrc_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_16);
    public static final int fp_cirrus_colorexpand_transp_notsrc_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_24);
    public static final int fp_cirrus_colorexpand_transp_notsrc_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_32);
    public static final int fp_cirrus_colorexpand_transp_notsrc_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_8);
    public static final int fp_cirrus_colorexpand_transp_notsrc_and_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_and_dst_16);
    public static final int fp_cirrus_colorexpand_transp_notsrc_and_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_and_dst_24);
    public static final int fp_cirrus_colorexpand_transp_notsrc_and_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_and_dst_32);
    public static final int fp_cirrus_colorexpand_transp_notsrc_and_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_and_dst_8);
    public static final int fp_cirrus_colorexpand_transp_notsrc_and_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_and_notdst_16);
    public static final int fp_cirrus_colorexpand_transp_notsrc_and_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_and_notdst_24);
    public static final int fp_cirrus_colorexpand_transp_notsrc_and_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_and_notdst_32);
    public static final int fp_cirrus_colorexpand_transp_notsrc_and_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_and_notdst_8);
    public static final int fp_cirrus_colorexpand_transp_notsrc_or_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_or_dst_16);
    public static final int fp_cirrus_colorexpand_transp_notsrc_or_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_or_dst_24);
    public static final int fp_cirrus_colorexpand_transp_notsrc_or_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_or_dst_32);
    public static final int fp_cirrus_colorexpand_transp_notsrc_or_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_or_dst_8);
    public static final int fp_cirrus_colorexpand_transp_notsrc_or_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_or_notdst_16);
    public static final int fp_cirrus_colorexpand_transp_notsrc_or_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_or_notdst_24);
    public static final int fp_cirrus_colorexpand_transp_notsrc_or_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_or_notdst_32);
    public static final int fp_cirrus_colorexpand_transp_notsrc_or_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_notsrc_or_notdst_8);
    public static final int fp_cirrus_colorexpand_transp_src_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_16);
    public static final int fp_cirrus_colorexpand_transp_src_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_24);
    public static final int fp_cirrus_colorexpand_transp_src_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_32);
    public static final int fp_cirrus_colorexpand_transp_src_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_8);
    public static final int fp_cirrus_colorexpand_transp_src_and_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_and_dst_16);
    public static final int fp_cirrus_colorexpand_transp_src_and_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_and_dst_24);
    public static final int fp_cirrus_colorexpand_transp_src_and_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_and_dst_32);
    public static final int fp_cirrus_colorexpand_transp_src_and_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_and_dst_8);
    public static final int fp_cirrus_colorexpand_transp_src_and_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_and_notdst_16);
    public static final int fp_cirrus_colorexpand_transp_src_and_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_and_notdst_24);
    public static final int fp_cirrus_colorexpand_transp_src_and_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_and_notdst_32);
    public static final int fp_cirrus_colorexpand_transp_src_and_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_and_notdst_8);
    public static final int fp_cirrus_colorexpand_transp_src_notxor_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_notxor_dst_16);
    public static final int fp_cirrus_colorexpand_transp_src_notxor_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_notxor_dst_24);
    public static final int fp_cirrus_colorexpand_transp_src_notxor_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_notxor_dst_32);
    public static final int fp_cirrus_colorexpand_transp_src_notxor_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_notxor_dst_8);
    public static final int fp_cirrus_colorexpand_transp_src_or_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_or_dst_16);
    public static final int fp_cirrus_colorexpand_transp_src_or_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_or_dst_24);
    public static final int fp_cirrus_colorexpand_transp_src_or_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_or_dst_32);
    public static final int fp_cirrus_colorexpand_transp_src_or_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_or_dst_8);
    public static final int fp_cirrus_colorexpand_transp_src_or_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_or_notdst_16);
    public static final int fp_cirrus_colorexpand_transp_src_or_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_or_notdst_24);
    public static final int fp_cirrus_colorexpand_transp_src_or_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_or_notdst_32);
    public static final int fp_cirrus_colorexpand_transp_src_or_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_or_notdst_8);
    public static final int fp_cirrus_colorexpand_transp_src_xor_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_xor_dst_16);
    public static final int fp_cirrus_colorexpand_transp_src_xor_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_xor_dst_24);
    public static final int fp_cirrus_colorexpand_transp_src_xor_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_xor_dst_32);
    public static final int fp_cirrus_colorexpand_transp_src_xor_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_colorexpand_transp_src_xor_dst_8);
    public static final int fp_cirrus_fill_0_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_0_16);
    public static final int fp_cirrus_fill_0_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_0_24);
    public static final int fp_cirrus_fill_0_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_0_32);
    public static final int fp_cirrus_fill_0_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_0_8);
    public static final int fp_cirrus_fill_1_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_1_16);
    public static final int fp_cirrus_fill_1_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_1_24);
    public static final int fp_cirrus_fill_1_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_1_32);
    public static final int fp_cirrus_fill_1_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_1_8);
    public static final int fp_cirrus_fill_notdst_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notdst_16);
    public static final int fp_cirrus_fill_notdst_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notdst_24);
    public static final int fp_cirrus_fill_notdst_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notdst_32);
    public static final int fp_cirrus_fill_notdst_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notdst_8);
    public static final int fp_cirrus_fill_notsrc_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_16);
    public static final int fp_cirrus_fill_notsrc_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_24);
    public static final int fp_cirrus_fill_notsrc_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_32);
    public static final int fp_cirrus_fill_notsrc_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_8);
    public static final int fp_cirrus_fill_notsrc_and_dst_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_and_dst_16);
    public static final int fp_cirrus_fill_notsrc_and_dst_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_and_dst_24);
    public static final int fp_cirrus_fill_notsrc_and_dst_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_and_dst_32);
    public static final int fp_cirrus_fill_notsrc_and_dst_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_and_dst_8);
    public static final int fp_cirrus_fill_notsrc_and_notdst_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_and_notdst_16);
    public static final int fp_cirrus_fill_notsrc_and_notdst_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_and_notdst_24);
    public static final int fp_cirrus_fill_notsrc_and_notdst_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_and_notdst_32);
    public static final int fp_cirrus_fill_notsrc_and_notdst_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_and_notdst_8);
    public static final int fp_cirrus_fill_notsrc_or_dst_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_or_dst_16);
    public static final int fp_cirrus_fill_notsrc_or_dst_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_or_dst_24);
    public static final int fp_cirrus_fill_notsrc_or_dst_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_or_dst_32);
    public static final int fp_cirrus_fill_notsrc_or_dst_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_or_dst_8);
    public static final int fp_cirrus_fill_notsrc_or_notdst_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_or_notdst_16);
    public static final int fp_cirrus_fill_notsrc_or_notdst_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_or_notdst_24);
    public static final int fp_cirrus_fill_notsrc_or_notdst_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_or_notdst_32);
    public static final int fp_cirrus_fill_notsrc_or_notdst_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_notsrc_or_notdst_8);
    public static final int fp_cirrus_fill_src_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_16);
    public static final int fp_cirrus_fill_src_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_24);
    public static final int fp_cirrus_fill_src_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_32);
    public static final int fp_cirrus_fill_src_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_8);
    public static final int fp_cirrus_fill_src_and_dst_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_and_dst_16);
    public static final int fp_cirrus_fill_src_and_dst_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_and_dst_24);
    public static final int fp_cirrus_fill_src_and_dst_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_and_dst_32);
    public static final int fp_cirrus_fill_src_and_dst_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_and_dst_8);
    public static final int fp_cirrus_fill_src_and_notdst_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_and_notdst_16);
    public static final int fp_cirrus_fill_src_and_notdst_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_and_notdst_24);
    public static final int fp_cirrus_fill_src_and_notdst_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_and_notdst_32);
    public static final int fp_cirrus_fill_src_and_notdst_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_and_notdst_8);
    public static final int fp_cirrus_fill_src_notxor_dst_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_notxor_dst_16);
    public static final int fp_cirrus_fill_src_notxor_dst_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_notxor_dst_24);
    public static final int fp_cirrus_fill_src_notxor_dst_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_notxor_dst_32);
    public static final int fp_cirrus_fill_src_notxor_dst_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_notxor_dst_8);
    public static final int fp_cirrus_fill_src_or_dst_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_or_dst_16);
    public static final int fp_cirrus_fill_src_or_dst_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_or_dst_24);
    public static final int fp_cirrus_fill_src_or_dst_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_or_dst_32);
    public static final int fp_cirrus_fill_src_or_dst_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_or_dst_8);
    public static final int fp_cirrus_fill_src_or_notdst_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_or_notdst_16);
    public static final int fp_cirrus_fill_src_or_notdst_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_or_notdst_24);
    public static final int fp_cirrus_fill_src_or_notdst_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_or_notdst_32);
    public static final int fp_cirrus_fill_src_or_notdst_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_or_notdst_8);
    public static final int fp_cirrus_fill_src_xor_dst_16 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_xor_dst_16);
    public static final int fp_cirrus_fill_src_xor_dst_24 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_xor_dst_24);
    public static final int fp_cirrus_fill_src_xor_dst_32 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_xor_dst_32);
    public static final int fp_cirrus_fill_src_xor_dst_8 = fn((Fn.V_IIIII) Cirrus_vga_rop2_h::cirrus_fill_src_xor_dst_8);
    public static final int fp_cirrus_patternfill_0_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_0_16);
    public static final int fp_cirrus_patternfill_0_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_0_24);
    public static final int fp_cirrus_patternfill_0_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_0_32);
    public static final int fp_cirrus_patternfill_0_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_0_8);
    public static final int fp_cirrus_patternfill_1_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_1_16);
    public static final int fp_cirrus_patternfill_1_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_1_24);
    public static final int fp_cirrus_patternfill_1_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_1_32);
    public static final int fp_cirrus_patternfill_1_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_1_8);
    public static final int fp_cirrus_patternfill_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notdst_16);
    public static final int fp_cirrus_patternfill_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notdst_24);
    public static final int fp_cirrus_patternfill_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notdst_32);
    public static final int fp_cirrus_patternfill_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notdst_8);
    public static final int fp_cirrus_patternfill_notsrc_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_16);
    public static final int fp_cirrus_patternfill_notsrc_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_24);
    public static final int fp_cirrus_patternfill_notsrc_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_32);
    public static final int fp_cirrus_patternfill_notsrc_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_8);
    public static final int fp_cirrus_patternfill_notsrc_and_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_and_dst_16);
    public static final int fp_cirrus_patternfill_notsrc_and_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_and_dst_24);
    public static final int fp_cirrus_patternfill_notsrc_and_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_and_dst_32);
    public static final int fp_cirrus_patternfill_notsrc_and_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_and_dst_8);
    public static final int fp_cirrus_patternfill_notsrc_and_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_and_notdst_16);
    public static final int fp_cirrus_patternfill_notsrc_and_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_and_notdst_24);
    public static final int fp_cirrus_patternfill_notsrc_and_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_and_notdst_32);
    public static final int fp_cirrus_patternfill_notsrc_and_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_and_notdst_8);
    public static final int fp_cirrus_patternfill_notsrc_or_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_or_dst_16);
    public static final int fp_cirrus_patternfill_notsrc_or_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_or_dst_24);
    public static final int fp_cirrus_patternfill_notsrc_or_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_or_dst_32);
    public static final int fp_cirrus_patternfill_notsrc_or_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_or_dst_8);
    public static final int fp_cirrus_patternfill_notsrc_or_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_or_notdst_16);
    public static final int fp_cirrus_patternfill_notsrc_or_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_or_notdst_24);
    public static final int fp_cirrus_patternfill_notsrc_or_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_or_notdst_32);
    public static final int fp_cirrus_patternfill_notsrc_or_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_notsrc_or_notdst_8);
    public static final int fp_cirrus_patternfill_src_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_16);
    public static final int fp_cirrus_patternfill_src_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_24);
    public static final int fp_cirrus_patternfill_src_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_32);
    public static final int fp_cirrus_patternfill_src_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_8);
    public static final int fp_cirrus_patternfill_src_and_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_and_dst_16);
    public static final int fp_cirrus_patternfill_src_and_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_and_dst_24);
    public static final int fp_cirrus_patternfill_src_and_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_and_dst_32);
    public static final int fp_cirrus_patternfill_src_and_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_and_dst_8);
    public static final int fp_cirrus_patternfill_src_and_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_and_notdst_16);
    public static final int fp_cirrus_patternfill_src_and_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_and_notdst_24);
    public static final int fp_cirrus_patternfill_src_and_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_and_notdst_32);
    public static final int fp_cirrus_patternfill_src_and_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_and_notdst_8);
    public static final int fp_cirrus_patternfill_src_notxor_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_notxor_dst_16);
    public static final int fp_cirrus_patternfill_src_notxor_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_notxor_dst_24);
    public static final int fp_cirrus_patternfill_src_notxor_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_notxor_dst_32);
    public static final int fp_cirrus_patternfill_src_notxor_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_notxor_dst_8);
    public static final int fp_cirrus_patternfill_src_or_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_or_dst_16);
    public static final int fp_cirrus_patternfill_src_or_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_or_dst_24);
    public static final int fp_cirrus_patternfill_src_or_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_or_dst_32);
    public static final int fp_cirrus_patternfill_src_or_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_or_dst_8);
    public static final int fp_cirrus_patternfill_src_or_notdst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_or_notdst_16);
    public static final int fp_cirrus_patternfill_src_or_notdst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_or_notdst_24);
    public static final int fp_cirrus_patternfill_src_or_notdst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_or_notdst_32);
    public static final int fp_cirrus_patternfill_src_or_notdst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_or_notdst_8);
    public static final int fp_cirrus_patternfill_src_xor_dst_16 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_xor_dst_16);
    public static final int fp_cirrus_patternfill_src_xor_dst_24 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_xor_dst_24);
    public static final int fp_cirrus_patternfill_src_xor_dst_32 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_xor_dst_32);
    public static final int fp_cirrus_patternfill_src_xor_dst_8 = fn((Fn.V_IIIIIII) Cirrus_vga_rop2_h::cirrus_patternfill_src_xor_dst_8);

    public static void cirrus_patternfill_0_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, 0);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_0_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, 0);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_0_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, 0);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_0_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, 0);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_0_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, 0);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, 0);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_0_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, 0);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_0_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, 0);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_0_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, 0);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_0_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, 0);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_0_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, 0);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_0_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, 0);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, 0);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_0_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, 0);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_0_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, 0);
                st8(d + 1, 0);
                st8(d + 2, 0);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_0_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, 0);
                    st8(d + 1, 0);
                    st8(d + 2, 0);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_0_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, 0);
                st8(d + 1, 0);
                st8(d + 2, 0);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_0_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, 0);
                    st8(d + 1, 0);
                    st8(d + 2, 0);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_0_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, 0);
                    st8(d + 1, 0);
                    st8(d + 2, 0);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, 0);
                    st8(d + 1, 0);
                    st8(d + 2, 0);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_0_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, 0);
                st8(d + 1, 0);
                st8(d + 2, 0);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_0_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, 0);
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_0_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, 0);
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_0_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, 0);
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_0_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, 0);
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_0_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, 0);
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, 0);
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_0_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, 0);
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_and_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, col & ldu8(d));
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_and_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, col & ldu8(d));
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_and_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, col & ldu8(d));
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_and_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, col & ldu8(d));
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_and_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & ldu8(d));
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & ldu8(d));
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_and_dst_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, col & ldu8(d));
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_and_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, col & ldu16(d));
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_and_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, col & ldu16(d));
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_and_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, col & ldu16(d));
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_and_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, col & ldu16(d));
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_and_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, col & ldu16(d));
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, col & ldu16(d));
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_and_dst_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, col & ldu16(d));
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_and_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, col & ldu8(d));
                st8(d + 1, col >>> 8 & ldu8(d + 1));
                st8(d + 2, col >>> 16 & ldu8(d + 2));
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_and_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, col & ldu8(d));
                    st8(d + 1, col >>> 8 & ldu8(d + 1));
                    st8(d + 2, col >>> 16 & ldu8(d + 2));
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_and_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, col & ldu8(d));
                st8(d + 1, col >>> 8 & ldu8(d + 1));
                st8(d + 2, col >>> 16 & ldu8(d + 2));
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_and_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, col & ldu8(d));
                    st8(d + 1, col >>> 8 & ldu8(d + 1));
                    st8(d + 2, col >>> 16 & ldu8(d + 2));
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_and_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & ldu8(d));
                    st8(d + 1, col >>> 8 & ldu8(d + 1));
                    st8(d + 2, col >>> 16 & ldu8(d + 2));
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & ldu8(d));
                    st8(d + 1, col >>> 8 & ldu8(d + 1));
                    st8(d + 2, col >>> 16 & ldu8(d + 2));
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_and_dst_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, col & ldu8(d));
                st8(d + 1, col >>> 8 & ldu8(d + 1));
                st8(d + 2, col >>> 16 & ldu8(d + 2));
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_and_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, col & ld32(d));
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_and_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, col & ld32(d));
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_and_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, col & ld32(d));
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_and_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, col & ld32(d));
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_and_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col & ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col & ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_and_dst_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, col & ld32(d));
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_and_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, col & ~ldu8(d) & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_and_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, col & ~ldu8(d) & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_and_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, col & ~ldu8(d) & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_and_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, col & ~ldu8(d) & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_and_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & ~ldu8(d) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & ~ldu8(d) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_and_notdst_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, col & ~ldu8(d) & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_and_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, col & ~ldu16(d) & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_and_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, col & ~ldu16(d) & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_and_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, col & ~ldu16(d) & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_and_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, col & ~ldu16(d) & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_and_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, col & ~ldu16(d) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, col & ~ldu16(d) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_and_notdst_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, col & ~ldu16(d) & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_and_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, col & ~ldu8(d) & 0xff);
                st8(d + 1, col >>> 8 & ~ldu8(d + 1) & 0xff);
                st8(d + 2, col >>> 16 & ~ldu8(d + 2) & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_and_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, col & ~ldu8(d) & 0xff);
                    st8(d + 1, col >>> 8 & ~ldu8(d + 1) & 0xff);
                    st8(d + 2, col >>> 16 & ~ldu8(d + 2) & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_and_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, col & ~ldu8(d) & 0xff);
                st8(d + 1, col >>> 8 & ~ldu8(d + 1) & 0xff);
                st8(d + 2, col >>> 16 & ~ldu8(d + 2) & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_and_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, col & ~ldu8(d) & 0xff);
                    st8(d + 1, col >>> 8 & ~ldu8(d + 1) & 0xff);
                    st8(d + 2, col >>> 16 & ~ldu8(d + 2) & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_and_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & ~ldu8(d) & 0xff);
                    st8(d + 1, col >>> 8 & ~ldu8(d + 1) & 0xff);
                    st8(d + 2, col >>> 16 & ~ldu8(d + 2) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & ~ldu8(d) & 0xff);
                    st8(d + 1, col >>> 8 & ~ldu8(d + 1) & 0xff);
                    st8(d + 2, col >>> 16 & ~ldu8(d + 2) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_and_notdst_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, col & ~ldu8(d) & 0xff);
                st8(d + 1, col >>> 8 & ~ldu8(d + 1) & 0xff);
                st8(d + 2, col >>> 16 & ~ldu8(d + 2) & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_and_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, col & ~ld32(d));
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_and_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, col & ~ld32(d));
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_and_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, col & ~ld32(d));
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_and_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, col & ~ld32(d));
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_and_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col & ~ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col & ~ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_and_notdst_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, col & ~ld32(d));
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, ~ldu8(d) & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~ldu8(d) & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~ldu8(d) & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~ldu8(d) & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~ldu8(d) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~ldu8(d) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notdst_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, ~ldu8(d) & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, ~ldu16(d) & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, ~ldu16(d) & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, ~ldu16(d) & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, ~ldu16(d) & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~ldu16(d) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~ldu16(d) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notdst_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, ~ldu16(d) & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, ~ldu8(d) & 0xff);
                st8(d + 1, ~ldu8(d + 1) & 0xff);
                st8(d + 2, ~ldu8(d + 2) & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~ldu8(d) & 0xff);
                    st8(d + 1, ~ldu8(d + 1) & 0xff);
                    st8(d + 2, ~ldu8(d + 2) & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~ldu8(d) & 0xff);
                st8(d + 1, ~ldu8(d + 1) & 0xff);
                st8(d + 2, ~ldu8(d + 2) & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~ldu8(d) & 0xff);
                    st8(d + 1, ~ldu8(d + 1) & 0xff);
                    st8(d + 2, ~ldu8(d + 2) & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~ldu8(d) & 0xff);
                    st8(d + 1, ~ldu8(d + 1) & 0xff);
                    st8(d + 2, ~ldu8(d + 2) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~ldu8(d) & 0xff);
                    st8(d + 1, ~ldu8(d + 1) & 0xff);
                    st8(d + 2, ~ldu8(d + 2) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notdst_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, ~ldu8(d) & 0xff);
                st8(d + 1, ~ldu8(d + 1) & 0xff);
                st8(d + 2, ~ldu8(d + 2) & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, ~ld32(d));
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, ~ld32(d));
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, ~ld32(d));
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, ~ld32(d));
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notdst_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, ~ld32(d));
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, col & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, col & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, col & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, col & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, col & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, col & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, col & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, col & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, col & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, col & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, col & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, col & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, col & 0xff);
                st8(d + 1, col >>> 8 & 0xff);
                st8(d + 2, col >>> 16 & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, col & 0xff);
                    st8(d + 1, col >>> 8 & 0xff);
                    st8(d + 2, col >>> 16 & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, col & 0xff);
                st8(d + 1, col >>> 8 & 0xff);
                st8(d + 2, col >>> 16 & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, col & 0xff);
                    st8(d + 1, col >>> 8 & 0xff);
                    st8(d + 2, col >>> 16 & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & 0xff);
                    st8(d + 1, col >>> 8 & 0xff);
                    st8(d + 2, col >>> 16 & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, col & 0xff);
                    st8(d + 1, col >>> 8 & 0xff);
                    st8(d + 2, col >>> 16 & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, col & 0xff);
                st8(d + 1, col >>> 8 & 0xff);
                st8(d + 2, col >>> 16 & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, col);
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, col);
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, col);
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, col);
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col);
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col);
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, col);
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_1_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, ~0 & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_1_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~0 & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_1_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~0 & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_1_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~0 & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_1_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~0 & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~0 & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_1_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, ~0 & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_1_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, ~0 & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_1_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, ~0 & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_1_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, ~0 & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_1_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, ~0 & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_1_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~0 & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~0 & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_1_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, ~0 & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_1_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, ~0 & 0xff);
                st8(d + 1, ~0 & 0xff);
                st8(d + 2, ~0 & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_1_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~0 & 0xff);
                    st8(d + 1, ~0 & 0xff);
                    st8(d + 2, ~0 & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_1_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~0 & 0xff);
                st8(d + 1, ~0 & 0xff);
                st8(d + 2, ~0 & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_1_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~0 & 0xff);
                    st8(d + 1, ~0 & 0xff);
                    st8(d + 2, ~0 & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_1_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~0 & 0xff);
                    st8(d + 1, ~0 & 0xff);
                    st8(d + 2, ~0 & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~0 & 0xff);
                    st8(d + 1, ~0 & 0xff);
                    st8(d + 2, ~0 & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_1_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, ~0 & 0xff);
                st8(d + 1, ~0 & 0xff);
                st8(d + 2, ~0 & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_1_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, ~0);
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_1_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, ~0);
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_1_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, ~0);
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_1_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, ~0);
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_1_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~0);
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~0);
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_1_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, ~0);
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_and_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, ~col & ldu8(d));
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_and_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~col & ldu8(d));
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_and_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~col & ldu8(d));
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_and_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~col & ldu8(d));
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_and_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & ldu8(d));
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & ldu8(d));
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_and_dst_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, ~col & ldu8(d));
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_and_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, ~col & ldu16(d));
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_and_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, ~col & ldu16(d));
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_and_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, ~col & ldu16(d));
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_and_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, ~col & ldu16(d));
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_and_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~col & ldu16(d));
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~col & ldu16(d));
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_and_dst_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, ~col & ldu16(d));
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_and_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, ~col & ldu8(d));
                st8(d + 1, ~(col >>> 8) & ldu8(d + 1));
                st8(d + 2, ~(col >>> 16) & ldu8(d + 2));
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_and_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~col & ldu8(d));
                    st8(d + 1, ~(col >>> 8) & ldu8(d + 1));
                    st8(d + 2, ~(col >>> 16) & ldu8(d + 2));
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_and_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~col & ldu8(d));
                st8(d + 1, ~(col >>> 8) & ldu8(d + 1));
                st8(d + 2, ~(col >>> 16) & ldu8(d + 2));
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_and_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~col & ldu8(d));
                    st8(d + 1, ~(col >>> 8) & ldu8(d + 1));
                    st8(d + 2, ~(col >>> 16) & ldu8(d + 2));
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_and_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & ldu8(d));
                    st8(d + 1, ~(col >>> 8) & ldu8(d + 1));
                    st8(d + 2, ~(col >>> 16) & ldu8(d + 2));
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & ldu8(d));
                    st8(d + 1, ~(col >>> 8) & ldu8(d + 1));
                    st8(d + 2, ~(col >>> 16) & ldu8(d + 2));
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_and_dst_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, ~col & ldu8(d));
                st8(d + 1, ~(col >>> 8) & ldu8(d + 1));
                st8(d + 2, ~(col >>> 16) & ldu8(d + 2));
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_and_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, ~col & ld32(d));
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_and_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, ~col & ld32(d));
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_and_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, ~col & ld32(d));
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_and_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, ~col & ld32(d));
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_and_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~col & ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~col & ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_and_dst_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, ~col & ld32(d));
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_xor_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, (col ^ ldu8(d)) & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_xor_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, (col ^ ldu8(d)) & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_xor_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, (col ^ ldu8(d)) & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_xor_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, (col ^ ldu8(d)) & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_xor_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col ^ ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col ^ ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_xor_dst_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, (col ^ ldu8(d)) & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_xor_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, (col ^ ldu16(d)) & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_xor_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, (col ^ ldu16(d)) & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_xor_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, (col ^ ldu16(d)) & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_xor_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, (col ^ ldu16(d)) & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_xor_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, (col ^ ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, (col ^ ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_xor_dst_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, (col ^ ldu16(d)) & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_xor_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, (col ^ ldu8(d)) & 0xff);
                st8(d + 1, (col >>> 8 ^ ldu8(d + 1)) & 0xff);
                st8(d + 2, (col >>> 16 ^ ldu8(d + 2)) & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_xor_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, (col ^ ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 ^ ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 ^ ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_xor_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, (col ^ ldu8(d)) & 0xff);
                st8(d + 1, (col >>> 8 ^ ldu8(d + 1)) & 0xff);
                st8(d + 2, (col >>> 16 ^ ldu8(d + 2)) & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_xor_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, (col ^ ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 ^ ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 ^ ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_xor_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col ^ ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 ^ ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 ^ ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col ^ ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 ^ ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 ^ ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_xor_dst_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, (col ^ ldu8(d)) & 0xff);
                st8(d + 1, (col >>> 8 ^ ldu8(d + 1)) & 0xff);
                st8(d + 2, (col >>> 16 ^ ldu8(d + 2)) & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_xor_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, col ^ ld32(d));
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_xor_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, col ^ ld32(d));
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_xor_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, col ^ ld32(d));
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_xor_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, col ^ ld32(d));
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_xor_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col ^ ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col ^ ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_xor_dst_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, col ^ ld32(d));
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_or_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, (col | ldu8(d)) & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_or_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, (col | ldu8(d)) & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_or_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, (col | ldu8(d)) & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_or_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, (col | ldu8(d)) & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_or_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col | ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col | ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_or_dst_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, (col | ldu8(d)) & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_or_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, (col | ldu16(d)) & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_or_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, (col | ldu16(d)) & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_or_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, (col | ldu16(d)) & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_or_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, (col | ldu16(d)) & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_or_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, (col | ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, (col | ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_or_dst_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, (col | ldu16(d)) & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_or_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, (col | ldu8(d)) & 0xff);
                st8(d + 1, (col >>> 8 | ldu8(d + 1)) & 0xff);
                st8(d + 2, (col >>> 16 | ldu8(d + 2)) & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_or_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, (col | ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 | ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 | ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_or_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, (col | ldu8(d)) & 0xff);
                st8(d + 1, (col >>> 8 | ldu8(d + 1)) & 0xff);
                st8(d + 2, (col >>> 16 | ldu8(d + 2)) & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_or_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, (col | ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 | ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 | ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_or_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col | ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 | ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 | ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col | ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 | ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 | ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_or_dst_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, (col | ldu8(d)) & 0xff);
                st8(d + 1, (col >>> 8 | ldu8(d + 1)) & 0xff);
                st8(d + 2, (col >>> 16 | ldu8(d + 2)) & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_or_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, col | ld32(d));
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_or_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, col | ld32(d));
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_or_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, col | ld32(d));
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_or_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, col | ld32(d));
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_or_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col | ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col | ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_or_dst_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, col | ld32(d));
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_or_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, (~col | ~ldu8(d)) & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_or_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, (~col | ~ldu8(d)) & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_or_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, (~col | ~ldu8(d)) & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_or_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, (~col | ~ldu8(d)) & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_or_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (~col | ~ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (~col | ~ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_or_notdst_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, (~col | ~ldu8(d)) & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_or_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, (~col | ~ldu16(d)) & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_or_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, (~col | ~ldu16(d)) & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_or_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, (~col | ~ldu16(d)) & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_or_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, (~col | ~ldu16(d)) & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_or_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, (~col | ~ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, (~col | ~ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_or_notdst_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, (~col | ~ldu16(d)) & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_or_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, (~col | ~ldu8(d)) & 0xff);
                st8(d + 1, (~(col >>> 8) | ~ldu8(d + 1)) & 0xff);
                st8(d + 2, (~(col >>> 16) | ~ldu8(d + 2)) & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_or_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, (~col | ~ldu8(d)) & 0xff);
                    st8(d + 1, (~(col >>> 8) | ~ldu8(d + 1)) & 0xff);
                    st8(d + 2, (~(col >>> 16) | ~ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_or_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, (~col | ~ldu8(d)) & 0xff);
                st8(d + 1, (~(col >>> 8) | ~ldu8(d + 1)) & 0xff);
                st8(d + 2, (~(col >>> 16) | ~ldu8(d + 2)) & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_or_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, (~col | ~ldu8(d)) & 0xff);
                    st8(d + 1, (~(col >>> 8) | ~ldu8(d + 1)) & 0xff);
                    st8(d + 2, (~(col >>> 16) | ~ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_or_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (~col | ~ldu8(d)) & 0xff);
                    st8(d + 1, (~(col >>> 8) | ~ldu8(d + 1)) & 0xff);
                    st8(d + 2, (~(col >>> 16) | ~ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (~col | ~ldu8(d)) & 0xff);
                    st8(d + 1, (~(col >>> 8) | ~ldu8(d + 1)) & 0xff);
                    st8(d + 2, (~(col >>> 16) | ~ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_or_notdst_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, (~col | ~ldu8(d)) & 0xff);
                st8(d + 1, (~(col >>> 8) | ~ldu8(d + 1)) & 0xff);
                st8(d + 2, (~(col >>> 16) | ~ldu8(d + 2)) & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_or_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, ~col | ~ld32(d));
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_or_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, ~col | ~ld32(d));
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_or_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, ~col | ~ld32(d));
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_or_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, ~col | ~ld32(d));
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_or_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~col | ~ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~col | ~ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_or_notdst_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, ~col | ~ld32(d));
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_notxor_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, ~(col ^ ldu8(d)) & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_notxor_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~(col ^ ldu8(d)) & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_notxor_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~(col ^ ldu8(d)) & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_notxor_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~(col ^ ldu8(d)) & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_notxor_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~(col ^ ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~(col ^ ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_notxor_dst_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, ~(col ^ ldu8(d)) & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_notxor_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, ~(col ^ ldu16(d)) & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_notxor_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, ~(col ^ ldu16(d)) & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_notxor_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, ~(col ^ ldu16(d)) & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_notxor_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, ~(col ^ ldu16(d)) & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_notxor_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~(col ^ ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~(col ^ ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_notxor_dst_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, ~(col ^ ldu16(d)) & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_notxor_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, ~(col ^ ldu8(d)) & 0xff);
                st8(d + 1, ~(col >>> 8 ^ ldu8(d + 1)) & 0xff);
                st8(d + 2, ~(col >>> 16 ^ ldu8(d + 2)) & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_notxor_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~(col ^ ldu8(d)) & 0xff);
                    st8(d + 1, ~(col >>> 8 ^ ldu8(d + 1)) & 0xff);
                    st8(d + 2, ~(col >>> 16 ^ ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_notxor_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~(col ^ ldu8(d)) & 0xff);
                st8(d + 1, ~(col >>> 8 ^ ldu8(d + 1)) & 0xff);
                st8(d + 2, ~(col >>> 16 ^ ldu8(d + 2)) & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_notxor_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~(col ^ ldu8(d)) & 0xff);
                    st8(d + 1, ~(col >>> 8 ^ ldu8(d + 1)) & 0xff);
                    st8(d + 2, ~(col >>> 16 ^ ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_notxor_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~(col ^ ldu8(d)) & 0xff);
                    st8(d + 1, ~(col >>> 8 ^ ldu8(d + 1)) & 0xff);
                    st8(d + 2, ~(col >>> 16 ^ ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~(col ^ ldu8(d)) & 0xff);
                    st8(d + 1, ~(col >>> 8 ^ ldu8(d + 1)) & 0xff);
                    st8(d + 2, ~(col >>> 16 ^ ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_notxor_dst_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, ~(col ^ ldu8(d)) & 0xff);
                st8(d + 1, ~(col >>> 8 ^ ldu8(d + 1)) & 0xff);
                st8(d + 2, ~(col >>> 16 ^ ldu8(d + 2)) & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_notxor_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, ~(col ^ ld32(d)));
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_notxor_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, ~(col ^ ld32(d)));
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_notxor_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, ~(col ^ ld32(d)));
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_notxor_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, ~(col ^ ld32(d)));
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_notxor_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~(col ^ ld32(d)));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~(col ^ ld32(d)));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_notxor_dst_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, ~(col ^ ld32(d)));
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_or_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, (col | ~ldu8(d)) & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_or_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, (col | ~ldu8(d)) & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_or_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, (col | ~ldu8(d)) & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_or_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, (col | ~ldu8(d)) & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_or_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col | ~ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col | ~ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_or_notdst_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, (col | ~ldu8(d)) & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_or_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, (col | ~ldu16(d)) & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_or_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, (col | ~ldu16(d)) & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_or_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, (col | ~ldu16(d)) & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_or_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, (col | ~ldu16(d)) & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_or_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, (col | ~ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, (col | ~ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_or_notdst_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, (col | ~ldu16(d)) & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_or_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, (col | ~ldu8(d)) & 0xff);
                st8(d + 1, (col >>> 8 | ~ldu8(d + 1)) & 0xff);
                st8(d + 2, (col >>> 16 | ~ldu8(d + 2)) & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_or_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, (col | ~ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 | ~ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 | ~ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_or_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, (col | ~ldu8(d)) & 0xff);
                st8(d + 1, (col >>> 8 | ~ldu8(d + 1)) & 0xff);
                st8(d + 2, (col >>> 16 | ~ldu8(d + 2)) & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_or_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, (col | ~ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 | ~ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 | ~ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_or_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col | ~ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 | ~ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 | ~ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (col | ~ldu8(d)) & 0xff);
                    st8(d + 1, (col >>> 8 | ~ldu8(d + 1)) & 0xff);
                    st8(d + 2, (col >>> 16 | ~ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_or_notdst_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, (col | ~ldu8(d)) & 0xff);
                st8(d + 1, (col >>> 8 | ~ldu8(d + 1)) & 0xff);
                st8(d + 2, (col >>> 16 | ~ldu8(d + 2)) & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_src_or_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, col | ~ld32(d));
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_src_or_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, col | ~ld32(d));
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_src_or_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, col | ~ld32(d));
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_src_or_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, col | ~ld32(d));
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_src_or_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col | ~ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, col | ~ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_src_or_notdst_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, col | ~ld32(d));
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, ~col & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~col & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~col & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~col & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, ~col & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, ~col & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, ~col & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, ~col & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, ~col & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~col & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~col & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, ~col & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, ~col & 0xff);
                st8(d + 1, ~(col >>> 8) & 0xff);
                st8(d + 2, ~(col >>> 16) & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~col & 0xff);
                    st8(d + 1, ~(col >>> 8) & 0xff);
                    st8(d + 2, ~(col >>> 16) & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~col & 0xff);
                st8(d + 1, ~(col >>> 8) & 0xff);
                st8(d + 2, ~(col >>> 16) & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~col & 0xff);
                    st8(d + 1, ~(col >>> 8) & 0xff);
                    st8(d + 2, ~(col >>> 16) & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & 0xff);
                    st8(d + 1, ~(col >>> 8) & 0xff);
                    st8(d + 2, ~(col >>> 16) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & 0xff);
                    st8(d + 1, ~(col >>> 8) & 0xff);
                    st8(d + 2, ~(col >>> 16) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, ~col & 0xff);
                st8(d + 1, ~(col >>> 8) & 0xff);
                st8(d + 2, ~(col >>> 16) & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, ~col);
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, ~col);
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, ~col);
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, ~col);
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~col);
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~col);
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, ~col);
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_or_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, (~col | ldu8(d)) & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_or_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, (~col | ldu8(d)) & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_or_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, (~col | ldu8(d)) & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_or_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, (~col | ldu8(d)) & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_or_dst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (~col | ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (~col | ldu8(d)) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_or_dst_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, (~col | ldu8(d)) & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_or_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, (~col | ldu16(d)) & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_or_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, (~col | ldu16(d)) & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_or_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, (~col | ldu16(d)) & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_or_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, (~col | ldu16(d)) & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_or_dst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, (~col | ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, (~col | ldu16(d)) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_or_dst_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, (~col | ldu16(d)) & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_or_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, (~col | ldu8(d)) & 0xff);
                st8(d + 1, (~(col >>> 8) | ldu8(d + 1)) & 0xff);
                st8(d + 2, (~(col >>> 16) | ldu8(d + 2)) & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_or_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, (~col | ldu8(d)) & 0xff);
                    st8(d + 1, (~(col >>> 8) | ldu8(d + 1)) & 0xff);
                    st8(d + 2, (~(col >>> 16) | ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_or_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, (~col | ldu8(d)) & 0xff);
                st8(d + 1, (~(col >>> 8) | ldu8(d + 1)) & 0xff);
                st8(d + 2, (~(col >>> 16) | ldu8(d + 2)) & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_or_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, (~col | ldu8(d)) & 0xff);
                    st8(d + 1, (~(col >>> 8) | ldu8(d + 1)) & 0xff);
                    st8(d + 2, (~(col >>> 16) | ldu8(d + 2)) & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_or_dst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (~col | ldu8(d)) & 0xff);
                    st8(d + 1, (~(col >>> 8) | ldu8(d + 1)) & 0xff);
                    st8(d + 2, (~(col >>> 16) | ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, (~col | ldu8(d)) & 0xff);
                    st8(d + 1, (~(col >>> 8) | ldu8(d + 1)) & 0xff);
                    st8(d + 2, (~(col >>> 16) | ldu8(d + 2)) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_or_dst_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, (~col | ldu8(d)) & 0xff);
                st8(d + 1, (~(col >>> 8) | ldu8(d + 1)) & 0xff);
                st8(d + 2, (~(col >>> 16) | ldu8(d + 2)) & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_or_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, ~col | ld32(d));
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_or_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, ~col | ld32(d));
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_or_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, ~col | ld32(d));
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_or_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, ~col | ld32(d));
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_or_dst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~col | ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~col | ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_or_dst_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, ~col | ld32(d));
                d += 4;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_and_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (8 / 8);
        pattern_pitch = 8;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 8 / 8) {
                col = ldu8(src1 + pattern_x);
                pattern_x = pattern_x + 1 & 7;
                st8(d, ~col & ~ldu8(d) & 0xff);
                d += 1;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_and_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~col & ~ldu8(d) & 0xff);
                }
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_and_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~col & ~ldu8(d) & 0xff);
                d += 1;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_and_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~col & ~ldu8(d) & 0xff);
                }
                d += 1;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_and_notdst_8(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (8 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & ~ldu8(d) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 8 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & ~ldu8(d) & 0xff);
                    d += 1;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_and_notdst_8(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 8 / 8) {
                st8(d, ~col & ~ldu8(d) & 0xff);
                d += 1;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_and_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (16 / 8);
        pattern_pitch = 16;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 16 / 8) {
                col = ldu16(src1 + pattern_x);
                pattern_x = pattern_x + 2 & 15;
                st16(d, ~col & ~ldu16(d) & 0xffff);
                d += 2;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_and_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st16(d, ~col & ~ldu16(d) & 0xffff);
                }
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_and_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st16(d, ~col & ~ldu16(d) & 0xffff);
                d += 2;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_and_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st16(d, ~col & ~ldu16(d) & 0xffff);
                }
                d += 2;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_and_notdst_16(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (16 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~col & ~ldu16(d) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 16 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st16(d, ~col & ~ldu16(d) & 0xffff);
                    d += 2;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_and_notdst_16(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 16 / 8) {
                st16(d, ~col & ~ldu16(d) & 0xffff);
                d += 2;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_and_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 24 / 8) {
                {
                    int src2 = src1 + pattern_x * 3;
                    col = ldu8(src2) | ldu8(src2 + 1) << 8 | ldu8(src2 + 2) << 16;
                    pattern_x = pattern_x + 1 & 7;
                }
                st8(d, ~col & ~ldu8(d) & 0xff);
                st8(d + 1, ~(col >>> 8) & ~ldu8(d + 1) & 0xff);
                st8(d + 2, ~(col >>> 16) & ~ldu8(d + 2) & 0xff);
                d += 3;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_and_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st8(d, ~col & ~ldu8(d) & 0xff);
                    st8(d + 1, ~(col >>> 8) & ~ldu8(d + 1) & 0xff);
                    st8(d + 2, ~(col >>> 16) & ~ldu8(d + 2) & 0xff);
                }
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_and_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st8(d, ~col & ~ldu8(d) & 0xff);
                st8(d + 1, ~(col >>> 8) & ~ldu8(d + 1) & 0xff);
                st8(d + 2, ~(col >>> 16) & ~ldu8(d + 2) & 0xff);
                d += 3;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_and_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int dstskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x1f;
        int srcskipleft = dstskipleft / 3;
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st8(d, ~col & ~ldu8(d) & 0xff);
                    st8(d + 1, ~(col >>> 8) & ~ldu8(d + 1) & 0xff);
                    st8(d + 2, ~(col >>> 16) & ~ldu8(d + 2) & 0xff);
                }
                d += 3;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_and_notdst_24(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (24 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & ~ldu8(d) & 0xff);
                    st8(d + 1, ~(col >>> 8) & ~ldu8(d + 1) & 0xff);
                    st8(d + 2, ~(col >>> 16) & ~ldu8(d + 2) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 24 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st8(d, ~col & ~ldu8(d) & 0xff);
                    st8(d + 1, ~(col >>> 8) & ~ldu8(d + 1) & 0xff);
                    st8(d + 2, ~(col >>> 16) & ~ldu8(d + 2) & 0xff);
                    d += 3;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_and_notdst_24(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 24 / 8) {
                st8(d, ~col & ~ldu8(d) & 0xff);
                st8(d + 1, ~(col >>> 8) & ~ldu8(d + 1) & 0xff);
                st8(d + 2, ~(col >>> 16) & ~ldu8(d + 2) & 0xff);
                d += 3;
            }
            d1 += dst_pitch;
        }
    }

    public static void cirrus_patternfill_notsrc_and_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int pattern_y = 0;
        int pattern_pitch = 0;
        int pattern_x = 0;
        int col = 0;
        int src1 = 0;
        int skipleft = (ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07) * (32 / 8);
        pattern_pitch = 32;
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            pattern_x = skipleft;
            d = dst + skipleft;
            src1 = src + pattern_y * pattern_pitch;
            for (x = skipleft; x < bltwidth; x += 32 / 8) {
                col = ld32(src1 + pattern_x);
                pattern_x = pattern_x + 4 & 31;
                st32(d, ~col & ~ld32(d));
                d += 4;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    /**
     * NOTE: srcpitch is ignored
     */
    public static void cirrus_colorexpand_transp_notsrc_and_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int bitmask = 0;
        int index = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++) ^ bits_xor;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++) ^ bits_xor;
                }
                index = bits & bitmask;
                if (index != 0) {
                    st32(d, ~col & ~ld32(d));
                }
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_notsrc_and_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bits = 0;
        int col = 0;
        int bitmask = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        for (y = 0; y < bltheight; y++) {
            bitmask = 0x80 >> srcskipleft;
            bits = ldu8(src++);
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bitmask & 0xff) == 0) {
                    bitmask = 0x80;
                    bits = ldu8(src++);
                }
                col = ld32(colors + ((bits & bitmask) != 0 ? 1 : 0) * 4);
                st32(d, ~col & ~ld32(d));
                d += 4;
                bitmask >>>= 1;
            }
            dst += dstpitch;
        }
        leave(fp + 16);
    }

    public static void cirrus_colorexpand_pattern_transp_notsrc_and_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        // unused
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int bits_xor = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        if ((ldu8(s + CirrusVGAState.cirrus_blt_modeext) & 0x02) != 0) {
            bits_xor = 0xff;
            col = ld32(s + CirrusVGAState.cirrus_blt_bgcol);
        } else {
            bits_xor = 0x00;
            col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        }
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        for (y = 0; y < bltheight; y++) {
            bits = ldu8(src + pattern_y) ^ bits_xor;
            bitpos = 7 - srcskipleft;
            d = dst + dstskipleft;
            for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                if ((bits >>> bitpos & 1) != 0) {
                    st32(d, ~col & ~ld32(d));
                }
                d += 4;
                bitpos = bitpos - 1 & 7;
            }
            pattern_y = pattern_y + 1 & 7;
            dst += dstpitch;
        }
    }

    public static void cirrus_colorexpand_pattern_notsrc_and_notdst_32(int s, int dst, int src, int dstpitch, int srcpitch, int bltwidth, int bltheight) {
        final int fp = enter(16);
        // unused
        final int colors = fp + 0;
        int d = 0;
        int x = 0;
        int y = 0;
        int bitpos = 0;
        int pattern_y = 0;
        int bits = 0;
        int col = 0;
        int srcskipleft = ldu8(s + CirrusVGAState.gr + 0x2f) & 0x07;
        int dstskipleft = srcskipleft * (32 / 8);
        st32(colors, ld32(s + CirrusVGAState.cirrus_blt_bgcol));
        st32(colors + 4, ld32(s + CirrusVGAState.cirrus_blt_fgcol));
        pattern_y = ld32(s + CirrusVGAState.cirrus_blt_srcaddr) & 7;
        if (ld32(Cirrus_vga.np2clvga + NP2CLVGA.gd54xxtype) == 0x102) {
            // XXX: WSN/WABだとビットパターンがおかしい･･･？（暫定対症療法）
            bits = 0xff;
            for (y = 0; y < bltheight; y++) {
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~col & ~ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        } else {
            for (y = 0; y < bltheight; y++) {
                bits = ldu8(src + pattern_y);
                bitpos = 7 - srcskipleft;
                d = dst + dstskipleft;
                for (x = dstskipleft; x < bltwidth; x += 32 / 8) {
                    col = ld32(colors + (bits >>> bitpos & 1) * 4);
                    st32(d, ~col & ~ld32(d));
                    d += 4;
                    bitpos = bitpos - 1 & 7;
                }
                pattern_y = pattern_y + 1 & 7;
                dst += dstpitch;
            }
        }
        leave(fp + 16);
    }

    public static void cirrus_fill_notsrc_and_notdst_32(int s, int dst, int dst_pitch, int width, int height) {
        int d = 0;
        int d1 = 0;
        int col = 0;
        int x = 0;
        int y = 0;
        col = ld32(s + CirrusVGAState.cirrus_blt_fgcol);
        d1 = dst;
        for (y = 0; y < height; y++) {
            d = d1;
            for (x = 0; x < width; x += 32 / 8) {
                st32(d, ~col & ~ld32(d));
                d += 4;
            }
            d1 += dst_pitch;
        }
    }
}

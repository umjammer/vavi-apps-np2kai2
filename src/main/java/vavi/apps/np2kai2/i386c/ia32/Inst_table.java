// ported from np2kai: i386c/ia32/inst_table.c

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.i386c.ia32.instructions.Bin_arith;
import vavi.apps.np2kai2.i386c.ia32.instructions.Bit_byte;
import vavi.apps.np2kai2.i386c.ia32.instructions.Ctrl_trans;
import vavi.apps.np2kai2.i386c.ia32.instructions.Data_trans;
import vavi.apps.np2kai2.i386c.ia32.instructions.Dec_arith;
import vavi.apps.np2kai2.i386c.ia32.instructions.Flag_ctrl;
import vavi.apps.np2kai2.i386c.ia32.instructions.Fpu;
import vavi.apps.np2kai2.i386c.ia32.instructions.Logic_arith;
import vavi.apps.np2kai2.i386c.ia32.instructions.Misc_inst;
import vavi.apps.np2kai2.i386c.ia32.instructions.Seg_reg;
import vavi.apps.np2kai2.i386c.ia32.instructions.Shift_rotate;
import vavi.apps.np2kai2.i386c.ia32.instructions.String_inst;
import vavi.apps.np2kai2.i386c.ia32.instructions.System_inst;
import vavi.apps.np2kai2.i386c.ia32.instructions.fpu.Fpdummy;
import vavi.apps.np2kai2.i386c.ia32.instructions.mmx.C3dnow;
import vavi.apps.np2kai2.i386c.ia32.instructions.mmx.Mmx;
import vavi.apps.np2kai2.i386c.ia32.instructions.sse.Sse;
import vavi.apps.np2kai2.i386c.ia32.instructions.sse2.Sse2;
import vavi.apps.np2kai2.i386c.ia32.instructions.sse3.Sse3;
import vavi.apps.np2kai2.i386c.ia32.instructions.sse4.Sse4_1;
import vavi.apps.np2kai2.i386c.ia32.instructions.sse4.Sse4_2;
import vavi.apps.np2kai2.i386c.ia32.instructions.sse4a.Sse4a;
import vavi.apps.np2kai2.i386c.ia32.instructions.ssse3.Ssse3;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * inst_table.c
 */
@SuppressWarnings("unused")
public final class Inst_table {

    private Inst_table() {}

    public static final int insttable_info = alloc(256, 4);
    public static final int insttable_1byte = alloc(2048, 4);
    public static final int insttable_1byte_repfunc = alloc(2048, 4);
    public static final int insttable_2byte = alloc(2048, 4);
    public static final int insttable_2byte660F_32 = alloc(1024, 4);
    public static final int insttable_2byteF20F_32 = alloc(1024, 4);
    public static final int insttable_2byteF30F_32 = alloc(1024, 4);
    public static final int insttable_2byte0F38_32 = alloc(1024, 4);
    public static final int insttable_3byte660F38_32 = alloc(1024, 4);
    public static final int insttable_2byte0F3A_32 = alloc(1024, 4);
    public static final int insttable_3byte660F3A_32 = alloc(1024, 4);
    public static final int insttable_3byteF20F38_32 = alloc(1024, 4);
    public static final int insttable_3byteF20F38_16 = alloc(1024, 4);
    /**
     * for group
     * group 1
     */
    public static final int insttable_G1EbIb = alloc(32, 4);
    public static final int insttable_G1EbIb_ext = alloc(32, 4);
    public static final int insttable_G1EwIx = alloc(32, 4);
    public static final int insttable_G1EwIx_ext = alloc(32, 4);
    public static final int insttable_G1EdIx = alloc(32, 4);
    public static final int insttable_G1EdIx_ext = alloc(32, 4);
    /**
     * group 2
     */
    public static final int insttable_G2Eb = alloc(32, 4);
    public static final int insttable_G2Eb_ext = alloc(32, 4);
    public static final int insttable_G2Ew = alloc(32, 4);
    public static final int insttable_G2Ew_ext = alloc(32, 4);
    public static final int insttable_G2Ed = alloc(32, 4);
    public static final int insttable_G2Ed_ext = alloc(32, 4);
    public static final int insttable_G2EbCL = alloc(32, 4);
    public static final int insttable_G2EbCL_ext = alloc(32, 4);
    public static final int insttable_G2EwCL = alloc(32, 4);
    public static final int insttable_G2EwCL_ext = alloc(32, 4);
    public static final int insttable_G2EdCL = alloc(32, 4);
    public static final int insttable_G2EdCL_ext = alloc(32, 4);
    /**
     * group 3
     */
    public static final int insttable_G3Eb = alloc(32, 4);
    public static final int insttable_G3Ew = alloc(32, 4);
    public static final int insttable_G3Ed = alloc(32, 4);
    /**
     * group 4
     */
    public static final int insttable_G4 = alloc(32, 4);
    /**
     * group 5
     */
    public static final int insttable_G5Ew = alloc(32, 4);
    public static final int insttable_G5Ed = alloc(32, 4);
    /**
     * group 6
     */
    public static final int insttable_G6 = alloc(32, 4);
    /**
     * group 7
     */
    public static final int insttable_G7 = alloc(32, 4);
    /**
     * group 8
     */
    public static final int insttable_G8EwIb = alloc(32, 4);
    public static final int insttable_G8EdIb = alloc(32, 4);
    /**
     * group 9
     */
    public static final int insttable_G9 = alloc(32, 4);

    public static final int fp_undef_op = fn((Fn.V_) Inst_table::undef_op);
    public static final int fp_undef_op2 = fn((Fn.V_I) Inst_table::undef_op2);

    /** initial values of the static data */
    public static void init_() {
        init8(insttable_info,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 1 << 0, 0, 0, 0, 0, 0, 0, 0, 1 << 0, 0,
                0, 0, 0, 0, 0, 0, 1 << 0, 0, 0, 0, 0, 0, 0, 0, 1 << 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 1 << 0, 1 << 0, 1 << 0, 1 << 0, 0, 0, 0, 0, 1 << 1, 1 << 1, 1 << 1, 1 << 1,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1 << 0, 0, 0, 0, 0,
                0, 0, 0, 0, 1 << 1, 1 << 1, 1 << 1 | 1 << 7, 1 << 1 | 1 << 7, 0, 0, 1 << 1, 1 << 1, 1 << 1, 1 << 1, 1 << 1 | 1 << 7, 1 << 1 | 1 << 7,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                1 << 0, 0, 1 << 0, 1 << 0);
        init32(insttable_1byte,
                Bin_arith.fp_ADD_EbGb, Bin_arith.fp_ADD_EwGw, Bin_arith.fp_ADD_GbEb, Bin_arith.fp_ADD_GwEw, Bin_arith.fp_ADD_ALIb, Bin_arith.fp_ADD_AXIw, Data_trans.fp_PUSH16_ES, Data_trans.fp_POP16_ES, Logic_arith.fp_OR_EbGb, Logic_arith.fp_OR_EwGw, Logic_arith.fp_OR_GbEb, Logic_arith.fp_OR_GwEw, Logic_arith.fp_OR_ALIb, Logic_arith.fp_OR_AXIw, Data_trans.fp_PUSH16_CS, Misc_inst.fp__2byte_ESC16,
                Bin_arith.fp_ADC_EbGb, Bin_arith.fp_ADC_EwGw, Bin_arith.fp_ADC_GbEb, Bin_arith.fp_ADC_GwEw, Bin_arith.fp_ADC_ALIb, Bin_arith.fp_ADC_AXIw, Data_trans.fp_PUSH16_SS, Data_trans.fp_POP16_SS, Bin_arith.fp_SBB_EbGb, Bin_arith.fp_SBB_EwGw, Bin_arith.fp_SBB_GbEb, Bin_arith.fp_SBB_GwEw, Bin_arith.fp_SBB_ALIb, Bin_arith.fp_SBB_AXIw, Data_trans.fp_PUSH16_DS, Data_trans.fp_POP16_DS,
                Logic_arith.fp_AND_EbGb, Logic_arith.fp_AND_EwGw, Logic_arith.fp_AND_GbEb, Logic_arith.fp_AND_GwEw, Logic_arith.fp_AND_ALIb, Logic_arith.fp_AND_AXIw, Misc_inst.fp_Prefix_ES, Dec_arith.fp_DAA, Bin_arith.fp_SUB_EbGb, Bin_arith.fp_SUB_EwGw, Bin_arith.fp_SUB_GbEb, Bin_arith.fp_SUB_GwEw, Bin_arith.fp_SUB_ALIb, Bin_arith.fp_SUB_AXIw, Misc_inst.fp_Prefix_CS, Dec_arith.fp_DAS,
                Logic_arith.fp_XOR_EbGb, Logic_arith.fp_XOR_EwGw, Logic_arith.fp_XOR_GbEb, Logic_arith.fp_XOR_GwEw, Logic_arith.fp_XOR_ALIb, Logic_arith.fp_XOR_AXIw, Misc_inst.fp_Prefix_SS, Dec_arith.fp_AAA, Bin_arith.fp_CMP_EbGb, Bin_arith.fp_CMP_EwGw, Bin_arith.fp_CMP_GbEb, Bin_arith.fp_CMP_GwEw, Bin_arith.fp_CMP_ALIb, Bin_arith.fp_CMP_AXIw, Misc_inst.fp_Prefix_DS, Dec_arith.fp_AAS,
                Bin_arith.fp_INC_AX, Bin_arith.fp_INC_CX, Bin_arith.fp_INC_DX, Bin_arith.fp_INC_BX, Bin_arith.fp_INC_SP, Bin_arith.fp_INC_BP, Bin_arith.fp_INC_SI, Bin_arith.fp_INC_DI, Bin_arith.fp_DEC_AX, Bin_arith.fp_DEC_CX, Bin_arith.fp_DEC_DX, Bin_arith.fp_DEC_BX, Bin_arith.fp_DEC_SP, Bin_arith.fp_DEC_BP, Bin_arith.fp_DEC_SI, Bin_arith.fp_DEC_DI,
                Data_trans.fp_PUSH_AX, Data_trans.fp_PUSH_CX, Data_trans.fp_PUSH_DX, Data_trans.fp_PUSH_BX, Data_trans.fp_PUSH_SP, Data_trans.fp_PUSH_BP, Data_trans.fp_PUSH_SI, Data_trans.fp_PUSH_DI, Data_trans.fp_POP_AX, Data_trans.fp_POP_CX, Data_trans.fp_POP_DX, Data_trans.fp_POP_BX, Data_trans.fp_POP_SP, Data_trans.fp_POP_BP, Data_trans.fp_POP_SI, Data_trans.fp_POP_DI,
                Data_trans.fp_PUSHA, Data_trans.fp_POPA, Ctrl_trans.fp_BOUND_GwMa, System_inst.fp_ARPL_EwGw, Misc_inst.fp_Prefix_FS, Misc_inst.fp_Prefix_GS, Misc_inst.fp_OpSize, Misc_inst.fp_AddrSize, Data_trans.fp_PUSH_Iw, Bin_arith.fp_IMUL_GwEwIw, Data_trans.fp_PUSH_Ib, Bin_arith.fp_IMUL_GwEwIb, String_inst.fp_INSB_YbDX, String_inst.fp_INSW_YwDX, String_inst.fp_OUTSB_DXXb, String_inst.fp_OUTSW_DXXw,
                Ctrl_trans.fp_JO_Jb, Ctrl_trans.fp_JNO_Jb, Ctrl_trans.fp_JC_Jb, Ctrl_trans.fp_JNC_Jb, Ctrl_trans.fp_JZ_Jb, Ctrl_trans.fp_JNZ_Jb, Ctrl_trans.fp_JNA_Jb, Ctrl_trans.fp_JA_Jb, Ctrl_trans.fp_JS_Jb, Ctrl_trans.fp_JNS_Jb, Ctrl_trans.fp_JP_Jb, Ctrl_trans.fp_JNP_Jb, Ctrl_trans.fp_JL_Jb, Ctrl_trans.fp_JNL_Jb, Ctrl_trans.fp_JLE_Jb, Ctrl_trans.fp_JNLE_Jb,
                Groups.fp_Grp1_EbIb, Groups.fp_Grp1_EwIw, Groups.fp_Grp1_EbIb, Groups.fp_Grp1_EwIb, Bit_byte.fp_TEST_EbGb, Bit_byte.fp_TEST_EwGw, Data_trans.fp_XCHG_EbGb, Data_trans.fp_XCHG_EwGw, Data_trans.fp_MOV_EbGb, Data_trans.fp_MOV_EwGw, Data_trans.fp_MOV_GbEb, Data_trans.fp_MOV_GwEw, Data_trans.fp_MOV_EwSw, Misc_inst.fp_LEA_GwM, Data_trans.fp_MOV_SwEw, Data_trans.fp_POP_Ew,
                Misc_inst.fp__NOP, Data_trans.fp_XCHG_CXAX, Data_trans.fp_XCHG_DXAX, Data_trans.fp_XCHG_BXAX, Data_trans.fp_XCHG_SPAX, Data_trans.fp_XCHG_BPAX, Data_trans.fp_XCHG_SIAX, Data_trans.fp_XCHG_DIAX, Data_trans.fp_CBW, Data_trans.fp_CWD, Ctrl_trans.fp_CALL16_Ap, Fpu.fp_FPU_FWAIT, Flag_ctrl.fp_PUSHF_Fw, Flag_ctrl.fp_POPF_Fw, Flag_ctrl.fp_SAHF, Flag_ctrl.fp_LAHF,
                Data_trans.fp_MOV_ALOb, Data_trans.fp_MOV_AXOw, Data_trans.fp_MOV_ObAL, Data_trans.fp_MOV_OwAX, String_inst.fp_MOVSB_XbYb, String_inst.fp_MOVSW_XwYw, String_inst.fp_CMPSB_XbYb, String_inst.fp_CMPSW_XwYw, Bit_byte.fp_TEST_ALIb, Bit_byte.fp_TEST_AXIw, String_inst.fp_STOSB_YbAL, String_inst.fp_STOSW_YwAX, String_inst.fp_LODSB_ALXb, String_inst.fp_LODSW_AXXw, String_inst.fp_SCASB_ALXb, String_inst.fp_SCASW_AXXw,
                Data_trans.fp_MOV_ALIb, Data_trans.fp_MOV_CLIb, Data_trans.fp_MOV_DLIb, Data_trans.fp_MOV_BLIb, Data_trans.fp_MOV_AHIb, Data_trans.fp_MOV_CHIb, Data_trans.fp_MOV_DHIb, Data_trans.fp_MOV_BHIb, Data_trans.fp_MOV_AXIw, Data_trans.fp_MOV_CXIw, Data_trans.fp_MOV_DXIw, Data_trans.fp_MOV_BXIw, Data_trans.fp_MOV_SPIw, Data_trans.fp_MOV_BPIw, Data_trans.fp_MOV_SIIw, Data_trans.fp_MOV_DIIw,
                Groups.fp_Grp2_EbIb, Groups.fp_Grp2_EwIb, Ctrl_trans.fp_RETnear16_Iw, Ctrl_trans.fp_RETnear16, Seg_reg.fp_LES_GwMp, Seg_reg.fp_LDS_GwMp, Data_trans.fp_MOV_EbIb, Data_trans.fp_MOV_EwIw, Ctrl_trans.fp_ENTER16_IwIb, Ctrl_trans.fp_LEAVE, Ctrl_trans.fp_RETfar16_Iw, Ctrl_trans.fp_RETfar16, Ctrl_trans.fp_INT3, Ctrl_trans.fp_INT_Ib, Ctrl_trans.fp_INTO, Ctrl_trans.fp_IRET,
                Groups.fp_Grp2_Eb, Groups.fp_Grp2_Ew, Groups.fp_Grp2_EbCL, Groups.fp_Grp2_EwCL, Dec_arith.fp_AAM, Dec_arith.fp_AAD, Misc_inst.fp_SALC, Misc_inst.fp_XLAT, Fpdummy.fp_NOFPU_ESC0, Fpdummy.fp_NOFPU_ESC1, Fpdummy.fp_NOFPU_ESC2, Fpdummy.fp_NOFPU_ESC3, Fpdummy.fp_NOFPU_ESC4, Fpdummy.fp_NOFPU_ESC5, Fpdummy.fp_NOFPU_ESC6, Fpdummy.fp_NOFPU_ESC7,
                Ctrl_trans.fp_LOOPNE_Jb, Ctrl_trans.fp_LOOPE_Jb, Ctrl_trans.fp_LOOP_Jb, Ctrl_trans.fp_JeCXZ_Jb, Data_trans.fp_IN_ALIb, Data_trans.fp_IN_AXIb, Data_trans.fp_OUT_IbAL, Data_trans.fp_OUT_IbAX, Ctrl_trans.fp_CALL_Aw, Ctrl_trans.fp_JMP_Jw, Ctrl_trans.fp_JMP16_Ap, Ctrl_trans.fp_JMP_Jb, Data_trans.fp_IN_ALDX, Data_trans.fp_IN_AXDX, Data_trans.fp_OUT_DXAL, Data_trans.fp_OUT_DXAX,
                System_inst.fp__LOCK, Ctrl_trans.fp_INT1, String_inst.fp__REPNE, String_inst.fp__REPE, System_inst.fp_HLT, Flag_ctrl.fp_CMC, Groups.fp_Grp3_Eb, Groups.fp_Grp3_Ew, Flag_ctrl.fp_CLC, Flag_ctrl.fp_STC, Flag_ctrl.fp_CLI, Flag_ctrl.fp_STI, Flag_ctrl.fp_CLD, Flag_ctrl.fp_STD, Groups.fp_Grp4, Groups.fp_Grp5_Ew);
        init32(insttable_1byte + 1024,
                Bin_arith.fp_ADD_EbGb, Bin_arith.fp_ADD_EdGd, Bin_arith.fp_ADD_GbEb, Bin_arith.fp_ADD_GdEd, Bin_arith.fp_ADD_ALIb, Bin_arith.fp_ADD_EAXId, Data_trans.fp_PUSH32_ES, Data_trans.fp_POP32_ES, Logic_arith.fp_OR_EbGb, Logic_arith.fp_OR_EdGd, Logic_arith.fp_OR_GbEb, Logic_arith.fp_OR_GdEd, Logic_arith.fp_OR_ALIb, Logic_arith.fp_OR_EAXId, Data_trans.fp_PUSH32_CS, Misc_inst.fp__2byte_ESC32,
                Bin_arith.fp_ADC_EbGb, Bin_arith.fp_ADC_EdGd, Bin_arith.fp_ADC_GbEb, Bin_arith.fp_ADC_GdEd, Bin_arith.fp_ADC_ALIb, Bin_arith.fp_ADC_EAXId, Data_trans.fp_PUSH32_SS, Data_trans.fp_POP32_SS, Bin_arith.fp_SBB_EbGb, Bin_arith.fp_SBB_EdGd, Bin_arith.fp_SBB_GbEb, Bin_arith.fp_SBB_GdEd, Bin_arith.fp_SBB_ALIb, Bin_arith.fp_SBB_EAXId, Data_trans.fp_PUSH32_DS, Data_trans.fp_POP32_DS,
                Logic_arith.fp_AND_EbGb, Logic_arith.fp_AND_EdGd, Logic_arith.fp_AND_GbEb, Logic_arith.fp_AND_GdEd, Logic_arith.fp_AND_ALIb, Logic_arith.fp_AND_EAXId, fp_undef_op, Dec_arith.fp_DAA, Bin_arith.fp_SUB_EbGb, Bin_arith.fp_SUB_EdGd, Bin_arith.fp_SUB_GbEb, Bin_arith.fp_SUB_GdEd, Bin_arith.fp_SUB_ALIb, Bin_arith.fp_SUB_EAXId, fp_undef_op, Dec_arith.fp_DAS,
                Logic_arith.fp_XOR_EbGb, Logic_arith.fp_XOR_EdGd, Logic_arith.fp_XOR_GbEb, Logic_arith.fp_XOR_GdEd, Logic_arith.fp_XOR_ALIb, Logic_arith.fp_XOR_EAXId, fp_undef_op, Dec_arith.fp_AAA, Bin_arith.fp_CMP_EbGb, Bin_arith.fp_CMP_EdGd, Bin_arith.fp_CMP_GbEb, Bin_arith.fp_CMP_GdEd, Bin_arith.fp_CMP_ALIb, Bin_arith.fp_CMP_EAXId, fp_undef_op, Dec_arith.fp_AAS,
                Bin_arith.fp_INC_EAX, Bin_arith.fp_INC_ECX, Bin_arith.fp_INC_EDX, Bin_arith.fp_INC_EBX, Bin_arith.fp_INC_ESP, Bin_arith.fp_INC_EBP, Bin_arith.fp_INC_ESI, Bin_arith.fp_INC_EDI, Bin_arith.fp_DEC_EAX, Bin_arith.fp_DEC_ECX, Bin_arith.fp_DEC_EDX, Bin_arith.fp_DEC_EBX, Bin_arith.fp_DEC_ESP, Bin_arith.fp_DEC_EBP, Bin_arith.fp_DEC_ESI, Bin_arith.fp_DEC_EDI,
                Data_trans.fp_PUSH_EAX, Data_trans.fp_PUSH_ECX, Data_trans.fp_PUSH_EDX, Data_trans.fp_PUSH_EBX, Data_trans.fp_PUSH_ESP, Data_trans.fp_PUSH_EBP, Data_trans.fp_PUSH_ESI, Data_trans.fp_PUSH_EDI, Data_trans.fp_POP_EAX, Data_trans.fp_POP_ECX, Data_trans.fp_POP_EDX, Data_trans.fp_POP_EBX, Data_trans.fp_POP_ESP, Data_trans.fp_POP_EBP, Data_trans.fp_POP_ESI, Data_trans.fp_POP_EDI,
                Data_trans.fp_PUSHAD, Data_trans.fp_POPAD, Ctrl_trans.fp_BOUND_GdMa, System_inst.fp_ARPL_EwGw, fp_undef_op, fp_undef_op, fp_undef_op, fp_undef_op, Data_trans.fp_PUSH_Id, Bin_arith.fp_IMUL_GdEdId, Data_trans.fp_PUSH_Ib, Bin_arith.fp_IMUL_GdEdIb, String_inst.fp_INSB_YbDX, String_inst.fp_INSD_YdDX, String_inst.fp_OUTSB_DXXb, String_inst.fp_OUTSD_DXXd,
                Ctrl_trans.fp_JO_Jb, Ctrl_trans.fp_JNO_Jb, Ctrl_trans.fp_JC_Jb, Ctrl_trans.fp_JNC_Jb, Ctrl_trans.fp_JZ_Jb, Ctrl_trans.fp_JNZ_Jb, Ctrl_trans.fp_JNA_Jb, Ctrl_trans.fp_JA_Jb, Ctrl_trans.fp_JS_Jb, Ctrl_trans.fp_JNS_Jb, Ctrl_trans.fp_JP_Jb, Ctrl_trans.fp_JNP_Jb, Ctrl_trans.fp_JL_Jb, Ctrl_trans.fp_JNL_Jb, Ctrl_trans.fp_JLE_Jb, Ctrl_trans.fp_JNLE_Jb,
                Groups.fp_Grp1_EbIb, Groups.fp_Grp1_EdId, Groups.fp_Grp1_EbIb, Groups.fp_Grp1_EdIb, Bit_byte.fp_TEST_EbGb, Bit_byte.fp_TEST_EdGd, Data_trans.fp_XCHG_EbGb, Data_trans.fp_XCHG_EdGd, Data_trans.fp_MOV_EbGb, Data_trans.fp_MOV_EdGd, Data_trans.fp_MOV_GbEb, Data_trans.fp_MOV_GdEd, Data_trans.fp_MOV_EdSw, Misc_inst.fp_LEA_GdM, Data_trans.fp_MOV_SwEw, Data_trans.fp_POP_Ed,
                Misc_inst.fp__NOP, Data_trans.fp_XCHG_ECXEAX, Data_trans.fp_XCHG_EDXEAX, Data_trans.fp_XCHG_EBXEAX, Data_trans.fp_XCHG_ESPEAX, Data_trans.fp_XCHG_EBPEAX, Data_trans.fp_XCHG_ESIEAX, Data_trans.fp_XCHG_EDIEAX, Data_trans.fp_CWDE, Data_trans.fp_CDQ, Ctrl_trans.fp_CALL32_Ap, fp_undef_op, Flag_ctrl.fp_PUSHFD_Fd, Flag_ctrl.fp_POPFD_Fd, Flag_ctrl.fp_SAHF, Flag_ctrl.fp_LAHF,
                Data_trans.fp_MOV_ALOb, Data_trans.fp_MOV_EAXOd, Data_trans.fp_MOV_ObAL, Data_trans.fp_MOV_OdEAX, String_inst.fp_MOVSB_XbYb, String_inst.fp_MOVSD_XdYd, String_inst.fp_CMPSB_XbYb, String_inst.fp_CMPSD_XdYd, Bit_byte.fp_TEST_ALIb, Bit_byte.fp_TEST_EAXId, String_inst.fp_STOSB_YbAL, String_inst.fp_STOSD_YdEAX, String_inst.fp_LODSB_ALXb, String_inst.fp_LODSD_EAXXd, String_inst.fp_SCASB_ALXb, String_inst.fp_SCASD_EAXXd,
                Data_trans.fp_MOV_ALIb, Data_trans.fp_MOV_CLIb, Data_trans.fp_MOV_DLIb, Data_trans.fp_MOV_BLIb, Data_trans.fp_MOV_AHIb, Data_trans.fp_MOV_CHIb, Data_trans.fp_MOV_DHIb, Data_trans.fp_MOV_BHIb, Data_trans.fp_MOV_EAXId, Data_trans.fp_MOV_ECXId, Data_trans.fp_MOV_EDXId, Data_trans.fp_MOV_EBXId, Data_trans.fp_MOV_ESPId, Data_trans.fp_MOV_EBPId, Data_trans.fp_MOV_ESIId, Data_trans.fp_MOV_EDIId,
                Groups.fp_Grp2_EbIb, Groups.fp_Grp2_EdIb, Ctrl_trans.fp_RETnear32_Iw, Ctrl_trans.fp_RETnear32, Seg_reg.fp_LES_GdMp, Seg_reg.fp_LDS_GdMp, Data_trans.fp_MOV_EbIb, Data_trans.fp_MOV_EdId, Ctrl_trans.fp_ENTER32_IwIb, Ctrl_trans.fp_LEAVE, Ctrl_trans.fp_RETfar32_Iw, Ctrl_trans.fp_RETfar32, Ctrl_trans.fp_INT3, Ctrl_trans.fp_INT_Ib, Ctrl_trans.fp_INTO, Ctrl_trans.fp_IRET,
                Groups.fp_Grp2_Eb, Groups.fp_Grp2_Ed, Groups.fp_Grp2_EbCL, Groups.fp_Grp2_EdCL, Dec_arith.fp_AAM, Dec_arith.fp_AAD, Misc_inst.fp_SALC, Misc_inst.fp_XLAT, Fpdummy.fp_NOFPU_ESC0, Fpdummy.fp_NOFPU_ESC1, Fpdummy.fp_NOFPU_ESC2, Fpdummy.fp_NOFPU_ESC3, Fpdummy.fp_NOFPU_ESC4, Fpdummy.fp_NOFPU_ESC5, Fpdummy.fp_NOFPU_ESC6, Fpdummy.fp_NOFPU_ESC7,
                Ctrl_trans.fp_LOOPNE_Jb, Ctrl_trans.fp_LOOPE_Jb, Ctrl_trans.fp_LOOP_Jb, Ctrl_trans.fp_JeCXZ_Jb, Data_trans.fp_IN_ALIb, Data_trans.fp_IN_EAXIb, Data_trans.fp_OUT_IbAL, Data_trans.fp_OUT_IbEAX, Ctrl_trans.fp_CALL_Ad, Ctrl_trans.fp_JMP_Jd, Ctrl_trans.fp_JMP32_Ap, Ctrl_trans.fp_JMP_Jb, Data_trans.fp_IN_ALDX, Data_trans.fp_IN_EAXDX, Data_trans.fp_OUT_DXAL, Data_trans.fp_OUT_DXEAX,
                System_inst.fp__LOCK, Ctrl_trans.fp_INT1, fp_undef_op, fp_undef_op, System_inst.fp_HLT, Flag_ctrl.fp_CMC, Groups.fp_Grp3_Eb, Groups.fp_Grp3_Ed, Flag_ctrl.fp_CLC, Flag_ctrl.fp_STC, Flag_ctrl.fp_CLI, Flag_ctrl.fp_STI, Flag_ctrl.fp_CLD, Flag_ctrl.fp_STD, Groups.fp_Grp4, Groups.fp_Grp5_Ed);
        init32(insttable_1byte_repfunc,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, String_inst.fp_MOVSB_XbYb_rep, String_inst.fp_MOVSW_XwYw_rep, String_inst.fp_CMPSB_XbYb_rep, String_inst.fp_CMPSW_XwYw_rep, 0, 0, String_inst.fp_STOSB_YbAL_rep, String_inst.fp_STOSW_YwAX_rep);
        init32(insttable_1byte_repfunc + 1024,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, String_inst.fp_MOVSB_XbYb_rep, String_inst.fp_MOVSD_XdYd_rep, String_inst.fp_CMPSB_XbYb_rep, String_inst.fp_CMPSD_XdYd_rep, 0, 0, String_inst.fp_STOSB_YbAL_rep, String_inst.fp_STOSD_YdEAX_rep);
        init32(insttable_2byte,
                Groups.fp_Grp6, Groups.fp_Grp7, System_inst.fp_LAR_GwEw, System_inst.fp_LSL_GwEw, fp_undef_op, Misc_inst.fp_LOADALL286, System_inst.fp_CLTS, Misc_inst.fp_LOADALL, System_inst.fp_INVD, System_inst.fp_WBINVD, fp_undef_op, Misc_inst.fp_UD2, fp_undef_op, C3dnow.fp_AMD3DNOW_PREFETCH, C3dnow.fp_AMD3DNOW_FEMMS, fp_undef_op,
                Sse.fp_SSE_MOVUPSmem2xmm, Sse.fp_SSE_MOVUPSxmm2mem, Sse.fp_SSE_MOVLPSmem2xmm, Sse.fp_SSE_MOVLPSxmm2mem, Sse.fp_SSE_UNPCKLPS, Sse.fp_SSE_UNPCKHPS, Sse.fp_SSE_MOVHPSmem2xmm, Sse.fp_SSE_MOVHPSxmm2mem, Sse.fp_SSE_PREFETCHTx, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH,
                System_inst.fp_MOV_RdCd, System_inst.fp_MOV_RdDd, System_inst.fp_MOV_CdRd, System_inst.fp_MOV_DdRd, System_inst.fp_MOV_RdTd, fp_undef_op, System_inst.fp_MOV_TdRd, fp_undef_op, Sse.fp_SSE_MOVAPSmem2xmm, Sse.fp_SSE_MOVAPSxmm2mem, Sse.fp_SSE_CVTPI2PS, Sse.fp_SSE_MOVNTPS, Sse.fp_SSE_CVTTPS2PI, Sse.fp_SSE_CVTPS2PI, Sse.fp_SSE_UCOMISS, Sse.fp_SSE_COMISS,
                System_inst.fp_WRMSR, System_inst.fp_RDTSC, System_inst.fp_RDMSR, System_inst.fp_RDPMC, System_inst.fp_SYSENTER, System_inst.fp_SYSEXIT, fp_undef_op, fp_undef_op, Misc_inst.fp__3byte_38ESC_16, fp_undef_op, Misc_inst.fp__3byte_3AESC, fp_undef_op, fp_undef_op, fp_undef_op, fp_undef_op, fp_undef_op,
                Data_trans.fp_CMOVO_GwEw, Data_trans.fp_CMOVNO_GwEw, Data_trans.fp_CMOVC_GwEw, Data_trans.fp_CMOVNC_GwEw, Data_trans.fp_CMOVZ_GwEw, Data_trans.fp_CMOVNZ_GwEw, Data_trans.fp_CMOVNA_GwEw, Data_trans.fp_CMOVA_GwEw, Data_trans.fp_CMOVS_GwEw, Data_trans.fp_CMOVNS_GwEw, Data_trans.fp_CMOVP_GwEw, Data_trans.fp_CMOVNP_GwEw, Data_trans.fp_CMOVL_GwEw, Data_trans.fp_CMOVNL_GwEw, Data_trans.fp_CMOVLE_GwEw, Data_trans.fp_CMOVNLE_GwEw,
                Sse.fp_SSE_MOVMSKPS, Sse.fp_SSE_SQRTPS, Sse.fp_SSE_RSQRTPS, Sse.fp_SSE_RCPPS, Sse.fp_SSE_ANDPS, Sse.fp_SSE_ANDNPS, Sse.fp_SSE_ORPS, Sse.fp_SSE_XORPS, Sse.fp_SSE_ADDPS, Sse.fp_SSE_MULPS, Sse2.fp_SSE2_CVTPS2PD, Sse2.fp_SSE2_CVTDQ2PS, Sse.fp_SSE_SUBPS, Sse.fp_SSE_MINPS, Sse.fp_SSE_DIVPS, Sse.fp_SSE_MAXPS,
                Mmx.fp_MMX_PUNPCKLBW, Mmx.fp_MMX_PUNPCKLWD, Mmx.fp_MMX_PUNPCKLDQ, Mmx.fp_MMX_PACKSSWB, Mmx.fp_MMX_PCMPGTB, Mmx.fp_MMX_PCMPGTW, Mmx.fp_MMX_PCMPGTD, Mmx.fp_MMX_PACKUSWB, Mmx.fp_MMX_PUNPCKHBW, Mmx.fp_MMX_PUNPCKHWD, Mmx.fp_MMX_PUNPCKHDQ, Mmx.fp_MMX_PACKSSDW, fp_undef_op, fp_undef_op, Mmx.fp_MMX_MOVD_mm_rm32, Mmx.fp_MMX_MOVQ_mm_mmm64,
                Sse.fp_SSE_PSHUFW, Mmx.fp_MMX_PSxxW_imm8, Mmx.fp_MMX_PSxxD_imm8, Mmx.fp_MMX_PSxxQ_imm8, Mmx.fp_MMX_PCMPEQB, Mmx.fp_MMX_PCMPEQW, Mmx.fp_MMX_PCMPEQD, Mmx.fp_MMX_EMMS, fp_undef_op, fp_undef_op, fp_undef_op, fp_undef_op, fp_undef_op, fp_undef_op, Mmx.fp_MMX_MOVD_rm32_mm, Mmx.fp_MMX_MOVQ_mmm64_mm,
                Ctrl_trans.fp_JO_Jw, Ctrl_trans.fp_JNO_Jw, Ctrl_trans.fp_JC_Jw, Ctrl_trans.fp_JNC_Jw, Ctrl_trans.fp_JZ_Jw, Ctrl_trans.fp_JNZ_Jw, Ctrl_trans.fp_JNA_Jw, Ctrl_trans.fp_JA_Jw, Ctrl_trans.fp_JS_Jw, Ctrl_trans.fp_JNS_Jw, Ctrl_trans.fp_JP_Jw, Ctrl_trans.fp_JNP_Jw, Ctrl_trans.fp_JL_Jw, Ctrl_trans.fp_JNL_Jw, Ctrl_trans.fp_JLE_Jw, Ctrl_trans.fp_JNLE_Jw,
                Bit_byte.fp_SETO_Eb, Bit_byte.fp_SETNO_Eb, Bit_byte.fp_SETC_Eb, Bit_byte.fp_SETNC_Eb, Bit_byte.fp_SETZ_Eb, Bit_byte.fp_SETNZ_Eb, Bit_byte.fp_SETNA_Eb, Bit_byte.fp_SETA_Eb, Bit_byte.fp_SETS_Eb, Bit_byte.fp_SETNS_Eb, Bit_byte.fp_SETP_Eb, Bit_byte.fp_SETNP_Eb, Bit_byte.fp_SETL_Eb, Bit_byte.fp_SETNL_Eb, Bit_byte.fp_SETLE_Eb, Bit_byte.fp_SETNLE_Eb,
                Data_trans.fp_PUSH16_FS, Data_trans.fp_POP16_FS, Misc_inst.fp__CPUID, Bit_byte.fp_BT_EwGw, Shift_rotate.fp_SHLD_EwGwIb, Shift_rotate.fp_SHLD_EwGwCL, Data_trans.fp_CMPXCHG_EbGb, Data_trans.fp_CMPXCHG_EwGw, Data_trans.fp_PUSH16_GS, Data_trans.fp_POP16_GS, System_inst.fp_RSM, Bit_byte.fp_BTS_EwGw, Shift_rotate.fp_SHRD_EwGwIb, Shift_rotate.fp_SHRD_EwGwCL, Fpdummy.fp_NOFPU_FPU_FXSAVERSTOR, Bin_arith.fp_IMUL_GwEw,
                Data_trans.fp_CMPXCHG_EbGb, Data_trans.fp_CMPXCHG_EwGw, Seg_reg.fp_LSS_GwMp, Bit_byte.fp_BTR_EwGw, Seg_reg.fp_LFS_GwMp, Seg_reg.fp_LGS_GwMp, Data_trans.fp_MOVZX_GwEb, Data_trans.fp_MOVZX_GwEw, fp_undef_op, Misc_inst.fp_UD2, Groups.fp_Grp8_EwIb, Bit_byte.fp_BTC_EwGw, Bit_byte.fp_BSF_GwEw, Bit_byte.fp_BSR_GwEw, Data_trans.fp_MOVSX_GwEb, Data_trans.fp_MOVSX_GwEw,
                Data_trans.fp_XADD_EbGb, Data_trans.fp_XADD_EwGw, Sse.fp_SSE_CMPPS, fp_undef_op, Sse.fp_SSE_PINSRW, Sse.fp_SSE_PEXTRW, Sse.fp_SSE_SHUFPS, Groups.fp_Grp9, Data_trans.fp_BSWAP_EAX, Data_trans.fp_BSWAP_ECX, Data_trans.fp_BSWAP_EDX, Data_trans.fp_BSWAP_EBX, Data_trans.fp_BSWAP_ESP, Data_trans.fp_BSWAP_EBP, Data_trans.fp_BSWAP_ESI, Data_trans.fp_BSWAP_EDI,
                fp_undef_op, Mmx.fp_MMX_PSRLW, Mmx.fp_MMX_PSRLD, Mmx.fp_MMX_PSRLQ, Sse2.fp_SSE2_PADDQmm, Mmx.fp_MMX_PMULLW, fp_undef_op, Sse.fp_SSE_PMOVMSKB, Mmx.fp_MMX_PSUBUSB, Mmx.fp_MMX_PSUBUSW, Sse.fp_SSE_PMINUB, Mmx.fp_MMX_PAND, Mmx.fp_MMX_PADDUSB, Mmx.fp_MMX_PADDUSW, Sse.fp_SSE_PMAXUB, Mmx.fp_MMX_PANDN,
                Sse.fp_SSE_PAVGB, Mmx.fp_MMX_PSRAW, Mmx.fp_MMX_PSRAD, Sse.fp_SSE_PAVGW, Sse.fp_SSE_PMULHUW, Mmx.fp_MMX_PMULHW, fp_undef_op, Sse.fp_SSE_MOVNTQ, Mmx.fp_MMX_PSUBSB, Mmx.fp_MMX_PSUBSW, Sse.fp_SSE_PMINSW, Mmx.fp_MMX_POR, Mmx.fp_MMX_PADDSB, Mmx.fp_MMX_PADDSW, Sse.fp_SSE_PMAXSW, Mmx.fp_MMX_PXOR,
                C3dnow.fp_AMD3DNOW_F0, Mmx.fp_MMX_PSLLW, Mmx.fp_MMX_PSLLD, Mmx.fp_MMX_PSLLQ, Sse2.fp_SSE2_PMULUDQmm, Mmx.fp_MMX_PMADDWD, Sse.fp_SSE_PSADBW, Sse.fp_SSE_MASKMOVQ, Mmx.fp_MMX_PSUBB, Mmx.fp_MMX_PSUBW, Mmx.fp_MMX_PSUBD, Sse2.fp_SSE2_PSUBQmm, Mmx.fp_MMX_PADDB, Mmx.fp_MMX_PADDW, Mmx.fp_MMX_PADDD, fp_undef_op);
        init32(insttable_2byte + 1024,
                Groups.fp_Grp6, Groups.fp_Grp7, System_inst.fp_LAR_GdEw, System_inst.fp_LSL_GdEw, fp_undef_op, Misc_inst.fp_LOADALL286, System_inst.fp_CLTS, Misc_inst.fp_LOADALL, System_inst.fp_INVD, System_inst.fp_WBINVD, fp_undef_op, Misc_inst.fp_UD2, fp_undef_op, C3dnow.fp_AMD3DNOW_PREFETCH, C3dnow.fp_AMD3DNOW_FEMMS, fp_undef_op,
                Sse.fp_SSE_MOVUPSmem2xmm, Sse.fp_SSE_MOVUPSxmm2mem, Sse.fp_SSE_MOVLPSmem2xmm, Sse.fp_SSE_MOVLPSxmm2mem, Sse.fp_SSE_UNPCKLPS, Sse.fp_SSE_UNPCKHPS, Sse.fp_SSE_MOVHPSmem2xmm, Sse.fp_SSE_MOVHPSxmm2mem, Sse.fp_SSE_PREFETCHTx, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH, Sse.fp_SSE_NOPPREFETCH,
                System_inst.fp_MOV_RdCd, System_inst.fp_MOV_RdDd, System_inst.fp_MOV_CdRd, System_inst.fp_MOV_DdRd, System_inst.fp_MOV_RdTd, fp_undef_op, System_inst.fp_MOV_TdRd, fp_undef_op, Sse.fp_SSE_MOVAPSmem2xmm, Sse.fp_SSE_MOVAPSxmm2mem, Sse.fp_SSE_CVTPI2PS, Sse.fp_SSE_MOVNTPS, Sse.fp_SSE_CVTTPS2PI, Sse.fp_SSE_CVTPS2PI, Sse.fp_SSE_UCOMISS, Sse.fp_SSE_COMISS,
                System_inst.fp_WRMSR, System_inst.fp_RDTSC, System_inst.fp_RDMSR, System_inst.fp_RDPMC, System_inst.fp_SYSENTER, System_inst.fp_SYSEXIT, fp_undef_op, fp_undef_op, Misc_inst.fp__3byte_38ESC, fp_undef_op, Misc_inst.fp__3byte_3AESC, fp_undef_op, fp_undef_op, fp_undef_op, fp_undef_op, fp_undef_op,
                Data_trans.fp_CMOVO_GdEd, Data_trans.fp_CMOVNO_GdEd, Data_trans.fp_CMOVC_GdEd, Data_trans.fp_CMOVNC_GdEd, Data_trans.fp_CMOVZ_GdEd, Data_trans.fp_CMOVNZ_GdEd, Data_trans.fp_CMOVNA_GdEd, Data_trans.fp_CMOVA_GdEd, Data_trans.fp_CMOVS_GdEd, Data_trans.fp_CMOVNS_GdEd, Data_trans.fp_CMOVP_GdEd, Data_trans.fp_CMOVNP_GdEd, Data_trans.fp_CMOVL_GdEd, Data_trans.fp_CMOVNL_GdEd, Data_trans.fp_CMOVLE_GdEd, Data_trans.fp_CMOVNLE_GdEd,
                Sse.fp_SSE_MOVMSKPS, Sse.fp_SSE_SQRTPS, Sse.fp_SSE_RSQRTPS, Sse.fp_SSE_RCPPS, Sse.fp_SSE_ANDPS, Sse.fp_SSE_ANDNPS, Sse.fp_SSE_ORPS, Sse.fp_SSE_XORPS, Sse.fp_SSE_ADDPS, Sse.fp_SSE_MULPS, Sse2.fp_SSE2_CVTPS2PD, Sse2.fp_SSE2_CVTDQ2PS, Sse.fp_SSE_SUBPS, Sse.fp_SSE_MINPS, Sse.fp_SSE_DIVPS, Sse.fp_SSE_MAXPS,
                Mmx.fp_MMX_PUNPCKLBW, Mmx.fp_MMX_PUNPCKLWD, Mmx.fp_MMX_PUNPCKLDQ, Mmx.fp_MMX_PACKSSWB, Mmx.fp_MMX_PCMPGTB, Mmx.fp_MMX_PCMPGTW, Mmx.fp_MMX_PCMPGTD, Mmx.fp_MMX_PACKUSWB, Mmx.fp_MMX_PUNPCKHBW, Mmx.fp_MMX_PUNPCKHWD, Mmx.fp_MMX_PUNPCKHDQ, Mmx.fp_MMX_PACKSSDW, fp_undef_op, fp_undef_op, Mmx.fp_MMX_MOVD_mm_rm32, Mmx.fp_MMX_MOVQ_mm_mmm64,
                Sse.fp_SSE_PSHUFW, Mmx.fp_MMX_PSxxW_imm8, Mmx.fp_MMX_PSxxD_imm8, Mmx.fp_MMX_PSxxQ_imm8, Mmx.fp_MMX_PCMPEQB, Mmx.fp_MMX_PCMPEQW, Mmx.fp_MMX_PCMPEQD, Mmx.fp_MMX_EMMS, fp_undef_op, fp_undef_op, fp_undef_op, fp_undef_op, fp_undef_op, fp_undef_op, Mmx.fp_MMX_MOVD_rm32_mm, Mmx.fp_MMX_MOVQ_mmm64_mm,
                Ctrl_trans.fp_JO_Jd, Ctrl_trans.fp_JNO_Jd, Ctrl_trans.fp_JC_Jd, Ctrl_trans.fp_JNC_Jd, Ctrl_trans.fp_JZ_Jd, Ctrl_trans.fp_JNZ_Jd, Ctrl_trans.fp_JNA_Jd, Ctrl_trans.fp_JA_Jd, Ctrl_trans.fp_JS_Jd, Ctrl_trans.fp_JNS_Jd, Ctrl_trans.fp_JP_Jd, Ctrl_trans.fp_JNP_Jd, Ctrl_trans.fp_JL_Jd, Ctrl_trans.fp_JNL_Jd, Ctrl_trans.fp_JLE_Jd, Ctrl_trans.fp_JNLE_Jd,
                Bit_byte.fp_SETO_Eb, Bit_byte.fp_SETNO_Eb, Bit_byte.fp_SETC_Eb, Bit_byte.fp_SETNC_Eb, Bit_byte.fp_SETZ_Eb, Bit_byte.fp_SETNZ_Eb, Bit_byte.fp_SETNA_Eb, Bit_byte.fp_SETA_Eb, Bit_byte.fp_SETS_Eb, Bit_byte.fp_SETNS_Eb, Bit_byte.fp_SETP_Eb, Bit_byte.fp_SETNP_Eb, Bit_byte.fp_SETL_Eb, Bit_byte.fp_SETNL_Eb, Bit_byte.fp_SETLE_Eb, Bit_byte.fp_SETNLE_Eb,
                Data_trans.fp_PUSH32_FS, Data_trans.fp_POP32_FS, Misc_inst.fp__CPUID, Bit_byte.fp_BT_EdGd, Shift_rotate.fp_SHLD_EdGdIb, Shift_rotate.fp_SHLD_EdGdCL, Data_trans.fp_CMPXCHG_EbGb, Data_trans.fp_CMPXCHG_EdGd, Data_trans.fp_PUSH32_GS, Data_trans.fp_POP32_GS, System_inst.fp_RSM, Bit_byte.fp_BTS_EdGd, Shift_rotate.fp_SHRD_EdGdIb, Shift_rotate.fp_SHRD_EdGdCL, Fpdummy.fp_NOFPU_FPU_FXSAVERSTOR, Bin_arith.fp_IMUL_GdEd,
                Data_trans.fp_CMPXCHG_EbGb, Data_trans.fp_CMPXCHG_EdGd, Seg_reg.fp_LSS_GdMp, Bit_byte.fp_BTR_EdGd, Seg_reg.fp_LFS_GdMp, Seg_reg.fp_LGS_GdMp, Data_trans.fp_MOVZX_GdEb, Data_trans.fp_MOVZX_GdEw, fp_undef_op, Misc_inst.fp_UD2, Groups.fp_Grp8_EdIb, Bit_byte.fp_BTC_EdGd, Bit_byte.fp_BSF_GdEd, Bit_byte.fp_BSR_GdEd, Data_trans.fp_MOVSX_GdEb, Data_trans.fp_MOVSX_GdEw,
                Data_trans.fp_XADD_EbGb, Data_trans.fp_XADD_EdGd, Sse.fp_SSE_CMPPS, Sse2.fp_SSE2_MOVNTI, Sse.fp_SSE_PINSRW, Sse.fp_SSE_PEXTRW, Sse.fp_SSE_SHUFPS, Groups.fp_Grp9, Data_trans.fp_BSWAP_EAX, Data_trans.fp_BSWAP_ECX, Data_trans.fp_BSWAP_EDX, Data_trans.fp_BSWAP_EBX, Data_trans.fp_BSWAP_ESP, Data_trans.fp_BSWAP_EBP, Data_trans.fp_BSWAP_ESI, Data_trans.fp_BSWAP_EDI,
                fp_undef_op, Mmx.fp_MMX_PSRLW, Mmx.fp_MMX_PSRLD, Mmx.fp_MMX_PSRLQ, Sse2.fp_SSE2_PADDQmm, Mmx.fp_MMX_PMULLW, fp_undef_op, Sse.fp_SSE_PMOVMSKB, Mmx.fp_MMX_PSUBUSB, Mmx.fp_MMX_PSUBUSW, Sse.fp_SSE_PMINUB, Mmx.fp_MMX_PAND, Mmx.fp_MMX_PADDUSB, Mmx.fp_MMX_PADDUSW, Sse.fp_SSE_PMAXUB, Mmx.fp_MMX_PANDN,
                Sse.fp_SSE_PAVGB, Mmx.fp_MMX_PSRAW, Mmx.fp_MMX_PSRAD, Sse.fp_SSE_PAVGW, Sse.fp_SSE_PMULHUW, Mmx.fp_MMX_PMULHW, fp_undef_op, Sse.fp_SSE_MOVNTQ, Mmx.fp_MMX_PSUBSB, Mmx.fp_MMX_PSUBSW, Sse.fp_SSE_PMINSW, Mmx.fp_MMX_POR, Mmx.fp_MMX_PADDSB, Mmx.fp_MMX_PADDSW, Sse.fp_SSE_PMAXSW, Mmx.fp_MMX_PXOR,
                C3dnow.fp_AMD3DNOW_F0, Mmx.fp_MMX_PSLLW, Mmx.fp_MMX_PSLLD, Mmx.fp_MMX_PSLLQ, Sse2.fp_SSE2_PMULUDQmm, Mmx.fp_MMX_PMADDWD, Sse.fp_SSE_PSADBW, Sse.fp_SSE_MASKMOVQ, Mmx.fp_MMX_PSUBB, Mmx.fp_MMX_PSUBW, Mmx.fp_MMX_PSUBD, Sse2.fp_SSE2_PSUBQmm, Mmx.fp_MMX_PADDB, Mmx.fp_MMX_PADDW, Mmx.fp_MMX_PADDD, fp_undef_op);
        init32(insttable_2byte660F_32,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse2.fp_SSE2_MOVUPDmem2xmm, Sse2.fp_SSE2_MOVUPDxmm2mem, Sse2.fp_SSE2_MOVLPDmem2xmm, Sse2.fp_SSE2_MOVLPDxmm2mem, Sse2.fp_SSE2_UNPCKLPD, Sse2.fp_SSE2_UNPCKHPD, Sse2.fp_SSE2_MOVHPDmem2xmm, Sse2.fp_SSE2_MOVHPDxmm2mem, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, Sse2.fp_SSE2_MOVAPDmem2xmm, Sse2.fp_SSE2_MOVAPDxmm2mem, Sse2.fp_SSE2_CVTPI2PD, Sse2.fp_SSE2_MOVNTPD, Sse2.fp_SSE2_CVTTPD2PI, Sse2.fp_SSE2_CVTPD2PI, Sse2.fp_SSE2_UCOMISD, Sse2.fp_SSE2_COMISD,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse2.fp_SSE2_MOVMSKPD, Sse2.fp_SSE2_SQRTPD, 0, 0, Sse2.fp_SSE2_ANDPD, Sse2.fp_SSE2_ANDNPD, Sse2.fp_SSE2_ORPD, Sse2.fp_SSE2_XORPD, Sse2.fp_SSE2_ADDPD, Sse2.fp_SSE2_MULPD, Sse2.fp_SSE2_CVTPD2PS, Sse2.fp_SSE2_CVTPS2DQ, Sse2.fp_SSE2_SUBPD, Sse2.fp_SSE2_MINPD, Sse2.fp_SSE2_DIVPD, Sse2.fp_SSE2_MAXPD,
                Sse2.fp_SSE2_PUNPCKLBW, Sse2.fp_SSE2_PUNPCKLWD, Sse2.fp_SSE2_PUNPCKLDQ, Sse2.fp_SSE2_PACKSSWB, Sse2.fp_SSE2_PCMPGTB, Sse2.fp_SSE2_PCMPGTW, Sse2.fp_SSE2_PCMPGTD, Sse2.fp_SSE2_PACKUSWB, Sse2.fp_SSE2_PUNPCKHBW, Sse2.fp_SSE2_PUNPCKHWD, Sse2.fp_SSE2_PUNPCKHDQ, Sse2.fp_SSE2_PACKSSDW, Sse2.fp_SSE2_PUNPCKLQDQ, Sse2.fp_SSE2_PUNPCKHQDQ, Sse2.fp_SSE2_MOVDrm2xmm, Sse2.fp_SSE2_MOVDQAmem2xmm,
                Sse2.fp_SSE2_PSHUFD, Sse2.fp_SSE2_PSxxWimm, Sse2.fp_SSE2_PSxxDimm, Sse2.fp_SSE2_PSxxQimm, Sse2.fp_SSE2_PCMPEQB, Sse2.fp_SSE2_PCMPEQW, Sse2.fp_SSE2_PCMPEQD, 0, Sse4a.fp_SSE4a_EXTRQimm, Sse4a.fp_SSE4a_EXTRQxmm, 0, 0, Sse3.fp_SSE3_HADDPD, Sse3.fp_SSE3_HSUBPD, Sse2.fp_SSE2_MOVDxmm2rm, Sse2.fp_SSE2_MOVDQAxmm2mem,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, Sse2.fp_SSE2_CMPPD, Sse2.fp_SSE2_MOVNTI, Sse2.fp_SSE2_PINSRW, Sse2.fp_SSE2_PEXTRW, Sse2.fp_SSE2_SHUFPD, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse3.fp_SSE3_ADDSUBPD, Sse2.fp_SSE2_PSRLW, Sse2.fp_SSE2_PSRLD, Sse2.fp_SSE2_PSRLQ, Sse2.fp_SSE2_PADDQxmm, Sse2.fp_SSE2_PMULLW, Sse2.fp_SSE2_MOVQxmm2mem, Sse2.fp_SSE2_PMOVMSKB, Sse2.fp_SSE2_PSUBUSB, Sse2.fp_SSE2_PSUBUSW, Sse2.fp_SSE2_PMINUB, Sse2.fp_SSE2_PAND, Sse2.fp_SSE2_PADDUSB, Sse2.fp_SSE2_PADDUSW, Sse2.fp_SSE2_PMAXUB, Sse2.fp_SSE2_PANDN,
                Sse2.fp_SSE2_PAVGB, Sse2.fp_SSE2_PSRAW, Sse2.fp_SSE2_PSRAD, Sse2.fp_SSE2_PAVGW, Sse2.fp_SSE2_PMULHUW, Sse2.fp_SSE2_PMULHW, Sse2.fp_SSE2_CVTTPD2DQ, Sse2.fp_SSE2_MOVNTDQ, Sse2.fp_SSE2_PSUBSB, Sse2.fp_SSE2_PSUBSW, Sse2.fp_SSE2_PMINSW, Sse2.fp_SSE2_POR, Sse2.fp_SSE2_PADDSB, Sse2.fp_SSE2_PADDSW, Sse2.fp_SSE2_PMAXSW, Sse2.fp_SSE2_PXOR,
                0, Sse2.fp_SSE2_PSLLW, Sse2.fp_SSE2_PSLLD, Sse2.fp_SSE2_PSLLQ, Sse2.fp_SSE2_PMULUDQxmm, Sse2.fp_SSE2_PMADD, Sse2.fp_SSE2_PSADBW, Sse2.fp_SSE2_MASKMOVDQU, Sse2.fp_SSE2_PSUBB, Sse2.fp_SSE2_PSUBW, Sse2.fp_SSE2_PSUBD, Sse2.fp_SSE2_PSUBQxmm, Sse2.fp_SSE2_PADDB, Sse2.fp_SSE2_PADDW, Sse2.fp_SSE2_PADDD);
        init32(insttable_2byteF20F_32,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse2.fp_SSE2_MOVSDmem2xmm, Sse2.fp_SSE2_MOVSDxmm2mem, Sse3.fp_SSE3_MOVDDUP, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Sse2.fp_SSE2_CVTSI2SD, Sse4a.fp_SSE4a_MOVNTSD, Sse2.fp_SSE2_CVTTSD2SI, Sse2.fp_SSE2_CVTSD2SI, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, Sse2.fp_SSE2_SQRTSD, 0, 0, 0, 0, 0, 0, Sse2.fp_SSE2_ADDSD, Sse2.fp_SSE2_MULSD, Sse2.fp_SSE2_CVTSD2SS, 0, Sse2.fp_SSE2_SUBSD, Sse2.fp_SSE2_MINSD, Sse2.fp_SSE2_DIVSD, Sse2.fp_SSE2_MAXSD,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse2.fp_SSE2_PSHUFLW, 0, 0, 0, 0, 0, 0, 0, Sse4a.fp_SSE4a_INSERTQimm, Sse4a.fp_SSE4a_INSERTQxmm, 0, 0, Sse3.fp_SSE3_HADDPS, Sse3.fp_SSE3_HSUBPS, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, Sse2.fp_SSE2_CMPSD, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse3.fp_SSE3_ADDSUBPS, 0, 0, 0, 0, 0, Sse2.fp_SSE2_MOVDQ2Q, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, Sse2.fp_SSE2_CVTPD2DQ, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse3.fp_SSE3_LDDQU);
        init32(insttable_2byteF30F_32,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse.fp_SSE_MOVSSmem2xmm, Sse.fp_SSE_MOVSSxmm2mem, Sse3.fp_SSE3_MOVSLDUP, 0, 0, 0, Sse3.fp_SSE3_MOVSHDUP, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Sse.fp_SSE_CVTSI2SS, Sse4a.fp_SSE4a_MOVNTSS, Sse.fp_SSE_CVTTSS2SI, Sse.fp_SSE_CVTSS2SI, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, Sse.fp_SSE_SQRTSS, Sse.fp_SSE_RSQRTSS, Sse.fp_SSE_RCPSS, 0, 0, 0, 0, Sse.fp_SSE_ADDSS, Sse.fp_SSE_MULSS, Sse2.fp_SSE2_CVTSS2SD, Sse2.fp_SSE2_CVTTPS2DQ, Sse.fp_SSE_SUBSS, Sse.fp_SSE_MINSS, Sse.fp_SSE_DIVSS, Sse.fp_SSE_MAXSS,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Sse2.fp_SSE2_MOVDQUmem2xmm,
                Sse2.fp_SSE2_PSHUFHW, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Sse2.fp_SSE2_MOVQmem2xmm, Sse2.fp_SSE2_MOVDQUxmm2mem,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, Sse.fp_SSE_CMPSS, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, Sse2.fp_SSE2_MOVQ2DQ, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, Sse2.fp_SSE2_CVTDQ2PD);
        init32(insttable_2byte0F38_32,
                Ssse3.fp_SSSE3_PSHUFB_MM, Ssse3.fp_SSSE3_PHADDW_MM, Ssse3.fp_SSSE3_PHADDD_MM, Ssse3.fp_SSSE3_PHADDSW_MM, Ssse3.fp_SSSE3_PMADDUBSW_MM, Ssse3.fp_SSSE3_PHSUBW_MM, Ssse3.fp_SSSE3_PHSUBD_MM, Ssse3.fp_SSSE3_PHSUBSW_MM, Ssse3.fp_SSSE3_PSIGNB_MM, Ssse3.fp_SSSE3_PSIGNW_MM, Ssse3.fp_SSSE3_PSIGND_MM, Ssse3.fp_SSSE3_PMULHRSW_MM, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Ssse3.fp_SSSE3_PABSB_MM, Ssse3.fp_SSSE3_PABSW_MM, Ssse3.fp_SSSE3_PABSD_MM);
        init32(insttable_3byte660F38_32,
                Ssse3.fp_SSSE3_PSHUFB, Ssse3.fp_SSSE3_PHADDW, Ssse3.fp_SSSE3_PHADDD, Ssse3.fp_SSSE3_PHADDSW, Ssse3.fp_SSSE3_PMADDUBSW, Ssse3.fp_SSSE3_PHSUBW, Ssse3.fp_SSSE3_PHSUBD, Ssse3.fp_SSSE3_PHSUBSW, Ssse3.fp_SSSE3_PSIGNB, Ssse3.fp_SSSE3_PSIGNW, Ssse3.fp_SSSE3_PSIGND, Ssse3.fp_SSSE3_PMULHRSW, 0, 0, 0, 0,
                Sse4_1.fp_SSE4_1_PBLENDVB, 0, 0, 0, Sse4_1.fp_SSE4_1_BLENDVPS, Sse4_1.fp_SSE4_1_BLENDVPD, 0, Sse4_1.fp_SSE4_1_VPTEST, 0, 0, 0, 0, Ssse3.fp_SSSE3_PABSB, Ssse3.fp_SSSE3_PABSW, Ssse3.fp_SSSE3_PABSD, 0,
                Sse4_1.fp_SSE4_1_PMOVSXBW, Sse4_1.fp_SSE4_1_PMOVSXBD, Sse4_1.fp_SSE4_1_PMOVSXBQ, Sse4_1.fp_SSE4_1_PMOVSXWD, Sse4_1.fp_SSE4_1_PMOVSXWQ, Sse4_1.fp_SSE4_1_PMOVSXDQ, 0, 0, Sse4_1.fp_SSE4_1_PMULDQ, Sse4_1.fp_SSE4_1_PCMPEQQ, Sse4_1.fp_SSE4_1_MOVNTDQA, Sse4_1.fp_SSE4_1_PACKUSDW, 0, 0, 0, 0,
                Sse4_1.fp_SSE4_1_PMOVZXBW, Sse4_1.fp_SSE4_1_PMOVZXBD, Sse4_1.fp_SSE4_1_PMOVZXBQ, Sse4_1.fp_SSE4_1_PMOVZXWD, Sse4_1.fp_SSE4_1_PMOVZXWQ, Sse4_1.fp_SSE4_1_PMOVZXDQ, 0, Sse4_2.fp_SSE4_2_PCMPGTQ, Sse4_1.fp_SSE4_1_PMINSB, Sse4_1.fp_SSE4_1_PMINSD, Sse4_1.fp_SSE4_1_PMINUW, Sse4_1.fp_SSE4_1_PMINUD, Sse4_1.fp_SSE4_1_PMAXSB, Sse4_1.fp_SSE4_1_PMAXSD, Sse4_1.fp_SSE4_1_PMAXUW, Sse4_1.fp_SSE4_1_PMAXUD,
                Sse4_1.fp_SSE4_1_PMULLD, Sse4_1.fp_SSE4_1_PHMINPOSUW);
        init32(insttable_2byte0F3A_32, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Ssse3.fp_SSSE3_PALIGNR_MM);
        init32(insttable_3byte660F3A_32,
                0, 0, 0, 0, 0, 0, 0, 0, Sse4_1.fp_SSE4_1_ROUNDPS, Sse4_1.fp_SSE4_1_ROUNDPD, Sse4_1.fp_SSE4_1_ROUNDSS, Sse4_1.fp_SSE4_1_ROUNDSD, Sse4_1.fp_SSE4_1_PBLENDPS, Sse4_1.fp_SSE4_1_PBLENDPD, Sse4_1.fp_SSE4_1_PBLENDW, Ssse3.fp_SSSE3_PALIGNR,
                0, 0, 0, 0, Sse4_1.fp_SSE4_1_PEXTRB, Sse4_1.fp_SSE4_1_PEXTRW, Sse4_1.fp_SSE4_1_PEXTRD, Sse4_1.fp_SSE4_1_PEXTRACTPS, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse4_1.fp_SSE4_1_PINSRB, Sse4_1.fp_SSE4_1_INSERTPS, Sse4_1.fp_SSE4_1_PINSRD, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse4_1.fp_SSE4_1_DPPS, Sse4_1.fp_SSE4_1_DPPD, Sse4_1.fp_SSE4_1_MPSADBW, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse4_2.fp_SSE4_2_PCMPESTRM, Sse4_2.fp_SSE4_2_PCMPESTRI, Sse4_2.fp_SSE4_2_PCMPISTRM, Sse4_2.fp_SSE4_2_PCMPISTRI);
        init32(insttable_3byteF20F38_32,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, Sse4_2.fp_SSE4_2_POPCNT_32, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse4_2.fp_SSE4_2_CRC32_Gy_Eb, Sse4_2.fp_SSE4_2_CRC32_Gy_Ev);
        init32(insttable_3byteF20F38_16,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, Sse4_2.fp_SSE4_2_POPCNT_16, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
                Sse4_2.fp_SSE4_2_CRC32_Gy_Eb_16, Sse4_2.fp_SSE4_2_CRC32_Gy_Ev_16);
        init32(insttable_G1EbIb, Bin_arith.fp_ADD_EbIb, Logic_arith.fp_OR_EbIb, Bin_arith.fp_ADC_EbIb, Bin_arith.fp_SBB_EbIb, Logic_arith.fp_AND_EbIb, Bin_arith.fp_SUB_EbIb, Logic_arith.fp_XOR_EbIb, Bin_arith.fp_CMP_EbIb);
        init32(insttable_G1EbIb_ext, Bin_arith.fp_ADD_EbIb_ext, Logic_arith.fp_OR_EbIb_ext, Bin_arith.fp_ADC_EbIb_ext, Bin_arith.fp_SBB_EbIb_ext, Logic_arith.fp_AND_EbIb_ext, Bin_arith.fp_SUB_EbIb_ext, Logic_arith.fp_XOR_EbIb_ext, Bin_arith.fp_CMP_EbIb_ext);
        init32(insttable_G1EwIx, Bin_arith.fp_ADD_EwIx, Logic_arith.fp_OR_EwIx, Bin_arith.fp_ADC_EwIx, Bin_arith.fp_SBB_EwIx, Logic_arith.fp_AND_EwIx, Bin_arith.fp_SUB_EwIx, Logic_arith.fp_XOR_EwIx, Bin_arith.fp_CMP_EwIx);
        init32(insttable_G1EwIx_ext, Bin_arith.fp_ADD_EwIx_ext, Logic_arith.fp_OR_EwIx_ext, Bin_arith.fp_ADC_EwIx_ext, Bin_arith.fp_SBB_EwIx_ext, Logic_arith.fp_AND_EwIx_ext, Bin_arith.fp_SUB_EwIx_ext, Logic_arith.fp_XOR_EwIx_ext, Bin_arith.fp_CMP_EwIx_ext);
        init32(insttable_G1EdIx, Bin_arith.fp_ADD_EdIx, Logic_arith.fp_OR_EdIx, Bin_arith.fp_ADC_EdIx, Bin_arith.fp_SBB_EdIx, Logic_arith.fp_AND_EdIx, Bin_arith.fp_SUB_EdIx, Logic_arith.fp_XOR_EdIx, Bin_arith.fp_CMP_EdIx);
        init32(insttable_G1EdIx_ext, Bin_arith.fp_ADD_EdIx_ext, Logic_arith.fp_OR_EdIx_ext, Bin_arith.fp_ADC_EdIx_ext, Bin_arith.fp_SBB_EdIx_ext, Logic_arith.fp_AND_EdIx_ext, Bin_arith.fp_SUB_EdIx_ext, Logic_arith.fp_XOR_EdIx_ext, Bin_arith.fp_CMP_EdIx_ext);
        init32(insttable_G2Eb, Shift_rotate.fp_ROL_Eb, Shift_rotate.fp_ROR_Eb, Shift_rotate.fp_RCL_Eb, Shift_rotate.fp_RCR_Eb, Shift_rotate.fp_SHL_Eb, Shift_rotate.fp_SHR_Eb, Shift_rotate.fp_SHL_Eb, Shift_rotate.fp_SAR_Eb);
        init32(insttable_G2Eb_ext, Shift_rotate.fp_ROL_Eb_ext, Shift_rotate.fp_ROR_Eb_ext, Shift_rotate.fp_RCL_Eb_ext, Shift_rotate.fp_RCR_Eb_ext, Shift_rotate.fp_SHL_Eb_ext, Shift_rotate.fp_SHR_Eb_ext, Shift_rotate.fp_SHL_Eb_ext, Shift_rotate.fp_SAR_Eb_ext);
        init32(insttable_G2Ew, Shift_rotate.fp_ROL_Ew, Shift_rotate.fp_ROR_Ew, Shift_rotate.fp_RCL_Ew, Shift_rotate.fp_RCR_Ew, Shift_rotate.fp_SHL_Ew, Shift_rotate.fp_SHR_Ew, Shift_rotate.fp_SHL_Ew, Shift_rotate.fp_SAR_Ew);
        init32(insttable_G2Ew_ext, Shift_rotate.fp_ROL_Ew_ext, Shift_rotate.fp_ROR_Ew_ext, Shift_rotate.fp_RCL_Ew_ext, Shift_rotate.fp_RCR_Ew_ext, Shift_rotate.fp_SHL_Ew_ext, Shift_rotate.fp_SHR_Ew_ext, Shift_rotate.fp_SHL_Ew_ext, Shift_rotate.fp_SAR_Ew_ext);
        init32(insttable_G2Ed, Shift_rotate.fp_ROL_Ed, Shift_rotate.fp_ROR_Ed, Shift_rotate.fp_RCL_Ed, Shift_rotate.fp_RCR_Ed, Shift_rotate.fp_SHL_Ed, Shift_rotate.fp_SHR_Ed, Shift_rotate.fp_SHL_Ed, Shift_rotate.fp_SAR_Ed);
        init32(insttable_G2Ed_ext, Shift_rotate.fp_ROL_Ed_ext, Shift_rotate.fp_ROR_Ed_ext, Shift_rotate.fp_RCL_Ed_ext, Shift_rotate.fp_RCR_Ed_ext, Shift_rotate.fp_SHL_Ed_ext, Shift_rotate.fp_SHR_Ed_ext, Shift_rotate.fp_SHL_Ed_ext, Shift_rotate.fp_SAR_Ed_ext);
        init32(insttable_G2EbCL, Shift_rotate.fp_ROL_EbCL, Shift_rotate.fp_ROR_EbCL, Shift_rotate.fp_RCL_EbCL, Shift_rotate.fp_RCR_EbCL, Shift_rotate.fp_SHL_EbCL, Shift_rotate.fp_SHR_EbCL, Shift_rotate.fp_SHL_EbCL, Shift_rotate.fp_SAR_EbCL);
        init32(insttable_G2EbCL_ext, Shift_rotate.fp_ROL_EbCL_ext, Shift_rotate.fp_ROR_EbCL_ext, Shift_rotate.fp_RCL_EbCL_ext, Shift_rotate.fp_RCR_EbCL_ext, Shift_rotate.fp_SHL_EbCL_ext, Shift_rotate.fp_SHR_EbCL_ext, Shift_rotate.fp_SHL_EbCL_ext, Shift_rotate.fp_SAR_EbCL_ext);
        init32(insttable_G2EwCL, Shift_rotate.fp_ROL_EwCL, Shift_rotate.fp_ROR_EwCL, Shift_rotate.fp_RCL_EwCL, Shift_rotate.fp_RCR_EwCL, Shift_rotate.fp_SHL_EwCL, Shift_rotate.fp_SHR_EwCL, Shift_rotate.fp_SHL_EwCL, Shift_rotate.fp_SAR_EwCL);
        init32(insttable_G2EwCL_ext, Shift_rotate.fp_ROL_EwCL_ext, Shift_rotate.fp_ROR_EwCL_ext, Shift_rotate.fp_RCL_EwCL_ext, Shift_rotate.fp_RCR_EwCL_ext, Shift_rotate.fp_SHL_EwCL_ext, Shift_rotate.fp_SHR_EwCL_ext, Shift_rotate.fp_SHL_EwCL_ext, Shift_rotate.fp_SAR_EwCL_ext);
        init32(insttable_G2EdCL, Shift_rotate.fp_ROL_EdCL, Shift_rotate.fp_ROR_EdCL, Shift_rotate.fp_RCL_EdCL, Shift_rotate.fp_RCR_EdCL, Shift_rotate.fp_SHL_EdCL, Shift_rotate.fp_SHR_EdCL, Shift_rotate.fp_SHL_EdCL, Shift_rotate.fp_SAR_EdCL);
        init32(insttable_G2EdCL_ext, Shift_rotate.fp_ROL_EdCL_ext, Shift_rotate.fp_ROR_EdCL_ext, Shift_rotate.fp_RCL_EdCL_ext, Shift_rotate.fp_RCR_EdCL_ext, Shift_rotate.fp_SHL_EdCL_ext, Shift_rotate.fp_SHR_EdCL_ext, Shift_rotate.fp_SHL_EdCL_ext, Shift_rotate.fp_SAR_EdCL_ext);
        init32(insttable_G3Eb, Bit_byte.fp_TEST_EbIb, Bit_byte.fp_TEST_EbIb, Logic_arith.fp_NOT_Eb, Bin_arith.fp_NEG_Eb, Bin_arith.fp_MUL_ALEb, Bin_arith.fp_IMUL_ALEb, Bin_arith.fp_DIV_ALEb, Bin_arith.fp_IDIV_ALEb);
        init32(insttable_G3Ew, Bit_byte.fp_TEST_EwIw, Bit_byte.fp_TEST_EwIw, Logic_arith.fp_NOT_Ew, Bin_arith.fp_NEG_Ew, Bin_arith.fp_MUL_AXEw, Bin_arith.fp_IMUL_AXEw, Bin_arith.fp_DIV_AXEw, Bin_arith.fp_IDIV_AXEw);
        init32(insttable_G3Ed, Bit_byte.fp_TEST_EdId, Bit_byte.fp_TEST_EdId, Logic_arith.fp_NOT_Ed, Bin_arith.fp_NEG_Ed, Bin_arith.fp_MUL_EAXEd, Bin_arith.fp_IMUL_EAXEd, Bin_arith.fp_DIV_EAXEd, Bin_arith.fp_IDIV_EAXEd);
        init32(insttable_G4, Bin_arith.fp_INC_Eb, Bin_arith.fp_DEC_Eb, fp_undef_op2, fp_undef_op2, fp_undef_op2, fp_undef_op2, fp_undef_op2, fp_undef_op2);
        init32(insttable_G5Ew, Bin_arith.fp_INC_Ew, Bin_arith.fp_DEC_Ew, Ctrl_trans.fp_CALL_Ew, Ctrl_trans.fp_CALL16_Ep, Ctrl_trans.fp_JMP_Ew, Ctrl_trans.fp_JMP16_Ep, Data_trans.fp_PUSH_Ew, fp_undef_op2);
        init32(insttable_G5Ed, Bin_arith.fp_INC_Ed, Bin_arith.fp_DEC_Ed, Ctrl_trans.fp_CALL_Ed, Ctrl_trans.fp_CALL32_Ep, Ctrl_trans.fp_JMP_Ed, Ctrl_trans.fp_JMP32_Ep, Data_trans.fp_PUSH_Ed, fp_undef_op2);
        init32(insttable_G6, System_inst.fp_SLDT_Ew, System_inst.fp_STR_Ew, System_inst.fp_LLDT_Ew, System_inst.fp_LTR_Ew, System_inst.fp_VERR_Ew, System_inst.fp_VERW_Ew, fp_undef_op2, fp_undef_op2);
        init32(insttable_G7, System_inst.fp_SGDT_Ms, System_inst.fp_SIDT_Ms, System_inst.fp_LGDT_Ms, System_inst.fp_LIDT_Ms, System_inst.fp_SMSW_Ew, fp_undef_op2, System_inst.fp_LMSW_Ew, System_inst.fp_INVLPG);
        init32(insttable_G8EwIb, fp_undef_op2, fp_undef_op2, fp_undef_op2, fp_undef_op2, Bit_byte.fp_BT_EwIb, Bit_byte.fp_BTS_EwIb, Bit_byte.fp_BTR_EwIb, Bit_byte.fp_BTC_EwIb);
        init32(insttable_G8EdIb, fp_undef_op2, fp_undef_op2, fp_undef_op2, fp_undef_op2, Bit_byte.fp_BT_EdIb, Bit_byte.fp_BTS_EdIb, Bit_byte.fp_BTR_EdIb, Bit_byte.fp_BTC_EdIb);
        init32(insttable_G9, fp_undef_op2, Data_trans.fp_CMPXCHG8B, fp_undef_op2, fp_undef_op2, fp_undef_op2, fp_undef_op2, fp_undef_op2, fp_undef_op2);
    }

    /**
     * UNDEF OP
     */
    public static void undef_op() {
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }

    public static void undef_op2(int v) {
        Exception.exception(Exception_h.UD_EXCEPTION, 0);
    }
}

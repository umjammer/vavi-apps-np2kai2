// ported from np2kai: generic/unasmdef.tbl

package vavi.apps.np2kai2.generic;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * unasmdef.tbl
 */
@SuppressWarnings("unused")
public final class Unasmdef_tbl {

    private Unasmdef_tbl() {}

    public static final int UAFLAG_D = 0;
    public static final int UAFLAG_OPE = 1;
    public static final int UAFLAG_ADDR = 2;
    public static final int UAFLAG_8BIT = 3;
    public static final int UAFLAG_REP = 8;
    public static final int UAFLAG_SOR = 10;
    public static final int UAFLAG_RL = 1;
    public static final int UAFLAG_RNE = 2;
    public static final int UAFLAG_RE = 3;
    public static final int UAFLAG_REPMASK = 3;
    public static final int UAFLAG_ES = 1;
    public static final int UAFLAG_CS = 2;
    public static final int UAFLAG_SS = 3;
    public static final int UAFLAG_DS = 4;
    public static final int UAFLAG_FS = 5;
    public static final int UAFLAG_GS = 6;
    public static final int UAFLAG_SOMASK = 7;
    public static final int OPF_SOR = 0;
    public static final int OPF_REP = 1;
    public static final int OPF_OPE = 2;
    public static final int OPF_ADDR = 3;
    public static final int OPF_286 = 4;
    public static final int OPF_OP3 = 5;
    public static final int OPF_FPU = 6;
    public static final int OP_CL = 1;
    public static final int OP_1 = 2;
    public static final int OP_I8 = 3;
    public static final int OP_IS8 = 4;
    public static final int OP_I16 = 5;
    public static final int OP_IMM = 6;
    public static final int OP_EA = 7;
    public static final int OP_PEA = 8;
    public static final int OP_REG = 9;
    public static final int OP_SEG = 10;
    public static final int OP_MEM = 11;
    public static final int OP_AX = 12;
    public static final int OP_DX = 13;
    public static final int OP_MR = 14;
    public static final int OP1_32 = 15;
    public static final int OP1_3 = 16;
    public static final int OP1_STR = 17;
    public static final int OP1_JCXZ = 18;
    public static final int OP1_SHORT = 19;
    public static final int OP1_NEAR = 20;
    public static final int OP1_FAR = 21;
    public static final int OP1_I10 = 22;
    public static final int OP1_SOR = 23;
    public static final int OP1_FEA = 24;
    public static final int OP1_REx = 25;
    public static final int OP1_ExR = 26;
    public static final int OP1_E2 = 27;
    public static final int OP1_E4 = 28;
    public static final int OP1_E8 = 29;
    public static final int OP1_ET = 30;
    public static final int OP1_ST = 31;
    public static final int OP1_ST1 = 32;
    public static final int OP1_ST2 = 33;
    public static final int OE_MX0 = 34;
    public static final int OE_MX1 = 35;
}

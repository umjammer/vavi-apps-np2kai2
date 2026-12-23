// ported from np2kai: i386c/ia32/cpu.h

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.struct.FPU_PTR;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cpu.h
 */
@SuppressWarnings("unused")
public final class Cpu_h {

    private Cpu_h() {}

    public static final int CPU_EAX_INDEX = 0;
    public static final int CPU_ECX_INDEX = 1;
    public static final int CPU_EDX_INDEX = 2;
    public static final int CPU_EBX_INDEX = 3;
    public static final int CPU_ESP_INDEX = 4;
    public static final int CPU_EBP_INDEX = 5;
    public static final int CPU_ESI_INDEX = 6;
    public static final int CPU_EDI_INDEX = 7;
    public static final int CPU_REG_NUM = 8;
    public static final int CPU_ES_INDEX = 0;
    public static final int CPU_CS_INDEX = 1;
    public static final int CPU_SS_INDEX = 2;
    public static final int CPU_DS_INDEX = 3;
    public static final int CPU_SEGREG286_NUM = 4;
    public static final int CPU_FS_INDEX = 4;
    public static final int CPU_GS_INDEX = 5;
    public static final int CPU_SEGREG_NUM = 6;
    public static final int CPU_TEST_REG_NUM = 8;
    public static final int CPU_DEBUG_REG_NUM = 8;
    public static final int CPU_DEBUG_REG_INDEX_NUM = 4;
    public static final int MAX_PREFIX = 8;
    public static final int FPU_REG_NUM = 8;
    public static final int XMM_REG_NUM = 8;
    public static final int TAG_Valid = 0;
    public static final int TAG_Zero = 1;
    public static final int TAG_Weird = 2;
    public static final int TAG_Empty = 3;
    public static final int ROUND_Nearest = 0;
    public static final int ROUND_Down = 1;
    public static final int ROUND_Up = 2;
    public static final int ROUND_Chop = 3;

    public static int REG80_op_assign(int this_, int arg0) {
        return this_;
    }

    public static void REG80_REG80(int this_) {
    }

    public static int REG80_REG80_new(int this_) {
        REG80_REG80(this_);
        return this_;
    }

    public static void FPU_PTR_FPU_PTR_2(int this_) {
    }

    public static int FPU_PTR_FPU_PTR_2_new(int this_) {
        FPU_PTR_FPU_PTR_2(this_);
        return this_;
    }

    public static void FPU_PTR_FPU_PTR(int this_, int arg0) {
        st16(this_ + FPU_PTR.seg, ldu16(arg0 + FPU_PTR.seg));
        st16(this_ + FPU_PTR.pad, ldu16(arg0 + FPU_PTR.pad));
        st32(this_ + FPU_PTR.offset, ld32(arg0 + FPU_PTR.offset));
    }

    public static int FPU_PTR_FPU_PTR_new(int this_, int arg0) {
        FPU_PTR_FPU_PTR(this_, arg0);
        return this_;
    }

    public static int FPU_PTR_op_assign(int this_, int arg0) {
        st16(this_ + FPU_PTR.seg, ldu16(arg0 + FPU_PTR.seg));
        st16(this_ + FPU_PTR.pad, ldu16(arg0 + FPU_PTR.pad));
        st32(this_ + FPU_PTR.offset, ld32(arg0 + FPU_PTR.offset));
        return this_;
    }

    public static int FP_REG_op_assign(int this_, int arg0) {
        return this_;
    }

    public static void FP_REG_FP_REG(int this_) {
    }

    public static int FP_REG_FP_REG_new(int this_) {
        FP_REG_FP_REG(this_);
        return this_;
    }
}

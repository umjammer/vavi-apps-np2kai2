// ported from np2kai: i386c/ia32/instructions/fpu/softfloat3/softfloat_raiseFlags.c

package vavi.apps.np2kai2.i386c.ia32.instructions.fpu.softfloat3;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * softfloat_raiseFlags.c
 */
@SuppressWarnings("unused")
public final class Softfloat_raiseFlags {

    private Softfloat_raiseFlags() {}

    /**
     * | Raises the exceptions specified by `flags'.  Floating-point traps can be
     * | defined here if desired.  It is currently not possible for such a trap
     * | to substitute a result value.  If traps are not implemented, this routine
     * | should be simply `softfloat_exceptionFlags |= flags;'.
     */
    public static void softfloat_raiseFlags(int flags) {
        Softfloat_state.softfloat_exceptionFlags |= flags;
    }
}

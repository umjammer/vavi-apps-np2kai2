// ported from np2kai: i386c/ia32/task.h

package vavi.apps.np2kai2.i386c.ia32;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * task.h
 */
@SuppressWarnings("unused")
public final class Task_h {

    private Task_h() {}

    public static final int TASK_SWITCH_JMP = 0;
    public static final int TASK_SWITCH_CALL = 1;
    public static final int TASK_SWITCH_IRET = 2;
    public static final int TASK_SWITCH_INTR = 3;
}

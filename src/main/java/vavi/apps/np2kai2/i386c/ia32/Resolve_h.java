// ported from np2kai: i386c/ia32/resolve.h

package vavi.apps.np2kai2.i386c.ia32;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.CPU_INST;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * resolve.h
 */
@SuppressWarnings("unused")
public final class Resolve_h {

    private Resolve_h() {}

    public static int calc_ea_dst(int op) {
        if (ldu8(Ia32.i386core + I386CORE.s + I386STAT.cpu_inst + CPU_INST.as_32) == 0) {
            return Fn.I_(ld32(Resolve.calc_ea_dst_tbl + op * 4)).call() & 0xffff;
        }
        return Fn.I_(ld32(Resolve.calc_ea32_dst_tbl + op * 4)).call();
    }
}

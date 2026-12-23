// ported from np2kai: sdl/timemng.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct._SYSTIME;
import vavi.apps.np2kai2.struct.timeval;
import vavi.apps.np2kai2.struct.tm;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * timemng.c
 */
@SuppressWarnings("unused")
public final class Timemng {

    private Timemng() {}

    public static int timemng_gettime(int systime) {
        final int fp = enter(16);
        final int microtime = fp + 0;
        int macrotime = 0;
        Libc.gettimeofday(microtime, 0);
        macrotime = Libc.localtime(microtime + timeval.tv_sec);
        if (macrotime != 0) {
            st16(systime + _SYSTIME.year, ld32(macrotime + tm.tm_year) + 1900 & 0xffff);
            st16(systime + _SYSTIME.month, ld32(macrotime + tm.tm_mon) + 1 & 0xffff);
            st16(systime + _SYSTIME.week, ld32(macrotime + tm.tm_wday) & 0xffff);
            st16(systime + _SYSTIME.day, ld32(macrotime + tm.tm_mday) & 0xffff);
            st16(systime + _SYSTIME.hour, ld32(macrotime + tm.tm_hour) & 0xffff);
            st16(systime + _SYSTIME.minute, ld32(macrotime + tm.tm_min) & 0xffff);
            st16(systime + _SYSTIME.second, ld32(macrotime + tm.tm_sec) & 0xffff);
            st16(systime + _SYSTIME.milli, ld32(microtime + timeval.tv_usec) / 1000 & 0xffff);
            leave(fp + 16);
            return Common_h.SUCCESS;
        } else {
            leave(fp + 16);
            return Common_h.FAILURE;
        }
    }
}

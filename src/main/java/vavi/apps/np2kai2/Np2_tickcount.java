// ported from np2kai: np2_tickcount.c

package vavi.apps.np2kai2;

import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.struct.LARGE_INTEGER;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * np2_tickcount.c
 */
@SuppressWarnings("unused")
public final class Np2_tickcount {

    private Np2_tickcount() {}

    public static long initcount;

    public static long NP2_TickCount_GetCount() {
        return Sdl.SDL_GetTicks() & 0xffffffffL;
    }

    public static long NP2_TickCount_GetFrequency() {
        return 100000000L;
    }

    public static void NP2_TickCount_Initialize() {
        initcount = NP2_TickCount_GetCount();
    }

    public static long NP2_TickCount_GetCountFromInit() {
        return NP2_TickCount_GetCount() - initcount;
    }

    public static int QueryPerformanceCounter(int count) {
        final int fp = enter(16);
        final int icount_p = fp + 0;
        st64(icount_p, NP2_TickCount_GetCount());
        st64(count, ld64(icount_p));
        return leave(fp + 16, 1 == 1 ? 1 : 0);
    }

    public static int QueryPerformanceFrequency(int freq) {
        final int fp = enter(16);
        final int ifreq_p = fp + 0;
        st64(ifreq_p, NP2_TickCount_GetFrequency());
        st64(freq, ld64(ifreq_p));
        return leave(fp + 16, 1 == 1 ? 1 : 0);
    }

    /**
     * Cross-platform stand-ins for the Windows tickcounter API used by HAXM.
     */
    public static int GetTickCounterMode() {
        return 3;
    }

    public static int GetTickCounter_Clock(int ret_) {
        final int fp = enter(16);
        final int li = fp + 0;
        final int v_p = fp + 8;
        st64(v_p, NP2_TickCount_GetCount());
        st64(li, ld64(v_p));
        copy(ret_, li, LARGE_INTEGER.SIZEOF);
        leave(fp + 16);
        return ret_;
    }

    public static int GetTickCounter_ClockPerSec(int ret_) {
        final int fp = enter(16);
        final int li = fp + 0;
        final int v_p = fp + 8;
        st64(v_p, NP2_TickCount_GetFrequency());
        st64(li, ld64(v_p));
        copy(ret_, li, LARGE_INTEGER.SIZEOF);
        leave(fp + 16);
        return ret_;
    }
}

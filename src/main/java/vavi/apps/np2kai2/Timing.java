// ported from np2kai: timing.c

package vavi.apps.np2kai2;

import vavi.apps.np2kai2.fdd.Fdd_mtr;
import vavi.apps.np2kai2.rt.Sdl;
import vavi.apps.np2kai2.struct.TIMING;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * timing.c
 */
@SuppressWarnings("unused")
public final class Timing {

    private Timing() {}

    public static final int timing = alloc(TIMING.SIZEOF, 4);
    public static int timimg_speed = 100;

    public static void timing_reset() {
        st32(timing + TIMING.tick, Sdl.SDL_GetTicks());
        st32(timing + TIMING.cnt, 0);
        st32(timing + TIMING.fraction, 0);
    }

    public static void timing_setrate(int lines, int crthz) {
        st32(timing + TIMING.msstep, Integer.divideUnsigned(Integer.divideUnsigned(crthz << 16 - 3, lines), 1000 >> 3));
    }

    public static void timing_setcount(int value) {
        st32(timing + TIMING.cnt, value);
    }

    public static void timing_setspeed(int value) {
        timimg_speed = value;
    }

    public static int timing_getmsstep() {
        return ld32(timing + TIMING.msstep);
    }

    public static int timing_getcount() {
        int ticknow = 0;
        int span = 0;
        int fraction = 0;
        ticknow = Sdl.SDL_GetTicks();
        span = ticknow - ld32(timing + TIMING.tick);
        span = Integer.divideUnsigned(span * timimg_speed, 128);
        if (span != 0) {
            st32(timing + TIMING.tick, ticknow);
            Fdd_mtr.fddmtr_callback(ticknow);
            if (Integer.compareUnsigned(span, 1000) >= 0) {
                span = 1000;
            }
            fraction = ld32(timing + TIMING.fraction) + span * ld32(timing + TIMING.msstep);
            st32(timing + TIMING.cnt, ld32(timing + TIMING.cnt) + (fraction >>> 16));
            st32(timing + TIMING.fraction, fraction & (1 << 16) - 1);
        }
        return ld32(timing + TIMING.cnt);
    }

    public static int timing_getcount_baseclock() {
        int ticknow = 0;
        int span = 0;
        int fraction = 0;
        int ret = 0;
        ticknow = Sdl.SDL_GetTicks();
        span = ticknow - ld32(timing + TIMING.tick);
        span = Integer.divideUnsigned(span * timimg_speed, 128);
        if (span != 0) {
            if (Integer.compareUnsigned(span, 1000) >= 0) {
                span = 1000;
            }
            fraction = ld32(timing + TIMING.fraction) + span * ld32(timing + TIMING.msstep);
            ret = ld32(timing + TIMING.cnt) + (fraction >>> 16);
        }
        return ret;
    }

    public static int timing_getcount_raw() {
        int ticknow = 0;
        int span = 0;
        int fraction = 0;
        ticknow = Sdl.SDL_GetTicks();
        span = ticknow - ld32(timing + TIMING.tick);
        span = Integer.divideUnsigned(span * timimg_speed, 128);
        if (Integer.compareUnsigned(span, 1000) >= 0) {
            span = 1000;
        }
        fraction = ld32(timing + TIMING.fraction) + span * ld32(timing + TIMING.msstep);
        return (ld32(timing + TIMING.cnt) << 16) + fraction;
    }
}

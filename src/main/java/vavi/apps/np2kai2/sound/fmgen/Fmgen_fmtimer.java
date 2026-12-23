// ported from np2kai: sound/fmgen/fmgen_fmtimer.cpp

package vavi.apps.np2kai2.sound.fmgen;

import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.struct.Timer;
import vavi.apps.np2kai2.struct.TimerData;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * fmgen_fmtimer.cpp
 */
@SuppressWarnings("unused")
public final class Fmgen_fmtimer {

    private Fmgen_fmtimer() {}

    /**
     * タイマー制御
     */
    public static void FM_Timer_SetTimerControl(int this_, int data) {
        int tmp = ldu8(this_ + Timer.regtc) ^ data;
        st8(this_ + Timer.regtc, data & 0xff);
        if ((data & 0x10) != 0) {
            Fn.V_II(ld32(ld32(this_) + 4)).call(this_, 1);
        }
        if ((data & 0x20) != 0) {
            Fn.V_II(ld32(ld32(this_) + 4)).call(this_, 2);
        }
        if ((tmp & 0x01) != 0) {
            st32(this_ + Timer.timera_count, (data & 1) != 0 ? ld32(this_ + Timer.timera) : 0);
        }
        if ((tmp & 0x02) != 0) {
            st32(this_ + Timer.timerb_count, (data & 2) != 0 ? ld32(this_ + Timer.timerb) : 0);
        }
    }

    /**
     * タイマーA 周期設定
     */
    public static void FM_Timer_SetTimerA(int this_, int addr, int data) {
        int tmp = 0;
        st8(this_ + Timer.regta + (addr & 1), data & 0xff);
        tmp = (ldu8(this_ + Timer.regta) << 2) + (ldu8(this_ + Timer.regta + 1) & 3);
        st32(this_ + Timer.timera, (1024 - tmp) * ld32(this_ + Timer.timer_step));
    }

    /**
     * タイマーB 周期設定
     */
    public static void FM_Timer_SetTimerB(int this_, int data) {
        st32(this_ + Timer.timerb, (256 - data) * ld32(this_ + Timer.timer_step));
    }

    /**
     * タイマー時間処理
     */
    public static int FM_Timer_Count(int this_, int us) {
        int event = 0;
        if (ld32(this_ + Timer.timera_count) != 0) {
            st32(this_ + Timer.timera_count, ld32(this_ + Timer.timera_count) - (us << 16));
            if (ld32(this_ + Timer.timera_count) <= 0) {
                event = 1;
                Fn.V_I(ld32(ld32(this_) + 8)).call(this_);
                // pic_setirq((OPNA)this->s.irq);
                while (ld32(this_ + Timer.timera_count) <= 0) {
                    st32(this_ + Timer.timera_count, ld32(this_ + Timer.timera_count) + ld32(this_ + Timer.timera));
                }
                if ((ldu8(this_ + Timer.regtc) & 4) != 0) {
                    Fn.V_II(ld32(ld32(this_) + 0)).call(this_, 1);
                }
            }
        }
        if (ld32(this_ + Timer.timerb_count) != 0) {
            st32(this_ + Timer.timerb_count, ld32(this_ + Timer.timerb_count) - (us << 12));
            if (ld32(this_ + Timer.timerb_count) <= 0) {
                event = 1;
                while (ld32(this_ + Timer.timerb_count) <= 0) {
                    st32(this_ + Timer.timerb_count, ld32(this_ + Timer.timerb_count) + ld32(this_ + Timer.timerb));
                }
                if ((ldu8(this_ + Timer.regtc) & 8) != 0) {
                    Fn.V_II(ld32(ld32(this_) + 0)).call(this_, 2);
                }
            }
        }
        return event;
    }

    /**
     * 次にタイマーが発生するまでの時間を求める
     */
    public static int FM_Timer_GetNextEvent(int this_) {
        final int fp = enter(16);
        final int ta_p = fp + 0;
        st32(ta_p, (ld32(this_ + Timer.timera_count) + 0xffff >> 16) - 1);
        final int tb_p = fp + 4;
        st32(tb_p, (ld32(this_ + Timer.timerb_count) + 0xfff >> 12) - 1);
        return leave(fp + 16, ld32(Integer.compareUnsigned(ld32(ta_p), ld32(tb_p)) < 0 ? ta_p : tb_p) + 1);
    }

    public static void FM_Timer_DataSave(int this_, int data) {
        st8(data + TimerData.status, ldu8(this_ + Timer.status));
        st8(data + TimerData.regtc, ldu8(this_ + Timer.regtc));
        st8(data + TimerData.regta, ldu8(this_ + Timer.regta));
        st8(data + TimerData.regta + 1, ldu8(this_ + Timer.regta + 1));
        st32(data + TimerData.timera, ld32(this_ + Timer.timera));
        st32(data + TimerData.timera_count, ld32(this_ + Timer.timera_count));
        st32(data + TimerData.timerb, ld32(this_ + Timer.timerb));
        st32(data + TimerData.timerb_count, ld32(this_ + Timer.timerb_count));
        st32(data + TimerData.timer_step, ld32(this_ + Timer.timer_step));
    }

    public static void FM_Timer_DataLoad(int this_, int data) {
        st8(this_ + Timer.status, ldu8(data + TimerData.status));
        st8(this_ + Timer.regtc, ldu8(data + TimerData.regtc));
        st8(this_ + Timer.regta, ldu8(data + TimerData.regta));
        st8(this_ + Timer.regta + 1, ldu8(data + TimerData.regta + 1));
        st32(this_ + Timer.timera, ld32(data + TimerData.timera));
        st32(this_ + Timer.timera_count, ld32(data + TimerData.timera_count));
        st32(this_ + Timer.timerb, ld32(data + TimerData.timerb));
        st32(this_ + Timer.timerb_count, ld32(data + TimerData.timerb_count));
        st32(this_ + Timer.timer_step, ld32(data + TimerData.timer_step));
    }

    /**
     * タイマー基準値設定
     */
    public static void FM_Timer_SetTimerBase(int this_, int clock) {
        st32(this_ + Timer.timer_step, (int) (1000000.0 * (double) 65536 / (double) (clock & 0xffffffffL)));
    }
}

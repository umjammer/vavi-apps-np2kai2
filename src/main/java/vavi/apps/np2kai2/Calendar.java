// ported from np2kai: calendar.c

package vavi.apps.np2kai2;

import vavi.apps.np2kai2.common.Parts;
import vavi.apps.np2kai2.sdl.Timemng;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct._CALENDAR;
import vavi.apps.np2kai2.struct._SYSTIME;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * calendar.c
 */
@SuppressWarnings("unused")
public final class Calendar {

    private Calendar() {}

    public static final int cal = alloc(_CALENDAR.SIZEOF, 4);
    public static final int days = alloc(12, 4);

    /** initial values of the static data */
    public static void init_() {
        init8(days, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31);
    }

    public static int isLeapYear(int year) {
        if (year % 400 == 0) {
            return 1;
        }
        if (year % 100 == 0) {
            return 0;
        }
        if (year % 4 == 0) {
            return 1;
        }
        return 0;
    }

    public static int daysInMonth(int year, int month) {
        if (month == 2 && isLeapYear(year) != 0) {
            return 29;
        }
        return ldu8(days + (month - 1));
    }

    public static long convertDateTimeToSeconds(int dt) {
        int y = 0;
        int m = 0;
        long total_seconds = 0;
        long total_days = 0L;
        for (y = 0; y < ldu16(dt + _SYSTIME.year); y++) {
            total_days += (long) (isLeapYear(y) != 0 ? 366 : 365);
        }
        for (m = 1; m < ldu16(dt + _SYSTIME.month); m++) {
            total_days += (long) daysInMonth(ldu16(dt + _SYSTIME.year), m);
        }
        total_days += (long) (ldu16(dt + _SYSTIME.day) - 1);
        total_seconds = total_days * 86400L;
        total_seconds += (long) ldu16(dt + _SYSTIME.hour) * 3600L;
        total_seconds += (long) ldu16(dt + _SYSTIME.minute) * 60L;
        total_seconds += (long) ldu16(dt + _SYSTIME.second);
        return total_seconds;
    }

    public static void convertSecondsToDateTime(long total_seconds, int dt) {
        long total_days = total_seconds / 86400L;
        long remaining_seconds = total_seconds % 86400L;
        // 時・分・秒の計算
        st16(dt + _SYSTIME.hour, (int) (remaining_seconds / 3600L) & 0xffff);
        remaining_seconds %= 3600L;
        st16(dt + _SYSTIME.minute, (int) (remaining_seconds / 60L) & 0xffff);
        st16(dt + _SYSTIME.second, (int) (remaining_seconds % 60L) & 0xffff);
        // 年の計算
        st16(dt + _SYSTIME.year, 0);
        while (true) {
            int days_in_year = isLeapYear(ldu16(dt + _SYSTIME.year)) != 0 ? 366 : 365;
            if (total_days >= (long) days_in_year) {
                total_days -= (long) days_in_year;
                st16(dt + _SYSTIME.year, ldu16(dt + _SYSTIME.year) + 1 & 0xffff);
            } else {
                break;
            }
        }
        // 月の計算
        st16(dt + _SYSTIME.month, 1);
        while (true) {
            int dim = daysInMonth(ldu16(dt + _SYSTIME.year), ldu16(dt + _SYSTIME.month));
            if (total_days >= (long) dim) {
                total_days -= (long) dim;
                st16(dt + _SYSTIME.month, ldu16(dt + _SYSTIME.month) + 1 & 0xffff);
            } else {
                break;
            }
        }
        // 日の計算（1日始まりに直す）
        st16(dt + _SYSTIME.day, (int) total_days + 1 & 0xffff);
    }

    public static void secinc(int dt) {
        int month = 0;
        int daylimit = 0;
        L1: {
            st16(dt + _SYSTIME.second, ldu16(dt + _SYSTIME.second) + 1 & 0xffff);
            if (ldu16(dt + _SYSTIME.second) < 60) {
                break L1;
            }
            st16(dt + _SYSTIME.second, 0);
            st16(dt + _SYSTIME.minute, ldu16(dt + _SYSTIME.minute) + 1 & 0xffff);
            if (ldu16(dt + _SYSTIME.minute) < 60) {
                break L1;
            }
            st16(dt + _SYSTIME.minute, 0);
            st16(dt + _SYSTIME.hour, ldu16(dt + _SYSTIME.hour) + 1 & 0xffff);
            if (ldu16(dt + _SYSTIME.hour) < 24) {
                break L1;
            }
            st16(dt + _SYSTIME.hour, 0);
            month = ldu16(dt + _SYSTIME.month) - 1;
            if (Integer.compareUnsigned(month, 12) < 0) {
                daylimit = ldu8(days + month);
                if (daylimit == 28 && (ldu16(dt + _SYSTIME.year) & 3) == 0) {
                    daylimit = daylimit + 1 & 0xffff;
                }
            } else {
                daylimit = 30;
            }
            st16(dt + _SYSTIME.week, (ldu16(dt + _SYSTIME.week) + 1) % 7);
            st16(dt + _SYSTIME.day, ldu16(dt + _SYSTIME.day) + 1 & 0xffff);
            if (ldu16(dt + _SYSTIME.day) <= daylimit) {
                break L1;
            }
            st16(dt + _SYSTIME.day, 1);
            st16(dt + _SYSTIME.month, ldu16(dt + _SYSTIME.month) + 1 & 0xffff);
            if (ldu16(dt + _SYSTIME.month) <= 12) {
                break L1;
            }
            st16(dt + _SYSTIME.month, 1);
            st16(dt + _SYSTIME.year, ldu16(dt + _SYSTIME.year) + 1 & 0xffff);
        }
        return;
    }

    public static void date2deg(int t, int bcd) {
        int year = 0;
        year = 1900 + Parts.AdjustBeforeDivision(ldu8(bcd));
        if (year < 1980) {
            year = year + 100 & 0xffff;
        }
        st16(t + _SYSTIME.year, year);
        st16(t + _SYSTIME.week, ldu8(bcd + 1) & 0x0f);
        st16(t + _SYSTIME.month, ldu8(bcd + 1) >> 4);
        st16(t + _SYSTIME.day, Parts.AdjustBeforeDivision(ldu8(bcd + 2)));
        st16(t + _SYSTIME.hour, Parts.AdjustBeforeDivision(ldu8(bcd + 3)));
        st16(t + _SYSTIME.minute, Parts.AdjustBeforeDivision(ldu8(bcd + 4)));
        st16(t + _SYSTIME.second, Parts.AdjustBeforeDivision(ldu8(bcd + 5)));
    }

    public static void date2bcd(int bcd, int t) {
        st8(bcd, Parts.AdjustAfterMultiply(ldu16(t + _SYSTIME.year) % 100));
        st8(bcd + 1, (ldu16(t + _SYSTIME.month) << 4) + ldu16(t + _SYSTIME.week) & 0xff);
        st8(bcd + 2, Parts.AdjustAfterMultiply(ldu16(t + _SYSTIME.day) & 0xff));
        st8(bcd + 3, Parts.AdjustAfterMultiply(ldu16(t + _SYSTIME.hour) & 0xff));
        st8(bcd + 4, Parts.AdjustAfterMultiply(ldu16(t + _SYSTIME.minute) & 0xff));
        st8(bcd + 5, Parts.AdjustAfterMultiply(ldu16(t + _SYSTIME.second) & 0xff));
    }

    public static long calctimediff(int time1, int time2) {
        return convertDateTimeToSeconds(time1) - convertDateTimeToSeconds(time2);
    }

    public static void addtimediff(int timebase, long totalseconds) {
        convertSecondsToDateTime(convertDateTimeToSeconds(timebase) + totalseconds, timebase);
    }

    public static void calendar_initialize() {
        Timemng.timemng_gettime(cal + _CALENDAR.dt);
        addtimediff(cal + _CALENDAR.dt, ld64(Pccore.np2cfg + NP2CFG.cal_vofs));
        // 仮想カレンダオフセット適用
        st32(cal + _CALENDAR.steps, 0);
        st32(cal + _CALENDAR.realchg, 1);
    }

    public static void calendar_inc() {
        st32(cal + _CALENDAR.realchg, 1);
        // 56.4Hzだから…
        st32(cal + _CALENDAR.steps, ld32(cal + _CALENDAR.steps) + 10);
        if (Integer.compareUnsigned(ld32(cal + _CALENDAR.steps), 564) < 0) {
            return;
        }
        st32(cal + _CALENDAR.steps, ld32(cal + _CALENDAR.steps) - 564);
        secinc(cal + _CALENDAR.dt);
    }

    public static void calendar_set(int bcd) {
        final int fp = enter(16);
        final int realc = fp + 0;
        date2deg(cal + _CALENDAR.dt, bcd);
        if (ldu8(Pccore.np2cfg + NP2CFG.calendar) == 0) {
            Timemng.timemng_gettime(realc);
            st64(Pccore.np2cfg + NP2CFG.cal_vofs, calctimediff(cal + _CALENDAR.dt, realc));
        }
        leave(fp + 16);
    }

    public static void calendar_getvir(int bcd) {
        date2bcd(bcd, cal + _CALENDAR.dt);
    }

    public static void calendar_getreal(int bcd) {
        Timemng.timemng_gettime(cal + _CALENDAR.realc);
        date2bcd(bcd, cal + _CALENDAR.realc);
    }

    public static void calendar_get(int bcd) {
        if (ldu8(Pccore.np2cfg + NP2CFG.calendar) == 0) {
            date2bcd(bcd, cal + _CALENDAR.dt);
        } else {
            if (ld32(cal + _CALENDAR.realchg) != 0) {
                st32(cal + _CALENDAR.realchg, 0);
                Timemng.timemng_gettime(cal + _CALENDAR.realc);
            }
            date2bcd(bcd, cal + _CALENDAR.realc);
        }
    }

    public static void calendar_getdt(int dt) {
        if (ldu8(Pccore.np2cfg + NP2CFG.calendar) == 0) {
            copy(dt, cal + _CALENDAR.dt, _SYSTIME.SIZEOF);
        } else {
            if (ld32(cal + _CALENDAR.realchg) != 0) {
                st32(cal + _CALENDAR.realchg, 0);
                Timemng.timemng_gettime(cal + _CALENDAR.realc);
            }
            copy(dt, cal + _CALENDAR.realc, _SYSTIME.SIZEOF);
        }
    }
}

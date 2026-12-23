// ported from np2kai: nevent.c

package vavi.apps.np2kai2;

import vavi.apps.np2kai2.i386c.ia32.Ia32;
import vavi.apps.np2kai2.rt.Fn;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.I386CORE;
import vavi.apps.np2kai2.struct.I386STAT;
import vavi.apps.np2kai2.struct.PCCORE;
import vavi.apps.np2kai2.struct.PCSTAT;
import vavi.apps.np2kai2.struct._NEVENT;
import vavi.apps.np2kai2.struct._NEVENTITEM;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * nevent.c
 */
@SuppressWarnings("unused")
public final class Nevent {

    private Nevent() {}

    public static final int g_nevent = alloc(_NEVENT.SIZEOF, 4);

    public static void nevent_allreset() {
        // すべてをリセット
        Libc.memset(g_nevent, 0, _NEVENT.SIZEOF);
    }

    public static void nevent_get1stevent() {
        // 最短のイベントのクロック数をセット
        if (ld32(g_nevent + _NEVENT.readyevents) != 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.baseclock, ld32(g_nevent + _NEVENT.item + ld32(g_nevent + _NEVENT.level) * _NEVENTITEM.SIZEOF + _NEVENTITEM.clock));
        } else {
            // イベントがない場合のクロック数をセット
            st32(Ia32.i386core + I386CORE.s + I386STAT.baseclock, Nevent_h.NEVENT_MAXCLOCK);
        }
        // カウンタへセット
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock));
    }

    public static void nevent_execute() {
        int nEvents = 0;
        int i = 0;
        int id = 0;
        int item = 0;
        nEvents = 0;
        for (i = 0; Integer.compareUnsigned(i, ld32(g_nevent + _NEVENT.waitevents)) < 0; i++) {
            id = ld32(g_nevent + _NEVENT.waitevent + i * 4);
            item = g_nevent + _NEVENT.item + id * _NEVENTITEM.SIZEOF;
            // コールバックの実行
            if (ld32(item + _NEVENTITEM.proc) != 0) {
                Fn.V_I(ld32(item + _NEVENTITEM.proc)).call(item);
                // 次回に持ち越しのイベントのチェック
                if ((ld32(item + _NEVENTITEM.flag) & Nevent_h.NEVENT_WAIT) != 0) {
                    st32(g_nevent + _NEVENT.waitevent + nEvents++ * 4, id);
                }
            } else {
                st32(item + _NEVENTITEM.flag, ld32(item + _NEVENTITEM.flag) & ~Nevent_h.NEVENT_WAIT);
            }
            st32(item + _NEVENTITEM.flag, ld32(item + _NEVENTITEM.flag) & ~Nevent_h.NEVENT_SETEVENT);
        }
        st32(g_nevent + _NEVENT.waitevents, nEvents);
    }

    public static void nevent_progress() {
        int nEvents = 0;
        int nextbase = 0;
        int i = 0;
        int id = 0;
        int item = 0;
        int fevtchk = 0;
        st32(Ia32.i386core + I386CORE.s + I386STAT.clock, ld32(Ia32.i386core + I386CORE.s + I386STAT.clock) + ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock));
        nEvents = 0;
        nextbase = Nevent_h.NEVENT_MAXCLOCK;
        for (i = 0; Integer.compareUnsigned(i, ld32(g_nevent + _NEVENT.readyevents)) < 0; i++) {
            id = ld32(g_nevent + _NEVENT.level + i * 4);
            item = g_nevent + _NEVENT.item + id * _NEVENTITEM.SIZEOF;
            st32(item + _NEVENTITEM.clock, ld32(item + _NEVENTITEM.clock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock));
            if (ld32(item + _NEVENTITEM.clock) > 0) {
                // イベント待ち中
                st32(g_nevent + _NEVENT.level + nEvents++ * 4, id);
                if (nextbase >= ld32(item + _NEVENTITEM.clock)) {
                    nextbase = ld32(item + _NEVENTITEM.clock);
                }
            } else {
                // イベント発生
                if ((ld32(item + _NEVENTITEM.flag) & (Nevent_h.NEVENT_SETEVENT | Nevent_h.NEVENT_WAIT)) == 0) {
                    st32(g_nevent + _NEVENT.waitevent + first(ld32(g_nevent + _NEVENT.waitevents), st32(g_nevent + _NEVENT.waitevents, ld32(g_nevent + _NEVENT.waitevents) + 1)) * 4, id);
                }
                st32(item + _NEVENTITEM.flag, ld32(item + _NEVENTITEM.flag) | Nevent_h.NEVENT_SETEVENT);
                st32(item + _NEVENTITEM.flag, ld32(item + _NEVENTITEM.flag) & ~Nevent_h.NEVENT_ENABLE);
            }
            fevtchk = fevtchk | (id == Nevent_h.NEVENT_FLAMES ? 1 : 0);
        }
        st32(g_nevent + _NEVENT.readyevents, nEvents);
        st32(Ia32.i386core + I386CORE.s + I386STAT.baseclock, nextbase);
        st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) + nextbase);
        nevent_execute();
        // NEVENT_FLAMESが消える問題に暫定対処
        if (fevtchk == 0) {
            // printf("NEVENT_FLAMES is missing!!¥n");
            st8(Pccore.pcstat + PCSTAT.screendispflag, 0);
        }
    }

    public static void nevent_changeclock(int oldclock, int newclock) {
        int i = 0;
        int id = 0;
        int item = 0;
        int baseClock = 0;
        int remClock = 0;
        if (oldclock != 0) {
            if (ld32(g_nevent + _NEVENT.readyevents) != 0) {
                // イベントのクロック数を修正
                for (i = 0; Integer.compareUnsigned(i, ld32(g_nevent + _NEVENT.readyevents)) < 0; i++) {
                    id = ld32(g_nevent + _NEVENT.level + i * 4);
                    item = g_nevent + _NEVENT.item + id * _NEVENTITEM.SIZEOF;
                    if (ld32(item + _NEVENTITEM.clock) > 0) {
                        long newClock = ((long) ld32(item + _NEVENTITEM.clock) * (newclock & 0xffffffffL) + (long) Integer.divideUnsigned(oldclock, 2)) / (oldclock & 0xffffffffL);
                        if (ld32(item + _NEVENTITEM.clock) > 0 && newClock <= 0L) {
                            newClock = 1L;
                        }
                        if (newClock > 2147483647L) {
                            newClock = 2147483647L;
                        }
                        st32(item + _NEVENTITEM.clock, (int) newClock);
                    }
                }
                // 自動調整のクロック変更のタイミングは CPU_BASECLOCK==CPU_REMCLOCK のタイミングになるように調整済み
                if (ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) == ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock)) {
                    st32(Ia32.i386core + I386CORE.s + I386STAT.baseclock, ld32(g_nevent + _NEVENT.item + ld32(g_nevent + _NEVENT.level) * _NEVENTITEM.SIZEOF + _NEVENTITEM.clock));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock));
                } else {
                    // I/O経由の場合はずれている場合あり。この場合はスケール
                    st32(Ia32.i386core + I386CORE.s + I386STAT.baseclock, (int) (((long) ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) * (newclock & 0xffffffffL) + (long) Integer.divideUnsigned(oldclock, 2)) / (oldclock & 0xffffffffL)));
                    st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, (int) (((long) ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) * (newclock & 0xffffffffL) + (long) Integer.divideUnsigned(oldclock, 2)) / (oldclock & 0xffffffffL)));
                }
            }
        }
    }

    public static void nevent_reset(int id) {
        int i = 0;
        // 現在進行してるイベントを検索
        for (i = 0; Integer.compareUnsigned(i, ld32(g_nevent + _NEVENT.readyevents)) < 0; i++) {
            if (ld32(g_nevent + _NEVENT.level + i * 4) == id) {
                break;
            }
        }
        // イベントは存在した？
        if (Integer.compareUnsigned(i, ld32(g_nevent + _NEVENT.readyevents)) < 0) {
            // 存在していたら削る
            st32(g_nevent + _NEVENT.readyevents, ld32(g_nevent + _NEVENT.readyevents) - 1);
            for (; Integer.compareUnsigned(i, ld32(g_nevent + _NEVENT.readyevents)) < 0; i++) {
                st32(g_nevent + _NEVENT.level + i * 4, ld32(g_nevent + _NEVENT.level + (i + 1) * 4));
            }
        }
    }

    public static void nevent_waitreset(int id) {
        int i = 0;
        // 現在進行してるイベントを検索
        for (i = 0; Integer.compareUnsigned(i, ld32(g_nevent + _NEVENT.waitevents)) < 0; i++) {
            if (ld32(g_nevent + _NEVENT.waitevent + i * 4) == id) {
                break;
            }
        }
        // イベントは存在した？
        if (Integer.compareUnsigned(i, ld32(g_nevent + _NEVENT.waitevents)) < 0) {
            // 存在していたら削る
            st32(g_nevent + _NEVENT.waitevents, ld32(g_nevent + _NEVENT.waitevents) - 1);
            for (; Integer.compareUnsigned(i, ld32(g_nevent + _NEVENT.waitevents)) < 0; i++) {
                st32(g_nevent + _NEVENT.waitevent + i * 4, ld32(g_nevent + _NEVENT.waitevent + (i + 1) * 4));
            }
        }
    }

    public static void nevent_set(int id, int eventclock, int proc, int absolute) {
        int clk = 0;
        int item = 0;
        int eventId = 0;
        int i = 0;
        // TRACEOUT(("event %d - %xclocks", id, eventclock));
        clk = ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock);
        item = g_nevent + _NEVENT.item + id * _NEVENTITEM.SIZEOF;
        st32(item + _NEVENTITEM.proc, proc);
        st32(item + _NEVENTITEM.flag, 0);
        if (absolute != 0) {
            st32(item + _NEVENTITEM.clock, eventclock + clk);
        } else {
            st32(item + _NEVENTITEM.clock, ld32(item + _NEVENTITEM.clock) + eventclock);
        }
        // イベントの削除
        nevent_reset(id);
        // イベントの挿入位置の検索
        for (eventId = 0; Integer.compareUnsigned(eventId, ld32(g_nevent + _NEVENT.readyevents)) < 0; eventId++) {
            if (ld32(item + _NEVENTITEM.clock) < ld32(g_nevent + _NEVENT.item + ld32(g_nevent + _NEVENT.level + eventId * 4) * _NEVENTITEM.SIZEOF + _NEVENTITEM.clock)) {
                break;
            }
        }
        // イベントの挿入
        for (i = ld32(g_nevent + _NEVENT.readyevents); Integer.compareUnsigned(i, eventId) > 0; i--) {
            st32(g_nevent + _NEVENT.level + i * 4, ld32(g_nevent + _NEVENT.level + (i - 1) * 4));
        }
        st32(g_nevent + _NEVENT.level + eventId * 4, id);
        st32(g_nevent + _NEVENT.readyevents, ld32(g_nevent + _NEVENT.readyevents) + 1);
        // もし最短イベントだったら...
        if (eventId == 0) {
            clk = ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(item + _NEVENTITEM.clock);
            st32(Ia32.i386core + I386CORE.s + I386STAT.baseclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - clk);
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) - clk);
        }
    }

    public static void nevent_setbyms(int id, int ms, int proc, int absolute) {
        long waittime = (long) Integer.divideUnsigned(ld32(Pccore.pccore + PCCORE.realclock), 1000) * (long) ms;
        if (Long.compareUnsigned(waittime, 2147483647 - ld32(Pccore.pccore + PCCORE.realclock) & 0xffffffffL) > 0) {
            nevent_set(id, 2147483647 - ld32(Pccore.pccore + PCCORE.realclock), proc, absolute);
        } else {
            nevent_set(id, (int) waittime, proc, absolute);
        }
    }

    public static int nevent_iswork(int id) {
        int i = 0;
        // 現在進行してるイベントを検索
        for (i = 0; Integer.compareUnsigned(i, ld32(g_nevent + _NEVENT.readyevents)) < 0; i++) {
            if (ld32(g_nevent + _NEVENT.level + i * 4) == id) {
                return 1 == 1 ? 1 : 0;
            }
        }
        return 1 == 0 ? 1 : 0;
    }

    public static void nevent_forceexecute(int id) {
        int item = 0;
        item = g_nevent + _NEVENT.item + id * _NEVENTITEM.SIZEOF;
        // コールバックの実行
        if (ld32(item + _NEVENTITEM.proc) != 0) {
            Fn.V_I(ld32(item + _NEVENTITEM.proc)).call(item);
        }
    }

    public static int nevent_getremain(int id) {
        int i = 0;
        // 現在進行してるイベントを検索
        for (i = 0; Integer.compareUnsigned(i, ld32(g_nevent + _NEVENT.readyevents)) < 0; i++) {
            if (ld32(g_nevent + _NEVENT.level + i * 4) == id) {
                int result = ld32(g_nevent + _NEVENT.item + id * _NEVENTITEM.SIZEOF + _NEVENTITEM.clock) - (ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock));
                return result;
            }
        }
        return -1;
    }

    public static void nevent_forceexit() {
        if (ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock) > 0) {
            st32(Ia32.i386core + I386CORE.s + I386STAT.baseclock, ld32(Ia32.i386core + I386CORE.s + I386STAT.baseclock) - ld32(Ia32.i386core + I386CORE.s + I386STAT.remainclock));
            st32(Ia32.i386core + I386CORE.s + I386STAT.remainclock, 0);
        }
    }
}

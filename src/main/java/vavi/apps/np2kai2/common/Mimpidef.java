// ported from np2kai: common/mimpidef.c

package vavi.apps.np2kai2.common;

import vavi.apps.np2kai2.Common_h;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.MIMPIDEF;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * mimpidef.c
 */
@SuppressWarnings("unused")
public final class Mimpidef {

    private Mimpidef() {}

    public static final int str_la = alloc(3, 4);
    public static final int str_pcm = alloc(4, 4);
    public static final int str_gs = alloc(3, 4);
    public static final int str_rhythm = alloc(7, 4);

    /** initial values of the static data */
    public static void init_() {
        stz(str_la, "LA");
        stz(str_pcm, "PCM");
        stz(str_gs, "GS");
        stz(str_rhythm, "RHYTHM");
    }

    public static int cutdelimit(int buf) {
        while (lds8(buf) > 0 && lds8(buf) <= ' ') {
            buf++;
        }
        return buf;
    }

    public static int getvalue(int buf, int value) {
        int p = 0;
        int val = 0;
        int ret = 0;
        int c = 0;
        p = cutdelimit(ld32(buf));
        val = 0;
        ret = Common_h.FAILURE;
        while (true) {
            c = lds8(p);
            if (c < '0' || c > '9') {
                break;
            }
            p++;
            val *= 10;
            val += c - '0';
            ret = Common_h.SUCCESS;
        }
        if (ret == Common_h.SUCCESS) {
            st32(buf, p);
            st32(value, val);
        }
        return ret;
    }

    public static void analyze(int def, int buf) {
        final int fp = enter(16);
        final int buf_p = fp + 0;
        st32(buf_p, buf);
        final int num_p = fp + 4;
        final int mod_p = fp + 8;
        int bank = 0;
        final int tone_p = fp + 12;
        st32(buf_p, cutdelimit(ld32(buf_p)));
        if (lds8(ld32(buf_p)) == '@') {
            st32(buf_p, ld32(buf_p) + 1);
            if (getvalue(buf_p, num_p) != Common_h.SUCCESS || ld32(num_p) < 1 || ld32(num_p) > 16) {
                leave(fp + 16);
                return;
            }
            st32(num_p, ld32(num_p) - 1);
            st32(buf_p, cutdelimit(ld32(buf_p)));
            if (Milstr.milutf8_memcmp(ld32(buf_p), str_la) == 0) {
                st8(def + MIMPIDEF.ch + ld32(num_p), Mimpidef_h.MIMPI_LA);
            } else if (Milstr.milutf8_memcmp(ld32(buf_p), str_pcm) == 0) {
                st8(def + MIMPIDEF.ch + ld32(num_p), Mimpidef_h.MIMPI_PCM);
            } else if (Milstr.milutf8_memcmp(ld32(buf_p), str_gs) == 0) {
                st8(def + MIMPIDEF.ch + ld32(num_p), Mimpidef_h.MIMPI_GS);
            } else if (Milstr.milutf8_memcmp(ld32(buf_p), str_rhythm) == 0) {
                st8(def + MIMPIDEF.ch + ld32(num_p), Mimpidef_h.MIMPI_RHYTHM);
            }
        } else {
            if (getvalue(buf_p, mod_p) != Common_h.SUCCESS || ld32(mod_p) < 0 || ld32(mod_p) >= Mimpidef_h.MIMPI_RHYTHM) {
                leave(fp + 16);
                return;
            }
            if (getvalue(buf_p, num_p) != Common_h.SUCCESS || ld32(num_p) < 1 || ld32(num_p) > 128) {
                leave(fp + 16);
                return;
            }
            if (getvalue(buf_p, tone_p) != Common_h.SUCCESS || ld32(tone_p) < 1 || ld32(tone_p) > 128) {
                leave(fp + 16);
                return;
            }
            st32(num_p, ld32(num_p) - 1);
            st32(tone_p, ld32(tone_p) - 1);
            if (lds8(ld32(buf_p)) == ':') {
                st32(buf_p, ld32(buf_p) + 1);
                bank = ld32(tone_p);
                if (getvalue(buf_p, tone_p) != Common_h.SUCCESS || ld32(tone_p) < 1 || ld32(tone_p) > 128) {
                    leave(fp + 16);
                    return;
                }
                st32(tone_p, ld32(tone_p) - 1);
                st8(def + MIMPIDEF.bank + ld32(mod_p) * 128 + ld32(num_p), bank & 0xff);
            }
            st8(def + MIMPIDEF.map + ld32(mod_p) * 128 + ld32(num_p), ld32(tone_p) & 0xff);
        }
        leave(fp + 16);
    }

    public static int mimpidef_load(int def, int filename) {
        final int fp = enter(256);
        int b = 0;
        int fh = 0;
        final int buf = fp + 0;
        L1: {
            if (def == 0) {
                break L1;
            }
            Libc.memset(def + MIMPIDEF.ch, 0, 16);
            st8(def + MIMPIDEF.ch + 9, Mimpidef_h.MIMPI_RHYTHM);
            for (b = 0; b < 128; b = b + 1 & 0xff) {
                st8(def + MIMPIDEF.map + b, b);
                st8(def + MIMPIDEF.map + 128 + b, b);
                st8(def + MIMPIDEF.map + 256 + b, b);
            }
            if (filename == 0 || lds8(filename) == 0) {
                break L1;
            }
            fh = Textfile.textfile_open(filename, 512);
            if (fh == 0) {
                break L1;
            }
            while (Textfile.textfile_read(fh, buf, 256 / 1) == Common_h.SUCCESS) {
                analyze(def, buf);
            }
            Textfile.textfile_close(fh);
            leave(fp + 256);
            return Common_h.SUCCESS;
        }
        leave(fp + 256);
        return Common_h.FAILURE;
    }
}

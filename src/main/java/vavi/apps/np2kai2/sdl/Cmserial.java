// ported from np2kai: sdl/cmserial.c

package vavi.apps.np2kai2.sdl;

import vavi.apps.np2kai2.Np2_tickcount;
import vavi.apps.np2kai2.Pccore;
import vavi.apps.np2kai2.rt.Libc;
import vavi.apps.np2kai2.struct.COMCFG;
import vavi.apps.np2kai2.struct.NP2CFG;
import vavi.apps.np2kai2.struct.NP2OSCFG;
import vavi.apps.np2kai2.struct._CMSER;
import vavi.apps.np2kai2.struct._COMMNG;
import vavi.apps.np2kai2.struct.termios;
import vavi.apps.np2kai2.rt.Fn;

import static vavi.apps.np2kai2.rt.Mem.*;


/**
 * cmserial.c
 */
@SuppressWarnings("unused")
public final class Cmserial {

    private Cmserial() {}

    public static final int cmserial_speed = alloc(40, 4);
    public static final int convert_np2tocm_cmserial_pc98_ch1_speed = alloc(36, 4);
    public static final int convert_np2tocm_cmserial_pc98_ch23_speed = alloc(36, 4);
    public static final int cmserial_create_cmserial_cflag = alloc(48, 4);
    public static final int cmserial_create_csize = alloc(16, 4);

    public static final int fp_serialgetstat = fn((Fn.I_I) Cmserial::serialgetstat);
    public static final int fp_seriallastwritesuccess = fn((Fn.I_I) Cmserial::seriallastwritesuccess);
    public static final int fp_serialmsg = fn((Fn.I_III) Cmserial::serialmsg);
    public static final int fp_serialread = fn((Fn.I_II) Cmserial::serialread);
    public static final int fp_serialrelease = fn((Fn.V_I) Cmserial::serialrelease);
    public static final int fp_serialwrite = fn((Fn.I_II) Cmserial::serialwrite);
    public static final int fp_serialwriteretry = fn((Fn.I_I) Cmserial::serialwriteretry);

    /** initial values of the static data */
    public static void init_() {
        init32(cmserial_speed, 110, 300, 1200, 2400, 4800, 9600, 19200, 38400, 57600, 115200);
        init32(convert_np2tocm_cmserial_pc98_ch1_speed, 0, 75, 150, 300, 600, 1200, 2400, 4800, 9600);
        init32(convert_np2tocm_cmserial_pc98_ch23_speed, 75, 150, 300, 600, 1200, 2400, 4800, 9600, 19200);
        init32(cmserial_create_cmserial_cflag, 75, 110, 300, 600, 1200, 2400, 4800, 9600, 19200, 38400, 57600, 115200);
        init32(cmserial_create_csize, 0, 0x100, 0x200, 0x300);
    }

    public static int serialread(int self, int data) {
        final int fp = enter(16);
        int serial = self + 1 * _COMMNG.SIZEOF;
        int size = 0;
        final int bytes_p = fp + 0;
        int rv = 0;
        rv = Libc.ioctl(ld32(serial + _CMSER.hdl), 0x4004667f, va(bytes_p));
        if (rv == 0 && ld32(bytes_p) > 0) {
            size = Libc.read(ld32(serial + _CMSER.hdl), data, 1);
            if (size == 1) {
                leave(fp + 16);
                return 1;
            }
        }
        leave(fp + 16);
        return 0;
    }

    public static int serialwrite(int self, int data) {
        final int fp = enter(16);
        final int data_p = fp + 0;
        st8(data_p, data);
        int serial = self + 1 * _COMMNG.SIZEOF;
        int size = 0;
        size = Libc.write(ld32(serial + _CMSER.hdl), data_p, 1);
        st8(self + _COMMNG.lastdata, ldu8(data_p));
        st32(self + _COMMNG.lastdatatime, (int) Np2_tickcount.NP2_TickCount_GetCount());
        if (size == 1) {
            st8(self + _COMMNG.lastdatafail, 0);
            leave(fp + 16);
            return 1;
        }
        st8(self + _COMMNG.lastdatafail, 1);
        leave(fp + 16);
        return 0;
    }

    public static int serialwriteretry(int self) {
        int serial = self + 1 * _COMMNG.SIZEOF;
        int size = 0;
        if (ldu8(self + _COMMNG.lastdatafail) != 0) {
            size = Libc.write(ld32(serial + _CMSER.hdl), self + _COMMNG.lastdata, 1);
            if (size == 0) {
                return 0;
            }
            st8(self + _COMMNG.lastdatafail, 0);
        }
        return 1;
    }

    public static int seriallastwritesuccess(int self) {
        return ldu8(self + _COMMNG.lastdatafail);
    }

    public static int serialgetstat(int self) {
        final int fp = enter(16);
        int serial = self + 1 * _COMMNG.SIZEOF;
        final int status_p = fp + 0;
        int rv = 0;
        int ret = 0;
        rv = Libc.ioctl(ld32(serial + _CMSER.hdl), 0x4004746a, va(status_p));
        if (rv < 0) {
            leave(fp + 16);
            return 0x01;
        }
        if ((ld32(status_p) & 256) == 0) {
            ret = ret | 0x01;
        } else {
        }
        if ((ld32(status_p) & 32) == 0) {
            ret = ret | 0x40;
        }
        if ((ld32(status_p) & 128) == 0) {
            ret = ret | 0x80;
        }
        if ((ld32(status_p) & 64) == 0) {
            ret = ret | 0x20;
        }
        leave(fp + 16);
        return ret;
    }

    public static int serialmsg(int self, int msg, int param) {
        return 0;
    }

    public static void serialrelease(int self) {
        int serial = self + 1 * _COMMNG.SIZEOF;
        Libc.tcsetattr(ld32(serial + _CMSER.hdl), 0, serial + _CMSER.tio);
        Libc.close(ld32(serial + _CMSER.hdl));
        Libc.free(self);
    }

    public static void convert_np2tocm(int port, int param, int speed) {
        switch (port) {
        case 0:
            st32(speed, ld32(convert_np2tocm_cmserial_pc98_ch1_speed + (ldu8(Pccore.np2cfg + NP2CFG.memsw + 1) & 0xF) * 4));
            break;
        case 1:
            if ((ldu8(Pccore.np2cfg + NP2CFG.pc9861sw) & 0x2) == 0) {
                // Sync
                st32(speed, ld32(convert_np2tocm_cmserial_pc98_ch23_speed + (7 - (ldu8(Pccore.np2cfg + NP2CFG.pc9861sw) >> 2 & 0x7) + 1) * 4));
            } else {
                // Async
                st32(speed, ld32(convert_np2tocm_cmserial_pc98_ch23_speed + (8 - ((ldu8(Pccore.np2cfg + NP2CFG.pc9861sw) >> 2 & 0xF) - 4)) * 4));
            }
            break;
        case 2:
            if ((ldu8(Pccore.np2cfg + NP2CFG.pc9861sw + 2) & 0x2) == 0) {
                // Sync
                st32(speed, ld32(convert_np2tocm_cmserial_pc98_ch23_speed + (7 - (ldu8(Pccore.np2cfg + NP2CFG.pc9861sw + 2) >> 2 & 0x7) + 1) * 4));
            } else {
                // Async
                st32(speed, ld32(convert_np2tocm_cmserial_pc98_ch23_speed + (8 - ((ldu8(Pccore.np2cfg + NP2CFG.pc9861sw + 2) >> 2 & 0xF) - 4)) * 4));
            }
            break;
        }
        st8(param, 0);
        switch (port) {
        case 0:
            st8(param, ldu8(param) | ldu8(Pccore.np2cfg + NP2CFG.memsw) & 0xC);
            switch ((ldu8(Pccore.np2cfg + NP2CFG.memsw) & 0x30) >> 4) {
            case 1:
                st8(param, ldu8(param) | 0x10);
                break;
            case 3:
                st8(param, ldu8(param) | 0x30);
                break;
            default:
                break;
            }
            switch ((ldu8(Pccore.np2cfg + NP2CFG.memsw) & 0xC0) >> 6) {
            case 2:
                st8(param, ldu8(param) | 0x80);
                break;
            case 3:
                st8(param, ldu8(param) | 0xC0);
                break;
            default:
                break;
            }
            break;
        case 1:
        case 2:
            st8(param, ldu8(param) | 0xC);
            break;
        }
    }

    public static int cmserial_create(int port, int param, int speed) {
        final int fp = enter(96);
        final int param_p = fp + 0;
        st8(param_p, param);
        final int speed_p = fp + 4;
        st32(speed_p, speed);
        final int options = fp + 8;
        final int origopt = fp + 52;
        int ret = 0;
        int serial = 0;
        int hdl = 0;
        int i = 0;
        L2: {
            L1: {
                // CBR_B75
                if (ldu8(Np2.np2oscfg + NP2OSCFG.com + port * COMCFG.SIZEOF + COMCFG.direct) != 0) {
                    convert_np2tocm(port, param_p, speed_p);
                }
                if (port == 0 || Integer.compareUnsigned(port, 3) > 0) {
                    break L2;
                }
                port--;
                if (lds8(Np2.np2oscfg + NP2OSCFG.com + port * COMCFG.SIZEOF + COMCFG.mout) == 0) {
                    break L2;
                }
                hdl = Libc.open(Np2.np2oscfg + NP2OSCFG.com + port * COMCFG.SIZEOF + COMCFG.mout, 2 | 0x20000 | 4, 0);
                if (hdl == -1) {
                    break L2;
                }
                if (Libc.isatty(hdl) == 0) {
                    break L1;
                }
                // get current options for the port
                Libc.tcgetattr(hdl, options);
                copy(origopt, options, termios.SIZEOF);
                // baud rates
                for (i = 0; Integer.compareUnsigned(i, 40 / 4) < 0; i++) {
                    if (Integer.compareUnsigned(ld32(cmserial_speed + i * 4), ld32(speed_p)) >= 0) {
                        break;
                    }
                }
                if (Integer.compareUnsigned(i, 40 / 4) >= 0) {
                    break L1;
                }
                Libc.cfsetispeed(options, ld32(cmserial_create_cmserial_cflag + i * 4));
                Libc.cfsetospeed(options, ld32(cmserial_create_cmserial_cflag + i * 4));
                // character size bits
                st32(options + termios.c_cflag, ld32(options + termios.c_cflag) & ~0x300);
                st32(options + termios.c_cflag, ld32(options + termios.c_cflag) | ld32(cmserial_create_csize + (ldu8(param_p) >> 2 & 3) * 4));
                // parity check
                switch (ldu8(param_p) & 0x30) {
                case 0x10:
                    st32(options + termios.c_cflag, ld32(options + termios.c_cflag) | (0x1000 | 0x2000));
                    st32(options + termios.c_iflag, ld32(options + termios.c_iflag) | (16 | 32));
                    break;
                case 0x30:
                    st32(options + termios.c_cflag, ld32(options + termios.c_cflag) | 0x1000);
                    st32(options + termios.c_cflag, ld32(options + termios.c_cflag) & ~0x2000);
                    st32(options + termios.c_iflag, ld32(options + termios.c_iflag) | (16 | 32));
                    break;
                default:
                    st32(options + termios.c_cflag, ld32(options + termios.c_cflag) & ~0x1000);
                    st32(options + termios.c_iflag, ld32(options + termios.c_iflag) & ~(16 | 32));
                    break;
                }
                // stop bits
                switch (ldu8(param_p) & 0xc0) {
                case 0x80:
                    break;
                case 0xc0:
                    st32(options + termios.c_cflag, ld32(options + termios.c_cflag) | 0x400);
                    break;
                default:
                    st32(options + termios.c_cflag, ld32(options + termios.c_cflag) & ~0x400);
                    break;
                }
                // set misc flag
                Libc.cfmakeraw(options);
                st32(options + termios.c_cflag, ld32(options + termios.c_cflag) | (0x8000 | 0x800));
                st32(options + termios.c_lflag, ld32(options + termios.c_lflag) & ~(0x100 | 8 | 2 | 0x80));
                ret = Libc.malloc(_COMMNG.SIZEOF + _CMSER.SIZEOF);
                if (ret == 0) {
                    break L1;
                }
                // set the new options for the port
                Libc.tcsetattr(hdl, 0, options);
                st32(ret + _COMMNG.connect, Commng_h.COMCONNECT_MIDI);
                st32(ret + _COMMNG.read, fp_serialread);
                st32(ret + _COMMNG.write, fp_serialwrite);
                st32(ret + _COMMNG.writeretry, fp_serialwriteretry);
                st32(ret + _COMMNG.lastwritesuccess, fp_seriallastwritesuccess);
                st32(ret + _COMMNG.getstat, fp_serialgetstat);
                st32(ret + _COMMNG.msg, fp_serialmsg);
                st32(ret + _COMMNG.release, fp_serialrelease);
                serial = ret + 1 * _COMMNG.SIZEOF;
                st32(serial + _CMSER.hdl, hdl);
                copy(serial + _CMSER.tio, origopt, termios.SIZEOF);
                leave(fp + 96);
                return ret;
            }
            Libc.close(hdl);
        }
        leave(fp + 96);
        return 0;
    }
}

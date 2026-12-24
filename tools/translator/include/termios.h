#pragma once
#ifdef __cplusplus
extern "C" {
#endif
typedef unsigned tcflag_t; typedef unsigned char cc_t; typedef unsigned speed_t; struct termios { tcflag_t c_iflag,c_oflag,c_cflag,c_lflag; cc_t c_cc[20]; speed_t c_ispeed,c_ospeed; };
#define IGNBRK 1
#define BRKINT 2
#define IGNPAR 4
#define PARMRK 8
#define INPCK 16
#define ISTRIP 32
#define INLCR 64
#define IGNCR 128
#define ICRNL 256
#define IXON 512
#define IXOFF 1024
#define OPOST 1
#define CSIZE 0x300
#define CS5 0
#define CS6 0x100
#define CS7 0x200
#define CS8 0x300
#define CSTOPB 0x400
#define CREAD 0x800
#define PARENB 0x1000
#define PARODD 0x2000
#define HUPCL 0x4000
#define CLOCAL 0x8000
#define CRTSCTS 0x30000
#define ECHO 8
#define ICANON 0x100
#define ISIG 0x80
#define IEXTEN 0x400
#define ECHOE 2
#define ECHONL 16
#define VMIN 16
#define VTIME 17
#define TCSANOW 0
#define TCSADRAIN 1
#define TCSAFLUSH 2
#define TCIFLUSH 1
#define TCOFLUSH 2
#define TCIOFLUSH 3
#define B0 0
#define B50 50
#define B75 75
#define B110 110
#define B134 134
#define B150 150
#define B200 200
#define B300 300
#define B600 600
#define B1200 1200
#define B1800 1800
#define B2400 2400
#define B4800 4800
#define B9600 9600
#define B19200 19200
#define B38400 38400
#define B57600 57600
#define B115200 115200
#define B230400 230400
#define TIOCMGET 0x4004746a
#define TIOCMSET 0x8004746d
#define TIOCM_LE 1
#define TIOCM_DTR 2
#define TIOCM_RTS 4
#define TIOCM_CTS 32
#define TIOCM_CAR 64
#define TIOCM_CD 64
#define TIOCM_RNG 128
#define TIOCM_RI 128
#define TIOCM_DSR 256
#define TIOCMBIS 0x8004746c
#define TIOCMBIC 0x8004746b
#define FIONREAD 0x4004667f
#define TIOCSBRK 0x2000747b
#define TIOCCBRK 0x2000747a
int tcgetattr(int,struct termios*); int tcsetattr(int,int,const struct termios*); int cfsetispeed(struct termios*,speed_t); int cfsetospeed(struct termios*,speed_t); speed_t cfgetospeed(const struct termios*); void cfmakeraw(struct termios*); int tcflush(int,int); int tcdrain(int); int tcsendbreak(int,int);
#ifdef __cplusplus
}
#endif

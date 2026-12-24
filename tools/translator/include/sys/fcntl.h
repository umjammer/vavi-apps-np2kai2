#pragma once
#ifdef __cplusplus
extern "C" {
#endif
#define O_RDONLY 0
#define O_WRONLY 1
#define O_RDWR 2
#define O_NONBLOCK 4
#define O_NDELAY 4
#define O_NOCTTY 0x20000
#define O_CREAT 0x200
#define O_TRUNC 0x400
#define O_EXCL 0x800
#define F_GETFL 3
#define F_SETFL 4
int open(const char*,int,...); int fcntl(int,int,...);
#ifdef __cplusplus
}
#endif

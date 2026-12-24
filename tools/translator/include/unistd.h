#pragma once
#include <sys/types.h>
#ifdef __cplusplus
extern "C" {
#endif
int close(int); ssize_t read(int,void*,size_t); ssize_t write(int,const void*,size_t); int unlink(const char*); int rmdir(const char*); int access(const char*,int); int usleep(useconds_t); unsigned sleep(unsigned); int isatty(int); int fsync(int); int ftruncate(int,off_t); off_t lseek(int,off_t,int); char *getcwd(char*,size_t); int chdir(const char*); int truncate(const char*,off_t); int link(const char*,const char*);
#define R_OK 4
#define W_OK 2
#define X_OK 1
#define F_OK 0
#ifdef __cplusplus
}
#endif

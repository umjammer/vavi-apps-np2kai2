#pragma once
#include <sys/types.h>
#include <time.h>
#ifdef __cplusplus
extern "C" {
#endif
struct stat { dev_t st_dev; ino_t st_ino; mode_t st_mode; unsigned st_nlink; off_t st_size; time_t st_atime, st_mtime, st_ctime, st_birthtime; struct timespec st_birthtimespec; };
#define NP2_STAT_BIRTHTIMESPEC
#define S_IFMT 0170000
#define S_IFDIR 0040000
#define S_IFREG 0100000
#define S_IFLNK 0120000
#define S_ISDIR(m) (((m)&S_IFMT)==S_IFDIR)
#define S_ISREG(m) (((m)&S_IFMT)==S_IFREG)
#define S_ISLNK(m) (((m)&S_IFMT)==S_IFLNK)
#define S_IRUSR 0400
#define S_IWUSR 0200
#define S_IXUSR 0100
#define S_IRGRP 040
#define S_IWGRP 020
#define S_IXGRP 010
#define S_IROTH 04
#define S_IWOTH 02
#define S_IXOTH 01
#define S_IRWXU 0700
#define S_IRWXG 070
#define S_IRWXO 07
int stat(const char*,struct stat*); int lstat(const char*,struct stat*); int fstat(int,struct stat*); int mkdir(const char*,mode_t); int chmod(const char*,mode_t); int futimens(int,const struct timespec*);
#ifdef __cplusplus
}
#endif

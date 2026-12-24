#pragma once
#include <sys/types.h>
#ifdef __cplusplus
extern "C" {
#endif
struct statvfs { unsigned long f_bsize, f_frsize; uint64_t f_blocks, f_bfree, f_bavail; };
int statvfs(const char*, struct statvfs*);
#ifdef __cplusplus
}
#endif

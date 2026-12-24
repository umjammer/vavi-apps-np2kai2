#pragma once
#include <sys/types.h>
#include <time.h>
#ifdef __cplusplus
extern "C" {
#endif
struct timeval { time_t tv_sec; int tv_usec; }; struct timezone { int a,b; };
int gettimeofday(struct timeval*,void*); int futimes(int,const struct timeval*); int utimes(const char*,const struct timeval*);
#ifdef __cplusplus
}
#endif

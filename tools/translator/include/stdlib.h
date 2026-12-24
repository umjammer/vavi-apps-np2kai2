#pragma once
#include <stddef.h>
#ifdef __cplusplus
extern "C" {
#endif
void *malloc(size_t); void *calloc(size_t,size_t); void *realloc(void*,size_t); void free(void*); void exit(int); void abort(void); int atexit(void(*)(void));
int atoi(const char*); long atol(const char*); double atof(const char*); long strtol(const char*,char**,int); unsigned long strtoul(const char*,char**,int); double strtod(const char*,char**);
long long strtoll(const char*,char**,int); unsigned long long strtoull(const char*,char**,int);
int rand(void); void srand(unsigned); void qsort(void*,size_t,size_t,int(*)(const void*,const void*)); int abs(int); long labs(long); long long llabs(long long); char *getenv(const char*); int system(const char*);
#define RAND_MAX 0x7fffffff
#define EXIT_SUCCESS 0
#define EXIT_FAILURE 1
#ifdef __cplusplus
}
#endif

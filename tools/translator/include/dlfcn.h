#pragma once
#define RTLD_LAZY 1
#define RTLD_NOW 2
#ifdef __cplusplus
extern "C" {
#endif
void *dlopen(const char*,int); void *dlsym(void*,const char*); int dlclose(void*); char *dlerror(void);
#ifdef __cplusplus
}
#endif

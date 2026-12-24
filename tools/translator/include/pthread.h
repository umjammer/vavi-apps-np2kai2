#pragma once
#ifdef __cplusplus
extern "C" {
#endif
typedef int pthread_t; typedef int pthread_attr_t; typedef struct { int h; } pthread_mutex_t; typedef struct { int h; } pthread_cond_t; typedef int pthread_mutexattr_t; typedef int pthread_condattr_t;
#define PTHREAD_MUTEX_INITIALIZER {0}
int pthread_create(pthread_t*,const pthread_attr_t*,void*(*)(void*),void*); int pthread_join(pthread_t,void**); int pthread_mutex_init(pthread_mutex_t*,const pthread_mutexattr_t*); int pthread_mutex_lock(pthread_mutex_t*); int pthread_mutex_unlock(pthread_mutex_t*); int pthread_mutex_destroy(pthread_mutex_t*); int pthread_detach(pthread_t); int pthread_cancel(pthread_t); void pthread_exit(void*); int sched_yield(void);
#ifdef __cplusplus
}
#endif

#pragma once
typedef struct {int h;} sem_t;
int sem_init(sem_t*,int,unsigned); int sem_wait(sem_t*); int sem_post(sem_t*); int sem_destroy(sem_t*);

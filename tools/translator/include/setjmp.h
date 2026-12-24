#pragma once
#ifdef __cplusplus
extern "C" {
#endif
typedef int jmp_buf[4]; int setjmp(jmp_buf); void longjmp(jmp_buf,int) __attribute__((noreturn));
#ifdef __cplusplus
}
#endif

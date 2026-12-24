#pragma once
#ifdef __cplusplus
extern "C" {
#endif
typedef char *va_list; typedef va_list __gnuc_va_list;
void __j_va_start(va_list*); void *__j_va_next(va_list*, unsigned);
#ifdef __cplusplus
}
#endif
#define va_start(ap,l) __j_va_start(&(ap))
#define va_end(ap) ((void)0)
#define va_copy(d,s) ((d)=(s))
#define va_arg(ap,T) (*(T*)__j_va_next(&(ap),sizeof(T)))

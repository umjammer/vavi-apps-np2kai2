#pragma once
#include <wchar.h>
#ifdef __cplusplus
extern "C" {
#endif
typedef int wint_t; wint_t towupper(wint_t); wint_t towlower(wint_t);
#ifdef __cplusplus
}
#endif

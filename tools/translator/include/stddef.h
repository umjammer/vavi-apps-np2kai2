#pragma once
typedef unsigned int size_t; typedef int ptrdiff_t;
#ifndef __cplusplus
typedef int wchar_t;
#endif
#define NULL 0
#ifndef __cplusplus
#undef NULL
#define NULL ((void*)0)
#endif
#define offsetof(t,m) __builtin_offsetof(t,m)

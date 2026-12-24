#pragma once
#ifdef __cplusplus
extern "C" {
#endif
double sin(double); double cos(double); double tan(double); double atan(double); double atan2(double,double); double asin(double); double acos(double); double sinh(double); double cosh(double); double tanh(double);
double exp(double); double exp2(double); double log(double); double log10(double); double log2(double); double pow(double,double); double sqrt(double); double floor(double); double ceil(double); double fabs(double); double fmod(double,double);
double ldexp(double,int); double frexp(double,int*); double rint(double); double round(double); double trunc(double); double modf(double,double*); double expm1(double); double log1p(double); double scalbn(double,int);
float sinf(float); float cosf(float); float tanf(float); float sqrtf(float); float powf(float,float); float floorf(float); float ceilf(float); float fabsf(float); float expf(float); float logf(float); float roundf(float); float rintf(float); float fmodf(float,float); float log10f(float); long lrint(double); long lround(double); long lrintf(float); float nearbyintf(float); double nearbyint(double); double copysign(double,double); double remainder(double,double);
#define HUGE_VAL __builtin_huge_val()
#define INFINITY __builtin_inff()
#define NAN __builtin_nanf("")
#define M_PI 3.14159265358979323846
#define M_PI_2 1.57079632679489661923
#define M_PI_4 0.78539816339744830962
#define M_LN2 0.69314718055994530942
#define M_LN10 2.30258509299404568402
#define M_E 2.7182818284590452354
#define M_LOG2E 1.4426950408889634074
#define M_LOG10E 0.43429448190325182765
#define M_SQRT2 1.41421356237309504880
#define M_SQRT1_2 0.70710678118654752440
int __j_isnan(double); int __j_isinf(double); int __j_isfinite(double); int __j_signbit(double);
#define isnan(x) __j_isnan(x)
#define isinf(x) __j_isinf(x)
#define isfinite(x) __j_isfinite(x)
#define signbit(x) __j_signbit(x)
#define FP_NAN 1
#define FP_INFINITE 2
#define FP_ZERO 3
#define FP_NORMAL 4
#define FP_SUBNORMAL 5
int __j_fpclassify(double);
#define fpclassify(x) __j_fpclassify(x)
#ifdef __cplusplus
}
#endif

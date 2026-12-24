#pragma once
#include <stddef.h>
#include <stdarg.h>
#include <sys/types.h>
#ifdef __cplusplus
extern "C" {
#endif
typedef struct __JFILE { int h; } FILE;
extern FILE *stdin, *stdout, *stderr;
#define EOF (-1)
#define SEEK_SET 0
#define SEEK_CUR 1
#define SEEK_END 2
#define BUFSIZ 1024
#define FILENAME_MAX 4096
FILE *fopen(const char*,const char*); FILE *fdopen(int,const char*); int fclose(FILE*); size_t fread(void*,size_t,size_t,FILE*); size_t fwrite(const void*,size_t,size_t,FILE*); int fseek(FILE*,long,int); long ftell(FILE*);
int fseeko(FILE*,off_t,int); off_t ftello(FILE*); int fflush(FILE*); int feof(FILE*); int ferror(FILE*); int fileno(FILE*); void rewind(FILE*);
char *fgets(char*,int,FILE*); int fgetc(FILE*); int fputc(int,FILE*); int fputs(const char*,FILE*); int getc(FILE*); int putchar(int); int puts(const char*); void perror(const char*);
int printf(const char*,...); int fprintf(FILE*,const char*,...); int sprintf(char*,const char*,...); int snprintf(char*,size_t,const char*,...); int sscanf(const char*,const char*,...);
int vprintf(const char*,va_list); int vfprintf(FILE*,const char*,va_list); int vsprintf(char*,const char*,va_list); int vsnprintf(char*,size_t,const char*,va_list);
int remove(const char*); int rename(const char*,const char*);
#ifdef __cplusplus
}
#endif

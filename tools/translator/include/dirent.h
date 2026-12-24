#pragma once
#include <sys/types.h>
#ifdef __cplusplus
extern "C" {
#endif
typedef struct __JDIR { int h; } DIR; struct dirent { ino_t d_ino; unsigned char d_type; char d_name[1024]; };
#define DT_DIR 4
#define DT_REG 8
#define DT_LNK 10
#define DT_UNKNOWN 0
DIR *opendir(const char*); struct dirent *readdir(DIR*); int closedir(DIR*); void rewinddir(DIR*);
#ifdef __cplusplus
}
#endif

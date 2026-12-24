#pragma once
#include <stdint.h>
#include <stddef.h>
#ifdef __cplusplus
extern "C" {
#endif
typedef struct SDL_Window SDL_Window; typedef struct SDL_Surface SDL_Surface; typedef struct SDL_MouseMotionEvent SDL_MouseMotionEvent; typedef struct SDL_MouseButtonEvent SDL_MouseButtonEvent;
uint32_t SDL_GetTicks(void);
#ifdef __cplusplus
}
#endif

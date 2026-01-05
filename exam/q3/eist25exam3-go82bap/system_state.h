#pragma once

#include <stdint.h>

#define EMPTY_TILE 0
#define ASTEROID_TILE 1
#define SHIP_TILE 2

#define BATTERY_ENERGY_UNIT (INT32_MAX/10)
#define MAX_BATTERY_LEVEL ((int64_t) 2 * INT32_MAX)

typedef struct _system_state {
    int32_t** matrix;
    int32_t rows;
    int32_t cols;
    int64_t battery_level;
    int32_t cur_ship_row;
    int32_t cur_ship_col;
} system_state;

void init_state(system_state* state);
void free_state(system_state* state);

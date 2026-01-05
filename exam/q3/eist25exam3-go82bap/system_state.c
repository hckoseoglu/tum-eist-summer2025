#include <stdlib.h>

#include "system_state.h"

void init_state(system_state* state)
{
    state->rows = 7;
    state->cols = 7;
    state->battery_level = INT32_MAX;

    //allocate the matrix
    state->matrix = (int32_t**)malloc(state->rows * sizeof(int32_t*));
    for(int i = 0; i < state->rows; i++) {
        state->matrix[i] = (int32_t*)calloc(state->cols, sizeof(int32_t));
    }

    const int initial_ship_row = 2;
    const int initial_ship_col = 2;

    state->matrix[initial_ship_row][initial_ship_col] = SHIP_TILE;
    state->cur_ship_row = initial_ship_row;
    state->cur_ship_col = initial_ship_col;

    state->matrix[2][0] = ASTEROID_TILE;
    state->matrix[2][6] = ASTEROID_TILE;
    state->matrix[6][4] = ASTEROID_TILE;
    state->matrix[1][5] = ASTEROID_TILE;
    state->matrix[4][4] = ASTEROID_TILE;

}

void free_state(system_state* state)
{
    for(int i = 0; i < state->rows; i++) {
        free(state->matrix[i]);
    }
    free(state->matrix);
}


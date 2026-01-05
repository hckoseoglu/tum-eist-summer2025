#include <stdio.h>

#include "system_state.h"

char get_tile_char(int32_t tile)
{
    switch(tile) {
        case EMPTY_TILE: return '.';
        case ASTEROID_TILE: return '*';
        case SHIP_TILE: return '@';
        default: return '?';
    }
}

void draw_tiles(system_state* state)
{
    for(int i = 0; i < state->rows; i++) {
        for(int j = 0; j < state->cols; j++) {
            char c = get_tile_char(state->matrix[i][j]);
            printf("%c", c);
        }
        printf("\n");
    }
}

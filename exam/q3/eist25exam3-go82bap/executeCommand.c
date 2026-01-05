#include <stdlib.h>
#include <string.h>
#include <stdio.h>
#include "main.h"
#include "executeCommand.h"
#include "scan.h"
#include "fast_recharge.h"
#include "help.h"

void shoot_north(system_state* state)
{
    for(int i = state->cur_ship_row; i >= 0; i--) {
        if(state->matrix[i][state->cur_ship_col] == ASTEROID_TILE) {
            printf("Asteroid destroyed!\n");
            state->matrix[i][state->cur_ship_col] = EMPTY_TILE;
            return;
        }
    }
    printf("No asteroid hit\n");
}

void shoot_south(system_state* state)
{
    for(int i = state->cur_ship_row; i < state->rows; i++) {
        if(state->matrix[i][state->cur_ship_col] == ASTEROID_TILE) {
            printf("Asteroid destroyed!\n");
            state->matrix[i][state->cur_ship_col] = EMPTY_TILE;
            return;
        }
    }
    printf("No asteroid hit\n");
}

void shoot_east(system_state* state)
{
    for(int j = state->cur_ship_col; j < state->cols; j++) {
        if(state->matrix[state->cur_ship_row][j] == ASTEROID_TILE) {
            printf("Asteroid destroyed!\n");
            state->matrix[state->cur_ship_row][j] = EMPTY_TILE;
            return;
        }
    }
    printf("No asteroid hit\n");
}


void shoot_west(system_state* state)
{
    for(int j = state->cur_ship_col; j >= 0; j--) {
        if(state->matrix[state->cur_ship_row][j] == ASTEROID_TILE) {
            printf("Asteroid destroyed!\n");
            state->matrix[state->cur_ship_row][j] = EMPTY_TILE;
            return;
        }
    }
    printf("No asteroid hit\n");
}

void shoot(system_state* state)
{
    char input_command[INPUT_COMMAND_LENGTH];
    printf("Choose direction (wasd): ");
    fgets(input_command, INPUT_COMMAND_LENGTH, stdin);
    if (strcmp(input_command, "W\n") == 0 ||
        strcmp(input_command, "w\n") == 0) {
        shoot_north(state);
    } else if (strcmp(input_command, "S\n") == 0 ||
               strcmp(input_command, "s\n") == 0) {
        shoot_south(state);
    } else if (strcmp(input_command, "A\n") == 0 ||
               strcmp(input_command, "a\n") == 0) {
        shoot_west(state);
    } else if (strcmp(input_command, "D\n") == 0 ||
               strcmp(input_command, "d\n") == 0) {
        shoot_east(state);
    } else {
        printf("Invalid direction\n");
    }
}
void move_direction(char direction[], system_state* state)
{
    uint8_t move_north_valid = state->cur_ship_row > 0;
    uint8_t move_south_valid = state->cur_ship_row < state->rows - 1;
    uint8_t move_west_valid = state->cur_ship_col > 0;
    uint8_t move_east_valid = state->cur_ship_col < state->cols - 1;
    (void)move_north_valid;
    (void)move_south_valid;
    (void)move_west_valid;
    (void)move_east_valid;
    int32_t row_update = 0;
    int32_t col_update = 0;
    if(strcmp(direction, "N") == 0) {
        if(!move_north_valid) {
            printf("Already at the edge of the universe!\n");
            return;
        }
        row_update = -1;
        col_update = 0;
    }

    if(strcmp(direction, "S") == 0) {
        if(!move_south_valid) {
            printf("Already at the edge of the universe!\n");
            return;
        }
        row_update = 1;
        col_update = 0;
    }
    if(strcmp(direction, "W") == 0) {
        if(!move_west_valid) {
            printf("Already at the edge of the universe!\n");
            return;
        }
        row_update = 0;
        col_update = -1;
    }
    if(strcmp(direction, "E") == 0) {
        if(!move_west_valid) {
            printf("Already at the edge of the universe!\n");
            return;
        }
        row_update = 0;
        col_update = 1;
    }

    int32_t new_row = state->cur_ship_row + row_update;
    int32_t new_col = state->cur_ship_col + col_update;
    if(state->matrix[new_row][new_col] == EMPTY_TILE) {
        state->matrix[state->cur_ship_row][state->cur_ship_col] = EMPTY_TILE;
        state->matrix[new_row][new_col] = SHIP_TILE;
        state->cur_ship_row = new_row;
        state->cur_ship_col = new_col;
    } else {
        printf("Can't move: asteroid in the way\n");
    }
}

void recharge(system_state* state)
{
    // check if battery is full
    if(state->battery_level >= MAX_BATTERY_LEVEL) {
        printf("Battery level full!\n");
        return;
    }

    // compute new battery level
    int64_t old_battery_level = state->battery_level;
    int64_t new_battery_level = old_battery_level;
    new_battery_level += BATTERY_ENERGY_UNIT;
    state->battery_level = new_battery_level;
}

void print_state(system_state* state)
{
    printf("Ship coordinates (row, col): (%d, %d)\n", state->cur_ship_row, state->cur_ship_col);
    printf("Battery level: %ld units (Value: %ld)\n", state->battery_level / BATTERY_ENERGY_UNIT, state->battery_level);
}

int executeCommand(int commandID, system_state* state)
{
    char direction[3];
    switch(commandID){
        case MOVE_NORTH: {
            move_direction("N", state);
        } break;
        case MOVE_SOUTH: {
            move_direction("S", state);
        } break;
        case MOVE_EAST: {
            move_direction("E", state);
        } break;
        case MOVE_WEST: {
            move_direction("W", state);
        } break;
        case SHOOT: {
            shoot(state);
        } break;
        case RECHARGE: {
            recharge(state);
        } break;
        case SCAN: {
            scan(state);
        } break;
        case FAST_RECHARGE: {
            fast_recharge(state);
        } break;
        case STATUS: {
            print_state(state);
        } break;
        case SHOW_HELP: {
            print_help();
            break;
        }
    }
    return 0;
}

#pragma once

#define INPUT_COMMAND_LENGTH 32

//Input commands
enum input_commands {
    ERROR,
    MOVE_NORTH,
    MOVE_SOUTH,
    MOVE_EAST,
    MOVE_WEST,
    RECHARGE,
    SHOOT,
    STATUS,
    SHOW_HELP,
    SCAN,
    FAST_RECHARGE,
    EXIT
};

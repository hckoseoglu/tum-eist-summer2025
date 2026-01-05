#include <string.h>
#include <stdio.h>
#include "main.h"

int commandInterpreter (char inputCommand []) {
    if (strcmp(inputCommand, "W\n") == 0 ||
        strcmp(inputCommand, "w\n") == 0) {
        return MOVE_NORTH;
    }
    if (strcmp(inputCommand, "S\n") == 0 ||
        strcmp(inputCommand, "s\n") == 0) {
        return MOVE_SOUTH;
    }
    if (strcmp(inputCommand, "A\n") == 0 ||
        strcmp(inputCommand, "a\n") == 0) {
        return MOVE_WEST;
    }
    if (strcmp(inputCommand, "D\n") == 0 ||
        strcmp(inputCommand, "d\n") == 0) {
        return MOVE_EAST;
    }
    else if (strcmp(inputCommand, "recharge\n") == 0) {
        return RECHARGE;
    }
    else if (strcmp(inputCommand, "shoot\n") == 0) {
        return SHOOT;
    }
    else if (strcmp(inputCommand, "scan\n") == 0) {
        return SCAN;
    }
    else if (strcmp(inputCommand, "fast_recharge\n") == 0) {
        return FAST_RECHARGE;
    }
    else if (strcmp(inputCommand, "status\n") == 0) {
        return STATUS;
    }
    else if (strcmp(inputCommand, "help\n") == 0) {
        return SHOW_HELP;
    }
    else if (strcmp(inputCommand, "exit\n") == 0) {
        return EXIT;
    }
    else
    {
        printf("unknown command:%s",inputCommand);
        return ERROR;
    }
}

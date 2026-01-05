#include <stdio.h>
#include "help.h"

void print_help()
{
    printf("Commands:\n");
    printf("wasd/WASD      -   move North, South, East or West\n");
    printf("shoot          -   start the shooting sequence. A direction can afterwards be specified with wasd/WASD\n");
    printf("status         -   print the status of the ship\n");
    printf("recharge       -   increase the current battery level\n");
    printf("fast_recharge  -   highly increase the current battery level\n");
    printf("scan           -   report the number of asteroids\n");
    printf("help           -   show help\n");
    printf("exit           -   close program\n");
}

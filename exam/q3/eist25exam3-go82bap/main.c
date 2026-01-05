#include <stdio.h>
#include "main.h"
#include "commandInterpreter.h"
#include "executeCommand.h"
#include "tile_drawer.h"

int main ()
{

    int commandID;
    system_state state;
    init_state(&state);
    draw_tiles(&state);
    printf("Please Enter Command:\n");
    printf("Enter \"help\" to see commands\n");
    while(1) {
        //input state machine
        char inputCommand [INPUT_COMMAND_LENGTH];
        printf("CMD: ");
        char* result = fgets(inputCommand, INPUT_COMMAND_LENGTH, stdin);
	if(result == NULL) {
		if(feof(stdin)) {
			break;
		}
	}
        commandID = commandInterpreter(inputCommand);
        if (commandID == ERROR) {
            printf("Invalid Command, please try again\n");
        } else if(commandID == EXIT) {
            break;
        } else {
            executeCommand(commandID, &state);
            draw_tiles(&state);
            printf("\n-----------------------------------\n\n\n");
        }
    }
    free_state(&state);
}

#include<stdio.h>
#include "scan.h"

void scan(system_state* state)
{
	int num_asteroids = 0;
    	for(int i = 0; i < state->rows; i++) {
    		for(int j = 0; j < state->cols; j++) {
    			if(state->matrix[i][j] == ASTEROID_TILE) {
    				num_asteroids++;
    			}
    		}
    	}
    	printf("Scan complete! Found: %d asteroids\n", num_asteroids);
}

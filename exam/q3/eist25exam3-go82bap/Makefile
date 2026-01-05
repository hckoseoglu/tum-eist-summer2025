#############################################################
# DON'T change the variable names of INCLUDEDIRS and SOURCE
#############################################################
# A list of include directories
INCLUDEDIRS =
# A list of source files
SOURCE = scan.c help.c fast_recharge.c system_state.c tile_drawer.c commandInterpreter.c executeCommand.c main.c

spaceship: $(SOURCE)
	gcc -g3 -O3 $(SOURCE) -o spaceship -lm -fsanitize=address

run: spaceship
	./spaceship

clean:
	rm -f spaceship

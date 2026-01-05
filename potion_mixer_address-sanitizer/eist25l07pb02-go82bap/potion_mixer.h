#ifndef POTION_MIXER_H
#define POTION_MIXER_H

#define MAX_INGREDIENT_LENGTH 25
#define MAX_INGREDIENT_DESCRIPTION_LENGTH 100
#define INGREDIENTS 2

// Type definitions
struct IngredientInfo {
    char *name;
    char *description;
};

// External variable declarations
extern char *ingredients[INGREDIENTS];
extern struct IngredientInfo *phantomDustInfo;
extern char *phantomDustName;
extern char *phantomDustNameCopy;
extern char *phantomDustDescription;

void initialize_phantom_dust(void);
void initialize_ingredients(char *argv[]);
void free_ingredients(void);
void mix_initial_potion(int first, int second);
void handle_phantom_dust(void);

#endif //POTION_MIXER_H

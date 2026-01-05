#include "potion_mixer.h"

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define MAX_INGREDIENT_LENGTH 25
#define MAX_INGREDIENT_DESCRIPTION_LENGTH 100
#define INGREDIENTS 2

char *ingredients[INGREDIENTS];

struct IngredientInfo *phantomDustInfo;
char *phantomDustName;
char *phantomDustDescription;

void initialize_phantom_dust(void)
{
    // Fix stack-use-after-return error by dynamically allocating memory for phantomDustName
    const char *name = "Phantom Dust";
    phantomDustName = (char *)malloc(strlen(name) + 1);
    if (phantomDustName)
    {
        strcpy(phantomDustName, name);
    }

    const char *description = "A mysterious, almost invisible stardust.";
    phantomDustDescription = (char *)malloc(strlen(description) + 1);
    if (phantomDustDescription)
    {
        strcpy(phantomDustDescription, description);
    }

    phantomDustInfo = malloc(sizeof(struct IngredientInfo));
    if (phantomDustInfo)
    {
        phantomDustInfo->name = phantomDustName;
        phantomDustInfo->description = phantomDustDescription;
    }
}

struct IngredientInfo *get_phantom_dust(void)
{
    return phantomDustInfo;
}

void initialize_ingredients(char *argv[])
{
    for (int i = 0; i < INGREDIENTS; ++i)
    {
        ingredients[i] = (char *)malloc(MAX_INGREDIENT_LENGTH);
        if (ingredients[i])
        {
            strncpy(ingredients[i], argv[i + 1], MAX_INGREDIENT_LENGTH);
            ingredients[i][MAX_INGREDIENT_LENGTH - 1] = '\0'; // Ensure null-termination
        }
    }
}

void free_ingredients(void)
{
    for (int i = 0; i < INGREDIENTS; ++i)
    {
        free(ingredients[i]);
    }
}

void mix_initial_potion(const int first, const int second)
{
    char *ingredient_one = ingredients[first];
    char *ingredient_two = ingredients[second];

    printf("Mixing ingredients %s and %s.\n", ingredient_one, ingredient_two);

    // TODO 1: Fix uninitialized memory error (-> heap-buffer-overflow)
    // Note: 'volatileEssence' should be initialized with "Volatile Essence"
    char *volatileEssence = malloc(MAX_INGREDIENT_LENGTH);
    strncpy(volatileEssence, "Volatile Essence", MAX_INGREDIENT_LENGTH);
    volatileEssence[MAX_INGREDIENT_LENGTH - 1] = '\0';
    printf("Adding %s.\n", volatileEssence);
    free(volatileEssence);
}

void handle_phantom_dust(void)
{
    const struct IngredientInfo *reappearedDust = get_phantom_dust();
    printf("Ingredient Description: %s\n", reappearedDust->description);

    // free(phantomDustInfo->name);
    free(phantomDustInfo->description);
    free(phantomDustInfo);
    // TODO 3: Fix double free()
    // free(phantomDustInfo);
}

int main(int argc, char *argv[])
{
    if (argc != INGREDIENTS + 1)
    {
        fprintf(stderr, "Usage: %s [ingredient1] [ingredient2]\n", argv[0]);
        return 1;
    }
    initialize_ingredients(argv);
    mix_initial_potion(0, 1);
    free_ingredients();
    initialize_phantom_dust();
    printf("A surprise %s has been added!\n", phantomDustName);
    handle_phantom_dust();

    return 0;
}

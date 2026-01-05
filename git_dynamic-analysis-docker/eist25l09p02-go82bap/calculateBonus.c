#include "executeCommand.h"
#include "main.h"


void calculate_bonus(struct employeeInfo *entry)
{
    //calculation of bonus factor
    float bonus_factor = 1000 / ( entry->salary);

    //calculation of grade factor
    float grade_factor = entry->performanceGrade / 10.0;

    //calculate_bonus
    entry->bonus = entry->salary * bonus_factor * grade_factor * 2;
}

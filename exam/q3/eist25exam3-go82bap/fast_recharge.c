#include "fast_recharge.h"

void fast_recharge(system_state* state)
{
	state->battery_level += 2 * BATTERY_ENERGY_UNIT;
}

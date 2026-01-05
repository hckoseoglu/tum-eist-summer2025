package de.tum.in.ase.eist.pizzaheaven;

import java.util.ArrayList;
import java.util.List;

import static org.easymock.EasyMock.expect;
import static org.easymock.EasyMock.replay;
import static org.easymock.EasyMock.verify;
import org.easymock.EasyMockExtension;
import org.easymock.Mock;
import org.easymock.TestSubject;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import de.tum.in.ase.eist.foodpalace.Employee;
import de.tum.in.ase.eist.foodpalace.ShopManager;

@ExtendWith(EasyMockExtension.class)
public class PizzaHeavenTest {

    private final PizzaHeaven restaurant = new PizzaHeaven();
    @Mock
    private Employee maliciousEmployee;
    @TestSubject
    private ShopManager shopManager;

    @Test
    public void testThatTheCorrectTypeOfPizzaIsCreated() {
        final var orderedPizza = restaurant.orderPizza("Margherita", true);
        assertEquals(orderedPizza.getName(), "Margherita Pizza");
        // TODO check that the ordered pizza is of the type that we want
        // TODO check that we can not order a pizza that is not on the menu
        assertThrows(NullPointerException.class, () -> {
            restaurant.orderPizza("asd", true);
        });
    }

    @Test
    public void testThatTakeawayPizzasAreBoxed() {
        final var pizza = restaurant.orderPizza("Bufalina", true);
        final var unboxedPizza = restaurant.orderPizza("Bufalina", false);
        // TODO check that pizzas are boxed/unboxed
        assertTrue(pizza.isBoxed());
        assertFalse(unboxedPizza.isBoxed());
    }

    @Test
    public void infiltrateAniruddhsRestaurant() {
        // TODO change name
        expect(maliciousEmployee.getName()).andReturn("Worker");
        expect(maliciousEmployee.isQualified()).andReturn(true);
        // TODO prepare the mock here (don't forget to replay it)
        replay(maliciousEmployee);
        // TODO initialize shopManager with maliciousEmployee
        List<Employee> list = new ArrayList<>();
        list.add(maliciousEmployee);
        shopManager = new ShopManager(list);
        // TODO test for yourself that the mock works as expected by observing the output of the shopManager.testCurry() method
        assertDoesNotThrow(() -> {
            shopManager.testCurry();
        });
        // TODO Don't forget to verify the mock!
        verify(maliciousEmployee);
    }
}

package de.tum.in.ase.eist;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import de.tum.in.ase.eist.model.Person;
import de.tum.in.ase.eist.repository.PersonRepository;
import de.tum.in.ase.eist.service.PersonService;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestDatabase
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
@AutoConfigureMockMvc
class PersonServiceTest {
    @Autowired
    private PersonService personService;
    @Autowired
    private PersonRepository personRepository;

    @Test
    void testAddPerson() {
        var person = new Person();
        person.setFirstName("Max");
        person.setLastName("Mustermann");
        person.setBirthday(LocalDate.now());

        personService.save(person);

        assertEquals(1, personRepository.findAll().size());
    }

    @Test
    void testDeletePerson() {
        var person = new Person();
        person.setFirstName("Max");
        person.setLastName("Mustermann");
        person.setBirthday(LocalDate.now());

        person = personRepository.save(person);

        personService.delete(person);

        assertTrue(personRepository.findAll().isEmpty());
    }

    @Test
    void testAddParent() {

        var parent = new Person();
        parent.setFirstName("Max");
        parent.setLastName("Mustermann");
        parent.setBirthday(LocalDate.now());
        personService.save(parent);

        var child = new Person();
        child.setFirstName("Erika");
        child.setLastName("Mustermann");
        child.setBirthday(LocalDate.now());
        personService.save(child);
        
        personService.addParent(child, parent);
        
       Optional<Person> updatedParent = personRepository.findWithChildrenById(parent.getId());

        // assert not null
        //assertTrue(updatedParent != null);
        assertFalse(updatedParent.isEmpty());

        assertEquals(1, updatedParent.get().getChildren().size());


    }


   /*  @Test
    void testAddThreeParents() {
        var child = new Person();
        child.setFirstName("Erika");
        child.setLastName("Mustermann");
        child.setBirthday(LocalDate.now());
        child = personRepository.save(child);

        var parent1 = new Person();
        parent1.setFirstName("Max");
        parent1.setLastName("Mustermann");
        parent1.setBirthday(LocalDate.now());
        parent1 = personRepository.save(parent1);

        var parent2 = new Person();
        parent2.setFirstName("Erika");
        parent2.setLastName("Mustermann");
        parent2.setBirthday(LocalDate.now());
        parent2 = personRepository.save(parent2);

        var parent3 = new Person();
        parent3.setFirstName("Hans");
        parent3.setLastName("Mustermann");
        parent3.setBirthday(LocalDate.now());
        parent3 = personRepository.save(parent3);

        child = personService.addParent(child, parent1);
        child = personService.addParent(child, parent2);

        assertEquals(2, child.getParents().size());
        assertTrue(child.getParents().contains(parent1));
        assertTrue(child.getParents().contains(parent2));
        assertEquals(1, parent1.getChildren().size());
        assertTrue(parent1.getChildren().contains(child));
        assertEquals(1, parent2.getChildren().size());
        assertTrue(parent2.getChildren().contains(child));
        try {
            child = personService.addParent(child, parent3);
        } catch (Exception e) {
            assertTrue(e instanceof ResponseStatusException);
            assertEquals(HttpStatus.BAD_REQUEST, ((ResponseStatusException) e).getStatusCode());
        }
        //


    } */
}

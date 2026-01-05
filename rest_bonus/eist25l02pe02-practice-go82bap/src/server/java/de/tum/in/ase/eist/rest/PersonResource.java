package de.tum.in.ase.eist.rest;

import java.util.List;
import java.util.UUID;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import de.tum.in.ase.eist.model.Person;
import de.tum.in.ase.eist.service.PersonService;
import de.tum.in.ase.eist.util.PersonSortingOptions;
import de.tum.in.ase.eist.util.PersonSortingOptions.SortField;
import de.tum.in.ase.eist.util.PersonSortingOptions.SortingOrder;

@RestController
@RequestMapping(consumes = {MediaType.APPLICATION_JSON_VALUE}, produces = {MediaType.APPLICATION_JSON_VALUE})
public class PersonResource {

    private final PersonService personService;

    public PersonResource(PersonService personService) {
        this.personService = personService;
    }

    // TODO Part 1: Implement the specified endpoints here
    @PostMapping("persons")
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        if (person.getId() != null) {
            return ResponseEntity.badRequest().build();
        }
        var saved = personService.savePerson(person);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("persons/{personId}")
    public ResponseEntity<Person> updatePerson(@PathVariable UUID personId, @RequestBody Person person) {
        if (person.getId() != null && !person.getId().equals(personId)) {
            return ResponseEntity.badRequest().build();
        }
        person.setId(personId);
        var saved = personService.savePerson(person);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("persons/{personId}")
    public ResponseEntity<Void> deletePerson(@PathVariable UUID personId) {
        try {
            personService.deletePerson(personId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("persons")
    public ResponseEntity<List<Person>> getAllPersons(
            @RequestParam(value = "sortField", required = false, defaultValue = "ID") SortField sortingField,
            @RequestParam(value = "sortingOrder", required = false, defaultValue = "ASCENDING") SortingOrder sortingOrder) {

        return ResponseEntity.ok(personService.getAllPersons(new PersonSortingOptions(sortingOrder, sortingField)));
    }
}

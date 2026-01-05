package de.tum.in.ase.eist.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import de.tum.in.ase.eist.model.Person;
import de.tum.in.ase.eist.util.PersonSortingOptions;

@Service
public class PersonService {
    // do not change this

    private final List<Person> persons;

    public PersonService() {
        this.persons = new ArrayList<>();
    }

    public Person savePerson(Person person) {
        var optionalPerson = persons.stream().filter(existingPerson -> existingPerson.getId().equals(person.getId())).findFirst();
        if (optionalPerson.isEmpty()) {
            person.setId(UUID.randomUUID());
            persons.add(person);
            return person;
        } else {
            var existingPerson = optionalPerson.get();
            existingPerson.setFirstName(person.getFirstName());
            existingPerson.setLastName(person.getLastName());
            existingPerson.setBirthday(person.getBirthday());
            return existingPerson;
        }
    }

    public void deletePerson(UUID personId) {
        this.persons.removeIf(person -> person.getId().equals(personId));
    }

    public List<Person> getAllPersons(PersonSortingOptions sortingOptions) {
        // TODO Part 3: Add sorting here
        ArrayList<Person> copy = new ArrayList<>();
        for (Person p : this.persons) {
            copy.add(p);
        }

        // Sort based on the sorting options
        copy.sort((person1, person2) -> {
            int comparison = 0;

            switch (sortingOptions.getSortField()) {
                case ID:
                    comparison = person1.getId().compareTo(person2.getId());
                    break;
                case FIRST_NAME:
                    comparison = person1.getFirstName().compareTo(person2.getFirstName());
                    break;
                case LAST_NAME:
                    comparison = person1.getLastName().compareTo(person2.getLastName());
                    break;
                case BIRTHDAY:
                    comparison = person1.getBirthday().compareTo(person2.getBirthday());
                    break;
            }

            // If descending order, reverse the comparison
            if (sortingOptions.getSortingOrder() == PersonSortingOptions.SortingOrder.DESCENDING) {
                comparison = -comparison;
            }

            return comparison;
        });

        return copy;
    }
}

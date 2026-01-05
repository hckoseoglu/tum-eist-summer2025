package de.tum.in.ase.eist;

import java.time.LocalDate;

import static org.easymock.EasyMock.createMock;
import static org.easymock.EasyMock.expect;
import static org.easymock.EasyMock.replay;
import static org.easymock.EasyMock.verify;
import org.easymock.Mock;
import org.easymock.TestSubject;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import de.tum.in.ase.eist.customExceptions.InvalidDataException;
import de.tum.in.ase.eist.model.Absence;
import de.tum.in.ase.eist.model.Person;
import de.tum.in.ase.eist.repository.AbsenceRepository;
import de.tum.in.ase.eist.service.AbsenceService;
import de.tum.in.ase.eist.service.MailService;
import de.tum.in.ase.eist.service.PersonService;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureTestDatabase
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class AbsenceServiceTest {

    @TestSubject
    private AbsenceService absenceService;
    @Autowired
    private AbsenceRepository absenceRepository;
    @Autowired
    private PersonService personService;
    @Autowired
    private PersonBuilder personBuilder;
    @Mock
    private MailService mailServiceMock;

    @BeforeEach
    void setUp() {
        mailServiceMock = createMock(MailService.class);
        absenceService = new AbsenceService(absenceRepository, personService, mailServiceMock);
    }

    @Test
    void testSaveAbsence() {
        // You can use the PersonBuilder to instantiate and insert a Person into the database
        Person person = personBuilder
                .withFirstName("Max")
                .withLastName("Mustermann")
                .withIsInstructor(false)
                .build();

        /**
         * TODO: Write a test to test the saveAbsence(...) method and utilize
         * the absenceRepository to check if saved correctly
         *
         */
        Absence absence = new Absence();
        absence.setComment("");
        absence.setDate(LocalDate.now());
        absence.setPerson(person);

        var returned = absenceService.save(absence);
        var absences = absenceRepository.findAbsencesByPersonId(person.getId());
        assertTrue(absences.get(0).equals(returned));
    }

    @Test
    void testSaveAbsenceOnSameDate() {
        /**
         * TODO: Instantiate a duplicate Absence object for a Person and save it
         * Tip: use assertThrows to ensure that the InvalidDataException is
         * thrown correctly
         */

        // You can use the PersonBuilder to instantiate and insert a Person into the database
        Person person = personBuilder
                .withFirstName("Max")
                .withLastName("Mustermann")
                .withIsInstructor(false)
                .build();

        Absence absence = new Absence();
        absence.setComment("");
        absence.setDate(LocalDate.now());
        absence.setPerson(person);

        Absence absence2 = new Absence();
        absence2.setComment("");
        absence2.setDate(LocalDate.now());
        absence2.setPerson(person);

        absenceService.save(absence);
        assertThrows(InvalidDataException.class, () -> {
            absenceService.save(absence2);
        });
    }

    @Test
    void testSubmitAbsenceAlertInstructor() {

/**
         * TODO: Mock mailService.sendMail(...) to ensure that the method is
         * used correctly Tip: with expect(...).andReturn(...) you can record
         * the behaviour of a mocked class Use replay(...) to play the recorded
         * behaviour Use verify(...) to check if the mock is called
         */
        Person student = personBuilder
        .withFirstName("stuMax")
        .withLastName("Mustermann")
        .withIsInstructor(false)
        .build();

        Person teacher = personBuilder
        .withFirstName("stuMax")
        .withLastName("Mustermann")
        .withIsInstructor(true)
        .build();

        Absence absence = new Absence();
        absence.setComment("");
        absence.setDate(LocalDate.now());
        absence.setPerson(student);

        var instructors = personService.getInstructors();

        expect(mailServiceMock.sendMail(instructors, absence)).andReturn(true);
        replay(mailServiceMock);

        assertDoesNotThrow(() -> {
            absenceService.submitAbsence(absence, true);
        });

        verify(mailServiceMock);

    }

    @Test
    void testSubmitAbsenceDoesNotAlertInstructor() {
        /**
         * TODO: Mock mailService.sendMail(...) to ensure that the instructor is
         * not alerted Tip: By not specifying the behaviour of the mock you can
         * afterwards verify if a method was NOT called Don't forget to use
         * replay!
         */

         Person student = personBuilder
        .withFirstName("stuMax")
        .withLastName("Mustermann")
        .withIsInstructor(false)
        .build();

        Person teacher = personBuilder
        .withFirstName("stuMax")
        .withLastName("Mustermann")
        .withIsInstructor(true)
        .build();

        Absence absence = new Absence();
        absence.setComment("");
        absence.setDate(LocalDate.now());
        absence.setPerson(student);

        var instructors = personService.getInstructors();

        replay(mailServiceMock);

        assertDoesNotThrow( () -> {
            absenceService.submitAbsence(absence, false);
        });

        verify(mailServiceMock);

    }
}

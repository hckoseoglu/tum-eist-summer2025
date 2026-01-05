package de.tum.cit.dse.eist;

import org.easymock.Mock;
import org.easymock.TestSubject;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import de.tum.cit.dse.eist.data.Student;
import de.tum.cit.dse.eist.data.Tutorial;
import de.tum.cit.dse.eist.exceptions.TutorialAlreadyExistsException;
import de.tum.cit.dse.eist.exceptions.TutorialNotFoundException;

// DO NOT change method names.
class TestTutorialService {

    @TestSubject
    private TutorialService service;
    private String name = "name";
    private int available = 2;

    @Mock
    TutorialObserver obs;

    @BeforeEach
    void setUp() {
        // TODO: setup
        // Hint: EasyMock
        service = new TutorialService();
        obs = new TutorialDashboard();
    }

    @Test
    void addTutorialSuccess() {
        // TODO 2
        assertDoesNotThrow(() -> {
            service.addTutorial(name, available);
        });
    }

    @Test
    void addTutorialDuplicateNameThrowsException() {
        // TODO 2
        service.addTutorial(name, available);
        assertThrows(TutorialAlreadyExistsException.class, () -> {
            service.addTutorial(name, available);
        });
    }

    @Test
    void tryRegisterStudentSuccess() {
        // TODO 2
        Tutorial t = new Tutorial("", 1);
        service.addTutorial(t.name, t.getAvailableSlots());
        Student s = new Student("name", "name", "name");
        assertTrue(service.tryRegisterStudent(t.name, s));
        assertTrue(service.getTutorial(t.name).getRegisteredStudents().contains(s));
    }

    @Test
    void tryRegisterStudentTutorialFullReturnsFalse() {
        // TODO 2
        Tutorial t = new Tutorial("", 0);
        service.addTutorial(t.name, t.getAvailableSlots());
        int av = t.getAvailableSlots();
        Student s = new Student("name", "name", "name");
        assertFalse(service.tryRegisterStudent(t.name, s));
        int av2 = service.getTutorial(t.name).getAvailableSlots();
        assertEquals(av, av2);
    }

    @Test
    void tryUnregisterStudentSuccess() {
        // TODO 2
        Tutorial t = new Tutorial("", 1);
        service.addTutorial(t.name, t.getAvailableSlots());
        int av = t.getAvailableSlots();
        Student s = new Student("name", "name", "name");
        assertTrue(service.tryRegisterStudent(t.name, s));
        assertTrue(service.tryUnregisterStudent(t.name, s));
        int av2 = service.getTutorial(t.name).getAvailableSlots();
        assertEquals(av, av2);
    }

    @Test
    void tryUnregisterStudentStudentNotRegisteredReturnsFalse() {
        Tutorial t = new Tutorial("", 1);
        service.addTutorial(t.name, t.getAvailableSlots());
        int av = t.getAvailableSlots();
        Student s = new Student("name", "name", "name");
        assertFalse(service.tryUnregisterStudent(t.name, s));
        int av2 = service.getTutorial(t.name).getAvailableSlots();
        assertEquals(av, av2);

    }

    @Test
    void getTutorialNonExistentThrowsException() {
        // TODO 2
        Tutorial t = new Tutorial("", 1);
        assertThrows(TutorialNotFoundException.class, () -> {
            service.getTutorial(t.name);
        });
    }
}

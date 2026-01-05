package de.tum.cit.dse.eist;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import de.tum.cit.dse.eist.data.Student;
import de.tum.cit.dse.eist.data.Tutorial;
import de.tum.cit.dse.eist.exceptions.TutorialAlreadyExistsException;
import de.tum.cit.dse.eist.exceptions.TutorialNotFoundException;

public class TutorialService {

    // TODO 1.1
    private HashMap<String, Tutorial> tutorials;
    private List<TutorialObserver> observers;

    public TutorialService() {
        tutorials = new HashMap<>();
        observers = new ArrayList<>();
    }

    public synchronized void addObserver(TutorialObserver observer) { // TODO 1.2
        observers.add(observer);
        for (Tutorial t : tutorials.values()) {
            int available = t.getAvailableSlots();
            String name = t.name;
            observer.update(name, available);
        }
    }

    public synchronized void removeObserver(TutorialObserver observer) { // TODO 1.2
        observers.remove(observer);
    }

    private synchronized void notifyObservers(String tutorialName, int availableSlots) { // TODO 1.2
        for (TutorialObserver t : observers) {
            t.update(tutorialName, availableSlots);
        }
    }

    public synchronized void addTutorial(String name, int availableSlots) { // TODO 1.2
        if (tutorials.containsKey(name)) {
            throw new TutorialAlreadyExistsException("");
        }
        Tutorial tutorial = new Tutorial(name, availableSlots);
        tutorials.put(name, tutorial);
    }

    public synchronized boolean tryRegisterStudent(String tutorialName, Student student) { // TODO 1.2
        if (!tutorials.containsKey(tutorialName)) {
            throw new TutorialNotFoundException("");
        }
        Tutorial tut = tutorials.get(tutorialName);
        boolean res = tut.signup(student);
        if (!res) {
            return false;
        }
        notifyObservers(tutorialName, tut.getAvailableSlots());
        return true;
    }

    public synchronized boolean tryUnregisterStudent(String tutorialName, Student student) { // TODO 1.2
        if (!tutorials.containsKey(tutorialName)) {
            throw new TutorialNotFoundException("");
        }
        Tutorial tut = tutorials.get(tutorialName);
        boolean res = tut.unregister(student);
        if (!res) {
            return false;
        }
        notifyObservers(tutorialName, tut.getAvailableSlots());
        return true;
    }

    public synchronized Tutorial getTutorial(String tutorialName) { // TODO 1.2
        if (!tutorials.containsKey(tutorialName)) {
            throw new TutorialNotFoundException("");
        }

        return tutorials.get(tutorialName);
    }
}

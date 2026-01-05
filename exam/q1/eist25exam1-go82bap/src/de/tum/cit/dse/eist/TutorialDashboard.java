package de.tum.cit.dse.eist;

import java.util.HashMap;
import java.util.Map;

// TODO 1.1
public class TutorialDashboard implements TutorialObserver {

    private HashMap<String, Integer> tutorialSlots;

    @Override
    public void update(String tutorialName, int availableSlots) {
        tutorialSlots.put(tutorialName, availableSlots);
    }

    public int getAvailableSlots(String tutorialName) { // TODO 1.3
        if (tutorialSlots.containsKey(tutorialName)) {
            tutorialSlots.get(tutorialName);
        }
        return 0;
    }

    public String formatDashboard() { // TODO 1.3
        StringBuilder result = new StringBuilder();
        result.append("Current Dashboard State:\n");
        tutorialSlots.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(entry -> {
            String s = entry.getKey() + ": " + entry.getValue() + " slots available";
            result.append(s);
        });
        return result.toString();
    }
}

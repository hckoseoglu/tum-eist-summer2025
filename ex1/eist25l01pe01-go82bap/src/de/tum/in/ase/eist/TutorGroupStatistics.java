package de.tum.in.ase.eist;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class TutorGroupStatistics {

    private TutorGroupStatistics() {

    }

    public static double averageDuration(Stream<TutorGroupMeeting> meetingStream) {
        return meetingStream
                .mapToLong(meeting -> meeting.getTimeSlot().getDuration().getSeconds())
                .average()
                .orElse(0);
    }

    public static Set<Skill> repeatedSkills(Stream<TutorGroupMeeting> meetings) {
        // Convert the stream of meetings to a list of skills
        List<Skill> skillList = meetings
                .map(meeting -> meeting.getSkillToPractise())
                .collect(Collectors.toList());

        // Create a set to hold the repeated skills
        Set<Skill> repeatedSkills = new HashSet<>();

        // For each unique skill, check if it appears more than once
        skillList.stream()
                .distinct()
                .forEach(skill -> {
                    if (Collections.frequency(skillList, skill) > 1) {
                        repeatedSkills.add(skill);
                    }
                });

        return repeatedSkills;
    }
}

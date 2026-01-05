package de.tum.in.ase.eist;

import de.tum.TutorGroupMeeting;

public class PhysicalTutorGroupMeeting extends TutorGroupMeeting {

    private final String room;

    public PhysicalTutorGroupMeeting(TimeSlot timeSlot, TutorGroup tutorGroup, Skill skillToPractice, String room) {
        super(timeSlot, tutorGroup, skillToPractice);
        this.room = room;
    }

    public String getRoom() {
        return room;
    }

    @Override
    protected void welcomeStudents() {
        Student tutor = getTutorGroup().getTutor();
        tutor.say("Welcome to the physical tutor meeting");
        tutor.say("Thank you for coming to " + room + " today.");
    }

    @Override
    protected void sayGoodbye() {
        Student tutor = getTutorGroup().getTutor();
        tutor.say("Thank you that you have participated in " + room + " today.");
        tutor.say("See you next time!");
    }

}

package de.tum.in.ase.eist;

public class LocalTutorGroupMeeting extends TutorGroupMeeting {

    private String room;

    public LocalTutorGroupMeeting(FixedDateTimeSlot timeSlot, TutorGroup tutorGroup, Skill skillToPractise, String room) {
        super(timeSlot, tutorGroup, skillToPractise);
        this.room = room;
    }

		@Override
    public void practise() {
        String firstMsg = "Thank you for coming to " + this.room + " today.";
        getTutorGroup().getTutor().say(firstMsg);
        for (Student student : getTutorGroup().getStudents()) {
            student.learnSkill(getSkillToPractise());
        }
        String seoncMsg = "See you next time!";
        getTutorGroup().getTutor().say(seoncMsg);
    }

    public String getRoom() {
        return room;
    }
}

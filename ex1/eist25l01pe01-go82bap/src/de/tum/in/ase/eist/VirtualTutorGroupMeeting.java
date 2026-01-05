package de.tum.in.ase.eist;

public class VirtualTutorGroupMeeting extends TutorGroupMeeting {

    private String url;

    public VirtualTutorGroupMeeting(FixedDateTimeSlot timeSlot, TutorGroup tutorGroup, Skill skillToPractise, String url) {
        super(timeSlot, tutorGroup, skillToPractise);
        this.url = url;
    }

    @Override
    public void practise() {
        String firstMsg = "Thank you for joining using " + this.url + " today.";
        getTutorGroup().getTutor().say(firstMsg);
        // Access the students set of the parent class TutorGroup
        // and print the names of the students
        for (Student student : getTutorGroup().getStudents()) {
            student.learnSkill(getSkillToPractise());
        }
        String secondMsg = "See you next time!";
        getTutorGroup().getTutor().say(secondMsg);
    }

    public String getUrl() {
        return url;
    }
}

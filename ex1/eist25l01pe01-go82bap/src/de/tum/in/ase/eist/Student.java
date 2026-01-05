package de.tum.in.ase.eist;

import java.util.HashSet;
import java.util.Set;

public class Student extends Person {

    private String matriculationNumber;
    private int semester;
    private StudyLevel studyLevel;
    private Set<String> knowledge;
    private Set<Skill> skills;

    public Student(String name, int age, String tumId, String matriculationNumber,
            StudyLevel studyLevel, int semester) {
        super(name, age, tumId);
        this.matriculationNumber = matriculationNumber;
        this.semester = semester;
        this.studyLevel = studyLevel;
        this.knowledge = new HashSet<>();
        this.skills = new HashSet<>();
    }

    public void acquireKnowledge(String knowledge) {
        this.knowledge.add(knowledge);
    }

    public void learnSkill(Skill skill) {
        this.skills.add(skill);
    }

    public final String getMatriculationNumber() {
        return matriculationNumber;
    }

    public final int getSemester() {
        return semester;
    }

    public final StudyLevel getStudyLevel() {
        return studyLevel;
    }

    public final Set<String> getKnowledge() {
        return knowledge;
    }

    public final Set<Skill> getSkills() {
        return skills;
    }
}

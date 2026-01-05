package de.tum.in.ase.eist;

public abstract class Person {

    private String name;
    private int age;
    private String tumId;

    public Person(String name, int age, String tumId) {
        this.name = name;
        this.age = age;
        this.tumId = tumId;
    }

    public final void say(String message) {
        System.out.println(this.name + " said: " + message);
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getTumId() {
        return tumId;
    }
}

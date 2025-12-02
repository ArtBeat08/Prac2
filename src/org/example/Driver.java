package org.example;

public class Driver {
    public String name;
    public int experienceYears;

    public Driver(String name, int experienceYears) {
        this.name = name;
        this.experienceYears = experienceYears;
    }

    public void drive() {
    }

    public void reportIssue(String issueText) {
    }

    @Override
    public String toString() {
        return "Driver{" +
                "name='" + name + '\'' +
                ", experienceYears=" + experienceYears +
                '}';
    }
}

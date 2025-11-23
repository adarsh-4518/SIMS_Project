// File: src/java/com/sims/model/Student.java

package com.sims.model;

import java.util.List;

public class Student {
    private String name;
    private String registrationNumber;
    private List<String> subjects; // To handle multiple selected values (list box)

    // Constructor
    public Student(String name, String registrationNumber, List<String> subjects) {
        this.name = name;
        this.registrationNumber = registrationNumber;
        this.subjects = subjects;
    }

    // Getters (Setters are optional for this mini-project)
    public String getName() {
        return name;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public List<String> getSubjects() {
        return subjects;
    }
}
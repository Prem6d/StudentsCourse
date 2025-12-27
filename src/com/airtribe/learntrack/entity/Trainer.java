package com.airtribe.learntrack.entity;

public class Trainer extends Person {
    private String firstName;
    private String lastName;

    private String expertise;

    public Trainer(String firstname, String lastName, String expertise) {
        super(firstname, lastName);
        this.expertise = expertise;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    public void getDisplayName() {
        return firstName + " " + lastName + " - " + expertise;
    }
}

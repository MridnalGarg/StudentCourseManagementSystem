package com.mridnal.learntrack.entity;

public class Person {
    private String firstName;
    private String lastName;
    private String email;

    public Person() {
        super();
    }

    public Person(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    // Display Method to show the details of the person
    public void displayDetails() {
        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Email: " + email);

    }

    // Getters and Setters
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFullName() {
        if (this.firstName == null && this.lastName == null) {
            return "";
        }
        if (this.firstName == null) return this.lastName;
        if (this.lastName == null) return this.firstName;

        return this.firstName + " " + this.lastName;
    }
}

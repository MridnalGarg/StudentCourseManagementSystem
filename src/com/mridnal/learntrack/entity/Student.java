package com.mridnal.learntrack.entity;

public class Student extends Person {
    private int id;
    private String batch;
    private boolean active;

    public Student() {
        super();
    }

    public Student(int id, String firstName, String lastName, String email) {
        super(firstName, lastName, email);
        this.id = id;
        this.batch = batch;
        this.active = true;
    }

    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(firstName, lastName, email);
        this.id = id;
        this.batch = batch;
        this.active = true;
    }

    @Override
    public void displayDetails() {
        System.out.println("--- Student Details ---");
        System.out.println("ID: " + id);
        System.out.println("Name: " + getFirstName() + " " + getLastName());
        System.out.println("Email: " + getEmail());
        System.out.println("Batch: " + batch);
        System.out.println("Status: " + (active ? "Active" : "Inactive"));
        System.out.println("-----------------------");
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

}
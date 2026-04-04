package com.mridnal.learntrack.service;

import com.mridnal.learntrack.entity.Student;
import com.mridnal.learntrack.exception.EntityNotFoundException;
import com.mridnal.learntrack.exception.InvalidParamException;
import com.mridnal.learntrack.util.IdGenerator;
import com.mridnal.learntrack.util.InputValidator;

import java.util.List;

public class StudentService {

    public void addStudent(String firstName, String lastName, String email){
        
        if (!InputValidator.isValidName(firstName)) {
            throw new IllegalArgumentException("First name cannot be empty.");
        }
        if (!InputValidator.isValidName(lastName)) {
            throw new IllegalArgumentException("Last name cannot be empty.");
        }
        if (!InputValidator.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email address.");
        }

        // Check if the student email already exists.
        for (Student s : InMemoryStore.getStudents()) {
            if (s.getEmail().equalsIgnoreCase(email)) {
                throw new InvalidParamException("Student with email " + email + " already exists.");
            }
        }

        Student student = new Student(
            IdGenerator.getNextStudentId(),
            firstName, 
            lastName, 
            email
        );
        InMemoryStore.addStudent(student);
        InMemoryStore.logger.info("Student added successfully!");
    }

    public List<Student> getAllStudents() {
        List<Student> students = InMemoryStore.getStudents();

        if (students.isEmpty()) {
            InMemoryStore.logger.info("No students found.");
            return students;
        }

        return students;
    }

    public Student getStudentDetailsById(int studentId){
        for(Student student : InMemoryStore.getStudents()){
            if(student.getId() == studentId){
                return student;
            }
        }
        throw new EntityNotFoundException("Student with ID " + studentId + " not found.");
    }

    public Student getStudentDetailsByEmail(String email){
        for(Student student : InMemoryStore.getStudents()){
            if(student.getEmail().equalsIgnoreCase(email)){
                return student;
            }
        }
        throw new EntityNotFoundException("Student with email " + email + " not found.");
    }
}

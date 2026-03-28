package com.mridnal.learntrack.service;

import com.mridnal.learntrack.entity.Course;
import com.mridnal.learntrack.exception.EntityNotFoundException;
import com.mridnal.learntrack.exception.InvalidParamException;
import com.mridnal.learntrack.util.IdGenerator;
import com.mridnal.learntrack.util.InputValidator;

public class CourseService {
    public void registerCourse(String courseName, String description, int durationInWeeks) {
        
        if(!InputValidator.isValidCourseName(courseName)) {
            throw new IllegalArgumentException("Course name cannot be empty.");
        }

        for (Course c : InMemoryStore.getCourses()) {
            if (c.getCourseName().equalsIgnoreCase(courseName)) {
                throw new InvalidParamException("Course with name " + courseName + " already exists.");
            }
        }

        Course course = new Course(
            IdGenerator.getNextCourseId(),
            courseName, 
            description, 
            durationInWeeks
        );

        InMemoryStore.addCourse(course);
        System.out.println("Course registered successfully!");
    }

    public void displayAllCourses() {
        if(InMemoryStore.getCourses().isEmpty()){
            System.out.println("No courses available.");
            return;
        }
        
        for (Course course : InMemoryStore.getCourses()) {
            System.out.println("---------------------------");
            System.out.println("Course ID: " + course.getId());
            System.out.println("Course Name: " + course.getCourseName());
            System.out.println("Description: " + course.getDescription());
            System.out.println("Duration (weeks): " + course.getDurationInWeeks());
            System.out.print("Course Status: ");
            if(course.isActive()){ System.out.println("Active");
            } else { System.out.println("Inactive"); }
            System.out.println("---------------------------");
        }
    }

    public Course getCourseById(int courseId) {
        for (Course course : InMemoryStore.getCourses()) {
            if (course.getId() == courseId) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course with ID " + courseId + " was not found.");
    }

    public Course getCourseByName(String courseName) {
        for (Course course : InMemoryStore.getCourses()) {
            if (course.getCourseName().equalsIgnoreCase(courseName)) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course name \"" + courseName + "\" was not found."); // or throw an exception if preferred
    }

    public void updateCourseStatus(String courseName, boolean active) {
        Course course = getCourseByName(courseName);
        course.setActive(active);
        System.out.println(("Course status updated successfully!"));
    }

    public void updateCourseDetails(String courseName, String description, int durationInWeeks) {
        Course course = getCourseByName(courseName);
        course.setDescription(description);
        course.setDurationInWeeks(durationInWeeks);
        System.out.println("Course details updated successfully!");
    }
    
}

package com.mridnal.learntrack.service;

import com.mridnal.learntrack.entity.Course;
import com.mridnal.learntrack.exception.EntityNotFoundException;
import com.mridnal.learntrack.exception.InvalidParamException;
import com.mridnal.learntrack.util.IdGenerator;
import com.mridnal.learntrack.util.InputValidator;

public class CourseService {
    public void registerCourse(String courseName, String description, int durationInWeeks) {
        
        if(!InputValidator.isValidCourseName(courseName)) {
            throw new InvalidParamException("Course name cannot be empty.");
        }

        if(!InputValidator.isValidDuration(durationInWeeks)){
            throw new InvalidParamException("Course duration should be within the range [1,52].");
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
        InMemoryStore.logger.info("Course registered successfully!");
    }

    public void displayAllCourses() {
        if(InMemoryStore.getCourses().isEmpty()){
            InMemoryStore.logger.info("No courses available.");
            return;
        }
        printCourseDetails();
    }

    private void printCourseDetails(){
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
        InMemoryStore.logger.info("Course status updated successfully!");
    }

    public void updateCourseDetails(String courseName, String description, int durationInWeeks) {
        Course course = getCourseByName(courseName);
        course.setDescription(description);
        course.setDurationInWeeks(durationInWeeks);
        InMemoryStore.logger.info("Course details updated successfully!");
    }
    
}

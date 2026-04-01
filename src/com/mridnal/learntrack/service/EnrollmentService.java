package com.mridnal.learntrack.service;

import com.mridnal.learntrack.entity.Course;
import com.mridnal.learntrack.entity.Enrollment;
import com.mridnal.learntrack.entity.Student;
import com.mridnal.learntrack.enums.EnrollmentStatus;
import com.mridnal.learntrack.exception.EntityNotFoundException;
import com.mridnal.learntrack.exception.InvalidParamException;
import com.mridnal.learntrack.util.IdGenerator;

import java.time.LocalDateTime;

public class EnrollmentService {
    
    public void enrollStudent(int studentId, int courseId){

        // Check if the IDs are invalid
        if (studentId <= 0 || courseId <= 0) {
            throw new InvalidParamException("Student ID and Course ID must be positive integers.");
        }

        // Check if the student is already enrolled
        for (Enrollment e : InMemoryStore.getEnrollments()) {
            if (e.getStudentId() == studentId) {
                if(e.getCourseId() == courseId){
                    throw new InvalidParamException("Student is already enrolled in this course.");
                }
            }
        }

        Enrollment enrollment = new Enrollment(
            studentId,
            courseId,
            LocalDateTime.now(),
            EnrollmentStatus.ACTIVE
        );
        
        InMemoryStore.addEnrollment(enrollment);
        InMemoryStore.logger.info("Student enrolled successfully!");
    }

    public void displayAllEnrollmentsInCourse(int courseId) {

        final CourseService courseService = new CourseService();
        final StudentService studentService = new StudentService();
        int enrollmentCount = 0;

        try {
            Course course = courseService.getCourseById(courseId);
            System.out.println("Course: " + course.getCourseName());
            for (Enrollment enrollment : InMemoryStore.getEnrollments()) {
                Student student = studentService.getStudentDetailsById(enrollment.getStudentId());
                if (enrollment.getCourseId() == courseId) {
                    ++enrollmentCount;
                    System.out.println(student.getId() + " : " + student.getFirstName() + " " + student.getLastName());
                }
                if(enrollmentCount == 0){
                    InMemoryStore.logger.info("There are no enrollments for the " + course.getCourseName() + " course.");
                }
            }
        } catch (EntityNotFoundException e) {
            throw new EntityNotFoundException("Enrollment with Course ID " + courseId + " has an invalid reference: " + e.getMessage());
        }
    }

    public void displayAllStudentEnrolledCourses(int studentId) {
        final CourseService courseService = new CourseService();
        final StudentService studentService = new StudentService();
        int enrollmentCount = 0;

        try {
            Student student = studentService.getStudentDetailsById(studentId);
            System.out.println("Student Name: " + student.getFullName());
            for (Enrollment enrollment : InMemoryStore.getEnrollments()) {
                Course course = courseService.getCourseById(enrollment.getCourseId());
                if (enrollment.getStudentId() == studentId) {
                    ++enrollmentCount;
                    System.out.println(course.getId() + " : " + course.getCourseName());
                }
                if(enrollmentCount == 0){
                    InMemoryStore.logger.info("There are no enrollments for the student " + student.getFullName() + ".");
                }
            }
        } catch (EntityNotFoundException e) {
            throw new EntityNotFoundException("Invalid Reference: " + e.getMessage());
        }
    }

    public void updateEnrollmentStatus(int enrollmentId, EnrollmentStatus newStatus) {
        for (Enrollment enrollment : InMemoryStore.getEnrollments()) {
            if (enrollment.getId() == enrollmentId) {
                enrollment.setStatus(newStatus);
                return;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found.");
    }
}

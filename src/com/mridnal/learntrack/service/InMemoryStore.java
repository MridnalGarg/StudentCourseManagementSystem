package com.mridnal.learntrack.service;

import com.mridnal.learntrack.entity.Course;
import com.mridnal.learntrack.entity.Enrollment;
import com.mridnal.learntrack.entity.Student;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class InMemoryStore {

    public static final Logger logger = Logger.getLogger(Logger.GLOBAL_LOGGER_NAME);

    public static final List<Student> studentList = new ArrayList<>();
    public static final List<Course> courseList = new ArrayList<>();
    public static final List<Enrollment> enrollmentList = new ArrayList<>();

    private InMemoryStore() {
    }

    public static void addStudent(Student student) {
        studentList.add(student);
    }

    public static List<Student> getStudents() {
        return studentList;
    }

    public static void addCourse(Course course) {
        courseList.add(course);
    }

    public static List<Course> getCourses() {
        return courseList;
    }

    public static void addEnrollment(Enrollment enrollment) {
        enrollmentList.add(enrollment);
    }

    public static List<Enrollment> getEnrollments() {
        return enrollmentList;
    }
}

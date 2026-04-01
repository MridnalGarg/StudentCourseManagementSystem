package com.mridnal.learntrack.entity;

import java.time.LocalDateTime;

import com.mridnal.learntrack.util.IdGenerator;
import com.mridnal.learntrack.enums.EnrollmentStatus;

public class Enrollment {
    private int id;
    private int studentId;
    private int courseId;
    private LocalDateTime enrollmentDate;
    private EnrollmentStatus status;

    public Enrollment() {
    }

    public Enrollment(int studentId, int courseId, LocalDateTime enrollmentDate, EnrollmentStatus status) {
        this.id = IdGenerator.getNextEnrollmentId();
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public LocalDateTime getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDateTime enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    public EnrollmentStatus getStatus() {
        return status;
    }

    public void setStatus(EnrollmentStatus status) {
        this.status = status;
    }

      


}

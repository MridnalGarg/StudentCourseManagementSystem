# Student Course Management System

A console-based Java application for managing students, courses, and enrollments in a learning management system.

## Features

- **Student Management**: Add students, view student details by ID or email, and display enrolled courses.
- **Course Management**: Register new courses, display all courses, update course status and details.
- **Enrollment Management**: Enroll students in courses, view enrollments per course, and update enrollment status.
- **In-Memory Storage**: Uses in-memory data structures for persistence during runtime.

## Project Structure

```
src/
├── com/mridnal/learntrack/
│   ├── entity/
│   │   ├── Person.java
│   │   ├── Student.java
│   │   ├── Course.java
│   │   └── Enrollment.java
│   ├── enums/
│   │   └── EnrollmentStatus.java
│   ├── exception/
│   │   ├── EntityNotFoundException.java
│   │   └── InvalidParamException.java
│   ├── main/
│   │   └── Main.java
│   ├── service/
│   │   ├── CourseService.java
│   │   ├── StudentService.java
│   │   ├── EnrollmentService.java
│   │   └── InMemoryStore.java
│   └── util/
│       ├── IdGenerator.java
│       └── InputValidator.java
```

## How to Run

1. Ensure you have Java installed (JDK 8 or higher).

2. Compile the project:

3. Run Main.class:
   
## Usage

The application provides a menu-driven interface:

1. **Manage Courses**: Register courses, view all courses, update status/details.
2. **Manage Students**: Add students, view details, see enrolled courses.
3. **Manage Enrollments**: Enroll students, view course enrollments, update status.
4. **Exit**: Quit the application.

## Class Diagram

```
    class Person {
        -String firstName
        -String lastName
        -String email
        +displayDetails()
        +getters/setters
    }

    class Student {
        -int id
        -String batch
        -boolean active
        +displayDetails()
        +getters/setters
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
        +getters/setters
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -Date enrollmentDate
        -EnrollmentStatus status
        +getters/setters
    }

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    class InMemoryStore {
        -List~Student~ studentList
        -List~Course~ courseList
        -List~Enrollment~ enrollmentList
        +addStudent(Student)
        +getStudents()
        +addCourse(Course)
        +getCourses()
        +addEnrollment(Enrollment)
        +getEnrollments()
    }

    class CourseService {
        +registerCourse(String, String, int)
        +displayAllCourses()
        +updateCourseStatus(String, boolean)
        +updateCourseDetails(String, String, int)
    }

    class StudentService {
        +addStudent(String, String, String)
        +getStudentDetailsById(int)
        +getStudentDetailsByEmail(String)
    }

    class EnrollmentService {
        +enrollStudent(int, int)
        +displayAllEnrollmentsInCourse(int)
        +displayAllStudentEnrolledCourses(int)
        +updateEnrollmentStatus(int, EnrollmentStatus)
    }

    Person <|-- Student : extends
    Enrollment --> Student : studentId
    Enrollment --> Course : courseId
    Enrollment --> EnrollmentStatus : uses

    CourseService --> Course : manages
    StudentService --> Student : manages
    EnrollmentService --> Enrollment : manages
    EnrollmentService --> Student : manages
    EnrollmentService --> Course : manages

    InMemoryStore --> Student : stores
    InMemoryStore --> Course : stores
    InMemoryStore --> Enrollment : stores

    CourseService --> InMemoryStore : uses
    StudentService --> InMemoryStore : uses
    EnrollmentService --> InMemoryStore : uses
```
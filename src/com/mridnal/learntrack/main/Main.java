 package com.mridnal.learntrack.main;

import java.util.Scanner;

import com.mridnal.learntrack.enums.EnrollmentStatus;
import com.mridnal.learntrack.exception.EntityNotFoundException;
import com.mridnal.learntrack.exception.InvalidParamException;
import com.mridnal.learntrack.service.CourseService;
import com.mridnal.learntrack.service.EnrollmentService;
import com.mridnal.learntrack.service.StudentService;

 public class Main {
    //Scanner object to read input from console.
    static final Scanner sc = new Scanner(System.in);

    // Initialize services
    static final CourseService courseService = new CourseService();
    static final StudentService studentService = new StudentService();
    static final EnrollmentService enrollmentService = new EnrollmentService();

    public static void main(String [] args){

        seedTestData(); // Comment line 25 to exclude the testing data.

        while(true){
            showMainMenu();
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    handleCourseMenu();
                    break;
                case 2:
                    handleStudentMenu();
                    break;
                case 3:
                    handleEnrollmentMenu();
                    break;
                case 4:
                    System.out.println("Exiting LearnTrack. Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        }

    }

    public static void showMainMenu() {
        System.out.println("Welcome to LearnTrack!");
        System.out.println("1. Manage Courses");
        System.out.println("2. Manage Students");
        System.out.println("3. Manage Enrollments");
        System.out.println("4. Exit");
    }
    
    public static void showStudentMenu() {
        System.out.println("Student Management:");
        System.out.println("1. Add Student");
        System.out.println("2. View Student Details by Student ID");
        System.out.println("3. View Student Details by Email");
        System.out.println("4. View Enrolled Courses");
        System.out.println("5. Back to Main Menu");
    }

    public static void addNewStudent() {
        System.out.print("Enter first name: ");
        String firstName = sc.nextLine();
        System.out.print("Enter last name: ");
        String lastName = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        try{
            studentService.addStudent(firstName, lastName, email);
            System.out.println("Press any key to continue...");
            sc.nextLine();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    public static void showStudentDetailsByEmail() {
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        try {
            studentService.getStudentDetailsByEmail(email).displayDetails();
            System.out.println("Press any key to continue...");
            sc.nextLine();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void showStudentDetailsById() {
        System.out.print("Enter student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine(); 

        try {
            studentService.getStudentDetailsById(studentId).displayDetails();
            System.out.println("Press any key to continue...");
            sc.nextLine();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void ShowAllStudentEnrolledCourses(){
        System.out.print("Enter student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine();

        try {
            enrollmentService.displayAllStudentEnrolledCourses(studentId);
            System.out.println("Press any key to continue...");
            sc.nextLine();
        } catch (InvalidParamException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void handleStudentMenu() {
        while (true) {
            showStudentMenu();
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    addNewStudent();
                    break;
                case 2:
                    showStudentDetailsById();
                    break;
                case 3:
                    showStudentDetailsByEmail();
                    break;
                case 4:
                    ShowAllStudentEnrolledCourses();
                    return; // Back to main menu
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void showCourseMenu() {
        System.out.println("Course Management:");
        System.out.println("1. Register Course");
        System.out.println("2. Display All Courses");
        System.out.println("3. Update Course Status");
        System.out.println("4. Update Course Details");
        System.out.println("5. Back to Main Menu");
    }


    public static void registerCourse() {
        System.out.print("Enter course name: ");
        String courseName = sc.nextLine();
        System.out.print("Enter description: ");
        String description = sc.nextLine();
        System.out.print("Enter duration in weeks: ");
        int duration = sc.nextInt();
        sc.nextLine();

        try {
            courseService.registerCourse(courseName, description, duration);
            System.out.println("Press any key to continue...");
            sc.nextLine();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void displayAllCourses() {
        courseService.displayAllCourses();
        System.out.println("Press any key to continue...");
        sc.nextLine();
    }

    public static void updateCourseStatus() {
        System.out.print("Enter course name: ");
        String courseName = sc.nextLine();
        System.out.print("Enter new status (true for active, false for inactive): ");
        boolean active = sc.nextBoolean();
        sc.nextLine(); 

        try {
            courseService.updateCourseStatus(courseName, active);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void updateCourseDetails() {
        System.out.print("Enter course name: ");
        String courseName = sc.nextLine();
        System.out.print("Enter new description: ");
        String description = sc.nextLine();
        System.out.print("Enter new duration in weeks: ");
        int duration = sc.nextInt();
        sc.nextLine(); 

        try {
            courseService.updateCourseDetails(courseName, description, duration);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void handleCourseMenu() {
        while (true) {
            showCourseMenu();
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    registerCourse();
                    break;
                case 2:
                    displayAllCourses();
                    break;
                case 3:
                    updateCourseStatus();
                    break;
                case 4:
                    updateCourseDetails();
                    break;
                case 5:
                    return; // Back to main menu
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void showEnrollmentMenu() {
        System.out.println("Enrollment Management:");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. Display All Enrollments in a Course");
        System.out.println("3. Update Enrollment Status");
        System.out.println("4. Back to Main Menu");
    }


    public static void enrollStudentInCourse() {
        System.out.print("Enter student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter course ID: ");
        int courseId = sc.nextInt();
        sc.nextLine(); 

        try {
            enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("Press any key to continue...");
            sc.nextLine();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void displayAllEnrollmentsInCourse() {
        System.out.print("Enter course ID: ");
        int courseId = sc.nextInt();
        sc.nextLine(); 
        try{
            enrollmentService.displayAllEnrollmentsInCourse(courseId);
            System.out.println("Press any key to continue...");
            sc.nextLine();
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void updateEnrollmentStatus() {
        System.out.print("Enter enrollment ID: ");
        int enrollmentId = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter new status (ACTIVE, COMPLETED, CANCELLED): ");
        String statusStr = sc.nextLine().toUpperCase();

        try {
            EnrollmentStatus status = EnrollmentStatus.valueOf(statusStr);
            enrollmentService.updateEnrollmentStatus(enrollmentId, status);
            System.out.println("Enrollment status updated successfully!");
            System.out.println("Press any key to continue...");
            sc.nextLine();
        } catch (InvalidParamException e) {
            System.out.println("Invalid status. Please enter ACTIVE, COMPLETED, or CANCELLED.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public static void handleEnrollmentMenu() {
        while (true) {
            showEnrollmentMenu();
            int choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    enrollStudentInCourse();
                    break;
                case 2:
                    displayAllEnrollmentsInCourse();
                    break;
                case 3:
                    updateEnrollmentStatus();
                    break;
                case 4:
                    return; // Back to main menu
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Pre-populates the system with testing data.
     */
    private static void seedTestData() {
        System.out.println(">>> System: Initializing Test Data...");
        try {
            // 1. Register required courses
            courseService.registerCourse("Java", "Core Java and OOP Principles", 8);
            courseService.registerCourse("Spring Boot", "Building Enterprise Microservices", 12);
            courseService.registerCourse("Node JS", "Asynchronous Backend JavaScript", 10);

            // 2. Add some test students
            studentService.addStudent("John", "Doe", "john.doe@example.com");
            studentService.addStudent("Jane", "Smith", "jane.smith@example.com");

            // 3. Perform a test enrollment (Student 1 in Course 1)
            enrollmentService.enrollStudent(1, 1);

            System.out.println(">>> System: 3 Courses, 2 Students, and 1 Enrollment created.");
            System.out.println("-------------------------------------------------------");
        } catch (Exception e) {
            System.out.println(">>> System: Warning - Test data seeding failed: " + e.getMessage());
        }
    }
}

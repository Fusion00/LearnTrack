package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static StudentService studentService = new StudentService();
    private static CourseService courseService = new CourseService();
    private static EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println(AppConstants.APP_NAME);
        System.out.println("Version: " + AppConstants.APP_VERSION);
        System.out.println(AppConstants.SEPARATOR);

        boolean running = true;
        while (running) {
            try {
                displayMainMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case MenuOptions.STUDENT_MANAGEMENT:
                        handleStudentMenu();
                        break;
                    case MenuOptions.COURSE_MANAGEMENT:
                        handleCourseMenu();
                        break;
                    case MenuOptions.ENROLLMENT_MANAGEMENT:
                        handleEnrollmentMenu();
                        break;
                    case MenuOptions.EXIT:
                        System.out.println("Thank you for using LearnTrack. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        scanner.close();
    }

    private static void displayMainMenu() {
        System.out.println("\n" + AppConstants.SEPARATOR);
        System.out.println("MAIN MENU");
        System.out.println(AppConstants.SEPARATOR);
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.println(AppConstants.SEPARATOR);
    }

    // ========== STUDENT MANAGEMENT ==========
    private static void handleStudentMenu() {
        boolean back = false;
        while (!back) {
            try {
                displayStudentMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case MenuOptions.ADD_STUDENT:
                        addNewStudent();
                        break;
                    case MenuOptions.VIEW_ALL_STUDENTS:
                        viewAllStudents();
                        break;
                    case MenuOptions.SEARCH_STUDENT:
                        searchStudent();
                        break;
                    case MenuOptions.DEACTIVATE_STUDENT:
                        toggleStudentStatus();
                        break;
                    case MenuOptions.BACK_TO_MAIN:
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void displayStudentMenu() {
        System.out.println("\n" + AppConstants.SEPARATOR);
        System.out.println("STUDENT MANAGEMENT");
        System.out.println(AppConstants.SEPARATOR);
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Activate/Deactivate Student");
        System.out.println("5. Back to Main Menu");
        System.out.println(AppConstants.SEPARATOR);
    }

    private static void addNewStudent() {
        try {
            System.out.println("\n--- Add New Student ---");
            String firstName = getStringInput("Enter first name: ");
            String lastName = getStringInput("Enter last name: ");
            String email = getStringInput("Enter email (or press Enter to skip): ");
            String batch = getStringInput("Enter batch: ");

            Student student = studentService.addStudent(firstName, lastName, email, batch);
            System.out.println("✓ Student added successfully!");
            System.out.println(student);
        } catch (InvalidInputException e) {
            System.out.println("✗ Failed to add student: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        ArrayList<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

    private static void searchStudent() {
        try {
            int id = getIntInput("Enter student ID: ");
            Student student = studentService.findStudentById(id);
            System.out.println("\n--- Student Details ---");
            System.out.println(student);
        } catch (EntityNotFoundException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    private static void toggleStudentStatus() {
        try {
            int id = getIntInput("Enter student ID: ");
            Student student = studentService.findStudentById(id);
            
            if (student.isActive()) {
                studentService.deactivateStudent(id);
                System.out.println("✓ Student deactivated successfully.");
            } else {
                studentService.activateStudent(id);
                System.out.println("✓ Student activated successfully.");
            }
        } catch (EntityNotFoundException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    // ========== COURSE MANAGEMENT ==========
    private static void handleCourseMenu() {
        boolean back = false;
        while (!back) {
            try {
                displayCourseMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case MenuOptions.ADD_COURSE:
                        addNewCourse();
                        break;
                    case MenuOptions.VIEW_ALL_COURSES:
                        viewAllCourses();
                        break;
                    case MenuOptions.TOGGLE_COURSE_STATUS:
                        toggleCourseStatus();
                        break;
                    case 4: // Back to main menu
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void displayCourseMenu() {
        System.out.println("\n" + AppConstants.SEPARATOR);
        System.out.println("COURSE MANAGEMENT");
        System.out.println(AppConstants.SEPARATOR);
        System.out.println("1. Add New Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Toggle Course Status (Active/Inactive)");
        System.out.println("4. Back to Main Menu");
        System.out.println(AppConstants.SEPARATOR);
    }

    private static void addNewCourse() {
        try {
            System.out.println("\n--- Add New Course ---");
            String courseName = getStringInput("Enter course name: ");
            String description = getStringInput("Enter description: ");
            int duration = getIntInput("Enter duration in weeks: ");

            Course course = courseService.addCourse(courseName, description, duration);
            System.out.println("✓ Course added successfully!");
            System.out.println(course);
        } catch (InvalidInputException e) {
            System.out.println("✗ Failed to add course: " + e.getMessage());
        }
    }

    private static void viewAllCourses() {
        System.out.println("\n--- All Courses ---");
        ArrayList<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
        } else {
            for (Course course : courses) {
                System.out.println(course);
            }
        }
    }

    private static void toggleCourseStatus() {
        try {
            int id = getIntInput("Enter course ID: ");
            courseService.toggleCourseStatus(id);
            System.out.println("✓ Course status updated successfully.");
        } catch (EntityNotFoundException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    // ========== ENROLLMENT MANAGEMENT ==========
    private static void handleEnrollmentMenu() {
        boolean back = false;
        while (!back) {
            try {
                displayEnrollmentMenu();
                int choice = getIntInput("Enter your choice: ");

                switch (choice) {
                    case MenuOptions.ENROLL_STUDENT:
                        enrollStudent();
                        break;
                    case MenuOptions.VIEW_STUDENT_ENROLLMENTS:
                        viewStudentEnrollments();
                        break;
                    case MenuOptions.UPDATE_ENROLLMENT_STATUS:
                        updateEnrollmentStatus();
                        break;
                    case 4: // Back to main menu
                        back = true;
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void displayEnrollmentMenu() {
        System.out.println("\n" + AppConstants.SEPARATOR);
        System.out.println("ENROLLMENT MANAGEMENT");
        System.out.println(AppConstants.SEPARATOR);
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. View Student Enrollments");
        System.out.println("3. Update Enrollment Status");
        System.out.println("4. Back to Main Menu");
        System.out.println(AppConstants.SEPARATOR);
    }

    private static void enrollStudent() {
        try {
            System.out.println("\n--- Enroll Student ---");
            int studentId = getIntInput("Enter student ID: ");
            int courseId = getIntInput("Enter course ID: ");

            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("✓ Student enrolled successfully!");
            System.out.println(enrollment);
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("✗ Failed to enroll student: " + e.getMessage());
        }
    }

    private static void viewStudentEnrollments() {
        try {
            int studentId = getIntInput("Enter student ID: ");
            ArrayList<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudentId(studentId);
            
            System.out.println("\n--- Student Enrollments ---");
            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for this student.");
            } else {
                for (Enrollment enrollment : enrollments) {
                    System.out.println(enrollment);
                    // Show course details
                    try {
                        Course course = courseService.findCourseById(enrollment.getCourseId());
                        System.out.println("  → Course: " + course.getCourseName());
                    } catch (EntityNotFoundException e) {
                        // Skip if course not found
                    }
                }
            }
        } catch (EntityNotFoundException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    private static void updateEnrollmentStatus() {
        try {
            System.out.println("\n--- Update Enrollment Status ---");
            int enrollmentId = getIntInput("Enter enrollment ID: ");
            
            System.out.println("Select new status:");
            System.out.println("1. ACTIVE");
            System.out.println("2. COMPLETED");
            System.out.println("3. CANCELLED");
            
            int statusChoice = getIntInput("Enter choice: ");
            EnrollmentStatus newStatus;
            
            switch (statusChoice) {
                case 1:
                    newStatus = EnrollmentStatus.ACTIVE;
                    break;
                case 2:
                    newStatus = EnrollmentStatus.COMPLETED;
                    break;
                case 3:
                    newStatus = EnrollmentStatus.CANCELLED;
                    break;
                default:
                    System.out.println("Invalid status choice.");
                    return;
            }

            enrollmentService.updateEnrollmentStatus(enrollmentId, newStatus);
            System.out.println("✓ Enrollment status updated successfully.");
        } catch (EntityNotFoundException e) {
            System.out.println("✗ " + e.getMessage());
        }
    }

    // ========== UTILITY METHODS ==========
    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class EnrollmentService {
    private EnrollmentRepository enrollmentRepository;
    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.enrollmentRepository = new EnrollmentRepository();
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId) 
            throws EntityNotFoundException, InvalidInputException {
        
        // Verify student exists and is active
        Student student = studentService.findStudentById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Cannot enroll inactive student.");
        }

        // Verify course exists and is active
        Course course = courseService.findCourseById(courseId);
        if (course.getStatus().toString().equals("INACTIVE")) {
            throw new InvalidInputException("Cannot enroll in inactive course.");
        }

        // Check if already enrolled
        if (enrollmentRepository.isStudentEnrolledInCourse(studentId, courseId)) {
            throw new InvalidInputException("Student is already enrolled in this course.");
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    public ArrayList<Enrollment> getEnrollmentsByStudentId(int studentId) 
            throws EntityNotFoundException {
        
        // Verify student exists
        studentService.findStudentById(studentId);
        return enrollmentRepository.findByStudentId(studentId);
    }

    public ArrayList<Enrollment> getEnrollmentsByCourseId(int courseId) 
            throws EntityNotFoundException {
        
        // Verify course exists
        courseService.findCourseById(courseId);
        return enrollmentRepository.findByCourseId(courseId);
    }

    public void updateEnrollmentStatus(int enrollmentId, EnrollmentStatus status) 
            throws EntityNotFoundException {
        
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment", enrollmentId);
        }
        enrollment.setStatus(status);
        enrollmentRepository.update(enrollment);
    }

    public ArrayList<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }
}
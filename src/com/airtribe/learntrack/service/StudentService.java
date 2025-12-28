package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class StudentService {
    private StudentRepository studentRepository;

    public StudentService() {
        this.studentRepository = new StudentRepository();
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) 
            throws InvalidInputException {
        
        // Validate inputs
        if (!InputValidator.isValidName(firstName)) {
            throw new InvalidInputException("Invalid first name. Must be at least 2 characters and contain only letters.");
        }
        if (!InputValidator.isValidName(lastName)) {
            throw new InvalidInputException("Invalid last name. Must be at least 2 characters and contain only letters.");
        }
        if (email != null && !email.isEmpty() && !InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Invalid email format.");
        }
        if (!InputValidator.isNotEmpty(batch)) {
            throw new InvalidInputException("Batch cannot be empty.");
        }

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        studentRepository.save(student);
        return student;
    }

    public ArrayList<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student", id);
        }
        return student;
    }

    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(false);
        studentRepository.update(student);
    }

    public void activateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(true);
        studentRepository.update(student);
    }

    public void updateStudent(int id, String firstName, String lastName, String email, String batch) 
            throws EntityNotFoundException, InvalidInputException {
        
        Student student = findStudentById(id);

        if (firstName != null && !firstName.isEmpty()) {
            if (!InputValidator.isValidName(firstName)) {
                throw new InvalidInputException("Invalid first name.");
            }
            student.setFirstName(firstName);
        }

        if (lastName != null && !lastName.isEmpty()) {
            if (!InputValidator.isValidName(lastName)) {
                throw new InvalidInputException("Invalid last name.");
            }
            student.setLastName(lastName);
        }

        if (email != null && !email.isEmpty()) {
            if (!InputValidator.isValidEmail(email)) {
                throw new InvalidInputException("Invalid email format.");
            }
            student.setEmail(email);
        }

        if (batch != null && !batch.isEmpty()) {
            student.setBatch(batch);
        }

        studentRepository.update(student);
    }
}
package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.enums.CourseStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

public class CourseService {
    private CourseRepository courseRepository;

    public CourseService() {
        this.courseRepository = new CourseRepository();
    }

    public Course addCourse(String courseName, String description, int durationInWeeks) 
            throws InvalidInputException {
        
        if (!InputValidator.isNotEmpty(courseName)) {
            throw new InvalidInputException("Course name cannot be empty.");
        }
        if (!InputValidator.isPositiveInteger(durationInWeeks)) {
            throw new InvalidInputException("Duration must be a positive number.");
        }

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks);
        courseRepository.save(course);
        return course;
    }

    public ArrayList<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course findCourseById(int id) throws EntityNotFoundException {
        Course course = courseRepository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course", id);
        }
        return course;
    }

    public void toggleCourseStatus(int id) throws EntityNotFoundException {
        Course course = findCourseById(id);
        if (course.getStatus() == CourseStatus.ACTIVE) {
            course.setStatus(CourseStatus.INACTIVE);
        } else {
            course.setStatus(CourseStatus.ACTIVE);
        }
        courseRepository.update(course);
    }

    public void updateCourse(int id, String courseName, String description, Integer durationInWeeks) 
            throws EntityNotFoundException, InvalidInputException {
        
        Course course = findCourseById(id);

        if (courseName != null && !courseName.isEmpty()) {
            course.setCourseName(courseName);
        }

        if (description != null && !description.isEmpty()) {
            course.setDescription(description);
        }

        if (durationInWeeks != null) {
            if (!InputValidator.isPositiveInteger(durationInWeeks)) {
                throw new InvalidInputException("Duration must be a positive number.");
            }
            course.setDurationInWeeks(durationInWeeks);
        }

        courseRepository.update(course);
    }
}
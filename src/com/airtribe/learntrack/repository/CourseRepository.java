package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;

public class CourseRepository {
    private ArrayList<Course> courses;

    public CourseRepository() {
        this.courses = new ArrayList<>();
    }

    public void save(Course course) {
        courses.add(course);
    }

    public ArrayList<Course> findAll() {
        return courses;
    }

    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    public boolean existsById(int id) {
        return findById(id) != null;
    }

    public void update(Course course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId() == course.getId()) {
                courses.set(i, course);
                break;
            }
        }
    }

    public void deleteById(int id) {
        courses.removeIf(course -> course.getId() == id);
    }
}
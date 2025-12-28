package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int studentIdCounter = 1000;
    private static int courseIdCounter = 100;
    private static int enrollmentIdCounter = 10000;

    // Static method to generate next student ID
    public static int getNextStudentId() {
        return ++studentIdCounter;
    }

    // Static method to generate next course ID
    public static int getNextCourseId() {
        return ++courseIdCounter;
    }

    // Static method to generate next enrollment ID
    public static int getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }

    // Reset counters (useful for testing)
    public static void resetCounters() {
        studentIdCounter = 1000;
        courseIdCounter = 100;
        enrollmentIdCounter = 10000;
    }
}
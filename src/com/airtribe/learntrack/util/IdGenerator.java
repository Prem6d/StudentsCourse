package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int StudentId = 1000;
    private static int CourseId = 1;

    public static int getNextStudentId() {
        return StudentId++;
    }
    public static int getNextCourseId() {
        return CourseId++;
    }



}

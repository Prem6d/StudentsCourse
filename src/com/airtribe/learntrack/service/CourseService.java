package com.airtribe.learntrack.service;

import java.util.List;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;

public class CourseService {

List<Course> courses = new java.util.ArrayList<>();

   public CourseService() {
    }

    public void createCourse(Course course) {
        courses.add(course);
    }
    public List<Course> listCourses() {
        return courses;
    }
    public void updateCourse(List<Course> courses, int courseId, Course updatedCourse) {
        Course course = null;
        for (int i = 0; i < courses.size(); i++) {
            course = courses.get(i);
            if (course.getId() == courseId) {
                courses.set(i, updatedCourse);
            }
        }
    }

    public void deleteCourse(List<Course> courses, int courseId) {
        Course course = null;
        for (int i = 0; i < courses.size(); i++) {
            course = courses.get(i);
            if (course.getId() == courseId) {
                course.setActive(false);
            }
        }
    }

    public Course getCourseById(int courseId) {
        Course course = null;
        try{
            for (int i = 0; i < courses.size(); i++) {
            course = courses.get(i);
            if (course.getId() == courseId) {
                return course;
            }
            else{
                throw new InvalidInputException("Course not found with id: " + courseId);
            }
        }
    }

    catch(InvalidInputException e){
            System.out.println(e.getMessage());

    }
    return null;
    }
}



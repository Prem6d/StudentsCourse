package com.airtribe.learntrack.service;

import java.util.ArrayList;
import java.util.List;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;

public class StudentService {

    List<Student> students = new ArrayList<>();
    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Student> listStudents() {
        return students;
    }

    public Student updateStudent(List<Student> students, int studentId, Student updatedStudent) {
        Student student = null;
        for (int i = 0; i < students.size(); i++) {
            student = students.get(i);
            if (student.getId() == studentId) {
                students.set(i, updatedStudent);
                return updatedStudent;
            }
        }
        
        return null;
    }

    public Student searchStudentById(int studentId) {
        Student student = null;
        try{
            for (int i = 0; i < students.size(); i++) {
            student = students.get(i);
            if (student.getId() == studentId) {
                return student;
            }
            else{
                throw new EntityNotFoundException("Student not found with id: " + studentId);
            }
        }
        return null;
    }
    catch(EntityNotFoundException e){
    System.out.println(e.getMessage());
    return null;
    }
}

}

package ui;
import java.util.*;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Person;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.entity.Status;


public class Main {

public static void main(String[] args) throws Exception {

    System.out.println("Welcome to Student Management System");

    Scanner scanner = new Scanner(System.in);

    List<Student> studentList = new ArrayList<>();
    System.out.println("Enter number of students:");
    int numStudents = scanner.nextInt();
    scanner.nextLine(); // consume newline
    for(int i = 0; i < numStudents; i++){
        System.out.println("Enter first name:");
        String firstName = scanner.nextLine();
        System.out.println("Enter last name:");
        String lastName = scanner.nextLine();
        System.out.println("Enter email:");
        String email = scanner.nextLine();
        System.out.println("Enter batch:");
        String batch = scanner.nextLine();
        System.out.println("Is active true/false:2");
        boolean active = scanner.nextBoolean();
        scanner.nextLine(); 
        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, email, batch, active);
        studentList.add(student);
    }

    List<Course> courseList = new ArrayList<>();
    System.out.println("Enter number of courses:");
    int numCourses = scanner.nextInt();
    scanner.nextLine();
    for(int i = 0; i < numCourses; i++){
        System.out.println("Enter course name:");
        String courseName = scanner.nextLine();
        System.out.println("Enter duration in weeks:");
        int duration = scanner.nextInt();
        scanner.nextLine();
        Course course = new Course(IdGenerator.getNextCourseId(), courseName, duration);
        courseList.add(course);
    }

    StudentService studentService = new StudentService();
    System.out.println("Add students:");
    for(Student s : studentList){
        studentService.addStudent(s);
    }
    

    System.out.println("List of students:");
    List<Student> students = studentService.listStudents();
    //Run time polymorphism demonstration
    System.out.println("Demonstrating runtime polymorphism:");
    Person person = new Student(IdGenerator.getNextStudentId(),"Vel","Tech","Batch2024",true);
    person.getDisplayName();
    for(Student student : students) {
        System.out.println("Student ID: " + student.getId() + ", Name: " + student.getFirstName() + " " + student.getLastName() + ", Email: " + student.getEmail() + ", Batch: " + student.getBatch() + ", Active: " + student.isActive());
    }
    System.out.println("Enter student ID to get:");
    int getId = scanner.nextInt();
    scanner.nextLine();
    Student s2 = students.stream()
        .filter(student -> student.getId() == getId)
        .findFirst()
        .get();
    System.out.println("Student ID: " + s2.getId() + ", Name: " + s2.getFirstName() + " " + s2.getLastName() + ", Email: " + s2.getEmail() + ", Batch: " + s2.getBatch() + ", Active: " + s2.isActive());
    System.out.println("Enter student ID to update:");
    int updateId = scanner.nextInt();
    scanner.nextLine();
    System.out.println("Enter new first name:");
    String newFirst = scanner.nextLine();
    System.out.println("Enter new last name:");
    String newLast = scanner.nextLine();
    System.out.println("Enter new email:");
    String newEmail = scanner.nextLine();
    System.out.println("Enter new batch:");
    String newBatch = scanner.nextLine();
    System.out.println("Is active (true/false):");
    boolean newActive = scanner.nextBoolean();
    scanner.nextLine();
    Student fetchedStudent = studentService.updateStudent(students, updateId, new Student(updateId, newFirst, newLast, newEmail, newBatch, newActive));
    System.out.println("Updated student details:");
    System.out.println("Student ID: " + fetchedStudent.getId() + ", Name: " + fetchedStudent.getFirstName() + " " + fetchedStudent.getLastName() + ", Email: " + fetchedStudent.getEmail() + ", Batch: " + fetchedStudent.getBatch() + ", Active: " + fetchedStudent.isActive());
    //List students after update
    System.out.println("List of students after update:");
    students = studentService.listStudents();
    for(Student student : students) {
        System.out.println("Student ID: " + student.getId() + ", Name: " + student.getFirstName() + " " + student.getLastName() + ", Email: " + student.getEmail() + ", Batch: " + student.getBatch() + ", Active: " + student.isActive());
    }
    System.out.println("Enter student id to search and delete:");
    int searchId = scanner.nextInt();
    scanner.nextLine();
     
    System.out.println("Enter student ID to delete:");
    int deleteId = scanner.nextInt();
    scanner.nextLine();
    for(Student student : students) {
        if(student.getId() == deleteId) {
            student.setActive(false);
        }
    }
    System.out.println("List of students after deletion:");
    students = studentService.listStudents();
    for(Student student : students) {
        System.out.println("Student ID: " + student.getId() + ", Name: " + student.getFirstName() + " " + student.getLastName() + ", Email: " + student.getEmail() + ", Batch: " + student.getBatch() + ", Active: " + student.isActive());
    }
    CourseService courseService = new CourseService();
    System.out.println("Add courses:");
    for(Course c : courseList){
        courseService.createCourse(c);
    }
    System.out.println("List of courses:");
    List<Course> courses = courseService.listCourses();
    for(Course course : courses) {
        System.out.println("Course ID: " + course.getId() + ", Name: " + course.getCourseName() + ", Duration: " + course.getDurationInWeeks() + " weeks, Active: " + course.isActive());
    }
    System.out.println("Enter course ID to get:");
    int getCourseId = scanner.nextInt();
    scanner.nextLine();
    Course fetchedCourse = courseService.getCourseById(getCourseId);
    if(fetchedCourse != null){
        System.out.println("Course ID: " + fetchedCourse.getId() + ", Name: " + fetchedCourse.getCourseName() + ", Duration: " + fetchedCourse.getDurationInWeeks() + " weeks, Active: " + fetchedCourse.isActive());
    }
    System.out.println("Enter course ID to delete:");
    int deleteCourseId = scanner.nextInt();
    scanner.nextLine();
    courseService.deleteCourse(courses, deleteCourseId);
    System.out.println("List of courses after deletion:");
    courses = courseService.listCourses();
    for(Course course : courses) {
        System.out.println("Course ID: " + course.getId() + ", Name: " + course.getCourseName() + ", Duration: " + course.getDurationInWeeks() + " weeks, Active: " + course.isActive());
    }

    //Enrolling students to courses
    System.out.println("Enrolling students to courses:");
    Map<Integer, Enrollment> enrollmentMap = new HashMap<>();
    System.out.println("Enter student ID to enroll:");
    int enrollStudentId = scanner.nextInt();
    System.out.println("Enter course ID to enroll in:");
    int enrollCourseId = scanner.nextInt();
    System.out.println("Enter course ID to enroll in:");
    scanner.nextLine();

    enrollmentMap.putIfAbsent(
        enrollStudentId,
        new Enrollment(enrollStudentId, enrollCourseId, "15/4/2024", Status.ACTIVE)
);
    System.out.println("Enrolled student " + enrollStudentId + " to course " + enrollCourseId);

    
    scanner.close();
}}

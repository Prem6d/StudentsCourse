# Student Management System

## Project Description

This is a simple Student Management System built in Java. It allows users to manage students and courses through a console-based interface. The system supports operations such as adding, listing, updating, and deleting students and courses. It also demonstrates object-oriented programming concepts like inheritance and polymorphism.

Key features:
- Add and manage students with details like name, email, batch, and active status.
- Add and manage courses with name and duration.
- Perform CRUD operations on students and courses.
- Enroll students in courses.
- Demonstrates runtime polymorphism with Person, Student, and Trainer classes.

## Class Diagram

Below is a simplified class diagram showing the relationships between the main classes in the system:

```
+----------------+       +-----------------+
|     Person     |       |     Course      |
+----------------+       +-----------------+
| - id: int      |       | - id: int       |
| - firstName: String |  | - courseName: String |
| - lastName: String  |  | - durationInWeeks: int |
| - email: String |       | - active: boolean |
+----------------+       +-----------------+
          ^                       ^
          |                       |
          |                       |
+----------------+       +-----------------+
|    Student     |       |   Enrollment    |
+----------------+       +-----------------+
| - batch: String|       | - studentId: int|
| - active: boolean|     | - courseId: int |
+----------------+       +-----------------+
          ^
          |
+----------------+
|    Trainer     |
+----------------+
| (similar to Student) |
+----------------+

+----------------+       +-----------------+
| StudentService |       |  CourseService  |
+----------------+       +-----------------+
| - students: List<Student> | - courses: List<Course> |
+----------------+       +-----------------+
          ^                       ^
          |                       |
          |                       |
+----------------+
|      Main      |
+----------------+
| (uses services)|
+----------------+
```

### Relationships:
- **Inheritance**: `Student` and `Trainer` extend `Person`.
- **Association**: `StudentService` manages a list of `Student` objects; `CourseService` manages a list of `Course` objects.
- `Main` class uses `StudentService` and `CourseService` for operations.
- `Enrollment` represents the many-to-many relationship between students and courses.

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) installed (version 8 or higher).
- Ensure the project directory structure is intact.

### Compilation
Navigate to the project root directory (`StudentManagement`) and run the following command to compile the source code:

The application will start and prompt for user inputs to manage students and courses interactively.

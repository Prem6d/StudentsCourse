# Design Notes

## Why ArrayList Instead of Array

In this project, `ArrayList` is used instead of traditional arrays for storing collections of students and courses in the service classes (e.g., `StudentService` and `CourseService`). Arrays in Java have a fixed size, which means you need to know the exact number of elements in advance and cannot easily add or remove elements without creating a new array. `ArrayList`, being a dynamic array implementation of the `List` interface, allows for:

- Dynamic resizing: It can grow or shrink as needed.
- Ease of use: Methods like `add()`, `remove()`, and `get()` make manipulation straightforward.
- Flexibility: Supports generics for type safety.

This choice is particularly beneficial for a management system where the number of students or courses can vary and operations like adding new entries are common.

## Where Static Members Are Used and Why

Static members are used in the `IdGenerator` class:

- `private static int StudentId = 1000;`
- `private static int CourseId = 1;`
- `public static int getNextStudentId()`
- `public static int getNextCourseId()`

Static members are employed here because ID generation needs to be shared across all instances of the application. Since IDs should be unique and incremental globally, using static variables ensures that the counters persist and are accessible without creating an instance of `IdGenerator`. This design allows for centralized ID management without the need for object instantiation, promoting efficiency and consistency in ID assignment for students and courses.

## Where Inheritance Is Used and What Is Gained

Inheritance is used in the entity classes:

- `Student` extends `Person`
- `Trainer` extends `Person`

The `Person` class provides common attributes and methods such as `id`, `firstName`, `lastName`, `email`, and a `getDisplayName()` method. By inheriting from `Person`, `Student` and `Trainer` can reuse this code, reducing duplication.

Benefits gained:
- **Code Reusability**: Shared properties and behaviors are defined once in the superclass.
- **Polymorphism**: The `getDisplayName()` method is overridden in `Student` (and presumably `Trainer`) to provide specific implementations, allowing for runtime polymorphism. For example, in `Main.java`, a `Person` reference can hold a `Student` object and call the appropriate `getDisplayName()` method.
- **Maintainability**: Changes to common attributes can be made in one place.
- **Extensibility**: New types of persons (e.g., `Administrator`) can easily extend `Person` in the future.
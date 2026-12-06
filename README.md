# Student Grade Manager

A console-based Java OOP project to manage students and their grades in two subjects (Math and Science). The program uses a `Student` class and an array of `Student` objects.

## Features

- Register a chosen number of students with a unique ID, name, and two grades
- Input validation: grades must be between 0 and 100, student count must be positive, IDs must be unique
- Interactive menu that repeats until the user chooses Exit

| Option | Description |
|--------|-------------|
| 1 | Display all students (with the total number of registered students) |
| 2 | Search for a student by ID |
| 3 | Update a student's Math and Science grades |
| 4 | Display the student with the highest average |
| 5 | Display students who passed (average >= 60) |
| 6 | Display total number of passed and failed students |
| 0 | Exit |

## OOP Concepts Used

- Classes and objects
- Constructors, including constructor chaining with `this(...)`
- Encapsulation with `private` fields, getters, and setters
- `static` member (`studentCount`) shared by all objects
- `final` field (`id`) that cannot change after creation
- Arrays, loops, and conditions

No collections or inheritance are used.

## Project Structure

```
src/main/java/org/example/
├── Student.java   # Student data and behavior
└── Main.java      # Input, menu, and array processing
```

### Student.java

- Fields: `id` (final), `name`, `mathGrade`, `scienceGrade`
- Static counter: `studentCount` with `getStudentCount()`
- Two constructors:
  - `Student(int id, String name)` calls `this(id, name, 0.0, 0.0)`
  - `Student(int id, String name, double mathGrade, double scienceGrade)` sets the data and increments `studentCount` once
- Setters reject grades outside 0-100, print a message, and keep the previous grade
- `getAverage()`, `getStatus()` (Pass if average >= 60, otherwise Fail), and `displayInfo()`

### Main.java

- Reads the number of students and fills the `Student[]` array
- Helper methods: `readGrade`, `getMenu`, `displayStudents`, `searchStudent`, `updateGrades`, `displayHighestAverage`, `displayPassedStudents`, `displayPassFailTotals`

## Requirements

- Java 25 or newer, because `Main.java` uses an instance `void main()` method. On older versions, change it to the traditional entry point `public static void main(String[] args)`.

## How to Run

```bash
git clone <your-repository-url>
cd <repository-folder>
javac -d out src/main/java/org/example/*.java
java -cp out org.example.Main
```

Or open the project in an IDE such as IntelliJ IDEA and run `Main`.

## Example

```
Number of Students: 2
Enter ID: 1
Enter Your Name: Ahmed
Enter the Math Grade: 80
Enter the Science Grade: 70
...
1. Display All Students
2. Search Student by ID
3. Update Grades
4. Highest Average
5. Display Passed Students
6. Pass / Fail Totals
0. Exit
Choose Option:
```

## Author

Youssef Marey

package org.example;

import java.util.Scanner;

public class Main {
    Scanner scan = new Scanner(System.in);

    double readGrade(String message) {
        double grade;
        do {
            System.out.print(message);
            grade = scan.nextDouble();
            if (grade < 0 || grade > 100) {
                System.out.println("grade must be 0 to 100");
            }
        } while (grade < 0 || grade > 100);
        return grade;

    }

    void getMenu() {
        System.out.println("1. Display All Students");
        System.out.println("2. Search Student by ID");
        System.out.println("3. Update Grades");
        System.out.println("4. Highest Average");
        System.out.println("5. Display Passed Students");
        System.out.println("6. Pass / Fail Totals");
        System.out.println("0. Exit");
        System.out.print("Choose Option: ");
    }

    void displayStudents(Student[] students) {
        System.out.println("Registered students: " + Student.getStudentCount());
        System.out.println("--------------------");
        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
            System.out.println("--------------------");
        }
    }

    Student searchStudent(Student[] students) {
        System.out.print("Enter ID: ");
        int id = scan.nextInt();

        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == id) {
                return students[i];
            }
        }
        return null;
    }

    void updateGrades(Student[] students) {
        Student search = searchStudent(students);
        if (search == null) {
            System.out.println("Student not found.");
        } else {
            double mathGrade = readGrade("Enter the Math Grade: ");
            search.setMathGrade(mathGrade);
            double scienceGrade = readGrade("Enter the Science Grade: ");
            search.setScienceGrade(scienceGrade);
            System.out.println("Grades updated successfully.");
        }
    }

    void displayHighestAverage(Student[] students) {
        Student highest = students[0];
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverage() > highest.getAverage()) {
                highest = students[i];
            }
        }
        highest.displayInfo();
    }

    void displayPassedStudents(Student[] students) {
        boolean anyPassed = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverage() >= 60) {
                students[i].displayInfo();
                anyPassed = true;
            }
        }
        if (!anyPassed) {
            System.out.println("No students passed");
        }
    }

    void displayPassFailTotals(Student[] students) {
        int pass = 0;
        int fail = 0;

        for (int i = 0; i < students.length; i++) {
            if (students[i].getStatus().equals("Pass")) {
                pass++;
            } else {
                fail++;
            }
        }
        System.out.println("Pass: " + pass);
        System.out.println("Fail: " + fail);
    }

    void main() {

        int studentNumber;
        do {
            System.out.print("Number of Students: ");
            studentNumber = scan.nextInt();
            if (studentNumber <= 0) {
                System.out.println("Invalid Number");
            }
        } while (studentNumber <= 0);

        Student[] student = new Student[studentNumber];
        for (int i = 0; i < student.length; i++) {
            boolean isUnique;
            int id;
            do {
                System.out.print("Enter ID: ");
                id = scan.nextInt();
                scan.nextLine();
                isUnique = true;
                for (int j = 0; j < i; j++) {

                    if (id == student[j].getId()) {
                        System.out.println("ID Must be Uniq");
                        isUnique = false;
                    }
                }
            } while (!isUnique);

            System.out.print("Enter Your Name: ");
            String name = scan.nextLine();
            double mathGrade = readGrade("Enter the Math Grade: ");
            double scienceGrade = readGrade("Enter the Science Grade: ");

            student[i] = new Student(id, name, mathGrade, scienceGrade);

        }


        int option;

        do {
            getMenu();
            option = scan.nextInt();
            switch (option) {
                case 1:
                    displayStudents(student);
                    break;
                case 2:
                    Student search = searchStudent(student);
                    if (search == null) {
                        System.out.println("Student not found.");
                    } else {
                        search.displayInfo();
                    }
                    break;
                case 3:
                    updateGrades(student);
                    break;
                case 4:
                    displayHighestAverage(student);
                    break;
                case 5:
                    displayPassedStudents(student);
                    break;
                case 6:
                    displayPassFailTotals(student);
                    break;
                case 0:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Invalid option");
                    break;

            }
        } while (option != 0);

    }
}

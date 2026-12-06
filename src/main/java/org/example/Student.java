package org.example;

public class Student {

    private static int studentCount;

    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;

    Student(int id, String name) {
        this(id, name, 0.0, 0.0);
    }

    Student(int id, String name, double mathGrade, double scienceGrade) {

        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    public static int getStudentCount() {
        return studentCount;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setMathGrade(double mathGrade) {
        if (mathGrade < 0 || mathGrade > 100) {
            System.out.println("mathGrade must be 0 to 100");
        } else {
            this.mathGrade = mathGrade;
        }
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public void setScienceGrade(double scienceGrade) {
        if (scienceGrade < 0 || scienceGrade > 100) {
            System.out.println("scienceGrade must be 0 to 100");
        } else {
            this.scienceGrade = scienceGrade;
        }
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public double getAverage() {
        return (mathGrade + scienceGrade) / 2;
    }

    public String getStatus() {
        if (getAverage() >= 60) {
            return "Pass";
        } else {
            return "Fail";
        }
    }

    public void displayInfo() {
        System.out.println("Student ID: " + getId());
        System.out.println("Student Name: " + getName());
        System.out.println("Math Grade: " + getMathGrade());
        System.out.println("Science Grade: " + getScienceGrade());
        System.out.println("Average: " + getAverage());
        System.out.println("Status: " + getStatus());
    }


}

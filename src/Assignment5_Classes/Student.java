package Assignment5_Classes;

import java.util.ArrayList;

public class Student {
    // fields name, age, grade and marks.

    String name;
    int age;
    float grade;
    ArrayList<Integer> marks = new ArrayList<>();

    Student(String name, int age, float grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
        grade = 8;
    }

    public void addMarks(ArrayList<Integer> newMarks) {
        marks.addAll(newMarks);
    }

    public void hasBirthday() {
        age++;
    }

    public void changeName(String newName) {
        name = newName;
    }

    public double calcGPA() {
        double sum = 0;
        for (int percentage : marks) {
            if (percentage >= 86) {
                sum += 4;
            } else if (percentage >= 73) {
                sum += 3;
            } else if (percentage >= 60) {
                sum += 2;
            } else {
                sum += 1;
            }
        }
        return sum/marks.size();
    }

    public double getGPA() {
        return calcGPA();
    }
}

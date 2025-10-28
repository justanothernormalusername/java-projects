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

    public float calcGPA() {
        float sum;
        for (int percentage : marks) {
            switch
        }
    }

    public float getGPA() {
        return calcGPA();
    }
}

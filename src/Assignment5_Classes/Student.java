// Marcus Deng
// A student class that stores name, age, grades and marks
// Includes methods to calculate average gpa and pass birthdays

package Assignment5_Classes;
import java.util.ArrayList;

public class Student {
    // Includes the fields name, age, grade and marks

    String name;
    int age;
    int grade;
    ArrayList<Integer> marks = new ArrayList<>();

    // Initialize numberOfStudents as a class variable
    static int numberOfStudents = 0;
    int studentID;

    // A constructor which takes name, age and grade only as parameters
    Student(String name, int age, int grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;

        // Save ID in an instance variable and increment numberOfStudents
        studentID = 10000 + numberOfStudents;
        numberOfStudents++;
    }

    // Student can be initialized with name and age only, grade is set to 8
    Student(String name, int age) {
        this.name = name;
        this.age = age;
        grade = 8;

        studentID = 10000 + numberOfStudents;
        numberOfStudents++;
    }

    // Takes an ArrayList of newMarks as a parameter and adds them to the Student's marks
    public void addMarks(ArrayList<Integer> newMarks) {
        marks.addAll(newMarks);
    }

    // Updates the age
    public void hasBirthday() {
        age++;
    }

    // Takes in a new name as a parameter and updates the name
    public void changeName(String newName) {
        name = newName;
    }

    // Assigns a 4.0 to A's, 3.0 to B's, 2.0 to C's and 1.0 to C-'s, then averaging the GPA before returning
    private double calcGPA() {
        double sum = 0;
        for (int percentage : marks) {
            if (percentage >= 86) {
                sum += 4;
            } else if (percentage >= 73) {
                sum += 3;
            } else if (percentage >= 60) {
                sum += 2;
            } else if (percentage >= 50) {
                sum += 1;
            }
        }
        return sum/marks.size();
    }

    // Calls another method calcGPA to do the GPA calculation and the returns the result
    public double getGPA() {
        return calcGPA();
    }

    // Returns the current number of students
    public static int getNumberOfStudents() {
        return Student.numberOfStudents;
    }

    // Returns a sentence describing the student
    public static String toString(Student student) {
        return String.format("A student named %s who is %d years old and in grade %d", student.name, student.age, student.grade);
    }
}

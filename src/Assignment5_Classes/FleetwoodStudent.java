// Marcus Deng
// A subclass of student that ...
// Includes methods to ...

package Assignment5_Classes;

public class FleetwoodStudent extends Student{
    // Invokes the constructor of the base class using the keyword super
    FleetwoodStudent(String name, int age, int grade) {
        super(name, age, grade);
    }

    public static String toString(FleetwoodStudent student) {
        return String.format("A Fleetwood Park student named %s who is %d years old and in grade %d", student.name, student.age, student.grade);
    }
}

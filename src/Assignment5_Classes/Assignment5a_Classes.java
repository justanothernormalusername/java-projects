package Assignment5_Classes;

import java.util.ArrayList;

public class Assignment5a_Classes {
    public static void main (String[] args) {
        Student dominic = new Student("Dominic", 16);
        ArrayList<Integer> newMarks = new ArrayList<>();
        newMarks.add(87);
        newMarks.add(74);
        newMarks.add(91);
        newMarks.add(63);
        newMarks.add(42);
        dominic.addMarks(newMarks);
        System.out.println(dominic.getGPA());

        Student student1 = new Student("Jane Doe", 14, 9);
        FleetwoodStudent student2 = new FleetwoodStudent("John Doe", 14, 9);

        System.out.println(Student.toString(student1));
        System.out.println(FleetwoodStudent.toString(student2));
    }
}

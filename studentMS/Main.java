import java.util.*;

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1, "Nesha", 147, 92.5));
        students.add(new Student(2, "Ragavi", 170, 89.0));

        for (Student s : students) {
            s.display();
        }
    }
}
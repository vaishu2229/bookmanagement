package studentmanagement;
import java.util.List;
import java.util.Scanner;

public class StudentView {
    private final Scanner scanner = new Scanner(System.in);

    public void displayStudent(List<Student> students) {
        System.out.println("\n---StudentList----");
        for (Student s : students) {
            System.out.println("--- Student Details ---");
            System.out.println("Name: " + s.getName());
            System.out.println("ID: " + s.getId());
            System.out.println("Age: " + s.getAge());
            System.out.println("-------------------");
        }
    }

    public Student createStudent() {
        Student s = new Student();

        System.out.println("--- Create Student Details ---");

        System.out.print("Enter Student name: ");
        s.setName(scanner.nextLine());

        System.out.print("Enter Student ID: ");
        s.setId(scanner.nextLine());

        System.out.print("Enter Student age: ");
        s.setAge(scanner.nextInt());
        scanner.nextLine();

        return s;
    }
}
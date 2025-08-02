package studentmanagement;

import java.util.ArrayList;
import java.util.List;

public class StudentController {
    private final List<Student> students;
    private final StudentView studentView;

    public StudentController() {
        students = new ArrayList<>();
        studentView = new StudentView();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void displayStudents() {
        studentView.displayStudent(students);
    }

    public void createStudent() {
        Student student = studentView.createStudent();
        addStudent(student);
        System.out.println("Student added successfully!");
    }
}
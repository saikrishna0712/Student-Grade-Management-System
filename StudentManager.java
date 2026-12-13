import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
        }
    }

    public void searchStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                student.displayStudent();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public void displayClassAverage() {
        if (students.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }

        int total = 0;

        for (Student student : students) {
            total += student.getMarks();
        }

        double average = (double) total / students.size();

        System.out.println("Class Average: " + average + "%");
    }
}

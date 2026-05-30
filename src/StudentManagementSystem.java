import java.util.ArrayList;

public class StudentManagementSystem {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added: " + student.getStudentId());
    }

    public void  findStudent(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.displayStudentInfo();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void showStudentCourses(int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.displayCourses();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void showAllStudents() {
        System.out.println("\n--- Students ---");
        for (Student s : students) {
            s.displayStudentInfo();
        }
    }
}

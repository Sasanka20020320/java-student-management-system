import java.util.ArrayList;

public class Student {
    private int studentId;
    private String name;
    private int age;

    private ArrayList<Course> courses = new ArrayList<>();

    public Student(int studentId, String name, int age) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
    }

    public int getStudentId() {
        return studentId;
    }

    public ArrayList<Course> getCourses() {
        return new ArrayList<>(this.courses);
    }

    public void enrollCourse(Course course) {
        for (Course c : courses) {
            if (c.getCourseCode() == course.getCourseCode()) {
                System.out.println("Already enrolled to the course");
                return;
            }
        }
        courses.add(course);
        System.out.println("Course added successfully!");
    }

    public void removeCourse(Course course) {
        for (Course c : courses) {
            if (c.getCourseCode() == course.getCourseCode()) {
                courses.remove(course);
                System.out.println("Course removed successfully!");
                return;
            }
        }
        System.out.println("Course is not enrolled!");
    }

    public void displayStudentInfo() {
        System.out.println(studentId + " | " + name + " | " + age);
    }

    public void displayCourses() {
        System.out.println("\n--- Courses ---");
        for (Course c : courses) {
            c.displayCourseInfo();
        }
    }
}
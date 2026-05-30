public class Main {
    public static void main(String[] args) {
        StudentManagementSystem system = new StudentManagementSystem();

        // Create courses
        Course c1 = new Course(123, "Object Oriented Programming", 3);
        Course c2 = new Course(456, "Data Structures & Algorithm", 3);
        Course c3 = new Course(789, "Software System Design", 2);

        // Create students
        Student s1 = new Student(1, "Sasanka Wishwa", 24);
        Student s2 = new Student(2, "Sandun Wiraj", 23);

        // Add students to the system
        system.addStudent(s1);
        system.addStudent(s2);

        // Enroll courses
        s1.enrollCourse(c1);
        s1.enrollCourse(c1); // edge case

        s2.enrollCourse(c2);
        s2.enrollCourse(c3);

        // Remove enrolled course
        s2.removeCourse(c2);

        // Show Student details
        system.showAllStudents();

        // Find a student
        system.findStudent(2);

        // Display course info
        c1.displayCourseInfo();

        // Display enrolled courses using Student class method
        s1.displayCourses();

        // Display enrolled courses using the system method
        system.showStudentCourses(2);
    }
}
public class Course {
    private int courseCode;
    private String courseName;
    private int credits;

    public Course(int courseCode, String courseName, int credits) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
    }

    public int getCourseCode() {
        return courseCode;
    }

    public void displayCourseInfo() {
        System.out.println(courseCode + " | " + courseName + " | " + credits);
    }
}
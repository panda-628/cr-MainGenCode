import java.util.Date;
import java.util.List;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    /**
     * Add a new course to the current semester.
     * @param course The course to be added
     * @return true if the course is added successfully; otherwise, false
     */
    public boolean addCourse(Course course) {
        // Method implementation
    }

    /**
     * Count the number of full-time and part-time students in a course.
     * @param course The course to count students for
     * @return A pair containing the count of full-time and part-time students
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        // Method implementation
    }

    /**
     * Count the number of research-based and project-based courses in the current semester.
     * @return A pair containing the count of research-based and project-based courses
     */
    public Pair<Integer, Integer> countCoursesByType() {
        // Method implementation
    }
}

enum StudentType {
    PART_TIME,
    FULL_TIME
}

class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in
     * @param currentDate The current date
     * @return true if the student is enrolled successfully; otherwise, false
     */
    public boolean enroll(Course course, Date currentDate) {
        // Method implementation
    }

    /**
     * Drop a course by a student within the first two weeks after the semester opening date.
     * @param course The course to drop
     * @param currentDate The current date
     * @return true if the course is dropped within the allowed period; otherwise, false
     */
    public boolean drop(Course course, Date currentDate) {
        // Method implementation
    }
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Course {
    private String name;
    private CourseType type;

    // Getter and setter methods for name and type

    /**
     * Add a new research-based or project-based course to the current semester.
     * @param course The course to be added
     * @return true if the course is added successfully; otherwise, false
     */
    public boolean addCourse(Course course) {
        // Method implementation
    }
}
/*=== COMPILE LOG ===
2025-06-29 05:23:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample3\src\FJC.java:23: 错误: 找不到符号
    public Pair<Integer, Integer> countStudentsByType(Course course) {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample3\src\FJC.java:31: 错误: 找不到符号
    public Pair<Integer, Integer> countCoursesByType() {
           ^
  符号:   类 Pair
  位置: 类 University
2 个错误
=== END COMPILE LOG ===*/

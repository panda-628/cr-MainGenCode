import java.util.Date;
import java.util.List;

/**
 * Represents a University with students and courses.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    /**
     * Add a new course to the current semester, provided it does not already exist.
     * @param course The course to be added.
     * @return true if the course is added successfully, otherwise false.
     */
    public boolean addCourse(Course course) {
        // Method implementation
    }

    /**
     * Count full-time and part-time students in a course.
     * @param course The course to count students for.
     * @return A pair of counts for full-time and part-time students in the course.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        // Method implementation
    }

    /**
     * Count current-semester courses by type.
     * @return A pair of counts for research-based and project-based courses.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        // Method implementation
    }
}

/**
 * Represents the type of a student - part-time or full-time.
 */
enum StudentType {
    PART_TIME,
    FULL_TIME
}

/**
 * Represents a student in the university.
 */
class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    /**
     * Enroll a student in a course, given the current date.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return true if the student is enrolled successfully, otherwise false.
     */
    public boolean enroll(Course course, Date currentDate) {
        // Method implementation
    }

    /**
     * Drop a course by a student within the first two weeks after the semester opening date.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return true if the drop is within the allowed period, otherwise false.
     */
    public boolean drop(Course course, Date currentDate) {
        // Method implementation
    }
}

/**
 * Represents the type of a course - research-based or project-based.
 */
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

/**
 * Represents a course in the university.
 */
class Course {
    private String name;
    private CourseType type;
}
/*=== COMPILE LOG ===
2025-06-29 05:23:41
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample10\src\FJC.java:26: 错误: 找不到符号
    public Pair<Integer, Integer> countStudentsByType(Course course) {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample10\src\FJC.java:34: 错误: 找不到符号
    public Pair<Integer, Integer> countCoursesByType() {
           ^
  符号:   类 Pair
  位置: 类 University
2 个错误
=== END COMPILE LOG ===*/

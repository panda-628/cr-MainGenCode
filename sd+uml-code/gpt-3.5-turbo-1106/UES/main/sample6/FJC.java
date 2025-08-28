import java.util.Date;
import java.util.List;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    /**
     * Add a new research-based or project-based course to the current semester, provided it does not already exist.
     * @param course The course to be added
     * @return True if the course is added successfully, otherwise false
     */
    public boolean addCourse(Course course) {
        // Method implementation
        return false;
    }

    /**
     * Count full-time and part-time students in a course.
     * @param course The course to count students for
     * @return A pair of counts - full-time and part-time students
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        // Method implementation
        return new Pair<>(0, 0);
    }

    /**
     * Count current-semester courses by type.
     * @return A pair of counts - research-based and project-based courses
     */
    public Pair<Integer, Integer> countCoursesByType() {
        // Method implementation
        return new Pair<>(0, 0);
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
     * @return True if the student is enrolled successfully, otherwise false
     */
    public boolean enroll(Course course, Date currentDate) {
        // Method implementation
        return false;
    }

    /**
     * Drop a Course by a Student.
     * @param course The course to drop
     * @param currentDate The current date
     * @return True if the course is dropped within the allowed period, otherwise false
     */
    public boolean drop(Course course, Date currentDate) {
        // Method implementation
        return false;
    }
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

 class Course {
    private String name;
    private CourseType type;
}
/*=== COMPILE LOG ===
2025-06-29 05:23:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample6\src\FJC.java:24: 错误: 找不到符号
    public Pair<Integer, Integer> countStudentsByType(Course course) {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample6\src\FJC.java:33: 错误: 找不到符号
    public Pair<Integer, Integer> countCoursesByType() {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample6\src\FJC.java:26: 错误: 找不到符号
        return new Pair<>(0, 0);
                   ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample6\src\FJC.java:35: 错误: 找不到符号
        return new Pair<>(0, 0);
                   ^
  符号:   类 Pair
  位置: 类 University
4 个错误
=== END COMPILE LOG ===*/

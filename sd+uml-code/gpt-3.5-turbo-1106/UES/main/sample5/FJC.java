import java.util.Date;
import java.util.List;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    /**
     * Add a new course to the current semester, provided it does not already exist.
     * @param course The course to be added
     * @return true if the course is added successfully; otherwise, false
     */
    public boolean addCourse(Course course) {
        // Method implementation
    }

    /**
     * Count full-time and part-time students in a course.
     * @param course The course for which the count is to be calculated
     * @return A pair containing the counts of full-time and part-time students
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        // Method implementation
    }

    /**
     * Count current-semester courses by type.
     * @return A pair containing the counts of research-based and project-based courses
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
     * @param course The course in which the student wants to enroll
     * @param currentDate The current date for checking enrollment conditions
     * @return true if the student is enrolled successfully; otherwise, false
     */
    public boolean enroll(Course course, Date currentDate) {
        // Method implementation
    }

    /**
     * Drop a course by a student.
     * @param course The course to be dropped
     * @param currentDate The current date for checking drop conditions
     * @return true if the course is dropped successfully; otherwise, false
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
}
/*=== COMPILE LOG ===
2025-06-29 05:23:40
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample5\src\FJC.java:23: 错误: 找不到符号
    public Pair<Integer, Integer> countStudentsByType(Course course) {
           ^
  符号:   类 Pair
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\UES_sample5\src\FJC.java:31: 错误: 找不到符号
    public Pair<Integer, Integer> countCoursesByType() {
           ^
  符号:   类 Pair
  位置: 类 University
2 个错误
=== END COMPILE LOG ===*/

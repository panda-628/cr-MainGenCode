/**
 * This class represents a Student in the University.
 */
 class Student {
    private String name;
    private int ID;
    private String type; // part-time or full-time
    private List<Course> enrolledCourses;

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in
     * @return true if enrollment is successful, otherwise false
     */
public Student() {
    }
    public boolean enrollInCourse(Course course) {
        // Implementation logic to enroll a student in a course
    }

    /**
     * Drop a course by a student within the first two weeks.
     * @param course The course to drop
     * @param semesterOpeningDate The opening date of the semester
     * @return true if drop is within the allowed period, otherwise false
     */
    public boolean dropCourse(Course course, String semesterOpeningDate) {
        // Implementation logic to drop a course within the first two weeks
    }

    // Getter and setter methods for private properties
}

/**
 * This class represents a Course in the University.
 */
 class Course {
    private String type; // research-based or project-based
    private List<Student> enrolledStudents;

    /**
     * Add a new research-based or project-based course to the current semester.
     * @param courseType The type of course to add
     * @return true if addition is successful, otherwise false
     */
public Course() {
    }
    public boolean addNewCourse(String courseType) {
        // Implementation logic to add a new course
    }

    /**
     * Count full-time and part-time students in the course.
     * @return An array of counts where index 0 represents full-time students count and index 1 represents part-time students count
     */
    public int[] countFullAndPartTimeStudents() {
        // Implementation logic to count full-time and part-time students
    }

    // Getter and setter methods for private properties
}

/**
 * This class represents the University.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private String semesterOpeningDate;

    /**
     * Count current-semester courses by type.
     * @return An array of counts where index 0 represents research-based courses count and index 1 represents project-based courses count
     */
public University() {
    }
    public int[] countCoursesByType() {
        // Implementation logic to count current-semester courses by type
    }

    // Getter and setter methods for private properties
}
/*=== COMPILE LOG ===
2025-06-29 16:15:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:8: 错误: 找不到符号
    private List<Course> enrolledCourses;
            ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:37: 错误: 找不到符号
    private List<Student> enrolledStudents;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:63: 错误: 找不到符号
    private List<Student> students;
            ^
  符号:   类 List
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample7\src\FJC.java:64: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 University
4 个错误
=== END COMPILE LOG ===*/

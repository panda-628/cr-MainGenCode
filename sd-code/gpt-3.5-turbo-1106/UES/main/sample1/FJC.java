/**
 * The Student class represents a student in the university.
 */
 class Student {
    private String name;
    private int id;
    private String type;
    private List<Course> enrolledCourses;

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in
     * @return true if enrollment is successful, false otherwise
     */
public Student() {
    }
    public boolean enrollInCourse(Course course) {
        // Implementation
    }

    /**
     * Drop a course by a student within the first two weeks.
     * @param dropDate The date of drop
     * @return true if drop is within the allowed period, false otherwise
     */
    public boolean dropCourse(Date dropDate) {
        // Implementation
    }

    // Getter and setter methods for all private properties

}

/**
 * The Course class represents a course in the university.
 */
 class Course {
    private String type;
    private List<Student> enrolledStudents;

    /**
     * Count full-time and part-time students in the course.
     * @return An array containing count of full-time and part-time students
     */
public Course() {
    }
    public int[] countStudentTypes() {
        // Implementation
    }

    // Getter and setter methods for all private properties
}

/**
 * The Semester class represents a semester in the university.
 */
 class Semester {
    private Date openingDate;
    private List<Course> courses;

    /**
     * Add a new research-based or project-based course to the current semester.
     * @param course The course to add
     * @return true if addition is successful, false otherwise
     */
public Semester() {
    }
    public boolean addCourse(Course course) {
        // Implementation
    }

    /**
     * Count current-semester courses by type.
     * @return An array containing count of research-based and project-based courses
     */
    public int[] countCourseTypes() {
        // Implementation
    }

    // Getter and setter methods for all private properties
}
/*=== COMPILE LOG ===
2025-06-29 16:15:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample1\src\FJC.java:8: 错误: 找不到符号
    private List<Course> enrolledCourses;
            ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample1\src\FJC.java:24: 错误: 找不到符号
    public boolean dropCourse(Date dropDate) {
                              ^
  符号:   类 Date
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample1\src\FJC.java:37: 错误: 找不到符号
    private List<Student> enrolledStudents;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample1\src\FJC.java:54: 错误: 找不到符号
    private Date openingDate;
            ^
  符号:   类 Date
  位置: 类 Semester
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample1\src\FJC.java:55: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Semester
5 个错误
=== END COMPILE LOG ===*/

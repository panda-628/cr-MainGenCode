/**
 * The Student class represents a student in the university.
 */
 class Student {
    private String name;
    private int id;
    private String type;
    private List<Course> enrolledCourses;

    /**
     * Get the name of the student.
     * @return The name of the student.
     */
public Student() {
    }
    public String getName() {
        return name;
    }

    /**
     * Set the name of the student.
     * @param name The name of the student.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the ID of the student.
     * @return The ID of the student.
     */
    public int getId() {
        return id;
    }

    /**
     * Set the ID of the student.
     * @param id The ID of the student.
     */
    public void setId(int id) {
        this.id = id;
    }

    // Other getter and setter methods for type and enrolledCourses

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in.
     * @return True if enrollment is successful, false otherwise.
     */
    public boolean enrollCourse(Course course) {
        // Implementation to enroll the student in a course
    }

    /**
     * Drop a course by a student within the first two weeks.
     * @param dropDate The date when the student wants to drop the course.
     * @return True if the drop date is within the allowed period, false otherwise.
     */
    public boolean dropCourse(Date dropDate) {
        // Implementation to drop a course within the first two weeks
    }
}

/**
 * The Course class represents a course in the university.
 */
 class Course {
    private String type;
    private String name;
    private List<Student> enrolledStudents;

    /**
     * Get the type of the course.
     * @return The type of the course.
     */
public Course() {
    }
    public String getType() {
        return type;
    }

    /**
     * Set the type of the course.
     * @param type The type of the course.
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * Get the name of the course.
     * @return The name of the course.
     */
    public String getName() {
        return name;
    }

    /**
     * Set the name of the course.
     * @param name The name of the course.
     */
    public void setName(String name) {
        this.name = name;
    }

    // Other getter and setter methods for enrolledStudents

    /**
     * Add a new course to the current semester.
     * @param course The course to add.
     * @return True if the course is added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        // Implementation to add a new course to the current semester
    }

    /**
     * Count the number of full-time and part-time students in the course.
     * @return An array containing the counts of full-time and part-time students.
     */
    public int[] countStudentsByType() {
        // Implementation to count full-time and part-time students in the course
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:15:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample2\src\FJC.java:8: 错误: 找不到符号
    private List<Course> enrolledCourses;
            ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample2\src\FJC.java:58: 错误: 找不到符号
    public boolean dropCourse(Date dropDate) {
                              ^
  符号:   类 Date
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample2\src\FJC.java:69: 错误: 找不到符号
    private List<Student> enrolledStudents;
            ^
  符号:   类 List
  位置: 类 Course
3 个错误
=== END COMPILE LOG ===*/

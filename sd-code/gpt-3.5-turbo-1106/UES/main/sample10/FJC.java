import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class Student {
    private String name;
    private String id;
    private String type;
    private List<Course> enrolledCourses;

    // Getter and Setter for name, id, type, enrolledCourses

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in
     * @return true if enrollment is successful, false otherwise
     */
public Student() {
    }
    public boolean enrollCourse(Course course) {
        if (enrolledCourses.size() < 5 && course.isValidCourse()) {
            enrolledCourses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drop a course by a student.
     * @param course The course to drop
     * @param semesterOpeningDate The opening date of the semester
     * @return true if drop is within the allowed period, false otherwise
     */
    public boolean dropCourse(Course course, LocalDate semesterOpeningDate) {
        LocalDate currentDate = LocalDate.now();
        if (enrolledCourses.contains(course) && currentDate.isBefore(semesterOpeningDate.plusDays(14))) {
            enrolledCourses.remove(course);
            return true;
        }
        return false;
    }

    // Other methods and fields as needed
}

 class Course {
    private String type;
    private List<Student> enrolledStudents;

    // Getter and Setter for type, enrolledStudents

    /**
     * Add a new course to the current semester.
     * @param newCourse The new course to add
     * @return true if addition is successful, false otherwise
     */
public Course() {
    }
    public boolean addCourse(Course newCourse) {
        if (!enrolledStudents.contains(newCourse)) {
            enrolledStudents.add(newCourse);
            return true;
        }
        return false;
    }

    /**
     * Count full-time and part-time students in the course.
     * @return An array containing the count of full-time and part-time students
     */
    public int[] countPartTimeFullTimeStudents() {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : enrolledStudents) {
            if (student.getType().equals("full-time")) {
                fullTimeCount++;
            } else {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Count current-semester courses by type.
     * @return An array containing the count of research-based and project-based courses
     */
    public int[] countCoursesByType() {
        int researchBasedCount = 0;
        int projectBasedCount = 0;
        for (Course course : enrolledStudents) {
            if (course.getType().equals("research-based")) {
                researchBasedCount++;
            } else {
                projectBasedCount++;
            }
        }
        return new int[]{researchBasedCount, projectBasedCount};
    }

    // Other methods and fields as needed
}
/*=== COMPILE LOG ===
2025-06-29 16:15:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample10\src\FJC.java:19: 错误: 找不到符号
        if (enrolledCourses.size() < 5 && course.isValidCourse()) {
                                                ^
  符号:   方法 isValidCourse()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample10\src\FJC.java:57: 错误: 不兼容的类型: Course无法转换为Student
            enrolledStudents.add(newCourse);
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample10\src\FJC.java:71: 错误: 找不到符号
            if (student.getType().equals("full-time")) {
                       ^
  符号:   方法 getType()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample10\src\FJC.java:87: 错误: 不兼容的类型: Student无法转换为Course
        for (Course course : enrolledStudents) {
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample10\src\FJC.java:88: 错误: 找不到符号
            if (course.getType().equals("research-based")) {
                      ^
  符号:   方法 getType()
  位置: 类型为Course的变量 course
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
5 个错误
=== END COMPILE LOG ===*/

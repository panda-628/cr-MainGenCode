import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Student {
    private String name;
    private int id;
    private boolean isFullTime;
    private List<Course> enrolledCourses;

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in
     * @return True if enrollment is successful, false otherwise
     */
public Student() {
    }
    public boolean enrollInCourse(Course course) {
        if (enrolledCourses.size() < 5 && course.isValidCourse()) {
            enrolledCourses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drop a course by a student within the first two weeks after the semester opening date.
     * @param dropDate The date the student wants to drop the course
     * @param semesterOpeningDate The opening date of the semester
     * @return True if the drop date is within the allowed period, false otherwise
     */
    public boolean dropCourse(Date dropDate, Date semesterOpeningDate) {
        long diffInMillies = Math.abs(dropDate.getTime() - semesterOpeningDate.getTime());
        long diffInDays = diffInMillies / (1000 * 60 * 60 * 24);
        return diffInDays <= 14;
    }
}

 class Course {
    private String name;
    private String type;
    private List<Student> enrolledStudents;

    /**
     * Add a new research-based or project-based course to the current semester, provided it does not already exist.
     * @param course The course to add
     * @return True if the course is added successfully, false otherwise
     */
public Course() {
    }
    public boolean addCourse(Course course) {
        if (!courseExists(course)) {
            // Add the course to the current semester
            return true;
        }
        return false;
    }

    /**
     * Count full-time and part-time students in the course.
     * @return An array containing the count of full-time and part-time students enrolled in the course
     */
    public int[] countFullTimeAndPartTimeStudents() {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : enrolledStudents) {
            if (student.isFullTime()) {
                fullTimeCount++;
            } else {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }
}

 class University {
    private Date semesterOpeningDate;
    private List<Course> currentSemesterCourses;

    /**
     * Count current-semester courses by type.
     * @return An array containing the count of research-based and project-based courses in the current semester
     */
public University() {
    }
    public int[] countCoursesByType() {
        int researchBasedCount = 0;
        int projectBasedCount = 0;
        for (Course course : currentSemesterCourses) {
            if (course.getType().equals("research-based")) {
                researchBasedCount++;
            } else {
                projectBasedCount++;
            }
        }
        return new int[]{researchBasedCount, projectBasedCount};
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:15:35
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample3\src\FJC.java:17: 错误: 找不到符号
        if (enrolledCourses.size() < 5 && course.isValidCourse()) {
                                                ^
  符号:   方法 isValidCourse()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample3\src\FJC.java:48: 错误: 找不到符号
        if (!courseExists(course)) {
             ^
  符号:   方法 courseExists(Course)
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample3\src\FJC.java:63: 错误: 找不到符号
            if (student.isFullTime()) {
                       ^
  符号:   方法 isFullTime()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample3\src\FJC.java:85: 错误: 找不到符号
            if (course.getType().equals("research-based")) {
                      ^
  符号:   方法 getType()
  位置: 类型为Course的变量 course
4 个错误
=== END COMPILE LOG ===*/

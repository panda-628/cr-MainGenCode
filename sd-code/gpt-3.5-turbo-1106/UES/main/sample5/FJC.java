import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Student {
    private String name;
    private int id;
    private boolean isFullTime;
    private List<Course> enrolledCourses;

    // Getter and setter methods for all private properties

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in
     * @return True if enrollment is successful, otherwise false
     */
public Student() {
    }
    public boolean enrollCourse(Course course) {
        if (enrolledCourses.size() < 5 && course.isValid()) {
            enrolledCourses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drop a course by a student within the first two weeks.
     * @param dropDate The date the student wants to drop the course
     * @param semesterOpeningDate The opening date of the semester
     * @return True if drop is within the allowed period, otherwise false
     */
    public boolean dropCourse(Date dropDate, Date semesterOpeningDate) {
        long diffInMillies = Math.abs(dropDate.getTime() - semesterOpeningDate.getTime());
        long diffInDays = diffInMillies / (1000 * 60 * 60 * 24);
        if (diffInDays <= 14) {
            enrolledCourses.removeIf(course -> course.getEnrolledStudents().contains(this));
            return true;
        }
        return false;
    }
}

 class Course {
    private String type;
    private List<Student> enrolledStudents;

    // Getter and setter methods for all private properties

    /**
     * Add a new research-based or project-based course to the current semester.
     * @param courseType The type of the course to add
     * @return True if addition is successful, otherwise false
     */
public Course() {
    }
    public boolean addCourse(String courseType) {
        if (type.equals(courseType)) {
            return false;
        }
        type = courseType;
        return true;
    }

    /**
     * Count full-time and part-time students in the course.
     * @return An array where index 0 is the count of full-time students and index 1 is the count of part-time students
     */
    public int[] countStudentsByType() {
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
    private List<Course> courses;

    // Getter and setter methods for all private properties

    /**
     * Count current-semester courses by type.
     * @return An array where index 0 is the count of research-based courses and index 1 is the count of project-based courses
     */
public University() {
    }
    public int[] countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.getType().equals("research")) {
                researchCount++;
            } else {
                projectCount++;
            }
        }
        return new int[]{researchCount, projectCount};
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:15:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample5\src\FJC.java:19: 错误: 找不到符号
        if (enrolledCourses.size() < 5 && course.isValid()) {
                                                ^
  符号:   方法 isValid()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample5\src\FJC.java:36: 错误: 找不到符号
            enrolledCourses.removeIf(course -> course.getEnrolledStudents().contains(this));
                                                     ^
  符号:   方法 getEnrolledStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample5\src\FJC.java:70: 错误: 找不到符号
            if (student.isFullTime()) {
                       ^
  符号:   方法 isFullTime()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample5\src\FJC.java:94: 错误: 找不到符号
            if (course.getType().equals("research")) {
                      ^
  符号:   方法 getType()
  位置: 类型为Course的变量 course
4 个错误
=== END COMPILE LOG ===*/

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Student {
    private String name;
    private int id;
    private String type;
    private List<Course> coursesEnrolled;

    // Constructor
public Student() {
        this.coursesEnrolled = new ArrayList<>();
    }
    public Student(String name, int id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.coursesEnrolled = new ArrayList<>();
    }

    // Getter and setter methods

    /**
     * Enroll a student in a course.
     *
     * @param course The course to enroll in
     * @return true if enrollment is successful, false otherwise
     */
    public boolean enrollCourse(Course course) {
        if (coursesEnrolled.size() < 5 && !coursesEnrolled.contains(course)) {
            coursesEnrolled.add(course);
            return true;
        }
        return false;
    }

    /**
     * Drop a course by a student within the first two weeks after the semester opening date.
     *
     * @param dropDate The date of dropping the course
     * @param semesterOpeningDate The opening date of the semester
     * @return true if drop is within the allowed period, false otherwise
     */
    public boolean dropCourse(Date dropDate, Date semesterOpeningDate) {
        long diffInMillies = Math.abs(dropDate.getTime() - semesterOpeningDate.getTime());
        long diffInDays = diffInMillies / (1000 * 60 * 60 * 24);
        if (diffInDays <= 14 && coursesEnrolled.contains(course)) {
            coursesEnrolled.remove(course);
            return true;
        }
        return false;
    }
}

 class Course {
    private String type;
    private List<Student> enrolledStudents;

    // Constructor
public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String type) {
        this.type = type;
        this.enrolledStudents = new ArrayList<>();
    }

    // Getter and setter methods

    /**
     * Add a new research-based or project-based course to the current semester.
     *
     * @param course The course to add
     * @return true if addition is successful, false otherwise
     */
    public boolean addCourse(Course course) {
        if (!enrolledStudents.contains(course)) {
            enrolledStudents.add(course);
            return true;
        }
        return false;
    }

    /**
     * Count full-time and part-time students in the course.
     *
     * @return An array containing count of full-time and part-time students respectively
     */
    public int[] countStudentsByType() {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : enrolledStudents) {
            if (student.getType().equals("full-time")) {
                fullTimeCount++;
            } else if (student.getType().equals("part-time")) {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }
}

 class University {
    private Date semesterOpeningDate;
    private List<Course> courses;

    // Constructor
public University() {
        this.courses = new ArrayList<>();
    }
    public University(Date semesterOpeningDate) {
        this.semesterOpeningDate = semesterOpeningDate;
        this.courses = new ArrayList<>();
    }

    // Getter and setter methods

    /**
     * Count current-semester courses by type.
     *
     * @return An array containing count of research-based and project-based courses respectively
     */
    public int[] countCoursesByType() {
        int researchBasedCount = 0;
        int projectBasedCount = 0;
        for (Course course : courses) {
            if (course.getType().equals("research-based")) {
                researchBasedCount++;
            } else if (course.getType().equals("project-based")) {
                projectBasedCount++;
            }
        }
        return new int[]{researchBasedCount, projectBasedCount};
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:15:38
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:45: 错误: 找不到符号
        if (diffInDays <= 14 && coursesEnrolled.contains(course)) {
                                                         ^
  符号:   变量 course
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:46: 错误: 找不到符号
            coursesEnrolled.remove(course);
                                   ^
  符号:   变量 course
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:73: 错误: 不兼容的类型: Course无法转换为Student
            enrolledStudents.add(course);
                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:88: 错误: 找不到符号
            if (student.getType().equals("full-time")) {
                       ^
  符号:   方法 getType()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:90: 错误: 找不到符号
            } else if (student.getType().equals("part-time")) {
                              ^
  符号:   方法 getType()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:119: 错误: 找不到符号
            if (course.getType().equals("research-based")) {
                      ^
  符号:   方法 getType()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample9\src\FJC.java:121: 错误: 找不到符号
            } else if (course.getType().equals("project-based")) {
                             ^
  符号:   方法 getType()
  位置: 类型为Course的变量 course
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
7 个错误
=== END COMPILE LOG ===*/

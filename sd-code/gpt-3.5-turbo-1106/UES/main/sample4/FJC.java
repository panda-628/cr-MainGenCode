import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class Student {
    private String name;
    private String id;
    private boolean isFullTime;
    private List<Course> enrolledCourses;

    // Getter and setter methods

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in
     * @return true if enrollment is successful, false otherwise
     */
public Student() {
    }
    public boolean enrollCourse(Course course) {
        // Logic to enroll the student in a course
    }

    /**
     * Drop a course by a student within the first two weeks.
     * @param dropDate The date the student wants to drop the course
     * @param semesterOpeningDate The opening date of the semester
     * @return true if drop is within allowed period, false otherwise
     */
    public boolean dropCourse(Date dropDate, Date semesterOpeningDate) {
        // Logic to drop a course within the allowed period
    }
}

 class Course {
    private String type;
    private List<Student> enrolledStudents;

    // Getter and setter methods

    /**
     * Add a new research-based or project-based course to the current semester.
     * @param courseType The type of course to add
     * @return true if addition is successful, false otherwise
     */
public Course() {
    }
    public boolean addCourse(String courseType) {
        // Logic to add a new course to the semester
    }

    /**
     * Count full-time and part-time students in a course.
     * @return An array of counts where index 0 is full-time and index 1 is part-time
     */
    public int[] countFullTimeAndPartTimeStudents() {
        // Logic to count full-time and part-time students in the course
    }
}

 class University {
    private Date semesterOpeningDate;
    private List<Course> currentSemesterCourses;

    // Getter and setter methods

    /**
     * Count current-semester courses by type.
     * @return An array of counts where index 0 is research-based and index 1 is project-based
     */
public University() {
    }
    public int[] countCoursesByType() {
        // Logic to count current semester courses by type
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:15:34
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample4\src\FJC.java:20: 错误: 缺少返回语句
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\UES_sample4\src\FJC.java:30: 错误: 缺少返回语句
    }
    ^
2 个错误
=== END COMPILE LOG ===*/

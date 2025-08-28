import java.util.Date;
import java.util.List;

/**
 * Represents an academic program that contains multiple courses.
 */
 class AcademicProgram {
    private List<Course> courses;

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     * @return The total classroom capacity in the academic program.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Calculate the average grade of students enrolled in a specific Course within an Academic Program.
     * @param courseCode The code of the course.
     * @return The average grade of students in the course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        // Method implementation
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day for which to count the courses.
     * @return The number of courses on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        // Method implementation
    }
}

/**
 * Represents a course in the Academic Program.
 */
 class Course {
    private String name;
    private String code;
    private Date startTime;
    private Date endTime;
    private String[] courseDays;
    private int quota;
    private int weeklyHours;
    private Classroom classroom;

    /**
     * Increase the quota of the course by a specified amount.
     * @param amount The amount by which to increase the quota.
     */
    public void increaseQuotaBy(int amount) {
        // Method implementation
    }

    /**
     * Decrease the quota of the course by a specified amount.
     * @param amount The amount by which to decrease the quota.
     */
    public void decreaseQuotaBy(int amount) {
        // Method implementation
    }

    /**
     * Change the weekly hours of the course to a new value.
     * @param newHours The new value for weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        // Method implementation
    }

    /**
     * Change the days of the week on which the course is taught.
     * @param newDays The new array of course days.
     */
    public void changeCourseDays(String[] newDays) {
        // Method implementation
    }
}

/**
 * Represents a classroom in the academic program.
 */
 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;
}

/**
 * Represents an instructor in the academic program.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;

    /**
     * Determine the total number of students enrolled in all courses of a specific Instructor.
     * @return The total number of students enrolled in the instructor's courses.
     */
    public int getTotalEnrolledStudents() {
        // Method implementation
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     * @return The remaining quota for the instructor's courses.
     */
    public int getRemainingQuota() {
        // Method implementation
    }
}

/**
 * Represents a student in the academic program.
 */
 class Student {
    /**
     * Enroll in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        // Method implementation
    }

    /**
     * Drop a course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        // Method implementation
    }
}

/**
 * Represents the enrollment of a student in a course.
 */
 class Enrollment {
    private double grade;
    private Student student;
    private Course course;
}
/*=== COMPILE LOG ===
2025-06-29 05:20:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample1\src\FJC.java:17: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                   ^
  符号:   方法 getClassroom()
  位置: 类型为Course的变量 course
1 个错误
=== END COMPILE LOG ===*/

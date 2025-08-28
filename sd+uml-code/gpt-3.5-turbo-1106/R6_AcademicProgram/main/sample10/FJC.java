import java.util.Date;
import java.util.List;

/**
 * Represents an Academic Program.
 */
 class AcademicProgram {
    private List<Course> courses;

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     *
     * @return Total capacity of all classrooms in the Academic Program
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
     *
     * @param courseCode Code of the course
     * @return Average grade of students in the course
     */
    public double getAverageGradeInCourse(String courseCode) {
        // Method implementation to calculate average grade
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     *
     * @param day Day for which to count courses
     * @return Number of courses on the specified day
     */
    public int getCourseCountOnDay(String day) {
        // Method implementation to count courses on a specific day
    }
}

/**
 * Represents a Course in the Academic Program.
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
     *
     * @param amount Amount by which to increase the quota
     */
    public void increaseQuotaBy(int amount) {
        // Method implementation to increase course quota
    }

    /**
     * Decrease the quota of the course by a specified amount.
     *
     * @param amount Amount by which to decrease the quota
     */
    public void decreaseQuotaBy(int amount) {
        // Method implementation to decrease course quota
    }

    /**
     * Change the weekly hours of the course to a new value.
     *
     * @param newHours New weekly hours for the course
     */
    public void changeWeeklyHours(int newHours) {
        // Method implementation to change weekly hours
    }

    /**
     * Change the days on which the course is taught.
     *
     * @param newDays New course days
     */
    public void changeCourseDays(String[] newDays) {
        // Method implementation to change course days
    }

    public Classroom getClassroom() {
        return classroom;
    }
}

/**
 * Represents a Classroom.
 */
 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;
}

/**
 * Represents an Instructor.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;

    /**
     * Determine the total number of students enrolled in all courses of a specific Instructor.
     *
     * @return Total number of students enrolled in the instructor's courses
     */
    public int getTotalEnrolledStudents() {
        // Method implementation to calculate total enrolled students
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     *
     * @return Remaining quota for all courses of the instructor
     */
    public int getRemainingQuota() {
        // Method implementation to calculate remaining quota
    }
}

/**
 * Represents a Student.
 */
 class Student {
    public void enrollInCourse(Course course) {
        // Method implementation to enroll in a course
    }

    public void dropCourse(Course course) {
        // Method implementation to drop a course
    }
}

/**
 * Represents an Enrollment between a student and a course.
 */
 class Enrollment {
    private double grade;
    private Student student;
    private Course course;
}
/*=== COMPILE LOG ===
2025-06-29 05:20:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample10\src\FJC.java:18: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                                  ^
  符号:   方法 getCapacity()
  位置: 类 Classroom
1 个错误
=== END COMPILE LOG ===*/

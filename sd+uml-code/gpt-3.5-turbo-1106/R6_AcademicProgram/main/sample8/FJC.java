import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents an Academic Program in the Software Engineering Department.
 */
 class AcademicProgram {
    private List<Course> courses;

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     * @return Total capacity of all classrooms used in the Academic Program.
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
     * @return Average grade of students enrolled in the specified Course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        // Logic to calculate average grade
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day for which to find the number of courses.
     * @return The number of courses taught on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        // Logic to count courses on the specified day
    }

    // Getter and setter for courses
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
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
     * @param amount The amount by which to increase the quota.
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decrease the quota of the course by a specified amount.
     * @param amount The amount by which to decrease the quota.
     */
    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    /**
     * Change the weekly hours of the course to a new value.
     * @param newHours The new value for weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Change the days on which the course is scheduled to the new set of days.
     * @param newDays The new set of days for the course.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    // Getter and setter methods for all private fields
}

/**
 * Represents a Classroom in the Academic Program.
 */
 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    // Getter and setter methods for all private fields
}

/**
 * Represents an Instructor in the Academic Program.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;

    /**
     * Determine the total number of students enrolled in all courses of a specific Instructor.
     * @return Total number of students enrolled in the Instructor's courses.
     */
    public int getTotalEnrolledStudents() {
        // Logic to calculate total enrolled students
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     * @return Remaining quota for all courses of the Instructor.
     */
    public int getRemainingQuota() {
        // Logic to calculate remaining quota
    }

    // Getter and setter methods for all private fields
}

/**
 * Represents a Student in the Academic Program.
 */
 class Student {
    /**
     * Enroll in a specific course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        // Logic to enroll in course
    }

    /**
     * Drop a specific course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        // Logic to drop course
    }
}

/**
 * Represents the enrollment of a Student in a Course.
 */
 class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    // Getter and setter methods for all private fields
}
/*=== COMPILE LOG ===
2025-06-29 05:20:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample8\src\FJC.java:18: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                   ^
  符号:   方法 getClassroom()
  位置: 类型为Course的变量 course
1 个错误
=== END COMPILE LOG ===*/

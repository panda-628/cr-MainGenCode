import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents an Academic Program which contains multiple courses.
 */
 class AcademicProgram {
    private List<Course> courses;

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     *
     * @return Total capacity of all classrooms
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
     * @param courseCode The code of the course
     * @return Average grade of students in the course
     */
    public double getAverageGradeInCourse(String courseCode) {
        // Logic to calculate average grade
        return 0.0; // Placeholder value
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     *
     * @param day The day for which to find the course count
     * @return Number of courses on the specified day
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getCourseDays().contains(day)) {
                count++;
            }
        }
        return count;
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
    private List<String> courseDays;
    private int quota;
    private int weeklyHours;
    private Classroom classroom;

    /**
     * Increase the quota of the course by a specified amount.
     *
     * @param amount The amount by which to increase the quota
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decrease the quota of the course by a specified amount.
     *
     * @param amount The amount by which to decrease the quota
     */
    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    /**
     * Change the weekly hours of the course to a new value.
     *
     * @param newHours The new weekly hours for the course
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Change the course days to a new set of days.
     *
     * @param newDays The new course days
     */
    public void changeCourseDays(List<String> newDays) {
        this.courseDays = newDays;
    }
}

/**
 * Represents a Classroom used for teaching courses.
 */
class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;
}

/**
 * Represents an Instructor who teaches courses in the Academic Program.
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
        int totalStudents = 0;
        // Logic to calculate total enrolled students
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     *
     * @return Remaining quota for the instructor's courses
     */
    public int getRemainingQuota() {
        int remainingQuota = 0;
        // Logic to calculate remaining quota
        return remainingQuota;
    }
}

/**
 * Represents a Student enrolled in the Academic Program.
 */
class Student {
    public void enrollInCourse(Course course) {
        // Logic to enroll in course
    }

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
}
/*=== COMPILE LOG ===
2025-06-29 05:20:10
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample6\src\FJC.java:19: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                   ^
  符号:   方法 getClassroom()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample6\src\FJC.java:44: 错误: 找不到符号
            if (course.getCourseDays().contains(day)) {
                      ^
  符号:   方法 getCourseDays()
  位置: 类型为Course的变量 course
2 个错误
=== END COMPILE LOG ===*/

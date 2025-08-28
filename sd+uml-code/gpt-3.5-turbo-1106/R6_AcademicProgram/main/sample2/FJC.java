import java.util.Date;
import java.util.List;

/**
 * Represents an academic program that contains multiple courses.
 */
 class AcademicProgram {
    private List<Course> courses;

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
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
     * @param courseCode The code of the course
     * @return Average grade of students in the course
     */
    public double getAverageGradeInCourse(String courseCode) {
        // Logic to calculate average grade
        return 0.0;
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day for which to count the courses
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
 * Represents a course in an academic program.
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
     * @param amount The amount by which to increase the quota
     */
    public void increaseQuotaBy(int amount) {
        quota += amount;
    }

    /**
     * Decrease the quota of the course by a specified amount.
     * @param amount The amount by which to decrease the quota
     */
    public void decreaseQuotaBy(int amount) {
        quota -= amount;
    }

    /**
     * Change the weekly hours of the course to a new value.
     * @param newHours The new value for weekly hours
     */
    public void changeWeeklyHours(int newHours) {
        weeklyHours = newHours;
    }

    /**
     * Change the days on which the course is taught.
     * @param newDays The new array of days for the course
     */
    public void changeCourseDays(String[] newDays) {
        courseDays = newDays;
    }

    public Classroom getClassroom() {
        return classroom;
    }
}

/**
 * Represents a classroom in a university.
 */
 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;
}

/**
 * Represents an instructor in a university.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;

    /**
     * Determine the total number of students enrolled in all courses of a specific Instructor.
     * @return Total number of students enrolled in the instructor's courses
     */
    public int getTotalEnrolledStudents() {
        // Logic to calculate total enrolled students
        return 0;
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     * @return Remaining quota for all courses of the instructor
     */
    public int getRemainingQuota() {
        // Logic to calculate remaining quota
        return 0;
    }
}

/**
 * Represents a student in a university.
 */
 class Student {
    /**
     * Enroll in a course.
     * @param course The course to enroll in
     */
    public void enrollInCourse(Course course) {
        // Logic to enroll in the course
    }

    /**
     * Drop a course.
     * @param course The course to drop
     */
    public void dropCourse(Course course) {
        // Logic to drop the course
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
2025-06-29 05:20:09
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample2\src\FJC.java:17: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                                  ^
  符号:   方法 getCapacity()
  位置: 类 Classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample2\src\FJC.java:40: 错误: 找不到符号
            if (course.getCourseDays().contains(day)) {
                      ^
  符号:   方法 getCourseDays()
  位置: 类型为Course的变量 course
2 个错误
=== END COMPILE LOG ===*/

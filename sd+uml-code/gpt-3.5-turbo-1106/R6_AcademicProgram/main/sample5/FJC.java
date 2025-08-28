import java.util.Date;
import java.util.List;

/**
 * Represents an Academic Program with multiple courses.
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
        // Implementation logic to calculate average grade
        return 0.0; // Placeholder value
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The specified day
     * @return Number of courses on the specified day
     */
    public int getCourseCountOnDay(String day) {
        // Implementation logic to count courses on a specific day
        return 0; // Placeholder value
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
     * Increase the quota limit of the course.
     * @param amount The amount by which to increase the quota
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decrease the quota limit of the course.
     * @param amount The amount by which to decrease the quota
     */
    public void decreaseQuotaBy(int amount) {
        if (this.quota - amount >= 0) {
            this.quota -= amount;
        } else {
            // Throw custom exception for invalid quota decrease
        }
    }

    /**
     * Change the weekly hours of the course.
     * @param newHours The new weekly hours
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Change the course days of the course.
     * @param newDays The new course days
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }
}

/**
 * Represents a Classroom in the Academic Program.
 */
 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;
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
     * @return Total number of students in the instructor's courses
     */
    public int getTotalEnrolledStudents() {
        // Implementation logic to count enrolled students
        return 0; // Placeholder value
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     * @return Remaining quota for the instructor's courses
     */
    public int getRemainingQuota() {
        // Implementation logic to calculate remaining quota
        return 0; // Placeholder value
    }
}

/**
 * Represents a Student in the Academic Program.
 */
 class Student {
    public void enrollInCourse(Course course) {
        // Implementation logic to enroll in a course
    }

    public void dropCourse(Course course) {
        // Implementation logic to drop a course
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
2025-06-29 05:20:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample5\src\FJC.java:17: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                                  ^
  符号:   方法 getCapacity()
  位置: 类 Classroom
1 个错误
=== END COMPILE LOG ===*/

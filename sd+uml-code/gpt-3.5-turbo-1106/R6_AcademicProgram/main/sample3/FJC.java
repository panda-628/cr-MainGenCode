import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
        // Method implementation
        return 0.0;
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     *
     * @param day The specific day
     * @return Number of courses on the specified day
     */
    public int getCourseCountOnDay(String day) {
        // Method implementation
        return 0;
    }

    // Getter and setter for courses
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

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
     * Increase the quota of the course by a specific amount.
     *
     * @param amount Amount to increase the quota by
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decrease the quota of the course by a specific amount.
     *
     * @param amount Amount to decrease the quota by
     */
    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    /**
     * Change the weekly hours of the course to a new value.
     *
     * @param newHours New weekly hours for the course
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Change the course days to a new set of days.
     *
     * @param newDays New course days
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    // Getter and setter methods for private fields
    // ...

    // Getter and setter for classroom
    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }
}

 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    // Getter and setter methods for private fields
    // ...

}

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
        // Method implementation
        return 0;
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     *
     * @return Remaining quota for the instructor's courses
     */
    public int getRemainingQuota() {
        // Method implementation
        return 0;
    }

    // Getter and setter methods for private fields
    // ...
}

 class Student {
    public void enrollInCourse(Course course) {
        // Method implementation
    }

    public void dropCourse(Course course) {
        // Method implementation
    }
}

 class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    // Getter and setter methods for private fields
    // ...
}
/*=== COMPILE LOG ===
2025-06-29 05:20:11
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample3\src\FJC.java:16: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                                  ^
  符号:   方法 getCapacity()
  位置: 类 Classroom
1 个错误
=== END COMPILE LOG ===*/

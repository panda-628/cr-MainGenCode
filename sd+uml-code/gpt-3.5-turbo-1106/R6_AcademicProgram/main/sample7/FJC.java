import java.util.Date;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses;

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     * @return Total capacity of all classrooms in the academic program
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
        // Implementation to calculate average grade in the course
        return 0.0; // Placeholder, actual calculation to be implemented
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day for which to find the course count
     * @return Number of courses on the specified day
     */
    public int getCourseCountOnDay(String day) {
        // Implementation to count the number of courses on the specified day
        return 0; // Placeholder, actual count to be implemented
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
     * Increase the quota of the course by a specified amount.
     * @param amount The amount by which to increase the quota
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decrease the quota of the course by a specified amount.
     * @param amount The amount by which to decrease the quota
     */
    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    /**
     * Change the weekly hours of the course to a new value.
     * @param newHours The new value for weekly hours
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Change the days on which the course is held to a new set of days.
     * @param newDays The new set of days for the course
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    public Classroom getClassroom() {
        return classroom;
    }
}

class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;
}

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
        // Implementation to calculate total enrolled students
        return 0; // Placeholder, actual count to be implemented
    }

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     * @return Remaining quota for all courses of the instructor
     */
    public int getRemainingQuota() {
        // Implementation to calculate remaining quota
        return 0; // Placeholder, actual calculation to be implemented
    }
}

class Student {
    public void enrollInCourse(Course course) {
        // Implementation to enroll in the course
    }

    public void dropCourse(Course course) {
        // Implementation to drop the course
    }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;
}
/*=== COMPILE LOG ===
2025-06-29 05:20:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_032227_gpt-3.5-turbo-1106\R6_AcademicProgram_sample7\src\FJC.java:14: 错误: 找不到符号
            totalCapacity += course.getClassroom().getCapacity();
                                                  ^
  符号:   方法 getCapacity()
  位置: 类 Classroom
1 个错误
=== END COMPILE LOG ===*/

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an Academic Program containing multiple courses.
 */
class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Calculate the total capacity of all classrooms used in the Academic Program.
     * @return Total classroom capacity in an academic program.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Calculate the average grade of students enrolled in a specific Course.
     * @param courseCode The code of the course.
     * @return Average student grade in the specified course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                return course.calculateAverageGrade();
            }
        }
        return 0.0; // No students enrolled or course not found
    }

    /**
     * Find the total number of courses taught on a given day.
     * @param day The day of the week to check (e.g. "Monday").
     * @return Number of courses on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equalsIgnoreCase(day)) {
                    count++;
                }
            }
        }
        return count;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }
}

/**
 * Represents a Course with various attributes and methods to manage quotas and schedules.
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
    private List<Enrollment> enrollments;

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, int weeklyHours, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = courseDays;
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.classroom = classroom;
        this.enrollments = new ArrayList<>();
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public String getCode() {
        return code;
    }

    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        this.quota = Math.max(0, this.quota - amount);
    }

    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    public void enrollStudent(Student student, double grade) {
        if (enrollments.size() < quota) {
            Enrollment enrollment = new Enrollment(grade, student, this);
            enrollments.add(enrollment);
        }
    }

    public double calculateAverageGrade() {
        if (enrollments.isEmpty()) return 0.0;
        double total = 0.0;
        for (Enrollment enrollment : enrollments) {
            total += enrollment.getGrade();
        }
        return total / enrollments.size();
    }

    public String[] getCourseDays() {
        return courseDays;
    }
}

/**
 * Represents a Classroom with its attributes.
 */
class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    public Classroom(String id, int capacity, String floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    public int getCapacity() {
        return capacity;
    }
}

/**
 * Represents an Instructor with their attributes and methods to manage course enrollments.
 */
class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculate the total number of students enrolled in all courses of this instructor.
     * @return Total number of students in the instructor's courses.
     */
    public int getTotalEnrolledStudents() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrollments().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses of this instructor.
     * @return Remaining quota in the instructor's courses.
     */
    public int getRemainingQuota() {
        int totalQuota = 0;
        for (Course course : courses) {
            totalQuota += course.getQuota() - course.getEnrollments().size();
        }
        return totalQuota;
    }
}

/**
 * Represents a Student that can enroll in courses.
 */
class Student {
    private String name;
    private String surname;

    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public void enrollInCourse(Course course, double grade) {
        course.enrollStudent(this, grade);
    }

    public void dropCourse(Course course) {
        // Implementation to drop a course can be added here
    }
}

/**
 * Represents an Enrollment that links a student to a course and stores their grade.
 */
class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(double grade, Student student, Course course) {
        this.grade = grade;
        this.student = student;
        this.course = course;
    }

    public double getGrade() {
        return grade;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:27:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample3\src\FJC.java:190: 错误: 找不到符号
            totalStudents += course.getEnrollments().size();
                                   ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample3\src\FJC.java:202: 错误: 找不到符号
            totalQuota += course.getQuota() - course.getEnrollments().size();
                                ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample3\src\FJC.java:202: 错误: 找不到符号
            totalQuota += course.getQuota() - course.getEnrollments().size();
                                                    ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
3 个错误
=== END COMPILE LOG ===*/

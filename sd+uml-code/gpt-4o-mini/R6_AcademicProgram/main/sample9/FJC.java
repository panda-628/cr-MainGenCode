import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an academic program containing multiple courses.
 */
class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Calculates the total capacity of all classrooms used in this academic program.
     * @return The total classroom capacity.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            if (course.getClassroom() != null) {
                totalCapacity += course.getClassroom().getCapacity();
            }
        }
        return totalCapacity;
    }

    /**
     * Calculates the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course for which the average grade is calculated.
     * @return The average grade of students in the course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                return course.calculateAverageGrade();
            }
        }
        return 0.0; // Return 0 if course not found
    }

    /**
     * Counts the total number of courses taught on a specific day.
     * @param day The day to check for courses.
     * @return The number of courses on the specified day.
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
 * Represents a course in the academic program.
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

    public String[] getCourseDays() {
        return courseDays;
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

    /**
     * Calculates the average grade of all students enrolled in this course.
     * @return The average grade of students.
     */
    public double calculateAverageGrade() {
        if (enrollments.isEmpty()) {
            return 0.0; // Avoid division by zero
        }
        double totalGrade = 0.0;
        for (Enrollment enrollment : enrollments) {
            totalGrade += enrollment.getGrade();
        }
        return totalGrade / enrollments.size();
    }
    
    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }
}

/**
 * Represents a classroom where courses are held.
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
 * Represents an instructor who teaches courses.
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
     * Calculates the total number of students enrolled in all courses taught by this instructor.
     * @return The total number of enrolled students.
     */
    public int getTotalEnrolledStudents() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrollments().size();
        }
        return totalStudents;
    }

    /**
     * Calculates the remaining quota for all courses taught by this instructor.
     * @return The total remaining quota across all courses.
     */
    public int getRemainingQuota() {
        int totalRemainingQuota = 0;
        for (Course course : courses) {
            totalRemainingQuota += (course.getQuota() - course.getEnrollments().size());
        }
        return totalRemainingQuota;
    }
}

/**
 * Represents a student who can enroll in courses.
 */
class Student {
    private List<Course> enrolledCourses;

    public Student() {
        this.enrolledCourses = new ArrayList<>();
    }

    /**
     * Enrolls the student in a course.
     * @param course The course to enroll the student in.
     */
    public void enrollInCourse(Course course) {
        if (course.getEnrollments().size() < course.getQuota()) {
            Enrollment enrollment = new Enrollment(this, course);
            course.addEnrollment(enrollment);
            enrolledCourses.add(course);
        }
    }

    /**
     * Drops the course from the student's enrollment.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        enrolledCourses.remove(course);
        // Remove enrollment from course
        course.getEnrollments().removeIf(enrollment -> enrollment.getStudent().equals(this));
    }
}

/**
 * Represents the enrollment of a student in a course.
 */
class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = 0.0; // Default grade
    }

    public double getGrade() {
        return grade;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:27:55
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample9\src\FJC.java:228: 错误: 找不到符号
        if (course.getEnrollments().size() < course.getQuota()) {
                  ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample9\src\FJC.java:228: 错误: 找不到符号
        if (course.getEnrollments().size() < course.getQuota()) {
                                                   ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample9\src\FJC.java:242: 错误: 找不到符号
        course.getEnrollments().removeIf(enrollment -> enrollment.getStudent().equals(this));
              ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample9\src\FJC.java:195: 错误: 找不到符号
            totalStudents += course.getEnrollments().size();
                                   ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample9\src\FJC.java:207: 错误: 找不到符号
            totalRemainingQuota += (course.getQuota() - course.getEnrollments().size());
                                          ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample9\src\FJC.java:207: 错误: 找不到符号
            totalRemainingQuota += (course.getQuota() - course.getEnrollments().size());
                                                              ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
6 个错误
=== END COMPILE LOG ===*/

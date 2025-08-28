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
     * Calculate the total capacity of all classrooms used in the Academic Program.
     * @return Total classroom capacity.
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
     * Calculate the average grade of students enrolled in a specific Course.
     * @param courseCode The course code for which to calculate the average grade.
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
     * Count the total number of courses taught on a specific day.
     * @param day The day for which to count the courses.
     * @return The number of courses taught on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equalsIgnoreCase(day)) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public List<Course> getCourses() {
        return courses;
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

    /**
     * Increase the course quota by a specified amount.
     * @param amount The amount to increase the quota by.
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decrease the course quota by a specified amount.
     * @param amount The amount to decrease the quota by.
     */
    public void decreaseQuotaBy(int amount) {
        this.quota = Math.max(0, this.quota - amount);
    }

    /**
     * Change the weekly hours of the course.
     * @param newHours The new number of weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Change the days on which the course is taught.
     * @param newDays The new days for the course.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Get the classroom associated with this course.
     * @return The classroom for the course.
     */
    public Classroom getClassroom() {
        return classroom;
    }

    /**
     * Get the course's code.
     * @return The course code.
     */
    public String getCode() {
        return code;
    }

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return The average grade of enrolled students.
     */
    public double calculateAverageGrade() {
        if (enrollments.isEmpty()) return 0.0;
        double totalGrades = 0.0;
        for (Enrollment enrollment : enrollments) {
            totalGrades += enrollment.getGrade();
        }
        return totalGrades / enrollments.size();
    }

    public void addEnrollment(Enrollment enrollment) {
        this.enrollments.add(enrollment);
    }

    public String[] getCourseDays() {
        return courseDays;
    }
}

/**
 * Represents a classroom in an academic program.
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
 * Represents an instructor in an academic program.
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

    /**
     * Get total number of enrolled students in all courses taught by this instructor.
     * @return Total students enrolled in the instructor's courses.
     */
    public int getTotalEnrolledStudents() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrollments().size();
        }
        return totalStudents;
    }

    /**
     * Get the remaining quota across all courses taught by this instructor.
     * @return Total remaining quota.
     */
    public int getRemainingQuota() {
        int totalRemainingQuota = 0;
        for (Course course : courses) {
            totalRemainingQuota += (course.getQuota() - course.getEnrollments().size());
        }
        return totalRemainingQuota;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public List<Course> getCourses() {
        return courses;
    }
}

/**
 * Represents a student in an academic program.
 */
class Student {
    private String name;
    private String surname;
    private List<Enrollment> enrollments;

    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrollments = new ArrayList<>();
    }

    /**
     * Enroll the student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        if (course.getEnrollments().size() < course.getQuota()) {
            Enrollment enrollment = new Enrollment(this, course);
            course.addEnrollment(enrollment);
            this.enrollments.add(enrollment);
        }
    }

    /**
     * Drop a course that the student is enrolled in.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        enrollments.removeIf(enrollment -> enrollment.getCourse().equals(course));
        course.removeEnrollmentForStudent(this);
    }
}

/**
 * Represents an enrollment of a student in a course, including the grade.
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

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public Course getCourse() {
        return course;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:28:04
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:259: 错误: 找不到符号
        if (course.getEnrollments().size() < course.getQuota()) {
                  ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:259: 错误: 找不到符号
        if (course.getEnrollments().size() < course.getQuota()) {
                                                   ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:272: 错误: 找不到符号
        course.removeEnrollmentForStudent(this);
              ^
  符号:   方法 removeEnrollmentForStudent(Student)
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:214: 错误: 找不到符号
            totalStudents += course.getEnrollments().size();
                                   ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:226: 错误: 找不到符号
            totalRemainingQuota += (course.getQuota() - course.getEnrollments().size());
                                          ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample4\src\FJC.java:226: 错误: 找不到符号
            totalRemainingQuota += (course.getQuota() - course.getEnrollments().size());
                                                              ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
6 个错误
=== END COMPILE LOG ===*/

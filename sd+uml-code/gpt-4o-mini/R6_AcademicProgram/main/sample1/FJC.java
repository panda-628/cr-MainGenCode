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
     * @return Total classroom capacity in an academic program.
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
     * @param courseCode The code of the course to calculate the average grade for.
     * @return The average grade of students in the specified course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                return course.calculateAverageGrade();
            }
        }
        return 0.0; // No students enrolled in the course.
    }

    /**
     * Counts the total number of courses scheduled on a specific day.
     * @param day The day to check for scheduled courses.
     * @return The number of courses on the specified day.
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
}

/**
 * Represents a course with a specific schedule, quota, and classroom.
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
     * Increases the course quota by the specified amount.
     * @param amount The amount to increase the quota by.
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decreases the course quota by the specified amount.
     * @param amount The amount to decrease the quota by.
     */
    public void decreaseQuotaBy(int amount) {
        this.quota = Math.max(0, this.quota - amount); // Ensure quota doesn't go below 0
    }

    /**
     * Changes the weekly instructional hours.
     * @param newHours The new number of weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Changes the days the course is scheduled.
     * @param newDays The new days for the course.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Calculates the average grade of students enrolled in this course.
     * @return The average grade of students in this course.
     */
    public double calculateAverageGrade() {
        if (enrollments.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Enrollment enrollment : enrollments) {
            total += enrollment.getGrade();
        }
        return total / enrollments.size();
    }

    public void addEnrollment(Enrollment enrollment) {
        this.enrollments.add(enrollment);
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
}

/**
 * Represents a classroom that has specific attributes.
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
 * Represents an instructor with courses and specialties.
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
     * Calculates the total number of students enrolled in all courses of this instructor.
     * @return The total number of enrolled students.
     */
    public int getTotalEnrolledStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrollments().size(); // Assume getEnrollments() returns the list of enrollments
        }
        return total;
    }

    /**
     * Calculates the remaining quota for all courses taught by this instructor.
     * @return The remaining quota across all courses.
     */
    public int getRemainingQuota() {
        int totalQuota = 0;
        for (Course course : courses) {
            totalQuota += course.getQuota(); // Assume getQuota() returns the course quota
        }
        return totalQuota;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }
}

/**
 * Represents a student who can enroll in courses.
 */
class Student {
    private String name;
    private List<Enrollment> enrollments;

    public Student(String name) {
        this.name = name;
        this.enrollments = new ArrayList<>();
    }

    /**
     * Enrolls the student in a specified course.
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
     * Drops the student from a specified course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        Enrollment enrollmentToRemove = null;
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourse().equals(course)) {
                enrollmentToRemove = enrollment;
                break;
            }
        }
        if (enrollmentToRemove != null) {
            enrollments.remove(enrollmentToRemove);
            course.removeEnrollment(enrollmentToRemove); // Assume removeEnrollment() method exists in Course
        }
    }
}

/**
 * Represents an enrollment of a student in a course, including the student's grade.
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

    public Course getCourse() {
        return course;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:28:07
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample1\src\FJC.java:243: 错误: 找不到符号
        if (course.getEnrollments().size() < course.getQuota()) {
                  ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample1\src\FJC.java:243: 错误: 找不到符号
        if (course.getEnrollments().size() < course.getQuota()) {
                                                   ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample1\src\FJC.java:264: 错误: 找不到符号
            course.removeEnrollment(enrollmentToRemove); // Assume removeEnrollment() method exists in Course
                  ^
  符号:   方法 removeEnrollment(Enrollment)
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample1\src\FJC.java:204: 错误: 找不到符号
            total += course.getEnrollments().size(); // Assume getEnrollments() returns the list of enrollments
                           ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample1\src\FJC.java:216: 错误: 找不到符号
            totalQuota += course.getQuota(); // Assume getQuota() returns the course quota
                                ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
5 个错误
=== END COMPILE LOG ===*/

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculate the total capacity of all classrooms used in this Academic Program.
     * @return Total capacity of classrooms.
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
     * Calculate the average grade of students enrolled in a specific Course within this Academic Program.
     * @param courseCode The code of the course to calculate the average grade for.
     * @return Average grade of students in the specified course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                return course.calculateAverageGrade();
            }
        }
        return 0.0; // No students or course found
    }

    /**
     * Find the total number of courses in this Academic Program that are taught on a given day.
     * @param day The day to check for courses.
     * @return The number of courses on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equalsIgnoreCase(day)) {
                    count++;
                    break; // Found a match, no need to check other days for this course
                }
            }
        }
        return count;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getCourses() {
        return courses;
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
    private List<Enrollment> enrollments = new ArrayList<>();

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, int weeklyHours, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = courseDays;
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.classroom = classroom;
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
        this.quota -= amount;
    }

    /**
     * Change weekly course hours to a new value.
     * @param newHours The new number of weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Change the days of the course to a new set of days.
     * @param newDays The new days for the course.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return The average grade of students.
     */
    public double calculateAverageGrade() {
        if (enrollments.isEmpty()) return 0.0;
        double totalGrade = 0.0;
        for (Enrollment enrollment : enrollments) {
            totalGrade += enrollment.getGrade();
        }
        return totalGrade / enrollments.size();
    }

    public String getCode() {
        return code;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public String[] getCourseDays() {
        return courseDays;
    }
}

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

    public String getId() {
        return id;
    }
}

class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    /**
     * Get the total number of students enrolled in all courses taught by this instructor.
     * @return Total number of students in instructor's courses.
     */
    public int getTotalEnrolledStudents() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrollments().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses taught by this instructor.
     * @return Total remaining quota across instructor's courses.
     */
    public int getRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += (course.getQuota() - course.getEnrollments().size());
        }
        return remainingQuota;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getCourses() {
        return courses;
    }
}

class Student {
    private List<Course> enrolledCourses = new ArrayList<>();

    /**
     * Enroll the student in a specified course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        if (course.getEnrollments().size() < course.getQuota()) {
            Enrollment enrollment = new Enrollment(this, course);
            course.addEnrollment(enrollment);
            enrolledCourses.add(course);
        }
    }

    /**
     * Drop a specified course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        if (enrolledCourses.contains(course)) {
            course.getEnrollments().removeIf(enrollment -> enrollment.getStudent().equals(this));
            enrolledCourses.remove(course);
        }
    }
}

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
2025-06-30 16:28:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample5\src\FJC.java:230: 错误: 找不到符号
        if (course.getEnrollments().size() < course.getQuota()) {
                                                   ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample5\src\FJC.java:208: 错误: 找不到符号
            remainingQuota += (course.getQuota() - course.getEnrollments().size());
                                     ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
2 个错误
=== END COMPILE LOG ===*/

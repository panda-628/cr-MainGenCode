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

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
    }

    /**
     * Calculates the total capacity of all classrooms in the academic program.
     * @return The total capacity of all classrooms.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            Classroom classroom = course.getClassroom();
            if (classroom != null) {
                totalCapacity += classroom.getCapacity();
            }
        }
        return totalCapacity;
    }

    /**
     * Calculates the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course to calculate the average grade.
     * @return The average grade of students in the specified course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                return course.calculateAverageGrade();
            }
        }
        return 0.0; // Course not found
    }

    /**
     * Counts the total number of courses taught on a specific day.
     * @param day The day to check (e.g., "Monday").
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
}

/**
 * Represents a Course with details such as name, code, and timing.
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

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public String[] getCourseDays() {
        return courseDays;
    }

    public int getQuota() {
        return quota;
    }

    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Calculates the average grade of students enrolled in this course.
     * @return The average grade of enrolled students.
     */
    public double calculateAverageGrade() {
        if (enrollments.isEmpty()) {
            return 0.0; // No students enrolled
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

    public void removeEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }
}

/**
 * Represents a Classroom with its details.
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

    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getFloor() {
        return floor;
    }

    public String getBlock() {
        return block;
    }
}

/**
 * Represents an Instructor responsible for teaching courses.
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
        course.setInstructor(this);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        course.setInstructor(null);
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
     * @return The total remaining quota.
     */
    public int getRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += (course.getQuota() - course.getEnrollments().size());
        }
        return remainingQuota;
    }
}

/**
 * Represents a Student who can enroll in courses.
 */
class Student {
    private String name;
    private List<Enrollment> enrollments;

    public Student(String name) {
        this.name = name;
        this.enrollments = new ArrayList<>();
    }

    /**
     * Enrolls the student in a given course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        if (enrollments.size() < course.getQuota()) {
            Enrollment enrollment = new Enrollment(this, course);
            enrollments.add(enrollment);
            course.addEnrollment(enrollment);
        }
    }

    /**
     * Drops the student from a given course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        Enrollment enrollmentToRemove = null;
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourse() == course) {
                enrollmentToRemove = enrollment;
                break;
            }
        }
        if (enrollmentToRemove != null) {
            enrollments.remove(enrollmentToRemove);
            course.removeEnrollment(enrollmentToRemove);
        }
    }
}

/**
 * Represents the enrollment of a student in a course with a grade.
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

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:27:50
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample2\src\FJC.java:215: 错误: 找不到符号
        course.setInstructor(this);
              ^
  符号:   方法 setInstructor(Instructor)
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample2\src\FJC.java:220: 错误: 找不到符号
        course.setInstructor(null);
              ^
  符号:   方法 setInstructor(<空值>)
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample2\src\FJC.java:230: 错误: 找不到符号
            totalStudents += course.getEnrollments().size();
                                   ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample2\src\FJC.java:242: 错误: 找不到符号
            remainingQuota += (course.getQuota() - course.getEnrollments().size());
                                                         ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
4 个错误
=== END COMPILE LOG ===*/

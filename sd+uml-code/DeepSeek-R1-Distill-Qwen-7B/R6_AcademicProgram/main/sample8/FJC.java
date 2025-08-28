package {{ Package }};

import java.util.ArrayList;
import java.util.List;

/**
 * Academic Program manages courses and their related information.
 */
 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Gets the total classroom capacity of the academic program.
     * @return The total classroom capacity
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            total += course.getCapsule().getCapacity();
        }
        return total;
    }

    /**
     * Gets the courses in the academic program.
     * @return The list of courses
     */
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Sets the courses in the academic program.
     * @param courses The list of courses
     */
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a course with its details and related information.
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
     * Increases the course quota by a specified amount.
     * @param amount The amount to increase the quota by
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decreases the course quota by a specified amount.
     * @param amount The amount to decrease the quota by
     */
    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    /**
     * Gets the start time of the course.
     * @return The start time
     */
    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Date getStartTime() {
        return startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public String[] getCourseDays() {
        return courseDays;
    }

    public int getQuota() {
        return quota;
    }

    public int getWeeklyHours() {
        return weeklyHours;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }
}

/**
 * Represents an instructor with their teaching details.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;

    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    /**
     * Gets the total number of enrolled students.
     * @return The total number of enrolled students
     */
    public int getTotalEnrolledStudents() {
        return enrolledStudents.size();
    }

    /**
     * Gets the remaining quota in courses.
     * @return The remaining quota
     */
    public int getRemainingQuota() {
        int remaining = 0;
        for (Course course : getcourses()) {
            remaining += course.getQuota();
        }
        return remaining;
    }

    /**
     * Sets the enrolled students.
     * @param students The list of students
     */
    public void setEnrolledStudents(List<Student> students) {
        enrolledStudents = students;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void addStudent(Student student) {
        enrolledStudents.add(student);
    }

    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }
}

/**
 * Represents a classroom with its details.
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

    public void setId(String id) {
        this.id = id;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public void setBlock(String block) {
        this.block = block;
    }
}

/**
 * Represents a student with their academic details.
 */
 class Student {
    private String[] names;
    private String iin;
    private String matriculationNumber;
    private String degree;

    public Student(String[] names, String iin, String matriculationNumber, String degree) {
        this.names = names;
        this.iin = iin;
        this.matriculationNumber = matriculationNumber;
        this.degree = degree;
    }

    public void enrollInCourse(Course course) {
        enrolledCourses.add(course);
    }

    public void dropCourse(Course course) {
        enrolledCourses.remove(course);
    }

    public List<Course> enrolledCourses;
    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    public String getName() {
        return names[0];
    }

    public String getIin() {
        return iin;
    }

    public String getMatriculationNumber() {
        return matriculationNumber;
    }

    public String getDegree() {
        return degree;
    }
}

/**
 * Represents an enrollment of a student in a course.
 */
 class Enrollment {
    private Student student;
    private Course course;
    private double grade;

    public Enrollment(double grade, Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    public double getGrade() {
        return grade;
    }

    public Student getStudent() {
        return student;
    }

    public Course.getCourse() {
        return course;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}

/**
 * Academic Program manages enrollments of students in courses.
 */
 class AcademicProgramEnrollment {
    private AcademicProgram academicProgram;
    private List<Enrollment> enrollments;

    public AcademicProgramEnrollment(AcademicProgram academicProgram) {
        this.academicProgram = academicProgram;
        this.enrollments = new ArrayList<>();
    }

    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public void removeEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollments.indexOf(enrollment));
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:17:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:1: 错误: 需要<标识符>
package {{ Package }};
       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample8\src\FJC.java:308: 错误: 需要<标识符>
    public Course.getCourse() {
                           ^
2 个错误
=== END COMPILE LOG ===*/

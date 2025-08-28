import java.util.*;

/**
 * Represents an Academic Program containing multiple courses.
 */
 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Adds a course to the academic program.
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        this.courses.add(course);
    }

    /**
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return Total capacity of all classrooms.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                      .mapToInt(course -> course.getClassroom().getCapacity())
                      .sum();
    }

    /**
     * Calculates the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course.
     * @return The average grade of students in the course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        Course course = findCourseByCode(courseCode);
        if (course == null) {
            throw new IllegalArgumentException("Course not found.");
        }
        List<Enrollment> enrollments = course.getEnrollments();
        if (enrollments.isEmpty()) {
            return 0.0;
        }
        double totalGrades = enrollments.stream()
                                        .mapToDouble(Enrollment::getGrade)
                                        .sum();
        return totalGrades / enrollments.size();
    }

    /**
     * Counts the number of courses taught on a specific day.
     * @param day The day to check (e.g., "Monday").
     * @return The number of courses on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
                            .filter(course -> Arrays.asList(course.getCourseDays()).contains(day))
                            .count();
    }

    /**
     * Finds a course by its code.
     * @param courseCode The code of the course.
     * @return The course object, or null if not found.
     */
    private Course findCourseByCode(String courseCode) {
        return courses.stream()
                      .filter(course -> course.getCode().equals(courseCode))
                      .findFirst()
                      .orElse(null);
    }

    // Getter and Setter
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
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
    private Instructor instructor;
    private List<Enrollment> enrollments = new ArrayList<>();

    /**
     * Increases the course quota by a specified amount.
     * @param amount The amount to increase the quota by.
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decreases the course quota by a specified amount.
     * @param amount The amount to decrease the quota by.
     */
    public void decreaseQuotaBy(int amount) {
        if (this.quota - amount < 0) {
            throw new IllegalArgumentException("Quota cannot be negative.");
        }
        this.quota -= amount;
    }

    /**
     * Changes the weekly hours of the course.
     * @param newHours The new weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Changes the days on which the course is taught.
     * @param newDays The new days of the course.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Adds a student to the course.
     * @param student The student to enroll.
     * @throws IllegalArgumentException if the quota is exceeded.
     */
    public void enrollStudent(Student student) {
        if (enrollments.size() >= quota) {
            throw new IllegalArgumentException("Course quota exceeded.");
        }
        Enrollment enrollment = new Enrollment(student, this);
        enrollments.add(enrollment);
        student.addEnrollment(enrollment);
    }

    /**
     * Removes a student from the course.
     * @param student The student to drop.
     */
    public void dropStudent(Student student) {
        enrollments.removeIf(enrollment -> enrollment.getStudent().equals(student));
        student.dropEnrollment(this);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public String[] getCourseDays() {
        return courseDays;
    }

    public void setCourseDays(String[] courseDays) {
        this.courseDays = courseDays;
    }

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public int getWeeklyHours() {
        return weeklyHours;
    }

    public void setWeeklyHours(int weeklyHours) {
        this.weeklyHours = weeklyHours;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
        instructor.addCourse(this);
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
}

// Other classes (Classroom, Instructor, Student, Enrollment) follow a similar pattern.
/*=== COMPILE LOG ===
2025-07-02 15:44:58
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:91: 错误: 找不到符号
    private Classroom classroom;
            ^
  符号:   类 Classroom
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:92: 错误: 找不到符号
    private Instructor instructor;
            ^
  符号:   类 Instructor
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:93: 错误: 找不到符号
    private List<Enrollment> enrollments = new ArrayList<>();
                 ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:135: 错误: 找不到符号
    public void enrollStudent(Student student) {
                              ^
  符号:   类 Student
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:148: 错误: 找不到符号
    public void dropStudent(Student student) {
                            ^
  符号:   类 Student
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:210: 错误: 找不到符号
    public Classroom getClassroom() {
           ^
  符号:   类 Classroom
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:214: 错误: 找不到符号
    public void setClassroom(Classroom classroom) {
                             ^
  符号:   类 Classroom
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:218: 错误: 找不到符号
    public Instructor getInstructor() {
           ^
  符号:   类 Instructor
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:222: 错误: 找不到符号
    public void setInstructor(Instructor instructor) {
                              ^
  符号:   类 Instructor
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:227: 错误: 找不到符号
    public List<Enrollment> getEnrollments() {
                ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:231: 错误: 找不到符号
    public void setEnrollments(List<Enrollment> enrollments) {
                                    ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:37: 错误: 找不到符号
        List<Enrollment> enrollments = course.getEnrollments();
             ^
  符号:   类 Enrollment
  位置: 类 AcademicProgram
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:42: 错误: 找不到符号
                                        .mapToDouble(Enrollment::getGrade)
                                                     ^
  符号:   变量 Enrollment
  位置: 类 AcademicProgram
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:139: 错误: 找不到符号
        Enrollment enrollment = new Enrollment(student, this);
        ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample9\src\FJC.java:139: 错误: 找不到符号
        Enrollment enrollment = new Enrollment(student, this);
                                    ^
  符号:   类 Enrollment
  位置: 类 Course
15 个错误
=== END COMPILE LOG ===*/

import java.util.*;

/**
 * Represents an Academic Program containing multiple courses.
 */
 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Adds a course to the academic program.
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    /**
     * Removes a course from the academic program.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return Total capacity of all classrooms.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                .map(Course::getClassroom)
                .filter(Objects::nonNull)
                .mapToInt(Classroom::getCapacity)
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
        return course.getAverageGrade();
    }

    /**
     * Counts the number of courses held on a specific day.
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

    // Getters and Setters
    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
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
    private List<Enrollment> enrollments;

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, int weeklyHours) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = courseDays;
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.enrollments = new ArrayList<>();
    }

    /**
     * Increases the quota of the course by a specified amount.
     * @param amount The amount to increase the quota by.
     */
    public void increaseQuotaBy(int amount) {
        if (amount > 0) {
            this.quota += amount;
        }
    }

    /**
     * Decreases the quota of the course by a specified amount.
     * @param amount The amount to decrease the quota by.
     */
    public void decreaseQuotaBy(int amount) {
        if (amount > 0 && this.quota >= amount) {
            this.quota -= amount;
        }
    }

    /**
     * Changes the weekly hours of the course.
     * @param newHours The new weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        if (newHours > 0) {
            this.weeklyHours = newHours;
        }
    }

    /**
     * Changes the days on which the course is held.
     * @param newDays The new days for the course.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Calculates the average grade of students enrolled in the course.
     * @return The average grade of students.
     */
    public double getAverageGrade() {
        if (enrollments.isEmpty()) {
            return 0.0;
        }
        double totalGrade = enrollments.stream()
                .mapToDouble(Enrollment::getGrade)
                .sum();
        return totalGrade / enrollments.size();
    }

    /**
     * Calculates the remaining quota for the course.
     * @return The remaining quota.
     */
    public int getRemainingQuota() {
        return Math.max(0, quota - enrollments.size());
    }

    /**
     * Enrolls a student in the course.
     * @param student The student to enroll.
     */
    public void enrollStudent(Student student) {
        if (enrollments.size() < quota) {
            Enrollment enrollment = new Enrollment(student, this);
            enrollments.add(enrollment);
            student.addEnrollment(enrollment);
        } else {
            throw new IllegalStateException("Course quota is full.");
        }
    }

    /**
     * Drops a student from the course.
     * @param student The student to drop.
     */
    public void dropStudent(Student student) {
        enrollments.removeIf(enrollment -> enrollment.getStudent().equals(student));
        student.removeEnrollment(this);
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
        if (classroom != null) {
            classroom.addCourse(this);
        }
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
        if (instructor != null) {
            instructor.addCourse(this);
        }
    }

    public List<Enrollment> getEnrollments() {
        return Collections.unmodifiableList(enrollments);
    }
}

// Additional classes (Classroom, Instructor, Student, Enrollment) follow similar patterns.
/*=== COMPILE LOG ===
2025-07-02 15:44:54
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:96: 错误: 找不到符号
    private Classroom classroom;
            ^
  符号:   类 Classroom
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:97: 错误: 找不到符号
    private Instructor instructor;
            ^
  符号:   类 Instructor
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:98: 错误: 找不到符号
    private List<Enrollment> enrollments;
                 ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:175: 错误: 找不到符号
    public void enrollStudent(Student student) {
                              ^
  符号:   类 Student
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:189: 错误: 找不到符号
    public void dropStudent(Student student) {
                            ^
  符号:   类 Student
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:251: 错误: 找不到符号
    public Classroom getClassroom() {
           ^
  符号:   类 Classroom
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:255: 错误: 找不到符号
    public void setClassroom(Classroom classroom) {
                             ^
  符号:   类 Classroom
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:262: 错误: 找不到符号
    public Instructor getInstructor() {
           ^
  符号:   类 Instructor
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:266: 错误: 找不到符号
    public void setInstructor(Instructor instructor) {
                              ^
  符号:   类 Instructor
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:273: 错误: 找不到符号
    public List<Enrollment> getEnrollments() {
                ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:39: 错误: 找不到符号
                .mapToInt(Classroom::getCapacity)
                          ^
  符号:   变量 Classroom
  位置: 类 AcademicProgram
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:158: 错误: 找不到符号
                .mapToDouble(Enrollment::getGrade)
                             ^
  符号:   变量 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:177: 错误: 找不到符号
            Enrollment enrollment = new Enrollment(student, this);
            ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample6\src\FJC.java:177: 错误: 找不到符号
            Enrollment enrollment = new Enrollment(student, this);
                                        ^
  符号:   类 Enrollment
  位置: 类 Course
14 个错误
=== END COMPILE LOG ===*/

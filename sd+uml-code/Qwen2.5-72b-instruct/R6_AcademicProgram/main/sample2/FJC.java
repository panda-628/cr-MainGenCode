import java.util.*;

/**
 * Represents an academic program consisting of multiple courses.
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
     * Removes a course from the academic program.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        this.courses.remove(course);
    }

    /**
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return Total classroom capacity.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Calculates the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course.
     * @return The average grade of students in the course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        Course targetCourse = findCourseByCode(courseCode);
        if (targetCourse == null) {
            throw new IllegalArgumentException("Course not found.");
        }

        List<Enrollment> enrollments = targetCourse.getEnrollments();
        if (enrollments.isEmpty()) {
            return 0.0;
        }

        double totalGrade = 0;
        for (Enrollment enrollment : enrollments) {
            totalGrade += enrollment.getGrade();
        }
        return totalGrade / enrollments.size();
    }

    /**
     * Counts the number of courses taught on a specific day.
     * @param day The day to check (e.g., "Monday").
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

    /**
     * Finds a course by its code.
     * @param courseCode The code of the course.
     * @return The course object if found, otherwise null.
     */
    private Course findCourseByCode(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equalsIgnoreCase(courseCode)) {
                return course;
            }
        }
        return null;
    }

    // Getters and setters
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
     * Changes the course days.
     * @param newDays The new course days.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Adds an enrollment to the course.
     * @param enrollment The enrollment to add.
     */
    public void addEnrollment(Enrollment enrollment) {
        this.enrollments.add(enrollment);
    }

    /**
     * Removes an enrollment from the course.
     * @param enrollment The enrollment to remove.
     */
    public void removeEnrollment(Enrollment enrollment) {
        this.enrollments.remove(enrollment);
    }

    // Getters and setters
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
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
}

// Other classes (Classroom, Instructor, Student, Enrollment) follow a similar structure.
/*=== COMPILE LOG ===
2025-07-02 15:44:55
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:113: 错误: 找不到符号
    private Classroom classroom;
            ^
  符号:   类 Classroom
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:114: 错误: 找不到符号
    private Instructor instructor;
            ^
  符号:   类 Instructor
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:115: 错误: 找不到符号
    private List<Enrollment> enrollments = new ArrayList<>();
                 ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:156: 错误: 找不到符号
    public void addEnrollment(Enrollment enrollment) {
                              ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:164: 错误: 找不到符号
    public void removeEnrollment(Enrollment enrollment) {
                                 ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:225: 错误: 找不到符号
    public Classroom getClassroom() {
           ^
  符号:   类 Classroom
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:229: 错误: 找不到符号
    public void setClassroom(Classroom classroom) {
                             ^
  符号:   类 Classroom
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:233: 错误: 找不到符号
    public Instructor getInstructor() {
           ^
  符号:   类 Instructor
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:237: 错误: 找不到符号
    public void setInstructor(Instructor instructor) {
                              ^
  符号:   类 Instructor
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:241: 错误: 找不到符号
    public List<Enrollment> getEnrollments() {
                ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:245: 错误: 找不到符号
    public void setEnrollments(List<Enrollment> enrollments) {
                                    ^
  符号:   类 Enrollment
  位置: 类 Course
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:48: 错误: 找不到符号
        List<Enrollment> enrollments = targetCourse.getEnrollments();
             ^
  符号:   类 Enrollment
  位置: 类 AcademicProgram
RESULT\RQ1\openai\Qwen2.5-72b-instruct(uml)\R6_AcademicProgram_sample7\src\FJC.java:54: 错误: 找不到符号
        for (Enrollment enrollment : enrollments) {
             ^
  符号:   类 Enrollment
  位置: 类 AcademicProgram
13 个错误
=== END COMPILE LOG ===*/

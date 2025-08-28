import java.util.*;

/**
 * Represents an academic program containing multiple courses.
 */
 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Add a course to the academic program.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Calculate the total capacity of all classrooms used in the academic program.
     * @return Total classroom capacity.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                      .mapToInt(course -> course.getClassroom().getCapacity())
                      .sum();
    }

    /**
     * Calculate the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course.
     * @return Average grade of students in the course.
     * @throws IllegalArgumentException If the course code is invalid.
     */
    public double getAverageGradeInCourse(String courseCode) {
        Course course = findCourseByCode(courseCode);
        if (course == null) {
            throw new IllegalArgumentException("Invalid course code: " + courseCode);
        }
        List<Enrollment> enrollments = course.getEnrollments();
        if (enrollments.isEmpty()) {
            return 0.0;
        }
        double totalGrade = enrollments.stream()
                                       .mapToDouble(Enrollment::getGrade)
                                       .sum();
        return totalGrade / enrollments.size();
    }

    /**
     * Count the number of courses taught on a specific day.
     * @param day The day to check (e.g., "Monday").
     * @return Number of courses on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
                            .filter(course -> Arrays.asList(course.getCourseDays()).contains(day))
                            .count();
    }

    /**
     * Find a course by its code.
     * @param courseCode The code of the course.
     * @return The course object, or null if not found.
     */
    private Course findCourseByCode(String courseCode) {
        return courses.stream()
                      .filter(course -> course.getCode().equals(courseCode))
                      .findFirst()
                      .orElse(null);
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
     * @param newHours The new weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Change the days on which the course is taught.
     * @param newDays The new course days.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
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

/**
 * Represents a classroom in the academic program.
 */
 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }
}

/**
 * Represents an instructor in the academic program.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    /**
     * Add a course to the instructor's list of courses.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
        course.setInstructor(this);
    }

    /**
     * Remove a course from the instructor's list of courses.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
        course.setInstructor(null);
    }

    /**
     * Calculate the total number of students enrolled in all courses taught by the instructor.
     * @return Total number of enrolled students.
     */
    public int getTotalEnrolledStudents() {
        return courses.stream()
                      .mapToInt(course -> course.getEnrollments().size())
                      .sum();
    }

    /**
     * Calculate the total remaining quota across all courses taught by the instructor.
     * @return Total remaining quota.
     */
    public int getRemainingQuota() {
        return courses.stream()
                      .mapToInt(course -> course.getQuota() - course.getEnrollments().size())
                      .sum();
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a student in the academic program.
 */
 class Student {
    private String name;
    private String surname;
    private List<Enrollment> enrollments = new ArrayList<>();

    /**
     * Enroll the student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        Enrollment enrollment = new Enrollment(this, course);
        enrollments.add(enrollment);
        course.getEnrollments().add(enrollment);
    }

    /**
     * Drop a course the student is enrolled in.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        enrollments.removeIf(enrollment -> enrollment.getCourse().equals(course));
        course.getEnrollments().removeIf(enrollment -> enrollment.getStudent().equals(this));
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
}

/**
 * Represents the relationship between a student and a course.
 */
 class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    // Getters and setters
    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}
/*=== COMPILE LOG ===
2025-07-02 15:44:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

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
     * @return Total capacity of all classrooms.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                .map(Course::getClassroom)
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
        if (course == null || course.getEnrollments().isEmpty()) {
            return 0.0;
        }
        double totalGrade = course.getEnrollments().stream()
                .mapToDouble(Enrollment::getGrade)
                .sum();
        return totalGrade / course.getEnrollments().size();
    }

    /**
     * Counts the number of courses taught on a specific day.
     * @param day The day to check (e.g., "Monday").
     * @return The number of courses taught on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
                .filter(course -> Arrays.asList(course.getCourseDays()).contains(day))
                .count();
    }

    // Helper method to find a course by its code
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
 * Represents a course with details like name, code, schedule, classroom, and quota.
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
     * @throws IllegalArgumentException if the quota becomes negative.
     */
    public void decreaseQuotaBy(int amount) {
        if (this.quota - amount < 0) {
            throw new IllegalArgumentException("Quota cannot be negative.");
        }
        this.quota -= amount;
    }

    /**
     * Updates the weekly hours of the course.
     * @param newHours The new weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Updates the days on which the course is taught.
     * @param newDays The new days for the course.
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

/**
 * Represents a classroom with attributes like ID, capacity, floor, and block.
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
 * Represents an instructor who teaches courses.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculates the total number of students enrolled in all courses taught by the instructor.
     * @return Total number of enrolled students.
     */
    public int getTotalEnrolledStudents() {
        return courses.stream()
                .mapToInt(course -> course.getEnrollments().size())
                .sum();
    }

    /**
     * Calculates the remaining quota across all courses taught by the instructor.
     * @return Total remaining quota.
     */
    public int getRemainingQuota() {
        return courses.stream()
                .mapToInt(course -> course.getQuota() - course.getEnrollments().size())
                .sum();
    }

    /**
     * Adds a course to the instructor's list of courses.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        this.courses.add(course);
        course.setInstructor(this);
    }

    /**
     * Removes a course from the instructor's list of courses.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        this.courses.remove(course);
        course.setInstructor(null);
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
 * Represents a student who can enroll in or drop courses.
 */
 class Student {
    private String name;
    private String surname;
    private List<Enrollment> enrollments = new ArrayList<>();

    /**
     * Enrolls the student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(this);
        enrollment.setCourse(course);
        enrollments.add(enrollment);
        course.addEnrollment(enrollment);
    }

    /**
     * Drops the student from a course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        Enrollment enrollmentToRemove = enrollments.stream()
                .filter(enrollment -> enrollment.getCourse().equals(course))
                .findFirst()
                .orElse(null);
        if (enrollmentToRemove != null) {
            enrollments.remove(enrollmentToRemove);
            course.removeEnrollment(enrollmentToRemove);
        }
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
 * Represents the relationship between a student and a course, including the grade.
 */
 class Enrollment {
    private double grade;
    private Student student;
    private Course course;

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
2025-07-02 15:44:46
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

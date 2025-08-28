import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an Academic Program in the Software Engineering Department.
 */
 class AcademicProgram {
    private List<Course> courses;

    /**
     * Initializes a new instance of the AcademicProgram class.
     */
    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Calculates the total capacity of all classrooms used in the Academic Program.
     * @return The total capacity of all classrooms.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                .mapToInt(course -> course.getClassroom().getCapacity())
                .sum();
    }

    /**
     * Calculates the average grade of students enrolled in a specific Course within an Academic Program.
     * @param courseCode The code of the course to calculate the average grade for.
     * @return The average grade of students in the specified course.
     * @throws IllegalArgumentException If the course is not found in the program.
     */
    public double getAverageGradeInCourse(String courseCode) {
        return courses.stream()
                .filter(course -> course.getCode().equals(courseCode))
                .flatMap(course -> course.getEnrollments().stream())
                .mapToDouble(Enrollment::getGrade)
                .average()
                .orElseThrow(() -> new IllegalArgumentException("Course not found"));
    }

    /**
     * Finds the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day to find courses for.
     * @return The number of courses on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
                .flatMapToInt(course -> Arrays.stream(course.getCourseDays()).mapToInt(s -> s.equals(day) ? 1 : 0))
                .sum();
    }

    /**
     * Adds a course to the Academic Program.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the Academic Program.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    // Getters and Setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a Course in the Academic Program.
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

    /**
     * Initializes a new instance of the Course class.
     */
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
     * Increases the quota for this course by a specified amount.
     * @param amount The amount to increase the quota by.
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decreases the quota for this course by a specified amount.
     * @param amount The amount to decrease the quota by.
     */
    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    /**
     * Changes the weekly hours for this course.
     * @param newHours The new weekly hours for the course.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Changes the course days for this course.
     * @param newDays The new course days for the course.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Returns the list of enrollments for this course.
     * @return The list of enrollments.
     */
    public List<Enrollment> getEnrollments() {
        return enrollments;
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
}

/**
 * Represents a Classroom in the Academic Program.
 */
 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    /**
     * Initializes a new instance of the Classroom class.
     * @param id The ID of the classroom.
     * @param capacity The capacity of the classroom.
     * @param floor The floor on which the classroom is located.
     * @param block The block of the classroom.
     */
    public Classroom(String id, int capacity, String floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and Setters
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
 * Represents an Instructor in the Academic Program.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;
    private int remainingQuota;

    /**
     * Initializes a new instance of the Instructor class.
     * @param name The name of the instructor.
     * @param surname The surname of the instructor.
     * @param title The title of the instructor.
     * @param specialty The specialty of the instructor.
     */
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new ArrayList<>();
        this.remainingQuota = 0;
    }

    /**
     * Calculates the total number of students enrolled in all courses of an Instructor.
     * @return The total number of students enrolled.
     */
    public int getTotalEnrolledStudents() {
        return courses.stream()
                .flatMapToInt(course -> course.getEnrollments().stream().mapToInt(e -> 1))
                .sum();
    }

    /**
     * Calculates the remaining quota for all courses of this Instructor.
     * @return The remaining quota.
     */
    public int getRemainingQuota() {
        return remainingQuota;
    }

    /**
     * Adds a course to the Instructor's list of courses.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        this.courses.add(course);
        this.remainingQuota += course.getQuota();
    }

    /**
     * Removes a course from the Instructor's list of courses.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        this.courses.remove(course);
        this.remainingQuota -= course.getQuota();
    }

    // Getters and Setters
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
 * Represents a Student in the Academic Program.
 */
 class Student {
    private List<Enrollment> enrollments;

    /**
     * Initializes a new instance of the Student class.
     */
    public Student() {
        this.enrollments = new ArrayList<>();
    }

    /**
     * Enrolls a student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        Enrollment enrollment = new Enrollment(this, course);
        this.enrollments.add(enrollment);
        course.getEnrollments().add(enrollment);
    }

    /**
     * Drops a student from a course.
     * @param course The course to drop from.
     */
    public void dropCourse(Course course) {
        Enrollment enrollment = this.enrollments.stream()
                .filter(e -> e.getCourse().equals(course))
                .findFirst()
                .orElse(null);
        if (enrollment != null) {
            this.enrollments.remove(enrollment);
            course.getEnrollments().remove(enrollment);
        }
    }

    // Getters and Setters
    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
}

/**
 * Represents an Enrollment of a Student in a Course.
 */
 class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    /**
     * Initializes a new instance of the Enrollment class.
     * @param student The student enrolled.
     * @param course The course the student is enrolled in.
     */
    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = 0.0;
    }

    // Getters and Setters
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
2025-06-28 22:29:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

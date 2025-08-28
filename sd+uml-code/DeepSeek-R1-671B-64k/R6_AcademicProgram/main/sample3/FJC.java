import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

// Classroom class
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

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public String getFloor() { return floor; }
    public void setFloor(String floor) { this.floor = floor; }
    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }
}

// Instructor class
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public List<Course> getCourses() { return Collections.unmodifiableList(courses); }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.setInstructor(this);
        }
    }

    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            course.setInstructor(null);
        }
    }

    /**
     * Calculates total students enrolled in all courses taught by this instructor.
     * @return Total enrolled students count.
     */
    public int getTotalEnrolledStudents() {
        return courses.stream().mapToInt(c -> c.getEnrollments().size()).sum();
    }

    /**
     * Calculates remaining quota across all instructor's courses.
     * @return Total remaining quota.
     */
    public int getRemainingQuota() {
        return courses.stream().mapToInt(c -> c.getQuota() - c.getEnrollments().size()).sum();
    }
}

// Course class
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

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    public Date getEndTime() { return endTime; }
    public void setEndTime(Date endTime) { this.endTime = endTime; }
    public String[] getCourseDays() { return Arrays.copyOf(courseDays, courseDays.length); }
    public void setCourseDays(String[] courseDays) { this.courseDays = Arrays.copyOf(courseDays, courseDays.length); }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public int getWeeklyHours() { return weeklyHours; }
    public void setWeeklyHours(int weeklyHours) { this.weeklyHours = weeklyHours; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public Instructor getInstructor() { return instructor; }
    public List<Enrollment> getEnrollments() { return Collections.unmodifiableList(enrollments); }

    public void setInstructor(Instructor instructor) {
        if (this.instructor != null) {
            this.instructor.getCourses().remove(this);
        }
        this.instructor = instructor;
        if (instructor != null && !instructor.getCourses().contains(this)) {
            instructor.getCourses().add(this);
        }
    }

    public String addEnrollment(Enrollment enrollment) {
        if (enrollments.size() >= quota) return "Quota full";
        enrollments.add(enrollment);
        return "Enrolled successfully";
    }

    public void removeEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }

    public void increaseQuotaBy(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount must be positive");
        quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        if (amount < 0 || quota - amount < enrollments.size()) 
            throw new IllegalArgumentException("Invalid quota decrease");
        quota -= amount;
    }

    public void changeWeeklyHours(int newHours) {
        if (newHours <= 0) throw new IllegalArgumentException("Invalid hours");
        weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        courseDays = Arrays.copyOf(newDays, newDays.length);
    }
}

// Enrollment class
 class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}

// Student class
 class Student {
    private List<Enrollment> enrollments = new ArrayList<>();

    public String enrollInCourse(Course course) {
        if (course.getEnrollments().size() >= course.getQuota()) return "Course full";
        Enrollment enrollment = new Enrollment(this, course);
        course.addEnrollment(enrollment);
        enrollments.add(enrollment);
        return "Enrolled";
    }

    public void dropCourse(Course course) {
        Enrollment toRemove = enrollments.stream()
            .filter(e -> e.getCourse().equals(course))
            .findFirst().orElse(null);
        if (toRemove != null) {
            enrollments.remove(toRemove);
            course.removeEnrollment(toRemove);
        }
    }

    public List<Enrollment> getEnrollments() { 
        return Collections.unmodifiableList(enrollments); 
    }
}

// AcademicProgram class
 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    public List<Course> getCourses() { 
        return Collections.unmodifiableList(courses); 
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculates total classroom capacity in the program.
     * @return Sum of all classroom capacities.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
            .map(Course::getClassroom)
            .mapToInt(c -> c != null ? c.getCapacity() : 0)
            .sum();
    }

    /**
     * Calculates average grade for a course.
     * @param courseCode Target course code.
     * @return Average grade.
     * @throws IllegalArgumentException if course not found.
     */
    public double getAverageGradeInCourse(String courseCode) {
        Course course = courses.stream()
            .filter(c -> c.getCode().equals(courseCode))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Course not found"));
        
        return course.getEnrollments().stream()
            .mapToDouble(Enrollment::getGrade)
            .average()
            .orElse(0.0);
    }

    /**
     * Counts courses taught on a specific day.
     * @param day Target day (case-insensitive).
     * @return Number of courses on that day.
     */
    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
            .filter(c -> Arrays.stream(c.getCourseDays())
                .anyMatch(d -> d.equalsIgnoreCase(day)))
            .count();
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:51:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

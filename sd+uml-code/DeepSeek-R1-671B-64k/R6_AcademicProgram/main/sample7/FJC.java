import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculates the total capacity of all classrooms used in this academic program.
     * @return Sum of capacities of all classrooms in program courses
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                .map(Course::getClassroom)
                .filter(Objects::nonNull)
                .mapToInt(Classroom::getCapacity)
                .sum();
    }

    /**
     * Calculates average student grade for a specific course
     * @param courseCode Target course code
     * @return Average grade, 0.0 if no enrollments
     * @throws IllegalArgumentException if course not found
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
     * Counts courses occurring on specified day
     * @param day Day name (e.g., "Monday")
     * @return Number of courses on given day
     */
    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
                .filter(c -> Arrays.asList(c.getCourseDays()).contains(day))
                .count();
    }

    // Getters/Setters
    public List<Course> getCourses() { return new ArrayList<>(courses); }
    public void setCourses(List<Course> courses) { this.courses = new ArrayList<>(courses); }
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
    private Instructor instructor;
    private List<Enrollment> enrollments = new ArrayList<>();

    public void increaseQuotaBy(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Negative amount");
        quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        if (amount < 0 || quota - amount < 0) 
            throw new IllegalArgumentException("Invalid decrease");
        quota -= amount;
    }

    public void changeWeeklyHours(int newHours) {
        if (newHours < 0) throw new IllegalArgumentException("Negative hours");
        weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        courseDays = newDays != null ? Arrays.copyOf(newDays, newDays.length) : null;
    }

    public void addEnrollment(Enrollment e) {
        if (!enrollments.contains(e)) enrollments.add(e);
    }

    public void removeEnrollment(Enrollment e) {
        enrollments.remove(e);
    }

    // Getters/Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    public Date getEndTime() { return endTime; }
    public void setEndTime(Date endTime) { this.endTime = endTime; }
    public String[] getCourseDays() { 
        return courseDays != null ? Arrays.copyOf(courseDays, courseDays.length) : null; 
    }
    public void setCourseDays(String[] days) { 
        this.courseDays = days != null ? Arrays.copyOf(days, days.length) : null; 
    }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public int getWeeklyHours() { return weeklyHours; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) {
        if (this.instructor != null) this.instructor.removeCourse(this);
        this.instructor = instructor;
        if (instructor != null) instructor.addCourse(this);
    }
    public List<Enrollment> getEnrollments() { return new ArrayList<>(enrollments); }
}

 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    // Getters/Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public String getFloor() { return floor; }
    public void setFloor(String floor) { this.floor = floor; }
    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }
}

 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculates total students enrolled in instructor's courses
     * @return Sum of enrollments across courses
     */
    public int getTotalEnrolledStudents() {
        return courses.stream()
                .mapToInt(c -> c.getEnrollments().size())
                .sum();
    }

    /**
     * Calculates remaining quota across courses
     * @return Sum of (quota - enrollments) for all courses
     */
    public int getRemainingQuota() {
        return courses.stream()
                .mapToInt(c -> c.getQuota() - c.getEnrollments().size())
                .sum();
    }

    public void addCourse(Course c) {
        if (!courses.contains(c)) {
            courses.add(c);
            c.setInstructor(this);
        }
    }

    public void removeCourse(Course c) {
        if (courses.remove(c)) c.setInstructor(null);
    }

    // Getters/Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public List<Course> getCourses() { return new ArrayList<>(courses); }
}

 class Student {
    private List<Enrollment> enrollments = new ArrayList<>();

    public void enrollInCourse(Course course) {
        if (course.getEnrollments().size() >= course.getQuota()) 
            throw new IllegalStateException("Course full");
        Enrollment e = new Enrollment(this, course);
        enrollments.add(e);
        course.addEnrollment(e);
    }

    public void dropCourse(Course course) {
        Optional<Enrollment> e = enrollments.stream()
                .filter(en -> en.getCourse().equals(course))
                .findFirst();
        if (e.isEmpty()) throw new IllegalArgumentException("Not enrolled");
        enrollments.remove(e.get());
        course.removeEnrollment(e.get());
    }

    public List<Enrollment> getEnrollments() { return new ArrayList<>(enrollments); }
}

 class Enrollment {
    private Student student;
    private Course course;
    private double grade;

    public Enrollment(Student s, Course c) {
        this.student = s;
        this.course = c;
    }

    // Getters/Setters
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }
}
/*=== COMPILE LOG ===
2025-06-27 14:50:28
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

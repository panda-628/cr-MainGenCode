import java.util.*;

 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculates the total capacity of all unique classrooms used in the academic program.
     * @return The sum of capacities of all distinct classrooms in the program.
     */
    public int getTotalClassroomCapacity() {
        Set<Classroom> uniqueClassrooms = new HashSet<>();
        for (Course course : courses) {
            uniqueClassrooms.add(course.getClassroom());
        }
        return uniqueClassrooms.stream().mapToInt(Classroom::getCapacity).sum();
    }

    /**
     * Computes the average grade of students in a specific course.
     * @param courseCode The code identifying the target course
     * @return Average grade of enrolled students in the course
     * @throws IllegalArgumentException if course code doesn't exist
     */
    public double getAverageGradeInCourse(String courseCode) {
        return courses.stream()
            .filter(c -> c.getCode().equals(courseCode))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Invalid course code: " + courseCode))
            .calculateAverageGrade();
    }

    /**
     * Counts courses scheduled on a specific day
     * @param day Target day (e.g., "Monday")
     * @return Number of courses occurring on specified day
     */
    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
            .filter(c -> Arrays.asList(c.getCourseDays()).contains(day))
            .count();
    }

    // Getters/setters
    public List<Course> getCourses() { return new ArrayList<>(courses); }
    public void setCourses(List<Course> courses) { this.courses = new ArrayList<>(courses); }
    public void addCourse(Course course) { courses.add(course); }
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

    /**
     * Increases course quota by specified amount
     * @param amount Positive integer to increase quota
     * @throws IllegalArgumentException for negative amounts
     */
    public void increaseQuotaBy(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount must be positive");
        quota += amount;
    }

    /**
     * Decreases course quota by specified amount
     * @param amount Positive integer to decrease quota
     * @throws IllegalArgumentException for negative amounts or over-reduction
     */
    public void decreaseQuotaBy(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount must be positive");
        if (quota - amount < 0) throw new IllegalArgumentException("Quota cannot be negative");
        quota -= amount;
    }

    /**
     * Updates weekly course hours
     * @param newHours Positive integer for new weekly hours
     */
    public void changeWeeklyHours(int newHours) {
        if (newHours <= 0) throw new IllegalArgumentException("Hours must be positive");
        weeklyHours = newHours;
    }

    /**
     * Updates days when course is held
     * @param newDays Array containing new course days
     */
    public void changeCourseDays(String[] newDays) {
        courseDays = Arrays.copyOf(newDays, newDays.length);
    }

    /**
     * Calculates average grade across all enrollments
     * @return Average grade (0.0 if no enrollments)
     */
    public double calculateAverageGrade() {
        if (enrollments.isEmpty()) return 0.0;
        return enrollments.stream().mapToDouble(Enrollment::getGrade).average().getAsDouble();
    }

    // Bidirectional relationship management
    public void setInstructor(Instructor newInstructor) {
        if (instructor != null) instructor.getCourses().remove(this);
        instructor = newInstructor;
        if (newInstructor != null && !newInstructor.getCourses().contains(this)) {
            newInstructor.getCourses().add(this);
        }
    }

    // Getters/setters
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
    public List<Enrollment> getEnrollments() { return new ArrayList<>(enrollments); }
    public void addEnrollment(Enrollment e) { enrollments.add(e); }
    public void removeEnrollment(Enrollment e) { enrollments.remove(e); }
}

class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    // Getters/setters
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
     * Calculates total students enrolled in all instructor's courses
     * @return Sum of enrollments across courses
     */
    public int getTotalEnrolledStudents() {
        return courses.stream().mapToInt(c -> c.getEnrollments().size()).sum();
    }

    /**
     * Calculates remaining quota across all courses
     * @return Sum of (quota - enrollments) for each course
     */
    public int getRemainingQuota() {
        return courses.stream().mapToInt(c -> c.getQuota() - c.getEnrollments().size()).sum();
    }

    // Getters/setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public List<Course> getCourses() { return new ArrayList<>(courses); }
    public void setCourses(List<Course> courses) { this.courses = new ArrayList<>(courses); }
    public void addCourse(Course c) { if (!courses.contains(c)) courses.add(c); }
    public void removeCourse(Course c) { courses.remove(c); }
}

class Student {
    private List<Enrollment> enrollments = new ArrayList<>();

    /**
     * Enrolls student in a course and creates enrollment record
     * @param course Target course for enrollment
     */
    public void enrollInCourse(Course course) {
        if (enrollments.stream().noneMatch(e -> e.getCourse().equals(course))) {
            Enrollment e = new Enrollment(this, course);
            enrollments.add(e);
            course.addEnrollment(e);
        }
    }

    /**
     * Removes student from a course and deletes enrollment
     * @param course Target course for withdrawal
     */
    public void dropCourse(Course course) {
        Optional<Enrollment> enrollment = enrollments.stream()
            .filter(e -> e.getCourse().equals(course))
            .findFirst();
        if (enrollment.isPresent()) {
            course.removeEnrollment(enrollment.get());
            enrollments.remove(enrollment.get());
        }
    }

    public List<Enrollment> getEnrollments() { return new ArrayList<>(enrollments); }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    // Getters/setters
    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}
/*=== COMPILE LOG ===
2025-06-27 14:49:42
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

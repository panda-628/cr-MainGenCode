import java.util.*;

 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     * @return Total classroom capacity.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                .mapToInt(course -> course.getClassroom().getCapacity())
                .sum();
    }

    /**
     * Calculate the average grade of students enrolled in a specific Course within an Academic Program.
     * @param courseCode Course code of the course.
     * @return Average grade of students enrolled in the course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        Optional<Course> course = courses.stream()
                .filter(c -> c.getCode().equals(courseCode))
                .findFirst();
        if (course.isPresent()) {
            List<Enrollment> enrollments = course.get().getEnrollments();
            if (!enrollments.isEmpty()) {
                return enrollments.stream()
                        .mapToDouble(Enrollment::getGrade)
                        .average()
                        .orElse(0.0);
            }
        }
        return 0.0;
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day Day of the week.
     * @return Number of courses taught on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
                .filter(course -> Arrays.asList(course.getCourseDays()).contains(day))
                .count();
    }

    // Getters and Setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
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
    private List<Enrollment> enrollments;
    private Instructor instructor;

    public Course() {
        this.enrollments = new ArrayList<>();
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

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    // Methods
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }
}

class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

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

class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

    public Instructor() {
        this.courses = new ArrayList<>();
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

    // Methods
    public int getTotalEnrolledStudents() {
        return courses.stream()
                .mapToInt(course -> course.getEnrollments().size())
                .sum();
    }

    public int getRemainingQuota() {
        return courses.stream()
                .mapToInt(course -> course.getQuota() - course.getEnrollments().size())
                .sum();
    }
}

class Student {
    private List<Enrollment> enrollments;

    public Student() {
        this.enrollments = new ArrayList<>();
    }

    // Getters and Setters
    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }

    // Methods
    public void enrollInCourse(Course course) {
        if (course.getEnrollments().size() < course.getQuota()) {
            Enrollment enrollment = new Enrollment(this, course);
            course.getEnrollments().add(enrollment);
            this.enrollments.add(enrollment);
        }
    }

    public void dropCourse(Course course) {
        Enrollment enrollment = course.getEnrollments().stream()
                .filter(e -> e.getStudent().equals(this))
                .findFirst()
                .orElse(null);
        if (enrollment != null) {
            course.getEnrollments().remove(enrollment);
            this.enrollments.remove(enrollment);
        }
    }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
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
2025-06-28 22:29:03
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

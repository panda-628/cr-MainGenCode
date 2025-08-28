import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Calculate the total capacity of all classrooms used in the Academic Program.
     * @return Sum of capacities of all classrooms in all courses.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                .mapToInt(c -> c.getClassroom() != null ? c.getClassroom().getCapacity() : 0)
                .sum();
    }

    /**
     * Calculate the average grade of students enrolled in a specific course.
     * @param courseCode Target course code
     * @return Average grade of students in specified course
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
     * Count courses taught on specified day
     * @param day Target day (case-insensitive)
     * @return Number of courses scheduled on given day
     */
    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
                .filter(c -> containsDay(c.getCourseDays(), day))
                .count();
    }

    private boolean containsDay(String[] days, String target) {
        for (String day : days) {
            if (day.equalsIgnoreCase(target)) return true;
        }
        return false;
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
    private Instructor instructor;
    private List<Enrollment> enrollments = new ArrayList<>();

    public void setInstructor(Instructor newInstructor) {
        if (instructor == newInstructor) return;
        
        if (instructor != null) {
            instructor.getCourses().remove(this);
        }
        
        instructor = newInstructor;
        
        if (newInstructor != null && !newInstructor.getCourses().contains(this)) {
            newInstructor.getCourses().add(this);
        }
    }

    public void increaseQuotaBy(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Negative value");
        quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Negative value");
        if (quota - amount < 0) throw new IllegalArgumentException("Quota underflow");
        quota -= amount;
    }

    // Getters and setters for all fields
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    public Date getEndTime() { return endTime; }
    public void setEndTime(Date endTime) { this.endTime = endTime; }
    public String[] getCourseDays() { return courseDays; }
    public void setCourseDays(String[] courseDays) { this.courseDays = courseDays; }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public int getWeeklyHours() { return weeklyHours; }
    public void setWeeklyHours(int weeklyHours) { this.weeklyHours = weeklyHours; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public Instructor getInstructor() { return instructor; }
    public List<Enrollment> getEnrollments() { return enrollments; }
}

class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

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

class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculate total students enrolled in all courses
     * @return Sum of enrollment sizes across all courses
     */
    public int getTotalEnrolledStudents() {
        return courses.stream()
                .mapToInt(c -> c.getEnrollments().size())
                .sum();
    }

    /**
     * Calculate remaining enrollment capacity across all courses
     * @return Sum of (quota - current enrollments) for all courses
     */
    public int getRemainingQuota() {
        return courses.stream()
                .mapToInt(c -> c.getQuota() - c.getEnrollments().size())
                .sum();
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public List<Course> getCourses() { return courses; }
}

class Student {
    private List<Enrollment> enrollments = new ArrayList<>();

    public String enrollInCourse(Course course) {
        if (course.getEnrollments().size() >= course.getQuota()) {
            return "Course full";
        }
        
        boolean alreadyEnrolled = enrollments.stream()
                .anyMatch(e -> e.getCourse() == course);
        
        if (alreadyEnrolled) return "Already enrolled";
        
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(this);
        enrollment.setCourse(course);
        course.getEnrollments().add(enrollment);
        enrollments.add(enrollment);
        return "Enrollment successful";
    }

    public String dropCourse(Course course) {
        Optional<Enrollment> enrollment = enrollments.stream()
                .filter(e -> e.getCourse() == course)
                .findFirst();
        
        if (enrollment.isEmpty()) return "Not enrolled";
        
        enrollments.remove(enrollment.get());
        course.getEnrollments().remove(enrollment.get());
        return "Drop successful";
    }
}

class Enrollment {
    private Student student;
    private Course course;
    private double grade;

    // Getters and setters
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }
}
/*=== COMPILE LOG ===
2025-06-27 14:51:26
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

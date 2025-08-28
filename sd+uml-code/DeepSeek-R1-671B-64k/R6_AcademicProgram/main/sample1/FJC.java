import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculate the total capacity of all classrooms used in the academic program.
     * @return The sum of capacities of all classrooms in the program's courses.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                .map(Course::getClassroom)
                .mapToInt(Classroom::getCapacity)
                .sum();
    }

    /**
     * Calculate the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course to calculate the average grade for.
     * @return The average grade, or 0.0 if the course is not found or has no enrollments.
     */
    public double getAverageGradeInCourse(String courseCode) {
        Course targetCourse = courses.stream()
                .filter(c -> c.getCode().equals(courseCode))
                .findFirst()
                .orElse(null);

        if (targetCourse == null) return 0.0;
        
        List<Enrollment> enrollments = targetCourse.getEnrollments();
        if (enrollments.isEmpty()) return 0.0;

        double sum = enrollments.stream()
                .mapToDouble(Enrollment::getGrade)
                .sum();
        return sum / enrollments.size();
    }

    /**
     * Find the number of courses occurring on a specified day.
     * @param day The day to check (e.g., "Monday").
     * @return The count of courses occurring on the given day.
     */
    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
                .filter(c -> Arrays.asList(c.getCourseDays()).contains(day))
                .count();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        if (course != null) courses.add(course);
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

    public void increaseQuotaBy(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Increase amount must be positive");
        quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Decrease amount must be positive");
        if (quota - amount < 0) throw new IllegalArgumentException("Quota cannot be negative");
        quota -= amount;
    }

    public void changeWeeklyHours(int newHours) {
        if (newHours <= 0) throw new IllegalArgumentException("Weekly hours must be positive");
        weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        if (newDays == null || newDays.length == 0) 
            throw new IllegalArgumentException("Course days cannot be empty");
        courseDays = Arrays.copyOf(newDays, newDays.length);
    }

    public String addEnrollment(Enrollment enrollment) {
        if (enrollment == null) return "Invalid enrollment";
        if (enrollments.stream().anyMatch(e -> e.getStudent().equals(enrollment.getStudent())))
            return "Student already enrolled";
        if (enrollments.size() >= quota) return "Course quota full";
        enrollments.add(enrollment);
        return "Enrollment added successfully";
    }

    public boolean removeEnrollment(Student student) {
        return enrollments.removeIf(e -> e.getStudent().equals(student));
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    public Date getEndTime() { return endTime; }
    public void setEndTime(Date endTime) { this.endTime = endTime; }
    public String[] getCourseDays() { return courseDays; }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public int getWeeklyHours() { return weeklyHours; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) {
        if (this.instructor == instructor) return;
        if (this.instructor != null) this.instructor.getCoursesTaught().remove(this);
        this.instructor = instructor;
        if (instructor != null && !instructor.getCoursesTaught().contains(this)) 
            instructor.getCoursesTaught().add(this);
    }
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
    private List<Course> coursesTaught = new ArrayList<>();

    /**
     * Calculate total students enrolled in all courses taught by this instructor.
     * @return Total enrolled students.
     */
    public int getTotalEnrolledStudents() {
        return coursesTaught.stream()
                .mapToInt(c -> c.getEnrollments().size())
                .sum();
    }

    /**
     * Calculate remaining quota across all courses taught by this instructor.
     * @return Sum of remaining quotas (quota - enrolled students).
     */
    public int getRemainingQuota() {
        return coursesTaught.stream()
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
    public List<Course> getCoursesTaught() { return coursesTaught; }
}

class Student {
    /**
     * Enrolls the student in the specified course.
     * @param course The course to enroll in.
     * @return Success or error message.
     */
    public String enrollInCourse(Course course) {
        if (course == null) return "Invalid course";
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(this);
        enrollment.setCourse(course);
        return course.addEnrollment(enrollment);
    }

    /**
     * Drops the student from the specified course.
     * @param course The course to drop from.
     * @return Success or error message.
     */
    public String dropCourse(Course course) {
        if (course == null) return "Invalid course";
        boolean removed = course.removeEnrollment(this);
        return removed ? "Successfully dropped course" : "Not enrolled in course";
    }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    // Getters and setters
    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}
/*=== COMPILE LOG ===
2025-06-27 14:51:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

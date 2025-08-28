import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    /**
     * Calculates the total capacity of all classrooms used in the Academic Program.
     * @return Sum of capacities for all classrooms associated with courses.
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            Classroom classroom = course.getClassroom();
            if (classroom != null) total += classroom.getCapacity();
        }
        return total;
    }

    /**
     * Calculates average student grade for a specific course.
     * @param courseCode Target course code to evaluate
     * @return Average grade as double, 0.0 if no enrollments or invalid course
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                List<Enrollment> enrollments = course.getEnrollments();
                if (enrollments.isEmpty()) return 0.0;
                double sum = enrollments.stream().mapToDouble(Enrollment::getGrade).sum();
                return sum / enrollments.size();
            }
        }
        return 0.0;
    }

    /**
     * Counts courses scheduled on a specific day.
     * @param day Target day (case-insensitive)
     * @return Number of courses occurring on specified day
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String d : course.getCourseDays()) {
                if (d.equalsIgnoreCase(day)) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }
}

class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public String getFloor() { return floor; }
    public void setFloor(String floor) { this.floor = floor; }
    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }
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

    public void setInstructor(Instructor instructor) {
        if (this.instructor != null) this.instructor.getCourses().remove(this);
        this.instructor = instructor;
        if (instructor != null && !instructor.getCourses().contains(this)) {
            instructor.getCourses().add(this);
        }
    }

    public void addEnrollment(Enrollment enrollment) {
        if (!enrollments.contains(enrollment)) enrollments.add(enrollment);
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
    public void setCourseDays(String[] courseDays) { this.courseDays = courseDays; }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public int getWeeklyHours() { return weeklyHours; }
    public void setWeeklyHours(int weeklyHours) { this.weeklyHours = weeklyHours; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public Instructor getInstructor() { return instructor; }
    public List<Enrollment> getEnrollments() { return enrollments; }

    public void increaseQuotaBy(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Positive amount required");
        quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Positive amount required");
        if (quota - amount < 0) throw new IllegalArgumentException("Quota underflow");
        quota -= amount;
    }

    public void changeWeeklyHours(int newHours) {
        if (newHours <= 0) throw new IllegalArgumentException("Invalid hours");
        weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        courseDays = newDays.clone();
    }
}

class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculates total students enrolled in instructor's courses.
     * @return Sum of enrollments across all taught courses
     */
    public int getTotalEnrolledStudents() {
        return courses.stream().mapToInt(c -> c.getEnrollments().size()).sum();
    }

    /**
     * Calculates remaining teaching capacity across all courses.
     * @return Total remaining quota (quota - enrollments) for all courses
     */
    public int getRemainingQuota() {
        return courses.stream().mapToInt(c -> c.getQuota() - c.getEnrollments().size()).sum();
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

    /**
     * Enrolls student in a course with quota check.
     * @param course Target course
     * @return Enrollment status message
     */
    public String enrollInCourse(Course course) {
        if (course == null) return "Invalid course";
        if (enrollments.stream().anyMatch(e -> e.getCourse().equals(course))) {
            return "Already enrolled";
        }
        if (course.getEnrollments().size() >= course.getQuota()) {
            return "Course full";
        }
        Enrollment enrollment = new Enrollment(this, course);
        enrollments.add(enrollment);
        course.addEnrollment(enrollment);
        return "Enrollment successful";
    }

    /**
     * Withdraws student from a course.
     * @param course Target course
     * @return Withdrawal status message
     */
    public String dropCourse(Course course) {
        Enrollment enrollment = enrollments.stream()
            .filter(e -> e.getCourse().equals(course))
            .findFirst().orElse(null);
        if (enrollment == null) return "Not enrolled";
        enrollments.remove(enrollment);
        course.getEnrollments().remove(enrollment);
        return "Drop successful";
    }

    public List<Enrollment> getEnrollments() { return enrollments; }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    // Getters and setters
    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}
/*=== COMPILE LOG ===
2025-06-27 14:50:23
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

import java.util.*;
import java.util.stream.Collectors;

 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculates the total capacity of all distinct classrooms used in the academic program.
     * @return The sum of capacities of all unique classrooms in the program's courses.
     */
    public int getTotalClassroomCapacity() {
        Set<Classroom> uniqueClassrooms = new HashSet<>();
        for (Course course : courses) {
            uniqueClassrooms.add(course.getClassroom());
        }
        return uniqueClassrooms.stream().mapToInt(Classroom::getCapacity).sum();
    }

    /**
     * Computes the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course to calculate the average for.
     * @return The average grade, or 0.0 if the course has no enrollments or is not found.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                List<Enrollment> enrollments = course.getEnrollments();
                if (enrollments.isEmpty()) return 0.0;
                return enrollments.stream().mapToDouble(Enrollment::getGrade).average().orElse(0.0);
            }
        }
        return 0.0;
    }

    /**
     * Counts the number of courses held on a specified day.
     * @param day The day to check (e.g., "Monday").
     * @return The number of courses in the program that include the given day in their schedule.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equalsIgnoreCase(day)) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    // Getters and setters
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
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
        if (amount < 0) throw new IllegalArgumentException("Amount must be positive");
        quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount must be positive");
        if (quota - amount < 0) throw new IllegalArgumentException("Quota cannot be negative");
        quota -= amount;
    }

    public void changeWeeklyHours(int newHours) {
        if (newHours < 0) throw new IllegalArgumentException("Hours cannot be negative");
        weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        courseDays = Arrays.copyOf(newDays, newDays.length);
    }

    // Helper methods for bidirectional relationships
    public void setInstructor(Instructor instructor) {
        if (this.instructor != null) {
            this.instructor.getCourses().remove(this);
        }
        this.instructor = instructor;
        if (instructor != null && !instructor.getCourses().contains(this)) {
            instructor.getCourses().add(this);
        }
    }

    public void addEnrollment(Enrollment enrollment) {
        if (enrollments.size() >= quota) throw new IllegalStateException("Course quota exceeded");
        enrollments.add(enrollment);
    }

    public void removeEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollment);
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
     * Calculates the total number of students enrolled in all courses taught by this instructor.
     * @return The sum of enrollments across all the instructor's courses.
     */
    public int getTotalEnrolledStudents() {
        return courses.stream().mapToInt(c -> c.getEnrollments().size()).sum();
    }

    /**
     * Computes the total remaining quota across all courses taught by this instructor.
     * @return The sum of remaining quotas (quota - enrollments) for all courses.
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
    public void setCourses(List<Course> courses) { this.courses = courses; }
}

class Student {
    private List<Enrollment> enrollments = new ArrayList<>();

    public String enrollInCourse(Course course) {
        if (course.getEnrollments().size() >= course.getQuota()) {
            return "Enrollment failed: Course quota full.";
        }
        for (Enrollment e : enrollments) {
            if (e.getCourse().equals(course)) {
                return "Already enrolled in this course.";
            }
        }
        Enrollment enrollment = new Enrollment(this, course);
        enrollments.add(enrollment);
        course.addEnrollment(enrollment);
        return "Successfully enrolled in course " + course.getCode();
    }

    public String dropCourse(Course course) {
        Enrollment toRemove = null;
        for (Enrollment e : enrollments) {
            if (e.getCourse().equals(course)) {
                toRemove = e;
                break;
            }
        }
        if (toRemove != null) {
            enrollments.remove(toRemove);
            course.removeEnrollment(toRemove);
            return "Successfully dropped course " + course.getCode();
        }
        return "Not enrolled in this course.";
    }

    // Getters and setters
    public List<Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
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
2025-06-27 14:50:49
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

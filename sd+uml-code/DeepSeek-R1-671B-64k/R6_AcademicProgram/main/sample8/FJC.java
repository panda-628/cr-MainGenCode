import java.util.*;
import java.util.stream.Collectors;

 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculate the total capacity of all classrooms used in the Academic Program.
     * This method sums the capacities of all unique classrooms across all courses in the program.
     * @return The sum of capacities of all unique classrooms.
     */
    public int getTotalClassroomCapacity() {
        Set<Classroom> uniqueClassrooms = courses.stream()
                .map(Course::getClassroom)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());
        return uniqueClassrooms.stream().mapToInt(Classroom::getCapacity).sum();
    }

    /**
     * Calculate the average grade of students enrolled in a specific course within the Academic Program.
     * @param courseCode The code of the course to calculate the average for.
     * @return The average grade of students in the course. Returns 0.0 if no students are enrolled.
     * @throws IllegalArgumentException if the course is not found in the program.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                List<Enrollment> enrollments = course.getEnrollments();
                if (enrollments.isEmpty()) {
                    return 0.0;
                }
                double sum = enrollments.stream().mapToDouble(Enrollment::getGrade).sum();
                return sum / enrollments.size();
            }
        }
        throw new IllegalArgumentException("Course with code " + courseCode + " not found in the program.");
    }

    /**
     * Find the total number of courses in the Academic Program that are taught on a given day.
     * @param day The day to check (e.g., "Monday").
     * @return The number of courses occurring on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
                .filter(course -> Arrays.asList(course.getCourseDays()).contains(day))
                .count();
    }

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
    private Instructor instructor;
    private List<Enrollment> enrollments = new ArrayList<>();

    public void increaseQuotaBy(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive.");
        }
        if (quota - amount < 0) {
            throw new IllegalStateException("Quota cannot be negative.");
        }
        quota -= amount;
    }

    public void changeWeeklyHours(int newHours) {
        if (newHours < 0) {
            throw new IllegalArgumentException("Weekly hours cannot be negative.");
        }
        weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        if (newDays == null) {
            throw new IllegalArgumentException("Days array cannot be null.");
        }
        courseDays = Arrays.copyOf(newDays, newDays.length);
    }

    public void addEnrollment(Enrollment enrollment) {
        if (!enrollments.contains(enrollment)) {
            enrollments.add(enrollment);
        }
    }

    public void removeEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollment);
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

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public int getWeeklyHours() {
        return weeklyHours;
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
        if (this.instructor == instructor) {
            return;
        }
        Instructor oldInstructor = this.instructor;
        this.instructor = instructor;
        if (oldInstructor != null) {
            oldInstructor.getCourses().remove(this);
        }
        if (instructor != null && !instructor.getCourses().contains(this)) {
            instructor.getCourses().add(this);
        }
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }
}

 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Classroom classroom = (Classroom) o;
        return Objects.equals(id, classroom.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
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

 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    /**
     * Determine the total number of students enrolled in all courses of this instructor.
     * @return The sum of enrollments in all courses taught by the instructor.
     */
    public int getTotalEnrolledStudents() {
        return courses.stream()
                .mapToInt(course -> course.getEnrollments().size())
                .sum();
    }

    /**
     * Calculate the remaining quota for all courses of this instructor.
     * The remaining quota is the sum of (course quota - enrolled students) for each course.
     * @return The total remaining quota across all courses taught by the instructor.
     */
    public int getRemainingQuota() {
        return courses.stream()
                .mapToInt(course -> course.getQuota() - course.getEnrollments().size())
                .sum();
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
}

 class Student {
    private List<Enrollment> enrollments = new ArrayList<>();

    public void enrollInCourse(Course course) {
        if (enrollments.stream().anyMatch(e -> e.getCourse().equals(course))) {
            throw new IllegalStateException("Already enrolled in this course");
        }
        if (course.getEnrollments().size() >= course.getQuota()) {
            throw new IllegalStateException("Course quota full");
        }
        Enrollment enrollment = new Enrollment(this, course);
        enrollments.add(enrollment);
        course.addEnrollment(enrollment);
    }

    public void dropCourse(Course course) {
        Optional<Enrollment> enrollment = enrollments.stream()
                .filter(e -> e.getCourse().equals(course))
                .findFirst();
        if (enrollment.isPresent()) {
            enrollments.remove(enrollment.get());
            course.removeEnrollment(enrollment.get());
        } else {
            throw new IllegalArgumentException("Not enrolled in this course");
        }
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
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

    public Course getCourse() {
        return course;
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:51:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

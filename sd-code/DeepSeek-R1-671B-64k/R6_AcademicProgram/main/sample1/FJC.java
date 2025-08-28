import java.util.*;

 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

public AcademicProgram() {
    }
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculates the total capacity of all distinct classrooms used in the academic program.
     * @return The total capacity of the classrooms.
     */
    public int getTotalClassroomCapacity() {
        Set<Classroom> distinctClassrooms = new HashSet<>();
        for (Course course : courses) {
            distinctClassrooms.add(course.getClassroom());
        }
        int totalCapacity = 0;
        for (Classroom classroom : distinctClassrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Counts the number of courses in the academic program that are taught on a specific day.
     * @param day The day to check (e.g., "Monday").
     * @return The number of courses taught on the given day.
     */
    public int countCoursesOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                count++;
            }
        }
        return count;
    }
}

 class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors = new ArrayList<>();
    private int maxQuota;
    private List<Enrollment> enrollments = new ArrayList<>();

public Course() {
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom, int maxQuota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.maxQuota = maxQuota;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    public List<String> getDays() { return days; }
    public void setDays(List<String> days) { this.days = days; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public List<Instructor> getInstructors() { return instructors; }
    public void setInstructors(List<Instructor> instructors) { this.instructors = instructors; }
    public int getMaxQuota() { return maxQuota; }
    public void setMaxQuota(int maxQuota) { this.maxQuota = maxQuota; }
    public List<Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }

    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.addCourse(this);
        }
    }

    public void removeInstructor(Instructor instructor) {
        if (instructors.remove(instructor)) {
            instructor.removeCourse(this);
        }
    }

    public void enrollStudent(Student student) {
        if (enrollments.size() < maxQuota) {
            enrollments.add(new Enrollment(student, this));
        } else {
            throw new IllegalStateException("Course quota exceeded");
        }
    }

    public void dropStudent(Student student) {
        enrollments.removeIf(enrollment -> enrollment.getStudent().equals(student));
    }

    public void setGrade(Student student, Double grade) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudent().equals(student)) {
                enrollment.setGrade(grade);
                return;
            }
        }
        throw new IllegalArgumentException("Student not enrolled in this course");
    }

    /**
     * Computes the average grade for the course based on enrollments with assigned grades.
     * @return The average grade, or 0.0 if no grades are set.
     */
    public double getAverageGrade() {
        double sum = 0.0;
        int count = 0;
        for (Enrollment enrollment : enrollments) {
            Double grade = enrollment.getGrade();
            if (grade != null) {
                sum += grade;
                count++;
            }
        }
        return count > 0 ? sum / count : 0.0;
    }
}

 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

public Classroom() {
    }
    public Classroom(String id, int capacity, String floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and Setters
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

public Instructor() {
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    // Getters and Setters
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

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addInstructor(this);
        }
    }

    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            course.removeInstructor(this);
        }
    }

    /**
     * Updates the quota for a course taught by this instructor.
     * @param course The course to update.
     * @param newQuota The new quota value.
     * @throws IllegalArgumentException if the instructor does not teach the course.
     */
    public void setCourseQuota(Course course, int newQuota) {
        if (courses.contains(course)) {
            course.setMaxQuota(newQuota);
        } else {
            throw new IllegalArgumentException("Instructor does not teach this course");
        }
    }

    /**
     * Updates the schedule for a course taught by this instructor.
     * @param course The course to update.
     * @param newStartTime New start time.
     * @param newEndTime New end time.
     * @param newDays New list of days.
     * @throws IllegalArgumentException if the instructor does not teach the course.
     */
    public void setCourseSchedule(Course course, String newStartTime, String newEndTime, List<String> newDays) {
        if (courses.contains(course)) {
            course.setStartTime(newStartTime);
            course.setEndTime(newEndTime);
            course.setDays(newDays);
        } else {
            throw new IllegalArgumentException("Instructor does not teach this course");
        }
    }

    /**
     * Computes the total number of student enrollments in all courses taught by this instructor.
     * @return The total number of enrollments.
     */
    public int getTotalStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrollments().size();
        }
        return total;
    }

    /**
     * Computes the remaining quota (available seats) for all courses taught by this instructor.
     * @return The total remaining quota across all courses.
     */
    public int getRemainingQuota() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += course.getMaxQuota() - course.getEnrollments().size();
        }
        return remaining;
    }
}

 class Student {
    private String id;
    private String name;

public Student() {
    }
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}

 class Enrollment {
    private Student student;
    private Course course;
    private Double grade;

public Enrollment() {
    }
    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    // Getters and Setters
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    public Double getGrade() { return grade; }
    public void setGrade(Double grade) { this.grade = grade; }
}
/*=== COMPILE LOG ===
2025-07-01 19:53:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

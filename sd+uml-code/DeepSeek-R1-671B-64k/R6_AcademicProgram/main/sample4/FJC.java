import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return The sum of the capacities of all classrooms in the program's courses.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
            .mapToInt(course -> course.getClassroom().getCapacity())
            .sum();
    }

    /**
     * Calculates the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course to calculate the average grade for.
     * @return The average grade of the course, or 0.0 if the course has no enrollments or is not found.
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
        return 0.0;
    }

    /**
     * Finds the number of courses held on a specific day.
     * @param day The day to check (case-insensitive).
     * @return The number of courses in the program that are taught on the given day.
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

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        if (this.instructor == instructor) return;
        Instructor oldInstructor = this.instructor;
        this.instructor = instructor;
        if (oldInstructor != null) oldInstructor.removeCourse(this);
        if (instructor != null) instructor.addCourse(this);
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }

    /**
     * Increases the course quota by the specified amount.
     * @param amount The positive integer by which to increase the quota.
     * @throws IllegalArgumentException if the amount is negative.
     */
    public void increaseQuotaBy(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount must be positive");
        quota += amount;
    }

    /**
     * Decreases the course quota by the specified amount. Ensures quota does not drop below current enrollments.
     * @param amount The positive integer by which to decrease the quota.
     * @throws IllegalArgumentException if the amount is negative.
     * @throws IllegalStateException if the new quota would be less than current enrollments.
     */
    public void decreaseQuotaBy(int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount must be positive");
        int newQuota = quota - amount;
        if (newQuota < enrollments.size()) throw new IllegalStateException("New quota cannot be less than current enrollments");
        quota = newQuota;
    }

    /**
     * Changes the weekly hours of the course.
     * @param newHours The new weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Changes the days on which the course is held.
     * @param newDays An array of day names.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Adds an enrollment to the course if quota is not exceeded.
     * @param enrollment The enrollment to add.
     * @return true if enrollment was added, false if quota is full.
     */
    public boolean addEnrollment(Enrollment enrollment) {
        if (enrollments.size() >= quota) return false;
        enrollments.add(enrollment);
        return true;
    }

    /**
     * Removes an enrollment from the course.
     * @param enrollment The enrollment to remove.
     * @return true if enrollment was removed, false otherwise.
     */
    public boolean removeEnrollment(Enrollment enrollment) {
        return enrollments.remove(enrollment);
    }
}

class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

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
    private List<Course> coursesTaught = new ArrayList<>();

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

    public List<Course> getCoursesTaught() {
        return coursesTaught;
    }

    public void setCoursesTaught(List<Course> coursesTaught) {
        this.coursesTaught = coursesTaught;
    }

    public void addCourse(Course course) {
        if (!coursesTaught.contains(course)) {
            coursesTaught.add(course);
            if (course.getInstructor() != this) course.setInstructor(this);
        }
    }

    public void removeCourse(Course course) {
        if (coursesTaught.remove(course) && course.getInstructor() == this) {
            course.setInstructor(null);
        }
    }

    /**
     * Calculates the total number of students enrolled in all courses taught by this instructor.
     * @return The total number of enrolled students.
     */
    public int getTotalEnrolledStudents() {
        return coursesTaught.stream().mapToInt(c -> c.getEnrollments().size()).sum();
    }

    /**
     * Calculates the remaining quota across all courses taught by this instructor.
     * @return The sum of remaining quotas (quota - enrollments) for each course.
     */
    public int getRemainingQuota() {
        return coursesTaught.stream().mapToInt(c -> c.getQuota() - c.getEnrollments().size()).sum();
    }
}

class Student {
    /**
     * Enrolls the student in a course if there is available quota.
     * @param course The course to enroll in.
     * @return A message indicating success or failure.
     */
    public String enrollInCourse(Course course) {
        Enrollment enrollment = new Enrollment(this, course);
        return course.addEnrollment(enrollment) ? "Enrolled successfully" : "Course quota full";
    }

    /**
     * Drops the student from a course.
     * @param course The course to drop.
     * @return A message indicating success or failure.
     */
    public String dropCourse(Course course) {
        boolean removed = course.getEnrollments().removeIf(e -> e.getStudent() == this);
        return removed ? "Dropped course successfully" : "Not enrolled in this course";
    }
}

class Enrollment {
    private Student student;
    private Course course;
    private double grade;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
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

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:51:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

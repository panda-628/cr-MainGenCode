import java.util.*;
import java.util.stream.Collectors;

 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Calculate the total capacity of all classrooms in the academic program.
     * @return Total capacity of all classrooms.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                .mapToInt(course -> course.getClassroom().getCapacity())
                .sum();
    }

    /**
     * Calculate the average grade of students enrolled in a specific course.
     * @param courseCode Code of the course.
     * @return Average grade of students in the course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        Optional<Course> course = courses.stream()
                .filter(c -> c.getCode().equals(courseCode))
                .findFirst();
        if (course.isPresent()) {
            List<Enrollment> enrollments = course.get().getEnrollments();
            if (!enrollments.isEmpty()) {
                double totalGrade = enrollments.stream()
                        .mapToDouble(Enrollment::getGrade)
                        .sum();
                return totalGrade / enrollments.size();
            }
        }
        return 0.0;
    }

    /**
     * Find the number of courses in the academic program that are taught on a specific day.
     * @param day Day of the week.
     * @return Number of courses on the specified day.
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
    private List<Instructor> instructors;
    private List<Enrollment> enrollments;

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, int weeklyHours, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = courseDays;
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.enrollments = new ArrayList<>();
    }

    /**
     * Increase the course quota by a specified amount.
     * @param amount Amount to increase.
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decrease the course quota by a specified amount.
     * @param amount Amount to decrease.
     */
    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    /**
     * Change the weekly hours of the course.
     * @param newHours New weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Change the course days of the course.
     * @param newDays New course days.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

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

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
}

class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    public Classroom(String id, int capacity, String floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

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

    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new ArrayList<>();
    }

    /**
     * Get the total number of enrolled students in the instructor's courses.
     * @return Total number of enrolled students.
     */
    public int getTotalEnrolledStudents() {
        return courses.stream()
                .flatMap(course -> course.getEnrollments().stream())
                .mapToInt(enrollment -> 1)
                .sum();
    }

    /**
     * Get the remaining quota for the instructor's courses.
     * @return Remaining quota.
     */
    public int getRemainingQuota() {
        return courses.stream()
                .mapToInt(course -> course.getQuota())
                .sum();
    }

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
}

class Student {
    private List<Enrollment> enrollments;

    public Student() {
        this.enrollments = new ArrayList<>();
    }

    /**
     * Enroll a student in a course.
     * @param course Course to enroll in.
     */
    public void enrollInCourse(Course course) {
        Enrollment enrollment = new Enrollment(this, course);
        course.getEnrollments().add(enrollment);
        enrollments.add(enrollment);
    }

    /**
     * Drop a course from a student's enrollment.
     * @param course Course to drop.
     */
    public void dropCourse(Course course) {
        Enrollment enrollment = findEnrollment(course);
        if (enrollment != null) {
            course.getEnrollments().remove(enrollment);
            enrollments.remove(enrollment);
        }
    }

    private Enrollment findEnrollment(Course course) {
        return enrollments.stream()
                .filter(enrollment -> enrollment.getCourse().equals(course))
                .findFirst()
                .orElse(null);
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.grade = 0.0;
        this.student = student;
        this.course = course;
    }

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
2025-06-28 22:29:24
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

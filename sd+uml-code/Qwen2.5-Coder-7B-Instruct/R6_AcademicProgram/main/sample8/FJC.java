import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents a classroom with capacity and location details.
 */
class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    /**
     * Constructor for Classroom.
     * @param id The unique identifier of the classroom.
     * @param capacity The capacity of the classroom.
     * @param floor The floor number where the classroom is located.
     * @param block The block number where the classroom is located.
     */
    public Classroom(String id, int capacity, String floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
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

/**
 * Represents a student who can enroll in and drop courses.
 */
class Student {
    private List<Enrollment> enrollments = new ArrayList<>();

    /**
     * Enroll the student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        enrollments.add(new Enrollment(this, course));
    }

    /**
     * Drop the student from a course.
     * @param course The course to drop from.
     */
    public void dropCourse(Course course) {
        enrollments.removeIf(enrollment -> enrollment.getCourse().equals(course));
    }
}

/**
 * Represents a course with details like quota, weekly hours, and course days.
 */
class Course {
    private String name;
    private String code;
    private Date startTime;
    private Date endTime;
    private String[] courseDays;
    private int quota;
    private int weeklyHours;
    private Classroom classroom;
    private List<Enrollment> enrollments = new ArrayList<>();

    /**
     * Constructor for Course.
     * @param name The name of the course.
     * @param code The code of the course.
     * @param startTime The start time of the course.
     * @param endTime The end time of the course.
     * @param courseDays The days the course is taught.
     * @param quota The initial quota of the course.
     * @param weeklyHours The weekly hours of the course.
     * @param classroom The classroom where the course is held.
     */
    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, int weeklyHours, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = courseDays;
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.classroom = classroom;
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

    // Methods to manage course quota and enrollment
    public void increaseQuotaBy(int amount) {
        setQuota(getQuota() + amount);
    }

    public void decreaseQuotaBy(int amount) {
        setQuota(getQuota() - amount);
    }

    public void changeWeeklyHours(int newHours) {
        setWeeklyHours(newHours);
    }

    public void changeCourseDays(String[] newDays) {
        setCourseDays(newDays);
    }

    public void enrollStudent(Student student) {
        student.enrollInCourse(this);
    }

    public void dropStudent(Student student) {
        student.dropCourse(this);
    }
}

/**
 * Represents an enrollment of a student in a course with a grade.
 */
class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    /**
     * Constructor for Enrollment.
     * @param student The student enrolled in the course.
     * @param course The course the student is enrolled in.
     */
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

/**
 * Represents an academic program with courses and classrooms.
 */
class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Get the total capacity of all classrooms used in the academic program.
     * @return The total capacity.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Get the average grade of students in a specific course.
     * @param courseCode The code of the course.
     * @return The average grade.
     */
    public double getAverageGradeInCourse(String courseCode) {
        double totalGrade = 0;
        int studentCount = 0;
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                for (Enrollment enrollment : course.getEnrollments()) {
                    totalGrade += enrollment.getGrade();
                    studentCount++;
                }
            }
        }
        return studentCount > 0 ? totalGrade / studentCount : 0;
    }

    /**
     * Get the number of courses taught on a specific day.
     * @param day The day of the week.
     * @return The number of courses.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equals(day)) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    // Methods to manage courses
    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:34:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

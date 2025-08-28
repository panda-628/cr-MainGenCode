import java.util.*;

/**
 * Represents an Academic Program in the Software Engineering Department.
 */
 class AcademicProgram {
    private List<Course> courses;

    /**
     * Initializes a new Academic Program.
     */
    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Calculates the total capacity of all classrooms used in the Academic Program.
     * @return The total classroom capacity.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Calculates the average grade of students enrolled in a specific Course within an Academic Program.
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
        return studentCount == 0 ? 0 : totalGrade / studentCount;
    }

    /**
     * Finds the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day to check.
     * @return The number of courses on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        int courseCount = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equalsIgnoreCase(day)) {
                    courseCount++;
                    break;
                }
            }
        }
        return courseCount;
    }

    /**
     * Adds a course to the Academic Program.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the Academic Program.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    // Getters and setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a Course in the Academic Program.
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
    private List<Enrollment> enrollments;

    /**
     * Initializes a new Course.
     * @param name The name of the course.
     * @param code The code of the course.
     * @param startTime The start time of the course.
     * @param endTime The end time of the course.
     * @param courseDays The days of the course.
     * @param quota The initial quota of the course.
     * @param weeklyHours The weekly hours of the course.
     * @param classroom The classroom of the course.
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
        this.enrollments = new ArrayList<>();
    }

    /**
     * Increases the quota of the course by a specified amount.
     * @param amount The amount to increase the quota by.
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decreases the quota of the course by a specified amount.
     * @param amount The amount to decrease the quota by.
     */
    public void decreaseQuotaBy(int amount) {
        if (this.quota >= amount) {
            this.quota -= amount;
        }
    }

    /**
     * Changes the weekly hours of the course.
     * @param newHours The new weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Changes the days of the course.
     * @param newDays The new days.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Adds an enrollment to the course.
     * @param enrollment The enrollment to add.
     */
    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    /**
     * Removes an enrollment from the course.
     * @param enrollment The enrollment to remove.
     */
    public void removeEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }

    // Getters and setters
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
}

/**
 * Represents a Classroom in the Academic Program.
 */
 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    /**
     * Initializes a new Classroom.
     * @param id The ID of the classroom.
     * @param capacity The capacity of the classroom.
     * @param floor The floor of the classroom.
     * @param block The block of the classroom.
     */
    public Classroom(String id, int capacity, String floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and setters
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
 * Represents an Enrollment in a Course.
 */
 class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    /**
     * Initializes a new Enrollment.
     * @param grade The grade of the student in the course.
     * @param student The student enrolled in the course.
     * @param course The course the student is enrolled in.
     */
    public Enrollment(double grade, Student student, Course course) {
        this.grade = grade;
        this.student = student;
        this.course = course;
    }

    // Getters and setters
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
 * Represents a Student in the Academic Program.
 */
 class Student {
    private List<Course> courses;

    /**
     * Initializes a new Student.
     */
    public Student() {
        this.courses = new ArrayList<>();
    }

    /**
     * Enrolls a student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        courses.add(course);
        course.addEnrollment(new Enrollment(0, this, course));
    }

    /**
     * Drops a course from a student's enrollment.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        courses.remove(course);
        course.removeEnrollment(course.getEnrollments().stream()
                .filter(enrollment -> enrollment.getStudent().equals(this))
                .findFirst()
                .orElse(null));
    }

    // Getters and setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:30:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

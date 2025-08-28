import java.util.*;

/**
 * Represents an Academic Program.
 */
 class AcademicProgram {
    private List<Course> courses;

    /**
     * Initializes a new instance of the AcademicProgram class.
     */
    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Gets the total capacity of all classrooms used in the Academic Program.
     * @return Total classroom capacity.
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
     * @return Average student grade.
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
     * Finds the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day of the week.
     * @return Number of courses on the specified day.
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

    // Getters and Setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a Course.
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
     * Initializes a new instance of the Course class.
     */
    public Course(String name, String code) {
        this.name = name;
        this.code = code;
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
        this.quota -= amount;
    }

    /**
     * Changes the weekly hours of the course.
     * @param newHours The new weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Changes the course days.
     * @param newDays The new course days.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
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
}

/**
 * Represents a Classroom.
 */
 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    /**
     * Initializes a new instance of the Classroom class.
     * @param id The unique identifier of the classroom.
     * @param capacity The capacity of the classroom.
     * @param floor The floor number of the classroom.
     * @param block The block letter of the classroom.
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
 * Represents an Instructor.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

    /**
     * Initializes a new instance of the Instructor class.
     * @param name The name of the instructor.
     * @param surname The surname of the instructor.
     * @param title The title of the instructor.
     * @param specialty The specialty of the instructor.
     */
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new ArrayList<>();
    }

    /**
     * Gets the total number of students enrolled in all courses of a specific Instructor.
     * @return Total number of enrolled students.
     */
    public int getTotalEnrolledStudents() {
        int studentCount = 0;
        for (Course course : courses) {
            studentCount += course.getEnrollments().size();
        }
        return studentCount;
    }

    /**
     * Calculates the remaining quota for all courses of a specific Instructor.
     * @return Remaining quota.
     */
    public int getRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += course.getQuota() - course.getEnrollments().size();
        }
        return remainingQuota;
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

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a Student.
 */
 class Student {
    private List<Enrollment> enrollments;

    /**
     * Initializes a new instance of the Student class.
     */
    public Student() {
        this.enrollments = new ArrayList<>();
    }

    /**
     * Enrolls a student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        if (course.getEnrollments().size() < course.getQuota()) {
            Enrollment enrollment = new Enrollment(this, course);
            enrollments.add(enrollment);
            course.getEnrollments().add(enrollment);
        }
    }

    /**
     * Drops a student from a course.
     * @param course The course to drop from.
     */
    public void dropCourse(Course course) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourse().getCode().equals(course.getCode())) {
                enrollments.remove(enrollment);
                course.getEnrollments().remove(enrollment);
                break;
            }
        }
    }

    // Getters and Setters
    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
}

/**
 * Represents an Enrollment.
 */
 class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    /**
     * Initializes a new instance of the Enrollment class.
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
/*=== COMPILE LOG ===
2025-06-28 22:27:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

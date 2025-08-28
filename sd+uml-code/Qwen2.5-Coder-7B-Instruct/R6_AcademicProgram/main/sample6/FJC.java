import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents an Academic Program with multiple courses.
 */
 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculates the total capacity of all classrooms used in an Academic Program.
     * @return The total capacity of all classrooms.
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
     * @param courseCode The code of the course to calculate the average grade for.
     * @return The average grade of students enrolled in the specified course.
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
     * @param day The day to find courses for.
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
}

/**
 * Represents a Course within an Academic Program.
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
     * Increases the quota for the course by a specified amount.
     * @param amount The amount to increase the quota by.
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decreases the quota for the course by a specified amount.
     * @param amount The amount to decrease the quota by.
     */
    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    /**
     * Changes the weekly hours for the course.
     * @param newHours The new weekly hours for the course.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Changes the days the course is held.
     * @param newDays The new days the course is held.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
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
    public List<Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
}

/**
 * Represents a Classroom used in an Academic Program.
 */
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

/**
 * Represents an Instructor who teaches and mentors students.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();
    private int remainingQuota;

    /**
     * Calculates the total number of students enrolled in all courses of a specific Instructor.
     * @return The total number of students enrolled in the Instructor's courses.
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
     * @return The remaining quota for the Instructor's courses.
     */
    public int getRemainingQuota() {
        return remainingQuota;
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
    public int getRemainingQuota() { return remainingQuota; }
    public void setRemainingQuota(int remainingQuota) { this.remainingQuota = remainingQuota; }
}

/**
 * Represents a Student enrolled in courses.
 */
 class Student {
    private List<Course> courses = new ArrayList<>();

    /**
     * Enrolls a student in a specified course.
     * @param course The course to enroll the student in.
     */
    public void enrollInCourse(Course course) {
        courses.add(course);
        course.getEnrollments().add(new Enrollment());
    }

    /**
     * Drops a student from a specified course.
     * @param course The course to drop the student from.
     */
    public void dropCourse(Course course) {
        courses.remove(course);
        course.getEnrollments().removeIf(enrollment -> enrollment.getStudent().equals(this));
    }
}

/**
 * Represents an enrollment of a student in a course with a grade.
 */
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
2025-06-28 22:14:17
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample6\src\FJC.java:190: 错误: 已在类 Instructor中定义了方法 getRemainingQuota()
    public int getRemainingQuota() { return remainingQuota; }
               ^
1 个错误
=== END COMPILE LOG ===*/

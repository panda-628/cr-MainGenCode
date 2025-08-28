import java.util.*;

 class AcademicProgram {
    private final List<Course> courses;

    public AcademicProgram(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Gets the total capacity of all classrooms used in the academic program.
     * @return Total capacity of all classrooms.
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            total += course.getClassroom().getCapacity();
        }
        return total;
    }

    /**
     * Gets the number of students enrolled in all courses of a specific instructor.
     * @param instructor The instructor whose courses' student count is to be calculated.
     * @return Total number of students.
     */
    public int getInstructorCourseStudentCount(Instructor instructor) {
        int count = 0;
        for (Course course : instructor.getCourses()) {
            count += course.getEnrollmentCount();
        }
        return count;
    }

    /**
     * Gets the average grade of students enrolled in a specific course.
     * @param course The course for which to calculate the average grade.
     * @return Average grade of students in the course.
     */
    public double averageStudentGrade(Course course) {
        List<Enrollment> enrollments = course.getAllEnrollments();
        if (enrollments.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Enrollment enrollment : enrollments) {
            sum += enrollment.getGrade();
        }
        return sum / enrollments.size();
    }

    /**
     * Gets the number of courses taught on a specific day.
     * @param day The day to check.
     * @return Number of courses taught on the specified day.
     */
    public int getCoursesOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (Arrays.equals(course.getCourseDays(), day.split(" ")) {
                count++;
            }
        }
        return count;
    }
}

 class Course {
    private final String name;
    private final String code;
    private Date startTime;
    private Date endTime;
    private String[] courseDays;
    private int quota;
    private int weeklyHours;
    private final Classroom classroom;
    private Instructor instructor;

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, int weeklyHours, Classroom classroom, Instructor instructor) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = courseDays;
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.classroom = classroom;
        this.instructor = instructor;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public String getStartTime() {
        return startTime.toString();
    }

    public String getEndTime() {
        return endTime.toString();
    }

    public String[] getCourseDays() {
        return Arrays.toString(courseDays);
    }

    public int getQuota() {
        return quota;
    }

    public void setQuota(int amount) {
        this.quota += amount;
        this.instructor.setRemainingQuota();
    }

    public void decreaseQuota(int amount) {
        this.quota -= amount;
        this.instructor.setRemainingQuota();
    }

    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }
}

 class Classroom {
    private final String id;
    private final int capacity;
    private final String floor;
    private final String block;

    public Classroom(String id, int capacity, String floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getFloor() {
        return floor;
    }

    public String getBlock() {
        return block;
    }
}

 class Instructor {
    private final String name;
    private final String surname;
    private final String title;
    private final String specialty;

    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getTitle() {
        return title;
    }

    public String getSpecialty() {
        return specialty;
    }

    public int getTotalEnrolledStudents() {
        int count = 0;
        for (Course course : getCourses()) {
            count += course.getEnrollmentCount();
        }
        return count;
    }

    public void setTotalEnrolledStudents(int total) {
        this.totalEnrolledStudents = total;
    }

    public int getRemainingQuota() {
        return this.remainingQuota;
    }

    public void setRemainingQuota(int remaining) {
        this.remainingQuota = remaining;
    }
}

 class Student {
    private final String enrolledIn;
    private final String dropped;
    private final String name;
    private final String surname;

    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrolledIn = "";
        this.dropped = "";
    }

    public void enrollIn(String course) {
        this.enrolledIn = course;
        addEnrollment(new Enrollment(this, course));
    }

    public void drop(String course) {
        this.dropped = course;
        removeEnrollment(new Enrollment(null, null));
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }
}

 class Enrollment {
    private final Student student;
    private final Course course;
    private double grade;

    public Enrollment(double grade, Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course.getCourse() {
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
2025-06-29 03:17:54
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample9\src\FJC.java:60: 错误: 需要')'
            if (Arrays.equals(course.getCourseDays(), day.split(" ")) {
                                                                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample9\src\FJC.java:277: 错误: 需要<标识符>
    public Course.getCourse() {
                           ^
2 个错误
=== END COMPILE LOG ===*/

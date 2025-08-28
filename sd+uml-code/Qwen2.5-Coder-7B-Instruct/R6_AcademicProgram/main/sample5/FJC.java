import java.util.*;

/**
 * Represents an academic program with multiple courses.
 */
 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    public int getTotalClassroomCapacity() {
        return courses.stream()
                      .mapToInt(course -> course.getClassroom().getCapacity())
                      .sum();
    }

    public double getAverageGradeInCourse(String courseCode) {
        Optional<Course> course = courses.stream()
                                             .filter(c -> c.getCode().equals(courseCode))
                                             .findFirst();
        if (course.isPresent()) {
            List<Enrollment> enrollments = course.get().getEnrollments();
            if (!enrollments.isEmpty()) {
                return enrollments.stream()
                                  .mapToDouble(Enrollment::getGrade)
                                  .average()
                                  .orElse(0.0);
            }
        }
        return 0.0;
    }

    public int getCourseCountOnDay(String day) {
        return (int) courses.stream()
                              .filter(course -> Arrays.asList(course.getCourseDays()).contains(day))
                              .count();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }
}

/**
 * Represents a course with details and enrollments.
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

    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public List<Enrollment> getEnrollments() {
        return new ArrayList<>(enrollments);
    }

    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }
}

/**
 * Represents a classroom with capacity and location details.
 */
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

/**
 * Represents an instructor with a specialty and courses they teach.
 */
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

    public int getTotalEnrolledStudents() {
        return courses.stream()
                      .mapToInt(course -> course.getEnrollments().size())
                      .sum();
    }

    public int getRemainingQuota() {
        return courses.stream()
                      .mapToInt(course -> course.getQuota() - course.getEnrollments().size())
                      .sum();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }
}

/**
 * Represents a student with enrolled courses.
 */
 class Student {
    private List<Enrollment> enrollments;

    public Student() {
        this.enrollments = new ArrayList<>();
    }

    public void enrollInCourse(Course course) {
        Enrollment enrollment = new Enrollment(this, course);
        course.addEnrollment(enrollment);
        enrollments.add(enrollment);
    }

    public void dropCourse(Course course) {
        Enrollment enrollment = enrollments.stream()
                                             .filter(e -> e.getCourse().equals(course))
                                             .findFirst()
                                             .orElse(null);
        if (enrollment != null) {
            course.getEnrollments().remove(enrollment);
            enrollments.remove(enrollment);
        }
    }

    public List<Enrollment> getEnrollments() {
        return new ArrayList<>(enrollments);
    }
}

/**
 * Represents an enrollment of a student in a course with a grade.
 */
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

    public Course getCourse() {
        return course;
    }
}
/*=== COMPILE LOG ===
2025-06-28 22:14:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:37: 错误: 找不到符号
                              .filter(course -> Arrays.asList(course.getCourseDays()).contains(day))
                                                                    ^
  符号:   方法 getCourseDays()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R6_AcademicProgram_sample5\src\FJC.java:172: 错误: 找不到符号
                      .mapToInt(course -> course.getQuota() - course.getEnrollments().size())
                                                ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
2 个错误
=== END COMPILE LOG ===*/

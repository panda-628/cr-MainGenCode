import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    /**
     * Calculate the total capacity of all classrooms used in the Academic Program.
     * @return The total capacity as an integer.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            if (course.getClassroom() != null) {
                totalCapacity += course.getClassroom().getCapacity();
            }
        }
        return totalCapacity;
    }

    /**
     * Calculate the average grade of students enrolled in a specific Course within the Academic Program.
     * @param courseCode The code of the course to calculate the average grade for.
     * @return The average grade as a double.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                List<Enrollment> enrollments = course.getEnrollments();
                double totalGrades = 0.0;
                for (Enrollment enrollment : enrollments) {
                    totalGrades += enrollment.getGrade();
                }
                return enrollments.isEmpty() ? 0.0 : totalGrades / enrollments.size();
            }
        }
        return 0.0;
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The specific day to check for courses.
     * @return The number of courses on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equalsIgnoreCase(day)) {
                    count++;
                }
            }
        }
        return count;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public List<Course> getCourses() {
        return courses;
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
    private List<Enrollment> enrollments;

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays,
                  int quota, int weeklyHours, Classroom classroom) {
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
        if (this.quota - amount >= 0) {
            this.quota -= amount;
        }
    }

    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public String getCode() {
        return code;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void addEnrollment(Enrollment enrollment) {
        this.enrollments.add(enrollment);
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

    public int getCapacity() {
        return capacity;
    }

    public String getId() {
        return id;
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
     * Determine the total number of students enrolled in all courses of this instructor.
     * @return The total number of enrolled students as an integer.
     */
    public int getTotalEnrolledStudents() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrollments().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses of this instructor.
     * @return The total remaining quota as an integer.
     */
    public int getRemainingQuota() {
        int totalRemaining = 0;
        for (Course course : courses) {
            totalRemaining += (course.getQuota() - course.getEnrollments().size());
        }
        return totalRemaining;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
        course.addInstructor(this);
    }
}

class Student {
    private String name;
    private List<Enrollment> enrollments;

    public Student(String name) {
        this.name = name;
        this.enrollments = new ArrayList<>();
    }

    public void enrollInCourse(Course course) {
        if (course.getEnrollments().size() < course.getQuota()) {
            Enrollment enrollment = new Enrollment(this, course);
            enrollments.add(enrollment);
            course.addEnrollment(enrollment);
        }
    }

    public void dropCourse(Course course) {
        for (Enrollment enrollment : new ArrayList<>(enrollments)) {
            if (enrollment.getCourse().equals(course)) {
                enrollments.remove(enrollment);
                course.getEnrollments().remove(enrollment);
            }
        }
    }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = 0.0; // Default grade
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
2025-06-30 16:27:53
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample10\src\FJC.java:53: 错误: 找不到符号
            for (String courseDay : course.getCourseDays()) {
                                          ^
  符号:   方法 getCourseDays()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample10\src\FJC.java:207: 错误: 找不到符号
        if (course.getEnrollments().size() < course.getQuota()) {
                                                   ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample10\src\FJC.java:186: 错误: 找不到符号
            totalRemaining += (course.getQuota() - course.getEnrollments().size());
                                     ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample10\src\FJC.java:193: 错误: 找不到符号
        course.addInstructor(this);
              ^
  符号:   方法 addInstructor(Instructor)
  位置: 类型为Course的变量 course
4 个错误
=== END COMPILE LOG ===*/

package {{ Package }};

import java.util.ArrayList;
import java.util.List;

/**
 * Represents an academic program with courses, classrooms, and related functionality.
 */
 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram(List<Course> courses) {
        this.courses = courses;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public int getTotalClassroomCapacity() {
        int sum = 0;
        for (Course course : courses) {
            sum += course.classroom.capacity;
        }
        return sum;
    }

    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.courseDays.contains(day)) {
                count++;
            }
        }
        return count;
    }

    public double getAverageGradeInCourse(String courseId) {
        List<Enrollment> enrollments = getEnrollments();
        double sum = 0;
        int count = 0;
        for (Enrollment e : enrollments) {
            if (e.course.code.equals(courseId)) {
                sum += e.grade;
                count++;
            }
        }
        return count == 0 ? 0 : sum / count;
    }
}

/**
 * Represents a course with specific details and methods to adjust its quota and hours.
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

    public Course(CourseData courseData) {
        this.name = courseData.name;
        this.code = courseData.code;
        this.startTime = courseData.startTime;
        this.endTime = courseData.endTime;
        this.courseDays = courseData.courseDays;
        this.quota = courseData.quota;
        this.weeklyHours = courseData.weeklyHours;
        this.classroom = new Classroom(courseData id);
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public Classroom getClassroom() {
        return classroom;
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
}

/**
 * Represents a classroom with specific attributes and methods.
 */
 class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    public Classroom(String id) {
        this.id = id;
        this.capacity = 0;
        this.floor = "";
        this.block = "";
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

/**
 * Represents an instructor with their courses and methods to manage student enrollment.
 */
 class Instructor {
    private List<Course> courses;

    public Instructor(List<Course> courses) {
        this.courses = courses;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public int getTotalEnrolledStudents() {
        int sum = 0;
        for (Course course : courses) {
            sum += course.getEnrolledStudents();
        }
        return sum;
    }

    public int getRemainingQuota() {
        int sum = 0;
        for (Course course : courses) {
            sum += course.quota - course.getEnrolledStudents();
        }
        return sum;
    }
}

/**
 * Represents a student with their enrolled courses and grades.
 */
 class Student {
    private List<Enrollment> enrollments;

    public Student() {
        this.enrollments = new ArrayList<>();
    }

    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public void removeEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
}

/**
 * Represents an enrollment of a student in a course with a specific grade.
 */
 class Enrollment {
    private Student student;
    private Course course;
    private double grade;

    public Enrollment(Student student, Course course, double grade) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:1: 错误: 需要<标识符>
package {{ Package }};
       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:77: 错误: 需要')'或','
        this.classroom = new Classroom(courseData id);
                                                 ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:77: 错误: 不是语句
        this.classroom = new Classroom(courseData id);
                                                  ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample2\src\FJC.java:77: 错误: 需要';'
        this.classroom = new Classroom(courseData id);
                                                    ^
4 个错误
=== END COMPILE LOG ===*/

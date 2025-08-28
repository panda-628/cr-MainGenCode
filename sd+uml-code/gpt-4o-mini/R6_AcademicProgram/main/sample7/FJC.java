import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculate the total capacity of all classrooms used in this Academic Program.
     * @return Total capacity of classrooms.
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
     * Calculate the average grade of students enrolled in a specific Course within this Academic Program.
     * @param courseCode The code of the course to evaluate.
     * @return Average grade of students in the specified course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        double totalGrades = 0;
        int count = 0;
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                for (Enrollment enrollment : course.getEnrollments()) {
                    totalGrades += enrollment.getGrade();
                    count++;
                }
            }
        }
        return (count > 0) ? (totalGrades / count) : 0.0;
    }

    /**
     * Find the total number of courses in this Academic Program taught on a given day.
     * @param day The day of the week to check.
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

    public void addCourse(Course course) {
        courses.add(course);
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
    private List<Enrollment> enrollments = new ArrayList<>();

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

    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        this.quota = Math.max(0, this.quota - amount);
    }

    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    public String getCode() {
        return code;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void enrollStudent(Student student, double grade) {
        if (quota > 0) {
            Enrollment enrollment = new Enrollment(grade, student, this);
            enrollments.add(enrollment);
            student.getEnrollments().add(enrollment);
            decreaseQuotaBy(1);
        }
    }

    public void dropStudent(Student student) {
        enrollments.removeIf(enrollment -> enrollment.getStudent().equals(student));
        student.getEnrollments().removeIf(enrollment -> enrollment.getCourse().equals(this));
        increaseQuotaBy(1);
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
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    public int getTotalEnrolledStudents() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrollments().size();
        }
        return totalStudents;
    }

    public int getRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += course.getQuota();
        }
        return remainingQuota;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

class Student {
    private List<Enrollment> enrollments = new ArrayList<>();

    public void enrollInCourse(Course course) {
        course.enrollStudent(this, 0.0); // Default grade as 0.0
    }

    public void dropCourse(Course course) {
        course.dropStudent(this);
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(double grade, Student student, Course course) {
        this.grade = grade;
        this.student = student;
        this.course = course;
    }

    public double getGrade() {
        return grade;
    }

    public Student getStudent() {
        return student;
    }

    public Course getCourse() {
        return course;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:27:59
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample7\src\FJC.java:51: 错误: 找不到符号
            for (String courseDay : course.getCourseDays()) {
                                          ^
  符号:   方法 getCourseDays()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample7\src\FJC.java:191: 错误: 找不到符号
            remainingQuota += course.getQuota();
                                    ^
  符号:   方法 getQuota()
  位置: 类型为Course的变量 course
2 个错误
=== END COMPILE LOG ===*/

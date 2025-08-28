import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
        course.setAcademicProgram(this); // maintain bidirectional relationship
    }

    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            if (course.getClassroom() != null) {
                totalCapacity += course.getClassroom().getCapacity();
            }
        }
        return totalCapacity;
    }

    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                return course.calculateAverageGrade();
            }
        }
        return 0.0;
    }

    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equalsIgnoreCase(day)) {
                    count++;
                    break; // no need to check other days for this course
                }
            }
        }
        return count;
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

    // Getters and Setters
    public String getName() { return name; }
    public String getCode() { return code; }
    public Date getStartTime() { return startTime; }
    public Date getEndTime() { return endTime; }
    public String[] getCourseDays() { return courseDays; }
    public int getQuota() { return quota; }
    public int getWeeklyHours() { return weeklyHours; }
    public Classroom getClassroom() { return classroom; }
    public void setAcademicProgram(AcademicProgram program) { /* implementation */ }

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

    public void enrollStudent(Student student, double grade) {
        if (enrollments.size() < quota) {
            Enrollment enrollment = new Enrollment(grade, student, this);
            enrollments.add(enrollment);
        }
    }

    public double calculateAverageGrade() {
        double total = 0.0;
        for (Enrollment enrollment : enrollments) {
            total += enrollment.getGrade();
        }
        return enrollments.isEmpty() ? 0.0 : total / enrollments.size();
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

    // Getters and Setters
    public String getId() { return id; }
    public int getCapacity() { return capacity; }
    public String getFloor() { return floor; }
    public String getBlock() { return block; }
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

    public void addCourse(Course course) {
        courses.add(course);
        // course.setInstructor(this); // Uncomment if Course has an instructor relationship
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        // course.setInstructor(null); // Uncomment if Course has an instructor relationship
    }

    public int getTotalEnrolledStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrollments().size();
        }
        return total;
    }

    public int getRemainingQuota() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += (course.getQuota() - course.getEnrollments().size());
        }
        return remaining;
    }
}

class Student {
    private String name;
    private String surname;

    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    public void enrollInCourse(Course course, double grade) {
        course.enrollStudent(this, grade);
    }

    public void dropCourse(Course course) {
        // Implement drop logic if necessary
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
}
/*=== COMPILE LOG ===
2025-06-30 16:27:47
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample8\src\FJC.java:170: 错误: 找不到符号
            total += course.getEnrollments().size();
                           ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_140056_gpt-4o-mini\R6_AcademicProgram_sample8\src\FJC.java:178: 错误: 找不到符号
            remaining += (course.getQuota() - course.getEnrollments().size());
                                                    ^
  符号:   方法 getEnrollments()
  位置: 类型为Course的变量 course
2 个错误
=== END COMPILE LOG ===*/

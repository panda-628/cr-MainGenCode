package academic_program;

import java.util.ArrayList;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram(List<Course> courses) {
        this.courses = courses;
    }

    // Getters and Setters
    public Course[] getCourses() {
        return courses.toArray(new Course[0]);
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    // Computational Methods
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            total += classroom.capacity;
            // Ensure the classroom exists
            if (course.getClassroom() == null) {
                throw new IllegalStateException("Course does not have a classroom assigned");
            }
        }
        return total;
    }

    public double getAverageGradeInCourse(String courseCode) {
        Course course = findCourseByCode(courseCode);
        if (course == null) {
            throw new IllegalArgumentException("Course not found");
        }
        List<Enrollment> enrollments = course.getEnrolledStudents();
        int totalGrade = 0;
        int studentCount = 0;
        for (Enrollment enrollment : enrollments) {
            totalGrade += enrollment.getGrade();
            studentCount++;
        }
        if (studentCount == 0) {
            return 0.0;
        }
        return (double) totalGrade / studentCount;
    }

    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (containsDay(course, day)) {
                count++;
            }
        }
        return count;
    }

    private boolean containsDay(Course course, String day) {
        return course.courseDays != null && course.courseDays.length > 0 &&
               Arrays.asList(course.courseDays).contains(day);
    }

    public int getTotalEnrolledStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrolledStudents().size();
        }
        return total;
    }

    public int getRemainingQuota() {
        int total = 0;
        for (Course course : courses) {
            total += course.getQuota() - course.getEnrolledStudents().size();
        }
        return total;
    }
}

class Course {
    private String name;
    private String code;
    private Date startTime;
    private Date endTime;
    private String[] courseDays;
    private Classroom classroom;
    private int quota;
    private int weeklyHours;
    private List<Enrollment> enrolledStudents;

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, Classroom classroom, int quota, int weeklyHours) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = courseDays;
        this.classroom = classroom;
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.enrolledStudents = new ArrayList<>();
    }

    // Getters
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
        return courseDays;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public int getQuota() {
        return quota;
    }

    public int getWeeklyHours() {
        return weeklyHours;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public void setCourseDays(String[] courseDays) {
        this.courseDays = courseDays;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public void setWeeklyHours(int weeklyHours) {
        this.weeklyHours = weeklyHours;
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

    public void setId(String id) {
        this.id = id;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setFloor(String floor) {
        this.floor = floor;
    }

    public void setBlock(String block) {
        this.block = block;
    }
}

class Instructor {
    private List<Course> courses;

    public Instructor(List<Course> courses) {
        this.courses = courses;
    }

    // Getters and Setters
    public Course[] getCourses() {
        return courses.toArray(new Course[0]);
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    // Computational Methods
    public int getTotalEnrolledStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrolledStudents().size();
        }
        return total;
    }

    public int getRemainingQuota() {
        int total = 0;
        for (Course course : courses) {
            total += course.getQuota() - course.getEnrolledStudents().size();
        }
        return total;
    }
}

class Student {
    private String id;

    public Student(String id) {
        this.id = id;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}

class Enrollment {
    private Student student;
    private Course course;
    private double grade;

    public Enrollment(double grade, Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    // Getters and Setters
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
2025-06-29 03:17:58
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample3\src\FJC.java:309: 错误: 需要<标识符>
    public Course.getCourse() {
                           ^
1 个错误
=== END COMPILE LOG ===*/

import java.util.ArrayList;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram(List<Course> courses) {
        this.courses = courses;
    }

    public List getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            total += course.getClassroom().capacity;
        }
        return total;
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
}

 class Course {
    private String name;
    private String code;
    private Date startTime;
    private Date endTime;
    private String[] courseDays;
    private int quota;
    private integer weeklyHours;
    private Classroom classroom;
    private Instructor instructor;

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, integer weeklyHours, Classroom classroom, Instructor instructor) {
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

    public String getName() { return name; }
    public String getCode() { return code; }
    public Date getStartTime() { return startTime; }
    public Date getEndTime() { return endTime; }
    public String[] getCourseDays() { return courseDays; }
    public int getQuota() { return quota; }
    public integer getWeeklyHours() { return weeklyHours; }
    public Classroom getClassroom() { return classroom; }
    public Instructor getInstructor() { return instructor; }

    public void increaseQuotaBy(int amount) { this.quota += amount; }
    public void decreaseQuotaBy(int amount) { this.quota -= amount; }

    public int getRemainingQuota() {
        return instructor.getRemainingQuota();
    }
}

 class Classroom {
    private String id;
    private String capacity;
    private Floor floor;
    private Block block;

    public Classroom(String id, String capacity, String floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    public String getId() { return id; }
    public String getCapacity() { return capacity; }
    public String getFloor() { return floor; }
    public String getBlock() { return block; }
}

 class Instructor {
    private String name;
    private String surname;
    private Title title;
    private Specialty specialty;

    public Instructor(String name, String surname, Title title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    public String getName() { return name; }
    public String getSurname() { return surname; }
    public Title getTitle() { return title; }
    public String getSpecialty() { return specialty; }

    public void getTotalEnrolledStudents() {
        int total = 0;
        List<Course> courses = getCourses_taught_by(this);
        for (Course course : courses) {
            total += course.getEnrolledStudents().size();
        }
        return total;
    }

    public int getRemainingQuota() {
        int total = 0;
        List<Course> courses = getCourses_taught_by(this);
        for (Course course : courses) {
            total += course.getRemainingQuota();
        }
        return total;
    }
}

 class Student {
    private String id;
    private String name;
    private String enrollmentDate;

    public Student(String id, String name, String enrollmentDate) {
        this.id = id;
        this.name = name;
        this.enrollmentDate = enrollmentDate;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEnrollmentDate() { return enrollmentDate; }
}

 class Enrollment {
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    public void studentEnroll(Student student) { this.student = student; }
    public void dropCourse(Course course) { this.course = null; }
}

 class Title {
    private String title;

    public Title(String title) { this.title = title; }
    public String getTitle() { return title; }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:46
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:45: 错误: 找不到符号
    private Date startTime;
            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:46: 错误: 找不到符号
    private Date endTime;
            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:49: 错误: 找不到符号
    private integer weeklyHours;
            ^
  符号:   类 integer
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:53: 错误: 找不到符号
    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, integer weeklyHours, Classroom classroom, Instructor instructor) {
                                            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:53: 错误: 找不到符号
    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, integer weeklyHours, Classroom classroom, Instructor instructor) {
                                                            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:53: 错误: 找不到符号
    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, integer weeklyHours, Classroom classroom, Instructor instructor) {
                                                                                                          ^
  符号:   类 integer
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:67: 错误: 找不到符号
    public Date getStartTime() { return startTime; }
           ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:68: 错误: 找不到符号
    public Date getEndTime() { return endTime; }
           ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:71: 错误: 找不到符号
    public integer getWeeklyHours() { return weeklyHours; }
           ^
  符号:   类 integer
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:106: 错误: 找不到符号
    private Specialty specialty;
            ^
  符号:   类 Specialty
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:86: 错误: 找不到符号
    private Floor floor;
            ^
  符号:   类 Floor
  位置: 类 Classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:87: 错误: 找不到符号
    private Block block;
            ^
  符号:   类 Block
  位置: 类 Classroom
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:26: 错误: capacity 在 Classroom 中是 private 访问控制
            total += course.getClassroom().capacity;
                                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:34: 错误: courseDays 在 Course 中是 private 访问控制
            if (course.courseDays.contains(day)) {
                      ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:34: 错误: 找不到符号
            if (course.courseDays.contains(day)) {
                                 ^
  符号:   方法 contains(String)
  位置: 类型为String[]的变量 courseDays
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:122: 错误: 找不到符号
        List<Course> courses = getCourses_taught_by(this);
                               ^
  符号:   方法 getCourses_taught_by(Instructor)
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:124: 错误: 找不到符号
            total += course.getEnrolledStudents().size();
                           ^
  符号:   方法 getEnrolledStudents()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:126: 错误: 不兼容的类型: 意外的返回值
        return total;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample10\src\FJC.java:131: 错误: 找不到符号
        List<Course> courses = getCourses_taught_by(this);
                               ^
  符号:   方法 getCourses_taught_by(Instructor)
  位置: 类 Instructor
19 个错误
=== END COMPILE LOG ===*/

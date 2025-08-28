import java.util.ArrayList;
import java.util.List;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    public University(List<Student> students, List<Course> courses, Date openingDate) {
        this.students = students;
        this.courses = courses;
        this.openingDate = openingDate;
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public Date getOpeningDate() {
        return openingDate;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
    }
}

 class Student {
    private int enrolledCourseCount;
    private List<Course> courses;

    public Student(int enrolledCourseCount, List<Course> courses) {
        this.enrolledCourseCount = enrolledCourseCount;
        this.courses = courses;
    }

    public int getEnrolledCourseCount() {
        return enrolledCourseCount;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setEnrolledCourseCount(int count) {
        this.enrolledCourseCount = count;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

 class Course {
    private String name;
    private String type;
    private Date openingDate;

    public Course(String name, String type, Date openingDate) {
        this.name = name;
        this.type = type;
        this.openingDate = openingDate;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public Date getOpeningDate() {
        return openingDate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Course)) return false;
        Course other = (Course) obj;
        return name.equals(other.name) && type.equals(other.type);
    }

    @Override    public int hashCode() {
        return name.hashCode() * 31 + type.hashCode();
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:19:56
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:7: 错误: 找不到符号
    private Date openingDate;
            ^
  符号:   类 Date
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:9: 错误: 找不到符号
    public University(List<Student> students, List<Course> courses, Date openingDate) {
                                                                    ^
  符号:   类 Date
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:23: 错误: 找不到符号
    public Date getOpeningDate() {
           ^
  符号:   类 Date
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:35: 错误: 找不到符号
    public void setOpeningDate(Date openingDate) {
                               ^
  符号:   类 Date
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:69: 错误: 找不到符号
    private Date openingDate;
            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:71: 错误: 找不到符号
    public Course(String name, String type, Date openingDate) {
                                            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:85: 错误: 找不到符号
    public Date getOpeningDate() {
           ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:97: 错误: 找不到符号
    public void setOpeningDate(Date openingDate) {
                               ^
  符号:   类 Date
  位置: 类 Course
8 个错误
=== END COMPILE LOG ===*/

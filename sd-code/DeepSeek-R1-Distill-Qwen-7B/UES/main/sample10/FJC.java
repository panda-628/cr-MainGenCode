package university_management;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;

 class Student {
    private String name;
    private String id;
    private boolean isFullTime;
    private Set<Course> enrolledCourses;
    private Date openingDate;

public Student() {
        this.enrolledCourses = new HashSet<>();
    }
    public Student(String name, String id, boolean isFullTime, Date openingDate) {
        this.name = name;
        this.id = id;
        this.isFullTime = isFullTime;
        this.openingDate = openingDate;
        this.enrolledCourses = new HashSet<>();
    }

    @Override
    public String toString() {
        return "Student(" + name + ", " + id + ", " + (isFullTime ? "Full-time" : "Part-time") + ")";
    }
}

 class Course {
    private String name;
    private String type;
    private String description;
    private Set<Student> enrolledStudents;
    private boolean exists;

public Course() {
        this.enrolledStudents = new ArrayList<>();
        this.exists = false;
    }
    public Course(String name, String type, String description) {
        this.name = name;
        this.type = type;
        this.description = description;
        this.enrolledStudents = new ArrayList<>();
        this.exists = false;
    }

    @Override
    public String toString() {
        return "Course(" + name + ", " + type + ")";
    }

    public boolean equals(Course other) {
        if (this == other) return true;
        if (!(other instanceof Course)) return false;
        Course otherCourse = (Course) other;
        return name.equals(otherCourse.name) && type.equals(otherCourse.type) && description.equals(otherCourse.description);
    }

    public int hashCode() {
        return name.hashCode() ^ (type.hashCode() << 1) ^ (description.hashCode() << 2);
    }

    public void addStudent(Student student) {
        enrolledStudents.add(student);
    }

    public boolean contains(Course course) {
        if (this == course) return true;
        return course != null && course.equals(this);
    }

    public static boolean addCourse(Course course) {
        if (!course.contains(Course.class)) {
            enrolledStudents.clear();
            return true;
        }
        return false;
    }
}

 class University {
    private static final Set<Course> ALL_COURSES = new HashSet<>();

public University() {
    }
    public static void addCourse(Course course) {
        if (!ALL_COURSES.contains(course)) {
            ALL_COURSES.add(course);
            return true;
        }
        return false;
    }

    public static boolean enrollStudent(Course course, Student student) {
        if (!student.enrolledCourses.contains(course)) {
            student.enrolledCourses.add(course);
            course.setEnrolledCount(student.isFullTime ? 1 : 0);
            return true;
        }
        return false;
    }

    public static boolean dropStudent(Course course, Student student, Date openingDate, Date dropDate) {
        if (!student.enrolledCourses.contains(course)) {
            return false;
        }
        if (!isValidDropDate(openingDate, dropDate)) {
            return false;
        }
        student.enrolledCourses.remove(course);
        course.setEnrolledCount(course.getEnrolledCount() - (student.isFullTime ? 1 : 0));
        return true;
    }

    private static boolean isValidDropDate(Date openingDate, Date dropDate) {
        if (dropDate == null || openingDate == null) {
            return false;
        }
        if (dropDate < openingDate) {
            return false;
        }
        return dropDate <= openingDate.add(Calendar.MONTH, 14);
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:10:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:14: 错误: 找不到符号
    private Date openingDate;
            ^
  符号:   类 Date
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:16: 错误: 找不到符号
    public Student(String name, String id, boolean isFullTime, Date openingDate) {
                                                               ^
  符号:   类 Date
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:99: 错误: 找不到符号
    public static boolean dropStudent(Course course, Student student, Date openingDate, Date dropDate) {
                                                                      ^
  符号:   类 Date
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:99: 错误: 找不到符号
    public static boolean dropStudent(Course course, Student student, Date openingDate, Date dropDate) {
                                                                                        ^
  符号:   类 Date
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:111: 错误: 找不到符号
    private static boolean isValidDropDate(Date openingDate, Date dropDate) {
                                           ^
  符号:   类 Date
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:111: 错误: 找不到符号
    private static boolean isValidDropDate(Date openingDate, Date dropDate) {
                                                             ^
  符号:   类 Date
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:21: 错误: 找不到符号
        this.enrolledCourses = new HashSet<>();
                                   ^
  符号:   类 HashSet
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:41: 错误: 不兼容的类型: 无法推断ArrayList<>的类型参数
        this.enrolledStudents = new ArrayList<>();
                                             ^
    原因: 不存在类型变量E的实例, 以使ArrayList<E>与Set<Student>一致
  其中, E是类型变量:
    E扩展已在类 ArrayList中声明的Object
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:71: 错误: 不兼容的类型: Class<Course>无法转换为Course
        if (!course.contains(Course.class)) {
                                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:72: 错误: 无法从静态上下文中引用非静态 变量 enrolledStudents
            enrolledStudents.clear();
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:80: 错误: 找不到符号
    private static final Set<Course> ALL_COURSES = new HashSet<>();
                                                       ^
  符号:   类 HashSet
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:85: 错误: 不兼容的类型: 意外的返回值
            return true;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:87: 错误: 不兼容的类型: 意外的返回值
        return false;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:91: 错误: enrolledCourses 在 Student 中是 private 访问控制
        if (!student.enrolledCourses.contains(course)) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:92: 错误: enrolledCourses 在 Student 中是 private 访问控制
            student.enrolledCourses.add(course);
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:93: 错误: 找不到符号
            course.setEnrolledCount(student.isFullTime ? 1 : 0);
                  ^
  符号:   方法 setEnrolledCount(int)
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:93: 错误: isFullTime 在 Student 中是 private 访问控制
            course.setEnrolledCount(student.isFullTime ? 1 : 0);
                                           ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:100: 错误: enrolledCourses 在 Student 中是 private 访问控制
        if (!student.enrolledCourses.contains(course)) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:106: 错误: enrolledCourses 在 Student 中是 private 访问控制
        student.enrolledCourses.remove(course);
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:107: 错误: 找不到符号
        course.setEnrolledCount(course.getEnrolledCount() - (student.isFullTime ? 1 : 0));
                                      ^
  符号:   方法 getEnrolledCount()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:107: 错误: isFullTime 在 Student 中是 private 访问控制
        course.setEnrolledCount(course.getEnrolledCount() - (student.isFullTime ? 1 : 0));
                                                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample10\src\FJC.java:118: 错误: 找不到符号
        return dropDate <= openingDate.add(Calendar.MONTH, 14);
                                           ^
  符号:   变量 Calendar
  位置: 类 University
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
22 个错误
=== END COMPILE LOG ===*/

import java.util.*;

 class University {
    private List<Course> courses;
    private List<Student> students;
    private String openingDate;

    public University() {
        this.openingDate = "2024-01-01";
    }

    public void addCourse(int courseId) {
        for (Course c : courses) {
            if (c.getCourseId() == courseId) {
                return;
            }
        }
        courses.add(new Course(courseId, null, null, null, null, null));
    }

    public boolean canDropCourse(int courseId, Date dropDate) {
        if (dropDate < openingDate) {
            return false;
        }
        Date lastDay = new Date(openingDate);
        lastDay.add(Calendar.DAY_OF_MONTH, 14);
        return dropDate <= lastDay;
    }

    public boolean drop(int courseId) {
        if (canDropCourse(courseId)) {
            return true;
        }
        return false;
    }

    public List<Course> identifyAvailableSeats() {
        List<Course> seats = new ArrayList<>();
        for (Course c : courses) {
            int enrolled = 0;
            for (Student s : students) {
                if (s.getEnrollments().contains(c)) {
                    enrolled++;
                    if (enrolled >= 5) {
                        break;
                    }
                }
            }
            if (enrolled < 5) {
                seats.add(c);
            }
        }
        return seats;
    }

    public int[] getStudentsInCourse(Course course) {
        int full = 0, part = 0;
        for (Student s : students) {
            if (s.getEnrollments().contains(course)) {
                if (s.getType() == StudentConstants.FULLTIME) {
                    full++;
                } else {
                    part++;
                }
            }
        }
        return new int[]{full, part};
    }

    public int[] getCoursesByType() {
        int[] res = {0, 0};
        for (Course c : courses) {
            if (c.getType() == CourseConstants.RESEARCH) {
                res[0]++;
            } else {
                res[1]++;
            }
        }
        return res;
    }
}

 class Student {
    private List<Course> enrollments;
    private String id;
    private String name;
    private StudentType type;
    private Date admissionDate;

public Student() {
        this.enrollments = new ArrayList<>();
    }
    public Student(String id, String name, StudentType type, Date admissionDate) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.admissionDate = admissionDate;
        this.enrollments = new ArrayList<>();
    }

    public void enroll(int courseId) {
        if (getEnrollments().size() >= 5) {
            return false;
        }
        StudentEnrollment enrollment = new StudentEnrollment(courseId);
        getEnrollments().add(enrollment);
        addCourseEnrollment(courseId, enrollment);
        return true;
    }

    public boolean drop(int courseId) {
        return canDropCourse(courseId);
    }

    public List<StudentEnrollment> getEnrollments() {
        return enrollments;
    }

    public StudentType getType() {
        return type;
    }
}

 class Course {
    private int courseId;
    private String name;
    private StudentType type;
    private Date validityPeriodStart;
    private Date validityPeriodEnd;

public Course() {
    }
    public Course(int courseId, String name, StudentType type, Date validityPeriodStart, Date validityPeriodEnd) {
        this.bicId = courseId;
        this.name = name;
        this.type = type;
        this.validityPeriodStart = validityPeriodStart;
        this.validityPeriodEnd = validityPeriodEnd;
    }

    public boolean addEnrollment(int courseId, Student student) {
        StudentEnrollment enrollment = new StudentEnrollment(courseId);
        student.enrollments.add(enrollment);
        addCourseEnrollment(courseId, enrollment);
        return true;
    }

    public void removeEnrollment(int courseId, Student student) {
        StudentEnrollment enrollment = student.getEnrollments().stream()
                .filter(e -> e.getCourseId() == courseId)
                .findFirst()
                .orElse(null);
        if (enrollment != null) {
            enrollment.remove();
            student.enrollments.remove(enrollment);
        }
    }
}

 enum StudentType {
    FULLTIME, PARTTIME;

    public static final String FULLTIME = "FULLTIME";
    public static final String PARTTIME = "PARTTIME";
}
/*=== COMPILE LOG ===
2025-06-29 18:10:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:112: 错误: 找不到符号
    public List<StudentEnrollment> getEnrollments() {
                ^
  符号:   类 StudentEnrollment
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:158: 错误: 已在枚举 StudentType中定义了变量 FULLTIME
    public static final String FULLTIME = "FULLTIME";
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:159: 错误: 已在枚举 StudentType中定义了变量 PARTTIME
    public static final String PARTTIME = "PARTTIME";
                               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:14: 错误: 找不到符号
            if (c.getCourseId() == courseId) {
                 ^
  符号:   方法 getCourseId()
  位置: 类型为Course的变量 c
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:18: 错误: 无法将类 Course中的构造器 Course应用到给定类型;
        courses.add(new Course(courseId, null, null, null, null, null));
                    ^
  需要: int,String,StudentType,Date,Date
  找到:    int,<空值>,<空值>,<空值>,<空值>,<空值>
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:22: 错误: 二元运算符 '<' 的操作数类型错误
        if (dropDate < openingDate) {
                     ^
  第一个类型:  Date
  第二个类型: String
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:26: 错误: 找不到符号
        lastDay.add(Calendar.DAY_OF_MONTH, 14);
               ^
  符号:   方法 add(int,int)
  位置: 类型为Date的变量 lastDay
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:27: 错误: 二元运算符 '<=' 的操作数类型错误
        return dropDate <= lastDay;
                        ^
  第一个类型:  Date
  第二个类型: Date
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:31: 错误: 无法将类 University中的方法 canDropCourse应用到给定类型;
        if (canDropCourse(courseId)) {
            ^
  需要: int,Date
  找到:    int
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:60: 错误: 找不到符号
                if (s.getType() == StudentConstants.FULLTIME) {
                                   ^
  符号:   变量 StudentConstants
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:73: 错误: 找不到符号
            if (c.getType() == CourseConstants.RESEARCH) {
                 ^
  符号:   方法 getType()
  位置: 类型为Course的变量 c
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:73: 错误: 找不到符号
            if (c.getType() == CourseConstants.RESEARCH) {
                               ^
  符号:   变量 CourseConstants
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:129: 错误: 找不到符号
        this.bicId = courseId;
            ^
  符号: 变量 bicId
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:137: 错误: 找不到符号
        StudentEnrollment enrollment = new StudentEnrollment(courseId);
        ^
  符号:   类 StudentEnrollment
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:137: 错误: 找不到符号
        StudentEnrollment enrollment = new StudentEnrollment(courseId);
                                           ^
  符号:   类 StudentEnrollment
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:138: 错误: enrollments 在 Student 中是 private 访问控制
        student.enrollments.add(enrollment);
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:144: 错误: 找不到符号
        StudentEnrollment enrollment = student.getEnrollments().stream()
        ^
  符号:   类 StudentEnrollment
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:150: 错误: enrollments 在 Student 中是 private 访问控制
            student.enrollments.remove(enrollment);
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:100: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:102: 错误: 找不到符号
        StudentEnrollment enrollment = new StudentEnrollment(courseId);
        ^
  符号:   类 StudentEnrollment
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:102: 错误: 找不到符号
        StudentEnrollment enrollment = new StudentEnrollment(courseId);
                                           ^
  符号:   类 StudentEnrollment
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:105: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java:109: 错误: 找不到符号
        return canDropCourse(courseId);
               ^
  符号:   方法 canDropCourse(int)
  位置: 类 Student
注: D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample6\src\FJC.java使用或覆盖了已过时的 API。
注: 有关详细信息, 请使用 -Xlint:deprecation 重新编译。
23 个错误
=== END COMPILE LOG ===*/

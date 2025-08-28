import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

 class University {
    private List<Student> students;
    private List<Course> courses;
    private static final int TWO_WEEKS = 14;

    public University() {
        students = new ArrayList<>();
        courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        if (course.getOpeningDate() > System.currentTimeMillis()) {
            return false;
        }
        for (Student student : students) {
            if (student.getCourses().size() >= 5) {
                return false;
            }
            student.addCourse(course);
            course.addEnrolledStudent(student);
        }
        courses.add(course);
        return true;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourseByType(String type, Course course) {
        if (course.getResearchBasedType() == type) {
            courses.add(course);
        }
    }

    public boolean isEnrolledIn(Course course) {
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                return true;
            }
        }
        return false;
    }

    public int countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : students) {
            if (student.getEnrolledType() == Student.ENROLL_TYPE_FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    public int countCoursesByType() {
        int research = 0;
        int partTime = 0;
        for (Course course : courses) {
            if (course.getResearchBasedType() == Course.RESEARCH_BASED) {
                research++;
            } else {
                partTime++;
            }
        }
        return new int[]{research, partTime};
    }

    public void dropCourse(String courseId, DateTime currentDate) {
        if (!isEnrolledIn(courseId)) {
            return false;
        }
        if (currentDate.getTime() > getOpeningDate().getTime() + TWO_WEEKS * 24 * 60 * 60 * 1000) {
            return false;
        }
        for (Student student : students) {
            if (student.getCourses().contains(courseId)) {
                student.removeCourse(courseId);
                break;
            }
        }
        return true;
    }
}

 class Student {
    private List<Course> courses;

    public Student(String name, String ID) {
        setName(name);
        setId(id);
    }

    public void enroll(Course course, DateTime currentDate) {
        if (!isEnrolledIn(course)) {
            return false;
        }
        if (currentDate.getTime() > getOpeningDate().getTime() + TWO_WEEKS * 24 * 60 * 60 * 1000) {
            return false;
        }
        courses.add(course);
        course.addEnrolledStudent(this);
        return true;
    }

    public void drop(Course course, DateTime currentDate) {
        if (!isEnrolledIn(course)) {
            return false;
        }
        if (currentDate.getTime() > getOpeningDate().getTime() + TWO_WEEKS * 24 * 60 * 60 * 1000) {
            return false;
        }
        courses.remove(course);
        course.addEnrolledStudent(this).remove(this);
        return true;
    }

    public boolean isEnrolledIn(Course course) {
        return courses.contains(course);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }
}

 class Course {
    private List<Student> enrolledStudents;

    public Course(String type) {
        setType(type);
    }

    public void addEnrolledStudent(Student student) {
        enrolledStudents.add(student);
    }

    public void removeEnrolledStudent(Student student) {
        enrolledStudents.remove(student);
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getEnrollmentType() {
        if (getType() == Course.RESEARCH_BASED) {
            return "research-based";
        } else {
            return "part-time";
        }
    }

    public static void main(String[] args) {
        // Example usage:
        // University university = new University();
        // Student student = new Student("John", "123");
        // Course course = new Course("research", new DateTime("2024-01-01T00:00:00"));
        // university.addCourse(course);
        // student.enroll(course, new DateTime("2024-01-01T00:00:00"));
        // boolean canEnroll = university.addCourse(course); // Should return false
        // university.dropCourse(course.getId(), new DateTime("2024-01-01T00:00:00")); // Should return true
        // int[] counts = university.countStudentsByType(course); // Should return [1, 0]
        // int[] courseCounts = university.countCoursesByType(); // Should return [1, 0]
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:20:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:86: 错误: 找不到符号
    public void dropCourse(String courseId, DateTime currentDate) {
                                            ^
  符号:   类 DateTime
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:111: 错误: 找不到符号
    public void enroll(Course course, DateTime currentDate) {
                                      ^
  符号:   类 DateTime
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:123: 错误: 找不到符号
    public void drop(Course course, DateTime currentDate) {
                                    ^
  符号:   类 DateTime
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:17: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:19: 错误: 找不到符号
        if (course.getOpeningDate() > System.currentTimeMillis()) {
                  ^
  符号:   方法 getOpeningDate()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:20: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:23: 错误: 找不到符号
            if (student.getCourses().size() >= 5) {
                       ^
  符号:   方法 getCourses()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:24: 错误: 不兼容的类型: 意外的返回值
                return false;
                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:26: 错误: 找不到符号
            student.addCourse(course);
                   ^
  符号:   方法 addCourse(Course)
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:30: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:46: 错误: 找不到符号
        if (course.getResearchBasedType() == type) {
                  ^
  符号:   方法 getResearchBasedType()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:53: 错误: 找不到符号
            if (student.getCourses().contains(course)) {
                       ^
  符号:   方法 getCourses()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:64: 错误: 找不到符号
            if (student.getEnrolledType() == Student.ENROLL_TYPE_FULL_TIME) {
                       ^
  符号:   方法 getEnrolledType()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:64: 错误: 找不到符号
            if (student.getEnrolledType() == Student.ENROLL_TYPE_FULL_TIME) {
                                                    ^
  符号:   变量 ENROLL_TYPE_FULL_TIME
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:70: 错误: 不兼容的类型: int[]无法转换为int
        return new int[]{fullTime, partTime};
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:77: 错误: 找不到符号
            if (course.getResearchBasedType() == Course.RESEARCH_BASED) {
                      ^
  符号:   方法 getResearchBasedType()
  位置: 类型为Course的变量 course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:77: 错误: 找不到符号
            if (course.getResearchBasedType() == Course.RESEARCH_BASED) {
                                                       ^
  符号:   变量 RESEARCH_BASED
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:83: 错误: 不兼容的类型: int[]无法转换为int
        return new int[]{research, partTime};
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:87: 错误: 不兼容的类型: String无法转换为Course
        if (!isEnrolledIn(courseId)) {
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:88: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:90: 错误: 找不到符号
        if (currentDate.getTime() > getOpeningDate().getTime() + TWO_WEEKS * 24 * 60 * 60 * 1000) {
                                    ^
  符号:   方法 getOpeningDate()
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:91: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:94: 错误: 找不到符号
            if (student.getCourses().contains(courseId)) {
                       ^
  符号:   方法 getCourses()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:95: 错误: 找不到符号
                student.removeCourse(courseId);
                       ^
  符号:   方法 removeCourse(String)
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:99: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:108: 错误: 找不到符号
        setId(id);
              ^
  符号:   变量 id
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:113: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:115: 错误: 找不到符号
        if (currentDate.getTime() > getOpeningDate().getTime() + TWO_WEEKS * 24 * 60 * 60 * 1000) {
                                    ^
  符号:   方法 getOpeningDate()
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:115: 错误: 找不到符号
        if (currentDate.getTime() > getOpeningDate().getTime() + TWO_WEEKS * 24 * 60 * 60 * 1000) {
                                                                 ^
  符号:   变量 TWO_WEEKS
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:116: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:120: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:125: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:127: 错误: 找不到符号
        if (currentDate.getTime() > getOpeningDate().getTime() + TWO_WEEKS * 24 * 60 * 60 * 1000) {
                                    ^
  符号:   方法 getOpeningDate()
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:127: 错误: 找不到符号
        if (currentDate.getTime() > getOpeningDate().getTime() + TWO_WEEKS * 24 * 60 * 60 * 1000) {
                                                                 ^
  符号:   变量 TWO_WEEKS
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:128: 错误: 不兼容的类型: 意外的返回值
            return false;
                   ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:131: 错误: 无法取消引用void
        course.addEnrolledStudent(this).remove(this);
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:132: 错误: 不兼容的类型: 意外的返回值
        return true;
               ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:140: 错误: 找不到符号
        this.name = name;
            ^
  符号: 变量 name
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:144: 错误: 找不到符号
        this.id = id;
            ^
  符号: 变量 id
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:148: 错误: 找不到符号
        return name;
               ^
  符号:   变量 name
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:152: 错误: 找不到符号
        return id;
               ^
  符号:   变量 id
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:172: 错误: 找不到符号
        return type;
               ^
  符号:   变量 type
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:176: 错误: 找不到符号
        this.type = type;
            ^
  符号: 变量 type
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:180: 错误: 找不到符号
        if (getType() == Course.RESEARCH_BASED) {
                               ^
  符号:   变量 RESEARCH_BASED
  位置: 类 Course
注: 某些消息已经过简化; 请使用 -Xdiags:verbose 重新编译以获得完整输出
44 个错误
=== END COMPILE LOG ===*/

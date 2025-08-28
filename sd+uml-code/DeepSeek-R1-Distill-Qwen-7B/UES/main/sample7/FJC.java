import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private LocalDate openingDate;

    public University(List<Student> students, List<Course> courses, LocalDate openingDate) {
        this.students = students;
        this.courses = courses;
        this.openingDate = openingDate;
    }

    public void addCourse(Course course) {
        for (Course existingCourse : courses) {
            if (existingCourse == course) {
                return;
            }
        }
        courses.add(course);
    }

    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course) && student.getType() == StudentType.PART_TIME) {
                partTime++;
            } else if (student.getCourses().contains(course) && student.getType() == StudentType_FULL_TIME) {
                fullTime++;
            }
        }
        return new Pair<>(fullTime, partTime);
    }

    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new Pair<>(research, project);
    }

    public void enroll(Student student, Course course, Date currentDate) {
        if (student.getCourses().size() >= 5) {
            return;
        }
        student.getCourses().add(course);
        addCourse(course);
    }

    public void drop(Student student, Course course, Date currentDate) {
        LocalDate opening = openingDate;
        LocalDate current = currentDate;
        LocalDate start = opening;
        LocalDate end = start.addDays(14);
        if (current <= end) {
            student.getCourses().remove(course);
            for (Course existingCourse : courses) {
                if (existingCourse == course) {
                    courses.remove(existingCourse);
                    break;
                }
            }
        }
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    private static class Pair<T1, T2> {
        T1 first;
        T2 second;

        public Pair(T1 first, T2 second) {
            this.first = first;
            this.second = second;
        }

        public T1 getFirst() {
            return first;
        }

        public T2 getSecond() {
            return second;
        }
    }
}

 class Student {
    private Set<Course> courses;
    private Set<String> ids;
    private String name;
    private String id;
    private StudentType type;

    public Student(String name, String id, StudentType type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.courses = new ArrayList<>();
        this.ids.add(id);
    }

    public void enroll(Course course, Date currentDate) {
        if (courses.size() >= 5) {
            return;
        }
        courses.add(course);
        addCourse(course);
    }

    public void drop(Course course, Date currentDate) {
        LocalDate opening = getOpeningDate();
        LocalDate current = currentDate;
        LocalDate start = opening;
        LocalDate end = start.addDays(14);
        if (current <= end) {
            courses.remove(course);
            for (Course existingCourse : courses) {
                if (existingCourse == course) {
                    courses.remove(existingCourse);
                    break;
                }
            }
        }
    }

    public void setType(StudentType type) {
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
        ids.add(id);
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    private static class Pair<T1, T2> {
        T1 first;
        T2 second;

        public Pair(T1 first, T2 second) {
            this.first = first;
            this.second = second;
        }

        public T1 getFirst() {
            return first;
        }

        public T2 getSecond() {
            return second;
        }
    }
}

 class Course {
    private String name;
    private CourseType type;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CourseType getType() {
        return type;
    }

    public void setType(CourseType type) {
        this.type = type;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:20:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:51: 错误: 找不到符号
    public void enroll(Student student, Course course, Date currentDate) {
                                                       ^
  符号:   类 Date
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:59: 错误: 找不到符号
    public void drop(Student student, Course course, Date currentDate) {
                                                     ^
  符号:   类 Date
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:187: 错误: 找不到符号
    private CourseType type;
            ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:189: 错误: 找不到符号
    public Course(String name, CourseType type) {
                               ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:202: 错误: 找不到符号
    public CourseType getType() {
           ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:206: 错误: 找不到符号
    public void setType(CourseType type) {
                        ^
  符号:   类 CourseType
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:107: 错误: 找不到符号
    private Set<Course> courses;
            ^
  符号:   类 Set
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:108: 错误: 找不到符号
    private Set<String> ids;
            ^
  符号:   类 Set
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:111: 错误: 找不到符号
    private StudentType type;
            ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:113: 错误: 找不到符号
    public Student(String name, String id, StudentType type) {
                                           ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:121: 错误: 找不到符号
    public void enroll(Course course, Date currentDate) {
                                      ^
  符号:   类 Date
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:129: 错误: 找不到符号
    public void drop(Course course, Date currentDate) {
                                    ^
  符号:   类 Date
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:145: 错误: 找不到符号
    public void setType(StudentType type) {
                        ^
  符号:   类 StudentType
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:29: 错误: 找不到符号
            if (student.getCourses().contains(course) && student.getType() == StudentType.PART_TIME) {
                                                                ^
  符号:   方法 getType()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:29: 错误: 找不到符号
            if (student.getCourses().contains(course) && student.getType() == StudentType.PART_TIME) {
                                                                              ^
  符号:   变量 StudentType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:31: 错误: 找不到符号
            } else if (student.getCourses().contains(course) && student.getType() == StudentType_FULL_TIME) {
                                                                       ^
  符号:   方法 getType()
  位置: 类型为Student的变量 student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:31: 错误: 找不到符号
            } else if (student.getCourses().contains(course) && student.getType() == StudentType_FULL_TIME) {
                                                                                     ^
  符号:   变量 StudentType_FULL_TIME
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:42: 错误: 找不到符号
            if (course.getType() == CourseType.RESEARCH_BASED) {
                                    ^
  符号:   变量 CourseType
  位置: 类 University
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:63: 错误: 找不到符号
        LocalDate end = start.addDays(14);
                             ^
  符号:   方法 addDays(int)
  位置: 类型为LocalDate的变量 start
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:64: 错误: 二元运算符 '<=' 的操作数类型错误
        if (current <= end) {
                    ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:126: 错误: 找不到符号
        addCourse(course);
        ^
  符号:   方法 addCourse(Course)
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:130: 错误: 找不到符号
        LocalDate opening = getOpeningDate();
                            ^
  符号:   方法 getOpeningDate()
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:133: 错误: 找不到符号
        LocalDate end = start.addDays(14);
                             ^
  符号:   方法 addDays(int)
  位置: 类型为LocalDate的变量 start
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample7\src\FJC.java:134: 错误: 二元运算符 '<=' 的操作数类型错误
        if (current <= end) {
                    ^
  第一个类型:  LocalDate
  第二个类型: LocalDate
24 个错误
=== END COMPILE LOG ===*/

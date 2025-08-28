import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.Date;
import java.util.Calendar;

 class Student {
    private String id;
    private String name;
    private String type;
    private List<Course> enrolledCourses;
    private Date admissionDate;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String id, String name, String type, Date admissionDate) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
        this.admissionDate = admissionDate;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public Date getAdmissionDate() { return admissionDate; }
    public void addCourse(Course course) { enrolledCourses.add(course); }
    public void removeCourse(Course course) { enrolledCourses.remove(course); }
}

 class Course {
    private String id;
    private String title;
    private String type;
    private Date semesterStart;
    private Set<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new HashSet<>();
    }
    public Course(String id, String title, String type, Date semesterStart) {
        this.id = id;
        this.title = title;
        this.type = type;
        this semesterStart = semesterStart;
        this.enrolledStudents = new HashSet<>();
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public Date getSemesterStart() { return semesterStart; }
    public void addStudent<Student> (Student student) { enrolledStudents.add(student); }
    public void removeStudent<Student> (Student student) { enrolledStudents.remove(student); }
    public int getFullTimeCount() { return fullTimeCount; }
    public int getPartTimeCount() { return partTimeCount; }
}

 class University {
    private List<Course> courses;
    private Set<Student> students;
    private Date openDate;
    private int researchCourses;
    private int projectCourses;

    public University() {
        this.courses = new ArrayList<>();
        this.students = new HashSet<>();
        this.openDate = new Date();
        this.researchCourses = 0;
        this.projectCourses = 0;
    }

    public boolean addCourse(Course course) {
        if (course.getCourses().contains(course)) {
            return false;
        }
        course.addStudent(this);
        if (course.getType() == "research") {
            researchCourses++;
        } else {
            projectCourses++;
        }
        return true;
    }

    public boolean enrollStudent(Student student, Course course) {
        if (student == null || course == null) {
            return false;
        }
        if (student.getEnrolledCourses().size() >= 5) {
            return false;
        }
        if (!hasCourse(course)) {
            return false;
        }
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }

    public boolean dropCourseByStudent(Student student, Course course) {
        if (student == null || course == null) {
            return false;
        }
        if (!student.getEnrolledCourses().contains(course)) {
            return false;
        }
        Date today = new Date();
        Date openDate = getOpenDate();
        Date twoWeeks = openDate.add(Calendar.MONTH, 2).add(Calendar.DAYS, 2);
        if (today > twoWeeks) {
            return false;
        }
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    public boolean addCourse(Course course) {
        if (course.getCourses().contains(course)) {
            return false;
        }
        course.addStudent(this);
        if (course.getType() == "research") {
            researchCourses++;
        } else {
            projectCourses++;
        }
        return true;
    }

    public List<Course> getCourses() { return courses; }
    public Set<Student> getStudents() { return students; }
    public Date getOpenDate() { return openDate; }
    public int getResearchCourses() { return researchCourses; }
    public int getProjectCourses() { return projectCourses; }
}

 class Course {
    private String id;
    private String title;
    private String type;
    private Date semesterStart;
    private Set<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new HashSet<>();
    }
    public Course(String id, String title, String type, Date semesterStart) {
        this.id = id;
        this.title = title;
        this.type = type;
        this semesterStart = semesterStart;
        this.enrolledStudents = new HashSet<>();
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getType() { return type; }
    public Date getSemesterStart() { return semesterStart; }
    public void addStudent<Student> (Student student) { enrolledStudents.add(student); }
    public void removeStudent<Student> (Student student) { enrolledStudents.remove(student); }
    public int getFullTimeCount() { return fullTimeCount; }
    public int getPartTimeCount() { return partTimeCount; }
}

 class Student {
    private String id;
    private String name;
    private String type;
    private List<Course> enrolledCourses;
    private Date admissionDate;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String id, String name, String type, Date admissionDate) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
        this.admissionDate = admissionDate;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public Date getAdmissionDate() { return admissionDate; }
    public void addCourse(Course course) { enrolledCourses.add(course); }
    public void removeCourse(Course course) { enrolledCourses.remove(course); }
}
/*=== COMPILE LOG ===
2025-06-29 18:11:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:42: 错误: 不是语句
        this semesterStart = semesterStart;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:42: 错误: 需要';'
        this semesterStart = semesterStart;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:50: 错误: 需要'('
    public void addStudent<Student> (Student student) { enrolledStudents.add(student); }
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:50: 错误: 非法的类型开始
    public void addStudent<Student> (Student student) { enrolledStudents.add(student); }
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:51: 错误: 需要'('
    public void removeStudent<Student> (Student student) { enrolledStudents.remove(student); }
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:51: 错误: 非法的类型开始
    public void removeStudent<Student> (Student student) { enrolledStudents.remove(student); }
                                       ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:148: 错误: 不是语句
        this semesterStart = semesterStart;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:148: 错误: 需要';'
        this semesterStart = semesterStart;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:156: 错误: 需要'('
    public void addStudent<Student> (Student student) { enrolledStudents.add(student); }
                          ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:156: 错误: 非法的类型开始
    public void addStudent<Student> (Student student) { enrolledStudents.add(student); }
                                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:157: 错误: 需要'('
    public void removeStudent<Student> (Student student) { enrolledStudents.remove(student); }
                             ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample8\src\FJC.java:157: 错误: 非法的类型开始
    public void removeStudent<Student> (Student student) { enrolledStudents.remove(student); }
                                       ^
12 个错误
=== END COMPILE LOG ===*/

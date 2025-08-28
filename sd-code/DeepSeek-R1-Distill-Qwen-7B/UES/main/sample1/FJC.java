import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashMap;

 class UniversityHelper {
public UniversityHelper() {
    }
    private static boolean isDropDateValid(Date dropDate, Date openingDate) {
        if (dropDate == null || openingDate == null) {
            return false;
        }
        long deltaMs = ((Calendar) openingDate).getTime() - ((Calendar) dropDate).getTime();
        return deltaMs >= 0 && deltaMs <= 14 * 24 * 60 * 60 * 1000;
    }
}

 class Student {
    private String id;
    private String name;
    private String type;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void addCourse(Course course) {
        if (enrolledCourses.size() >= 5) {
            return;
        }
        if (course == null) {
            return;
        }
        enrolledCourses.add(course);
    }

    public boolean canEnroll() {
        return enrolledCourses.size() < 5;
    }

    public int getEnrolledCoursesCount() {
        return enrolledCourses.size();
    }

    public boolean canDropCourses() {
        return canEnroll();
    }

    public boolean dropCourseByDate(Date dropDate) {
        if (student.getOpeningDate() == null) {
            return false;
        }
        if (!isDropDateValid(dropDate, student.getOpeningDate())) {
            return false;
        }
        if (student.enrolledCourses.size() >= 5) {
            return false;
        }
        if (!student.enrolledCourses.contains(course)) {
            return false;
        }
        student.enrolledCourses.remove(course);
        return true;
    }
}

 class Course {
    private String id;
    private String name;
    private String type;
    private String semester;
    private Set<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new HashMap<>();
    }
    public Course(String id, String name, String type, String semester) {
        this.id = id;
        this.name = name;
        this.type = type;
        this semester = semester;
        this.enrolledStudents = new HashMap<>();
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public void set Semester(String semester) {
        this semester = semester;
    }

    public String get Semester() {
        return semester;
    }

    public void addStudent(Student student) {
        enrolledStudents.put(student, true);
    }

    public boolean addCourse(Course course) {
        if (course == null || isDuplicate(course)) {
            return false;
        }
        count++;
        addStudent(student);
        return true;
    }

    public boolean isDuplicate(Course course) {
        if (course == null) {
            return false;
        }
        if (course.getId() != id) {
            return false;
        }
        for (Course existingCourse : enrolledStudents.values()) {
            if (existingCourse != null && existingCourse.getId() == course.getId()) {
                return true;
            }
        }
        return false;
    }

    public int getCount() {
        return count;
    }

    public int getCountByType() {
        int research = 0;
        int project = 0;
        for (Course course : enrolledStudents.values()) {
            if (course.getType().equals("research")) {
                research++;
            } else if (course.getType().equals("project")) {
                project++;
            }
        }
        return new int[]{research, project};
    }

    public int[] countFullTimeAndProjectBasedCourses() {
        int fullTime = 0;
        int project = 0;
        for (Course course : enrolledStudents.values()) {
            if (course.getType() == "research") {
                fullTime++;
            } else if (course.getType() == "project") {
                project++;
            }
        }
        return new int[]{fullTime, project};
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:11:36
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:106: 错误: 不是语句
        this semester = semester;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:106: 错误: 需要';'
        this semester = semester;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:134: 错误: 需要'('
    public void set Semester(String semester) {
                    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:135: 错误: 不是语句
        this semester = semester;
        ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:135: 错误: 需要';'
        this semester = semester;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:138: 错误: 需要';'
    public String get Semester() {
                     ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample1\src\FJC.java:138: 错误: 方法声明无效; 需要返回类型
    public String get Semester() {
                      ^
7 个错误
=== END COMPILE LOG ===*/

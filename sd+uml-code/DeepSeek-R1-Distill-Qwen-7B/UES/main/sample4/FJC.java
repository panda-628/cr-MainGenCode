import java.util.ArrayList;
import java.util.List;

enum StudentType {
    PART_TIME;
    FULL_TIME;
}

enum CourseType {
    RESEARCH_BASED;
    PROJECT_BASED;
}

 class Pair {
    private int full;
    private int part;

    public Pair(int full, int part) {
        this.full = full;
        this.part = part;
    }

    public int getFull() {
        return full;
    }

    public int getPart() {
        return part;
    }
}

class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    public University(List<Student> students, List<Course> courses, Date openingDate) {
        this.students = students;
        this.courses = courses;
        this.openingDate = openingDate;
    }

    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    public Pair countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.students) {
            if (student.type == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new Pair(fullTime, partTime);
    }

    public Pair countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.type == CourseType.RESEARCH_BASED) {
                research++;
            } else if (course.type == CourseType.PROJECT_BASED) {
                project++;
            }
        }
        return new Pair(research, project);
    }
}

class Student {
    private final List<Course> courses;

    public Student(List<Course> courses) {
        this.courses = courses;
    }

    public boolean enroll(Course course, Date currentDate) {
        if (course.students.size() >= 5) {
            return false;
        }
        if (course == null || !course.students.contains(this)) {
            return false;
        }
        if (!this.courses.contains(course)) {
            this.courses.add(course);
        }
        course.students.add(this);
        return true;
    }

    public boolean drop(Course course, Date currentDate) {
        Date end = university.openingDate.plusDays(14);
        if (currentDate > end) {
            return false;
        }
        if (!course.students.contains(this)) {
            return false;
        }
        course.students.remove(this);
        if (!this.courses.contains(course)) {
            this.courses.remove(course);
        }
        return true;
    }
}

class Course {
    private final CourseType type;
    private final List<Student> students;

    public Course(CourseType type) {
        this.type = type;
        this.students = new ArrayList<>();
    }

    public CourseType getType() {
        return type;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }

    public List<Student> getStudents() {
        return students;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:20:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample4\src\FJC.java:6: 错误: 此处不需要枚举常量
    FULL_TIME;
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample4\src\FJC.java:11: 错误: 此处不需要枚举常量
    PROJECT_BASED;
    ^
2 个错误
=== END COMPILE LOG ===*/

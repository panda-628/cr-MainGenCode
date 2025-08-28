import java.util.ArrayList;
import java.util.List;
import java.util.Date;
import java.util.Calendar;
import java.util mbox;
import java.util mbox GregorianCalendar;

 enum StudentType {
    PART_TIME,
    FULL_TIME
}

 enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

private static class Pair<T1, T2> {
    private T1 first;
    private T2 second;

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

 class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;

    public Student(String name, String ID, StudentType type, List<Course> courses) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = courses;
    }

    public boolean enroll(Course course) {
        if (courses.size() >= 5) {
            return false;
        }
        if (!courses.contains(course)) {
            return false;
        }
        courses.add(course);
        course.students.add(this);
        return true;
    }

    public boolean drop(Course course, Date currentDate) {
        Date allowedEnd = openningDate.add(Calendar.WEEK_OF_MONTH, 2);
        if (currentDate < openningDate || currentDate > allowedEnd) {
            return false;
        }
        if (!courses.contains(course)) {
            return false;
        }
        courses.remove(course);
        course.students.remove(this);
        return true;
    }
}

 class Course {
    private String name;
    private CourseType type;
    private List<Student> students;

    public Course(String name, CourseType type, List<Student> students) {
        this.name = name;
        this.type = type;
        this.students = students;
    }

    public String getName() {
        return name;
    }

    public CourseType getType() {
        return type;
    }

    public List<Student> getStudents() {
        return students;
    }
}

 class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openningDate;

    public University(List<Student> students, List<Course> courses, Date openningDate) {
        this.students = new ArrayList<>(students);
        this.courses = new ArrayList<>(courses);
        this.openningDate = openningDate;
    }

    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getStudents()) {
            if (student.type == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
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
}
/*=== COMPILE LOG ===
2025-06-29 03:19:51
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:5: 错误: 需要';'
import java.util mbox;
                ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\UES_sample3\src\FJC.java:6: 错误: 需要';'
import java.util mbox GregorianCalendar;
                ^
2 个错误
=== END COMPILE LOG ===*/

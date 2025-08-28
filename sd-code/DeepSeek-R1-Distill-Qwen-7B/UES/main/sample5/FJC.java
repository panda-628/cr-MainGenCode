package university management;

import java.util.ArrayList;
import java.util.List;
import java.util.Date;

 class Student {
    private String name;
    private String id;
    private String type;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public void addCourse(Course course) {
        if (course.getEnrollmentDate() != null && course.getEnrollmentDate().isBefore(currentDate)) {
            if (enrolledCourses.size() < 5) {
                enrolledCourses.add(course);
            }
        }
    }

    public boolean canDropCourse(Date dropDate) {
        return (dropDate - enrollmentStart).days() <= 14;
    }

    public boolean isEnrolled(Course course) {
        return enrolledCourses.stream().anyMatch(c -> c.equals(course));
    }

    public void dropCourse(Date dropDate) {
        if (canDropCourse(dropDate)) {
            enrolledCourses.removeIf(c -> c.getEnrollmentDate().equals(dropDate));
        }
    }

    @Override
    public String toString() {
        return String.format("Student: %s, ID: %s, Type: %s", name, id, type);
    }
}

 class Course {
    private String id;
    private String type;
    private Date enrollmentStart;

public Course() {
    }
    public Course(String id, String type, Date enrollmentStart) {
        this.id = id;
        this.type = type;
        this.enrollmentStart = enrollmentStart;
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public Date getEnrollmentStart() {
        return enrollmentStart;
    }

    public boolean isEnrolled(Student student) {
        return enrolledCourses.stream().anyMatch(course -> course.getEnrollmentDate().equals(student.getEnrollmentDate()));
    }

    public boolean canDropStudent(Date dropDate) {
        return (dropDate - getEnrollmentStart()).days() <= 14;
    }

    public void dropStudent(Date dropDate) {
        if (canDropStudent(dropDate)) {
            enrolledCourses.removeIf(course -> course.getEnrollmentDate().equals(dropDate));
        }
    }

    @Override
    public String toString() {
        return String.format("Course: ID: %s, Type: %s, Start: %s", id, type, enrollmentStart);
    }
}

 class University {
    private List<Student> students;
    private List<Course> courses;

    public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public boolean enrollStudent(Student student, Course course) {
        return addCourse(course) && student.addCourse(course);
    }

    public boolean dropStudent(Course course, Date dropDate) {
        if (course.getEnrolledStudent() != null && dropDate != null) {
            return course.dropStudent(dropDate);
        }
        return false;
    }

    public void countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.getType().equals("full-time")) {
                fullTime++;
            } else if (student.getType().equals("part-time")) {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    public void countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.getType().equals("research")) {
                research++;
            } else if (course.getType().equals("project")) {
                project++;
            }
        }
        return new int[]{research, project};
    }

    @Override
    public String toString() {
        return String.format("University with %d students and %d courses", students.size(), courses.size());
    }
}
/*=== COMPILE LOG ===
2025-06-29 18:09:49
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_171253_DeepSeek-R1-Distill-Qwen-7B\UES_sample5\src\FJC.java:1: 错误: 需要';'
package university management;
                  ^
1 个错误
=== END COMPILE LOG ===*/

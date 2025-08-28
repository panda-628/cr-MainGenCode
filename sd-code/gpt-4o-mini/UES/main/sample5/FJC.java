import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Represents a university that manages students and courses.
 */
 class University {
    private LocalDate openingDate;
    private List<Student> students;
    private List<Course> courses;

public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Adds a new course to the university.
     * @param course The course to be added.
     * @return true if the course was added successfully; false if it already exists.
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Counts the number of full-time and part-time students in a given course.
     * @param course The course to check.
     * @return An array of two integers: [fullTimeCount, partTimeCount].
     */
    public int[] countStudentsInCourse(Course course) {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        if (courses.contains(course)) {
            for (Student student : course.getEnrolledStudents()) {
                if (student.getStudentType().equals("full-time")) {
                    fullTimeCount++;
                } else {
                    partTimeCount++;
                }
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Counts the total number of courses by type.
     * @return An array of two integers: [researchCount, projectCount].
     */
    public int[] countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.getCourseType().equals("research-based")) {
                researchCount++;
            } else {
                projectCount++;
            }
        }
        return new int[]{researchCount, projectCount};
    }
}

/**
 * Represents a student enrolled in the university.
 */
class Student {
    private String name;
    private String id;
    private String studentType; // "part-time" or "full-time"
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id, String studentType) {
        this.name = name;
        this.id = id;
        this.studentType = studentType;
        this.courses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getStudentType() {
        return studentType;
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Enrolls the student in a course if valid.
     * @param course The course to enroll in.
     * @return true if the enrollment was successful; false otherwise.
     */
    public boolean enrollInCourse(Course course) {
        if (courses.size() < 5 && course != null) {
            courses.add(course);
            course.addStudent(this);
            return true;
        }
        return false;
    }

    /**
     * Drops a course within the allowed period.
     * @param course The course to drop.
     * @param dropDate The date the course is being dropped.
     * @return true if the drop was successful; false if out of allowed period.
     */
    public boolean dropCourse(Course course, LocalDate dropDate) {
        if (courses.contains(course)) {
            long daysBetween = ChronoUnit.DAYS.between(course.getUniversity().getOpeningDate(), dropDate);
            if (daysBetween <= 14) {
                courses.remove(course);
                course.removeStudent(this);
                return true;
            }
        }
        return false;
    }
}

/**
 * Represents a course in the university.
 */
class Course {
    private String courseName;
    private String courseType; // "research-based" or "project-based"
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String courseName, String courseType) {
        this.courseName = courseName;
        this.courseType = courseType;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getCourseName() {
        return courseName;
    }

    public String getCourseType() {
        return courseType;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    /**
     * Adds a student to the course.
     * @param student The student to be added.
     */
    public void addStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }

    /**
     * Removes a student from the course.
     * @param student The student to be removed.
     */
    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:32:21
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\UES_sample5\src\FJC.java:133: 错误: 找不到符号
            long daysBetween = ChronoUnit.DAYS.between(course.getUniversity().getOpeningDate(), dropDate);
                                                             ^
  符号:   方法 getUniversity()
  位置: 类型为Course的变量 course
1 个错误
=== END COMPILE LOG ===*/

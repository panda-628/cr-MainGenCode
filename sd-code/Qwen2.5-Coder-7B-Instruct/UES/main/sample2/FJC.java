import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a Student with an ID, name, type, and enrolled courses.
 */
 class Student {
    private int id;
    private String name;
    private String type;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(int id, String name, String type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
    }

    // Getter and Setter methods
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", enrolledCourses=" + enrolledCourses +
                '}';
    }
}

/**
 * Represents a Course with an ID, title, type, open date, drop deadline, and students.
 */
 class Course {
    private int id;
    private String title;
    private String type;
    private LocalDate openDate;
    private LocalDate dropDeadline;
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(int id, String title, String type, LocalDate openDate, LocalDate dropDeadline) {
        this.id = id;
        this.title = title;
        this.type = type;
        this.openDate = openDate;
        this.dropDeadline = dropDeadline;
        this.students = new ArrayList<>();
    }

    // Getter and Setter methods
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDate getOpenDate() {
        return openDate;
    }

    public void setOpenDate(LocalDate openDate) {
        this.openDate = openDate;
    }

    public LocalDate getDropDeadline() {
        return dropDeadline;
    }

    public void setDropDeadline(LocalDate dropDeadline) {
        this.dropDeadline = dropDeadline;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", type='" + type + '\'' +
                ", openDate=" + openDate +
                ", dropDeadline=" + dropDeadline +
                ", students=" + students +
                '}';
    }
}

/**
 * Represents a University with students and courses.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;

    public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    // Getter and Setter methods
    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Enroll a student in a course if they are not already enrolled in five courses and the course is valid.
     * @param student The student to enroll.
     * @param course The course to enroll the student in.
     * @return true if the student was enrolled successfully, false otherwise.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (student.getEnrolledCourses().size() >= 5 || !course.getCourses().contains(course)) {
            return false;
        }
        student.getEnrolledCourses().add(course);
        course.getStudents().add(student);
        return true;
    }

    /**
     * Drop a course by a student if the drop date is within the first two weeks after the semester opening date.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @return true if the course was dropped successfully, false otherwise.
     */
    public boolean dropCourseByStudent(Student student, Course course) {
        LocalDate currentDate = LocalDate.now();
        if (currentDate.isBefore(course.getOpenDate().plusDays(14)) && student.getEnrolledCourses().contains(course)) {
            student.getEnrolledCourses().remove(course);
            course.getStudents().remove(student);
            return true;
        }
        return false;
    }

    /**
     * Add a new research-based or project-based course to the current semester if it does not already exist.
     * @param course The course to add.
     * @return true if the course was added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Count full-time and part-time students in a course.
     * @param course The course to count students for.
     * @return A pair of counts for full-time and part-time students.
     */
    public Pair<Integer, Integer> countFullTimeAndPartTimeStudentsInCourse(Course course) {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : course.getStudents()) {
            if (student.getType().equals("full-time")) {
                fullTimeCount++;
            } else if (student.getType().equals("part-time")) {
                partTimeCount++;
            }
        }
        return new Pair<>(fullTimeCount, partTimeCount);
    }

    /**
     * Count current-semester courses by type.
     * @return A pair of counts for research-based and project-based courses.
     */
    public Pair<Integer, Integer> countCurrentSemesterCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.getType().equals("research-based")) {
                researchCount++;
            } else if (course.getType().equals("project-based")) {
                projectCount++;
            }
        }
        return new Pair<>(researchCount, projectCount);
    }

    @Override
    public String toString() {
        return "University{" +
                "students=" + students +
                ", courses=" + courses +
                '}';
    }
}

/**
 * Represents a simple pair of values.
 */
class Pair<T, U> {
    private T first;
    private U second;

    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public void setFirst(T first) {
        this.first = first;
    }

    public U getSecond() {
        return second;
    }

    public void setSecond(U second) {
        this.second = second;
    }

    @Override
    public String toString() {
        return "Pair{" +
                "first=" + first +
                ", second=" + second +
                '}';
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:30:01
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample2\src\FJC.java:183: 错误: 找不到符号
        if (student.getEnrolledCourses().size() >= 5 || !course.getCourses().contains(course)) {
                                                               ^
  符号:   方法 getCourses()
  位置: 类型为Course的变量 course
1 个错误
=== END COMPILE LOG ===*/

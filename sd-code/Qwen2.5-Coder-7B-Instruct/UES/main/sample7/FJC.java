import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a University and its operations.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openingDate;

    /**
     * Constructs a University with an opening date.
     * @param openingDate The opening date of the semester.
     */
public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(LocalDate openingDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openingDate = openingDate;
    }

    /**
     * Enrolls a student in a course if the student is not already enrolled in five courses and the course is valid.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (student.getCourses().size() >= 5 || !courses.contains(course)) {
            return false;
        }
        student.addCourse(course);
        return true;
    }

    /**
     * Drops a course by a student if the drop date is within the first two weeks after the semester opening date.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @return true if the drop is within the allowed period, false otherwise.
     */
    public boolean dropCourseByStudent(Student student, Course course) {
        if (!student.getCourses().contains(course)) {
            return false;
        }
        LocalDate dropDate = LocalDate.now();
        if (dropDate.isAfter(openingDate.plusDays(14))) {
            return false;
        }
        student.removeCourse(course);
        return true;
    }

    /**
     * Adds a new research-based or project-based course to the current semester if it does not already exist.
     * @param course The course to add.
     * @return true if the course is added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students in a course.
     * @param course The course to count students in.
     * @return An array of two integers, where the first element is the count of full-time students and the second is the count of part-time students.
     */
    public int[] countStudentsByTypeInCourse(Course course) {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : student.getCourses()) {
            if (student instanceof FullTimeStudent) {
                fullTimeCount++;
            } else if (student instanceof PartTimeStudent) {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Counts current-semester courses by type.
     * @return An array of two integers, where the first element is the count of research-based courses and the second is the count of project-based courses.
     */
    public int[] countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course instanceof ResearchCourse) {
                researchCount++;
            } else if (course instanceof ProjectCourse) {
                projectCount++;
            }
        }
        return new int[]{researchCount, projectCount};
    }

    // Getters and setters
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

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }
}

/**
 * Represents a Student with a name, ID, and type.
 */
abstract class Student {
    private String name;
    private String id;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id) {
        this.name = name;
        this.id = id;
        this.courses = new ArrayList<>();
    }

    public abstract String getType();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a Full-Time Student.
 */
class FullTimeStudent extends Student {
public FullTimeStudent() {
    }
    public FullTimeStudent(String name, String id) {
        super(name, id);
    }

    @Override
    public String getType() {
        return "Full-Time";
    }
}

/**
 * Represents a Part-Time Student.
 */
class PartTimeStudent extends Student {
public PartTimeStudent() {
    }
    public PartTimeStudent(String name, String id) {
        super(name, id);
    }

    @Override
    public String getType() {
        return "Part-Time";
    }
}

/**
 * Represents a Course with a name and type.
 */
abstract class Course {
    private String name;

public Course() {
    }
    public Course(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract String getType();
}

/**
 * Represents a Research-based Course.
 */
class ResearchCourse extends Course {
public ResearchCourse() {
    }
    public ResearchCourse(String name) {
        super(name);
    }

    @Override
    public String getType() {
        return "Research-based";
    }
}

/**
 * Represents a Project-based Course.
 */
class ProjectCourse extends Course {
public ProjectCourse() {
    }
    public ProjectCourse(String name) {
        super(name);
    }

    @Override
    public String getType() {
        return "Project-based";
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:29:52
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_223223_Qwen\Qwen2.5-Coder-7B-Instruct\UES_sample7\src\FJC.java:76: 错误: 找不到符号
        for (Student student : student.getCourses()) {
                               ^
  符号:   变量 student
  位置: 类 University
1 个错误
=== END COMPILE LOG ===*/

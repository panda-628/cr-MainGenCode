import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a university that manages students and courses.
 */
 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate semesterOpeningDate;

public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(LocalDate semesterOpeningDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.semesterOpeningDate = semesterOpeningDate;
    }

    /**
     * Enroll a student in a course.
     * @param student The student to enroll.
     * @param course The course in which to enroll the student.
     * @return true if enrollment is successful; false otherwise.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (student.getCourses().size() < 5 && courses.contains(course)) {
            student.addCourse(course);
            course.addStudent(student);
            return true;
        }
        return false;
    }

    /**
     * Drop a course for a student within the allowed period.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date on which the student wishes to drop the course.
     * @return true if the drop is successful; false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (dropDate.isBefore(semesterOpeningDate.plusDays(14)) && student.getCourses().contains(course)) {
            student.removeCourse(course);
            course.removeStudent(student);
            return true;
        }
        return false;
    }

    /**
     * Add a new course to the university if it does not already exist.
     * @param course The course to add.
     * @return true if the course is added successfully; false if it already exists.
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
     * @param course The course to count students in.
     * @return An array containing counts of full-time and part-time students respectively.
     */
    public int[] countStudentsInCourse(Course course) {
        if (!courses.contains(course)) {
            return new int[]{0, 0}; // Course does not exist
        }
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : course.getStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTimeCount++;
            } else {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Count current semester courses by type.
     * @return An array containing counts of research-based and project-based courses respectively.
     */
    public int[] countCurrentSemesterCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchCount++;
            } else {
                projectCount++;
            }
        }
        return new int[]{researchCount, projectCount};
    }
}

/**
 * Represents a student in the university.
 */
class Student {
    private String name;
    private String id;
    private StudentType type;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id, StudentType type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.courses = new ArrayList<>();
    }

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

    public StudentType getType() {
        return type;
    }

    public void setType(StudentType type) {
        this.type = type;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a course offered by the university.
 */
class Course {
    private String name;
    private CourseType type;
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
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

    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }
}

/**
 * Enumeration for student types.
 */
enum StudentType {
    FULL_TIME, PART_TIME
}

/**
 * Enumeration for course types.
 */
enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-06-30 11:48:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

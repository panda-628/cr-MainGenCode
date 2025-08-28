import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a University that manages students and courses.
 */
class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate semesterStartDate;

public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(LocalDate semesterStartDate) {
        this.semesterStartDate = semesterStartDate;
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    /**
     * Enroll a student in a course if valid.
     * @param student The student to enroll.
     * @param course The course to enroll the student in.
     * @return True if enrollment is successful, false otherwise.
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
     * Drop a course for a student if within the allowed period.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date on which the course is dropped.
     * @return True if the drop is successful, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (dropDate.isBefore(semesterStartDate.plusDays(14)) && student.getCourses().contains(course)) {
            student.removeCourse(course);
            course.removeStudent(student);
            return true;
        }
        return false;
    }

    /**
     * Add a new course if it doesn't already exist.
     * @param course The course to add.
     * @return True if the course is added, false if it already exists.
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Count full-time and part-time students in a specific course.
     * @param course The course to count students in.
     * @return An array with counts of [full-time, part-time].
     */
    public int[] countStudentsInCourse(Course course) {
        int fullTimeCount = 0;
        int partTimeCount = 0;
        if (courses.contains(course)) {
            for (Student student : course.getStudents()) {
                if (student.getType().equals("full-time")) {
                    fullTimeCount++;
                } else {
                    partTimeCount++;
                }
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Count current-semester courses by type.
     * @return An array with counts of [research-based, project-based].
     */
    public int[] countCoursesByType() {
        int researchCount = 0;
        int projectCount = 0;
        for (Course course : courses) {
            if (course.getType().equals("research-based")) {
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
    private String type; // "full-time" or "part-time"
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getType() { return type; }
    public List<Course> getCourses() { return courses; }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

/**
 * Represents a course in the university.
 */
class Course {
    private String name;
    private String type; // "research-based" or "project-based"
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String name, String type) {
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getType() { return type; }
    public List<Student> getStudents() { return students; }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void removeStudent(Student student) {
        students.remove(student);
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:51:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

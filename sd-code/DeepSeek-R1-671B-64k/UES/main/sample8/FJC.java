import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
}

class Course {
    private String id;
    private String name;
    private CourseType type;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String id, String name, CourseType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }
}

abstract class Student {
    private String id;
    private String name;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

class FullTimeStudent extends Student {
public FullTimeStudent() {
    }
    public FullTimeStudent(String id, String name) {
        super(id, name);
    }
}

class PartTimeStudent extends Student {
public PartTimeStudent() {
    }
    public PartTimeStudent(String id, String name) {
        super(id, name);
    }
}

class Semester {
    private LocalDate openingDate;
    private List<Course> courses;

public Semester() {
        this.courses = new ArrayList<>();
    }
    public Semester(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.courses = new ArrayList<>();
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

class University {
    private Semester currentSemester;
    private List<Student> students;

public University() {
        this.students = new ArrayList<>();
    }
    public University(Semester currentSemester) {
        this.currentSemester = currentSemester;
        this.students = new ArrayList<>();
    }

    public Semester getCurrentSemester() {
        return currentSemester;
    }

    public void setCurrentSemester(Semester currentSemester) {
        this.currentSemester = currentSemester;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    /**
     * Enrolls a student in a course in the current semester.
     * Validates: 
     *   - Course exists in current semester (by ID)
     *   - Student has fewer than 5 courses
     *   - Student is not already enrolled in the course
     *
     * @param student The student to enroll
     * @param course The course to enroll in
     * @return true if enrollment succeeds, false otherwise
     */
    public boolean enrollStudent(Student student, Course course) {
        Course currentCourse = null;
        for (Course c : currentSemester.getCourses()) {
            if (c.getId().equals(course.getId())) {
                currentCourse = c;
                break;
            }
        }
        if (currentCourse == null) {
            return false; // Course not in semester
        }

        if (student.getCourses().size() >= 5) {
            return false; // Exceeds course limit
        }

        for (Course enrolled : student.getCourses()) {
            if (enrolled.getId().equals(course.getId())) {
                return false; // Already enrolled
            }
        }

        student.getCourses().add(currentCourse);
        currentCourse.getEnrolledStudents().add(student);
        return true;
    }

    /**
     * Drops a course for a student if within 14 days of semester opening.
     * Validates:
     *   - Student is enrolled in the course
     *   - Drop date is within allowed period
     *
     * @param student The student dropping the course
     * @param course The course to drop
     * @param dropDate Date of drop request
     * @return true if drop is successful, false otherwise
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        Course enrolledCourse = null;
        for (Course c : student.getCourses()) {
            if (c.getId().equals(course.getId())) {
                enrolledCourse = c;
                break;
            }
        }
        if (enrolledCourse == null) {
            return false; // Not enrolled
        }

        LocalDate openingDate = currentSemester.getOpeningDate();
        LocalDate lastAllowed = openingDate.plusDays(14);

        if (dropDate.isBefore(openingDate) || dropDate.isAfter(lastAllowed)) {
            return false; // Outside allowed period
        }

        student.getCourses().remove(enrolledCourse);
        enrolledCourse.getEnrolledStudents().remove(student);
        return true;
    }

    /**
     * Adds a new course to the current semester if no duplicate ID exists.
     *
     * @param course Course to add
     * @return true if added, false if duplicate ID
     */
    public boolean addCourse(Course course) {
        for (Course c : currentSemester.getCourses()) {
            if (c.getId().equals(course.getId())) {
                return false; // Duplicate ID
            }
        }
        currentSemester.getCourses().add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students in a course.
     * Returns [0, 0] if course not found.
     *
     * @param course Course to count
     * @return Array with [full-time count, part-time count]
     */
    public int[] countStudentsInCourse(Course course) {
        Course target = null;
        for (Course c : currentSemester.getCourses()) {
            if (c.getId().equals(course.getId())) {
                target = c;
                break;
            }
        }
        if (target == null) {
            return new int[]{0, 0};
        }

        int fullTime = 0;
        int partTime = 0;
        for (Student s : target.getEnrolledStudents()) {
            if (s instanceof FullTimeStudent) {
                fullTime++;
            } else if (s instanceof PartTimeStudent) {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Counts courses in current semester by type.
     *
     * @return Array with [research-based count, project-based count]
     */
    public int[] countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course c : currentSemester.getCourses()) {
            if (c.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else if (c.getType() == CourseType.PROJECT_BASED) {
                project++;
            }
        }
        return new int[]{research, project};
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:17:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

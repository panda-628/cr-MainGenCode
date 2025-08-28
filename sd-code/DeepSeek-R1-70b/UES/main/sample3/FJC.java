import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Enum for student types
enum StudentType {
    FULL_TIME,
    PART_TIME
}

// Enum for course types
enum CourseType {
    RESEARCH,
    PROJECT
}

class Course {
    private String id;
    private CourseType type;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String id, CourseType type) {
        this.id = id;
        this.type = type;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

class Student {
    private String name;
    private String id;
    private StudentType type;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String id, StudentType type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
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

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }
}

class Semester {
    private LocalDate openingDate;
    private Map<String, Course> courses;

public Semester() {
        this.courses = new HashMap<>();
    }
    public Semester(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.courses = new HashMap<>();
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public Map<String, Course> getCourses() {
        return courses;
    }

    public void setCourses(Map<String, Course> courses) {
        this.courses = courses;
    }

    public void addCourse(Course course) {
        this.courses.put(course.getId(), course);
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

    /**
     * Enroll a student in a course if they are eligible.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     * @logic Checks if the student has fewer than five courses and the course is valid.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (student.getEnrolledCourses().size() >= 5) {
            return false;
        }
        if (!currentSemester.getCourses().containsKey(course.getId())) {
            return false;
        }
        Course currentCourse = currentSemester.getCourses().get(course.getId());
        if (student.getEnrolledCourses().contains(currentCourse)) {
            return false;
        }
        student.getEnrolledCourses().add(currentCourse);
        currentCourse.getEnrolledStudents().add(student);
        return true;
    }

    /**
     * Drop a course by a student if within the allowed period.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date of the drop.
     * @return true if the drop is successful, false otherwise.
     * @logic Checks if the drop date is within two weeks of the semester opening.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        LocalDate openingDate = currentSemester.getOpeningDate();
        if (dropDate.isBefore(openingDate) || dropDate.isAfter(openingDate.plusDays(14))) {
            return false;
        }
        if (!currentSemester.getCourses().containsKey(course.getId())) {
            return false;
        }
        Course currentCourse = currentSemester.getCourses().get(course.getId());
        if (!currentCourse.getEnrolledStudents().contains(student)) {
            return false;
        }
        currentCourse.getEnrolledStudents().remove(student);
        student.getEnrolledCourses().remove(currentCourse);
        return true;
    }

    /**
     * Add a new course to the current semester.
     * @param course The course to add.
     * @return true if the course was added successfully, false if it already exists.
     */
    public boolean addCourse(Course course) {
        if (currentSemester.getCourses().containsKey(course.getId())) {
            return false;
        }
        currentSemester.addCourse(course);
        return true;
    }

    /**
     * Count full-time and part-time students in a specific course.
     * @param course The course to count students in.
     * @return An array with full-time count first, part-time count second.
     */
    public int[] countStudentsInCourse(Course course) {
        if (!currentSemester.getCourses().containsKey(course.getId())) {
            return new int[]{0, 0};
        }
        Course currentCourse = currentSemester.getCourses().get(course.getId());
        int fullTime = 0, partTime = 0;
        for (Student student : currentCourse.getEnrolledStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Count the number of research and project courses in the current semester.
     * @return An array with research courses first, project courses second.
     */
    public int[] countCourseTypes() {
        int research = 0, project = 0;
        for (Course course : currentSemester.getCourses().values()) {
            if (course.getType() == CourseType.RESEARCH) {
                research++;
            } else {
                project++;
            }
        }
        return new int[]{research, project};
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
}
/*=== COMPILE LOG ===
2025-06-29 22:25:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

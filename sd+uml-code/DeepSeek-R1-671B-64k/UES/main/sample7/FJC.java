import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private LocalDate openingDate;

    public University(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    /**
     * Adds a new course to the university if it does not already exist.
     * @param course The course to add
     * @return true if the course was added, false if it already exists
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students in a course.
     * @param course The course to check
     * @return A Pair where the first element is the full-time count and the second is the part-time count. Returns (0,0) if the course does not exist.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new Pair<>(0, 0);
        }
        int fullTime = 0, partTime = 0;
        for (Student s : course.getStudents()) {
            if (s.getType() == StudentType.FULL_TIME) fullTime++;
            else partTime++;
        }
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses in the university.
     * @return A Pair where the first element is the research-based count and the second is the project-based count.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0, project = 0;
        for (Course c : courses) {
            if (c.getType() == CourseType.RESEARCH_BASED) research++;
            else project++;
        }
        return new Pair<>(research, project);
    }

    // Getters and setters
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
    public LocalDate getOpeningDate() { return openingDate; }
    public void setOpeningDate(LocalDate openingDate) { this.openingDate = openingDate; }

    public boolean addStudent(Student student) {
        if (students.contains(student)) return false;
        students.add(student);
        student.setUniversity(this);
        return true;
    }
}

class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();
    private University university;

    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
    }

    /**
     * Enrolls the student in a course if they have not exceeded the maximum course limit and the course is valid.
     * @param course The course to enroll in
     * @param currentDate The current date (unused in logic but part of model signature)
     * @return true if enrollment is successful, false otherwise
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (university == null || !university.getCourses().contains(course) || courses.size() >= 5 || courses.contains(course)) {
            return false;
        }
        courses.add(course);
        course.getStudents().add(this);
        return true;
    }

    /**
     * Drops a course if the current date is within two weeks of the semester opening date and the student is enrolled.
     * @param course The course to drop
     * @param currentDate The date of the drop request
     * @return true if the drop is successful, false otherwise
     */
    public boolean drop(Course course, LocalDate currentDate) {
        if (university == null || !courses.contains(course)) return false;
        LocalDate openingDate = university.getOpeningDate();
        long days = ChronoUnit.DAYS.between(openingDate, currentDate);
        if (days < 0 || days > 14) return false;
        courses.remove(course);
        course.getStudents().remove(this);
        return true;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }
    public StudentType getType() { return type; }
    public void setType(StudentType type) { this.type = type; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
    public University getUniversity() { return university; }
    public void setUniversity(University university) { this.university = university; }
}

class Course {
    private String name;
    private CourseType type;
    private List<Student> students = new ArrayList<>();

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(name, course.name);
    }

    @Override
    public int hashCode() { return Objects.hash(name); }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public CourseType getType() { return type; }
    public void setType(CourseType type) { this.type = type; }
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
}

enum StudentType { PART_TIME, FULL_TIME }
enum CourseType { RESEARCH_BASED, PROJECT_BASED }

class Pair<A, B> {
    private final A first;
    private final B second;

    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    public A getFirst() { return first; }
    public B getSecond() { return second; }
}
/*=== COMPILE LOG ===
2025-06-27 15:12:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 class University {
    private List<Student> students = new ArrayList<>();
    private Semester currentSemester;

    // Getters and setters
public University() {
    }
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
    public Semester getCurrentSemester() { return currentSemester; }
    public void setCurrentSemester(Semester currentSemester) { 
        this.currentSemester = currentSemester; 
    }

    /**
     * Enrolls a student in a course if valid and within capacity limits.
     * 
     * @param student Student to enroll
     * @param course Course to enroll in
     * @return true if enrollment succeeded, false if course invalid or student has 5 active courses
     */
    public boolean enrollStudent(Student student, Course course) {
        if (!currentSemester.getCourses().contains(course)) return false;
        if (student.getActiveEnrollments().size() >= 5) return false;
        
        Enrollment enrollment = new Enrollment(student, course);
        currentSemester.getEnrollments().add(enrollment);
        student.getEnrollments().add(enrollment);
        return true;
    }

    /**
     * Drops a course for a student within allowed period (first 14 days after semester opening).
     * 
     * @param student Student dropping the course
     * @param course Course to be dropped
     * @param dropDate Date of drop request
     * @return true if drop successful and within period, false otherwise
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        Enrollment enrollment = student.findEnrollment(course);
        if (enrollment == null || !enrollment.isActive()) return false;
        
        LocalDate lastDropDate = currentSemester.getOpeningDate().plusDays(14);
        if (dropDate.isAfter(lastDropDate) || dropDate.isBefore(currentSemester.getOpeningDate())) {
            return false;
        }
        
        enrollment.setDroppedDate(dropDate);
        return true;
    }

    /**
     * Adds a new course to current semester if not already present.
     * 
     * @param course Course to add (research-based or project-based)
     * @return true if course added, false if duplicate exists
     */
    public boolean addCourse(Course course) {
        if (currentSemester.getCourses().contains(course)) return false;
        currentSemester.getCourses().add(course);
        return true;
    }

    /**
     * Counts student types enrolled in a specific course.
     * 
     * @param course Course to analyze
     * @return Array where [0]=full-time count, [1]=part-time count
     * @throws IllegalArgumentException if course doesn't exist in current semester
     */
    public int[] countStudentsInCourse(Course course) {
        if (!currentSemester.getCourses().contains(course)) {
            throw new IllegalArgumentException("Course not in current semester");
        }
        
        int fullTime = 0;
        int partTime = 0;
        for (Enrollment e : currentSemester.getEnrollments()) {
            if (e.getCourse().equals(course) && e.isActive()) {
                if (e.getStudent() instanceof FullTimeStudent) fullTime++;
                else partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Counts current semester courses by type.
     * 
     * @return Array where [0]=research-based count, [1]=project-based count
     */
    public int[] countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course c : currentSemester.getCourses()) {
            if (c.getCourseType() == CourseType.RESEARCH_BASED) research++;
            else project++;
        }
        return new int[]{research, project};
    }
}

class Semester {
    private LocalDate openingDate;
    private List<Course> courses = new ArrayList<>();
    private List<Enrollment> enrollments = new ArrayList<>();

    // Getters and setters
public Semester() {
    }
    public LocalDate getOpeningDate() { return openingDate; }
    public void setOpeningDate(LocalDate openingDate) { this.openingDate = openingDate; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
    public List<Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
}

abstract class Student {
    private String id;
    private String name;
    private List<Enrollment> enrollments = new ArrayList<>();

public Student() {
    }
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
    
    public List<Enrollment> getActiveEnrollments() {
        List<Enrollment> active = new ArrayList<>();
        for (Enrollment e : enrollments) {
            if (e.isActive()) active.add(e);
        }
        return active;
    }
    
    public Enrollment findEnrollment(Course course) {
        for (Enrollment e : enrollments) {
            if (e.getCourse().equals(course)) return e;
        }
        return null;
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

class Course {
    private String id;
    private String name;
    private CourseType courseType;

public Course() {
    }
    public Course(String id, String name, CourseType courseType) {
        this.id = id;
        this.name = name;
        this.courseType = courseType;
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public CourseType getCourseType() { return courseType; }
    public void setCourseType(CourseType courseType) { this.courseType = courseType; }
}

class Enrollment {
    private Student student;
    private Course course;
    private LocalDate droppedDate;

public Enrollment() {
    }
    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
    }

    // Getters and setters
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
    public LocalDate getDroppedDate() { return droppedDate; }
    public void setDroppedDate(LocalDate droppedDate) { this.droppedDate = droppedDate; }
    
    public boolean isActive() {
        return droppedDate == null;
    }
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}
/*=== COMPILE LOG ===
2025-07-01 20:21:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

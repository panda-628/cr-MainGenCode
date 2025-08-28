import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

 class Pair<A, B> {
    private final A first;
    private final B second;

    public Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    public A getFirst() {
        return first;
    }

    public B getSecond() {
        return second;
    }
}

enum StudentType {
    PART_TIME,
    FULL_TIME
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();
    private University university;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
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

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public University getUniversity() {
        return university;
    }

    public void setUniversity(University university) {
        this.university = university;
    }

    /**
     * Enrolls the student in a course if they have not reached the maximum course limit and the course is valid.
     * @param course The course to enroll in
     * @param currentDate The current date (unused in enrollment logic)
     * @return true if enrollment succeeds, false if course invalid, student at capacity, or already enrolled
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (courses.size() >= 5) return false;
        if (!university.getCourses().contains(course)) return false;
        if (courses.contains(course)) return false;
        
        courses.add(course);
        course.getStudents().add(this);
        return true;
    }

    /**
     * Drops a course if within 14 days of semester opening date.
     * @param course The course to drop
     * @param currentDate The date of drop request
     * @return true if successful drop, false if invalid date or not enrolled
     * @throws NullPointerException if university opening date not set
     */
    public boolean drop(Course course, LocalDate currentDate) {
        if (!courses.contains(course)) return false;
        
        LocalDate openingDate = university.getOpeningDate();
        long daysBetween = ChronoUnit.DAYS.between(openingDate, currentDate);
        if (daysBetween < 0 || daysBetween > 13) return false;
        
        boolean removed = courses.remove(course);
        if (removed) course.getStudents().remove(this);
        return removed;
    }
}

class Course {
    private String name;
    private CourseType type;
    private List<Student> students = new ArrayList<>();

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

    public void setStudents(List<Student> students) {
        this.students = students;
    }
}

class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private LocalDate openingDate;

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public void addStudent(Student student) {
        students.add(student);
        student.setUniversity(this);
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

    /**
     * Adds a new course if not already present in university.
     * @param course Course to add
     * @return true if added, false if duplicate
     */
    public boolean addCourse(Course course) {
        for (Course c : courses) {
            if (c.getName().equals(course.getName()) && c.getType() == course.getType()) {
                return false;
            }
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts full-time and part-time students in a course.
     * @param course The course to analyze
     * @return Pair with full-time count first, part-time second (0,0 if invalid course)
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) return new Pair<>(0, 0);
        
        int fullTime = 0, partTime = 0;
        for (Student s : course.getStudents()) {
            if (s.getType() == StudentType.FULL_TIME) fullTime++;
            else partTime++;
        }
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts course types in current semester.
     * @return Pair with research-based count first, project-based second
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0, project = 0;
        for (Course c : courses) {
            if (c.getType() == CourseType.RESEARCH_BASED) research++;
            else project++;
        }
        return new Pair<>(research, project);
    }
}
/*=== COMPILE LOG ===
2025-06-27 15:15:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

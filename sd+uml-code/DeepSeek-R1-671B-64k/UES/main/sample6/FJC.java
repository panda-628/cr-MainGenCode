import java.util.ArrayList;
import java.util.Date;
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
    PART_TIME, FULL_TIME
}

enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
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
     * Enrolls the student in a course if they have fewer than five courses and the course is valid.
     * @param course The course to enroll in
     * @param currentDate The current date (unused in current logic)
     * @return true if enrollment succeeds, false if course invalid, already enrolled, or course limit reached
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5) return false;
        if (university == null || !university.getCourses().contains(course)) return false;
        if (courses.contains(course)) return false;
        courses.add(course);
        return true;
    }

    /**
     * Drops a course if within 14 days of semester opening
     * @param course The course to drop
     * @param currentDate The date of drop attempt
     * @return true if successful drop, false if invalid course or late drop
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course)) return false;
        Date opening = university.getOpeningDate();
        long diff = currentDate.getTime() - opening.getTime();
        long days = diff / (86400000); // Milliseconds per day
        if (days < 0 || days > 14) return false;
        courses.remove(course);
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

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public CourseType getType() { return type; }
    public void setType(CourseType type) { this.type = type; }
}

class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Date openingDate;

    public University(Date openingDate) {
        this.openingDate = openingDate;
    }

    /**
     * Adds student to university with bidirectional linking
     * @param student Student to add
     * @return true if added, false if duplicate
     */
    public boolean addStudent(Student student) {
        if (students.contains(student)) return false;
        students.add(student);
        student.setUniversity(this);
        return true;
    }

    /**
     * Adds new course if not already exists
     * @param course Course to add
     * @return true if added, false if duplicate
     */
    public boolean addCourse(Course course) {
        for (Course c : courses) {
            if (c.getName().equals(course.getName()) && c.getType() == course.getType()) return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts students by type in specified course
     * @param course Target course to check
     * @return Pair of (full-time count, part-time count)
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) return new Pair<>(0, 0);
        int full = 0, part = 0;
        for (Student s : students) {
            if (s.getCourses().contains(course)) {
                if (s.getType() == StudentType.FULL_TIME) full++;
                else part++;
            }
        }
        return new Pair<>(full, part);
    }

    /**
     * Counts courses by type in current semester
     * @return Pair of (research-based count, project-based count)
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
    public Date getOpeningDate() { return openingDate; }
    public void setOpeningDate(Date openingDate) { this.openingDate = openingDate; }
}
/*=== COMPILE LOG ===
2025-06-27 15:12:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

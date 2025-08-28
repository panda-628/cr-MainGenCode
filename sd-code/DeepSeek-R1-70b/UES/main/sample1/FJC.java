import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

// Define enums for student and course types
enum StudentType {
    FULL_TIME,
    PART_TIME
}

enum CourseType {
    RESEARCH,
    PROJECT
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

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public CourseType getType() { return type; }
    public void setType(CourseType type) { this.type = type; }
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    public void setEnrolledStudents(List<Student> enrolledStudents) { this.enrolledStudents = enrolledStudents; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course course = (Course) obj;
        return this.id.equals(course.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

class Student {
    private String id;
    private String name;
    private StudentType type;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String id, String name, StudentType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public StudentType getType() { return type; }
    public void setType(StudentType type) { this.type = type; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    public void setEnrolledCourses(List<Course> enrolledCourses) { this.enrolledCourses = enrolledCourses; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return this.id.equals(student.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}

 class University {
    private Date openingDate;
    private List<Course> courses;

public University() {
        this.courses = new ArrayList<>();
    }
    public University(Date openingDate) {
        this.openingDate = openingDate;
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public Date getOpeningDate() { return openingDate; }
    public void setOpeningDate(Date openingDate) { this.openingDate = openingDate; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }

    /**
     * Enroll a student in a course if the student has fewer than five courses and the course is valid.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (student.getEnrolledCourses().size() >= 5) {
            return false;
        }
        if (!courses.contains(course)) {
            return false;
        }
        if (course.getEnrolledStudents().contains(student)) {
            return false;
        }
        student.getEnrolledCourses().add(course);
        course.getEnrolledStudents().add(student);
        return true;
    }

    /**
     * Drop a course by a student if within the allowed period.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date when the drop occurs.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, Date dropDate) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(openingDate);
        calendar.add(Calendar.DAY_OF_MONTH, 14);
        Date cutoffDate = calendar.getTime();

        if (dropDate.after(cutoffDate)) {
            return false;
        }

        if (!course.getEnrolledStudents().contains(student)) {
            return false;
        }

        course.getEnrolledStudents().remove(student);
        student.getEnrolledCourses().remove(course);
        return true;
    }

    /**
     * Add a new course to the current semester if it doesn't already exist.
     * @param course The course to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Count full-time and part-time students in a course.
     * @param course The course to count students in.
     * @return An array with full-time count first, then part-time.
     */
    public int[] countStudentsInCourse(Course course) {
        if (!courses.contains(course)) {
            return new int[]{0, 0};
        }
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Count the number of research and project-based courses.
     * @return An array with research count first, then project.
     */
    public int[] countCourseTypes() {
        int research = 0;
        int project = 0;
        for (Course c : courses) {
            if (c.getType() == CourseType.RESEARCH) {
                research++;
            } else {
                project++;
            }
        }
        return new int[]{research, project};
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:27:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

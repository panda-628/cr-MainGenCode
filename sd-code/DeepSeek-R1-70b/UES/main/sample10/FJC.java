import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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

/**
 * Represents a student with their details and enrolled courses.
 */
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

    public void addCourse(Course course) {
        this.enrolledCourses.add(course);
    }

    public void removeCourse(Course course) {
        this.enrolledCourses.remove(course);
    }
}

/**
 * Represents a course with its details and enrolled students.
 */
class Course {
    private String id;
    private String name;
    private CourseType type;
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String id, String name, CourseType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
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

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public void addStudent(Student student) {
        this.students.add(student);
    }

    public void removeStudent(Student student) {
        this.students.remove(student);
    }
}

/**
 * Represents the university managing courses and student enrollments.
 */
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

    public Date getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Enrolls a student in a course if the course is valid and the student has fewer than five courses.
     * 
     * @param student The student to enroll.
     * @param course  The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (!courses.contains(course)) {
            return false;
        }
        if (student.getEnrolledCourses().size() >= 5) {
            return false;
        }
        if (student.getEnrolledCourses().contains(course)) {
            return false;
        }
        student.addCourse(course);
        course.addStudent(student);
        return true;
    }

    /**
     * Allows a student to drop a course within the first two weeks of the semester.
     * 
     * @param student The student dropping the course.
     * @param course  The course to drop.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean dropCourse(Student student, Course course) {
        Date currentDate = new Date();
        Date cutoffDate = new Date(openingDate.getTime() + 14 * 24 * 60 * 60 * 1000);
        if (currentDate.after(cutoffDate)) {
            return false;
        }
        if (!course.getStudents().contains(student)) {
            return false;
        }
        student.removeCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Adds a new course to the university if it doesn't already exist.
     * 
     * @param course The course to add.
     * @return true if the course was added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a specific course.
     * 
     * @param course The course to count students in.
     * @return An array where the first element is the count of full-time students and the second is part-time students.
     */
    public int[] countStudentsInCourseByType(Course course) {
        if (!courses.contains(course)) {
            return new int[]{0, 0};
        }
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Counts the number of research-based and project-based courses offered in the current semester.
     * 
     * @return An array where the first element is the count of research-based courses and the second is project-based courses.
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
2025-06-29 22:31:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

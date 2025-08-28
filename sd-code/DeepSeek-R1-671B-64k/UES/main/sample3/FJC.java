import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

 enum StudentType {
    FULL_TIME, PART_TIME
}

 enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
}

 class Course {
    private String courseCode;
    private String name;
    private CourseType type;
    private Set<Student> enrolledStudents = new HashSet<>();

public Course() {
    }
    public Course(String courseCode, String name, CourseType type) {
        this.courseCode = courseCode;
        this.name = name;
        this.type = type;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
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

    public Set<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(Set<Student> enrolledStudents) {
        Set<Student> oldStudents = new HashSet<>(this.enrolledStudents);
        for (Student student : oldStudents) {
            removeStudent(student);
        }
        for (Student student : enrolledStudents) {
            addStudent(student);
        }
    }

    public void addStudent(Student student) {
        if (enrolledStudents.add(student)) {
            student.getEnrolledCourses().add(this);
        }
    }

    public void removeStudent(Student student) {
        if (enrolledStudents.remove(student)) {
            student.getEnrolledCourses().remove(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(courseCode, course.courseCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseCode);
    }
}

 class Student {
    private String id;
    private String name;
    private StudentType type;
    private Set<Course> enrolledCourses = new HashSet<>();

public Student() {
    }
    public Student(String id, String name, StudentType type) {
        this.id = id;
        this.name = name;
        this.type = type;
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

    public Set<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(Set<Course> enrolledCourses) {
        Set<Course> oldCourses = new HashSet<>(this.enrolledCourses);
        for (Course course : oldCourses) {
            removeCourse(course);
        }
        for (Course course : enrolledCourses) {
            addCourse(course);
        }
    }

    public void addCourse(Course course) {
        if (enrolledCourses.add(course)) {
            course.getEnrolledStudents().add(this);
        }
    }

    public void removeCourse(Course course) {
        if (enrolledCourses.remove(course)) {
            course.getEnrolledStudents().remove(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(id, student.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

 class University {
    private LocalDate openingDate;
    private Set<Student> students = new HashSet<>();
    private Set<Course> courses = new HashSet<>();

public University() {
    }
    public University(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public Set<Student> getStudents() {
        return students;
    }

    public void setStudents(Set<Student> students) {
        this.students = students;
    }

    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    /**
     * Enrolls a student in a course if the student is admitted, has fewer than 5 courses, and the course exists.
     * 
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (!students.contains(student) || !courses.contains(course)) {
            return false;
        }
        if (student.getEnrolledCourses().size() >= 5 || student.getEnrolledCourses().contains(course)) {
            return false;
        }
        student.addCourse(course);
        return true;
    }

    /**
     * Drops a course for a student within 14 days of the semester opening date.
     * 
     * @param student The student dropping the course.
     * @param course The course to be dropped.
     * @param dropDate The date of the drop request.
     * @return true if the drop is successful, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        long daysBetween = ChronoUnit.DAYS.between(openingDate, dropDate);
        if (daysBetween < 0 || daysBetween > 13) {
            return false;
        }
        if (!student.getEnrolledCourses().contains(course)) {
            return false;
        }
        student.removeCourse(course);
        return true;
    }

    /**
     * Adds a new course to the university if it doesn't already exist.
     * 
     * @param course The course to add.
     * @return true if the course is added, false otherwise.
     */
    public boolean addCourse(Course course) {
        return courses.add(course);
    }

    /**
     * Counts full-time and part-time students enrolled in a course.
     * 
     * @param course The course to analyze.
     * @return An array where [0] is full-time count and [1] is part-time count.
     * @throws IllegalArgumentException if the course does not exist in the university.
     */
    public int[] countStudentsInCourse(Course course) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Course does not exist in the university");
        }
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : course.getEnrolledStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTimeCount++;
            } else if (student.getType() == StudentType.PART_TIME) {
                partTimeCount++;
            }
        }
        return new int[]{fullTimeCount, partTimeCount};
    }

    /**
     * Counts research-based and project-based courses in the university.
     * 
     * @return An array where [0] is research-based count and [1] is project-based count.
     */
    public int[] countCoursesByType() {
        int researchBasedCount = 0;
        int projectBasedCount = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                researchBasedCount++;
            } else if (course.getType() == CourseType.PROJECT_BASED) {
                projectBasedCount++;
            }
        }
        return new int[]{researchBasedCount, projectBasedCount};
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:19:15
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

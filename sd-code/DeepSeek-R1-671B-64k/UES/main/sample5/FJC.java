import java.time.LocalDate;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

 enum StudentType {
    FULL_TIME, PART_TIME
}

 enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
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

    // Getters and setters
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
        this.enrolledCourses = enrolledCourses;
    }

    /**
     * Enrolls the student in a course and updates bidirectional relationships.
     * 
     * @param course The course to enroll in.
     * @return true if enrollment succeeds, false if already enrolled.
     */
    public boolean enroll(Course course) {
        if (enrolledCourses.add(course)) {
            course.addStudent(this);
            return true;
        }
        return false;
    }

    /**
     * Drops the student from a course and updates bidirectional relationships.
     * 
     * @param course The course to drop.
     * @return true if drop succeeds, false if not enrolled.
     */
    public boolean drop(Course course) {
        if (enrolledCourses.remove(course)) {
            course.removeStudent(this);
            return true;
        }
        return false;
    }

    public boolean isEnrolledIn(Course course) {
        return enrolledCourses.contains(course);
    }

    public int getEnrolledCoursesCount() {
        return enrolledCourses.size();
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

 class Course {
    private String id;
    private CourseType type;
    private Set<Student> enrolledStudents = new HashSet<>();

public Course() {
    }
    public Course(String id, CourseType type) {
        this.id = id;
        this.type = type;
    }

    // Getters and setters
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

    public Set<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(Set<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    /**
     * Adds a student to this course (bidirectional update).
     * 
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        enrolledStudents.add(student);
    }

    /**
     * Removes a student from this course (bidirectional update).
     * 
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(id, course.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

 class Semester {
    private LocalDate openingDate;
    private Set<Course> courses = new HashSet<>();

public Semester() {
    }
    public Semester(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public Set<Course> getCourses() {
        return courses;
    }

    public void setCourses(Set<Course> courses) {
        this.courses = courses;
    }

    /**
     * Checks if a course exists in this semester.
     * 
     * @param course The course to check.
     * @return true if the course exists, false otherwise.
     */
    public boolean hasCourse(Course course) {
        return courses.contains(course);
    }

    /**
     * Adds a course to this semester.
     * 
     * @param course The course to add.
     * @return true if added, false if already exists.
     */
    public boolean addCourse(Course course) {
        return courses.add(course);
    }
}

 class UniversitySystem {
    private Semester currentSemester;

public UniversitySystem() {
    }
    public UniversitySystem(LocalDate openingDate) {
        this.currentSemester = new Semester(openingDate);
    }

    public Semester getCurrentSemester() {
        return currentSemester;
    }

    public void setCurrentSemester(Semester currentSemester) {
        this.currentSemester = currentSemester;
    }

    /**
     * Enrolls a student in a course if valid and within limits.
     * 
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if enrollment succeeds, false if course invalid, student has 5 courses, or already enrolled.
     */
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (!currentSemester.hasCourse(course)) {
            return false; // Course not in semester
        }
        if (student.getEnrolledCoursesCount() >= 5) {
            return false; // Exceeds course limit
        }
        if (student.isEnrolledIn(course)) {
            return false; // Already enrolled
        }
        return student.enroll(course);
    }

    /**
     * Drops a course for a student within the allowed period.
     * 
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date of drop.
     * @return true if drop successful and within period, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (!student.isEnrolledIn(course)) {
            return false; // Not enrolled
        }
        LocalDate openingDate = currentSemester.getOpeningDate();
        if (dropDate.isBefore(openingDate) || dropDate.isAfter(openingDate.plusDays(14))) {
            return false; // Outside allowed period
        }
        student.drop(course);
        return true;
    }

    /**
     * Adds a new course to the current semester.
     * 
     * @param course The course to add.
     * @return true if added, false if already exists.
     */
    public boolean addCourseToSemester(Course course) {
        return currentSemester.addCourse(course);
    }

    /**
     * Counts full-time and part-time students in a course.
     * 
     * @param course The course to count students in.
     * @return A map with counts for each student type.
     * @throws IllegalArgumentException if course not in semester.
     */
    public Map<StudentType, Integer> countStudentsInCourse(Course course) {
        if (!currentSemester.hasCourse(course)) {
            throw new IllegalArgumentException("Course not in current semester");
        }
        Map<StudentType, Integer> counts = new EnumMap<>(StudentType.class);
        counts.put(StudentType.FULL_TIME, 0);
        counts.put(StudentType.PART_TIME, 0);

        for (Student student : course.getEnrolledStudents()) {
            StudentType type = student.getType();
            counts.put(type, counts.get(type) + 1);
        }
        return counts;
    }

    /**
     * Counts courses by type in the current semester.
     * 
     * @return A map with counts for each course type.
     */
    public Map<CourseType, Integer> countCurrentSemesterCoursesByType() {
        Map<CourseType, Integer> counts = new EnumMap<>(CourseType.class);
        counts.put(CourseType.RESEARCH_BASED, 0);
        counts.put(CourseType.PROJECT_BASED, 0);

        for (Course course : currentSemester.getCourses()) {
            CourseType type = course.getType();
            counts.put(type, counts.get(type) + 1);
        }
        return counts;
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:21:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

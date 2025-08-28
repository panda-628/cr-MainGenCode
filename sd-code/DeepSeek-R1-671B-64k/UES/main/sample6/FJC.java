import java.time.LocalDate;
import java.util.*;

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
}

class Course {
    private String id;
    private CourseType type;

public Course() {
    }
    public Course(String id, CourseType type) {
        this.id = id;
        this.type = type;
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
    private Map<Student, Set<Course>> studentCourses = new HashMap<>();
    private Map<Course, Set<Student>> courseStudents = new HashMap<>();

public Semester() {
    }
    public Semester(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    // Getters and setters
    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public Set<Course> getCourses() {
        return Collections.unmodifiableSet(courses);
    }

    public void setCourses(Set<Course> courses) {
        this.courses = new HashSet<>(courses);
        studentCourses.clear();
        courseStudents.clear();
    }

    public Map<Student, Set<Course>> getStudentCourses() {
        Map<Student, Set<Course>> copy = new HashMap<>();
        for (Map.Entry<Student, Set<Course>> entry : studentCourses.entrySet()) {
            copy.put(entry.getKey(), Collections.unmodifiableSet(new HashSet<>(entry.getValue())));
        }
        return Collections.unmodifiableMap(copy);
    }

    public void setStudentCourses(Map<Student, Set<Course>> newStudentCourses) {
        studentCourses.clear();
        courseStudents.clear();
        for (Map.Entry<Student, Set<Course>> entry : newStudentCourses.entrySet()) {
            Student student = entry.getKey();
            for (Course course : entry.getValue()) {
                studentCourses.computeIfAbsent(student, k -> new HashSet<>()).add(course);
                courseStudents.computeIfAbsent(course, k -> new HashSet<>()).add(student);
            }
        }
    }

    public Map<Course, Set<Student>> getCourseStudents() {
        Map<Course, Set<Student>> copy = new HashMap<>();
        for (Map.Entry<Course, Set<Student>> entry : courseStudents.entrySet()) {
            copy.put(entry.getKey(), Collections.unmodifiableSet(new HashSet<>(entry.getValue())));
        }
        return Collections.unmodifiableMap(copy);
    }

    public void setCourseStudents(Map<Course, Set<Student>> newCourseStudents) {
        studentCourses.clear();
        courseStudents.clear();
        for (Map.Entry<Course, Set<Student>> entry : newCourseStudents.entrySet()) {
            Course course = entry.getKey();
            for (Student student : entry.getValue()) {
                courseStudents.computeIfAbsent(course, k -> new HashSet<>()).add(student);
                studentCourses.computeIfAbsent(student, k -> new HashSet<>()).add(course);
            }
        }
    }

    /**
     * Enroll a student in a course if valid and within limits.
     * @param student Student to enroll
     * @param course Course to enroll in
     * @return true if successful, false if invalid course or student limit reached
     */
    public boolean enroll(Student student, Course course) {
        if (!courses.contains(course)) {
            return false;
        }
        Set<Course> studentCoursesSet = studentCourses.computeIfAbsent(student, k -> new HashSet<>());
        if (studentCoursesSet.size() >= 5 || studentCoursesSet.contains(course)) {
            return false;
        }
        studentCoursesSet.add(course);
        courseStudents.computeIfAbsent(course, k -> new HashSet<>()).add(student);
        return true;
    }

    /**
     * Drop a course for a student if within the allowed period.
     * @param student Student dropping the course
     * @param course Course to drop
     * @param dropDate Date of drop request
     * @return true if drop is allowed, false otherwise
     */
    public boolean drop(Student student, Course course, LocalDate dropDate) {
        if (!studentCourses.containsKey(student) || !studentCourses.get(student).contains(course)) {
            return false;
        }
        if (dropDate.isBefore(openingDate) || dropDate.isAfter(openingDate.plusDays(14))) {
            return false;
        }
        studentCourses.get(student).remove(course);
        if (studentCourses.get(student).isEmpty()) {
            studentCourses.remove(student);
        }
        courseStudents.get(course).remove(student);
        if (courseStudents.get(course).isEmpty()) {
            courseStudents.remove(course);
        }
        return true;
    }

    /**
     * Add a new course to the semester if it doesn't exist.
     * @param course Course to add
     * @return true if added, false if duplicate
     */
    public boolean addCourse(Course course) {
        return courses.add(course);
    }

    Set<Student> getStudentsForCourse(Course course) {
        return courseStudents.getOrDefault(course, Collections.emptySet());
    }
}

 class University {
    private Set<Student> students = new HashSet<>();
    private Semester currentSemester;

    /**
     * Enrolls a student in a course for the current semester.
     * Conditions: 
     *   - Student must be admitted
     *   - Course must exist in current semester
     *   - Student must have <5 courses and not already enrolled
     * @param student Student to enroll
     * @param course Course to enroll in
     * @return true if enrollment succeeded, false otherwise
     */
public University() {
    }
    public boolean enrollStudentInCourse(Student student, Course course) {
        if (currentSemester == null || !students.contains(student)) {
            return false;
        }
        return currentSemester.enroll(student, course);
    }

    /**
     * Drops a course for a student if within the allowed period.
     * Conditions:
     *   - Student must be admitted
     *   - Course must exist in current semester
     *   - Student must be enrolled in the course
     *   - Drop date must be within 14 days of semester opening
     * @param student Student dropping the course
     * @param course Course to drop
     * @param dropDate Date of drop request
     * @return true if drop succeeded, false otherwise
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (currentSemester == null || !students.contains(student)) {
            return false;
        }
        return currentSemester.drop(student, course, dropDate);
    }

    /**
     * Adds a new course to the current semester if it doesn't exist.
     * @param course Course to add
     * @return true if course added, false if duplicate
     */
    public boolean addCourseToCurrentSemester(Course course) {
        if (currentSemester == null) {
            return false;
        }
        return currentSemester.addCourse(course);
    }

    /**
     * Counts full-time and part-time students in a course.
     * Conditions:
     *   - Course must exist in current semester
     * @param course Course to count students for
     * @return Array [fullTimeCount, partTimeCount]; [0,0] if course invalid
     */
    public int[] countStudentsInCourse(Course course) {
        if (currentSemester == null) {
            return new int[]{0, 0};
        }
        Set<Student> studentsInCourse = currentSemester.getStudentsForCourse(course);
        int fullTime = 0, partTime = 0;
        for (Student s : studentsInCourse) {
            if (s.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Counts courses in the current semester by type.
     * @return Array [researchBasedCount, projectBasedCount]
     */
    public int[] countCoursesByType() {
        if (currentSemester == null) {
            return new int[]{0, 0};
        }
        int research = 0, project = 0;
        for (Course c : currentSemester.getCourses()) {
            if (c.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new int[]{research, project};
    }

    // Getters and setters for testability
    public Set<Student> getStudents() {
        return Collections.unmodifiableSet(students);
    }

    public void setStudents(Set<Student> students) {
        this.students = new HashSet<>(students);
    }

    public Semester getCurrentSemester() {
        return currentSemester;
    }

    public void setCurrentSemester(Semester currentSemester) {
        this.currentSemester = currentSemester;
    }

    public void admitStudent(Student student) {
        students.add(student);
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:25:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

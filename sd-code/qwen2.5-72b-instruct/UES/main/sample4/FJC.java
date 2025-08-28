import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openingDate;

public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }
    public University(LocalDate openingDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.openingDate = openingDate;
    }

    /**
     * Enroll a student in a course.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @param enrollmentDate The date of enrollment.
     * @return True if the student is successfully enrolled, otherwise false.
     */
    public boolean enrollStudentInCourse(Student student, Course course, LocalDate enrollmentDate) {
        if (student.getEnrolledCourses().size() >= 5) {
            return false;
        }
        if (courses.stream().noneMatch(c -> c.equals(course))) {
            return false;
        }
        student.addEnrolledCourse(course, enrollmentDate);
        course.addStudent(student);
        return true;
    }

    /**
     * Drop a course by a student.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date of dropping the course.
     * @return True if the drop date is within the allowed period, otherwise false.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        if (dropDate.isBefore(openingDate) || dropDate.isAfter(openingDate.plusDays(14))) {
            return false;
        }
        student.removeEnrolledCourse(course);
        course.removeStudent(student);
        return true;
    }

    /**
     * Add a new course to the current semester.
     * @param course The course to add.
     * @return True if the course is successfully added, otherwise false.
     */
    public boolean addCourse(Course course) {
        if (courses.stream().anyMatch(c -> c.equals(course))) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Count full-time and part-time students in a course.
     * @param course The course to count students in.
     * @return A pair of counts (full-time, part-time).
     */
    public Pair<Integer, Integer> countStudentsInCourse(Course course) {
        if (courses.stream().noneMatch(c -> c.equals(course))) {
            return new Pair<>(0, 0);
        }
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : course.getStudents()) {
            if (student.getType().equals("full-time")) {
                fullTimeCount++;
            } else if (student.getType().equals("part-time")) {
                partTimeCount++;
            }
        }
        return new Pair<>(fullTimeCount, partTimeCount);
    }

    /**
     * Count current-semester courses by type.
     * @return A pair of counts (research-based, project-based).
     */
    public Pair<Integer, Integer> countCurrentSemesterCourses() {
        int researchBasedCount = 0;
        int projectBasedCount = 0;
        for (Course course : courses) {
            if (course.getType().equals("research-based")) {
                researchBasedCount++;
            } else if (course.getType().equals("project-based")) {
                projectBasedCount++;
            }
        }
        return new Pair<>(researchBasedCount, projectBasedCount);
    }

    // Getters and Setters
    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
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
}

class Student {
    private String name;
    private String id;
    private String type;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.enrolledCourses = new ArrayList<>();
    }

    /**
     * Add a course to the student's enrolled courses.
     * @param course The course to add.
     * @param enrollmentDate The date of enrollment.
     */
    public void addEnrolledCourse(Course course, LocalDate enrollmentDate) {
        enrolledCourses.add(course);
    }

    /**
     * Remove a course from the student's enrolled courses.
     * @param course The course to remove.
     */
    public void removeEnrolledCourse(Course course) {
        enrolledCourses.remove(course);
    }

    // Getters and Setters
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }
}

class Course {
    private String name;
    private String type;
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String name, String type) {
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
    }

    /**
     * Add a student to the course's enrolled students.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        students.add(student);
    }

    /**
     * Remove a student from the course's enrolled students.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        students.remove(student);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course course = (Course) obj;
        return name.equals(course.name) && type.equals(course.type);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + type.hashCode();
    }
}

class Pair<T, U> {
    private T first;
    private U second;

    public Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }

    public T getFirst() {
        return first;
    }

    public void setFirst(T first) {
        this.first = first;
    }

    public U getSecond() {
        return second;
    }

    public void setSecond(U second) {
        this.second = second;
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:46:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

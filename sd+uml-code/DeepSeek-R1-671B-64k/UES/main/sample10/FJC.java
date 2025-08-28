import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private LocalDate openingDate;

    /**
     * Adds a new course to the university's current semester if it does not already exist.
     * @param course The course to add
     * @return true if the course was added, false if it already exists
     */
    public boolean addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            return true;
        }
        return false;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a specific course.
     * @param course The course to check
     * @return A Pair where the first element is the count of full-time students and the second is the count of part-time students
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) {
                    fullTime++;
                } else {
                    partTime++;
                }
            }
        }
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses in the current semester.
     * @return A Pair where the first element is the count of research-based courses and the second is the count of project-based courses
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new Pair<>(research, project);
    }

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

    public boolean addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
            student.setUniversity(this);
            return true;
        }
        return false;
    }
}

enum StudentType {
    PART_TIME,
    FULL_TIME
}

class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();
    private University university;

    /**
     * Enrolls the student in a valid course if they have not exceeded five courses.
     * @param course The course to enroll in; must exist in the university's course list
     * @param currentDate (Unused) The current date
     * @return true if enrollment is successful, false if the course is invalid, the student is at the course limit, or the student is not part of a university
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (university == null || !university.getCourses().contains(course)) {
            return false;
        }
        if (courses.size() >= 5 || courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Drops a course if the drop date is within the first two weeks of the semester.
     * @param course The course to drop
     * @param currentDate The date of the drop request
     * @return true if the drop is successful, false if the date is past the deadline, the student isn't enrolled, or not part of a university
     */
    public boolean drop(Course course, LocalDate currentDate) {
        if (university == null || !courses.contains(course)) {
            return false;
        }
        LocalDate deadline = university.getOpeningDate().plusDays(14);
        if (currentDate.isAfter(deadline)) {
            return false;
        }
        courses.remove(course);
        return true;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(ID, student.ID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ID);
    }
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Course {
    private String name;
    private CourseType type;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(name, course.name) && type == course.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, type);
    }
}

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
/*=== COMPILE LOG ===
2025-06-27 15:13:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

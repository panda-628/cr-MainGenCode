import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

// Enum for student types
enum StudentType {
    PART_TIME,
    FULL_TIME
}

// Enum for course types
enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

// Class representing a course
class Course {
    private String name;
    private CourseType type;
    private List<Student> enrolledStudents;

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public CourseType getType() {
        return type;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Course course = (Course) obj;
        return Objects.equals(name, course.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

// Class representing a student
class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses;
    private University university;

    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.courses = new ArrayList<>();
    }

    public void setUniversity(University university) {
        this.university = university;
    }

    public University getUniversity() {
        return university;
    }

    /**
     * Enrolls the student in the specified course if possible.
     * The student can enroll if they have fewer than five courses and the course is valid.
     *
     * @param course      the course to enroll in
     * @param currentDate the current date
     * @return true if enrollment was successful, false otherwise
     */
    public boolean enroll(Course course, LocalDate currentDate) {
        if (this.courses.size() >= 5) {
            return false;
        }
        if (!university.getCourses().contains(course)) {
            return false;
        }
        this.courses.add(course);
        course.getEnrolledStudents().add(this);
        return true;
    }

    /**
     * Drops the specified course if within the allowed period.
     * The student can drop the course if it's within two weeks of the semester opening date.
     *
     * @param course      the course to drop
     * @param currentDate the current date
     * @return true if the course was dropped successfully, false otherwise
     */
    public boolean drop(Course course, LocalDate currentDate) {
        if (!this.courses.contains(course)) {
            return false;
        }
        long daysBetween = java.time.temporal.ChronoUnit.DAYS.between(university.getOpeningDate(), currentDate);
        if (daysBetween > 14) {
            return false;
        }
        this.courses.remove(course);
        course.getEnrolledStudents().remove(this);
        return true;
    }

    public StudentType getType() {
        return type;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Student student = (Student) obj;
        return Objects.equals(ID, student.ID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ID);
    }
}

// Class representing the university
 class University {
    private List<Student> students;
    private List<Course> courses;
    private LocalDate openingDate;

    public University(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Adds a new course to the university if it doesn't already exist.
     *
     * @param course the course to add
     * @return true if the course was added successfully, false otherwise
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in the specified course.
     *
     * @param course the course to count students in
     * @return a Pair containing the count of full-time and part-time students respectively
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new Pair<>(0, 0);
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
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses offered by the university.
     *
     * @return a Pair containing the count of research-based and project-based courses respectively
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

    public void addStudent(Student student) {
        student.setUniversity(this);
        students.add(student);
    }

    public static class Pair<T1, T2> {
        private T1 first;
        private T2 second;

        public Pair(T1 first, T2 second) {
            this.first = first;
            this.second = second;
        }

        public T1 getFirst() {
            return first;
        }

        public T2 getSecond() {
            return second;
        }
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:28:16
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

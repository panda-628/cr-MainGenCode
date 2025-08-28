import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

 enum StudentType {
    FULL_TIME,
    PART_TIME
}

 enum CourseType {
    RESEARCH,
    PROJECT
}

class Student {
    private String id;
    private String name;
    private StudentType type;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String id, String name, StudentType type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.courses = new ArrayList<>();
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

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
    }
}

class Course {
    private String name;
    private CourseType type;
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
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

 class University {
    private LocalDate openingDate;
    private List<Course> courses;

public University() {
        this.courses = new ArrayList<>();
    }
    public University(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.courses = new ArrayList<>();
    }

    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
        this.openingDate = openingDate;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Adds a new course to the university if it doesn't already exist.
     * @param course The course to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        for (Course existing : courses) {
            if (existing.getName().equals(course.getName())) {
                return false;
            }
        }
        courses.add(course);
        return true;
    }

    /**
     * Enrolls a student in a course if the student has fewer than five courses and the course is valid.
     * @param student The student to enroll.
     * @param course The course to enroll in.
     * @return true if enrollment is successful, false otherwise.
     */
    public boolean enrollStudent(Student student, Course course) {
        if (student.getCourses().size() >= 5) {
            return false;
        }
        Course existingCourse = null;
        for (Course c : courses) {
            if (c.getName().equals(course.getName())) {
                existingCourse = c;
                break;
            }
        }
        if (existingCourse == null) {
            return false;
        }
        student.addCourse(existingCourse);
        existingCourse.addStudent(student);
        return true;
    }

    /**
     * Drops a course for a student if within the allowed period.
     * @param student The student dropping the course.
     * @param course The course to drop.
     * @param dropDate The date of dropping.
     * @return true if drop is successful, false otherwise.
     */
    public boolean dropCourse(Student student, Course course, LocalDate dropDate) {
        LocalDate allowedUntil = openingDate.plusDays(14);
        if (dropDate.isAfter(allowedUntil)) {
            return false;
        }
        Course existingCourse = null;
        for (Course c : courses) {
            if (c.getName().equals(course.getName())) {
                existingCourse = c;
                break;
            }
        }
        if (existingCourse == null) {
            return false;
        }
        existingCourse.removeStudent(student);
        student.removeCourse(existingCourse);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students in a course.
     * @param courseName The name of the course to count students in.
     * @return An array where the first element is the count of full-time students,
     * and the second element is the count of part-time students.
     */
    public int[] countStudentsInCourse(String courseName) {
        Course existingCourse = null;
        for (Course c : courses) {
            if (c.getName().equals(courseName)) {
                existingCourse = c;
                break;
            }
        }
        if (existingCourse == null) {
            return new int[]{0, 0};
        }
        int fullTime = 0;
        int partTime = 0;
        for (Student student : existingCourse.getStudents()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Counts the number of research-based and project-based courses.
     * @return An array where the first element is the count of research-based courses,
     * and the second element is the count of project-based courses.
     */
    public int[] countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH) {
                research++;
            } else {
                project++;
            }
        }
        return new int[]{research, project};
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:28:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

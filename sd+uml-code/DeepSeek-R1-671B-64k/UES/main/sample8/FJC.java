import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Date openingDate;

    public University(Date openingDate) {
        this.openingDate = openingDate;
    }

    /**
     * Adds a new course to the university's course list if it does not already exist.
     * @param course The course to add.
     * @return true if the course was added successfully; false if the course already exists or is null.
     */
    public boolean addCourse(Course course) {
        if (course == null || courses.contains(course)) {
            return false;
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a given course.
     * @param course The course to count students for.
     * @return An array where the first element is the number of full-time students and the second is part-time students. Returns [0, 0] if the course is invalid.
     */
    public int[] countStudentsByType(Course course) {
        if (course == null || !courses.contains(course)) {
            return new int[]{0, 0};
        }
        int fullTime = 0;
        int partTime = 0;
        for (Student student : course.getStudentsEnrolled()) {
            if (student.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new int[]{fullTime, partTime};
    }

    /**
     * Counts the number of research-based and project-based courses in the current semester.
     * @return An array where the first element is the research-based courses count and the second is project-based.
     */
    public int[] countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course c : courses) {
            if (c.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new int[]{research, project};
    }

    // Getters and setters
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

    public Date getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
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

    public Student(String name, String ID, StudentType type, University university) {
        this.name = name;
        this.ID = ID;
        this.type = type;
        this.university = university;
    }

    /**
     * Enrolls the student in a course if they are eligible and the course is valid.
     * @param course The course to enroll in.
     * @param currentDate The current date (not used in current logic).
     * @return true if enrollment is successful; false if the student is already enrolled in five courses,
     * the course is invalid, or the student is already enrolled in the course.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (course == null || currentDate == null || courses.size() >= 5) {
            return false;
        }
        if (courses.contains(course) || !university.getCourses().contains(course)) {
            return false;
        }
        courses.add(course);
        course.addStudent(this);
        return true;
    }

    /**
     * Drops a course if within the allowed period.
     * @param course The course to drop.
     * @param currentDate The date of the drop request.
     * @return true if the drop is successful; false if the course is not enrolled,
     * the current date is after the deadline, or parameters are null.
     */
    public boolean drop(Course course, Date currentDate) {
        if (course == null || currentDate == null || !courses.contains(course)) {
            return false;
        }

        Date openingDate = university.getOpeningDate();
        long deadlineMillis = openingDate.getTime() + 14 * 86400000L;
        Date deadline = new Date(deadlineMillis);

        if (currentDate.after(deadline)) {
            return false;
        }

        courses.remove(course);
        course.removeStudent(this);
        return true;
    }

    // Getters and setters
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
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Course {
    private String name;
    private CourseType type;
    private List<Student> studentsEnrolled = new ArrayList<>();

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    public void addStudent(Student student) {
        if (student != null && !studentsEnrolled.contains(student)) {
            studentsEnrolled.add(student);
        }
    }

    public void removeStudent(Student student) {
        studentsEnrolled.remove(student);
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

    // Getters and setters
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

    public List<Student> getStudentsEnrolled() {
        return studentsEnrolled;
    }

    public void setStudentsEnrolled(List<Student> studentsEnrolled) {
        this.studentsEnrolled = studentsEnrolled;
    }
}
/*=== COMPILE LOG ===
2025-06-27 15:11:59
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

import java.util.ArrayList;
import java.util.Calendar;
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
     * @param course The course to add
     * @return true if the course was added, false if it already exists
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
     * @param course The course to analyze
     * @return A Pair where the first element is the count of full-time students and the second is part-time students
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new Pair<>(0, 0);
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
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses in the current semester.
     * @return A Pair where the first element is the count of research-based courses and the second is project-based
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

    // Getters and setters
    public Date getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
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

    /**
     * Admits a student to the university and sets their university reference.
     * @param student The student to admit
     * @return true if the student was added, false if already present
     */
    public boolean admitStudent(Student student) {
        if (students.contains(student)) {
            return false;
        }
        students.add(student);
        student.setUniversity(this);
        return true;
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

    public Student(String name, String ID, StudentType type) {
        this.name = name;
        this.ID = ID;
        this.type = type;
    }

    /**
     * Enrolls the student in a course.
     * Checks if the student is already enrolled in fewer than five courses,
     * the course is valid (exists in the university's courses), and the student is not already enrolled in the course.
     * @param course The course to enroll in
     * @param currentDate The current date (not used in this method, but required by the model)
     * @return true if enrollment is successful, false otherwise
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5) {
            return false;
        }
        if (university == null || !university.getCourses().contains(course)) {
            return false;
        }
        if (courses.contains(course)) {
            return false;
        }
        courses.add(course);
        course.addStudent(this);
        return true;
    }

    /**
     * Drops a course by the student.
     * Checks if the current date is within the first two weeks (14 days) after the semester's opening date.
     * @param course The course to drop
     * @param currentDate The date when the drop is requested
     * @return true if the drop is successful, false otherwise
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course) || university == null) {
            return false;
        }

        Date openingDate = university.getOpeningDate();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(openingDate);
        calendar.add(Calendar.DAY_OF_YEAR, 14);
        Date deadline = calendar.getTime();

        if (currentDate.before(openingDate) || currentDate.after(deadline)) {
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
    private List<Student> students = new ArrayList<>();

    public Course(String name, CourseType type) {
        this.name = name;
        this.type = type;
    }

    public boolean addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
            return true;
        }
        return false;
    }

    public boolean removeStudent(Student student) {
        return students.remove(student);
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

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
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
2025-06-27 15:14:09
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

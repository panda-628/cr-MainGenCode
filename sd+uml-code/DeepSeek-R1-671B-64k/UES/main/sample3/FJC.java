import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Objects;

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

enum StudentType {
    PART_TIME, FULL_TIME
}

enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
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

    /**
     * Enrolls the student in a course if they haven't exceeded the course limit, the course is valid, and the current date is before the semester opening.
     * @param course The course to enroll in
     * @param currentDate The current date of enrollment
     * @return true if enrollment is successful, false otherwise
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5) return false;
        if (university == null || !university.getCourses().contains(course)) return false;
        Date openingDate = university.getOpenningDate();
        if (currentDate.compareTo(openingDate) >= 0) return false;
        courses.add(course);
        return true;
    }

    /**
     * Drops a course if the current date is within two weeks of the semester opening date.
     * @param course The course to drop
     * @param currentDate The current date of the drop request
     * @return true if the drop is successful and within the allowed period, false otherwise
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course)) return false;
        Date openingDate = university.getOpenningDate();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(openingDate);
        calendar.add(Calendar.DAY_OF_MONTH, 14);
        Date deadline = calendar.getTime();
        if (currentDate.after(deadline)) return false;
        courses.remove(course);
        return true;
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

class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Date openningDate;

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
        students.forEach(s -> s.setUniversity(this));
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public Date getOpenningDate() {
        return openningDate;
    }

    public void setOpenningDate(Date openningDate) {
        this.openningDate = openningDate;
    }

    /**
     * Adds a new course to the university if it doesn't already exist.
     * @param course The course to add
     * @return true if the course was added, false if it already exists
     */
    public boolean addCourse(Course course) {
        if (courses.contains(course)) return false;
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a specific course.
     * @param course The course to check
     * @return A Pair containing counts of full-time and part-time students, respectively. Returns (0,0) if the course does not exist.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) return new Pair<>(0, 0);
        int fullTime = 0, partTime = 0;
        for (Student student : students) {
            if (student.getCourses().contains(course)) {
                if (student.getType() == StudentType.FULL_TIME) fullTime++;
                else partTime++;
            }
        }
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses in the current semester.
     * @return A Pair containing counts of research-based and project-based courses, respectively.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0, project = 0;
        for (Course course : courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) research++;
            else project++;
        }
        return new Pair<>(research, project);
    }
}
/*=== COMPILE LOG ===
2025-06-27 15:16:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

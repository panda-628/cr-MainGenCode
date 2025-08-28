import java.util.*;
import java.util.concurrent.TimeUnit;

class Pair<A, B> {
    private A first;
    private B second;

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

class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Date openingDate;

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

    /**
     * Adds a new course to the university's current semester if it does not already exist.
     * @param course The course to add.
     * @return true if the course was added successfully; false if the course already exists.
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
     * @param course The course to analyze.
     * @return A Pair where the first element is the count of full-time students and the second is the count of part-time students. Returns (0,0) if the course is not offered by the university.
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
     * @return A Pair where the first element is the count of research-based courses and the second is the count of project-based courses.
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
        if (!students.contains(student)) {
            students.add(student);
            student.setUniversity(this);
        }
    }
}

enum StudentType {
    PART_TIME, FULL_TIME
}

class Student {
    private String name;
    private String ID;
    private StudentType type;
    private List<Course> courses = new ArrayList<>();
    private University university;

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
     * Enrolls the student in the specified course if the student has not exceeded the maximum course limit and the course is valid (part of the university's offerings).
     * @param course The course to enroll in.
     * @param currentDate The current date (not used in this implementation but retained as per model definition).
     * @return true if enrollment is successful; false if the course is invalid, the student is already enrolled, or the student has reached the maximum of five courses.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (university == null || course == null || courses.size() >= 5) {
            return false;
        }
        if (!university.getCourses().contains(course) || courses.contains(course)) {
            return false;
        }
        courses.add(course);
        course.getStudents().add(this);
        return true;
    }

    /**
     * Drops a course if the current date is within two weeks of the university's opening date.
     * @param course The course to drop.
     * @param currentDate The date on which the drop is attempted.
     * @return true if the course was successfully dropped; false if the current date is outside the allowed period or the student was not enrolled in the course.
     */
    public boolean drop(Course course, Date currentDate) {
        if (university == null || course == null || university.getOpeningDate() == null || currentDate == null) {
            return false;
        }
        Date openingDate = university.getOpeningDate();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(openingDate);
        calendar.add(Calendar.DAY_OF_YEAR, 14);
        Date deadline = calendar.getTime();
        if (currentDate.after(deadline)) {
            return false;
        }
        boolean removed = courses.remove(course);
        if (removed) {
            course.getStudents().remove(this);
        }
        return removed;
    }
}

enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
}

class Course {
    private String name;
    private CourseType type;
    private List<Student> students = new ArrayList<>();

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
/*=== COMPILE LOG ===
2025-06-27 15:12:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

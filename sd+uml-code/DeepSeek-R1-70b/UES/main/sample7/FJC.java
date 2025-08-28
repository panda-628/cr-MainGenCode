import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Calendar;

class Pair<F, S> {
    private F first;
    private S second;

    public Pair(F first, S second) {
        this.first = first;
        this.second = second;
    }

    public F getFirst() {
        return first;
    }

    public S getSecond() {
        return second;
    }
}

enum StudentType {
    PART_TIME,
    FULL_TIME
}

enum CourseType {
    RESEARCH_BASED,
    PROJECT_BASED
}

class Course {
    private String name;
    private CourseType type;
    private List<Student> students;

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
}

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
     * Enroll the student in a course if possible.
     * @param course The course to enroll in.
     * @param currentDate The current date.
     * @return True if enrollment is successful, false otherwise.
     */
    public boolean enroll(Course course, Date currentDate) {
        if (this.courses.size() >= 5) {
            return false;
        }
        if (course == null) {
            return false;
        }
        if (!this.university.getCourses().contains(course)) {
            return false;
        }
        this.courses.add(course);
        course.getStudents().add(this);
        return true;
    }

    /**
     * Drop a course if within the allowed period.
     * @param course The course to drop.
     * @param currentDate The current date.
     * @return True if drop is successful, false otherwise.
     */
    public boolean drop(Course course, Date currentDate) {
        if (course == null) {
            return false;
        }
        if (!this.courses.contains(course)) {
            return false;
        }
        Date openingDate = this.university.getOpeningDate();
        Calendar cal = Calendar.getInstance();
        cal.setTime(openingDate);
        cal.add(Calendar.DAY_OF_MONTH, 14);
        Date maxDate = cal.getTime();
        if (currentDate.after(maxDate)) {
            return false;
        }
        this.courses.remove(course);
        course.getStudents().remove(this);
        return true;
    }
}

class University {
    private List<Student> students;
    private List<Course> courses;
    private Date openingDate;

    public University(Date openingDate) {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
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

    public Date getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(Date openingDate) {
        this.openingDate = openingDate;
    }

    public void addStudent(Student student) {
        if (student != null) {
            this.students.add(student);
            student.setUniversity(this);
        }
    }

    /**
     * Add a new course to the university if it doesn't already exist.
     * @param course The course to add.
     * @return True if added successfully, false otherwise.
     */
    public boolean addCourse(Course course) {
        if (course == null) {
            return false;
        }
        String courseName = course.getName();
        for (Course c : this.courses) {
            if (c.getName().equals(courseName)) {
                return false;
            }
        }
        this.courses.add(course);
        return true;
    }

    /**
     * Count the number of full-time and part-time students in a course.
     * @param course The course to count students in.
     * @return A Pair where the first element is the count of full-time students,
     * and the second is the count of part-time students.
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        int fullTime = 0;
        int partTime = 0;
        if (course == null) {
            return new Pair<>(0, 0);
        }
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
     * Count the number of research-based and project-based courses.
     * @return A Pair where the first element is the count of research-based courses,
     * and the second is the count of project-based courses.
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course course : this.courses) {
            if (course.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new Pair<>(research, project);
    }
}
/*=== COMPILE LOG ===
2025-06-28 18:30:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

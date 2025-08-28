import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

 class University {
    private List<Student> students = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();
    private Date openingDate;

    /**
     * Adds a new course to the university's course list if it doesn't already exist.
     * @param course The course to add
     * @return true if the course was added successfully, false if the course already exists
     */
    public boolean addCourse(Course course) {
        for (Course c : courses) {
            if (c.getName().equals(course.getName()) && c.getType() == course.getType()) {
                return false;
            }
        }
        courses.add(course);
        return true;
    }

    /**
     * Counts the number of full-time and part-time students enrolled in a specific course.
     * @param course The course to analyze
     * @return A Pair containing full-time count as first value and part-time count as second
     */
    public Pair<Integer, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return new Pair<>(0, 0);
        }

        int fullTime = 0;
        int partTime = 0;
        for (Student s : course.getStudents()) {
            if (s.getType() == StudentType.FULL_TIME) {
                fullTime++;
            } else {
                partTime++;
            }
        }
        return new Pair<>(fullTime, partTime);
    }

    /**
     * Counts the number of research-based and project-based courses in the university.
     * @return A Pair containing research-based count as first value and project-based count as second
     */
    public Pair<Integer, Integer> countCoursesByType() {
        int research = 0;
        int project = 0;
        for (Course c : courses) {
            if (c.getType() == CourseType.RESEARCH_BASED) {
                research++;
            } else {
                project++;
            }
        }
        return new Pair<>(research, project);
    }

    // Getters and Setters
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { 
        this.students = students;
        for (Student s : students) {
            s.setUniversity(this);
        }
    }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
    public Date getOpeningDate() { return openingDate; }
    public void setOpeningDate(Date openingDate) { this.openingDate = openingDate; }

    public static class Pair<A, B> {
        private final A first;
        private final B second;

        public Pair(A first, B second) {
            this.first = first;
            this.second = second;
        }

        public A getFirst() { return first; }
        public B getSecond() { return second; }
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

    /**
     * Enrolls the student in a course if they haven't exceeded 5 courses and the course is valid.
     * @param course The course to enroll in
     * @param currentDate Not used in current logic (retained for model compliance)
     * @return true if enrollment succeeds, false otherwise
     */
    public boolean enroll(Course course, Date currentDate) {
        if (courses.size() >= 5) return false;
        if (university == null || !university.getCourses().contains(course)) return false;
        if (courses.contains(course)) return false;

        courses.add(course);
        course.getStudents().add(this);
        return true;
    }

    /**
     * Drops a course if within 14 days of the semester opening date.
     * @param course The course to drop
     * @param currentDate The date of the drop attempt
     * @return true if drop is successful, false if deadline passed or invalid parameters
     */
    public boolean drop(Course course, Date currentDate) {
        if (!courses.contains(course)) return false;
        if (university == null || university.getOpeningDate() == null) return false;

        Calendar cal = Calendar.getInstance();
        cal.setTime(university.getOpeningDate());
        cal.add(Calendar.DATE, 14);
        Date deadline = cal.getTime();

        if (currentDate.before(university.getOpeningDate()) || currentDate.after(deadline)) {
            return false;
        }

        courses.remove(course);
        course.getStudents().remove(this);
        return true;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getID() { return ID; }
    public void setID(String ID) { this.ID = ID; }
    public StudentType getType() { return type; }
    public void setType(StudentType type) { this.type = type; }
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
    public University getUniversity() { return university; }
    public void setUniversity(University university) { this.university = university; }
}

enum CourseType {
    RESEARCH_BASED, PROJECT_BASED
}

class Course {
    private String name;
    private CourseType type;
    private List<Student> students = new ArrayList<>();

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public CourseType getType() { return type; }
    public void setType(CourseType type) { this.type = type; }
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
}
/*=== COMPILE LOG ===
2025-06-27 15:13:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

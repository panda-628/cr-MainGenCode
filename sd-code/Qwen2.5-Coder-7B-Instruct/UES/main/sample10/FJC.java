import java.time.LocalDate;
import java.util.*;

 class Student {
    private String name;
    private String id;
    private String type;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String id, String type) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.courses = new ArrayList<>();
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

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    // Method to enroll in a course
    public boolean enrollInCourse(Course course) {
        if (courses.size() >= 5 || course == null) {
            return false;
        }
        courses.add(course);
        return true;
    }

    // Method to drop a course
    public boolean dropCourse(Course course) {
        return courses.remove(course);
    }
}

 class Course {
    private String id;
    private String name;
    private Type type;
    private List<Student> students;

public Course() {
        this.students = new ArrayList<>();
    }
    public Course(String id, String name, Type type) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.students = new ArrayList<>();
    }

    // Getters and Setters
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

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    // Method to add a student to the course
    public boolean addStudent(Student student) {
        if (students.size() >= 5 || student == null) {
            return false;
        }
        students.add(student);
        student.getCourses().add(this);
        return true;
    }

    // Method to remove a student from the course
    public boolean removeStudent(Student student) {
        if (students.remove(student)) {
            student.getCourses().remove(this);
            return true;
        }
        return false;
    }
}

enum Type {
    RESEARCH_BASED, PROJECT_BASED
}

 class University {
    private LocalDate openingDate;
    private List<Student> students;
    private List<Course> courses;
    private Semester currentSemester;

public University() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.currentSemester = new Semester();
    }
    public University(LocalDate openingDate) {
        this.openingDate = openingDate;
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.currentSemester = new Semester();
    }

    // Getters and Setters
    public LocalDate getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDate openingDate) {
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

    public Semester getCurrentSemester() {
        return currentSemester;
    }

    public void setCurrentSemester(Semester currentSemester) {
        this.currentSemester = currentSemester;
    }

    // Method to add a course
    public boolean addCourse(Course course) {
        if (courses.stream().anyMatch(c -> c.getId().equals(course.getId()))) {
            return false;
        }
        courses.add(course);
        currentSemester.addCourse(course);
        return true;
    }

    // Method to count full-time and part-time students in a course
    public Map<String, Integer> countStudentsByType(Course course) {
        if (!courses.contains(course)) {
            return Map.of("full-time", 0, "part-time", 0);
        }
        int fullTimeCount = 0;
        int partTimeCount = 0;
        for (Student student : course.getStudents()) {
            if ("full-time".equals(student.getType())) {
                fullTimeCount++;
            } else if ("part-time".equals(student.getType())) {
                partTimeCount++;
            }
        }
        return Map.of("full-time", fullTimeCount, "part-time", partTimeCount);
    }
}

 class Semester {
    private LocalDate startDate;
    private List<Course> courses;

    public Semester() {
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    // Method to add a course to the semester
    public void addCourse(Course course) {
        courses.add(course);
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:46:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

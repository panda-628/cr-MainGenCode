import java.util.*;

/**
 * Represents a classroom with its details.
 */
class Classroom {
    private String id;
    private int capacity;
    private int floor;
    private String block;

    // Constructor
public Classroom() {
    }
    public Classroom(String id, int capacity, int floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }
}

/**
 * Represents an instructor with their details and courses.
 */
class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

    // Constructor
public Instructor() {
        this.courses = new ArrayList<>();
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addInstructor(this); // Maintain bidirectional relationship
        }
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        course.removeInstructor(this); // Maintain bidirectional relationship
    }

    /**
     * Calculate the total number of students enrolled in all courses taught by this instructor.
     * @return The total number of students.
     */
    public int getTotalStudentsInCourses() {
        return courses.stream().mapToInt(Course::getEnrolledStudentsCount).sum();
    }

    /**
     * Calculate the remaining quota for all courses taught by this instructor.
     * @return The total remaining quota.
     */
    public int getRemainingQuotaInCourses() {
        return courses.stream().mapToInt(Course::getRemainingQuota).sum();
    }
}

/**
 * Represents a course with its details and enrolled students.
 */
class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> students;
    private Map<Student, Double> grades;

    // Constructor
public Course() {
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
        this.grades = new HashMap<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
        this.grades = new HashMap<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public List<String> getDays() {
        return days;
    }

    public void setDays(List<String> days) {
        this.days = days;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.addCourse(this); // Maintain bidirectional relationship
        }
    }

    public void removeInstructor(Instructor instructor) {
        instructors.remove(instructor);
        instructor.removeCourse(this); // Maintain bidirectional relationship
    }

    public List<Student> getStudents() {
        return students;
    }

    public void enrollStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
            student.enrollInCourse(this); // Maintain bidirectional relationship
        }
    }

    public void dropStudent(Student student) {
        students.remove(student);
        student.dropCourse(this); // Maintain bidirectional relationship
    }

    public int getEnrolledStudentsCount() {
        return students.size();
    }

    public int getRemainingQuota() {
        return classroom.getCapacity() - students.size();
    }

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return The average grade.
     */
    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double total = grades.values().stream().mapToDouble(Double::doubleValue).sum();
        return total / grades.size();
    }
}

/**
 * Represents a student with their details and enrolled courses.
 */
class Student {
    private String name;
    private String surname;
    private String id;
    private List<Course> courses;
    private Map<Course, Double> grades;

    // Constructor
public Student() {
        this.courses = new ArrayList<>();
        this.grades = new HashMap<>();
    }
    public Student(String name, String surname, String id) {
        this.name = name;
        this.surname = surname;
        this.id = id;
        this.courses = new ArrayList<>();
        this.grades = new HashMap<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void enrollInCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.enrollStudent(this); // Maintain bidirectional relationship
        }
    }

    public void dropCourse(Course course) {
        courses.remove(course);
        course.dropStudent(this); // Maintain bidirectional relationship
    }

    public void setGrade(Course course, double grade) {
        grades.put(course, grade);
    }

    public double getGrade(Course course) {
        return grades.getOrDefault(course, 0.0);
    }
}

/**
 * Represents an academic program with its courses.
 */
class AcademicProgram {
    private List<Course> courses;

    // Constructor
    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculate the total capacity of all classrooms used in the academic program.
     * @return The total classroom capacity.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                .map(Course::getClassroom)
                .mapToInt(Classroom::getCapacity)
                .sum();
    }

    /**
     * Find the total number of courses taught on a specific day.
     * @param day The day to filter courses.
     * @return The number of courses on the specified day.
     */
    public int getCoursesOnDay(String day) {
        return (int) courses.stream()
                .filter(course -> course.getDays().contains(day))
                .count();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:38:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

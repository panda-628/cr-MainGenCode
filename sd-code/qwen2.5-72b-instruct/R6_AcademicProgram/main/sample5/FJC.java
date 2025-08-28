import java.util.*;

/**
 * Represents a classroom in the academic program.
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
 * Represents an instructor in the academic program.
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
            course.addInstructor(this);
        }
    }

    public void removeCourse(Course course) {
        if (courses.contains(course)) {
            courses.remove(course);
            course.removeInstructor(this);
        }
    }
}

/**
 * Represents a course in the academic program.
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
    private int quota;

    // Constructor
public Course() {
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.quota = quota;
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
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
        }
    }

    public void removeInstructor(Instructor instructor) {
        if (instructors.contains(instructor)) {
            instructors.remove(instructor);
        }
    }

    public List<Student> getStudents() {
        return students;
    }

    public void enrollStudent(Student student) {
        if (!students.contains(student) && students.size() < quota) {
            students.add(student);
            student.enrollCourse(this);
        }
    }

    public void dropStudent(Student student) {
        if (students.contains(student)) {
            students.remove(student);
            student.dropCourse(this);
        }
    }

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public int getRemainingQuota() {
        return quota - students.size();
    }
}

/**
 * Represents a student in the academic program.
 */
class Student {
    private String name;
    private String surname;
    private List<Course> enrolledCourses;
    private Map<Course, Double> grades;

    // Constructor
public Student() {
        this.enrolledCourses = new ArrayList<>();
        this.grades = new HashMap<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrolledCourses = new ArrayList<>();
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

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void enrollCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    public void dropCourse(Course course) {
        if (enrolledCourses.contains(course)) {
            enrolledCourses.remove(course);
        }
    }

    public Map<Course, Double> getGrades() {
        return grades;
    }

    public void setGrade(Course course, double grade) {
        grades.put(course, grade);
    }
}

/**
 * Represents the academic program.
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
        if (courses.contains(course)) {
            courses.remove(course);
        }
    }

    /**
     * Calculate the total capacity of all classrooms used in the academic program.
     * @return Total capacity of all classrooms.
     */
    public int calculateTotalClassroomCapacity() {
        return courses.stream()
                .map(Course::getClassroom)
                .mapToInt(Classroom::getCapacity)
                .sum();
    }

    /**
     * Determine the total number of students enrolled in all courses of a specific instructor.
     * @param instructor The instructor whose courses are considered.
     * @return Total number of students enrolled in the instructor's courses.
     */
    public int calculateTotalStudentsInInstructorCourses(Instructor instructor) {
        return instructor.getCourses().stream()
                .mapToInt(course -> course.getStudents().size())
                .sum();
    }

    /**
     * Calculate the average grade of students enrolled in a specific course.
     * @param course The course for which the average grade is calculated.
     * @return Average grade of students in the course.
     */
    public double calculateAverageGradeInCourse(Course course) {
        List<Student> students = course.getStudents();
        if (students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToDouble(student -> student.getGrades().getOrDefault(course, 0.0))
                .average()
                .orElse(0.0);
    }

    /**
     * Find the total number of courses in the academic program that are taught on a given day.
     * @param day The day for which the courses are counted.
     * @return Number of courses on the specified day.
     */
    public int countCoursesOnSpecificDay(String day) {
        return (int) courses.stream()
                .filter(course -> course.getDays().contains(day))
                .count();
    }

    /**
     * Calculate the remaining quota for all courses taught by a specific instructor.
     * @param instructor The instructor whose courses are considered.
     * @return Total remaining quota in the instructor's courses.
     */
    public int calculateRemainingQuotaInInstructorCourses(Instructor instructor) {
        return instructor.getCourses().stream()
                .mapToInt(Course::getRemainingQuota)
                .sum();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:35:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

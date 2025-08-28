import java.util.*;

/**
 * Represents a classroom with its details.
 */
class Classroom {
    private String classroomId;
    private int capacity;
    private int floor;
    private String block;

    // Constructor
public Classroom() {
    }
    public Classroom(String classroomId, int capacity, int floor, String block) {
        this.classroomId = classroomId;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and Setters
    public String getClassroomId() {
        return classroomId;
    }

    public void setClassroomId(String classroomId) {
        this.classroomId = classroomId;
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
 * Represents an instructor with personal details and associated courses.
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
        courses.remove(course);
        course.removeInstructor(this);
    }
}

/**
 * Represents a course with details like name, code, schedule, classroom, and instructors.
 */
class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private Map<Student, Double> studentGrades; // Maps students to their grades
    private int quotaLimit;

    // Constructor
public Course() {
        this.instructors = new ArrayList<>();
        this.studentGrades = new HashMap<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom, int quotaLimit) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.studentGrades = new HashMap<>();
        this.quotaLimit = quotaLimit;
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
            instructor.addCourse(this);
        }
    }

    public void removeInstructor(Instructor instructor) {
        instructors.remove(instructor);
        instructor.removeCourse(this);
    }

    public Map<Student, Double> getStudentGrades() {
        return studentGrades;
    }

    public void enrollStudent(Student student) {
        if (studentGrades.size() < quotaLimit && !studentGrades.containsKey(student)) {
            studentGrades.put(student, 0.0); // Default grade is 0.0
        }
    }

    public void dropStudent(Student student) {
        studentGrades.remove(student);
    }

    public int getQuotaLimit() {
        return quotaLimit;
    }

    public void setQuotaLimit(int quotaLimit) {
        this.quotaLimit = quotaLimit;
    }

    /**
     * Calculates the remaining quota for this course.
     * @return The remaining quota as an integer.
     */
    public int calculateRemainingQuota() {
        return quotaLimit - studentGrades.size();
    }
}

/**
 * Represents a student with enrollment details and grades.
 */
class Student {
    private String name;
    private String surname;
    private List<Course> courses;

    // Constructor
public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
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

    public List<Course> getCourses() {
        return courses;
    }

    public void enrollInCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.enrollStudent(this);
        }
    }

    public void dropCourse(Course course) {
        courses.remove(course);
        course.dropStudent(this);
    }
}

/**
 * Represents the academic program with courses.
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
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return Total classroom capacity as an integer.
     */
    public int calculateTotalClassroomCapacity() {
        int totalCapacity = 0;
        Set<Classroom> uniqueClassrooms = new HashSet<>();
        for (Course course : courses) {
            uniqueClassrooms.add(course.getClassroom());
        }
        for (Classroom classroom : uniqueClassrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Determines the total number of students enrolled in all courses of a specific instructor.
     * @param instructor The instructor whose courses are considered.
     * @return Total number of students as an integer.
     */
    public int calculateNumberOfStudentsInInstructorCourses(Instructor instructor) {
        int totalStudents = 0;
        for (Course course : instructor.getCourses()) {
            totalStudents += course.getStudentGrades().size();
        }
        return totalStudents;
    }

    /**
     * Calculates the average grade of students enrolled in a specific course.
     * @param course The course for which the average grade is calculated.
     * @return Average grade as a double.
     */
    public double calculateAverageGradeInCourse(Course course) {
        Map<Student, Double> grades = course.getStudentGrades();
        if (grades.isEmpty()) {
            return 0.0;
        }
        double totalGrades = 0.0;
        for (double grade : grades.values()) {
            totalGrades += grade;
        }
        return totalGrades / grades.size();
    }

    /**
     * Finds the total number of courses in the academic program that are taught on a given day.
     * @param day The day to check.
     * @return Number of courses on the specified day as an integer.
     */
    public int calculateNumberOfCoursesOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the remaining quota for all courses of a specific instructor.
     * @param instructor The instructor whose courses are considered.
     * @return Remaining quota as an integer.
     */
    public int calculateRemainingQuotaInInstructorCourses(Instructor instructor) {
        int remainingQuota = 0;
        for (Course course : instructor.getCourses()) {
            remainingQuota += course.calculateRemainingQuota();
        }
        return remainingQuota;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:33:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

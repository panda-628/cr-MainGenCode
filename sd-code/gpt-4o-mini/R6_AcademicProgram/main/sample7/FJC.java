import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Represents a classroom with capacity and location details.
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

    public int getCapacity() {
        return capacity;
    }

    public int getFloor() {
        return floor;
    }

    public String getBlock() {
        return block;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    public void setBlock(String block) {
        this.block = block;
    }
}

// Represents a student who can enroll in courses.
class Student {
    private String name;
    private String surname;
    private Map<Course, Integer> grades = new HashMap<>();

    // Constructor
public Student() {
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public void enrollInCourse(Course course) {
        course.addStudent(this);
    }

    public void dropCourse(Course course) {
        course.removeStudent(this);
    }

    public void addGrade(Course course, int grade) {
        grades.put(course, grade);
    }

    public Map<Course, Integer> getGrades() {
        return grades;
    }
}

// Represents an instructor responsible for teaching courses.
class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    // Constructor
public Instructor() {
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
        course.setInstructor(this);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        course.setInstructor(null);
    }

    public int getTotalStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrolledStudents().size();
        }
        return total;
    }

    public int getRemainingQuota() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += (course.getCapacity() - course.getEnrolledStudents().size());
        }
        return remaining;
    }
}

// Represents a course that students can enroll in.
class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private Instructor instructor;
    private List<Student> enrolledStudents = new ArrayList<>();

    // Constructor
public Course() {
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public int getCapacity() {
        return classroom.getCapacity();
    }

    public void addStudent(Student student) {
        if (enrolledStudents.size() < classroom.getCapacity()) {
            enrolledStudents.add(student);
        }
    }

    public void removeStudent(Student student) {
        enrolledStudents.remove(student);
    }

    public double getAverageGrade() {
        if (enrolledStudents.isEmpty()) return 0.0;

        double total = 0.0;
        for (Student student : enrolledStudents) {
            total += student.getGrades().getOrDefault(this, 0);
        }
        return total / enrolledStudents.size();
    }
}

// Represents the overall academic program containing courses and classrooms.
class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;

    // Constructor
    public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.classrooms = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addClassroom(Classroom classroom) {
        classrooms.add(classroom);
    }

    /**
     * Calculate the total capacity of all classrooms used in the academic program.
     * @return Total capacity of all classrooms.
     */
    public int totalClassroomCapacity() {
        int totalCapacity = 0;
        for (Classroom classroom : classrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Find the total number of courses in the academic program that are taught on a given day.
     * @param day The day to check for courses (e.g., "Monday").
     * @return The number of courses taught on the specified day.
     */
    public int coursesOnSpecificDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                count++;
            }
        }
        return count;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:12:23
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R6_AcademicProgram_sample7\src\FJC.java:251: 错误: 找不到符号
            if (course.getDays().contains(day)) {
                      ^
  符号:   方法 getDays()
  位置: 类型为Course的变量 course
1 个错误
=== END COMPILE LOG ===*/

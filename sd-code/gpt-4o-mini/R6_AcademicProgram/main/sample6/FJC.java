import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Represents an academic program containing multiple courses and classrooms
 class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.classrooms = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Classroom> getClassrooms() {
        return classrooms;
    }

    public void setClassrooms(List<Classroom> classrooms) {
        this.classrooms = classrooms;
    }

    /**
     * Calculate the total capacity of all classrooms used in the Academic Program.
     * @return Total classroom capacity.
     */
    public int totalClassroomCapacity() {
        int totalCapacity = 0;
        for (Classroom classroom : classrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Find total number of courses on a specific day in the Academic Program.
     * @param day The day of the week to check for courses.
     * @return The number of courses scheduled on the specified day.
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

// Represents a course with details about instructors and students
class Course {
    private String courseName;
    private String courseCode;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> enrolledStudents;
    private List<Double> grades;

public Course() {
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
        this.grades = new ArrayList<>();
    }
    public Course(String courseName, String courseCode, String startTime, String endTime, List<String> days, Classroom classroom) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
        this.grades = new ArrayList<>();
    }

    // Getters and Setters
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }

    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }

    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }

    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }

    public List<String> getDays() { return days; }
    public void setDays(List<String> days) { this.days = days; }

    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }

    public List<Instructor> getInstructors() { return instructors; }
    public void addInstructor(Instructor instructor) {
        instructors.add(instructor);
        instructor.addCourse(this);
    }

    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    public void enrollStudent(Student student) {
        enrolledStudents.add(student);
        student.addCourse(this);
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return The average grade of the students.
     */
    public double averageStudentGrade() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0.0;
        for (Double grade : grades) {
            sum += grade;
        }
        return sum / grades.size();
    }

    /**
     * Get the number of students enrolled in this course.
     * @return The total number of enrolled students.
     */
    public int getEnrolledStudentCount() {
        return enrolledStudents.size();
    }
}

// Represents a classroom with its details
class Classroom {
    private String classroomId;
    private int capacity;
    private int floor;
    private String block;

public Classroom() {
    }
    public Classroom(String classroomId, int capacity, int floor, String block) {
        this.classroomId = classroomId;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and Setters
    public String getClassroomId() { return classroomId; }
    public void setClassroomId(String classroomId) { this.classroomId = classroomId; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }

    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }
}

// Represents an instructor with details and their courses
class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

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
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }

    public List<Course> getCourses() { return courses; }

    /**
     * Add a course to the instructor's list.
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Remove a course from the instructor's list.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculate the total number of students in the instructor's courses.
     * @return Total number of students enrolled across all courses.
     */
    public int totalStudentsInCourses() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrolledStudentCount();
        }
        return total;
    }

    /**
     * Calculate the remaining quota for all courses of this Instructor.
     * @return Remaining quota for all courses.
     */
    public int remainingQuota() {
        int totalQuota = 0;
        for (Course course : courses) {
            totalQuota += course.getClassroom().getCapacity() - course.getEnrolledStudentCount();
        }
        return totalQuota;
    }
}

// Represents a student with their details and enrolled courses
class Student {
    private String name;
    private String surname;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public List<Course> getCourses() { return courses; }

    /**
     * Enroll in a course.
     * @param course The course to enroll in.
     */
    public void addCourse(Course course) {
        courses.add(course);
        course.enrollStudent(this);
    }

    /**
     * Drop a course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        courses.remove(course);
        course.getEnrolledStudents().remove(this);
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:34:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

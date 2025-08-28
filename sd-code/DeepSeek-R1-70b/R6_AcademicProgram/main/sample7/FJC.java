import java.util.*;

/**
 * Represents an Academic Program in the Software Engineering Department.
 */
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
     * Calculates the total capacity of all classrooms in the academic program.
     * @return The total capacity of all classrooms.
     */
    public int totalClassroomCapacity() {
        int total = 0;
        for (Classroom classroom : classrooms) {
            total += classroom.getCapacity();
        }
        return total;
    }

    /**
     * Counts the number of courses taught on a specific day.
     * @param day The day to check.
     * @return The number of courses on the specified day.
     */
    public int countCoursesOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                count++;
            }
        }
        return count;
    }
}

/**
 * Represents a Classroom with specific attributes.
 */
class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

public Classroom() {
    }
    public Classroom(String id, int capacity, String floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public String getFloor() { return floor; }
    public void setFloor(String floor) { this.floor = floor; }
    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }
}

/**
 * Represents an Instructor with their details and course management abilities.
 */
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
    public void setCourses(List<Course> courses) { this.courses = courses; }

    /**
     * Determines the total number of students enrolled in all courses of this instructor.
     * @return The total number of students.
     */
    public int getNumberOfStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrolledStudents().size();
        }
        return total;
    }

    /**
     * Calculates the remaining quota for all courses of this instructor.
     * @return The total remaining quota.
     */
    public int getRemainingQuota() {
        int total = 0;
        for (Course course : courses) {
            total += (course.getQuota() - course.getEnrolledStudents().size());
        }
        return total;
    }

    public void addCourse(Course course) {
        this.courses.add(course);
        course.getInstructors().add(this);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
        course.getInstructors().remove(this);
    }
}

/**
 * Represents a Course with its properties and management methods.
 */
class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private int quota;
    private List<Student> enrolledStudents;
    private int weeklyHours;

public Course() {
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
        this.weeklyHours = 0;
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.quota = quota;
        this.enrolledStudents = new ArrayList<>();
        this.weeklyHours = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    public List<String> getDays() { return days; }
    public void setDays(List<String> days) { this.days = days; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public List<Instructor> getInstructors() { return instructors; }
    public void setInstructors(List<Instructor> instructors) { this.instructors = instructors; }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    public void setEnrolledStudents(List<Student> enrolledStudents) { this.enrolledStudents = enrolledStudents; }
    public int getWeeklyHours() { return weeklyHours; }
    public void setWeeklyHours(int weeklyHours) { this.weeklyHours = weeklyHours; }

    /**
     * Enrolls a student in this course if quota permits.
     * @param student The student to enroll.
     * @return True if enrollment was successful, false otherwise.
     */
    public boolean enrollStudent(Student student) {
        if (enrolledStudents.size() < quota) {
            enrolledStudents.add(student);
            student.enrollInCourse(this);
            return true;
        }
        return false;
    }

    /**
     * Removes a student from this course.
     * @param student The student to drop.
     */
    public void dropStudent(Student student) {
        enrolledStudents.remove(student);
        student.dropCourse(this);
    }

    /**
     * Calculates the average grade of students in this course.
     * @return The average grade, or 0 if no students are enrolled.
     */
    public double calculateAverageGrade() {
        if (enrolledStudents.isEmpty()) return 0.0;
        double sum = 0;
        for (Student student : enrolledStudents) {
            sum += student.getGrade(this);
        }
        return sum / enrolledStudents.size();
    }
}

/**
 * Represents a Student with their course enrollment and grade tracking.
 */
class Student {
    private String name;
    private String surname;
    private List<Course> enrolledCourses;
    private Map<Course, Double> grades;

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
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    public void setEnrolledCourses(List<Course> enrolledCourses) { this.enrolledCourses = enrolledCourses; }
    public Map<Course, Double> getGrades() { return grades; }
    public void setGrades(Map<Course, Double> grades) { this.grades = grades; }

    public void enrollInCourse(Course course) {
        enrolledCourses.add(course);
        grades.put(course, 0.0);
    }

    public void dropCourse(Course course) {
        enrolledCourses.remove(course);
        grades.remove(course);
    }

    public double getGrade(Course course) {
        return grades.getOrDefault(course, 0.0);
    }

    public void setGrade(Course course, double grade) {
        if (enrolledCourses.contains(course)) {
            grades.put(course, grade);
        }
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:09:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

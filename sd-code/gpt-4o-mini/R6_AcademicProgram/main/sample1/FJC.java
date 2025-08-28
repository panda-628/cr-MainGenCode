import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an academic program consisting of courses and classrooms.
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

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Classroom> getClassrooms() {
        return classrooms;
    }

    public void addClassroom(Classroom classroom) {
        classrooms.add(classroom);
    }

    /**
     * Calculate the total capacity of all classrooms used in the academic program.
     * @return The total capacity of all classrooms.
     */
    public int totalClassroomCapacity() {
        int totalCapacity = 0;
        for (Classroom classroom : classrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }
}

/**
 * Represents a course with details about its schedule, instructors, and enrolled students.
 */
class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private Instructor instructor;
    private List<Student> enrolledStudents;
    private int quota;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom, Instructor instructor, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructor = instructor;
        this.enrolledStudents = new ArrayList<>();
        this.quota = quota;

        // Add this course to the instructor's course list
        instructor.addCourse(this);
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

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        this.instructor = instructor;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    /**
     * Enroll a student in this course.
     * @param student The student to enroll.
     * @return A message indicating success or failure.
     */
    public String enrollStudent(Student student) {
        if (enrolledStudents.size() < quota) {
            enrolledStudents.add(student);
            student.addCourse(this);
            return "Student enrolled successfully.";
        } else {
            return "Course quota reached. Cannot enroll student.";
        }
    }

    /**
     * Drop a student from this course.
     * @param student The student to drop.
     * @return A message indicating success or failure.
     */
    public String dropStudent(Student student) {
        if (enrolledStudents.remove(student)) {
            student.removeCourse(this);
            return "Student dropped successfully.";
        } else {
            return "Student not enrolled in this course.";
        }
    }

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return The average grade of students.
     */
    public double averageStudentGrade() {
        if (enrolledStudents.isEmpty()) {
            return 0.0;
        }
        double totalGrade = 0.0;
        for (Student student : enrolledStudents) {
            totalGrade += student.getGradeForCourse(this);
        }
        return totalGrade / enrolledStudents.size();
    }
}

/**
 * Represents a classroom in the academic program.
 */
class Classroom {
    private String id;
    private int capacity;
    private int floor;
    private String block;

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
 * Represents an instructor who teaches courses.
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
        courses.add(course);
    }

    /**
     * Determine the total number of students enrolled in all courses taught by this instructor.
     * @return The total number of students.
     */
    public int totalStudentsInCourses() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrolledStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses taught by this instructor.
     * @return The total remaining quota.
     */
    public int remainingQuotaInCourses() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += (course.getQuota() - course.getEnrolledStudents().size());
        }
        return remainingQuota;
    }
}

/**
 * Represents a student who can enroll in courses and receive grades.
 */
class Student {
    private String name;
    private String surname;
    private Map<Course, Double> grades;
    private List<Course> enrolledCourses;

public Student() {
        this.grades = new HashMap<>();
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.grades = new HashMap<>();
        this.enrolledCourses = new ArrayList<>();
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

    public void addCourse(Course course) {
        enrolledCourses.add(course);
    }

    public void removeCourse(Course course) {
        enrolledCourses.remove(course);
    }

    /**
     * Assign a grade for a specific course.
     * @param course The course for which the grade is assigned.
     * @param grade The grade to assign.
     */
    public void assignGradeForCourse(Course course, double grade) {
        grades.put(course, grade);
    }

    /**
     * Retrieve the grade for a specific course.
     * @param course The course for which the grade is requested.
     * @return The grade for the course, or 0.0 if not assigned.
     */
    public double getGradeForCourse(Course course) {
        return grades.getOrDefault(course, 0.0);
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:32:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }
    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }
}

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

    public void addCourse(Course course) {
        courses.add(course);
        course.setInstructor(this);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        course.setInstructor(null);
    }
}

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
    private List<Double> studentGrades;

public Course() {
        this.enrolledStudents = new ArrayList<>();
        this.studentGrades = new ArrayList<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.enrolledStudents = new ArrayList<>();
        this.quota = quota;
        this.studentGrades = new ArrayList<>();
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
    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }
    
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    
    public void enrollStudent(Student student) {
        if (enrolledStudents.size() < quota) {
            enrolledStudents.add(student);
            student.addCourse(this);
        }
    }

    public void dropStudent(Student student) {
        enrolledStudents.remove(student);
        student.removeCourse(this);
    }

    public void addGrade(double grade) {
        studentGrades.add(grade);
    }

    public double getAverageGrade() {
        if (studentGrades.isEmpty()) return 0;
        double sum = 0;
        for (double grade : studentGrades) {
            sum += grade;
        }
        return sum / studentGrades.size();
    }
}

class Student {
    private String name;
    private String surname;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrolledCourses = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }

    public void addCourse(Course course) {
        enrolledCourses.add(course);
    }

    public void removeCourse(Course course) {
        enrolledCourses.remove(course);
    }
}

class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;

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
     * Calculate the total capacity of all classrooms used in the Academic Program.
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
     * Determine the total number of students enrolled in all courses of a specific Instructor.
     * @param instructor The instructor whose courses are checked.
     * @return Total number of students enrolled in the instructor's courses.
     */
    public int numberOfStudentsInInstructorsCourses(Instructor instructor) {
        int totalStudents = 0;
        for (Course course : instructor.getCourses()) {
            totalStudents += course.getEnrolledStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the average grade of students enrolled in a specific Course within the Academic Program.
     * @param course The course to calculate the average grade for.
     * @return Average grade of the enrolled students.
     */
    public double averageStudentGradeInCourse(Course course) {
        return course.getAverageGrade();
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day to check for courses.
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

    /**
     * Calculate the remaining quota for all courses of a specific Instructor.
     * @param instructor The instructor whose courses are checked.
     * @return Total remaining quota for the instructor's courses.
     */
    public int remainingQuotaInInstructorsCourses(Instructor instructor) {
        int totalRemainingQuota = 0;
        for (Course course : instructor.getCourses()) {
            totalRemainingQuota += course.getQuota() - course.getEnrolledStudents().size();
        }
        return totalRemainingQuota;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:23:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

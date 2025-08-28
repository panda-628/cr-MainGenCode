import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an academic program containing courses.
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
     * Calculate the total capacity of all classrooms used in the Academic Program.
     * @return Total capacity of all classrooms.
     */
    public int calculateTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Classroom classroom : classrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day to check for courses.
     * @return The number of courses on the specified day.
     */
    public int getCoursesOnDay(String day) {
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
 * Represents a course in an academic program.
 */
class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.enrolledStudents = new ArrayList<>();
    }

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

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return The average grade of enrolled students.
     */
    public double calculateAverageGrade() {
        if (enrolledStudents.isEmpty()) {
            return 0.0;
        }
        double totalGrades = 0.0;
        for (Student student : enrolledStudents) {
            totalGrades += student.getGrade(this);
        }
        return totalGrades / enrolledStudents.size();
    }

    /**
     * Get the count of enrolled students in this course.
     * @return The number of enrolled students.
     */
    public int getEnrolledStudentsCount() {
        return enrolledStudents.size();
    }
}

/**
 * Represents a classroom within an academic program.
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

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Determine the total number of students enrolled in all courses of this instructor.
     * @return The total number of students in all courses.
     */
    public int getStudentsInCourses() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrolledStudentsCount();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses taught by this instructor.
     * @return The total remaining quota.
     */
    public int calculateRemainingQuota() {
        int totalQuota = 0;
        for (Course course : courses) {
            totalQuota += course.getClassroom().getCapacity() - course.getEnrolledStudentsCount();
        }
        return totalQuota;
    }
}

/**
 * Represents a student in the academic program.
 */
class Student {
    private String name;
    private String surname;
    private Map<Course, Double> grades;

public Student() {
        this.grades = new HashMap<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.grades = new HashMap<>();
    }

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

    /**
     * Get the grade of this student in a specific course.
     * @param course The course to get the grade for.
     * @return The grade of the student in the course.
     */
    public double getGrade(Course course) {
        return grades.getOrDefault(course, 0.0);
    }

    /**
     * Enroll this student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        course.getEnrolledStudents().add(this);
        // Additional logic to handle enrollment if necessary
    }

    /**
     * Drop a course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        course.getEnrolledStudents().remove(this);
        // Additional logic to handle dropping if necessary
    }

    /**
     * Set the grade for a specific course.
     * @param course The course for which to set the grade.
     * @param grade The grade to set.
     */
    public void setGrade(Course course, double grade) {
        grades.put(course, grade);
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:31:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

import java.util.*;

/**
 * Represents a classroom with attributes such as ID, capacity, floor, and block.
 */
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
 * Represents an instructor with attributes such as name, surname, title, specialty, and a list of courses.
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

    /**
     * Adds a course to the instructor's list and updates the course's instructor reference.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.setInstructor(this);
        }
    }

    /**
     * Removes a course from the instructor's list and clears the course's instructor reference.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        if (courses.contains(course)) {
            courses.remove(course);
            course.setInstructor(null);
        }
    }

    /**
     * Calculates the total number of students enrolled in all courses taught by this instructor.
     * @return Total number of students in the instructor's courses.
     */
    public int getTotalStudentsInCourses() {
        return courses.stream().mapToInt(Course::getEnrolledStudentsCount).sum();
    }

    /**
     * Calculates the remaining quota for all courses taught by this instructor.
     * @return Total remaining quota across all courses.
     */
    public int getRemainingQuotaInCourses() {
        return courses.stream().mapToInt(Course::getRemainingQuota).sum();
    }
}

/**
 * Represents a course with attributes such as name, code, schedule, classroom, instructor, and enrolled students.
 */
class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private Instructor instructor;
    private int quota;
    private List<Student> enrolledStudents;

public Course() {
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.quota = quota;
        this.enrolledStudents = new ArrayList<>();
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

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    /**
     * Enrolls a student in the course if there is available quota.
     * @param student The student to enroll.
     * @return True if enrollment is successful, false otherwise.
     */
    public boolean enrollStudent(Student student) {
        if (enrolledStudents.size() < quota && !enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
            student.addCourse(this);
            return true;
        }
        return false;
    }

    /**
     * Drops a student from the course.
     * @param student The student to drop.
     */
    public void dropStudent(Student student) {
        if (enrolledStudents.contains(student)) {
            enrolledStudents.remove(student);
            student.dropCourse(this);
        }
    }

    /**
     * Returns the number of enrolled students.
     * @return Number of enrolled students.
     */
    public int getEnrolledStudentsCount() {
        return enrolledStudents.size();
    }

    /**
     * Returns the remaining quota for the course.
     * @return Remaining quota.
     */
    public int getRemainingQuota() {
        return quota - enrolledStudents.size();
    }

    /**
     * Calculates the average grade of students enrolled in the course.
     * @return Average grade of students.
     */
    public double calculateAverageGrade() {
        if (enrolledStudents.isEmpty()) {
            return 0.0;
        }
        return enrolledStudents.stream().mapToInt(Student::getGrade).average().orElse(0.0);
    }
}

/**
 * Represents a student with attributes such as name, surname, and a list of enrolled courses.
 */
class Student {
    private String name;
    private String surname;
    private List<Course> enrolledCourses;
    private int grade;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrolledCourses = new ArrayList<>();
        this.grade = 0; // Default grade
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

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    /**
     * Adds a course to the student's list and updates the course's enrollment list.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    /**
     * Drops a course from the student's list and updates the course's enrollment list.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        if (enrolledCourses.contains(course)) {
            enrolledCourses.remove(course);
        }
    }
}

/**
 * Represents the academic program with a list of courses.
 */
class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    // Getters and Setters
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Adds a course to the academic program.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    /**
     * Removes a course from the academic program.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        if (courses.contains(course)) {
            courses.remove(course);
        }
    }

    /**
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return Total classroom capacity.
     */
    public int calculateTotalClassroomCapacity() {
        return courses.stream()
                .map(Course::getClassroom)
                .mapToInt(Classroom::getCapacity)
                .sum();
    }

    /**
     * Finds the number of courses taught on a specific day in the academic program.
     * @param day The day to check.
     * @return Number of courses on the specified day.
     */
    public int countCoursesOnDay(String day) {
        return (int) courses.stream()
                .filter(course -> course.getDays().contains(day))
                .count();
    }
}

// Example usage
 class Main {
public Main() {
    }
    public static void main(String[] args) {
        // Create instances and test functionality
        Classroom classroom1 = new Classroom("C101", 50, 1, "A");
        Instructor instructor1 = new Instructor("John", "Doe", "Prof.", "Software Engineering");
        Course course1 = new Course("Software Design", "SE101", "09:00", "11:00", Arrays.asList("Monday", "Wednesday"), classroom1, 30);

        AcademicProgram program = new AcademicProgram();
        program.addCourse(course1);

        System.out.println("Total Classroom Capacity: " + program.calculateTotalClassroomCapacity());
        System.out.println("Courses on Monday: " + program.countCoursesOnDay("Monday"));
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:35:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

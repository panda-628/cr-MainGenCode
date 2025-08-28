import java.util.*;

/**
 * Represents a classroom in the academic program.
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
     * Adds a course to the instructor's list.
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.getInstructors().add(this); // Maintain bidirectional relationship
        }
    }

    /**
     * Removes a course from the instructor's list.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        if (courses.contains(course)) {
            courses.remove(course);
            course.getInstructors().remove(this); // Maintain bidirectional relationship
        }
    }

    /**
     * Calculates the total number of students in all courses taught by this instructor.
     * @return Total number of students.
     */
    public int getTotalStudentsInCourses() {
        return courses.stream()
                .mapToInt(Course::getEnrolledStudentsCount)
                .sum();
    }

    /**
     * Calculates the remaining quota in all courses taught by this instructor.
     * @return Remaining quota across all courses.
     */
    public int getRemainingQuotaInCourses() {
        return courses.stream()
                .mapToInt(Course::getRemainingQuota)
                .sum();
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

public Course() {
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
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

    public List<Student> getStudents() {
        return students;
    }

    /**
     * Enrolls a student in the course if there is remaining quota.
     * @param student The student to enroll.
     * @return True if enrollment is successful, false otherwise.
     */
    public boolean enrollStudent(Student student) {
        if (students.size() < classroom.getCapacity()) {
            students.add(student);
            student.getCourses().add(this); // Maintain bidirectional relationship
            return true;
        }
        return false;
    }

    /**
     * Drops a student from the course.
     * @param student The student to drop.
     */
    public void dropStudent(Student student) {
        if (students.contains(student)) {
            students.remove(student);
            student.getCourses().remove(this); // Maintain bidirectional relationship
        }
    }

    /**
     * Calculates the average grade of students in the course.
     * @return Average grade of students.
     */
    public double calculateAverageGrade() {
        if (students.isEmpty()) {
            return 0.0;
        }
        return students.stream()
                .mapToInt(Student::getGrade)
                .average()
                .orElse(0.0);
    }

    /**
     * Returns the number of enrolled students in the course.
     * @return Number of enrolled students.
     */
    public int getEnrolledStudentsCount() {
        return students.size();
    }

    /**
     * Returns the remaining quota in the course.
     * @return Remaining quota.
     */
    public int getRemainingQuota() {
        return classroom.getCapacity() - students.size();
    }
}

/**
 * Represents a student in the academic program.
 */
class Student {
    private String id;
    private String name;
    private List<Course> courses;
    private int grade;

public Student() {
        this.courses = new ArrayList<>();
        this.grade = 0;
    }
    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.courses = new ArrayList<>();
        this.grade = 0;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }
}

/**
 * Represents an academic program.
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
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    /**
     * Removes a course from the academic program.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        if (courses.contains(course)) {
            courses.remove(course);
        }
    }

    /**
     * Calculates the total capacity of all classrooms in the academic program.
     * @return Total classroom capacity.
     */
    public int calculateTotalClassroomCapacity() {
        return courses.stream()
                .map(Course::getClassroom)
                .distinct()
                .mapToInt(Classroom::getCapacity)
                .sum();
    }

    /**
     * Finds the number of courses taught on a specific day.
     * @param day The day to check.
     * @return Number of courses on the specified day.
     */
    public int countCoursesOnDay(String day) {
        return (int) courses.stream()
                .filter(course -> course.getDays().contains(day))
                .count();
    }

    /**
     * Calculates the average grade of students in a specific course.
     * @param courseCode The code of the course.
     * @return Average grade of students in the course.
     */
    public double calculateAverageGradeInCourse(String courseCode) {
        return courses.stream()
                .filter(course -> course.getCode().equals(courseCode))
                .findFirst()
                .map(Course::calculateAverageGrade)
                .orElse(0.0);
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:34:39
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

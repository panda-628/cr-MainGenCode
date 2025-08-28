import java.util.*;

/**
 * Represents a classroom with details like ID, capacity, floor, and block.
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
 * Represents an instructor with details like name, surname, title, and specialty.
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

    /**
     * Adds a course to the instructor's list of courses.
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addInstructor(this);
        }
    }

    /**
     * Removes a course from the instructor's list of courses.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
        course.removeInstructor(this);
    }

    /**
     * Calculates the total number of students enrolled in all courses taught by the instructor.
     * @return Total number of students.
     */
    public int calculateTotalStudents() {
        return courses.stream().mapToInt(Course::getEnrolledStudentsCount).sum();
    }

    /**
     * Calculates the remaining quota for all courses taught by the instructor.
     * @return Total remaining quota.
     */
    public int calculateRemainingQuota() {
        return courses.stream().mapToInt(Course::calculateRemainingQuota).sum();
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
    private Map<Student, Double> studentGrades;

public Course() {
        this.instructors = new ArrayList<>();
        this.studentGrades = new HashMap<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.studentGrades = new HashMap<>();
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

    public List<Instructor> getInstructors() {
        return instructors;
    }

    /**
     * Adds an instructor to the course's list of instructors.
     * @param instructor The instructor to be added.
     */
    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
        }
    }

    /**
     * Removes an instructor from the course's list of instructors.
     * @param instructor The instructor to be removed.
     */
    public void removeInstructor(Instructor instructor) {
        instructors.remove(instructor);
    }

    /**
     * Enrolls a student in the course.
     * @param student The student to be enrolled.
     * @throws IllegalStateException if the course quota is full.
     */
    public void enrollStudent(Student student) {
        if (studentGrades.size() >= classroom.getCapacity()) {
            throw new IllegalStateException("Course quota is full.");
        }
        studentGrades.put(student, 0.0);
    }

    /**
     * Drops a student from the course.
     * @param student The student to be dropped.
     */
    public void dropStudent(Student student) {
        studentGrades.remove(student);
    }

    /**
     * Calculates the average grade of students enrolled in the course.
     * @return Average grade of students.
     */
    public double calculateAverageGrade() {
        if (studentGrades.isEmpty()) {
            return 0.0;
        }
        double total = studentGrades.values().stream().mapToDouble(Double::doubleValue).sum();
        return total / studentGrades.size();
    }

    /**
     * Calculates the remaining quota for the course.
     * @return Remaining quota.
     */
    public int calculateRemainingQuota() {
        return classroom.getCapacity() - studentGrades.size();
    }

    /**
     * Returns the number of enrolled students in the course.
     * @return Number of enrolled students.
     */
    public int getEnrolledStudentsCount() {
        return studentGrades.size();
    }
}

/**
 * Represents a student with details like name, surname, and student ID.
 */
class Student {
    private String name;
    private String surname;
    private String studentId;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String surname, String studentId) {
        this.name = name;
        this.surname = surname;
        this.studentId = studentId;
        this.enrolledCourses = new ArrayList<>();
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

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    /**
     * Enrolls the student in a course.
     * @param course The course to be enrolled in.
     */
    public void enrollInCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            course.enrollStudent(this);
            enrolledCourses.add(course);
        }
    }

    /**
     * Drops the student from a course.
     * @param course The course to be dropped.
     */
    public void dropCourse(Course course) {
        if (enrolledCourses.contains(course)) {
            course.dropStudent(this);
            enrolledCourses.remove(course);
        }
    }
}

/**
 * Represents an academic program with a list of courses.
 */
class AcademicProgram {
    private String name;
    private List<Course> courses;

public AcademicProgram() {
        this.courses = new ArrayList<>();
    }
    public AcademicProgram(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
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
        courses.remove(course);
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
     * Counts the number of courses taught on a specific day in the academic program.
     * @param day The day to check (e.g., "Monday").
     * @return Number of courses on the specified day.
     */
    public int countCoursesOnSpecificDay(String day) {
        return (int) courses.stream()
                .filter(course -> course.getDays().contains(day))
                .count();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:32:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

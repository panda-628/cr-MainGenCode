import java.util.*;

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

    /**
     * Adds a course to the instructor's list of courses.
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.getInstructors().add(this);
        }
    }

    /**
     * Removes a course from the instructor's list of courses.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
        course.getInstructors().remove(this);
    }

    /**
     * Calculates the total number of students enrolled in all courses taught by the instructor.
     * @return Total number of students.
     */
    public int getTotalStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrolledStudents().size();
        }
        return total;
    }

    /**
     * Calculates the remaining quota for all courses taught by the instructor.
     * @return Remaining quota across all courses.
     */
    public int getRemainingQuota() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += course.getRemainingQuota();
        }
        return remaining;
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
    private Map<Student, Double> enrolledStudents;

public Course() {
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new HashMap<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new HashMap<>();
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

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public Map<Student, Double> getEnrolledStudents() {
        return enrolledStudents;
    }

    /**
     * Enrolls a student in the course.
     * @param student The student to enroll.
     * @throws IllegalStateException If the course quota is full.
     */
    public void enrollStudent(Student student) {
        if (enrolledStudents.size() >= classroom.getCapacity()) {
            throw new IllegalStateException("Course quota is full.");
        }
        enrolledStudents.put(student, 0.0); // Default grade is 0.0
        student.getCourses().add(this);
    }

    /**
     * Drops a student from the course.
     * @param student The student to drop.
     */
    public void dropStudent(Student student) {
        enrolledStudents.remove(student);
        student.getCourses().remove(this);
    }

    /**
     * Calculates the remaining quota for the course.
     * @return Remaining quota.
     */
    public int getRemainingQuota() {
        return classroom.getCapacity() - enrolledStudents.size();
    }

    /**
     * Calculates the average grade of students enrolled in the course.
     * @return Average grade.
     */
    public double getAverageGrade() {
        if (enrolledStudents.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (double grade : enrolledStudents.values()) {
            total += grade;
        }
        return total / enrolledStudents.size();
    }
}

/**
 * Represents a student in the academic program.
 */
class Student {
    private String name;
    private String surname;
    private String studentId;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String surname, String studentId) {
        this.name = name;
        this.surname = surname;
        this.studentId = studentId;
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

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents the academic program.
 */
class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return Total classroom capacity.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Finds the total number of courses taught on a specific day.
     * @param day The day to check.
     * @return Number of courses on the specified day.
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

    /**
     * Calculates the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course.
     * @return Average grade of students in the course.
     * @throws IllegalArgumentException If the course is not found.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                return course.getAverageGrade();
            }
        }
        throw new IllegalArgumentException("Course not found.");
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:42:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

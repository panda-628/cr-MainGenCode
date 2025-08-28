import java.time.DayOfWeek;
import java.util.*;

/**
 * Represents an academic program with multiple courses.
 */
 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Gets the list of courses in the academic program.
     * @return List of courses
     */
public AcademicProgram() {
    }
    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Sets the list of courses for the academic program.
     * @param courses List of courses
     */
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Adds a course to the academic program.
     * @param course Course to add
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the academic program.
     * @param course Course to remove
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculates the total capacity of distinct classrooms used in this academic program.
     * Classrooms are considered distinct based on their unique id.
     * @return Total capacity of all distinct classrooms used in the program
     */
    public int calculateTotalClassroomCapacity() {
        Set<Classroom> distinctClassrooms = new HashSet<>();
        for (Course course : courses) {
            distinctClassrooms.add(course.getClassroom());
        }
        int totalCapacity = 0;
        for (Classroom classroom : distinctClassrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Counts the number of courses taught on a specific day.
     * @param day Day to check (DayOfWeek enum)
     * @return Number of courses taught on the specified day
     */
    public int countCoursesOnDay(DayOfWeek day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculates the average grade for students enrolled in a specific course.
     * @param course Target course to calculate grades for
     * @return Average grade for the course, or 0.0 if no students are enrolled
     * @throws IllegalArgumentException if course is not part of the program
     */
    public double getAverageGradeForCourse(Course course) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Course not in this academic program");
        }
        return course.calculateAverageGrade();
    }
}

/**
 * Represents a university course.
 */
 class Course {
    private String name;
    private String code;
    private int quota;
    private Classroom classroom;
    private List<Instructor> instructors = new ArrayList<>();
    private List<Student> enrolledStudents = new ArrayList<>();
    private Set<DayOfWeek> days = new HashSet<>();
    private Map<Student, Double> grades = new HashMap<>();

    // Getters and setters
public Course() {
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public List<Instructor> getInstructors() { return instructors; }
    public void setInstructors(List<Instructor> instructors) { this.instructors = instructors; }
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    public void setEnrolledStudents(List<Student> enrolledStudents) { this.enrolledStudents = enrolledStudents; }
    public Set<DayOfWeek> getDays() { return days; }
    public void setDays(Set<DayOfWeek> days) { this.days = days; }
    public Map<Student, Double> getGrades() { return grades; }
    public void setGrades(Map<Student, Double> grades) { this.grades = grades; }

    /**
     * Adds an instructor to this course and maintains bidirectional relationship.
     * @param instructor Instructor to add
     */
    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.getCourses().add(this);
        }
    }

    /**
     * Removes an instructor from this course and maintains bidirectional relationship.
     * @param instructor Instructor to remove
     */
    public void removeInstructor(Instructor instructor) {
        if (instructors.remove(instructor)) {
            instructor.getCourses().remove(this);
        }
    }

    /**
     * Enrolls a student in this course and maintains bidirectional relationship.
     * @param student Student to enroll
     * @return Status message
     */
    public String enrollStudent(Student student) {
        if (enrolledStudents.size() >= quota) {
            return "Course quota exceeded";
        }
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
            student.getEnrolledCourses().add(this);
            return "Enrollment successful";
        }
        return "Student already enrolled";
    }

    /**
     * Drops a student from this course and maintains bidirectional relationship.
     * @param student Student to drop
     * @return Status message
     */
    public String dropStudent(Student student) {
        if (enrolledStudents.remove(student)) {
            student.getEnrolledCourses().remove(this);
            grades.remove(student);
            return "Drop successful";
        }
        return "Student not enrolled";
    }

    /**
     * Records a grade for a student in this course.
     * @param student Student to grade
     * @param grade Grade value
     */
    public void recordGrade(Student student, double grade) {
        if (enrolledStudents.contains(student)) {
            grades.put(student, grade);
        }
    }

    /**
     * Calculates the average grade for students in this course.
     * @return Average grade, or 0.0 if no grades exist
     */
    public double calculateAverageGrade() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0.0;
        for (double grade : grades.values()) {
            sum += grade;
        }
        return sum / grades.size();
    }
}

/**
 * Represents a classroom with capacity information.
 */
 class Classroom {
    private String id;
    private int capacity;
    private int floor;
    private String block;

    // Getters and setters
public Classroom() {
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }
    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }
}

/**
 * Represents a faculty instructor.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    // Getters and setters
public Instructor() {
    }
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
     * Changes the quota for a course taught by this instructor.
     * @param course Course to modify
     * @param newQuota New quota value
     * @return Status message
     */
    public String changeCourseQuota(Course course, int newQuota) {
        if (courses.contains(course)) {
            course.setQuota(newQuota);
            return "Quota updated successfully";
        }
        return "Instructor not assigned to this course";
    }

    /**
     * Changes the schedule for a course taught by this instructor.
     * @param course Course to modify
     * @param days New days schedule
     */
    public void changeCourseSchedule(Course course, Set<DayOfWeek> days) {
        if (courses.contains(course)) {
            course.setDays(days);
        }
    }

    /**
     * Calculates the total number of students enrolled in all courses taught by this instructor.
     * @return Total number of students
     */
    public int calculateTotalStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrolledStudents().size();
        }
        return total;
    }

    /**
     * Calculates the total remaining quota across all courses taught by this instructor.
     * @return Total remaining quota
     */
    public int calculateRemainingQuota() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += (course.getQuota() - course.getEnrolledStudents().size());
        }
        return remaining;
    }
}

/**
 * Represents a student enrolled in courses.
 */
 class Student {
    private String name;
    private List<Course> enrolledCourses = new ArrayList<>();

    // Getters and setters
public Student() {
    }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    public void setEnrolledCourses(List<Course> enrolledCourses) { this.enrolledCourses = enrolledCourses; }

    /**
     * Requests an official transcript.
     * @return Transcript details
     */
    public String requestTranscript() {
        return "Official transcript for " + name;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:52:38
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

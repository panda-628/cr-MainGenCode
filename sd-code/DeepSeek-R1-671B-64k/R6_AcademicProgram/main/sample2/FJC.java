import java.util.*;

/**
 * Represents a classroom with id, capacity, floor, and block information.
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
 * Represents an instructor with name, surname, title, and specialty.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> coursesTeaching = new ArrayList<>();

public Instructor() {
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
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
    public List<Course> getCoursesTeaching() { return coursesTeaching; }

    /**
     * Add a course to the instructor's teaching list and maintain bidirectional relationship.
     * @param course The course to be added
     */
    public void addCourse(Course course) {
        if (!coursesTeaching.contains(course)) {
            coursesTeaching.add(course);
            if (!course.getInstructors().contains(this)) {
                course.addInstructor(this);
            }
        }
    }

    /**
     * Remove a course from the instructor's teaching list and maintain bidirectional relationship.
     * @param course The course to be removed
     */
    public void removeCourse(Course course) {
        if (coursesTeaching.remove(course)) {
            course.removeInstructor(this);
        }
    }

    /**
     * Calculate the total number of distinct students enrolled in all courses taught by this instructor.
     * @return The total number of distinct students
     */
    public int getTotalStudentsInCourses() {
        Set<Student> distinctStudents = new HashSet<>();
        for (Course course : coursesTeaching) {
            distinctStudents.addAll(course.getEnrolledStudents());
        }
        return distinctStudents.size();
    }

    /**
     * Calculate the remaining quota for all courses taught by this instructor.
     * @return Total remaining quota across all courses
     */
    public int calculateRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : coursesTeaching) {
            remainingQuota += course.getQuota() - course.getEnrolledStudents().size();
        }
        return remainingQuota;
    }
}

/**
 * Represents a student who can enroll in courses, drop courses, and receive grades.
 */
 class Student {
    private String name;
    private String id;
    private List<Course> enrolledCourses = new ArrayList<>();
    private Map<Course, Double> grades = new HashMap<>();

public Student() {
    }
    public Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    public Map<Course, Double> getGrades() { return grades; }

    /**
     * Enroll student in a course and maintain bidirectional relationships.
     * @param course The course to enroll in
     */
    public void enrollInCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            course.enrollStudent(this);
        }
    }

    /**
     * Drop a course and maintain bidirectional relationships.
     * @param course The course to drop
     */
    public void dropCourse(Course course) {
        if (enrolledCourses.remove(course)) {
            course.dropStudent(this);
        }
    }
}

/**
 * Represents a course with name, code, schedule, classroom, instructors, and students.
 */
 class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private Set<String> days = new HashSet<>();
    private Classroom classroom;
    private List<Instructor> instructors = new ArrayList<>();
    private int quota;
    private List<Student> enrolledStudents = new ArrayList<>();
    private Map<Student, Double> grades = new HashMap<>();

public Course() {
    }
    public Course(String name, String code, String startTime, String endTime, Classroom classroom, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.classroom = classroom;
        this.quota = quota;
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
    public Set<String> getDays() { return days; }
    public void setDays(Set<String> days) { this.days = days; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public List<Instructor> getInstructors() { return instructors; }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { 
        if (quota < enrolledStudents.size()) {
            throw new IllegalArgumentException("New quota cannot be less than current enrollment");
        }
        this.quota = quota; 
    }
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    public Map<Student, Double> getGrades() { return grades; }

    // Helper methods for bidirectional relationships
    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            if (!instructor.getCoursesTeaching().contains(this)) {
                instructor.addCourse(this);
            }
        }
    }

    public void removeInstructor(Instructor instructor) {
        if (instructors.remove(instructor)) {
            instructor.removeCourse(this);
        }
    }

    /**
     * Enroll a student in this course if quota allows.
     * @param student The student to enroll
     * @throws IllegalStateException if course quota is full
     */
    public void enrollStudent(Student student) {
        if (enrolledStudents.size() < quota) {
            enrolledStudents.add(student);
            grades.put(student, null); // Initialize grade as null
            if (!student.getEnrolledCourses().contains(this)) {
                student.enrollInCourse(this);
            }
        } else {
            throw new IllegalStateException("Course quota is full");
        }
    }

    /**
     * Drop a student from this course.
     * @param student The student to drop
     */
    public void dropStudent(Student student) {
        if (enrolledStudents.remove(student)) {
            grades.remove(student);
            student.dropCourse(this);
        }
    }

    /**
     * Assign a grade to a student in this course.
     * @param student The student to assign grade to
     * @param grade The grade value (0.0-4.0 scale)
     */
    public void assignGrade(Student student, double grade) {
        if (enrolledStudents.contains(student)) {
            grades.put(student, grade);
        }
    }
}

/**
 * Represents an academic program consisting of multiple courses.
 */
 class AcademicProgram {
    private String name;
    private List<Course> courses = new ArrayList<>();

public AcademicProgram() {
    }
    public AcademicProgram(String name) {
        this.name = name;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Course> getCourses() { return courses; }

    /**
     * Add a course to the academic program.
     * @param course The course to add
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    /**
     * Remove a course from the academic program.
     * @param course The course to remove
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculate total capacity of all distinct classrooms used in the program.
     * @return Total classroom capacity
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
     * Calculate average grade for students in a specific course.
     * @param course The course to analyze
     * @return Average grade (0.0 if no valid grades exist)
     * @throws IllegalArgumentException if course not in program
     */
    public double calculateAverageGradeInCourse(Course course) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Course is not part of this academic program");
        }
        
        Map<Student, Double> grades = course.getGrades();
        double sum = 0.0;
        int count = 0;
        
        for (Double grade : grades.values()) {
            if (grade != null) {
                sum += grade;
                count++;
            }
        }
        
        return count > 0 ? sum / count : 0.0;
    }

    /**
     * Count courses scheduled on a specific day.
     * @param day Day to check (e.g., "Monday")
     * @return Number of courses on specified day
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
/*=== COMPILE LOG ===
2025-07-01 19:55:14
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

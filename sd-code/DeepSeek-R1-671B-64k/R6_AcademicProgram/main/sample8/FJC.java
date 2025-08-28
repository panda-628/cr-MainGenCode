import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Represents an academic program containing multiple courses.
 */
 class AcademicProgram {
    private Set<Course> courses = new HashSet<>();

    /**
     * Gets all courses in the academic program.
     * @return Set of courses
     */
public AcademicProgram() {
    }
    public Set<Course> getCourses() {
        return Collections.unmodifiableSet(courses);
    }

    /**
     * Sets the courses for the academic program and maintains bidirectional relationships.
     * @param courses New set of courses
     */
    public void setCourses(Set<Course> courses) {
        // Clear existing bidirectional links
        for (Course course : this.courses) {
            course.setAcademicProgram(null);
        }
        this.courses.clear();
        
        // Set new courses and update bidirectional links
        for (Course course : courses) {
            addCourse(course);
        }
    }

    /**
     * Adds a course to the academic program.
     * @param course Course to add
     */
    public void addCourse(Course course) {
        if (courses.add(course)) {
            course.setAcademicProgram(this);
        }
    }

    /**
     * Removes a course from the academic program.
     * @param course Course to remove
     */
    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            course.setAcademicProgram(null);
        }
    }

    /**
     * Calculates the total capacity of all distinct classrooms used in the program.
     * @return Total classroom capacity
     */
    public int totalClassroomCapacity() {
        Set<Classroom> distinctClassrooms = courses.stream()
            .map(Course::getClassroom)
            .filter(Objects::nonNull)
            .collect(Collectors.toSet());
        return distinctClassrooms.stream()
            .mapToInt(Classroom::getCapacity)
            .sum();
    }

    /**
     * Finds the number of courses taught on a specific day.
     * @param day Day to check (e.g., DayOfWeek.MONDAY)
     * @return Number of courses taught on the given day
     */
    public long coursesOnSpecificDay(DayOfWeek day) {
        return courses.stream()
            .filter(c -> c.getDays().contains(day))
            .count();
    }

    /**
     * Calculates the average student grade for a specific course in this program.
     * @param course Course to analyze
     * @return Average grade of students in the course
     * @throws IllegalArgumentException if the course is not in this program
     */
    public double averageStudentGradeInCourse(Course course) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Course is not part of this academic program");
        }
        return course.averageGrade();
    }
}

/**
 * Represents a course with scheduling and enrollment details.
 */
 class Course {
    private String name;
    private String code;
    private LocalTime startTime;
    private LocalTime endTime;
    private Set<DayOfWeek> days = new HashSet<>();
    private Classroom classroom;
    private int quota;
    private AcademicProgram academicProgram;
    private Set<Instructor> instructors = new HashSet<>();
    private Map<Student, Double> studentGrades = new HashMap<>();

    // Getters
public Course() {
    }
    public String getName() { return name; }
    public String getCode() { return code; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public Set<DayOfWeek> getDays() { return Collections.unmodifiableSet(days); }
    public Classroom getClassroom() { return classroom; }
    public int getQuota() { return quota; }
    public AcademicProgram getAcademicProgram() { return academicProgram; }
    public Set<Instructor> getInstructors() { return Collections.unmodifiableSet(instructors); }
    
    // Setters
    public void setName(String name) { this.name = name; }
    public void setCode(String code) { this.code = code; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }
    
    /**
     * Sets the days the course is taught and validates input.
     * @param days New set of days
     * @throws IllegalArgumentException if days set is empty
     */
    public void setDays(Set<DayOfWeek> days) {
        if (days == null || days.isEmpty()) {
            throw new IllegalArgumentException("Days cannot be empty");
        }
        this.days = new HashSet<>(days);
    }
    
    /**
     * Sets the classroom for this course.
     * @param classroom New classroom
     */
    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }
    
    /**
     * Sets the course quota and validates against enrollment.
     * @param quota New quota value
     * @throws IllegalArgumentException if quota is less than current enrollment
     */
    public void setQuota(int quota) {
        if (quota < studentGrades.size()) {
            throw new IllegalArgumentException("Quota cannot be less than current enrollment");
        }
        this.quota = quota;
    }
    
    /**
     * Sets the academic program for this course and updates bidirectional links.
     * @param academicProgram New academic program
     */
    public void setAcademicProgram(AcademicProgram academicProgram) {
        if (this.academicProgram == academicProgram) {
            return;
        }
        AcademicProgram oldProgram = this.academicProgram;
        this.academicProgram = academicProgram;
        if (oldProgram != null) {
            oldProgram.removeCourse(this);
        }
        if (academicProgram != null) {
            academicProgram.addCourse(this);
        }
    }
    
    /**
     * Sets the instructors for this course and maintains bidirectional relationships.
     * @param instructors New set of instructors
     */
    public void setInstructors(Set<Instructor> instructors) {
        // Clear old bidirectional links
        for (Instructor instructor : new HashSet<>(this.instructors)) {
            removeInstructor(instructor);
        }
        // Set new instructors
        for (Instructor instructor : instructors) {
            addInstructor(instructor);
        }
    }
    
    /**
     * Adds an instructor to the course.
     * @param instructor Instructor to add
     */
    public void addInstructor(Instructor instructor) {
        if (instructors.add(instructor)) {
            instructor.addCourse(this);
        }
    }
    
    /**
     * Removes an instructor from the course.
     * @param instructor Instructor to remove
     */
    public void removeInstructor(Instructor instructor) {
        if (instructors.remove(instructor)) {
            instructor.removeCourse(this);
        }
    }
    
    /**
     * Enrolls a student in the course if quota allows.
     * @param student Student to enroll
     * @throws IllegalStateException if course is full
     */
    public void enrollStudent(Student student) {
        if (studentGrades.size() >= quota) {
            throw new IllegalStateException("Course is full");
        }
        studentGrades.putIfAbsent(student, null);
        student.addCourse(this);
    }
    
    /**
     * Drops a student from the course.
     * @param student Student to drop
     */
    public void dropStudent(Student student) {
        if (studentGrades.remove(student) != null) {
            student.removeCourse(this);
        }
    }
    
    /**
     * Sets a grade for a student enrolled in this course.
     * @param student Student to grade
     * @param grade Grade value
     * @throws IllegalArgumentException if student not enrolled
     */
    public void setGrade(Student student, double grade) {
        if (!studentGrades.containsKey(student)) {
            throw new IllegalArgumentException("Student not enrolled in this course");
        }
        studentGrades.put(student, grade);
    }
    
    /**
     * Gets the grade for a specific student.
     * @param student Student to check
     * @return Grade or null if not enrolled/ungraded
     */
    public Double getGradeForStudent(Student student) {
        return studentGrades.get(student);
    }
    
    /**
     * Calculates the average grade of enrolled students.
     * @return Average grade (0 if no valid grades)
     */
    public double averageGrade() {
        return studentGrades.values().stream()
            .filter(Objects::nonNull)
            .mapToDouble(Double::doubleValue)
            .average()
            .orElse(0.0);
    }
    
    /**
     * Gets the remaining available spots in the course.
     * @return Remaining quota
     */
    public int getRemainingQuota() {
        return quota - studentGrades.size();
    }
}

/**
 * Represents a physical classroom location.
 */
 class Classroom {
    private String classroomId;
    private int capacity;
    private int floor;
    private String block;

public Classroom() {
    }
    public String getClassroomId() { return classroomId; }
    public int getCapacity() { return capacity; }
    public int getFloor() { return floor; }
    public String getBlock() { return block; }

    public void setClassroomId(String classroomId) { this.classroomId = classroomId; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public void setFloor(int floor) { this.floor = floor; }
    public void setBlock(String block) { this.block = block; }
}

/**
 * Represents an instructor teaching courses.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private Set<Course> courses = new HashSet<>();

public Instructor() {
    }
    public String getName() { return name; }
    public String getSurname() { return surname; }
    public String getTitle() { return title; }
    public String getSpecialty() { return specialty; }
    public Set<Course> getCourses() { return Collections.unmodifiableSet(courses); }

    public void setName(String name) { this.name = name; }
    public void setSurname(String surname) { this.surname = surname; }
    public void setTitle(String title) { this.title = title; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    
    /**
     * Sets the courses taught by this instructor.
     * @param courses New set of courses
     */
    public void setCourses(Set<Course> courses) {
        for (Course course : new HashSet<>(this.courses)) {
            removeCourse(course);
        }
        for (Course course : courses) {
            addCourse(course);
        }
    }
    
    /**
     * Adds a course to the instructor's schedule.
     * @param course Course to add
     */
    public void addCourse(Course course) {
        if (courses.add(course)) {
            course.addInstructor(this);
        }
    }
    
    /**
     * Removes a course from the instructor's schedule.
     * @param course Course to remove
     */
    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            course.removeInstructor(this);
        }
    }
    
    /**
     * Gets the total number of students enrolled in all courses taught by this instructor.
     * @return Total student enrollments
     */
    public int totalStudentsInCourses() {
        return courses.stream()
            .mapToInt(course -> course.getStudentGrades().size())
            .sum();
    }
    
    /**
     * Calculates the remaining available spots across all courses taught by this instructor.
     * @return Total remaining quota
     */
    public int remainingQuota() {
        return courses.stream()
            .mapToInt(Course::getRemainingQuota)
            .sum();
    }
}

/**
 * Represents a student enrolled in courses.
 */
 class Student {
    private String name;
    private String studentId;
    private Set<Course> enrolledCourses = new HashSet<>();

public Student() {
    }
    public String getName() { return name; }
    public String getStudentId() { return studentId; }
    public Set<Course> getEnrolledCourses() { return Collections.unmodifiableSet(enrolledCourses); }

    public void setName(String name) { this.name = name; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    
    /**
     * Sets the courses the student is enrolled in.
     * @param courses New set of courses
     */
    public void setEnrolledCourses(Set<Course> courses) {
        for (Course course : new HashSet<>(this.enrolledCourses)) {
            course.dropStudent(this);
        }
        for (Course course : courses) {
            course.enrollStudent(this);
        }
    }
    
    /**
     * Enrolls the student in a course.
     * @param course Course to enroll in
     */
    public void enrollInCourse(Course course) {
        course.enrollStudent(this);
    }
    
    /**
     * Drops the student from a course.
     * @param course Course to drop
     */
    public void dropCourse(Course course) {
        course.dropStudent(this);
    }
    
    /**
     * Adds a course to the student's schedule (called by Course).
     * @param course Course to add
     */
    public void addCourse(Course course) {
        enrolledCourses.add(course);
    }
    
    /**
     * Removes a course from the student's schedule (called by Course).
     * @param course Course to remove
     */
    public void removeCourse(Course course) {
        enrolledCourses.remove(course);
    }
    
    /**
     * Generates a transcript with grades for all enrolled courses.
     * @return Map of courses to grades
     */
    public Map<Course, Double> getTranscript() {
        return enrolledCourses.stream()
            .collect(Collectors.toMap(
                course -> course,
                course -> course.getGradeForStudent(this)
            ));
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:34:03
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R6_AcademicProgram_sample8\src\FJC.java:359: 错误: 找不到符号
            .mapToInt(course -> course.getStudentGrades().size())
                                      ^
  符号:   方法 getStudentGrades()
  位置: 类型为Course的变量 course
1 个错误
=== END COMPILE LOG ===*/

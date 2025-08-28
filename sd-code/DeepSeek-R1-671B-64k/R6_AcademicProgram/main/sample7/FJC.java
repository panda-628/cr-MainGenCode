import java.util.*;

/**
 * Represents an academic program containing multiple courses.
 */
 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Adds a course to the academic program.
     * @param course The course to add
     */
public AcademicProgram() {
    }
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.setAcademicProgram(this);
        }
    }

    /**
     * Removes a course from the academic program.
     * @param course The course to remove
     */
    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            course.setAcademicProgram(null);
        }
    }

    /**
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return Total capacity of all distinct classrooms
     */
    public int totalClassroomCapacity() {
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
     * Calculates the average grade for students in a specific course.
     * @param course The course to calculate average grade for
     * @return Average grade of students in the course
     * @throws IllegalArgumentException if course doesn't belong to this program
     */
    public double averageGradeInCourse(Course course) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Course does not belong to this program");
        }
        return course.calculateAverageGrade();
    }

    /**
     * Counts courses taught on a specific day.
     * @param day Day of the week (e.g., "Monday")
     * @return Number of courses taught on the specified day
     */
    public int coursesOnSpecificDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDaysOfWeek().contains(day)) {
                count++;
            }
        }
        return count;
    }

    // Getters and setters
    public List<Course> getCourses() {
        return Collections.unmodifiableList(courses);
    }
}

/**
 * Represents a course with scheduling and enrollment information.
 */
 class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private Set<String> daysOfWeek = new HashSet<>();
    private Classroom classroom;
    private List<Instructor> instructors = new ArrayList<>();
    private int quota;
    private Map<Student, Double> studentGrades = new HashMap<>();
    private AcademicProgram academicProgram;

    /**
     * Enrolls a student in this course.
     * @param student The student to enroll
     * @throws IllegalStateException if course is at capacity
     */
public Course() {
    }
    public void enrollStudent(Student student) {
        if (studentGrades.size() >= quota) {
            throw new IllegalStateException("Course quota reached");
        }
        studentGrades.put(student, null);
        student.addCourse(this);
    }

    /**
     * Drops a student from this course.
     * @param student The student to drop
     */
    public void dropStudent(Student student) {
        if (studentGrades.remove(student) != null) {
            student.removeCourse(this);
        }
    }

    /**
     * Assigns a grade to a student in this course.
     * @param student The student to grade
     * @param grade The grade to assign
     * @throws IllegalArgumentException if student is not enrolled
     */
    public void assignGrade(Student student, double grade) {
        if (!studentGrades.containsKey(student)) {
            throw new IllegalArgumentException("Student not enrolled in this course");
        }
        studentGrades.put(student, grade);
    }

    /**
     * Calculates the average grade for enrolled students.
     * @return Average grade, or 0 if no valid grades exist
     */
    public double calculateAverageGrade() {
        double sum = 0;
        int count = 0;
        for (Double grade : studentGrades.values()) {
            if (grade != null) {
                sum += grade;
                count++;
            }
        }
        return count > 0 ? sum / count : 0.0;
    }

    /**
     * Gets the number of enrolled students.
     * @return Current enrollment count
     */
    public int getEnrolledCount() {
        return studentGrades.size();
    }

    /**
     * Calculates remaining available spots.
     * @return Remaining quota (quota - current enrollment)
     */
    public int getRemainingQuota() {
        return quota - studentGrades.size();
    }

    /**
     * Adds an instructor to this course.
     * @param instructor The instructor to add
     */
    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.addCourse(this);
        }
    }

    /**
     * Removes an instructor from this course.
     * @param instructor The instructor to remove
     */
    public void removeInstructor(Instructor instructor) {
        if (instructors.remove(instructor)) {
            instructor.removeCourse(this);
        }
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getStartTime() { return startTime; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public String getEndTime() { return endTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    public Set<String> getDaysOfWeek() { return Collections.unmodifiableSet(daysOfWeek); }
    public void setDaysOfWeek(Set<String> daysOfWeek) { this.daysOfWeek = new HashSet<>(daysOfWeek); }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public List<Instructor> getInstructors() { return Collections.unmodifiableList(instructors); }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public Map<Student, Double> getStudentGrades() { return Collections.unmodifiableMap(studentGrades); }
    public AcademicProgram getAcademicProgram() { return academicProgram; }
    public void setAcademicProgram(AcademicProgram academicProgram) { this.academicProgram = academicProgram; }
}

/**
 * Represents a physical classroom location.
 */
 class Classroom {
    private String classroomId;
    private int capacity;
    private int floor;
    private String block;

    // Getters and setters
public Classroom() {
    }
    public String getClassroomId() { return classroomId; }
    public void setClassroomId(String classroomId) { this.classroomId = classroomId; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public int getFloor() { return floor; }
    public void setFloor(int floor) { this.floor = floor; }
    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }
}

/**
 * Represents a faculty member teaching courses.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> coursesTeaching = new ArrayList<>();

    /**
     * Adds a course to this instructor's teaching load.
     * @param course The course to add
     */
public Instructor() {
    }
    public void addCourse(Course course) {
        if (!coursesTeaching.contains(course)) {
            coursesTeaching.add(course);
            course.addInstructor(this);
        }
    }

    /**
     * Removes a course from this instructor's teaching load.
     * @param course The course to remove
     */
    public void removeCourse(Course course) {
        if (coursesTeaching.remove(course)) {
            course.removeInstructor(this);
        }
    }

    /**
     * Gets the total number of students in all courses taught by this instructor.
     * @return Total number of enrolled students
     */
    public int getTotalStudentsInCourses() {
        int total = 0;
        for (Course course : coursesTeaching) {
            total += course.getEnrolledCount();
        }
        return total;
    }

    /**
     * Calculates the total remaining quota across all courses taught by this instructor.
     * @return Sum of remaining spots in all courses
     */
    public int getRemainingQuota() {
        int totalRemaining = 0;
        for (Course course : coursesTeaching) {
            totalRemaining += course.getRemainingQuota();
        }
        return totalRemaining;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public List<Course> getCoursesTeaching() { return Collections.unmodifiableList(coursesTeaching); }
}

/**
 * Represents a student enrolled in courses.
 */
 class Student {
    private String studentId;
    private String name;
    private List<Course> enrolledCourses = new ArrayList<>();

    /**
     * Enrolls in a course.
     * @param course The course to enroll in
     */
public Student() {
    }
    public void addCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            course.enrollStudent(this);
        }
    }

    /**
     * Drops a course.
     * @param course The course to drop
     */
    public void removeCourse(Course course) {
        if (enrolledCourses.remove(course)) {
            course.dropStudent(this);
        }
    }

    // Getters and setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Course> getEnrolledCourses() { return Collections.unmodifiableList(enrolledCourses); }
}
/*=== COMPILE LOG ===
2025-07-01 19:47:57
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

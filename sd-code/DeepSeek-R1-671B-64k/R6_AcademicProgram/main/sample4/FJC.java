import java.util.*;

/**
 * Represents an academic program with courses, classrooms, instructors, and students.
 */
 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Adds a course to the academic program.
     * @param course The course to add.
     */
public AcademicProgram() {
    }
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
        courses.remove(course);
    }

    // Getters and setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Calculates the total capacity of distinct classrooms in the academic program.
     * @return The sum of capacities of all distinct classrooms used in the program.
     */
    public int totalClassroomCapacity() {
        Set<Classroom> distinctClassrooms = new HashSet<>();
        for (Course course : courses) {
            distinctClassrooms.add(course.getClassroom());
        }
        int total = 0;
        for (Classroom room : distinctClassrooms) {
            total += room.getCapacity();
        }
        return total;
    }

    /**
     * Calculates the average grade for a specific course in this academic program.
     * @param course The course to calculate the average grade for.
     * @return The average grade of students in the course, or 0 if no grades exist.
     * @throws IllegalArgumentException If the course is not part of this academic program.
     */
    public double averageStudentGradeInCourse(Course course) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Course not in this academic program.");
        }
        return course.calculateAverageGrade();
    }

    /**
     * Counts the number of courses held on a specific day.
     * @param day The day to check (e.g., "MONDAY").
     * @return The count of courses held on the specified day.
     */
    public int countCoursesOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day.toUpperCase())) {
                count++;
            }
        }
        return count;
    }
}

/**
 * Represents a course with scheduling, location, instructors, and enrolled students.
 */
 class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private Set<String> days = new HashSet<>();
    private Classroom classroom;
    private List<Instructor> instructors = new ArrayList<>();
    private Map<Student, Double> studentGrades = new HashMap<>();
    private int maxQuota;

public Course() {
    }
    public Course(String name, String code, Classroom classroom, int maxQuota) {
        this.name = name;
        this.code = code;
        setClassroom(classroom);
        setMaxQuota(maxQuota);
    }

    // Getters and setters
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

    public Set<String> getDays() {
        return new HashSet<>(days);
    }

    public void setDays(Set<String> days) {
        this.days = new HashSet<>(days);
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        if (classroom.getCapacity() < studentGrades.size()) {
            throw new IllegalArgumentException("Classroom capacity is less than current enrollment.");
        }
        this.classroom = classroom;
        if (maxQuota > classroom.getCapacity()) {
            maxQuota = classroom.getCapacity();
        }
    }

    public List<Instructor> getInstructors() {
        return new ArrayList<>(instructors);
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = new ArrayList<>(instructors);
    }

    public int getMaxQuota() {
        return maxQuota;
    }

    public void setMaxQuota(int maxQuota) {
        if (maxQuota < 0) {
            throw new IllegalArgumentException("Quota cannot be negative.");
        }
        if (maxQuota < studentGrades.size()) {
            throw new IllegalArgumentException("New quota is less than current enrollment.");
        }
        if (classroom != null && maxQuota > classroom.getCapacity()) {
            throw new IllegalArgumentException("New quota exceeds classroom capacity.");
        }
        this.maxQuota = maxQuota;
    }

    public Map<Student, Double> getStudentGrades() {
        return new HashMap<>(studentGrades);
    }

    public void setStudentGrades(Map<Student, Double> studentGrades) {
        this.studentGrades = new HashMap<>(studentGrades);
    }

    /**
     * Adds an instructor to this course and updates bidirectional relationship.
     * @param instructor The instructor to add.
     */
    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.internalAddCourse(this);
        }
    }

    /**
     * Removes an instructor from this course and updates bidirectional relationship.
     * @param instructor The instructor to remove.
     */
    public void removeInstructor(Instructor instructor) {
        if (instructors.remove(instructor)) {
            instructor.internalRemoveCourse(this);
        }
    }

    // Internal bidirectional helpers
    void internalAddInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
        }
    }

    void internalRemoveInstructor(Instructor instructor) {
        instructors.remove(instructor);
    }

    /**
     * Enrolls a student in this course if quota allows.
     * @param student The student to enroll.
     * @throws IllegalStateException If the course is full.
     */
    public void enrollStudent(Student student) {
        if (studentGrades.size() >= maxQuota) {
            throw new IllegalStateException("Course is full");
        }
        if (!studentGrades.containsKey(student)) {
            studentGrades.put(student, null);
            student.internalAddCourse(this);
        }
    }

    /**
     * Removes a student from this course.
     * @param student The student to remove.
     */
    public void dropStudent(Student student) {
        if (studentGrades.containsKey(student)) {
            studentGrades.remove(student);
            student.internalRemoveCourse(this);
        }
    }

    /**
     * Sets a student's grade in this course.
     * @param student The student to grade.
     * @param grade The grade to assign.
     * @throws IllegalArgumentException If student not enrolled.
     */
    public void setGrade(Student student, double grade) {
        if (!studentGrades.containsKey(student)) {
            throw new IllegalArgumentException("Student not enrolled in course");
        }
        studentGrades.put(student, grade);
    }

    /**
     * Calculates the average grade of enrolled students with assigned grades.
     * @return The average grade, or 0 if no grades are assigned.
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
        return count > 0 ? sum / count : 0;
    }

    /**
     * Gets the current number of enrolled students.
     * @return Current enrollment count.
     */
    public int getEnrolledStudentCount() {
        return studentGrades.size();
    }
}

/**
 * Represents a physical classroom with capacity and location details.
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

    // Getters and setters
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
 * Represents an instructor who teaches courses and mentors students.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

public Instructor() {
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    // Getters and setters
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
        return new ArrayList<>(courses);
    }

    public void setCourses(List<Course> courses) {
        this.courses = new ArrayList<>(courses);
    }

    /**
     * Adds a course to this instructor and updates bidirectional relationship.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.internalAddInstructor(this);
        }
    }

    /**
     * Removes a course from this instructor and updates bidirectional relationship.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            course.internalRemoveInstructor(this);
        }
    }

    // Internal bidirectional helpers
    void internalAddCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    void internalRemoveCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Changes the quota for a course this instructor teaches.
     * @param course The course to modify.
     * @param newQuota The new quota value.
     * @throws IllegalArgumentException If instructor doesn't teach the course.
     */
    public void changeCourseQuota(Course course, int newQuota) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Instructor does not teach this course");
        }
        course.setMaxQuota(newQuota);
    }

    /**
     * Calculates the total number of students in all courses taught by this instructor.
     * @return Total enrolled students across all courses.
     */
    public int numberOfStudentsInCourses() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrolledStudentCount();
        }
        return total;
    }

    /**
     * Calculates the remaining available quota across all courses taught by this instructor.
     * @return Sum of remaining quotas (maxQuota - current enrollment).
     */
    public int remainingQuotaInCourses() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += (course.getMaxQuota() - course.getEnrolledStudentCount());
        }
        return remaining;
    }
}

/**
 * Represents a student who enrolls in courses and receives grades.
 */
 class Student {
    private String name;
    private Set<Course> enrolledCourses = new HashSet<>();

public Student() {
    }
    public Student(String name) {
        this.name = name;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Course> getEnrolledCourses() {
        return new HashSet<>(enrolledCourses);
    }

    public void setEnrolledCourses(Set<Course> enrolledCourses) {
        this.enrolledCourses = new HashSet<>(enrolledCourses);
    }

    // Internal bidirectional helpers
    void internalAddCourse(Course course) {
        enrolledCourses.add(course);
    }

    void internalRemoveCourse(Course course) {
        enrolledCourses.remove(course);
    }

    /**
     * Enrolls the student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        course.enrollStudent(this);
    }

    /**
     * Drops the student from a course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        course.dropStudent(this);
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:52:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

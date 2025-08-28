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
        }
    }

    /**
     * Removes a course from the academic program.
     * @param course The course to remove
     */
    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculates the total capacity of all distinct classrooms used in the program.
     * @return Sum of capacities of all unique classrooms
     */
    public int getTotalClassroomCapacity() {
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
     * Calculates the average grade of students in a specific course.
     * @param course The course to calculate average for
     * @return Average grade of enrolled students, or 0.0 if no students
     * @throws IllegalArgumentException if course is not in this program
     */
    public double getAverageGradeInCourse(Course course) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Course not in this academic program");
        }
        return course.getAverageGrade();
    }

    /**
     * Counts courses occurring on a specific day.
     * @param day The day to check (e.g., "Monday")
     * @return Number of courses scheduled on the given day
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

    // Getters and setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a university course.
 */
 class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days = new ArrayList<>();
    private Classroom classroom;
    private List<Instructor> instructors = new ArrayList<>();
    private int quota;
    private List<Student> enrolledStudents = new ArrayList<>();
    private Map<Student, Double> grades = new HashMap<>();

    /**
     * Enrolls a student in the course if quota allows.
     * @param student The student to enroll
     * @throws IllegalStateException if course quota is full
     */
public Course() {
    }
    public void enrollStudent(Student student) {
        if (enrolledStudents.size() >= quota) {
            throw new IllegalStateException("Course quota exceeded");
        }
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
            grades.put(student, null); // Initialize grade as null
        }
    }

    /**
     * Removes a student from the course.
     * @param student The student to remove
     */
    public void dropStudent(Student student) {
        enrolledStudents.remove(student);
        grades.remove(student);
    }

    /**
     * Adds an instructor to the course and maintains bidirectional relationship.
     * @param instructor The instructor to add
     */
    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.addCourse(this);
        }
    }

    /**
     * Removes an instructor from the course and maintains bidirectional relationship.
     * @param instructor The instructor to remove
     */
    public void removeInstructor(Instructor instructor) {
        if (instructors.remove(instructor)) {
            instructor.removeCourse(this);
        }
    }

    /**
     * Calculates average grade of enrolled students.
     * @return Average grade or 0.0 if no students with grades
     */
    public double getAverageGrade() {
        if (enrolledStudents.isEmpty()) {
            return 0.0;
        }
        
        double sum = 0.0;
        int count = 0;
        for (Student student : enrolledStudents) {
            Double grade = grades.get(student);
            if (grade != null) {
                sum += grade;
                count++;
            }
        }
        return count > 0 ? sum / count : 0.0;
    }

    /**
     * Sets a student's grade for this course.
     * @param student The student to grade
     * @param grade The grade to assign
     * @throws IllegalArgumentException if student is not enrolled
     */
    public void setGrade(Student student, double grade) {
        if (!enrolledStudents.contains(student)) {
            throw new IllegalArgumentException("Student not enrolled in this course");
        }
        grades.put(student, grade);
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

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }

    public Map<Student, Double> getGrades() {
        return grades;
    }

    public void setGrades(Map<Student, Double> grades) {
        this.grades = grades;
    }
}

/**
 * Represents a physical classroom.
 */
 class Classroom {
    private String id;
    private int capacity;
    private int floor;
    private String block;

    // Getters and setters
public Classroom() {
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
 * Represents a course instructor.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    /**
     * Adds a course to the instructor's list and maintains bidirectional relationship.
     * @param course The course to add
     */
public Instructor() {
    }
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addInstructor(this);
        }
    }

    /**
     * Removes a course from the instructor's list and maintains bidirectional relationship.
     * @param course The course to remove
     */
    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            course.removeInstructor(this);
        }
    }

    /**
     * Calculates total number of students across all courses taught by this instructor.
     * @return Total enrolled student count
     */
    public int getTotalStudentsInCourses() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrolledStudents().size();
        }
        return total;
    }

    /**
     * Calculates remaining quota across all courses taught by this instructor.
     * @return Sum of remaining student slots
     */
    public int getRemainingQuota() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += course.getQuota() - course.getEnrolledStudents().size();
        }
        return remaining;
    }

    /**
     * Updates the quota for a specific course.
     * @param course The course to update
     * @param newQuota The new quota value
     * @throws IllegalArgumentException if instructor doesn't teach the course
     */
    public void setCourseQuota(Course course, int newQuota) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Instructor doesn't teach this course");
        }
        course.setQuota(newQuota);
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
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
}

/**
 * Represents a student enrolled in courses.
 */
 class Student {
    private String name;
    private String studentId;

    /**
     * Enrolls this student in a course.
     * @param course The course to enroll in
     */
public Student() {
    }
    public void enrollInCourse(Course course) {
        course.enrollStudent(this);
    }

    /**
     * Drops this student from a course.
     * @param course The course to drop
     */
    public void dropCourse(Course course) {
        course.dropStudent(this);
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:55:43
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

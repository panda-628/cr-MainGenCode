import java.util.*;

class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Calculate the total capacity of all classrooms used in the academic program.
     * @return The total capacity of all classrooms.
     */
    public int calculateTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Find the total number of courses in the academic program that are taught on a given day.
     * @param day The day to check (e.g., "Monday").
     * @return The number of courses taught on the specified day.
     */
    public int findCoursesOnSpecificDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Calculate the average grade of students enrolled in a specific course.
     * @param course The course for which the average grade is calculated.
     * @return The average grade of students in the course.
     * @throws IllegalArgumentException if the course has no students.
     */
    public double calculateAverageGradeForCourse(Course course) {
        List<Student> students = course.getEnrolledStudents();
        if (students.isEmpty()) {
            throw new IllegalArgumentException("No students enrolled in the course.");
        }
        double totalGrade = 0;
        for (Student student : students) {
            totalGrade += student.getGradeForCourse(course);
        }
        return totalGrade / students.size();
    }
}

class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> enrolledStudents;
    private int quota;

public Course() {
        this.enrolledStudents = new ArrayList<>();
        this.instructors = new ArrayList<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.enrolledStudents = new ArrayList<>();
        this.instructors = new ArrayList<>();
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
    public List<String> getDays() { return days; }
    public void setDays(List<String> days) { this.days = days; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public List<Instructor> getInstructors() { return instructors; }
    public void setInstructors(List<Instructor> instructors) { this.instructors = instructors; }
    public List<Student> getEnrolledStudents() { return enrolledStudents; }
    public void setEnrolledStudents(List<Student> enrolledStudents) { this.enrolledStudents = enrolledStudents; }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }

    /**
     * Add a student to the course if there is remaining quota.
     * @param student The student to add.
     * @throws IllegalStateException if the course quota is full.
     */
    public void addStudent(Student student) {
        if (enrolledStudents.size() >= quota) {
            throw new IllegalStateException("Course quota is full.");
        }
        enrolledStudents.add(student);
        student.enrollInCourse(this);
    }

    /**
     * Remove a student from the course.
     * @param student The student to remove.
     */
    public void dropStudent(Student student) {
        enrolledStudents.remove(student);
        student.dropCourse(this);
    }

    /**
     * Update the course quota.
     * @param newQuota The new quota value.
     */
    public void updateQuota(int newQuota) {
        this.quota = newQuota;
    }
}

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
     * Calculate the total number of students enrolled in all courses taught by the instructor.
     * @return The total number of students.
     */
    public int calculateTotalStudentsInCourses() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrolledStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota for all courses taught by the instructor.
     * @return The total remaining quota.
     */
    public int calculateRemainingQuotaInCourses() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += (course.getQuota() - course.getEnrolledStudents().size());
        }
        return remainingQuota;
    }
}

class Student {
    private String name;
    private String surname;
    private Map<Course, Double> grades;

public Student() {
        this.grades = new HashMap<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.grades = new HashMap<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    /**
     * Enroll the student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        grades.put(course, 0.0); // Default grade is 0.0
    }

    /**
     * Drop the student from a course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        grades.remove(course);
    }

    /**
     * Get the grade of the student for a specific course.
     * @param course The course to check.
     * @return The grade of the student for the course.
     */
    public double getGradeForCourse(Course course) {
        return grades.getOrDefault(course, 0.0);
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:38:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

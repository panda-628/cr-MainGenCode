import java.util.*;

/**
 * Represents a classroom with its properties.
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
 * Represents an instructor with their properties and courses.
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
     * Adds a course to the instructor's list of courses.
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.getInstructors().add(this); // Maintain bidirectional relationship
        }
    }

    /**
     * Removes a course from the instructor's list of courses.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
        course.getInstructors().remove(this); // Maintain bidirectional relationship
    }

    /**
     * Calculates the total number of students enrolled in all courses taught by this instructor.
     * @return Total number of students.
     */
    public int getTotalStudentsInCourses() {
        return courses.stream()
                .mapToInt(course -> course.getEnrolledStudents().size())
                .sum();
    }

    /**
     * Calculates the remaining quota for all courses taught by this instructor.
     * @return A map of course codes to their remaining quotas.
     */
    public Map<String, Integer> getRemainingQuotas() {
        Map<String, Integer> remainingQuotas = new HashMap<>();
        for (Course course : courses) {
            int remainingQuota = course.getClassroom().getCapacity() - course.getEnrolledStudents().size();
            remainingQuotas.put(course.getCode(), remainingQuota);
        }
        return remainingQuotas;
    }
}

/**
 * Represents a course with its properties and enrolled students.
 */
class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> enrolledStudents;

public Course() {
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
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

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    /**
     * Enrolls a student in the course if there is available quota.
     * @param student The student to be enrolled.
     * @return True if enrollment is successful, false otherwise.
     */
    public boolean enrollStudent(Student student) {
        if (enrolledStudents.size() < classroom.getCapacity()) {
            enrolledStudents.add(student);
            student.getCourses().add(this); // Maintain bidirectional relationship
            return true;
        }
        return false;
    }

    /**
     * Drops a student from the course.
     * @param student The student to be dropped.
     */
    public void dropStudent(Student student) {
        enrolledStudents.remove(student);
        student.getCourses().remove(this); // Maintain bidirectional relationship
    }
}

/**
 * Represents a student with their properties and enrolled courses.
 */
class Student {
    private String name;
    private String surname;
    private List<Course> courses;

public Student() {
        this.courses = new ArrayList<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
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

    public List<Course> getCourses() {
        return courses;
    }
}

/**
 * Represents an academic program with its courses.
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
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return Total classroom capacity.
     */
    public int getTotalClassroomCapacity() {
        return courses.stream()
                .mapToInt(course -> course.getClassroom().getCapacity())
                .sum();
    }

    /**
     * Finds the total number of courses taught on a specific day.
     * @param day The day to check.
     * @return Number of courses on the specified day.
     */
    public int getCoursesOnDay(String day) {
        return (int) courses.stream()
                .filter(course -> course.getDays().contains(day))
                .count();
    }

    /**
     * Calculates the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course.
     * @param grades A map of student names to their grades in the course.
     * @return Average grade of students in the course.
     */
    public double getAverageGradeInCourse(String courseCode, Map<String, Double> grades) {
        Optional<Course> courseOptional = courses.stream()
                .filter(course -> course.getCode().equals(courseCode))
                .findFirst();

        if (courseOptional.isPresent()) {
            Course course = courseOptional.get();
            List<Student> students = course.getEnrolledStudents();
            if (students.isEmpty()) {
                return 0.0;
            }
            double totalGrade = students.stream()
                    .mapToDouble(student -> grades.getOrDefault(student.getName() + " " + student.getSurname(), 0.0))
                    .sum();
            return totalGrade / students.size();
        }
        return 0.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:37:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

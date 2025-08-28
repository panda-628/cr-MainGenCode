import java.util.ArrayList;
import java.util.List;

/**
 * Represents an academic program with courses and classrooms.
 */
class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.classrooms = new ArrayList<>();
    }

    /**
     * Calculates the total capacity of all classrooms in the academic program.
     * @return Total classroom capacity.
     */
    public int totalClassroomCapacity() {
        int totalCapacity = 0;
        for (Classroom classroom : classrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Finds the total number of courses taught on a specific day.
     * @param day The day of the week to check.
     * @return The number of courses on the specified day.
     */
    public int coursesOnSpecificDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                count++;
            }
        }
        return count;
    }

    // Getters and Setters
    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Classroom> getClassrooms() {
        return classrooms;
    }

    public void setClassrooms(List<Classroom> classrooms) {
        this.classrooms = classrooms;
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
    private List<Student> students;
    private List<Double> grades;

public Course() {
        this.days = new ArrayList<>();
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
        this.grades = new ArrayList<>();
    }
    public Course(String name, String code, String startTime, String endTime, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.classroom = classroom;
        this.days = new ArrayList<>();
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
        this.grades = new ArrayList<>();
    }

    /**
     * Calculates the average grade of students enrolled in this course.
     * @return The average grade.
     */
    public double averageStudentGrade() {
        if (grades.isEmpty()) return 0.0;
        double total = 0;
        for (double grade : grades) {
            total += grade;
        }
        return total / grades.size();
    }

    /**
     * Adds a student to the course.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        students.add(student);
        student.enrollInCourse(this);
    }

    /**
     * Removes a student from the course.
     * @param student The student to remove.
     */
    public void dropStudent(Student student) {
        students.remove(student);
        student.dropCourse(this);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public List<String> getDays() {
        return days;
    }

    public void addDay(String day) {
        this.days.add(day);
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setGrades(List<Double> grades) {
        this.grades = grades;
    }
}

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

    public int getCapacity() {
        return capacity;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public int getFloor() {
        return floor;
    }

    public String getBlock() {
        return block;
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

    /**
     * Counts the total number of students in all courses taught by the instructor.
     * @return Total number of students.
     */
    public int numberOfStudentsInCourses() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculates the remaining quota for all courses taught by the instructor.
     * @return Total remaining quota.
     */
    public int remainingQuota() {
        int totalQuota = 0;
        for (Course course : courses) {
            totalQuota += course.getClassroom().getCapacity() - course.getStudents().size();
        }
        return totalQuota;
    }

    /**
     * Adds a course to the instructor's list of courses.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
    }

    /**
     * Removes a course from the instructor's list of courses.
     * @param course The course to remove.
     */
    public void dropCourse(Course course) {
        courses.remove(course);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getTitle() {
        return title;
    }

    public String getSpecialty() {
        return specialty;
    }

    public List<Course> getCourses() {
        return courses;
    }
}

/**
 * Represents a student in the academic program.
 */
class Student {
    private String name;
    private String surname;
    private List<Course> enrolledCourses;

public Student() {
        this.enrolledCourses = new ArrayList<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrolledCourses = new ArrayList<>();
    }

    /**
     * Enrolls the student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        enrolledCourses.add(course);
        course.addStudent(this);
    }

    /**
     * Drops a course from the student's list of courses.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        enrolledCourses.remove(course);
        course.dropStudent(this);
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:30:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

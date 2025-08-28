import java.util.ArrayList;
import java.util.List;

/**
 * Represents an academic program that contains multiple courses.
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
     * Calculate the total capacity of all classrooms used in the academic program.
     * @return The total capacity of all classrooms.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Determine the total number of students enrolled in all courses of a specific Instructor.
     * @param instructor The instructor whose courses are being queried.
     * @return The total number of students in the instructor's courses.
     */
    public int getNumberOfStudentsInInstructorCourses(Instructor instructor) {
        int totalStudents = 0;
        for (Course course : courses) {
            if (course.getInstructors().contains(instructor)) {
                totalStudents += course.getEnrolledStudents().size();
            }
        }
        return totalStudents;
    }

    /**
     * Calculate the average grade of students enrolled in a specific Course within the Academic Program.
     * @param course The course to calculate the average grade for.
     * @return The average grade of students in the specified course.
     */
    public double getAverageGradeInCourse(Course course) {
        return course.getAverageGrade();
    }

    /**
     * Find the total number of courses in the Academic Program that are taught on a given day.
     * @param day The day to check for courses.
     * @return The total number of courses on the specified day.
     */
    public int getCoursesOnSpecificDay(String day) {
        int count = 0;
        for (Course course : courses) {
            if (course.getDays().contains(day)) {
                count++;
            }
        }
        return count;
    }
}

/**
 * Represents a course within an academic program.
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
        this.days = new ArrayList<>();
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
    }
    public Course(String name, String code, String startTime, String endTime, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.classroom = classroom;
        this.days = new ArrayList<>();
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
    }

    // Getters and setters omitted for brevity

    public Classroom getClassroom() {
        return classroom;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    public List<String> getDays() {
        return days;
    }

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return The average grade.
     */
    public double getAverageGrade() {
        if (enrolledStudents.isEmpty()) {
            return 0.0;
        }
        int totalGrades = 0;
        for (Student student : enrolledStudents) {
            totalGrades += student.getGradeForCourse(this);
        }
        return (double) totalGrades / enrolledStudents.size();
    }

    /**
     * Add a student to this course.
     * @param student The student to enroll.
     */
    public void addStudent(Student student) {
        enrolledStudents.add(student);
        student.enrollInCourse(this);
    }

    // Other methods omitted for brevity
}

/**
 * Represents a classroom used for courses.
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

    // Getters and setters omitted for brevity
}

/**
 * Represents an instructor who teaches courses.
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

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Calculate the remaining quota for all courses of this instructor.
     * @return The total remaining quota.
     */
    public int getRemainingQuota() {
        int totalQuota = 0;
        for (Course course : courses) {
            totalQuota += course.getClassroom().getCapacity() - course.getEnrolledStudents().size();
        }
        return totalQuota;
    }

    /**
     * Update the quota of a course.
     * @param course The course to update.
     * @param newQuota The new quota limit.
     */
    public void updateQuota(Course course, int newQuota) {
        // Logic to update quota would go here, depending on Course structure
    }

    /**
     * Add a course to this instructor.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        courses.add(course);
        course.getInstructors().add(this);
    }

    /**
     * Drop a course from this instructor.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        courses.remove(course);
        course.getInstructors().remove(this);
    }
}

/**
 * Represents a student who enrolls in courses.
 */
class Student {
    private String name;
    private String surname;
    private List<Course> enrolledCourses;
    private List<Integer> grades;

public Student() {
        this.enrolledCourses = new ArrayList<>();
        this.grades = new ArrayList<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrolledCourses = new ArrayList<>();
        this.grades = new ArrayList<>();
    }

    public void enrollInCourse(Course course) {
        enrolledCourses.add(course);
    }

    /**
     * Get the grade for a specific course.
     * @param course The course to get the grade for.
     * @return The grade for the course.
     */
    public int getGradeForCourse(Course course) {
        int index = enrolledCourses.indexOf(course);
        return index >= 0 ? grades.get(index) : 0; // Assuming 0 if not enrolled
    }

    // Getters and setters for grades omitted for brevity
}
/*=== COMPILE LOG ===
2025-06-30 11:32:32
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

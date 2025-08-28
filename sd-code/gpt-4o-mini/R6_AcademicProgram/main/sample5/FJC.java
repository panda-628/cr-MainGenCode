import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a classroom in an academic program.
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
 * Represents an instructor in an academic program.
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
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    
    public List<Course> getCourses() { return courses; }

    /**
     * Adds a course to the instructor's list.
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        courses.add(course);
        course.setInstructor(this);
    }

    /**
     * Removes a course from the instructor's list.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        courses.remove(course);
        course.setInstructor(null);
    }

    /**
     * Calculates the remaining quota for all courses taught by this instructor.
     * @return The total remaining quota for the instructor's courses.
     */
    public int calculateRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += (course.getQuota() - course.getStudents().size());
        }
        return remainingQuota;
    }
}

/**
 * Represents a student in an academic program.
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

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    
    public List<Course> getEnrolledCourses() { return enrolledCourses; }

    /**
     * Enrolls the student in a course.
     * @param course The course in which to enroll the student.
     * @return A message indicating success or failure.
     */
    public String enrollInCourse(Course course) {
        if (course.getStudents().size() < course.getQuota()) {
            enrolledCourses.add(course);
            course.addStudent(this);
            return "Successfully enrolled in " + course.getName();
        } else {
            return "Enrollment failed: course quota reached.";
        }
    }

    /**
     * Drops a course for the student.
     * @param course The course to be dropped.
     */
    public void dropCourse(Course course) {
        enrolledCourses.remove(course);
        course.removeStudent(this);
    }
}

/**
 * Represents a course in an academic program.
 */
class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private Instructor instructor;
    private List<Student> students;
    private int quota;
    private List<Integer> grades;

    public Course(String name, String code, String startTime, String endTime, 
                  List<String> days, Classroom classroom, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.quota = quota;
        this.students = new ArrayList<>();
        this.grades = new ArrayList<>();
    }

    // Getters and Setters
public Course() {
        this.students = new ArrayList<>();
        this.grades = new ArrayList<>();
    }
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
    
    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }
    
    public List<Student> getStudents() { return students; }
    
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }

    /**
     * Adds a student to the course.
     * @param student The student to be added.
     */
    public void addStudent(Student student) {
        if (students.size() < quota) {
            students.add(student);
        }
    }

    /**
     * Removes a student from the course.
     * @param student The student to be removed.
     */
    public void removeStudent(Student student) {
        students.remove(student);
    }

    /**
     * Calculates the average grade of students enrolled in this course.
     * @return The average grade, or 0 if no grades are available.
     */
    public double calculateAverageGrade() {
        if (grades.isEmpty()) return 0;
        int total = 0;
        for (int grade : grades) {
            total += grade;
        }
        return (double) total / grades.size();
    }

    /**
     * Adds a grade for a student in this course.
     * @param grade The grade to be added.
     */
    public void addGrade(int grade) {
        grades.add(grade);
    }
}

/**
 * Represents an academic program containing multiple courses and classrooms.
 */
class AcademicProgram {
    private List<Course> courses;
    private List<Classroom> classrooms;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
        this.classrooms = new ArrayList<>();
    }

    // Getters and Setters
    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
    
    public List<Classroom> getClassrooms() { return classrooms; }
    public void setClassrooms(List<Classroom> classrooms) { this.classrooms = classrooms; }

    /**
     * Calculates the total capacity of all classrooms used in the academic program.
     * @return The total classroom capacity.
     */
    public int calculateTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Classroom classroom : classrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Counts the number of students enrolled in all courses of a specific instructor.
     * @param instructor The instructor whose courses are checked.
     * @return The total number of students enrolled in the instructor's courses.
     */
    public int countStudentsInInstructorsCourses(Instructor instructor) {
        int totalStudents = 0;
        for (Course course : instructor.getCourses()) {
            totalStudents += course.getStudents().size();
        }
        return totalStudents;
    }

    /**
     * Counts the total number of courses taught on a specific day.
     * @param day The day to check for courses.
     * @return The number of courses on the specified day.
     */
    public int countCoursesOnSpecificDay(String day) {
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
2025-06-30 11:36:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

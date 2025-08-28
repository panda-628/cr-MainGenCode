import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculate the total capacity of all distinct classrooms used in the academic program.
     * @return The sum of capacities of unique classrooms across all courses.
     */
public AcademicProgram() {
    }
    public int getTotalClassroomCapacity() {
        Set<Classroom> distinctClassrooms = new HashSet<>();
        for (Course course : courses) {
            distinctClassrooms.add(course.getClassroom());
        }
        int totalCapacity = 0;
        for (Classroom room : distinctClassrooms) {
            totalCapacity += room.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Count the number of courses held on a specific day.
     * @param day The day to check (e.g., "Monday").
     * @return The count of courses scheduled on the specified day.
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

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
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

class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculate the total number of students enrolled in all courses taught by this instructor.
     * @return The sum of enrolled students across all courses taught by the instructor.
     */
public Instructor() {
    }
    public int getTotalStudentsInCourses() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrolledStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculate the remaining quota (available seats) across all courses taught by this instructor.
     * @return The sum of (course quota - current enrollment) for all courses.
     */
    public int getRemainingQuota() {
        int totalRemaining = 0;
        for (Course course : courses) {
            totalRemaining += course.getQuota() - course.getEnrolledStudents().size();
        }
        return totalRemaining;
    }

    /**
     * Add a course to the instructor's list and maintain bidirectional relationship.
     * @param course The course to be added.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            if (!course.getInstructors().contains(this)) {
                course.addInstructor(this);
            }
        }
    }

    /**
     * Remove a course from the instructor's list and maintain bidirectional relationship.
     * @param course The course to be removed.
     */
    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            if (course.getInstructors().contains(this)) {
                course.removeInstructor(this);
            }
        }
    }

    /**
     * Change the quota for a specific course taught by this instructor.
     * @param course The course to modify.
     * @param newQuota The new quota value.
     * @throws IllegalArgumentException If the instructor doesn't teach the course.
     */
    public void changeCourseQuota(Course course, int newQuota) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Instructor does not teach this course");
        }
        course.setQuota(newQuota);
    }

    /**
     * Change the schedule for a specific course taught by this instructor.
     * @param course The course to modify.
     * @param newStart New start time.
     * @param newEnd New end time.
     * @param newDays New list of days.
     * @throws IllegalArgumentException If the instructor doesn't teach the course.
     */
    public void changeCourseSchedule(Course course, String newStart, String newEnd, List<String> newDays) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Instructor does not teach this course");
        }
        course.setStartTime(newStart);
        course.setEndTime(newEnd);
        course.setDays(newDays);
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

class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors = new ArrayList<>();
    private int quota;
    private List<Student> enrolledStudents = new ArrayList<>();
    private Map<Student, Double> grades = new HashMap<>();

    /**
     * Calculate the average grade of all enrolled students in this course.
     * @return The average grade, or 0.0 if no students are enrolled.
     */
public Course() {
    }
    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Double grade : grades.values()) {
            sum += grade;
        }
        return sum / grades.size();
    }

    /**
     * Add an instructor to the course and maintain bidirectional relationship.
     * @param instructor The instructor to be added.
     */
    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            if (!instructor.getCourses().contains(this)) {
                instructor.addCourse(this);
            }
        }
    }

    /**
     * Remove an instructor from the course and maintain bidirectional relationship.
     * @param instructor The instructor to be removed.
     */
    public void removeInstructor(Instructor instructor) {
        if (instructors.remove(instructor)) {
            if (instructor.getCourses().contains(this)) {
                instructor.removeCourse(this);
            }
        }
    }

    /**
     * Enroll a student in this course.
     * @param student The student to enroll.
     * @throws IllegalStateException If the course quota has been reached.
     */
    public void enrollStudent(Student student) {
        if (enrolledStudents.size() >= quota) {
            throw new IllegalStateException("Course quota reached");
        }
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
            student.enrollInCourse(this);
        }
    }

    /**
     * Remove a student from this course.
     * @param student The student to remove.
     */
    public void dropStudent(Student student) {
        if (enrolledStudents.remove(student)) {
            student.dropCourse(this);
            grades.remove(student);
        }
    }

    /**
     * Assign a grade to a student enrolled in this course.
     * @param student The student to grade.
     * @param grade The grade value.
     * @throws IllegalArgumentException If the student isn't enrolled.
     */
    public void assignGrade(Student student, double grade) {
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

class Student {
    private String name;
    private String id;
    private List<Course> enrolledCourses = new ArrayList<>();

    /**
     * Enroll the student in a course and maintain bidirectional relationship.
     * @param course The course to enroll in.
     */
public Student() {
    }
    public void enrollInCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            if (!course.getEnrolledStudents().contains(this)) {
                course.enrollStudent(this);
            }
        }
    }

    /**
     * Remove the student from a course and maintain bidirectional relationship.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        if (enrolledCourses.remove(course)) {
            if (course.getEnrolledStudents().contains(this)) {
                course.dropStudent(this);
            }
        }
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:51:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

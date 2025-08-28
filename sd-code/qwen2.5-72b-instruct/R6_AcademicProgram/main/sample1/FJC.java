import java.util.*;

/**
 * Represents a classroom in the academic program.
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
     * Adds a course to the instructor's list and maintains back-reference.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addInstructor(this);
        }
    }

    /**
     * Removes a course from the instructor's list and maintains back-reference.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        if (courses.contains(course)) {
            courses.remove(course);
            course.removeInstructor(this);
        }
    }

    /**
     * Calculates the total number of students in all courses taught by the instructor.
     * @return Total number of students in the instructor's courses.
     */
    public int calculateTotalStudentsInCourses() {
        int totalStudents = 0;
        for (Course course : courses) {
            totalStudents += course.getEnrolledStudents().size();
        }
        return totalStudents;
    }

    /**
     * Calculates the remaining quota for all courses taught by the instructor.
     * @return Remaining quota for all courses.
     */
    public int calculateRemainingQuotaInCourses() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += course.calculateRemainingQuota();
        }
        return remainingQuota;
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
    private List<Student> enrolledStudents;
    private Map<Student, Double> grades;
    private int quota;

public Course() {
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
        this.grades = new HashMap<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.enrolledStudents = new ArrayList<>();
        this.grades = new HashMap<>();
        this.quota = quota;
    }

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

    /**
     * Adds an instructor to the course and maintains back-reference.
     * @param instructor The instructor to add.
     */
    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.addCourse(this);
        }
    }

    /**
     * Removes an instructor from the course and maintains back-reference.
     * @param instructor The instructor to remove.
     */
    public void removeInstructor(Instructor instructor) {
        if (instructors.contains(instructor)) {
            instructors.remove(instructor);
            instructor.removeCourse(this);
        }
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    /**
     * Enrolls a student in the course.
     * @param student The student to enroll.
     */
    public void enrollStudent(Student student) {
        if (!enrolledStudents.contains(student) && enrolledStudents.size() < quota) {
            enrolledStudents.add(student);
            student.enrollInCourse(this);
        }
    }

    /**
     * Drops a student from the course.
     * @param student The student to drop.
     */
    public void dropStudent(Student student) {
        if (enrolledStudents.contains(student)) {
            enrolledStudents.remove(student);
            student.dropCourse(this);
        }
    }

    /**
     * Calculates the remaining quota for the course.
     * @return Remaining quota for the course.
     */
    public int calculateRemainingQuota() {
        return quota - enrolledStudents.size();
    }

    public Map<Student, Double> getGrades() {
        return grades;
    }

    public void setGrades(Map<Student, Double> grades) {
        this.grades = grades;
    }
}

/**
 * Represents a student in the academic program.
 */
class Student {
    private String name;
    private String surname;
    private List<Course> enrolledCourses;
    private Map<Course, Double> grades;

public Student() {
        this.enrolledCourses = new ArrayList<>();
        this.grades = new HashMap<>();
    }
    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrolledCourses = new ArrayList<>();
        this.grades = new HashMap<>();
    }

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

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    /**
     * Enrolls the student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
        }
    }

    /**
     * Drops the student from a course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        if (enrolledCourses.contains(course)) {
            enrolledCourses.remove(course);
        }
    }

    /**
     * Generates a transcript of the student's grades.
     * @return A string representation of the transcript.
     */
    public String getTranscript() {
        StringBuilder transcript = new StringBuilder("Transcript for " + name + " " + surname + ":\n");
        for (Map.Entry<Course, Double> entry : grades.entrySet()) {
            transcript.append(entry.getKey().getName()).append(": ").append(entry.getValue()).append("\n");
        }
        return transcript.toString();
    }
}

/**
 * Represents an academic program in the software engineering department.
 */
class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    public List<Course> getCourses() {
        return courses;
    }

    /**
     * Adds a course to the academic program.
     * @param course The course to add.
     */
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
        if (courses.contains(course)) {
            courses.remove(course);
        }
    }

    /**
     * Calculates the total capacity of all classrooms used in the program.
     * @return Total classroom capacity.
     */
    public int calculateTotalClassroomCapacity() {
        Set<Classroom> uniqueClassrooms = new HashSet<>();
        for (Course course : courses) {
            uniqueClassrooms.add(course.getClassroom());
        }
        int totalCapacity = 0;
        for (Classroom classroom : uniqueClassrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Counts the number of courses taught on a specific day.
     * @param day The day to check.
     * @return Number of courses on the specified day.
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

    /**
     * Calculates the average grade of students in a specific course.
     * @param course The course to calculate the average grade for.
     * @return Average grade of students in the course.
     */
    public double calculateAverageGradeInCourse(Course course) {
        Map<Student, Double> grades = course.getGrades();
        if (grades.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (double grade : grades.values()) {
            total += grade;
        }
        return total / grades.size();
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:37:33
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

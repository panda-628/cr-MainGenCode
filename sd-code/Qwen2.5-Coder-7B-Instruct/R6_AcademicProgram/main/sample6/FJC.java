import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an Academic Program in the Software Engineering Department.
 */
 class AcademicProgram {
    private List<Instructor> instructors;
    private List<Classroom> classrooms;
    private List<Course> courses;
    private List<Student> students;

    /**
     * Constructs an AcademicProgram.
     */
    public AcademicProgram() {
        this.instructors = new ArrayList<>();
        this.classrooms = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    // Getters and Setters
    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public List<Classroom> getClassrooms() {
        return classrooms;
    }

    public void setClassrooms(List<Classroom> classrooms) {
        this.classrooms = classrooms;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    /**
     * Calculates the total capacity of all classrooms used in the Academic Program.
     * @return The total capacity of all classrooms.
     */
    public int totalClassroomCapacity() {
        int totalCapacity = 0;
        for (Classroom classroom : classrooms) {
            totalCapacity += classroom.getCapacity();
        }
        return totalCapacity;
    }
}

/**
 * Represents a Classroom with specific attributes.
 */
 class Classroom {
    private int id;
    private int capacity;
    private int floor;
    private String block;

    /**
     * Constructs a Classroom.
     * @param id The unique identifier of the classroom.
     * @param capacity The capacity of the classroom.
     * @param floor The floor number where the classroom is located.
     * @param block The block where the classroom is located.
     */
public Classroom() {
    }
    public Classroom(int id, int capacity, int floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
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
 * Represents a Course with specific attributes and relationships.
 */
 class Course {
    private String name;
    private String code;
    private String startTime;
    private String endTime;
    private List<DayOfWeek> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> students;
    private int quota;
    private Map<Student, Double> grades;

    /**
     * Constructs a Course.
     * @param name The name of the course.
     * @param code The code of the course.
     * @param startTime The start time of the course.
     * @param endTime The end time of the course.
     * @param days The days the course is held.
     * @param classroom The classroom where the course is held.
     * @param quota The initial quota of the course.
     */
public Course() {
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
        this.grades = new HashMap<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<DayOfWeek> days, Classroom classroom, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
        this.quota = quota;
        this.grades = new HashMap<>();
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

    public List<DayOfWeek> getDays() {
        return days;
    }

    public void setDays(List<DayOfWeek> days) {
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

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public Map<Student, Double> getGrades() {
        return grades;
    }

    public void setGrades(Map<Student, Double> grades) {
        this.grades = grades;
    }

    /**
     * Adds an instructor to the course and updates the instructor's course list.
     * @param instructor The instructor to add.
     */
    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.addCourse(this);
        }
    }

    /**
     * Removes an instructor from the course and updates the instructor's course list.
     * @param instructor The instructor to remove.
     */
    public void removeInstructor(Instructor instructor) {
        if (instructors.contains(instructor)) {
            instructors.remove(instructor);
            instructor.removeCourse(this);
        }
    }

    /**
     * Adds a student to the course and updates the student's course list.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
            student.addCourse(this);
        }
    }

    /**
     * Removes a student from the course and updates the student's course list.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        if (students.contains(student)) {
            students.remove(student);
            student.removeCourse(this);
        }
    }

    /**
     * Adds a grade for a student in the course.
     * @param student The student to add the grade for.
     * @param grade The grade to add.
     */
    public void addGrade(Student student, double grade) {
        grades.put(student, grade);
    }
}

/**
 * Represents an Instructor with specific attributes and relationships.
 */
 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;
    private List<Student> students;

    /**
     * Constructs an Instructor.
     * @param name The name of the instructor.
     * @param surname The surname of the instructor.
     * @param title The title of the instructor.
     * @param specialty The specialty of the instructor.
     */
public Instructor() {
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
    }
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new ArrayList<>();
        this.students = new ArrayList<>();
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

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    /**
     * Adds a course to the instructor and updates the course's instructor list.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addInstructor(this);
        }
    }

    /**
     * Removes a course from the instructor and updates the course's instructor list.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        if (courses.contains(course)) {
            courses.remove(course);
            course.removeInstructor(this);
        }
    }

    /**
     * Adds a student to the instructor and updates the student's instructor list.
     * @param student The student to add.
     */
    public void addStudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
            student.addInstructor(this);
        }
    }

    /**
     * Removes a student from the instructor and updates the student's instructor list.
     * @param student The student to remove.
     */
    public void removeStudent(Student student) {
        if (students.contains(student)) {
            students.remove(student);
            student.removeInstructor(this);
        }
    }

    /**
     * Increases the quota of a course.
     * @param course The course to increase the quota for.
     * @param increment The number of seats to add.
     */
    public void increaseQuota(Course course, int increment) {
        if (courses.contains(course)) {
            course.setQuota(course.getQuota() + increment);
        }
    }

    /**
     * Decreases the quota of a course.
     * @param course The course to decrease the quota for.
     * @param decrement The number of seats to remove.
     */
    public void decreaseQuota(Course course, int decrement) {
        if (courses.contains(course)) {
            course.setQuota(course.getQuota() - decrement);
        }
    }

    /**
     * Changes the weekly course hours of a course.
     * @param course The course to change the hours for.
     * @param newHours The new number of hours.
     */
    public void changeWeeklyHours(Course course, int newHours) {
        if (courses.contains(course)) {
            // Placeholder for changing weekly hours logic
        }
    }

    /**
     * Changes the course days of a course.
     * @param course The course to change the days for.
     * @param newDays The new days the course is held.
     */
    public void changeCourseDays(Course course, List<DayOfWeek> newDays) {
        if (courses.contains(course)) {
            course.setDays(newDays);
        }
    }

    /**
     * Adds a course to the instructor based on attendance.
     * @param student The student to add the course for.
     * @param course The course to add.
     * @param attendance The attendance status of the student.
     */
    public void addCourseBasedOnAttendance(Student student, Course course, boolean attendance) {
        if (attendance) {
            addStudent(student);
            addCourse(course);
        }
    }

    /**
     * Drops a course from the instructor based on attendance.
     * @param student The student to drop the course for.
     * @param course The course to drop.
     * @param attendance The attendance status of the student.
     */
    public void dropCourseBasedOnAttendance(Student student, Course course, boolean attendance) {
        if (!attendance) {
            removeStudent(student);
            removeCourse(course);
        }
    }
}

/**
 * Represents a Student with specific attributes and relationships.
 */
 class Student {
    private String id;
    private String name;
    private String surname;
    private List<Course> courses;
    private List<Instructor> instructors;

    /**
     * Constructs a Student.
     * @param id The unique identifier of the student.
     * @param name The name of the student.
     * @param surname The surname of the student.
     */
public Student() {
        this.courses = new ArrayList<>();
        this.instructors = new ArrayList<>();
    }
    public Student(String id, String name, String surname) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.courses = new ArrayList<>();
        this.instructors = new ArrayList<>();
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public List<Instructor> getInstructors() {
        return instructors;
    }

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    /**
     * Adds a course to the student and updates the course's student list.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addStudent(this);
        }
    }

    /**
     * Removes a course from the student and updates the course's student list.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        if (courses.contains(course)) {
            courses.remove(course);
            course.removeStudent(this);
        }
    }

    /**
     * Adds an instructor to the student and updates the instructor's student list.
     * @param instructor The instructor to add.
     */
    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.addStudent(this);
        }
    }

    /**
     * Removes an instructor from the student and updates the instructor's student list.
     * @param instructor The instructor to remove.
     */
    public void removeInstructor(Instructor instructor) {
        if (instructors.contains(instructor)) {
            instructors.remove(instructor);
            instructor.removeStudent(this);
        }
    }

    /**
     * Receives a transcript for the student.
     * @return A message indicating the receipt of the transcript.
     */
    public String receiveTranscript() {
        return "Transcript received.";
    }

    /**
     * Requests a document from the student.
     * @return A message indicating the request for a document.
     */
    public String requestDocument() {
        return "Document request received.";
    }

    /**
     * Conducts a survey for the student.
     * @return A message indicating the survey is conducted.
     */
    public String conductSurvey() {
        return "Survey conducted.";
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:39:11
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

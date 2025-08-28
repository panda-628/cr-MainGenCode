import java.util.*;

 class AcademicProgram {
    private String name;
    private List<Course> courses;

public AcademicProgram() {
        this.courses = new ArrayList<>();
    }
    public AcademicProgram(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }

    /**
     * Calculate the total capacity of distinct classrooms used in this academic program.
     * @return Sum of capacities of unique classrooms.
     */
    public int totalClassroomCapacity() {
        Set<Classroom> uniqueClassrooms = new HashSet<>();
        for (Course course : courses) {
            uniqueClassrooms.add(course.getClassroom());
        }
        return uniqueClassrooms.stream().mapToInt(Classroom::getCapacity).sum();
    }

    /**
     * Calculate the average grade of students in a specific course.
     * @param course The course to evaluate.
     * @return Average grade (0.0 if no valid grades exist).
     * @throws IllegalArgumentException If the course is not part of this program.
     */
    public double averageGradeInCourse(Course course) {
        if (!courses.contains(course)) {
            throw new IllegalArgumentException("Course not in this academic program.");
        }
        return course.getAverageGrade();
    }

    /**
     * Count courses scheduled on a specific day.
     * @param day Day to check (e.g., "Monday").
     * @return Number of courses taught on that day.
     */
    public int countCoursesOnDay(String day) {
        return (int) courses.stream()
                .filter(c -> c.getDays().contains(day))
                .count();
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Classroom classroom = (Classroom) o;
        return Objects.equals(id, classroom.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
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

    /**
     * Add a course to this instructor and back-reference it in the course.
     * @param course Course to add.
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.addInstructor(this);
        }
    }

    /**
     * Remove a course from this instructor and back-reference it in the course.
     * @param course Course to remove.
     */
    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            course.removeInstructor(this);
        }
    }

    /**
     * Count distinct students enrolled in all courses taught by this instructor.
     * @return Number of unique students.
     */
    public int countStudentsInCourses() {
        Set<Student> uniqueStudents = new HashSet<>();
        for (Course course : courses) {
            uniqueStudents.addAll(course.getEnrolledStudents());
        }
        return uniqueStudents.size();
    }

    /**
     * Calculate total remaining seats across all courses taught by this instructor.
     * @return Sum of (quota - enrolled students) for each course.
     */
    public int totalRemainingQuota() {
        return courses.stream()
                .mapToInt(c -> c.getQuota() - c.getEnrolledStudents().size())
                .sum();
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
    private int quota;
    private Map<Student, Double> studentGrades;

public Course() {
        this.instructors = new ArrayList<>();
        this.studentGrades = new HashMap<>();
    }
    public Course(String name, String code, String startTime, String endTime, List<String> days, Classroom classroom, int quota) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.quota = quota;
        this.instructors = new ArrayList<>();
        this.studentGrades = new HashMap<>();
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

    public void setInstructors(List<Instructor> instructors) {
        this.instructors = instructors;
    }

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public Map<Student, Double> getStudentGrades() {
        return studentGrades;
    }

    public void setStudentGrades(Map<Student, Double> studentGrades) {
        this.studentGrades = studentGrades;
    }

    /**
     * Get enrolled students (keys from studentGrades map).
     * @return List of enrolled students.
     */
    public List<Student> getEnrolledStudents() {
        return new ArrayList<>(studentGrades.keySet());
    }

    /**
     * Add an instructor to this course and back-reference it in the instructor.
     * @param instructor Instructor to add.
     */
    public void addInstructor(Instructor instructor) {
        if (!instructors.contains(instructor)) {
            instructors.add(instructor);
            instructor.addCourse(this);
        }
    }

    /**
     * Remove an instructor from this course and back-reference it in the instructor.
     * @param instructor Instructor to remove.
     */
    public void removeInstructor(Instructor instructor) {
        if (instructors.remove(instructor)) {
            instructor.removeCourse(this);
        }
    }

    /**
     * Enroll a student if quota allows.
     * @param student Student to enroll.
     * @throws IllegalStateException If course is full.
     */
    public void enrollStudent(Student student) {
        if (studentGrades.size() >= quota) {
            throw new IllegalStateException("Course quota exceeded.");
        }
        studentGrades.put(student, null); // Null grade initially
    }

    /**
     * Remove a student from the course.
     * @param student Student to drop.
     */
    public void dropStudent(Student student) {
        studentGrades.remove(student);
    }

    /**
     * Set a grade for an enrolled student.
     * @param student Target student.
     * @param grade Grade to assign.
     * @throws IllegalArgumentException If student is not enrolled.
     */
    public void setGrade(Student student, double grade) {
        if (!studentGrades.containsKey(student)) {
            throw new IllegalArgumentException("Student not enrolled.");
        }
        studentGrades.put(student, grade);
    }

    /**
     * Calculate the average grade of enrolled students with non-null grades.
     * @return Average grade (0.0 if no valid grades exist).
     */
    public double getAverageGrade() {
        OptionalDouble average = studentGrades.values().stream()
                .filter(Objects::nonNull)
                .mapToDouble(Double::doubleValue)
                .average();
        return average.orElse(0.0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return Objects.equals(code, course.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}

class Student {
    private String studentId;
    private String name;
    private String surname;

public Student() {
    }
    public Student(String studentId, String name, String surname) {
        this.studentId = studentId;
        this.name = name;
        this.surname = surname;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:56:02
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

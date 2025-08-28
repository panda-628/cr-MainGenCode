<Your Java code here>

/**
 * Represents an academic program with a list of courses.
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
     * Calculate the total capacity of all classrooms used in this academic program.
     * @return The total classroom capacity.
     */
    public int calculateTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            totalCapacity += course.getClassroom().getCapacity();
        }
        return totalCapacity;
    }

    /**
     * Find the number of courses taught on a specific day.
     * @param day The day to check.
     * @return The number of courses on the specified day.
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
}

/**
 * Represents a course with various properties and methods to manage enrollments.
 */
class Course {
    private String name;
    private String code;
    private Time startTime;
    private Time endTime;
    private List<String> days;
    private Classroom classroom;
    private List<Instructor> instructors;
    private List<Student> students;
    private int quota;
    private int weeklyHours;

    // Constructor, getters, and setters
    public Course(String name, String code, Time startTime, Time endTime, List<String> days, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.days = days;
        this.classroom = classroom;
        this.instructors = new ArrayList<>();
        this.students = new ArrayList<>();
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Time getStartTime() { return startTime; }
    public void setStartTime(Time startTime) { this.startTime = startTime; }
    public Time getEndTime() { return endTime; }
    public void setEndTime(Time endTime) { this.endTime = endTime; }
    public List<String> getDays() { return days; }
    public void setDays(List<String> days) { this.days = days; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public List<Instructor> getInstructors() { return instructors; }
    public void setInstructors(List<Instructor> instructors) { this.instructors = instructors; }
    public List<Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public int getWeeklyHours() { return weeklyHours; }
    public void setWeeklyHours(int weeklyHours) { this.weeklyHours = weeklyHours; }

    /**
     * Enroll a student in this course if there is space.
     * @param student The student to enroll.
     * @return True if enrollment was successful, false otherwise.
     */
    public boolean enrollStudent(Student student) {
        if (students.size() < quota) {
            students.add(student);
            student.enrollInCourse(this);
            return true;
        }
        return false;
    }

    /**
     * Remove a student from this course.
     * @param student The student to drop.
     */
    public void dropStudent(Student student) {
        students.remove(student);
        student.dropCourse(this);
    }

    /**
     * Calculate the average grade of students enrolled in this course.
     * @return The average grade.
     */
    public double calculateAverageGrade() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double total = 0;
        for (Student student : students) {
            total += student.getGrade(this);
        }
        return total / students.size();
    }
}

/**
 * Represents a classroom with specific details.
 */
class Classroom {
    private String id;
    private int capacity;
    private int floor;
    private String block;

    // Constructor, getters, and setters
    public Classroom(String id, int capacity, int floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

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
 * Represents an instructor who teaches courses and manages their course list.
 */
class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses;

    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
        this.courses = new ArrayList<>();
    }

    // Getters and setters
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
     * Add a course to the instructor's list and update the course's instructor list.
     * @param course The course to add.
     */
    public void addCourse(Course course) {
        this.courses.add(course);
        course.getInstructors().add(this);
    }

    /**
     * Remove a course from the instructor's list and update the course's instructor list.
     * @param course The course to remove.
     */
    public void removeCourse(Course course) {
        this.courses.remove(course);
        course.getInstructors().remove(this);
    }

    /**
     * Calculate the total number of students enrolled in all the instructor's courses.
     * @return The total number of students.
     */
    public int getTotalStudentsEnrolled() {
        int total = 0;
        for (Course course : courses) {
            total += course.getStudents().size();
        }
        return total;
    }

    /**
     * Calculate the remaining quota for all courses taught by this instructor.
     * @return The total remaining quota.
     */
    public int calculateRemainingQuota() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += (course.getQuota() - course.getStudents().size());
        }
        return remaining;
    }
}

/**
 * Represents a student who can enroll in courses and manage their enrollment.
 */
class Student {
    private String name;
    private String surname;
    private List<Course> enrolledCourses;
    private Map<Course, Double> grades;

    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrolledCourses = new ArrayList<>();
        this.grades = new HashMap<>();
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    public void setEnrolledCourses(List<Course> enrolledCourses) { this.enrolledCourses = enrolledCourses; }
    public Map<Course, Double> getGrades() { return grades; }
    public void setGrades(Map<Course, Double> grades) { this.grades = grades; }

    /**
     * Enroll in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        enrolledCourses.add(course);
        course.enrollStudent(this);
    }

    /**
     * Drop a course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        enrolledCourses.remove(course);
        course.dropStudent(this);
    }

    /**
     * Get the grade for a specific course.
     * @param course The course to get the grade for.
     * @return The grade or 0.0 if not set.
     */
    public double getGrade(Course course) {
        return grades.getOrDefault(course, 0.0);
    }

    /**
     * Set the grade for a specific course.
     * @param course The course.
     * @param grade The grade.
     */
    public void setGrade(Course course, double grade) {
        grades.put(course, grade);
    }
}

class Time {
    private int hour;
    private int minute;

    public Time(int hour, int minute) {
        this.hour = hour;
        this.minute = minute;
    }

    public int getHour() { return hour; }
    public void setHour(int hour) { this.hour = hour; }
    public int getMinute() { return minute; }
    public void setMinute(int minute) { this.minute = minute; }
}
/*=== COMPILE LOG ===
2025-06-29 21:54:37
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_190110_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample3\src\FJC.java:1: 错误: 需要 class、interface、enum 或 record
<Your Java code here>
^
1 个错误
=== END COMPILE LOG ===*/

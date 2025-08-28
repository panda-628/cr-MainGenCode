import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    /**
     * Calculate the total capacity of all classrooms used in an Academic Program.
     * @return Total capacity of all classrooms.
     */
    public int getTotalClassroomCapacity() {
        int totalCapacity = 0;
        for (Course course : courses) {
            Classroom classroom = course.getClassroom();
            if (classroom != null) {
                totalCapacity += classroom.getCapacity();
            }
        }
        return totalCapacity;
    }

    /**
     * Calculate the average grade of students enrolled in a specific Course within an Academic Program.
     * @param courseCode The code of the course to evaluate.
     * @return The average grade of students in the specified course.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                List<Enrollment> enrollments = course.getEnrollments();
                double total = 0;
                for (Enrollment enrollment : enrollments) {
                    total += enrollment.getGrade();
                }
                return enrollments.isEmpty() ? 0 : total / enrollments.size();
            }
        }
        return 0;
    }

    /**
     * Find the total number of courses in an Academic Program that are taught on a given day.
     * @param day The day to check for courses.
     * @return The number of courses on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equalsIgnoreCase(day)) {
                    count++;
                }
            }
        }
        return count;
    }

    // Getters and Setters
    public List<Course> getCourses() {
        return courses;
    }

    public void addCourse(Course course) {
        courses.add(course);
        course.setAcademicProgram(this); // Maintain bidirectional relationship
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        course.setAcademicProgram(null); // Maintain bidirectional relationship
    }
}

class Course {
    private String name;
    private String code;
    private Date startTime;
    private Date endTime;
    private String[] courseDays;
    private int quota;
    private int weeklyHours;
    private Classroom classroom;
    private List<Enrollment> enrollments = new ArrayList<>();
    private AcademicProgram academicProgram;

    // Constructor
    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, int weeklyHours, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = courseDays;
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.classroom = classroom;
        this.classroom.addCourse(this); // Maintain bidirectional relationship
    }

    /**
     * Increase the course quota by a specified amount.
     * @param amount The amount to increase the quota.
     */
    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    /**
     * Decrease the course quota by a specified amount.
     * @param amount The amount to decrease the quota.
     */
    public void decreaseQuotaBy(int amount) {
        this.quota = Math.max(0, this.quota - amount);
    }

    /**
     * Change the weekly hours of the course.
     * @param newHours The new number of weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Change the days of the course.
     * @param newDays The new days for the course.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Enroll a student in this course.
     * @param student The student to enroll.
     * @param grade The grade for the enrollment.
     */
    public void enrollStudent(Student student, double grade) {
        if (enrollments.size() < quota) {
            Enrollment enrollment = new Enrollment(grade, student, this);
            enrollments.add(enrollment);
            student.addEnrollment(enrollment); // Maintain bidirectional relationship
        }
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public String getCode() {
        return code;
    }

    public Date getStartTime() {
        return startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public String[] getCourseDays() {
        return courseDays;
    }

    public int getQuota() {
        return quota;
    }

    public int getWeeklyHours() {
        return weeklyHours;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setAcademicProgram(AcademicProgram academicProgram) {
        this.academicProgram = academicProgram;
    }
}

class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;
    private List<Course> courses = new ArrayList<>();

    // Constructor
    public Classroom(String id, int capacity, String floor, String block) {
        this.id = id;
        this.capacity = capacity;
        this.floor = floor;
        this.block = block;
    }

    /**
     * Get the capacity of the classroom.
     * @return The capacity of the classroom.
     */
    public int getCapacity() {
        return capacity;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public String getFloor() {
        return floor;
    }

    public String getBlock() {
        return block;
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void removeCourse(Course course) {
        courses.remove(course);
    }
}

class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;
    private List<Course> courses = new ArrayList<>();

    // Constructor
    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
    }

    /**
     * Get the total number of students enrolled in all courses of this instructor.
     * @return Total number of enrolled students.
     */
    public int getTotalEnrolledStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrollments().size();
        }
        return total;
    }

    /**
     * Get the remaining quota for all courses of this instructor.
     * @return Total remaining quota across all courses.
     */
    public int getRemainingQuota() {
        int remainingQuota = 0;
        for (Course course : courses) {
            remainingQuota += (course.getQuota() - course.getEnrollments().size());
        }
        return remainingQuota;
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

    public void addCourse(Course course) {
        courses.add(course);
    }
}

class Student {
    private List<Enrollment> enrollments = new ArrayList<>();

    /**
     * Enroll in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        if (course.getEnrollments().size() < course.getQuota()) {
            course.enrollStudent(this, 0); // Default grade 0 on enrollment
        }
    }

    /**
     * Drop a course.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        for (Enrollment enrollment : new ArrayList<>(enrollments)) {
            if (enrollment.getCourse() == course) {
                enrollments.remove(enrollment);
                course.getEnrollments().remove(enrollment);
                break;
            }
        }
    }

    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    // Constructor
    public Enrollment(double grade, Student student, Course course) {
        this.grade = grade;
        this.student = student;
        this.course = course;
    }

    /**
     * Get the grade for the enrollment.
     * @return The grade of the enrollment.
     */
    public double getGrade() {
        return grade;
    }

    /**
     * Get the associated student.
     * @return The student enrolled.
     */
    public Student getStudent() {
        return student;
    }

    /**
     * Get the associated course.
     * @return The course of the enrollment.
     */
    public Course getCourse() {
        return course;
    }
}
/*=== COMPILE LOG ===
2025-06-30 16:42:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

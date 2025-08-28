import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses = new ArrayList<>();

    public List<Course> getCourses() {
        return courses;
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
     * Calculate the total capacity of all classrooms used in the Academic Program.
     * @return The sum of capacities of all classrooms in the program's courses.
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            Classroom classroom = course.getClassroom();
            if (classroom != null) {
                total += classroom.getCapacity();
            }
        }
        return total;
    }

    /**
     * Calculate the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course to calculate the average for.
     * @return The average grade of students in the course.
     * @throws IllegalArgumentException if the course code is not found.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                List<Enrollment> enrollments = course.getEnrollments();
                if (enrollments.isEmpty()) {
                    return 0.0;
                }
                double sum = 0.0;
                for (Enrollment e : enrollments) {
                    sum += e.getGrade();
                }
                return sum / enrollments.size();
            }
        }
        throw new IllegalArgumentException("Course not found with code: " + courseCode);
    }

    /**
     * Find the number of courses taught on a specific day.
     * @param day The day to check (e.g., "Monday").
     * @return The count of courses scheduled on the given day.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String d : course.getCourseDays()) {
                if (d.equalsIgnoreCase(day)) {
                    count++;
                    break;
                }
            }
        }
        return count;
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
    private Instructor instructor;
    private List<Enrollment> enrollments = new ArrayList<>();

    public Course(String name, String code, String[] courseDays, int quota, int weeklyHours, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.courseDays = courseDays.clone();
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.classroom = classroom;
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

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public String[] getCourseDays() {
        return courseDays.clone();
    }

    public void setCourseDays(String[] courseDays) {
        this.courseDays = courseDays.clone();
    }

    public int getQuota() {
        return quota;
    }

    public void setQuota(int quota) {
        this.quota = quota;
    }

    public int getWeeklyHours() {
        return weeklyHours;
    }

    public void setWeeklyHours(int weeklyHours) {
        this.weeklyHours = weeklyHours;
    }

    public Classroom getClassroom() {
        return classroom;
    }

    public void setClassroom(Classroom classroom) {
        this.classroom = classroom;
    }

    public Instructor getInstructor() {
        return instructor;
    }

    public void setInstructor(Instructor instructor) {
        if (this.instructor != null) {
            this.instructor.removeCourse(this);
        }
        this.instructor = instructor;
        if (instructor != null) {
            instructor.addCourse(this);
        }
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    /**
     * Increases the course's quota by the specified amount.
     * @param amount The amount to increase the quota by. Must be positive.
     * @throws IllegalArgumentException if the amount is negative.
     */
    public void increaseQuotaBy(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        quota += amount;
    }

    /**
     * Decreases the course's quota by the specified amount. Ensures that the new quota does not drop below current enrollments.
     * @param amount The positive amount to decrease the quota by.
     * @throws IllegalArgumentException if the amount is negative.
     * @throws IllegalStateException if decreasing the quota would result in a value less than current enrollments.
     */
    public void decreaseQuotaBy(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        int newQuota = quota - amount;
        if (newQuota < enrollments.size()) {
            throw new IllegalStateException("Cannot decrease quota below current enrollments");
        }
        quota = newQuota;
    }

    /**
     * Changes the weekly hours for the course.
     * @param newHours The new weekly hours. Must be positive.
     * @throws IllegalArgumentException if newHours is not positive.
     */
    public void changeWeeklyHours(int newHours) {
        if (newHours <= 0) {
            throw new IllegalArgumentException("Weekly hours must be positive");
        }
        weeklyHours = newHours;
    }

    /**
     * Changes the days the course is held.
     * @param newDays Array of days (e.g., {"Monday", "Wednesday"}). Must not be empty.
     * @throws IllegalArgumentException if newDays is null or empty.
     */
    public void changeCourseDays(String[] newDays) {
        if (newDays == null || newDays.length == 0) {
            throw new IllegalArgumentException("Course days cannot be empty");
        }
        courseDays = newDays.clone();
    }
}

class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    public Classroom(String id, int capacity, String floor, String block) {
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

    public String getFloor() {
        return floor;
    }

    public void setFloor(String floor) {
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

    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.specialty = specialty;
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

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.setInstructor(this);
        }
    }

    public void removeCourse(Course course) {
        if (courses.remove(course)) {
            course.setInstructor(null);
        }
    }

    /**
     * Calculate the total number of students enrolled in all courses taught by this instructor.
     * @return The sum of enrollments in all instructor's courses.
     */
    public int getTotalEnrolledStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrollments().size();
        }
        return total;
    }

    /**
     * Calculate the remaining quota across all courses taught by the instructor.
     * The remaining quota is the sum of (course quota - current enrollments) for each course.
     * @return The total remaining quota.
     */
    public int getRemainingQuota() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += course.getQuota() - course.getEnrollments().size();
        }
        return remaining;
    }
}

class Student {
    private List<Enrollment> enrollments = new ArrayList<>();

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void enrollInCourse(Course course) {
        if (course.getEnrollments().size() >= course.getQuota()) {
            throw new IllegalStateException("Course quota is full");
        }
        Enrollment enrollment = new Enrollment(this, course);
        enrollments.add(enrollment);
        course.getEnrollments().add(enrollment);
    }

    public void dropCourse(Course course) {
        Enrollment toRemove = null;
        for (Enrollment e : enrollments) {
            if (e.getCourse().equals(course)) {
                toRemove = e;
                break;
            }
        }
        if (toRemove != null) {
            enrollments.remove(toRemove);
            course.getEnrollments().remove(toRemove);
        }
    }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course) {
        this.student = student;
        this.course = course;
        this.grade = 0.0;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }
}
/*=== COMPILE LOG ===
2025-06-27 14:51:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

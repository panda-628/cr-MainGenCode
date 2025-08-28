import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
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
     * Calculate the total capacity of all classrooms used in this academic program.
     * @return The total capacity.
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            total += course.getClassroom().getCapacity();
        }
        return total;
    }

    /**
     * Calculate the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course to find.
     * @return The average grade, or 0.0 if the course is not found or has no enrollments.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                List<Enrollment> enrollments = course.getEnrollments();
                if (enrollments.isEmpty()) {
                    return 0.0;
                }
                double sum = 0;
                for (Enrollment enrollment : enrollments) {
                    sum += enrollment.getGrade();
                }
                return sum / enrollments.size();
            }
        }
        return 0.0;
    }

    /**
     * Find the number of courses taught on a specific day within this academic program.
     * @param day The day to check (e.g., "Monday").
     * @return The number of courses on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equalsIgnoreCase(day)) {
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
    private List<Enrollment> enrollments;

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota,
                  int weeklyHours, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = courseDays;
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.classroom = classroom;
        this.enrollments = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public Date getStartTime() { return startTime; }
    public void setStartTime(Date startTime) { this.startTime = startTime; }
    public Date getEndTime() { return endTime; }
    public void setEndTime(Date endTime) { this.endTime = endTime; }
    public String[] getCourseDays() { return courseDays; }
    public void setCourseDays(String[] courseDays) { this.courseDays = courseDays; }
    public int getQuota() { return quota; }
    public void setQuota(int quota) { this.quota = quota; }
    public int getWeeklyHours() { return weeklyHours; }
    public void setWeeklyHours(int weeklyHours) { this.weeklyHours = weeklyHours; }
    public Classroom getClassroom() { return classroom; }
    public void setClassroom(Classroom classroom) { this.classroom = classroom; }
    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }
    public List<Enrollment> getEnrollments() { return enrollments; }

    public void addEnrollment(Enrollment enrollment) {
        if (!enrollments.contains(enrollment)) {
            enrollments.add(enrollment);
        }
    }

    public void removeEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }

    /**
     * Increase the course quota by the specified amount.
     * @param amount The amount to increase the quota by.
     */
    public void increaseQuotaBy(int amount) {
        if (amount > 0) {
            this.quota += amount;
        }
    }

    /**
     * Decrease the course quota by the specified amount, not below zero.
     * @param amount The amount to decrease the quota by.
     */
    public void decreaseQuotaBy(int amount) {
        if (amount > 0) {
            this.quota = Math.max(this.quota - amount, 0);
        }
    }

    /**
     * Change the weekly hours of the course.
     * @param newHours The new number of weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        if (newHours > 0) {
            this.weeklyHours = newHours;
        }
    }

    /**
     * Update the days on which the course is taught.
     * @param newDays Array of days (e.g., "Monday", "Wednesday").
     */
    public void changeCourseDays(String[] newDays) {
        if (newDays != null && newDays.length > 0) {
            this.courseDays = newDays;
        }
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

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public String getFloor() { return floor; }
    public void setFloor(String floor) { this.floor = floor; }
    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }
}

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

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public List<Course> getCourses() { return courses; }

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.setInstructor(this);
        }
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        course.setInstructor(null);
    }

    /**
     * Determine the total number of students enrolled in all courses taught by this instructor.
     * @return The total number of enrolled students.
     */
    public int getTotalEnrolledStudents() {
        int total = 0;
        for (Course course : courses) {
            total += course.getEnrollments().size();
        }
        return total;
    }

    /**
     * Calculate the remaining quota for all courses taught by this instructor.
     * @return The sum of remaining quota across all courses.
     */
    public int getRemainingQuota() {
        int remaining = 0;
        for (Course course : courses) {
            remaining += (course.getQuota() - course.getEnrollments().size());
        }
        return remaining;
    }
}

class Student {
    private String id;

    public Student(String id) {
        this.id = id;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    /**
     * Enroll this student in the specified course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        Enrollment enrollment = new Enrollment(this, course, 0.0);
        course.addEnrollment(enrollment);
    }

    /**
     * Drop this student from the specified course.
     * @param course The course to drop from.
     */
    public void dropCourse(Course course) {
        for (Enrollment enrollment : course.getEnrollments()) {
            if (enrollment.getStudent().getId().equals(this.id)) {
                course.removeEnrollment(enrollment);
                break;
            }
        }
    }
}

class Enrollment {
    private double grade;
    private Student student;
    private Course course;

    public Enrollment(Student student, Course course, double grade) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}
/*=== COMPILE LOG ===
2025-06-28 18:10:47
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

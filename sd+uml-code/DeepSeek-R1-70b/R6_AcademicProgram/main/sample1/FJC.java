import java.util.ArrayList;
import java.util.List;
import java.util.Date;

class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram() {
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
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
     * Calculate the average grade of students in a specific course.
     * @param courseCode The code of the course.
     * @return The average grade, or 0 if no enrollments.
     */
    public double getAverageGradeInCourse(String courseCode) {
        for (Course course : courses) {
            if (course.getCode().equals(courseCode)) {
                List<Enrollment> enrollments = course.getEnrollments();
                if (enrollments.isEmpty()) {
                    return 0;
                }
                double totalGrade = 0;
                for (Enrollment enrollment : enrollments) {
                    totalGrade += enrollment.getGrade();
                }
                return totalGrade / enrollments.size();
            }
        }
        return 0; // course not found
    }

    /**
     * Count the number of courses taught on a specific day.
     * @param day The day to check (e.g., "Monday").
     * @return The number of courses on that day.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equals(day)) {
                    count++;
                    break; // no need to check other days for this course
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

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, int weeklyHours, Classroom classroom, Instructor instructor) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = courseDays;
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.classroom = classroom;
        this.instructor = instructor;
        this.enrollments = new ArrayList<>();
    }

    // Getters and Setters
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

    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
        if (this.quota < 0) {
            this.quota = 0;
        }
    }

    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    public void addEnrollment(Enrollment enrollment) {
        this.enrollments.add(enrollment);
    }

    public void removeEnrollment(Enrollment enrollment) {
        this.enrollments.remove(enrollment);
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

    // Getters and Setters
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
    public void setCourses(List<Course> courses) { this.courses = courses; }

    public void addCourse(Course course) {
        this.courses.add(course);
    }

    public void removeCourse(Course course) {
        this.courses.remove(course);
    }

    /**
     * Calculate the total number of students enrolled in all courses of this instructor.
     * @return The total number of enrolled students.
     */
    public int getTotalEnrolledStudents() {
        int total = 0;
        for (Course course : this.courses) {
            total += course.getEnrollments().size();
        }
        return total;
    }

    /**
     * Calculate the remaining quota for all courses of this instructor.
     * @return The sum of remaining quotas across all courses.
     */
    public int getRemainingQuota() {
        int totalRemaining = 0;
        for (Course course : this.courses) {
            int enrolled = course.getEnrollments().size();
            totalRemaining += (course.getQuota() - enrolled);
        }
        return totalRemaining;
    }
}

class Student {
    private String name;
    private String surname;
    private List<Enrollment> enrollments;

    public Student(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.enrollments = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public List<Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }

    /**
     * Enroll the student in a course.
     * @param course The course to enroll in.
     */
    public void enrollInCourse(Course course) {
        Enrollment enrollment = new Enrollment(this, course, 0.0);
        course.addEnrollment(enrollment);
        this.enrollments.add(enrollment);
    }

    /**
     * Drop the student from a course.
     * @param course The course to drop from.
     */
    public void dropCourse(Course course) {
        for (Enrollment enrollment : this.enrollments) {
            if (enrollment.getCourse().equals(course)) {
                this.enrollments.remove(enrollment);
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

    // Getters and Setters
    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}
/*=== COMPILE LOG ===
2025-06-28 18:12:13
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

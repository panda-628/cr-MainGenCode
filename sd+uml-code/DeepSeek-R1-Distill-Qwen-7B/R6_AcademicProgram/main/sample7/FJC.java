import java.util.ArrayList;
import java.util.List;

 class AcademicProgram {
    private List<Course> courses;

    public AcademicProgram(List<Course> courses) {
        this.courses = courses;
    }

    /**
     * Calculate the total capacity of all classrooms used in the academic program.
     * @return The total classroom capacity.
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course c : courses) {
            for (Classroom room : c.getCourses().getClassrooms()) {
                total += room.capacity;
            }
        }
        return total;
    }

    /**
     * Calculate the average grade of students enrolled in a specific course.
     * @param courseCode The code of the course.
     * @return The average grade, or 0.0 if no students are enrolled.
     */
    public double getAverageGradeInCourse(String courseCode) {
        Course course = findCourseByCode(courseCode);
        if (course == null) {
            return 0.0;
        }
        List<Enrollment> enrollments = course.getEnrolledStudents();
        double sum = 0;
        int count = 0;
        for (Enrollment e : enrollments) {
            sum += e.getGrade();
            count++;
        }
        return count == 0 ? 0.0 : sum / count;
    }

    private Course findCourseByCode(String code) {
        for (Course c : courses) {
            if (c.getCode().equals(code)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Count the number of courses offered on a specific day.
     * @param day The day to count courses for.
     * @return The number of courses offered on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course c : courses) {
            if (c.getCourseDays().contains(day)) {
                count++;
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
    private List<Enrollment> enrolledStudents;

    public Course(String name, String code, Date startTime, Date endTime, String[] courseDays, int quota, int weeklyHours, Classroom classroom) {
        this.name = name;
        this.code = code;
        this.startTime = startTime;
        this.endTime = endTime;
        this.courseDays = Arrays.asList(courseDays);
        this.quota = quota;
        this.weeklyHours = weeklyHours;
        this.classroom = classroom;
        this.enrolledStudents = new ArrayList<>();
    }

    /**
     * Increase the course's quota by a specified amount.
     * @param amount The amount to increase the quota by.
     */
    public void increaseQuotaBy(int amount) {
        if (amount > 0) {
            this.quota += amount;
        }
    }

    /**
     * Decrease the course's quota by a specified amount.
     * @param amount The amount to decrease the quota by.
     */
    public void decreaseQuotaBy(int amount) {
        if (amount > 0) {
            this.quota -= amount;
        }
    }

    /**
     * Change the number of weekly hours allocated to the course.
     * @param newHours The new number of weekly hours.
     */
    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    /**
     * Change the days on which the course is taught.
     * @param newDays The new days as an array of strings.
     */
    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    /**
     * Get the total hours of the course per week.
     * @return The total weekly hours.
     */
    public int getWeeklyHours() {
        return this.weeklyHours;
    }

    /**
     * Get the list of days the course is taught.
     * @return The array of day strings.
     */
    public String[] getCourseDays() {
        return this.courseDays.toArray(new String[0]);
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

    /**
     * Get the ID of the classroom.
     * @return The classroom ID.
     */
    public String getId() {
        return id;
    }

    /**
     * Get the capacity of the classroom.
     * @return The classroom capacity.
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Get the floor of the classroom.
     * @return The floor of the classroom.
     */
    public String getFloor() {
        return floor;
    }

    /**
     * Get the block of the classroom.
     * @return The block of the classroom.
     */
    public String getBlock() {
        return block;
    }
}

 class Instructor {
    private String name;
    private String surname;
    private String title;
    private String specialty;

    public Instructor(String name, String surname, String title, String specialty) {
        this.name = name;
        this.surname = surname;
        this.title = title;
        this.s specialty = specialty;
    }

    /**
     * Get the total number of students enrolled in all courses taught by the instructor.
     * @return The total number of enrolled students.
     */
    public int getTotalEnrolledStudents() {
        int count = 0;
        for (Course c : getAllCoursesTaught()) {
            count += c.getEnrolledStudents().size();
        }
        return count;
    }

    /**
     * Calculate the remaining quota for all courses taught by the instructor.
     * @return The total remaining quota across all courses.
     */
    public int getRemainingQuota() {
        int remaining = 0;
        for (Course c : getAllCoursesTaught()) {
            remaining += c.getInitialCapacity() - c.getEnrolledStudents().size();
        }
        return remaining;
    }

    /**
     * Get all courses taught by the instructor.
     * @return A list of courses.
     */
    public List<Course> getAllCoursesTaught() {
        return courses;
    }

    private List<Course> courses;
}

 class Student {
    private String enrolledCode;
    private String name;
    private String course;
    private double grade;

    public Student(String enrolledCode, String name, String course, double grade) {
        this.enrolledCode = enrolledCode;
        this.name = name;
        this.course = course;
        this.grade = grade;
    }

    /**
     * Enroll a student in a course.
     * @param course The course to enroll in.
     * @param grade The grade for the course.
     */
    public void enrollInCourse(Course course) {
        if (course.getEnrolledStudents().size() < course.getInitialCapacity()) {
            Enrollment enrollment = new Enrollment(this, course, grade);
            course.addEnrollment(enrollment);
            enrolledCourses.add(enrollment);
        }
    }

    /**
     * Drop a course enrollment for a student.
     * @param course The course to drop.
     */
    public void dropCourse(Course course) {
        for (Enrollment e : enrolledCourses) {
            if (e.getCourse().equals(course)) {
                enrolledCourses.remove(e);
                e.getCourse().removeEnrollment(e);
                break;
            }
        }
    }

    private List<Enrollment> enrolledCourses;

    public void addGrade(double newGrade) {
        this.grade = newGrade;
    }
}

 class Enrollment {
    private Student student;
    private Course course;
    private double grade;

    public Enrollment(Student student, Course course, double grade) {
        this.student = student;
        this.course = course;
        this.grade = grade;
    }

    /**
     * Set the grade for an enrollment.
     * @param newGrade The new grade.
     */
    public void setGrade(double newGrade) {
        this.grade = newGrade;
    }
}
/*=== COMPILE LOG ===
2025-06-29 03:18:42
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:202: 错误: 不是语句
        this.s specialty = specialty;
            ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_025952_DeepSeek-R1-Distill-Qwen-7B\R6_AcademicProgram_sample7\src\FJC.java:202: 错误: 需要';'
        this.s specialty = specialty;
              ^
2 个错误
=== END COMPILE LOG ===*/

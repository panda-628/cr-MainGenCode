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
     * @return The total capacity as an integer.
     */
    public int getTotalClassroomCapacity() {
        int total = 0;
        for (Course course : courses) {
            total += course.getClassroom().getCapacity();
        }
        return total;
    }

    /**
     * Find the number of courses taught on a specific day.
     * @param day The day of the week to check.
     * @return The number of courses on the specified day.
     */
    public int getCourseCountOnDay(String day) {
        int count = 0;
        for (Course course : courses) {
            for (String courseDay : course.getCourseDays()) {
                if (courseDay.equals(day)) {
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    /**
     * Calculate the average grade of students in a specific course.
     * @param courseCode The code of the course to check.
     * @return The average grade, or 0 if no such course exists.
     */
    public double getAverageGradeInCourse(String courseCode) {
        Course course = findCourse(courseCode);
        if (course == null) {
            return 0;
        }
        List<Enrollment> enrollments = course.getEnrollments();
        if (enrollments.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (Enrollment enrollment : enrollments) {
            sum += enrollment.getGrade();
        }
        return sum / enrollments.size();
    }

    private Course findCourse(String code) {
        for (Course course : courses) {
            if (course.getCode().equals(code)) {
                return course;
            }
        }
        return null;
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

    public Course() {
        this.enrollments = new ArrayList<>();
    }

    // Getters and setters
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
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }

    public void increaseQuotaBy(int amount) {
        this.quota += amount;
    }

    public void decreaseQuotaBy(int amount) {
        this.quota -= amount;
    }

    public void changeWeeklyHours(int newHours) {
        this.weeklyHours = newHours;
    }

    public void changeCourseDays(String[] newDays) {
        this.courseDays = newDays;
    }

    public void addEnrollment(Enrollment enrollment) {
        if (!enrollments.contains(enrollment)) {
            enrollments.add(enrollment);
        }
    }

    public void removeEnrollment(Enrollment enrollment) {
        enrollments.remove(enrollment);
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

    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
            course.setInstructor(this);
        }
    }

    public void removeCourse(Course course) {
        if (courses.contains(course)) {
            courses.remove(course);
            course.setInstructor(null);
        }
    }

    /**
     * Calculate the total number of students enrolled in all courses taught by this instructor.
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
     * Calculate the remaining quota across all courses taught by this instructor.
     * @return The sum of remaining quotas for all courses.
     */
    public int getRemainingQuota() {
        int total = 0;
        for (Course course : courses) {
            total += course.getQuota() - course.getEnrollments().size();
        }
        return total;
    }
}

class Classroom {
    private String id;
    private int capacity;
    private String floor;
    private String block;

    public Classroom() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getFloor() { return floor; }
    public void setFloor(String floor) { this.floor = floor; }

    public String getBlock() { return block; }
    public void setBlock(String block) { this.block = block; }
}

class Student {
    private String id;
    private String name;
    private List<Enrollment> enrollments;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.enrollments = new ArrayList<>();
    }

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }

    public void enrollInCourse(Course course) {
        Enrollment enrollment = new Enrollment(this, course, 0.0);
        if (!course.getEnrollments().contains(enrollment)) {
            course.addEnrollment(enrollment);
            this.enrollments.add(enrollment);
        }
    }

    public void dropCourse(Course course) {
        Enrollment enrollment = null;
        for (Enrollment e : enrollments) {
            if (e.getCourse().equals(course)) {
                enrollment = e;
                break;
            }
        }
        if (enrollment != null) {
            course.removeEnrollment(enrollment);
            enrollments.remove(enrollment);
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
2025-06-28 17:58:02
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:2: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:8: 错误: 找不到符号
    public List<Course> getCourses() {
           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:12: 错误: 找不到符号
    public void setCourses(List<Course> courses) {
                           ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:80: 错误: 找不到符号
    private Date startTime;
            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:81: 错误: 找不到符号
    private Date endTime;
            ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:87: 错误: 找不到符号
    private List<Enrollment> enrollments;
            ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:100: 错误: 找不到符号
    public Date getStartTime() { return startTime; }
           ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:101: 错误: 找不到符号
    public void setStartTime(Date startTime) { this.startTime = startTime; }
                             ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:103: 错误: 找不到符号
    public Date getEndTime() { return endTime; }
           ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:104: 错误: 找不到符号
    public void setEndTime(Date endTime) { this.endTime = endTime; }
                           ^
  符号:   类 Date
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:121: 错误: 找不到符号
    public List<Enrollment> getEnrollments() { return enrollments; }
           ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:122: 错误: 找不到符号
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
                               ^
  符号:   类 List
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:241: 错误: 找不到符号
    private List<Enrollment> enrollments;
            ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:256: 错误: 找不到符号
    public List<Enrollment> getEnrollments() { return enrollments; }
           ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:257: 错误: 找不到符号
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
                               ^
  符号:   类 List
  位置: 类 Student
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:156: 错误: 找不到符号
    private List<Course> courses;
            ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:175: 错误: 找不到符号
    public List<Course> getCourses() { return courses; }
           ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:176: 错误: 找不到符号
    public void setCourses(List<Course> courses) { this.courses = courses; }
                           ^
  符号:   类 List
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:5: 错误: 找不到符号
        this.courses = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:56: 错误: 找不到符号
        List<Enrollment> enrollments = course.getEnrollments();
        ^
  符号:   类 List
  位置: 类 AcademicProgram
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:90: 错误: 找不到符号
        this.enrollments = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Course
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:159: 错误: 找不到符号
        this.courses = new ArrayList<>();
                           ^
  符号:   类 ArrayList
  位置: 类 Instructor
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_150803_DMXAPI-DeepSeek-R1-70b\R6_AcademicProgram_sample6\src\FJC.java:246: 错误: 找不到符号
        this.enrollments = new ArrayList<>();
                               ^
  符号:   类 ArrayList
  位置: 类 Student
23 个错误
=== END COMPILE LOG ===*/

import java.time.LocalTime;
import java.util.*;

 class AcademicProgramSystem {
 enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    public static class Classroom {
        private String id;
        private int capacity;
        private int floor;
        private String block;

public AcademicProgramSystem() {
        }
        public Classroom() {}

        public Classroom(String id, int capacity, int floor, String block) {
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
        public int getFloor() { return floor; }
        public void setFloor(int floor) { this.floor = floor; }
        public String getBlock() { return block; }
        public void setBlock(String block) { this.block = block; }
    }

    public static class Instructor {
        private String name;
        private String surname;
        private String title;
        private String specialty;
        private Set<Course> courses = new HashSet<>();

        public Instructor() {}

        public Instructor(String name, String surname, String title, String specialty) {
            this.name = name;
            this.surname = surname;
            this.title = title;
            this.specialty = specialty;
        }

        // Relationship management
        public void addCourse(Course course) {
            if (!courses.contains(course)) {
                courses.add(course);
                course.addInstructor(this);
            }
        }

        public void removeCourse(Course course) {
            if (courses.contains(course)) {
                courses.remove(course);
                course.removeInstructor(this);
            }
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
        public Set<Course> getCourses() { return Collections.unmodifiableSet(courses); }
    }

    public static class Student {
        private String name;
        private String surname;
        private Set<Course> enrolledCourses = new HashSet<>();

        public Student() {}

        public Student(String name, String surname) {
            this.name = name;
            this.surname = surname;
        }

        // Enrollment management
        public void enrollInCourse(Course course) {
            if (!enrolledCourses.contains(course)) {
                enrolledCourses.add(course);
                course.enrollStudent(this);
            }
        }

        public void dropCourse(Course course) {
            if (enrolledCourses.contains(course)) {
                enrolledCourses.remove(course);
                course.dropStudent(this);
            }
        }

        public String generateTranscript() {
            StringBuilder sb = new StringBuilder();
            sb.append("Transcript for: ").append(name).append(" ").append(surname).append("\n");
            for (Course course : enrolledCourses) {
                Double grade = course.getGrade(this);
                sb.append(course.getCode())
                  .append(" - ")
                  .append(course.getName())
                  .append(": ")
                  .append(grade != null ? grade : "N/A")
                  .append("\n");
            }
            return sb.toString();
        }

        // Getters and Setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getSurname() { return surname; }
        public void setSurname(String surname) { this.surname = surname; }
        public Set<Course> getEnrolledCourses() { return Collections.unmodifiableSet(enrolledCourses); }
    }

    public static class Course {
        private String name;
        private String code;
        private LocalTime startTime;
        private LocalTime endTime;
        private Set<Day> days = new HashSet<>();
        private Classroom classroom;
        private Set<Instructor> instructors = new HashSet<>();
        private Set<Student> enrolledStudents = new HashSet<>();
        private Map<Student, Double> grades = new HashMap<>();
        private AcademicProgram academicProgram;
        private int quota;

        public Course() {}

        public Course(String name, String code, int quota) {
            this.name = name;
            this.code = code;
            this.quota = quota;
        }

        // Relationship management
        public void setAcademicProgram(AcademicProgram academicProgram) {
            if (this.academicProgram != null) {
                this.academicProgram.removeCourse(this);
            }
            this.academicProgram = academicProgram;
            if (academicProgram != null) {
                academicProgram.addCourse(this);
            }
        }

        public void addInstructor(Instructor instructor) {
            if (!instructors.contains(instructor)) {
                instructors.add(instructor);
                instructor.addCourse(this);
            }
        }

        public void removeInstructor(Instructor instructor) {
            if (instructors.contains(instructor)) {
                instructors.remove(instructor);
                instructor.removeCourse(this);
            }
        }

        public void enrollStudent(Student student) {
            if (enrolledStudents.size() >= quota) {
                throw new IllegalStateException("Course quota exceeded");
            }
            if (!enrolledStudents.contains(student)) {
                enrolledStudents.add(student);
                student.enrollInCourse(this);
            }
        }

        public void dropStudent(Student student) {
            if (enrolledStudents.contains(student)) {
                enrolledStudents.remove(student);
                student.dropCourse(this);
                grades.remove(student);
            }
        }

        // Grade management
        public void setGrade(Student student, double grade) {
            if (!enrolledStudents.contains(student)) {
                throw new IllegalArgumentException("Student not enrolled in course");
            }
            grades.put(student, grade);
        }

        public Double getGrade(Student student) {
            return grades.get(student);
        }

        /**
         * Calculate the average grade of enrolled students in this course.
         * @return Average grade of students with assigned grades, or 0.0 if no grades available
         */
        public double calculateAverageGrade() {
            if (grades.isEmpty()) {
                return 0.0;
            }
            double sum = 0.0;
            for (Double grade : grades.values()) {
                sum += grade;
            }
            return sum / grades.size();
        }

        // Quota management
        public void increaseQuota(int amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            quota += amount;
        }

        public void decreaseQuota(int amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Amount must be positive");
            }
            if (quota - amount < enrolledStudents.size()) {
                throw new IllegalStateException("Cannot decrease below current enrollment");
            }
            quota -= amount;
        }

        // Day management
        public void addDay(Day day) {
            days.add(day);
        }

        public void removeDay(Day day) {
            days.remove(day);
        }

        // Time validation
        public void setStartTime(LocalTime startTime) {
            if (endTime != null && startTime.isAfter(endTime)) {
                throw new IllegalArgumentException("Start time must be before end time");
            }
            this.startTime = startTime;
        }

        public void setEndTime(LocalTime endTime) {
            if (startTime != null && endTime.isBefore(startTime)) {
                throw new IllegalArgumentException("End time must be after start time");
            }
            this.endTime = endTime;
        }

        // Getters and Setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }
        public LocalTime getStartTime() { return startTime; }
        public LocalTime getEndTime() { return endTime; }
        public Set<Day> getDays() { return Collections.unmodifiableSet(days); }
        public Classroom getClassroom() { return classroom; }
        public void setClassroom(Classroom classroom) { this.classroom = classroom; }
        public Set<Instructor> getInstructors() { return Collections.unmodifiableSet(instructors); }
        public Set<Student> getEnrolledStudents() { return Collections.unmodifiableSet(enrolledStudents); }
        public int getEnrolledCount() { return enrolledStudents.size(); }
        public AcademicProgram getAcademicProgram() { return academicProgram; }
        public int getQuota() { return quota; }
        public void setQuota(int quota) { 
            if (quota < enrolledStudents.size()) {
                throw new IllegalArgumentException("Quota cannot be below current enrollment");
            }
            this.quota = quota; 
        }
        public int getRemainingQuota() { return quota - enrolledStudents.size(); }
    }

    public static class AcademicProgram {
        private String name;
        private Set<Course> courses = new HashSet<>();

        public AcademicProgram() {}

        public AcademicProgram(String name) {
            this.name = name;
        }

        // Course management
        public void addCourse(Course course) {
            if (!courses.contains(course)) {
                courses.add(course);
                course.setAcademicProgram(this);
            }
        }

        public void removeCourse(Course course) {
            if (courses.contains(course)) {
                courses.remove(course);
                course.setAcademicProgram(null);
            }
        }

        /**
         * Calculate total capacity of all distinct classrooms used in this program.
         * @return Sum of capacities of all unique classrooms
         */
        public int getTotalClassroomCapacity() {
            Set<Classroom> distinctClassrooms = new HashSet<>();
            for (Course course : courses) {
                distinctClassrooms.add(course.getClassroom());
            }
            
            int totalCapacity = 0;
            for (Classroom classroom : distinctClassrooms) {
                totalCapacity += classroom.getCapacity();
            }
            return totalCapacity;
        }

        /**
         * Count distinct students enrolled in courses taught by a specific instructor.
         * @param instructor Instructor to query
         * @return Number of distinct students in instructor's courses
         */
        public int getNumberOfStudentsInInstructorCourses(Instructor instructor) {
            Set<Student> distinctStudents = new HashSet<>();
            for (Course course : instructor.getCourses()) {
                if (courses.contains(course)) {
                    distinctStudents.addAll(course.getEnrolledStudents());
                }
            }
            return distinctStudents.size();
        }

        /**
         * Calculate average grade for students in a specific course.
         * @param course Target course (must belong to this program)
         * @return Average grade, or 0.0 if no grades available
         * @throws IllegalArgumentException if course doesn't belong to program
         */
        public double getAverageGradeInCourse(Course course) {
            if (!courses.contains(course)) {
                throw new IllegalArgumentException("Course not in this academic program");
            }
            return course.calculateAverageGrade();
        }

        /**
         * Count courses scheduled on a specific day.
         * @param day Target day to check
         * @return Number of courses occurring on this day
         */
        public int countCoursesOnDay(Day day) {
            int count = 0;
            for (Course course : courses) {
                if (course.getDays().contains(day)) {
                    count++;
                }
            }
            return count;
        }

        /**
         * Calculate total remaining quota for all courses taught by an instructor.
         * @param instructor Instructor to query
         * @return Sum of remaining quotas in instructor's courses
         */
        public int getRemainingQuotaForInstructor(Instructor instructor) {
            int totalRemaining = 0;
            for (Course course : instructor.getCourses()) {
                if (courses.contains(course)) {
                    totalRemaining += course.getRemainingQuota();
                }
            }
            return totalRemaining;
        }

        // Getters and Setters
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public Set<Course> getCourses() { return Collections.unmodifiableSet(courses); }
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:56:20
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

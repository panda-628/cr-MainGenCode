
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class InstructorTest {
    // Do not generate @Before public void setUp() {...}

    @org.junit.Test
    public void tc1_SingleCourseSingleStudent() {
        // Test logic for single course with a single student
        Instructor instructor = new Instructor("John", "Doe", "Professor", "Computer Science");
        Course course = new Course("Intro to Programming", "CS101", new Date(), new Date(), new String[] { "Monday" },
                30, 3);
        Student student = new Student();
        Enrollment enrollment = new Enrollment(student, course);
        enrollment.setGrade(85.0); // setting a grade for the purpose of the test
        List<Enrollment> enrollments = new ArrayList<>();
        enrollments.add(enrollment);
        course.setEnrollments(enrollments);
        instructor.getCourses().add(course);

        int totalStudents = instructor.getTotalEnrolledStudents(); // Testing: getTotalEnrolledStudents()

        assertEquals("Expected total students to be 1", 1, totalStudents);
    }

    @org.junit.Test
    public void tc2_SingleCourseMultipleStudents() {
        // Test logic for single course with multiple students
        Instructor instructor = new Instructor("Jane", "Smith", "Associate Professor", "Software Engineering");
        Course course = new Course("Data Structures", "CS102", new Date(), new Date(), new String[] { "Tuesday" }, 30,
                3);

        for (int i = 0; i < 25; i++) {
            Student student = new Student();
            Enrollment enrollment = new Enrollment(student, course);
            enrollment.setGrade(75.0 + i); // setting grades for each student
            course.getEnrollments().add(enrollment);
        }
        instructor.getCourses().add(course);

        int totalStudents = instructor.getTotalEnrolledStudents(); // Testing: getTotalEnrolledStudents()

        assertEquals("Expected total students to be 25", 25, totalStudents);
    }

    @org.junit.Test
    public void tc3_MultipleCoursesSingleStudentPerCourse() {
        // Test logic for multiple courses with one student each
        Instructor instructor = new Instructor("Michael", "Brown", "Lecturer", "Data Science");
        Course course1 = new Course("Machine Learning", "CS201", new Date(), new Date(), new String[] { "Wednesday" },
                30, 3);
        Course course2 = new Course("Artificial Intelligence", "CS202", new Date(), new Date(),
                new String[] { "Thursday" }, 30, 3);
        Course course3 = new Course("Big Data", "CS203", new Date(), new Date(), new String[] { "Friday" }, 30, 3);

        Student student1 = new Student();
        Enrollment enrollment1 = new Enrollment(student1, course1);
        course1.getEnrollments().add(enrollment1);

        Student student2 = new Student();
        Enrollment enrollment2 = new Enrollment(student2, course2);
        course2.getEnrollments().add(enrollment2);

        Student student3 = new Student();
        Enrollment enrollment3 = new Enrollment(student3, course3);
        course3.getEnrollments().add(enrollment3);

        instructor.getCourses().add(course1);
        instructor.getCourses().add(course2);
        instructor.getCourses().add(course3);

        int totalStudents = instructor.getTotalEnrolledStudents(); // Testing: getTotalEnrolledStudents()

        assertEquals("Expected total students to be 3", 3, totalStudents);
    }

    @org.junit.Test
    public void tc4_MultipleCoursesVaryingStudentsPerCourse() {
        // Test logic for multiple courses with varying number of students
        Instructor instructor = new Instructor("Emily", "Jones", "Assistant Professor", "Web Development");
        Course course1 = new Course("Frontend Development", "CS301", new Date(), new Date(), new String[] { "Monday" },
                30, 3);
        Course course2 = new Course("Backend Development", "CS302", new Date(), new Date(), new String[] { "Tuesday" },
                30, 3);
        Course course3 = new Course("Full Stack Development", "CS303", new Date(), new Date(),
                new String[] { "Wednesday" }, 30, 3);
        Course course4 = new Course("DevOps", "CS304", new Date(), new Date(), new String[] { "Thursday" }, 30, 3);

        for (int i = 0; i < 5; i++) {
            course1.getEnrollments().add(new Enrollment(new Student(), course1)); // 5 students in course1
        }

        for (int i = 0; i < 10; i++) {
            course2.getEnrollments().add(new Enrollment(new Student(), course2)); // 10 students in course2
        }

        for (int i = 0; i < 15; i++) {
            course3.getEnrollments().add(new Enrollment(new Student(), course3)); // 15 students in course3
        }

        for (int i = 0; i < 20; i++) {
            course4.getEnrollments().add(new Enrollment(new Student(), course4)); // 20 students in course4
        }

        instructor.getCourses().add(course1);
        instructor.getCourses().add(course2);
        instructor.getCourses().add(course3);
        instructor.getCourses().add(course4);

        int totalStudents = instructor.getTotalEnrolledStudents(); // Testing: getTotalEnrolledStudents()

        assertEquals("Expected total students to be 50", 50, totalStudents);
    }

    @org.junit.Test
    public void tc5_NoCourses() {
        // Test logic for instructor with no courses
        Instructor instructor = new Instructor("David", "Wilson", "Reader", "Cyber Security");

        int totalStudents = instructor.getTotalEnrolledStudents(); // Testing: getTotalEnrolledStudents()

        assertEquals("Expected total students to be 0", 0, totalStudents);
    }
}

/*
 * compile_result:
 * 
 * 
 * 
 * run_result:
 * JUnit version 4.13.2
 * .....
 * Time: 0.007
 * 
 * OK (5 tests)
 * 
 * 
 */
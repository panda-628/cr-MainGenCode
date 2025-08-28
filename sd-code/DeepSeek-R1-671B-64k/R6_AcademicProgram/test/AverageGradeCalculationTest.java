
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class AverageGradeCalculationTest {
    // Do not generate @Before public void setUp() {...}

    @org.junit.Test
    public void tc1_AverageGradeCalculation() {
        // Testing: getAverageGradeInCourse(String courseCode)
        Date startTime = new Date();
        Date endTime = new Date();
        Course course = new Course("Software Engineering", "SE101", startTime, endTime, new String[] { "Monday" }, 30,
                2);

        Enrollment enrollment1 = new Enrollment(new Student(), course);
        enrollment1.setGrade(80.0);
        Enrollment enrollment2 = new Enrollment(new Student(), course);
        enrollment2.setGrade(90.0);

        List<Enrollment> enrollments = new ArrayList<>();
        enrollments.add(enrollment1);
        enrollments.add(enrollment2);

        course.setEnrollments(enrollments);

        AcademicProgram program = new AcademicProgram();
        program.getCourses().add(course);

        double expectedAverage = 85.0;
        double actualAverage = program.getAverageGradeInCourse("SE101");

        assertEquals("Average grade mismatch for multiple students in the course", expectedAverage, actualAverage,
                0.01);
    }

    @org.junit.Test
    public void tc2_AverageGradeCalculationSingleStudent() {
        // Testing: getAverageGradeInCourse(String courseCode)
        Date startTime = new Date();
        Date endTime = new Date();
        Course course = new Course("Database Systems", "DB101", startTime, endTime, new String[] { "Tuesday" }, 30, 3);

        Enrollment enrollment = new Enrollment(new Student(), course);
        enrollment.setGrade(100.0);

        List<Enrollment> enrollments = new ArrayList<>();
        enrollments.add(enrollment);

        course.setEnrollments(enrollments);

        AcademicProgram program = new AcademicProgram();
        program.getCourses().add(course);

        double expectedAverage = 100.0;
        double actualAverage = program.getAverageGradeInCourse("DB101");

        assertEquals("Average grade mismatch for single student in the course", expectedAverage, actualAverage, 0.01);
    }

    @org.junit.Test
    public void tc3_AverageGradeCalculationNoStudents() {
        // Testing: getAverageGradeInCourse(String courseCode)
        Date startTime = new Date();
        Date endTime = new Date();
        Course course = new Course("English Literature", "ENG101", startTime, endTime, new String[] { "Wednesday" }, 30,
                4);

        course.setEnrollments(new ArrayList<>());

        AcademicProgram program = new AcademicProgram();
        program.getCourses().add(course);

        double expectedAverage = 0.0;
        double actualAverage = program.getAverageGradeInCourse("ENG101");

        // No modification needed: the functional code correctly returns an average of
        // 0.0 when there are no students.
        assertEquals("Average grade should be 0 for a course with no students", expectedAverage, actualAverage, 0.01);
    }

    @org.junit.Test
    public void tc4_AverageGradeCalculationSameGrades() {
        // Testing: getAverageGradeInCourse(String courseCode)
        Date startTime = new Date();
        Date endTime = new Date();
        Course course = new Course("Operating Systems", "OS101", startTime, endTime, new String[] { "Thursday" }, 30,
                3);

        Enrollment enrollment1 = new Enrollment(new Student(), course);
        enrollment1.setGrade(75.0);
        Enrollment enrollment2 = new Enrollment(new Student(), course);
        enrollment2.setGrade(75.0);

        List<Enrollment> enrollments = new ArrayList<>();
        enrollments.add(enrollment1);
        enrollments.add(enrollment2);

        course.setEnrollments(enrollments);

        AcademicProgram program = new AcademicProgram();
        program.getCourses().add(course);

        double expectedAverage = 75.0;
        double actualAverage = program.getAverageGradeInCourse("OS101");

        assertEquals("Average grade mismatch for students with the same grade", expectedAverage, actualAverage, 0.01);
    }

    @org.junit.Test
    public void tc5_AverageGradeCalculationMixedGrades() {
        // Testing: getAverageGradeInCourse(String courseCode)
        Date startTime = new Date();
        Date endTime = new Date();
        Course course = new Course("Web Development", "WD101", startTime, endTime, new String[] { "Friday" }, 30, 2);

        Enrollment enrollment1 = new Enrollment(new Student(), course);
        enrollment1.setGrade(0.0);
        Enrollment enrollment2 = new Enrollment(new Student(), course);
        enrollment2.setGrade(90.0);

        List<Enrollment> enrollments = new ArrayList<>();
        enrollments.add(enrollment1);
        enrollments.add(enrollment2);

        course.setEnrollments(enrollments);

        AcademicProgram program = new AcademicProgram();
        program.getCourses().add(course);

        double expectedAverage = 45.0; // (0 + 90) / 2
        double actualAverage = program.getAverageGradeInCourse("WD101");

        assertEquals("Average grade mismatch with valid and zero grades", expectedAverage, actualAverage, 0.01);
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
 * Time: 0.009
 * 
 * OK (5 tests)
 * 
 * 
 */
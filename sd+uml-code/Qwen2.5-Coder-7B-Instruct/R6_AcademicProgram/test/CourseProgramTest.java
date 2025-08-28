
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Date;
import org.junit.Test;
public class CourseProgramTest {

    @Test
    public void tc1_SingleCourseOnGivenDay() {
        // Test logic
        AcademicProgram program = new AcademicProgram();
        Classroom classroom = new Classroom("101", 30, "1st", "A");
        String courseCode = "CS101";
        String[] courseDays = { "Monday", "Wednesday" };
        Course course = new Course("Intro to Programming", courseCode, new Date(), new Date(), courseDays, 30, 3);
        course.setClassroom(classroom);
        program.getCourses().add(course);

        // Assertions
        assertEquals("The number of courses on the given day should be 1.", 1, program.getCourseCountOnDay("Monday"));
    }

    @Test
    public void tc2_NoCoursesOnGivenDay() {
        // Test logic
        AcademicProgram program = new AcademicProgram();
        Classroom classroom = new Classroom("101", 30, "1st", "A");
        Course course1 = new Course("Math", "MTH101", new Date(), new Date(), new String[] { "Tuesday" }, 30, 3);
        Course course2 = new Course("Physics", "PHY101", new Date(), new Date(), new String[] { "Thursday" }, 30, 3);
        program.getCourses().add(course1);
        program.getCourses().add(course2);

        // Assertions
        assertEquals("The number of courses on the given day should be 0.", 0, program.getCourseCountOnDay("Monday"));
    }

    @Test
    public void tc3_MultipleCoursesOnGivenDay() {
        // Test logic
        AcademicProgram program = new AcademicProgram();
        Classroom classroom = new Classroom("101", 30, "1st", "A");
        String courseCode1 = "CS101";
        String[] courseDays1 = { "Monday" };
        String courseCode2 = "CS102";
        String[] courseDays2 = { "Monday" };
        String courseCode3 = "CS103";
        String[] courseDays3 = { "Monday" };
        String courseCode4 = "CS104";
        String[] courseDays4 = { "Tuesday" };
        Course course1 = new Course("Intro to Programming", courseCode1, new Date(), new Date(), courseDays1, 30, 3);
        Course course2 = new Course("Data Structures", courseCode2, new Date(), new Date(), courseDays2, 30, 3);
        Course course3 = new Course("Operating Systems", courseCode3, new Date(), new Date(), courseDays3, 30, 3);
        Course course4 = new Course("Networking", courseCode4, new Date(), new Date(), courseDays4, 30, 3);
        program.getCourses().add(course1);
        program.getCourses().add(course2);
        program.getCourses().add(course3);
        program.getCourses().add(course4);

        // Assertions
        assertEquals("The number of courses on the given day should be 3.", 3, program.getCourseCountOnDay("Monday"));
    }

    @Test
    public void tc4_MixedCoursesOnGivenDay() {
        // Test logic
        AcademicProgram program = new AcademicProgram();
        Classroom classroom = new Classroom("101", 30, "1st", "A");
        String courseCode1 = "CS101";
        String[] courseDays1 = { "Monday" };
        String courseCode2 = "CS102";
        String[] courseDays2 = { "Tuesday" };
        String courseCode3 = "CS103";
        String[] courseDays3 = { "Monday" };
        String courseCode4 = "CS104";
        String[] courseDays4 = { "Wednesday" };
        String courseCode5 = "CS105";
        String[] courseDays5 = { "Monday" };
        String courseCode6 = "CS106";
        String[] courseDays6 = { "Thursday" };
        String courseCode7 = "CS107";
        String[] courseDays7 = { "Monday" };
        String courseCode8 = "CS108";
        String[] courseDays8 = { "Friday" };
        Course course1 = new Course("Course1", courseCode1, new Date(), new Date(), courseDays1, 30, 3);
        Course course2 = new Course("Course2", courseCode2, new Date(), new Date(), courseDays2, 30, 3);
        Course course3 = new Course("Course3", courseCode3, new Date(), new Date(), courseDays3, 30, 3);
        Course course4 = new Course("Course4", courseCode4, new Date(), new Date(), courseDays4, 30, 3);
        Course course5 = new Course("Course5", courseCode5, new Date(), new Date(), courseDays5, 30, 3);
        Course course6 = new Course("Course6", courseCode6, new Date(), new Date(), courseDays6, 30, 3);
        Course course7 = new Course("Course7", courseCode7, new Date(), new Date(), courseDays7, 30, 3);
        Course course8 = new Course("Course8", courseCode8, new Date(), new Date(), courseDays8, 30, 3);
        program.getCourses().add(course1);
        program.getCourses().add(course2);
        program.getCourses().add(course3);
        program.getCourses().add(course4);
        program.getCourses().add(course5);
        program.getCourses().add(course6);
        program.getCourses().add(course7);
        program.getCourses().add(course8);

        // Assertions
        assertEquals("The number of courses on the given day should be 4.", 4, program.getCourseCountOnDay("Monday"));
    }

    @Test
    public void tc5_EmptyAcademicProgram() {
        // Test logic
        AcademicProgram program = new AcademicProgram();

        // Assertions
        assertEquals("The number of courses on the given day should be 0.", 0, program.getCourseCountOnDay("Monday"));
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
 * Time: 0.014
 * 
 * OK (5 tests)
 * 
 * 
 */
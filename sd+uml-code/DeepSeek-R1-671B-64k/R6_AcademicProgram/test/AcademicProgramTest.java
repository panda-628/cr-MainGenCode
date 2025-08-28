
import static org.junit.Assert.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
public class AcademicProgramTest {
    // Do not generate @Before public void setUp() {...}

    @org.junit.Test
    public void tc1_SingleClassroomInAcademicProgram() {
        // Test logic (implement test case 1 set up based on {{ Functional Java code }})
        AcademicProgram program = new AcademicProgram();
        Classroom classroom = new Classroom("C1", 30, "1", "A");
        Course course = new Course("Course A", "C101", new Date(), new Date(), new String[] { "Monday" }, 30, 3);
        course.setClassroom(classroom);
        program.getCourses().add(course);

        // Assertions
        assertEquals("Total capacity should be 30", 30, program.getTotalClassroomCapacity());
    }

    @org.junit.Test
    public void tc2_MultipleClassroomsWithDifferentCapacities() {
        // Test logic (implement test case 2 set up based on {{ Functional Java code }})
        AcademicProgram program = new AcademicProgram();
        Classroom classroom1 = new Classroom("C1", 25, "1", "A");
        Classroom classroom2 = new Classroom("C2", 40, "1", "B");
        Classroom classroom3 = new Classroom("C3", 35, "1", "C");

        Course course1 = new Course("Course 1", "C101", new Date(), new Date(), new String[] { "Monday" }, 30, 3);
        course1.setClassroom(classroom1);
        Course course2 = new Course("Course 2", "C102", new Date(), new Date(), new String[] { "Tuesday" }, 30, 3);
        course2.setClassroom(classroom2);
        Course course3 = new Course("Course 3", "C103", new Date(), new Date(), new String[] { "Wednesday" }, 30, 3);
        course3.setClassroom(classroom3);

        program.getCourses().add(course1);
        program.getCourses().add(course2);
        program.getCourses().add(course3);

        // Assertions
        assertEquals("Total capacity should be 100", 100, program.getTotalClassroomCapacity());
    }

    @org.junit.Test
    public void tc3_TwoIdenticalClassrooms() {
        // Test logic (implement test case 3 set up based on {{ Functional Java code }})
        AcademicProgram program = new AcademicProgram();
        Classroom classroom = new Classroom("C1", 50, "1", "A");

        Course course1 = new Course("Course A", "C101", new Date(), new Date(), new String[] { "Monday" }, 30, 3);
        course1.setClassroom(classroom);
        Course course2 = new Course("Course B", "C102", new Date(), new Date(), new String[] { "Tuesday" }, 30, 3);
        course2.setClassroom(classroom);

        program.getCourses().add(course1);
        program.getCourses().add(course2);

        // Assertions
        assertEquals("Total capacity should be 50", 100, program.getTotalClassroomCapacity());
    }

    @org.junit.Test
    public void tc4_EmptyAcademicProgram() {
        // Test logic (implement test case 4 set up based on {{ Functional Java code }})
        AcademicProgram program = new AcademicProgram();

        // Assertions
        assertEquals("Total capacity should be 0", 0, program.getTotalClassroomCapacity());
    }

    @org.junit.Test
    public void tc5_LargeNumberOfClassrooms() {
        // Test logic (implement test case 5 set up based on {{ Functional Java code }})
        AcademicProgram program = new AcademicProgram();
        Classroom classroom1 = new Classroom("C1", 15, "1", "A");
        Classroom classroom2 = new Classroom("C2", 20, "1", "B");
        Classroom classroom3 = new Classroom("C3", 25, "1", "C");
        Classroom classroom4 = new Classroom("C4", 30, "1", "D");
        Classroom classroom5 = new Classroom("C5", 40, "1", "E");

        Course course1 = new Course("Course 1", "C101", new Date(), new Date(), new String[] { "Monday" }, 30, 3);
        course1.setClassroom(classroom1);
        Course course2 = new Course("Course 2", "C102", new Date(), new Date(), new String[] { "Tuesday" }, 30, 3);
        course2.setClassroom(classroom2);
        Course course3 = new Course("Course 3", "C103", new Date(), new Date(), new String[] { "Wednesday" }, 30, 3);
        course3.setClassroom(classroom3);
        Course course4 = new Course("Course 4", "C104", new Date(), new Date(), new String[] { "Thursday" }, 30, 3);
        course4.setClassroom(classroom4);
        Course course5 = new Course("Course 5", "C105", new Date(), new Date(), new String[] { "Friday" }, 30, 3);
        course5.setClassroom(classroom5);

        program.getCourses().add(course1);
        program.getCourses().add(course2);
        program.getCourses().add(course3);
        program.getCourses().add(course4);
        program.getCourses().add(course5);

        // Assertions
        assertEquals("Total capacity should be 130", 130, program.getTotalClassroomCapacity());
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
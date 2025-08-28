import java.util.*;
import java.util.Map;
import static org.junit.Assert.assertEquals;
// Other required imports
public class UniversityStudentCountTest {

    // Test Case 1: "Count in empty course"
    @org.junit.Test
    public void tc1_countInEmptyCourse() {
        // Test logic
        Date openingDate = new Date();
        University university = new University(openingDate);

        Course courseC1 = new Course("C1", CourseType.RESEARCH_BASED);
        university.addCourse(courseC1);

        Map.Entry<Integer, Integer> result = university.countStudentsByType(courseC1);

        // Assertions
        assertEquals("Full-time students count mismatch", 0, result.getKey().intValue());
        assertEquals("Part-time students count mismatch", 0, result.getValue().intValue());
    }

    // Test Case 2: "Count 1 full-time student"
    @org.junit.Test
    public void tc2_count1FullTimeStudent() {
        // Test logic
        Date openingDate = new Date();
        University university = new University(openingDate);

        Course courseC1 = new Course("C1", CourseType.PROJECT_BASED);
        university.addCourse(courseC1);

        Student studentS1 = new Student("S1", "001", StudentType.FULL_TIME);
        studentS1.enroll(courseC1, openingDate);

        university.setStudents(Collections.singletonList(studentS1));

        Map.Entry<Integer, Integer> result = university.countStudentsByType(courseC1);

        // Assertions
        assertEquals("Full-time students count mismatch", 1, result.getKey().intValue());
        assertEquals("Part-time students count mismatch", 0, result.getValue().intValue());
    }

    // Test Case 3: "Count 1 part-time student"
    @org.junit.Test
    public void tc3_count1PartTimeStudent() {
        // Test logic
        Date openingDate = new Date();
        University university = new University(openingDate);

        Course courseC1 = new Course("C1", CourseType.RESEARCH_BASED);
        university.addCourse(courseC1);

        Student studentS1 = new Student("S1", "002", StudentType.PART_TIME);
        studentS1.enroll(courseC1, openingDate);

        university.setStudents(Collections.singletonList(studentS1));

        Map.Entry<Integer, Integer> result = university.countStudentsByType(courseC1);

        // Assertions
        assertEquals("Full-time students count mismatch", 0, result.getKey().intValue());
        assertEquals("Part-time students count mismatch", 1, result.getValue().intValue());
    }

    // Test Case 4: "Count mixed student types"
    @org.junit.Test
    public void tc4_countMixedStudentTypes() {
        // Test logic
        Date openingDate = new Date();
        University university = new University(openingDate);

        Course courseC1 = new Course("C1", CourseType.PROJECT_BASED);
        university.addCourse(courseC1);

        Student studentS1 = new Student("S1", "003", StudentType.FULL_TIME);
        Student studentS2 = new Student("S2", "004", StudentType.PART_TIME);

        studentS1.enroll(courseC1, openingDate);
        studentS2.enroll(courseC1, openingDate);

        university.setStudents(Arrays.asList(studentS1, studentS2));

        Map.Entry<Integer, Integer> result = university.countStudentsByType(courseC1);

        // Assertions
        assertEquals("Full-time students count mismatch", 1, result.getKey().intValue());
        assertEquals("Part-time students count mismatch", 1, result.getValue().intValue());
    }

    // Test Case 5: "Count in non-existent course"
    @org.junit.Test
    public void tc5_countInNonExistentCourse() {
        // Test logic
        Date openingDate = new Date();
        University university = new University(openingDate);

        Course courseC99 = new Course("C99", CourseType.RESEARCH_BASED);

        Map.Entry<Integer, Integer> result = university.countStudentsByType(courseC99);

        // Assertions
        assertEquals("Full-time students count mismatch", 0, result.getKey().intValue());
        assertEquals("Part-time students count mismatch", 0, result.getValue().intValue());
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
 * Time: 0.013
 * 
 * OK (5 tests)
 * 
 * 
 */
import org.junit.Test;
import java.util.Date;
import java.util.Map;
import static org.junit.Assert.assertEquals;
public class UniversityCountTest {

    private University university;
    private Course course;

    @Test
    public void testCase1_CountInEmptyUniversity() {
        // Test case 1: "Count in empty university"
        university = new University(new Date());

        Map.Entry<Integer, Integer> result = university.countCoursesByType();

        assertEquals("Research course count should be 0", 0, result.getKey().intValue());
        assertEquals("Project course count should be 0", 0, result.getValue().intValue());
    }

    @Test
    public void testCase2_Count1ResearchCourse() {
        // Test case 2: "Count 1 research course"
        university = new University(new Date());
        course = new Course("C1", CourseType.RESEARCH_BASED);

        university.addCourse(course);

        Map.Entry<Integer, Integer> result = university.countCoursesByType();

        assertEquals("Research course count should be 1", 1, result.getKey().intValue());
        assertEquals("Project course count should be 0", 0, result.getValue().intValue());
    }

    @Test
    public void testCase3_Count1ProjectCourse() {
        // Test case 3: "Count 1 project course"
        university = new University(new Date());
        course = new Course("C1", CourseType.PROJECT_BASED);

        university.addCourse(course);

        Map.Entry<Integer, Integer> result = university.countCoursesByType();

        assertEquals("Research course count should be 0", 0, result.getKey().intValue());
        assertEquals("Project course count should be 1", 1, result.getValue().intValue());
    }

    @Test
    public void testCase4_CountMixedCourseTypes() {
        // Test case 4: "Count mixed course types"
        university = new University(new Date());
        Course course1 = new Course("C1", CourseType.RESEARCH_BASED);
        Course course2 = new Course("C2", CourseType.PROJECT_BASED);

        university.addCourse(course1);
        university.addCourse(course2);

        Map.Entry<Integer, Integer> result = university.countCoursesByType();

        assertEquals("Research course count should be 1", 1, result.getKey().intValue());
        assertEquals("Project course count should be 1", 1, result.getValue().intValue());
    }

    @Test
    public void testCase5_Count5ResearchCourses() {
        // Test case 5: "Count 5 research courses"
        university = new University(new Date());

        for (int i = 1; i <= 5; i++) {
            Course researchCourse = new Course("C" + i, CourseType.RESEARCH_BASED);
            university.addCourse(researchCourse);
        }

        Map.Entry<Integer, Integer> result = university.countCoursesByType();

        assertEquals("Research course count should be 5", 5, result.getKey().intValue());
        assertEquals("Project course count should be 0", 0, result.getValue().intValue());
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
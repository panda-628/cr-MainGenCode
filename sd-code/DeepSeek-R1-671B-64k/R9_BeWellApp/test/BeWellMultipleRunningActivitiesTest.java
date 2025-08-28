import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;
public class BeWellMultipleRunningActivitiesTest {

    @Test
    public void testSingleDayWithMultipleRunningActivities() {
        try {
            // Setup for Test Case 1
            BeWell app = new BeWell();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            Date date1 = sdf.parse("2023-10-01");
            DayRecord dayRecord1 = new DayRecord(date1);

            // Create RunningActivity instances
            RunningActivity run1 = new RunningActivity(6.0, 720, 1200, 5.0);
            RunningActivity run2 = new RunningActivity(6.0, 720, 1200, 3.5);
            RunningActivity run3 = new RunningActivity(6.0, 720, 1200, 2.0);

            dayRecord1.setRunnings(Arrays.asList(run1, run2, run3));

            // Add DayRecord to BeWell
            app.setDayRecords(Arrays.asList(dayRecord1));

            // Assertions
            assertEquals("Total distance mismatch", 10.5, app.calculateTotalDistance(), 0.01);

        } catch (ParseException e) {
            e.printStackTrace();
            fail("Parsing error: " + e.getMessage());
        }
    }

    @Test
    public void testSingleDayWithNoRunningActivities() {
        try {
            // Setup for Test Case 2
            BeWell app = new BeWell();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            Date date2 = sdf.parse("2023-10-02");
            DayRecord dayRecord2 = new DayRecord(date2);

            // Set the runnings of DayRecord to an empty list
            dayRecord2.setRunnings(new ArrayList<RunningActivity>());

            // Add DayRecord to BeWell
            app.setDayRecords(Arrays.asList(dayRecord2));

            // Assertions
            assertEquals("Total distance for no activities should be 0", 0.0, app.calculateTotalDistance(), 0.01);

        } catch (ParseException e) {
            e.printStackTrace();
            fail("Parsing error: " + e.getMessage());
        }
    }

    @Test
    public void testMultipleDaysWithMixedRunningActivities() {
        try {
            // Setup for Test Case 3
            BeWell app = new BeWell();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            Date date3 = sdf.parse("2023-10-03");
            Date date4 = sdf.parse("2023-10-04");
            DayRecord dayRecord3 = new DayRecord(date3);
            DayRecord dayRecord4 = new DayRecord(date4);

            // Create RunningActivity instances
            RunningActivity run1 = new RunningActivity(6.0, 720, 1200, 6.0);
            RunningActivity run2 = new RunningActivity(6.0, 720, 1200, 4.0);
            RunningActivity run3 = new RunningActivity(6.0, 720, 1200, 3.0);

            dayRecord3.setRunnings(Arrays.asList(run1, run2));
            dayRecord4.setRunnings(Arrays.asList(run3));

            // Add DayRecords to BeWell
            app.setDayRecords(Arrays.asList(dayRecord3, dayRecord4));

            // Assertions
            assertEquals("Total distance across multiple days mismatch", 13.0, app.calculateTotalDistance(), 0.01);

        } catch (ParseException e) {
            e.printStackTrace();
            fail("Parsing error: " + e.getMessage());
        }
    }

    @Test
    public void testEdgeCaseWithOneActivityOfZeroDistance() {
        try {
            // Setup for Test Case 4
            BeWell app = new BeWell();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            Date date5 = sdf.parse("2023-10-05");
            DayRecord dayRecord5 = new DayRecord(date5);

            // Create RunningActivity instance
            RunningActivity run1 = new RunningActivity(6.0, 720, 1200, 0.0);

            dayRecord5.setRunnings(Arrays.asList(run1));

            // Add DayRecord to BeWell
            app.setDayRecords(Arrays.asList(dayRecord5));

            // Assertions
            assertEquals("Total distance for running activity with zero distance should be 0", 0.0,
                    app.calculateTotalDistance(), 0.01);

        } catch (ParseException e) {
            e.printStackTrace();
            fail("Parsing error: " + e.getMessage());
        }
    }

    @Test
    public void testMultipleDaysWithActivitiesIncludingRepeatedDistances() {
        try {
            // Setup for Test Case 5
            BeWell app = new BeWell();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            Date date6 = sdf.parse("2023-10-06");
            Date date7 = sdf.parse("2023-10-07");
            Date date8 = sdf.parse("2023-10-08");
            DayRecord dayRecord6 = new DayRecord(date6);
            DayRecord dayRecord7 = new DayRecord(date7);
            DayRecord dayRecord8 = new DayRecord(date8);

            // Create RunningActivity instances
            RunningActivity run1 = new RunningActivity(6.0, 720, 1200, 4.0);
            RunningActivity run2 = new RunningActivity(6.0, 720, 1200, 4.0);

            run2.getExercise().setRepetitions(2);

            dayRecord6.setRunnings(Arrays.asList(run1));
            dayRecord7.setRunnings(Arrays.asList(run2));
            dayRecord8.setRunnings(new ArrayList<RunningActivity>());

            // Add DayRecords to BeWell
            app.setDayRecords(Arrays.asList(dayRecord6, dayRecord7, dayRecord8));

            // Assertions
            assertEquals("Total distance with repeated distances mismatch", 12.0, app.calculateTotalDistance(), 0.01);

        } catch (ParseException e) {
            e.printStackTrace();
            fail("Parsing error: " + e.getMessage());
        }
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
 * Time: 0.045
 * 
 * OK (5 tests)
 * 
 * 
 */
import static org.junit.Assert.*;
import org.junit.Test;
import java.text.SimpleDateFormat;
import java.util.*;
public class BeWellTotalCaloriesTest {

    @Test
    public void testCalculateTotalCaloriesForOneDayWithMultipleRunningActivities() throws Exception {
        // Setup
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date date = format.parse("2023-10-01");

        BeWell beWell = new BeWell();
        DayRecord dayRecord = new DayRecord(date);

        RunningActivity activity1 = new RunningActivity(6.0, 300, 1800, 3.0);
        RunningActivity activity2 = new RunningActivity(5.5, 250, 1500, 2.5);

        dayRecord.getRunnings().add(activity1);
        dayRecord.getRunnings().add(activity2);
        beWell.getDayRecords().add(dayRecord);

        // Testing: calculateTotalCalories(): double
        double totalCalories = beWell.calculateTotalCalories();

        assertEquals("Total calories mismatch", 550.0, totalCalories, 0.01);
    }

    @Test
    public void testCalculateTotalCaloriesForADayWithNoRunningActivities() throws Exception {
        // Setup
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date date = format.parse("2023-10-02");

        BeWell beWell = new BeWell();
        DayRecord dayRecord = new DayRecord(date);

        beWell.getDayRecords().add(dayRecord);

        // Testing: calculateTotalCalories(): double
        double totalCalories = beWell.calculateTotalCalories();

        assertEquals("Total calories should be zero with no activities", 0.0, totalCalories, 0.01);
    }

    @Test
    public void testCalculateTotalCaloriesForADayWithOnlyOneRunningActivity() throws Exception {
        // Setup
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date date = format.parse("2023-10-03");

        BeWell beWell = new BeWell();
        DayRecord dayRecord = new DayRecord(date);

        RunningActivity activity = new RunningActivity(7.0, 400, 1800, 4.0);
        activity.getExercise().setRepetitions(3);

        dayRecord.getRunnings().add(activity);
        beWell.getDayRecords().add(dayRecord);

        // Testing: calculateTotalCalories(): double
        double totalCalories = beWell.calculateTotalCalories();

        assertEquals("Total calories mismatch", 1200.0, totalCalories, 0.01);
    }

    @Test
    public void testCalculateTotalCaloriesAcrossMultipleDays() throws Exception {
        // Setup
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date date1 = format.parse("2023-10-04");
        Date date2 = format.parse("2023-10-05");

        BeWell beWell = new BeWell();

        DayRecord dayRecord1 = new DayRecord(date1);
        RunningActivity activity1 = new RunningActivity(6.5, 350, 2400, 5.0);
        dayRecord1.getRunnings().add(activity1);

        DayRecord dayRecord2 = new DayRecord(date2);
        RunningActivity activity2 = new RunningActivity(6.0, 300, 1800, 3.5);
        dayRecord2.getRunnings().add(activity2);

        beWell.getDayRecords().add(dayRecord1);
        beWell.getDayRecords().add(dayRecord2);

        // Testing: calculateTotalCalories(): double
        double totalCalories = beWell.calculateTotalCalories();

        assertEquals("Total calories mismatch across multiple days", 650.0, totalCalories, 0.01);
    }

    @Test
    public void testCalculateTotalCaloriesForRunningActivitiesWithZeroCalories() throws Exception {
        // Setup
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date date = format.parse("2023-10-06");

        BeWell beWell = new BeWell();
        DayRecord dayRecord = new DayRecord(date);

        RunningActivity activity1 = new RunningActivity(5.0, 220, 1200, 2.0);
        RunningActivity activity2 = new RunningActivity(4.5, 210, 900, 1.5);

        dayRecord.getRunnings().add(activity1);
        dayRecord.getRunnings().add(activity2);
        beWell.getDayRecords().add(dayRecord);

        // Testing: calculateTotalCalories(): double
        double totalCalories = beWell.calculateTotalCalories();

        assertEquals("Total calories mismatch with running activities", 430.0, totalCalories, 0.01);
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
 * Time: 0.058
 * 
 * OK (5 tests)
 * 
 * 
 */
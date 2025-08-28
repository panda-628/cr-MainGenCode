import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
public class AverageRunningSpeedTest {

    private BeWell beWell;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

    @Test
    public void tc1_averageRunningSpeedCalculationWithSingleRunningActivity() throws ParseException {
        // Setup
        beWell = new BeWell();
        Date date = dateFormat.parse("2023-10-01");
        DayRecord dayRecord = new DayRecord(date);
        
        RunningActivity activity = new RunningActivity(10.0, 720, 1200, 4.0);
        dayRecord.getRunnings().add(activity);
        
        List<DayRecord> dayRecords = beWell.getDayRecords();
        dayRecords.add(dayRecord);

        // Testing: findAverageRunningSpeed()
        double averageSpeed = beWell.findAverageRunningSpeed();

        // Assertion
        assertEquals("Average running speed mismatch with a single activity", 10.0, averageSpeed, 0.01);
    }

    @Test
    public void tc2_averageRunningSpeedCalculationWithMultipleRunningActivities() throws ParseException {
        // Setup
        beWell = new BeWell();
        Date date = dateFormat.parse("2023-10-02");
        DayRecord dayRecord = new DayRecord(date);
        
        RunningActivity activity1 = new RunningActivity(12.0, 720, 1200, 4.0);
        RunningActivity activity2 = new RunningActivity(8.0, 720, 1200, 4.0);
        
        List<RunningActivity> runnings = dayRecord.getRunnings();
        runnings.add(activity1);
        runnings.add(activity2);
        
        List<DayRecord> dayRecords = beWell.getDayRecords();
        dayRecords.add(dayRecord);

        // Testing: findAverageRunningSpeed()
        double averageSpeed = beWell.findAverageRunningSpeed();

        // Assertion
        assertEquals("Average running speed mismatch with multiple activities", 10.0, averageSpeed, 0.01);
    }

    @Test
    public void tc3_averageRunningSpeedCalculationWithZeroRunningActivities() throws ParseException {
        // Setup
        beWell = new BeWell();
        Date date = dateFormat.parse("2023-10-03");
        DayRecord dayRecord = new DayRecord(date);
        
        List<DayRecord> dayRecords = beWell.getDayRecords();
        dayRecords.add(dayRecord);

        // Testing: findAverageRunningSpeed()
        double averageSpeed = beWell.findAverageRunningSpeed();

        // Assertion
        assertEquals("Average running speed mismatch with zero activities", 0.0, averageSpeed, 0.01);
    }

    @Test
    public void tc4_averageRunningSpeedCalculationWithVaryingSpeeds() throws ParseException {
        // Setup
        beWell = new BeWell();
        Date date = dateFormat.parse("2023-10-04");
        DayRecord dayRecord = new DayRecord(date);
        
        RunningActivity activity1 = new RunningActivity(5.0, 720, 1200, 4.0);
        RunningActivity activity2 = new RunningActivity(10.0, 720, 1200, 4.0);
        RunningActivity activity3 = new RunningActivity(15.0, 720, 1200, 4.0);
        
        List<RunningActivity> runnings = dayRecord.getRunnings();
        runnings.add(activity1);
        runnings.add(activity2);
        runnings.add(activity3);
        
        List<DayRecord> dayRecords = beWell.getDayRecords();
        dayRecords.add(dayRecord);

        // Testing: findAverageRunningSpeed()
        double averageSpeed = beWell.findAverageRunningSpeed();

        // Assertion
        assertEquals("Average running speed mismatch with varying speeds", 10.0, averageSpeed, 0.01);
    }

    @Test
    public void tc5_averageRunningSpeedCalculation() throws ParseException {
        // Setup
        beWell = new BeWell();
        Date date = dateFormat.parse("2023-10-05");
        DayRecord dayRecord = new DayRecord(date);
        
        RunningActivity activity1 = new RunningActivity(6.0, 720, 1200, 4.0);
        activity1.getExercise().setRepetitions(2);
        
        List<RunningActivity> runnings = dayRecord.getRunnings();
        runnings.add(activity1);
        
        List<DayRecord> dayRecords = beWell.getDayRecords();
        dayRecords.add(dayRecord);

        // Testing: findAverageRunningSpeed()
        double averageSpeed = beWell.findAverageRunningSpeed();

        // Assertion
        assertEquals("Average running speed mismatch", 6.0, averageSpeed, 0.01);
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.07

OK (5 tests)


*/
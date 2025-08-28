import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
import java.text.SimpleDateFormat;
public class AverageRepetitionsTest {

    @Test
    public void tc1_AverageRepetitionsCalculationWithMultipleExercises() {
        // Setup
        BeWell beWell = new BeWell();
        DayRecord dayRecord = new DayRecord(createDate("2023-10-01"));

        // Configure exercises with repetitions
        RunningActivity activity1 = new RunningActivity(5.0, 220, 1200, 2.0);
        activity1.getExercise().setRepetitions(10);

        RunningActivity activity2 = new RunningActivity(5.0, 220, 1200, 2.0);
        activity2.getExercise().setRepetitions(15);

        RunningActivity activity3 = new RunningActivity(5.0, 220, 1200, 2.0);
        activity3.getExercise().setRepetitions(20);

        dayRecord.getPlannedExercises().add(activity1.getExercise());
        dayRecord.getPlannedExercises().add(activity2.getExercise());
        dayRecord.getPlannedExercises().add(activity3.getExercise());

        beWell.getDayRecords().add(dayRecord);

        // Testing: findAverageRepetitions()
        double actualAverageRepetitions = beWell.findAverageRepetitions();

        // Assertions
        assertEquals("Average repetitions mismatch", 15.0, actualAverageRepetitions, 0.01);
    }

    @Test
    public void tc2_AverageRepetitionsCalculationWithNoExercises() {
        // Setup
        BeWell beWell = new BeWell();
        DayRecord dayRecord = new DayRecord(createDate("2023-10-02"));

        beWell.getDayRecords().add(dayRecord);

        // Testing: findAverageRepetitions()
        double actualAverageRepetitions = beWell.findAverageRepetitions();

        // Assertions
        assertEquals("Expected average repetitions to be 0.0 when no exercises exist", 0.0, actualAverageRepetitions, 0.01);
    }

    @Test
    public void tc3_AverageRepetitionsCalculationWithMixedRepetitions() {
        // Setup
        BeWell beWell = new BeWell();
        DayRecord dayRecord = new DayRecord(createDate("2023-10-03"));

        // Configure exercises with diverse repetitions
        int[] repetitionsArray = {12, 7, 1, 4, 16};
        for (int reps : repetitionsArray) {
            RunningActivity activity = new RunningActivity(5.0, 220, 1200, 2.0);
            activity.getExercise().setRepetitions(reps);
            dayRecord.getPlannedExercises().add(activity.getExercise());
        }

        beWell.getDayRecords().add(dayRecord);

        // Testing: findAverageRepetitions()
        double actualAverageRepetitions = beWell.findAverageRepetitions();

        // Assertions
        assertEquals("Average repetitions mismatch", 8.0, actualAverageRepetitions, 0.01);
    }

    @Test
    public void tc4_AverageRepetitionsCalculationWithAllDefaultRepetitions() {
        // Setup
        BeWell beWell = new BeWell();
        DayRecord dayRecord = new DayRecord(createDate("2023-10-04"));

        // All exercises have default repetitions which is 1
        for (int i = 0; i < 4; i++) {
            RunningActivity activity = new RunningActivity(5.0, 220, 1200, 2.0);
            // default repetitions
            dayRecord.getPlannedExercises().add(activity.getExercise());
        }

        beWell.getDayRecords().add(dayRecord);

        // Testing: findAverageRepetitions()
        double actualAverageRepetitions = beWell.findAverageRepetitions();

        // Assertions
        assertEquals("Average repetitions mismatch with default value", 1.0, actualAverageRepetitions, 0.01);
    }

    @Test
    public void tc5_AverageRepetitionsCalculationWithOnlyOneExercise() {
        // Setup
        BeWell beWell = new BeWell();
        DayRecord dayRecord = new DayRecord(createDate("2023-10-05"));

        // Only one exercise with 25 repetitions
        RunningActivity activity = new RunningActivity(5.0, 220, 1200, 2.0);
        activity.getExercise().setRepetitions(25);
        dayRecord.getPlannedExercises().add(activity.getExercise());

        beWell.getDayRecords().add(dayRecord);

        // Testing: findAverageRepetitions()
        double actualAverageRepetitions = beWell.findAverageRepetitions();

        // Assertions
        assertEquals("Expected average to match single exercise repetitions", 25.0, actualAverageRepetitions, 0.01);
    }

    // Helper method to create Date object
    private Date createDate(String dateString) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            return sdf.parse(dateString);
        } catch (Exception e) {
            throw new RuntimeException("Date parsing failed for: " + dateString);
        }
    }
}

/*
compile_result:



run_result:
JUnit version 4.13.2
.....
Time: 0.052

OK (5 tests)


*/
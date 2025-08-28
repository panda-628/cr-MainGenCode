import static org.junit.Assert.*;
import org.junit.Test;
import java.util.*;
import java.text.SimpleDateFormat;
public class BeWellRunningActivityTest {

    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @Test
    public void tc1_ValidRunningActivityAndDietSameDay() throws Exception {
        // Initialize BeWell app with empty dayRecords
        BeWell app = new BeWell();
        app.setVideos(Arrays.asList(new Video(), new Video(), new Video()));

        Date date = sdf.parse("2025-05-15");

        // 1. Add valid running activity
        boolean runningResult = app.addRunningActivity(date, 6.0, 2.0, 1200, 420);
        assertTrue(runningResult);

        // 2. Add planned diet on same date
        boolean dietResult = app.addDiet(date, new Diet());
        assertTrue(dietResult);

        // Verify dayRecord contains both
        assertEquals(1, app.getDayRecords().size());
        DayRecord dayRecord = app.getDayRecords().get(0);
        assertEquals(1, dayRecord.getRunnings().size());
        assertNotNull(dayRecord.getPlannedDiet());

        // Verify videos
        assertEquals(3, app.getVideos().size());
    }

    @Test
    public void tc2_InvalidRunningActivityButValidDiet() throws Exception {
        BeWell app = new BeWell();
        Date date = sdf.parse("2025-05-16");

        // 1. Add invalid running activity (negative speed)
        boolean runningResult = app.addRunningActivity(date, -7.0, 2.0, 1200, 420);
        assertFalse(runningResult);

        // 2. Add valid diet
        boolean dietResult = app.addDiet(date, new Diet());
        assertTrue(dietResult);

        // Verify only diet exists
        assertEquals(1, app.getDayRecords().size());
        DayRecord dayRecord = app.getDayRecords().get(0);
        assertEquals(0, dayRecord.getRunnings().size());
        assertNotNull(dayRecord.getPlannedDiet());
    }

    @Test
    public void tc3_ValidRunningActivityButDuplicateDiet() throws Exception {
        BeWell app = new BeWell();
        app.setVideos(Arrays.asList(new Video(), new Video(), new Video(), new Video()));
        Date date = sdf.parse("2025-05-17");

        // 1. Add first diet
        boolean firstDietResult = app.addDiet(date, new Diet());
        assertTrue(firstDietResult);

        // 2. Add valid running activity
        boolean runningResult = app.addRunningActivity(date, 8.0, 2.0, 1200, 420);
        assertTrue(runningResult);

        // 3. Try to add diet again
        boolean secondDietResult = app.addDiet(date, new Diet());
        assertFalse(secondDietResult);

        // Verify only one diet exists
        assertEquals(1, app.getDayRecords().size());
        DayRecord dayRecord = app.getDayRecords().get(0);
        assertEquals(1, dayRecord.getRunnings().size());
        assertNotNull(dayRecord.getPlannedDiet());

        // Verify videos
        assertEquals(4, app.getVideos().size());
    }

    @Test
    public void tc4_EdgeCaseRunningActivityAndDietDifferentDays() throws Exception {
        BeWell app = new BeWell();
        Date date1 = sdf.parse("2025-05-18");
        Date date2 = sdf.parse("2025-05-19");

        // 1. Add edge case running activity (0 values but valid)
        boolean runningResult = app.addRunningActivity(date1, 0.0, 0.0, 4, 0);
        assertTrue(runningResult);

        // 2. Add diet on different day
        boolean dietResult = app.addDiet(date2, new Diet());
        assertTrue(dietResult);

        // Verify two separate DayRecords
        assertEquals(2, app.getDayRecords().size());

        // Verify running activity
        DayRecord runningDay = app.getDayRecords().get(0);
        assertEquals(date1, runningDay.getDate());
        assertEquals(1, runningDay.getRunnings().size());
        assertNull(runningDay.getPlannedDiet());

        // Verify diet
        DayRecord dietDay = app.getDayRecords().get(1);
        assertEquals(date2, dietDay.getDate());
        assertEquals(0, dietDay.getRunnings().size());
        assertNotNull(dietDay.getPlannedDiet());
    }

    @Test
    public void tc5_InvalidRunningActivityAndNoDiet() throws Exception {
        BeWell app = new BeWell();
        Date date = sdf.parse("2025-05-20");

        // Add invalid running activity (negative calories)
        boolean runningResult = app.addRunningActivity(date, 5.0, 2.0, 1200, -420);
        assertFalse(runningResult);

        // Verify no DayRecord created
        assertEquals(0, app.getDayRecords().size());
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
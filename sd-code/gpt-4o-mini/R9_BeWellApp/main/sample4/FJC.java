import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a running activity with its details.
 */
class RunningActivity {
    private double speed; // in km/h
    private double distance; // in km
    private int duration; // in seconds
    private double caloriesBurned; // in kcal
    private int repetitions;

public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, int duration, double caloriesBurned) {
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1; // default to 1
    }

    public double getSpeed() {
        return speed;
    }

    public double getDistance() {
        return distance;
    }

    public int getDuration() {
        return duration;
    }

    public double getCaloriesBurned() {
        return caloriesBurned;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a diet plan.
 */
class Diet {
    private String name;
    private String description;

public Diet() {
    }
    public Diet(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}

/**
 * Represents an entry in the calendar containing both running activities and diets.
 */
class CalendarEntry {
    private LocalDate date;
    private List<RunningActivity> runningActivities;
    private Diet plannedDiet;

public CalendarEntry() {
        this.runningActivities = new ArrayList<>();
    }
    public CalendarEntry(LocalDate date) {
        this.date = date;
        this.runningActivities = new ArrayList<>();
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean addRunningActivity(RunningActivity activity) {
        if (activity.getSpeed() < 0 || activity.getDistance() < 0 || 
            activity.getDuration() < 3 || activity.getCaloriesBurned() < 0) {
            return false;
        }
        runningActivities.add(activity);
        return true;
    }

    public boolean addPlannedDiet(Diet diet) {
        if (this.plannedDiet == null) {
            this.plannedDiet = diet;
            return true;
        }
        return false; // Only one planned diet is allowed
    }

    public List<RunningActivity> getRunningActivities() {
        return runningActivities;
    }

    public Diet getPlannedDiet() {
        return plannedDiet;
    }
}

/**
 * Main app class that manages the running activities and diets across a calendar.
 */
class BewellApp {
    private Map<LocalDate, CalendarEntry> calendarEntries;

    public BewellApp() {
        this.calendarEntries = new HashMap<>();
    }

    /**
     * Add a new running activity on a specified date.
     * @param date The date of the activity.
     * @param speed Running speed in km/h.
     * @param distance Distance in km.
     * @param duration Duration in seconds.
     * @param caloriesBurned Calories burned during the activity.
     * @return true if the activity is recorded successfully, false otherwise.
     */
    public boolean addRunningActivity(LocalDate date, double speed, double distance, int duration, double caloriesBurned) {
        RunningActivity activity = new RunningActivity(speed, distance, duration, caloriesBurned);
        CalendarEntry entry = calendarEntries.computeIfAbsent(date, CalendarEntry::new);
        return entry.addRunningActivity(activity);
    }

    /**
     * Add a planned diet on a specified date.
     * @param date The date for the diet.
     * @param diet The diet to be added.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addPlannedDiet(LocalDate date, Diet diet) {
        CalendarEntry entry = calendarEntries.computeIfAbsent(date, CalendarEntry::new);
        return entry.addPlannedDiet(diet);
    }

    /**
     * Calculate the total calories burned across all running activities.
     * @return Total calories burned, or 0 if there are no running activities.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0.0;
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
                totalCalories += activity.getCaloriesBurned() * activity.getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Compute the average number of repetitions across all exercises.
     * @return Average repetitions rounded to one decimal place, or 0.0 if no exercises exist.
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int totalExercises = 0;
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
                totalRepetitions += activity.getRepetitions();
                totalExercises++;
            }
        }
        return totalExercises == 0 ? 0.0 : Math.round((double) totalRepetitions / totalExercises * 10.0) / 10.0;
    }

    /**
     * Sum the distance covered across all running activities.
     * @return Total distance covered, or 0.0 if there are no running activities.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculate the average running speed across all running activities.
     * @return Average speed rounded to one decimal place, or 0.0 if there are no running activities.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int totalActivities = 0;
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
                totalSpeed += activity.getSpeed();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round((totalSpeed / totalActivities) * 10.0) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:35:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

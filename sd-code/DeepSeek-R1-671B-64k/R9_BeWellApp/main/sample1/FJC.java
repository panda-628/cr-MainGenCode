import java.util.*;

/**
 * Represents a running activity with speed, distance, duration, calories, and repetitions.
 */
 class RunningActivity {
    private double speed;
    private double distance;
    private int duration;
    private double calories;
    private int repetitions = 1;

public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, int duration, double calories) {
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.calories = calories;
    }

    // Getters and setters
    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a planned diet for a day (details to be implemented).
 */
 class PlannedDiet {
    // Placeholder for diet details
public PlannedDiet() {
    }
}

/**
 * Represents a day in the calendar with running activities and a planned diet.
 */
 class Day {
    private String date;
    private List<RunningActivity> runningActivities = new ArrayList<>();
    private PlannedDiet plannedDiet;

public Day() {
    }
    public Day(String date) {
        this.date = date;
    }

    // Getters and setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<RunningActivity> getRunningActivities() {
        return runningActivities;
    }

    public void setRunningActivities(List<RunningActivity> runningActivities) {
        this.runningActivities = runningActivities;
    }

    public void addRunningActivity(RunningActivity activity) {
        runningActivities.add(activity);
    }

    public PlannedDiet getPlannedDiet() {
        return plannedDiet;
    }

    public void setPlannedDiet(PlannedDiet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }
}

/**
 * Main application class for Bewell fitness tracking.
 */
 class BewellApp {
    private Map<String, Day> days = new HashMap<>();

    /**
     * Adds a new running activity to the specified date after validation.
     *
     * @param date     The date in yyyy-MM-dd format
     * @param speed    Running speed (must be >= 0)
     * @param distance Distance covered (must be >= 0)
     * @param duration Duration in seconds (must be >= 3)
     * @param calories Calories burned (must be >= 0)
     * @return true if activity added successfully, false if validation fails
     */
public BewellApp() {
    }
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double calories) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        Day day = days.computeIfAbsent(date, d -> new Day(d));
        RunningActivity activity = new RunningActivity(speed, distance, duration, calories);
        day.addRunningActivity(activity);
        return true;
    }

    /**
     * Adds a planned diet to the specified date if none exists.
     *
     * @param date The date in yyyy-MM-dd format
     * @param diet The planned diet to add
     * @return true if diet added successfully, false if diet already exists
     */
    public boolean addPlannedDiet(String date, PlannedDiet diet) {
        Day day = days.computeIfAbsent(date, d -> new Day(d));
        if (day.getPlannedDiet() != null) {
            return false;
        }
        day.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates total calories burned from all running activities.
     * For each activity: calories * repetitions
     *
     * @return Total calories burned (0 if no activities)
     */
    public double calculateTotalCaloriesBurned() {
        double total = 0;
        boolean hasActivities = false;
        for (Day day : days.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                total += activity.getCalories() * activity.getRepetitions();
                hasActivities = true;
            }
        }
        return hasActivities ? total : 0;
    }

    /**
     * Computes average repetitions across all running activities.
     *
     * @return Average repetitions rounded to one decimal place (0.0 if no activities)
     */
    public double computeAverageRepetitions() {
        double totalRepetitions = 0;
        int count = 0;
        for (Day day : days.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalRepetitions += activity.getRepetitions();
                count++;
            }
        }
        if (count == 0) return 0.0;
        double avg = totalRepetitions / count;
        return Math.round(avg * 10) / 10.0;
    }

    /**
     * Sums distance covered across all running activities.
     * For each activity: distance * repetitions
     *
     * @return Total distance covered (0.0 if no activities)
     */
    public double sumDistanceCovered() {
        double totalDistance = 0;
        boolean hasActivities = false;
        for (Day day : days.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
                hasActivities = true;
            }
        }
        return hasActivities ? totalDistance : 0.0;
    }

    /**
     * Calculates average running speed across all activities.
     * Weighted by repetitions: Σ(speed * repetitions) / Σ(repetitions)
     *
     * @return Average speed rounded to one decimal place (0.0 if no activities)
     */
    public double calculateAverageRunningSpeed() {
        double total = 0;
        int totalRepetitions = 0;
        for (Day day : days.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                total += activity.getSpeed() * activity.getRepetitions();
                totalRepetitions += activity.getRepetitions();
            }
        }
        if (totalRepetitions == 0) return 0.0;
        double avg = total / totalRepetitions;
        return Math.round(avg * 10) / 10.0;
    }

    // Getters and setters
    public Map<String, Day> getDays() {
        return days;
    }

    public void setDays(Map<String, Day> days) {
        this.days = days;
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:03:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

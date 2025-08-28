package bewell;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a user of the Bewell app with their own calendar.
 */
class User {
    private Calendar calendar;

    public User() {
        this.calendar = new Calendar();
    }

    public Calendar getCalendar() {
        return calendar;
    }

    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }
}

/**
 * Represents a calendar that tracks the user's activities and diet plans.
 */
class Calendar {
    private Map<String, Day> days;

    public Calendar() {
        this.days = new HashMap<>();
    }

    public Map<String, Day> getDays() {
        return days;
    }

    public void setDays(Map<String, Day> days) {
        this.days = days;
    }

    /**
     * Retrieves the day for the specified date, creating it if it doesn't exist.
     *
     * @param date The date in yyyy-MM-dd format.
     * @return The Day object for the specified date.
     */
    private Day getDay(String date) {
        return days.computeIfAbsent(date, k -> new Day(date));
    }

    /**
     * Adds a new running activity to the specified date.
     * @param date The date in yyyy-MM-dd format.
     * @param speed The running speed in km/h, must be ≥ 0.
     * @param distance The distance covered in km, must be ≥ 0.
     * @param duration The time taken in seconds, must be ≥ 3.
     * @param caloriesBurned The calories burned, must be ≥ 0.
     * @return true if the activity was successfully added, false if any input is invalid.
     */
    public boolean addRunningActivity(String date, double speed, double distance, long duration, double caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }

        Day day = getDay(date);
        RunningActivity activity = new RunningActivity(speed, distance, duration, caloriesBurned, 1);
        day.addRunningActivity(activity);
        return true;
    }

    /**
     * Adds a planned diet for the specified date.
     * @param date The date in yyyy-MM-dd format.
     * @param diet The planned diet for the day.
     * @return true if the diet was successfully added, false if a diet already exists for this date.
     */
    public boolean addPlannedDiet(String date, PlannedDiet diet) {
        Day day = getDay(date);
        if (day.getPlannedDiet() != null) {
            return false;
        }
        day.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates the total calories burned across all running activities, considering repetitions.
     * @return The total calories burned.
     */
    public double totalCaloriesBurned() {
        double total = 0.0;
        for (Day day : days.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                total += activity.getCaloriesBurned() * activity.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all running activities.
     * @return The average repetitions rounded to one decimal place. Returns 0.0 if no activities exist.
     */
    public double averageRepetitions() {
        int totalRepetitions = 0;
        int activityCount = 0;
        for (Day day : days.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalRepetitions += activity.getRepetitions();
                activityCount++;
            }
        }
        if (activityCount == 0) {
            return 0.0;
        }
        double average = (double) totalRepetitions / activityCount;
        return Math.round(average * 10) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities, considering repetitions.
     * @return The total distance covered in kilometers. Returns 0.0 if no activities exist.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (Day day : days.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average speed in km/h rounded to one decimal place. Returns 0.0 if no activities exist.
     */
    public double averageRunningSpeed() {
        double totalSpeed = 0.0;
        int activityCount = 0;
        for (Day day : days.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalSpeed += activity.getSpeed();
                activityCount++;
            }
        }
        if (activityCount == 0) {
            return 0.0;
        }
        double average = totalSpeed / activityCount;
        return Math.round(average * 10) / 10.0;
    }
}

/**
 * Represents a single day in the calendar with running activities and a planned diet.
 */
class Day {
    private String date;
    private List<RunningActivity> runningActivities;
    private PlannedDiet plannedDiet;

public Day() {
        this.runningActivities = new ArrayList<>();
        this.plannedDiet = null;
    }
    public Day(String date) {
        this.date = date;
        this.runningActivities = new ArrayList<>();
        this.plannedDiet = null;
    }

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

    public PlannedDiet getPlannedDiet() {
        return plannedDiet;
    }

    public void setPlannedDiet(PlannedDiet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    public void addRunningActivity(RunningActivity activity) {
        this.runningActivities.add(activity);
    }
}

/**
 * Represents a running activity with associated metrics.
 */
class RunningActivity {
    private double speed;
    private double distance;
    private long duration;
    private double caloriesBurned;
    private int repetitions;

public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, long duration, double caloriesBurned, int repetitions) {
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = repetitions;
    }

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

    public long getDuration() {
        return duration;
    }

    public void setDuration(long duration) {
        this.duration = duration;
    }

    public double getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(double caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a planned diet for a specific day.
 */
class PlannedDiet {
    private String name;
    private String description;

public PlannedDiet() {
    }
    public PlannedDiet(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:14:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

import java.util.*;

/**
 * Represents a single running activity.
 */
class RunningActivity {
    private String date;
    private double speed; // in km/h
    private double distance; // in km
    private int duration; // in seconds
    private double caloriesBurned;
    private int repetitions;

public RunningActivity() {
    }
    public RunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        this.date = date;
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1; // Default value
    }

    // Getters and Setters
    public String getDate() { return date; }
    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }
    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
    public double getCaloriesBurned() { return caloriesBurned; }
    public void setCaloriesBurned(double caloriesBurned) { this.caloriesBurned = caloriesBurned; }
    public int getRepetitions() { return repetitions; }
    public void setRepetitions(int repetitions) { this.repetitions = repetitions; }

    /**
     * Validates the running activity's input values.
     * @return true if valid, false otherwise.
     */
    public boolean isValid() {
        return speed >= 0 && distance >= 0 && duration >= 3 && caloriesBurned >= 0;
    }
}

/**
 * Represents a planned diet for a specific date.
 */
class PlannedDiet {
    private String date;
    private String description;

public PlannedDiet() {
    }
    public PlannedDiet(String date, String description) {
        this.date = date;
        this.description = description;
    }

    // Getters and Setters
    public String getDate() { return date; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

/**
 * Represents a specific day in the calendar.
 */
class CalendarDay {
    private List<RunningActivity> runningActivities;
    private PlannedDiet plannedDiet;

    public CalendarDay() {
        this.runningActivities = new ArrayList<>();
    }

    // Getters and Setters
    public List<RunningActivity> getRunningActivities() { return runningActivities; }
    public PlannedDiet getPlannedDiet() { return plannedDiet; }
    public void setPlannedDiet(PlannedDiet plannedDiet) { this.plannedDiet = plannedDiet; }

    /**
     * Adds a running activity to the day.
     * @param activity The running activity to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addRunningActivity(RunningActivity activity) {
        if (activity.isValid()) {
            runningActivities.add(activity);
            return true;
        }
        return false;
    }

    /**
     * Adds a planned diet to the day.
     * @param diet The planned diet to add.
     * @return true if added successfully, false otherwise.
     */
    public boolean addPlannedDiet(PlannedDiet diet) {
        if (plannedDiet == null) {
            plannedDiet = diet;
            return true;
        }
        return false;
    }
}

/**
 * Main application class for managing the Bewell app.
 */
 class BewellApp {
    private Map<String, CalendarDay> calendar;

    public BewellApp() {
        this.calendar = new HashMap<>();
    }

    /**
     * Adds a new running activity on a specified date.
     * @param date The date of the activity (yyyy-MM-dd format).
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The duration in seconds.
     * @param caloriesBurned The calories burned.
     * @return true if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        RunningActivity activity = new RunningActivity(date, speed, distance, duration, caloriesBurned);
        CalendarDay day = calendar.getOrDefault(date, new CalendarDay());
        boolean result = day.addRunningActivity(activity);
        calendar.put(date, day);
        return result;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date of the diet (yyyy-MM-dd format).
     * @param description The diet description.
     * @return true if the diet was added successfully, false otherwise.
     */
    public boolean addPlannedDiet(String date, String description) {
        PlannedDiet diet = new PlannedDiet(date, description);
        CalendarDay day = calendar.getOrDefault(date, new CalendarDay());
        boolean result = day.addPlannedDiet(diet);
        calendar.put(date, day);
        return result;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0.0;
        for (CalendarDay day : calendar.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalCalories += activity.getCaloriesBurned() * activity.getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions, rounded to one decimal place.
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int totalActivities = 0;
        for (CalendarDay day : calendar.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalRepetitions += activity.getRepetitions();
                totalActivities++;
            }
        }
        return totalActivities > 0 ? Math.round((totalRepetitions / (double) totalActivities) * 10.0) / 10.0 : 0.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (CalendarDay day : calendar.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed, rounded to one decimal place.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int totalActivities = 0;
        for (CalendarDay day : calendar.values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalSpeed += activity.getSpeed();
                totalActivities++;
            }
        }
        return totalActivities > 0 ? Math.round((totalSpeed / totalActivities) * 10.0) / 10.0 : 0.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:38:48
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

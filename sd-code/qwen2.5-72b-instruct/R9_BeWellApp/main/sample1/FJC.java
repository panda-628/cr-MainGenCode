import java.util.*;

/**
 * Represents a running activity with attributes like speed, distance, duration, calories burned, and repetitions.
 */
class RunningActivity {
    private double speed; // in km/h
    private double distance; // in km
    private int duration; // in seconds
    private double caloriesBurned;
    private int repetitions;

public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, int duration, double caloriesBurned) {
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1; // Default repetitions
    }

    // Getters and Setters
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
}

/**
 * Represents a planned diet for a specific date.
 */
class DietPlan {
    private String description;

public DietPlan() {
    }
    public DietPlan(String description) {
        this.description = description;
    }

    // Getters and Setters
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

/**
 * Represents a day in the calendar with associated activities and diet plans.
 */
class CalendarDay {
    private String date; // Format yyyy-MM-dd
    private List<RunningActivity> runningActivities;
    private DietPlan dietPlan;

public CalendarDay() {
        this.runningActivities = new ArrayList<>();
    }
    public CalendarDay(String date) {
        this.date = date;
        this.runningActivities = new ArrayList<>();
        this.dietPlan = null; // Only one diet plan per day
    }

    /**
     * Adds a new running activity to the calendar day.
     * @param activity The running activity to add.
     * @return true if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(RunningActivity activity) {
        if (activity.getSpeed() < 0 || activity.getDistance() < 0 || activity.getDuration() < 3 || activity.getCaloriesBurned() < 0) {
            return false;
        }
        runningActivities.add(activity);
        return true;
    }

    /**
     * Adds a planned diet to the calendar day.
     * @param diet The diet plan to add.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDietPlan(DietPlan diet) {
        if (this.dietPlan != null) {
            return false; // Only one diet plan allowed per day
        }
        this.dietPlan = diet;
        return true;
    }

    // Getters
    public String getDate() { return date; }
    public List<RunningActivity> getRunningActivities() { return runningActivities; }
    public DietPlan getDietPlan() { return dietPlan; }
}

/**
 * Represents the user of the app.
 */
class User {
    private Map<String, CalendarDay> calendar;

    public User() {
        this.calendar = new HashMap<>();
    }

    /**
     * Adds a new running activity on a specified date.
     * @param date The date in format yyyy-MM-dd.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The duration in seconds.
     * @param caloriesBurned The calories burned.
     * @return true if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        CalendarDay day = calendar.getOrDefault(date, new CalendarDay(date));
        RunningActivity activity = new RunningActivity(speed, distance, duration, caloriesBurned);
        boolean success = day.addRunningActivity(activity);
        if (success) {
            calendar.put(date, day);
        }
        return success;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date in format yyyy-MM-dd.
     * @param description The diet plan description.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDietPlan(String date, String description) {
        CalendarDay day = calendar.getOrDefault(date, new CalendarDay(date));
        DietPlan diet = new DietPlan(description);
        boolean success = day.addDietPlan(diet);
        if (success) {
            calendar.put(date, day);
        }
        return success;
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
     * @return The average repetitions rounded to one decimal place.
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
        return totalActivities == 0 ? 0.0 : Math.round((double) totalRepetitions / totalActivities * 10.0) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered.
     */
    public double sumDistancesCovered() {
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
     * @return The average speed rounded to one decimal place.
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
        return totalActivities == 0 ? 0.0 : Math.round(totalSpeed / totalActivities * 10.0) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:28:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

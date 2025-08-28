import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a running activity with details about the distance, duration, speed, and calories burned.
 */
class RunningActivity {
    private double distance;  // in kilometers
    private int duration;     // in seconds
    private double speed;     // in km/h
    private double caloriesBurned; // in calories
    private int repetitions;

public RunningActivity() {
    }
    public RunningActivity(double distance, int duration, double speed, double caloriesBurned, int repetitions) {
        this.distance = distance;
        this.duration = duration;
        this.speed = speed;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = repetitions;
    }

    // Getters and setters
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

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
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

    // Getters and setters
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

/**
 * Represents a user of the Bewell app.
 */
class User {
    private String username;
    private Map<String, List<RunningActivity>> runningActivities; // key: date (yyyy-MM-dd)
    private Map<String, Diet> plannedDiets; // key: date (yyyy-MM-dd)

public User() {
        this.runningActivities = new HashMap<>();
        this.plannedDiets = new HashMap<>();
    }
    public User(String username) {
        this.username = username;
        this.runningActivities = new HashMap<>();
        this.plannedDiets = new HashMap<>();
    }

    /**
     * Adds a new running activity for a specified date.
     * @param date The date of the running activity in the format yyyy-MM-dd.
     * @param distance The distance covered in kilometers.
     * @param duration The duration of the running in seconds.
     * @param speed The speed of running in km/h.
     * @param caloriesBurned The calories burned during the run.
     * @return True if the activity was added successfully, otherwise false.
     */
    public boolean addRunningActivity(String date, double distance, int duration, double speed, double caloriesBurned) {
        if (distance < 0 || duration < 3 || speed < 0 || caloriesBurned < 0) {
            return false; // Validation failed
        }
        
        RunningActivity activity = new RunningActivity(distance, duration, speed, caloriesBurned, 1);
        runningActivities.computeIfAbsent(date, k -> new ArrayList<>()).add(activity);
        return true; // Activity added successfully
    }

    /**
     * Adds a planned diet for a specified date.
     * @param date The date of the diet in the format yyyy-MM-dd.
     * @param diet The diet to be added.
     * @return True if the diet was added successfully, otherwise false.
     */
    public boolean addPlannedDiet(String date, Diet diet) {
        if (plannedDiets.containsKey(date)) {
            return false; // A diet is already planned for this date
        }
        plannedDiets.put(date, diet);
        return true; // Diet added successfully
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned; returns 0 if no running activities exist.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0;
        for (List<RunningActivity> activities : runningActivities.values()) {
            for (RunningActivity activity : activities) {
                totalCalories += activity.getCaloriesBurned() * activity.getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all running activities.
     * @return The average number of repetitions, rounded to one decimal place; returns 0.0 if no activities exist.
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int count = 0;
        for (List<RunningActivity> activities : runningActivities.values()) {
            for (RunningActivity activity : activities) {
                totalRepetitions += activity.getRepetitions();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((double) totalRepetitions / count * 10) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered; returns 0.0 if no running activities exist.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0;
        for (List<RunningActivity> activities : runningActivities.values()) {
            for (RunningActivity activity : activities) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed, rounded to one decimal place; returns 0.0 if no running activities exist.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0;
        int count = 0;
        for (List<RunningActivity> activities : runningActivities.values()) {
            for (RunningActivity activity : activities) {
                totalSpeed += activity.getSpeed();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((totalSpeed / count) * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:40:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

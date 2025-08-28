import java.util.*;

/**
 * Represents a running activity in the Bewell app.
 */
class Activity {
    private String date; // Format: yyyy-MM-dd
    private double speed; // Running speed in km/h
    private double distance; // Distance covered in km
    private int duration; // Duration in seconds
    private double caloriesBurned; // Calories burned during the activity
    private int repetitions; // Number of times the activity is repeated

    // Constructor
public Activity() {
    }
    public Activity(String date, double speed, double distance, int duration, double caloriesBurned) {
        this.date = date;
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1; // Default repetitions
    }

    // Getters and Setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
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

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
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
 * Represents a planned diet in the Bewell app.
 */
class Diet {
    private String date; // Format: yyyy-MM-dd
    private String details; // Details of the planned diet

    // Constructor
public Diet() {
    }
    public Diet(String date, String details) {
        this.date = date;
        this.details = details;
    }

    // Getters and Setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}

/**
 * Manages activities and diets in the Bewell app.
 */
 class BewellApp {
    private Map<String, List<Activity>> activitiesByDate = new HashMap<>();
    private Map<String, Diet> dietsByDate = new HashMap<>();

    /**
     * Adds a new running activity on a specified date.
     * @param date The date of the activity (yyyy-MM-dd).
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The duration in seconds.
     * @param caloriesBurned The calories burned during the activity.
     * @return true if the activity is added successfully, false otherwise.
     */
public BewellApp() {
    }
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        Activity activity = new Activity(date, speed, distance, duration, caloriesBurned);
        activitiesByDate.computeIfAbsent(date, k -> new ArrayList<>()).add(activity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date of the diet (yyyy-MM-dd).
     * @param details The details of the planned diet.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addPlannedDiet(String date, String details) {
        if (dietsByDate.containsKey(date)) {
            return false;
        }
        Diet diet = new Diet(date, details);
        dietsByDate.put(date, diet);
        return true;
    }

    /**
     * Calculates the total calories burned across all activities.
     * @return The total calories burned, or 0 if no activities exist.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0.0;
        for (List<Activity> activities : activitiesByDate.values()) {
            for (Activity activity : activities) {
                totalCalories += activity.getCaloriesBurned() * activity.getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average repetitions rounded to one decimal place, or 0.0 if no exercises exist.
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int totalActivities = 0;
        for (List<Activity> activities : activitiesByDate.values()) {
            for (Activity activity : activities) {
                totalRepetitions += activity.getRepetitions();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round((double) totalRepetitions / totalActivities * 10.0) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered, or 0.0 if no activities exist.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (List<Activity> activities : activitiesByDate.values()) {
            for (Activity activity : activities) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all activities.
     * @return The average speed rounded to one decimal place, or 0.0 if no activities exist.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int totalActivities = 0;
        for (List<Activity> activities : activitiesByDate.values()) {
            for (Activity activity : activities) {
                totalSpeed += activity.getSpeed();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round((totalSpeed / totalActivities) * 10.0) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:44:07
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

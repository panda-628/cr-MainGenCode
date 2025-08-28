import java.util.*;

/**
 * Represents a running activity with details like date, speed, distance, duration, calories burned, and repetitions.
 */
class UserActivity {
    private String date; // Format: yyyy-MM-dd
    private double speed; // Speed in km/h
    private double distance; // Distance in km
    private int duration; // Duration in seconds
    private double caloriesBurned; // Calories burned
    private int repetitions; // Default is 1

public UserActivity() {
    }
    public UserActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        this.date = date;
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1; // Default value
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
 * Represents a planned diet for a specific date.
 */
class PlannedDiet {
    private String date; // Format: yyyy-MM-dd
    private String dietPlan; // Description of the diet plan

public PlannedDiet() {
    }
    public PlannedDiet(String date, String dietPlan) {
        this.date = date;
        this.dietPlan = dietPlan;
    }

    // Getters and Setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDietPlan() {
        return dietPlan;
    }

    public void setDietPlan(String dietPlan) {
        this.dietPlan = dietPlan;
    }
}

/**
 * The main class managing user activities, diets, and computations.
 */
 class BewellApp {
    private Map<String, List<UserActivity>> activitiesByDate = new HashMap<>();
    private Map<String, PlannedDiet> dietsByDate = new HashMap<>();

    /**
     * Adds a new running activity for a specified date.
     * @param date The date of the activity (format yyyy-MM-dd).
     * @param speed The running speed in km/h (must be ≥ 0).
     * @param distance The distance covered in km (must be ≥ 0).
     * @param duration The duration of the activity in seconds (must be ≥ 3).
     * @param caloriesBurned The calories burned during the activity (must be ≥ 0).
     * @return true if the activity is added successfully, false otherwise.
     */
public BewellApp() {
    }
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        UserActivity activity = new UserActivity(date, speed, distance, duration, caloriesBurned);
        activitiesByDate.putIfAbsent(date, new ArrayList<>());
        activitiesByDate.get(date).add(activity);
        return true;
    }

    /**
     * Adds a planned diet for a specified date.
     * @param date The date of the diet plan (format yyyy-MM-dd).
     * @param dietPlan The description of the diet plan.
     * @return true if the diet is added successfully, false if a diet already exists for the date.
     */
    public boolean addPlannedDiet(String date, String dietPlan) {
        if (dietsByDate.containsKey(date)) {
            return false;
        }
        dietsByDate.put(date, new PlannedDiet(date, dietPlan));
        return true;
    }

    /**
     * Calculates the total calories burned across all activities.
     * @return The total calories burned, or 0 if no activities exist.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0;
        for (List<UserActivity> activities : activitiesByDate.values()) {
            for (UserActivity activity : activities) {
                totalCalories += activity.getCaloriesBurned() * activity.getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions rounded to one decimal place, or 0.0 if no exercises exist.
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int totalActivities = 0;
        for (List<UserActivity> activities : activitiesByDate.values()) {
            for (UserActivity activity : activities) {
                totalRepetitions += activity.getRepetitions();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round((double) totalRepetitions / totalActivities * 10.0) / 10.0;
    }

    /**
     * Sums the total distance covered across all running activities.
     * @return The total distance covered, or 0.0 if no activities exist.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0;
        for (List<UserActivity> activities : activitiesByDate.values()) {
            for (UserActivity activity : activities) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all activities.
     * @return The average running speed rounded to one decimal place, or 0.0 if no activities exist.
     */
    public double calculateAverageSpeed() {
        double totalSpeed = 0;
        int totalActivities = 0;
        for (List<UserActivity> activities : activitiesByDate.values()) {
            for (UserActivity activity : activities) {
                totalSpeed += activity.getSpeed();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round(totalSpeed / totalActivities * 10.0) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:41:08
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

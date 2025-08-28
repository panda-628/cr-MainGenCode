import java.util.*;

/**
 * Represents a generic activity in the Bewell app.
 */
class Activity {
    private String date; // Format: yyyy-MM-dd
    private double caloriesBurned;
    private int repetitions;

public Activity() {
    }
    public Activity(String date, double caloriesBurned) {
        this.date = date;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1; // Default repetitions
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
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
 * Represents a running activity with additional attributes.
 */
class RunningActivity extends Activity {
    private double speed; // In km/h
    private double distance; // In km
    private int duration; // In seconds

public RunningActivity() {
    }
    public RunningActivity(String date, double caloriesBurned, double speed, double distance, int duration) {
        super(date, caloriesBurned);
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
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
}

/**
 * Represents a planned diet for a specific date.
 */
class DietPlan {
    private String date; // Format: yyyy-MM-dd
    private String description;

public DietPlan() {
    }
    public DietPlan(String date, String description) {
        this.date = date;
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

/**
 * The main class managing activities, diets, and computations.
 */
 class BewellApp {
    private Map<String, List<RunningActivity>> runningActivitiesMap = new HashMap<>();
    private Map<String, DietPlan> dietPlansMap = new HashMap<>();

    /**
     * Adds a new running activity on a specified date.
     * @param date The date of the activity (yyyy-MM-dd).
     * @param speed The running speed in km/h (must be ≥ 0).
     * @param distance The distance covered in km (must be ≥ 0).
     * @param duration The duration of the activity in seconds (must be ≥ 3).
     * @param caloriesBurned The calories burned (must be ≥ 0).
     * @return true if the activity is added successfully, false otherwise.
     */
public BewellApp() {
    }
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity(date, caloriesBurned, speed, distance, duration);
        runningActivitiesMap.putIfAbsent(date, new ArrayList<>());
        runningActivitiesMap.get(date).add(activity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date of the diet plan (yyyy-MM-dd).
     * @param description The description of the diet plan.
     * @return true if the diet plan is added successfully, false otherwise.
     */
    public boolean addDietPlan(String date, String description) {
        if (dietPlansMap.containsKey(date)) {
            return false;
        }
        dietPlansMap.put(date, new DietPlan(date, description));
        return true;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned, or 0 if no activities exist.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0;
        for (List<RunningActivity> activities : runningActivitiesMap.values()) {
            for (RunningActivity activity : activities) {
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
        for (List<RunningActivity> activities : runningActivitiesMap.values()) {
            for (RunningActivity activity : activities) {
                totalRepetitions += activity.getRepetitions();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round((double) totalRepetitions / totalActivities * 10) / 10.0;
    }

    /**
     * Sums the total distance covered across all running activities.
     * @return The total distance covered, or 0 if no activities exist.
     */
    public double calculateTotalDistanceCovered() {
        double totalDistance = 0;
        for (List<RunningActivity> activities : runningActivitiesMap.values()) {
            for (RunningActivity activity : activities) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average speed rounded to one decimal place, or 0.0 if no activities exist.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0;
        int totalActivities = 0;
        for (List<RunningActivity> activities : runningActivitiesMap.values()) {
            for (RunningActivity activity : activities) {
                totalSpeed += activity.getSpeed();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round(totalSpeed / totalActivities * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:44:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

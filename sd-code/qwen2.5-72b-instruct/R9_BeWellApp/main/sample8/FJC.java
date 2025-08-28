import java.util.*;

/**
 * Represents a running activity with details like speed, distance, duration, and calories burned.
 */
class Activity {
    private double speed; // in km/h
    private double distance; // in km
    private int duration; // in seconds
    private double caloriesBurned;
    private int repetitions;

public Activity() {
    }
    public Activity(double speed, double distance, int duration, double caloriesBurned) {
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1; // Default repetitions
    }

    // Getters and Setters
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
class Diet {
    private String description;

public Diet() {
    }
    public Diet(String description) {
        this.description = description;
    }

    // Getters and Setters
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

/**
 * Manages activities and diets for specific dates.
 */
class Calendar {
    private Map<String, List<Activity>> activitiesByDate = new HashMap<>();
    private Map<String, Diet> dietsByDate = new HashMap<>();

    /**
     * Adds a new running activity on a specified date.
     * @param date The date in yyyy-MM-dd format.
     * @param activity The running activity to add.
     * @return true if the activity was added successfully, false otherwise.
     */
public Calendar() {
    }
    public boolean addRunningActivity(String date, Activity activity) {
        if (activity.getSpeed() < 0 || activity.getDistance() < 0 || activity.getDuration() < 3 || activity.getCaloriesBurned() < 0) {
            return false;
        }
        activitiesByDate.computeIfAbsent(date, k -> new ArrayList<>()).add(activity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date in yyyy-MM-dd format.
     * @param diet The diet to add.
     * @return true if the diet was added successfully, false otherwise.
     */
    public boolean addPlannedDiet(String date, Diet diet) {
        if (dietsByDate.containsKey(date)) {
            return false;
        }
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
        return totalActivities == 0 ? 0.0 : Math.round(totalSpeed / totalActivities * 10.0) / 10.0;
    }
}

/**
 * Main class to demonstrate the functionality of the Bewell app.
 */
 class BewellApp {
public BewellApp() {
    }
    public static void main(String[] args) {
        Calendar calendar = new Calendar();

        // Add running activities
        Activity activity1 = new Activity(10.0, 5.0, 1800, 300);
        Activity activity2 = new Activity(12.0, 6.0, 2400, 400);
        calendar.addRunningActivity("2024-02-21", activity1);
        calendar.addRunningActivity("2024-02-21", activity2);

        // Add planned diet
        Diet diet = new Diet("High-protein meal");
        calendar.addPlannedDiet("2024-02-21", diet);

        // Compute metrics
        System.out.println("Total Calories Burned: " + calendar.calculateTotalCaloriesBurned());
        System.out.println("Average Repetitions: " + calendar.computeAverageRepetitions());
        System.out.println("Total Distance Covered: " + calendar.sumDistanceCovered());
        System.out.println("Average Running Speed: " + calendar.calculateAverageRunningSpeed());
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:32:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

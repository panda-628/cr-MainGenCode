import java.util.*;

/**
 * Represents a running activity with details like speed, distance, duration, etc.
 */
class Activity {
    private String date;
    private double speed; // in km/h
    private double distance; // in km
    private int duration; // in seconds
    private double caloriesBurned;
    private int repetitions;

public Activity() {
    }
    public Activity(String date, double speed, double distance, int duration, double caloriesBurned) {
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

    /**
     * Validates the activity based on constraints.
     * @return true if valid, false otherwise.
     */
    public boolean isValid() {
        return speed >= 0 && distance >= 0 && duration >= 3 && caloriesBurned >= 0;
    }
}

/**
 * Represents a diet plan with details like date and description.
 */
class DietPlan {
    private String date;
    private String details;

public DietPlan() {
    }
    public DietPlan(String date, String details) {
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
 * Manages activities and diet plans mapped to specific dates.
 */
class Calendar {
    private Map<String, List<Activity>> activitiesByDate = new HashMap<>();
    private Map<String, DietPlan> dietPlansByDate = new HashMap<>();

    /**
     * Adds a new running activity to the calendar.
     * @param date The date of the activity (format yyyy-MM-dd).
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The duration in seconds.
     * @param caloriesBurned The calories burned.
     * @return true if the activity is added successfully, false otherwise.
     */
public Calendar() {
    }
    public boolean addActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        Activity activity = new Activity(date, speed, distance, duration, caloriesBurned);
        if (!activity.isValid()) {
            return false;
        }
        activitiesByDate.putIfAbsent(date, new ArrayList<>());
        activitiesByDate.get(date).add(activity);
        return true;
    }

    /**
     * Adds a new diet plan to the calendar.
     * @param date The date of the diet plan (format yyyy-MM-dd).
     * @param details The details of the diet plan.
     * @return true if the diet plan is added successfully, false otherwise.
     */
    public boolean addDietPlan(String date, String details) {
        if (dietPlansByDate.containsKey(date)) {
            return false;
        }
        DietPlan dietPlan = new DietPlan(date, details);
        dietPlansByDate.put(date, dietPlan);
        return true;
    }

    /**
     * Calculates the total calories burned across all activities.
     * @return The total calories burned.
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
     * @return The average repetitions rounded to one decimal place.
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
        return totalActivities == 0 ? 0.0 : Math.round((totalRepetitions / (double) totalActivities) * 10.0) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered.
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
     * @return The average speed rounded to one decimal place.
     */
    public double calculateAverageSpeed() {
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

// Example Usage
 class BewellApp {
public BewellApp() {
    }
    public static void main(String[] args) {
        Calendar calendar = new Calendar();

        // Add activities
        calendar.addActivity("2024-02-21", 10.0, 5.0, 1800, 300);
        calendar.addActivity("2024-02-22", 12.0, 6.0, 2000, 350);

        // Add diet plans
        calendar.addDietPlan("2024-02-21", "High-protein breakfast");

        // Compute statistics
        System.out.println("Total Calories Burned: " + calendar.calculateTotalCaloriesBurned());
        System.out.println("Average Repetitions: " + calendar.computeAverageRepetitions());
        System.out.println("Total Distance Covered: " + calendar.sumDistanceCovered());
        System.out.println("Average Speed: " + calendar.calculateAverageSpeed());
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:41:12
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

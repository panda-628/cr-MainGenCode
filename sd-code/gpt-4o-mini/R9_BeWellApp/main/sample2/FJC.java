import java.util.*;
import java.text.SimpleDateFormat;

/**
 * Represents a running activity with details such as speed, distance, duration, and calories burned.
 */
class RunningActivity {
    private double speed; // in km/h
    private double distance; // in km
    private int duration; // in seconds
    private double caloriesBurned; // calories burned
    private int repetitions;

    // Getters and Setters
public RunningActivity() {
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
     * Validates the running activity details.
     * @return true if the details are valid, otherwise false.
     */
    public boolean isValid() {
        return speed >= 0 && distance >= 0 && duration >= 3 && caloriesBurned >= 0;
    }
}

/**
 * Represents a diet plan.
 */
class Diet {
    private String dietDetails;

public Diet() {
    }
    public String getDietDetails() {
        return dietDetails;
    }

    public void setDietDetails(String dietDetails) {
        this.dietDetails = dietDetails;
    }
}

/**
 * Represents a calendar that stores running activities and diets for specific dates.
 */
class Calendar {
    private Map<String, List<RunningActivity>> activitiesMap = new HashMap<>();
    private Map<String, Diet> dietsMap = new HashMap<>();

    /**
     * Adds a new running activity on a specified date.
     * @param date The date for the activity in format yyyy-MM-dd.
     * @param activity The running activity to be added.
     * @return true if the activity is added successfully, otherwise false.
     */
public Calendar() {
    }
    public boolean addRunningActivity(String date, RunningActivity activity) {
        if (!activity.isValid()) {
            return false;
        }

        activitiesMap.putIfAbsent(date, new ArrayList<>());
        activitiesMap.get(date).add(activity);
        return true;
    }

    /**
     * Adds a planned diet for a specified date.
     * @param date The date for the diet in format yyyy-MM-dd.
     * @param diet The diet to be added.
     * @return true if the diet is added successfully, otherwise false.
     */
    public boolean addDiet(String date, Diet diet) {
        if (dietsMap.containsKey(date)) {
            return false; // Only one diet can be added per date
        }

        dietsMap.put(date, diet);
        return true;
    }

    /**
     * Calculates the total calories burned across all activities.
     * @return The total calories burned.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0;
        for (List<RunningActivity> activities : activitiesMap.values()) {
            for (RunningActivity activity : activities) {
                totalCalories += activity.getCaloriesBurned() * activity.getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions rounded to one decimal place.
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int totalExercises = 0;

        for (List<RunningActivity> activities : activitiesMap.values()) {
            totalExercises += activities.size();
            for (RunningActivity activity : activities) {
                totalRepetitions += activity.getRepetitions();
            }
        }
        
        return totalExercises > 0 ? Math.round((double) totalRepetitions / totalExercises * 10) / 10.0 : 0.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0;
        for (List<RunningActivity> activities : activitiesMap.values()) {
            for (RunningActivity activity : activities) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed rounded to one decimal place.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0;
        int totalActivities = 0;

        for (List<RunningActivity> activities : activitiesMap.values()) {
            totalActivities += activities.size();
            for (RunningActivity activity : activities) {
                totalSpeed += activity.getSpeed();
            }
        }

        return totalActivities > 0 ? Math.round((totalSpeed / totalActivities) * 10) / 10.0 : 0.0;
    }
}

/**
 * Represents a user of the Bewell app, which can record activities and diets.
 */
class User {
    private String name;
    private Calendar calendar;

public User() {
        this.calendar = new Calendar();
    }
    public User(String name) {
        this.name = name;
        this.calendar = new Calendar();
    }

    public String getName() {
        return name;
    }

    public Calendar getCalendar() {
        return calendar;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:35:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

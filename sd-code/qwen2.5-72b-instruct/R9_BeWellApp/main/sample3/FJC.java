import java.util.*;

/**
 * Represents a running activity with attributes like speed, distance, duration, and calories burned.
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

    // Getter and Setter
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

/**
 * Represents a specific day in the calendar, storing activities and diets for that day.
 */
class CalendarDay {
    private String date; // Format: yyyy-MM-dd
    private List<Activity> activities;
    private Diet diet;

public CalendarDay() {
        this.activities = new ArrayList<>();
        this.diet = null;
    }
    public CalendarDay(String date) {
        this.date = date;
        this.activities = new ArrayList<>();
        this.diet = null;
    }

    /**
     * Adds a new running activity to the calendar day.
     * @param activity The activity to add.
     * @return True if the activity was added successfully, false otherwise.
     */
    public boolean addActivity(Activity activity) {
        if (activity.getSpeed() < 0 || activity.getDistance() < 0 || activity.getDuration() < 3 || activity.getCaloriesBurned() < 0) {
            return false;
        }
        activities.add(activity);
        return true;
    }

    /**
     * Adds a planned diet to the calendar day.
     * @param diet The diet to add.
     * @return True if the diet was added successfully, false otherwise.
     */
    public boolean addDiet(Diet diet) {
        if (this.diet != null) {
            return false; // Only one diet allowed per day
        }
        this.diet = diet;
        return true;
    }

    // Getters
    public String getDate() {
        return date;
    }

    public List<Activity> getActivities() {
        return activities;
    }

    public Diet getDiet() {
        return diet;
    }
}

/**
 * Represents the main application logic for the Bewell app.
 */
class BewellApp {
    private Map<String, CalendarDay> calendar;

    public BewellApp() {
        this.calendar = new HashMap<>();
    }

    /**
     * Adds a new running activity to a specified date.
     * @param date The date in yyyy-MM-dd format.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The duration in seconds.
     * @param caloriesBurned The calories burned.
     * @return True if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        CalendarDay day = calendar.getOrDefault(date, new CalendarDay(date));
        Activity activity = new Activity(speed, distance, duration, caloriesBurned);
        boolean success = day.addActivity(activity);
        if (success) {
            calendar.put(date, day);
        }
        return success;
    }

    /**
     * Adds a planned diet to a specified date.
     * @param date The date in yyyy-MM-dd format.
     * @param description The diet description.
     * @return True if the diet was added successfully, false otherwise.
     */
    public boolean addPlannedDiet(String date, String description) {
        CalendarDay day = calendar.getOrDefault(date, new CalendarDay(date));
        Diet diet = new Diet(description);
        boolean success = day.addDiet(diet);
        if (success) {
            calendar.put(date, day);
        }
        return success;
    }

    /**
     * Calculates the total calories burned across all activities.
     * @return The total calories burned.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0;
        for (CalendarDay day : calendar.values()) {
            for (Activity activity : day.getActivities()) {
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
            for (Activity activity : day.getActivities()) {
                totalRepetitions += activity.getRepetitions();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round((double) totalRepetitions / totalActivities * 10) / 10.0;
    }

    /**
     * Sums the total distance covered across all running activities.
     * @return The total distance covered.
     */
    public double sumTotalDistance() {
        double totalDistance = 0;
        for (CalendarDay day : calendar.values()) {
            for (Activity activity : day.getActivities()) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all activities.
     * @return The average running speed, rounded to one decimal place.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0;
        int totalActivities = 0;
        for (CalendarDay day : calendar.values()) {
            for (Activity activity : day.getActivities()) {
                totalSpeed += activity.getSpeed();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round(totalSpeed / totalActivities * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 12:40:55
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

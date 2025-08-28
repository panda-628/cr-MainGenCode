import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Represents a running activity with its attributes.
 */
class RunningActivity {
    private double speed; // in meters per second
    private double distance; // in meters
    private int duration; // in seconds
    private double caloriesBurned; // in calories
    private int repetitions;

public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, int duration, double caloriesBurned) {
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1; // default repetitions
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
 * Represents a diet planned for a specific day.
 */
class Diet {
    private String dietDetails;

public Diet() {
    }
    public Diet(String dietDetails) {
        this.dietDetails = dietDetails;
    }

    public String getDietDetails() { return dietDetails; }
    public void setDietDetails(String dietDetails) { this.dietDetails = dietDetails; }
}

/**
 * Represents a calendar event that can contain running activities and diets.
 */
class CalendarEvent {
    private String date; // in format yyyy-MM-dd
    private List<RunningActivity> runningActivities;
    private Diet diet;

public CalendarEvent() {
        this.runningActivities = new ArrayList<>();
    }
    public CalendarEvent(String date) {
        this.date = date;
        this.runningActivities = new ArrayList<>();
    }

    public String getDate() { return date; }
    
    public List<RunningActivity> getRunningActivities() { return runningActivities; }
    
    public Diet getDiet() { return diet; }
    
    public boolean addRunningActivity(RunningActivity activity) {
        runningActivities.add(activity);
        return true;
    }

    public boolean setDiet(Diet diet) {
        if (this.diet == null) {
            this.diet = diet;
            return true;
        }
        return false; // only one diet can be added
    }
}

/**
 * Main class to manage the Bewell app functionalities.
 */
class BewellApp {
    private Map<String, CalendarEvent> events; // Maps date to CalendarEvent

    public BewellApp() {
        this.events = new HashMap<>();
    }

    /**
     * Adds a new running activity on a specified date.
     * @param date The date of the activity in format yyyy-MM-dd.
     * @param speed The speed of running in meters per second.
     * @param distance The distance covered in meters.
     * @param duration The duration of running in seconds.
     * @param caloriesBurned The calories burned during the activity.
     * @return True if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false; // Invalid input
        }

        CalendarEvent event = events.computeIfAbsent(date, d -> new CalendarEvent(date));
        RunningActivity activity = new RunningActivity(speed, distance, duration, caloriesBurned);
        event.addRunningActivity(activity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date for the diet in format yyyy-MM-dd.
     * @param dietDetails The details of the diet.
     * @return True if the diet was added successfully, false otherwise.
     */
    public boolean addDiet(String date, String dietDetails) {
        CalendarEvent event = events.computeIfAbsent(date, d -> new CalendarEvent(date));
        return event.setDiet(new Diet(dietDetails));
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned, or 0 if there are no running activities.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0;
        for (CalendarEvent event : events.values()) {
            for (RunningActivity activity : event.getRunningActivities()) {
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
        int count = 0;

        for (CalendarEvent event : events.values()) {
            for (RunningActivity activity : event.getRunningActivities()) {
                totalRepetitions += activity.getRepetitions();
                count++;
            }
        }

        return count == 0 ? 0.0 : Math.round(((double) totalRepetitions / count) * 10.0) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered, or 0.0 if there are no running activities.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0;
        for (CalendarEvent event : events.values()) {
            for (RunningActivity activity : event.getRunningActivities()) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed rounded to one decimal place, or 0.0 if there are no running activities.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0;
        int count = 0;

        for (CalendarEvent event : events.values()) {
            for (RunningActivity activity : event.getRunningActivities()) {
                totalSpeed += activity.getSpeed();
                count++;
            }
        }

        return count == 0 ? 0.0 : Math.round((totalSpeed / count) * 10.0) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:37:22
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

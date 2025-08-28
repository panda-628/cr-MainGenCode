import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a running activity with details such as speed, distance, duration, and calories burned.
 */
class RunningActivity {
    private double speed; // in meters per second
    private double distance; // in meters
    private int duration; // in seconds
    private double caloriesBurned; // calories burned
    private int repetitions; // number of repetitions

    // Constructor
public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, int duration, double caloriesBurned, int repetitions) {
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = repetitions;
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
 * Represents a diet planned for a specific date.
 */
class Diet {
    private String dietDescription;

    // Constructor
public Diet() {
    }
    public Diet(String dietDescription) {
        this.dietDescription = dietDescription;
    }

    // Getter and Setter
    public String getDietDescription() {
        return dietDescription;
    }

    public void setDietDescription(String dietDescription) {
        this.dietDescription = dietDescription;
    }
}

/**
 * Represents a calendar event for a specific date that can have running activities and diets.
 */
class CalendarEvent {
    private String date; // format yyyy-MM-dd
    private List<RunningActivity> activities;
    private Diet diet;

public CalendarEvent() {
        this.activities = new ArrayList<>();
    }
    public CalendarEvent(String date) {
        this.date = date;
        this.activities = new ArrayList<>();
    }

    public String getDate() {
        return date;
    }

    public List<RunningActivity> getActivities() {
        return activities;
    }

    public Diet getDiet() {
        return diet;
    }

    public void setDiet(Diet diet) {
        this.diet = diet;
    }

    /**
     * Adds a running activity to the calendar event.
     * @param activity The running activity to add.
     * @return true if the activity is added, false otherwise.
     */
    public boolean addRunningActivity(RunningActivity activity) {
        if (activity != null) {
            activities.add(activity);
            return true;
        }
        return false;
    }
}

/**
 * The main application class that manages running activities and diets.
 */
 class BewellApp {
    private Map<String, CalendarEvent> calendarEvents;

    public BewellApp() {
        this.calendarEvents = new HashMap<>();
    }

    /**
     * Adds a new running activity on a specified date.
     * @param date The date for the running activity, formatted as yyyy-MM-dd.
     * @param speed The speed of running in meters per second.
     * @param distance The distance covered in meters.
     * @param duration The duration of the run in seconds.
     * @param caloriesBurned The calories burned during the run.
     * @return true if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        if (speed >= 0 && distance >= 0 && duration >= 3 && caloriesBurned >= 0) {
            RunningActivity activity = new RunningActivity(speed, distance, duration, caloriesBurned, 1);
            CalendarEvent event = calendarEvents.computeIfAbsent(date, CalendarEvent::new);
            return event.addRunningActivity(activity);
        }
        return false;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date for the planned diet, formatted as yyyy-MM-dd.
     * @param dietDescription The description of the diet.
     * @return true if the diet was added successfully, false otherwise.
     */
    public boolean addPlannedDiet(String date, String dietDescription) {
        CalendarEvent event = calendarEvents.computeIfAbsent(date, CalendarEvent::new);
        if (event.getDiet() == null) {
            Diet diet = new Diet(dietDescription);
            event.setDiet(diet);
            return true;
        }
        return false; // Only one diet per date is allowed
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned, or 0 if no activities exist.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0;
        for (CalendarEvent event : calendarEvents.values()) {
            for (RunningActivity activity : event.getActivities()) {
                totalCalories += activity.getCaloriesBurned() * activity.getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions, rounded to one decimal place, or 0.0 if no exercises exist.
     */
    public double computeAverageRepetitions() {
        double totalRepetitions = 0;
        int count = 0;
        for (CalendarEvent event : calendarEvents.values()) {
            for (RunningActivity activity : event.getActivities()) {
                totalRepetitions += activity.getRepetitions();
                count++;
            }
        }
        return count > 0 ? Math.round((totalRepetitions / count) * 10.0) / 10.0 : 0.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered, or 0.0 if no running activities exist.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0;
        for (CalendarEvent event : calendarEvents.values()) {
            for (RunningActivity activity : event.getActivities()) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed, rounded to one decimal place, or 0.0 if no running activities exist.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0;
        int count = 0;
        for (CalendarEvent event : calendarEvents.values()) {
            for (RunningActivity activity : event.getActivities()) {
                totalSpeed += activity.getSpeed();
                count++;
            }
        }
        return count > 0 ? Math.round((totalSpeed / count) * 10.0) / 10.0 : 0.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:40:41
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

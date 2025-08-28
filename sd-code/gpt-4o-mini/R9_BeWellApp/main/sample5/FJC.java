import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a running activity with its attributes.
 */
class RunningActivity {
    private String date;
    private double speed; // in km/h
    private double distance; // in km
    private int duration; // in seconds
    private double caloriesBurned;
    private int repetitions;

public RunningActivity() {
    }
    public RunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        this.date = date;
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1; // default repetitions
    }

    // Getters and Setters
    public String getDate() { return date; }
    public double getSpeed() { return speed; }
    public double getDistance() { return distance; }
    public int getDuration() { return duration; }
    public double getCaloriesBurned() { return caloriesBurned; }
    public int getRepetitions() { return repetitions; }
}

/**
 * Represents a diet plan.
 */
class Diet {
    private String date;
    private String description;

public Diet() {
    }
    public Diet(String date, String description) {
        this.date = date;
        this.description = description;
    }

    // Getters and Setters
    public String getDate() { return date; }
    public String getDescription() { return description; }
}

/**
 * Manages calendar events for a specific date, including running activities and diets.
 */
class CalendarEvent {
    private String date;
    private List<RunningActivity> runningActivities;
    private Diet diet;

public CalendarEvent() {
        this.runningActivities = new ArrayList<>();
    }
    public CalendarEvent(String date) {
        this.date = date;
        this.runningActivities = new ArrayList<>();
    }

    /**
     * Adds a new running activity if the parameters are valid.
     * @param speed The running speed.
     * @param distance The distance covered.
     * @param duration The duration of the activity in seconds.
     * @param caloriesBurned The calories burned during the activity.
     * @return true if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(double speed, double distance, int duration, double caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity(date, speed, distance, duration, caloriesBurned);
        runningActivities.add(activity);
        return true;
    }

    /**
     * Adds a planned diet for the specified date if no diet exists yet.
     * @param description The description of the diet.
     * @return true if the diet was added successfully, false otherwise.
     */
    public boolean addDiet(String description) {
        if (this.diet != null) {
            return false;
        }
        this.diet = new Diet(date, description);
        return true;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0.0;
        for (RunningActivity activity : runningActivities) {
            totalCalories += activity.getCaloriesBurned() * activity.getRepetitions();
        }
        return totalCalories;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered in kilometers.
     */
    public double sumDistance() {
        double totalDistance = 0.0;
        for (RunningActivity activity : runningActivities) {
            totalDistance += activity.getDistance() * activity.getRepetitions();
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all activities.
     * @return The average running speed.
     */
    public double averageSpeed() {
        if (runningActivities.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = 0.0;
        for (RunningActivity activity : runningActivities) {
            totalSpeed += activity.getSpeed();
        }
        return Math.round((totalSpeed / runningActivities.size()) * 10.0) / 10.0;
    }
}

/**
 * Represents a user with a collection of calendar events.
 */
class User {
    private Map<String, CalendarEvent> calendarEvents;

    public User() {
        this.calendarEvents = new HashMap<>();
    }

    /**
     * Retrieves or creates a calendar event for a specific date.
     * @param date The date for the calendar event.
     * @return The corresponding CalendarEvent object.
     */
    public CalendarEvent getOrCreateEvent(String date) {
        return calendarEvents.computeIfAbsent(date, k -> new CalendarEvent(date));
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average repetitions rounded to one decimal place.
     */
    public double averageRepetitions() {
        int totalRepetitions = 0;
        int totalExercises = 0;

        for (CalendarEvent event : calendarEvents.values()) {
            for (RunningActivity activity : event.runningActivities) {
                totalRepetitions += activity.getRepetitions();
                totalExercises++;
            }
        }
        return totalExercises == 0 ? 0.0 : Math.round((totalRepetitions / (double) totalExercises) * 10.0) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:17:33
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R9_BeWellApp_sample5\src\FJC.java:163: 错误: runningActivities 在 CalendarEvent 中是 private 访问控制
            for (RunningActivity activity : event.runningActivities) {
                                                 ^
1 个错误
=== END COMPILE LOG ===*/

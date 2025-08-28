import java.util.ArrayList;
import java.util.List;

/**
 * Represents the user of the application.
 */
 class User {
    private List<Activity> activities;
    private List<CalendarEvent> calendarEvents;

    public User() {
        this.activities = new ArrayList<>();
        this.calendarEvents = new ArrayList<>();
    }

    /**
     * Adds an activity to the user's record.
     * @param activity The activity to add.
     * @return true if the activity is added successfully, false otherwise.
     */
    public boolean addActivity(Activity activity) {
        if (activity instanceof RunningActivity) {
            RunningActivity runningActivity = (RunningActivity) activity;
            if (runningActivity.getRunningSpeed() >= 0 && runningActivity.getDistance() >= 0 
                    && runningActivity.getDuration() >= 3 && runningActivity.getCaloriesBurned() >= 0) {
                activities.add(activity);
                return true;
            }
        } else {
            activities.add(activity);
            return true;
        }
        return false;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date of the diet.
     * @param intake The intake of the diet.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(String date, int intake) {
        for (CalendarEvent event : calendarEvents) {
            if (event.getDate().equals(date) && event.getType().equals("Diet")) {
                return false;
            }
        }
        CalendarEvent dietEvent = new CalendarEvent(date, "Diet", intake);
        calendarEvents.add(dietEvent);
        return true;
    }

    /**
     * Calculates the total calories burned in the app.
     * @return The total calories burned.
     */
    public int getTotalCaloriesBurned() {
        int total = 0;
        for (Activity activity : activities) {
            if (activity instanceof Exercise) {
                Exercise exercise = (Exercise) activity;
                total += exercise.getCaloriesBurned() * exercise.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions, rounded to one decimal place.
     */
    public double getAverageRepetitions() {
        int totalRepetitions = 0;
        int totalExercises = 0;
        for (Activity activity : activities) {
            if (activity instanceof Exercise) {
                Exercise exercise = (Exercise) activity;
                totalRepetitions += exercise.getRepetitions();
                totalExercises++;
            }
        }
        if (totalExercises == 0) {
            return 0.0;
        }
        return Math.round((double) totalRepetitions / totalExercises * 10) / 10.0;
    }

    /**
     * Sum the distance covered across all running activities.
     * @return The total distance covered, multiplied by repetitions.
     */
    public double getTotalDistance() {
        double totalDistance = 0.0;
        for (Activity activity : activities) {
            if (activity instanceof RunningActivity) {
                RunningActivity runningActivity = (RunningActivity) activity;
                totalDistance += runningActivity.getDistance() * runningActivity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculate the average running speed across all running activities.
     * @return The average running speed, rounded to one decimal place.
     */
    public double getAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int totalActivities = 0;
        for (Activity activity : activities) {
            if (activity instanceof RunningActivity) {
                RunningActivity runningActivity = (RunningActivity) activity;
                totalSpeed += runningActivity.getRunningSpeed();
                totalActivities++;
            }
        }
        if (totalActivities == 0) {
            return 0.0;
        }
        return Math.round((totalSpeed / totalActivities) * 10) / 10.0;
    }

    // Getters and Setters
    public List<Activity> getActivities() {
        return activities;
    }

    public void setActivities(List<Activity> activities) {
        this.activities = activities;
    }

    public List<CalendarEvent> getCalendarEvents() {
        return calendarEvents;
    }

    public void setCalendarEvents(List<CalendarEvent> calendarEvents) {
        this.calendarEvents = calendarEvents;
    }
}

/**
 * Represents an activity (exercise or running).
 */
abstract class Activity {
    private int repetitions;
    private int caloriesBurned;

public Activity() {
    }
    public Activity(int repetitions, int caloriesBurned) {
        this.repetitions = repetitions;
        this.caloriesBurned = caloriesBurned;
    }

    // Getters and Setters
    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(int caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }
}

/**
 * Represents a specific exercise.
 */
class Exercise extends Activity {
public Exercise() {
    }
    public Exercise(int repetitions, int caloriesBurned) {
        super(repetitions, caloriesBurned);
    }
}

/**
 * Represents a running activity.
 */
class RunningActivity extends Activity {
    private double runningSpeed;
    private double distance;
    private int duration;

public RunningActivity() {
    }
    public RunningActivity(int repetitions, int caloriesBurned, double runningSpeed, double distance, int duration) {
        super(repetitions, caloriesBurned);
        this.runningSpeed = runningSpeed;
        this.distance = distance;
        this.duration = duration;
    }

    // Getters and Setters
    public double getRunningSpeed() {
        return runningSpeed;
    }

    public void setRunningSpeed(double runningSpeed) {
        this.runningSpeed = runningSpeed;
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
 * Represents a diet.
 */
class Diet extends Activity {
    private int intake;

public Diet() {
    }
    public Diet(int repetitions, int caloriesBurned, int intake) {
        super(repetitions, caloriesBurned);
        this.intake = intake;
    }

    // Getters and Setters
    public int getIntake() {
        return intake;
    }

    public void setIntake(int intake) {
        this.intake = intake;
    }
}

/**
 * Represents an event on the calendar.
 */
class CalendarEvent {
    private String date;
    private String type;
    private int value;

public CalendarEvent() {
    }
    public CalendarEvent(String date, String type, int value) {
        this.date = date;
        this.type = type;
        this.value = value;
    }

    // Getters and Setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:37:52
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

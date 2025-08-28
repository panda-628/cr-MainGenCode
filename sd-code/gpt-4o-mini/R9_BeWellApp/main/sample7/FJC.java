import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

/**
 * Represents a running activity with details such as speed, distance, duration, and calories burned.
 */
class RunningActivity {
    private double speed; // in km/h
    private double distance; // in km
    private int duration; // in seconds
    private double caloriesBurned; // calories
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
}

/**
 * Represents a dietary plan for a specific date.
 */
class Diet {
    private String mealPlan;

    // Getters and Setters
public Diet() {
    }
    public String getMealPlan() {
        return mealPlan;
    }

    public void setMealPlan(String mealPlan) {
        this.mealPlan = mealPlan;
    }
}

/**
 * Represents an entry in the calendar consisting of a running activity and a diet.
 */
class CalendarEntry {
    private String date; // format yyyy-MM-dd
    private List<RunningActivity> runningActivities;
    private Diet plannedDiet;

public CalendarEntry() {
        this.runningActivities = new ArrayList<>();
    }
    public CalendarEntry(String date) {
        this.date = date;
        this.runningActivities = new ArrayList<>();
    }

    public String getDate() {
        return date;
    }

    public List<RunningActivity> getRunningActivities() {
        return runningActivities;
    }

    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }
}

/**
 * Main application class to manage running activities and diets.
 */
class BewellApp {
    private Map<String, CalendarEntry> calendarEntries;

    public BewellApp() {
        this.calendarEntries = new HashMap<>();
    }

    /**
     * Adds a new running activity on a specified date.
     * @param date The date for the activity in format yyyy-MM-dd.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The duration of the running in seconds.
     * @param caloriesBurned The calories burned during the activity.
     * @return true if the activity is added successfully, otherwise false.
     */
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }

        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setDuration(duration);
        activity.setCaloriesBurned(caloriesBurned);
        activity.setRepetitions(1); // Default repetitions

        CalendarEntry entry = calendarEntries.computeIfAbsent(date, CalendarEntry::new);
        entry.getRunningActivities().add(activity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date for the diet in format yyyy-MM-dd.
     * @param mealPlan The meal plan to be added.
     * @return true if the diet is added successfully, otherwise false.
     */
    public boolean addPlannedDiet(String date, String mealPlan) {
        CalendarEntry entry = calendarEntries.computeIfAbsent(date, CalendarEntry::new);
        if (entry.getPlannedDiet() != null) {
            return false; // Only one diet allowed per date
        }
        Diet diet = new Diet();
        diet.setMealPlan(mealPlan);
        entry.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0;
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
                totalCalories += activity.getCaloriesBurned() * activity.getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all running activities.
     * @return The average number of repetitions rounded to one decimal place.
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int totalActivities = 0;
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
                totalRepetitions += activity.getRepetitions();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round((double) totalRepetitions / totalActivities * 10) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered.
     */
    public double sumTotalDistance() {
        double totalDistance = 0;
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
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
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
                totalSpeed += activity.getSpeed();
                totalActivities++;
            }
        }
        return totalActivities == 0 ? 0.0 : Math.round((totalSpeed / totalActivities) * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:38:45
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

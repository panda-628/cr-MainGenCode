import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a physical activity with properties for calories and repetitions.
 */
class Activity {
    private double caloriesPerRep;
    private int repetitions;

public Activity() {
    }
    public Activity(double caloriesPerRep) {
        this.caloriesPerRep = caloriesPerRep;
        this.repetitions = 1; // Default repetitions
    }

    public double getCaloriesPerRep() {
        return caloriesPerRep;
    }

    public void setCaloriesPerRep(double caloriesPerRep) {
        this.caloriesPerRep = caloriesPerRep;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a diet plan.
 */
class Diet {
    private String name;

public Diet() {
    }
    public Diet(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

/**
 * Represents a running activity, which is a type of activity.
 */
class RunningActivity extends Activity {
    private double speed; // in km/h
    private double distance; // in km
    private double duration; // in seconds

public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, double duration) {
        super(0); // Calories will be calculated later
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

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    /**
     * Calculate calories burned based on speed, distance, and duration.
     * @return The calories burned during the running activity.
     */
    public double calculateCalories() {
        // Assuming a simple formula for demonstration: 1 kcal per kg per km
        // Here we assume the user's weight is a constant (e.g., 70 kg)
        double weight = 70; // in kg
        return (weight * distance); // calories burned
    }
}

/**
 * Represents a calendar entry for a specific date.
 */
class CalendarEntry {
    private LocalDate date;
    private List<RunningActivity> runningActivities;
    private Diet plannedDiet;

public CalendarEntry() {
        this.runningActivities = new ArrayList<>();
    }
    public CalendarEntry(LocalDate date) {
        this.date = date;
        this.runningActivities = new ArrayList<>();
    }

    public LocalDate getDate() {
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

    /**
     * Adds a running activity to this calendar entry.
     * @param activity The running activity to add.
     * @return true if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(RunningActivity activity) {
        if (activity.getSpeed() >= 0 && activity.getDistance() >= 0 &&
            activity.getDuration() >= 3 && activity.calculateCalories() >= 0) {
            runningActivities.add(activity);
            return true;
        }
        return false;
    }
}

/**
 * Main class for managing the Bewell app functionalities.
 */
class BewellApp {
    private Map<LocalDate, CalendarEntry> calendarEntries;

    public BewellApp() {
        calendarEntries = new HashMap<>();
    }

    /**
     * Adds a running activity on a specified date.
     * @param date The date to record the running activity.
     * @param speed The speed of the running activity.
     * @param distance The distance covered in the running activity.
     * @param duration The duration of the running activity in seconds.
     * @return true if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(LocalDate date, double speed, double distance, double duration) {
        RunningActivity activity = new RunningActivity(speed, distance, duration);
        CalendarEntry entry = calendarEntries.computeIfAbsent(date, CalendarEntry::new);
        return entry.addRunningActivity(activity);
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date for the planned diet.
     * @param diet The diet to add.
     * @return true if the diet was added successfully, false otherwise.
     */
    public boolean addPlannedDiet(LocalDate date, Diet diet) {
        CalendarEntry entry = calendarEntries.computeIfAbsent(date, CalendarEntry::new);
        if (entry.getPlannedDiet() == null) {
            entry.setPlannedDiet(diet);
            return true;
        }
        return false; // Only one diet can be planned per day
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned, or 0 if no activities exist.
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0.0;
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
                totalCalories += activity.calculateCalories();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions, rounded to one decimal place, or 0.0 if no exercises exist.
     */
    public double computeAverageRepetitions() {
        double totalReps = 0;
        int count = 0;
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
                totalReps += activity.getRepetitions();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((totalReps / count) * 10) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered, or 0.0 if no activities exist.
     */
    public double sumTotalDistanceCovered() {
        double totalDistance = 0.0;
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average speed, rounded to one decimal place, or 0.0 if no activities exist.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int count = 0;
        for (CalendarEntry entry : calendarEntries.values()) {
            for (RunningActivity activity : entry.getRunningActivities()) {
                totalSpeed += activity.getSpeed();
                count++;
            }
        }
        return count == 0 ? 0.0 : Math.round((totalSpeed / count) * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:46:05
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

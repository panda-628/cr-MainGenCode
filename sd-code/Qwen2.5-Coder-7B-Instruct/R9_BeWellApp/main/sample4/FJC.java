import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a running activity.
 */
 class RunningActivity {
    private LocalDate date;
    private double runningSpeed;
    private double distance;
    private int duration;
    private double caloriesBurned;
    private int repetitions;

    /**
     * Constructor for RunningActivity.
     * @param date The date of the activity.
     * @param runningSpeed The speed of the running activity.
     * @param distance The distance of the running activity.
     * @param duration The duration of the running activity.
     * @param caloriesBurned The calories burned during the activity.
     * @param repetitions The number of repetitions.
     */
public RunningActivity() {
    }
    public RunningActivity(LocalDate date, double runningSpeed, double distance, int duration, double caloriesBurned, int repetitions) {
        this.date = date;
        this.runningSpeed = runningSpeed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = repetitions;
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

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
 * Represents a planned diet.
 */
 class Diet {
    private LocalDate date;
    private String description;

    /**
     * Constructor for Diet.
     * @param date The date of the diet.
     * @param description The description of the diet.
     */
public Diet() {
    }
    public Diet(LocalDate date, String description) {
        this.date = date;
        this.description = description;
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

/**
 * Represents an exercise with repetitions.
 */
 class Exercise {
    private LocalDate date;
    private String type;
    private double caloriesPerRepetition;
    private int repetitions;

    /**
     * Constructor for Exercise.
     * @param date The date of the exercise.
     * @param type The type of the exercise.
     * @param caloriesPerRepetition The calories burned per repetition.
     * @param repetitions The number of repetitions.
     */
public Exercise() {
    }
    public Exercise(LocalDate date, String type, double caloriesPerRepetition, int repetitions) {
        this.date = date;
        this.type = type;
        this.caloriesPerRepetition = caloriesPerRepetition;
        this.repetitions = repetitions;
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getCaloriesPerRepetition() {
        return caloriesPerRepetition;
    }

    public void setCaloriesPerRepetition(double caloriesPerRepetition) {
        this.caloriesPerRepetition = caloriesPerRepetition;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents the activity log.
 */
 class ActivityLog {
    private Map<LocalDate, List<RunningActivity>> runningActivities;
    private Map<LocalDate, Diet> plannedDiet;
    private Map<LocalDate, List<Exercise>> exercises;

    public ActivityLog() {
        this.runningActivities = new HashMap<>();
        this.plannedDiet = new HashMap<>();
        this.exercises = new HashMap<>();
    }

    /**
     * Adds a running activity.
     * @param activity The running activity to add.
     * @return true if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(RunningActivity activity) {
        if (activity.getRunningSpeed() < 0 || activity.getDistance() < 0 || activity.getDuration() < 3 || activity.getCaloriesBurned() < 0) {
            return false;
        }
        runningActivities.computeIfAbsent(activity.getDate(), k -> new ArrayList<>()).add(activity);
        return true;
    }

    /**
     * Adds a planned diet.
     * @param date The date of the diet.
     * @param description The description of the diet.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addPlannedDiet(LocalDate date, String description) {
        if (plannedDiet.containsKey(date)) {
            return false;
        }
        plannedDiet.put(date, new Diet(date, description));
        return true;
    }

    /**
     * Calculates the total calories burned.
     * @return The total calories burned.
     */
    public double getTotalCalories() {
        double total = 0;
        for (List<RunningActivity> activities : runningActivities.values()) {
            for (RunningActivity activity : activities) {
                total += activity.getCaloriesBurned() * activity.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Calculates the average number of repetitions.
     * @return The average number of repetitions.
     */
    public double getAverageRepetitions() {
        int totalRepetitions = 0;
        int activityCount = 0;
        for (List<Exercise> exercises : this.exercises.values()) {
            for (Exercise exercise : exercises) {
                totalRepetitions += exercise.getRepetitions();
                activityCount++;
            }
        }
        return activityCount > 0 ? Math.round((double) totalRepetitions / activityCount * 10.0) / 10.0 : 0.0;
    }

    /**
     * Sums the distance covered.
     * @return The total distance covered.
     */
    public double getTotalDistance() {
        double totalDistance = 0;
        for (List<RunningActivity> activities : runningActivities.values()) {
            for (RunningActivity activity : activities) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed.
     * @return The average running speed.
     */
    public double getAverageSpeed() {
        double totalSpeed = 0;
        int activityCount = 0;
        for (List<RunningActivity> activities : runningActivities.values()) {
            for (RunningActivity activity : activities) {
                totalSpeed += activity.getRunningSpeed();
                activityCount++;
            }
        }
        return activityCount > 0 ? Math.round((double) totalSpeed / activityCount * 10.0) / 10.0 : 0.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:39:06
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

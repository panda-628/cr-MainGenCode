import java.util.ArrayList;
import java.util.List;

/**
 * Represents a calendar date with exercises, diets, and running activities.
 */
class CalendarDate {
    private String date;
    private List<Exercise> exercises;
    private List<Diet> diets;
    private List<RunningActivity> runningActivities;

public CalendarDate() {
        this.exercises = new ArrayList<>();
        this.diets = new ArrayList<>();
        this.runningActivities = new ArrayList<>();
    }
    public CalendarDate(String date) {
        this.date = date;
        this.exercises = new ArrayList<>();
        this.diets = new ArrayList<>();
        this.runningActivities = new ArrayList<>();
    }

    // Getters and Setters
    public String getDate() { return date; }
    public List<Exercise> getExercises() { return exercises; }
    public List<Diet> getDiets() { return diets; }
    public List<RunningActivity> getRunningActivities() { return runningActivities; }

    /**
     * Adds a new running activity to the calendar date if input values are valid.
     * @param speed The running speed
     * @param distance The distance covered
     * @param duration The duration in seconds
     * @param calories The calories burned
     * @return true if activity was added successfully, false otherwise
     */
    public boolean addRunningActivity(double speed, double distance, int duration, double calories) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity(speed, distance, duration, calories);
        this.runningActivities.add(activity);
        return true;
    }

    /**
     * Adds a planned diet to the calendar date if not already added.
     * @param diet The diet to add
     * @return true if diet was added successfully, false otherwise
     */
    public boolean addPlannedDiet(Diet diet) {
        if (this.diets.contains(diet)) {
            return false;
        }
        this.diets.add(diet);
        return true;
    }

    /**
     * Calculates the total calories burned from all exercises.
     * @return Total calories burned
     */
    public double totalCaloriesBurned() {
        double total = 0.0;
        for (Exercise exercise : exercises) {
            total += exercise.getCalories() * exercise.getRepetitions();
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return Average repetitions rounded to one decimal place
     */
    public double averageRepetitions() {
        if (exercises.isEmpty()) {
            return 0.0;
        }
        double totalRepetitions = 0.0;
        for (Exercise exercise : exercises) {
            totalRepetitions += exercise.getRepetitions();
        }
        return Math.round(totalRepetitions / exercises.size() * 10.0) / 10.0;
    }

    /**
     * Sums the total distance covered across all running activities.
     * @return Total distance in kilometers
     */
    public double totalDistanceCovered() {
        double total = 0.0;
        for (RunningActivity activity : runningActivities) {
            total += activity.getDistance() * activity.getRepetitions();
        }
        return total;
    }

    /**
     * Calculates the average running speed across all activities.
     * @return Average speed in km/h rounded to one decimal place
     */
    public double averageRunningSpeed() {
        if (runningActivities.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = 0.0;
        for (RunningActivity activity : runningActivities) {
            totalSpeed += activity.getSpeed();
        }
        return Math.round(totalSpeed / runningActivities.size() * 10.0) / 10.0;
    }
}

/**
 * Represents a diet plan with name and description.
 */
class Diet {
    private String name;
    private String description;

public Diet() {
    }
    public Diet(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // Getters and Setters
    public String getName() { return name; }
    public String getDescription() { return description; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
}

/**
 * Represents an exercise with associated calories and repetitions.
 */
class Exercise {
    private String name;
    private double calories;
    private int repetitions;

public Exercise() {
        this.repetitions = 1;
    }
    public Exercise(String name, double calories) {
        this.name = name;
        this.calories = calories;
        this.repetitions = 1;
    }

    // Getters and Setters
    public String getName() { return name; }
    public double getCalories() { return calories; }
    public int getRepetitions() { return repetitions; }
    public void setCalories(double calories) { this.calories = calories; }
    public void setRepetitions(int repetitions) { this.repetitions = repetitions; }
}

/**
 * Represents a running activity with speed, distance, duration, and calories burned.
 */
class RunningActivity {
    private double speed;
    private double distance;
    private int duration;
    private double calories;
    private int repetitions;

public RunningActivity() {
        this.repetitions = 1;
    }
    public RunningActivity(double speed, double distance, int duration, double calories) {
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.calories = calories;
        this.repetitions = 1;
    }

    // Getters and Setters
    public double getSpeed() { return speed; }
    public double getDistance() { return distance; }
    public int getDuration() { return duration; }
    public double getCalories() { return calories; }
    public int getRepetitions() { return repetitions; }
    public void setSpeed(double speed) { this.speed = speed; }
    public void setDistance(double distance) { this.distance = distance; }
    public void setDuration(int duration) { this.duration = duration; }
    public void setCalories(double calories) { this.calories = calories; }
    public void setRepetitions(int repetitions) { this.repetitions = repetitions; }
}
/*=== COMPILE LOG ===
2025-06-29 22:11:25
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a user in the Bewell app.
 */
 class User {
    private List<Activity> activities;
    private List<Exercise> exercises;
    private List<Diet> diets;

    public User() {
        this.activities = new ArrayList<>();
        this.exercises = new ArrayList<>();
        this.diets = new ArrayList<>();
    }

    /**
     * Adds an activity to the user's activity list.
     * @param activity The activity to add.
     * @return True if the activity was added successfully, false otherwise.
     */
    public boolean addActivity(Activity activity) {
        return activities.add(activity);
    }

    /**
     * Adds an exercise to the user's exercise list.
     * @param exercise The exercise to add.
     * @return True if the exercise was added successfully, false otherwise.
     */
    public boolean addExercise(Exercise exercise) {
        return exercises.add(exercise);
    }

    /**
     * Adds a diet to the user's diet list.
     * @param diet The diet to add.
     * @return True if the diet was added successfully, false otherwise.
     */
    public boolean addDiet(Diet diet) {
        return diets.add(diet);
    }

    /**
     * Calculates the total calories burned.
     * @return The total calories burned.
     */
    public double getTotalCaloriesBurned() {
        return activities.stream()
                .flatMap(activity -> activity.getRunningActivities().stream())
                .mapToDouble(RunningActivity::getCaloriesBurned)
                .sum();
    }

    /**
     * Computes the average number of repetitions.
     * @return The average number of repetitions.
     */
    public double getAverageRepetitions() {
        return exercises.stream()
                .flatMap(exercise -> exercise.getRepetitions().stream())
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0);
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered.
     */
    public double getTotalDistance() {
        return activities.stream()
                .flatMap(activity -> activity.getRunningActivities().stream())
                .mapToDouble(RunningActivity::getDistance)
                .sum();
    }

    /**
     * Calculates the average running speed.
     * @return The average running speed.
     */
    public double getAverageSpeed() {
        return activities.stream()
                .flatMap(activity -> activity.getRunningActivities().stream())
                .mapToDouble(RunningActivity::getRunningSpeed)
                .average()
                .orElse(0.0);
    }

    // Getters and Setters
    public List<Activity> getActivities() {
        return activities;
    }

    public void setActivities(List<Activity> activities) {
        this.activities = activities;
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    public void setExercises(List<Exercise> exercises) {
        this.exercises = exercises;
    }

    public List<Diet> getDiets() {
        return diets;
    }

    public void setDiets(List<Diet> diets) {
        this.diets = diets;
    }
}

/**
 * Represents an activity in the Bewell app.
 */
 class Activity {
    private LocalDate date;
    private List<RunningActivity> runningActivities;
    private List<Diet> diets;

public Activity() {
        this.runningActivities = new ArrayList<>();
        this.diets = new ArrayList<>();
    }
    public Activity(LocalDate date) {
        this.date = date;
        this.runningActivities = new ArrayList<>();
        this.diets = new ArrayList<>();
    }

    /**
     * Adds a running activity to the activity list.
     * @param runningActivity The running activity to add.
     * @return True if the running activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(RunningActivity runningActivity) {
        return runningActivities.add(runningActivity);
    }

    /**
     * Adds a diet to the activity list.
     * @param diet The diet to add.
     * @return True if the diet was added successfully, false otherwise.
     */
    public boolean addDiet(Diet diet) {
        return diets.add(diet);
    }

    // Getters and Setters
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public List<RunningActivity> getRunningActivities() {
        return runningActivities;
    }

    public void setRunningActivities(List<RunningActivity> runningActivities) {
        this.runningActivities = runningActivities;
    }

    public List<Diet> getDiets() {
        return diets;
    }

    public void setDiets(List<Diet> diets) {
        this.diets = diets;
    }
}

/**
 * Represents an exercise in the Bewell app.
 */
 class Exercise {
    private String name;
    private List<Integer> repetitions;

public Exercise() {
        this.repetitions = new ArrayList<>();
    }
    public Exercise(String name) {
        this.name = name;
        this.repetitions = new ArrayList<>();
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Integer> getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(List<Integer> repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a diet in the Bewell app.
 */
 class Diet {
    private String name;
    private LocalDate date;

public Diet() {
    }
    public Diet(String name, LocalDate date) {
        this.name = name;
        this.date = date;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}

/**
 * Represents a running activity in the Bewell app.
 */
 class RunningActivity {
    private double runningSpeed;
    private double distance;
    private int duration;
    private double caloriesBurned;

public RunningActivity() {
    }
    public RunningActivity(double runningSpeed, double distance, int duration, double caloriesBurned) {
        if (runningSpeed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            throw new IllegalArgumentException("Invalid running activity values");
        }
        this.runningSpeed = runningSpeed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
    }

    // Getters and Setters
    public double getRunningSpeed() {
        return runningSpeed;
    }

    public void setRunningSpeed(double runningSpeed) {
        if (runningSpeed < 0) {
            throw new IllegalArgumentException("Running speed must be non-negative");
        }
        this.runningSpeed = runningSpeed;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        if (distance < 0) {
            throw new IllegalArgumentException("Distance must be non-negative");
        }
        this.distance = distance;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        if (duration < 3) {
            throw new IllegalArgumentException("Duration must be at least 3 seconds");
        }
        this.duration = duration;
    }

    public double getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(double caloriesBurned) {
        if (caloriesBurned < 0) {
            throw new IllegalArgumentException("Calories burned must be non-negative");
        }
        this.caloriesBurned = caloriesBurned;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:42:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

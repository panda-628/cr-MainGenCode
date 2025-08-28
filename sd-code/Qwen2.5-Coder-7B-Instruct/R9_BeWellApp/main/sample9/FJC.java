import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.stream.Collectors;

 class User {
    private List<Exercise> exercises;
    private List<Diet> diets;
    private List<RunningActivity> runningActivities;

    public User() {
        this.exercises = new ArrayList<>();
        this.diets = new ArrayList<>();
        this.runningActivities = new ArrayList<>();
    }

    /**
     * Adds an exercise to the user's list of exercises.
     * @param exercise The exercise to add.
     * @return true if the exercise was added successfully, false otherwise.
     */
    public boolean addExercise(Exercise exercise) {
        if (exercise.getCalories() < 0 || exercise.getRepetitions() < 0) {
            return false;
        }
        exercises.add(exercise);
        return true;
    }

    /**
     * Adds a diet to the user's list of diets.
     * @param diet The diet to add.
     * @return true if the diet was added successfully, false otherwise.
     */
    public boolean addDiet(Diet diet) {
        if (diets.stream().anyMatch(d -> d.getDate().equals(diet.getDate()))) {
            return false;
        }
        diets.add(diet);
        return true;
    }

    /**
     * Calculates the total calories burned by all exercises.
     * @return The total calories burned.
     */
    public double calculateTotalCalories() {
        return exercises.stream()
                .mapToDouble(e -> e.getCalories() * e.getRepetitions())
                .sum();
    }

    /**
     * Calculates the average number of repetitions across all exercises.
     * @return The average number of repetitions.
     */
    public double averageRepetitions() {
        if (exercises.isEmpty()) {
            return 0.0;
        }
        return exercises.stream()
                .mapToInt(Exercise::getRepetitions)
                .average()
                .orElse(0.0);
    }

    /**
     * Calculates the total distance covered across all running activities.
     * @return The total distance covered.
     */
    public double totalDistance() {
        return runningActivities.stream()
                .mapToDouble(RunningActivity::getDistance)
                .sum();
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed.
     */
    public double averageSpeed() {
        if (runningActivities.isEmpty()) {
            return 0.0;
        }
        return runningActivities.stream()
                .mapToDouble(RunningActivity::getSpeed)
                .average()
                .orElse(0.0);
    }

    // Getters and Setters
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

    public List<RunningActivity> getRunningActivities() {
        return runningActivities;
    }

    public void setRunningActivities(List<RunningActivity> runningActivities) {
        this.runningActivities = runningActivities;
    }
}

 class Exercise {
    private String name;
    private double calories;
    private int repetitions;

public Exercise() {
    }
    public Exercise(String name, double calories) {
        this.name = name;
        this.calories = calories;
        this.repetitions = 1; // Default repetitions
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

 class Diet {
    private String name;
    private String description;
    private Calendar date;

public Diet() {
    }
    public Diet(String name, String description, Calendar date) {
        this.name = name;
        this.description = description;
        this.date = date;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Calendar getDate() {
        return date;
    }

    public void setDate(Calendar date) {
        this.date = date;
    }
}

 class RunningActivity {
    private Calendar date;
    private double speed;
    private double distance;
    private int duration;
    private double caloriesBurned;

public RunningActivity() {
    }
    public RunningActivity(Calendar date, double speed, double distance, int duration, double caloriesBurned) {
        this.date = date;
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
    }

    // Getters and Setters
    public Calendar getDate() {
        return date;
    }

    public void setDate(Calendar date) {
        this.date = date;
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
}
/*=== COMPILE LOG ===
2025-06-30 01:47:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

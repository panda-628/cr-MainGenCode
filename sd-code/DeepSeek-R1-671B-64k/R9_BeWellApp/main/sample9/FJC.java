import java.util.*;

/**
 * Represents the Bewell application for fitness and diet tracking.
 * Manages calendar days, exercise activities, running activities, and diets.
 */
 class BewellApp {
    private Map<String, Day> calendar = new HashMap<>();

    /**
     * Gets or creates a Day object for the specified date.
     * @param date Date in yyyy-MM-dd format
     * @return Day object for the date
     */
public BewellApp() {
    }
    private Day getDay(String date) {
        calendar.putIfAbsent(date, new Day(date));
        return calendar.get(date);
    }

    /**
     * Adds a new running activity on the specified date.
     * @param date Date in yyyy-MM-dd format
     * @param runningSpeed Running speed (must be >= 0)
     * @param distance Distance covered (must be >= 0)
     * @param duration Duration in seconds (must be >= 3)
     * @param caloriesBurned Calories burned (must be >= 0)
     * @return true if activity added successfully, false if inputs invalid
     */
    public boolean addRunningActivity(String date, double runningSpeed, double distance, double duration, double caloriesBurned) {
        if (runningSpeed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity(runningSpeed, distance, duration, caloriesBurned);
        getDay(date).getRunningActivities().add(activity);
        return true;
    }

    /**
     * Adds a planned diet to the specified date.
     * @param date Date in yyyy-MM-dd format
     * @param diet Diet object to add
     * @return true if diet added successfully, false if date already has a diet
     */
    public boolean addDiet(String date, Diet diet) {
        Day day = getDay(date);
        if (day.getDiet() != null) {
            return false;
        }
        day.setDiet(diet);
        return true;
    }

    /**
     * Calculates total calories burned across all activities.
     * For exercises: caloriesPerSet * repetitions
     * For running: caloriesBurned (already total)
     * @return Total calories burned, or 0 if no running activities exist
     */
    public double calculateTotalCaloriesBurned() {
        boolean hasRunningActivity = false;
        double totalCalories = 0.0;

        for (Day day : calendar.values()) {
            for (ExerciseActivity exercise : day.getExerciseActivities()) {
                totalCalories += exercise.getCaloriesPerSet() * exercise.getRepetitions();
            }
            for (RunningActivity run : day.getRunningActivities()) {
                hasRunningActivity = true;
                totalCalories += run.getCaloriesBurned();
            }
        }

        return hasRunningActivity ? totalCalories : 0;
    }

    /**
     * Computes average repetitions across all exercises.
     * @return Average repetitions (rounded to 1 decimal), or 0.0 if no exercises exist
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int exerciseCount = 0;

        for (Day day : calendar.values()) {
            for (ExerciseActivity exercise : day.getExerciseActivities()) {
                totalRepetitions += exercise.getRepetitions();
                exerciseCount++;
            }
        }

        if (exerciseCount == 0) {
            return 0.0;
        }
        double average = (double) totalRepetitions / exerciseCount;
        return Math.round(average * 10) / 10.0;
    }

    /**
     * Sums distance covered across all running activities.
     * Each activity's distance multiplied by its repetitions.
     * @return Total distance covered, or 0.0 if no running activities
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;

        for (Day day : calendar.values()) {
            for (RunningActivity run : day.getRunningActivities()) {
                totalDistance += run.getDistance() * run.getRepetitions();
            }
        }

        return totalDistance;
    }

    /**
     * Calculates average running speed across all running activities.
     * @return Average speed (rounded to 1 decimal), or 0.0 if no running activities
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int activityCount = 0;

        for (Day day : calendar.values()) {
            for (RunningActivity run : day.getRunningActivities()) {
                totalSpeed += run.getRunningSpeed();
                activityCount++;
            }
        }

        if (activityCount == 0) {
            return 0.0;
        }
        double average = totalSpeed / activityCount;
        return Math.round(average * 10) / 10.0;
    }

    // Getters and setters
    public Map<String, Day> getCalendar() {
        return calendar;
    }

    public void setCalendar(Map<String, Day> calendar) {
        this.calendar = calendar;
    }
}

/**
 * Represents a single day in the calendar with associated activities and diet.
 */
class Day {
    private String date;
    private List<ExerciseActivity> exerciseActivities = new ArrayList<>();
    private List<RunningActivity> runningActivities = new ArrayList<>();
    private Diet diet;

public Day() {
    }
    public Day(String date) {
        this.date = date;
    }

    // Getters and setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<ExerciseActivity> getExerciseActivities() {
        return exerciseActivities;
    }

    public void setExerciseActivities(List<ExerciseActivity> exerciseActivities) {
        this.exerciseActivities = exerciseActivities;
    }

    public List<RunningActivity> getRunningActivities() {
        return runningActivities;
    }

    public void setRunningActivities(List<RunningActivity> runningActivities) {
        this.runningActivities = runningActivities;
    }

    public Diet getDiet() {
        return diet;
    }

    public void setDiet(Diet diet) {
        this.diet = diet;
    }
}

/**
 * Represents an exercise activity with repetitions.
 */
class ExerciseActivity {
    private int repetitions;
    private double caloriesPerSet;

public ExerciseActivity() {
    }
    public ExerciseActivity(int repetitions, double caloriesPerSet) {
        this.repetitions = repetitions;
        this.caloriesPerSet = caloriesPerSet;
    }

    // Getters and setters
    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    public double getCaloriesPerSet() {
        return caloriesPerSet;
    }

    public void setCaloriesPerSet(double caloriesPerSet) {
        this.caloriesPerSet = caloriesPerSet;
    }
}

/**
 * Represents a running activity with metrics.
 */
class RunningActivity {
    private double runningSpeed;
    private double distance;
    private double duration;
    private double caloriesBurned;
    private int repetitions = 1; // Always 1 per requirements

public RunningActivity() {
    }
    public RunningActivity(double runningSpeed, double distance, double duration, double caloriesBurned) {
        this.runningSpeed = runningSpeed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
    }

    // Getters and setters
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

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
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
 * Represents a diet plan (minimal implementation for requirements).
 */
class Diet {
    // Placeholder for diet details
    // Can be expanded with meal plans, nutrients, etc.
public Diet() {
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:09:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

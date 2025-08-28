import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents an exercise with calories burned per repetition and the number of repetitions.
 */
abstract class Exercise {
    private double caloriesPerRepetition;
    private int repetitions;

    /**
     * Constructs an Exercise with the specified calories per repetition and repetitions.
     * @param caloriesPerRepetition The calories burned per repetition.
     * @param repetitions The number of times the exercise is performed.
     */
public Exercise() {
    }
    public Exercise(double caloriesPerRepetition, int repetitions) {
        this.caloriesPerRepetition = caloriesPerRepetition;
        this.repetitions = repetitions;
    }

    /**
     * Gets the calories burned per repetition.
     * @return The calories burned per repetition.
     */
    public double getCaloriesPerRepetition() {
        return caloriesPerRepetition;
    }

    /**
     * Sets the calories burned per repetition.
     * @param caloriesPerRepetition The new calories per repetition.
     */
    public void setCaloriesPerRepetition(double caloriesPerRepetition) {
        this.caloriesPerRepetition = caloriesPerRepetition;
    }

    /**
     * Gets the number of repetitions.
     * @return The number of repetitions.
     */
    public int getRepetitions() {
        return repetitions;
    }

    /**
     * Sets the number of repetitions.
     * @param repetitions The new number of repetitions.
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    /**
     * Calculates the total calories burned for this exercise.
     * @return The total calories burned.
     */
    public double calculateTotalCalories() {
        return this.caloriesPerRepetition * this.repetitions;
    }
}

/**
 * Represents a running activity with additional details such as speed, distance, and duration.
 */
class RunningActivity extends Exercise {
    private Date date;
    private double speed;
    private double distance;
    private int duration;

    /**
     * Constructs a RunningActivity with the specified parameters.
     * @param date The date of the activity.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The time taken in seconds.
     * @param caloriesBurned The total calories burned for this activity.
     * @param repetitions The number of times this activity is performed.
     */
public RunningActivity() {
    }
    public RunningActivity(Date date, double speed, double distance, int duration, double caloriesBurned, int repetitions) {
        super(caloriesBurned / repetitions, repetitions);
        this.date = date;
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
    }

    /**
     * Gets the date of the running activity.
     * @return The date of the activity.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Sets the date of the running activity.
     * @param date The new date.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Gets the running speed in km/h.
     * @return The running speed.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Sets the running speed.
     * @param speed The new speed.
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     * Gets the distance covered in km.
     * @return The distance covered.
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Sets the distance covered.
     * @param distance The new distance.
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }

    /**
     * Gets the duration in seconds.
     * @return The duration.
     */
    public int getDuration() {
        return duration;
    }

    /**
     * Sets the duration.
     * @param duration The new duration.
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }
}

/**
 * Represents a planned diet with a date, name, and description.
 */
class Diet {
    private Date date;
    private String name;
    private String description;

    /**
     * Constructs a Diet with the specified parameters.
     * @param date The date of the diet.
     * @param name The name of the diet.
     * @param description The description of the diet.
     */
public Diet() {
    }
    public Diet(Date date, String name, String description) {
        this.date = date;
        this.name = name;
        this.description = description;
    }

    /**
     * Gets the date of the diet.
     * @return The date.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Sets the date of the diet.
     * @param date The new date.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Gets the name of the diet.
     * @return The name.
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name of the diet.
     * @param name The new name.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the description of the diet.
     * @return The description.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the description of the diet.
     * @param description The new description.
     */
    public void setDescription(String description) {
        this.description = description;
    }
}

/**
 * Manages the data and operations for the Bewell app, including exercises, running activities, and diets.
 */
 class BewellManager {
    private List<Exercise> exercises;
    private List<RunningActivity> runningActivities;
    private Map<Date, Diet> plannedDiets;

    /**
     * Constructs a BewellManager with empty lists and maps.
     */
    public BewellManager() {
        exercises = new ArrayList<>();
        runningActivities = new ArrayList<>();
        plannedDiets = new HashMap<>();
    }

    /**
     * Adds a new running activity for the specified date.
     * @param date The date of the activity.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The time taken in seconds.
     * @param caloriesBurned The total calories burned for this activity.
     * @return True if the activity was added successfully, false if any input is invalid.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int duration, double caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }

        int repetitions = 1;
        RunningActivity activity = new RunningActivity(date, speed, distance, duration, caloriesBurned, repetitions);
        exercises.add(activity);
        runningActivities.add(activity);
        return true;
    }

    /**
     * Adds a planned diet for the specified date.
     * @param date The date of the diet.
     * @param diet The diet to be added.
     * @return True if the diet was added successfully, false if a diet already exists for this date.
     */
    public boolean addPlannedDiet(Date date, Diet diet) {
        if (plannedDiets.containsKey(date)) {
            return false;
        }
        plannedDiets.put(date, diet);
        return true;
    }

    /**
     * Calculates the total calories burned across all recorded exercises.
     * @return The total calories burned.
     */
    public double calculateTotalCaloriesBurned() {
        double total = 0.0;
        for (Exercise exercise : exercises) {
            total += exercise.calculateTotalCalories();
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions, rounded to one decimal place. Returns 0.0 if there are no exercises.
     */
    public double computeAverageRepetitions() {
        if (exercises.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (Exercise exercise : exercises) {
            sum += exercise.getRepetitions();
        }
        double average = sum / exercises.size();
        return Math.round(average * 10) / 10.0;
    }

    /**
     * Sums the distance covered across all running activities, considering repetitions.
     * @return The total distance covered in km. Returns 0.0 if there are no running activities.
     */
    public double sumDistanceCovered() {
        double sum = 0.0;
        for (RunningActivity activity : runningActivities) {
            sum += activity.getDistance() * activity.getRepetitions();
        }
        return sum;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average speed in km/h, rounded to one decimal place. Returns 0.0 if there are no running activities.
     */
    public double calculateAverageRunningSpeed() {
        if (runningActivities.isEmpty()) {
            return 0.0;
        }
        double sum = 0.0;
        for (RunningActivity activity : runningActivities) {
            sum += activity.getSpeed();
        }
        double average = sum / runningActivities.size();
        return Math.round(average * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:25:18
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

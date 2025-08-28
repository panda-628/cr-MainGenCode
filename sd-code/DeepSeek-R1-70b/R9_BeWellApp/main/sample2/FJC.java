import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Represents the Bewell application which manages exercises and diets.
 */
class BewellApp {
    private List<Exercise> exercises;
    private List<PlannedDiet> plannedDiets;

    public BewellApp() {
        this.exercises = new ArrayList<>();
        this.plannedDiets = new ArrayList<>();
    }

    /**
     * Adds a new running activity for the specified date.
     * @param date The date of the activity.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The duration in seconds.
     * @param calories The calories burned.
     * @return True if the activity was added successfully, false if any input is invalid.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int duration, double calories) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        Exercise exercise = new Exercise();
        exercise.setDate(date);
        exercise.setSpeed(speed);
        exercise.setDistance(distance);
        exercise.setDuration(duration);
        exercise.setCalories(calories);
        exercise.setRepetitions(1);
        exercise.setRunning(true);
        exercises.add(exercise);
        return true;
    }

    /**
     * Adds a planned diet for the specified date.
     * @param date The date for the diet plan.
     * @param diet The diet description.
     * @return True if the diet was added successfully, false if a diet already exists for the date.
     */
    public boolean addPlannedDiet(Date date, String diet) {
        for (PlannedDiet pd : plannedDiets) {
            if (pd.getDate().equals(date)) {
                return false;
            }
        }
        PlannedDiet pd = new PlannedDiet();
        pd.setDate(date);
        pd.setDiet(diet);
        plannedDiets.add(pd);
        return true;
    }

    /**
     * Calculates the total calories burned across all exercises.
     * @return The total calories burned.
     */
    public double calculateTotalCaloriesBurned() {
        double total = 0.0;
        for (Exercise exercise : exercises) {
            total += exercise.getCalories() * exercise.getRepetitions();
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average repetitions rounded to one decimal place. Returns 0.0 if no exercises exist.
     */
    public double computeAverageRepetitions() {
        if (exercises.isEmpty()) {
            return 0.0;
        }
        double totalReps = 0.0;
        for (Exercise exercise : exercises) {
            totalReps += exercise.getRepetitions();
        }
        double average = totalReps / exercises.size();
        return Math.round(average * 10) / 10.0;
    }

    /**
     * Sums the total distance covered across all running activities.
     * @return The total distance in kilometers. Returns 0.0 if there are no running activities.
     */
    public double sumTotalDistance() {
        double total = 0.0;
        for (Exercise exercise : exercises) {
            if (exercise.isRunning()) {
                total += exercise.getDistance() * exercise.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average speed in km/h, rounded to one decimal place. Returns 0.0 if there are no running activities.
     */
    public double calculateAverageRunningSpeed() {
        List<Exercise> runningExercises = new ArrayList<>();
        for (Exercise exercise : exercises) {
            if (exercise.isRunning()) {
                runningExercises.add(exercise);
            }
        }
        if (runningExercises.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = 0.0;
        for (Exercise exercise : runningExercises) {
            totalSpeed += exercise.getSpeed();
        }
        double average = totalSpeed / runningExercises.size();
        return Math.round(average * 10) / 10.0;
    }
}

/**
 * Represents an exercise with common attributes.
 */
class Exercise {
    private Date date;
    private double calories;
    private int repetitions;
    private boolean isRunning;
    private double speed;
    private double distance;
    private int duration;

    // Getters and Setters
public Exercise() {
    }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public double getCalories() { return calories; }
    public void setCalories(double calories) { this.calories = calories; }

    public int getRepetitions() { return repetitions; }
    public void setRepetitions(int repetitions) { this.repetitions = repetitions; }

    public boolean isRunning() { return isRunning; }
    public void setRunning(boolean running) { isRunning = running; }

    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }

    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
}

/**
 * Represents a planned diet for a specific date.
 */
class PlannedDiet {
    private Date date;
    private String diet;

    // Getters and Setters
public PlannedDiet() {
    }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getDiet() { return diet; }
    public void setDiet(String diet) { this.diet = diet; }
}
/*=== COMPILE LOG ===
2025-06-29 22:20:56
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

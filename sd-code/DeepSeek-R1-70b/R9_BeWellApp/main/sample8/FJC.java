import java.util.ArrayList;
import java.util.List;

/**
 * Represents an exercise with basic properties.
 */
class Exercise {
    private String name;
    private double calories;
    private int repetitions;
    private String date;

public Exercise() {
    }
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

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}

/**
 * Represents a running activity extending Exercise with additional running-specific properties.
 */
class RunningActivity extends Exercise {
    private double speed;
    private double distance;
    private int duration;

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
}

/**
 * Represents a planned diet with name and date.
 */
class PlannedDiet {
    private String name;
    private String date;

public PlannedDiet() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}

/**
 * Represents a User with lists of exercises and planned diets.
 */
 class User {
    private List<Exercise> exercises;
    private List<PlannedDiet> plannedDiets;

    public User() {
        this.exercises = new ArrayList<>();
        this.plannedDiets = new ArrayList<>();
    }

    /**
     * Adds a new running activity to the user's exercise list.
     * @param speed The speed of the run in km/h.
     * @param distance The distance covered in km.
     * @param duration The time taken in seconds.
     * @param calories The calories burned.
     * @param date The date in yyyy-MM-dd format.
     * @return True if the activity was added successfully, false if any input is invalid.
     */
    public boolean addRunningActivity(double speed, double distance, int duration, double calories, String date) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity();
        activity.setName("Running");
        activity.setCalories(calories);
        activity.setRepetitions(1);
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setDuration(duration);
        activity.setDate(date);
        this.exercises.add(activity);
        return true;
    }

    /**
     * Adds a planned diet to the user's diet list for a specific date.
     * @param dietName The name of the diet.
     * @param date The date in yyyy-MM-dd format.
     * @return True if the diet was added successfully, false if a diet already exists for this date.
     */
    public boolean addPlannedDiet(String dietName, String date) {
        for (PlannedDiet diet : plannedDiets) {
            if (diet.getDate().equals(date)) {
                return false;
            }
        }
        PlannedDiet newDiet = new PlannedDiet();
        newDiet.setName(dietName);
        newDiet.setDate(date);
        this.plannedDiets.add(newDiet);
        return true;
    }

    /**
     * Calculates the total calories burned from all exercises.
     * @return The total calories burned.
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
     * @return The average repetitions, rounded to one decimal place.
     */
    public double averageRepetitions() {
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
     * Sums the total distance covered across all running activities, considering repetitions.
     * @return The total distance in kilometers.
     */
    public double totalDistance() {
        double total = 0.0;
        for (Exercise exercise : exercises) {
            if (exercise instanceof RunningActivity) {
                RunningActivity running = (RunningActivity) exercise;
                total += running.getDistance() * exercise.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Computes the average running speed across all running activities.
     * @return The average speed in km/h, rounded to one decimal place.
     */
    public double averageRunningSpeed() {
        if (exercises.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = 0.0;
        int count = 0;
        for (Exercise exercise : exercises) {
            if (exercise instanceof RunningActivity) {
                totalSpeed += ((RunningActivity) exercise).getSpeed();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double average = totalSpeed / count;
        return Math.round(average * 10) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:19:54
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

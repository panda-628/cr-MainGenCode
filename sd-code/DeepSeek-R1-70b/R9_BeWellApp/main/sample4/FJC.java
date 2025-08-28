import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * This class represents a general exercise with common attributes.
 */
abstract class Exercise {
    private String id;
    private String date;
    private double caloriesBurned;
    private int repetitions;

public Exercise() {
        this.id = UUID.randomUUID().toString();
    }
    public Exercise(String date, double caloriesBurned, int repetitions) {
        this.id = UUID.randomUUID().toString();
        this.date = date;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = repetitions;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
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
 * This class represents a running activity, extending Exercise with additional attributes.
 */
class RunningActivity extends Exercise {
    private double speed;
    private double distance;
    private int duration;

public RunningActivity() {
    }
    public RunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        super(date, caloriesBurned, 1);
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

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}

/**
 * This class represents a planned diet for a specific date.
 */
class Diet {
    private String date;
    private String description;

public Diet() {
    }
    public Diet(String date, String description) {
        this.date = date;
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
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
 * This class manages the Bewell application's data and provides methods to perform calculations.
 */
 class BewellManager {
    private List<Exercise> exercises;
    private Map<String, Diet> diets;

    public BewellManager() {
        exercises = new ArrayList<>();
        diets = new HashMap<>();
    }

    /**
     * Adds a new running activity for the specified date.
     * 
     * @param date The date in yyyy-MM-dd format.
     * @param speed The running speed in km/h.
     * @param distance The distance covered in km.
     * @param duration The time taken in seconds.
     * @param caloriesBurned The calories burned during the activity.
     * @return true if the activity was added successfully, false if any input is invalid.
     */
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity(date, speed, distance, duration, caloriesBurned);
        exercises.add(activity);
        return true;
    }

    /**
     * Adds a new planned diet for the specified date.
     * 
     * @param date The date in yyyy-MM-dd format.
     * @param description The diet description.
     * @return true if the diet was added successfully, false if a diet for this date already exists.
     */
    public boolean addPlannedDiet(String date, String description) {
        if (diets.containsKey(date)) {
            return false;
        }
        Diet diet = new Diet(date, description);
        diets.put(date, diet);
        return true;
    }

    /**
     * Calculates the total calories burned across all exercises.
     * 
     * @return The total calories burned, considering each exercise's calories multiplied by its repetitions. Returns 0.0 if there are no exercises.
     */
    public double calculateTotalCaloriesBurned() {
        double total = 0.0;
        for (Exercise exercise : exercises) {
            total += exercise.getCaloriesBurned() * exercise.getRepetitions();
        }
        return total;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * 
     * @return The average number of repetitions, rounded to one decimal place. Returns 0.0 if no exercises exist.
     */
    public double computeAverageRepetitions() {
        if (exercises.isEmpty()) {
            return 0.0;
        }
        double totalRepetitions = 0.0;
        for (Exercise exercise : exercises) {
            totalRepetitions += exercise.getRepetitions();
        }
        double average = totalRepetitions / exercises.size();
        return Math.round(average * 10.0) / 10.0;
    }

    /**
     * Sums the total distance covered across all running activities, considering repetitions.
     * 
     * @return The total distance covered in km. Returns 0.0 if there are no running activities.
     */
    public double sumTotalDistance() {
        double total = 0.0;
        for (Exercise exercise : exercises) {
            if (exercise instanceof RunningActivity) {
                RunningActivity ra = (RunningActivity) exercise;
                total += ra.getDistance() * exercise.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Calculates the average running speed across all running activities.
     * 
     * @return The average running speed in km/h, rounded to one decimal place. Returns 0.0 if there are no running activities.
     */
    public double calculateAverageRunningSpeed() {
        if (exercises.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = 0.0;
        int count = 0;
        for (Exercise exercise : exercises) {
            if (exercise instanceof RunningActivity) {
                RunningActivity ra = (RunningActivity) exercise;
                totalSpeed += ra.getSpeed();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double average = totalSpeed / count;
        return Math.round(average * 10.0) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-06-29 22:18:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

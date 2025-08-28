import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a running activity for a specific date.
 */
class RunningActivity {
    private LocalDate date;
    private double runningSpeed; // in km/h
    private double distance; // in km
    private int duration; // in seconds
    private double caloriesBurned; // calories
    private int repetitions;

public RunningActivity() {
    }
    public RunningActivity(LocalDate date, double runningSpeed, double distance, int duration, double caloriesBurned) {
        this.date = date;
        this.runningSpeed = runningSpeed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1; // default
    }

    // Getters and setters omitted for brevity

    public LocalDate getDate() {
        return date;
    }

    public double getCaloriesBurned() {
        return caloriesBurned * repetitions;
    }

    public double getDistance() {
        return distance * repetitions;
    }

    public double getRunningSpeed() {
        return runningSpeed;
    }

    public int getDuration() {
        return duration;
    }
}

/**
 * Represents a diet plan for a specific date.
 */
class DietPlan {
    private LocalDate date;
    private String dietDescription;

public DietPlan() {
    }
    public DietPlan(LocalDate date, String dietDescription) {
        this.date = date;
        this.dietDescription = dietDescription;
    }

    // Getters and setters omitted for brevity

    public LocalDate getDate() {
        return date;
    }

    public String getDietDescription() {
        return dietDescription;
    }
}

/**
 * Manages the running activities and diet plans for the user.
 */
class BewellApp {
    private Map<LocalDate, List<RunningActivity>> runningActivities;
    private Map<LocalDate, DietPlan> dietPlans;

    public BewellApp() {
        this.runningActivities = new HashMap<>();
        this.dietPlans = new HashMap<>();
    }

    /**
     * Adds a new running activity on a specified date.
     * @param date The date of the running activity.
     * @param runningSpeed The speed of running in km/h.
     * @param distance The distance covered in km.
     * @param duration The duration of the running in seconds.
     * @param caloriesBurned The calories burned during the running.
     * @return true if the activity is recorded successfully; false otherwise.
     */
    public boolean addRunningActivity(LocalDate date, double runningSpeed, double distance, int duration, double caloriesBurned) {
        if (runningSpeed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity(date, runningSpeed, distance, duration, caloriesBurned);
        runningActivities.computeIfAbsent(date, k -> new ArrayList<>()).add(activity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date for the diet plan.
     * @param dietDescription The description of the diet.
     * @return true if the diet is added successfully; false if a diet is already scheduled for that date.
     */
    public boolean addDietPlan(LocalDate date, String dietDescription) {
        if (dietPlans.containsKey(date)) {
            return false;
        }
        DietPlan dietPlan = new DietPlan(date, dietDescription);
        dietPlans.put(date, dietPlan);
        return true;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned; returns 0 if no running activities exist.
     */
    public double calculateTotalCaloriesBurned() {
        return runningActivities.values().stream()
                .flatMap(List::stream)
                .mapToDouble(RunningActivity::getCaloriesBurned)
                .sum();
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions; returns 0.0 if no exercises exist.
     */
    public double computeAverageRepetitions() {
        return runningActivities.values().stream()
                .flatMap(List::stream)
                .mapToDouble(activity -> activity.repetitions)
                .average()
                .orElse(0.0);
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance covered; returns 0.0 if no running activities exist.
     */
    public double sumTotalDistance() {
        return runningActivities.values().stream()
                .flatMap(List::stream)
                .mapToDouble(RunningActivity::getDistance)
                .sum();
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed; returns 0.0 if no running activities exist.
     */
    public double calculateAverageRunningSpeed() {
        return runningActivities.values().stream()
                .flatMap(List::stream)
                .mapToDouble(RunningActivity::getRunningSpeed)
                .average()
                .orElse(0.0);
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:17:29
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250630_081711_gpt-4o-mini\R9_BeWellApp_sample8\src\FJC.java:136: 错误: repetitions 在 RunningActivity 中是 private 访问控制
                .mapToDouble(activity -> activity.repetitions)
                                                 ^
1 个错误
=== END COMPILE LOG ===*/

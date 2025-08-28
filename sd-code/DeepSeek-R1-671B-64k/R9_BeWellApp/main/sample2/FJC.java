import java.util.*;

/**
 * Represents a generic exercise with calories and repetitions.
 */
public abstract class Exercise {
    private String date;
    private double calories;
    private int repetitions;

public Exercise() {
    }
    public Exercise(String date, double calories, int repetitions) {
        this.date = date;
        this.calories = calories;
        this.repetitions = repetitions;
    }

    // Getters and setters
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public double getCalories() { return calories; }
    public void setCalories(double calories) { this.calories = calories; }
    public int getRepetitions() { return repetitions; }
    public void setRepetitions(int repetitions) { this.repetitions = repetitions; }
}

/**
 * Represents a running activity with distance, duration, and speed.
 */
 class RunningActivity extends Exercise {
    private double speed;
    private double distance;
    private int duration;

public RunningActivity() {
    }
    public RunningActivity(String date, double speed, double distance, int duration, double calories) {
        super(date, calories, 1); // Default repetitions = 1
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
    }

    // Getters and setters
    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }
    public double getDistance() { return distance; }
    public void setDistance(double distance) { this.distance = distance; }
    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }
}

/**
 * Represents a diet plan (details to be implemented later).
 */
 class Diet {
    // Diet properties will be added in future iterations
public Diet() {
    }
}

/**
 * Represents a day's log containing exercises and diet.
 */
 class DayLog {
    private String date;
    private List<Exercise> exercises = new ArrayList<>();
    private Diet diet;

public DayLog() {
    }
    public DayLog(String date) {
        this.date = date;
    }

    // Getters and setters
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public List<Exercise> getExercises() { return exercises; }
    public void setExercises(List<Exercise> exercises) { this.exercises = exercises; }
    public Diet getDiet() { return diet; }
    public void setDiet(Diet diet) { this.diet = diet; }

    public void addExercise(Exercise exercise) {
        exercises.add(exercise);
    }
}

/**
 * Main application class for Bewell fitness tracking.
 */
 class BewellApp {
    private Map<String, DayLog> dayLogs = new HashMap<>();

    /**
     * Adds a new running activity on the specified date.
     * Validates inputs: speed ≥ 0, distance ≥ 0, duration ≥ 3, calories ≥ 0.
     * 
     * @param date The activity date (yyyy-MM-dd)
     * @param speed Running speed in km/h
     * @param distance Distance covered in km
     * @param duration Duration in seconds
     * @param calories Calories burned
     * @return true if successful, false if validation fails
     */
public BewellApp() {
    }
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double calories) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        DayLog day = dayLogs.computeIfAbsent(date, k -> new DayLog(date));
        day.addExercise(new RunningActivity(date, speed, distance, duration, calories));
        return true;
    }

    /**
     * Adds a planned diet to the specified date.
     * Only one diet allowed per day.
     * 
     * @param date The target date (yyyy-MM-dd)
     * @param diet Diet plan to add
     * @return true if added successfully, false if diet already exists for date
     */
    public boolean addDiet(String date, Diet diet) {
        DayLog day = dayLogs.computeIfAbsent(date, k -> new DayLog(date));
        if (day.getDiet() != null) {
            return false;
        }
        day.setDiet(diet);
        return true;
    }

    /**
     * Calculates total calories burned from all exercises.
     * Formula: For each exercise, calories * repetitions.
     * Returns 0 if no running activities exist.
     * 
     * @return Total calories burned
     */
    public double calculateTotalCaloriesBurned() {
        double total = 0;
        boolean hasRunningActivity = false;
        
        for (DayLog day : dayLogs.values()) {
            for (Exercise exercise : day.getExercises()) {
                if (exercise instanceof RunningActivity) {
                    hasRunningActivity = true;
                }
                total += exercise.getCalories() * exercise.getRepetitions();
            }
        }
        return hasRunningActivity ? total : 0;
    }

    /**
     * Computes average repetitions across all exercises.
     * 
     * @return Average repetitions (rounded to 1 decimal), 0.0 if no exercises
     */
    public double averageRepetitions() {
        int totalRepetitions = 0;
        int exerciseCount = 0;
        
        for (DayLog day : dayLogs.values()) {
            for (Exercise exercise : day.getExercises()) {
                totalRepetitions += exercise.getRepetitions();
                exerciseCount++;
            }
        }
        
        if (exerciseCount == 0) return 0.0;
        double average = (double) totalRepetitions / exerciseCount;
        return Math.round(average * 10) / 10.0;
    }

    /**
     * Sums distance covered in all running activities.
     * Formula: For each activity, distance * repetitions.
     * 
     * @return Total distance (rounded to 1 decimal), 0.0 if no running activities
     */
    public double totalDistanceCovered() {
        double total = 0.0;
        
        for (DayLog day : dayLogs.values()) {
            for (Exercise exercise : day.getExercises()) {
                if (exercise instanceof RunningActivity) {
                    RunningActivity ra = (RunningActivity) exercise;
                    total += ra.getDistance() * ra.getRepetitions();
                }
            }
        }
        return Math.round(total * 10) / 10.0;
    }

    /**
     * Calculates average running speed across all activities.
     * 
     * @return Average speed (rounded to 1 decimal), 0.0 if no running activities
     */
    public double averageRunningSpeed() {
        double totalSpeed = 0.0;
        int activityCount = 0;
        
        for (DayLog day : dayLogs.values()) {
            for (Exercise exercise : day.getExercises()) {
                if (exercise instanceof RunningActivity) {
                    RunningActivity ra = (RunningActivity) exercise;
                    totalSpeed += ra.getSpeed();
                    activityCount++;
                }
            }
        }
        
        if (activityCount == 0) return 0.0;
        double average = totalSpeed / activityCount;
        return Math.round(average * 10) / 10.0;
    }

    // Getter for dayLogs (required for testing)
    public Map<String, DayLog> getDayLogs() {
        return dayLogs;
    }
}
/*=== COMPILE LOG ===
2025-07-01 19:44:39
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250701_184702_DMXAPI-HuoShan-DeepSeek-R1-671B-64k\R9_BeWellApp_sample2\src\FJC.java:6: 错误: 类 Exercise 是公共的, 应在名为 Exercise.java 的文件中声明
public abstract class Exercise {
                ^
1 个错误
=== END COMPILE LOG ===*/
public Exercise() {
}

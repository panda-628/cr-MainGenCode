import java.util.*;

 class ActivityLog {
    private Map<String, DayLog> dayLogs = new HashMap<>();

    /**
     * Add a new running activity on the specified date.
     * Validates inputs: running speed ≥ 0, distance ≥ 0, duration ≥ 3s, calories burned ≥ 0.
     * 
     * @param date The date of the activity in yyyy-MM-dd format
     * @param speed Running speed in any consistent unit
     * @param distance Distance covered in any consistent unit
     * @param duration Duration in seconds
     * @param calories Calories burned during the activity
     * @return true if activity was successfully added, false for invalid inputs
     */
public ActivityLog() {
    }
    public boolean addRunningActivity(String date, double speed, double distance, double duration, double calories) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }

        DayLog dayLog = dayLogs.computeIfAbsent(date, k -> new DayLog(date));
        RunningActivity activity = new RunningActivity(speed, distance, duration, calories);
        dayLog.addExercise(activity);
        return true;
    }

    /**
     * Add a planned diet to the specified date. Only one diet per date is allowed.
     * 
     * @param date The date for the diet in yyyy-MM-dd format
     * @param diet The diet to be added
     * @return true if diet was added, false if a diet already exists for that date
     */
    public boolean addDiet(String date, Diet diet) {
        DayLog dayLog = dayLogs.get(date);
        if (dayLog == null) {
            dayLog = new DayLog(date);
            dayLogs.put(date, dayLog);
        }
        
        if (dayLog.getDiet() != null) {
            return false;
        }
        
        dayLog.setDiet(diet);
        return true;
    }

    /**
     * Calculate total calories burned from all exercises.
     * For each exercise, calories are multiplied by its repetitions.
     * 
     * @return Total calories burned, returns 0 if no exercises exist
     */
    public double calculateTotalCaloriesBurned() {
        double total = 0;
        for (DayLog dayLog : dayLogs.values()) {
            for (Exercise exercise : dayLog.getExercises()) {
                total += exercise.getCalories() * exercise.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Calculate average number of repetitions across all exercises.
     * 
     * @return Average repetitions rounded to one decimal place, 0.0 if no exercises
     */
    public double computeAverageRepetitions() {
        int count = 0;
        double totalReps = 0.0;
        
        for (DayLog dayLog : dayLogs.values()) {
            for (Exercise exercise : dayLog.getExercises()) {
                count++;
                totalReps += exercise.getRepetitions();
            }
        }
        
        if (count == 0) return 0.0;
        
        double avg = totalReps / count;
        return Math.round(avg * 10) / 10.0;
    }

    /**
     * Sum distance covered across all running activities.
     * Each activity's distance is multiplied by its repetitions.
     * 
     * @return Total distance covered, 0.0 if no running activities
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (DayLog dayLog : dayLogs.values()) {
            for (Exercise exercise : dayLog.getExercises()) {
                if (exercise instanceof RunningActivity) {
                    totalDistance += ((RunningActivity) exercise).getDistance() * exercise.getRepetitions();
                }
            }
        }
        return totalDistance;
    }

    /**
     * Calculate average running speed across all running activities.
     * 
     * @return Average speed rounded to one decimal place, 0.0 if no running activities
     */
    public double calculateAverageRunningSpeed() {
        int count = 0;
        double totalSpeed = 0.0;
        for (DayLog dayLog : dayLogs.values()) {
            for (Exercise exercise : dayLog.getExercises()) {
                if (exercise instanceof RunningActivity) {
                    count++;
                    totalSpeed += ((RunningActivity) exercise).getSpeed();
                }
            }
        }
        
        if (count == 0) return 0.0;
        
        double avg = totalSpeed / count;
        return Math.round(avg * 10) / 10.0;
    }

    // Getters and setters
    public Map<String, DayLog> getDayLogs() {
        return dayLogs;
    }

    public void setDayLogs(Map<String, DayLog> dayLogs) {
        this.dayLogs = dayLogs;
    }
}

class DayLog {
    private String date;
    private List<Exercise> exercises = new ArrayList<>();
    private Diet diet;

public DayLog() {
    }
    public DayLog(String date) {
        this.date = date;
    }

    public void addExercise(Exercise exercise) {
        exercises.add(exercise);
    }

    // Getters and setters
    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    public void setExercises(List<Exercise> exercises) {
        this.exercises = exercises;
    }

    public Diet getDiet() {
        return diet;
    }

    public void setDiet(Diet diet) {
        this.diet = diet;
    }
}

abstract class Exercise {
    private int repetitions;
    private double calories;

public Exercise() {
    }
    public Exercise(int repetitions, double calories) {
        this.repetitions = repetitions;
        this.calories = calories;
    }

    // Getters and setters
    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }
}

class RunningActivity extends Exercise {
    private double speed;
    private double distance;
    private double duration;

public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, double duration, double calories) {
        super(1, calories); // Default repetitions = 1
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
    }

    // Getters and setters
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

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }
}

class Diet {
    // Placeholder for diet information
    // Can be extended with specific diet details later
public Diet() {
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:02:35
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

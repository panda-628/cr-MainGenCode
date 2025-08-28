import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

 class User {
    private Calendar calendar = new Calendar();

    /**
     * Add a new running activity on the specified date.
     * Validates inputs: speed ≥ 0, distance ≥ 0, duration ≥ 3 seconds, calories ≥ 0.
     * 
     * @param date The date in "yyyy-MM-dd" format.
     * @param speed The running speed (must be ≥ 0).
     * @param distance The distance covered (must be ≥ 0).
     * @param duration The duration in seconds (must be ≥ 3).
     * @param calories The calories burned (must be ≥ 0).
     * @return true if the activity is added, false if inputs are invalid.
     */
public User() {
    }
    public boolean addRunningActivity(String date, double speed, double distance, double duration, double calories) {
        if (speed < 0 || distance < 0 || duration < 3 || calories < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity();
        activity.setSpeed(speed);
        activity.setDistance(distance);
        activity.setDuration(duration);
        activity.setCalories(calories);
        activity.setRepetitions(1); // Default to 1

        Day day = calendar.getDays().computeIfAbsent(date, k -> new Day(date));
        day.getRunningActivities().add(activity);
        return true;
    }

    /**
     * Add a planned diet to the specified date.
     * Only one diet per date is allowed.
     * 
     * @param date The date in "yyyy-MM-dd" format.
     * @param diet The diet to add.
     * @return true if the diet is added, false if a diet already exists for the date.
     */
    public boolean addDiet(String date, Diet diet) {
        Day day = calendar.getDays().computeIfAbsent(date, k -> new Day(date));
        if (day.getDiet() != null) {
            return false;
        }
        day.setDiet(diet);
        return true;
    }

    /**
     * Calculate total calories burned from all running activities.
     * For each activity, calories are multiplied by repetitions.
     * 
     * @return Total calories burned. Returns 0 if no running activities exist.
     */
    public double totalCaloriesBurned() {
        double total = 0;
        boolean found = false;
        for (Day day : calendar.getDays().values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                total += activity.getCalories() * activity.getRepetitions();
                found = true;
            }
        }
        return found ? total : 0;
    }

    /**
     * Compute the average number of repetitions across all exercises.
     * 
     * @return Average repetitions rounded to one decimal place. Returns 0.0 if no exercises exist.
     */
    public double averageRepetitions() {
        int totalRepetitions = 0;
        int count = 0;
        for (Day day : calendar.getDays().values()) {
            for (Exercise exercise : day.getExercises()) {
                totalRepetitions += exercise.getRepetitions();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double average = (double) totalRepetitions / count;
        return Math.round(average * 10) / 10.0;
    }

    /**
     * Sum the distance covered by all running activities.
     * For each activity, distance is multiplied by repetitions.
     * 
     * @return Total distance covered. Returns 0.0 if no running activities exist.
     */
    public double totalDistance() {
        double total = 0;
        boolean found = false;
        for (Day day : calendar.getDays().values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                total += activity.getDistance() * activity.getRepetitions();
                found = true;
            }
        }
        return found ? total : 0.0;
    }

    /**
     * Calculate the average running speed across all running activities.
     * 
     * @return Average speed rounded to one decimal place. Returns 0.0 if no running activities exist.
     */
    public double averageRunningSpeed() {
        double totalSpeed = 0;
        int count = 0;
        for (Day day : calendar.getDays().values()) {
            for (RunningActivity activity : day.getRunningActivities()) {
                totalSpeed += activity.getSpeed();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        double average = totalSpeed / count;
        return Math.round(average * 10) / 10.0;
    }

    // Getters and setters for calendar
    public Calendar getCalendar() {
        return calendar;
    }

    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }
}

class Calendar {
    private Map<String, Day> days = new HashMap<>();

public Calendar() {
    }
    public Map<String, Day> getDays() {
        return days;
    }

    public void setDays(Map<String, Day> days) {
        this.days = days;
    }
}

class Day {
    private String date;
    private List<Exercise> exercises = new ArrayList<>();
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

    public List<Exercise> getExercises() {
        return exercises;
    }

    public void setExercises(List<Exercise> exercises) {
        this.exercises = exercises;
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

class Exercise {
    private double caloriesPerRepetition;
    private int repetitions;

    // Getters and setters
public Exercise() {
    }
    public double getCaloriesPerRepetition() {
        return caloriesPerRepetition;
    }

    public void setCaloriesPerRepetition(double caloriesPerRepetition) {
        this.caloriesPerRepetition = caloriesPerRepetition;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

class RunningActivity {
    private double speed;
    private double distance;
    private double duration;
    private double calories;
    private int repetitions;

    // Getters and setters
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

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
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
    // Minimal implementation as no computational requirements are specified
public Diet() {
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:09:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

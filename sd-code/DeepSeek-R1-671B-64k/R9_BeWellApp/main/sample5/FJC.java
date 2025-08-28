import java.util.*;

/**
 * Represents a diet planned for a specific day.
 */
class Diet {
    // Diet details can be added as needed in the future
public Diet() {
    }
}

/**
 * Represents a non-running exercise with calories per repetition and repetitions.
 */
class Exercise {
    private double caloriesPerRepetition;
    private int repetitions;

    public Exercise() {}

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

/**
 * Represents a running activity with speed, distance, duration, calories burned, and repetitions.
 */
class RunningActivity {
    private double speed;
    private double distance;
    private int duration;
    private double caloriesBurned;
    private int repetitions;

    public RunningActivity() {}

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

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a day's plan including exercises, running activities, and diet.
 */
class DayPlan {
    private List<Exercise> exercises = new ArrayList<>();
    private List<RunningActivity> runningActivities = new ArrayList<>();
    private Diet diet;

public DayPlan() {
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

/**
 * Manages the calendar of day plans and implements the functional requirements.
 */
 class Calendar {
    private Map<String, DayPlan> dayPlans = new HashMap<>();

public Calendar() {
    }
    public Map<String, DayPlan> getDayPlans() {
        return dayPlans;
    }

    public void setDayPlans(Map<String, DayPlan> dayPlans) {
        this.dayPlans = dayPlans;
    }

    /**
     * Add a new running activity on a specified date.
     * The input is valid only if running speed >= 0, distance >= 0, duration >= 3 s, and calories burned >= 0.
     * If any value is invalid, the call returns false; otherwise, the activity is recorded with repetitions defaulting to 1 and the call returns true.
     * @param date The date in format yyyy-MM-dd
     * @param runningSpeed The speed of the running activity (must be >= 0)
     * @param distance The distance covered (must be >= 0)
     * @param duration The duration in seconds (must be >= 3)
     * @param caloriesBurned The calories burned (must be >= 0)
     * @return true if the running activity was added, false if any input is invalid.
     */
    public boolean addRunningActivity(String date, double runningSpeed, double distance, int duration, double caloriesBurned) {
        if (runningSpeed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }

        DayPlan dayPlan = dayPlans.computeIfAbsent(date, k -> new DayPlan());
        RunningActivity ra = new RunningActivity();
        ra.setSpeed(runningSpeed);
        ra.setDistance(distance);
        ra.setDuration(duration);
        ra.setCaloriesBurned(caloriesBurned);
        ra.setRepetitions(1);
        dayPlan.getRunningActivities().add(ra);
        return true;
    }

    /**
     * Add a planned diet on a specified date.
     * The app can have only one planned diet per date.
     * @param date The date in format yyyy-MM-dd
     * @param diet The diet to be added
     * @return true if the diet was added successfully, false if the date already has a diet.
     */
    public boolean addDiet(String date, Diet diet) {
        DayPlan dayPlan = dayPlans.computeIfAbsent(date, k -> new DayPlan());
        if (dayPlan.getDiet() != null) {
            return false;
        }
        dayPlan.setDiet(diet);
        return true;
    }

    /**
     * Calculate the total calories burned in the app.
     * For each exercise with repetitions, multiply its calories by its repetitions and add the result to the total.
     * For each running activity, multiply its calories burned by its repetitions and add to the total.
     * However, if there are no running activities in the entire calendar, return 0.
     * @return The total calories burned, or 0 if there are no running activities.
     */
    public double calculateTotalCaloriesBurned() {
        boolean runningActivityExists = dayPlans.values().stream()
            .anyMatch(dayPlan -> !dayPlan.getRunningActivities().isEmpty());
        
        if (!runningActivityExists) {
            return 0;
        }

        double total = 0;
        for (DayPlan dayPlan : dayPlans.values()) {
            for (Exercise e : dayPlan.getExercises()) {
                total += e.getCaloriesPerRepetition() * e.getRepetitions();
            }
            for (RunningActivity ra : dayPlan.getRunningActivities()) {
                total += ra.getCaloriesBurned() * ra.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Compute the average number of repetitions across all exercises (non-running), rounded to one decimal place.
     * @return The average repetitions, or 0.0 if no exercises exist.
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int count = 0;
        for (DayPlan dayPlan : dayPlans.values()) {
            for (Exercise e : dayPlan.getExercises()) {
                totalRepetitions += e.getRepetitions();
                count++;
            }
        }

        if (count == 0) {
            return 0.0;
        }

        double average = (double) totalRepetitions / count;
        return Math.round(average * 10.0) / 10.0;
    }

    /**
     * Sum the distance covered across all running activities, multiplying each activity’s distance by its repetitions.
     * @return The total distance covered, or 0.0 if there are no running activities.
     */
    public double sumDistanceCovered() {
        double total = 0;
        for (DayPlan dayPlan : dayPlans.values()) {
            for (RunningActivity ra : dayPlan.getRunningActivities()) {
                total += ra.getDistance() * ra.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Calculate the average running speed across all running activities, rounded to one decimal place.
     * The average is computed as the sum of (speed * repetitions) divided by the total repetitions of all running activities.
     * @return The average running speed, or 0.0 if there are no running activities.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0;
        int totalRepetitions = 0;
        for (DayPlan dayPlan : dayPlans.values()) {
            for (RunningActivity ra : dayPlan.getRunningActivities()) {
                totalSpeed += ra.getSpeed() * ra.getRepetitions();
                totalRepetitions += ra.getRepetitions();
            }
        }

        if (totalRepetitions == 0) {
            return 0.0;
        }

        double average = totalSpeed / totalRepetitions;
        return Math.round(average * 10.0) / 10.0;
    }
}

/**
 * Represents a user of the Bewell application with a calendar.
 */
class User {
    private Calendar calendar = new Calendar();

public User() {
    }
    public Calendar getCalendar() {
        return calendar;
    }

    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:10:04
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

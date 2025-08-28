import java.util.*;

/**
 * Base class for all fitness activities
 */
 class ActivityRecord {
    private int repetitions;
    private double caloriesPerRep;

public ActivityRecord() {
    }
    public ActivityRecord(int repetitions, double caloriesPerRep) {
        this.repetitions = repetitions;
        this.caloriesPerRep = caloriesPerRep;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    public double getCaloriesPerRep() {
        return caloriesPerRep;
    }

    public void setCaloriesPerRep(double caloriesPerRep) {
        this.caloriesPerRep = caloriesPerRep;
    }
}

/**
 * Represents non-running exercises
 */
 class Exercise extends ActivityRecord {
public Exercise() {
    }
    public Exercise(int repetitions, double caloriesPerRep) {
        super(repetitions, caloriesPerRep);
    }
}

/**
 * Tracks running-specific metrics
 */
 class RunningActivity extends ActivityRecord {
    private double distance;
    private double duration;
    private double speed;

public RunningActivity() {
    }
    public RunningActivity(double distance, double duration, double speed, double caloriesBurned) {
        super(1, caloriesBurned);
        this.distance = distance;
        this.duration = duration;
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

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }
}

/**
 * Represents daily diet plans
 */
 class Diet {
    private String details;

public Diet() {
    }
    public Diet(String details) {
        this.details = details;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }
}

/**
 * Manages daily activities and diet
 */
 class Day {
    private String date;
    private List<ActivityRecord> activities;
    private Diet diet;

public Day() {
        this.activities = new ArrayList<>();
    }
    public Day(String date) {
        this.date = date;
        this.activities = new ArrayList<>();
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public List<ActivityRecord> getActivities() {
        return activities;
    }

    public void setActivities(List<ActivityRecord> activities) {
        this.activities = activities;
    }

    public Diet getDiet() {
        return diet;
    }

    public boolean setDiet(Diet diet) {
        if (this.diet == null) {
            this.diet = diet;
            return true;
        }
        return false;
    }
}

/**
 * Tracks all days and activities
 */
 class Calendar {
    private Map<String, Day> days;

    public Calendar() {
        this.days = new HashMap<>();
    }

    public Map<String, Day> getDays() {
        return days;
    }

    public void setDays(Map<String, Day> days) {
        this.days = days;
    }

    public Day getDay(String date) {
        return days.computeIfAbsent(date, k -> new Day(date));
    }

    public Collection<Day> getAllDays() {
        return days.values();
    }
}

/**
 * Main application class with business logic
 */
 class BewellApp {
    private Calendar calendar;

    public BewellApp() {
        this.calendar = new Calendar();
    }

    public Calendar getCalendar() {
        return calendar;
    }

    public void setCalendar(Calendar calendar) {
        this.calendar = calendar;
    }

    /**
     * Adds a new running activity on a specified date
     * @param date Date in yyyy-MM-dd format
     * @param distance Distance covered (must be >= 0)
     * @param duration Duration in seconds (must be >= 3)
     * @param speed Running speed (must be >= 0)
     * @param caloriesBurned Calories burned (must be >= 0)
     * @return true if activity added successfully, false if inputs invalid
     */
    public boolean addRunningActivity(String date, double distance, double duration, 
                                     double speed, double caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        RunningActivity activity = new RunningActivity(distance, duration, speed, caloriesBurned);
        calendar.getDay(date).getActivities().add(activity);
        return true;
    }

    /**
     * Adds an exercise activity
     * @param date Date in yyyy-MM-dd format
     * @param repetitions Number of repetitions (must be > 0)
     * @param caloriesPerRep Calories per repetition (must be >= 0)
     * @return true if added successfully, false if inputs invalid
     */
    public boolean addExercise(String date, int repetitions, double caloriesPerRep) {
        if (repetitions <= 0 || caloriesPerRep < 0) {
            return false;
        }
        Exercise exercise = new Exercise(repetitions, caloriesPerRep);
        calendar.getDay(date).getActivities().add(exercise);
        return true;
    }

    /**
     * Adds a diet plan for a specific date
     * @param date Date in yyyy-MM-dd format
     * @param details Diet details
     * @return true if diet added successfully, false if date already has diet
     */
    public boolean addDiet(String date, String details) {
        Day day = calendar.getDay(date);
        return day.setDiet(new Diet(details));
    }

    /**
     * Calculates total calories burned from all activities
     * @return Total calories burned (0 if no running activities exist)
     */
    public double calculateTotalCaloriesBurned() {
        boolean runningActivityExists = false;
        double totalCalories = 0;
        
        for (Day day : calendar.getAllDays()) {
            for (ActivityRecord activity : day.getActivities()) {
                if (activity instanceof RunningActivity) {
                    runningActivityExists = true;
                }
                totalCalories += activity.getCaloriesPerRep() * activity.getRepetitions();
            }
        }
        
        return runningActivityExists ? totalCalories : 0;
    }

    /**
     * Computes average repetitions across non-running exercises
     * @return Average repetitions rounded to 1 decimal place (0.0 if no exercises exist)
     */
    public double computeAverageRepetitions() {
        double totalRepetitions = 0;
        int exerciseCount = 0;
        
        for (Day day : calendar.getAllDays()) {
            for (ActivityRecord activity : day.getActivities()) {
                if (activity instanceof Exercise && !(activity instanceof RunningActivity)) {
                    totalRepetitions += activity.getRepetitions();
                    exerciseCount++;
                }
            }
        }
        
        if (exerciseCount == 0) {
            return 0.0;
        }
        return Math.round(totalRepetitions * 10.0 / exerciseCount) / 10.0;
    }

    /**
     * Sums distance covered in all running activities
     * @return Total distance covered (0.0 if no running activities)
     */
    public double sumDistanceCovered() {
        double totalDistance = 0;
        
        for (Day day : calendar.getAllDays()) {
            for (ActivityRecord activity : day.getActivities()) {
                if (activity instanceof RunningActivity) {
                    RunningActivity run = (RunningActivity) activity;
                    totalDistance += run.getDistance() * run.getRepetitions();
                }
            }
        }
        return totalDistance;
    }

    /**
     * Calculates average running speed across all running activities
     * @return Average speed rounded to 1 decimal place (0.0 if no running activities)
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0;
        int runningCount = 0;
        
        for (Day day : calendar.getAllDays()) {
            for (ActivityRecord activity : day.getActivities()) {
                if (activity instanceof RunningActivity) {
                    RunningActivity run = (RunningActivity) activity;
                    totalSpeed += run.getSpeed();
                    runningCount++;
                }
            }
        }
        
        if (runningCount == 0) {
            return 0.0;
        }
        return Math.round(totalSpeed * 10.0 / runningCount) / 10.0;
    }
}
/*=== COMPILE LOG ===
2025-07-01 20:11:10
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

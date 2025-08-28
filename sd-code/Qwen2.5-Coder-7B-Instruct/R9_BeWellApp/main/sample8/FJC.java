import java.util.*;

 class Activity {
    private Date date;
    private String description;

public Activity() {
    }
    public Activity(Date date, String description) {
        this.date = date;
        this.description = description;
    }

    // Getters and Setters
    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

 class RunningActivity extends Activity {
    private double runningSpeed;
    private double distance;
    private int duration;
    private int caloriesBurned;
    private int repetitions;

public RunningActivity() {
    }
    public RunningActivity(Date date, double runningSpeed, double distance, int duration, int caloriesBurned) {
        super(date, "Running");
        this.runningSpeed = runningSpeed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1; // Default repetitions
    }

    // Getters and Setters
    public double getRunningSpeed() {
        return runningSpeed;
    }

    public void setRunningSpeed(double runningSpeed) {
        this.runningSpeed = runningSpeed;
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

    public int getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(int caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

 class Diet extends Activity {
    private String dietPlan;

public Diet() {
    }
    public Diet(Date date, String dietPlan) {
        super(date, "Diet");
        this.dietPlan = dietPlan;
    }

    // Getters and Setters
    public String getDietPlan() {
        return dietPlan;
    }

    public void setDietPlan(String dietPlan) {
        this.dietPlan = dietPlan;
    }
}

 class CalendarDay {
    private Date date;
    private List<Activity> activities;
    private Diet diet;

public CalendarDay() {
        this.activities = new ArrayList<>();
        this.diet = null;
    }
    public CalendarDay(Date date) {
        this.date = date;
        this.activities = new ArrayList<>();
        this.diet = null;
    }

    // Getters and Setters
    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<Activity> getActivities() {
        return activities;
    }

    public void setActivities(List<Activity> activities) {
        this.activities = activities;
    }

    public Diet getDiet() {
        return diet;
    }

    public void setDiet(Diet diet) {
        this.diet = diet;
    }
}

 class App {
    private Map<Date, CalendarDay> calendar;
    private boolean isOffline;

    public App() {
        this.calendar = new HashMap<>();
        this.isOffline = false;
    }

    /**
     * Adds a running activity to the specified date.
     * @param runningActivity The running activity to add.
     * @return true if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(RunningActivity runningActivity) {
        if (runningActivity.getRunningSpeed() < 0 || runningActivity.getDistance() < 0 ||
            runningActivity.getDuration() < 3 || runningActivity.getCaloriesBurned() < 0) {
            return false;
        }

        CalendarDay day = calendar.get(runningActivity.getDate());
        if (day == null) {
            day = new CalendarDay(runningActivity.getDate());
            calendar.put(runningActivity.getDate(), day);
        }

        day.getActivities().add(runningActivity);
        return true;
    }

    /**
     * Adds a diet to the specified date.
     * @param diet The diet to add.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(Diet diet) {
        CalendarDay day = calendar.get(diet.getDate());
        if (day == null) {
            day = new CalendarDay(diet.getDate());
            calendar.put(diet.getDate(), day);
        }

        if (day.getDiet() != null) {
            return false; // Only one diet per day
        }

        day.setDiet(diet);
        return true;
    }

    /**
     * Calculates the total calories burned from all running activities.
     * @return The total calories burned.
     */
    public int getTotalCaloriesBurned() {
        int totalCalories = 0;
        for (CalendarDay day : calendar.values()) {
            for (Activity activity : day.getActivities()) {
                if (activity instanceof RunningActivity) {
                    RunningActivity runningActivity = (RunningActivity) activity;
                    totalCalories += runningActivity.getCaloriesBurned() * runningActivity.getRepetitions();
                }
            }
        }
        return totalCalories;
    }

    /**
     * Calculates the average number of repetitions across all exercises.
     * @return The average number of repetitions, rounded to one decimal place.
     */
    public double getAverageRepetitions() {
        int totalRepetitions = 0;
        int totalActivities = 0;
        for (CalendarDay day : calendar.values()) {
            for (Activity activity : day.getActivities()) {
                if (activity instanceof RunningActivity) {
                    RunningActivity runningActivity = (RunningActivity) activity;
                    totalRepetitions += runningActivity.getRepetitions();
                    totalActivities++;
                }
            }
        }

        if (totalActivities == 0) {
            return 0.0;
        }

        return Math.round((double) totalRepetitions / totalActivities * 10) / 10.0;
    }

    /**
     * Calculates the total distance covered across all running activities.
     * @return The total distance covered, multiplied by repetitions.
     */
    public double getTotalDistanceCovered() {
        double totalDistance = 0.0;
        for (CalendarDay day : calendar.values()) {
            for (Activity activity : day.getActivities()) {
                if (activity instanceof RunningActivity) {
                    RunningActivity runningActivity = (RunningActivity) activity;
                    totalDistance += runningActivity.getDistance() * runningActivity.getRepetitions();
                }
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed, rounded to one decimal place.
     */
    public double getAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int totalActivities = 0;
        for (CalendarDay day : calendar.values()) {
            for (Activity activity : day.getActivities()) {
                if (activity instanceof RunningActivity) {
                    RunningActivity runningActivity = (RunningActivity) activity;
                    totalSpeed += runningActivity.getRunningSpeed();
                    totalActivities++;
                }
            }
        }

        if (totalActivities == 0) {
            return 0.0;
        }

        return Math.round((totalSpeed / totalActivities) * 10) / 10.0;
    }

    // Getters and Setters
    public boolean isOffline() {
        return isOffline;
    }

    public void setOffline(boolean offline) {
        isOffline = offline;
    }
}
/*=== COMPILE LOG ===
2025-06-30 01:43:27
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

import java.util.*;

class Activity {
    private double calories;
    private int repetitions;

public Activity() {
    }
    public Activity(double calories, int repetitions) {
        this.calories = calories;
        this.repetitions = repetitions;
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
    private String dietPlan;

public Diet() {
    }
    public Diet(String dietPlan) {
        this.dietPlan = dietPlan;
    }

    public String getDietPlan() {
        return dietPlan;
    }

    public void setDietPlan(String dietPlan) {
        this.dietPlan = dietPlan;
    }
}

class RunningActivity {
    private double speed; // in km/h
    private double distance; // in km
    private int duration; // in seconds
    private double caloriesBurnt; // calculated based on speed, distance, and duration
    private int repetitions;

public RunningActivity() {
    }
    public RunningActivity(double speed, double distance, int duration, double caloriesBurnt) {
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurnt = caloriesBurnt;
        this.repetitions = 1; // default value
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

    public double getCaloriesBurnt() {
        return caloriesBurnt;
    }

    public void setCaloriesBurnt(double caloriesBurnt) {
        this.caloriesBurnt = caloriesBurnt;
    }

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

class Calendar {
    private Map<String, List<RunningActivity>> runningActivities;
    private Map<String, Diet> plannedDiets;

    public Calendar() {
        runningActivities = new HashMap<>();
        plannedDiets = new HashMap<>();
    }

    /**
     * Adds a new running activity on a specified date.
     * @param date The date of the running activity in yyyy-MM-dd format.
     * @param speed The speed of the running activity in km/h.
     * @param distance The distance covered in km.
     * @param duration The duration of the running activity in seconds.
     * @param caloriesBurnt The calories burnt during the running activity.
     * @return true if the activity is added successfully; false otherwise.
     */
    public boolean addRunningActivity(String date, double speed, double distance, int duration, double caloriesBurnt) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurnt < 0) {
            return false;
        }

        RunningActivity activity = new RunningActivity(speed, distance, duration, caloriesBurnt);
        runningActivities.putIfAbsent(date, new ArrayList<>());
        runningActivities.get(date).add(activity);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date The date of the planned diet in yyyy-MM-dd format.
     * @param dietPlan The diet plan to be added.
     * @return true if the diet is added successfully; false if a diet already exists for that date.
     */
    public boolean addPlannedDiet(String date, String dietPlan) {
        if (plannedDiets.containsKey(date)) {
            return false;
        }
        plannedDiets.put(date, new Diet(dietPlan));
        return true;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned; returns 0 if there are no running activities.
     */
    public double calculateTotalCaloriesBurnt() {
        double totalCalories = 0.0;
        for (List<RunningActivity> activities : runningActivities.values()) {
            for (RunningActivity activity : activities) {
                totalCalories += activity.getCaloriesBurnt() * activity.getRepetitions();
            }
        }
        return totalCalories;
    }

    /**
     * Computes the average number of repetitions across all exercises.
     * @return The average number of repetitions rounded to one decimal place; returns 0.0 if no exercises exist.
     */
    public double computeAverageRepetitions() {
        int totalRepetitions = 0;
        int count = 0;

        for (List<RunningActivity> activities : runningActivities.values()) {
            for (RunningActivity activity : activities) {
                totalRepetitions += activity.getRepetitions();
                count++;
            }
        }

        return count > 0 ? Math.round((double) totalRepetitions / count * 10) / 10.0 : 0.0;
    }

    /**
     * Sums the distance covered across all running activities.
     * @return The total distance; returns 0.0 if there are no running activities.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (List<RunningActivity> activities : runningActivities.values()) {
            for (RunningActivity activity : activities) {
                totalDistance += activity.getDistance() * activity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Calculates the average running speed across all running activities.
     * @return The average running speed rounded to one decimal place; returns 0.0 if there are no running activities.
     */
    public double calculateAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int count = 0;

        for (List<RunningActivity> activities : runningActivities.values()) {
            for (RunningActivity activity : activities) {
                totalSpeed += activity.getSpeed() * activity.getRepetitions();
                count++;
            }
        }

        return count > 0 ? Math.round((totalSpeed / count) * 10) / 10.0 : 0.0;
    }
}
/*=== COMPILE LOG ===
2025-06-30 11:44:01
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

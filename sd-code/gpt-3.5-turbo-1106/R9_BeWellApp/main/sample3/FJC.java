import java.util.ArrayList;
import java.util.List;

 class BewellApp {
    private List<RunningActivity> runningActivities;
    private List<PlannedDiet> plannedDiets;
    private List<PlannedVideo> plannedVideos;

public BewellApp() {
    }
    public List<RunningActivity> getRunningActivities() {
        return runningActivities;
    }

    public void setRunningActivities(List<RunningActivity> runningActivities) {
        this.runningActivities = runningActivities;
    }

    public List<PlannedDiet> getPlannedDiets() {
        return plannedDiets;
    }

    public void setPlannedDiets(List<PlannedDiet> plannedDiets) {
        this.plannedDiets = plannedDiets;
    }

    public List<PlannedVideo> getPlannedVideos() {
        return plannedVideos;
    }

    public void setPlannedVideos(List<PlannedVideo> plannedVideos) {
        this.plannedVideos = plannedVideos;
    }

    /**
     * Add a new running activity on a specified date.
     * @param speed The running speed
     * @param distance The distance covered
     * @param duration The duration of the running activity
     * @param caloriesBurned The calories burnt during the running activity
     * @return true if the activity is recorded successfully, false if input is invalid
     */
    public boolean addRunningActivity(double speed, double distance, int duration, double caloriesBurned) {
        if (speed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        RunningActivity runningActivity = new RunningActivity(speed, distance, duration, caloriesBurned);
        runningActivities.add(runningActivity);
        return true;
    }

    /**
     * Add a planned diet on a specified date.
     * @param plannedDiet The planned diet to be added
     * @return true if the planned diet is added successfully, false otherwise
     */
    public boolean addPlannedDiet(PlannedDiet plannedDiet) {
        if (plannedDiets.size() > 0) {
            return false;
        }
        plannedDiets.add(plannedDiet);
        return true;
    }

    /**
     * Calculate the total calories burned in the app.
     * @return The total calories burned
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0.0;
        for (RunningActivity runningActivity : runningActivities) {
            totalCalories += runningActivity.getCaloriesBurned();
        }
        return totalCalories;
    }

    /**
     * Compute the average number of repetitions across all exercises.
     * @return The average number of repetitions
     */
    public double computeAverageRepetitions() {
        if (runningActivities.size() == 0) {
            return 0.0;
        }
        int totalRepetitions = 0;
        for (RunningActivity runningActivity : runningActivities) {
            totalRepetitions += runningActivity.getRepetitions();
        }
        return (double) totalRepetitions / runningActivities.size();
    }

    /**
     * Sum the distance covered across all running activities.
     * @return The total distance covered
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (RunningActivity runningActivity : runningActivities) {
            totalDistance += runningActivity.getDistance();
        }
        return totalDistance;
    }

    /**
     * Calculate the average running speed across all running activities.
     * @return The average running speed
     */
    public double calculateAverageRunningSpeed() {
        if (runningActivities.size() == 0) {
            return 0.0;
        }
        double totalSpeed = 0.0;
        for (RunningActivity runningActivity : runningActivities) {
            totalSpeed += runningActivity.getSpeed();
        }
        return totalSpeed / runningActivities.size();
    }
}

class RunningActivity {
    private double speed;
    private double distance;
    private int duration;
    private double caloriesBurned;
    private int repetitions;

public RunningActivity() {
        this.repetitions = 1;
    }
    public RunningActivity(double speed, double distance, int duration, double caloriesBurned) {
        this.speed = speed;
        this.distance = distance;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.repetitions = 1;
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

class PlannedDiet {
    // Class representing planned diet
public PlannedDiet() {
    }
}

class PlannedVideo {
    // Class representing planned video
public PlannedVideo() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:25:19
Compilation SUCCEEDED
=== END COMPILE LOG ===*/

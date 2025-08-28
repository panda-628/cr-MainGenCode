import java.util.*;

/**
 * The Bewell app for tracking exercises, diet, and running activity.
 */
 class BewellApp {
    private List<Exercise> exercises;
    private List<RunningActivity> runningActivities;
    private Map<String, Diet> plannedDiets;

public BewellApp() {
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

    public Map<String, Diet> getPlannedDiets() {
        return plannedDiets;
    }

    public void setPlannedDiets(Map<String, Diet> plannedDiets) {
        this.plannedDiets = plannedDiets;
    }

    /**
     * Add a new running activity on a specified date.
     * @param date The date of the running activity.
     * @param runningActivity The running activity to be added.
     * @return True if the running activity is added successfully, otherwise false.
     */
    public boolean addRunningActivity(String date, RunningActivity runningActivity) {
        // Implementation to add running activity
    }

    /**
     * Add a planned diet on a specified date.
     * @param date The date of the planned diet.
     * @param diet The planned diet to be added.
     * @return True if the planned diet is added successfully, otherwise false.
     */
    public boolean addPlannedDiet(String date, Diet diet) {
        // Implementation to add planned diet
    }

    /**
     * Calculate the total calories burned in the app.
     * @return The total calories burned.
     */
    public double calculateTotalCaloriesBurned() {
        // Implementation to calculate total calories burned
    }

    /**
     * Compute the average number of repetitions across all exercises.
     * @return The average number of repetitions.
     */
    public double computeAverageRepetitions() {
        // Implementation to compute average repetitions
    }

    /**
     * Sum the distance covered across all running activities.
     * @return The total distance covered.
     */
    public double sumDistanceCovered() {
        // Implementation to sum distance covered
    }

    /**
     * Calculate the average running speed across all running activities.
     * @return The average running speed.
     */
    public double calculateAverageRunningSpeed() {
        // Implementation to calculate average running speed
    }
}

/**
 * Represents an exercise performed by the user.
 */
class Exercise {
    private String name;
    private int repetitions;
    private double calories;

public Exercise() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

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

/**
 * Represents a running activity performed by the user.
 */
class RunningActivity {
    private double speed;
    private double distance;
    private int repetitions;
    private double caloriesBurned;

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

    public int getRepetitions() {
        return repetitions;
    }

    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }

    public double getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(double caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }
}

/**
 * Represents a planned diet for the user.
 */
class Diet {
    private String name;
    private String description;

public Diet() {
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample4\src\FJC.java:43: 错误: 缺少返回语句
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample4\src\FJC.java:53: 错误: 缺少返回语句
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample4\src\FJC.java:61: 错误: 缺少返回语句
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample4\src\FJC.java:69: 错误: 缺少返回语句
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample4\src\FJC.java:77: 错误: 缺少返回语句
    }
    ^
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample4\src\FJC.java:85: 错误: 缺少返回语句
    }
    ^
6 个错误
=== END COMPILE LOG ===*/

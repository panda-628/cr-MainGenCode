/**
 * The RunningActivity class represents a running activity recorded by the user.
 */
 class RunningActivity {
    private double runningSpeed;
    private double distance;
    private int duration;
    private int caloriesBurned;
    
    /**
     * Get the running speed of the activity.
     * @return The running speed in km/h.
     */
public RunningActivity() {
    }
    public double getRunningSpeed() {
        return runningSpeed;
    }
    
    /**
     * Set the running speed of the activity.
     * @param runningSpeed The running speed in km/h.
     */
    public void setRunningSpeed(double runningSpeed) {
        this.runningSpeed = runningSpeed;
    }
    
    /**
     * Get the distance covered in the activity.
     * @return The distance covered in kilometers.
     */
    public double getDistance() {
        return distance;
    }
    
    /**
     * Set the distance covered in the activity.
     * @param distance The distance covered in kilometers.
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }
    
    /**
     * Get the duration of the activity.
     * @return The duration in seconds.
     */
    public int getDuration() {
        return duration;
    }
    
    /**
     * Set the duration of the activity.
     * @param duration The duration in seconds.
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }
    
    /**
     * Get the calories burned in the activity.
     * @return The calories burned.
     */
    public int getCaloriesBurned() {
        return caloriesBurned;
    }
    
    /**
     * Set the calories burned in the activity.
     * @param caloriesBurned The calories burned.
     */
    public void setCaloriesBurned(int caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }
}

/**
 * The PlannedDiet class represents a planned diet for the user.
 */
 class PlannedDiet {
    private String dietName;
    private String dietDescription;
    
    /**
     * Get the name of the planned diet.
     * @return The name of the diet.
     */
public PlannedDiet() {
    }
    public String getDietName() {
        return dietName;
    }
    
    /**
     * Set the name of the planned diet.
     * @param dietName The name of the diet.
     */
    public void setDietName(String dietName) {
        this.dietName = dietName;
    }
    
    /**
     * Get the description of the planned diet.
     * @return The description of the diet.
     */
    public String getDietDescription() {
        return dietDescription;
    }
    
    /**
     * Set the description of the planned diet.
     * @param dietDescription The description of the diet.
     */
    public void setDietDescription(String dietDescription) {
        this.dietDescription = dietDescription;
    }
}

/**
 * The BewellApp class represents the main application.
 */
 class BewellApp {
    private List<RunningActivity> runningActivities;
    private List<PlannedDiet> plannedDiets;
    
    // Constructor
    public BewellApp() {
        this.runningActivities = new ArrayList<>();
        this.plannedDiets = new ArrayList<>();
    }
    
    /**
     * Add a new running activity on a specified date.
     * @param runningSpeed The running speed in km/h.
     * @param distance The distance covered in kilometers.
     * @param duration The duration in seconds.
     * @param caloriesBurned The calories burned.
     * @return True if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(double runningSpeed, double distance, int duration, int caloriesBurned) {
        if (runningSpeed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        RunningActivity newActivity = new RunningActivity();
        newActivity.setRunningSpeed(runningSpeed);
        newActivity.setDistance(distance);
        newActivity.setDuration(duration);
        newActivity.setCaloriesBurned(caloriesBurned);
        runningActivities.add(newActivity);
        return true;
    }
    
    /**
     * Add a planned diet on a specified date.
     * @param dietName The name of the diet.
     * @param dietDescription The description of the diet.
     * @return True if the planned diet is added successfully, false otherwise.
     */
    public boolean addPlannedDiet(String dietName, String dietDescription) {
        if (plannedDiets.size() > 0) {
            return false; // Only one planned diet allowed per date
        }
        PlannedDiet newDiet = new PlannedDiet();
        newDiet.setDietName(dietName);
        newDiet.setDietDescription(dietDescription);
        plannedDiets.add(newDiet);
        return true;
    }
    
    /**
     * Calculate the total calories burned in the app.
     * @return The total calories burned.
     */
    public int calculateTotalCaloriesBurned() {
        int totalCalories = 0;
        for (RunningActivity activity : runningActivities) {
            totalCalories += activity.getCaloriesBurned();
        }
        return totalCalories;
    }
    
    /**
     * Compute the average number of repetitions across all exercises.
     * @return The average number of repetitions.
     */
    public double computeAverageRepetitions() {
        if (runningActivities.size() == 0) {
            return 0.0;
        }
        int totalRepetitions = runningActivities.size(); // Assuming each activity has 1 repetition
        double averageRepetitions = (double) totalRepetitions / runningActivities.size();
        return averageRepetitions;
    }
    
    /**
     * Sum the distance covered across all running activities.
     * @return The total distance covered.
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (RunningActivity activity : runningActivities) {
            totalDistance += activity.getDistance();
        }
        return totalDistance;
    }
    
    /**
     * Calculate the average running speed across all running activities.
     * @return The average running speed.
     */
    public double calculateAverageRunningSpeed() {
        if (runningActivities.size() == 0) {
            return 0.0;
        }
        double totalSpeed = 0.0;
        for (RunningActivity activity : runningActivities) {
            totalSpeed += activity.getRunningSpeed();
        }
        double averageSpeed = totalSpeed / runningActivities.size();
        return averageSpeed;
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:26
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample9\src\FJC.java:119: 错误: 找不到符号
    private List<RunningActivity> runningActivities;
            ^
  符号:   类 List
  位置: 类 BewellApp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample9\src\FJC.java:120: 错误: 找不到符号
    private List<PlannedDiet> plannedDiets;
            ^
  符号:   类 List
  位置: 类 BewellApp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample9\src\FJC.java:124: 错误: 找不到符号
        this.runningActivities = new ArrayList<>();
                                     ^
  符号:   类 ArrayList
  位置: 类 BewellApp
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample9\src\FJC.java:125: 错误: 找不到符号
        this.plannedDiets = new ArrayList<>();
                                ^
  符号:   类 ArrayList
  位置: 类 BewellApp
4 个错误
=== END COMPILE LOG ===*/

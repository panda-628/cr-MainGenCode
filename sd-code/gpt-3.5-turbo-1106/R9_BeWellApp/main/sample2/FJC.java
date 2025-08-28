import java.util.ArrayList;
import java.util.List;

 class BewellApp {
    private List<Exercise> exercises;
    private List<PlannedDiet> plannedDiets;
    private List<RunningActivity> runningActivities;
    private List<Video> videos;

    // Getter and Setter for exercises, plannedDiets, runningActivities, and videos

    /**
     * Add a new running activity on a specified date.
     * @param date The date of the running activity
     * @param runningSpeed The speed of the running activity
     * @param distance The distance covered in the running activity
     * @param duration The duration of the running activity
     * @param caloriesBurned The calories burned in the running activity
     * @return True if the running activity is added successfully, otherwise false
     */
public BewellApp() {
    }
    public boolean addRunningActivity(String date, double runningSpeed, double distance, int duration, double caloriesBurned) {
        if (runningSpeed < 0 || distance < 0 || duration < 3 || caloriesBurned < 0) {
            return false;
        }
        RunningActivity runningActivity = new RunningActivity(date, runningSpeed, distance, duration, caloriesBurned);
        runningActivities.add(runningActivity);
        return true;
    }

    /**
     * Add a planned diet on a specified date.
     * @param date The date of the planned diet
     * @param diet The planned diet
     * @return True if the planned diet is added successfully, otherwise false
     */
    public boolean addPlannedDiet(String date, String diet) {
        if (plannedDiets.stream().anyMatch(pd -> pd.getDate().equals(date))) {
            return false;
        }
        PlannedDiet plannedDiet = new PlannedDiet(date, diet);
        plannedDiets.add(plannedDiet);
        return true;
    }

    /**
     * Calculate the total calories burned in the app.
     * @return The total calories burned
     */
    public double calculateTotalCaloriesBurned() {
        double totalCalories = 0.0;
        for (RunningActivity activity : runningActivities) {
            totalCalories += activity.getCaloriesBurned();
        }
        return totalCalories;
    }

    /**
     * Compute the average number of repetitions across all exercises, rounded to one decimal place.
     * @return The average number of repetitions
     */
    public double computeAverageRepetitions() {
        if (exercises.isEmpty()) {
            return 0.0;
        }
        double totalRepetitions = 0.0;
        for (Exercise exercise : exercises) {
            totalRepetitions += exercise.getRepetitions();
        }
        return Math.round((totalRepetitions / exercises.size()) * 10.0) / 10.0;
    }

    /**
     * Sum the distance covered across all running activities, multiplying each activity’s distance by its repetitions.
     * @return The total distance covered
     */
    public double sumDistanceCovered() {
        double totalDistance = 0.0;
        for (RunningActivity activity : runningActivities) {
            totalDistance += (activity.getDistance() * activity.getRepetitions());
        }
        return totalDistance;
    }

    /**
     * Calculate the average running speed across all running activities, rounded to one decimal place.
     * @return The average running speed
     */
    public double calculateAverageRunningSpeed() {
        if (runningActivities.isEmpty()) {
            return 0.0;
        }
        double totalSpeed = 0.0;
        for (RunningActivity activity : runningActivities) {
            totalSpeed += activity.getRunningSpeed();
        }
        return Math.round((totalSpeed / runningActivities.size()) * 10.0) / 10.0;
    }
}

class Exercise {
    private String name;
    private int repetitions;

    // Getter and Setter for name and repetitions
public Exercise() {
    }
}

class PlannedDiet {
    private String date;
    private String diet;

    // Getter and Setter for date and diet
public PlannedDiet() {
    }
}

class RunningActivity {
    private String date;
    private double runningSpeed;
    private double distance;
    private int duration;
    private double caloriesBurned;
    private int repetitions;

    // Getter and Setter for date, runningSpeed, distance, duration, caloriesBurned, and repetitions
public RunningActivity() {
    }
}

class Video {
    private String title;
    private String thumbnailUrl;
    private String videoUrl;

    // Getter and Setter for title, thumbnailUrl, and videoUrl
public Video() {
    }
}
/*=== COMPILE LOG ===
2025-06-29 16:06:24
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample2\src\FJC.java:25: 错误: 无法将类 RunningActivity中的构造器 RunningActivity应用到给定类型;
        RunningActivity runningActivity = new RunningActivity(date, runningSpeed, distance, duration, caloriesBurned);
                                          ^
  需要: 没有参数
  找到:    String,double,double,int,double
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample2\src\FJC.java:37: 错误: 找不到符号
        if (plannedDiets.stream().anyMatch(pd -> pd.getDate().equals(date))) {
                                                   ^
  符号:   方法 getDate()
  位置: 类型为PlannedDiet的变量 pd
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample2\src\FJC.java:40: 错误: 无法将类 PlannedDiet中的构造器 PlannedDiet应用到给定类型;
        PlannedDiet plannedDiet = new PlannedDiet(date, diet);
                                  ^
  需要: 没有参数
  找到:    String,String
  原因: 实际参数列表和形式参数列表长度不同
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample2\src\FJC.java:52: 错误: 找不到符号
            totalCalories += activity.getCaloriesBurned();
                                     ^
  符号:   方法 getCaloriesBurned()
  位置: 类型为RunningActivity的变量 activity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample2\src\FJC.java:67: 错误: 找不到符号
            totalRepetitions += exercise.getRepetitions();
                                        ^
  符号:   方法 getRepetitions()
  位置: 类型为Exercise的变量 exercise
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample2\src\FJC.java:79: 错误: 找不到符号
            totalDistance += (activity.getDistance() * activity.getRepetitions());
                                      ^
  符号:   方法 getDistance()
  位置: 类型为RunningActivity的变量 activity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample2\src\FJC.java:79: 错误: 找不到符号
            totalDistance += (activity.getDistance() * activity.getRepetitions());
                                                               ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 activity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250629_142644_gpt-3.5-turbo-1106\R9_BeWellApp_sample2\src\FJC.java:94: 错误: 找不到符号
            totalSpeed += activity.getRunningSpeed();
                                  ^
  符号:   方法 getRunningSpeed()
  位置: 类型为RunningActivity的变量 activity
8 个错误
=== END COMPILE LOG ===*/

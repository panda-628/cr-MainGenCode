import java.util.*;
import java.util.Date;

/**
 * Represents the Bewell application, which tracks user's weight loss/gain plans, exercises, diets, and running activities.
 */
 class BeWell {
    private Mode mode = Mode.NORMAL;
    private List<DayRecord> dayRecords = new ArrayList<>();
    private List<Video> videos = new ArrayList<>();

    /**
     * Adds a running activity to the specified day.
     * @param date The date of the running activity.
     * @param speed The speed of the running activity.
     * @param distance The distance of the running activity.
     * @param time The time of the running activity in seconds.
     * @param calories The calories burned during the running activity.
     * @return true if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        DayRecord dayRecord = dayRecords.stream().filter(record -> record.getDate().equals(date)).findFirst().orElse(null);
        if (dayRecord == null) {
            dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecords.add(dayRecord);
        }
        RunningActivity runningActivity = new RunningActivity();
        runningActivity.setSpeed(speed);
        runningActivity.setCalories(calories);
        runningActivity.setTime(time);
        runningActivity.setDistance(distance);
        dayRecord.getRunnings().add(runningActivity);
        return true;
    }

    /**
     * Adds a planned diet to the specified day.
     * @param date The date of the planned diet.
     * @param diet The diet to be planned.
     * @return true if the diet was added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = dayRecords.stream().filter(record -> record.getDate().equals(date)).findFirst().orElse(null);
        if (dayRecord == null) {
            dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecords.add(dayRecord);
        }
        if (dayRecord.getPlannedDiet() == null) {
            dayRecord.setPlannedDiet(diet);
            return true;
        }
        return false;
    }

    /**
     * Calculates the total calories burned across all running activities.
     * @return The total calories burned.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                totalCalories += runningActivity.getCalories();
            }
        }
        return totalCalories;
    }

    /**
     * Finds the average number of repetitions across all exercises, rounded to one decimal place.
     * @return The average number of repetitions or 0.0 if no exercises exist.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int exerciseCount = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (Exercise exercise : dayRecord.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                exerciseCount++;
            }
        }
        return exerciseCount > 0 ? Math.round((double) totalRepetitions / exerciseCount * 10) / 10.0 : 0.0;
    }

    /**
     * Calculates the total distance covered across all running activities, multiplied by repetitions.
     * @return The total distance covered or 0.0 if no running activities exist.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                totalDistance += runningActivity.getDistance() * runningActivity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Finds the average running speed across all running activities, rounded to one decimal place.
     * @return The average running speed or 0.0 if no running activities exist.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0;
        int activityCount = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                totalSpeed += runningActivity.getSpeed();
                activityCount++;
            }
        }
        return activityCount > 0 ? Math.round((double) totalSpeed / activityCount * 10) / 10.0 : 0.0;
    }

    // Getters and Setters
    public Mode getMode() {
        return mode;
    }

    public void setMode(Mode mode) {
        this.mode = mode;
    }

    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }

    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    public List<Video> getVideos() {
        return videos;
    }

    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }
}

/**
 * Represents a running activity.
 */
class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;

    // Getters and Setters
    public Exercise getExercise() {
        return exercise;
    }

    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    public double getSpeed() {
        return speed;
    }

    public void setSpeed(double speed) {
        this.speed = speed;
    }

    public double getCalories() {
        return calories;
    }

    public void setCalories(double calories) {
        this.calories = calories;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }
}

/**
 * Represents a diet.
 */
class Diet {
    // Attributes can be added if necessary based on future requirements
}

/**
 * Represents a day record with planned exercises, diet, and running activities.
 */
class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();

    // Getters and Setters
    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    public void setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }

    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

/**
 * Represents a video stored in the BeWell app.
 */
class Video {
    // Attributes can be added if necessary based on future requirements
}

/**
 * Represents a mode of operation for the BeWell app.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}
/*=== COMPILE LOG ===
2025-06-28 22:17:08
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample9\src\FJC.java:210: 错误: 找不到符号
    private List<Exercise> plannedExercises = new ArrayList<>();
                 ^
  符号:   类 Exercise
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample9\src\FJC.java:223: 错误: 找不到符号
    public List<Exercise> getPlannedExercises() {
                ^
  符号:   类 Exercise
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample9\src\FJC.java:227: 错误: 找不到符号
    public void setPlannedExercises(List<Exercise> plannedExercises) {
                                         ^
  符号:   类 Exercise
  位置: 类 DayRecord
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample9\src\FJC.java:154: 错误: 找不到符号
    private Exercise exercise;
            ^
  符号:   类 Exercise
  位置: 类 RunningActivity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample9\src\FJC.java:157: 错误: 找不到符号
    public Exercise getExercise() {
           ^
  符号:   类 Exercise
  位置: 类 RunningActivity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample9\src\FJC.java:161: 错误: 找不到符号
    public void setExercise(Exercise exercise) {
                            ^
  符号:   类 Exercise
  位置: 类 RunningActivity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample9\src\FJC.java:82: 错误: 找不到符号
            for (Exercise exercise : dayRecord.getPlannedExercises()) {
                 ^
  符号:   类 Exercise
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample9\src\FJC.java:98: 错误: 找不到符号
                totalDistance += runningActivity.getDistance() * runningActivity.getRepetitions();
                                                                                ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 runningActivity
8 个错误
=== END COMPILE LOG ===*/

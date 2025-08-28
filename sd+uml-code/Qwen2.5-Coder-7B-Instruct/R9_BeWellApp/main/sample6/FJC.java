import java.util.*;

/**
 * Manages user data such as running activities, diets, and exercise plans.
 */
 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    /**
     * Constructor to initialize BeWell with default mode and empty lists.
     */
    public BeWell() {
        this.mode = Mode.NORMAL;
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
    }

    /**
     * Gets the current mode of the BeWell app.
     * @return The current mode.
     */
    public Mode getMode() {
        return mode;
    }

    /**
     * Sets the mode of the BeWell app.
     * @param mode The new mode.
     */
    public void setMode(Mode mode) {
        this.mode = mode;
    }

    /**
     * Gets the list of day records.
     * @return The list of day records.
     */
    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }

    /**
     * Sets the list of day records.
     * @param dayRecords The new list of day records.
     */
    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    /**
     * Gets the list of stored videos.
     * @return The list of stored videos.
     */
    public List<Video> getVideos() {
        return videos;
    }

    /**
     * Sets the list of stored videos.
     * @param videos The new list of stored videos.
     */
    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Adds a running activity to the specified day record.
     * @param date The date of the running activity.
     * @param speed The speed during the activity.
     * @param distance The distance covered.
     * @param time The time taken in seconds.
     * @param calories The calories burnt.
     * @return true if the activity was added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        DayRecord dayRecord = getDayRecordByDate(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecords.add(dayRecord);
        }
        RunningActivity runningActivity = new RunningActivity();
        runningActivity.setSpeed(speed);
        runningActivity.setDistance(distance);
        runningActivity.setTime(time);
        runningActivity.setCalories(calories);
        dayRecord.getRunnings().add(runningActivity);
        return true;
    }

    /**
     * Adds a planned diet to the specified day record.
     * @param date The date of the planned diet.
     * @param diet The planned diet.
     * @return true if the diet was added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = getDayRecordByDate(date);
        if (dayRecord == null) {
            dayRecord = new DayRecord();
            dayRecord.setDate(date);
            dayRecords.add(dayRecord);
        }
        if (dayRecord.getPlannedDiet() != null) {
            return false;
        }
        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates the total calories burnt.
     * @return The total calories burnt.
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
     * Finds the average number of repetitions across all exercises.
     * @return The average number of repetitions.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int count = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (Exercise exercise : dayRecord.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                count++;
            }
        }
        return count == 0 ? 0.0 : (double) totalRepetitions / count;
    }

    /**
     * Calculates the total distance covered.
     * @return The total distance covered.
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
     * Finds the average running speed.
     * @return The average running speed.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0;
        int count = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                totalSpeed += runningActivity.getSpeed();
                count++;
            }
        }
        return count == 0 ? 0.0 : totalSpeed / count;
    }

    /**
     * Retrieves a day record by date.
     * @param date The date of the day record.
     * @return The day record if found, null otherwise.
     */
    private DayRecord getDayRecordByDate(Date date) {
        for (DayRecord dayRecord : dayRecords) {
            if (dayRecord.getDate().equals(date)) {
                return dayRecord;
            }
        }
        return null;
    }
}

/**
 * Represents an exercise with repetitions.
 */
class Exercise {
    private int repetitions;

    /**
     * Constructor to initialize the exercise with default repetitions.
     */
    public Exercise() {
        this.repetitions = 1;
    }

    /**
     * Gets the number of repetitions.
     * @return The number of repetitions.
     */
    public int getRepetitions() {
        return repetitions;
    }

    /**
     * Sets the number of repetitions.
     * @param repetitions The new number of repetitions.
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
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

    /**
     * Constructor to initialize the running activity.
     */
    public RunningActivity() {
        this.exercise = new Exercise();
    }

    /**
     * Gets the speed during the running activity.
     * @return The speed.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Sets the speed during the running activity.
     * @param speed The new speed.
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     * Gets the calories burnt.
     * @return The calories burnt.
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Sets the calories burnt.
     * @param calories The new calories burnt.
     */
    public void setCalories(double calories) {
        this.calories = calories;
    }

    /**
     * Gets the time taken in seconds.
     * @return The time in seconds.
     */
    public int getTime() {
        return time;
    }

    /**
     * Sets the time taken in seconds.
     * @param time The new time in seconds.
     */
    public void setTime(int time) {
        this.time = time;
    }

    /**
     * Gets the distance covered.
     * @return The distance.
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Sets the distance covered.
     * @param distance The new distance.
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }

    /**
     * Gets the associated exercise.
     * @return The exercise.
     */
    public Exercise getExercise() {
        return exercise;
    }

    /**
     * Sets the associated exercise.
     * @param exercise The new exercise.
     */
    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}

/**
 * Represents a planned diet.
 */
class Diet {
    // Attributes can be added if necessary
}

/**
 * Represents a day's record with exercises, diet, and running activities.
 */
class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    /**
     * Constructor to initialize the day record.
     */
    public DayRecord() {
        this.plannedExercises = new ArrayList<>();
        this.runnings = new ArrayList<>();
    }

    /**
     * Gets the date of the day record.
     * @return The date.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Sets the date of the day record.
     * @param date The new date.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Gets the planned exercises.
     * @return The planned exercises.
     */
    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    /**
     * Sets the planned exercises.
     * @param plannedExercises The new planned exercises.
     */
    public void setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }

    /**
     * Gets the planned diet.
     * @return The planned diet.
     */
    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    /**
     * Sets the planned diet.
     * @param plannedDiet The new planned diet.
     */
    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    /**
     * Gets the running activities.
     * @return The running activities.
     */
    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    /**
     * Sets the running activities.
     * @param runnings The new running activities.
     */
    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

/**
 * Represents a video.
 */
class Video {
    // Attributes can be added if necessary
}
/*=== COMPILE LOG ===
2025-06-28 22:17:18
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:7: 错误: 找不到符号
    private Mode mode;
            ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:24: 错误: 找不到符号
    public Mode getMode() {
           ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:32: 错误: 找不到符号
    public void setMode(Mode mode) {
                        ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:15: 错误: 找不到符号
        this.mode = Mode.NORMAL;
                    ^
  符号:   变量 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample6\src\FJC.java:154: 错误: 找不到符号
                totalDistance += runningActivity.getDistance() * runningActivity.getRepetitions();
                                                                                ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 runningActivity
5 个错误
=== END COMPILE LOG ===*/

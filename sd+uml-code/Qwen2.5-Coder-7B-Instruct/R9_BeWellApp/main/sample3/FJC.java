import java.util.*;

/**
 * Represents the Bewell application for managing weight loss or gain plans.
 */
 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    /**
     * Constructs a new BeWell instance with default settings.
     */
    public BeWell() {
        this.mode = Mode.NORMAL;
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
    }

    /**
     * Gets the list of day records.
     * @return List of DayRecord objects.
     */
    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }

    /**
     * Sets the list of day records.
     * @param dayRecords List of DayRecord objects.
     */
    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    /**
     * Gets the list of stored videos.
     * @return List of Video objects.
     */
    public List<Video> getVideos() {
        return videos;
    }

    /**
     * Sets the list of stored videos.
     * @param videos List of Video objects.
     */
    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Gets the current mode of operation.
     * @return Mode enum value.
     */
    public Mode getMode() {
        return mode;
    }

    /**
     * Sets the current mode of operation.
     * @param mode Mode enum value.
     */
    public void setMode(Mode mode) {
        this.mode = mode;
    }

    /**
     * Adds a running activity on the specified date.
     * @param date The date of the activity.
     * @param speed The speed of the running activity.
     * @param distance The distance of the running activity.
     * @param time The time taken for the running activity.
     * @param calories The calories burned during the running activity.
     * @return true if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        DayRecord dayRecord = findDayRecord(date);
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
     * Adds a planned diet on the specified date.
     * @param date The date of the diet.
     * @param diet The planned diet.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findDayRecord(date);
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
     * Calculates the total calories burned in the app.
     * @return Total calories burned as a double.
     */
    public double calculateTotalCalories() {
        return dayRecords.stream()
                .flatMap(dayRecord -> dayRecord.getRunnings().stream())
                .mapToDouble(RunningActivity::getCalories)
                .sum();
    }

    /**
     * Finds the average number of repetitions across all exercises.
     * @return Average number of repetitions rounded to one decimal place.
     */
    public double findAverageRepetitions() {
        List<Exercise> exercises = dayRecords.stream()
                .flatMap(dayRecord -> dayRecord.getPlannedExercises().stream())
                .collect(Collectors.toList());
        if (exercises.isEmpty()) {
            return 0.0;
        }
        return Math.round(exercises.stream()
                .mapToInt(Exercise::getRepetitions)
                .average()
                .orElse(0.0) * 10.0) / 10.0;
    }

    /**
     * Calculates the total distance covered across all running activities.
     * @return Total distance covered as a double.
     */
    public double calculateTotalDistance() {
        return dayRecords.stream()
                .flatMap(dayRecord -> dayRecord.getRunnings().stream())
                .mapToDouble(runningActivity -> runningActivity.getDistance() * runningActivity.getRepetitions())
                .sum();
    }

    /**
     * Finds the average running speed across all running activities.
     * @return Average running speed rounded to one decimal place.
     */
    public double findAverageRunningSpeed() {
        List<RunningActivity> runningActivities = dayRecords.stream()
                .flatMap(dayRecord -> dayRecord.getRunnings().stream())
                .collect(Collectors.toList());
        if (runningActivities.isEmpty()) {
            return 0.0;
        }
        return Math.round(runningActivities.stream()
                .mapToDouble(RunningActivity::getSpeed)
                .average()
                .orElse(0.0) * 10.0) / 10.0;
    }

    /**
     * Finds the day record for a given date.
     * @param date The date.
     * @return DayRecord object if found, null otherwise.
     */
    private DayRecord findDayRecord(Date date) {
        return dayRecords.stream()
                .filter(dayRecord -> dayRecord.getDate().equals(date))
                .findFirst()
                .orElse(null);
    }
}

/**
 * Represents an exercise with repetitions.
 */
class Exercise {
    private int repetitions;

    /**
     * Gets the repetitions.
     * @return Number of repetitions.
     */
    public int getRepetitions() {
        return repetitions;
    }

    /**
     * Sets the repetitions.
     * @param repetitions Number of repetitions.
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a running activity with details.
 */
class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;

    /**
     * Gets the exercise.
     * @return Exercise object.
     */
    public Exercise getExercise() {
        return exercise;
    }

    /**
     * Sets the exercise.
     * @param exercise Exercise object.
     */
    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    /**
     * Gets the speed.
     * @return Speed of the running activity.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Sets the speed.
     * @param speed Speed of the running activity.
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     * Gets the calories.
     * @return Calories burned during the running activity.
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Sets the calories.
     * @param calories Calories burned during the running activity.
     */
    public void setCalories(double calories) {
        this.calories = calories;
    }

    /**
     * Gets the time.
     * @return Time taken for the running activity.
     */
    public int getTime() {
        return time;
    }

    /**
     * Sets the time.
     * @param time Time taken for the running activity.
     */
    public void setTime(int time) {
        this.time = time;
    }

    /**
     * Gets the distance.
     * @return Distance covered during the running activity.
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Sets the distance.
     * @param distance Distance covered during the running activity.
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }
}

/**
 * Represents a diet plan.
 */
class Diet {
    // Add attributes if necessary
}

/**
 * Represents a day record with exercises, diet, and runnings.
 */
class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    /**
     * Gets the date.
     * @return Date of the day record.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Sets the date.
     * @param date Date of the day record.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Gets the planned exercises.
     * @return List of Exercise objects.
     */
    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    /**
     * Sets the planned exercises.
     * @param plannedExercises List of Exercise objects.
     */
    public void setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }

    /**
     * Gets the planned diet.
     * @return Diet object.
     */
    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    /**
     * Sets the planned diet.
     * @param plannedDiet Diet object.
     */
    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    /**
     * Gets the runnings.
     * @return List of RunningActivity objects.
     */
    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    /**
     * Sets the runnings.
     * @param runnings List of RunningActivity objects.
     */
    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

/**
 * Represents a video.
 */
class Video {
    // Add attributes if necessary
}
/*=== COMPILE LOG ===
2025-06-28 22:17:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample3\src\FJC.java:7: 错误: 找不到符号
    private Mode mode;
            ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample3\src\FJC.java:56: 错误: 找不到符号
    public Mode getMode() {
           ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample3\src\FJC.java:64: 错误: 找不到符号
    public void setMode(Mode mode) {
                        ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample3\src\FJC.java:15: 错误: 找不到符号
        this.mode = Mode.NORMAL;
                    ^
  符号:   变量 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample3\src\FJC.java:134: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample3\src\FJC.java:151: 错误: 找不到符号
                .mapToDouble(runningActivity -> runningActivity.getDistance() * runningActivity.getRepetitions())
                                                                                               ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 runningActivity
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample3\src\FJC.java:162: 错误: 找不到符号
                .collect(Collectors.toList());
                         ^
  符号:   变量 Collectors
  位置: 类 BeWell
7 个错误
=== END COMPILE LOG ===*/

import java.util.*;

/**
 * The main class for the Bewell application.
 */
 class BeWell {
    private Mode mode = Mode.NORMAL;
    private List<DayRecord> dayRecords = new ArrayList<>();
    private List<Video> videos = new ArrayList<>();

    /**
     * Get the list of day records.
     * @return The list of day records.
     */
    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }

    /**
     * Set the list of day records.
     * @param dayRecords The list of day records.
     */
    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    /**
     * Get the list of stored videos.
     * @return The list of stored videos.
     */
    public List<Video> getVideos() {
        return videos;
    }

    /**
     * Set the list of stored videos.
     * @param videos The list of stored videos.
     */
    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Get the current mode of the application.
     * @return The current mode.
     */
    public Mode getMode() {
        return mode;
    }

    /**
     * Set the mode of the application.
     * @param mode The new mode.
     */
    public void setMode(Mode mode) {
        this.mode = mode;
    }

    /**
     * Add a new running activity on a specified date.
     * @param date The date of the activity.
     * @param speed The speed of the running activity.
     * @param distance The distance of the running activity.
     * @param time The time taken for the running activity.
     * @param calories The calories burnt during the running activity.
     * @return True if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord dayRecord = dayRecords.stream()
                .filter(dr -> dr.getDate().equals(date))
                .findFirst()
                .orElseGet(() -> {
                    DayRecord newDayRecord = new DayRecord();
                    newDayRecord.setDate(date);
                    dayRecords.add(newDayRecord);
                    return newDayRecord;
                });

        RunningActivity runningActivity = new RunningActivity();
        runningActivity.setSpeed(speed);
        runningActivity.setDistance(distance);
        runningActivity.setTime(time);
        runningActivity.setCalories(calories);

        dayRecord.getRunnings().add(runningActivity);
        return true;
    }

    /**
     * Add a planned diet on a specified date.
     * @param date The date of the diet.
     * @param diet The planned diet.
     * @return True if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = dayRecords.stream()
                .filter(dr -> dr.getDate().equals(date))
                .findFirst()
                .orElseGet(() -> {
                    DayRecord newDayRecord = new DayRecord();
                    newDayRecord.setDate(date);
                    dayRecords.add(newDayRecord);
                    return newDayRecord;
                });

        if (dayRecord.getPlannedDiet() != null) {
            return false;
        }

        dayRecord.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculate the total calories burned in the app.
     * @return The total calories burned.
     */
    public double calculateTotalCalories() {
        return dayRecords.stream()
                .flatMap(dr -> dr.getRunnings().stream())
                .mapToDouble(r -> r.getCalories())
                .sum();
    }

    /**
     * Find the average number of repetitions across all exercises.
     * @return The average number of repetitions, rounded to one decimal place.
     */
    public double findAverageRepetitions() {
        double totalRepetitions = dayRecords.stream()
                .flatMap(dr -> dr.getPlannedExercises().stream())
                .mapToDouble(e -> e.getRepetitions())
                .sum();

        double totalExercises = dayRecords.stream()
                .flatMap(dr -> dr.getPlannedExercises().stream())
                .count();

        return totalExercises > 0 ? Math.round(totalRepetitions * 10 / totalExercises) / 10.0 : 0.0;
    }

    /**
     * Calculate the total distance covered across all running activities.
     * @return The total distance covered.
     */
    public double calculateTotalDistance() {
        return dayRecords.stream()
                .flatMap(dr -> dr.getRunnings().stream())
                .mapToDouble(r -> r.getDistance() * r.getRepetitions())
                .sum();
    }

    /**
     * Find the average running speed across all running activities.
     * @return The average running speed, rounded to one decimal place.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = dayRecords.stream()
                .flatMap(dr -> dr.getRunnings().stream())
                .mapToDouble(r -> r.getSpeed() * r.getRepetitions())
                .sum();

        double totalRunnings = dayRecords.stream()
                .flatMap(dr -> dr.getRunnings().stream())
                .count();

        return totalRunnings > 0 ? Math.round(totalSpeed * 10 / totalRunnings) / 10.0 : 0.0;
    }
}

/**
 * A class representing an exercise.
 */
class Exercise {
    private int repetitions = 1;

    /**
     * Get the number of repetitions.
     * @return The number of repetitions.
     */
    public int getRepetitions() {
        return repetitions;
    }

    /**
     * Set the number of repetitions.
     * @param repetitions The number of repetitions.
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * A class representing a running activity.
 */
class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;

    /**
     * Get the associated exercise.
     * @return The associated exercise.
     */
    public Exercise getExercise() {
        return exercise;
    }

    /**
     * Set the associated exercise.
     * @param exercise The associated exercise.
     */
    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    /**
     * Get the speed of the running activity.
     * @return The speed of the running activity.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Set the speed of the running activity.
     * @param speed The speed of the running activity.
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     * Get the calories burnt during the running activity.
     * @return The calories burnt during the running activity.
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Set the calories burnt during the running activity.
     * @param calories The calories burnt during the running activity.
     */
    public void setCalories(double calories) {
        this.calories = calories;
    }

    /**
     * Get the time taken for the running activity.
     * @return The time taken for the running activity.
     */
    public int getTime() {
        return time;
    }

    /**
     * Set the time taken for the running activity.
     * @param time The time taken for the running activity.
     */
    public void setTime(int time) {
        this.time = time;
    }

    /**
     * Get the distance covered during the running activity.
     * @return The distance covered during the running activity.
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Set the distance covered during the running activity.
     * @param distance The distance covered during the running activity.
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }
}

/**
 * A class representing a diet plan.
 */
class Diet {
    // Attributes can be added if necessary based on future requirements
}

/**
 * A class representing a day record.
 */
class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises = new ArrayList<>();
    private Diet plannedDiet;
    private List<RunningActivity> runnings = new ArrayList<>();

    /**
     * Get the date of the day record.
     * @return The date of the day record.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Set the date of the day record.
     * @param date The date of the day record.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Get the list of planned exercises.
     * @return The list of planned exercises.
     */
    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    /**
     * Set the list of planned exercises.
     * @param plannedExercises The list of planned exercises.
     */
    public void setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }

    /**
     * Get the planned diet.
     * @return The planned diet.
     */
    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    /**
     * Set the planned diet.
     * @param plannedDiet The planned diet.
     */
    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    /**
     * Get the list of running activities.
     * @return The list of running activities.
     */
    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    /**
     * Set the list of running activities.
     * @param runnings The list of running activities.
     */
    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

/**
 * A class representing a video.
 */
class Video {
    // Attributes can be added if necessary based on future requirements
}
/*=== COMPILE LOG ===
2025-06-28 22:17:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample1\src\FJC.java:7: 错误: 找不到符号
    private Mode mode = Mode.NORMAL;
            ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample1\src\FJC.java:47: 错误: 找不到符号
    public Mode getMode() {
           ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample1\src\FJC.java:55: 错误: 找不到符号
    public void setMode(Mode mode) {
                        ^
  符号:   类 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample1\src\FJC.java:7: 错误: 找不到符号
    private Mode mode = Mode.NORMAL;
                        ^
  符号:   变量 Mode
  位置: 类 BeWell
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample1\src\FJC.java:153: 错误: 找不到符号
                .mapToDouble(r -> r.getDistance() * r.getRepetitions())
                                                     ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 r
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample1\src\FJC.java:164: 错误: 找不到符号
                .mapToDouble(r -> r.getSpeed() * r.getRepetitions())
                                                  ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 r
6 个错误
=== END COMPILE LOG ===*/

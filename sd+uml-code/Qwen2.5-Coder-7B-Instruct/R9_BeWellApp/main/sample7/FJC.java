import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Enum representing the different modes of operation.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

/**
 * Class representing the main application.
 */
 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    /**
     * Gets the list of day records.
     * @return List of day records.
     */
    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }

    /**
     * Sets the list of day records.
     * @param dayRecords List of day records.
     */
    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    /**
     * Gets the list of stored videos.
     * @return List of stored videos.
     */
    public List<Video> getVideos() {
        return videos;
    }

    /**
     * Sets the list of stored videos.
     * @param videos List of stored videos.
     */
    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Gets the current mode of operation.
     * @return Current mode.
     */
    public Mode getMode() {
        return mode;
    }

    /**
     * Sets the current mode of operation.
     * @param mode New mode.
     */
    public void setMode(Mode mode) {
        this.mode = mode;
    }

    /**
     * Adds a new running activity on a specified date.
     * @param date the date of the running activity
     * @param speed the speed of the running activity
     * @param distance the distance covered
     * @param time the time taken
     * @param calories the calories burnt
     * @return true if the activity is added successfully, false otherwise
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }

        DayRecord dayRecord = new DayRecord();
        dayRecord.setDate(date);

        RunningActivity runningActivity = new RunningActivity();
        runningActivity.setSpeed(speed);
        runningActivity.setDistance(distance);
        runningActivity.setTime(time);
        runningActivity.setCalories(calories);

        dayRecord.getRunnings().add(runningActivity);
        if (dayRecords == null) {
            dayRecords = new ArrayList<>();
        }
        dayRecords.add(dayRecord);
        return true;
    }

    /**
     * Adds a planned diet on a specified date.
     * @param date the date of the diet
     * @param diet the planned diet
     * @return true if the diet is added successfully, false otherwise
     */
    public boolean addDiet(Date date, Diet diet) {
        for (DayRecord dayRecord : dayRecords) {
            if (dayRecord.getDate().equals(date)) {
                dayRecord.setPlannedDiet(diet);
                return true;
            }
        }
        return false;
    }

    /**
     * Calculates the total calories burned.
     * @return total calories burnt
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
     * @return average number of repetitions
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int totalExercises = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (Exercise exercise : dayRecord.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                totalExercises++;
            }
        }
        if (totalExercises == 0) {
            return 0.0;
        }
        return Math.round((double) totalRepetitions / totalExercises * 10) / 10.0;
    }

    /**
     * Calculates the total distance covered.
     * @return total distance covered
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
     * @return average running speed
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0;
        int totalRunnings = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                totalSpeed += runningActivity.getSpeed();
                totalRunnings++;
            }
        }
        if (totalRunnings == 0) {
            return 0.0;
        }
        return Math.round((double) totalSpeed / totalRunnings * 10) / 10.0;
    }
}

/**
 * Class representing an exercise.
 */
class Exercise {
    private int repetitions;

    /**
     * Gets the repetitions of the exercise.
     * @return repetitions of the exercise.
     */
    public int getRepetitions() {
        return repetitions;
    }

    /**
     * Sets the repetitions of the exercise.
     * @param repetitions repetitions of the exercise.
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Class representing a running activity.
 */
class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;

    /**
     * Gets the exercise associated with the running activity.
     * @return exercise associated with the running activity.
     */
    public Exercise getExercise() {
        return exercise;
    }

    /**
     * Sets the exercise associated with the running activity.
     * @param exercise exercise associated with the running activity.
     */
    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    /**
     * Gets the speed of the running activity.
     * @return speed of the running activity.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Sets the speed of the running activity.
     * @param speed speed of the running activity.
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     * Gets the calories burnt during the running activity.
     * @return calories burnt during the running activity.
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Sets the calories burnt during the running activity.
     * @param calories calories burnt during the running activity.
     */
    public void setCalories(double calories) {
        this.calories = calories;
    }

    /**
     * Gets the time taken by the user.
     * @return time taken by the user.
     */
    public int getTime() {
        return time;
    }

    /**
     * Sets the time taken by the user.
     * @param time time taken by the user.
     */
    public void setTime(int time) {
        this.time = time;
    }

    /**
     * Gets the distance covered.
     * @return distance covered.
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Sets the distance covered.
     * @param distance distance covered.
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }
}

/**
 * Class representing a diet.
 */
class Diet {
    // Additional attributes can be added based on future requirements
}

/**
 * Class representing a day record.
 */
class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    /**
     * Gets the date of the day record.
     * @return date of the day record.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Sets the date of the day record.
     * @param date date of the day record.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Gets the planned exercises.
     * @return planned exercises.
     */
    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    /**
     * Sets the planned exercises.
     * @param plannedExercises planned exercises.
     */
    public void setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }

    /**
     * Gets the planned diet.
     * @return planned diet.
     */
    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    /**
     * Sets the planned diet.
     * @param plannedDiet planned diet.
     */
    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    /**
     * Gets the running activities.
     * @return running activities.
     */
    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    /**
     * Sets the running activities.
     * @param runnings running activities.
     */
    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

/**
 * Class representing a video.
 */
class Video {
    // Additional attributes can be added based on future requirements
}
/*=== COMPILE LOG ===
2025-06-28 22:17:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample7\src\FJC.java:158: 错误: 找不到符号
                totalDistance += runningActivity.getDistance() * runningActivity.getRepetitions();
                                                                                ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 runningActivity
1 个错误
=== END COMPILE LOG ===*/

import java.util.*;

/**
 * Represents the Bewell app which records exercises, diets, and running activities.
 */
 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    /**
     * Constructor initializes the BeWell app with default values.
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
     * @param dayRecords List of DayRecord objects to be set.
     */
    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    /**
     * Gets the list of videos.
     * @return List of Video objects.
     */
    public List<Video> getVideos() {
        return videos;
    }

    /**
     * Sets the list of videos.
     * @param videos List of Video objects to be set.
     */
    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Gets the current mode of the app.
     * @return Mode of the app.
     */
    public Mode getMode() {
        return mode;
    }

    /**
     * Sets the mode of the app.
     * @param mode Mode to be set.
     */
    public void setMode(Mode mode) {
        this.mode = mode;
    }

    /**
     * Adds a running activity to the specified date.
     * @param date Date of the activity.
     * @param speed Speed of the activity.
     * @param distance Distance of the activity.
     * @param time Time of the activity.
     * @param calories Calories burnt by the activity.
     * @return True if the activity is added successfully, false otherwise.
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
     * Adds a planned diet to the specified date.
     * @param date Date of the diet.
     * @param diet Planned diet to be added.
     * @return True if the diet is added successfully, false otherwise.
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
     * Calculates the total calories burned.
     * @return Total calories burned.
     */
    public double calculateTotalCalories() {
        double total = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                total += runningActivity.getCalories();
            }
        }
        return total;
    }

    /**
     * Finds the average number of repetitions across all exercises.
     * @return Average number of repetitions, rounded to one decimal place.
     */
    public double findAverageRepetitions() {
        int totalRepetitions = 0;
        int totalCount = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (Exercise exercise : dayRecord.getPlannedExercises()) {
                totalRepetitions += exercise.getRepetitions();
                totalCount++;
            }
        }
        return totalCount > 0 ? Math.round((totalRepetitions / (double) totalCount) * 10) / 10.0 : 0.0;
    }

    /**
     * Calculates the total distance covered.
     * @return Total distance covered.
     */
    public double calculateTotalDistance() {
        double total = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                total += runningActivity.getDistance() * runningActivity.getRepetitions();
            }
        }
        return total;
    }

    /**
     * Finds the average running speed.
     * @return Average running speed, rounded to one decimal place.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int totalCount = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                totalSpeed += runningActivity.getSpeed();
                totalCount++;
            }
        }
        return totalCount > 0 ? Math.round((totalSpeed / (double) totalCount) * 10) / 10.0 : 0.0;
    }

    /**
     * Gets the DayRecord for the specified date.
     * @param date Date to find the DayRecord for.
     * @return DayRecord object if found, null otherwise.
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
 * Represents a day record which includes planned exercises, diet, and running activities.
 */
class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    public DayRecord() {
        this.plannedExercises = new ArrayList<>();
        this.runnings = new ArrayList<>();
    }

    /**
     * Gets the date of the day record.
     * @return Date of the day record.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Sets the date of the day record.
     * @param date Date to be set.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Gets the list of planned exercises.
     * @return List of Exercise objects.
     */
    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    /**
     * Sets the list of planned exercises.
     * @param plannedExercises List of Exercise objects to be set.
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
     * @param plannedDiet Diet object to be set.
     */
    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    /**
     * Gets the list of running activities.
     * @return List of RunningActivity objects.
     */
    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    /**
     * Sets the list of running activities.
     * @param runnings List of RunningActivity objects to be set.
     */
    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

/**
 * Represents a running activity with speed, calories, time, distance, and an exercise.
 */
class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;

    /**
     * Gets the speed of the running activity.
     * @return Speed of the running activity.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Sets the speed of the running activity.
     * @param speed Speed to be set.
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     * Gets the calories of the running activity.
     * @return Calories of the running activity.
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Sets the calories of the running activity.
     * @param calories Calories to be set.
     */
    public void setCalories(double calories) {
        this.calories = calories;
    }

    /**
     * Gets the time of the running activity.
     * @return Time of the running activity.
     */
    public int getTime() {
        return time;
    }

    /**
     * Sets the time of the running activity.
     * @param time Time to be set.
     */
    public void setTime(int time) {
        this.time = time;
    }

    /**
     * Gets the distance of the running activity.
     * @return Distance of the running activity.
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Sets the distance of the running activity.
     * @param distance Distance to be set.
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }

    /**
     * Gets the exercise associated with the running activity.
     * @return Exercise object.
     */
    public Exercise getExercise() {
        return exercise;
    }

    /**
     * Sets the exercise associated with the running activity.
     * @param exercise Exercise object to be set.
     */
    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }
}

/**
 * Represents an exercise with repetitions.
 */
class Exercise {
    private int repetitions;

    /**
     * Gets the repetitions of the exercise.
     * @return Repetitions of the exercise.
     */
    public int getRepetitions() {
        return repetitions;
    }

    /**
     * Sets the repetitions of the exercise.
     * @param repetitions Repetitions to be set.
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a diet (can be expanded with more attributes as needed).
 */
class Diet {
    // Attributes can be added if necessary
}

/**
 * Represents a video (can be expanded with more attributes as needed).
 */
class Video {
    // Attributes can be added if necessary
}

/**
 * Represents the mode of the app (NORMAL, LOW_DATA, OFFLINE).
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}
/*=== COMPILE LOG ===
2025-06-28 22:17:16
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample2\src\FJC.java:154: 错误: 找不到符号
                total += runningActivity.getDistance() * runningActivity.getRepetitions();
                                                                        ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 runningActivity
1 个错误
=== END COMPILE LOG ===*/

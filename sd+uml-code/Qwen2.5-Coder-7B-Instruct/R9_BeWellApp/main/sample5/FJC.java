import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * The main class for the Bewell app.
 */
 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    /**
     * Default constructor for BeWell.
     */
    public BeWell() {
        this.mode = Mode.NORMAL;
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
    }

    /**
     * Getter for dayRecords.
     * @return List of DayRecord objects.
     */
    public List<DayRecord> getDayRecords() {
        return dayRecords;
    }

    /**
     * Setter for dayRecords.
     * @param dayRecords List of DayRecord objects to set.
     */
    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    /**
     * Getter for videos.
     * @return List of Video objects.
     */
    public List<Video> getVideos() {
        return videos;
    }

    /**
     * Setter for videos.
     * @param videos List of Video objects to set.
     */
    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Getter for mode.
     * @return Mode of the application.
     */
    public Mode getMode() {
        return mode;
    }

    /**
     * Setter for mode.
     * @param mode Mode to set.
     */
    public void setMode(Mode mode) {
        this.mode = mode;
    }

    /**
     * Adds a new running activity on a specified date.
     * @param date The date of the running activity.
     * @param speed The speed of the running activity.
     * @param distance The distance of the running activity.
     * @param time The time taken for the running activity.
     * @param calories The calories burnt during the running activity.
     * @return true if the activity is added successfully, false otherwise.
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
     * Adds a planned diet on a specified date.
     * @param date The date of the planned diet.
     * @param diet The planned diet.
     * @return true if the diet is added successfully, false otherwise.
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
     * Calculates the total calories burnt in the app.
     * @return Total calories burnt.
     */
    public double calculateTotalCalories() {
        double totalCalories = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                totalCalories += runningActivity.getCalories();
            }
        }
        return totalCalories;
    }

    /**
     * Finds the average number of repetitions across all exercises.
     * @return Average number of repetitions, rounded to one decimal place.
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
        return totalExercises > 0 ? Math.round((double) totalRepetitions / totalExercises * 10) / 10.0 : 0.0;
    }

    /**
     * Calculates the total distance covered across all running activities.
     * @return Total distance covered, multiplied by repetitions.
     */
    public double calculateTotalDistance() {
        double totalDistance = 0.0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                totalDistance += runningActivity.getDistance() * runningActivity.getRepetitions();
            }
        }
        return totalDistance;
    }

    /**
     * Finds the average running speed across all running activities.
     * @return Average running speed, rounded to one decimal place.
     */
    public double findAverageRunningSpeed() {
        double totalSpeed = 0.0;
        int totalActivities = 0;
        for (DayRecord dayRecord : dayRecords) {
            for (RunningActivity runningActivity : dayRecord.getRunnings()) {
                totalSpeed += runningActivity.getSpeed();
                totalActivities++;
            }
        }
        return totalActivities > 0 ? Math.round((totalSpeed / totalActivities) * 10) / 10.0 : 0.0;
    }

    /**
     * Helper method to get the DayRecord for a given date.
     * @param date The date of the DayRecord.
     * @return DayRecord for the given date, or null if not found.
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
 * Represents an Exercise with repetitions.
 */
class Exercise {
    private int repetitions;

    /**
     * Getter for repetitions.
     * @return Number of repetitions.
     */
    public int getRepetitions() {
        return repetitions;
    }

    /**
     * Setter for repetitions.
     * @param repetitions Number of repetitions to set.
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

/**
 * Represents a RunningActivity with speed, calories, time, and distance.
 */
class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;

    /**
     * Getter for exercise.
     * @return Exercise of the running activity.
     */
    public Exercise getExercise() {
        return exercise;
    }

    /**
     * Setter for exercise.
     * @param exercise Exercise of the running activity to set.
     */
    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    /**
     * Getter for speed.
     * @return Speed of the running activity.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Setter for speed.
     * @param speed Speed of the running activity to set.
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     * Getter for calories.
     * @return Calories burnt during the running activity.
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Setter for calories.
     * @param calories Calories burnt during the running activity to set.
     */
    public void setCalories(double calories) {
        this.calories = calories;
    }

    /**
     * Getter for time.
     * @return Time taken for the running activity.
     */
    public int getTime() {
        return time;
    }

    /**
     * Setter for time.
     * @param time Time taken for the running activity to set.
     */
    public void setTime(int time) {
        this.time = time;
    }

    /**
     * Getter for distance.
     * @return Distance covered during the running activity.
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Setter for distance.
     * @param distance Distance covered during the running activity to set.
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }
}

/**
 * Represents a Diet.
 */
class Diet {
    // Attributes and methods can be added as needed
}

/**
 * Represents a DayRecord with date, planned exercises, planned diet, and running activities.
 */
class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    /**
     * Default constructor for DayRecord.
     */
    public DayRecord() {
        this.plannedExercises = new ArrayList<>();
        this.runnings = new ArrayList<>();
    }

    /**
     * Getter for date.
     * @return Date of the DayRecord.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Setter for date.
     * @param date Date of the DayRecord to set.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Getter for plannedExercises.
     * @return List of planned exercises.
     */
    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    /**
     * Setter for plannedExercises.
     * @param plannedExercises List of planned exercises to set.
     */
    public void setPlannedExercises(List<Exercise> plannedExercises) {
        this.plannedExercises = plannedExercises;
    }

    /**
     * Getter for plannedDiet.
     * @return Planned diet.
     */
    public Diet getPlannedDiet() {
        return plannedDiet;
    }

    /**
     * Setter for plannedDiet.
     * @param plannedDiet Planned diet to set.
     */
    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    /**
     * Getter for runnings.
     * @return List of running activities.
     */
    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    /**
     * Setter for runnings.
     * @param runnings List of running activities to set.
     */
    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

/**
 * Represents a Video.
 */
class Video {
    // Attributes and methods can be added as needed
}

/**
 * Enum representing the mode of the application.
 */
enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}
/*=== COMPILE LOG ===
2025-06-28 22:17:13
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample5\src\FJC.java:161: 错误: 找不到符号
                totalDistance += runningActivity.getDistance() * runningActivity.getRepetitions();
                                                                                ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 runningActivity
1 个错误
=== END COMPILE LOG ===*/

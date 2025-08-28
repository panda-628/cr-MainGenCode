import java.util.ArrayList;
import java.util.Date;
import java.util.List;

enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}

class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    /**
     * Constructs a new BeWell instance with default mode and empty lists.
     */
    public BeWell() {
        this.mode = Mode.NORMAL;
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
    }

    /**
     * Adds a new running activity on a specified date.
     * @param date The date of the activity.
     * @param speed The speed at which the activity was performed.
     * @param distance The distance covered.
     * @param time The time taken for the activity in seconds.
     * @param calories The calories burned.
     * @return true if the activity is added successfully, false otherwise.
     */
    public boolean addRunningActivity(Date date, double speed, double distance, int time, double calories) {
        if (speed < 0 || distance < 0 || time < 3 || calories < 0) {
            return false;
        }
        DayRecord dayRecord = getDayRecord(date);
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
     * Adds a new diet on a specified date.
     * @param date The date of the diet.
     * @param diet The diet to be added.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = getDayRecord(date);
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
     * Finds the average number of repetitions across all exercises.
     * @return The average number of repetitions rounded to one decimal place.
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
        return exerciseCount > 0 ? Math.round((totalRepetitions * 10.0) / exerciseCount) / 10.0 : 0.0;
    }

    /**
     * Calculates the total distance covered across all running activities.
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
     * Finds the average running speed across all running activities.
     * @return The average running speed rounded to one decimal place.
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
        return activityCount > 0 ? Math.round((totalSpeed * 10.0) / activityCount) / 10.0 : 0.0;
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
     * @param dayRecords The list of day records.
     */
    public void setDayRecords(List<DayRecord> dayRecords) {
        this.dayRecords = dayRecords;
    }

    /**
     * Gets the list of videos.
     * @return The list of videos.
     */
    public List<Video> getVideos() {
        return videos;
    }

    /**
     * Sets the list of videos.
     * @param videos The list of videos.
     */
    public void setVideos(List<Video> videos) {
        this.videos = videos;
    }

    /**
     * Gets the mode of operation.
     * @return The mode of operation.
     */
    public Mode getMode() {
        return mode;
    }

    /**
     * Sets the mode of operation.
     * @param mode The mode of operation.
     */
    public void setMode(Mode mode) {
        this.mode = mode;
    }

    /**
     * Retrieves the day record for a specified date.
     * @param date The date to retrieve.
     * @return The day record if found, null otherwise.
     */
    private DayRecord getDayRecord(Date date) {
        for (DayRecord dayRecord : dayRecords) {
            if (dayRecord.getDate().equals(date)) {
                return dayRecord;
            }
        }
        return null;
    }
}

class Exercise {
    private int repetitions;

    /**
     * Constructs a new Exercise instance with default repetitions.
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
     * @param repetitions The number of repetitions.
     */
    public void setRepetitions(int repetitions) {
        this.repetitions = repetitions;
    }
}

class RunningActivity {
    private double speed;
    private double calories;
    private int time;
    private double distance;
    private Exercise exercise;

    /**
     * Constructs a new RunningActivity instance with default values.
     */
    public RunningActivity() {
        this.exercise = new Exercise();
    }

    /**
     * Gets the exercise.
     * @return The exercise.
     */
    public Exercise getExercise() {
        return exercise;
    }

    /**
     * Sets the exercise.
     * @param exercise The exercise.
     */
    public void setExercise(Exercise exercise) {
        this.exercise = exercise;
    }

    /**
     * Gets the speed.
     * @return The speed.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Sets the speed.
     * @param speed The speed.
     */
    public void setSpeed(double speed) {
        this.speed = speed;
    }

    /**
     * Gets the calories.
     * @return The calories.
     */
    public double getCalories() {
        return calories;
    }

    /**
     * Sets the calories.
     * @param calories The calories.
     */
    public void setCalories(double calories) {
        this.calories = calories;
    }

    /**
     * Gets the time.
     * @return The time in seconds.
     */
    public int getTime() {
        return time;
    }

    /**
     * Sets the time.
     * @param time The time in seconds.
     */
    public void setTime(int time) {
        this.time = time;
    }

    /**
     * Gets the distance.
     * @return The distance.
     */
    public double getDistance() {
        return distance;
    }

    /**
     * Sets the distance.
     * @param distance The distance.
     */
    public void setDistance(double distance) {
        this.distance = distance;
    }
}

class Diet {
    // Can be expanded with attributes as needed
}

class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    /**
     * Constructs a new DayRecord instance with default values.
     */
    public DayRecord() {
        this.plannedExercises = new ArrayList<>();
        this.runnings = new ArrayList<>();
    }

    /**
     * Gets the date.
     * @return The date.
     */
    public Date getDate() {
        return date;
    }

    /**
     * Sets the date.
     * @param date The date.
     */
    public void setDate(Date date) {
        this.date = date;
    }

    /**
     * Gets the list of planned exercises.
     * @return The list of planned exercises.
     */
    public List<Exercise> getPlannedExercises() {
        return plannedExercises;
    }

    /**
     * Sets the list of planned exercises.
     * @param plannedExercises The list of planned exercises.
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
     * @param plannedDiet The planned diet.
     */
    public void setPlannedDiet(Diet plannedDiet) {
        this.plannedDiet = plannedDiet;
    }

    /**
     * Gets the list of running activities.
     * @return The list of running activities.
     */
    public List<RunningActivity> getRunnings() {
        return runnings;
    }

    /**
     * Sets the list of running activities.
     * @param runnings The list of running activities.
     */
    public void setRunnings(List<RunningActivity> runnings) {
        this.runnings = runnings;
    }
}

class Video {
    // Can be expanded with attributes as needed
}
/*=== COMPILE LOG ===
2025-06-28 22:17:15
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample10\src\FJC.java:111: 错误: 找不到符号
                totalDistance += runningActivity.getDistance() * runningActivity.getRepetitions();
                                                                                ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 runningActivity
1 个错误
=== END COMPILE LOG ===*/

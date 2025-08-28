import java.util.ArrayList;
import java.util.Date;
import java.util.List;

 class BeWell {
    private Mode mode;
    private List<DayRecord> dayRecords;
    private List<Video> videos;

    public BeWell() {
        this.mode = Mode.NORMAL;
        this.dayRecords = new ArrayList<>();
        this.videos = new ArrayList<>();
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

    public Mode getMode() {
        return mode;
    }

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
     * Adds a planned diet on a specified date.
     * @param date The date of the planned diet.
     * @param diet The planned diet.
     * @return true if the diet is added successfully, false otherwise.
     */
    public boolean addDiet(Date date, Diet diet) {
        DayRecord dayRecord = findDayRecord(date);
        if (dayRecord != null && dayRecord.getPlannedDiet() != null) {
            return false;
        }

        DayRecord dayRecordOrNew = findDayRecord(date);
        if (dayRecordOrNew == null) {
            dayRecordOrNew = new DayRecord();
            dayRecordOrNew.setDate(date);
            dayRecords.add(dayRecordOrNew);
        }

        dayRecordOrNew.setPlannedDiet(diet);
        return true;
    }

    /**
     * Calculates the total calories burned in the app.
     * @return The total calories burned.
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
     * @return The average number of repetitions.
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
        return totalExercises > 0 ? (double) totalRepetitions / totalExercises : 0.0;
    }

    /**
     * Calculates the total distance covered across all running activities.
     * @return The total distance covered.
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
     * @return The average running speed.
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
        return totalActivities > 0 ? totalSpeed / totalActivities : 0.0;
    }

    private DayRecord findDayRecord(Date date) {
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

    public int getRepetitions() {
        return repetitions;
    }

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

class Diet {
    // Attributes can be added if necessary based on future requirements
}

class DayRecord {
    private Date date;
    private List<Exercise> plannedExercises;
    private Diet plannedDiet;
    private List<RunningActivity> runnings;

    public DayRecord() {
        this.plannedExercises = new ArrayList<>();
        this.runnings = new ArrayList<>();
    }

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

class Video {
    // Attributes can be added if necessary based on future requirements
}

enum Mode {
    NORMAL,
    LOW_DATA,
    OFFLINE
}
/*=== COMPILE LOG ===
2025-06-28 22:17:12
D:\eclipse-workshop\testCase\RESULT\RQ1\openai\20250628_210003_Qwen\Qwen2.5-Coder-7B-Instruct\R9_BeWellApp_sample8\src\FJC.java:132: 错误: 找不到符号
                totalDistance += runningActivity.getDistance() * runningActivity.getRepetitions();
                                                                                ^
  符号:   方法 getRepetitions()
  位置: 类型为RunningActivity的变量 runningActivity
1 个错误
=== END COMPILE LOG ===*/
